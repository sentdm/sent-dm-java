// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.JsonValue
import dm.sent.core.jsonMapper
import dm.sent.models.templates.TemplateBodyContent
import dm.sent.models.templates.TemplateVariable
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TemplateBodyContentTest {

    @Test
    fun create() {
      val templateBodyContent = TemplateBodyContent.builder()
          .template("template")
          .type("type")
          .addVariable(TemplateVariable.UnionMember0.builder()
              .props(JsonValue.from(mapOf<String, Any>()))
              .type(TemplateVariable.UnionMember0.Type.VARIABLE)
              .id(0)
              .name("x")
              .build())
          .build()

      assertThat(templateBodyContent.template()).contains("template")
      assertThat(templateBodyContent.type()).contains("type")
      assertThat(templateBodyContent.variables().getOrNull()).containsExactly(TemplateVariable.ofUnionMember0(TemplateVariable.UnionMember0.builder()
          .props(JsonValue.from(mapOf<String, Any>()))
          .type(TemplateVariable.UnionMember0.Type.VARIABLE)
          .id(0)
          .name("x")
          .build()))
    }

    @Test
    fun roundtrip() {
      val jsonMapper = jsonMapper()
      val templateBodyContent = TemplateBodyContent.builder()
          .template("template")
          .type("type")
          .addVariable(TemplateVariable.UnionMember0.builder()
              .props(JsonValue.from(mapOf<String, Any>()))
              .type(TemplateVariable.UnionMember0.Type.VARIABLE)
              .id(0)
              .name("x")
              .build())
          .build()

      val roundtrippedTemplateBodyContent = jsonMapper.readValue(jsonMapper.writeValueAsString(templateBodyContent), jacksonTypeRef<TemplateBodyContent>())

      assertThat(roundtrippedTemplateBodyContent).isEqualTo(templateBodyContent)
    }
}
