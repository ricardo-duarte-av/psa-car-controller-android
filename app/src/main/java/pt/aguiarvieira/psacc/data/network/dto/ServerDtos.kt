package pt.aguiarvieira.psacc.data.network.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** `GET /version` of the forked daemon (0.1.24 on): the release it runs. */
@Serializable
data class VersionDto(
    val version: String? = null,
)

/** `GET /auth` of the forked daemon (0.1.34 on), also the payload of its `auth` events. */
@Serializable
data class AuthDto(
    val state: String? = null,
    val reason: String? = null,
    val since: String? = null,
    @SerialName("login_path") val loginPath: String? = null,
)
