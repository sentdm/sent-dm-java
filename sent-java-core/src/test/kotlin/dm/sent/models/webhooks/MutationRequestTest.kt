// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.webhooks

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.jsonMapper
import dm.sent.models.webhooks.MutationRequest
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MutationRequestTest {

    @Test
    fun create() {
      val mutationRequest = MutationRequest.builder()
          .sandbox(false)
          .build()

      assertThat(mutationRequest.sandbox()).contains(false)
    }

    @Test
    fun roundtrip() {
      val jsonMapper = jsonMapper()
      val mutationRequest = MutationRequest.builder()
          .sandbox(false)
          .build()

      val roundtrippedMutationRequest = jsonMapper.readValue(jsonMapper.writeValueAsString(mutationRequest), jacksonTypeRef<MutationRequest>())

      assertThat(roundtrippedMutationRequest).isEqualTo(mutationRequest)
    }
}
