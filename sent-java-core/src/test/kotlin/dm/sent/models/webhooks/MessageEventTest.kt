// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.webhooks

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MessageEventTest {

    @Test
    fun create() {
        val messageEvent =
            MessageEvent.builder()
                .event("event")
                .field("field")
                .payload(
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
                )
                .requestId("request_id")
                .timestamp("timestamp")
                .build()

        assertThat(messageEvent.event()).contains("event")
        assertThat(messageEvent.field()).contains("field")
        assertThat(messageEvent.payload())
            .contains(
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
            )
        assertThat(messageEvent.requestId()).contains("request_id")
        assertThat(messageEvent.timestamp()).contains("timestamp")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val messageEvent =
            MessageEvent.builder()
                .event("event")
                .field("field")
                .payload(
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
                )
                .requestId("request_id")
                .timestamp("timestamp")
                .build()

        val roundtrippedMessageEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(messageEvent),
                jacksonTypeRef<MessageEvent>(),
            )

        assertThat(roundtrippedMessageEvent).isEqualTo(messageEvent)
    }
}
