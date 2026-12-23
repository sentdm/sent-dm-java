// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.jsonMapper
import dm.sent.models.templates.TemplateVariable
import dm.sent.models.templates.TemplateVariableProps
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TemplateVariableTest {

    @Test
    fun create() {
      val templateVariable = TemplateVariable.builder()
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
          .build()

      assertThat(templateVariable.name()).isEqualTo("x")
      assertThat(templateVariable.props()).isEqualTo(TemplateVariableProps.builder()
          .alt("alt")
          .mediaType("x")
          .regex("regex")
          .sample("x")
          .shortUrl("shortUrl")
          .url("x")
          .variableType("x")
          .build())
      assertThat(templateVariable.type()).isEqualTo("x")
      assertThat(templateVariable.id()).contains(0)
    }

    @Test
    fun roundtrip() {
      val jsonMapper = jsonMapper()
      val templateVariable = TemplateVariable.builder()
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
          .build()

      val roundtrippedTemplateVariable = jsonMapper.readValue(jsonMapper.writeValueAsString(templateVariable), jacksonTypeRef<TemplateVariable>())

      assertThat(roundtrippedTemplateVariable).isEqualTo(templateVariable)
    }
}
