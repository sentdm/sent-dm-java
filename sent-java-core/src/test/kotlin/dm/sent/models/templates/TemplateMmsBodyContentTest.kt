// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.JsonValue
import dm.sent.core.jsonMapper
import dm.sent.models.templates.TemplateMediaItem
import dm.sent.models.templates.TemplateMmsBodyContent
import dm.sent.models.templates.TemplateVariable
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TemplateMmsBodyContentTest {

    @Test
    fun create() {
      val templateMmsBodyContent = TemplateMmsBodyContent.builder()
          .template("template")
          .type("type")
          .addVariable(TemplateVariable.UnionMember0.builder()
              .props(JsonValue.from(mapOf<String, Any>()))
              .type(TemplateVariable.UnionMember0.Type.VARIABLE)
              .id(0)
              .name("x")
              .build())
          .addMedia(TemplateMediaItem.builder()
              .url("https://example.com")
              .mediaType(TemplateMediaItem.MediaType.IMAGE)
              .build())
          .subject("subject")
          .build()

      assertThat(templateMmsBodyContent.template()).contains("template")
      assertThat(templateMmsBodyContent.type()).contains("type")
      assertThat(templateMmsBodyContent.variables().getOrNull()).containsExactly(TemplateVariable.ofUnionMember0(TemplateVariable.UnionMember0.builder()
          .props(JsonValue.from(mapOf<String, Any>()))
          .type(TemplateVariable.UnionMember0.Type.VARIABLE)
          .id(0)
          .name("x")
          .build()))
      assertThat(templateMmsBodyContent.media().getOrNull()).containsExactly(TemplateMediaItem.builder()
          .url("https://example.com")
          .mediaType(TemplateMediaItem.MediaType.IMAGE)
          .build())
      assertThat(templateMmsBodyContent.subject()).contains("subject")
    }

    @Test
    fun roundtrip() {
      val jsonMapper = jsonMapper()
      val templateMmsBodyContent = TemplateMmsBodyContent.builder()
          .template("template")
          .type("type")
          .addVariable(TemplateVariable.UnionMember0.builder()
              .props(JsonValue.from(mapOf<String, Any>()))
              .type(TemplateVariable.UnionMember0.Type.VARIABLE)
              .id(0)
              .name("x")
              .build())
          .addMedia(TemplateMediaItem.builder()
              .url("https://example.com")
              .mediaType(TemplateMediaItem.MediaType.IMAGE)
              .build())
          .subject("subject")
          .build()

      val roundtrippedTemplateMmsBodyContent = jsonMapper.readValue(jsonMapper.writeValueAsString(templateMmsBodyContent), jacksonTypeRef<TemplateMmsBodyContent>())

      assertThat(roundtrippedTemplateMmsBodyContent).isEqualTo(templateMmsBodyContent)
    }
}
