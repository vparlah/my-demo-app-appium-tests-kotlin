package org.example.demoapp.core.assertions

import org.awaitility.Awaitility
import org.example.demoapp.core.config.Config
import java.time.Duration

/**
 * Retries [assertion] until it passes or [timeout] expires. Use it for assertions on UI that changes.
 * On timeout, the error contains the last assertion failure.
 */
fun eventually(
    timeout: Duration = Config.assertionTimeout,
    assertion: () -> Unit,
) {
    Awaitility
        .await()
        .atMost(timeout)
        .pollDelay(Duration.ZERO)
        .pollInterval(Duration.ofMillis(250))
        .ignoreExceptions()
        .untilAsserted(assertion)
}
