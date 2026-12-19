package pt.aguiarvieira.psacc.data

import kotlinx.serialization.json.JsonObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import pt.aguiarvieira.psacc.data.network.SseFrame
import pt.aguiarvieira.psacc.data.network.dto.AuthDto
import pt.aguiarvieira.psacc.data.repository.toDomain
import pt.aguiarvieira.psacc.data.repository.toEvent
import pt.aguiarvieira.psacc.domain.model.PsaLoginState
import pt.aguiarvieira.psacc.domain.model.PsaccEvent
import pt.aguiarvieira.psacc.notifications.NotificationCategory
import pt.aguiarvieira.psacc.notifications.NotificationSettings
import java.time.Instant

class PsaLoginTest {

    // What the daemon answered on 19/12/2026 once psa refused its refresh token
    private val expired = """
        {"state": "expired", "reason": "PSA refused the login (invalid_grant)",
         "since": "2026-12-19T13:20:51.303412+00:00", "login_path": "/config_login",
         "api": {"ok": false, "reason": "PSA refused the login (invalid_grant)", "since": "2026-12-19T13:20:51.303412+00:00"},
         "remote": {"ok": null, "reason": null, "since": null}}
    """.trimIndent()

    private fun auth(body: String) = Fixtures.json.decodeFromString(AuthDto.serializer(), body).toDomain()

    @Test
    fun `an expired login says why, since when and where to fix it`() {
        val login = auth(expired)
        assertEquals(PsaLoginState.Expired, login.state)
        assertTrue(login.broken)
        assertEquals("PSA refused the login (invalid_grant)", login.reason)
        assertEquals(Instant.parse("2026-12-19T13:20:51.303412Z"), login.since)
        assertEquals("/config_login", login.loginPath)
    }

    @Test
    fun `ok, unknown and states this app doesn't know aren't broken`() {
        assertFalse(auth("""{"state": "ok"}""").broken)
        assertFalse(auth("""{"state": "unknown"}""").broken)
        assertEquals(PsaLoginState.Unknown, auth("""{"state": "something_new"}""").state)
        assertTrue(auth("""{"state": "remote_expired", "login_path": "/config_otp"}""").broken)
    }

    @Test
    fun `each outage has its own key, so a new one is notified again`() {
        val first = auth(expired)
        val later = auth(expired.replace("2026-12-19T13:20:51", "2026-12-24T09:00:00"))
        assertEquals(first.outageKey, auth(expired).outageKey)
        assertNotEquals(first.outageKey, later.outageKey)
    }

    @Test
    fun `auth events are mapped`() {
        val body = """{"type": "auth", "date": "2026-12-19T13:20:51+00:00", "data": $expired}"""
        val frame = SseFrame("auth", Fixtures.json.parseToJsonElement(body) as JsonObject)
        val event = frame.toEvent(Fixtures.json) as PsaccEvent.LoginUpdate
        assertEquals(PsaLoginState.Expired, event.login.state)
    }

    @Test
    fun `an auth event without data is ignored`() {
        val frame = SseFrame("auth", Fixtures.json.parseToJsonElement("""{"type": "auth"}""") as JsonObject)
        assertNull(frame.toEvent(Fixtures.json))
    }

    @Test
    fun `the login notification is on by default and can be muted`() {
        assertTrue(NotificationSettings().allows(NotificationCategory.PSA_LOGIN))
        assertFalse(NotificationSettings(psaLogin = false).allows(NotificationCategory.PSA_LOGIN))
    }
}
