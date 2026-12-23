// File generated from our OpenAPI spec by Stainless.

package dm.sent.services.async

import dm.sent.client.okhttp.SentOkHttpClientAsync
import dm.sent.core.JsonValue
import dm.sent.models.templates.AuthenticationConfig
import dm.sent.models.templates.TemplateBody
import dm.sent.models.templates.TemplateButton
import dm.sent.models.templates.TemplateCreateParams
import dm.sent.models.templates.TemplateDefinition
import dm.sent.models.templates.TemplateDeleteParams
import dm.sent.models.templates.TemplateFooter
import dm.sent.models.templates.TemplateHeader
import dm.sent.models.templates.TemplateHeaderLocation
import dm.sent.models.templates.TemplateListParams
import dm.sent.models.templates.TemplateRetrieveParams
import dm.sent.models.templates.TemplateUpdateParams
import dm.sent.models.templates.TemplateVariable
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class TemplateServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
      val client = SentOkHttpClientAsync.builder()
          .apiKey("My API Key")
          .build()
      val templateServiceAsync = client.templates()

      val apiResponseTemplateFuture = templateServiceAsync.create(TemplateCreateParams.builder()
          .idempotencyKey("req_abc123_retry1")
          .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
          .sandbox(false)
          .autoCreateForSp(false)
          .category(TemplateCreateParams.Category.MARKETING)
          .creationSource(null)
          .definition(TemplateDefinition.builder()
              .body(TemplateBody.builder()
                  .mms(TemplateBody.Mms.Template.builder()
                      .template("P")
                      .build())
                  .multiChannel(TemplateBody.MultiChannel.TemplatesTemplateBodyContent.builder()
                      .template("Hello {{0:variable}}! Welcome to {{1:variable}}. We are glad to have you on board.")
                      .type("text")
                      .addVariable(TemplateVariable.UnionMember0.builder()
                          .props(JsonValue.from(mapOf(
                            "variableType" to "text", "sample" to "John"
                          )))
                          .type(TemplateVariable.UnionMember0.Type.VARIABLE)
                          .id(0)
                          .name("name")
                          .build())
                      .addVariable(TemplateVariable.UnionMember0.builder()
                          .props(JsonValue.from(mapOf(
                            "variableType" to "text", "sample" to "SentDM"
                          )))
                          .type(TemplateVariable.UnionMember0.Type.VARIABLE)
                          .id(1)
                          .name("company")
                          .build())
                      .build())
                  .rcs(TemplateBody.Rcs.TemplatesTemplateBodyContent.builder()
                      .template("x")
                      .type("type")
                      .addVariable(TemplateVariable.UnionMember0.builder()
                          .props(JsonValue.from(mapOf<String, Any>()))
                          .type(TemplateVariable.UnionMember0.Type.VARIABLE)
                          .id(0)
                          .name("x")
                          .build())
                      .build())
                  .sms(TemplateBody.Sms.TemplatesTemplateBodyContent.builder()
                      .template("x")
                      .type("type")
                      .addVariable(TemplateVariable.UnionMember0.builder()
                          .props(JsonValue.from(mapOf<String, Any>()))
                          .type(TemplateVariable.UnionMember0.Type.VARIABLE)
                          .id(0)
                          .name("x")
                          .build())
                      .build())
                  .whatsapp(TemplateBody.Whatsapp.TemplatesTemplateBodyContent.builder()
                      .template("x")
                      .type("type")
                      .addVariable(TemplateVariable.UnionMember0.builder()
                          .props(JsonValue.from(mapOf<String, Any>()))
                          .type(TemplateVariable.UnionMember0.Type.VARIABLE)
                          .id(0)
                          .name("x")
                          .build())
                      .build())
                  .build())
              .authenticationConfig(AuthenticationConfig.builder()
                  .addSecurityRecommendation(true)
                  .codeExpirationMinutes(0)
                  .build())
              .addButton(TemplateButton.UnionMember0.builder()
                  .props(JsonValue.from(mapOf<String, Any>()))
                  .type(TemplateButton.UnionMember0.Type.QUICK_REPLY)
                  .id(0)
                  .build())
              .definitionVersion("1.0")
              .footer(TemplateFooter.builder()
                  .template("P")
                  .type("type")
                  .addVariable(TemplateVariable.UnionMember0.builder()
                      .props(JsonValue.from(mapOf<String, Any>()))
                      .type(TemplateVariable.UnionMember0.Type.VARIABLE)
                      .id(0)
                      .name("x")
                      .build())
                  .build())
              .header(TemplateHeader.builder()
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
                  .build())
              .build())
          .language("en_US")
          .name("Welcome Message")
          .submitForReview(false)
          .build())

      val apiResponseTemplate = apiResponseTemplateFuture.get()
      apiResponseTemplate.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
      val client = SentOkHttpClientAsync.builder()
          .apiKey("My API Key")
          .build()
      val templateServiceAsync = client.templates()

      val apiResponseTemplateFuture = templateServiceAsync.retrieve(TemplateRetrieveParams.builder()
          .id("7ba7b820-9dad-11d1-80b4-00c04fd430c8")
          .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
          .build())

      val apiResponseTemplate = apiResponseTemplateFuture.get()
      apiResponseTemplate.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
      val client = SentOkHttpClientAsync.builder()
          .apiKey("My API Key")
          .build()
      val templateServiceAsync = client.templates()

      val apiResponseTemplateFuture = templateServiceAsync.update(TemplateUpdateParams.builder()
          .id("7ba7b820-9dad-11d1-80b4-00c04fd430c8")
          .idempotencyKey("req_abc123_retry1")
          .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
          .sandbox(false)
          .category(TemplateUpdateParams.Category.MARKETING)
          .definition(null)
          .language(null)
          .name("Updated Welcome Message")
          .submitForReview(false)
          .build())

      val apiResponseTemplate = apiResponseTemplateFuture.get()
      apiResponseTemplate.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
      val client = SentOkHttpClientAsync.builder()
          .apiKey("My API Key")
          .build()
      val templateServiceAsync = client.templates()

      val pageFuture = templateServiceAsync.list()

      val page = pageFuture.get()
      page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
      val client = SentOkHttpClientAsync.builder()
          .apiKey("My API Key")
          .build()
      val templateServiceAsync = client.templates()

      val future = templateServiceAsync.delete(TemplateDeleteParams.builder()
          .id("7ba7b820-9dad-11d1-80b4-00c04fd430c8")
          .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
          .sandbox(false)
          .deleteFromMeta(false)
          .build())

      val response = future.get()
    }
}
