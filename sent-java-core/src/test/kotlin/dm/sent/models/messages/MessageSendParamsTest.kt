// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.messages

import dm.sent.core.JsonValue
import dm.sent.core.http.Headers
import dm.sent.models.templates.TemplateRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MessageSendParamsTest {

    @Test
    fun create() {
        MessageSendParams.builder()
            .idempotencyKey("req_abc123_retry1")
            .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .sandbox(false)
            .agentId(null)
            .addChannel("sms")
            .addChannel("whatsapp")
            .channels(
                MessageSendParams.Channels.builder()
                    .putAdditionalProperty(
                        "foo",
                        JsonValue.from(
                            listOf(
                                mapOf(
                                    "country" to "country",
                                    "from" to listOf("S?oC\"5\"7pRt9"),
                                    "strategy" to "strategy",
                                )
                            )
                        ),
                    )
                    .build()
            )
            .addMediaUrl("string")
            .scheduledAt(null)
            .subject(null)
            .template(
                TemplateRef.UnionMember0.builder()
                    .id("7ba7b820-9dad-11d1-80b4-00c04fd430c8")
                    .name("order_confirmation")
                    .parameters(
                        TemplateRef.UnionMember0.Parameters.builder()
                            .putAdditionalProperty("name", JsonValue.from("John Doe"))
                            .putAdditionalProperty("order_id", JsonValue.from("12345"))
                            .build()
                    )
                    .slug("slug")
                    .build()
            )
            .text(null)
            .addTo("+14155551234")
            .addTo("+14155555678")
            .build()
    }

    @Test
    fun headers() {
        val params =
            MessageSendParams.builder()
                .idempotencyKey("req_abc123_retry1")
                .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .sandbox(false)
                .agentId(null)
                .addChannel("sms")
                .addChannel("whatsapp")
                .channels(
                    MessageSendParams.Channels.builder()
                        .putAdditionalProperty(
                            "foo",
                            JsonValue.from(
                                listOf(
                                    mapOf(
                                        "country" to "country",
                                        "from" to listOf("S?oC\"5\"7pRt9"),
                                        "strategy" to "strategy",
                                    )
                                )
                            ),
                        )
                        .build()
                )
                .addMediaUrl("string")
                .scheduledAt(null)
                .subject(null)
                .template(
                    TemplateRef.UnionMember0.builder()
                        .id("7ba7b820-9dad-11d1-80b4-00c04fd430c8")
                        .name("order_confirmation")
                        .parameters(
                            TemplateRef.UnionMember0.Parameters.builder()
                                .putAdditionalProperty("name", JsonValue.from("John Doe"))
                                .putAdditionalProperty("order_id", JsonValue.from("12345"))
                                .build()
                        )
                        .slug("slug")
                        .build()
                )
                .text(null)
                .addTo("+14155551234")
                .addTo("+14155555678")
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                Headers.builder()
                    .put("Idempotency-Key", "req_abc123_retry1")
                    .put("x-profile-id", "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params = MessageSendParams.builder().build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            MessageSendParams.builder()
                .idempotencyKey("req_abc123_retry1")
                .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .sandbox(false)
                .agentId(null)
                .addChannel("sms")
                .addChannel("whatsapp")
                .channels(
                    MessageSendParams.Channels.builder()
                        .putAdditionalProperty(
                            "foo",
                            JsonValue.from(
                                listOf(
                                    mapOf(
                                        "country" to "country",
                                        "from" to listOf("S?oC\"5\"7pRt9"),
                                        "strategy" to "strategy",
                                    )
                                )
                            ),
                        )
                        .build()
                )
                .addMediaUrl("string")
                .scheduledAt(null)
                .subject(null)
                .template(
                    TemplateRef.UnionMember0.builder()
                        .id("7ba7b820-9dad-11d1-80b4-00c04fd430c8")
                        .name("order_confirmation")
                        .parameters(
                            TemplateRef.UnionMember0.Parameters.builder()
                                .putAdditionalProperty("name", JsonValue.from("John Doe"))
                                .putAdditionalProperty("order_id", JsonValue.from("12345"))
                                .build()
                        )
                        .slug("slug")
                        .build()
                )
                .text(null)
                .addTo("+14155551234")
                .addTo("+14155555678")
                .build()

        val body = params._body()

        assertThat(body.sandbox()).contains(false)
        assertThat(body.agentId()).isEmpty
        assertThat(body.channel().getOrNull()).containsExactly("sms", "whatsapp")
        assertThat(body.channels())
            .contains(
                MessageSendParams.Channels.builder()
                    .putAdditionalProperty(
                        "foo",
                        JsonValue.from(
                            listOf(
                                mapOf(
                                    "country" to "country",
                                    "from" to listOf("S?oC\"5\"7pRt9"),
                                    "strategy" to "strategy",
                                )
                            )
                        ),
                    )
                    .build()
            )
        assertThat(body.mediaUrls().getOrNull()).containsExactly("string")
        assertThat(body.scheduledAt()).isEmpty
        assertThat(body.subject()).isEmpty
        assertThat(body.template())
            .contains(
                TemplateRef.ofUnionMember0(
                    TemplateRef.UnionMember0.builder()
                        .id("7ba7b820-9dad-11d1-80b4-00c04fd430c8")
                        .name("order_confirmation")
                        .parameters(
                            TemplateRef.UnionMember0.Parameters.builder()
                                .putAdditionalProperty("name", JsonValue.from("John Doe"))
                                .putAdditionalProperty("order_id", JsonValue.from("12345"))
                                .build()
                        )
                        .slug("slug")
                        .build()
                )
            )
        assertThat(body.text()).isEmpty
        assertThat(body.to().getOrNull()).containsExactly("+14155551234", "+14155555678")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = MessageSendParams.builder().build()

        val body = params._body()
    }
}
