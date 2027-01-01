// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TemplateChannelStatusTest {

    @Test
    fun create() {
        val templateChannelStatus =
            TemplateChannelStatus.builder()
                .channel("channel")
                .reason("reason")
                .reviewer("reviewer")
                .status("status")
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(templateChannelStatus.channel()).contains("channel")
        assertThat(templateChannelStatus.reason()).contains("reason")
        assertThat(templateChannelStatus.reviewer()).contains("reviewer")
        assertThat(templateChannelStatus.status()).contains("status")
        assertThat(templateChannelStatus.updatedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val templateChannelStatus =
            TemplateChannelStatus.builder()
                .channel("channel")
                .reason("reason")
                .reviewer("reviewer")
                .status("status")
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedTemplateChannelStatus =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(templateChannelStatus),
                jacksonTypeRef<TemplateChannelStatus>(),
            )

        assertThat(roundtrippedTemplateChannelStatus).isEqualTo(templateChannelStatus)
    }
}
