// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.voice.calls.participants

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
import dm.sent.core.allMaxBy
import dm.sent.core.getOrThrow
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.voice.calls.participants.CallParticipantTarget
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** A participant to add to a call */
@JsonDeserialize(using = CallParticipantTarget.Deserializer::class)
@JsonSerialize(using = CallParticipantTarget.Serializer::class)
class CallParticipantTarget private constructor(
    private val unionMember0: UnionMember0? = null,
    private val unionMember1: UnionMember1? = null,
    private val _json: JsonValue? = null,

) {

    fun unionMember0(): Optional<UnionMember0> = Optional.ofNullable(unionMember0)

    fun unionMember1(): Optional<UnionMember1> = Optional.ofNullable(unionMember1)

    fun isUnionMember0(): Boolean = unionMember0 != null

    fun isUnionMember1(): Boolean = unionMember1 != null

    fun asUnionMember0(): UnionMember0 = unionMember0.getOrThrow("unionMember0")

    fun asUnionMember1(): UnionMember1 = unionMember1.getOrThrow("unionMember1")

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
     * Optional<String> result = callParticipantTarget.accept(new CallParticipantTarget.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitUnionMember0(UnionMember0 unionMember0) {
     *         return Optional.of(unionMember0.toString());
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
            unionMember0 != null -> visitor.visitUnionMember0(unionMember0)
            unionMember1 != null -> visitor.visitUnionMember1(unionMember1)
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
    fun validate(): CallParticipantTarget =
        apply {
            if (validated) {
              return@apply
            }

            accept(object : Visitor<Unit> {
                override fun visitUnionMember0(unionMember0: UnionMember0) {
                  unionMember0.validate()
                }

                override fun visitUnionMember1(unionMember1: UnionMember1) {
                  unionMember1.validate()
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
            override fun visitUnionMember0(unionMember0: UnionMember0) = unionMember0.validity()

            override fun visitUnionMember1(unionMember1: UnionMember1) = unionMember1.validity()

            override fun unknown(json: JsonValue?) = 0
        })

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is CallParticipantTarget && unionMember0 == other.unionMember0 && unionMember1 == other.unionMember1
    }

    override fun hashCode(): Int = Objects.hash(unionMember0, unionMember1)

    override fun toString(): String =
        when {
            unionMember0 != null -> "CallParticipantTarget{unionMember0=$unionMember0}"
            unionMember1 != null -> "CallParticipantTarget{unionMember1=$unionMember1}"
            _json != null -> "CallParticipantTarget{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid CallParticipantTarget")
        }

    companion object {

        @JvmStatic
        fun ofUnionMember0(unionMember0: UnionMember0) = CallParticipantTarget(unionMember0 = unionMember0)

        @JvmStatic
        fun ofUnionMember1(unionMember1: UnionMember1) = CallParticipantTarget(unionMember1 = unionMember1)
    }

    /** An interface that defines how to map each variant of [CallParticipantTarget] to a value of type [T]. */
    interface Visitor<out T> {

        fun visitUnionMember0(unionMember0: UnionMember0): T

        fun visitUnionMember1(unionMember1: UnionMember1): T

        /**
         * Maps an unknown variant of [CallParticipantTarget] to a value of type [T].
         *
         * An instance of [CallParticipantTarget] can contain an unknown variant if it was deserialized from data
         * that doesn't match any known variant. For example, if the SDK is on an older version than the
         * API, then the API may respond with new variants that the SDK is unaware of.
         *
         * @throws SentInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
          throw SentInvalidDataException("Unknown CallParticipantTarget: $json")
        }
    }

    internal class Deserializer : BaseDeserializer<CallParticipantTarget>(CallParticipantTarget::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): CallParticipantTarget {
          val json = JsonValue.fromJsonNode(node)

          val bestMatches = sequenceOf(
                  tryDeserialize(node, jacksonTypeRef<UnionMember0>())
                      ?.let {
                          CallParticipantTarget(unionMember0 = it, _json = json)
                      },
                  tryDeserialize(node, jacksonTypeRef<UnionMember1>())
                      ?.let {
                          CallParticipantTarget(unionMember1 = it, _json = json)
                      }
              )
              .filterNotNull()
              .allMaxBy { it.validity() }
              .toList()
          return when (bestMatches.size) {
              // This can happen if what we're deserializing is completely incompatible with all the possible variants (e.g. deserializing from boolean).
              0 -> CallParticipantTarget(_json = json)
              1 -> bestMatches.single()
              // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
              else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
          }
        }
    }

    internal class Serializer : BaseSerializer<CallParticipantTarget>(CallParticipantTarget::class) {

        override fun serialize(value: CallParticipantTarget, generator: JsonGenerator, provider: SerializerProvider) {
          when {
              value.unionMember0 != null -> generator.writeObject(value.unionMember0)
              value.unionMember1 != null -> generator.writeObject(value.unionMember1)
              value._json != null -> generator.writeObject(value._json)
              else -> throw IllegalStateException("Invalid CallParticipantTarget")
          }
        }
    }

    class UnionMember0 @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val kind: JsonField<Kind>,
        private val value: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("kind") @ExcludeMissing kind: JsonField<Kind> = JsonMissing.of(),
            @JsonProperty("value") @ExcludeMissing value: JsonField<String> = JsonMissing.of()
        ) : this(
          kind,
          value,
          mutableMapOf(),
        )

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun kind(): Optional<Kind> = kind.getOptional("kind")

        /**
         * For user, an identity matching ^[A-Za-z0-9_-]{1,200}$. For number, an E.164 phone number.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun value(): Optional<String> = value.getOptional("value")

        /**
         * Returns the raw JSON value of [kind].
         *
         * Unlike [kind], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("kind")
        @ExcludeMissing
        fun _kind(): JsonField<Kind> = kind

        /**
         * Returns the raw JSON value of [value].
         *
         * Unlike [value], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("value")
        @ExcludeMissing
        fun _value(): JsonField<String> = value

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
          additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [UnionMember0]. */
            @JvmStatic
            fun builder() = Builder()
        }

        /** A builder for [UnionMember0]. */
        class Builder internal constructor() {

            private var kind: JsonField<Kind> = JsonMissing.of()
            private var value: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(unionMember0: UnionMember0) =
                apply {
                    kind = unionMember0.kind
                    value = unionMember0.value
                    additionalProperties = unionMember0.additionalProperties.toMutableMap()
                }

            fun kind(kind: Kind) = kind(JsonField.of(kind))

            /**
             * Sets [Builder.kind] to an arbitrary JSON value.
             *
             * You should usually call [Builder.kind] with a well-typed [Kind] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun kind(kind: JsonField<Kind>) =
                apply {
                    this.kind = kind
                }

            /** For user, an identity matching ^[A-Za-z0-9_-]{1,200}$. For number, an E.164 phone number. */
            fun value(value: String) = value(JsonField.of(value))

            /**
             * Sets [Builder.value] to an arbitrary JSON value.
             *
             * You should usually call [Builder.value] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun value(value: JsonField<String>) =
                apply {
                    this.value = value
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
             * Returns an immutable instance of [UnionMember0].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): UnionMember0 =
                UnionMember0(
                  kind,
                  value,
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
        fun validate(): UnionMember0 =
            apply {
                if (validated) {
                  return@apply
                }

                kind().ifPresent { it.validate() }
                value()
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
        internal fun validity(): Int = (kind.asKnown().getOrNull()?.validity() ?: 0) + (if (value.asKnown().isPresent) 1 else 0)

        class Kind @JsonCreator private constructor(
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

                @JvmField val NUMBER = of("number")

                @JvmStatic fun of(value: String) = Kind(JsonField.of(value))
            }

            /** An enum containing [Kind]'s known values. */
            enum class Known {
                NUMBER,
            }

            /**
             * An enum containing [Kind]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Kind] can contain an unknown value in a couple of cases:
             *
             * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
             *   an older version than the API, then the API may respond with new members that the SDK is unaware
             *   of.
             *
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                NUMBER,
                /** An enum member indicating that [Kind] was instantiated with an unknown value. */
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
                    NUMBER -> Value.NUMBER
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
                    NUMBER -> Known.NUMBER
                    else -> throw SentInvalidDataException("Unknown Kind: $value")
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
            fun validate(): Kind =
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

              return other is Kind && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is UnionMember0 && kind == other.kind && value == other.value && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(kind, value, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "UnionMember0{kind=$kind, value=$value, additionalProperties=$additionalProperties}"
    }

    class UnionMember1 @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val kind: JsonField<Kind>,
        private val value: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("kind") @ExcludeMissing kind: JsonField<Kind> = JsonMissing.of(),
            @JsonProperty("value") @ExcludeMissing value: JsonField<String> = JsonMissing.of()
        ) : this(
          kind,
          value,
          mutableMapOf(),
        )

        /**
         * user for one of your app users, number for a phone number
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun kind(): Optional<Kind> = kind.getOptional("kind")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun value(): Optional<String> = value.getOptional("value")

        /**
         * Returns the raw JSON value of [kind].
         *
         * Unlike [kind], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("kind")
        @ExcludeMissing
        fun _kind(): JsonField<Kind> = kind

        /**
         * Returns the raw JSON value of [value].
         *
         * Unlike [value], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("value")
        @ExcludeMissing
        fun _value(): JsonField<String> = value

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
          additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [UnionMember1]. */
            @JvmStatic
            fun builder() = Builder()
        }

        /** A builder for [UnionMember1]. */
        class Builder internal constructor() {

            private var kind: JsonField<Kind> = JsonMissing.of()
            private var value: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(unionMember1: UnionMember1) =
                apply {
                    kind = unionMember1.kind
                    value = unionMember1.value
                    additionalProperties = unionMember1.additionalProperties.toMutableMap()
                }

            /** user for one of your app users, number for a phone number */
            fun kind(kind: Kind) = kind(JsonField.of(kind))

            /**
             * Sets [Builder.kind] to an arbitrary JSON value.
             *
             * You should usually call [Builder.kind] with a well-typed [Kind] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun kind(kind: JsonField<Kind>) =
                apply {
                    this.kind = kind
                }

            fun value(value: String) = value(JsonField.of(value))

            /**
             * Sets [Builder.value] to an arbitrary JSON value.
             *
             * You should usually call [Builder.value] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun value(value: JsonField<String>) =
                apply {
                    this.value = value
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
             * Returns an immutable instance of [UnionMember1].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): UnionMember1 =
                UnionMember1(
                  kind,
                  value,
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
        fun validate(): UnionMember1 =
            apply {
                if (validated) {
                  return@apply
                }

                kind().ifPresent { it.validate() }
                value()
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
        internal fun validity(): Int = (kind.asKnown().getOrNull()?.validity() ?: 0) + (if (value.asKnown().isPresent) 1 else 0)

        /** user for one of your app users, number for a phone number */
        class Kind @JsonCreator private constructor(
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

                @JvmField val USER = of("user")

                @JvmField val NUMBER = of("number")

                @JvmStatic fun of(value: String) = Kind(JsonField.of(value))
            }

            /** An enum containing [Kind]'s known values. */
            enum class Known {
                USER,
                NUMBER,
            }

            /**
             * An enum containing [Kind]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Kind] can contain an unknown value in a couple of cases:
             *
             * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
             *   an older version than the API, then the API may respond with new members that the SDK is unaware
             *   of.
             *
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                USER,
                NUMBER,
                /** An enum member indicating that [Kind] was instantiated with an unknown value. */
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
                    USER -> Value.USER
                    NUMBER -> Value.NUMBER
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
                    USER -> Known.USER
                    NUMBER -> Known.NUMBER
                    else -> throw SentInvalidDataException("Unknown Kind: $value")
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
            fun validate(): Kind =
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

              return other is Kind && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is UnionMember1 && kind == other.kind && value == other.value && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(kind, value, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "UnionMember1{kind=$kind, value=$value, additionalProperties=$additionalProperties}"
    }
}
