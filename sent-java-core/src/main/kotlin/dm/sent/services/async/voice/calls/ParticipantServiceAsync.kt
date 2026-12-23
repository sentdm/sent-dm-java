// File generated from our OpenAPI spec by Stainless.

package dm.sent.services.async.voice.calls

import dm.sent.core.ClientOptions
import dm.sent.core.RequestOptions
import dm.sent.core.http.HttpResponse
import dm.sent.core.http.HttpResponseFor
import dm.sent.models.voice.calls.ApiResponseOfCall
import dm.sent.models.voice.calls.participants.ApiResponseOfListOfCallParticipant
import dm.sent.models.voice.calls.participants.ParticipantAddParams
import dm.sent.models.voice.calls.participants.ParticipantListParams
import dm.sent.models.voice.calls.participants.ParticipantRemoveAllParams
import dm.sent.models.voice.calls.participants.ParticipantRemoveParams
import dm.sent.models.voice.calls.participants.ParticipantUpdateParams
import dm.sent.services.async.voice.calls.ParticipantServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/**
 * Phone calls from the numbers you hold, driven by your own callback URL.
 *
 * `POST /v3/channels/voice` enables a number for calls, with the callback URL Sent asks what to do with each call on it, and `POST /v3/voice/tokens` mints a short-lived token that lets a user of your app place and receive calls as that number. When a call arrives or a caller presses a key, a signed question is POSTed to the callback URL and the answer decides the call; `POST /v3/channels/voice/{number}/test` checks the URL answers the way we need before a real call reaches it, and `POST /v3/channels/voice/{number}/rotate-secret` replaces the signing secret. The call events themselves (`call.completed` and the rest) arrive through your webhooks.
 *
 * Every call is a record under `/v3/voice/calls`: read it, list its recordings once one is ready, hang it up, start or stop recording, and add, mute or remove conference participants while it is live. A leg to a phone number runs for at most what your balance affords at the destination's rate.
 *
 * **Voice agents.** `POST /v3/voice/agents` creates an agent that answers calls through the Sent Voice Gateway: `session_type` says whether Sent carries the call as text (speech recognised and spoken for the agent) or as audio, `websocket_url` is where the gateway dials the agent for each call (leave it out and the agent dials in with your API key), and `tools`, `transfer_targets`, `fallback` and `limits` say what it may do on a call. The agent's `signing_secret` is shown on create and on `POST /v3/voice/agents/{id}/rotate-secret` only. Voices and languages for text sessions come from `GET /v3/voice/voices`. A number takes calls to an agent once it is bound to it on `/v3/channels/voice`.
 */
interface ParticipantServiceAsync {

    /** Returns a view of this service that provides access to raw HTTP responses for each method. */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ParticipantServiceAsync

    /** Mutes or unmutes one participant of the conference room a live call is in, named by the participant's own call id from the participants list: send muted true to silence them, muted false to let them be heard again. Muting a participant who is already muted succeeds, as does unmuting one who is not. A participant who is not in this call's room answers 404. A call that has ended answers 409, as does a call that is not in a conference. */
    fun update(participantId: String, params: ParticipantUpdateParams): CompletableFuture<Void?> =
        update(
          participantId,
          params,
          RequestOptions.none(),
        )

    /** @see update */
    fun update(participantId: String, params: ParticipantUpdateParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<Void?> =
        update(
          params.toBuilder()
              .participantId(participantId)
              .build(), requestOptions
        )

    /** @see update */
    fun update(params: ParticipantUpdateParams): CompletableFuture<Void?> =
        update(
          params, RequestOptions.none()
        )

    /** @see update */
    fun update(params: ParticipantUpdateParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<Void?>

    /** Lists who is in the conference room one of your live calls is in: each participant's own call id, who they are, whether the room mutes them, and how long they have been connected. The call itself is one of the participants. Use a participant's id to mute or remove them; it is also a call id, so GET /v3/voice/calls/{id} accepts it. A call that has ended answers 409, as does a call that is not in a conference. */
    fun list(id: String): CompletableFuture<ApiResponseOfListOfCallParticipant> =
        list(
          id, ParticipantListParams.none()
        )

    /** @see list */
    fun list(id: String, params: ParticipantListParams = ParticipantListParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<ApiResponseOfListOfCallParticipant> =
        list(
          params.toBuilder()
              .id(id)
              .build(), requestOptions
        )

    /** @see list */
    fun list(id: String, params: ParticipantListParams = ParticipantListParams.none()): CompletableFuture<ApiResponseOfListOfCallParticipant> =
        list(
          id,
          params,
          RequestOptions.none(),
        )

    /** @see list */
    fun list(params: ParticipantListParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<ApiResponseOfListOfCallParticipant>

    /** @see list */
    fun list(params: ParticipantListParams): CompletableFuture<ApiResponseOfListOfCallParticipant> =
        list(
          params, RequestOptions.none()
        )

    /** @see list */
    fun list(id: String, requestOptions: RequestOptions): CompletableFuture<ApiResponseOfListOfCallParticipant> =
        list(
          id,
          ParticipantListParams.none(),
          requestOptions,
        )

    /** Dials one of your app users or a phone number into a call that is in a conference room, and answers with the participant's own call record. Use `DELETE /v3/voice/calls/{id}/participants/{participantId}` to remove an app user. Hangup returns 409 for a participant without a phone leg. Every participant needs a payment method on file and a positive balance. A phone participant is called from caller_id, which must be one of your numbers, or from the call's owning number when omitted, and needs a destination you may call. Only a call your answer connected to a conference can take participants: a call connected to a user or a number answers 409. */
    fun add(id: String): CompletableFuture<ApiResponseOfCall> =
        add(
          id, ParticipantAddParams.none()
        )

    /** @see add */
    fun add(id: String, params: ParticipantAddParams = ParticipantAddParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<ApiResponseOfCall> =
        add(
          params.toBuilder()
              .id(id)
              .build(), requestOptions
        )

    /** @see add */
    fun add(id: String, params: ParticipantAddParams = ParticipantAddParams.none()): CompletableFuture<ApiResponseOfCall> =
        add(
          id,
          params,
          RequestOptions.none(),
        )

    /** @see add */
    fun add(params: ParticipantAddParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<ApiResponseOfCall>

    /** @see add */
    fun add(params: ParticipantAddParams): CompletableFuture<ApiResponseOfCall> =
        add(
          params, RequestOptions.none()
        )

    /** @see add */
    fun add(id: String, requestOptions: RequestOptions): CompletableFuture<ApiResponseOfCall> =
        add(
          id,
          ParticipantAddParams.none(),
          requestOptions,
        )

    /** Removes one participant from the conference room a live call is in, named by the participant's own call id from the participants list. Their leg ends and is reported through call.completed like any other call; everyone else stays connected. A participant who is not in this call's room answers 404. A call that has ended answers 409, as does a call that is not in a conference. */
    fun remove(participantId: String, params: ParticipantRemoveParams): CompletableFuture<Void?> =
        remove(
          participantId,
          params,
          RequestOptions.none(),
        )

    /** @see remove */
    fun remove(participantId: String, params: ParticipantRemoveParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<Void?> =
        remove(
          params.toBuilder()
              .participantId(participantId)
              .build(), requestOptions
        )

    /** @see remove */
    fun remove(params: ParticipantRemoveParams): CompletableFuture<Void?> =
        remove(
          params, RequestOptions.none()
        )

    /** @see remove */
    fun remove(params: ParticipantRemoveParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<Void?>

    /** Removes every participant from the conference room a live call is in, the call itself included. Every leg ends and is reported through call.completed like any other call. A room that is already empty answers 204 as well. A call that has ended answers 409, as does a call that is not in a conference. */
    fun removeAll(id: String): CompletableFuture<Void?> =
        removeAll(
          id, ParticipantRemoveAllParams.none()
        )

    /** @see removeAll */
    fun removeAll(id: String, params: ParticipantRemoveAllParams = ParticipantRemoveAllParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<Void?> =
        removeAll(
          params.toBuilder()
              .id(id)
              .build(), requestOptions
        )

    /** @see removeAll */
    fun removeAll(id: String, params: ParticipantRemoveAllParams = ParticipantRemoveAllParams.none()): CompletableFuture<Void?> =
        removeAll(
          id,
          params,
          RequestOptions.none(),
        )

    /** @see removeAll */
    fun removeAll(params: ParticipantRemoveAllParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<Void?>

    /** @see removeAll */
    fun removeAll(params: ParticipantRemoveAllParams): CompletableFuture<Void?> =
        removeAll(
          params, RequestOptions.none()
        )

    /** @see removeAll */
    fun removeAll(id: String, requestOptions: RequestOptions): CompletableFuture<Void?> =
        removeAll(
          id,
          ParticipantRemoveAllParams.none(),
          requestOptions,
        )

    /** A view of [ParticipantServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ParticipantServiceAsync.WithRawResponse

        /** Returns a raw HTTP response for `patch /v3/voice/calls/{id}/participants/{participantId}`, but is otherwise the             same as [ParticipantServiceAsync.update]. */
        fun update(participantId: String, params: ParticipantUpdateParams): CompletableFuture<HttpResponse> =
            update(
              participantId,
              params,
              RequestOptions.none(),
            )

        /** @see update */
        fun update(participantId: String, params: ParticipantUpdateParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponse> =
            update(
              params.toBuilder()
                  .participantId(participantId)
                  .build(), requestOptions
            )

        /** @see update */
        fun update(params: ParticipantUpdateParams): CompletableFuture<HttpResponse> =
            update(
              params, RequestOptions.none()
            )

        /** @see update */
        fun update(params: ParticipantUpdateParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponse>

        /** Returns a raw HTTP response for `get /v3/voice/calls/{id}/participants`, but is otherwise the             same as [ParticipantServiceAsync.list]. */
        fun list(id: String): CompletableFuture<HttpResponseFor<ApiResponseOfListOfCallParticipant>> =
            list(
              id, ParticipantListParams.none()
            )

        /** @see list */
        fun list(id: String, params: ParticipantListParams = ParticipantListParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponseFor<ApiResponseOfListOfCallParticipant>> =
            list(
              params.toBuilder()
                  .id(id)
                  .build(), requestOptions
            )

        /** @see list */
        fun list(id: String, params: ParticipantListParams = ParticipantListParams.none()): CompletableFuture<HttpResponseFor<ApiResponseOfListOfCallParticipant>> =
            list(
              id,
              params,
              RequestOptions.none(),
            )

        /** @see list */
        fun list(params: ParticipantListParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponseFor<ApiResponseOfListOfCallParticipant>>

        /** @see list */
        fun list(params: ParticipantListParams): CompletableFuture<HttpResponseFor<ApiResponseOfListOfCallParticipant>> =
            list(
              params, RequestOptions.none()
            )

        /** @see list */
        fun list(id: String, requestOptions: RequestOptions): CompletableFuture<HttpResponseFor<ApiResponseOfListOfCallParticipant>> =
            list(
              id,
              ParticipantListParams.none(),
              requestOptions,
            )

        /** Returns a raw HTTP response for `post /v3/voice/calls/{id}/participants`, but is otherwise the             same as [ParticipantServiceAsync.add]. */
        fun add(id: String): CompletableFuture<HttpResponseFor<ApiResponseOfCall>> =
            add(
              id, ParticipantAddParams.none()
            )

        /** @see add */
        fun add(id: String, params: ParticipantAddParams = ParticipantAddParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponseFor<ApiResponseOfCall>> =
            add(
              params.toBuilder()
                  .id(id)
                  .build(), requestOptions
            )

        /** @see add */
        fun add(id: String, params: ParticipantAddParams = ParticipantAddParams.none()): CompletableFuture<HttpResponseFor<ApiResponseOfCall>> =
            add(
              id,
              params,
              RequestOptions.none(),
            )

        /** @see add */
        fun add(params: ParticipantAddParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponseFor<ApiResponseOfCall>>

        /** @see add */
        fun add(params: ParticipantAddParams): CompletableFuture<HttpResponseFor<ApiResponseOfCall>> =
            add(
              params, RequestOptions.none()
            )

        /** @see add */
        fun add(id: String, requestOptions: RequestOptions): CompletableFuture<HttpResponseFor<ApiResponseOfCall>> =
            add(
              id,
              ParticipantAddParams.none(),
              requestOptions,
            )

        /** Returns a raw HTTP response for `delete /v3/voice/calls/{id}/participants/{participantId}`, but is otherwise the             same as [ParticipantServiceAsync.remove]. */
        fun remove(participantId: String, params: ParticipantRemoveParams): CompletableFuture<HttpResponse> =
            remove(
              participantId,
              params,
              RequestOptions.none(),
            )

        /** @see remove */
        fun remove(participantId: String, params: ParticipantRemoveParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponse> =
            remove(
              params.toBuilder()
                  .participantId(participantId)
                  .build(), requestOptions
            )

        /** @see remove */
        fun remove(params: ParticipantRemoveParams): CompletableFuture<HttpResponse> =
            remove(
              params, RequestOptions.none()
            )

        /** @see remove */
        fun remove(params: ParticipantRemoveParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponse>

        /** Returns a raw HTTP response for `delete /v3/voice/calls/{id}/participants`, but is otherwise the             same as [ParticipantServiceAsync.removeAll]. */
        fun removeAll(id: String): CompletableFuture<HttpResponse> =
            removeAll(
              id, ParticipantRemoveAllParams.none()
            )

        /** @see removeAll */
        fun removeAll(id: String, params: ParticipantRemoveAllParams = ParticipantRemoveAllParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponse> =
            removeAll(
              params.toBuilder()
                  .id(id)
                  .build(), requestOptions
            )

        /** @see removeAll */
        fun removeAll(id: String, params: ParticipantRemoveAllParams = ParticipantRemoveAllParams.none()): CompletableFuture<HttpResponse> =
            removeAll(
              id,
              params,
              RequestOptions.none(),
            )

        /** @see removeAll */
        fun removeAll(params: ParticipantRemoveAllParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponse>

        /** @see removeAll */
        fun removeAll(params: ParticipantRemoveAllParams): CompletableFuture<HttpResponse> =
            removeAll(
              params, RequestOptions.none()
            )

        /** @see removeAll */
        fun removeAll(id: String, requestOptions: RequestOptions): CompletableFuture<HttpResponse> =
            removeAll(
              id,
              ParticipantRemoveAllParams.none(),
              requestOptions,
            )
    }
}
