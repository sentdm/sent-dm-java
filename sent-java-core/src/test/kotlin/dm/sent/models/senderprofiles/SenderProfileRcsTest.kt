// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.senderprofiles

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.jsonMapper
import dm.sent.models.channels.rcs.RcsAddress
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SenderProfileRcsTest {

    @Test
    fun create() {
        val senderProfileRcs =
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

        assertThat(senderProfileRcs.description()).isEqualTo("P")
        assertThat(senderProfileRcs.agentUseCase()).contains("P")
        assertThat(senderProfileRcs.bannerUrl()).contains("https://")
        assertThat(senderProfileRcs.billingCategory()).contains("billing_category")
        assertThat(senderProfileRcs.brandColor()).contains("#e1cb97")
        assertThat(senderProfileRcs.brandEmail()).contains("P")
        assertThat(senderProfileRcs.brandName()).contains("P")
        assertThat(senderProfileRcs.brandPhoneNumber()).contains("P")
        assertThat(senderProfileRcs.briefCompanyDescription()).contains("P")
        assertThat(senderProfileRcs.companyEin()).contains("P")
        assertThat(senderProfileRcs.contactNameAndTitle()).contains("P")
        assertThat(senderProfileRcs.customerSupportEmail()).contains("P")
        assertThat(senderProfileRcs.customerSupportPhoneNumber()).contains("P")
        assertThat(senderProfileRcs.displayName()).contains("P")
        assertThat(senderProfileRcs.entityType()).contains("P")
        assertThat(senderProfileRcs.helpMessage()).contains("P")
        assertThat(senderProfileRcs.hostingRegion()).contains("hosting_region")
        assertThat(senderProfileRcs.logoUrl()).contains("https://")
        assertThat(senderProfileRcs.officialAddress())
            .contains(
                RcsAddress.builder()
                    .city("city")
                    .country("country")
                    .postalCode("postal_code")
                    .state("state")
                    .street("street")
                    .build()
            )
        assertThat(senderProfileRcs.optInProcessDescription()).contains("P")
        assertThat(senderProfileRcs.optInScreenshotUrl()).contains("opt_in_screenshot_url")
        assertThat(senderProfileRcs.privacyPolicyUrl()).contains("https://")
        assertThat(senderProfileRcs.sampleMessages().getOrNull()).containsExactly("string")
        assertThat(senderProfileRcs.startMessage()).contains("P")
        assertThat(senderProfileRcs.stopMessage()).contains("P")
        assertThat(senderProfileRcs.termsAndConditionsUrl()).contains("https://")
        assertThat(senderProfileRcs.websiteUrl()).contains("https://")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val senderProfileRcs =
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

        val roundtrippedSenderProfileRcs =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(senderProfileRcs),
                jacksonTypeRef<SenderProfileRcs>(),
            )

        assertThat(roundtrippedSenderProfileRcs).isEqualTo(senderProfileRcs)
    }
}
