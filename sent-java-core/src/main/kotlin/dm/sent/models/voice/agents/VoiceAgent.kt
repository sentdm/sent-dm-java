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
import dm.sent.core.ExcludeMissing
import dm.sent.core.JsonField
import dm.sent.core.JsonMissing
import dm.sent.core.JsonValue
import dm.sent.core.allMaxBy
import dm.sent.core.checkKnown
import dm.sent.core.getOrThrow
import dm.sent.core.toImmutable
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.voice.agents.VoiceAgent
import dm.sent.models.voice.agents.VoiceAgentAudio
import dm.sent.models.voice.agents.VoiceAgentLimits
import dm.sent.models.voice.agents.VoiceAgentParty
import dm.sent.models.voice.agents.VoiceAgentSpeech
import dm.sent.models.voice.agents.VoiceAgentTranscripts
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * A voice agent with defaults filled in and its signing secret on create only. Shared by
 * /v3/voice/agents and on the admin API the dashboard uses, so the two cannot drift.
 */
class VoiceAgent @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val id: JsonField<String>,
    private val audio: JsonField<Audio>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val fallback: JsonField<Fallback>,
    private val greeting: JsonField<String>,
    private val limits: JsonField<VoiceAgentLimits>,
    private val name: JsonField<String>,
    private val sessionType: JsonField<String>,
    private val signingSecret: JsonField<String>,
    private val speech: JsonField<Speech>,
    private val tools: JsonField<List<String>>,
    private val transcripts: JsonField<VoiceAgentTranscripts>,
    private val transferTargets: JsonField<List<VoiceAgentParty>>,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val websocketUrl: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("audio") @ExcludeMissing audio: JsonField<Audio> = JsonMissing.of(),
        @JsonProperty("created_at") @ExcludeMissing createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("fallback") @ExcludeMissing fallback: JsonField<Fallback> = JsonMissing.of(),
        @JsonProperty("greeting") @ExcludeMissing greeting: JsonField<String> = JsonMissing.of(),
        @JsonProperty("limits") @ExcludeMissing limits: JsonField<VoiceAgentLimits> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("session_type") @ExcludeMissing sessionType: JsonField<String> = JsonMissing.of(),
        @JsonProperty("signing_secret") @ExcludeMissing signingSecret: JsonField<String> = JsonMissing.of(),
        @JsonProperty("speech") @ExcludeMissing speech: JsonField<Speech> = JsonMissing.of(),
        @JsonProperty("tools") @ExcludeMissing tools: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("transcripts") @ExcludeMissing transcripts: JsonField<VoiceAgentTranscripts> = JsonMissing.of(),
        @JsonProperty("transfer_targets") @ExcludeMissing transferTargets: JsonField<List<VoiceAgentParty>> = JsonMissing.of(),
        @JsonProperty("updated_at") @ExcludeMissing updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("websocket_url") @ExcludeMissing websocketUrl: JsonField<String> = JsonMissing.of()
    ) : this(
      id,
      audio,
      createdAt,
      fallback,
      greeting,
      limits,
      name,
      sessionType,
      signingSecret,
      speech,
      tools,
      transcripts,
      transferTargets,
      updatedAt,
      websocketUrl,
      mutableMapOf(),
    )

    /**
     * The agent's id, agent_ and a UUID. It is also what the agent connects to the gateway as.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun id(): Optional<String> = id.getOptional("id")

    /**
     * Audio sessions: the sample rate in use.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun audio(): Optional<Audio> = audio.getOptional("audio")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun createdAt(): Optional<OffsetDateTime> = createdAt.getOptional("created_at")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun fallback(): Optional<Fallback> = fallback.getOptional("fallback")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun greeting(): Optional<String> = greeting.getOptional("greeting")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun limits(): Optional<VoiceAgentLimits> = limits.getOptional("limits")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun name(): Optional<String> = name.getOptional("name")

    /**
     * text or audio.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun sessionType(): Optional<String> = sessionType.getOptional("session_type")

    /**
     * The whsec_ secret the gateway signs its handshake to websocket_url with. Present on
     * create, null on reads and updates. Rotation returns the new secret in a separate response. Store it immediately.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun signingSecret(): Optional<String> = signingSecret.getOptional("signing_secret")

    /**
     * Text sessions: the speech setting, voice and language in use.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun speech(): Optional<Speech> = speech.getOptional("speech")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun tools(): Optional<List<String>> = tools.getOptional("tools")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun transcripts(): Optional<VoiceAgentTranscripts> = transcripts.getOptional("transcripts")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun transferTargets(): Optional<List<VoiceAgentParty>> = transferTargets.getOptional("transfer_targets")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun updatedAt(): Optional<OffsetDateTime> = updatedAt.getOptional("updated_at")

    /**
     * Where the gateway dials the agent; null when the agent dials in with your API key.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun websocketUrl(): Optional<String> = websocketUrl.getOptional("websocket_url")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id")
    @ExcludeMissing
    fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [audio].
     *
     * Unlike [audio], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("audio")
    @ExcludeMissing
    fun _audio(): JsonField<Audio> = audio

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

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
    fun _limits(): JsonField<VoiceAgentLimits> = limits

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
    fun _sessionType(): JsonField<String> = sessionType

    /**
     * Returns the raw JSON value of [signingSecret].
     *
     * Unlike [signingSecret], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("signing_secret")
    @ExcludeMissing
    fun _signingSecret(): JsonField<String> = signingSecret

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
    fun _transcripts(): JsonField<VoiceAgentTranscripts> = transcripts

    /**
     * Returns the raw JSON value of [transferTargets].
     *
     * Unlike [transferTargets], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("transfer_targets")
    @ExcludeMissing
    fun _transferTargets(): JsonField<List<VoiceAgentParty>> = transferTargets

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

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

        /** Returns a mutable builder for constructing an instance of [VoiceAgent]. */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [VoiceAgent]. */
    class Builder internal constructor() {

        private var id: JsonField<String> = JsonMissing.of()
        private var audio: JsonField<Audio> = JsonMissing.of()
        private var createdAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var fallback: JsonField<Fallback> = JsonMissing.of()
        private var greeting: JsonField<String> = JsonMissing.of()
        private var limits: JsonField<VoiceAgentLimits> = JsonMissing.of()
        private var name: JsonField<String> = JsonMissing.of()
        private var sessionType: JsonField<String> = JsonMissing.of()
        private var signingSecret: JsonField<String> = JsonMissing.of()
        private var speech: JsonField<Speech> = JsonMissing.of()
        private var tools: JsonField<MutableList<String>>? = null
        private var transcripts: JsonField<VoiceAgentTranscripts> = JsonMissing.of()
        private var transferTargets: JsonField<MutableList<VoiceAgentParty>>? = null
        private var updatedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var websocketUrl: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(voiceAgent: VoiceAgent) =
            apply {
                id = voiceAgent.id
                audio = voiceAgent.audio
                createdAt = voiceAgent.createdAt
                fallback = voiceAgent.fallback
                greeting = voiceAgent.greeting
                limits = voiceAgent.limits
                name = voiceAgent.name
                sessionType = voiceAgent.sessionType
                signingSecret = voiceAgent.signingSecret
                speech = voiceAgent.speech
                tools = voiceAgent.tools.map { it.toMutableList() }
                transcripts = voiceAgent.transcripts
                transferTargets = voiceAgent.transferTargets.map { it.toMutableList() }
                updatedAt = voiceAgent.updatedAt
                websocketUrl = voiceAgent.websocketUrl
                additionalProperties = voiceAgent.additionalProperties.toMutableMap()
            }

        /** The agent's id, agent_ and a UUID. It is also what the agent connects to the gateway as. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun id(id: JsonField<String>) =
            apply {
                this.id = id
            }

        /** Audio sessions: the sample rate in use. */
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

        /** Alias for calling [audio] with `Audio.ofVoiceAgent(voiceAgent)`. */
        fun audio(voiceAgent: VoiceAgentAudio) = audio(Audio.ofVoiceAgent(voiceAgent))

        /** Alias for calling [audio] with `Audio.ofJsonValue(jsonValue)`. */
        fun audio(jsonValue: JsonValue) = audio(Audio.ofJsonValue(jsonValue))

        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) =
            apply {
                this.createdAt = createdAt
            }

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

        /** Alias for calling [fallback] with `Fallback.ofVoiceAgentParty(voiceAgentParty)`. */
        fun fallback(voiceAgentParty: VoiceAgentParty) = fallback(Fallback.ofVoiceAgentParty(voiceAgentParty))

        /** Alias for calling [fallback] with `Fallback.ofJsonValue(jsonValue)`. */
        fun fallback(jsonValue: JsonValue) = fallback(Fallback.ofJsonValue(jsonValue))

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

        fun limits(limits: VoiceAgentLimits) = limits(JsonField.of(limits))

        /**
         * Sets [Builder.limits] to an arbitrary JSON value.
         *
         * You should usually call [Builder.limits] with a well-typed [VoiceAgentLimits] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun limits(limits: JsonField<VoiceAgentLimits>) =
            apply {
                this.limits = limits
            }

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

        /** text or audio. */
        fun sessionType(sessionType: String) = sessionType(JsonField.of(sessionType))

        /**
         * Sets [Builder.sessionType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sessionType] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sessionType(sessionType: JsonField<String>) =
            apply {
                this.sessionType = sessionType
            }

        /**
         * The whsec_ secret the gateway signs its handshake to websocket_url with. Present on
         * create, null on reads and updates. Rotation returns the new secret in a separate response. Store it immediately.
         */
        fun signingSecret(signingSecret: String?) = signingSecret(JsonField.ofNullable(signingSecret))

        /** Alias for calling [Builder.signingSecret] with `signingSecret.orElse(null)`. */
        fun signingSecret(signingSecret: Optional<String>) = signingSecret(signingSecret.getOrNull())

        /**
         * Sets [Builder.signingSecret] to an arbitrary JSON value.
         *
         * You should usually call [Builder.signingSecret] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun signingSecret(signingSecret: JsonField<String>) =
            apply {
                this.signingSecret = signingSecret
            }

        /** Text sessions: the speech setting, voice and language in use. */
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

        /** Alias for calling [speech] with `Speech.ofVoiceAgent(voiceAgent)`. */
        fun speech(voiceAgent: VoiceAgentSpeech) = speech(Speech.ofVoiceAgent(voiceAgent))

        /** Alias for calling [speech] with `Speech.ofJsonValue(jsonValue)`. */
        fun speech(jsonValue: JsonValue) = speech(Speech.ofJsonValue(jsonValue))

        fun tools(tools: List<String>) = tools(JsonField.of(tools))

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

        fun transcripts(transcripts: VoiceAgentTranscripts) = transcripts(JsonField.of(transcripts))

        /**
         * Sets [Builder.transcripts] to an arbitrary JSON value.
         *
         * You should usually call [Builder.transcripts] with a well-typed [VoiceAgentTranscripts] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun transcripts(transcripts: JsonField<VoiceAgentTranscripts>) =
            apply {
                this.transcripts = transcripts
            }

        fun transferTargets(transferTargets: List<VoiceAgentParty>) = transferTargets(JsonField.of(transferTargets))

        /**
         * Sets [Builder.transferTargets] to an arbitrary JSON value.
         *
         * You should usually call [Builder.transferTargets] with a well-typed `List<VoiceAgentParty>` value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun transferTargets(transferTargets: JsonField<List<VoiceAgentParty>>) =
            apply {
                this.transferTargets = transferTargets.map { it.toMutableList() }
            }

        /**
         * Adds a single [VoiceAgentParty] to [transferTargets].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addTransferTarget(transferTarget: VoiceAgentParty) =
            apply {
                transferTargets = (transferTargets ?: JsonField.of(mutableListOf())).also {
                    checkKnown("transferTargets", it).add(transferTarget)
                }
            }

        fun updatedAt(updatedAt: OffsetDateTime?) = updatedAt(JsonField.ofNullable(updatedAt))

        /** Alias for calling [Builder.updatedAt] with `updatedAt.orElse(null)`. */
        fun updatedAt(updatedAt: Optional<OffsetDateTime>) = updatedAt(updatedAt.getOrNull())

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) =
            apply {
                this.updatedAt = updatedAt
            }

        /** Where the gateway dials the agent; null when the agent dials in with your API key. */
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
         * Returns an immutable instance of [VoiceAgent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): VoiceAgent =
            VoiceAgent(
              id,
              audio,
              createdAt,
              fallback,
              greeting,
              limits,
              name,
              sessionType,
              signingSecret,
              speech,
              (tools?: JsonMissing.of()).map { it.toImmutable() },
              transcripts,
              (transferTargets?: JsonMissing.of()).map { it.toImmutable() },
              updatedAt,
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
    fun validate(): VoiceAgent =
        apply {
            if (validated) {
              return@apply
            }

            id()
            audio().ifPresent { it.validate() }
            createdAt()
            fallback().ifPresent { it.validate() }
            greeting()
            limits().ifPresent { it.validate() }
            name()
            sessionType()
            signingSecret()
            speech().ifPresent { it.validate() }
            tools()
            transcripts().ifPresent { it.validate() }
            transferTargets().ifPresent { it.forEach { it.validate() } }
            updatedAt()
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
    internal fun validity(): Int = (if (id.asKnown().isPresent) 1 else 0) + (audio.asKnown().getOrNull()?.validity() ?: 0) + (if (createdAt.asKnown().isPresent) 1 else 0) + (fallback.asKnown().getOrNull()?.validity() ?: 0) + (if (greeting.asKnown().isPresent) 1 else 0) + (limits.asKnown().getOrNull()?.validity() ?: 0) + (if (name.asKnown().isPresent) 1 else 0) + (if (sessionType.asKnown().isPresent) 1 else 0) + (if (signingSecret.asKnown().isPresent) 1 else 0) + (speech.asKnown().getOrNull()?.validity() ?: 0) + (tools.asKnown().getOrNull()?.size ?: 0) + (transcripts.asKnown().getOrNull()?.validity() ?: 0) + (transferTargets.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) + (if (updatedAt.asKnown().isPresent) 1 else 0) + (if (websocketUrl.asKnown().isPresent) 1 else 0)

    /** Audio sessions: the sample rate in use. */
    @JsonDeserialize(using = Audio.Deserializer::class)
    @JsonSerialize(using = Audio.Serializer::class)
    class Audio private constructor(
        private val voiceAgent: VoiceAgentAudio? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        fun voiceAgent(): Optional<VoiceAgentAudio> = Optional.ofNullable(voiceAgent)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isVoiceAgent(): Boolean = voiceAgent != null

        fun isJsonValue(): Boolean = jsonValue != null

        fun asVoiceAgent(): VoiceAgentAudio = voiceAgent.getOrThrow("voiceAgent")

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
         *     public Optional<String> visitVoiceAgent(VoiceAgentAudio voiceAgent) {
         *         return Optional.of(voiceAgent.toString());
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
                voiceAgent != null -> visitor.visitVoiceAgent(voiceAgent)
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
                    override fun visitVoiceAgent(voiceAgent: VoiceAgentAudio) {
                      voiceAgent.validate()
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
                override fun visitVoiceAgent(voiceAgent: VoiceAgentAudio) = voiceAgent.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Audio && voiceAgent == other.voiceAgent && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(voiceAgent, jsonValue)

        override fun toString(): String =
            when {
                voiceAgent != null -> "Audio{voiceAgent=$voiceAgent}"
                jsonValue != null -> "Audio{jsonValue=$jsonValue}"
                _json != null -> "Audio{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Audio")
            }

        companion object {

            @JvmStatic
            fun ofVoiceAgent(voiceAgent: VoiceAgentAudio) = Audio(voiceAgent = voiceAgent)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Audio(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Audio] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitVoiceAgent(voiceAgent: VoiceAgentAudio): T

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
                      tryDeserialize(node, jacksonTypeRef<VoiceAgentAudio>())
                          ?.let {
                              Audio(voiceAgent = it, _json = json)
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
                  value.voiceAgent != null -> generator.writeObject(value.voiceAgent)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Audio")
              }
            }
        }
    }

    @JsonDeserialize(using = Fallback.Deserializer::class)
    @JsonSerialize(using = Fallback.Serializer::class)
    class Fallback private constructor(
        private val voiceAgentParty: VoiceAgentParty? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        fun voiceAgentParty(): Optional<VoiceAgentParty> = Optional.ofNullable(voiceAgentParty)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isVoiceAgentParty(): Boolean = voiceAgentParty != null

        fun isJsonValue(): Boolean = jsonValue != null

        fun asVoiceAgentParty(): VoiceAgentParty = voiceAgentParty.getOrThrow("voiceAgentParty")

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
         *     public Optional<String> visitVoiceAgentParty(VoiceAgentParty voiceAgentParty) {
         *         return Optional.of(voiceAgentParty.toString());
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
                voiceAgentParty != null -> visitor.visitVoiceAgentParty(voiceAgentParty)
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
                    override fun visitVoiceAgentParty(voiceAgentParty: VoiceAgentParty) {
                      voiceAgentParty.validate()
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
                override fun visitVoiceAgentParty(voiceAgentParty: VoiceAgentParty) = voiceAgentParty.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Fallback && voiceAgentParty == other.voiceAgentParty && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(voiceAgentParty, jsonValue)

        override fun toString(): String =
            when {
                voiceAgentParty != null -> "Fallback{voiceAgentParty=$voiceAgentParty}"
                jsonValue != null -> "Fallback{jsonValue=$jsonValue}"
                _json != null -> "Fallback{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Fallback")
            }

        companion object {

            @JvmStatic
            fun ofVoiceAgentParty(voiceAgentParty: VoiceAgentParty) = Fallback(voiceAgentParty = voiceAgentParty)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Fallback(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Fallback] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitVoiceAgentParty(voiceAgentParty: VoiceAgentParty): T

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
                      tryDeserialize(node, jacksonTypeRef<VoiceAgentParty>())
                          ?.let {
                              Fallback(voiceAgentParty = it, _json = json)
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
                  value.voiceAgentParty != null -> generator.writeObject(value.voiceAgentParty)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Fallback")
              }
            }
        }
    }

    /** Text sessions: the speech setting, voice and language in use. */
    @JsonDeserialize(using = Speech.Deserializer::class)
    @JsonSerialize(using = Speech.Serializer::class)
    class Speech private constructor(
        private val voiceAgent: VoiceAgentSpeech? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        fun voiceAgent(): Optional<VoiceAgentSpeech> = Optional.ofNullable(voiceAgent)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isVoiceAgent(): Boolean = voiceAgent != null

        fun isJsonValue(): Boolean = jsonValue != null

        fun asVoiceAgent(): VoiceAgentSpeech = voiceAgent.getOrThrow("voiceAgent")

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
         *     public Optional<String> visitVoiceAgent(VoiceAgentSpeech voiceAgent) {
         *         return Optional.of(voiceAgent.toString());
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
                voiceAgent != null -> visitor.visitVoiceAgent(voiceAgent)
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
                    override fun visitVoiceAgent(voiceAgent: VoiceAgentSpeech) {
                      voiceAgent.validate()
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
                override fun visitVoiceAgent(voiceAgent: VoiceAgentSpeech) = voiceAgent.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Speech && voiceAgent == other.voiceAgent && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(voiceAgent, jsonValue)

        override fun toString(): String =
            when {
                voiceAgent != null -> "Speech{voiceAgent=$voiceAgent}"
                jsonValue != null -> "Speech{jsonValue=$jsonValue}"
                _json != null -> "Speech{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Speech")
            }

        companion object {

            @JvmStatic
            fun ofVoiceAgent(voiceAgent: VoiceAgentSpeech) = Speech(voiceAgent = voiceAgent)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Speech(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Speech] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitVoiceAgent(voiceAgent: VoiceAgentSpeech): T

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
                      tryDeserialize(node, jacksonTypeRef<VoiceAgentSpeech>())
                          ?.let {
                              Speech(voiceAgent = it, _json = json)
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
                  value.voiceAgent != null -> generator.writeObject(value.voiceAgent)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Speech")
              }
            }
        }
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is VoiceAgent && id == other.id && audio == other.audio && createdAt == other.createdAt && fallback == other.fallback && greeting == other.greeting && limits == other.limits && name == other.name && sessionType == other.sessionType && signingSecret == other.signingSecret && speech == other.speech && tools == other.tools && transcripts == other.transcripts && transferTargets == other.transferTargets && updatedAt == other.updatedAt && websocketUrl == other.websocketUrl && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(id, audio, createdAt, fallback, greeting, limits, name, sessionType, signingSecret, speech, tools, transcripts, transferTargets, updatedAt, websocketUrl, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "VoiceAgent{id=$id, audio=$audio, createdAt=$createdAt, fallback=$fallback, greeting=$greeting, limits=$limits, name=$name, sessionType=$sessionType, signingSecret=$signingSecret, speech=$speech, tools=$tools, transcripts=$transcripts, transferTargets=$transferTargets, updatedAt=$updatedAt, websocketUrl=$websocketUrl, additionalProperties=$additionalProperties}"
}
