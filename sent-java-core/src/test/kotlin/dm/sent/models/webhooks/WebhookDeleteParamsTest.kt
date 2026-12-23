// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.webhooks

import dm.sent.core.http.Headers
import dm.sent.models.webhooks.MutationRequest
import dm.sent.models.webhooks.WebhookDeleteParams
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class WebhookDeleteParamsTest {

    @Test
    fun create() {
      WebhookDeleteParams.builder()
          .id("d4f5a6b7-c8d9-4e0f-a1b2-c3d4e5f6a7b8")
          .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
          .mutationRequest(MutationRequest.builder()
              .sandbox(false)
              .build())
          .build()
    }

    @Test
    fun pathParams() {
      val params = WebhookDeleteParams.builder()
          .id("d4f5a6b7-c8d9-4e0f-a1b2-c3d4e5f6a7b8")
          .build()

      assertThat(params._pathParam(0)).isEqualTo("d4f5a6b7-c8d9-4e0f-a1b2-c3d4e5f6a7b8")
      // out-of-bound path param
      assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
      val params = WebhookDeleteParams.builder()
          .id("d4f5a6b7-c8d9-4e0f-a1b2-c3d4e5f6a7b8")
          .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
          .mutationRequest(MutationRequest.builder()
              .sandbox(false)
              .build())
          .build()

      val headers = params._headers()

      assertThat(headers).isEqualTo(Headers.builder()
          .put("x-profile-id", "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
          .build())
    }

    @Test
    fun headersWithoutOptionalFields() {
      val params = WebhookDeleteParams.builder()
          .id("d4f5a6b7-c8d9-4e0f-a1b2-c3d4e5f6a7b8")
          .build()

      val headers = params._headers()

      assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
      val params = WebhookDeleteParams.builder()
          .id("d4f5a6b7-c8d9-4e0f-a1b2-c3d4e5f6a7b8")
          .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
          .mutationRequest(MutationRequest.builder()
              .sandbox(false)
              .build())
          .build()

      val body = params._body().getOrNull()

      assertThat(body).isEqualTo(MutationRequest.builder()
          .sandbox(false)
          .build())
    }

    @Test
    fun bodyWithoutOptionalFields() {
      val params = WebhookDeleteParams.builder()
          .id("d4f5a6b7-c8d9-4e0f-a1b2-c3d4e5f6a7b8")
          .build()

      val body = params._body().getOrNull()
    }
}
