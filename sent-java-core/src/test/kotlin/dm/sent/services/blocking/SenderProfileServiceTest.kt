// File generated from our OpenAPI spec by Stainless.

package dm.sent.services.blocking

import dm.sent.client.okhttp.SentOkHttpClient
import dm.sent.core.JsonValue
import dm.sent.models.channels.sms.MarketCompliance
import dm.sent.models.channels.sms.SmsNumberRequest
import dm.sent.models.senderprofiles.SenderProfileChannels
import dm.sent.models.senderprofiles.SenderProfileCreateParams
import dm.sent.models.senderprofiles.SenderProfileDeleteParams
import dm.sent.models.senderprofiles.SenderProfileListParams
import dm.sent.models.senderprofiles.SenderProfileRetrieveParams
import dm.sent.models.senderprofiles.SenderProfileSms
import dm.sent.models.senderprofiles.SenderProfileUpdateParams
import dm.sent.models.senderprofiles.SenderProfileWhatsapp
import dm.sent.models.webhooks.MutationRequest
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class SenderProfileServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
      val client = SentOkHttpClient.builder()
          .apiKey("My API Key")
          .build()
      val senderProfileService = client.senderProfiles()

      val apiResponseOfSenderProfile = senderProfileService.create(SenderProfileCreateParams.builder()
          .idempotencyKey("req_abc123_retry1")
          .sandbox(false)
          .agentTemplateId(null)
          .billing(null)
          .channels(SenderProfileChannels.builder()
              .rcs(JsonValue.from(mapOf<String, Any>()))
              .sms(SenderProfileSms.builder()
                  .country("US")
                  .numberType(SenderProfileSms.NumberType.TEN_DLC)
                  .addAreaCode("string")
                  .addNumber(SmsNumberRequest.builder()
                      .areaCode("area_code")
                      .quantity(1)
                      .build())
                  .senderValue("sender_value")
                  .build())
              .whatsapp(SenderProfileWhatsapp.builder()
                  .wabaId("P")
                  .phoneNumberId("x")
                  .build())
              .build())
          .compliance(MarketCompliance.builder()
              .brand(MarketCompliance.Brand.builder()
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
                  .build())
              .campaign(MarketCompliance.Campaign.builder()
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
                  .addUseCase(MarketCompliance.Campaign.UseCase.builder()
                      .addSampleMessage("xxxxxxxxxxxxxxxxxxxx")
                      .useCase(MarketCompliance.Campaign.UseCase.InnerUseCase.MARKETING)
                      .build())
                  .volume("volume")
                  .build())
              .build())
          .description(null)
          .name("Example Retail")
          .notifications(null)
          .shortName("Example")
          .build())

      apiResponseOfSenderProfile.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
      val client = SentOkHttpClient.builder()
          .apiKey("My API Key")
          .build()
      val senderProfileService = client.senderProfiles()

      val apiResponseOfSenderProfile = senderProfileService.retrieve("770e8400-e29b-41d4-a716-446655440002")

      apiResponseOfSenderProfile.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
      val client = SentOkHttpClient.builder()
          .apiKey("My API Key")
          .build()
      val senderProfileService = client.senderProfiles()

      val apiResponseOfSenderProfile = senderProfileService.update(SenderProfileUpdateParams.builder()
          .id("770e8400-e29b-41d4-a716-446655440002")
          .idempotencyKey("req_abc123_retry1")
          .sandbox(false)
          .description(null)
          .name("Example Retail Renamed")
          .notifications(SenderProfileUpdateParams.Notifications.ORGANIZATION)
          .shortName("EXMPL")
          .build())

      apiResponseOfSenderProfile.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
      val client = SentOkHttpClient.builder()
          .apiKey("My API Key")
          .build()
      val senderProfileService = client.senderProfiles()

      val page = senderProfileService.list()

      page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
      val client = SentOkHttpClient.builder()
          .apiKey("My API Key")
          .build()
      val senderProfileService = client.senderProfiles()

      senderProfileService.delete(SenderProfileDeleteParams.builder()
          .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
          .mutationRequest(MutationRequest.builder()
              .sandbox(false)
              .build())
          .build())
    }
}
