// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.senderprofiles

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SenderProfileWhatsappTest {

    @Test
    fun create() {
        val senderProfileWhatsapp =
            SenderProfileWhatsapp.builder()
                .phoneNumberId("\n22511571\r \r\r\n\t\t")
                .wabaId("\n22511571\r \r\r\n\t\t")
                .build()

        assertThat(senderProfileWhatsapp.phoneNumberId()).contains("\n22511571\r \r\r\n\t\t")
        assertThat(senderProfileWhatsapp.wabaId()).contains("\n22511571\r \r\r\n\t\t")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val senderProfileWhatsapp =
            SenderProfileWhatsapp.builder()
                .phoneNumberId("\n22511571\r \r\r\n\t\t")
                .wabaId("\n22511571\r \r\r\n\t\t")
                .build()

        val roundtrippedSenderProfileWhatsapp =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(senderProfileWhatsapp),
                jacksonTypeRef<SenderProfileWhatsapp>(),
            )

        assertThat(roundtrippedSenderProfileWhatsapp).isEqualTo(senderProfileWhatsapp)
    }
}
