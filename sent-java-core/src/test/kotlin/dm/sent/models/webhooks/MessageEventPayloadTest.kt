// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.webhooks

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MessageEventPayloadTest {

    @Test
    fun create() {
        val messageEventPayload =
            MessageEventPayload.builder()
                .messageStatus("message_status")
                .accountId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .agentId("agent_id")
                .body("body")
                .channel("channel")
                .chargeId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .currency("currency")
                .messageId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .outboundNumber("outbound_number")
                .parentMessageId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .price(0.0)
                .reason("reason")
                .reasonCode("reason_code")
                .scheduleReason("schedule_reason")
                .scheduledAt("scheduled_at")
                .segments(0)
                .sentAgentId("sent_agent_id")
                .sentInstanceId("sent_instance_id")
                .templateId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .templateName("template_name")
                .updatedAt("updated_at")
                .build()

        assertThat(messageEventPayload.messageStatus()).isEqualTo("message_status")
        assertThat(messageEventPayload.accountId()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(messageEventPayload.agentId()).contains("agent_id")
        assertThat(messageEventPayload.body()).contains("body")
        assertThat(messageEventPayload.channel()).contains("channel")
        assertThat(messageEventPayload.chargeId()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(messageEventPayload.currency()).contains("currency")
        assertThat(messageEventPayload.messageId()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(messageEventPayload.outboundNumber()).contains("outbound_number")
        assertThat(messageEventPayload.parentMessageId())
            .contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(messageEventPayload.price()).contains(0.0)
        assertThat(messageEventPayload.reason()).contains("reason")
        assertThat(messageEventPayload.reasonCode()).contains("reason_code")
        assertThat(messageEventPayload.scheduleReason()).contains("schedule_reason")
        assertThat(messageEventPayload.scheduledAt()).contains("scheduled_at")
        assertThat(messageEventPayload.segments()).contains(0)
        assertThat(messageEventPayload.sentAgentId()).contains("sent_agent_id")
        assertThat(messageEventPayload.sentInstanceId()).contains("sent_instance_id")
        assertThat(messageEventPayload.templateId())
            .contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(messageEventPayload.templateName()).contains("template_name")
        assertThat(messageEventPayload.updatedAt()).contains("updated_at")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val messageEventPayload =
            MessageEventPayload.builder()
                .messageStatus("message_status")
                .accountId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .agentId("agent_id")
                .body("body")
                .channel("channel")
                .chargeId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .currency("currency")
                .messageId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .outboundNumber("outbound_number")
                .parentMessageId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .price(0.0)
                .reason("reason")
                .reasonCode("reason_code")
                .scheduleReason("schedule_reason")
                .scheduledAt("scheduled_at")
                .segments(0)
                .sentAgentId("sent_agent_id")
                .sentInstanceId("sent_instance_id")
                .templateId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .templateName("template_name")
                .updatedAt("updated_at")
                .build()

        val roundtrippedMessageEventPayload =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(messageEventPayload),
                jacksonTypeRef<MessageEventPayload>(),
            )

        assertThat(roundtrippedMessageEventPayload).isEqualTo(messageEventPayload)
    }
}
