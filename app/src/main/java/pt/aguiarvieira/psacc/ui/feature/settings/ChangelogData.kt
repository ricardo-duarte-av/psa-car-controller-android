package pt.aguiarvieira.psacc.ui.feature.settings

/**
 * One version's user-facing changes. Hand-written — NOT generated from commits.
 *
 * A [version] of `null` is the "Unreleased" bucket: changes committed to `main` but not yet cut into
 * a tagged release. When a release is tagged, its entries move under a new heading stamped with the
 * [version] and [date].
 */
data class ChangelogVersion(
    val version: String?,
    val date: String?, // dd/MM/yyyy
    val changes: List<String>,
)

/** Newest first. Unreleased (version = null) always on top. */
val CHANGELOG: List<ChangelogVersion> = listOf(
    ChangelogVersion(
        version = null,
        date = null,
        changes = emptyList(),
    ),
    ChangelogVersion(
        version = "0.1.34",
        date = "19/12/2026",
        changes = listOf(
            "When your server loses its login to PSA, every tab shows it in red, since when, with a " +
                "button that opens the server's login page. Remote controls are switched off until " +
                "it's fixed, and the car's data is refreshed as soon as it is.",
            "With background checks on, a \"Server logged out of PSA\" notification tells you once " +
                "per outage, and goes away once the server is logged in again. It can be muted in " +
                "Settings → Notifications.",
            "Needs server 0.1.34, which also keeps showing the car's last known status meanwhile " +
                "instead of wiping it.",
        ),
    ),
    ChangelogVersion(
        version = "0.1.33",
        date = "19/12/2026",
        changes = listOf(
            "In step with server 0.1.33. Logging the server in to PSA works again while PSA's old " +
                "login service is down: the server reuses the account id it already knows.",
        ),
    ),
    ChangelogVersion(
        version = "0.1.32",
        date = "16/12/2026",
        changes = listOf(
            "In step with server 0.1.32. Remote commands work again after logging in anew: the " +
                "server now hands its fresh remote token to PSA's MQTT connection.",
            "The server's web page no longer freezes on a long trips list, and its consumption " +
                "charts show rounded values with units.",
        ),
    ),
    ChangelogVersion(
        version = "0.1.29",
        date = "25/09/2026",
        changes = listOf(
            "In step with server 0.1.29, which reads the trips the car logs itself the way the " +
                "official app does (a diagnostic for now).",
        ),
    ),
    ChangelogVersion(
        version = "0.1.28",
        date = "25/09/2026",
        changes = listOf(
            "Charging sessions can be edited: tap a finished one to enter what the charger billed " +
                "(energy and cost) and whether it was at home, at work (free) or a public charger. " +
                "Needs server 0.1.28.",
            "Charging totals use the billed energy when it was entered.",
        ),
    ),
    ChangelogVersion(
        version = "0.1.27",
        date = "24/09/2026",
        changes = listOf(
            "In step with server 0.1.27, whose request retried after renewing PSA's login is no " +
                "longer refused.",
        ),
    ),
    ChangelogVersion(
        version = "0.1.26",
        date = "24/09/2026",
        changes = listOf(
            "In step with server 0.1.26, which completes 0.1.25's fix: the request retried after " +
                "renewing PSA's login now uses the new one.",
        ),
    ),
    ChangelogVersion(
        version = "0.1.25",
        date = "24/09/2026",
        changes = listOf(
            "In step with server 0.1.25, which no longer loses a request to PSA every hour when its " +
                "login expires.",
        ),
    ),
    ChangelogVersion(
        version = "0.1.24",
        date = "23/09/2026",
        changes = listOf(
            "Google Play offers the app's updates from inside the app: in the background, or right away " +
                "when your server is already on a newer version.",
            "The app says when your server runs a different version than it, and which to update.",
        ),
    ),
    ChangelogVersion(
        version = "0.1.23",
        date = "23/09/2026",
        changes = listOf(
            "In step with server 0.1.23, whose web page has a new look with light and dark themes.",
        ),
    ),
    ChangelogVersion(
        version = "0.1.22",
        date = "23/09/2026",
        changes = listOf(
            "In step with server 0.1.22, whose web page no longer opens with empty trips after a restart.",
        ),
    ),
    ChangelogVersion(
        version = "0.1.21",
        date = "23/09/2026",
        changes = listOf(
            "With server 0.1.21: a drive is shown as one trip only when the stop was under 3 minutes " +
                "(was 5), so two trips a few minutes apart stay separate.",
        ),
    ),
    ChangelogVersion(
        version = "0.1.20",
        date = "23/09/2026",
        changes = listOf(
            "With server 0.1.20: no more 0 km trips from switching the car on and off, and a drive " +
                "with a stop of under 5 minutes shows as one trip.",
        ),
    ),
    ChangelogVersion(
        version = "0.1.19",
        date = "23/09/2026",
        changes = listOf(
            "A trip still being driven shows as in progress instead of as a finished trip.",
            "Trip notifications: one when a trip starts, replaced by one with the final distance and " +
                "consumption once the car stops.",
            "The app's version now follows the server's (PSACC fork 0.1.19).",
        ),
    ),
    ChangelogVersion(
        version = "0.1.11",
        date = "23/09/2026",
        changes = listOf(
            "Trips use the server's merged trips when it has them: PSA's own trips with the battery " +
                "levels, energy used, route and temperature the server recorded during them.",
        ),
    ),
    ChangelogVersion(
        version = "0.1.10",
        date = "23/09/2026",
        changes = listOf(
            "Trips no longer show a full battery when PSA reports one with no electric range " +
                "(it does this when the battery is empty); the battery level is left out instead.",
        ),
    ),
    ChangelogVersion(
        version = "0.1.9",
        date = "23/09/2026",
        changes = listOf(
            "Charging and plug notifications show the same battery level as the Car tab (the car's " +
                "live reading) instead of PSA's summary, which could say 100% on a nearly empty battery.",
        ),
    ),
    ChangelogVersion(
        version = "0.1.8",
        date = "21/09/2026",
        changes = listOf(
            "The battery level and range on the Car tab now come from the car's live reading, which " +
                "is more reliable than PSA's summary (which sometimes showed 100% on an empty battery).",
            "Trips can show an estimated fuel cost: set a petrol price per litre in Settings " +
                "(kept only on your device).",
        ),
    ),
    ChangelogVersion(
        version = "0.1.7",
        date = "21/09/2026",
        changes = listOf(
            "Fixed the trip figures: fuel consumption and average speed were shown in the wrong " +
                "units (a 59 km/h trip read as 17 km/h, and consumption was 100 times too high).",
            "A trip only shows a battery or fuel level for the end of the trip when the car " +
                "actually reports one.",
            "Opening the app now refreshes the car by itself when the data is more than five " +
                "minutes old, instead of waiting for a pull to refresh.",
            "The Car tab now shows photos of your car — the official renders in its real colour and " +
                "trim — as a swipeable gallery.",
        ),
    ),
    ChangelogVersion(
        version = "0.1.6",
        date = "18/09/2026",
        changes = listOf(
            "Trips now come from PSA itself where the server offers them: many more trips, for " +
                "every car rather than just the first, each with the battery and fuel level before " +
                "and after, top speed, and the start and end locations when the car reports them.",
            "The Car tab shows when the next service is due.",
            "Lock and unlock are now greyed out on cars that never report their doors to PSA, " +
                "instead of failing when you press them.",
        ),
    ),
    ChangelogVersion(
        version = "0.1.5",
        date = "18/09/2026",
        changes = listOf(
            "The Car tab now updates the moment PSA itself reports a change — plugging in, " +
                "charging, locking, the car starting or moving — when the server is set up to " +
                "receive those, instead of waiting for the next refresh.",
        ),
    ),
    ChangelogVersion(
        version = "0.1.4",
        date = "18/09/2026",
        changes = listOf(
            "Remote commands now report what the car actually did — \"Doors unlocked\", or why PSA " +
                "refused — instead of only saying the command was sent. Needs a server that reports " +
                "command results; with an older one the app still says \"sent to the car\".",
            "A control PSA refuses for your car is greyed out as \"not available for this car\". " +
                "Settings → Reset unavailable controls tries them again.",
            "The Car tab now follows the server's live event stream while it is open, so the battery " +
                "level and range update within seconds instead of once a minute.",
            "The car's location is marked as \"last known\" when it hasn't been updated for a day.",
        ),
    ),
    ChangelogVersion(
        version = "0.1.3",
        date = "16/09/2026",
        changes = listOf(
            "Notifications: turn on background checks in Settings to be notified about new trips, " +
                "the car being started or turned off, charging starting, finishing or stopping, plugging " +
                "in or unplugging, and recorded charging sessions. Each kind can be switched off, and " +
                "tapping a notification opens the matching tab.",
        ),
    ),
    ChangelogVersion(
        version = "0.1.2",
        date = "16/09/2026",
        changes = listOf(
            "Trips where the car didn't report any GPS movement now say no route was recorded, " +
                "instead of showing an empty map.",
            "The tiles in the Car tab's Status section are now all the same size.",
        ),
    ),
    ChangelogVersion(
        version = "0.1.1",
        date = "16/09/2026",
        changes = listOf(
            "Maps: the car's location and each trip's route are now shown on a Google map. Tap a " +
                "map to open it full screen.",
        ),
    ),
    ChangelogVersion(
        version = "0.1.0",
        date = "16/09/2026",
        changes = listOf(
            "First version: connect to your PSA Car Controller server with its address and HTTP login.",
            "Car dashboard with battery and fuel levels, range, charging state, odometer, " +
                "temperature, doors and the car's last location.",
            "Remote controls: lock and unlock, climate, horn, lights and asking the car for fresh data.",
            "Charging controls: start or stop a charge, set the scheduled start time, and set a " +
                "charge limit and stop time when charge control is enabled on the server.",
            "Trips history with consumption and a sketch of each route.",
            "Charging history with energy added and cost.",
        ),
    ),
)
