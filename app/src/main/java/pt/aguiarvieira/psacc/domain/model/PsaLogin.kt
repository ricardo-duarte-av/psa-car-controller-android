package pt.aguiarvieira.psacc.domain.model

import java.time.Instant

/** The daemon's own login to PSA (fork 0.1.34 on, `GET /auth`), not the app's login to the daemon. */
enum class PsaLoginState {
    Ok,

    /** PSA refuses the daemon's login: nothing is read from the car until it logs in again. */
    Expired,

    /** The API works but the remote (OTP) login doesn't: commands can't reach the car. */
    RemoteExpired,

    /** Not tried yet (the daemon just started), or a value this app doesn't know. */
    Unknown,
    ;

    companion object {
        fun of(value: String?): PsaLoginState = when (value) {
            "ok" -> Ok
            "expired" -> Expired
            "remote_expired" -> RemoteExpired
            else -> Unknown
        }
    }
}

data class PsaLogin(
    val state: PsaLoginState,
    val reason: String? = null,
    val since: Instant? = null,
    /** The daemon's page that fixes it, relative to its URL (`/config_login`, `/config_otp`). */
    val loginPath: String? = null,
) {
    /** The daemon can't do its job until someone logs it in again. */
    val broken: Boolean get() = state == PsaLoginState.Expired || state == PsaLoginState.RemoteExpired

    /** One outage: a new one (another state, or the same failing again later) is told about again. */
    val outageKey: String get() = "${state.name}@$since"
}
