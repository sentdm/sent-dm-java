// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.JsonValue
import dm.sent.core.jsonMapper
import dm.sent.models.templates.TemplateButtonProps
import dm.sent.models.templates.TemplateVariable
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TemplateButtonPropsTest {

    @Test
    fun create() {
      val templateButtonProps = TemplateButtonProps.builder()
          .activeFor(1)
          .autofillText("autofillText")
          .countryCode("x")
          .offerCode("x")
          .otpType("otpType")
          .packageName("packageName")
          .phoneNumber("x")
          .quickReplyType(TemplateButtonProps.QuickReplyType.CUSTOM)
          .signatureHash("signatureHash")
          .text("text")
          .url("https://")
          .urlType(TemplateButtonProps.UrlType.STATIC)
          .addVariable(TemplateVariable.UnionMember0.builder()
              .props(JsonValue.from(mapOf<String, Any>()))
              .type(TemplateVariable.UnionMember0.Type.VARIABLE)
              .id(0)
              .name("x")
              .build())
          .build()

      assertThat(templateButtonProps.activeFor()).contains(1)
      assertThat(templateButtonProps.autofillText()).contains("autofillText")
      assertThat(templateButtonProps.countryCode()).contains("x")
      assertThat(templateButtonProps.offerCode()).contains("x")
      assertThat(templateButtonProps.otpType()).contains("otpType")
      assertThat(templateButtonProps.packageName()).contains("packageName")
      assertThat(templateButtonProps.phoneNumber()).contains("x")
      assertThat(templateButtonProps.quickReplyType()).contains(TemplateButtonProps.QuickReplyType.CUSTOM)
      assertThat(templateButtonProps.signatureHash()).contains("signatureHash")
      assertThat(templateButtonProps.text()).contains("text")
      assertThat(templateButtonProps.url()).contains("https://")
      assertThat(templateButtonProps.urlType()).contains(TemplateButtonProps.UrlType.STATIC)
      assertThat(templateButtonProps.variables().getOrNull()).containsExactly(TemplateVariable.ofUnionMember0(TemplateVariable.UnionMember0.builder()
          .props(JsonValue.from(mapOf<String, Any>()))
          .type(TemplateVariable.UnionMember0.Type.VARIABLE)
          .id(0)
          .name("x")
          .build()))
    }

    @Test
    fun roundtrip() {
      val jsonMapper = jsonMapper()
      val templateButtonProps = TemplateButtonProps.builder()
          .activeFor(1)
          .autofillText("autofillText")
          .countryCode("x")
          .offerCode("x")
          .otpType("otpType")
          .packageName("packageName")
          .phoneNumber("x")
          .quickReplyType(TemplateButtonProps.QuickReplyType.CUSTOM)
          .signatureHash("signatureHash")
          .text("text")
          .url("https://")
          .urlType(TemplateButtonProps.UrlType.STATIC)
          .addVariable(TemplateVariable.UnionMember0.builder()
              .props(JsonValue.from(mapOf<String, Any>()))
              .type(TemplateVariable.UnionMember0.Type.VARIABLE)
              .id(0)
              .name("x")
              .build())
          .build()

      val roundtrippedTemplateButtonProps = jsonMapper.readValue(jsonMapper.writeValueAsString(templateButtonProps), jacksonTypeRef<TemplateButtonProps>())

      assertThat(roundtrippedTemplateButtonProps).isEqualTo(templateButtonProps)
    }
}
