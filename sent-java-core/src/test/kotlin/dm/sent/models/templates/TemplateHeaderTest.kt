// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.jsonMapper
import dm.sent.models.templates.TemplateHeader
import dm.sent.models.templates.TemplateHeaderLocation
import dm.sent.models.templates.TemplateVariable
import dm.sent.models.templates.TemplateVariableProps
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
          .addVariable(TemplateVariable.builder()
              .name("x")
              .props(TemplateVariableProps.builder()
                  .alt("alt")
                  .mediaType("x")
                  .regex("regex")
                  .sample("x")
                  .shortUrl("shortUrl")
                  .url("x")
                  .variableType("x")
                  .build())
              .type("x")
              .id(0)
              .build())
          .build()

      assertThat(templateHeader.exampleUrl()).contains("https://example.com")
      assertThat(templateHeader.location()).contains(TemplateHeaderLocation.builder()
          .address("x")
          .latitude("x")
          .longitude("x")
          .name("x")
          .build())
      assertThat(templateHeader.staticResource()).contains(true)
      assertThat(templateHeader.template()).contains("template")
      assertThat(templateHeader.type()).contains("type")
      assertThat(templateHeader.variables().getOrNull()).containsExactly(TemplateVariable.builder()
          .name("x")
          .props(TemplateVariableProps.builder()
              .alt("alt")
              .mediaType("x")
              .regex("regex")
              .sample("x")
              .shortUrl("shortUrl")
              .url("x")
              .variableType("x")
              .build())
          .type("x")
          .id(0)
          .build())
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
          .addVariable(TemplateVariable.builder()
              .name("x")
              .props(TemplateVariableProps.builder()
                  .alt("alt")
                  .mediaType("x")
                  .regex("regex")
                  .sample("x")
                  .shortUrl("shortUrl")
                  .url("x")
                  .variableType("x")
                  .build())
              .type("x")
              .id(0)
              .build())
          .build()

      val roundtrippedTemplateHeader = jsonMapper.readValue(jsonMapper.writeValueAsString(templateHeader), jacksonTypeRef<TemplateHeader>())

      assertThat(roundtrippedTemplateHeader).isEqualTo(templateHeader)
    }
}
