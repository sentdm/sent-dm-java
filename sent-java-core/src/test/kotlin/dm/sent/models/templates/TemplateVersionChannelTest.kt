// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TemplateVersionChannelTest {

    @Test
    fun create() {
        val templateVersionChannel =
            TemplateVersionChannel.builder()
                .channel("channel")
                .live(true)
                .reason("reason")
                .reviewer("reviewer")
                .status("status")
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(templateVersionChannel.channel()).contains("channel")
        assertThat(templateVersionChannel.live()).contains(true)
        assertThat(templateVersionChannel.reason()).contains("reason")
        assertThat(templateVersionChannel.reviewer()).contains("reviewer")
        assertThat(templateVersionChannel.status()).contains("status")
        assertThat(templateVersionChannel.updatedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val templateVersionChannel =
            TemplateVersionChannel.builder()
                .channel("channel")
                .live(true)
                .reason("reason")
                .reviewer("reviewer")
                .status("status")
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedTemplateVersionChannel =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(templateVersionChannel),
                jacksonTypeRef<TemplateVersionChannel>(),
            )

        assertThat(roundtrippedTemplateVersionChannel).isEqualTo(templateVersionChannel)
    }
}
