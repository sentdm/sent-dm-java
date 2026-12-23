// File generated from our OpenAPI spec by Stainless.

package dm.sent.services.blocking

import dm.sent.core.ClientOptions
import dm.sent.core.RequestOptions
import dm.sent.core.checkRequired
import dm.sent.core.handlers.errorBodyHandler
import dm.sent.core.handlers.errorHandler
import dm.sent.core.handlers.jsonHandler
import dm.sent.core.http.HttpMethod
import dm.sent.core.http.HttpRequest
import dm.sent.core.http.HttpResponse
import dm.sent.core.http.HttpResponse.Handler
import dm.sent.core.http.HttpResponseFor
import dm.sent.core.http.json
import dm.sent.core.http.parseable
import dm.sent.core.prepare
import dm.sent.models.messages.ApiResponseOfCancelledMessage
import dm.sent.models.messages.ApiResponseOfMessage
import dm.sent.models.messages.ApiResponseOfMessageActivities
import dm.sent.models.messages.MessageCancelParams
import dm.sent.models.messages.MessageResendParams
import dm.sent.models.messages.MessageRetrieveActivitiesParams
import dm.sent.models.messages.MessageRetrieveStatusParams
import dm.sent.models.messages.MessageSendParams
import dm.sent.models.messages.MessageSendResponse
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/**
 * Send a message and follow what happened to it.
 *
 * One endpoint sends on any channel: pass `channel: "sent"` and we pick between SMS, WhatsApp and
 * RCS per recipient using your routing rules, or name a channel to pin it. A send is accepted
 * asynchronously — `POST /v3/messages` returns an id, and delivery is reported through `GET
 * /v3/messages/{id}`, its activities, or a webhook.
 *
 * **A message needs a sender.** What you can send, where, and at what cost is decided by the
 * markets under **Channels**. A `202` can be followed by a routing failure if there is no sender
 * for the destination. Check the individual message status.
 *
 * **A message can be resent.** `POST /v3/messages/{id}/resend` sends a finished message — typically
 * one BLOCKED for insufficient balance — again, as a new message with its own id. It is a new send,
 * not a free retry: every policy runs again, the new message is billed, and its status webhooks
 * fire for its own id. A FILTERED message is never resendable.
 *
 * **A scheduled message can be called off.** `POST /v3/messages/{id}/cancel` cancels a send you
 * scheduled with `scheduled_at`, as long as it has not been released yet. Cancelling is free, fires
 * `message.cancelled`, and is final — a cancelled message cannot be resent.
 */
class MessageServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    MessageService {

    private val withRawResponse: MessageService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): MessageService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): MessageService =
        MessageServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun cancel(
        params: MessageCancelParams,
        requestOptions: RequestOptions,
    ): ApiResponseOfCancelledMessage =
        // post /v3/messages/{id}/cancel
        withRawResponse().cancel(params, requestOptions).parse()

    override fun resend(
        params: MessageResendParams,
        requestOptions: RequestOptions,
    ): MessageSendResponse =
        // post /v3/messages/{id}/resend
        withRawResponse().resend(params, requestOptions).parse()

    override fun retrieveActivities(
        params: MessageRetrieveActivitiesParams,
        requestOptions: RequestOptions,
    ): ApiResponseOfMessageActivities =
        // get /v3/messages/{id}/activities
        withRawResponse().retrieveActivities(params, requestOptions).parse()

    override fun retrieveStatus(
        params: MessageRetrieveStatusParams,
        requestOptions: RequestOptions,
    ): ApiResponseOfMessage =
        // get /v3/messages/{id}
        withRawResponse().retrieveStatus(params, requestOptions).parse()

    override fun send(
        params: MessageSendParams,
        requestOptions: RequestOptions,
    ): MessageSendResponse =
        // post /v3/messages
        withRawResponse().send(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        MessageService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): MessageService.WithRawResponse =
            MessageServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val cancelHandler: Handler<ApiResponseOfCancelledMessage> =
            jsonHandler<ApiResponseOfCancelledMessage>(clientOptions.jsonMapper)

        override fun cancel(
            params: MessageCancelParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ApiResponseOfCancelledMessage> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v3", "messages", params._pathParam(0), "cancel")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { cancelHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val resendHandler: Handler<MessageSendResponse> =
            jsonHandler<MessageSendResponse>(clientOptions.jsonMapper)

        override fun resend(
            params: MessageResendParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MessageSendResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v3", "messages", params._pathParam(0), "resend")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { resendHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveActivitiesHandler: Handler<ApiResponseOfMessageActivities> =
            jsonHandler<ApiResponseOfMessageActivities>(clientOptions.jsonMapper)

        override fun retrieveActivities(
            params: MessageRetrieveActivitiesParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ApiResponseOfMessageActivities> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v3", "messages", params._pathParam(0), "activities")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveActivitiesHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveStatusHandler: Handler<ApiResponseOfMessage> =
            jsonHandler<ApiResponseOfMessage>(clientOptions.jsonMapper)

        override fun retrieveStatus(
            params: MessageRetrieveStatusParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ApiResponseOfMessage> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v3", "messages", params._pathParam(0))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveStatusHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val sendHandler: Handler<MessageSendResponse> =
            jsonHandler<MessageSendResponse>(clientOptions.jsonMapper)

        override fun send(
            params: MessageSendParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MessageSendResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v3", "messages")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { sendHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
