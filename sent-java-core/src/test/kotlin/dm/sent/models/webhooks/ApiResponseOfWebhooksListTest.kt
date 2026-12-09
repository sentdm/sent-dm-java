// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.webhooks

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.JsonValue
import dm.sent.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ApiResponseOfWebhooksListTest {

    @Test
    fun create() {
        val apiResponseOfWebhooksList =
            ApiResponseOfWebhooksList.builder()
                .data(
                    WebhooksList.builder()
                        .pagination(
                            PaginationMeta.builder()
                                .cursors(
                                    PaginationCursors.builder()
                                        .after("after")
                                        .before("before")
                                        .build()
                                )
                                .hasMore(true)
                                .page(0)
                                .pageSize(0)
                                .totalCount(0)
                                .totalPages(0)
                                .build()
                        )
                        .addWebhook(
                            WebhookResponse.builder()
                                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .agentId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .consecutiveFailures(0)
                                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .customerId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .displayName("display_name")
                                .endpointUrl("endpoint_url")
                                .eventFilters(
                                    WebhookResponse.EventFilters.builder()
                                        .putAdditionalProperty(
                                            "foo",
                                            JsonValue.from(listOf("string")),
                                        )
                                        .build()
                                )
                                .addEventType("string")
                                .isActive(true)
                                .isInheritable(true)
                                .lastDeliveryAttemptAt(
                                    OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                )
                                .lastSuccessfulDeliveryAt(
                                    OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                )
                                .retryCount(0)
                                .signingSecret("signing_secret")
                                .timeoutSeconds(0)
                                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .webhookVersion(0L)
                                .build()
                        )
                        .build()
                )
                .error(
                    ErrorDetail.builder()
                        .code("code")
                        .details(
                            ErrorDetail.Details.builder()
                                .putAdditionalProperty("foo", JsonValue.from(listOf("string")))
                                .build()
                        )
                        .docUrl("doc_url")
                        .message("message")
                        .build()
                )
                .meta(
                    ApiMeta.builder()
                        .requestId("request_id")
                        .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .version("version")
                        .build()
                )
                .success(true)
                .build()

        assertThat(apiResponseOfWebhooksList.data())
            .contains(
                WebhooksList.builder()
                    .pagination(
                        PaginationMeta.builder()
                            .cursors(
                                PaginationCursors.builder().after("after").before("before").build()
                            )
                            .hasMore(true)
                            .page(0)
                            .pageSize(0)
                            .totalCount(0)
                            .totalPages(0)
                            .build()
                    )
                    .addWebhook(
                        WebhookResponse.builder()
                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .agentId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .consecutiveFailures(0)
                            .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .customerId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .displayName("display_name")
                            .endpointUrl("endpoint_url")
                            .eventFilters(
                                WebhookResponse.EventFilters.builder()
                                    .putAdditionalProperty("foo", JsonValue.from(listOf("string")))
                                    .build()
                            )
                            .addEventType("string")
                            .isActive(true)
                            .isInheritable(true)
                            .lastDeliveryAttemptAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .lastSuccessfulDeliveryAt(
                                OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                            )
                            .retryCount(0)
                            .signingSecret("signing_secret")
                            .timeoutSeconds(0)
                            .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .webhookVersion(0L)
                            .build()
                    )
                    .build()
            )
        assertThat(apiResponseOfWebhooksList.error())
            .contains(
                ErrorDetail.builder()
                    .code("code")
                    .details(
                        ErrorDetail.Details.builder()
                            .putAdditionalProperty("foo", JsonValue.from(listOf("string")))
                            .build()
                    )
                    .docUrl("doc_url")
                    .message("message")
                    .build()
            )
        assertThat(apiResponseOfWebhooksList.meta())
            .contains(
                ApiMeta.builder()
                    .requestId("request_id")
                    .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .version("version")
                    .build()
            )
        assertThat(apiResponseOfWebhooksList.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val apiResponseOfWebhooksList =
            ApiResponseOfWebhooksList.builder()
                .data(
                    WebhooksList.builder()
                        .pagination(
                            PaginationMeta.builder()
                                .cursors(
                                    PaginationCursors.builder()
                                        .after("after")
                                        .before("before")
                                        .build()
                                )
                                .hasMore(true)
                                .page(0)
                                .pageSize(0)
                                .totalCount(0)
                                .totalPages(0)
                                .build()
                        )
                        .addWebhook(
                            WebhookResponse.builder()
                                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .agentId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .consecutiveFailures(0)
                                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .customerId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .displayName("display_name")
                                .endpointUrl("endpoint_url")
                                .eventFilters(
                                    WebhookResponse.EventFilters.builder()
                                        .putAdditionalProperty(
                                            "foo",
                                            JsonValue.from(listOf("string")),
                                        )
                                        .build()
                                )
                                .addEventType("string")
                                .isActive(true)
                                .isInheritable(true)
                                .lastDeliveryAttemptAt(
                                    OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                )
                                .lastSuccessfulDeliveryAt(
                                    OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                )
                                .retryCount(0)
                                .signingSecret("signing_secret")
                                .timeoutSeconds(0)
                                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .webhookVersion(0L)
                                .build()
                        )
                        .build()
                )
                .error(
                    ErrorDetail.builder()
                        .code("code")
                        .details(
                            ErrorDetail.Details.builder()
                                .putAdditionalProperty("foo", JsonValue.from(listOf("string")))
                                .build()
                        )
                        .docUrl("doc_url")
                        .message("message")
                        .build()
                )
                .meta(
                    ApiMeta.builder()
                        .requestId("request_id")
                        .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .version("version")
                        .build()
                )
                .success(true)
                .build()

        val roundtrippedApiResponseOfWebhooksList =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(apiResponseOfWebhooksList),
                jacksonTypeRef<ApiResponseOfWebhooksList>(),
            )

        assertThat(roundtrippedApiResponseOfWebhooksList).isEqualTo(apiResponseOfWebhooksList)
    }
}
