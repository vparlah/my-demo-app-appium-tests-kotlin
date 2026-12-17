package org.example.demoapp.core.extensions

import io.appium.java_client.AppiumDriver
import org.junit.jupiter.api.MediaType
import org.junit.jupiter.api.extension.AfterTestExecutionCallback
import org.junit.jupiter.api.extension.ExtensionContext
import org.openqa.selenium.OutputType
import org.slf4j.LoggerFactory
import java.nio.file.Path
import kotlin.io.path.writeBytes
import kotlin.io.path.writeText

/**
 * Attaches a screenshot and the page source to the test report when a test fails.
 * JUnit calls this before @AfterEach, so the session is still open.
 * JUnit does not call this if @BeforeEach fails.
 */
class FailureArtifactsExtension(
    private val driver: () -> AppiumDriver,
) : AfterTestExecutionCallback {
    private val log = LoggerFactory.getLogger(javaClass)

    override fun afterTestExecution(context: ExtensionContext) {
        if (context.executionException.isEmpty) return

        attach(context, "screenshot.png", MediaType.IMAGE_PNG) {
            it.writeBytes(driver().getScreenshotAs(OutputType.BYTES))
        }
        attach(context, "page-source.xml", MediaType.create("application", "xml")) {
            it.writeText(driver().pageSource.orEmpty())
        }
    }

    // Each file is attached on its own, so one error does not stop the other file.
    // An artifact error must not hide the test failure.
    private fun attach(
        context: ExtensionContext,
        name: String,
        type: MediaType,
        write: (Path) -> Unit,
    ) {
        runCatching { context.publishFile(name, type, write) }
            .onFailure { log.warn("Could not attach {}", name, it) }
    }
}
