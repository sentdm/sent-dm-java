// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.jsonMapper
import dm.sent.models.templates.TemplateMediaItem
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TemplateMediaItemTest {

    @Test
    fun create() {
      val templateMediaItem = TemplateMediaItem.builder()
          .url("https://example.com")
          .mediaType(TemplateMediaItem.MediaType.IMAGE)
          .build()

      assertThat(templateMediaItem.url()).isEqualTo("https://example.com")
      assertThat(templateMediaItem.mediaType()).contains(TemplateMediaItem.MediaType.IMAGE)
    }

    @Test
    fun roundtrip() {
      val jsonMapper = jsonMapper()
      val templateMediaItem = TemplateMediaItem.builder()
          .url("https://example.com")
          .mediaType(TemplateMediaItem.MediaType.IMAGE)
          .build()

      val roundtrippedTemplateMediaItem = jsonMapper.readValue(jsonMapper.writeValueAsString(templateMediaItem), jacksonTypeRef<TemplateMediaItem>())

      assertThat(roundtrippedTemplateMediaItem).isEqualTo(templateMediaItem)
    }
}
