// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.senderprofiles

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.JsonValue
import dm.sent.core.jsonMapper
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.channels.rcs.RcsAddress
import dm.sent.models.senderprofiles.SenderProfileRcs
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class SenderProfileRcsTest {

    @Test
    fun ofUnionMember0() {
      val unionMember0 = SenderProfileRcs.UnionMember0.builder()
          .agentUseCase(SenderProfileRcs.UnionMember0.AgentUseCase.VERIFICATION)
          .bannerUrl("https://")
          .billingCategory(SenderProfileRcs.UnionMember0.BillingCategory.CONVERSATIONAL)
          .brandColor("#e1cb97")
          .brandEmail("P")
          .brandName("P")
          .brandPhoneNumber("P")
          .briefCompanyDescription("P")
          .companyEin("P")
          .contactNameAndTitle("P")
          .customerSupportEmail("P")
          .customerSupportPhoneNumber("P")
          .description("P")
          .displayName("P")
          .entityType("P")
          .helpMessage("P")
          .hostingRegion(SenderProfileRcs.UnionMember0.HostingRegion.US)
          .logoUrl("https://")
          .officialAddress(RcsAddress.builder()
              .city("city")
              .country("country")
              .postalCode("postal_code")
              .state("state")
              .street("street")
              .build())
          .optInProcessDescription("P")
          .optInScreenshotUrl("opt_in_screenshot_url")
          .privacyPolicyUrl("https://")
          .addSampleMessage("string")
          .startMessage("P")
          .stopMessage("P")
          .termsAndConditionsUrl("https://")
          .websiteUrl("https://")
          .build()

      val senderProfileRcs = SenderProfileRcs.ofUnionMember0(unionMember0)

      assertThat(senderProfileRcs.unionMember0()).contains(unionMember0)
      assertThat(senderProfileRcs.unionMember1()).isEmpty
    }

    @Test
    fun ofUnionMember0Roundtrip() {
      val jsonMapper = jsonMapper()
      val senderProfileRcs = SenderProfileRcs.ofUnionMember0(SenderProfileRcs.UnionMember0.builder()
          .agentUseCase(SenderProfileRcs.UnionMember0.AgentUseCase.VERIFICATION)
          .bannerUrl("https://")
          .billingCategory(SenderProfileRcs.UnionMember0.BillingCategory.CONVERSATIONAL)
          .brandColor("#e1cb97")
          .brandEmail("P")
          .brandName("P")
          .brandPhoneNumber("P")
          .briefCompanyDescription("P")
          .companyEin("P")
          .contactNameAndTitle("P")
          .customerSupportEmail("P")
          .customerSupportPhoneNumber("P")
          .description("P")
          .displayName("P")
          .entityType("P")
          .helpMessage("P")
          .hostingRegion(SenderProfileRcs.UnionMember0.HostingRegion.US)
          .logoUrl("https://")
          .officialAddress(RcsAddress.builder()
              .city("city")
              .country("country")
              .postalCode("postal_code")
              .state("state")
              .street("street")
              .build())
          .optInProcessDescription("P")
          .optInScreenshotUrl("opt_in_screenshot_url")
          .privacyPolicyUrl("https://")
          .addSampleMessage("string")
          .startMessage("P")
          .stopMessage("P")
          .termsAndConditionsUrl("https://")
          .websiteUrl("https://")
          .build())

      val roundtrippedSenderProfileRcs = jsonMapper.readValue(jsonMapper.writeValueAsString(senderProfileRcs), jacksonTypeRef<SenderProfileRcs>())

      assertThat(roundtrippedSenderProfileRcs).isEqualTo(senderProfileRcs)
    }

    @Test
    fun ofUnionMember1() {
      val unionMember1 = SenderProfileRcs.UnionMember1.builder()
          .agentUseCase(SenderProfileRcs.UnionMember1.AgentUseCase.VERIFICATION)
          .bannerUrl("https://")
          .brandColor("#e1cb97")
          .brandEmail("P")
          .brandName("P")
          .brandPhoneNumber("P")
          .briefCompanyDescription("P")
          .companyEin("P")
          .contactNameAndTitle("P")
          .customerSupportEmail("P")
          .customerSupportPhoneNumber("P")
          .description("P")
          .displayName("P")
          .entityType("P")
          .helpMessage("P")
          .logoUrl("https://")
          .officialAddress(RcsAddress.builder()
              .city("city")
              .country("country")
              .postalCode("postal_code")
              .state("state")
              .street("street")
              .build())
          .optInProcessDescription("P")
          .privacyPolicyUrl("https://")
          .addSampleMessage("string")
          .startMessage("P")
          .stopMessage("P")
          .termsAndConditionsUrl("https://")
          .websiteUrl("https://")
          .billingCategory(SenderProfileRcs.UnionMember1.BillingCategory.CONVERSATIONAL)
          .hostingRegion(SenderProfileRcs.UnionMember1.HostingRegion.US)
          .optInScreenshotUrl("opt_in_screenshot_url")
          .build()

      val senderProfileRcs = SenderProfileRcs.ofUnionMember1(unionMember1)

      assertThat(senderProfileRcs.unionMember0()).isEmpty
      assertThat(senderProfileRcs.unionMember1()).contains(unionMember1)
    }

    @Test
    fun ofUnionMember1Roundtrip() {
      val jsonMapper = jsonMapper()
      val senderProfileRcs = SenderProfileRcs.ofUnionMember1(SenderProfileRcs.UnionMember1.builder()
          .agentUseCase(SenderProfileRcs.UnionMember1.AgentUseCase.VERIFICATION)
          .bannerUrl("https://")
          .brandColor("#e1cb97")
          .brandEmail("P")
          .brandName("P")
          .brandPhoneNumber("P")
          .briefCompanyDescription("P")
          .companyEin("P")
          .contactNameAndTitle("P")
          .customerSupportEmail("P")
          .customerSupportPhoneNumber("P")
          .description("P")
          .displayName("P")
          .entityType("P")
          .helpMessage("P")
          .logoUrl("https://")
          .officialAddress(RcsAddress.builder()
              .city("city")
              .country("country")
              .postalCode("postal_code")
              .state("state")
              .street("street")
              .build())
          .optInProcessDescription("P")
          .privacyPolicyUrl("https://")
          .addSampleMessage("string")
          .startMessage("P")
          .stopMessage("P")
          .termsAndConditionsUrl("https://")
          .websiteUrl("https://")
          .billingCategory(SenderProfileRcs.UnionMember1.BillingCategory.CONVERSATIONAL)
          .hostingRegion(SenderProfileRcs.UnionMember1.HostingRegion.US)
          .optInScreenshotUrl("opt_in_screenshot_url")
          .build())

      val roundtrippedSenderProfileRcs = jsonMapper.readValue(jsonMapper.writeValueAsString(senderProfileRcs), jacksonTypeRef<SenderProfileRcs>())

      assertThat(roundtrippedSenderProfileRcs).isEqualTo(senderProfileRcs)
    }

    enum class IncompatibleJsonShapeTestCase(
        val value: JsonValue
    ) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf(
          "invalid", "array"
        ))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
      val senderProfileRcs = jsonMapper().convertValue(testCase.value, jacksonTypeRef<SenderProfileRcs>())

      val e = assertThrows<SentInvalidDataException> {
        senderProfileRcs.validate()
      }
      assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
