// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.channels.rcs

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
import dm.sent.models.channels.rcs.ApiResponseOfRcsAgent
import dm.sent.models.channels.rcs.RcsAgent
import dm.sent.models.webhooks.ApiMeta
import dm.sent.models.webhooks.ErrorDetail
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Standard API response envelope for all v3 endpoints */
class ApiResponseOfRcsAgent @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val data: JsonField<Data>,
    private val error: JsonField<Error>,
    private val meta: JsonField<ApiMeta>,
    private val success: JsonField<Boolean>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("data") @ExcludeMissing data: JsonField<Data> = JsonMissing.of(),
        @JsonProperty("error") @ExcludeMissing error: JsonField<Error> = JsonMissing.of(),
        @JsonProperty("meta") @ExcludeMissing meta: JsonField<ApiMeta> = JsonMissing.of(),
        @JsonProperty("success") @ExcludeMissing success: JsonField<Boolean> = JsonMissing.of()
    ) : this(
      data,
      error,
      meta,
      success,
      mutableMapOf(),
    )

    /**
     * The response data (null if error)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun data(): Optional<Data> = data.getOptional("data")

    /**
     * Error details. Omitted on success.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun error(): Optional<Error> = error.getOptional("error")

    /**
     * Request and response metadata
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun meta(): Optional<ApiMeta> = meta.getOptional("meta")

    /**
     * Indicates whether the request was successful
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun success(): Optional<Boolean> = success.getOptional("success")

    /**
     * Returns the raw JSON value of [data].
     *
     * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data")
    @ExcludeMissing
    fun _data(): JsonField<Data> = data

    /**
     * Returns the raw JSON value of [error].
     *
     * Unlike [error], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("error")
    @ExcludeMissing
    fun _error(): JsonField<Error> = error

    /**
     * Returns the raw JSON value of [meta].
     *
     * Unlike [meta], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("meta")
    @ExcludeMissing
    fun _meta(): JsonField<ApiMeta> = meta

    /**
     * Returns the raw JSON value of [success].
     *
     * Unlike [success], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("success")
    @ExcludeMissing
    fun _success(): JsonField<Boolean> = success

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
      additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /** Returns a mutable builder for constructing an instance of [ApiResponseOfRcsAgent]. */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [ApiResponseOfRcsAgent]. */
    class Builder internal constructor() {

        private var data: JsonField<Data> = JsonMissing.of()
        private var error: JsonField<Error> = JsonMissing.of()
        private var meta: JsonField<ApiMeta> = JsonMissing.of()
        private var success: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(apiResponseOfRcsAgent: ApiResponseOfRcsAgent) =
            apply {
                data = apiResponseOfRcsAgent.data
                error = apiResponseOfRcsAgent.error
                meta = apiResponseOfRcsAgent.meta
                success = apiResponseOfRcsAgent.success
                additionalProperties = apiResponseOfRcsAgent.additionalProperties.toMutableMap()
            }

        /** The response data (null if error) */
        fun data(data: Data?) = data(JsonField.ofNullable(data))

        /** Alias for calling [Builder.data] with `data.orElse(null)`. */
        fun data(data: Optional<Data>) = data(data.getOrNull())

        /**
         * Sets [Builder.data] to an arbitrary JSON value.
         *
         * You should usually call [Builder.data] with a well-typed [Data] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun data(data: JsonField<Data>) =
            apply {
                this.data = data
            }

        /** Alias for calling [data] with `Data.ofRcsAgent(rcsAgent)`. */
        fun data(rcsAgent: RcsAgent) = data(Data.ofRcsAgent(rcsAgent))

        /** Alias for calling [data] with `Data.ofJsonValue(jsonValue)`. */
        fun data(jsonValue: JsonValue) = data(Data.ofJsonValue(jsonValue))

        /** Error details. Omitted on success. */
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

        /** Alias for calling [error] with `Error.ofDetail(detail)`. */
        fun error(detail: ErrorDetail) = error(Error.ofDetail(detail))

        /** Alias for calling [error] with `Error.ofJsonValue(jsonValue)`. */
        fun error(jsonValue: JsonValue) = error(Error.ofJsonValue(jsonValue))

        /** Request and response metadata */
        fun meta(meta: ApiMeta) = meta(JsonField.of(meta))

        /**
         * Sets [Builder.meta] to an arbitrary JSON value.
         *
         * You should usually call [Builder.meta] with a well-typed [ApiMeta] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun meta(meta: JsonField<ApiMeta>) =
            apply {
                this.meta = meta
            }

        /** Indicates whether the request was successful */
        fun success(success: Boolean) = success(JsonField.of(success))

        /**
         * Sets [Builder.success] to an arbitrary JSON value.
         *
         * You should usually call [Builder.success] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun success(success: JsonField<Boolean>) =
            apply {
                this.success = success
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
         * Returns an immutable instance of [ApiResponseOfRcsAgent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ApiResponseOfRcsAgent =
            ApiResponseOfRcsAgent(
              data,
              error,
              meta,
              success,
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
    fun validate(): ApiResponseOfRcsAgent =
        apply {
            if (validated) {
              return@apply
            }

            data().ifPresent { it.validate() }
            error().ifPresent { it.validate() }
            meta().ifPresent { it.validate() }
            success()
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
    internal fun validity(): Int = (data.asKnown().getOrNull()?.validity() ?: 0) + (error.asKnown().getOrNull()?.validity() ?: 0) + (meta.asKnown().getOrNull()?.validity() ?: 0) + (if (success.asKnown().isPresent) 1 else 0)

    /** The response data (null if error) */
    @JsonDeserialize(using = Data.Deserializer::class)
    @JsonSerialize(using = Data.Serializer::class)
    class Data private constructor(
        private val rcsAgent: RcsAgent? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /**
         * An RCS agent as its owner sees it: the order form back, plus where the submission stands.
         *
         * Not RcsSenderResponse. That one is the admin projection and carries the pipeline we
         * track about a customer's request — internalStatus, statusReason,
         * isLaunched — and the S3 keys behind the assets. None of that is the customer's to read: an internal
         * status is a note to ourselves, and an S3 key is a storage detail that would become a contract the moment
         * it was published.
         *
         * What is here is what the caller sent, in the names it sent them under, plus the three things only we
         * can answer: the record's id, its status, and the number it sends from. So a read after a
         * write shows the form as stored rather than as echoed.
         */
        fun rcsAgent(): Optional<RcsAgent> = Optional.ofNullable(rcsAgent)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isRcsAgent(): Boolean = rcsAgent != null

        fun isJsonValue(): Boolean = jsonValue != null

        /**
         * An RCS agent as its owner sees it: the order form back, plus where the submission stands.
         *
         * Not RcsSenderResponse. That one is the admin projection and carries the pipeline we
         * track about a customer's request — internalStatus, statusReason,
         * isLaunched — and the S3 keys behind the assets. None of that is the customer's to read: an internal
         * status is a note to ourselves, and an S3 key is a storage detail that would become a contract the moment
         * it was published.
         *
         * What is here is what the caller sent, in the names it sent them under, plus the three things only we
         * can answer: the record's id, its status, and the number it sends from. So a read after a
         * write shows the form as stored rather than as echoed.
         */
        fun asRcsAgent(): RcsAgent = rcsAgent.getOrThrow("rcsAgent")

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
         * Optional<String> result = data.accept(new Data.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitRcsAgent(RcsAgent rcsAgent) {
         *         return Optional.of(rcsAgent.toString());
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
                rcsAgent != null -> visitor.visitRcsAgent(rcsAgent)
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
        fun validate(): Data =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitRcsAgent(rcsAgent: RcsAgent) {
                      rcsAgent.validate()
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
                override fun visitRcsAgent(rcsAgent: RcsAgent) = rcsAgent.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Data && rcsAgent == other.rcsAgent && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(rcsAgent, jsonValue)

        override fun toString(): String =
            when {
                rcsAgent != null -> "Data{rcsAgent=$rcsAgent}"
                jsonValue != null -> "Data{jsonValue=$jsonValue}"
                _json != null -> "Data{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Data")
            }

        companion object {

            /**
             * An RCS agent as its owner sees it: the order form back, plus where the submission stands.
             *
             * Not RcsSenderResponse. That one is the admin projection and carries the pipeline we
             * track about a customer's request — internalStatus, statusReason,
             * isLaunched — and the S3 keys behind the assets. None of that is the customer's to read: an internal
             * status is a note to ourselves, and an S3 key is a storage detail that would become a contract the moment
             * it was published.
             *
             * What is here is what the caller sent, in the names it sent them under, plus the three things only we
             * can answer: the record's id, its status, and the number it sends from. So a read after a
             * write shows the form as stored rather than as echoed.
             */
            @JvmStatic
            fun ofRcsAgent(rcsAgent: RcsAgent) = Data(rcsAgent = rcsAgent)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Data(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Data] to a value of type [T]. */
        interface Visitor<out T> {

            /**
             * An RCS agent as its owner sees it: the order form back, plus where the submission stands.
             *
             * Not RcsSenderResponse. That one is the admin projection and carries the pipeline we
             * track about a customer's request — internalStatus, statusReason,
             * isLaunched — and the S3 keys behind the assets. None of that is the customer's to read: an internal
             * status is a note to ourselves, and an S3 key is a storage detail that would become a contract the moment
             * it was published.
             *
             * What is here is what the caller sent, in the names it sent them under, plus the three things only we
             * can answer: the record's id, its status, and the number it sends from. So a read after a
             * write shows the form as stored rather than as echoed.
             */
            fun visitRcsAgent(rcsAgent: RcsAgent): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Data] to a value of type [T].
             *
             * An instance of [Data] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Data: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Data>(Data::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Data {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<RcsAgent>())
                          ?.let {
                              Data(rcsAgent = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Data(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Data(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Data>(Data::class) {

            override fun serialize(value: Data, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.rcsAgent != null -> generator.writeObject(value.rcsAgent)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Data")
              }
            }
        }
    }

    /** Error details. Omitted on success. */
    @JsonDeserialize(using = Error.Deserializer::class)
    @JsonSerialize(using = Error.Serializer::class)
    class Error private constructor(
        private val detail: ErrorDetail? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /** Error information */
        fun detail(): Optional<ErrorDetail> = Optional.ofNullable(detail)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isDetail(): Boolean = detail != null

        fun isJsonValue(): Boolean = jsonValue != null

        /** Error information */
        fun asDetail(): ErrorDetail = detail.getOrThrow("detail")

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
         *     public Optional<String> visitDetail(ErrorDetail detail) {
         *         return Optional.of(detail.toString());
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
                detail != null -> visitor.visitDetail(detail)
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
                    override fun visitDetail(detail: ErrorDetail) {
                      detail.validate()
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
                override fun visitDetail(detail: ErrorDetail) = detail.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Error && detail == other.detail && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(detail, jsonValue)

        override fun toString(): String =
            when {
                detail != null -> "Error{detail=$detail}"
                jsonValue != null -> "Error{jsonValue=$jsonValue}"
                _json != null -> "Error{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Error")
            }

        companion object {

            /** Error information */
            @JvmStatic
            fun ofDetail(detail: ErrorDetail) = Error(detail = detail)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Error(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Error] to a value of type [T]. */
        interface Visitor<out T> {

            /** Error information */
            fun visitDetail(detail: ErrorDetail): T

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
                      tryDeserialize(node, jacksonTypeRef<ErrorDetail>())
                          ?.let {
                              Error(detail = it, _json = json)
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
                  value.detail != null -> generator.writeObject(value.detail)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Error")
              }
            }
        }
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is ApiResponseOfRcsAgent && data == other.data && error == other.error && meta == other.meta && success == other.success && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, error, meta, success, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "ApiResponseOfRcsAgent{data=$data, error=$error, meta=$meta, success=$success, additionalProperties=$additionalProperties}"
}
