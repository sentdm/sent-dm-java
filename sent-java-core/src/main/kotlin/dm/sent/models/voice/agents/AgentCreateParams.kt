// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.voice.agents

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.BaseDeserializer
import dm.sent.core.BaseSerializer
import dm.sent.core.Enum
import dm.sent.core.ExcludeMissing
import dm.sent.core.JsonField
import dm.sent.core.JsonMissing
import dm.sent.core.JsonValue
import dm.sent.core.Params
import dm.sent.core.allMaxBy
import dm.sent.core.checkKnown
import dm.sent.core.getOrThrow
import dm.sent.core.http.Headers
import dm.sent.core.http.QueryParams
import dm.sent.core.toImmutable
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.voice.agents.AgentCreateParams
import dm.sent.models.voice.agents.VoiceAgentAudioSpec
import dm.sent.models.voice.agents.VoiceAgentLimitsSpec
import dm.sent.models.voice.agents.VoiceAgentPartySpec
import dm.sent.models.voice.agents.VoiceAgentSpeechSpec
import dm.sent.models.voice.agents.VoiceAgentTranscriptsSpec
import dm.sent.models.webhooks.MutationRequest
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Creates an agent that answers phone calls through the Sent Voice Gateway. `session_type` says whether Sent carries the call as text (the caller's speech recognised for the agent, the agent's text spoken) or as audio. With `websocket_url` the gateway dials your agent for each call and signs the handshake with the `signing_secret` this response returns; without it, your agent dials in with your API key and this agent's `id`.
 *
 * `tools`, `transfer_targets`, `fallback` and `limits` say what the agent may do on a call. Voices and languages for text sessions come from `GET /v3/voice/voices`. Calls reach the agent once a number is bound to it on `/v3/channels/voice`.
 *
 * `signing_secret` is shown here and on `POST /v3/voice/agents/{id}/rotate-secret` only; store it now. With `sandbox: true` the request is validated and the agent reported with `202`; nothing is written.
 */
class AgentCreateParams private constructor(
    private val idempotencyKey: String?,
    private val xProfileId: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,

) : Params {

    fun idempotencyKey(): Optional<String> = Optional.ofNullable(idempotencyKey)

    fun xProfileId(): Optional<String> = Optional.ofNullable(xProfileId)

    /**
     * Set to true to simulate this change. Validation can read live data. Rate limits and replay handling still apply.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun sandbox(): Optional<Boolean> = body.sandbox()

    /**
     * Audio sessions only: the sound format.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun audio(): Optional<Audio> = body.audio()

    /**
     * Who takes the call when the agent cannot: a phone number (kind: number). Omit it and such a
     * call hangs up.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun fallback(): Optional<Fallback> = body.fallback()

    /**
     * Text sessions only: what the caller hears as soon as the call is answered, before the agent's first
     * turn. 1 to 4,096 characters. Omit it and the agent speaks first.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun greeting(): Optional<String> = body.greeting()

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun limits(): Optional<Limits> = body.limits()

    /**
     * A name for your own reference, 1 to 100 characters.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun name(): Optional<String> = body.name()

    /**
     * text: Sent turns the caller's speech into text and the agent's text into speech, so the agent
     * exchanges text frames. audio: the agent receives and sends the sound itself.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun sessionType(): Optional<SessionType> = body.sessionType()

    /**
     * Text sessions only: how the caller is spoken to and listened to.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun speech(): Optional<Speech> = body.speech()

    /**
     * What the agent may do to the call: any of transfer, hangup, send_dtmf and
     * hold. Defaults to hangup and send_dtmf, plus transfer when transfer_targets has entries.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun tools(): Optional<List<String>> = body.tools()

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun transcripts(): Optional<Transcripts> = body.transcripts()

    /**
     * Where the agent may transfer a call to, up to 20 parties: a phone number (kind: number, E.164),
     * one of your app users (kind: user, the identity) or another of your agents (kind: agent,
     * its id). The agent can only transfer to a party listed here.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun transferTargets(): Optional<List<VoiceAgentPartySpec>> = body.transferTargets()

    /**
     * Where the gateway connects to the agent for each call: an absolute wss:// URL on a public host,
     * at most 2,048 characters. The host is looked up when the agent is saved and must resolve to a public
     * address. The handshake is signed with the agent's signing_secret. Leave it out and the agent
     * dials in instead, connecting to the gateway with your API key.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun websocketUrl(): Optional<String> = body.websocketUrl()

    /**
     * Returns the raw JSON value of [sandbox].
     *
     * Unlike [sandbox], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _sandbox(): JsonField<Boolean> = body._sandbox()

    /**
     * Returns the raw JSON value of [audio].
     *
     * Unlike [audio], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _audio(): JsonField<Audio> = body._audio()

    /**
     * Returns the raw JSON value of [fallback].
     *
     * Unlike [fallback], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _fallback(): JsonField<Fallback> = body._fallback()

    /**
     * Returns the raw JSON value of [greeting].
     *
     * Unlike [greeting], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _greeting(): JsonField<String> = body._greeting()

    /**
     * Returns the raw JSON value of [limits].
     *
     * Unlike [limits], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _limits(): JsonField<Limits> = body._limits()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    /**
     * Returns the raw JSON value of [sessionType].
     *
     * Unlike [sessionType], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _sessionType(): JsonField<SessionType> = body._sessionType()

    /**
     * Returns the raw JSON value of [speech].
     *
     * Unlike [speech], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _speech(): JsonField<Speech> = body._speech()

    /**
     * Returns the raw JSON value of [tools].
     *
     * Unlike [tools], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _tools(): JsonField<List<String>> = body._tools()

    /**
     * Returns the raw JSON value of [transcripts].
     *
     * Unlike [transcripts], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _transcripts(): JsonField<Transcripts> = body._transcripts()

    /**
     * Returns the raw JSON value of [transferTargets].
     *
     * Unlike [transferTargets], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _transferTargets(): JsonField<List<VoiceAgentPartySpec>> = body._transferTargets()

    /**
     * Returns the raw JSON value of [websocketUrl].
     *
     * Unlike [websocketUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _websocketUrl(): JsonField<String> = body._websocketUrl()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic
        fun none(): AgentCreateParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [AgentCreateParams]. */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [AgentCreateParams]. */
    class Builder internal constructor() {

        private var idempotencyKey: String? = null
        private var xProfileId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(agentCreateParams: AgentCreateParams) =
            apply {
                idempotencyKey = agentCreateParams.idempotencyKey
                xProfileId = agentCreateParams.xProfileId
                body = agentCreateParams.body.toBuilder()
                additionalHeaders = agentCreateParams.additionalHeaders.toBuilder()
                additionalQueryParams = agentCreateParams.additionalQueryParams.toBuilder()
            }

        fun idempotencyKey(idempotencyKey: String?) =
            apply {
                this.idempotencyKey = idempotencyKey
            }

        /** Alias for calling [Builder.idempotencyKey] with `idempotencyKey.orElse(null)`. */
        fun idempotencyKey(idempotencyKey: Optional<String>) = idempotencyKey(idempotencyKey.getOrNull())

        fun xProfileId(xProfileId: String?) =
            apply {
                this.xProfileId = xProfileId
            }

        /** Alias for calling [Builder.xProfileId] with `xProfileId.orElse(null)`. */
        fun xProfileId(xProfileId: Optional<String>) = xProfileId(xProfileId.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately. Otherwise,
         * it's more convenient to use the top-level setters instead:
         * - [sandbox]
         * - [audio]
         * - [fallback]
         * - [greeting]
         * - [limits]
         * - etc.
         */
        fun body(body: Body) =
            apply {
                this.body = body.toBuilder()
            }

        /** Set to true to simulate this change. Validation can read live data. Rate limits and replay handling still apply. */
        fun sandbox(sandbox: Boolean) =
            apply {
                body.sandbox(sandbox)
            }

        /**
         * Sets [Builder.sandbox] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sandbox] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sandbox(sandbox: JsonField<Boolean>) =
            apply {
                body.sandbox(sandbox)
            }

        /** Audio sessions only: the sound format. */
        fun audio(audio: Audio?) =
            apply {
                body.audio(audio)
            }

        /** Alias for calling [Builder.audio] with `audio.orElse(null)`. */
        fun audio(audio: Optional<Audio>) = audio(audio.getOrNull())

        /**
         * Sets [Builder.audio] to an arbitrary JSON value.
         *
         * You should usually call [Builder.audio] with a well-typed [Audio] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun audio(audio: JsonField<Audio>) =
            apply {
                body.audio(audio)
            }

        /** Alias for calling [audio] with `Audio.ofVoiceAgentAudioSpec(voiceAgentAudioSpec)`. */
        fun audio(voiceAgentAudioSpec: VoiceAgentAudioSpec) =
            apply {
                body.audio(voiceAgentAudioSpec)
            }

        /** Alias for calling [audio] with `Audio.ofJsonValue(jsonValue)`. */
        fun audio(jsonValue: JsonValue) =
            apply {
                body.audio(jsonValue)
            }

        /**
         * Who takes the call when the agent cannot: a phone number (kind: number). Omit it and such a
         * call hangs up.
         */
        fun fallback(fallback: Fallback?) =
            apply {
                body.fallback(fallback)
            }

        /** Alias for calling [Builder.fallback] with `fallback.orElse(null)`. */
        fun fallback(fallback: Optional<Fallback>) = fallback(fallback.getOrNull())

        /**
         * Sets [Builder.fallback] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fallback] with a well-typed [Fallback] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun fallback(fallback: JsonField<Fallback>) =
            apply {
                body.fallback(fallback)
            }

        /** Alias for calling [fallback] with `Fallback.ofVoiceAgentPartySpec(voiceAgentPartySpec)`. */
        fun fallback(voiceAgentPartySpec: VoiceAgentPartySpec) =
            apply {
                body.fallback(voiceAgentPartySpec)
            }

        /** Alias for calling [fallback] with `Fallback.ofJsonValue(jsonValue)`. */
        fun fallback(jsonValue: JsonValue) =
            apply {
                body.fallback(jsonValue)
            }

        /**
         * Text sessions only: what the caller hears as soon as the call is answered, before the agent's first
         * turn. 1 to 4,096 characters. Omit it and the agent speaks first.
         */
        fun greeting(greeting: String?) =
            apply {
                body.greeting(greeting)
            }

        /** Alias for calling [Builder.greeting] with `greeting.orElse(null)`. */
        fun greeting(greeting: Optional<String>) = greeting(greeting.getOrNull())

        /**
         * Sets [Builder.greeting] to an arbitrary JSON value.
         *
         * You should usually call [Builder.greeting] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun greeting(greeting: JsonField<String>) =
            apply {
                body.greeting(greeting)
            }

        fun limits(limits: Limits?) =
            apply {
                body.limits(limits)
            }

        /** Alias for calling [Builder.limits] with `limits.orElse(null)`. */
        fun limits(limits: Optional<Limits>) = limits(limits.getOrNull())

        /**
         * Sets [Builder.limits] to an arbitrary JSON value.
         *
         * You should usually call [Builder.limits] with a well-typed [Limits] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun limits(limits: JsonField<Limits>) =
            apply {
                body.limits(limits)
            }

        /** Alias for calling [limits] with `Limits.ofVoiceAgentLimitsSpec(voiceAgentLimitsSpec)`. */
        fun limits(voiceAgentLimitsSpec: VoiceAgentLimitsSpec) =
            apply {
                body.limits(voiceAgentLimitsSpec)
            }

        /** Alias for calling [limits] with `Limits.ofJsonValue(jsonValue)`. */
        fun limits(jsonValue: JsonValue) =
            apply {
                body.limits(jsonValue)
            }

        /** A name for your own reference, 1 to 100 characters. */
        fun name(name: String) =
            apply {
                body.name(name)
            }

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun name(name: JsonField<String>) =
            apply {
                body.name(name)
            }

        /**
         * text: Sent turns the caller's speech into text and the agent's text into speech, so the agent
         * exchanges text frames. audio: the agent receives and sends the sound itself.
         */
        fun sessionType(sessionType: SessionType) =
            apply {
                body.sessionType(sessionType)
            }

        /**
         * Sets [Builder.sessionType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sessionType] with a well-typed [SessionType] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sessionType(sessionType: JsonField<SessionType>) =
            apply {
                body.sessionType(sessionType)
            }

        /** Text sessions only: how the caller is spoken to and listened to. */
        fun speech(speech: Speech?) =
            apply {
                body.speech(speech)
            }

        /** Alias for calling [Builder.speech] with `speech.orElse(null)`. */
        fun speech(speech: Optional<Speech>) = speech(speech.getOrNull())

        /**
         * Sets [Builder.speech] to an arbitrary JSON value.
         *
         * You should usually call [Builder.speech] with a well-typed [Speech] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun speech(speech: JsonField<Speech>) =
            apply {
                body.speech(speech)
            }

        /** Alias for calling [speech] with `Speech.ofVoiceAgentSpeechSpec(voiceAgentSpeechSpec)`. */
        fun speech(voiceAgentSpeechSpec: VoiceAgentSpeechSpec) =
            apply {
                body.speech(voiceAgentSpeechSpec)
            }

        /** Alias for calling [speech] with `Speech.ofJsonValue(jsonValue)`. */
        fun speech(jsonValue: JsonValue) =
            apply {
                body.speech(jsonValue)
            }

        /**
         * What the agent may do to the call: any of transfer, hangup, send_dtmf and
         * hold. Defaults to hangup and send_dtmf, plus transfer when transfer_targets has entries.
         */
        fun tools(tools: List<String>?) =
            apply {
                body.tools(tools)
            }

        /** Alias for calling [Builder.tools] with `tools.orElse(null)`. */
        fun tools(tools: Optional<List<String>>) = tools(tools.getOrNull())

        /**
         * Sets [Builder.tools] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tools] with a well-typed `List<String>` value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun tools(tools: JsonField<List<String>>) =
            apply {
                body.tools(tools)
            }

        /**
         * Adds a single [String] to [tools].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addTool(tool: String) =
            apply {
                body.addTool(tool)
            }

        fun transcripts(transcripts: Transcripts?) =
            apply {
                body.transcripts(transcripts)
            }

        /** Alias for calling [Builder.transcripts] with `transcripts.orElse(null)`. */
        fun transcripts(transcripts: Optional<Transcripts>) = transcripts(transcripts.getOrNull())

        /**
         * Sets [Builder.transcripts] to an arbitrary JSON value.
         *
         * You should usually call [Builder.transcripts] with a well-typed [Transcripts] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun transcripts(transcripts: JsonField<Transcripts>) =
            apply {
                body.transcripts(transcripts)
            }

        /** Alias for calling [transcripts] with `Transcripts.ofVoiceAgentTranscriptsSpec(voiceAgentTranscriptsSpec)`. */
        fun transcripts(voiceAgentTranscriptsSpec: VoiceAgentTranscriptsSpec) =
            apply {
                body.transcripts(voiceAgentTranscriptsSpec)
            }

        /** Alias for calling [transcripts] with `Transcripts.ofJsonValue(jsonValue)`. */
        fun transcripts(jsonValue: JsonValue) =
            apply {
                body.transcripts(jsonValue)
            }

        /**
         * Where the agent may transfer a call to, up to 20 parties: a phone number (kind: number, E.164),
         * one of your app users (kind: user, the identity) or another of your agents (kind: agent,
         * its id). The agent can only transfer to a party listed here.
         */
        fun transferTargets(transferTargets: List<VoiceAgentPartySpec>?) =
            apply {
                body.transferTargets(transferTargets)
            }

        /** Alias for calling [Builder.transferTargets] with `transferTargets.orElse(null)`. */
        fun transferTargets(transferTargets: Optional<List<VoiceAgentPartySpec>>) = transferTargets(transferTargets.getOrNull())

        /**
         * Sets [Builder.transferTargets] to an arbitrary JSON value.
         *
         * You should usually call [Builder.transferTargets] with a well-typed `List<VoiceAgentPartySpec>` value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun transferTargets(transferTargets: JsonField<List<VoiceAgentPartySpec>>) =
            apply {
                body.transferTargets(transferTargets)
            }

        /**
         * Adds a single [VoiceAgentPartySpec] to [transferTargets].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addTransferTarget(transferTarget: VoiceAgentPartySpec) =
            apply {
                body.addTransferTarget(transferTarget)
            }

        /**
         * Where the gateway connects to the agent for each call: an absolute wss:// URL on a public host,
         * at most 2,048 characters. The host is looked up when the agent is saved and must resolve to a public
         * address. The handshake is signed with the agent's signing_secret. Leave it out and the agent
         * dials in instead, connecting to the gateway with your API key.
         */
        fun websocketUrl(websocketUrl: String?) =
            apply {
                body.websocketUrl(websocketUrl)
            }

        /** Alias for calling [Builder.websocketUrl] with `websocketUrl.orElse(null)`. */
        fun websocketUrl(websocketUrl: Optional<String>) = websocketUrl(websocketUrl.getOrNull())

        /**
         * Sets [Builder.websocketUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.websocketUrl] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun websocketUrl(websocketUrl: JsonField<String>) =
            apply {
                body.websocketUrl(websocketUrl)
            }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.additionalProperties(additionalBodyProperties)
            }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) =
            apply {
                body.putAdditionalProperty(
                  key, value
                )
            }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) =
            apply {
                body.removeAdditionalProperty(key)
            }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) =
            apply {
                body.removeAllAdditionalProperties(keys)
            }

        fun additionalHeaders(additionalHeaders: Headers) =
            apply {
                this.additionalHeaders.clear()
                putAllAdditionalHeaders(additionalHeaders)
            }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) =
            apply {
                this.additionalHeaders.clear()
                putAllAdditionalHeaders(additionalHeaders)
            }

        fun putAdditionalHeader(name: String, value: String) =
            apply {
                additionalHeaders.put(name, value)
            }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) =
            apply {
                additionalHeaders.put(name, values)
            }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) =
            apply {
                this.additionalHeaders.putAll(additionalHeaders)
            }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) =
            apply {
                this.additionalHeaders.putAll(additionalHeaders)
            }

        fun replaceAdditionalHeaders(name: String, value: String) =
            apply {
                additionalHeaders.replace(name, value)
            }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) =
            apply {
                additionalHeaders.replace(name, values)
            }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) =
            apply {
                this.additionalHeaders.replaceAll(additionalHeaders)
            }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) =
            apply {
                this.additionalHeaders.replaceAll(additionalHeaders)
            }

        fun removeAdditionalHeaders(name: String) =
            apply {
                additionalHeaders.remove(name)
            }

        fun removeAllAdditionalHeaders(names: Set<String>) =
            apply {
                additionalHeaders.removeAll(names)
            }

        fun additionalQueryParams(additionalQueryParams: QueryParams) =
            apply {
                this.additionalQueryParams.clear()
                putAllAdditionalQueryParams(additionalQueryParams)
            }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.clear()
                putAllAdditionalQueryParams(additionalQueryParams)
            }

        fun putAdditionalQueryParam(key: String, value: String) =
            apply {
                additionalQueryParams.put(key, value)
            }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) =
            apply {
                additionalQueryParams.put(key, values)
            }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) =
            apply {
                additionalQueryParams.replace(key, value)
            }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) =
            apply {
                additionalQueryParams.replace(key, values)
            }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) =
            apply {
                additionalQueryParams.remove(key)
            }

        fun removeAllAdditionalQueryParams(keys: Set<String>) =
            apply {
                additionalQueryParams.removeAll(keys)
            }

        /**
         * Returns an immutable instance of [AgentCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): AgentCreateParams =
            AgentCreateParams(
              idempotencyKey,
              xProfileId,
              body.build(),
              additionalHeaders.build(),
              additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers =
        Headers.builder()
            .apply {
                idempotencyKey?.let { put("Idempotency-Key", it) }
                xProfileId?.let { put("x-profile-id", it) }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams = additionalQueryParams

    /**
     * Creates a voice agent: what it takes for your agent to answer phone calls through the Sent Voice
     * Gateway. Only name and session_type are required; every other field has a default. An
     * object in the body (speech, audio, limits, transcripts, a party) takes the
     * members listed for it and no other: one it does not define is refused with 400, by name.
     */
    class Body @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val sandbox: JsonField<Boolean>,
        private val audio: JsonField<Audio>,
        private val fallback: JsonField<Fallback>,
        private val greeting: JsonField<String>,
        private val limits: JsonField<Limits>,
        private val name: JsonField<String>,
        private val sessionType: JsonField<SessionType>,
        private val speech: JsonField<Speech>,
        private val tools: JsonField<List<String>>,
        private val transcripts: JsonField<Transcripts>,
        private val transferTargets: JsonField<List<VoiceAgentPartySpec>>,
        private val websocketUrl: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("sandbox") @ExcludeMissing sandbox: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("audio") @ExcludeMissing audio: JsonField<Audio> = JsonMissing.of(),
            @JsonProperty("fallback") @ExcludeMissing fallback: JsonField<Fallback> = JsonMissing.of(),
            @JsonProperty("greeting") @ExcludeMissing greeting: JsonField<String> = JsonMissing.of(),
            @JsonProperty("limits") @ExcludeMissing limits: JsonField<Limits> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("session_type") @ExcludeMissing sessionType: JsonField<SessionType> = JsonMissing.of(),
            @JsonProperty("speech") @ExcludeMissing speech: JsonField<Speech> = JsonMissing.of(),
            @JsonProperty("tools") @ExcludeMissing tools: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("transcripts") @ExcludeMissing transcripts: JsonField<Transcripts> = JsonMissing.of(),
            @JsonProperty("transfer_targets") @ExcludeMissing transferTargets: JsonField<List<VoiceAgentPartySpec>> = JsonMissing.of(),
            @JsonProperty("websocket_url") @ExcludeMissing websocketUrl: JsonField<String> = JsonMissing.of()
        ) : this(
          sandbox,
          audio,
          fallback,
          greeting,
          limits,
          name,
          sessionType,
          speech,
          tools,
          transcripts,
          transferTargets,
          websocketUrl,
          mutableMapOf(),
        )

        fun toMutationRequest(): MutationRequest =
            MutationRequest.builder()
                .sandbox(sandbox)
                .build()

        /**
         * Set to true to simulate this change. Validation can read live data. Rate limits and replay handling still apply.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun sandbox(): Optional<Boolean> = sandbox.getOptional("sandbox")

        /**
         * Audio sessions only: the sound format.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun audio(): Optional<Audio> = audio.getOptional("audio")

        /**
         * Who takes the call when the agent cannot: a phone number (kind: number). Omit it and such a
         * call hangs up.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun fallback(): Optional<Fallback> = fallback.getOptional("fallback")

        /**
         * Text sessions only: what the caller hears as soon as the call is answered, before the agent's first
         * turn. 1 to 4,096 characters. Omit it and the agent speaks first.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun greeting(): Optional<String> = greeting.getOptional("greeting")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun limits(): Optional<Limits> = limits.getOptional("limits")

        /**
         * A name for your own reference, 1 to 100 characters.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

        /**
         * text: Sent turns the caller's speech into text and the agent's text into speech, so the agent
         * exchanges text frames. audio: the agent receives and sends the sound itself.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun sessionType(): Optional<SessionType> = sessionType.getOptional("session_type")

        /**
         * Text sessions only: how the caller is spoken to and listened to.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun speech(): Optional<Speech> = speech.getOptional("speech")

        /**
         * What the agent may do to the call: any of transfer, hangup, send_dtmf and
         * hold. Defaults to hangup and send_dtmf, plus transfer when transfer_targets has entries.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun tools(): Optional<List<String>> = tools.getOptional("tools")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun transcripts(): Optional<Transcripts> = transcripts.getOptional("transcripts")

        /**
         * Where the agent may transfer a call to, up to 20 parties: a phone number (kind: number, E.164),
         * one of your app users (kind: user, the identity) or another of your agents (kind: agent,
         * its id). The agent can only transfer to a party listed here.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun transferTargets(): Optional<List<VoiceAgentPartySpec>> = transferTargets.getOptional("transfer_targets")

        /**
         * Where the gateway connects to the agent for each call: an absolute wss:// URL on a public host,
         * at most 2,048 characters. The host is looked up when the agent is saved and must resolve to a public
         * address. The handshake is signed with the agent's signing_secret. Leave it out and the agent
         * dials in instead, connecting to the gateway with your API key.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun websocketUrl(): Optional<String> = websocketUrl.getOptional("websocket_url")

        /**
         * Returns the raw JSON value of [sandbox].
         *
         * Unlike [sandbox], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("sandbox")
        @ExcludeMissing
        fun _sandbox(): JsonField<Boolean> = sandbox

        /**
         * Returns the raw JSON value of [audio].
         *
         * Unlike [audio], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("audio")
        @ExcludeMissing
        fun _audio(): JsonField<Audio> = audio

        /**
         * Returns the raw JSON value of [fallback].
         *
         * Unlike [fallback], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("fallback")
        @ExcludeMissing
        fun _fallback(): JsonField<Fallback> = fallback

        /**
         * Returns the raw JSON value of [greeting].
         *
         * Unlike [greeting], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("greeting")
        @ExcludeMissing
        fun _greeting(): JsonField<String> = greeting

        /**
         * Returns the raw JSON value of [limits].
         *
         * Unlike [limits], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("limits")
        @ExcludeMissing
        fun _limits(): JsonField<Limits> = limits

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name")
        @ExcludeMissing
        fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [sessionType].
         *
         * Unlike [sessionType], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("session_type")
        @ExcludeMissing
        fun _sessionType(): JsonField<SessionType> = sessionType

        /**
         * Returns the raw JSON value of [speech].
         *
         * Unlike [speech], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("speech")
        @ExcludeMissing
        fun _speech(): JsonField<Speech> = speech

        /**
         * Returns the raw JSON value of [tools].
         *
         * Unlike [tools], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tools")
        @ExcludeMissing
        fun _tools(): JsonField<List<String>> = tools

        /**
         * Returns the raw JSON value of [transcripts].
         *
         * Unlike [transcripts], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("transcripts")
        @ExcludeMissing
        fun _transcripts(): JsonField<Transcripts> = transcripts

        /**
         * Returns the raw JSON value of [transferTargets].
         *
         * Unlike [transferTargets], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("transfer_targets")
        @ExcludeMissing
        fun _transferTargets(): JsonField<List<VoiceAgentPartySpec>> = transferTargets

        /**
         * Returns the raw JSON value of [websocketUrl].
         *
         * Unlike [websocketUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("websocket_url")
        @ExcludeMissing
        fun _websocketUrl(): JsonField<String> = websocketUrl

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
          additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic
            fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var sandbox: JsonField<Boolean> = JsonMissing.of()
            private var audio: JsonField<Audio> = JsonMissing.of()
            private var fallback: JsonField<Fallback> = JsonMissing.of()
            private var greeting: JsonField<String> = JsonMissing.of()
            private var limits: JsonField<Limits> = JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var sessionType: JsonField<SessionType> = JsonMissing.of()
            private var speech: JsonField<Speech> = JsonMissing.of()
            private var tools: JsonField<MutableList<String>>? = null
            private var transcripts: JsonField<Transcripts> = JsonMissing.of()
            private var transferTargets: JsonField<MutableList<VoiceAgentPartySpec>>? = null
            private var websocketUrl: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) =
                apply {
                    sandbox = body.sandbox
                    audio = body.audio
                    fallback = body.fallback
                    greeting = body.greeting
                    limits = body.limits
                    name = body.name
                    sessionType = body.sessionType
                    speech = body.speech
                    tools = body.tools.map { it.toMutableList() }
                    transcripts = body.transcripts
                    transferTargets = body.transferTargets.map { it.toMutableList() }
                    websocketUrl = body.websocketUrl
                    additionalProperties = body.additionalProperties.toMutableMap()
                }

            /** Set to true to simulate this change. Validation can read live data. Rate limits and replay handling still apply. */
            fun sandbox(sandbox: Boolean) = sandbox(JsonField.of(sandbox))

            /**
             * Sets [Builder.sandbox] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sandbox] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sandbox(sandbox: JsonField<Boolean>) =
                apply {
                    this.sandbox = sandbox
                }

            /** Audio sessions only: the sound format. */
            fun audio(audio: Audio?) = audio(JsonField.ofNullable(audio))

            /** Alias for calling [Builder.audio] with `audio.orElse(null)`. */
            fun audio(audio: Optional<Audio>) = audio(audio.getOrNull())

            /**
             * Sets [Builder.audio] to an arbitrary JSON value.
             *
             * You should usually call [Builder.audio] with a well-typed [Audio] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun audio(audio: JsonField<Audio>) =
                apply {
                    this.audio = audio
                }

            /** Alias for calling [audio] with `Audio.ofVoiceAgentAudioSpec(voiceAgentAudioSpec)`. */
            fun audio(voiceAgentAudioSpec: VoiceAgentAudioSpec) = audio(Audio.ofVoiceAgentAudioSpec(voiceAgentAudioSpec))

            /** Alias for calling [audio] with `Audio.ofJsonValue(jsonValue)`. */
            fun audio(jsonValue: JsonValue) = audio(Audio.ofJsonValue(jsonValue))

            /**
             * Who takes the call when the agent cannot: a phone number (kind: number). Omit it and such a
             * call hangs up.
             */
            fun fallback(fallback: Fallback?) = fallback(JsonField.ofNullable(fallback))

            /** Alias for calling [Builder.fallback] with `fallback.orElse(null)`. */
            fun fallback(fallback: Optional<Fallback>) = fallback(fallback.getOrNull())

            /**
             * Sets [Builder.fallback] to an arbitrary JSON value.
             *
             * You should usually call [Builder.fallback] with a well-typed [Fallback] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun fallback(fallback: JsonField<Fallback>) =
                apply {
                    this.fallback = fallback
                }

            /** Alias for calling [fallback] with `Fallback.ofVoiceAgentPartySpec(voiceAgentPartySpec)`. */
            fun fallback(voiceAgentPartySpec: VoiceAgentPartySpec) = fallback(Fallback.ofVoiceAgentPartySpec(voiceAgentPartySpec))

            /** Alias for calling [fallback] with `Fallback.ofJsonValue(jsonValue)`. */
            fun fallback(jsonValue: JsonValue) = fallback(Fallback.ofJsonValue(jsonValue))

            /**
             * Text sessions only: what the caller hears as soon as the call is answered, before the agent's first
             * turn. 1 to 4,096 characters. Omit it and the agent speaks first.
             */
            fun greeting(greeting: String?) = greeting(JsonField.ofNullable(greeting))

            /** Alias for calling [Builder.greeting] with `greeting.orElse(null)`. */
            fun greeting(greeting: Optional<String>) = greeting(greeting.getOrNull())

            /**
             * Sets [Builder.greeting] to an arbitrary JSON value.
             *
             * You should usually call [Builder.greeting] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun greeting(greeting: JsonField<String>) =
                apply {
                    this.greeting = greeting
                }

            fun limits(limits: Limits?) = limits(JsonField.ofNullable(limits))

            /** Alias for calling [Builder.limits] with `limits.orElse(null)`. */
            fun limits(limits: Optional<Limits>) = limits(limits.getOrNull())

            /**
             * Sets [Builder.limits] to an arbitrary JSON value.
             *
             * You should usually call [Builder.limits] with a well-typed [Limits] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun limits(limits: JsonField<Limits>) =
                apply {
                    this.limits = limits
                }

            /** Alias for calling [limits] with `Limits.ofVoiceAgentLimitsSpec(voiceAgentLimitsSpec)`. */
            fun limits(voiceAgentLimitsSpec: VoiceAgentLimitsSpec) = limits(Limits.ofVoiceAgentLimitsSpec(voiceAgentLimitsSpec))

            /** Alias for calling [limits] with `Limits.ofJsonValue(jsonValue)`. */
            fun limits(jsonValue: JsonValue) = limits(Limits.ofJsonValue(jsonValue))

            /** A name for your own reference, 1 to 100 characters. */
            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun name(name: JsonField<String>) =
                apply {
                    this.name = name
                }

            /**
             * text: Sent turns the caller's speech into text and the agent's text into speech, so the agent
             * exchanges text frames. audio: the agent receives and sends the sound itself.
             */
            fun sessionType(sessionType: SessionType) = sessionType(JsonField.of(sessionType))

            /**
             * Sets [Builder.sessionType] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sessionType] with a well-typed [SessionType] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sessionType(sessionType: JsonField<SessionType>) =
                apply {
                    this.sessionType = sessionType
                }

            /** Text sessions only: how the caller is spoken to and listened to. */
            fun speech(speech: Speech?) = speech(JsonField.ofNullable(speech))

            /** Alias for calling [Builder.speech] with `speech.orElse(null)`. */
            fun speech(speech: Optional<Speech>) = speech(speech.getOrNull())

            /**
             * Sets [Builder.speech] to an arbitrary JSON value.
             *
             * You should usually call [Builder.speech] with a well-typed [Speech] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun speech(speech: JsonField<Speech>) =
                apply {
                    this.speech = speech
                }

            /** Alias for calling [speech] with `Speech.ofVoiceAgentSpeechSpec(voiceAgentSpeechSpec)`. */
            fun speech(voiceAgentSpeechSpec: VoiceAgentSpeechSpec) = speech(Speech.ofVoiceAgentSpeechSpec(voiceAgentSpeechSpec))

            /** Alias for calling [speech] with `Speech.ofJsonValue(jsonValue)`. */
            fun speech(jsonValue: JsonValue) = speech(Speech.ofJsonValue(jsonValue))

            /**
             * What the agent may do to the call: any of transfer, hangup, send_dtmf and
             * hold. Defaults to hangup and send_dtmf, plus transfer when transfer_targets has entries.
             */
            fun tools(tools: List<String>?) = tools(JsonField.ofNullable(tools))

            /** Alias for calling [Builder.tools] with `tools.orElse(null)`. */
            fun tools(tools: Optional<List<String>>) = tools(tools.getOrNull())

            /**
             * Sets [Builder.tools] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tools] with a well-typed `List<String>` value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun tools(tools: JsonField<List<String>>) =
                apply {
                    this.tools = tools.map { it.toMutableList() }
                }

            /**
             * Adds a single [String] to [tools].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addTool(tool: String) =
                apply {
                    tools = (tools ?: JsonField.of(mutableListOf())).also {
                        checkKnown("tools", it).add(tool)
                    }
                }

            fun transcripts(transcripts: Transcripts?) = transcripts(JsonField.ofNullable(transcripts))

            /** Alias for calling [Builder.transcripts] with `transcripts.orElse(null)`. */
            fun transcripts(transcripts: Optional<Transcripts>) = transcripts(transcripts.getOrNull())

            /**
             * Sets [Builder.transcripts] to an arbitrary JSON value.
             *
             * You should usually call [Builder.transcripts] with a well-typed [Transcripts] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun transcripts(transcripts: JsonField<Transcripts>) =
                apply {
                    this.transcripts = transcripts
                }

            /** Alias for calling [transcripts] with `Transcripts.ofVoiceAgentTranscriptsSpec(voiceAgentTranscriptsSpec)`. */
            fun transcripts(voiceAgentTranscriptsSpec: VoiceAgentTranscriptsSpec) = transcripts(Transcripts.ofVoiceAgentTranscriptsSpec(voiceAgentTranscriptsSpec))

            /** Alias for calling [transcripts] with `Transcripts.ofJsonValue(jsonValue)`. */
            fun transcripts(jsonValue: JsonValue) = transcripts(Transcripts.ofJsonValue(jsonValue))

            /**
             * Where the agent may transfer a call to, up to 20 parties: a phone number (kind: number, E.164),
             * one of your app users (kind: user, the identity) or another of your agents (kind: agent,
             * its id). The agent can only transfer to a party listed here.
             */
            fun transferTargets(transferTargets: List<VoiceAgentPartySpec>?) = transferTargets(JsonField.ofNullable(transferTargets))

            /** Alias for calling [Builder.transferTargets] with `transferTargets.orElse(null)`. */
            fun transferTargets(transferTargets: Optional<List<VoiceAgentPartySpec>>) = transferTargets(transferTargets.getOrNull())

            /**
             * Sets [Builder.transferTargets] to an arbitrary JSON value.
             *
             * You should usually call [Builder.transferTargets] with a well-typed `List<VoiceAgentPartySpec>` value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun transferTargets(transferTargets: JsonField<List<VoiceAgentPartySpec>>) =
                apply {
                    this.transferTargets = transferTargets.map { it.toMutableList() }
                }

            /**
             * Adds a single [VoiceAgentPartySpec] to [transferTargets].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addTransferTarget(transferTarget: VoiceAgentPartySpec) =
                apply {
                    transferTargets = (transferTargets ?: JsonField.of(mutableListOf())).also {
                        checkKnown("transferTargets", it).add(transferTarget)
                    }
                }

            /**
             * Where the gateway connects to the agent for each call: an absolute wss:// URL on a public host,
             * at most 2,048 characters. The host is looked up when the agent is saved and must resolve to a public
             * address. The handshake is signed with the agent's signing_secret. Leave it out and the agent
             * dials in instead, connecting to the gateway with your API key.
             */
            fun websocketUrl(websocketUrl: String?) = websocketUrl(JsonField.ofNullable(websocketUrl))

            /** Alias for calling [Builder.websocketUrl] with `websocketUrl.orElse(null)`. */
            fun websocketUrl(websocketUrl: Optional<String>) = websocketUrl(websocketUrl.getOrNull())

            /**
             * Sets [Builder.websocketUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.websocketUrl] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun websocketUrl(websocketUrl: JsonField<String>) =
                apply {
                    this.websocketUrl = websocketUrl
                }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

            fun putAdditionalProperty(key: String, value: JsonValue) =
                apply {
                    additionalProperties.put(key, value)
                }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                apply {
                    this.additionalProperties.putAll(additionalProperties)
                }

            fun removeAdditionalProperty(key: String) =
                apply {
                    additionalProperties.remove(key)
                }

            fun removeAllAdditionalProperties(keys: Set<String>) =
                apply {
                    keys.forEach(::removeAdditionalProperty)
                }

            /**
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Body =
                Body(
                  sandbox,
                  audio,
                  fallback,
                  greeting,
                  limits,
                  name,
                  sessionType,
                  speech,
                  (tools?: JsonMissing.of()).map { it.toImmutable() },
                  transcripts,
                  (transferTargets?: JsonMissing.of()).map { it.toImmutable() },
                  websocketUrl,
                  additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SentInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Body =
            apply {
                if (validated) {
                  return@apply
                }

                sandbox()
                audio().ifPresent { it.validate() }
                fallback().ifPresent { it.validate() }
                greeting()
                limits().ifPresent { it.validate() }
                name()
                sessionType().ifPresent { it.validate() }
                speech().ifPresent { it.validate() }
                tools()
                transcripts().ifPresent { it.validate() }
                transferTargets().ifPresent { it.forEach { it.validate() } }
                websocketUrl()
                validated = true
            }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: SentInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int = (if (sandbox.asKnown().isPresent) 1 else 0) + (audio.asKnown().getOrNull()?.validity() ?: 0) + (fallback.asKnown().getOrNull()?.validity() ?: 0) + (if (greeting.asKnown().isPresent) 1 else 0) + (limits.asKnown().getOrNull()?.validity() ?: 0) + (if (name.asKnown().isPresent) 1 else 0) + (sessionType.asKnown().getOrNull()?.validity() ?: 0) + (speech.asKnown().getOrNull()?.validity() ?: 0) + (tools.asKnown().getOrNull()?.size ?: 0) + (transcripts.asKnown().getOrNull()?.validity() ?: 0) + (transferTargets.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) + (if (websocketUrl.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Body && sandbox == other.sandbox && audio == other.audio && fallback == other.fallback && greeting == other.greeting && limits == other.limits && name == other.name && sessionType == other.sessionType && speech == other.speech && tools == other.tools && transcripts == other.transcripts && transferTargets == other.transferTargets && websocketUrl == other.websocketUrl && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(sandbox, audio, fallback, greeting, limits, name, sessionType, speech, tools, transcripts, transferTargets, websocketUrl, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Body{sandbox=$sandbox, audio=$audio, fallback=$fallback, greeting=$greeting, limits=$limits, name=$name, sessionType=$sessionType, speech=$speech, tools=$tools, transcripts=$transcripts, transferTargets=$transferTargets, websocketUrl=$websocketUrl, additionalProperties=$additionalProperties}"
    }

    /** Audio sessions only: the sound format. */
    @JsonDeserialize(using = Audio.Deserializer::class)
    @JsonSerialize(using = Audio.Serializer::class)
    class Audio private constructor(
        private val voiceAgentAudioSpec: VoiceAgentAudioSpec? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        fun voiceAgentAudioSpec(): Optional<VoiceAgentAudioSpec> = Optional.ofNullable(voiceAgentAudioSpec)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isVoiceAgentAudioSpec(): Boolean = voiceAgentAudioSpec != null

        fun isJsonValue(): Boolean = jsonValue != null

        fun asVoiceAgentAudioSpec(): VoiceAgentAudioSpec = voiceAgentAudioSpec.getOrThrow("voiceAgentAudioSpec")

        fun asJsonValue(): JsonValue = jsonValue.getOrThrow("jsonValue")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the SDK
         * gracefully, consider overriding [Visitor.unknown]:
         *
         * ```java
         * import dm.sent.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = audio.accept(new Audio.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitVoiceAgentAudioSpec(VoiceAgentAudioSpec voiceAgentAudioSpec) {
         *         return Optional.of(voiceAgentAudioSpec.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws SentInvalidDataException if [Visitor.unknown] is not overridden in
         *   [visitor] and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                voiceAgentAudioSpec != null -> visitor.visitVoiceAgentAudioSpec(voiceAgentAudioSpec)
                jsonValue != null -> visitor.visitJsonValue(jsonValue)
                else -> visitor.unknown(_json)
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SentInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Audio =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitVoiceAgentAudioSpec(voiceAgentAudioSpec: VoiceAgentAudioSpec) {
                      voiceAgentAudioSpec.validate()
                    }

                    override fun visitJsonValue(jsonValue: JsonValue) {

                    }
                })
                validated = true
            }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: SentInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            accept(object : Visitor<Int> {
                override fun visitVoiceAgentAudioSpec(voiceAgentAudioSpec: VoiceAgentAudioSpec) = voiceAgentAudioSpec.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Audio && voiceAgentAudioSpec == other.voiceAgentAudioSpec && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(voiceAgentAudioSpec, jsonValue)

        override fun toString(): String =
            when {
                voiceAgentAudioSpec != null -> "Audio{voiceAgentAudioSpec=$voiceAgentAudioSpec}"
                jsonValue != null -> "Audio{jsonValue=$jsonValue}"
                _json != null -> "Audio{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Audio")
            }

        companion object {

            @JvmStatic
            fun ofVoiceAgentAudioSpec(voiceAgentAudioSpec: VoiceAgentAudioSpec) = Audio(voiceAgentAudioSpec = voiceAgentAudioSpec)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Audio(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Audio] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitVoiceAgentAudioSpec(voiceAgentAudioSpec: VoiceAgentAudioSpec): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Audio] to a value of type [T].
             *
             * An instance of [Audio] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Audio: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Audio>(Audio::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Audio {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<VoiceAgentAudioSpec>())
                          ?.let {
                              Audio(voiceAgentAudioSpec = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Audio(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Audio(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Audio>(Audio::class) {

            override fun serialize(value: Audio, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.voiceAgentAudioSpec != null -> generator.writeObject(value.voiceAgentAudioSpec)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Audio")
              }
            }
        }
    }

    /**
     * Who takes the call when the agent cannot: a phone number (kind: number). Omit it and such a
     * call hangs up.
     */
    @JsonDeserialize(using = Fallback.Deserializer::class)
    @JsonSerialize(using = Fallback.Serializer::class)
    class Fallback private constructor(
        private val voiceAgentPartySpec: VoiceAgentPartySpec? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        fun voiceAgentPartySpec(): Optional<VoiceAgentPartySpec> = Optional.ofNullable(voiceAgentPartySpec)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isVoiceAgentPartySpec(): Boolean = voiceAgentPartySpec != null

        fun isJsonValue(): Boolean = jsonValue != null

        fun asVoiceAgentPartySpec(): VoiceAgentPartySpec = voiceAgentPartySpec.getOrThrow("voiceAgentPartySpec")

        fun asJsonValue(): JsonValue = jsonValue.getOrThrow("jsonValue")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the SDK
         * gracefully, consider overriding [Visitor.unknown]:
         *
         * ```java
         * import dm.sent.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = fallback.accept(new Fallback.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitVoiceAgentPartySpec(VoiceAgentPartySpec voiceAgentPartySpec) {
         *         return Optional.of(voiceAgentPartySpec.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws SentInvalidDataException if [Visitor.unknown] is not overridden in
         *   [visitor] and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                voiceAgentPartySpec != null -> visitor.visitVoiceAgentPartySpec(voiceAgentPartySpec)
                jsonValue != null -> visitor.visitJsonValue(jsonValue)
                else -> visitor.unknown(_json)
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SentInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Fallback =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitVoiceAgentPartySpec(voiceAgentPartySpec: VoiceAgentPartySpec) {
                      voiceAgentPartySpec.validate()
                    }

                    override fun visitJsonValue(jsonValue: JsonValue) {

                    }
                })
                validated = true
            }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: SentInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            accept(object : Visitor<Int> {
                override fun visitVoiceAgentPartySpec(voiceAgentPartySpec: VoiceAgentPartySpec) = voiceAgentPartySpec.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Fallback && voiceAgentPartySpec == other.voiceAgentPartySpec && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(voiceAgentPartySpec, jsonValue)

        override fun toString(): String =
            when {
                voiceAgentPartySpec != null -> "Fallback{voiceAgentPartySpec=$voiceAgentPartySpec}"
                jsonValue != null -> "Fallback{jsonValue=$jsonValue}"
                _json != null -> "Fallback{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Fallback")
            }

        companion object {

            @JvmStatic
            fun ofVoiceAgentPartySpec(voiceAgentPartySpec: VoiceAgentPartySpec) = Fallback(voiceAgentPartySpec = voiceAgentPartySpec)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Fallback(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Fallback] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitVoiceAgentPartySpec(voiceAgentPartySpec: VoiceAgentPartySpec): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Fallback] to a value of type [T].
             *
             * An instance of [Fallback] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Fallback: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Fallback>(Fallback::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Fallback {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<VoiceAgentPartySpec>())
                          ?.let {
                              Fallback(voiceAgentPartySpec = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Fallback(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Fallback(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Fallback>(Fallback::class) {

            override fun serialize(value: Fallback, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.voiceAgentPartySpec != null -> generator.writeObject(value.voiceAgentPartySpec)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Fallback")
              }
            }
        }
    }

    @JsonDeserialize(using = Limits.Deserializer::class)
    @JsonSerialize(using = Limits.Serializer::class)
    class Limits private constructor(
        private val voiceAgentLimitsSpec: VoiceAgentLimitsSpec? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        fun voiceAgentLimitsSpec(): Optional<VoiceAgentLimitsSpec> = Optional.ofNullable(voiceAgentLimitsSpec)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isVoiceAgentLimitsSpec(): Boolean = voiceAgentLimitsSpec != null

        fun isJsonValue(): Boolean = jsonValue != null

        fun asVoiceAgentLimitsSpec(): VoiceAgentLimitsSpec = voiceAgentLimitsSpec.getOrThrow("voiceAgentLimitsSpec")

        fun asJsonValue(): JsonValue = jsonValue.getOrThrow("jsonValue")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the SDK
         * gracefully, consider overriding [Visitor.unknown]:
         *
         * ```java
         * import dm.sent.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = limits.accept(new Limits.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitVoiceAgentLimitsSpec(VoiceAgentLimitsSpec voiceAgentLimitsSpec) {
         *         return Optional.of(voiceAgentLimitsSpec.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws SentInvalidDataException if [Visitor.unknown] is not overridden in
         *   [visitor] and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                voiceAgentLimitsSpec != null -> visitor.visitVoiceAgentLimitsSpec(voiceAgentLimitsSpec)
                jsonValue != null -> visitor.visitJsonValue(jsonValue)
                else -> visitor.unknown(_json)
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SentInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Limits =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitVoiceAgentLimitsSpec(voiceAgentLimitsSpec: VoiceAgentLimitsSpec) {
                      voiceAgentLimitsSpec.validate()
                    }

                    override fun visitJsonValue(jsonValue: JsonValue) {

                    }
                })
                validated = true
            }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: SentInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            accept(object : Visitor<Int> {
                override fun visitVoiceAgentLimitsSpec(voiceAgentLimitsSpec: VoiceAgentLimitsSpec) = voiceAgentLimitsSpec.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Limits && voiceAgentLimitsSpec == other.voiceAgentLimitsSpec && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(voiceAgentLimitsSpec, jsonValue)

        override fun toString(): String =
            when {
                voiceAgentLimitsSpec != null -> "Limits{voiceAgentLimitsSpec=$voiceAgentLimitsSpec}"
                jsonValue != null -> "Limits{jsonValue=$jsonValue}"
                _json != null -> "Limits{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Limits")
            }

        companion object {

            @JvmStatic
            fun ofVoiceAgentLimitsSpec(voiceAgentLimitsSpec: VoiceAgentLimitsSpec) = Limits(voiceAgentLimitsSpec = voiceAgentLimitsSpec)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Limits(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Limits] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitVoiceAgentLimitsSpec(voiceAgentLimitsSpec: VoiceAgentLimitsSpec): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Limits] to a value of type [T].
             *
             * An instance of [Limits] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Limits: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Limits>(Limits::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Limits {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<VoiceAgentLimitsSpec>())
                          ?.let {
                              Limits(voiceAgentLimitsSpec = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Limits(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Limits(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Limits>(Limits::class) {

            override fun serialize(value: Limits, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.voiceAgentLimitsSpec != null -> generator.writeObject(value.voiceAgentLimitsSpec)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Limits")
              }
            }
        }
    }

    /**
     * text: Sent turns the caller's speech into text and the agent's text into speech, so the agent
     * exchanges text frames. audio: the agent receives and sends the sound itself.
     */
    class SessionType @JsonCreator private constructor(
        private val value: JsonField<String>,

    ) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't match any known
         * member, and you want to know that value. For example, if the SDK is on an older version than the
         * API, then the API may respond with new members that the SDK is unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue
        fun _value(): JsonField<String> = value

        companion object {

            @JvmField val TEXT = of("text")

            @JvmField val AUDIO = of("audio")

            @JvmStatic fun of(value: String) = SessionType(JsonField.of(value))
        }

        /** An enum containing [SessionType]'s known values. */
        enum class Known {
            TEXT,
            AUDIO,
        }

        /**
         * An enum containing [SessionType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [SessionType] can contain an unknown value in a couple of cases:
         *
         * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
         *   an older version than the API, then the API may respond with new members that the SDK is unaware
         *   of.
         *
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            TEXT,
            AUDIO,
            /** An enum member indicating that [SessionType] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN] if the
         * class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want to throw
         * for the unknown case.
         */
        fun value(): Value =
            when (this) {
                TEXT -> Value.TEXT
                AUDIO -> Value.AUDIO
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't want to throw
         * for the unknown case.
         *
         * @throws SentInvalidDataException if this class instance's value is a not a known member.
         */
        fun known(): Known =
            when (this) {
                TEXT -> Known.TEXT
                AUDIO -> Known.AUDIO
                else -> throw SentInvalidDataException("Unknown SessionType: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging and generally
         * doesn't throw.
         *
         * @throws SentInvalidDataException if this class instance's value does not have the expected
         *   primitive type.
         */
        fun asString(): String = _value().asString().orElseThrow { SentInvalidDataException("Value is not a String") }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SentInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): SessionType =
            apply {
                if (validated) {
                  return@apply
                }

                known()
                validated = true
            }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: SentInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is SessionType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Text sessions only: how the caller is spoken to and listened to. */
    @JsonDeserialize(using = Speech.Deserializer::class)
    @JsonSerialize(using = Speech.Serializer::class)
    class Speech private constructor(
        private val voiceAgentSpeechSpec: VoiceAgentSpeechSpec? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        fun voiceAgentSpeechSpec(): Optional<VoiceAgentSpeechSpec> = Optional.ofNullable(voiceAgentSpeechSpec)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isVoiceAgentSpeechSpec(): Boolean = voiceAgentSpeechSpec != null

        fun isJsonValue(): Boolean = jsonValue != null

        fun asVoiceAgentSpeechSpec(): VoiceAgentSpeechSpec = voiceAgentSpeechSpec.getOrThrow("voiceAgentSpeechSpec")

        fun asJsonValue(): JsonValue = jsonValue.getOrThrow("jsonValue")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the SDK
         * gracefully, consider overriding [Visitor.unknown]:
         *
         * ```java
         * import dm.sent.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = speech.accept(new Speech.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitVoiceAgentSpeechSpec(VoiceAgentSpeechSpec voiceAgentSpeechSpec) {
         *         return Optional.of(voiceAgentSpeechSpec.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws SentInvalidDataException if [Visitor.unknown] is not overridden in
         *   [visitor] and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                voiceAgentSpeechSpec != null -> visitor.visitVoiceAgentSpeechSpec(voiceAgentSpeechSpec)
                jsonValue != null -> visitor.visitJsonValue(jsonValue)
                else -> visitor.unknown(_json)
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SentInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Speech =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitVoiceAgentSpeechSpec(voiceAgentSpeechSpec: VoiceAgentSpeechSpec) {
                      voiceAgentSpeechSpec.validate()
                    }

                    override fun visitJsonValue(jsonValue: JsonValue) {

                    }
                })
                validated = true
            }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: SentInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            accept(object : Visitor<Int> {
                override fun visitVoiceAgentSpeechSpec(voiceAgentSpeechSpec: VoiceAgentSpeechSpec) = voiceAgentSpeechSpec.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Speech && voiceAgentSpeechSpec == other.voiceAgentSpeechSpec && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(voiceAgentSpeechSpec, jsonValue)

        override fun toString(): String =
            when {
                voiceAgentSpeechSpec != null -> "Speech{voiceAgentSpeechSpec=$voiceAgentSpeechSpec}"
                jsonValue != null -> "Speech{jsonValue=$jsonValue}"
                _json != null -> "Speech{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Speech")
            }

        companion object {

            @JvmStatic
            fun ofVoiceAgentSpeechSpec(voiceAgentSpeechSpec: VoiceAgentSpeechSpec) = Speech(voiceAgentSpeechSpec = voiceAgentSpeechSpec)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Speech(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Speech] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitVoiceAgentSpeechSpec(voiceAgentSpeechSpec: VoiceAgentSpeechSpec): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Speech] to a value of type [T].
             *
             * An instance of [Speech] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Speech: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Speech>(Speech::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Speech {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<VoiceAgentSpeechSpec>())
                          ?.let {
                              Speech(voiceAgentSpeechSpec = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Speech(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Speech(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Speech>(Speech::class) {

            override fun serialize(value: Speech, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.voiceAgentSpeechSpec != null -> generator.writeObject(value.voiceAgentSpeechSpec)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Speech")
              }
            }
        }
    }

    @JsonDeserialize(using = Transcripts.Deserializer::class)
    @JsonSerialize(using = Transcripts.Serializer::class)
    class Transcripts private constructor(
        private val voiceAgentTranscriptsSpec: VoiceAgentTranscriptsSpec? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        fun voiceAgentTranscriptsSpec(): Optional<VoiceAgentTranscriptsSpec> = Optional.ofNullable(voiceAgentTranscriptsSpec)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isVoiceAgentTranscriptsSpec(): Boolean = voiceAgentTranscriptsSpec != null

        fun isJsonValue(): Boolean = jsonValue != null

        fun asVoiceAgentTranscriptsSpec(): VoiceAgentTranscriptsSpec = voiceAgentTranscriptsSpec.getOrThrow("voiceAgentTranscriptsSpec")

        fun asJsonValue(): JsonValue = jsonValue.getOrThrow("jsonValue")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the SDK
         * gracefully, consider overriding [Visitor.unknown]:
         *
         * ```java
         * import dm.sent.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = transcripts.accept(new Transcripts.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitVoiceAgentTranscriptsSpec(VoiceAgentTranscriptsSpec voiceAgentTranscriptsSpec) {
         *         return Optional.of(voiceAgentTranscriptsSpec.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws SentInvalidDataException if [Visitor.unknown] is not overridden in
         *   [visitor] and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                voiceAgentTranscriptsSpec != null -> visitor.visitVoiceAgentTranscriptsSpec(voiceAgentTranscriptsSpec)
                jsonValue != null -> visitor.visitJsonValue(jsonValue)
                else -> visitor.unknown(_json)
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SentInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Transcripts =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitVoiceAgentTranscriptsSpec(voiceAgentTranscriptsSpec: VoiceAgentTranscriptsSpec) {
                      voiceAgentTranscriptsSpec.validate()
                    }

                    override fun visitJsonValue(jsonValue: JsonValue) {

                    }
                })
                validated = true
            }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: SentInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            accept(object : Visitor<Int> {
                override fun visitVoiceAgentTranscriptsSpec(voiceAgentTranscriptsSpec: VoiceAgentTranscriptsSpec) = voiceAgentTranscriptsSpec.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Transcripts && voiceAgentTranscriptsSpec == other.voiceAgentTranscriptsSpec && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(voiceAgentTranscriptsSpec, jsonValue)

        override fun toString(): String =
            when {
                voiceAgentTranscriptsSpec != null -> "Transcripts{voiceAgentTranscriptsSpec=$voiceAgentTranscriptsSpec}"
                jsonValue != null -> "Transcripts{jsonValue=$jsonValue}"
                _json != null -> "Transcripts{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Transcripts")
            }

        companion object {

            @JvmStatic
            fun ofVoiceAgentTranscriptsSpec(voiceAgentTranscriptsSpec: VoiceAgentTranscriptsSpec) = Transcripts(voiceAgentTranscriptsSpec = voiceAgentTranscriptsSpec)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Transcripts(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Transcripts] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitVoiceAgentTranscriptsSpec(voiceAgentTranscriptsSpec: VoiceAgentTranscriptsSpec): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Transcripts] to a value of type [T].
             *
             * An instance of [Transcripts] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Transcripts: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Transcripts>(Transcripts::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Transcripts {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<VoiceAgentTranscriptsSpec>())
                          ?.let {
                              Transcripts(voiceAgentTranscriptsSpec = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Transcripts(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Transcripts(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Transcripts>(Transcripts::class) {

            override fun serialize(value: Transcripts, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.voiceAgentTranscriptsSpec != null -> generator.writeObject(value.voiceAgentTranscriptsSpec)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Transcripts")
              }
            }
        }
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is AgentCreateParams && idempotencyKey == other.idempotencyKey && xProfileId == other.xProfileId && body == other.body && additionalHeaders == other.additionalHeaders && additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(idempotencyKey, xProfileId, body, additionalHeaders, additionalQueryParams)

    override fun toString() = "AgentCreateParams{idempotencyKey=$idempotencyKey, xProfileId=$xProfileId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
