// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.webhooks

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.JsonValue
import dm.sent.core.jsonMapper
import dm.sent.models.webhooks.ApiMeta
import dm.sent.models.webhooks.ApiResponseOfWebhookTest
import dm.sent.models.webhooks.ErrorDetail
import dm.sent.models.webhooks.WebhookTest
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ApiResponseOfWebhookTestTest {

    @Test
    fun create() {
      val apiResponseOfWebhookTest = ApiResponseOfWebhookTest.builder()
          .data(WebhookTest.builder()
              .message("message")
              .success(true)
              .build())
          .error(ErrorDetail.builder()
              .code("code")
              .details(ErrorDetail.Details.builder()
                  .putAdditionalProperty("foo", JsonValue.from(listOf("string")))
                  .build())
              .docUrl("doc_url")
              .message("message")
              .build())
          .meta(ApiMeta.builder()
              .requestId("request_id")
              .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
              .version("version")
              .build())
          .success(true)
          .build()

      assertThat(apiResponseOfWebhookTest.data()).contains(ApiResponseOfWebhookTest.Data.ofWebhookTest(WebhookTest.builder()
          .message("message")
          .success(true)
          .build()))
      assertThat(apiResponseOfWebhookTest.error()).contains(ApiResponseOfWebhookTest.Error.ofDetail(ErrorDetail.builder()
          .code("code")
          .details(ErrorDetail.Details.builder()
              .putAdditionalProperty("foo", JsonValue.from(listOf("string")))
              .build())
          .docUrl("doc_url")
          .message("message")
          .build()))
      assertThat(apiResponseOfWebhookTest.meta()).contains(ApiMeta.builder()
          .requestId("request_id")
          .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
          .version("version")
          .build())
      assertThat(apiResponseOfWebhookTest.success()).contains(true)
    }

    @Test
    fun roundtrip() {
      val jsonMapper = jsonMapper()
      val apiResponseOfWebhookTest = ApiResponseOfWebhookTest.builder()
          .data(WebhookTest.builder()
              .message("message")
              .success(true)
              .build())
          .error(ErrorDetail.builder()
              .code("code")
              .details(ErrorDetail.Details.builder()
                  .putAdditionalProperty("foo", JsonValue.from(listOf("string")))
                  .build())
              .docUrl("doc_url")
              .message("message")
              .build())
          .meta(ApiMeta.builder()
              .requestId("request_id")
              .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
              .version("version")
              .build())
          .success(true)
          .build()

      val roundtrippedApiResponseOfWebhookTest = jsonMapper.readValue(jsonMapper.writeValueAsString(apiResponseOfWebhookTest), jacksonTypeRef<ApiResponseOfWebhookTest>())

      assertThat(roundtrippedApiResponseOfWebhookTest).isEqualTo(apiResponseOfWebhookTest)
    }
}
