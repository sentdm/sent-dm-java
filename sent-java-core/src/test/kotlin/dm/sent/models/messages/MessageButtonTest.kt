// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.messages

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MessageButtonTest {

    @Test
    fun create() {
        val messageButton =
            MessageButton.builder()
                .event(
                    MessageButton.Event.builder()
                        .description("description")
                        .end("end")
                        .start("start")
                        .title("title")
                        .build()
                )
                .location(
                    MessageButton.Location.builder()
                        .label("label")
                        .latitude("latitude")
                        .longitude("longitude")
                        .build()
                )
                .postbackData("postbackData")
                .text("text")
                .type("type")
                .value("value")
                .webview("webview")
                .build()

        assertThat(messageButton.event())
            .contains(
                MessageButton.Event.builder()
                    .description("description")
                    .end("end")
                    .start("start")
                    .title("title")
                    .build()
            )
        assertThat(messageButton.location())
            .contains(
                MessageButton.Location.builder()
                    .label("label")
                    .latitude("latitude")
                    .longitude("longitude")
                    .build()
            )
        assertThat(messageButton.postbackData()).contains("postbackData")
        assertThat(messageButton.text()).contains("text")
        assertThat(messageButton.type()).contains("type")
        assertThat(messageButton.value()).contains("value")
        assertThat(messageButton.webview()).contains("webview")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val messageButton =
            MessageButton.builder()
                .event(
                    MessageButton.Event.builder()
                        .description("description")
                        .end("end")
                        .start("start")
                        .title("title")
                        .build()
                )
                .location(
                    MessageButton.Location.builder()
                        .label("label")
                        .latitude("latitude")
                        .longitude("longitude")
                        .build()
                )
                .postbackData("postbackData")
                .text("text")
                .type("type")
                .value("value")
                .webview("webview")
                .build()

        val roundtrippedMessageButton =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(messageButton),
                jacksonTypeRef<MessageButton>(),
            )

        assertThat(roundtrippedMessageButton).isEqualTo(messageButton)
    }
}
