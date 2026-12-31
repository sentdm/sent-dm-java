// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.JsonValue
import dm.sent.core.jsonMapper
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TemplateVersionTest {

    @Test
    fun create() {
        val templateVersion =
            TemplateVersion.builder()
                .channelDefinitions(
                    TemplateVersion.ChannelDefinitions.builder()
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
                .addChannel(
                    TemplateVersionChannel.builder()
                        .channel("channel")
                        .live(true)
                        .reason("reason")
                        .reviewer("reviewer")
                        .status("status")
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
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
                .status("status")
                .submittedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .version(0)
                .build()

        assertThat(templateVersion.channelDefinitions())
            .contains(
                TemplateVersion.ChannelDefinitions.builder()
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
        assertThat(templateVersion.channels().getOrNull())
            .containsExactly(
                TemplateVersionChannel.builder()
                    .channel("channel")
                    .live(true)
                    .reason("reason")
                    .reviewer("reviewer")
                    .status("status")
                    .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
        assertThat(templateVersion.definition())
            .contains(
                AnyTemplateDefinition.ofTemplateDefinition(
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
        assertThat(templateVersion.status()).contains("status")
        assertThat(templateVersion.submittedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(templateVersion.version()).contains(0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val templateVersion =
            TemplateVersion.builder()
                .channelDefinitions(
                    TemplateVersion.ChannelDefinitions.builder()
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
                .addChannel(
                    TemplateVersionChannel.builder()
                        .channel("channel")
                        .live(true)
                        .reason("reason")
                        .reviewer("reviewer")
                        .status("status")
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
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
                .status("status")
                .submittedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .version(0)
                .build()

        val roundtrippedTemplateVersion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(templateVersion),
                jacksonTypeRef<TemplateVersion>(),
            )

        assertThat(roundtrippedTemplateVersion).isEqualTo(templateVersion)
    }
}
