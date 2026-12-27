package moe.chenxy.oppopods.config

import kotlinx.serialization.json.Json
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AppConfigTest {
    private val json = Json {
        ignoreUnknownKeys = true
        encodeDefaults = true
    }

    @Test
    fun `legacy config without event switches enables both`() {
        val legacy = """
            {
              "fakeDeviceId": "01010607",
              "logLevel": 1,
              "islandMode": 2,
              "islandShowTimings": [1],
              "notificationClickAction": 0,
              "moreClickAction": 2
            }
        """.trimIndent()

        val config = json.decodeFromString(AppConfig.serializer(), legacy)

        assertTrue(config.connectionIslandEnabled)
        assertTrue(config.disconnectionIslandEnabled)
    }

    @Test
    fun `event switches survive round trip`() {
        val config = AppConfig(
            connectionIslandEnabled = false,
            disconnectionIslandEnabled = false,
        )

        val decoded = json.decodeFromString(
            AppConfig.serializer(),
            json.encodeToString(AppConfig.serializer(), config),
        )

        assertFalse(decoded.connectionIslandEnabled)
        assertFalse(decoded.disconnectionIslandEnabled)
    }
}
