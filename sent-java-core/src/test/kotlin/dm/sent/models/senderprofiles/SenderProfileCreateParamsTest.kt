// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.senderprofiles

import dm.sent.core.JsonValue
import dm.sent.core.http.Headers
import dm.sent.models.channels.rcs.RcsAddress
import dm.sent.models.channels.sms.MarketCompliance
import dm.sent.models.channels.sms.SmsNumberRequest
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SenderProfileCreateParamsTest {

    @Test
    fun create() {
        SenderProfileCreateParams.builder()
            .idempotencyKey("req_abc123_retry1")
            .sandbox(false)
            .agentTemplateId(null)
            .billing(SenderProfileBillingRequest.builder().inherit(true).build())
            .channels(
                SenderProfileChannels.builder()
                    .rcs(
                        SenderProfileRcs.builder()
                            .description("P")
                            .agentUseCase("agent_use_case")
                            .bannerUrl("banner_url")
                            .billingCategory("billing_category")
                            .brandColor("#e1cb97")
                            .brandEmail("P")
                            .brandName("brand_name")
                            .brandPhoneNumber("brand_phone_number")
                            .briefCompanyDescription("brief_company_description")
                            .companyEin("company_ein")
                            .contactNameAndTitle("contact_name_and_title")
                            .customerSupportEmail("P")
                            .customerSupportPhoneNumber("customer_support_phone_number")
                            .displayName("display_name")
                            .entityType("entity_type")
                            .helpMessage("help_message")
                            .hostingRegion("hosting_region")
                            .logoUrl("logo_url")
                            .officialAddress(
                                RcsAddress.builder()
                                    .city("city")
                                    .country("country")
                                    .postalCode("postal_code")
                                    .state("state")
                                    .street("street")
                                    .build()
                            )
                            .optInProcessDescription("opt_in_process_description")
                            .optInScreenshotUrl("opt_in_screenshot_url")
                            .privacyPolicyUrl("privacy_policy_url")
                            .addSampleMessage("string")
                            .startMessage("start_message")
                            .stopMessage("stop_message")
                            .termsAndConditionsUrl("terms_and_conditions_url")
                            .websiteUrl("website_url")
                            .build()
                    )
                    .sms(
                        SenderProfileSms.builder()
                            .country("US")
                            .addAreaCode("string")
                            .numberType("TEN_DLC")
                            .addNumber(
                                SmsNumberRequest.builder().areaCode("area_code").quantity(1).build()
                            )
                            .senderValue("sender_value")
                            .build()
                    )
                    .whatsapp(
                        SenderProfileWhatsapp.builder()
                            .phoneNumberId("\n22511571\r \r\r\n\t\t")
                            .wabaId("\n22511571\r \r\r\n\t\t")
                            .build()
                    )
                    .build()
            )
            .compliance(
                MarketCompliance.builder()
                    .brand(
                        MarketCompliance.Brand.builder()
                            .businessName("xxx")
                            .city("city")
                            .contactEmail("dev@stainless.com")
                            .contactName("contact_name")
                            .contactPhone("contact_phone")
                            .country("country")
                            .einIssuingCountry("ein_issuing_country")
                            .entityType(MarketCompliance.Brand.EntityType.PRIVATE_PROFIT)
                            .inherit(true)
                            .legalName("legal_name")
                            .postalCode("postal_code")
                            .state("state")
                            .street("street")
                            .taxId("xx")
                            .taxIdType("tax_id_type")
                            .website("website")
                            .build()
                    )
                    .campaign(
                        MarketCompliance.Campaign.builder()
                            .description("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx")
                            .helpKeywords("help_keywords")
                            .helpMessage("xxxxxxxxxxxxxxxxxxxx")
                            .inherit(true)
                            .messageFlow("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx")
                            .optInKeywords("opt_in_keywords")
                            .optInMessage("xxxxxxxxxxxxxxxxxxxx")
                            .optOutKeywords("opt_out_keywords")
                            .optOutMessage("xxxxxxxxxxxxxxxxxxxx")
                            .privacyPolicyLink("privacy_policy_link")
                            .termsAndConditionsLink("terms_and_conditions_link")
                            .addUseCase(
                                MarketCompliance.Campaign.UseCase.builder()
                                    .addSampleMessage(JsonValue.from(mapOf<String, Any>()))
                                    .useCase(
                                        MarketCompliance.Campaign.UseCase.InnerUseCase.MARKETING
                                    )
                                    .build()
                            )
                            .volume("volume")
                            .build()
                    )
                    .build()
            )
            .description(null)
            .name("Example Retail")
            .notifications(null)
            .shortName("Example")
            .build()
    }

    @Test
    fun headers() {
        val params =
            SenderProfileCreateParams.builder()
                .idempotencyKey("req_abc123_retry1")
                .sandbox(false)
                .agentTemplateId(null)
                .billing(SenderProfileBillingRequest.builder().inherit(true).build())
                .channels(
                    SenderProfileChannels.builder()
                        .rcs(
                            SenderProfileRcs.builder()
                                .description("P")
                                .agentUseCase("agent_use_case")
                                .bannerUrl("banner_url")
                                .billingCategory("billing_category")
                                .brandColor("#e1cb97")
                                .brandEmail("P")
                                .brandName("brand_name")
                                .brandPhoneNumber("brand_phone_number")
                                .briefCompanyDescription("brief_company_description")
                                .companyEin("company_ein")
                                .contactNameAndTitle("contact_name_and_title")
                                .customerSupportEmail("P")
                                .customerSupportPhoneNumber("customer_support_phone_number")
                                .displayName("display_name")
                                .entityType("entity_type")
                                .helpMessage("help_message")
                                .hostingRegion("hosting_region")
                                .logoUrl("logo_url")
                                .officialAddress(
                                    RcsAddress.builder()
                                        .city("city")
                                        .country("country")
                                        .postalCode("postal_code")
                                        .state("state")
                                        .street("street")
                                        .build()
                                )
                                .optInProcessDescription("opt_in_process_description")
                                .optInScreenshotUrl("opt_in_screenshot_url")
                                .privacyPolicyUrl("privacy_policy_url")
                                .addSampleMessage("string")
                                .startMessage("start_message")
                                .stopMessage("stop_message")
                                .termsAndConditionsUrl("terms_and_conditions_url")
                                .websiteUrl("website_url")
                                .build()
                        )
                        .sms(
                            SenderProfileSms.builder()
                                .country("US")
                                .addAreaCode("string")
                                .numberType("TEN_DLC")
                                .addNumber(
                                    SmsNumberRequest.builder()
                                        .areaCode("area_code")
                                        .quantity(1)
                                        .build()
                                )
                                .senderValue("sender_value")
                                .build()
                        )
                        .whatsapp(
                            SenderProfileWhatsapp.builder()
                                .phoneNumberId("\n22511571\r \r\r\n\t\t")
                                .wabaId("\n22511571\r \r\r\n\t\t")
                                .build()
                        )
                        .build()
                )
                .compliance(
                    MarketCompliance.builder()
                        .brand(
                            MarketCompliance.Brand.builder()
                                .businessName("xxx")
                                .city("city")
                                .contactEmail("dev@stainless.com")
                                .contactName("contact_name")
                                .contactPhone("contact_phone")
                                .country("country")
                                .einIssuingCountry("ein_issuing_country")
                                .entityType(MarketCompliance.Brand.EntityType.PRIVATE_PROFIT)
                                .inherit(true)
                                .legalName("legal_name")
                                .postalCode("postal_code")
                                .state("state")
                                .street("street")
                                .taxId("xx")
                                .taxIdType("tax_id_type")
                                .website("website")
                                .build()
                        )
                        .campaign(
                            MarketCompliance.Campaign.builder()
                                .description("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx")
                                .helpKeywords("help_keywords")
                                .helpMessage("xxxxxxxxxxxxxxxxxxxx")
                                .inherit(true)
                                .messageFlow("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx")
                                .optInKeywords("opt_in_keywords")
                                .optInMessage("xxxxxxxxxxxxxxxxxxxx")
                                .optOutKeywords("opt_out_keywords")
                                .optOutMessage("xxxxxxxxxxxxxxxxxxxx")
                                .privacyPolicyLink("privacy_policy_link")
                                .termsAndConditionsLink("terms_and_conditions_link")
                                .addUseCase(
                                    MarketCompliance.Campaign.UseCase.builder()
                                        .addSampleMessage(JsonValue.from(mapOf<String, Any>()))
                                        .useCase(
                                            MarketCompliance.Campaign.UseCase.InnerUseCase.MARKETING
                                        )
                                        .build()
                                )
                                .volume("volume")
                                .build()
                        )
                        .build()
                )
                .description(null)
                .name("Example Retail")
                .notifications(null)
                .shortName("Example")
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(Headers.builder().put("Idempotency-Key", "req_abc123_retry1").build())
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params = SenderProfileCreateParams.builder().build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            SenderProfileCreateParams.builder()
                .idempotencyKey("req_abc123_retry1")
                .sandbox(false)
                .agentTemplateId(null)
                .billing(SenderProfileBillingRequest.builder().inherit(true).build())
                .channels(
                    SenderProfileChannels.builder()
                        .rcs(
                            SenderProfileRcs.builder()
                                .description("P")
                                .agentUseCase("agent_use_case")
                                .bannerUrl("banner_url")
                                .billingCategory("billing_category")
                                .brandColor("#e1cb97")
                                .brandEmail("P")
                                .brandName("brand_name")
                                .brandPhoneNumber("brand_phone_number")
                                .briefCompanyDescription("brief_company_description")
                                .companyEin("company_ein")
                                .contactNameAndTitle("contact_name_and_title")
                                .customerSupportEmail("P")
                                .customerSupportPhoneNumber("customer_support_phone_number")
                                .displayName("display_name")
                                .entityType("entity_type")
                                .helpMessage("help_message")
                                .hostingRegion("hosting_region")
                                .logoUrl("logo_url")
                                .officialAddress(
                                    RcsAddress.builder()
                                        .city("city")
                                        .country("country")
                                        .postalCode("postal_code")
                                        .state("state")
                                        .street("street")
                                        .build()
                                )
                                .optInProcessDescription("opt_in_process_description")
                                .optInScreenshotUrl("opt_in_screenshot_url")
                                .privacyPolicyUrl("privacy_policy_url")
                                .addSampleMessage("string")
                                .startMessage("start_message")
                                .stopMessage("stop_message")
                                .termsAndConditionsUrl("terms_and_conditions_url")
                                .websiteUrl("website_url")
                                .build()
                        )
                        .sms(
                            SenderProfileSms.builder()
                                .country("US")
                                .addAreaCode("string")
                                .numberType("TEN_DLC")
                                .addNumber(
                                    SmsNumberRequest.builder()
                                        .areaCode("area_code")
                                        .quantity(1)
                                        .build()
                                )
                                .senderValue("sender_value")
                                .build()
                        )
                        .whatsapp(
                            SenderProfileWhatsapp.builder()
                                .phoneNumberId("\n22511571\r \r\r\n\t\t")
                                .wabaId("\n22511571\r \r\r\n\t\t")
                                .build()
                        )
                        .build()
                )
                .compliance(
                    MarketCompliance.builder()
                        .brand(
                            MarketCompliance.Brand.builder()
                                .businessName("xxx")
                                .city("city")
                                .contactEmail("dev@stainless.com")
                                .contactName("contact_name")
                                .contactPhone("contact_phone")
                                .country("country")
                                .einIssuingCountry("ein_issuing_country")
                                .entityType(MarketCompliance.Brand.EntityType.PRIVATE_PROFIT)
                                .inherit(true)
                                .legalName("legal_name")
                                .postalCode("postal_code")
                                .state("state")
                                .street("street")
                                .taxId("xx")
                                .taxIdType("tax_id_type")
                                .website("website")
                                .build()
                        )
                        .campaign(
                            MarketCompliance.Campaign.builder()
                                .description("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx")
                                .helpKeywords("help_keywords")
                                .helpMessage("xxxxxxxxxxxxxxxxxxxx")
                                .inherit(true)
                                .messageFlow("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx")
                                .optInKeywords("opt_in_keywords")
                                .optInMessage("xxxxxxxxxxxxxxxxxxxx")
                                .optOutKeywords("opt_out_keywords")
                                .optOutMessage("xxxxxxxxxxxxxxxxxxxx")
                                .privacyPolicyLink("privacy_policy_link")
                                .termsAndConditionsLink("terms_and_conditions_link")
                                .addUseCase(
                                    MarketCompliance.Campaign.UseCase.builder()
                                        .addSampleMessage(JsonValue.from(mapOf<String, Any>()))
                                        .useCase(
                                            MarketCompliance.Campaign.UseCase.InnerUseCase.MARKETING
                                        )
                                        .build()
                                )
                                .volume("volume")
                                .build()
                        )
                        .build()
                )
                .description(null)
                .name("Example Retail")
                .notifications(null)
                .shortName("Example")
                .build()

        val body = params._body()

        assertThat(body.sandbox()).contains(false)
        assertThat(body.agentTemplateId()).isEmpty
        assertThat(body.billing())
            .contains(SenderProfileBillingRequest.builder().inherit(true).build())
        assertThat(body.channels())
            .contains(
                SenderProfileChannels.builder()
                    .rcs(
                        SenderProfileRcs.builder()
                            .description("P")
                            .agentUseCase("agent_use_case")
                            .bannerUrl("banner_url")
                            .billingCategory("billing_category")
                            .brandColor("#e1cb97")
                            .brandEmail("P")
                            .brandName("brand_name")
                            .brandPhoneNumber("brand_phone_number")
                            .briefCompanyDescription("brief_company_description")
                            .companyEin("company_ein")
                            .contactNameAndTitle("contact_name_and_title")
                            .customerSupportEmail("P")
                            .customerSupportPhoneNumber("customer_support_phone_number")
                            .displayName("display_name")
                            .entityType("entity_type")
                            .helpMessage("help_message")
                            .hostingRegion("hosting_region")
                            .logoUrl("logo_url")
                            .officialAddress(
                                RcsAddress.builder()
                                    .city("city")
                                    .country("country")
                                    .postalCode("postal_code")
                                    .state("state")
                                    .street("street")
                                    .build()
                            )
                            .optInProcessDescription("opt_in_process_description")
                            .optInScreenshotUrl("opt_in_screenshot_url")
                            .privacyPolicyUrl("privacy_policy_url")
                            .addSampleMessage("string")
                            .startMessage("start_message")
                            .stopMessage("stop_message")
                            .termsAndConditionsUrl("terms_and_conditions_url")
                            .websiteUrl("website_url")
                            .build()
                    )
                    .sms(
                        SenderProfileSms.builder()
                            .country("US")
                            .addAreaCode("string")
                            .numberType("TEN_DLC")
                            .addNumber(
                                SmsNumberRequest.builder().areaCode("area_code").quantity(1).build()
                            )
                            .senderValue("sender_value")
                            .build()
                    )
                    .whatsapp(
                        SenderProfileWhatsapp.builder()
                            .phoneNumberId("\n22511571\r \r\r\n\t\t")
                            .wabaId("\n22511571\r \r\r\n\t\t")
                            .build()
                    )
                    .build()
            )
        assertThat(body.compliance())
            .contains(
                MarketCompliance.builder()
                    .brand(
                        MarketCompliance.Brand.builder()
                            .businessName("xxx")
                            .city("city")
                            .contactEmail("dev@stainless.com")
                            .contactName("contact_name")
                            .contactPhone("contact_phone")
                            .country("country")
                            .einIssuingCountry("ein_issuing_country")
                            .entityType(MarketCompliance.Brand.EntityType.PRIVATE_PROFIT)
                            .inherit(true)
                            .legalName("legal_name")
                            .postalCode("postal_code")
                            .state("state")
                            .street("street")
                            .taxId("xx")
                            .taxIdType("tax_id_type")
                            .website("website")
                            .build()
                    )
                    .campaign(
                        MarketCompliance.Campaign.builder()
                            .description("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx")
                            .helpKeywords("help_keywords")
                            .helpMessage("xxxxxxxxxxxxxxxxxxxx")
                            .inherit(true)
                            .messageFlow("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx")
                            .optInKeywords("opt_in_keywords")
                            .optInMessage("xxxxxxxxxxxxxxxxxxxx")
                            .optOutKeywords("opt_out_keywords")
                            .optOutMessage("xxxxxxxxxxxxxxxxxxxx")
                            .privacyPolicyLink("privacy_policy_link")
                            .termsAndConditionsLink("terms_and_conditions_link")
                            .addUseCase(
                                MarketCompliance.Campaign.UseCase.builder()
                                    .addSampleMessage(JsonValue.from(mapOf<String, Any>()))
                                    .useCase(
                                        MarketCompliance.Campaign.UseCase.InnerUseCase.MARKETING
                                    )
                                    .build()
                            )
                            .volume("volume")
                            .build()
                    )
                    .build()
            )
        assertThat(body.description()).isEmpty
        assertThat(body.name()).contains("Example Retail")
        assertThat(body.notifications()).isEmpty
        assertThat(body.shortName()).contains("Example")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = SenderProfileCreateParams.builder().build()

        val body = params._body()
    }
}
