// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.channels.markets

import dm.sent.core.http.Headers
import dm.sent.models.channels.markets.MarketRetrieveParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MarketRetrieveParamsTest {

    @Test
    fun create() {
      MarketRetrieveParams.builder()
          .channel(MarketRetrieveParams.Channel.SMS)
          .country("US")
          .type(MarketRetrieveParams.Type.TEN_DLC)
          .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
          .build()
    }

    @Test
    fun pathParams() {
      val params = MarketRetrieveParams.builder()
          .channel(MarketRetrieveParams.Channel.SMS)
          .country("US")
          .type(MarketRetrieveParams.Type.TEN_DLC)
          .build()

      assertThat(params._pathParam(0)).isEqualTo("sms")
      assertThat(params._pathParam(1)).isEqualTo("US")
      assertThat(params._pathParam(2)).isEqualTo("TEN_DLC")
      // out-of-bound path param
      assertThat(params._pathParam(3)).isEqualTo("")
    }

    @Test
    fun headers() {
      val params = MarketRetrieveParams.builder()
          .channel(MarketRetrieveParams.Channel.SMS)
          .country("US")
          .type(MarketRetrieveParams.Type.TEN_DLC)
          .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
          .build()

      val headers = params._headers()

      assertThat(headers).isEqualTo(Headers.builder()
          .put("x-profile-id", "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
          .build())
    }

    @Test
    fun headersWithoutOptionalFields() {
      val params = MarketRetrieveParams.builder()
          .channel(MarketRetrieveParams.Channel.SMS)
          .country("US")
          .type(MarketRetrieveParams.Type.TEN_DLC)
          .build()

      val headers = params._headers()

      assertThat(headers).isEqualTo(Headers.builder().build())
    }
}
