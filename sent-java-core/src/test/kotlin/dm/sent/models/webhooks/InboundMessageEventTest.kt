// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.webhooks

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.JsonValue
import dm.sent.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class InboundMessageEventTest {

    @Test
    fun create() {
        val inboundMessageEvent =
            InboundMessageEvent.builder()
                .event("event")
                .field("field")
                .payload(
                    InboundMessageEventPayload.builder()
                        .inboundNumber("inbound_number")
                        .receivedAt("received_at")
                        .accountId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .channel("channel")
                        .currency("currency")
                        .flowResponse(
                            InboundMessageEventPayload.FlowResponse.builder()
                                .answers(JsonValue.from(mapOf<String, Any>()))
                                .flowId("flow_id")
                                .inReplyTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .templateId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .build()
                        )
                        .addMedia(
                            InboundMedia.builder()
                                .hashSha256("hash_sha256")
                                .mimeType("mime_type")
                                .sizeBytes(0L)
                                .url("url")
                                .build()
                        )
                        .messageId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .outboundNumber("outbound_number")
                        .price(0.0)
                        .referral(JsonValue.from(mapOf<String, Any>()))
                        .segments(0)
                        .sentAgentId("sent_agent_id")
                        .sentInstanceId("sent_instance_id")
                        .text("text")
                        .updatedAt("updated_at")
                        .build()
                )
                .requestId("request_id")
                .timestamp("timestamp")
                .build()

        assertThat(inboundMessageEvent.event()).contains("event")
        assertThat(inboundMessageEvent.field()).contains("field")
        assertThat(inboundMessageEvent.payload())
            .contains(
                InboundMessageEventPayload.builder()
                    .inboundNumber("inbound_number")
                    .receivedAt("received_at")
                    .accountId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .channel("channel")
                    .currency("currency")
                    .flowResponse(
                        InboundMessageEventPayload.FlowResponse.builder()
                            .answers(JsonValue.from(mapOf<String, Any>()))
                            .flowId("flow_id")
                            .inReplyTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .templateId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .build()
                    )
                    .addMedia(
                        InboundMedia.builder()
                            .hashSha256("hash_sha256")
                            .mimeType("mime_type")
                            .sizeBytes(0L)
                            .url("url")
                            .build()
                    )
                    .messageId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .outboundNumber("outbound_number")
                    .price(0.0)
                    .referral(JsonValue.from(mapOf<String, Any>()))
                    .segments(0)
                    .sentAgentId("sent_agent_id")
                    .sentInstanceId("sent_instance_id")
                    .text("text")
                    .updatedAt("updated_at")
                    .build()
            )
        assertThat(inboundMessageEvent.requestId()).contains("request_id")
        assertThat(inboundMessageEvent.timestamp()).contains("timestamp")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val inboundMessageEvent =
            InboundMessageEvent.builder()
                .event("event")
                .field("field")
                .payload(
                    InboundMessageEventPayload.builder()
                        .inboundNumber("inbound_number")
                        .receivedAt("received_at")
                        .accountId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .channel("channel")
                        .currency("currency")
                        .flowResponse(
                            InboundMessageEventPayload.FlowResponse.builder()
                                .answers(JsonValue.from(mapOf<String, Any>()))
                                .flowId("flow_id")
                                .inReplyTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .templateId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .build()
                        )
                        .addMedia(
                            InboundMedia.builder()
                                .hashSha256("hash_sha256")
                                .mimeType("mime_type")
                                .sizeBytes(0L)
                                .url("url")
                                .build()
                        )
                        .messageId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .outboundNumber("outbound_number")
                        .price(0.0)
                        .referral(JsonValue.from(mapOf<String, Any>()))
                        .segments(0)
                        .sentAgentId("sent_agent_id")
                        .sentInstanceId("sent_instance_id")
                        .text("text")
                        .updatedAt("updated_at")
                        .build()
                )
                .requestId("request_id")
                .timestamp("timestamp")
                .build()

        val roundtrippedInboundMessageEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(inboundMessageEvent),
                jacksonTypeRef<InboundMessageEvent>(),
            )

        assertThat(roundtrippedInboundMessageEvent).isEqualTo(inboundMessageEvent)
    }
}
