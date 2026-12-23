// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.jsonMapper
import dm.sent.models.templates.TemplateButton
import dm.sent.models.templates.TemplateButtonProps
import dm.sent.models.templates.TemplateVariable
import dm.sent.models.templates.TemplateVariableProps
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TemplateButtonTest {

    @Test
    fun create() {
      val templateButton = TemplateButton.builder()
          .props(TemplateButtonProps.builder()
              .activeFor(1)
              .autofillText("autofillText")
              .countryCode("x")
              .offerCode("x")
              .otpType("otpType")
              .packageName("packageName")
              .phoneNumber("x")
              .quickReplyType("x")
              .signatureHash("signatureHash")
              .text("text")
              .url("https://")
              .urlType("x")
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
              .build())
          .type("x")
          .id(0)
          .build()

      assertThat(templateButton.props()).isEqualTo(TemplateButtonProps.builder()
          .activeFor(1)
          .autofillText("autofillText")
          .countryCode("x")
          .offerCode("x")
          .otpType("otpType")
          .packageName("packageName")
          .phoneNumber("x")
          .quickReplyType("x")
          .signatureHash("signatureHash")
          .text("text")
          .url("https://")
          .urlType("x")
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
          .build())
      assertThat(templateButton.type()).isEqualTo("x")
      assertThat(templateButton.id()).contains(0)
    }

    @Test
    fun roundtrip() {
      val jsonMapper = jsonMapper()
      val templateButton = TemplateButton.builder()
          .props(TemplateButtonProps.builder()
              .activeFor(1)
              .autofillText("autofillText")
              .countryCode("x")
              .offerCode("x")
              .otpType("otpType")
              .packageName("packageName")
              .phoneNumber("x")
              .quickReplyType("x")
              .signatureHash("signatureHash")
              .text("text")
              .url("https://")
              .urlType("x")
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
              .build())
          .type("x")
          .id(0)
          .build()

      val roundtrippedTemplateButton = jsonMapper.readValue(jsonMapper.writeValueAsString(templateButton), jacksonTypeRef<TemplateButton>())

      assertThat(roundtrippedTemplateButton).isEqualTo(templateButton)
    }
}
