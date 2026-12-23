// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.JsonValue
import dm.sent.core.jsonMapper
import dm.sent.models.templates.TemplateFooter
import dm.sent.models.templates.TemplateVariable
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TemplateFooterTest {

    @Test
    fun create() {
      val templateFooter = TemplateFooter.builder()
          .template("P")
          .type("type")
          .addVariable(TemplateVariable.UnionMember0.builder()
              .props(JsonValue.from(mapOf<String, Any>()))
              .type(TemplateVariable.UnionMember0.Type.VARIABLE)
              .id(0)
              .name("x")
              .build())
          .build()

      assertThat(templateFooter.template()).isEqualTo("P")
      assertThat(templateFooter.type()).contains("type")
      assertThat(templateFooter.variables().getOrNull()).containsExactly(TemplateVariable.ofUnionMember0(TemplateVariable.UnionMember0.builder()
          .props(JsonValue.from(mapOf<String, Any>()))
          .type(TemplateVariable.UnionMember0.Type.VARIABLE)
          .id(0)
          .name("x")
          .build()))
    }

    @Test
    fun roundtrip() {
      val jsonMapper = jsonMapper()
      val templateFooter = TemplateFooter.builder()
          .template("P")
          .type("type")
          .addVariable(TemplateVariable.UnionMember0.builder()
              .props(JsonValue.from(mapOf<String, Any>()))
              .type(TemplateVariable.UnionMember0.Type.VARIABLE)
              .id(0)
              .name("x")
              .build())
          .build()

      val roundtrippedTemplateFooter = jsonMapper.readValue(jsonMapper.writeValueAsString(templateFooter), jacksonTypeRef<TemplateFooter>())

      assertThat(roundtrippedTemplateFooter).isEqualTo(templateFooter)
    }
}
