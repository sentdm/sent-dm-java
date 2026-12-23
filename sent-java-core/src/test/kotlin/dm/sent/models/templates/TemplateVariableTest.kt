// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.JsonValue
import dm.sent.core.jsonMapper
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.templates.TemplateVariable
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class TemplateVariableTest {

    @Test
    fun ofUnionMember0() {
      val unionMember0 = TemplateVariable.UnionMember0.builder()
          .props(JsonValue.from(mapOf<String, Any>()))
          .type(TemplateVariable.UnionMember0.Type.VARIABLE)
          .id(0)
          .name("x")
          .build()

      val templateVariable = TemplateVariable.ofUnionMember0(unionMember0)

      assertThat(templateVariable.unionMember0()).contains(unionMember0)
      assertThat(templateVariable.unionMember1()).isEmpty
      assertThat(templateVariable.unionMember2()).isEmpty
    }

    @Test
    fun ofUnionMember0Roundtrip() {
      val jsonMapper = jsonMapper()
      val templateVariable = TemplateVariable.ofUnionMember0(TemplateVariable.UnionMember0.builder()
          .props(JsonValue.from(mapOf<String, Any>()))
          .type(TemplateVariable.UnionMember0.Type.VARIABLE)
          .id(0)
          .name("x")
          .build())

      val roundtrippedTemplateVariable = jsonMapper.readValue(jsonMapper.writeValueAsString(templateVariable), jacksonTypeRef<TemplateVariable>())

      assertThat(roundtrippedTemplateVariable).isEqualTo(templateVariable)
    }

    @Test
    fun ofUnionMember1() {
      val unionMember1 = TemplateVariable.UnionMember1.builder()
          .props(JsonValue.from(mapOf<String, Any>()))
          .type(TemplateVariable.UnionMember1.Type.LINK)
          .id(0)
          .name("x")
          .build()

      val templateVariable = TemplateVariable.ofUnionMember1(unionMember1)

      assertThat(templateVariable.unionMember0()).isEmpty
      assertThat(templateVariable.unionMember1()).contains(unionMember1)
      assertThat(templateVariable.unionMember2()).isEmpty
    }

    @Test
    fun ofUnionMember1Roundtrip() {
      val jsonMapper = jsonMapper()
      val templateVariable = TemplateVariable.ofUnionMember1(TemplateVariable.UnionMember1.builder()
          .props(JsonValue.from(mapOf<String, Any>()))
          .type(TemplateVariable.UnionMember1.Type.LINK)
          .id(0)
          .name("x")
          .build())

      val roundtrippedTemplateVariable = jsonMapper.readValue(jsonMapper.writeValueAsString(templateVariable), jacksonTypeRef<TemplateVariable>())

      assertThat(roundtrippedTemplateVariable).isEqualTo(templateVariable)
    }

    @Test
    fun ofUnionMember2() {
      val unionMember2 = TemplateVariable.UnionMember2.builder()
          .props(JsonValue.from(mapOf<String, Any>()))
          .type(TemplateVariable.UnionMember2.Type.MEDIA)
          .id(0)
          .name("x")
          .build()

      val templateVariable = TemplateVariable.ofUnionMember2(unionMember2)

      assertThat(templateVariable.unionMember0()).isEmpty
      assertThat(templateVariable.unionMember1()).isEmpty
      assertThat(templateVariable.unionMember2()).contains(unionMember2)
    }

    @Test
    fun ofUnionMember2Roundtrip() {
      val jsonMapper = jsonMapper()
      val templateVariable = TemplateVariable.ofUnionMember2(TemplateVariable.UnionMember2.builder()
          .props(JsonValue.from(mapOf<String, Any>()))
          .type(TemplateVariable.UnionMember2.Type.MEDIA)
          .id(0)
          .name("x")
          .build())

      val roundtrippedTemplateVariable = jsonMapper.readValue(jsonMapper.writeValueAsString(templateVariable), jacksonTypeRef<TemplateVariable>())

      assertThat(roundtrippedTemplateVariable).isEqualTo(templateVariable)
    }

    enum class IncompatibleJsonShapeTestCase(
        val value: JsonValue
    ) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf(
          "invalid", "array"
        ))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
      val templateVariable = jsonMapper().convertValue(testCase.value, jacksonTypeRef<TemplateVariable>())

      val e = assertThrows<SentInvalidDataException> {
        templateVariable.validate()
      }
      assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
