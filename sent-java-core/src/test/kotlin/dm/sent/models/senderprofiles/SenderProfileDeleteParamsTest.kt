// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.senderprofiles

import dm.sent.models.senderprofiles.SenderProfileDeleteParams
import dm.sent.models.webhooks.MutationRequest
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SenderProfileDeleteParamsTest {

    @Test
    fun create() {
      SenderProfileDeleteParams.builder()
          .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
          .mutationRequest(MutationRequest.builder()
              .sandbox(false)
              .build())
          .build()
    }

    @Test
    fun pathParams() {
      val params = SenderProfileDeleteParams.builder()
          .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
          .build()

      assertThat(params._pathParam(0)).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
      // out-of-bound path param
      assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
      val params = SenderProfileDeleteParams.builder()
          .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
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
      val params = SenderProfileDeleteParams.builder()
          .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
          .build()

      val body = params._body().getOrNull()
    }
}
