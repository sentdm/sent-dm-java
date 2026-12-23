// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.JsonValue
import dm.sent.core.jsonMapper
import dm.sent.models.templates.TemplateHeader
import dm.sent.models.templates.TemplateHeaderLocation
import dm.sent.models.templates.TemplateVariable
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TemplateHeaderTest {

    @Test
    fun create() {
      val templateHeader = TemplateHeader.builder()
          .exampleUrl("https://example.com")
          .location(TemplateHeaderLocation.builder()
              .address("x")
              .latitude("x")
              .longitude("x")
              .name("x")
              .build())
          .staticResource(true)
          .template("template")
          .type("type")
          .addVariable(TemplateVariable.UnionMember0.builder()
              .props(JsonValue.from(mapOf<String, Any>()))
              .type(TemplateVariable.UnionMember0.Type.VARIABLE)
              .id(0)
              .name("x")
              .build())
          .build()

      assertThat(templateHeader.exampleUrl()).contains("https://example.com")
      assertThat(templateHeader.location()).contains(TemplateHeader.Location.ofTemplateHeader(TemplateHeaderLocation.builder()
          .address("x")
          .latitude("x")
          .longitude("x")
          .name("x")
          .build()))
      assertThat(templateHeader.staticResource()).contains(true)
      assertThat(templateHeader.template()).contains("template")
      assertThat(templateHeader.type()).contains("type")
      assertThat(templateHeader.variables().getOrNull()).containsExactly(TemplateVariable.ofUnionMember0(TemplateVariable.UnionMember0.builder()
          .props(JsonValue.from(mapOf<String, Any>()))
          .type(TemplateVariable.UnionMember0.Type.VARIABLE)
          .id(0)
          .name("x")
          .build()))
    }

    @Test
    fun roundtrip() {
      val jsonMapper = jsonMapper()
      val templateHeader = TemplateHeader.builder()
          .exampleUrl("https://example.com")
          .location(TemplateHeaderLocation.builder()
              .address("x")
              .latitude("x")
              .longitude("x")
              .name("x")
              .build())
          .staticResource(true)
          .template("template")
          .type("type")
          .addVariable(TemplateVariable.UnionMember0.builder()
              .props(JsonValue.from(mapOf<String, Any>()))
              .type(TemplateVariable.UnionMember0.Type.VARIABLE)
              .id(0)
              .name("x")
              .build())
          .build()

      val roundtrippedTemplateHeader = jsonMapper.readValue(jsonMapper.writeValueAsString(templateHeader), jacksonTypeRef<TemplateHeader>())

      assertThat(roundtrippedTemplateHeader).isEqualTo(templateHeader)
    }
}
