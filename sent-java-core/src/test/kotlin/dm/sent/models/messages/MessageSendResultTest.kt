// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.messages

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MessageSendResultTest {

    @Test
    fun create() {
        val messageSendResult =
            MessageSendResult.builder()
                .addRecipient(
                    MessageRecipient.builder()
                        .body("body")
                        .channel("channel")
                        .messageId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .to("to")
                        .build()
                )
                .status(MessageSendResult.Status.QUEUED)
                .templateId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .templateName("template_name")
                .scheduledAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(messageSendResult.recipients())
            .containsExactly(
                MessageRecipient.builder()
                    .body("body")
                    .channel("channel")
                    .messageId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .to("to")
                    .build()
            )
        assertThat(messageSendResult.status()).isEqualTo(MessageSendResult.Status.QUEUED)
        assertThat(messageSendResult.templateId()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(messageSendResult.templateName()).isEqualTo("template_name")
        assertThat(messageSendResult.scheduledAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val messageSendResult =
            MessageSendResult.builder()
                .addRecipient(
                    MessageRecipient.builder()
                        .body("body")
                        .channel("channel")
                        .messageId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .to("to")
                        .build()
                )
                .status(MessageSendResult.Status.QUEUED)
                .templateId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .templateName("template_name")
                .scheduledAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedMessageSendResult =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(messageSendResult),
                jacksonTypeRef<MessageSendResult>(),
            )

        assertThat(roundtrippedMessageSendResult).isEqualTo(messageSendResult)
    }
}
