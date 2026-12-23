// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.channels.sms.tendlc

import dm.sent.core.JsonValue
import dm.sent.core.http.Headers
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TenDlcAddCampaignParamsTest {

    @Test
    fun create() {
        TenDlcAddCampaignParams.builder()
            .idempotencyKey("req_abc123_retry1")
            .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .description("Appointment reminders for patients who opted in when booking.")
            .helpKeywords("HELP")
            .helpMessage("Example Clinic: Call +12125550100 for help. Reply STOP to opt out.")
            .messageFlow("Patients opt in on the booking form by checking a consent box.")
            .optInKeywords("START")
            .optInMessage("Example Clinic: You are subscribed to reminders. Reply STOP to opt out.")
            .optOutKeywords("STOP")
            .optOutMessage("Example Clinic: You have unsubscribed from reminders.")
            .privacyPolicyLink("https://example.com/privacy")
            .termsAndConditionsLink("https://example.com/terms")
            .addUseCase(
                TenDlcCampaignUseCase.builder()
                    .addSampleMessage(
                        JsonValue.from(
                            "Reminder: your appointment is tomorrow at 10:00. Reply STOP to opt out."
                        )
                    )
                    .useCase(TenDlcCampaignUseCase.UseCase.ACCOUNT_NOTIFICATION)
                    .build()
            )
            .volume("1000")
            .sandbox(false)
            .build()
    }

    @Test
    fun headers() {
        val params =
            TenDlcAddCampaignParams.builder()
                .idempotencyKey("req_abc123_retry1")
                .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .description("Appointment reminders for patients who opted in when booking.")
                .helpKeywords("HELP")
                .helpMessage("Example Clinic: Call +12125550100 for help. Reply STOP to opt out.")
                .messageFlow("Patients opt in on the booking form by checking a consent box.")
                .optInKeywords("START")
                .optInMessage(
                    "Example Clinic: You are subscribed to reminders. Reply STOP to opt out."
                )
                .optOutKeywords("STOP")
                .optOutMessage("Example Clinic: You have unsubscribed from reminders.")
                .privacyPolicyLink("https://example.com/privacy")
                .termsAndConditionsLink("https://example.com/terms")
                .addUseCase(
                    TenDlcCampaignUseCase.builder()
                        .addSampleMessage(
                            JsonValue.from(
                                "Reminder: your appointment is tomorrow at 10:00. Reply STOP to opt out."
                            )
                        )
                        .useCase(TenDlcCampaignUseCase.UseCase.ACCOUNT_NOTIFICATION)
                        .build()
                )
                .volume("1000")
                .sandbox(false)
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                Headers.builder()
                    .put("Idempotency-Key", "req_abc123_retry1")
                    .put("x-profile-id", "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params =
            TenDlcAddCampaignParams.builder()
                .idempotencyKey("req_abc123_retry1")
                .description("Appointment reminders for patients who opted in when booking.")
                .helpKeywords("HELP")
                .helpMessage("Example Clinic: Call +12125550100 for help. Reply STOP to opt out.")
                .messageFlow("Patients opt in on the booking form by checking a consent box.")
                .optInKeywords("START")
                .optInMessage(
                    "Example Clinic: You are subscribed to reminders. Reply STOP to opt out."
                )
                .optOutKeywords("STOP")
                .optOutMessage("Example Clinic: You have unsubscribed from reminders.")
                .privacyPolicyLink("https://example.com/privacy")
                .termsAndConditionsLink("https://example.com/terms")
                .addUseCase(
                    TenDlcCampaignUseCase.builder()
                        .addSampleMessage(
                            JsonValue.from(
                                "Reminder: your appointment is tomorrow at 10:00. Reply STOP to opt out."
                            )
                        )
                        .useCase(TenDlcCampaignUseCase.UseCase.ACCOUNT_NOTIFICATION)
                        .build()
                )
                .volume("1000")
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(Headers.builder().put("Idempotency-Key", "req_abc123_retry1").build())
    }

    @Test
    fun body() {
        val params =
            TenDlcAddCampaignParams.builder()
                .idempotencyKey("req_abc123_retry1")
                .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .description("Appointment reminders for patients who opted in when booking.")
                .helpKeywords("HELP")
                .helpMessage("Example Clinic: Call +12125550100 for help. Reply STOP to opt out.")
                .messageFlow("Patients opt in on the booking form by checking a consent box.")
                .optInKeywords("START")
                .optInMessage(
                    "Example Clinic: You are subscribed to reminders. Reply STOP to opt out."
                )
                .optOutKeywords("STOP")
                .optOutMessage("Example Clinic: You have unsubscribed from reminders.")
                .privacyPolicyLink("https://example.com/privacy")
                .termsAndConditionsLink("https://example.com/terms")
                .addUseCase(
                    TenDlcCampaignUseCase.builder()
                        .addSampleMessage(
                            JsonValue.from(
                                "Reminder: your appointment is tomorrow at 10:00. Reply STOP to opt out."
                            )
                        )
                        .useCase(TenDlcCampaignUseCase.UseCase.ACCOUNT_NOTIFICATION)
                        .build()
                )
                .volume("1000")
                .sandbox(false)
                .build()

        val body = params._body()

        assertThat(body.description())
            .isEqualTo("Appointment reminders for patients who opted in when booking.")
        assertThat(body.helpKeywords()).isEqualTo("HELP")
        assertThat(body.helpMessage())
            .isEqualTo("Example Clinic: Call +12125550100 for help. Reply STOP to opt out.")
        assertThat(body.messageFlow())
            .isEqualTo("Patients opt in on the booking form by checking a consent box.")
        assertThat(body.optInKeywords()).isEqualTo("START")
        assertThat(body.optInMessage())
            .isEqualTo("Example Clinic: You are subscribed to reminders. Reply STOP to opt out.")
        assertThat(body.optOutKeywords()).isEqualTo("STOP")
        assertThat(body.optOutMessage())
            .isEqualTo("Example Clinic: You have unsubscribed from reminders.")
        assertThat(body.privacyPolicyLink()).isEqualTo("https://example.com/privacy")
        assertThat(body.termsAndConditionsLink()).isEqualTo("https://example.com/terms")
        assertThat(body.useCases())
            .containsExactly(
                TenDlcCampaignUseCase.builder()
                    .addSampleMessage(
                        JsonValue.from(
                            "Reminder: your appointment is tomorrow at 10:00. Reply STOP to opt out."
                        )
                    )
                    .useCase(TenDlcCampaignUseCase.UseCase.ACCOUNT_NOTIFICATION)
                    .build()
            )
        assertThat(body.volume()).isEqualTo("1000")
        assertThat(body.sandbox()).contains(false)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            TenDlcAddCampaignParams.builder()
                .idempotencyKey("req_abc123_retry1")
                .description("Appointment reminders for patients who opted in when booking.")
                .helpKeywords("HELP")
                .helpMessage("Example Clinic: Call +12125550100 for help. Reply STOP to opt out.")
                .messageFlow("Patients opt in on the booking form by checking a consent box.")
                .optInKeywords("START")
                .optInMessage(
                    "Example Clinic: You are subscribed to reminders. Reply STOP to opt out."
                )
                .optOutKeywords("STOP")
                .optOutMessage("Example Clinic: You have unsubscribed from reminders.")
                .privacyPolicyLink("https://example.com/privacy")
                .termsAndConditionsLink("https://example.com/terms")
                .addUseCase(
                    TenDlcCampaignUseCase.builder()
                        .addSampleMessage(
                            JsonValue.from(
                                "Reminder: your appointment is tomorrow at 10:00. Reply STOP to opt out."
                            )
                        )
                        .useCase(TenDlcCampaignUseCase.UseCase.ACCOUNT_NOTIFICATION)
                        .build()
                )
                .volume("1000")
                .build()

        val body = params._body()

        assertThat(body.description())
            .isEqualTo("Appointment reminders for patients who opted in when booking.")
        assertThat(body.helpKeywords()).isEqualTo("HELP")
        assertThat(body.helpMessage())
            .isEqualTo("Example Clinic: Call +12125550100 for help. Reply STOP to opt out.")
        assertThat(body.messageFlow())
            .isEqualTo("Patients opt in on the booking form by checking a consent box.")
        assertThat(body.optInKeywords()).isEqualTo("START")
        assertThat(body.optInMessage())
            .isEqualTo("Example Clinic: You are subscribed to reminders. Reply STOP to opt out.")
        assertThat(body.optOutKeywords()).isEqualTo("STOP")
        assertThat(body.optOutMessage())
            .isEqualTo("Example Clinic: You have unsubscribed from reminders.")
        assertThat(body.privacyPolicyLink()).isEqualTo("https://example.com/privacy")
        assertThat(body.termsAndConditionsLink()).isEqualTo("https://example.com/terms")
        assertThat(body.useCases())
            .containsExactly(
                TenDlcCampaignUseCase.builder()
                    .addSampleMessage(
                        JsonValue.from(
                            "Reminder: your appointment is tomorrow at 10:00. Reply STOP to opt out."
                        )
                    )
                    .useCase(TenDlcCampaignUseCase.UseCase.ACCOUNT_NOTIFICATION)
                    .build()
            )
        assertThat(body.volume()).isEqualTo("1000")
    }
}
