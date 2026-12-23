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
import dm.sent.core.checkRequired
import dm.sent.core.getOrThrow
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.templates.TemplateVariable
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

@JsonDeserialize(using = TemplateVariable.Deserializer::class)
@JsonSerialize(using = TemplateVariable.Serializer::class)
class TemplateVariable private constructor(
    private val unionMember0: UnionMember0? = null,
    private val unionMember1: UnionMember1? = null,
    private val unionMember2: UnionMember2? = null,
    private val _json: JsonValue? = null,

) {

    fun unionMember0(): Optional<UnionMember0> = Optional.ofNullable(unionMember0)

    fun unionMember1(): Optional<UnionMember1> = Optional.ofNullable(unionMember1)

    fun unionMember2(): Optional<UnionMember2> = Optional.ofNullable(unionMember2)

    fun isUnionMember0(): Boolean = unionMember0 != null

    fun isUnionMember1(): Boolean = unionMember1 != null

    fun isUnionMember2(): Boolean = unionMember2 != null

    fun asUnionMember0(): UnionMember0 = unionMember0.getOrThrow("unionMember0")

    fun asUnionMember1(): UnionMember1 = unionMember1.getOrThrow("unionMember1")

    fun asUnionMember2(): UnionMember2 = unionMember2.getOrThrow("unionMember2")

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
     * Optional<String> result = templateVariable.accept(new TemplateVariable.Visitor<Optional<String>>() {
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
    fun validate(): TemplateVariable =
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

            override fun unknown(json: JsonValue?) = 0
        })

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is TemplateVariable && unionMember0 == other.unionMember0 && unionMember1 == other.unionMember1 && unionMember2 == other.unionMember2
    }

    override fun hashCode(): Int = Objects.hash(unionMember0, unionMember1, unionMember2)

    override fun toString(): String =
        when {
            unionMember0 != null -> "TemplateVariable{unionMember0=$unionMember0}"
            unionMember1 != null -> "TemplateVariable{unionMember1=$unionMember1}"
            unionMember2 != null -> "TemplateVariable{unionMember2=$unionMember2}"
            _json != null -> "TemplateVariable{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid TemplateVariable")
        }

    companion object {

        @JvmStatic
        fun ofUnionMember0(unionMember0: UnionMember0) = TemplateVariable(unionMember0 = unionMember0)

        @JvmStatic
        fun ofUnionMember1(unionMember1: UnionMember1) = TemplateVariable(unionMember1 = unionMember1)

        @JvmStatic
        fun ofUnionMember2(unionMember2: UnionMember2) = TemplateVariable(unionMember2 = unionMember2)
    }

    /** An interface that defines how to map each variant of [TemplateVariable] to a value of type [T]. */
    interface Visitor<out T> {

        fun visitUnionMember0(unionMember0: UnionMember0): T

        fun visitUnionMember1(unionMember1: UnionMember1): T

        fun visitUnionMember2(unionMember2: UnionMember2): T

        /**
         * Maps an unknown variant of [TemplateVariable] to a value of type [T].
         *
         * An instance of [TemplateVariable] can contain an unknown variant if it was deserialized from data
         * that doesn't match any known variant. For example, if the SDK is on an older version than the
         * API, then the API may respond with new variants that the SDK is unaware of.
         *
         * @throws SentInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
          throw SentInvalidDataException("Unknown TemplateVariable: $json")
        }
    }

    internal class Deserializer : BaseDeserializer<TemplateVariable>(TemplateVariable::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): TemplateVariable {
          val json = JsonValue.fromJsonNode(node)

          val bestMatches = sequenceOf(
                  tryDeserialize(node, jacksonTypeRef<UnionMember0>())
                      ?.let {
                          TemplateVariable(unionMember0 = it, _json = json)
                      },
                  tryDeserialize(node, jacksonTypeRef<UnionMember1>())
                      ?.let {
                          TemplateVariable(unionMember1 = it, _json = json)
                      },
                  tryDeserialize(node, jacksonTypeRef<UnionMember2>())
                      ?.let {
                          TemplateVariable(unionMember2 = it, _json = json)
                      }
              )
              .filterNotNull()
              .allMaxBy { it.validity() }
              .toList()
          return when (bestMatches.size) {
              // This can happen if what we're deserializing is completely incompatible with all the possible variants (e.g. deserializing from boolean).
              0 -> TemplateVariable(_json = json)
              1 -> bestMatches.single()
              // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
              else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
          }
        }
    }

    internal class Serializer : BaseSerializer<TemplateVariable>(TemplateVariable::class) {

        override fun serialize(value: TemplateVariable, generator: JsonGenerator, provider: SerializerProvider) {
          when {
              value.unionMember0 != null -> generator.writeObject(value.unionMember0)
              value.unionMember1 != null -> generator.writeObject(value.unionMember1)
              value.unionMember2 != null -> generator.writeObject(value.unionMember2)
              value._json != null -> generator.writeObject(value._json)
              else -> throw IllegalStateException("Invalid TemplateVariable")
          }
        }
    }

    class UnionMember0 @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val props: JsonValue,
        private val type: JsonField<Type>,
        private val id: JsonField<Int>,
        private val name: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("props") @ExcludeMissing props: JsonValue = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
            @JsonProperty("id") @ExcludeMissing id: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of()
        ) : this(
          props,
          type,
          id,
          name,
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
         * The variable's index, and the number its {{index:variable}} placeholder refers to.
         *
         * Omitting it is only safe for a section holding a single variable. The field is a
         * non-nullable int, so every variable that leaves it out defaults to 0, and a section with two
         * such variables is refused by the unique-id rule ("variables must have unique IDs"). Number
         * them from 0 in the order they appear.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun id(): Optional<Int> = id.getOptional("id")

        /**
         * The variable's name, and the key callers use for it in a send request's parameters object.
         * Must start with a letter and hold only letters, digits and underscores.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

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

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name")
        @ExcludeMissing
        fun _name(): JsonField<String> = name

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
            private var name: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(unionMember0: UnionMember0) =
                apply {
                    props = unionMember0.props
                    type = unionMember0.type
                    id = unionMember0.id
                    name = unionMember0.name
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
             * The variable's index, and the number its {{index:variable}} placeholder refers to.
             *
             * Omitting it is only safe for a section holding a single variable. The field is a
             * non-nullable int, so every variable that leaves it out defaults to 0, and a section with two
             * such variables is refused by the unique-id rule ("variables must have unique IDs"). Number
             * them from 0 in the order they appear.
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

            /**
             * The variable's name, and the key callers use for it in a send request's parameters object.
             * Must start with a letter and hold only letters, digits and underscores.
             */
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
                  name,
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
                name()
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
        internal fun validity(): Int = (type.asKnown().getOrNull()?.validity() ?: 0) + (if (id.asKnown().isPresent) 1 else 0) + (if (name.asKnown().isPresent) 1 else 0)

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

                @JvmField val VARIABLE = of("variable")

                @JvmStatic fun of(value: String) = Type(JsonField.of(value))
            }

            /** An enum containing [Type]'s known values. */
            enum class Known {
                VARIABLE,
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
                VARIABLE,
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
                    VARIABLE -> Value.VARIABLE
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
                    VARIABLE -> Known.VARIABLE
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

          return other is UnionMember0 && props == other.props && type == other.type && id == other.id && name == other.name && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(props, type, id, name, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "UnionMember0{props=$props, type=$type, id=$id, name=$name, additionalProperties=$additionalProperties}"
    }

    class UnionMember1 @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val props: JsonValue,
        private val type: JsonField<Type>,
        private val id: JsonField<Int>,
        private val name: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("props") @ExcludeMissing props: JsonValue = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
            @JsonProperty("id") @ExcludeMissing id: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of()
        ) : this(
          props,
          type,
          id,
          name,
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
         * The variable's index, and the number its {{index:variable}} placeholder refers to.
         *
         * Omitting it is only safe for a section holding a single variable. The field is a
         * non-nullable int, so every variable that leaves it out defaults to 0, and a section with two
         * such variables is refused by the unique-id rule ("variables must have unique IDs"). Number
         * them from 0 in the order they appear.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun id(): Optional<Int> = id.getOptional("id")

        /**
         * The variable's name, and the key callers use for it in a send request's parameters object.
         * Must start with a letter and hold only letters, digits and underscores.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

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

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name")
        @ExcludeMissing
        fun _name(): JsonField<String> = name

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
            private var name: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(unionMember1: UnionMember1) =
                apply {
                    props = unionMember1.props
                    type = unionMember1.type
                    id = unionMember1.id
                    name = unionMember1.name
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
             * The variable's index, and the number its {{index:variable}} placeholder refers to.
             *
             * Omitting it is only safe for a section holding a single variable. The field is a
             * non-nullable int, so every variable that leaves it out defaults to 0, and a section with two
             * such variables is refused by the unique-id rule ("variables must have unique IDs"). Number
             * them from 0 in the order they appear.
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

            /**
             * The variable's name, and the key callers use for it in a send request's parameters object.
             * Must start with a letter and hold only letters, digits and underscores.
             */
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
                  name,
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
                name()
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
        internal fun validity(): Int = (type.asKnown().getOrNull()?.validity() ?: 0) + (if (id.asKnown().isPresent) 1 else 0) + (if (name.asKnown().isPresent) 1 else 0)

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

                @JvmField val LINK = of("link")

                @JvmStatic fun of(value: String) = Type(JsonField.of(value))
            }

            /** An enum containing [Type]'s known values. */
            enum class Known {
                LINK,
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
                LINK,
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
                    LINK -> Value.LINK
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
                    LINK -> Known.LINK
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

          return other is UnionMember1 && props == other.props && type == other.type && id == other.id && name == other.name && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(props, type, id, name, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "UnionMember1{props=$props, type=$type, id=$id, name=$name, additionalProperties=$additionalProperties}"
    }

    class UnionMember2 @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val props: JsonValue,
        private val type: JsonField<Type>,
        private val id: JsonField<Int>,
        private val name: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("props") @ExcludeMissing props: JsonValue = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
            @JsonProperty("id") @ExcludeMissing id: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of()
        ) : this(
          props,
          type,
          id,
          name,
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
         * The variable's index, and the number its {{index:variable}} placeholder refers to.
         *
         * Omitting it is only safe for a section holding a single variable. The field is a
         * non-nullable int, so every variable that leaves it out defaults to 0, and a section with two
         * such variables is refused by the unique-id rule ("variables must have unique IDs"). Number
         * them from 0 in the order they appear.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun id(): Optional<Int> = id.getOptional("id")

        /**
         * The variable's name, and the key callers use for it in a send request's parameters object.
         * Must start with a letter and hold only letters, digits and underscores.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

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

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name")
        @ExcludeMissing
        fun _name(): JsonField<String> = name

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
            private var name: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(unionMember2: UnionMember2) =
                apply {
                    props = unionMember2.props
                    type = unionMember2.type
                    id = unionMember2.id
                    name = unionMember2.name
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
             * The variable's index, and the number its {{index:variable}} placeholder refers to.
             *
             * Omitting it is only safe for a section holding a single variable. The field is a
             * non-nullable int, so every variable that leaves it out defaults to 0, and a section with two
             * such variables is refused by the unique-id rule ("variables must have unique IDs"). Number
             * them from 0 in the order they appear.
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

            /**
             * The variable's name, and the key callers use for it in a send request's parameters object.
             * Must start with a letter and hold only letters, digits and underscores.
             */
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
                  name,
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
                name()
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
        internal fun validity(): Int = (type.asKnown().getOrNull()?.validity() ?: 0) + (if (id.asKnown().isPresent) 1 else 0) + (if (name.asKnown().isPresent) 1 else 0)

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

                @JvmField val MEDIA = of("media")

                @JvmStatic fun of(value: String) = Type(JsonField.of(value))
            }

            /** An enum containing [Type]'s known values. */
            enum class Known {
                MEDIA,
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
                MEDIA,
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
                    MEDIA -> Value.MEDIA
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
                    MEDIA -> Known.MEDIA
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

          return other is UnionMember2 && props == other.props && type == other.type && id == other.id && name == other.name && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(props, type, id, name, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "UnionMember2{props=$props, type=$type, id=$id, name=$name, additionalProperties=$additionalProperties}"
    }
}
