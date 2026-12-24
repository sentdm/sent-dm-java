// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.JsonValue
import dm.sent.core.jsonMapper
import dm.sent.models.webhooks.ApiMeta
import dm.sent.models.webhooks.ErrorDetail
import dm.sent.models.webhooks.PaginationCursors
import dm.sent.models.webhooks.PaginationMeta
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ApiResponseOfTemplatesListTest {

    @Test
    fun create() {
        val apiResponseOfTemplatesList =
            ApiResponseOfTemplatesList.builder()
                .data(
                    TemplatesList.builder()
                        .pagination(
                            PaginationMeta.builder()
                                .cursors(
                                    PaginationCursors.builder()
                                        .after("after")
                                        .before("before")
                                        .build()
                                )
                                .hasMore(true)
                                .page(0)
                                .pageSize(0)
                                .totalCount(0)
                                .totalPages(0)
                                .build()
                        )
                        .addTemplate(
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
                                                                                        "mediaType" to
                                                                                            "x",
                                                                                        "sample" to
                                                                                            "x",
                                                                                        "url" to
                                                                                            "x",
                                                                                        "variableType" to
                                                                                            "x",
                                                                                        "alt" to
                                                                                            "alt",
                                                                                        "regex" to
                                                                                            "regex",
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
                                                                                "mediaType" to
                                                                                    "mediaType",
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
                                                                                        "mediaType" to
                                                                                            "x",
                                                                                        "sample" to
                                                                                            "x",
                                                                                        "url" to
                                                                                            "x",
                                                                                        "variableType" to
                                                                                            "x",
                                                                                        "alt" to
                                                                                            "alt",
                                                                                        "regex" to
                                                                                            "regex",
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
                                                                                        "mediaType" to
                                                                                            "x",
                                                                                        "sample" to
                                                                                            "x",
                                                                                        "url" to
                                                                                            "x",
                                                                                        "variableType" to
                                                                                            "x",
                                                                                        "alt" to
                                                                                            "alt",
                                                                                        "regex" to
                                                                                            "regex",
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
                                                                                        "mediaType" to
                                                                                            "x",
                                                                                        "sample" to
                                                                                            "x",
                                                                                        "url" to
                                                                                            "x",
                                                                                        "variableType" to
                                                                                            "x",
                                                                                        "alt" to
                                                                                            "alt",
                                                                                        "regex" to
                                                                                            "regex",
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
                                                                                        "mediaType" to
                                                                                            "x",
                                                                                        "sample" to
                                                                                            "x",
                                                                                        "url" to
                                                                                            "x",
                                                                                        "variableType" to
                                                                                            "x",
                                                                                        "alt" to
                                                                                            "alt",
                                                                                        "regex" to
                                                                                            "regex",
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
                                                                                            "sample" to
                                                                                                "x",
                                                                                            "url" to
                                                                                                "x",
                                                                                            "variableType" to
                                                                                                "x",
                                                                                            "alt" to
                                                                                                "alt",
                                                                                            "regex" to
                                                                                                "regex",
                                                                                            "shortUrl" to
                                                                                                "shortUrl",
                                                                                        ),
                                                                                    "type" to "x",
                                                                                    "id" to 0,
                                                                                )
                                                                            ),
                                                                        "autofillText" to
                                                                            "autofillText",
                                                                        "otpType" to "otpType",
                                                                        "packageName" to
                                                                            "packageName",
                                                                        "signatureHash" to
                                                                            "signatureHash",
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
                                                                            "template" to
                                                                                "template",
                                                                            "type" to "type",
                                                                            "variables" to
                                                                                listOf(
                                                                                    mapOf(
                                                                                        "name" to
                                                                                            "x",
                                                                                        "props" to
                                                                                            mapOf(
                                                                                                "mediaType" to
                                                                                                    "x",
                                                                                                "sample" to
                                                                                                    "x",
                                                                                                "url" to
                                                                                                    "x",
                                                                                                "variableType" to
                                                                                                    "x",
                                                                                                "alt" to
                                                                                                    "alt",
                                                                                                "regex" to
                                                                                                    "regex",
                                                                                                "shortUrl" to
                                                                                                    "shortUrl",
                                                                                            ),
                                                                                        "type" to
                                                                                            "x",
                                                                                        "id" to 0,
                                                                                    )
                                                                                ),
                                                                            "media" to
                                                                                listOf(
                                                                                    mapOf(
                                                                                        "mediaType" to
                                                                                            "mediaType",
                                                                                        "url" to
                                                                                            "url",
                                                                                    )
                                                                                ),
                                                                            "subject" to "subject",
                                                                        ),
                                                                    "multiChannel" to
                                                                        mapOf(
                                                                            "template" to
                                                                                "template",
                                                                            "type" to "type",
                                                                            "variables" to
                                                                                listOf(
                                                                                    mapOf(
                                                                                        "name" to
                                                                                            "x",
                                                                                        "props" to
                                                                                            mapOf(
                                                                                                "mediaType" to
                                                                                                    "x",
                                                                                                "sample" to
                                                                                                    "x",
                                                                                                "url" to
                                                                                                    "x",
                                                                                                "variableType" to
                                                                                                    "x",
                                                                                                "alt" to
                                                                                                    "alt",
                                                                                                "regex" to
                                                                                                    "regex",
                                                                                                "shortUrl" to
                                                                                                    "shortUrl",
                                                                                            ),
                                                                                        "type" to
                                                                                            "x",
                                                                                        "id" to 0,
                                                                                    )
                                                                                ),
                                                                        ),
                                                                    "rcs" to
                                                                        mapOf(
                                                                            "template" to
                                                                                "template",
                                                                            "type" to "type",
                                                                            "variables" to
                                                                                listOf(
                                                                                    mapOf(
                                                                                        "name" to
                                                                                            "x",
                                                                                        "props" to
                                                                                            mapOf(
                                                                                                "mediaType" to
                                                                                                    "x",
                                                                                                "sample" to
                                                                                                    "x",
                                                                                                "url" to
                                                                                                    "x",
                                                                                                "variableType" to
                                                                                                    "x",
                                                                                                "alt" to
                                                                                                    "alt",
                                                                                                "regex" to
                                                                                                    "regex",
                                                                                                "shortUrl" to
                                                                                                    "shortUrl",
                                                                                            ),
                                                                                        "type" to
                                                                                            "x",
                                                                                        "id" to 0,
                                                                                    )
                                                                                ),
                                                                        ),
                                                                    "sms" to
                                                                        mapOf(
                                                                            "template" to
                                                                                "template",
                                                                            "type" to "type",
                                                                            "variables" to
                                                                                listOf(
                                                                                    mapOf(
                                                                                        "name" to
                                                                                            "x",
                                                                                        "props" to
                                                                                            mapOf(
                                                                                                "mediaType" to
                                                                                                    "x",
                                                                                                "sample" to
                                                                                                    "x",
                                                                                                "url" to
                                                                                                    "x",
                                                                                                "variableType" to
                                                                                                    "x",
                                                                                                "alt" to
                                                                                                    "alt",
                                                                                                "regex" to
                                                                                                    "regex",
                                                                                                "shortUrl" to
                                                                                                    "shortUrl",
                                                                                            ),
                                                                                        "type" to
                                                                                            "x",
                                                                                        "id" to 0,
                                                                                    )
                                                                                ),
                                                                        ),
                                                                    "whatsapp" to
                                                                        mapOf(
                                                                            "template" to
                                                                                "template",
                                                                            "type" to "type",
                                                                            "variables" to
                                                                                listOf(
                                                                                    mapOf(
                                                                                        "name" to
                                                                                            "x",
                                                                                        "props" to
                                                                                            mapOf(
                                                                                                "mediaType" to
                                                                                                    "x",
                                                                                                "sample" to
                                                                                                    "x",
                                                                                                "url" to
                                                                                                    "x",
                                                                                                "variableType" to
                                                                                                    "x",
                                                                                                "alt" to
                                                                                                    "alt",
                                                                                                "regex" to
                                                                                                    "regex",
                                                                                                "shortUrl" to
                                                                                                    "shortUrl",
                                                                                            ),
                                                                                        "type" to
                                                                                            "x",
                                                                                        "id" to 0,
                                                                                    )
                                                                                ),
                                                                        ),
                                                                ),
                                                            "authenticationConfig" to
                                                                mapOf(
                                                                    "addSecurityRecommendation" to
                                                                        true,
                                                                    "codeExpirationMinutes" to 0,
                                                                ),
                                                            "buttons" to
                                                                listOf(
                                                                    mapOf(
                                                                        "props" to
                                                                            mapOf(
                                                                                "activeFor" to 1,
                                                                                "countryCode" to
                                                                                    "x",
                                                                                "offerCode" to "x",
                                                                                "phoneNumber" to
                                                                                    "x",
                                                                                "quickReplyType" to
                                                                                    "x",
                                                                                "text" to "text",
                                                                                "url" to "url",
                                                                                "urlType" to "x",
                                                                                "variables" to
                                                                                    listOf(
                                                                                        mapOf(
                                                                                            "name" to
                                                                                                "x",
                                                                                            "props" to
                                                                                                mapOf(
                                                                                                    "mediaType" to
                                                                                                        "x",
                                                                                                    "sample" to
                                                                                                        "x",
                                                                                                    "url" to
                                                                                                        "x",
                                                                                                    "variableType" to
                                                                                                        "x",
                                                                                                    "alt" to
                                                                                                        "alt",
                                                                                                    "regex" to
                                                                                                        "regex",
                                                                                                    "shortUrl" to
                                                                                                        "shortUrl",
                                                                                                ),
                                                                                            "type" to
                                                                                                "x",
                                                                                            "id" to
                                                                                                0,
                                                                                        )
                                                                                    ),
                                                                                "autofillText" to
                                                                                    "autofillText",
                                                                                "otpType" to
                                                                                    "otpType",
                                                                                "packageName" to
                                                                                    "packageName",
                                                                                "signatureHash" to
                                                                                    "signatureHash",
                                                                            ),
                                                                        "type" to "x",
                                                                        "id" to 0,
                                                                    )
                                                                ),
                                                            "definitionVersion" to
                                                                "definitionVersion",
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
                                                                                        "mediaType" to
                                                                                            "x",
                                                                                        "sample" to
                                                                                            "x",
                                                                                        "url" to
                                                                                            "x",
                                                                                        "variableType" to
                                                                                            "x",
                                                                                        "alt" to
                                                                                            "alt",
                                                                                        "regex" to
                                                                                            "regex",
                                                                                        "shortUrl" to
                                                                                            "shortUrl",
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
                                                                                        "mediaType" to
                                                                                            "x",
                                                                                        "sample" to
                                                                                            "x",
                                                                                        "url" to
                                                                                            "x",
                                                                                        "variableType" to
                                                                                            "x",
                                                                                        "alt" to
                                                                                            "alt",
                                                                                        "regex" to
                                                                                            "regex",
                                                                                        "shortUrl" to
                                                                                            "shortUrl",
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
                                                                            TemplateVariableProps
                                                                                .builder()
                                                                                .mediaType("x")
                                                                                .sample("x")
                                                                                .url("x")
                                                                                .variableType("x")
                                                                                .alt("alt")
                                                                                .regex("regex")
                                                                                .shortUrl(
                                                                                    "shortUrl"
                                                                                )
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
                                                                            TemplateVariableProps
                                                                                .builder()
                                                                                .mediaType("x")
                                                                                .sample("x")
                                                                                .url("x")
                                                                                .variableType("x")
                                                                                .alt("alt")
                                                                                .regex("regex")
                                                                                .shortUrl(
                                                                                    "shortUrl"
                                                                                )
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
                                                                            TemplateVariableProps
                                                                                .builder()
                                                                                .mediaType("x")
                                                                                .sample("x")
                                                                                .url("x")
                                                                                .variableType("x")
                                                                                .alt("alt")
                                                                                .regex("regex")
                                                                                .shortUrl(
                                                                                    "shortUrl"
                                                                                )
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
                                                                            TemplateVariableProps
                                                                                .builder()
                                                                                .mediaType("x")
                                                                                .sample("x")
                                                                                .url("x")
                                                                                .variableType("x")
                                                                                .alt("alt")
                                                                                .regex("regex")
                                                                                .shortUrl(
                                                                                    "shortUrl"
                                                                                )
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
                                                                            TemplateVariableProps
                                                                                .builder()
                                                                                .mediaType("x")
                                                                                .sample("x")
                                                                                .url("x")
                                                                                .variableType("x")
                                                                                .alt("alt")
                                                                                .regex("regex")
                                                                                .shortUrl(
                                                                                    "shortUrl"
                                                                                )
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
                                                                            TemplateVariableProps
                                                                                .builder()
                                                                                .mediaType("x")
                                                                                .sample("x")
                                                                                .url("x")
                                                                                .variableType("x")
                                                                                .alt("alt")
                                                                                .regex("regex")
                                                                                .shortUrl(
                                                                                    "shortUrl"
                                                                                )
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
                        )
                        .build()
                )
                .error(
                    ErrorDetail.builder()
                        .code("code")
                        .details(
                            ErrorDetail.Details.builder()
                                .putAdditionalProperty("foo", JsonValue.from(listOf("string")))
                                .build()
                        )
                        .docUrl("doc_url")
                        .message("message")
                        .build()
                )
                .meta(
                    ApiMeta.builder()
                        .requestId("request_id")
                        .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .version("version")
                        .build()
                )
                .success(true)
                .build()

        assertThat(apiResponseOfTemplatesList.data())
            .contains(
                TemplatesList.builder()
                    .pagination(
                        PaginationMeta.builder()
                            .cursors(
                                PaginationCursors.builder().after("after").before("before").build()
                            )
                            .hasMore(true)
                            .page(0)
                            .pageSize(0)
                            .totalCount(0)
                            .totalPages(0)
                            .build()
                    )
                    .addTemplate(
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
                                                                "media" to
                                                                    listOf(
                                                                        mapOf(
                                                                            "mediaType" to
                                                                                "mediaType",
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
                                                                                        "sample" to
                                                                                            "x",
                                                                                        "url" to
                                                                                            "x",
                                                                                        "variableType" to
                                                                                            "x",
                                                                                        "alt" to
                                                                                            "alt",
                                                                                        "regex" to
                                                                                            "regex",
                                                                                        "shortUrl" to
                                                                                            "shortUrl",
                                                                                    ),
                                                                                "type" to "x",
                                                                                "id" to 0,
                                                                            )
                                                                        ),
                                                                    "autofillText" to
                                                                        "autofillText",
                                                                    "otpType" to "otpType",
                                                                    "packageName" to "packageName",
                                                                    "signatureHash" to
                                                                        "signatureHash",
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
                                                                                            "mediaType" to
                                                                                                "x",
                                                                                            "sample" to
                                                                                                "x",
                                                                                            "url" to
                                                                                                "x",
                                                                                            "variableType" to
                                                                                                "x",
                                                                                            "alt" to
                                                                                                "alt",
                                                                                            "regex" to
                                                                                                "regex",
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
                                                                                    "mediaType" to
                                                                                        "mediaType",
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
                                                                                            "mediaType" to
                                                                                                "x",
                                                                                            "sample" to
                                                                                                "x",
                                                                                            "url" to
                                                                                                "x",
                                                                                            "variableType" to
                                                                                                "x",
                                                                                            "alt" to
                                                                                                "alt",
                                                                                            "regex" to
                                                                                                "regex",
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
                                                                                            "mediaType" to
                                                                                                "x",
                                                                                            "sample" to
                                                                                                "x",
                                                                                            "url" to
                                                                                                "x",
                                                                                            "variableType" to
                                                                                                "x",
                                                                                            "alt" to
                                                                                                "alt",
                                                                                            "regex" to
                                                                                                "regex",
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
                                                                                            "mediaType" to
                                                                                                "x",
                                                                                            "sample" to
                                                                                                "x",
                                                                                            "url" to
                                                                                                "x",
                                                                                            "variableType" to
                                                                                                "x",
                                                                                            "alt" to
                                                                                                "alt",
                                                                                            "regex" to
                                                                                                "regex",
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
                                                                                            "mediaType" to
                                                                                                "x",
                                                                                            "sample" to
                                                                                                "x",
                                                                                            "url" to
                                                                                                "x",
                                                                                            "variableType" to
                                                                                                "x",
                                                                                            "alt" to
                                                                                                "alt",
                                                                                            "regex" to
                                                                                                "regex",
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
                                                                                        "name" to
                                                                                            "x",
                                                                                        "props" to
                                                                                            mapOf(
                                                                                                "mediaType" to
                                                                                                    "x",
                                                                                                "sample" to
                                                                                                    "x",
                                                                                                "url" to
                                                                                                    "x",
                                                                                                "variableType" to
                                                                                                    "x",
                                                                                                "alt" to
                                                                                                    "alt",
                                                                                                "regex" to
                                                                                                    "regex",
                                                                                                "shortUrl" to
                                                                                                    "shortUrl",
                                                                                            ),
                                                                                        "type" to
                                                                                            "x",
                                                                                        "id" to 0,
                                                                                    )
                                                                                ),
                                                                            "autofillText" to
                                                                                "autofillText",
                                                                            "otpType" to "otpType",
                                                                            "packageName" to
                                                                                "packageName",
                                                                            "signatureHash" to
                                                                                "signatureHash",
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
                                                                        TemplateVariableProps
                                                                            .builder()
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
                                                                        TemplateVariableProps
                                                                            .builder()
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
                                                                        TemplateVariableProps
                                                                            .builder()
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
                                                                        TemplateVariableProps
                                                                            .builder()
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
                                                                        TemplateVariableProps
                                                                            .builder()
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
                                                                        TemplateVariableProps
                                                                            .builder()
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
                    )
                    .build()
            )
        assertThat(apiResponseOfTemplatesList.error())
            .contains(
                ErrorDetail.builder()
                    .code("code")
                    .details(
                        ErrorDetail.Details.builder()
                            .putAdditionalProperty("foo", JsonValue.from(listOf("string")))
                            .build()
                    )
                    .docUrl("doc_url")
                    .message("message")
                    .build()
            )
        assertThat(apiResponseOfTemplatesList.meta())
            .contains(
                ApiMeta.builder()
                    .requestId("request_id")
                    .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .version("version")
                    .build()
            )
        assertThat(apiResponseOfTemplatesList.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val apiResponseOfTemplatesList =
            ApiResponseOfTemplatesList.builder()
                .data(
                    TemplatesList.builder()
                        .pagination(
                            PaginationMeta.builder()
                                .cursors(
                                    PaginationCursors.builder()
                                        .after("after")
                                        .before("before")
                                        .build()
                                )
                                .hasMore(true)
                                .page(0)
                                .pageSize(0)
                                .totalCount(0)
                                .totalPages(0)
                                .build()
                        )
                        .addTemplate(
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
                                                                                        "mediaType" to
                                                                                            "x",
                                                                                        "sample" to
                                                                                            "x",
                                                                                        "url" to
                                                                                            "x",
                                                                                        "variableType" to
                                                                                            "x",
                                                                                        "alt" to
                                                                                            "alt",
                                                                                        "regex" to
                                                                                            "regex",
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
                                                                                "mediaType" to
                                                                                    "mediaType",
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
                                                                                        "mediaType" to
                                                                                            "x",
                                                                                        "sample" to
                                                                                            "x",
                                                                                        "url" to
                                                                                            "x",
                                                                                        "variableType" to
                                                                                            "x",
                                                                                        "alt" to
                                                                                            "alt",
                                                                                        "regex" to
                                                                                            "regex",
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
                                                                                        "mediaType" to
                                                                                            "x",
                                                                                        "sample" to
                                                                                            "x",
                                                                                        "url" to
                                                                                            "x",
                                                                                        "variableType" to
                                                                                            "x",
                                                                                        "alt" to
                                                                                            "alt",
                                                                                        "regex" to
                                                                                            "regex",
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
                                                                                        "mediaType" to
                                                                                            "x",
                                                                                        "sample" to
                                                                                            "x",
                                                                                        "url" to
                                                                                            "x",
                                                                                        "variableType" to
                                                                                            "x",
                                                                                        "alt" to
                                                                                            "alt",
                                                                                        "regex" to
                                                                                            "regex",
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
                                                                                        "mediaType" to
                                                                                            "x",
                                                                                        "sample" to
                                                                                            "x",
                                                                                        "url" to
                                                                                            "x",
                                                                                        "variableType" to
                                                                                            "x",
                                                                                        "alt" to
                                                                                            "alt",
                                                                                        "regex" to
                                                                                            "regex",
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
                                                                                            "sample" to
                                                                                                "x",
                                                                                            "url" to
                                                                                                "x",
                                                                                            "variableType" to
                                                                                                "x",
                                                                                            "alt" to
                                                                                                "alt",
                                                                                            "regex" to
                                                                                                "regex",
                                                                                            "shortUrl" to
                                                                                                "shortUrl",
                                                                                        ),
                                                                                    "type" to "x",
                                                                                    "id" to 0,
                                                                                )
                                                                            ),
                                                                        "autofillText" to
                                                                            "autofillText",
                                                                        "otpType" to "otpType",
                                                                        "packageName" to
                                                                            "packageName",
                                                                        "signatureHash" to
                                                                            "signatureHash",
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
                                                                            "template" to
                                                                                "template",
                                                                            "type" to "type",
                                                                            "variables" to
                                                                                listOf(
                                                                                    mapOf(
                                                                                        "name" to
                                                                                            "x",
                                                                                        "props" to
                                                                                            mapOf(
                                                                                                "mediaType" to
                                                                                                    "x",
                                                                                                "sample" to
                                                                                                    "x",
                                                                                                "url" to
                                                                                                    "x",
                                                                                                "variableType" to
                                                                                                    "x",
                                                                                                "alt" to
                                                                                                    "alt",
                                                                                                "regex" to
                                                                                                    "regex",
                                                                                                "shortUrl" to
                                                                                                    "shortUrl",
                                                                                            ),
                                                                                        "type" to
                                                                                            "x",
                                                                                        "id" to 0,
                                                                                    )
                                                                                ),
                                                                            "media" to
                                                                                listOf(
                                                                                    mapOf(
                                                                                        "mediaType" to
                                                                                            "mediaType",
                                                                                        "url" to
                                                                                            "url",
                                                                                    )
                                                                                ),
                                                                            "subject" to "subject",
                                                                        ),
                                                                    "multiChannel" to
                                                                        mapOf(
                                                                            "template" to
                                                                                "template",
                                                                            "type" to "type",
                                                                            "variables" to
                                                                                listOf(
                                                                                    mapOf(
                                                                                        "name" to
                                                                                            "x",
                                                                                        "props" to
                                                                                            mapOf(
                                                                                                "mediaType" to
                                                                                                    "x",
                                                                                                "sample" to
                                                                                                    "x",
                                                                                                "url" to
                                                                                                    "x",
                                                                                                "variableType" to
                                                                                                    "x",
                                                                                                "alt" to
                                                                                                    "alt",
                                                                                                "regex" to
                                                                                                    "regex",
                                                                                                "shortUrl" to
                                                                                                    "shortUrl",
                                                                                            ),
                                                                                        "type" to
                                                                                            "x",
                                                                                        "id" to 0,
                                                                                    )
                                                                                ),
                                                                        ),
                                                                    "rcs" to
                                                                        mapOf(
                                                                            "template" to
                                                                                "template",
                                                                            "type" to "type",
                                                                            "variables" to
                                                                                listOf(
                                                                                    mapOf(
                                                                                        "name" to
                                                                                            "x",
                                                                                        "props" to
                                                                                            mapOf(
                                                                                                "mediaType" to
                                                                                                    "x",
                                                                                                "sample" to
                                                                                                    "x",
                                                                                                "url" to
                                                                                                    "x",
                                                                                                "variableType" to
                                                                                                    "x",
                                                                                                "alt" to
                                                                                                    "alt",
                                                                                                "regex" to
                                                                                                    "regex",
                                                                                                "shortUrl" to
                                                                                                    "shortUrl",
                                                                                            ),
                                                                                        "type" to
                                                                                            "x",
                                                                                        "id" to 0,
                                                                                    )
                                                                                ),
                                                                        ),
                                                                    "sms" to
                                                                        mapOf(
                                                                            "template" to
                                                                                "template",
                                                                            "type" to "type",
                                                                            "variables" to
                                                                                listOf(
                                                                                    mapOf(
                                                                                        "name" to
                                                                                            "x",
                                                                                        "props" to
                                                                                            mapOf(
                                                                                                "mediaType" to
                                                                                                    "x",
                                                                                                "sample" to
                                                                                                    "x",
                                                                                                "url" to
                                                                                                    "x",
                                                                                                "variableType" to
                                                                                                    "x",
                                                                                                "alt" to
                                                                                                    "alt",
                                                                                                "regex" to
                                                                                                    "regex",
                                                                                                "shortUrl" to
                                                                                                    "shortUrl",
                                                                                            ),
                                                                                        "type" to
                                                                                            "x",
                                                                                        "id" to 0,
                                                                                    )
                                                                                ),
                                                                        ),
                                                                    "whatsapp" to
                                                                        mapOf(
                                                                            "template" to
                                                                                "template",
                                                                            "type" to "type",
                                                                            "variables" to
                                                                                listOf(
                                                                                    mapOf(
                                                                                        "name" to
                                                                                            "x",
                                                                                        "props" to
                                                                                            mapOf(
                                                                                                "mediaType" to
                                                                                                    "x",
                                                                                                "sample" to
                                                                                                    "x",
                                                                                                "url" to
                                                                                                    "x",
                                                                                                "variableType" to
                                                                                                    "x",
                                                                                                "alt" to
                                                                                                    "alt",
                                                                                                "regex" to
                                                                                                    "regex",
                                                                                                "shortUrl" to
                                                                                                    "shortUrl",
                                                                                            ),
                                                                                        "type" to
                                                                                            "x",
                                                                                        "id" to 0,
                                                                                    )
                                                                                ),
                                                                        ),
                                                                ),
                                                            "authenticationConfig" to
                                                                mapOf(
                                                                    "addSecurityRecommendation" to
                                                                        true,
                                                                    "codeExpirationMinutes" to 0,
                                                                ),
                                                            "buttons" to
                                                                listOf(
                                                                    mapOf(
                                                                        "props" to
                                                                            mapOf(
                                                                                "activeFor" to 1,
                                                                                "countryCode" to
                                                                                    "x",
                                                                                "offerCode" to "x",
                                                                                "phoneNumber" to
                                                                                    "x",
                                                                                "quickReplyType" to
                                                                                    "x",
                                                                                "text" to "text",
                                                                                "url" to "url",
                                                                                "urlType" to "x",
                                                                                "variables" to
                                                                                    listOf(
                                                                                        mapOf(
                                                                                            "name" to
                                                                                                "x",
                                                                                            "props" to
                                                                                                mapOf(
                                                                                                    "mediaType" to
                                                                                                        "x",
                                                                                                    "sample" to
                                                                                                        "x",
                                                                                                    "url" to
                                                                                                        "x",
                                                                                                    "variableType" to
                                                                                                        "x",
                                                                                                    "alt" to
                                                                                                        "alt",
                                                                                                    "regex" to
                                                                                                        "regex",
                                                                                                    "shortUrl" to
                                                                                                        "shortUrl",
                                                                                                ),
                                                                                            "type" to
                                                                                                "x",
                                                                                            "id" to
                                                                                                0,
                                                                                        )
                                                                                    ),
                                                                                "autofillText" to
                                                                                    "autofillText",
                                                                                "otpType" to
                                                                                    "otpType",
                                                                                "packageName" to
                                                                                    "packageName",
                                                                                "signatureHash" to
                                                                                    "signatureHash",
                                                                            ),
                                                                        "type" to "x",
                                                                        "id" to 0,
                                                                    )
                                                                ),
                                                            "definitionVersion" to
                                                                "definitionVersion",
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
                                                                                        "mediaType" to
                                                                                            "x",
                                                                                        "sample" to
                                                                                            "x",
                                                                                        "url" to
                                                                                            "x",
                                                                                        "variableType" to
                                                                                            "x",
                                                                                        "alt" to
                                                                                            "alt",
                                                                                        "regex" to
                                                                                            "regex",
                                                                                        "shortUrl" to
                                                                                            "shortUrl",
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
                                                                                        "mediaType" to
                                                                                            "x",
                                                                                        "sample" to
                                                                                            "x",
                                                                                        "url" to
                                                                                            "x",
                                                                                        "variableType" to
                                                                                            "x",
                                                                                        "alt" to
                                                                                            "alt",
                                                                                        "regex" to
                                                                                            "regex",
                                                                                        "shortUrl" to
                                                                                            "shortUrl",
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
                                                                            TemplateVariableProps
                                                                                .builder()
                                                                                .mediaType("x")
                                                                                .sample("x")
                                                                                .url("x")
                                                                                .variableType("x")
                                                                                .alt("alt")
                                                                                .regex("regex")
                                                                                .shortUrl(
                                                                                    "shortUrl"
                                                                                )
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
                                                                            TemplateVariableProps
                                                                                .builder()
                                                                                .mediaType("x")
                                                                                .sample("x")
                                                                                .url("x")
                                                                                .variableType("x")
                                                                                .alt("alt")
                                                                                .regex("regex")
                                                                                .shortUrl(
                                                                                    "shortUrl"
                                                                                )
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
                                                                            TemplateVariableProps
                                                                                .builder()
                                                                                .mediaType("x")
                                                                                .sample("x")
                                                                                .url("x")
                                                                                .variableType("x")
                                                                                .alt("alt")
                                                                                .regex("regex")
                                                                                .shortUrl(
                                                                                    "shortUrl"
                                                                                )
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
                                                                            TemplateVariableProps
                                                                                .builder()
                                                                                .mediaType("x")
                                                                                .sample("x")
                                                                                .url("x")
                                                                                .variableType("x")
                                                                                .alt("alt")
                                                                                .regex("regex")
                                                                                .shortUrl(
                                                                                    "shortUrl"
                                                                                )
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
                                                                            TemplateVariableProps
                                                                                .builder()
                                                                                .mediaType("x")
                                                                                .sample("x")
                                                                                .url("x")
                                                                                .variableType("x")
                                                                                .alt("alt")
                                                                                .regex("regex")
                                                                                .shortUrl(
                                                                                    "shortUrl"
                                                                                )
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
                                                                            TemplateVariableProps
                                                                                .builder()
                                                                                .mediaType("x")
                                                                                .sample("x")
                                                                                .url("x")
                                                                                .variableType("x")
                                                                                .alt("alt")
                                                                                .regex("regex")
                                                                                .shortUrl(
                                                                                    "shortUrl"
                                                                                )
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
                        )
                        .build()
                )
                .error(
                    ErrorDetail.builder()
                        .code("code")
                        .details(
                            ErrorDetail.Details.builder()
                                .putAdditionalProperty("foo", JsonValue.from(listOf("string")))
                                .build()
                        )
                        .docUrl("doc_url")
                        .message("message")
                        .build()
                )
                .meta(
                    ApiMeta.builder()
                        .requestId("request_id")
                        .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .version("version")
                        .build()
                )
                .success(true)
                .build()

        val roundtrippedApiResponseOfTemplatesList =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(apiResponseOfTemplatesList),
                jacksonTypeRef<ApiResponseOfTemplatesList>(),
            )

        assertThat(roundtrippedApiResponseOfTemplatesList).isEqualTo(apiResponseOfTemplatesList)
    }
}
