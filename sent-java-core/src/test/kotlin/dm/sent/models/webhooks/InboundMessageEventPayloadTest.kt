// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.webhooks

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.JsonValue
import dm.sent.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class InboundMessageEventPayloadTest {

    @Test
    fun create() {
        val inboundMessageEventPayload =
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

        assertThat(inboundMessageEventPayload.inboundNumber()).isEqualTo("inbound_number")
        assertThat(inboundMessageEventPayload.receivedAt()).isEqualTo("received_at")
        assertThat(inboundMessageEventPayload.accountId())
            .contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(inboundMessageEventPayload.channel()).contains("channel")
        assertThat(inboundMessageEventPayload.currency()).contains("currency")
        assertThat(inboundMessageEventPayload.flowResponse())
            .contains(
                InboundMessageEventPayload.FlowResponse.builder()
                    .answers(JsonValue.from(mapOf<String, Any>()))
                    .flowId("flow_id")
                    .inReplyTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .templateId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )
        assertThat(inboundMessageEventPayload.media().getOrNull())
            .containsExactly(
                InboundMedia.builder()
                    .hashSha256("hash_sha256")
                    .mimeType("mime_type")
                    .sizeBytes(0L)
                    .url("url")
                    .build()
            )
        assertThat(inboundMessageEventPayload.messageId())
            .contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(inboundMessageEventPayload.outboundNumber()).contains("outbound_number")
        assertThat(inboundMessageEventPayload.price()).contains(0.0)
        assertThat(inboundMessageEventPayload._referral())
            .isEqualTo(JsonValue.from(mapOf<String, Any>()))
        assertThat(inboundMessageEventPayload.segments()).contains(0)
        assertThat(inboundMessageEventPayload.sentAgentId()).contains("sent_agent_id")
        assertThat(inboundMessageEventPayload.sentInstanceId()).contains("sent_instance_id")
        assertThat(inboundMessageEventPayload.text()).contains("text")
        assertThat(inboundMessageEventPayload.updatedAt()).contains("updated_at")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val inboundMessageEventPayload =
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

        val roundtrippedInboundMessageEventPayload =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(inboundMessageEventPayload),
                jacksonTypeRef<InboundMessageEventPayload>(),
            )

        assertThat(roundtrippedInboundMessageEventPayload).isEqualTo(inboundMessageEventPayload)
    }
}
