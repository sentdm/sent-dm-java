// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.JsonValue
import dm.sent.core.jsonMapper
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TemplateTest {

    @Test
    fun create() {
        val template =
            Template.builder()
                .customerId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .autoReplyAction("auto_reply_action")
                .autoReplyChannel("auto_reply_channel")
                .autoReplyNumberType("auto_reply_number_type")
                .autoReplySender("auto_reply_sender")
                .category("category")
                .channelDefinitions(
                    Template.ChannelDefinitions.builder()
                        .putAdditionalProperty(
                            "foo",
                            JsonValue.from(
                                mapOf(
                                    "body" to
                                        mapOf(
                                            "mms" to
                                                mapOf(
                                                    "template" to "template",
                                                    "type" to "type",
                                                    "variables" to
                                                        listOf(
                                                            mapOf(
                                                                "name" to "x",
                                                                "props" to
                                                                    mapOf(
                                                                        "mediaType" to "x",
                                                                        "sample" to "x",
                                                                        "url" to "x",
                                                                        "variableType" to "x",
                                                                        "alt" to "alt",
                                                                        "regex" to "regex",
                                                                        "shortUrl" to "shortUrl",
                                                                    ),
                                                                "type" to "x",
                                                                "id" to 0,
                                                            )
                                                        ),
                                                    "media" to
                                                        listOf(
                                                            mapOf(
                                                                "mediaType" to "mediaType",
                                                                "url" to "url",
                                                            )
                                                        ),
                                                    "subject" to "subject",
                                                ),
                                            "multiChannel" to
                                                mapOf(
                                                    "template" to "template",
                                                    "type" to "type",
                                                    "variables" to
                                                        listOf(
                                                            mapOf(
                                                                "name" to "x",
                                                                "props" to
                                                                    mapOf(
                                                                        "mediaType" to "x",
                                                                        "sample" to "x",
                                                                        "url" to "x",
                                                                        "variableType" to "x",
                                                                        "alt" to "alt",
                                                                        "regex" to "regex",
                                                                        "shortUrl" to "shortUrl",
                                                                    ),
                                                                "type" to "x",
                                                                "id" to 0,
                                                            )
                                                        ),
                                                ),
                                            "rcs" to
                                                mapOf(
                                                    "template" to "template",
                                                    "type" to "type",
                                                    "variables" to
                                                        listOf(
                                                            mapOf(
                                                                "name" to "x",
                                                                "props" to
                                                                    mapOf(
                                                                        "mediaType" to "x",
                                                                        "sample" to "x",
                                                                        "url" to "x",
                                                                        "variableType" to "x",
                                                                        "alt" to "alt",
                                                                        "regex" to "regex",
                                                                        "shortUrl" to "shortUrl",
                                                                    ),
                                                                "type" to "x",
                                                                "id" to 0,
                                                            )
                                                        ),
                                                ),
                                            "sms" to
                                                mapOf(
                                                    "template" to "template",
                                                    "type" to "type",
                                                    "variables" to
                                                        listOf(
                                                            mapOf(
                                                                "name" to "x",
                                                                "props" to
                                                                    mapOf(
                                                                        "mediaType" to "x",
                                                                        "sample" to "x",
                                                                        "url" to "x",
                                                                        "variableType" to "x",
                                                                        "alt" to "alt",
                                                                        "regex" to "regex",
                                                                        "shortUrl" to "shortUrl",
                                                                    ),
                                                                "type" to "x",
                                                                "id" to 0,
                                                            )
                                                        ),
                                                ),
                                            "whatsapp" to
                                                mapOf(
                                                    "template" to "template",
                                                    "type" to "type",
                                                    "variables" to
                                                        listOf(
                                                            mapOf(
                                                                "name" to "x",
                                                                "props" to
                                                                    mapOf(
                                                                        "mediaType" to "x",
                                                                        "sample" to "x",
                                                                        "url" to "x",
                                                                        "variableType" to "x",
                                                                        "alt" to "alt",
                                                                        "regex" to "regex",
                                                                        "shortUrl" to "shortUrl",
                                                                    ),
                                                                "type" to "x",
                                                                "id" to 0,
                                                            )
                                                        ),
                                                ),
                                        ),
                                    "authenticationConfig" to
                                        mapOf(
                                            "addSecurityRecommendation" to true,
                                            "codeExpirationMinutes" to 0,
                                        ),
                                    "buttons" to
                                        listOf(
                                            mapOf(
                                                "props" to
                                                    mapOf(
                                                        "activeFor" to 1,
                                                        "countryCode" to "x",
                                                        "offerCode" to "x",
                                                        "phoneNumber" to "x",
                                                        "quickReplyType" to "x",
                                                        "text" to "text",
                                                        "url" to "url",
                                                        "urlType" to "x",
                                                        "variables" to
                                                            listOf(
                                                                mapOf(
                                                                    "name" to "x",
                                                                    "props" to
                                                                        mapOf(
                                                                            "mediaType" to "x",
                                                                            "sample" to "x",
                                                                            "url" to "x",
                                                                            "variableType" to "x",
                                                                            "alt" to "alt",
                                                                            "regex" to "regex",
                                                                            "shortUrl" to "shortUrl",
                                                                        ),
                                                                    "type" to "x",
                                                                    "id" to 0,
                                                                )
                                                            ),
                                                        "autofillText" to "autofillText",
                                                        "otpType" to "otpType",
                                                        "packageName" to "packageName",
                                                        "signatureHash" to "signatureHash",
                                                    ),
                                                "type" to "x",
                                                "id" to 0,
                                            )
                                        ),
                                    "definitionVersion" to "definitionVersion",
                                    "footer" to
                                        mapOf(
                                            "template" to "P",
                                            "type" to "type",
                                            "variables" to
                                                listOf(
                                                    mapOf(
                                                        "name" to "x",
                                                        "props" to
                                                            mapOf(
                                                                "mediaType" to "x",
                                                                "sample" to "x",
                                                                "url" to "x",
                                                                "variableType" to "x",
                                                                "alt" to "alt",
                                                                "regex" to "regex",
                                                                "shortUrl" to "shortUrl",
                                                            ),
                                                        "type" to "x",
                                                        "id" to 0,
                                                    )
                                                ),
                                        ),
                                    "header" to
                                        mapOf(
                                            "template" to "template",
                                            "example_url" to "example_url",
                                            "location" to
                                                mapOf(
                                                    "address" to "x",
                                                    "latitude" to "x",
                                                    "longitude" to "x",
                                                    "name" to "x",
                                                ),
                                            "static_resource" to true,
                                            "type" to "type",
                                            "variables" to
                                                listOf(
                                                    mapOf(
                                                        "name" to "x",
                                                        "props" to
                                                            mapOf(
                                                                "mediaType" to "x",
                                                                "sample" to "x",
                                                                "url" to "x",
                                                                "variableType" to "x",
                                                                "alt" to "alt",
                                                                "regex" to "regex",
                                                                "shortUrl" to "shortUrl",
                                                            ),
                                                        "type" to "x",
                                                        "id" to 0,
                                                    )
                                                ),
                                        ),
                                )
                            ),
                        )
                        .build()
                )
                .addChannel("string")
                .contentFormat("content_format")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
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
                .isPublished(true)
                .language("language")
                .name("name")
                .pending(
                    Template.Pending.builder()
                        .channelDefinitions(
                            Template.Pending.ChannelDefinitions.builder()
                                .putAdditionalProperty(
                                    "foo",
                                    JsonValue.from(
                                        mapOf(
                                            "body" to
                                                mapOf(
                                                    "mms" to
                                                        mapOf(
                                                            "template" to "template",
                                                            "type" to "type",
                                                            "variables" to
                                                                listOf(
                                                                    mapOf(
                                                                        "name" to "x",
                                                                        "props" to
                                                                            mapOf(
                                                                                "mediaType" to "x",
                                                                                "sample" to "x",
                                                                                "url" to "x",
                                                                                "variableType" to
                                                                                    "x",
                                                                                "alt" to "alt",
                                                                                "regex" to "regex",
                                                                                "shortUrl" to
                                                                                    "shortUrl",
                                                                            ),
                                                                        "type" to "x",
                                                                        "id" to 0,
                                                                    )
                                                                ),
                                                            "media" to
                                                                listOf(
                                                                    mapOf(
                                                                        "mediaType" to "mediaType",
                                                                        "url" to "url",
                                                                    )
                                                                ),
                                                            "subject" to "subject",
                                                        ),
                                                    "multiChannel" to
                                                        mapOf(
                                                            "template" to "template",
                                                            "type" to "type",
                                                            "variables" to
                                                                listOf(
                                                                    mapOf(
                                                                        "name" to "x",
                                                                        "props" to
                                                                            mapOf(
                                                                                "mediaType" to "x",
                                                                                "sample" to "x",
                                                                                "url" to "x",
                                                                                "variableType" to
                                                                                    "x",
                                                                                "alt" to "alt",
                                                                                "regex" to "regex",
                                                                                "shortUrl" to
                                                                                    "shortUrl",
                                                                            ),
                                                                        "type" to "x",
                                                                        "id" to 0,
                                                                    )
                                                                ),
                                                        ),
                                                    "rcs" to
                                                        mapOf(
                                                            "template" to "template",
                                                            "type" to "type",
                                                            "variables" to
                                                                listOf(
                                                                    mapOf(
                                                                        "name" to "x",
                                                                        "props" to
                                                                            mapOf(
                                                                                "mediaType" to "x",
                                                                                "sample" to "x",
                                                                                "url" to "x",
                                                                                "variableType" to
                                                                                    "x",
                                                                                "alt" to "alt",
                                                                                "regex" to "regex",
                                                                                "shortUrl" to
                                                                                    "shortUrl",
                                                                            ),
                                                                        "type" to "x",
                                                                        "id" to 0,
                                                                    )
                                                                ),
                                                        ),
                                                    "sms" to
                                                        mapOf(
                                                            "template" to "template",
                                                            "type" to "type",
                                                            "variables" to
                                                                listOf(
                                                                    mapOf(
                                                                        "name" to "x",
                                                                        "props" to
                                                                            mapOf(
                                                                                "mediaType" to "x",
                                                                                "sample" to "x",
                                                                                "url" to "x",
                                                                                "variableType" to
                                                                                    "x",
                                                                                "alt" to "alt",
                                                                                "regex" to "regex",
                                                                                "shortUrl" to
                                                                                    "shortUrl",
                                                                            ),
                                                                        "type" to "x",
                                                                        "id" to 0,
                                                                    )
                                                                ),
                                                        ),
                                                    "whatsapp" to
                                                        mapOf(
                                                            "template" to "template",
                                                            "type" to "type",
                                                            "variables" to
                                                                listOf(
                                                                    mapOf(
                                                                        "name" to "x",
                                                                        "props" to
                                                                            mapOf(
                                                                                "mediaType" to "x",
                                                                                "sample" to "x",
                                                                                "url" to "x",
                                                                                "variableType" to
                                                                                    "x",
                                                                                "alt" to "alt",
                                                                                "regex" to "regex",
                                                                                "shortUrl" to
                                                                                    "shortUrl",
                                                                            ),
                                                                        "type" to "x",
                                                                        "id" to 0,
                                                                    )
                                                                ),
                                                        ),
                                                ),
                                            "authenticationConfig" to
                                                mapOf(
                                                    "addSecurityRecommendation" to true,
                                                    "codeExpirationMinutes" to 0,
                                                ),
                                            "buttons" to
                                                listOf(
                                                    mapOf(
                                                        "props" to
                                                            mapOf(
                                                                "activeFor" to 1,
                                                                "countryCode" to "x",
                                                                "offerCode" to "x",
                                                                "phoneNumber" to "x",
                                                                "quickReplyType" to "x",
                                                                "text" to "text",
                                                                "url" to "url",
                                                                "urlType" to "x",
                                                                "variables" to
                                                                    listOf(
                                                                        mapOf(
                                                                            "name" to "x",
                                                                            "props" to
                                                                                mapOf(
                                                                                    "mediaType" to
                                                                                        "x",
                                                                                    "sample" to "x",
                                                                                    "url" to "x",
                                                                                    "variableType" to
                                                                                        "x",
                                                                                    "alt" to "alt",
                                                                                    "regex" to
                                                                                        "regex",
                                                                                    "shortUrl" to
                                                                                        "shortUrl",
                                                                                ),
                                                                            "type" to "x",
                                                                            "id" to 0,
                                                                        )
                                                                    ),
                                                                "autofillText" to "autofillText",
                                                                "otpType" to "otpType",
                                                                "packageName" to "packageName",
                                                                "signatureHash" to "signatureHash",
                                                            ),
                                                        "type" to "x",
                                                        "id" to 0,
                                                    )
                                                ),
                                            "definitionVersion" to "definitionVersion",
                                            "footer" to
                                                mapOf(
                                                    "template" to "P",
                                                    "type" to "type",
                                                    "variables" to
                                                        listOf(
                                                            mapOf(
                                                                "name" to "x",
                                                                "props" to
                                                                    mapOf(
                                                                        "mediaType" to "x",
                                                                        "sample" to "x",
                                                                        "url" to "x",
                                                                        "variableType" to "x",
                                                                        "alt" to "alt",
                                                                        "regex" to "regex",
                                                                        "shortUrl" to "shortUrl",
                                                                    ),
                                                                "type" to "x",
                                                                "id" to 0,
                                                            )
                                                        ),
                                                ),
                                            "header" to
                                                mapOf(
                                                    "template" to "template",
                                                    "example_url" to "example_url",
                                                    "location" to
                                                        mapOf(
                                                            "address" to "x",
                                                            "latitude" to "x",
                                                            "longitude" to "x",
                                                            "name" to "x",
                                                        ),
                                                    "static_resource" to true,
                                                    "type" to "type",
                                                    "variables" to
                                                        listOf(
                                                            mapOf(
                                                                "name" to "x",
                                                                "props" to
                                                                    mapOf(
                                                                        "mediaType" to "x",
                                                                        "sample" to "x",
                                                                        "url" to "x",
                                                                        "variableType" to "x",
                                                                        "alt" to "alt",
                                                                        "regex" to "regex",
                                                                        "shortUrl" to "shortUrl",
                                                                    ),
                                                                "type" to "x",
                                                                "id" to 0,
                                                            )
                                                        ),
                                                ),
                                        )
                                    ),
                                )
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
                        .reason("reason")
                        .status("status")
                        .version(0)
                        .build()
                )
                .slug("slug")
                .status("status")
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .addVariable("string")
                .version(0)
                .build()

        assertThat(template.customerId()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(template.id()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(template.autoReplyAction()).contains("auto_reply_action")
        assertThat(template.autoReplyChannel()).contains("auto_reply_channel")
        assertThat(template.autoReplyNumberType()).contains("auto_reply_number_type")
        assertThat(template.autoReplySender()).contains("auto_reply_sender")
        assertThat(template.category()).contains("category")
        assertThat(template.channelDefinitions())
            .contains(
                Template.ChannelDefinitions.builder()
                    .putAdditionalProperty(
                        "foo",
                        JsonValue.from(
                            mapOf(
                                "body" to
                                    mapOf(
                                        "mms" to
                                            mapOf(
                                                "template" to "template",
                                                "type" to "type",
                                                "variables" to
                                                    listOf(
                                                        mapOf(
                                                            "name" to "x",
                                                            "props" to
                                                                mapOf(
                                                                    "mediaType" to "x",
                                                                    "sample" to "x",
                                                                    "url" to "x",
                                                                    "variableType" to "x",
                                                                    "alt" to "alt",
                                                                    "regex" to "regex",
                                                                    "shortUrl" to "shortUrl",
                                                                ),
                                                            "type" to "x",
                                                            "id" to 0,
                                                        )
                                                    ),
                                                "media" to
                                                    listOf(
                                                        mapOf(
                                                            "mediaType" to "mediaType",
                                                            "url" to "url",
                                                        )
                                                    ),
                                                "subject" to "subject",
                                            ),
                                        "multiChannel" to
                                            mapOf(
                                                "template" to "template",
                                                "type" to "type",
                                                "variables" to
                                                    listOf(
                                                        mapOf(
                                                            "name" to "x",
                                                            "props" to
                                                                mapOf(
                                                                    "mediaType" to "x",
                                                                    "sample" to "x",
                                                                    "url" to "x",
                                                                    "variableType" to "x",
                                                                    "alt" to "alt",
                                                                    "regex" to "regex",
                                                                    "shortUrl" to "shortUrl",
                                                                ),
                                                            "type" to "x",
                                                            "id" to 0,
                                                        )
                                                    ),
                                            ),
                                        "rcs" to
                                            mapOf(
                                                "template" to "template",
                                                "type" to "type",
                                                "variables" to
                                                    listOf(
                                                        mapOf(
                                                            "name" to "x",
                                                            "props" to
                                                                mapOf(
                                                                    "mediaType" to "x",
                                                                    "sample" to "x",
                                                                    "url" to "x",
                                                                    "variableType" to "x",
                                                                    "alt" to "alt",
                                                                    "regex" to "regex",
                                                                    "shortUrl" to "shortUrl",
                                                                ),
                                                            "type" to "x",
                                                            "id" to 0,
                                                        )
                                                    ),
                                            ),
                                        "sms" to
                                            mapOf(
                                                "template" to "template",
                                                "type" to "type",
                                                "variables" to
                                                    listOf(
                                                        mapOf(
                                                            "name" to "x",
                                                            "props" to
                                                                mapOf(
                                                                    "mediaType" to "x",
                                                                    "sample" to "x",
                                                                    "url" to "x",
                                                                    "variableType" to "x",
                                                                    "alt" to "alt",
                                                                    "regex" to "regex",
                                                                    "shortUrl" to "shortUrl",
                                                                ),
                                                            "type" to "x",
                                                            "id" to 0,
                                                        )
                                                    ),
                                            ),
                                        "whatsapp" to
                                            mapOf(
                                                "template" to "template",
                                                "type" to "type",
                                                "variables" to
                                                    listOf(
                                                        mapOf(
                                                            "name" to "x",
                                                            "props" to
                                                                mapOf(
                                                                    "mediaType" to "x",
                                                                    "sample" to "x",
                                                                    "url" to "x",
                                                                    "variableType" to "x",
                                                                    "alt" to "alt",
                                                                    "regex" to "regex",
                                                                    "shortUrl" to "shortUrl",
                                                                ),
                                                            "type" to "x",
                                                            "id" to 0,
                                                        )
                                                    ),
                                            ),
                                    ),
                                "authenticationConfig" to
                                    mapOf(
                                        "addSecurityRecommendation" to true,
                                        "codeExpirationMinutes" to 0,
                                    ),
                                "buttons" to
                                    listOf(
                                        mapOf(
                                            "props" to
                                                mapOf(
                                                    "activeFor" to 1,
                                                    "countryCode" to "x",
                                                    "offerCode" to "x",
                                                    "phoneNumber" to "x",
                                                    "quickReplyType" to "x",
                                                    "text" to "text",
                                                    "url" to "url",
                                                    "urlType" to "x",
                                                    "variables" to
                                                        listOf(
                                                            mapOf(
                                                                "name" to "x",
                                                                "props" to
                                                                    mapOf(
                                                                        "mediaType" to "x",
                                                                        "sample" to "x",
                                                                        "url" to "x",
                                                                        "variableType" to "x",
                                                                        "alt" to "alt",
                                                                        "regex" to "regex",
                                                                        "shortUrl" to "shortUrl",
                                                                    ),
                                                                "type" to "x",
                                                                "id" to 0,
                                                            )
                                                        ),
                                                    "autofillText" to "autofillText",
                                                    "otpType" to "otpType",
                                                    "packageName" to "packageName",
                                                    "signatureHash" to "signatureHash",
                                                ),
                                            "type" to "x",
                                            "id" to 0,
                                        )
                                    ),
                                "definitionVersion" to "definitionVersion",
                                "footer" to
                                    mapOf(
                                        "template" to "P",
                                        "type" to "type",
                                        "variables" to
                                            listOf(
                                                mapOf(
                                                    "name" to "x",
                                                    "props" to
                                                        mapOf(
                                                            "mediaType" to "x",
                                                            "sample" to "x",
                                                            "url" to "x",
                                                            "variableType" to "x",
                                                            "alt" to "alt",
                                                            "regex" to "regex",
                                                            "shortUrl" to "shortUrl",
                                                        ),
                                                    "type" to "x",
                                                    "id" to 0,
                                                )
                                            ),
                                    ),
                                "header" to
                                    mapOf(
                                        "template" to "template",
                                        "example_url" to "example_url",
                                        "location" to
                                            mapOf(
                                                "address" to "x",
                                                "latitude" to "x",
                                                "longitude" to "x",
                                                "name" to "x",
                                            ),
                                        "static_resource" to true,
                                        "type" to "type",
                                        "variables" to
                                            listOf(
                                                mapOf(
                                                    "name" to "x",
                                                    "props" to
                                                        mapOf(
                                                            "mediaType" to "x",
                                                            "sample" to "x",
                                                            "url" to "x",
                                                            "variableType" to "x",
                                                            "alt" to "alt",
                                                            "regex" to "regex",
                                                            "shortUrl" to "shortUrl",
                                                        ),
                                                    "type" to "x",
                                                    "id" to 0,
                                                )
                                            ),
                                    ),
                            )
                        ),
                    )
                    .build()
            )
        assertThat(template.channels().getOrNull()).containsExactly("string")
        assertThat(template.contentFormat()).contains("content_format")
        assertThat(template.createdAt()).contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(template.definition())
            .contains(
                Template.Definition.ofTemplate(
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
            )
        assertThat(template.isPublished()).contains(true)
        assertThat(template.language()).contains("language")
        assertThat(template.name()).contains("name")
        assertThat(template.pending())
            .contains(
                Template.Pending.builder()
                    .channelDefinitions(
                        Template.Pending.ChannelDefinitions.builder()
                            .putAdditionalProperty(
                                "foo",
                                JsonValue.from(
                                    mapOf(
                                        "body" to
                                            mapOf(
                                                "mms" to
                                                    mapOf(
                                                        "template" to "template",
                                                        "type" to "type",
                                                        "variables" to
                                                            listOf(
                                                                mapOf(
                                                                    "name" to "x",
                                                                    "props" to
                                                                        mapOf(
                                                                            "mediaType" to "x",
                                                                            "sample" to "x",
                                                                            "url" to "x",
                                                                            "variableType" to "x",
                                                                            "alt" to "alt",
                                                                            "regex" to "regex",
                                                                            "shortUrl" to "shortUrl",
                                                                        ),
                                                                    "type" to "x",
                                                                    "id" to 0,
                                                                )
                                                            ),
                                                        "media" to
                                                            listOf(
                                                                mapOf(
                                                                    "mediaType" to "mediaType",
                                                                    "url" to "url",
                                                                )
                                                            ),
                                                        "subject" to "subject",
                                                    ),
                                                "multiChannel" to
                                                    mapOf(
                                                        "template" to "template",
                                                        "type" to "type",
                                                        "variables" to
                                                            listOf(
                                                                mapOf(
                                                                    "name" to "x",
                                                                    "props" to
                                                                        mapOf(
                                                                            "mediaType" to "x",
                                                                            "sample" to "x",
                                                                            "url" to "x",
                                                                            "variableType" to "x",
                                                                            "alt" to "alt",
                                                                            "regex" to "regex",
                                                                            "shortUrl" to "shortUrl",
                                                                        ),
                                                                    "type" to "x",
                                                                    "id" to 0,
                                                                )
                                                            ),
                                                    ),
                                                "rcs" to
                                                    mapOf(
                                                        "template" to "template",
                                                        "type" to "type",
                                                        "variables" to
                                                            listOf(
                                                                mapOf(
                                                                    "name" to "x",
                                                                    "props" to
                                                                        mapOf(
                                                                            "mediaType" to "x",
                                                                            "sample" to "x",
                                                                            "url" to "x",
                                                                            "variableType" to "x",
                                                                            "alt" to "alt",
                                                                            "regex" to "regex",
                                                                            "shortUrl" to "shortUrl",
                                                                        ),
                                                                    "type" to "x",
                                                                    "id" to 0,
                                                                )
                                                            ),
                                                    ),
                                                "sms" to
                                                    mapOf(
                                                        "template" to "template",
                                                        "type" to "type",
                                                        "variables" to
                                                            listOf(
                                                                mapOf(
                                                                    "name" to "x",
                                                                    "props" to
                                                                        mapOf(
                                                                            "mediaType" to "x",
                                                                            "sample" to "x",
                                                                            "url" to "x",
                                                                            "variableType" to "x",
                                                                            "alt" to "alt",
                                                                            "regex" to "regex",
                                                                            "shortUrl" to "shortUrl",
                                                                        ),
                                                                    "type" to "x",
                                                                    "id" to 0,
                                                                )
                                                            ),
                                                    ),
                                                "whatsapp" to
                                                    mapOf(
                                                        "template" to "template",
                                                        "type" to "type",
                                                        "variables" to
                                                            listOf(
                                                                mapOf(
                                                                    "name" to "x",
                                                                    "props" to
                                                                        mapOf(
                                                                            "mediaType" to "x",
                                                                            "sample" to "x",
                                                                            "url" to "x",
                                                                            "variableType" to "x",
                                                                            "alt" to "alt",
                                                                            "regex" to "regex",
                                                                            "shortUrl" to "shortUrl",
                                                                        ),
                                                                    "type" to "x",
                                                                    "id" to 0,
                                                                )
                                                            ),
                                                    ),
                                            ),
                                        "authenticationConfig" to
                                            mapOf(
                                                "addSecurityRecommendation" to true,
                                                "codeExpirationMinutes" to 0,
                                            ),
                                        "buttons" to
                                            listOf(
                                                mapOf(
                                                    "props" to
                                                        mapOf(
                                                            "activeFor" to 1,
                                                            "countryCode" to "x",
                                                            "offerCode" to "x",
                                                            "phoneNumber" to "x",
                                                            "quickReplyType" to "x",
                                                            "text" to "text",
                                                            "url" to "url",
                                                            "urlType" to "x",
                                                            "variables" to
                                                                listOf(
                                                                    mapOf(
                                                                        "name" to "x",
                                                                        "props" to
                                                                            mapOf(
                                                                                "mediaType" to "x",
                                                                                "sample" to "x",
                                                                                "url" to "x",
                                                                                "variableType" to
                                                                                    "x",
                                                                                "alt" to "alt",
                                                                                "regex" to "regex",
                                                                                "shortUrl" to
                                                                                    "shortUrl",
                                                                            ),
                                                                        "type" to "x",
                                                                        "id" to 0,
                                                                    )
                                                                ),
                                                            "autofillText" to "autofillText",
                                                            "otpType" to "otpType",
                                                            "packageName" to "packageName",
                                                            "signatureHash" to "signatureHash",
                                                        ),
                                                    "type" to "x",
                                                    "id" to 0,
                                                )
                                            ),
                                        "definitionVersion" to "definitionVersion",
                                        "footer" to
                                            mapOf(
                                                "template" to "P",
                                                "type" to "type",
                                                "variables" to
                                                    listOf(
                                                        mapOf(
                                                            "name" to "x",
                                                            "props" to
                                                                mapOf(
                                                                    "mediaType" to "x",
                                                                    "sample" to "x",
                                                                    "url" to "x",
                                                                    "variableType" to "x",
                                                                    "alt" to "alt",
                                                                    "regex" to "regex",
                                                                    "shortUrl" to "shortUrl",
                                                                ),
                                                            "type" to "x",
                                                            "id" to 0,
                                                        )
                                                    ),
                                            ),
                                        "header" to
                                            mapOf(
                                                "template" to "template",
                                                "example_url" to "example_url",
                                                "location" to
                                                    mapOf(
                                                        "address" to "x",
                                                        "latitude" to "x",
                                                        "longitude" to "x",
                                                        "name" to "x",
                                                    ),
                                                "static_resource" to true,
                                                "type" to "type",
                                                "variables" to
                                                    listOf(
                                                        mapOf(
                                                            "name" to "x",
                                                            "props" to
                                                                mapOf(
                                                                    "mediaType" to "x",
                                                                    "sample" to "x",
                                                                    "url" to "x",
                                                                    "variableType" to "x",
                                                                    "alt" to "alt",
                                                                    "regex" to "regex",
                                                                    "shortUrl" to "shortUrl",
                                                                ),
                                                            "type" to "x",
                                                            "id" to 0,
                                                        )
                                                    ),
                                            ),
                                    )
                                ),
                            )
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
                    .reason("reason")
                    .status("status")
                    .version(0)
                    .build()
            )
        assertThat(template.slug()).contains("slug")
        assertThat(template.status()).contains("status")
        assertThat(template.updatedAt()).contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(template.variables().getOrNull()).containsExactly("string")
        assertThat(template.version()).contains(0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val template =
            Template.builder()
                .customerId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .autoReplyAction("auto_reply_action")
                .autoReplyChannel("auto_reply_channel")
                .autoReplyNumberType("auto_reply_number_type")
                .autoReplySender("auto_reply_sender")
                .category("category")
                .channelDefinitions(
                    Template.ChannelDefinitions.builder()
                        .putAdditionalProperty(
                            "foo",
                            JsonValue.from(
                                mapOf(
                                    "body" to
                                        mapOf(
                                            "mms" to
                                                mapOf(
                                                    "template" to "template",
                                                    "type" to "type",
                                                    "variables" to
                                                        listOf(
                                                            mapOf(
                                                                "name" to "x",
                                                                "props" to
                                                                    mapOf(
                                                                        "mediaType" to "x",
                                                                        "sample" to "x",
                                                                        "url" to "x",
                                                                        "variableType" to "x",
                                                                        "alt" to "alt",
                                                                        "regex" to "regex",
                                                                        "shortUrl" to "shortUrl",
                                                                    ),
                                                                "type" to "x",
                                                                "id" to 0,
                                                            )
                                                        ),
                                                    "media" to
                                                        listOf(
                                                            mapOf(
                                                                "mediaType" to "mediaType",
                                                                "url" to "url",
                                                            )
                                                        ),
                                                    "subject" to "subject",
                                                ),
                                            "multiChannel" to
                                                mapOf(
                                                    "template" to "template",
                                                    "type" to "type",
                                                    "variables" to
                                                        listOf(
                                                            mapOf(
                                                                "name" to "x",
                                                                "props" to
                                                                    mapOf(
                                                                        "mediaType" to "x",
                                                                        "sample" to "x",
                                                                        "url" to "x",
                                                                        "variableType" to "x",
                                                                        "alt" to "alt",
                                                                        "regex" to "regex",
                                                                        "shortUrl" to "shortUrl",
                                                                    ),
                                                                "type" to "x",
                                                                "id" to 0,
                                                            )
                                                        ),
                                                ),
                                            "rcs" to
                                                mapOf(
                                                    "template" to "template",
                                                    "type" to "type",
                                                    "variables" to
                                                        listOf(
                                                            mapOf(
                                                                "name" to "x",
                                                                "props" to
                                                                    mapOf(
                                                                        "mediaType" to "x",
                                                                        "sample" to "x",
                                                                        "url" to "x",
                                                                        "variableType" to "x",
                                                                        "alt" to "alt",
                                                                        "regex" to "regex",
                                                                        "shortUrl" to "shortUrl",
                                                                    ),
                                                                "type" to "x",
                                                                "id" to 0,
                                                            )
                                                        ),
                                                ),
                                            "sms" to
                                                mapOf(
                                                    "template" to "template",
                                                    "type" to "type",
                                                    "variables" to
                                                        listOf(
                                                            mapOf(
                                                                "name" to "x",
                                                                "props" to
                                                                    mapOf(
                                                                        "mediaType" to "x",
                                                                        "sample" to "x",
                                                                        "url" to "x",
                                                                        "variableType" to "x",
                                                                        "alt" to "alt",
                                                                        "regex" to "regex",
                                                                        "shortUrl" to "shortUrl",
                                                                    ),
                                                                "type" to "x",
                                                                "id" to 0,
                                                            )
                                                        ),
                                                ),
                                            "whatsapp" to
                                                mapOf(
                                                    "template" to "template",
                                                    "type" to "type",
                                                    "variables" to
                                                        listOf(
                                                            mapOf(
                                                                "name" to "x",
                                                                "props" to
                                                                    mapOf(
                                                                        "mediaType" to "x",
                                                                        "sample" to "x",
                                                                        "url" to "x",
                                                                        "variableType" to "x",
                                                                        "alt" to "alt",
                                                                        "regex" to "regex",
                                                                        "shortUrl" to "shortUrl",
                                                                    ),
                                                                "type" to "x",
                                                                "id" to 0,
                                                            )
                                                        ),
                                                ),
                                        ),
                                    "authenticationConfig" to
                                        mapOf(
                                            "addSecurityRecommendation" to true,
                                            "codeExpirationMinutes" to 0,
                                        ),
                                    "buttons" to
                                        listOf(
                                            mapOf(
                                                "props" to
                                                    mapOf(
                                                        "activeFor" to 1,
                                                        "countryCode" to "x",
                                                        "offerCode" to "x",
                                                        "phoneNumber" to "x",
                                                        "quickReplyType" to "x",
                                                        "text" to "text",
                                                        "url" to "url",
                                                        "urlType" to "x",
                                                        "variables" to
                                                            listOf(
                                                                mapOf(
                                                                    "name" to "x",
                                                                    "props" to
                                                                        mapOf(
                                                                            "mediaType" to "x",
                                                                            "sample" to "x",
                                                                            "url" to "x",
                                                                            "variableType" to "x",
                                                                            "alt" to "alt",
                                                                            "regex" to "regex",
                                                                            "shortUrl" to "shortUrl",
                                                                        ),
                                                                    "type" to "x",
                                                                    "id" to 0,
                                                                )
                                                            ),
                                                        "autofillText" to "autofillText",
                                                        "otpType" to "otpType",
                                                        "packageName" to "packageName",
                                                        "signatureHash" to "signatureHash",
                                                    ),
                                                "type" to "x",
                                                "id" to 0,
                                            )
                                        ),
                                    "definitionVersion" to "definitionVersion",
                                    "footer" to
                                        mapOf(
                                            "template" to "P",
                                            "type" to "type",
                                            "variables" to
                                                listOf(
                                                    mapOf(
                                                        "name" to "x",
                                                        "props" to
                                                            mapOf(
                                                                "mediaType" to "x",
                                                                "sample" to "x",
                                                                "url" to "x",
                                                                "variableType" to "x",
                                                                "alt" to "alt",
                                                                "regex" to "regex",
                                                                "shortUrl" to "shortUrl",
                                                            ),
                                                        "type" to "x",
                                                        "id" to 0,
                                                    )
                                                ),
                                        ),
                                    "header" to
                                        mapOf(
                                            "template" to "template",
                                            "example_url" to "example_url",
                                            "location" to
                                                mapOf(
                                                    "address" to "x",
                                                    "latitude" to "x",
                                                    "longitude" to "x",
                                                    "name" to "x",
                                                ),
                                            "static_resource" to true,
                                            "type" to "type",
                                            "variables" to
                                                listOf(
                                                    mapOf(
                                                        "name" to "x",
                                                        "props" to
                                                            mapOf(
                                                                "mediaType" to "x",
                                                                "sample" to "x",
                                                                "url" to "x",
                                                                "variableType" to "x",
                                                                "alt" to "alt",
                                                                "regex" to "regex",
                                                                "shortUrl" to "shortUrl",
                                                            ),
                                                        "type" to "x",
                                                        "id" to 0,
                                                    )
                                                ),
                                        ),
                                )
                            ),
                        )
                        .build()
                )
                .addChannel("string")
                .contentFormat("content_format")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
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
                .isPublished(true)
                .language("language")
                .name("name")
                .pending(
                    Template.Pending.builder()
                        .channelDefinitions(
                            Template.Pending.ChannelDefinitions.builder()
                                .putAdditionalProperty(
                                    "foo",
                                    JsonValue.from(
                                        mapOf(
                                            "body" to
                                                mapOf(
                                                    "mms" to
                                                        mapOf(
                                                            "template" to "template",
                                                            "type" to "type",
                                                            "variables" to
                                                                listOf(
                                                                    mapOf(
                                                                        "name" to "x",
                                                                        "props" to
                                                                            mapOf(
                                                                                "mediaType" to "x",
                                                                                "sample" to "x",
                                                                                "url" to "x",
                                                                                "variableType" to
                                                                                    "x",
                                                                                "alt" to "alt",
                                                                                "regex" to "regex",
                                                                                "shortUrl" to
                                                                                    "shortUrl",
                                                                            ),
                                                                        "type" to "x",
                                                                        "id" to 0,
                                                                    )
                                                                ),
                                                            "media" to
                                                                listOf(
                                                                    mapOf(
                                                                        "mediaType" to "mediaType",
                                                                        "url" to "url",
                                                                    )
                                                                ),
                                                            "subject" to "subject",
                                                        ),
                                                    "multiChannel" to
                                                        mapOf(
                                                            "template" to "template",
                                                            "type" to "type",
                                                            "variables" to
                                                                listOf(
                                                                    mapOf(
                                                                        "name" to "x",
                                                                        "props" to
                                                                            mapOf(
                                                                                "mediaType" to "x",
                                                                                "sample" to "x",
                                                                                "url" to "x",
                                                                                "variableType" to
                                                                                    "x",
                                                                                "alt" to "alt",
                                                                                "regex" to "regex",
                                                                                "shortUrl" to
                                                                                    "shortUrl",
                                                                            ),
                                                                        "type" to "x",
                                                                        "id" to 0,
                                                                    )
                                                                ),
                                                        ),
                                                    "rcs" to
                                                        mapOf(
                                                            "template" to "template",
                                                            "type" to "type",
                                                            "variables" to
                                                                listOf(
                                                                    mapOf(
                                                                        "name" to "x",
                                                                        "props" to
                                                                            mapOf(
                                                                                "mediaType" to "x",
                                                                                "sample" to "x",
                                                                                "url" to "x",
                                                                                "variableType" to
                                                                                    "x",
                                                                                "alt" to "alt",
                                                                                "regex" to "regex",
                                                                                "shortUrl" to
                                                                                    "shortUrl",
                                                                            ),
                                                                        "type" to "x",
                                                                        "id" to 0,
                                                                    )
                                                                ),
                                                        ),
                                                    "sms" to
                                                        mapOf(
                                                            "template" to "template",
                                                            "type" to "type",
                                                            "variables" to
                                                                listOf(
                                                                    mapOf(
                                                                        "name" to "x",
                                                                        "props" to
                                                                            mapOf(
                                                                                "mediaType" to "x",
                                                                                "sample" to "x",
                                                                                "url" to "x",
                                                                                "variableType" to
                                                                                    "x",
                                                                                "alt" to "alt",
                                                                                "regex" to "regex",
                                                                                "shortUrl" to
                                                                                    "shortUrl",
                                                                            ),
                                                                        "type" to "x",
                                                                        "id" to 0,
                                                                    )
                                                                ),
                                                        ),
                                                    "whatsapp" to
                                                        mapOf(
                                                            "template" to "template",
                                                            "type" to "type",
                                                            "variables" to
                                                                listOf(
                                                                    mapOf(
                                                                        "name" to "x",
                                                                        "props" to
                                                                            mapOf(
                                                                                "mediaType" to "x",
                                                                                "sample" to "x",
                                                                                "url" to "x",
                                                                                "variableType" to
                                                                                    "x",
                                                                                "alt" to "alt",
                                                                                "regex" to "regex",
                                                                                "shortUrl" to
                                                                                    "shortUrl",
                                                                            ),
                                                                        "type" to "x",
                                                                        "id" to 0,
                                                                    )
                                                                ),
                                                        ),
                                                ),
                                            "authenticationConfig" to
                                                mapOf(
                                                    "addSecurityRecommendation" to true,
                                                    "codeExpirationMinutes" to 0,
                                                ),
                                            "buttons" to
                                                listOf(
                                                    mapOf(
                                                        "props" to
                                                            mapOf(
                                                                "activeFor" to 1,
                                                                "countryCode" to "x",
                                                                "offerCode" to "x",
                                                                "phoneNumber" to "x",
                                                                "quickReplyType" to "x",
                                                                "text" to "text",
                                                                "url" to "url",
                                                                "urlType" to "x",
                                                                "variables" to
                                                                    listOf(
                                                                        mapOf(
                                                                            "name" to "x",
                                                                            "props" to
                                                                                mapOf(
                                                                                    "mediaType" to
                                                                                        "x",
                                                                                    "sample" to "x",
                                                                                    "url" to "x",
                                                                                    "variableType" to
                                                                                        "x",
                                                                                    "alt" to "alt",
                                                                                    "regex" to
                                                                                        "regex",
                                                                                    "shortUrl" to
                                                                                        "shortUrl",
                                                                                ),
                                                                            "type" to "x",
                                                                            "id" to 0,
                                                                        )
                                                                    ),
                                                                "autofillText" to "autofillText",
                                                                "otpType" to "otpType",
                                                                "packageName" to "packageName",
                                                                "signatureHash" to "signatureHash",
                                                            ),
                                                        "type" to "x",
                                                        "id" to 0,
                                                    )
                                                ),
                                            "definitionVersion" to "definitionVersion",
                                            "footer" to
                                                mapOf(
                                                    "template" to "P",
                                                    "type" to "type",
                                                    "variables" to
                                                        listOf(
                                                            mapOf(
                                                                "name" to "x",
                                                                "props" to
                                                                    mapOf(
                                                                        "mediaType" to "x",
                                                                        "sample" to "x",
                                                                        "url" to "x",
                                                                        "variableType" to "x",
                                                                        "alt" to "alt",
                                                                        "regex" to "regex",
                                                                        "shortUrl" to "shortUrl",
                                                                    ),
                                                                "type" to "x",
                                                                "id" to 0,
                                                            )
                                                        ),
                                                ),
                                            "header" to
                                                mapOf(
                                                    "template" to "template",
                                                    "example_url" to "example_url",
                                                    "location" to
                                                        mapOf(
                                                            "address" to "x",
                                                            "latitude" to "x",
                                                            "longitude" to "x",
                                                            "name" to "x",
                                                        ),
                                                    "static_resource" to true,
                                                    "type" to "type",
                                                    "variables" to
                                                        listOf(
                                                            mapOf(
                                                                "name" to "x",
                                                                "props" to
                                                                    mapOf(
                                                                        "mediaType" to "x",
                                                                        "sample" to "x",
                                                                        "url" to "x",
                                                                        "variableType" to "x",
                                                                        "alt" to "alt",
                                                                        "regex" to "regex",
                                                                        "shortUrl" to "shortUrl",
                                                                    ),
                                                                "type" to "x",
                                                                "id" to 0,
                                                            )
                                                        ),
                                                ),
                                        )
                                    ),
                                )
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
                        .reason("reason")
                        .status("status")
                        .version(0)
                        .build()
                )
                .slug("slug")
                .status("status")
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .addVariable("string")
                .version(0)
                .build()

        val roundtrippedTemplate =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(template),
                jacksonTypeRef<Template>(),
            )

        assertThat(roundtrippedTemplate).isEqualTo(template)
    }
}
