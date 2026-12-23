// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.senderprofiles

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.jsonMapper
import dm.sent.models.channels.rcs.RcsAddress
import dm.sent.models.channels.sms.SmsNumberRequest
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SenderProfileChannelsTest {

    @Test
    fun create() {
        val senderProfileChannels =
            SenderProfileChannels.builder()
                .rcs(
                    SenderProfileRcs.builder()
                        .description("P")
                        .agentUseCase("P")
                        .bannerUrl("https://")
                        .billingCategory("billing_category")
                        .brandColor("#e1cb97")
                        .brandEmail("P")
                        .brandName("P")
                        .brandPhoneNumber("P")
                        .briefCompanyDescription("P")
                        .companyEin("P")
                        .contactNameAndTitle("P")
                        .customerSupportEmail("P")
                        .customerSupportPhoneNumber("P")
                        .displayName("P")
                        .entityType("P")
                        .helpMessage("P")
                        .hostingRegion("hosting_region")
                        .logoUrl("https://")
                        .officialAddress(
                            RcsAddress.builder()
                                .city("city")
                                .country("country")
                                .postalCode("postal_code")
                                .state("state")
                                .street("street")
                                .build()
                        )
                        .optInProcessDescription("P")
                        .optInScreenshotUrl("opt_in_screenshot_url")
                        .privacyPolicyUrl("https://")
                        .addSampleMessage("string")
                        .startMessage("P")
                        .stopMessage("P")
                        .termsAndConditionsUrl("https://")
                        .websiteUrl("https://")
                        .build()
                )
                .sms(
                    SenderProfileSms.builder()
                        .country("xx")
                        .addAreaCode("string")
                        .numberType("number_type")
                        .addNumber(
                            SmsNumberRequest.builder().areaCode("area_code").quantity(1).build()
                        )
                        .senderValue("sender_value")
                        .build()
                )
                .whatsapp(SenderProfileWhatsapp.builder().phoneNumberId("x").wabaId("P").build())
                .build()

        assertThat(senderProfileChannels.rcs())
            .contains(
                SenderProfileRcs.builder()
                    .description("P")
                    .agentUseCase("P")
                    .bannerUrl("https://")
                    .billingCategory("billing_category")
                    .brandColor("#e1cb97")
                    .brandEmail("P")
                    .brandName("P")
                    .brandPhoneNumber("P")
                    .briefCompanyDescription("P")
                    .companyEin("P")
                    .contactNameAndTitle("P")
                    .customerSupportEmail("P")
                    .customerSupportPhoneNumber("P")
                    .displayName("P")
                    .entityType("P")
                    .helpMessage("P")
                    .hostingRegion("hosting_region")
                    .logoUrl("https://")
                    .officialAddress(
                        RcsAddress.builder()
                            .city("city")
                            .country("country")
                            .postalCode("postal_code")
                            .state("state")
                            .street("street")
                            .build()
                    )
                    .optInProcessDescription("P")
                    .optInScreenshotUrl("opt_in_screenshot_url")
                    .privacyPolicyUrl("https://")
                    .addSampleMessage("string")
                    .startMessage("P")
                    .stopMessage("P")
                    .termsAndConditionsUrl("https://")
                    .websiteUrl("https://")
                    .build()
            )
        assertThat(senderProfileChannels.sms())
            .contains(
                SenderProfileSms.builder()
                    .country("xx")
                    .addAreaCode("string")
                    .numberType("number_type")
                    .addNumber(SmsNumberRequest.builder().areaCode("area_code").quantity(1).build())
                    .senderValue("sender_value")
                    .build()
            )
        assertThat(senderProfileChannels.whatsapp())
            .contains(SenderProfileWhatsapp.builder().phoneNumberId("x").wabaId("P").build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val senderProfileChannels =
            SenderProfileChannels.builder()
                .rcs(
                    SenderProfileRcs.builder()
                        .description("P")
                        .agentUseCase("P")
                        .bannerUrl("https://")
                        .billingCategory("billing_category")
                        .brandColor("#e1cb97")
                        .brandEmail("P")
                        .brandName("P")
                        .brandPhoneNumber("P")
                        .briefCompanyDescription("P")
                        .companyEin("P")
                        .contactNameAndTitle("P")
                        .customerSupportEmail("P")
                        .customerSupportPhoneNumber("P")
                        .displayName("P")
                        .entityType("P")
                        .helpMessage("P")
                        .hostingRegion("hosting_region")
                        .logoUrl("https://")
                        .officialAddress(
                            RcsAddress.builder()
                                .city("city")
                                .country("country")
                                .postalCode("postal_code")
                                .state("state")
                                .street("street")
                                .build()
                        )
                        .optInProcessDescription("P")
                        .optInScreenshotUrl("opt_in_screenshot_url")
                        .privacyPolicyUrl("https://")
                        .addSampleMessage("string")
                        .startMessage("P")
                        .stopMessage("P")
                        .termsAndConditionsUrl("https://")
                        .websiteUrl("https://")
                        .build()
                )
                .sms(
                    SenderProfileSms.builder()
                        .country("xx")
                        .addAreaCode("string")
                        .numberType("number_type")
                        .addNumber(
                            SmsNumberRequest.builder().areaCode("area_code").quantity(1).build()
                        )
                        .senderValue("sender_value")
                        .build()
                )
                .whatsapp(SenderProfileWhatsapp.builder().phoneNumberId("x").wabaId("P").build())
                .build()

        val roundtrippedSenderProfileChannels =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(senderProfileChannels),
                jacksonTypeRef<SenderProfileChannels>(),
            )

        assertThat(roundtrippedSenderProfileChannels).isEqualTo(senderProfileChannels)
    }
}
