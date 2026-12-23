// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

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
import dm.sent.core.checkKnown
import dm.sent.core.checkRequired
import dm.sent.core.getOrThrow
import dm.sent.core.toImmutable
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.templates.TemplateButton
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Interactive button in a message template */
@JsonDeserialize(using = TemplateButton.Deserializer::class)
@JsonSerialize(using = TemplateButton.Serializer::class)
class TemplateButton private constructor(
    private val unionMember0: UnionMember0? = null,
    private val unionMember1: UnionMember1? = null,
    private val unionMember2: UnionMember2? = null,
    private val unionMember3: UnionMember3? = null,
    private val unionMember4: UnionMember4? = null,
    private val unionMember5: UnionMember5? = null,
    private val _json: JsonValue? = null,

) {

    fun unionMember0(): Optional<UnionMember0> = Optional.ofNullable(unionMember0)

    fun unionMember1(): Optional<UnionMember1> = Optional.ofNullable(unionMember1)

    fun unionMember2(): Optional<UnionMember2> = Optional.ofNullable(unionMember2)

    fun unionMember3(): Optional<UnionMember3> = Optional.ofNullable(unionMember3)

    fun unionMember4(): Optional<UnionMember4> = Optional.ofNullable(unionMember4)

    fun unionMember5(): Optional<UnionMember5> = Optional.ofNullable(unionMember5)

    fun isUnionMember0(): Boolean = unionMember0 != null

    fun isUnionMember1(): Boolean = unionMember1 != null

    fun isUnionMember2(): Boolean = unionMember2 != null

    fun isUnionMember3(): Boolean = unionMember3 != null

    fun isUnionMember4(): Boolean = unionMember4 != null

    fun isUnionMember5(): Boolean = unionMember5 != null

    fun asUnionMember0(): UnionMember0 = unionMember0.getOrThrow("unionMember0")

    fun asUnionMember1(): UnionMember1 = unionMember1.getOrThrow("unionMember1")

    fun asUnionMember2(): UnionMember2 = unionMember2.getOrThrow("unionMember2")

    fun asUnionMember3(): UnionMember3 = unionMember3.getOrThrow("unionMember3")

    fun asUnionMember4(): UnionMember4 = unionMember4.getOrThrow("unionMember4")

    fun asUnionMember5(): UnionMember5 = unionMember5.getOrThrow("unionMember5")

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
     * Optional<String> result = templateButton.accept(new TemplateButton.Visitor<Optional<String>>() {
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
            unionMember2 != null -> visitor.visitUnionMember2(unionMember2)
            unionMember3 != null -> visitor.visitUnionMember3(unionMember3)
            unionMember4 != null -> visitor.visitUnionMember4(unionMember4)
            unionMember5 != null -> visitor.visitUnionMember5(unionMember5)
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
    fun validate(): TemplateButton =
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

                override fun visitUnionMember2(unionMember2: UnionMember2) {
                  unionMember2.validate()
                }

                override fun visitUnionMember3(unionMember3: UnionMember3) {
                  unionMember3.validate()
                }

                override fun visitUnionMember4(unionMember4: UnionMember4) {
                  unionMember4.validate()
                }

                override fun visitUnionMember5(unionMember5: UnionMember5) {
                  unionMember5.validate()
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

            override fun visitUnionMember2(unionMember2: UnionMember2) = unionMember2.validity()

            override fun visitUnionMember3(unionMember3: UnionMember3) = unionMember3.validity()

            override fun visitUnionMember4(unionMember4: UnionMember4) = unionMember4.validity()

            override fun visitUnionMember5(unionMember5: UnionMember5) = unionMember5.validity()

            override fun unknown(json: JsonValue?) = 0
        })

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is TemplateButton && unionMember0 == other.unionMember0 && unionMember1 == other.unionMember1 && unionMember2 == other.unionMember2 && unionMember3 == other.unionMember3 && unionMember4 == other.unionMember4 && unionMember5 == other.unionMember5
    }

    override fun hashCode(): Int = Objects.hash(unionMember0, unionMember1, unionMember2, unionMember3, unionMember4, unionMember5)

    override fun toString(): String =
        when {
            unionMember0 != null -> "TemplateButton{unionMember0=$unionMember0}"
            unionMember1 != null -> "TemplateButton{unionMember1=$unionMember1}"
            unionMember2 != null -> "TemplateButton{unionMember2=$unionMember2}"
            unionMember3 != null -> "TemplateButton{unionMember3=$unionMember3}"
            unionMember4 != null -> "TemplateButton{unionMember4=$unionMember4}"
            unionMember5 != null -> "TemplateButton{unionMember5=$unionMember5}"
            _json != null -> "TemplateButton{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid TemplateButton")
        }

    companion object {

        @JvmStatic
        fun ofUnionMember0(unionMember0: UnionMember0) = TemplateButton(unionMember0 = unionMember0)

        @JvmStatic
        fun ofUnionMember1(unionMember1: UnionMember1) = TemplateButton(unionMember1 = unionMember1)

        @JvmStatic
        fun ofUnionMember2(unionMember2: UnionMember2) = TemplateButton(unionMember2 = unionMember2)

        @JvmStatic
        fun ofUnionMember3(unionMember3: UnionMember3) = TemplateButton(unionMember3 = unionMember3)

        @JvmStatic
        fun ofUnionMember4(unionMember4: UnionMember4) = TemplateButton(unionMember4 = unionMember4)

        @JvmStatic
        fun ofUnionMember5(unionMember5: UnionMember5) = TemplateButton(unionMember5 = unionMember5)
    }

    /** An interface that defines how to map each variant of [TemplateButton] to a value of type [T]. */
    interface Visitor<out T> {

        fun visitUnionMember0(unionMember0: UnionMember0): T

        fun visitUnionMember1(unionMember1: UnionMember1): T

        fun visitUnionMember2(unionMember2: UnionMember2): T

        fun visitUnionMember3(unionMember3: UnionMember3): T

        fun visitUnionMember4(unionMember4: UnionMember4): T

        fun visitUnionMember5(unionMember5: UnionMember5): T

        /**
         * Maps an unknown variant of [TemplateButton] to a value of type [T].
         *
         * An instance of [TemplateButton] can contain an unknown variant if it was deserialized from data
         * that doesn't match any known variant. For example, if the SDK is on an older version than the
         * API, then the API may respond with new variants that the SDK is unaware of.
         *
         * @throws SentInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
          throw SentInvalidDataException("Unknown TemplateButton: $json")
        }
    }

    internal class Deserializer : BaseDeserializer<TemplateButton>(TemplateButton::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): TemplateButton {
          val json = JsonValue.fromJsonNode(node)

          val bestMatches = sequenceOf(
                  tryDeserialize(node, jacksonTypeRef<UnionMember0>())
                      ?.let {
                          TemplateButton(unionMember0 = it, _json = json)
                      },
                  tryDeserialize(node, jacksonTypeRef<UnionMember1>())
                      ?.let {
                          TemplateButton(unionMember1 = it, _json = json)
                      },
                  tryDeserialize(node, jacksonTypeRef<UnionMember2>())
                      ?.let {
                          TemplateButton(unionMember2 = it, _json = json)
                      },
                  tryDeserialize(node, jacksonTypeRef<UnionMember3>())
                      ?.let {
                          TemplateButton(unionMember3 = it, _json = json)
                      },
                  tryDeserialize(node, jacksonTypeRef<UnionMember4>())
                      ?.let {
                          TemplateButton(unionMember4 = it, _json = json)
                      },
                  tryDeserialize(node, jacksonTypeRef<UnionMember5>())
                      ?.let {
                          TemplateButton(unionMember5 = it, _json = json)
                      }
              )
              .filterNotNull()
              .allMaxBy { it.validity() }
              .toList()
          return when (bestMatches.size) {
              // This can happen if what we're deserializing is completely incompatible with all the possible variants (e.g. deserializing from boolean).
              0 -> TemplateButton(_json = json)
              1 -> bestMatches.single()
              // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
              else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
          }
        }
    }

    internal class Serializer : BaseSerializer<TemplateButton>(TemplateButton::class) {

        override fun serialize(value: TemplateButton, generator: JsonGenerator, provider: SerializerProvider) {
          when {
              value.unionMember0 != null -> generator.writeObject(value.unionMember0)
              value.unionMember1 != null -> generator.writeObject(value.unionMember1)
              value.unionMember2 != null -> generator.writeObject(value.unionMember2)
              value.unionMember3 != null -> generator.writeObject(value.unionMember3)
              value.unionMember4 != null -> generator.writeObject(value.unionMember4)
              value.unionMember5 != null -> generator.writeObject(value.unionMember5)
              value._json != null -> generator.writeObject(value._json)
              else -> throw IllegalStateException("Invalid TemplateButton")
          }
        }
    }

    class UnionMember0 @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val props: JsonValue,
        private val type: JsonField<Type>,
        private val id: JsonField<Int>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("props") @ExcludeMissing props: JsonValue = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
            @JsonProperty("id") @ExcludeMissing id: JsonField<Int> = JsonMissing.of()
        ) : this(
          props,
          type,
          id,
          mutableMapOf(),
        )

        /**
         * This arbitrary value can be deserialized into a custom type using the `convert` method:
         * ```java
         * MyClass myObject = unionMember0.props().convert(MyClass.class);
         * ```
         */
        @JsonProperty("props")
        @ExcludeMissing
        fun _props(): JsonValue = props

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun type(): Type = type.getRequired("type")

        /**
         * The button's identifier (1-based index), unique within the template.
         *
         * Omitting it is only safe for a template holding a single button. The field is a
         * non-nullable int, so every button that leaves it out defaults to 0, and two such buttons are
         * refused by the unique-id rule ("Button IDs must be unique"). Number them from 1 in the order
         * they should appear — order matters on RCS, where only the first four buttons render.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun id(): Optional<Int> = id.getOptional("id")

        /**
         * Returns the raw JSON value of [type].
         *
         * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("type")
        @ExcludeMissing
        fun _type(): JsonField<Type> = type

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id")
        @ExcludeMissing
        fun _id(): JsonField<Int> = id

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
          additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [UnionMember0].
             *
             * The following fields are required:
             *
             * ```java
             * .props()
             * .type()
             * ```
             */
            @JvmStatic
            fun builder() = Builder()
        }

        /** A builder for [UnionMember0]. */
        class Builder internal constructor() {

            private var props: JsonValue? = null
            private var type: JsonField<Type>? = null
            private var id: JsonField<Int> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(unionMember0: UnionMember0) =
                apply {
                    props = unionMember0.props
                    type = unionMember0.type
                    id = unionMember0.id
                    additionalProperties = unionMember0.additionalProperties.toMutableMap()
                }

            fun props(props: JsonValue) =
                apply {
                    this.props = props
                }

            fun type(type: Type) = type(JsonField.of(type))

            /**
             * Sets [Builder.type] to an arbitrary JSON value.
             *
             * You should usually call [Builder.type] with a well-typed [Type] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonField<Type>) =
                apply {
                    this.type = type
                }

            /**
             * The button's identifier (1-based index), unique within the template.
             *
             * Omitting it is only safe for a template holding a single button. The field is a
             * non-nullable int, so every button that leaves it out defaults to 0, and two such buttons are
             * refused by the unique-id rule ("Button IDs must be unique"). Number them from 1 in the order
             * they should appear — order matters on RCS, where only the first four buttons render.
             */
            fun id(id: Int) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [Int] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun id(id: JsonField<Int>) =
                apply {
                    this.id = id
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
             *
             * The following fields are required:
             *
             * ```java
             * .props()
             * .type()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): UnionMember0 =
                UnionMember0(
                  checkRequired(
                    "props", props
                  ),
                  checkRequired(
                    "type", type
                  ),
                  id,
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

                type().validate()
                id()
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
        internal fun validity(): Int = (type.asKnown().getOrNull()?.validity() ?: 0) + (if (id.asKnown().isPresent) 1 else 0)

        class Type @JsonCreator private constructor(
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

                @JvmField val QUICK_REPLY = of("QUICK_REPLY")

                @JvmStatic fun of(value: String) = Type(JsonField.of(value))
            }

            /** An enum containing [Type]'s known values. */
            enum class Known {
                QUICK_REPLY,
            }

            /**
             * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Type] can contain an unknown value in a couple of cases:
             *
             * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
             *   an older version than the API, then the API may respond with new members that the SDK is unaware
             *   of.
             *
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                QUICK_REPLY,
                /** An enum member indicating that [Type] was instantiated with an unknown value. */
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
                    QUICK_REPLY -> Value.QUICK_REPLY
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
                    QUICK_REPLY -> Known.QUICK_REPLY
                    else -> throw SentInvalidDataException("Unknown Type: $value")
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
            fun validate(): Type =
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

              return other is Type && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is UnionMember0 && props == other.props && type == other.type && id == other.id && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(props, type, id, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "UnionMember0{props=$props, type=$type, id=$id, additionalProperties=$additionalProperties}"
    }

    class UnionMember1 @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val props: JsonValue,
        private val type: JsonField<Type>,
        private val id: JsonField<Int>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("props") @ExcludeMissing props: JsonValue = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
            @JsonProperty("id") @ExcludeMissing id: JsonField<Int> = JsonMissing.of()
        ) : this(
          props,
          type,
          id,
          mutableMapOf(),
        )

        /**
         * This arbitrary value can be deserialized into a custom type using the `convert` method:
         * ```java
         * MyClass myObject = unionMember1.props().convert(MyClass.class);
         * ```
         */
        @JsonProperty("props")
        @ExcludeMissing
        fun _props(): JsonValue = props

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun type(): Type = type.getRequired("type")

        /**
         * The button's identifier (1-based index), unique within the template.
         *
         * Omitting it is only safe for a template holding a single button. The field is a
         * non-nullable int, so every button that leaves it out defaults to 0, and two such buttons are
         * refused by the unique-id rule ("Button IDs must be unique"). Number them from 1 in the order
         * they should appear — order matters on RCS, where only the first four buttons render.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun id(): Optional<Int> = id.getOptional("id")

        /**
         * Returns the raw JSON value of [type].
         *
         * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("type")
        @ExcludeMissing
        fun _type(): JsonField<Type> = type

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id")
        @ExcludeMissing
        fun _id(): JsonField<Int> = id

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
          additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [UnionMember1].
             *
             * The following fields are required:
             *
             * ```java
             * .props()
             * .type()
             * ```
             */
            @JvmStatic
            fun builder() = Builder()
        }

        /** A builder for [UnionMember1]. */
        class Builder internal constructor() {

            private var props: JsonValue? = null
            private var type: JsonField<Type>? = null
            private var id: JsonField<Int> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(unionMember1: UnionMember1) =
                apply {
                    props = unionMember1.props
                    type = unionMember1.type
                    id = unionMember1.id
                    additionalProperties = unionMember1.additionalProperties.toMutableMap()
                }

            fun props(props: JsonValue) =
                apply {
                    this.props = props
                }

            fun type(type: Type) = type(JsonField.of(type))

            /**
             * Sets [Builder.type] to an arbitrary JSON value.
             *
             * You should usually call [Builder.type] with a well-typed [Type] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonField<Type>) =
                apply {
                    this.type = type
                }

            /**
             * The button's identifier (1-based index), unique within the template.
             *
             * Omitting it is only safe for a template holding a single button. The field is a
             * non-nullable int, so every button that leaves it out defaults to 0, and two such buttons are
             * refused by the unique-id rule ("Button IDs must be unique"). Number them from 1 in the order
             * they should appear — order matters on RCS, where only the first four buttons render.
             */
            fun id(id: Int) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [Int] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun id(id: JsonField<Int>) =
                apply {
                    this.id = id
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
             *
             * The following fields are required:
             *
             * ```java
             * .props()
             * .type()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): UnionMember1 =
                UnionMember1(
                  checkRequired(
                    "props", props
                  ),
                  checkRequired(
                    "type", type
                  ),
                  id,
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

                type().validate()
                id()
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
        internal fun validity(): Int = (type.asKnown().getOrNull()?.validity() ?: 0) + (if (id.asKnown().isPresent) 1 else 0)

        class Type @JsonCreator private constructor(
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

                @JvmField val PHONE_NUMBER = of("PHONE_NUMBER")

                @JvmStatic fun of(value: String) = Type(JsonField.of(value))
            }

            /** An enum containing [Type]'s known values. */
            enum class Known {
                PHONE_NUMBER,
            }

            /**
             * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Type] can contain an unknown value in a couple of cases:
             *
             * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
             *   an older version than the API, then the API may respond with new members that the SDK is unaware
             *   of.
             *
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                PHONE_NUMBER,
                /** An enum member indicating that [Type] was instantiated with an unknown value. */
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
                    PHONE_NUMBER -> Value.PHONE_NUMBER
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
                    PHONE_NUMBER -> Known.PHONE_NUMBER
                    else -> throw SentInvalidDataException("Unknown Type: $value")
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
            fun validate(): Type =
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

              return other is Type && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is UnionMember1 && props == other.props && type == other.type && id == other.id && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(props, type, id, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "UnionMember1{props=$props, type=$type, id=$id, additionalProperties=$additionalProperties}"
    }

    class UnionMember2 @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val props: JsonValue,
        private val type: JsonField<Type>,
        private val id: JsonField<Int>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("props") @ExcludeMissing props: JsonValue = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
            @JsonProperty("id") @ExcludeMissing id: JsonField<Int> = JsonMissing.of()
        ) : this(
          props,
          type,
          id,
          mutableMapOf(),
        )

        /**
         * This arbitrary value can be deserialized into a custom type using the `convert` method:
         * ```java
         * MyClass myObject = unionMember2.props().convert(MyClass.class);
         * ```
         */
        @JsonProperty("props")
        @ExcludeMissing
        fun _props(): JsonValue = props

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun type(): Type = type.getRequired("type")

        /**
         * The button's identifier (1-based index), unique within the template.
         *
         * Omitting it is only safe for a template holding a single button. The field is a
         * non-nullable int, so every button that leaves it out defaults to 0, and two such buttons are
         * refused by the unique-id rule ("Button IDs must be unique"). Number them from 1 in the order
         * they should appear — order matters on RCS, where only the first four buttons render.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun id(): Optional<Int> = id.getOptional("id")

        /**
         * Returns the raw JSON value of [type].
         *
         * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("type")
        @ExcludeMissing
        fun _type(): JsonField<Type> = type

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id")
        @ExcludeMissing
        fun _id(): JsonField<Int> = id

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
          additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [UnionMember2].
             *
             * The following fields are required:
             *
             * ```java
             * .props()
             * .type()
             * ```
             */
            @JvmStatic
            fun builder() = Builder()
        }

        /** A builder for [UnionMember2]. */
        class Builder internal constructor() {

            private var props: JsonValue? = null
            private var type: JsonField<Type>? = null
            private var id: JsonField<Int> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(unionMember2: UnionMember2) =
                apply {
                    props = unionMember2.props
                    type = unionMember2.type
                    id = unionMember2.id
                    additionalProperties = unionMember2.additionalProperties.toMutableMap()
                }

            fun props(props: JsonValue) =
                apply {
                    this.props = props
                }

            fun type(type: Type) = type(JsonField.of(type))

            /**
             * Sets [Builder.type] to an arbitrary JSON value.
             *
             * You should usually call [Builder.type] with a well-typed [Type] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonField<Type>) =
                apply {
                    this.type = type
                }

            /**
             * The button's identifier (1-based index), unique within the template.
             *
             * Omitting it is only safe for a template holding a single button. The field is a
             * non-nullable int, so every button that leaves it out defaults to 0, and two such buttons are
             * refused by the unique-id rule ("Button IDs must be unique"). Number them from 1 in the order
             * they should appear — order matters on RCS, where only the first four buttons render.
             */
            fun id(id: Int) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [Int] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun id(id: JsonField<Int>) =
                apply {
                    this.id = id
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
             * Returns an immutable instance of [UnionMember2].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             *
             * ```java
             * .props()
             * .type()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): UnionMember2 =
                UnionMember2(
                  checkRequired(
                    "props", props
                  ),
                  checkRequired(
                    "type", type
                  ),
                  id,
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
        fun validate(): UnionMember2 =
            apply {
                if (validated) {
                  return@apply
                }

                type().validate()
                id()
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
        internal fun validity(): Int = (type.asKnown().getOrNull()?.validity() ?: 0) + (if (id.asKnown().isPresent) 1 else 0)

        class Type @JsonCreator private constructor(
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

                @JvmField val COPY_CODE = of("COPY_CODE")

                @JvmStatic fun of(value: String) = Type(JsonField.of(value))
            }

            /** An enum containing [Type]'s known values. */
            enum class Known {
                COPY_CODE,
            }

            /**
             * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Type] can contain an unknown value in a couple of cases:
             *
             * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
             *   an older version than the API, then the API may respond with new members that the SDK is unaware
             *   of.
             *
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                COPY_CODE,
                /** An enum member indicating that [Type] was instantiated with an unknown value. */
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
                    COPY_CODE -> Value.COPY_CODE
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
                    COPY_CODE -> Known.COPY_CODE
                    else -> throw SentInvalidDataException("Unknown Type: $value")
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
            fun validate(): Type =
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

              return other is Type && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is UnionMember2 && props == other.props && type == other.type && id == other.id && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(props, type, id, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "UnionMember2{props=$props, type=$type, id=$id, additionalProperties=$additionalProperties}"
    }

    class UnionMember3 @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val props: JsonValue,
        private val type: JsonField<Type>,
        private val id: JsonField<Int>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("props") @ExcludeMissing props: JsonValue = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
            @JsonProperty("id") @ExcludeMissing id: JsonField<Int> = JsonMissing.of()
        ) : this(
          props,
          type,
          id,
          mutableMapOf(),
        )

        /**
         * This arbitrary value can be deserialized into a custom type using the `convert` method:
         * ```java
         * MyClass myObject = unionMember3.props().convert(MyClass.class);
         * ```
         */
        @JsonProperty("props")
        @ExcludeMissing
        fun _props(): JsonValue = props

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun type(): Type = type.getRequired("type")

        /**
         * The button's identifier (1-based index), unique within the template.
         *
         * Omitting it is only safe for a template holding a single button. The field is a
         * non-nullable int, so every button that leaves it out defaults to 0, and two such buttons are
         * refused by the unique-id rule ("Button IDs must be unique"). Number them from 1 in the order
         * they should appear — order matters on RCS, where only the first four buttons render.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun id(): Optional<Int> = id.getOptional("id")

        /**
         * Returns the raw JSON value of [type].
         *
         * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("type")
        @ExcludeMissing
        fun _type(): JsonField<Type> = type

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id")
        @ExcludeMissing
        fun _id(): JsonField<Int> = id

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
          additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [UnionMember3].
             *
             * The following fields are required:
             *
             * ```java
             * .props()
             * .type()
             * ```
             */
            @JvmStatic
            fun builder() = Builder()
        }

        /** A builder for [UnionMember3]. */
        class Builder internal constructor() {

            private var props: JsonValue? = null
            private var type: JsonField<Type>? = null
            private var id: JsonField<Int> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(unionMember3: UnionMember3) =
                apply {
                    props = unionMember3.props
                    type = unionMember3.type
                    id = unionMember3.id
                    additionalProperties = unionMember3.additionalProperties.toMutableMap()
                }

            fun props(props: JsonValue) =
                apply {
                    this.props = props
                }

            fun type(type: Type) = type(JsonField.of(type))

            /**
             * Sets [Builder.type] to an arbitrary JSON value.
             *
             * You should usually call [Builder.type] with a well-typed [Type] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonField<Type>) =
                apply {
                    this.type = type
                }

            /**
             * The button's identifier (1-based index), unique within the template.
             *
             * Omitting it is only safe for a template holding a single button. The field is a
             * non-nullable int, so every button that leaves it out defaults to 0, and two such buttons are
             * refused by the unique-id rule ("Button IDs must be unique"). Number them from 1 in the order
             * they should appear — order matters on RCS, where only the first four buttons render.
             */
            fun id(id: Int) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [Int] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun id(id: JsonField<Int>) =
                apply {
                    this.id = id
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
             * Returns an immutable instance of [UnionMember3].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             *
             * ```java
             * .props()
             * .type()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): UnionMember3 =
                UnionMember3(
                  checkRequired(
                    "props", props
                  ),
                  checkRequired(
                    "type", type
                  ),
                  id,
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
        fun validate(): UnionMember3 =
            apply {
                if (validated) {
                  return@apply
                }

                type().validate()
                id()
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
        internal fun validity(): Int = (type.asKnown().getOrNull()?.validity() ?: 0) + (if (id.asKnown().isPresent) 1 else 0)

        class Type @JsonCreator private constructor(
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

                @JvmField val VOICE_CALL = of("VOICE_CALL")

                @JvmStatic fun of(value: String) = Type(JsonField.of(value))
            }

            /** An enum containing [Type]'s known values. */
            enum class Known {
                VOICE_CALL,
            }

            /**
             * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Type] can contain an unknown value in a couple of cases:
             *
             * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
             *   an older version than the API, then the API may respond with new members that the SDK is unaware
             *   of.
             *
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                VOICE_CALL,
                /** An enum member indicating that [Type] was instantiated with an unknown value. */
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
                    VOICE_CALL -> Value.VOICE_CALL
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
                    VOICE_CALL -> Known.VOICE_CALL
                    else -> throw SentInvalidDataException("Unknown Type: $value")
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
            fun validate(): Type =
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

              return other is Type && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is UnionMember3 && props == other.props && type == other.type && id == other.id && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(props, type, id, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "UnionMember3{props=$props, type=$type, id=$id, additionalProperties=$additionalProperties}"
    }

    class UnionMember4 @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val props: JsonValue,
        private val type: JsonField<Type>,
        private val id: JsonField<Int>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("props") @ExcludeMissing props: JsonValue = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
            @JsonProperty("id") @ExcludeMissing id: JsonField<Int> = JsonMissing.of()
        ) : this(
          props,
          type,
          id,
          mutableMapOf(),
        )

        /**
         * This arbitrary value can be deserialized into a custom type using the `convert` method:
         * ```java
         * MyClass myObject = unionMember4.props().convert(MyClass.class);
         * ```
         */
        @JsonProperty("props")
        @ExcludeMissing
        fun _props(): JsonValue = props

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun type(): Type = type.getRequired("type")

        /**
         * The button's identifier (1-based index), unique within the template.
         *
         * Omitting it is only safe for a template holding a single button. The field is a
         * non-nullable int, so every button that leaves it out defaults to 0, and two such buttons are
         * refused by the unique-id rule ("Button IDs must be unique"). Number them from 1 in the order
         * they should appear — order matters on RCS, where only the first four buttons render.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun id(): Optional<Int> = id.getOptional("id")

        /**
         * Returns the raw JSON value of [type].
         *
         * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("type")
        @ExcludeMissing
        fun _type(): JsonField<Type> = type

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id")
        @ExcludeMissing
        fun _id(): JsonField<Int> = id

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
          additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [UnionMember4].
             *
             * The following fields are required:
             *
             * ```java
             * .props()
             * .type()
             * ```
             */
            @JvmStatic
            fun builder() = Builder()
        }

        /** A builder for [UnionMember4]. */
        class Builder internal constructor() {

            private var props: JsonValue? = null
            private var type: JsonField<Type>? = null
            private var id: JsonField<Int> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(unionMember4: UnionMember4) =
                apply {
                    props = unionMember4.props
                    type = unionMember4.type
                    id = unionMember4.id
                    additionalProperties = unionMember4.additionalProperties.toMutableMap()
                }

            fun props(props: JsonValue) =
                apply {
                    this.props = props
                }

            fun type(type: Type) = type(JsonField.of(type))

            /**
             * Sets [Builder.type] to an arbitrary JSON value.
             *
             * You should usually call [Builder.type] with a well-typed [Type] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonField<Type>) =
                apply {
                    this.type = type
                }

            /**
             * The button's identifier (1-based index), unique within the template.
             *
             * Omitting it is only safe for a template holding a single button. The field is a
             * non-nullable int, so every button that leaves it out defaults to 0, and two such buttons are
             * refused by the unique-id rule ("Button IDs must be unique"). Number them from 1 in the order
             * they should appear — order matters on RCS, where only the first four buttons render.
             */
            fun id(id: Int) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [Int] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun id(id: JsonField<Int>) =
                apply {
                    this.id = id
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
             * Returns an immutable instance of [UnionMember4].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             *
             * ```java
             * .props()
             * .type()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): UnionMember4 =
                UnionMember4(
                  checkRequired(
                    "props", props
                  ),
                  checkRequired(
                    "type", type
                  ),
                  id,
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
        fun validate(): UnionMember4 =
            apply {
                if (validated) {
                  return@apply
                }

                type().validate()
                id()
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
        internal fun validity(): Int = (type.asKnown().getOrNull()?.validity() ?: 0) + (if (id.asKnown().isPresent) 1 else 0)

        class Type @JsonCreator private constructor(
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

                @JvmField val OTP = of("OTP")

                @JvmStatic fun of(value: String) = Type(JsonField.of(value))
            }

            /** An enum containing [Type]'s known values. */
            enum class Known {
                OTP,
            }

            /**
             * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Type] can contain an unknown value in a couple of cases:
             *
             * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
             *   an older version than the API, then the API may respond with new members that the SDK is unaware
             *   of.
             *
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                OTP,
                /** An enum member indicating that [Type] was instantiated with an unknown value. */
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
                    OTP -> Value.OTP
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
                    OTP -> Known.OTP
                    else -> throw SentInvalidDataException("Unknown Type: $value")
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
            fun validate(): Type =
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

              return other is Type && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is UnionMember4 && props == other.props && type == other.type && id == other.id && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(props, type, id, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "UnionMember4{props=$props, type=$type, id=$id, additionalProperties=$additionalProperties}"
    }

    class UnionMember5 @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val props: JsonField<Props>,
        private val type: JsonField<Type>,
        private val id: JsonField<Int>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("props") @ExcludeMissing props: JsonField<Props> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
            @JsonProperty("id") @ExcludeMissing id: JsonField<Int> = JsonMissing.of()
        ) : this(
          props,
          type,
          id,
          mutableMapOf(),
        )

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun props(): Props = props.getRequired("props")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun type(): Type = type.getRequired("type")

        /**
         * The button's identifier (1-based index), unique within the template.
         *
         * Omitting it is only safe for a template holding a single button. The field is a
         * non-nullable int, so every button that leaves it out defaults to 0, and two such buttons are
         * refused by the unique-id rule ("Button IDs must be unique"). Number them from 1 in the order
         * they should appear — order matters on RCS, where only the first four buttons render.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun id(): Optional<Int> = id.getOptional("id")

        /**
         * Returns the raw JSON value of [props].
         *
         * Unlike [props], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("props")
        @ExcludeMissing
        fun _props(): JsonField<Props> = props

        /**
         * Returns the raw JSON value of [type].
         *
         * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("type")
        @ExcludeMissing
        fun _type(): JsonField<Type> = type

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id")
        @ExcludeMissing
        fun _id(): JsonField<Int> = id

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
          additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [UnionMember5].
             *
             * The following fields are required:
             *
             * ```java
             * .props()
             * .type()
             * ```
             */
            @JvmStatic
            fun builder() = Builder()
        }

        /** A builder for [UnionMember5]. */
        class Builder internal constructor() {

            private var props: JsonField<Props>? = null
            private var type: JsonField<Type>? = null
            private var id: JsonField<Int> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(unionMember5: UnionMember5) =
                apply {
                    props = unionMember5.props
                    type = unionMember5.type
                    id = unionMember5.id
                    additionalProperties = unionMember5.additionalProperties.toMutableMap()
                }

            fun props(props: Props) = props(JsonField.of(props))

            /**
             * Sets [Builder.props] to an arbitrary JSON value.
             *
             * You should usually call [Builder.props] with a well-typed [Props] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun props(props: JsonField<Props>) =
                apply {
                    this.props = props
                }

            /** Alias for calling [props] with `Props.ofUrlType(urlType)`. */
            fun props(urlType: Props.UrlType) = props(Props.ofUrlType(urlType))

            /** Alias for calling [props] with `Props.ofUnionMember1(unionMember1)`. */
            fun props(unionMember1: Props.UnionMember1) = props(Props.ofUnionMember1(unionMember1))

            fun type(type: Type) = type(JsonField.of(type))

            /**
             * Sets [Builder.type] to an arbitrary JSON value.
             *
             * You should usually call [Builder.type] with a well-typed [Type] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonField<Type>) =
                apply {
                    this.type = type
                }

            /**
             * The button's identifier (1-based index), unique within the template.
             *
             * Omitting it is only safe for a template holding a single button. The field is a
             * non-nullable int, so every button that leaves it out defaults to 0, and two such buttons are
             * refused by the unique-id rule ("Button IDs must be unique"). Number them from 1 in the order
             * they should appear — order matters on RCS, where only the first four buttons render.
             */
            fun id(id: Int) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [Int] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun id(id: JsonField<Int>) =
                apply {
                    this.id = id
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
             * Returns an immutable instance of [UnionMember5].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             *
             * ```java
             * .props()
             * .type()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): UnionMember5 =
                UnionMember5(
                  checkRequired(
                    "props", props
                  ),
                  checkRequired(
                    "type", type
                  ),
                  id,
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
        fun validate(): UnionMember5 =
            apply {
                if (validated) {
                  return@apply
                }

                props().validate()
                type().validate()
                id()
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
        internal fun validity(): Int = (props.asKnown().getOrNull()?.validity() ?: 0) + (type.asKnown().getOrNull()?.validity() ?: 0) + (if (id.asKnown().isPresent) 1 else 0)

        @JsonDeserialize(using = Props.Deserializer::class)
        @JsonSerialize(using = Props.Serializer::class)
        class Props private constructor(
            private val urlType: UrlType? = null,
            private val unionMember1: UnionMember1? = null,
            private val _json: JsonValue? = null,

        ) {

            fun urlType(): Optional<UrlType> = Optional.ofNullable(urlType)

            fun unionMember1(): Optional<UnionMember1> = Optional.ofNullable(unionMember1)

            fun isUrlType(): Boolean = urlType != null

            fun isUnionMember1(): Boolean = unionMember1 != null

            fun asUrlType(): UrlType = urlType.getOrThrow("urlType")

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
             * Optional<String> result = props.accept(new Props.Visitor<Optional<String>>() {
             *     @Override
             *     public Optional<String> visitUrlType(UrlType urlType) {
             *         return Optional.of(urlType.toString());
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
                    urlType != null -> visitor.visitUrlType(urlType)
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
            fun validate(): Props =
                apply {
                    if (validated) {
                      return@apply
                    }

                    accept(object : Visitor<Unit> {
                        override fun visitUrlType(urlType: UrlType) {
                          urlType.validate()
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
                    override fun visitUrlType(urlType: UrlType) = urlType.validity()

                    override fun visitUnionMember1(unionMember1: UnionMember1) = unionMember1.validity()

                    override fun unknown(json: JsonValue?) = 0
                })

            override fun equals(other: Any?): Boolean {
              if (this === other) {
                  return true
              }

              return other is Props && urlType == other.urlType && unionMember1 == other.unionMember1
            }

            override fun hashCode(): Int = Objects.hash(urlType, unionMember1)

            override fun toString(): String =
                when {
                    urlType != null -> "Props{urlType=$urlType}"
                    unionMember1 != null -> "Props{unionMember1=$unionMember1}"
                    _json != null -> "Props{_unknown=$_json}"
                    else -> throw IllegalStateException("Invalid Props")
                }

            companion object {

                @JvmStatic
                fun ofUrlType(urlType: UrlType) = Props(urlType = urlType)

                @JvmStatic
                fun ofUnionMember1(unionMember1: UnionMember1) = Props(unionMember1 = unionMember1)
            }

            /** An interface that defines how to map each variant of [Props] to a value of type [T]. */
            interface Visitor<out T> {

                fun visitUrlType(urlType: UrlType): T

                fun visitUnionMember1(unionMember1: UnionMember1): T

                /**
                 * Maps an unknown variant of [Props] to a value of type [T].
                 *
                 * An instance of [Props] can contain an unknown variant if it was deserialized from data
                 * that doesn't match any known variant. For example, if the SDK is on an older version than the
                 * API, then the API may respond with new variants that the SDK is unaware of.
                 *
                 * @throws SentInvalidDataException in the default implementation.
                 */
                fun unknown(json: JsonValue?): T {
                  throw SentInvalidDataException("Unknown Props: $json")
                }
            }

            internal class Deserializer : BaseDeserializer<Props>(Props::class) {

                override fun ObjectCodec.deserialize(node: JsonNode): Props {
                  val json = JsonValue.fromJsonNode(node)

                  val bestMatches = sequenceOf(
                          tryDeserialize(node, jacksonTypeRef<UrlType>())
                              ?.let {
                                  Props(urlType = it, _json = json)
                              },
                          tryDeserialize(node, jacksonTypeRef<UnionMember1>())
                              ?.let {
                                  Props(unionMember1 = it, _json = json)
                              }
                      )
                      .filterNotNull()
                      .allMaxBy { it.validity() }
                      .toList()
                  return when (bestMatches.size) {
                      // This can happen if what we're deserializing is completely incompatible with all the possible variants (e.g. deserializing from boolean).
                      0 -> Props(_json = json)
                      1 -> bestMatches.single()
                      // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                      else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                  }
                }
            }

            internal class Serializer : BaseSerializer<Props>(Props::class) {

                override fun serialize(value: Props, generator: JsonGenerator, provider: SerializerProvider) {
                  when {
                      value.urlType != null -> generator.writeObject(value.urlType)
                      value.unionMember1 != null -> generator.writeObject(value.unionMember1)
                      value._json != null -> generator.writeObject(value._json)
                      else -> throw IllegalStateException("Invalid Props")
                  }
                }
            }

            class UrlType @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
                private val urlType: JsonField<InnerUrlType>,
                private val additionalProperties: MutableMap<String, JsonValue>,

            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("urlType") @ExcludeMissing urlType: JsonField<InnerUrlType> = JsonMissing.of()
                ) : this(
                  urlType, mutableMapOf()
                )

                /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
                fun urlType(): InnerUrlType = urlType.getRequired("urlType")

                /**
                 * Returns the raw JSON value of [urlType].
                 *
                 * Unlike [urlType], this method doesn't throw if the JSON field has an unexpected type.
                 */
                @JsonProperty("urlType")
                @ExcludeMissing
                fun _urlType(): JsonField<InnerUrlType> = urlType

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                  additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [UrlType].
                     *
                     * The following fields are required:
                     *
                     * ```java
                     * .urlType()
                     * ```
                     */
                    @JvmStatic
                    fun builder() = Builder()
                }

                /** A builder for [UrlType]. */
                class Builder internal constructor() {

                    private var urlType: JsonField<InnerUrlType>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(urlType: UrlType) =
                        apply {
                            this.urlType = urlType.urlType
                            additionalProperties = urlType.additionalProperties.toMutableMap()
                        }

                    fun urlType(urlType: InnerUrlType) = urlType(JsonField.of(urlType))

                    /**
                     * Sets [Builder.urlType] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.urlType] with a well-typed [InnerUrlType] value instead. This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun urlType(urlType: JsonField<InnerUrlType>) =
                        apply {
                            this.urlType = urlType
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
                     * Returns an immutable instance of [UrlType].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     *
                     * ```java
                     * .urlType()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): UrlType =
                        UrlType(
                          checkRequired(
                            "urlType", urlType
                          ), additionalProperties.toMutableMap()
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
                fun validate(): UrlType =
                    apply {
                        if (validated) {
                          return@apply
                        }

                        urlType().validate()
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
                internal fun validity(): Int = (urlType.asKnown().getOrNull()?.validity() ?: 0)

                class InnerUrlType @JsonCreator private constructor(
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

                        @JvmField val STATIC = of("static")

                        @JvmStatic fun of(value: String) = InnerUrlType(JsonField.of(value))
                    }

                    /** An enum containing [InnerUrlType]'s known values. */
                    enum class Known {
                        STATIC,
                    }

                    /**
                     * An enum containing [InnerUrlType]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [InnerUrlType] can contain an unknown value in a couple of cases:
                     *
                     * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
                     *   an older version than the API, then the API may respond with new members that the SDK is unaware
                     *   of.
                     *
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        STATIC,
                        /** An enum member indicating that [InnerUrlType] was instantiated with an unknown value. */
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
                            STATIC -> Value.STATIC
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
                            STATIC -> Known.STATIC
                            else -> throw SentInvalidDataException("Unknown InnerUrlType: $value")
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
                    fun validate(): InnerUrlType =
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

                      return other is InnerUrlType && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                  if (this === other) {
                      return true
                  }

                  return other is UrlType && urlType == other.urlType && additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(urlType, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() = "UrlType{urlType=$urlType, additionalProperties=$additionalProperties}"
            }

            class UnionMember1 @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
                private val variables: JsonField<List<JsonValue>>,
                private val url: JsonField<String>,
                private val urlType: JsonField<UrlType>,
                private val additionalProperties: MutableMap<String, JsonValue>,

            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("variables") @ExcludeMissing variables: JsonField<List<JsonValue>> = JsonMissing.of(),
                    @JsonProperty("url") @ExcludeMissing url: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("urlType") @ExcludeMissing urlType: JsonField<UrlType> = JsonMissing.of()
                ) : this(
                  variables,
                  url,
                  urlType,
                  mutableMapOf(),
                )

                /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
                fun variables(): List<JsonValue> = variables.getRequired("variables")

                /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
                fun url(): Optional<String> = url.getOptional("url")

                /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
                fun urlType(): Optional<UrlType> = urlType.getOptional("urlType")

                /**
                 * Returns the raw JSON value of [variables].
                 *
                 * Unlike [variables], this method doesn't throw if the JSON field has an unexpected type.
                 */
                @JsonProperty("variables")
                @ExcludeMissing
                fun _variables(): JsonField<List<JsonValue>> = variables

                /**
                 * Returns the raw JSON value of [url].
                 *
                 * Unlike [url], this method doesn't throw if the JSON field has an unexpected type.
                 */
                @JsonProperty("url")
                @ExcludeMissing
                fun _url(): JsonField<String> = url

                /**
                 * Returns the raw JSON value of [urlType].
                 *
                 * Unlike [urlType], this method doesn't throw if the JSON field has an unexpected type.
                 */
                @JsonProperty("urlType")
                @ExcludeMissing
                fun _urlType(): JsonField<UrlType> = urlType

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                  additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [UnionMember1].
                     *
                     * The following fields are required:
                     *
                     * ```java
                     * .variables()
                     * ```
                     */
                    @JvmStatic
                    fun builder() = Builder()
                }

                /** A builder for [UnionMember1]. */
                class Builder internal constructor() {

                    private var variables: JsonField<MutableList<JsonValue>>? = null
                    private var url: JsonField<String> = JsonMissing.of()
                    private var urlType: JsonField<UrlType> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(unionMember1: UnionMember1) =
                        apply {
                            variables = unionMember1.variables.map { it.toMutableList() }
                            url = unionMember1.url
                            urlType = unionMember1.urlType
                            additionalProperties = unionMember1.additionalProperties.toMutableMap()
                        }

                    fun variables(variables: List<JsonValue>) = variables(JsonField.of(variables))

                    /**
                     * Sets [Builder.variables] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.variables] with a well-typed `List<JsonValue>` value instead. This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun variables(variables: JsonField<List<JsonValue>>) =
                        apply {
                            this.variables = variables.map { it.toMutableList() }
                        }

                    /**
                     * Adds a single [JsonValue] to [variables].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addVariable(variable: JsonValue) =
                        apply {
                            variables = (variables ?: JsonField.of(mutableListOf())).also {
                                checkKnown("variables", it).add(variable)
                            }
                        }

                    fun url(url: String) = url(JsonField.of(url))

                    /**
                     * Sets [Builder.url] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.url] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun url(url: JsonField<String>) =
                        apply {
                            this.url = url
                        }

                    fun urlType(urlType: UrlType) = urlType(JsonField.of(urlType))

                    /**
                     * Sets [Builder.urlType] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.urlType] with a well-typed [UrlType] value instead. This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun urlType(urlType: JsonField<UrlType>) =
                        apply {
                            this.urlType = urlType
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
                     *
                     * The following fields are required:
                     *
                     * ```java
                     * .variables()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): UnionMember1 =
                        UnionMember1(
                          checkRequired(
                            "variables", variables
                          ).map { it.toImmutable() },
                          url,
                          urlType,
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

                        variables()
                        url()
                        urlType().ifPresent { it.validate() }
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
                internal fun validity(): Int = (variables.asKnown().getOrNull()?.size ?: 0) + (if (url.asKnown().isPresent) 1 else 0) + (urlType.asKnown().getOrNull()?.validity() ?: 0)

                class UrlType @JsonCreator private constructor(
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

                        @JvmField val DYNAMIC = of("dynamic")

                        @JvmStatic fun of(value: String) = UrlType(JsonField.of(value))
                    }

                    /** An enum containing [UrlType]'s known values. */
                    enum class Known {
                        DYNAMIC,
                    }

                    /**
                     * An enum containing [UrlType]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [UrlType] can contain an unknown value in a couple of cases:
                     *
                     * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
                     *   an older version than the API, then the API may respond with new members that the SDK is unaware
                     *   of.
                     *
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        DYNAMIC,
                        /** An enum member indicating that [UrlType] was instantiated with an unknown value. */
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
                            DYNAMIC -> Value.DYNAMIC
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
                            DYNAMIC -> Known.DYNAMIC
                            else -> throw SentInvalidDataException("Unknown UrlType: $value")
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
                    fun validate(): UrlType =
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

                      return other is UrlType && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                  if (this === other) {
                      return true
                  }

                  return other is UnionMember1 && variables == other.variables && url == other.url && urlType == other.urlType && additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(variables, url, urlType, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() = "UnionMember1{variables=$variables, url=$url, urlType=$urlType, additionalProperties=$additionalProperties}"
            }
        }

        class Type @JsonCreator private constructor(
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

                @JvmField val URL = of("URL")

                @JvmStatic fun of(value: String) = Type(JsonField.of(value))
            }

            /** An enum containing [Type]'s known values. */
            enum class Known {
                URL,
            }

            /**
             * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Type] can contain an unknown value in a couple of cases:
             *
             * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
             *   an older version than the API, then the API may respond with new members that the SDK is unaware
             *   of.
             *
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                URL,
                /** An enum member indicating that [Type] was instantiated with an unknown value. */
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
                    URL -> Value.URL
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
                    URL -> Known.URL
                    else -> throw SentInvalidDataException("Unknown Type: $value")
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
            fun validate(): Type =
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

              return other is Type && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is UnionMember5 && props == other.props && type == other.type && id == other.id && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(props, type, id, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "UnionMember5{props=$props, type=$type, id=$id, additionalProperties=$additionalProperties}"
    }
}
