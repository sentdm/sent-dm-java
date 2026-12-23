// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.senderprofiles

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.JsonValue
import dm.sent.core.jsonMapper
import dm.sent.models.channels.sms.SmsNumberRequest
import dm.sent.models.senderprofiles.SenderProfileChannels
import dm.sent.models.senderprofiles.SenderProfileSms
import dm.sent.models.senderprofiles.SenderProfileWhatsapp
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SenderProfileChannelsTest {

    @Test
    fun create() {
      val senderProfileChannels = SenderProfileChannels.builder()
          .rcs(JsonValue.from(mapOf<String, Any>()))
          .sms(SenderProfileSms.builder()
              .country("xx")
              .numberType(SenderProfileSms.NumberType.TEN_DLC)
              .addAreaCode("string")
              .addNumber(SmsNumberRequest.builder()
                  .areaCode("area_code")
                  .quantity(1)
                  .build())
              .senderValue("sender_value")
              .build())
          .whatsapp(SenderProfileWhatsapp.builder()
              .wabaId("P")
              .phoneNumberId("x")
              .build())
          .build()

      assertThat(senderProfileChannels.rcs()).contains(SenderProfileChannels.Rcs.ofJsonValue(JsonValue.from(mapOf<String, Any>())))
      assertThat(senderProfileChannels.sms()).contains(SenderProfileChannels.Sms.ofSenderProfile(SenderProfileSms.builder()
          .country("xx")
          .numberType(SenderProfileSms.NumberType.TEN_DLC)
          .addAreaCode("string")
          .addNumber(SmsNumberRequest.builder()
              .areaCode("area_code")
              .quantity(1)
              .build())
          .senderValue("sender_value")
          .build()))
      assertThat(senderProfileChannels.whatsapp()).contains(SenderProfileChannels.Whatsapp.ofSenderProfile(SenderProfileWhatsapp.builder()
          .wabaId("P")
          .phoneNumberId("x")
          .build()))
    }

    @Test
    fun roundtrip() {
      val jsonMapper = jsonMapper()
      val senderProfileChannels = SenderProfileChannels.builder()
          .rcs(JsonValue.from(mapOf<String, Any>()))
          .sms(SenderProfileSms.builder()
              .country("xx")
              .numberType(SenderProfileSms.NumberType.TEN_DLC)
              .addAreaCode("string")
              .addNumber(SmsNumberRequest.builder()
                  .areaCode("area_code")
                  .quantity(1)
                  .build())
              .senderValue("sender_value")
              .build())
          .whatsapp(SenderProfileWhatsapp.builder()
              .wabaId("P")
              .phoneNumberId("x")
              .build())
          .build()

      val roundtrippedSenderProfileChannels = jsonMapper.readValue(jsonMapper.writeValueAsString(senderProfileChannels), jacksonTypeRef<SenderProfileChannels>())

      assertThat(roundtrippedSenderProfileChannels).isEqualTo(senderProfileChannels)
    }
}
