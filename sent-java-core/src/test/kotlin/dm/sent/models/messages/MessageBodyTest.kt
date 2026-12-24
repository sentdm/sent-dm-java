// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.messages

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.JsonValue
import dm.sent.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MessageBodyTest {

    @Test
    fun create() {
        val messageBody =
            MessageBody.builder()
                .addButton(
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
                )
                .cardCount(0)
                .addCardMedia(
                    MessageMedia.builder()
                        .mediaType("mediaType")
                        .mimeType("mimeType")
                        .sizeBytes(0L)
                        .sourceHashSha256("sourceHashSha256")
                        .thumbnailUrl("thumbnailUrl")
                        .url("url")
                        .build()
                )
                .content("content")
                .flowResponse(
                    MessageBody.FlowResponse.builder()
                        .answers(JsonValue.from(mapOf<String, Any>()))
                        .flowId("flowId")
                        .inReplyTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .templateId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .build()
                )
                .footer("footer")
                .header("header")
                .headerMedia(MessageHeaderMedia.builder().type("type").url("url").build())
                .addMedia(
                    MessageMedia.builder()
                        .mediaType("mediaType")
                        .mimeType("mimeType")
                        .sizeBytes(0L)
                        .sourceHashSha256("sourceHashSha256")
                        .thumbnailUrl("thumbnailUrl")
                        .url("url")
                        .build()
                )
                .subject("subject")
                .build()

        assertThat(messageBody.buttons().getOrNull())
            .containsExactly(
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
            )
        assertThat(messageBody.cardCount()).contains(0)
        assertThat(messageBody.cardMedia().getOrNull())
            .containsExactly(
                MessageMedia.builder()
                    .mediaType("mediaType")
                    .mimeType("mimeType")
                    .sizeBytes(0L)
                    .sourceHashSha256("sourceHashSha256")
                    .thumbnailUrl("thumbnailUrl")
                    .url("url")
                    .build()
            )
        assertThat(messageBody.content()).contains("content")
        assertThat(messageBody.flowResponse())
            .contains(
                MessageBody.FlowResponse.builder()
                    .answers(JsonValue.from(mapOf<String, Any>()))
                    .flowId("flowId")
                    .inReplyTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .templateId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )
        assertThat(messageBody.footer()).contains("footer")
        assertThat(messageBody.header()).contains("header")
        assertThat(messageBody.headerMedia())
            .contains(MessageHeaderMedia.builder().type("type").url("url").build())
        assertThat(messageBody.media().getOrNull())
            .containsExactly(
                MessageMedia.builder()
                    .mediaType("mediaType")
                    .mimeType("mimeType")
                    .sizeBytes(0L)
                    .sourceHashSha256("sourceHashSha256")
                    .thumbnailUrl("thumbnailUrl")
                    .url("url")
                    .build()
            )
        assertThat(messageBody.subject()).contains("subject")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val messageBody =
            MessageBody.builder()
                .addButton(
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
                )
                .cardCount(0)
                .addCardMedia(
                    MessageMedia.builder()
                        .mediaType("mediaType")
                        .mimeType("mimeType")
                        .sizeBytes(0L)
                        .sourceHashSha256("sourceHashSha256")
                        .thumbnailUrl("thumbnailUrl")
                        .url("url")
                        .build()
                )
                .content("content")
                .flowResponse(
                    MessageBody.FlowResponse.builder()
                        .answers(JsonValue.from(mapOf<String, Any>()))
                        .flowId("flowId")
                        .inReplyTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .templateId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .build()
                )
                .footer("footer")
                .header("header")
                .headerMedia(MessageHeaderMedia.builder().type("type").url("url").build())
                .addMedia(
                    MessageMedia.builder()
                        .mediaType("mediaType")
                        .mimeType("mimeType")
                        .sizeBytes(0L)
                        .sourceHashSha256("sourceHashSha256")
                        .thumbnailUrl("thumbnailUrl")
                        .url("url")
                        .build()
                )
                .subject("subject")
                .build()

        val roundtrippedMessageBody =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(messageBody),
                jacksonTypeRef<MessageBody>(),
            )

        assertThat(roundtrippedMessageBody).isEqualTo(messageBody)
    }
}
