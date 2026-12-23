// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.JsonValue
import dm.sent.core.jsonMapper
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.templates.TemplateButton
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class TemplateButtonTest {

    @Test
    fun ofUnionMember0() {
      val unionMember0 = TemplateButton.UnionMember0.builder()
          .props(JsonValue.from(mapOf<String, Any>()))
          .type(TemplateButton.UnionMember0.Type.QUICK_REPLY)
          .id(0)
          .build()

      val templateButton = TemplateButton.ofUnionMember0(unionMember0)

      assertThat(templateButton.unionMember0()).contains(unionMember0)
      assertThat(templateButton.unionMember1()).isEmpty
      assertThat(templateButton.unionMember2()).isEmpty
      assertThat(templateButton.unionMember3()).isEmpty
      assertThat(templateButton.unionMember4()).isEmpty
      assertThat(templateButton.unionMember5()).isEmpty
    }

    @Test
    fun ofUnionMember0Roundtrip() {
      val jsonMapper = jsonMapper()
      val templateButton = TemplateButton.ofUnionMember0(TemplateButton.UnionMember0.builder()
          .props(JsonValue.from(mapOf<String, Any>()))
          .type(TemplateButton.UnionMember0.Type.QUICK_REPLY)
          .id(0)
          .build())

      val roundtrippedTemplateButton = jsonMapper.readValue(jsonMapper.writeValueAsString(templateButton), jacksonTypeRef<TemplateButton>())

      assertThat(roundtrippedTemplateButton).isEqualTo(templateButton)
    }

    @Test
    fun ofUnionMember1() {
      val unionMember1 = TemplateButton.UnionMember1.builder()
          .props(JsonValue.from(mapOf<String, Any>()))
          .type(TemplateButton.UnionMember1.Type.PHONE_NUMBER)
          .id(0)
          .build()

      val templateButton = TemplateButton.ofUnionMember1(unionMember1)

      assertThat(templateButton.unionMember0()).isEmpty
      assertThat(templateButton.unionMember1()).contains(unionMember1)
      assertThat(templateButton.unionMember2()).isEmpty
      assertThat(templateButton.unionMember3()).isEmpty
      assertThat(templateButton.unionMember4()).isEmpty
      assertThat(templateButton.unionMember5()).isEmpty
    }

    @Test
    fun ofUnionMember1Roundtrip() {
      val jsonMapper = jsonMapper()
      val templateButton = TemplateButton.ofUnionMember1(TemplateButton.UnionMember1.builder()
          .props(JsonValue.from(mapOf<String, Any>()))
          .type(TemplateButton.UnionMember1.Type.PHONE_NUMBER)
          .id(0)
          .build())

      val roundtrippedTemplateButton = jsonMapper.readValue(jsonMapper.writeValueAsString(templateButton), jacksonTypeRef<TemplateButton>())

      assertThat(roundtrippedTemplateButton).isEqualTo(templateButton)
    }

    @Test
    fun ofUnionMember2() {
      val unionMember2 = TemplateButton.UnionMember2.builder()
          .props(JsonValue.from(mapOf<String, Any>()))
          .type(TemplateButton.UnionMember2.Type.COPY_CODE)
          .id(0)
          .build()

      val templateButton = TemplateButton.ofUnionMember2(unionMember2)

      assertThat(templateButton.unionMember0()).isEmpty
      assertThat(templateButton.unionMember1()).isEmpty
      assertThat(templateButton.unionMember2()).contains(unionMember2)
      assertThat(templateButton.unionMember3()).isEmpty
      assertThat(templateButton.unionMember4()).isEmpty
      assertThat(templateButton.unionMember5()).isEmpty
    }

    @Test
    fun ofUnionMember2Roundtrip() {
      val jsonMapper = jsonMapper()
      val templateButton = TemplateButton.ofUnionMember2(TemplateButton.UnionMember2.builder()
          .props(JsonValue.from(mapOf<String, Any>()))
          .type(TemplateButton.UnionMember2.Type.COPY_CODE)
          .id(0)
          .build())

      val roundtrippedTemplateButton = jsonMapper.readValue(jsonMapper.writeValueAsString(templateButton), jacksonTypeRef<TemplateButton>())

      assertThat(roundtrippedTemplateButton).isEqualTo(templateButton)
    }

    @Test
    fun ofUnionMember3() {
      val unionMember3 = TemplateButton.UnionMember3.builder()
          .props(JsonValue.from(mapOf<String, Any>()))
          .type(TemplateButton.UnionMember3.Type.VOICE_CALL)
          .id(0)
          .build()

      val templateButton = TemplateButton.ofUnionMember3(unionMember3)

      assertThat(templateButton.unionMember0()).isEmpty
      assertThat(templateButton.unionMember1()).isEmpty
      assertThat(templateButton.unionMember2()).isEmpty
      assertThat(templateButton.unionMember3()).contains(unionMember3)
      assertThat(templateButton.unionMember4()).isEmpty
      assertThat(templateButton.unionMember5()).isEmpty
    }

    @Test
    fun ofUnionMember3Roundtrip() {
      val jsonMapper = jsonMapper()
      val templateButton = TemplateButton.ofUnionMember3(TemplateButton.UnionMember3.builder()
          .props(JsonValue.from(mapOf<String, Any>()))
          .type(TemplateButton.UnionMember3.Type.VOICE_CALL)
          .id(0)
          .build())

      val roundtrippedTemplateButton = jsonMapper.readValue(jsonMapper.writeValueAsString(templateButton), jacksonTypeRef<TemplateButton>())

      assertThat(roundtrippedTemplateButton).isEqualTo(templateButton)
    }

    @Test
    fun ofUnionMember4() {
      val unionMember4 = TemplateButton.UnionMember4.builder()
          .props(JsonValue.from(mapOf<String, Any>()))
          .type(TemplateButton.UnionMember4.Type.OTP)
          .id(0)
          .build()

      val templateButton = TemplateButton.ofUnionMember4(unionMember4)

      assertThat(templateButton.unionMember0()).isEmpty
      assertThat(templateButton.unionMember1()).isEmpty
      assertThat(templateButton.unionMember2()).isEmpty
      assertThat(templateButton.unionMember3()).isEmpty
      assertThat(templateButton.unionMember4()).contains(unionMember4)
      assertThat(templateButton.unionMember5()).isEmpty
    }

    @Test
    fun ofUnionMember4Roundtrip() {
      val jsonMapper = jsonMapper()
      val templateButton = TemplateButton.ofUnionMember4(TemplateButton.UnionMember4.builder()
          .props(JsonValue.from(mapOf<String, Any>()))
          .type(TemplateButton.UnionMember4.Type.OTP)
          .id(0)
          .build())

      val roundtrippedTemplateButton = jsonMapper.readValue(jsonMapper.writeValueAsString(templateButton), jacksonTypeRef<TemplateButton>())

      assertThat(roundtrippedTemplateButton).isEqualTo(templateButton)
    }

    @Test
    fun ofUnionMember5() {
      val unionMember5 = TemplateButton.UnionMember5.builder()
          .props(TemplateButton.UnionMember5.Props.UrlType.builder()
              .urlType(TemplateButton.UnionMember5.Props.UrlType.InnerUrlType.STATIC)
              .build())
          .type(TemplateButton.UnionMember5.Type.URL)
          .id(0)
          .build()

      val templateButton = TemplateButton.ofUnionMember5(unionMember5)

      assertThat(templateButton.unionMember0()).isEmpty
      assertThat(templateButton.unionMember1()).isEmpty
      assertThat(templateButton.unionMember2()).isEmpty
      assertThat(templateButton.unionMember3()).isEmpty
      assertThat(templateButton.unionMember4()).isEmpty
      assertThat(templateButton.unionMember5()).contains(unionMember5)
    }

    @Test
    fun ofUnionMember5Roundtrip() {
      val jsonMapper = jsonMapper()
      val templateButton = TemplateButton.ofUnionMember5(TemplateButton.UnionMember5.builder()
          .props(TemplateButton.UnionMember5.Props.UrlType.builder()
              .urlType(TemplateButton.UnionMember5.Props.UrlType.InnerUrlType.STATIC)
              .build())
          .type(TemplateButton.UnionMember5.Type.URL)
          .id(0)
          .build())

      val roundtrippedTemplateButton = jsonMapper.readValue(jsonMapper.writeValueAsString(templateButton), jacksonTypeRef<TemplateButton>())

      assertThat(roundtrippedTemplateButton).isEqualTo(templateButton)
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
      val templateButton = jsonMapper().convertValue(testCase.value, jacksonTypeRef<TemplateButton>())

      val e = assertThrows<SentInvalidDataException> {
        templateButton.validate()
      }
      assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
