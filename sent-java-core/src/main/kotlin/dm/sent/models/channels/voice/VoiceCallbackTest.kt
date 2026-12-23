// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.channels.voice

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
import dm.sent.core.getOrThrow
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.channels.voice.VoiceCallbackTest
import dm.sent.models.channels.voice.VoiceCallbackTestErrorInfo
import dm.sent.models.channels.voice.VoiceCallbackTestRequestInfo
import dm.sent.models.channels.voice.VoiceCallbackTestResponseInfo
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** The verdict of a test question sent to your callback URL */
class VoiceCallbackTest @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val answer: JsonField<Answer>,
    private val callId: JsonField<String>,
    private val error: JsonField<Error>,
    private val outcome: JsonField<String>,
    private val request: JsonField<Request>,
    private val response: JsonField<Response>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("answer") @ExcludeMissing answer: JsonField<Answer> = JsonMissing.of(),
        @JsonProperty("call_id") @ExcludeMissing callId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("error") @ExcludeMissing error: JsonField<Error> = JsonMissing.of(),
        @JsonProperty("outcome") @ExcludeMissing outcome: JsonField<String> = JsonMissing.of(),
        @JsonProperty("request") @ExcludeMissing request: JsonField<Request> = JsonMissing.of(),
        @JsonProperty("response") @ExcludeMissing response: JsonField<Response> = JsonMissing.of()
    ) : this(
      answer,
      callId,
      error,
      outcome,
      request,
      response,
      mutableMapOf(),
    )

    /**
     * Your answer as Sent read it, with numbers in E.164 and a missing caller id filled in. Set only when the outcome is ok.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun answer(): Optional<Answer> = answer.getOptional("answer")

    /**
     * The call id the test question carried. It does not exist anywhere else and cannot be looked up.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun callId(): Optional<String> = callId.getOptional("call_id")

    /**
     * What was wrong. Set only when the outcome is not ok.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun error(): Optional<Error> = error.getOptional("error")

    /**
     * What happened: ok, timeout, connection_failed, http_error or invalid_answer
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun outcome(): Optional<String> = outcome.getOptional("outcome")

    /**
     * Prepared request. Null if initial URL validation fails. A connection_failed result can include
     * a request that never reached your endpoint.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun request(): Optional<Request> = request.getOptional("request")

    /**
     * What your endpoint answered. Null when no response arrived.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun response(): Optional<Response> = response.getOptional("response")

    /**
     * Returns the raw JSON value of [answer].
     *
     * Unlike [answer], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("answer")
    @ExcludeMissing
    fun _answer(): JsonField<Answer> = answer

    /**
     * Returns the raw JSON value of [callId].
     *
     * Unlike [callId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("call_id")
    @ExcludeMissing
    fun _callId(): JsonField<String> = callId

    /**
     * Returns the raw JSON value of [error].
     *
     * Unlike [error], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("error")
    @ExcludeMissing
    fun _error(): JsonField<Error> = error

    /**
     * Returns the raw JSON value of [outcome].
     *
     * Unlike [outcome], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("outcome")
    @ExcludeMissing
    fun _outcome(): JsonField<String> = outcome

    /**
     * Returns the raw JSON value of [request].
     *
     * Unlike [request], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("request")
    @ExcludeMissing
    fun _request(): JsonField<Request> = request

    /**
     * Returns the raw JSON value of [response].
     *
     * Unlike [response], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("response")
    @ExcludeMissing
    fun _response(): JsonField<Response> = response

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
      additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /** Returns a mutable builder for constructing an instance of [VoiceCallbackTest]. */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [VoiceCallbackTest]. */
    class Builder internal constructor() {

        private var answer: JsonField<Answer> = JsonMissing.of()
        private var callId: JsonField<String> = JsonMissing.of()
        private var error: JsonField<Error> = JsonMissing.of()
        private var outcome: JsonField<String> = JsonMissing.of()
        private var request: JsonField<Request> = JsonMissing.of()
        private var response: JsonField<Response> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(voiceCallbackTest: VoiceCallbackTest) =
            apply {
                answer = voiceCallbackTest.answer
                callId = voiceCallbackTest.callId
                error = voiceCallbackTest.error
                outcome = voiceCallbackTest.outcome
                request = voiceCallbackTest.request
                response = voiceCallbackTest.response
                additionalProperties = voiceCallbackTest.additionalProperties.toMutableMap()
            }

        /** Your answer as Sent read it, with numbers in E.164 and a missing caller id filled in. Set only when the outcome is ok. */
        fun answer(answer: Answer?) = answer(JsonField.ofNullable(answer))

        /** Alias for calling [Builder.answer] with `answer.orElse(null)`. */
        fun answer(answer: Optional<Answer>) = answer(answer.getOrNull())

        /**
         * Sets [Builder.answer] to an arbitrary JSON value.
         *
         * You should usually call [Builder.answer] with a well-typed [Answer] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun answer(answer: JsonField<Answer>) =
            apply {
                this.answer = answer
            }

        /** Alias for calling [answer] with `Answer.ofSystemTextJsonJsonElement(systemTextJsonJsonElement)`. */
        fun answer(systemTextJsonJsonElement: JsonValue) = answer(Answer.ofSystemTextJsonJsonElement(systemTextJsonJsonElement))

        /** Alias for calling [answer] with `Answer.ofJsonValue(jsonValue)`. */
        fun answer(jsonValue: JsonValue) = answer(Answer.ofJsonValue(jsonValue))

        /** The call id the test question carried. It does not exist anywhere else and cannot be looked up. */
        fun callId(callId: String) = callId(JsonField.of(callId))

        /**
         * Sets [Builder.callId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.callId] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun callId(callId: JsonField<String>) =
            apply {
                this.callId = callId
            }

        /** What was wrong. Set only when the outcome is not ok. */
        fun error(error: Error?) = error(JsonField.ofNullable(error))

        /** Alias for calling [Builder.error] with `error.orElse(null)`. */
        fun error(error: Optional<Error>) = error(error.getOrNull())

        /**
         * Sets [Builder.error] to an arbitrary JSON value.
         *
         * You should usually call [Builder.error] with a well-typed [Error] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun error(error: JsonField<Error>) =
            apply {
                this.error = error
            }

        /** Alias for calling [error] with `Error.ofVoiceCallbackTestErrorInfo(voiceCallbackTestErrorInfo)`. */
        fun error(voiceCallbackTestErrorInfo: VoiceCallbackTestErrorInfo) = error(Error.ofVoiceCallbackTestErrorInfo(voiceCallbackTestErrorInfo))

        /** Alias for calling [error] with `Error.ofJsonValue(jsonValue)`. */
        fun error(jsonValue: JsonValue) = error(Error.ofJsonValue(jsonValue))

        /** What happened: ok, timeout, connection_failed, http_error or invalid_answer */
        fun outcome(outcome: String) = outcome(JsonField.of(outcome))

        /**
         * Sets [Builder.outcome] to an arbitrary JSON value.
         *
         * You should usually call [Builder.outcome] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun outcome(outcome: JsonField<String>) =
            apply {
                this.outcome = outcome
            }

        /**
         * Prepared request. Null if initial URL validation fails. A connection_failed result can include
         * a request that never reached your endpoint.
         */
        fun request(request: Request?) = request(JsonField.ofNullable(request))

        /** Alias for calling [Builder.request] with `request.orElse(null)`. */
        fun request(request: Optional<Request>) = request(request.getOrNull())

        /**
         * Sets [Builder.request] to an arbitrary JSON value.
         *
         * You should usually call [Builder.request] with a well-typed [Request] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun request(request: JsonField<Request>) =
            apply {
                this.request = request
            }

        /** Alias for calling [request] with `Request.ofVoiceCallbackTestRequestInfo(voiceCallbackTestRequestInfo)`. */
        fun request(voiceCallbackTestRequestInfo: VoiceCallbackTestRequestInfo) = request(Request.ofVoiceCallbackTestRequestInfo(voiceCallbackTestRequestInfo))

        /** Alias for calling [request] with `Request.ofJsonValue(jsonValue)`. */
        fun request(jsonValue: JsonValue) = request(Request.ofJsonValue(jsonValue))

        /** What your endpoint answered. Null when no response arrived. */
        fun response(response: Response?) = response(JsonField.ofNullable(response))

        /** Alias for calling [Builder.response] with `response.orElse(null)`. */
        fun response(response: Optional<Response>) = response(response.getOrNull())

        /**
         * Sets [Builder.response] to an arbitrary JSON value.
         *
         * You should usually call [Builder.response] with a well-typed [Response] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun response(response: JsonField<Response>) =
            apply {
                this.response = response
            }

        /** Alias for calling [response] with `Response.ofVoiceCallbackTestResponseInfo(voiceCallbackTestResponseInfo)`. */
        fun response(voiceCallbackTestResponseInfo: VoiceCallbackTestResponseInfo) = response(Response.ofVoiceCallbackTestResponseInfo(voiceCallbackTestResponseInfo))

        /** Alias for calling [response] with `Response.ofJsonValue(jsonValue)`. */
        fun response(jsonValue: JsonValue) = response(Response.ofJsonValue(jsonValue))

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
         * Returns an immutable instance of [VoiceCallbackTest].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): VoiceCallbackTest =
            VoiceCallbackTest(
              answer,
              callId,
              error,
              outcome,
              request,
              response,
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
    fun validate(): VoiceCallbackTest =
        apply {
            if (validated) {
              return@apply
            }

            answer().ifPresent { it.validate() }
            callId()
            error().ifPresent { it.validate() }
            outcome()
            request().ifPresent { it.validate() }
            response().ifPresent { it.validate() }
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
    internal fun validity(): Int = (answer.asKnown().getOrNull()?.validity() ?: 0) + (if (callId.asKnown().isPresent) 1 else 0) + (error.asKnown().getOrNull()?.validity() ?: 0) + (if (outcome.asKnown().isPresent) 1 else 0) + (request.asKnown().getOrNull()?.validity() ?: 0) + (response.asKnown().getOrNull()?.validity() ?: 0)

    /** Your answer as Sent read it, with numbers in E.164 and a missing caller id filled in. Set only when the outcome is ok. */
    @JsonDeserialize(using = Answer.Deserializer::class)
    @JsonSerialize(using = Answer.Serializer::class)
    class Answer private constructor(
        private val systemTextJsonJsonElement: JsonValue? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        fun systemTextJsonJsonElement(): Optional<JsonValue> = Optional.ofNullable(systemTextJsonJsonElement)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isSystemTextJsonJsonElement(): Boolean = systemTextJsonJsonElement != null

        fun isJsonValue(): Boolean = jsonValue != null

        fun asSystemTextJsonJsonElement(): JsonValue = systemTextJsonJsonElement.getOrThrow("systemTextJsonJsonElement")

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
         * Optional<String> result = answer.accept(new Answer.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitSystemTextJsonJsonElement(JsonValue systemTextJsonJsonElement) {
         *         return Optional.of(systemTextJsonJsonElement.toString());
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
                systemTextJsonJsonElement != null -> visitor.visitSystemTextJsonJsonElement(systemTextJsonJsonElement)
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
        fun validate(): Answer =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitSystemTextJsonJsonElement(systemTextJsonJsonElement: JsonValue) {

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
                override fun visitSystemTextJsonJsonElement(systemTextJsonJsonElement: JsonValue) = 1

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Answer && systemTextJsonJsonElement == other.systemTextJsonJsonElement && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(systemTextJsonJsonElement, jsonValue)

        override fun toString(): String =
            when {
                systemTextJsonJsonElement != null -> "Answer{systemTextJsonJsonElement=$systemTextJsonJsonElement}"
                jsonValue != null -> "Answer{jsonValue=$jsonValue}"
                _json != null -> "Answer{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Answer")
            }

        companion object {

            @JvmStatic
            fun ofSystemTextJsonJsonElement(systemTextJsonJsonElement: JsonValue) = Answer(systemTextJsonJsonElement = systemTextJsonJsonElement)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Answer(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Answer] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitSystemTextJsonJsonElement(systemTextJsonJsonElement: JsonValue): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Answer] to a value of type [T].
             *
             * An instance of [Answer] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Answer: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Answer>(Answer::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Answer {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Answer(systemTextJsonJsonElement = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Answer(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Answer(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Answer>(Answer::class) {

            override fun serialize(value: Answer, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.systemTextJsonJsonElement != null -> generator.writeObject(value.systemTextJsonJsonElement)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Answer")
              }
            }
        }
    }

    /** What was wrong. Set only when the outcome is not ok. */
    @JsonDeserialize(using = Error.Deserializer::class)
    @JsonSerialize(using = Error.Serializer::class)
    class Error private constructor(
        private val voiceCallbackTestErrorInfo: VoiceCallbackTestErrorInfo? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /** Why the test did not end with ok */
        fun voiceCallbackTestErrorInfo(): Optional<VoiceCallbackTestErrorInfo> = Optional.ofNullable(voiceCallbackTestErrorInfo)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isVoiceCallbackTestErrorInfo(): Boolean = voiceCallbackTestErrorInfo != null

        fun isJsonValue(): Boolean = jsonValue != null

        /** Why the test did not end with ok */
        fun asVoiceCallbackTestErrorInfo(): VoiceCallbackTestErrorInfo = voiceCallbackTestErrorInfo.getOrThrow("voiceCallbackTestErrorInfo")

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
         * Optional<String> result = error.accept(new Error.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitVoiceCallbackTestErrorInfo(VoiceCallbackTestErrorInfo voiceCallbackTestErrorInfo) {
         *         return Optional.of(voiceCallbackTestErrorInfo.toString());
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
                voiceCallbackTestErrorInfo != null -> visitor.visitVoiceCallbackTestErrorInfo(voiceCallbackTestErrorInfo)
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
        fun validate(): Error =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitVoiceCallbackTestErrorInfo(voiceCallbackTestErrorInfo: VoiceCallbackTestErrorInfo) {
                      voiceCallbackTestErrorInfo.validate()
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
                override fun visitVoiceCallbackTestErrorInfo(voiceCallbackTestErrorInfo: VoiceCallbackTestErrorInfo) = voiceCallbackTestErrorInfo.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Error && voiceCallbackTestErrorInfo == other.voiceCallbackTestErrorInfo && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(voiceCallbackTestErrorInfo, jsonValue)

        override fun toString(): String =
            when {
                voiceCallbackTestErrorInfo != null -> "Error{voiceCallbackTestErrorInfo=$voiceCallbackTestErrorInfo}"
                jsonValue != null -> "Error{jsonValue=$jsonValue}"
                _json != null -> "Error{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Error")
            }

        companion object {

            /** Why the test did not end with ok */
            @JvmStatic
            fun ofVoiceCallbackTestErrorInfo(voiceCallbackTestErrorInfo: VoiceCallbackTestErrorInfo) = Error(voiceCallbackTestErrorInfo = voiceCallbackTestErrorInfo)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Error(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Error] to a value of type [T]. */
        interface Visitor<out T> {

            /** Why the test did not end with ok */
            fun visitVoiceCallbackTestErrorInfo(voiceCallbackTestErrorInfo: VoiceCallbackTestErrorInfo): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Error] to a value of type [T].
             *
             * An instance of [Error] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Error: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Error>(Error::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Error {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<VoiceCallbackTestErrorInfo>())
                          ?.let {
                              Error(voiceCallbackTestErrorInfo = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Error(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Error(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Error>(Error::class) {

            override fun serialize(value: Error, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.voiceCallbackTestErrorInfo != null -> generator.writeObject(value.voiceCallbackTestErrorInfo)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Error")
              }
            }
        }
    }

    /**
     * Prepared request. Null if initial URL validation fails. A connection_failed result can include
     * a request that never reached your endpoint.
     */
    @JsonDeserialize(using = Request.Deserializer::class)
    @JsonSerialize(using = Request.Serializer::class)
    class Request private constructor(
        private val voiceCallbackTestRequestInfo: VoiceCallbackTestRequestInfo? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /** The test question exactly as it was sent */
        fun voiceCallbackTestRequestInfo(): Optional<VoiceCallbackTestRequestInfo> = Optional.ofNullable(voiceCallbackTestRequestInfo)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isVoiceCallbackTestRequestInfo(): Boolean = voiceCallbackTestRequestInfo != null

        fun isJsonValue(): Boolean = jsonValue != null

        /** The test question exactly as it was sent */
        fun asVoiceCallbackTestRequestInfo(): VoiceCallbackTestRequestInfo = voiceCallbackTestRequestInfo.getOrThrow("voiceCallbackTestRequestInfo")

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
         * Optional<String> result = request.accept(new Request.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitVoiceCallbackTestRequestInfo(VoiceCallbackTestRequestInfo voiceCallbackTestRequestInfo) {
         *         return Optional.of(voiceCallbackTestRequestInfo.toString());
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
                voiceCallbackTestRequestInfo != null -> visitor.visitVoiceCallbackTestRequestInfo(voiceCallbackTestRequestInfo)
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
        fun validate(): Request =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitVoiceCallbackTestRequestInfo(voiceCallbackTestRequestInfo: VoiceCallbackTestRequestInfo) {
                      voiceCallbackTestRequestInfo.validate()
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
                override fun visitVoiceCallbackTestRequestInfo(voiceCallbackTestRequestInfo: VoiceCallbackTestRequestInfo) = voiceCallbackTestRequestInfo.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Request && voiceCallbackTestRequestInfo == other.voiceCallbackTestRequestInfo && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(voiceCallbackTestRequestInfo, jsonValue)

        override fun toString(): String =
            when {
                voiceCallbackTestRequestInfo != null -> "Request{voiceCallbackTestRequestInfo=$voiceCallbackTestRequestInfo}"
                jsonValue != null -> "Request{jsonValue=$jsonValue}"
                _json != null -> "Request{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Request")
            }

        companion object {

            /** The test question exactly as it was sent */
            @JvmStatic
            fun ofVoiceCallbackTestRequestInfo(voiceCallbackTestRequestInfo: VoiceCallbackTestRequestInfo) = Request(voiceCallbackTestRequestInfo = voiceCallbackTestRequestInfo)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Request(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Request] to a value of type [T]. */
        interface Visitor<out T> {

            /** The test question exactly as it was sent */
            fun visitVoiceCallbackTestRequestInfo(voiceCallbackTestRequestInfo: VoiceCallbackTestRequestInfo): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Request] to a value of type [T].
             *
             * An instance of [Request] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Request: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Request>(Request::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Request {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<VoiceCallbackTestRequestInfo>())
                          ?.let {
                              Request(voiceCallbackTestRequestInfo = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Request(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Request(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Request>(Request::class) {

            override fun serialize(value: Request, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.voiceCallbackTestRequestInfo != null -> generator.writeObject(value.voiceCallbackTestRequestInfo)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Request")
              }
            }
        }
    }

    /** What your endpoint answered. Null when no response arrived. */
    @JsonDeserialize(using = Response.Deserializer::class)
    @JsonSerialize(using = Response.Serializer::class)
    class Response private constructor(
        private val voiceCallbackTestResponseInfo: VoiceCallbackTestResponseInfo? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /** What your endpoint answered */
        fun voiceCallbackTestResponseInfo(): Optional<VoiceCallbackTestResponseInfo> = Optional.ofNullable(voiceCallbackTestResponseInfo)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isVoiceCallbackTestResponseInfo(): Boolean = voiceCallbackTestResponseInfo != null

        fun isJsonValue(): Boolean = jsonValue != null

        /** What your endpoint answered */
        fun asVoiceCallbackTestResponseInfo(): VoiceCallbackTestResponseInfo = voiceCallbackTestResponseInfo.getOrThrow("voiceCallbackTestResponseInfo")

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
         * Optional<String> result = response.accept(new Response.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitVoiceCallbackTestResponseInfo(VoiceCallbackTestResponseInfo voiceCallbackTestResponseInfo) {
         *         return Optional.of(voiceCallbackTestResponseInfo.toString());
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
                voiceCallbackTestResponseInfo != null -> visitor.visitVoiceCallbackTestResponseInfo(voiceCallbackTestResponseInfo)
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
        fun validate(): Response =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitVoiceCallbackTestResponseInfo(voiceCallbackTestResponseInfo: VoiceCallbackTestResponseInfo) {
                      voiceCallbackTestResponseInfo.validate()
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
                override fun visitVoiceCallbackTestResponseInfo(voiceCallbackTestResponseInfo: VoiceCallbackTestResponseInfo) = voiceCallbackTestResponseInfo.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Response && voiceCallbackTestResponseInfo == other.voiceCallbackTestResponseInfo && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(voiceCallbackTestResponseInfo, jsonValue)

        override fun toString(): String =
            when {
                voiceCallbackTestResponseInfo != null -> "Response{voiceCallbackTestResponseInfo=$voiceCallbackTestResponseInfo}"
                jsonValue != null -> "Response{jsonValue=$jsonValue}"
                _json != null -> "Response{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Response")
            }

        companion object {

            /** What your endpoint answered */
            @JvmStatic
            fun ofVoiceCallbackTestResponseInfo(voiceCallbackTestResponseInfo: VoiceCallbackTestResponseInfo) = Response(voiceCallbackTestResponseInfo = voiceCallbackTestResponseInfo)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Response(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Response] to a value of type [T]. */
        interface Visitor<out T> {

            /** What your endpoint answered */
            fun visitVoiceCallbackTestResponseInfo(voiceCallbackTestResponseInfo: VoiceCallbackTestResponseInfo): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Response] to a value of type [T].
             *
             * An instance of [Response] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Response: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Response>(Response::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Response {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<VoiceCallbackTestResponseInfo>())
                          ?.let {
                              Response(voiceCallbackTestResponseInfo = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Response(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Response(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Response>(Response::class) {

            override fun serialize(value: Response, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.voiceCallbackTestResponseInfo != null -> generator.writeObject(value.voiceCallbackTestResponseInfo)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Response")
              }
            }
        }
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is VoiceCallbackTest && answer == other.answer && callId == other.callId && error == other.error && outcome == other.outcome && request == other.request && response == other.response && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(answer, callId, error, outcome, request, response, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "VoiceCallbackTest{answer=$answer, callId=$callId, error=$error, outcome=$outcome, request=$request, response=$response, additionalProperties=$additionalProperties}"
}
