// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.profiles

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
import dm.sent.core.checkRequired
import dm.sent.core.getOrThrow
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.profiles.BrandBusinessInfo
import dm.sent.models.profiles.BrandComplianceInfo
import dm.sent.models.profiles.BrandContactInfo
import dm.sent.models.profiles.BrandsBrandData
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Brand and KYC data grouped into contact, business, and compliance sections */
class BrandsBrandData @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val compliance: JsonField<BrandComplianceInfo>,
    private val contact: JsonField<BrandContactInfo>,
    private val business: JsonField<Business>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("compliance") @ExcludeMissing compliance: JsonField<BrandComplianceInfo> = JsonMissing.of(),
        @JsonProperty("contact") @ExcludeMissing contact: JsonField<BrandContactInfo> = JsonMissing.of(),
        @JsonProperty("business") @ExcludeMissing business: JsonField<Business> = JsonMissing.of()
    ) : this(
      compliance,
      contact,
      business,
      mutableMapOf(),
    )

    /**
     * Compliance and TCR information for brand registration
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun compliance(): BrandComplianceInfo = compliance.getRequired("compliance")

    /**
     * Contact information for brand KYC
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun contact(): BrandContactInfo = contact.getRequired("contact")

    /**
     * Business details and address information
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun business(): Optional<Business> = business.getOptional("business")

    /**
     * Returns the raw JSON value of [compliance].
     *
     * Unlike [compliance], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("compliance")
    @ExcludeMissing
    fun _compliance(): JsonField<BrandComplianceInfo> = compliance

    /**
     * Returns the raw JSON value of [contact].
     *
     * Unlike [contact], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("contact")
    @ExcludeMissing
    fun _contact(): JsonField<BrandContactInfo> = contact

    /**
     * Returns the raw JSON value of [business].
     *
     * Unlike [business], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("business")
    @ExcludeMissing
    fun _business(): JsonField<Business> = business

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
         * Returns a mutable builder for constructing an instance of [BrandsBrandData].
         *
         * The following fields are required:
         *
         * ```java
         * .compliance()
         * .contact()
         * ```
         */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [BrandsBrandData]. */
    class Builder internal constructor() {

        private var compliance: JsonField<BrandComplianceInfo>? = null
        private var contact: JsonField<BrandContactInfo>? = null
        private var business: JsonField<Business> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(brandsBrandData: BrandsBrandData) =
            apply {
                compliance = brandsBrandData.compliance
                contact = brandsBrandData.contact
                business = brandsBrandData.business
                additionalProperties = brandsBrandData.additionalProperties.toMutableMap()
            }

        /** Compliance and TCR information for brand registration */
        fun compliance(compliance: BrandComplianceInfo) = compliance(JsonField.of(compliance))

        /**
         * Sets [Builder.compliance] to an arbitrary JSON value.
         *
         * You should usually call [Builder.compliance] with a well-typed [BrandComplianceInfo] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun compliance(compliance: JsonField<BrandComplianceInfo>) =
            apply {
                this.compliance = compliance
            }

        /** Contact information for brand KYC */
        fun contact(contact: BrandContactInfo) = contact(JsonField.of(contact))

        /**
         * Sets [Builder.contact] to an arbitrary JSON value.
         *
         * You should usually call [Builder.contact] with a well-typed [BrandContactInfo] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun contact(contact: JsonField<BrandContactInfo>) =
            apply {
                this.contact = contact
            }

        /** Business details and address information */
        fun business(business: Business?) = business(JsonField.ofNullable(business))

        /** Alias for calling [Builder.business] with `business.orElse(null)`. */
        fun business(business: Optional<Business>) = business(business.getOrNull())

        /**
         * Sets [Builder.business] to an arbitrary JSON value.
         *
         * You should usually call [Builder.business] with a well-typed [Business] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun business(business: JsonField<Business>) =
            apply {
                this.business = business
            }

        /** Alias for calling [business] with `Business.ofBrandBusinessInfo(brandBusinessInfo)`. */
        fun business(brandBusinessInfo: BrandBusinessInfo) = business(Business.ofBrandBusinessInfo(brandBusinessInfo))

        /** Alias for calling [business] with `Business.ofJsonValue(jsonValue)`. */
        fun business(jsonValue: JsonValue) = business(Business.ofJsonValue(jsonValue))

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
         * Returns an immutable instance of [BrandsBrandData].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         *
         * ```java
         * .compliance()
         * .contact()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BrandsBrandData =
            BrandsBrandData(
              checkRequired(
                "compliance", compliance
              ),
              checkRequired(
                "contact", contact
              ),
              business,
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
    fun validate(): BrandsBrandData =
        apply {
            if (validated) {
              return@apply
            }

            compliance().validate()
            contact().validate()
            business().ifPresent { it.validate() }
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
    internal fun validity(): Int = (compliance.asKnown().getOrNull()?.validity() ?: 0) + (contact.asKnown().getOrNull()?.validity() ?: 0) + (business.asKnown().getOrNull()?.validity() ?: 0)

    /** Business details and address information */
    @JsonDeserialize(using = Business.Deserializer::class)
    @JsonSerialize(using = Business.Serializer::class)
    class Business private constructor(
        private val brandBusinessInfo: BrandBusinessInfo? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /** Business details and address for brand KYC */
        fun brandBusinessInfo(): Optional<BrandBusinessInfo> = Optional.ofNullable(brandBusinessInfo)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isBrandBusinessInfo(): Boolean = brandBusinessInfo != null

        fun isJsonValue(): Boolean = jsonValue != null

        /** Business details and address for brand KYC */
        fun asBrandBusinessInfo(): BrandBusinessInfo = brandBusinessInfo.getOrThrow("brandBusinessInfo")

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
         * Optional<String> result = business.accept(new Business.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitBrandBusinessInfo(BrandBusinessInfo brandBusinessInfo) {
         *         return Optional.of(brandBusinessInfo.toString());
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
                brandBusinessInfo != null -> visitor.visitBrandBusinessInfo(brandBusinessInfo)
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
        fun validate(): Business =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitBrandBusinessInfo(brandBusinessInfo: BrandBusinessInfo) {
                      brandBusinessInfo.validate()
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
                override fun visitBrandBusinessInfo(brandBusinessInfo: BrandBusinessInfo) = brandBusinessInfo.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Business && brandBusinessInfo == other.brandBusinessInfo && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(brandBusinessInfo, jsonValue)

        override fun toString(): String =
            when {
                brandBusinessInfo != null -> "Business{brandBusinessInfo=$brandBusinessInfo}"
                jsonValue != null -> "Business{jsonValue=$jsonValue}"
                _json != null -> "Business{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Business")
            }

        companion object {

            /** Business details and address for brand KYC */
            @JvmStatic
            fun ofBrandBusinessInfo(brandBusinessInfo: BrandBusinessInfo) = Business(brandBusinessInfo = brandBusinessInfo)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Business(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Business] to a value of type [T]. */
        interface Visitor<out T> {

            /** Business details and address for brand KYC */
            fun visitBrandBusinessInfo(brandBusinessInfo: BrandBusinessInfo): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Business] to a value of type [T].
             *
             * An instance of [Business] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Business: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Business>(Business::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Business {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<BrandBusinessInfo>())
                          ?.let {
                              Business(brandBusinessInfo = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Business(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Business(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Business>(Business::class) {

            override fun serialize(value: Business, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.brandBusinessInfo != null -> generator.writeObject(value.brandBusinessInfo)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Business")
              }
            }
        }
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is BrandsBrandData && compliance == other.compliance && contact == other.contact && business == other.business && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(compliance, contact, business, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "BrandsBrandData{compliance=$compliance, contact=$contact, business=$business, additionalProperties=$additionalProperties}"
}
