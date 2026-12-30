// File generated from our OpenAPI spec by Stainless.

package dm.sent.services.async

import dm.sent.client.okhttp.SentOkHttpClientAsync
import dm.sent.core.JsonValue
import dm.sent.models.templates.AuthenticationConfig
import dm.sent.models.templates.TemplateBody
import dm.sent.models.templates.TemplateBodyContent
import dm.sent.models.templates.TemplateButton
import dm.sent.models.templates.TemplateButtonProps
import dm.sent.models.templates.TemplateCreateParams
import dm.sent.models.templates.TemplateDefinition
import dm.sent.models.templates.TemplateDeleteParams
import dm.sent.models.templates.TemplateFooter
import dm.sent.models.templates.TemplateHeader
import dm.sent.models.templates.TemplateHeaderLocation
import dm.sent.models.templates.TemplateMediaItem
import dm.sent.models.templates.TemplateMmsBodyContent
import dm.sent.models.templates.TemplateRetrieveParams
import dm.sent.models.templates.TemplateUpdateParams
import dm.sent.models.templates.TemplateVariable
import dm.sent.models.templates.TemplateVariableProps
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class TemplateServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = SentOkHttpClientAsync.builder().apiKey("My API Key").build()
        val templateServiceAsync = client.templates()

        val apiResponseTemplateFuture =
            templateServiceAsync.create(
                TemplateCreateParams.builder()
                    .idempotencyKey("req_abc123_retry1")
                    .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .sandbox(false)
                    .autoCreateForSp(false)
                    .autoReplyAction(null)
                    .autoReplyChannel(null)
                    .addAutoReplyKeyword("string")
                    .autoReplyNumberType(null)
                    .autoReplySender(null)
                    .category("MARKETING")
                    .channelDefinitions(
                        TemplateCreateParams.ChannelDefinitions.builder()
                            .putAdditionalProperty("foo", JsonValue.from(mapOf<String, Any>()))
                            .build()
                    )
                    .creationSource(null)
                    .definition(
                        TemplateDefinition.builder()
                            .body(
                                TemplateBody.builder()
                                    .mms(
                                        TemplateMmsBodyContent.builder()
                                            .template("template")
                                            .type("type")
                                            .addVariable(
                                                TemplateVariable.builder()
                                                    .name("x")
                                                    .props(
                                                        TemplateVariableProps.builder()
                                                            .mediaType("x")
                                                            .sample("x")
                                                            .url("x")
                                                            .variableType("x")
                                                            .alt("alt")
                                                            .regex("regex")
                                                            .shortUrl("shortUrl")
                                                            .build()
                                                    )
                                                    .type("x")
                                                    .id(0)
                                                    .build()
                                            )
                                            .addMedia(
                                                TemplateMediaItem.builder()
                                                    .mediaType("mediaType")
                                                    .url("url")
                                                    .build()
                                            )
                                            .subject("subject")
                                            .build()
                                    )
                                    .multiChannel(
                                        TemplateBodyContent.builder()
                                            .template(
                                                "Hello {{0:variable}}! Welcome to {{1:variable}}. We are glad to have you on board."
                                            )
                                            .type("text")
                                            .addVariable(
                                                TemplateVariable.builder()
                                                    .name("name")
                                                    .props(
                                                        TemplateVariableProps.builder()
                                                            .mediaType("x")
                                                            .sample("John")
                                                            .url("x")
                                                            .variableType("text")
                                                            .alt("alt")
                                                            .regex("regex")
                                                            .shortUrl("shortUrl")
                                                            .build()
                                                    )
                                                    .type("variable")
                                                    .id(0)
                                                    .build()
                                            )
                                            .addVariable(
                                                TemplateVariable.builder()
                                                    .name("company")
                                                    .props(
                                                        TemplateVariableProps.builder()
                                                            .mediaType("x")
                                                            .sample("SentDM")
                                                            .url("x")
                                                            .variableType("text")
                                                            .alt("alt")
                                                            .regex("regex")
                                                            .shortUrl("shortUrl")
                                                            .build()
                                                    )
                                                    .type("variable")
                                                    .id(1)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .rcs(
                                        TemplateBodyContent.builder()
                                            .template("template")
                                            .type("type")
                                            .addVariable(
                                                TemplateVariable.builder()
                                                    .name("x")
                                                    .props(
                                                        TemplateVariableProps.builder()
                                                            .mediaType("x")
                                                            .sample("x")
                                                            .url("x")
                                                            .variableType("x")
                                                            .alt("alt")
                                                            .regex("regex")
                                                            .shortUrl("shortUrl")
                                                            .build()
                                                    )
                                                    .type("x")
                                                    .id(0)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .sms(
                                        TemplateBodyContent.builder()
                                            .template("template")
                                            .type("type")
                                            .addVariable(
                                                TemplateVariable.builder()
                                                    .name("x")
                                                    .props(
                                                        TemplateVariableProps.builder()
                                                            .mediaType("x")
                                                            .sample("x")
                                                            .url("x")
                                                            .variableType("x")
                                                            .alt("alt")
                                                            .regex("regex")
                                                            .shortUrl("shortUrl")
                                                            .build()
                                                    )
                                                    .type("x")
                                                    .id(0)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .whatsapp(
                                        TemplateBodyContent.builder()
                                            .template("template")
                                            .type("type")
                                            .addVariable(
                                                TemplateVariable.builder()
                                                    .name("x")
                                                    .props(
                                                        TemplateVariableProps.builder()
                                                            .mediaType("x")
                                                            .sample("x")
                                                            .url("x")
                                                            .variableType("x")
                                                            .alt("alt")
                                                            .regex("regex")
                                                            .shortUrl("shortUrl")
                                                            .build()
                                                    )
                                                    .type("x")
                                                    .id(0)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .build()
                            )
                            .authenticationConfig(
                                AuthenticationConfig.builder()
                                    .addSecurityRecommendation(true)
                                    .codeExpirationMinutes(0)
                                    .build()
                            )
                            .addButton(
                                TemplateButton.builder()
                                    .props(
                                        TemplateButtonProps.builder()
                                            .activeFor(1)
                                            .countryCode("x")
                                            .offerCode("x")
                                            .phoneNumber("x")
                                            .quickReplyType("x")
                                            .text("text")
                                            .url("url")
                                            .urlType("x")
                                            .addVariable(
                                                TemplateVariable.builder()
                                                    .name("x")
                                                    .props(
                                                        TemplateVariableProps.builder()
                                                            .mediaType("x")
                                                            .sample("x")
                                                            .url("x")
                                                            .variableType("x")
                                                            .alt("alt")
                                                            .regex("regex")
                                                            .shortUrl("shortUrl")
                                                            .build()
                                                    )
                                                    .type("x")
                                                    .id(0)
                                                    .build()
                                            )
                                            .autofillText("autofillText")
                                            .otpType("otpType")
                                            .packageName("packageName")
                                            .signatureHash("signatureHash")
                                            .build()
                                    )
                                    .type("x")
                                    .id(0)
                                    .build()
                            )
                            .definitionVersion("1.0")
                            .footer(
                                TemplateFooter.builder()
                                    .template("P")
                                    .type("type")
                                    .addVariable(
                                        TemplateVariable.builder()
                                            .name("x")
                                            .props(
                                                TemplateVariableProps.builder()
                                                    .mediaType("x")
                                                    .sample("x")
                                                    .url("x")
                                                    .variableType("x")
                                                    .alt("alt")
                                                    .regex("regex")
                                                    .shortUrl("shortUrl")
                                                    .build()
                                            )
                                            .type("x")
                                            .id(0)
                                            .build()
                                    )
                                    .build()
                            )
                            .header(
                                TemplateHeader.builder()
                                    .template("template")
                                    .exampleUrl("example_url")
                                    .location(
                                        TemplateHeaderLocation.builder()
                                            .address("x")
                                            .latitude("x")
                                            .longitude("x")
                                            .name("x")
                                            .build()
                                    )
                                    .staticResource(true)
                                    .type("type")
                                    .addVariable(
                                        TemplateVariable.builder()
                                            .name("x")
                                            .props(
                                                TemplateVariableProps.builder()
                                                    .mediaType("x")
                                                    .sample("x")
                                                    .url("x")
                                                    .variableType("x")
                                                    .alt("alt")
                                                    .regex("regex")
                                                    .shortUrl("shortUrl")
                                                    .build()
                                            )
                                            .type("x")
                                            .id(0)
                                            .build()
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .language("en_US")
                    .name("Welcome Message")
                    .submitForReview(false)
                    .build()
            )

        val apiResponseTemplate = apiResponseTemplateFuture.get()
        apiResponseTemplate.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = SentOkHttpClientAsync.builder().apiKey("My API Key").build()
        val templateServiceAsync = client.templates()

        val apiResponseTemplateFuture =
            templateServiceAsync.retrieve(
                TemplateRetrieveParams.builder()
                    .id("7ba7b820-9dad-11d1-80b4-00c04fd430c8")
                    .version(0)
                    .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val apiResponseTemplate = apiResponseTemplateFuture.get()
        apiResponseTemplate.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = SentOkHttpClientAsync.builder().apiKey("My API Key").build()
        val templateServiceAsync = client.templates()

        val apiResponseTemplateFuture =
            templateServiceAsync.update(
                TemplateUpdateParams.builder()
                    .id("7ba7b820-9dad-11d1-80b4-00c04fd430c8")
                    .idempotencyKey("req_abc123_retry1")
                    .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .sandbox(false)
                    .category("MARKETING")
                    .channelDefinitions(
                        TemplateUpdateParams.ChannelDefinitions.builder()
                            .putAdditionalProperty("foo", JsonValue.from(mapOf<String, Any>()))
                            .build()
                    )
                    .definition(
                        TemplateDefinition.builder()
                            .body(
                                TemplateBody.builder()
                                    .mms(
                                        TemplateMmsBodyContent.builder()
                                            .template("template")
                                            .type("type")
                                            .addVariable(
                                                TemplateVariable.builder()
                                                    .name("x")
                                                    .props(
                                                        TemplateVariableProps.builder()
                                                            .mediaType("x")
                                                            .sample("x")
                                                            .url("x")
                                                            .variableType("x")
                                                            .alt("alt")
                                                            .regex("regex")
                                                            .shortUrl("shortUrl")
                                                            .build()
                                                    )
                                                    .type("x")
                                                    .id(0)
                                                    .build()
                                            )
                                            .addMedia(
                                                TemplateMediaItem.builder()
                                                    .mediaType("mediaType")
                                                    .url("url")
                                                    .build()
                                            )
                                            .subject("subject")
                                            .build()
                                    )
                                    .multiChannel(
                                        TemplateBodyContent.builder()
                                            .template("template")
                                            .type("type")
                                            .addVariable(
                                                TemplateVariable.builder()
                                                    .name("x")
                                                    .props(
                                                        TemplateVariableProps.builder()
                                                            .mediaType("x")
                                                            .sample("x")
                                                            .url("x")
                                                            .variableType("x")
                                                            .alt("alt")
                                                            .regex("regex")
                                                            .shortUrl("shortUrl")
                                                            .build()
                                                    )
                                                    .type("x")
                                                    .id(0)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .rcs(
                                        TemplateBodyContent.builder()
                                            .template("template")
                                            .type("type")
                                            .addVariable(
                                                TemplateVariable.builder()
                                                    .name("x")
                                                    .props(
                                                        TemplateVariableProps.builder()
                                                            .mediaType("x")
                                                            .sample("x")
                                                            .url("x")
                                                            .variableType("x")
                                                            .alt("alt")
                                                            .regex("regex")
                                                            .shortUrl("shortUrl")
                                                            .build()
                                                    )
                                                    .type("x")
                                                    .id(0)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .sms(
                                        TemplateBodyContent.builder()
                                            .template("template")
                                            .type("type")
                                            .addVariable(
                                                TemplateVariable.builder()
                                                    .name("x")
                                                    .props(
                                                        TemplateVariableProps.builder()
                                                            .mediaType("x")
                                                            .sample("x")
                                                            .url("x")
                                                            .variableType("x")
                                                            .alt("alt")
                                                            .regex("regex")
                                                            .shortUrl("shortUrl")
                                                            .build()
                                                    )
                                                    .type("x")
                                                    .id(0)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .whatsapp(
                                        TemplateBodyContent.builder()
                                            .template("template")
                                            .type("type")
                                            .addVariable(
                                                TemplateVariable.builder()
                                                    .name("x")
                                                    .props(
                                                        TemplateVariableProps.builder()
                                                            .mediaType("x")
                                                            .sample("x")
                                                            .url("x")
                                                            .variableType("x")
                                                            .alt("alt")
                                                            .regex("regex")
                                                            .shortUrl("shortUrl")
                                                            .build()
                                                    )
                                                    .type("x")
                                                    .id(0)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .build()
                            )
                            .authenticationConfig(
                                AuthenticationConfig.builder()
                                    .addSecurityRecommendation(true)
                                    .codeExpirationMinutes(0)
                                    .build()
                            )
                            .addButton(
                                TemplateButton.builder()
                                    .props(
                                        TemplateButtonProps.builder()
                                            .activeFor(1)
                                            .countryCode("x")
                                            .offerCode("x")
                                            .phoneNumber("x")
                                            .quickReplyType("x")
                                            .text("text")
                                            .url("url")
                                            .urlType("x")
                                            .addVariable(
                                                TemplateVariable.builder()
                                                    .name("x")
                                                    .props(
                                                        TemplateVariableProps.builder()
                                                            .mediaType("x")
                                                            .sample("x")
                                                            .url("x")
                                                            .variableType("x")
                                                            .alt("alt")
                                                            .regex("regex")
                                                            .shortUrl("shortUrl")
                                                            .build()
                                                    )
                                                    .type("x")
                                                    .id(0)
                                                    .build()
                                            )
                                            .autofillText("autofillText")
                                            .otpType("otpType")
                                            .packageName("packageName")
                                            .signatureHash("signatureHash")
                                            .build()
                                    )
                                    .type("x")
                                    .id(0)
                                    .build()
                            )
                            .definitionVersion("definitionVersion")
                            .footer(
                                TemplateFooter.builder()
                                    .template("P")
                                    .type("type")
                                    .addVariable(
                                        TemplateVariable.builder()
                                            .name("x")
                                            .props(
                                                TemplateVariableProps.builder()
                                                    .mediaType("x")
                                                    .sample("x")
                                                    .url("x")
                                                    .variableType("x")
                                                    .alt("alt")
                                                    .regex("regex")
                                                    .shortUrl("shortUrl")
                                                    .build()
                                            )
                                            .type("x")
                                            .id(0)
                                            .build()
                                    )
                                    .build()
                            )
                            .header(
                                TemplateHeader.builder()
                                    .template("template")
                                    .exampleUrl("example_url")
                                    .location(
                                        TemplateHeaderLocation.builder()
                                            .address("x")
                                            .latitude("x")
                                            .longitude("x")
                                            .name("x")
                                            .build()
                                    )
                                    .staticResource(true)
                                    .type("type")
                                    .addVariable(
                                        TemplateVariable.builder()
                                            .name("x")
                                            .props(
                                                TemplateVariableProps.builder()
                                                    .mediaType("x")
                                                    .sample("x")
                                                    .url("x")
                                                    .variableType("x")
                                                    .alt("alt")
                                                    .regex("regex")
                                                    .shortUrl("shortUrl")
                                                    .build()
                                            )
                                            .type("x")
                                            .id(0)
                                            .build()
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .language(null)
                    .name("Updated Welcome Message")
                    .submitForReview(false)
                    .build()
            )

        val apiResponseTemplate = apiResponseTemplateFuture.get()
        apiResponseTemplate.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = SentOkHttpClientAsync.builder().apiKey("My API Key").build()
        val templateServiceAsync = client.templates()

        val pageFuture = templateServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = SentOkHttpClientAsync.builder().apiKey("My API Key").build()
        val templateServiceAsync = client.templates()

        val future =
            templateServiceAsync.delete(
                TemplateDeleteParams.builder()
                    .id("7ba7b820-9dad-11d1-80b4-00c04fd430c8")
                    .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .sandbox(false)
                    .deleteFromMeta(false)
                    .build()
            )

        val response = future.get()
    }
}
