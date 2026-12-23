// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.jsonMapper
import dm.sent.models.templates.TemplateVariableProps
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TemplateVariablePropsTest {

    @Test
    fun create() {
      val templateVariableProps = TemplateVariableProps.builder()
          .alt("alt")
          .mediaType("x")
          .regex("regex")
          .sample("x")
          .shortUrl("shortUrl")
          .url("x")
          .variableType(TemplateVariableProps.VariableType.TEXT)
          .build()

      assertThat(templateVariableProps.alt()).contains("alt")
      assertThat(templateVariableProps.mediaType()).contains("x")
      assertThat(templateVariableProps.regex()).contains("regex")
      assertThat(templateVariableProps.sample()).contains("x")
      assertThat(templateVariableProps.shortUrl()).contains("shortUrl")
      assertThat(templateVariableProps.url()).contains("x")
      assertThat(templateVariableProps.variableType()).contains(TemplateVariableProps.VariableType.TEXT)
    }

    @Test
    fun roundtrip() {
      val jsonMapper = jsonMapper()
      val templateVariableProps = TemplateVariableProps.builder()
          .alt("alt")
          .mediaType("x")
          .regex("regex")
          .sample("x")
          .shortUrl("shortUrl")
          .url("x")
          .variableType(TemplateVariableProps.VariableType.TEXT)
          .build()

      val roundtrippedTemplateVariableProps = jsonMapper.readValue(jsonMapper.writeValueAsString(templateVariableProps), jacksonTypeRef<TemplateVariableProps>())

      assertThat(roundtrippedTemplateVariableProps).isEqualTo(templateVariableProps)
    }
}
