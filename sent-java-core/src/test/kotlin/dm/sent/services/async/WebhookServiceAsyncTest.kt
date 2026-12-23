// File generated from our OpenAPI spec by Stainless.

package dm.sent.services.async

import dm.sent.client.okhttp.SentOkHttpClientAsync
import dm.sent.core.JsonValue
import dm.sent.models.webhooks.MutationRequest
import dm.sent.models.webhooks.WebhookCreateParams
import dm.sent.models.webhooks.WebhookDeleteParams
import dm.sent.models.webhooks.WebhookListEventTypesParams
import dm.sent.models.webhooks.WebhookRetrieveParams
import dm.sent.models.webhooks.WebhookRotateSecretParams
import dm.sent.models.webhooks.WebhookSenderProfileConfig
import dm.sent.models.webhooks.WebhookTestParams
import dm.sent.models.webhooks.WebhookToggleStatusParams
import dm.sent.models.webhooks.WebhookUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class WebhookServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = SentOkHttpClientAsync.builder().apiKey("My API Key").build()
        val webhookServiceAsync = client.webhooks()

        val apiResponseWebhookFuture =
            webhookServiceAsync.create(
                WebhookCreateParams.builder()
                    .idempotencyKey("req_abc123_retry1")
                    .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .sandbox(false)
                    .agentId(null)
                    .displayName("Order Notifications")
                    .endpointUrl("https://example.com/webhooks/orders")
                    .eventFilters(
                        WebhookCreateParams.EventFilters.builder()
                            .putAdditionalProperty(
                                "message",
                                JsonValue.from(listOf("delivered", "failed")),
                            )
                            .putAdditionalProperty(
                                "templates",
                                JsonValue.from(listOf("approved", "rejected")),
                            )
                            .build()
                    )
                    .eventTypes(listOf("contact", "message", "templates"))
                    .isInheritable(false)
                    .retryCount(3)
                    .senderProfile(
                        WebhookSenderProfileConfig.builder()
                            .eventFilters(
                                WebhookSenderProfileConfig.EventFilters.builder()
                                    .putAdditionalProperty("foo", JsonValue.from(listOf("string")))
                                    .build()
                            )
                            .addEventType("string")
                            .build()
                    )
                    .timeoutSeconds(30)
                    .webhookVersion(null)
                    .build()
            )

        val apiResponseWebhook = apiResponseWebhookFuture.get()
        apiResponseWebhook.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = SentOkHttpClientAsync.builder().apiKey("My API Key").build()
        val webhookServiceAsync = client.webhooks()

        val apiResponseWebhookFuture =
            webhookServiceAsync.retrieve(
                WebhookRetrieveParams.builder()
                    .id("d4f5a6b7-c8d9-4e0f-a1b2-c3d4e5f6a7b8")
                    .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val apiResponseWebhook = apiResponseWebhookFuture.get()
        apiResponseWebhook.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = SentOkHttpClientAsync.builder().apiKey("My API Key").build()
        val webhookServiceAsync = client.webhooks()

        val apiResponseWebhookFuture =
            webhookServiceAsync.update(
                WebhookUpdateParams.builder()
                    .id("d4f5a6b7-c8d9-4e0f-a1b2-c3d4e5f6a7b8")
                    .idempotencyKey("req_abc123_retry1")
                    .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .sandbox(false)
                    .displayName("Updated Order Notifications")
                    .endpointUrl("https://example.com/webhooks/orders-v2")
                    .eventFilters(
                        WebhookUpdateParams.EventFilters.builder()
                            .putAdditionalProperty(
                                "message",
                                JsonValue.from(listOf("delivered", "failed")),
                            )
                            .build()
                    )
                    .eventTypes(listOf("contact", "message", "templates"))
                    .isInheritable(null)
                    .retryCount(5)
                    .senderProfile(
                        WebhookSenderProfileConfig.builder()
                            .eventFilters(
                                WebhookSenderProfileConfig.EventFilters.builder()
                                    .putAdditionalProperty("foo", JsonValue.from(listOf("string")))
                                    .build()
                            )
                            .addEventType("string")
                            .build()
                    )
                    .timeoutSeconds(60)
                    .build()
            )

        val apiResponseWebhook = apiResponseWebhookFuture.get()
        apiResponseWebhook.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = SentOkHttpClientAsync.builder().apiKey("My API Key").build()
        val webhookServiceAsync = client.webhooks()

        val pageFuture = webhookServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = SentOkHttpClientAsync.builder().apiKey("My API Key").build()
        val webhookServiceAsync = client.webhooks()

        val future =
            webhookServiceAsync.delete(
                WebhookDeleteParams.builder()
                    .id("d4f5a6b7-c8d9-4e0f-a1b2-c3d4e5f6a7b8")
                    .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .mutationRequest(MutationRequest.builder().sandbox(false).build())
                    .build()
            )

        val response = future.get()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun listEventTypes() {
        val client = SentOkHttpClientAsync.builder().apiKey("My API Key").build()
        val webhookServiceAsync = client.webhooks()

        val apiResponseOfWebhookEventTypesListFuture =
            webhookServiceAsync.listEventTypes(
                WebhookListEventTypesParams.builder()
                    .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val apiResponseOfWebhookEventTypesList = apiResponseOfWebhookEventTypesListFuture.get()
        apiResponseOfWebhookEventTypesList.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun listEvents() {
        val client = SentOkHttpClientAsync.builder().apiKey("My API Key").build()
        val webhookServiceAsync = client.webhooks()

        val pageFuture = webhookServiceAsync.listEvents("d4f5a6b7-c8d9-4e0f-a1b2-c3d4e5f6a7b8")

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun rotateSecret() {
        val client = SentOkHttpClientAsync.builder().apiKey("My API Key").build()
        val webhookServiceAsync = client.webhooks()

        val apiResponseOfWebhookSecretFuture =
            webhookServiceAsync.rotateSecret(
                WebhookRotateSecretParams.builder()
                    .id("d4f5a6b7-c8d9-4e0f-a1b2-c3d4e5f6a7b8")
                    .idempotencyKey("req_abc123_retry1")
                    .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .mutationRequest(MutationRequest.builder().sandbox(false).build())
                    .build()
            )

        val apiResponseOfWebhookSecret = apiResponseOfWebhookSecretFuture.get()
        apiResponseOfWebhookSecret.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun test() {
        val client = SentOkHttpClientAsync.builder().apiKey("My API Key").build()
        val webhookServiceAsync = client.webhooks()

        val apiResponseOfWebhookTestFuture =
            webhookServiceAsync.test(
                WebhookTestParams.builder()
                    .id("d4f5a6b7-c8d9-4e0f-a1b2-c3d4e5f6a7b8")
                    .idempotencyKey("req_abc123_retry1")
                    .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .sandbox(false)
                    .eventType("message.sent")
                    .build()
            )

        val apiResponseOfWebhookTest = apiResponseOfWebhookTestFuture.get()
        apiResponseOfWebhookTest.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun toggleStatus() {
        val client = SentOkHttpClientAsync.builder().apiKey("My API Key").build()
        val webhookServiceAsync = client.webhooks()

        val apiResponseWebhookFuture =
            webhookServiceAsync.toggleStatus(
                WebhookToggleStatusParams.builder()
                    .id("d4f5a6b7-c8d9-4e0f-a1b2-c3d4e5f6a7b8")
                    .idempotencyKey("req_abc123_retry1")
                    .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .sandbox(false)
                    .isActive(false)
                    .build()
            )

        val apiResponseWebhook = apiResponseWebhookFuture.get()
        apiResponseWebhook.validate()
    }
}
