// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.senderprofiles

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.jsonMapper
import dm.sent.models.senderprofiles.SenderProfileWhatsapp
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SenderProfileWhatsappTest {

    @Test
    fun create() {
      val senderProfileWhatsapp = SenderProfileWhatsapp.builder()
          .wabaId("P")
          .phoneNumberId("x")
          .build()

      assertThat(senderProfileWhatsapp.wabaId()).isEqualTo("P")
      assertThat(senderProfileWhatsapp.phoneNumberId()).contains("x")
    }

    @Test
    fun roundtrip() {
      val jsonMapper = jsonMapper()
      val senderProfileWhatsapp = SenderProfileWhatsapp.builder()
          .wabaId("P")
          .phoneNumberId("x")
          .build()

      val roundtrippedSenderProfileWhatsapp = jsonMapper.readValue(jsonMapper.writeValueAsString(senderProfileWhatsapp), jacksonTypeRef<SenderProfileWhatsapp>())

      assertThat(roundtrippedSenderProfileWhatsapp).isEqualTo(senderProfileWhatsapp)
    }
}
