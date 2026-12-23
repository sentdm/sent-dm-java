// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.profiles

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import dm.sent.core.Enum
import dm.sent.core.ExcludeMissing
import dm.sent.core.JsonField
import dm.sent.core.JsonMissing
import dm.sent.core.JsonValue
import dm.sent.core.checkKnown
import dm.sent.core.toImmutable
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.profiles.BrandCompliance
import dm.sent.models.profiles.DestinationCountry
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class BrandCompliance @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val brandRelationship: JsonField<BrandRelationship>,
    private val destinationCountries: JsonField<List<DestinationCountry>>,
    private val isTcrApplication: JsonField<Boolean>,
    private val notes: JsonField<String>,
    private val phoneNumberPrefix: JsonField<String>,
    private val primaryUseCase: JsonField<String>,
    private val vertical: JsonField<Vertical>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("brand_relationship") @ExcludeMissing brandRelationship: JsonField<BrandRelationship> = JsonMissing.of(),
        @JsonProperty("destination_countries") @ExcludeMissing destinationCountries: JsonField<List<DestinationCountry>> = JsonMissing.of(),
        @JsonProperty("is_tcr_application") @ExcludeMissing isTcrApplication: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("notes") @ExcludeMissing notes: JsonField<String> = JsonMissing.of(),
        @JsonProperty("phone_number_prefix") @ExcludeMissing phoneNumberPrefix: JsonField<String> = JsonMissing.of(),
        @JsonProperty("primary_use_case") @ExcludeMissing primaryUseCase: JsonField<String> = JsonMissing.of(),
        @JsonProperty("vertical") @ExcludeMissing vertical: JsonField<Vertical> = JsonMissing.of()
    ) : this(
      brandRelationship,
      destinationCountries,
      isTcrApplication,
      notes,
      phoneNumberPrefix,
      primaryUseCase,
      vertical,
      mutableMapOf(),
    )

    /**
     * Brand relationship level with TCR
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun brandRelationship(): Optional<BrandRelationship> = brandRelationship.getOptional("brand_relationship")

    /**
     * List of destination countries for messaging
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun destinationCountries(): Optional<List<DestinationCountry>> = destinationCountries.getOptional("destination_countries")

    /**
     * Whether this is a TCR (Campaign Registry) application
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun isTcrApplication(): Optional<Boolean> = isTcrApplication.getOptional("is_tcr_application")

    /**
     * Additional notes about the business or use case
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun notes(): Optional<String> = notes.getOptional("notes")

    /**
     * Phone number prefix for messaging (e.g., "+1")
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun phoneNumberPrefix(): Optional<String> = phoneNumberPrefix.getOptional("phone_number_prefix")

    /**
     * Always null. The brand's free-text primary use case is no longer stored: it reached neither
     * TCR nor any decision, and its column is dropped with no backfill, because the values were prose and
     * the typed equivalent is the campaign's MessagingUseCaseUS.
     *
     * Retained so existing v3 clients reading primary_use_case keep deserializing. Unlike the
     * profile sharing flags, which can answer false truthfully, there is no value to report here —
     * the field is present and empty rather than present and wrong.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    @Deprecated("deprecated")
    fun primaryUseCase(): Optional<String> = primaryUseCase.getOptional("primary_use_case")

    /**
     * Business vertical/industry category
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun vertical(): Optional<Vertical> = vertical.getOptional("vertical")

    /**
     * Returns the raw JSON value of [brandRelationship].
     *
     * Unlike [brandRelationship], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("brand_relationship")
    @ExcludeMissing
    fun _brandRelationship(): JsonField<BrandRelationship> = brandRelationship

    /**
     * Returns the raw JSON value of [destinationCountries].
     *
     * Unlike [destinationCountries], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("destination_countries")
    @ExcludeMissing
    fun _destinationCountries(): JsonField<List<DestinationCountry>> = destinationCountries

    /**
     * Returns the raw JSON value of [isTcrApplication].
     *
     * Unlike [isTcrApplication], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("is_tcr_application")
    @ExcludeMissing
    fun _isTcrApplication(): JsonField<Boolean> = isTcrApplication

    /**
     * Returns the raw JSON value of [notes].
     *
     * Unlike [notes], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("notes")
    @ExcludeMissing
    fun _notes(): JsonField<String> = notes

    /**
     * Returns the raw JSON value of [phoneNumberPrefix].
     *
     * Unlike [phoneNumberPrefix], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("phone_number_prefix")
    @ExcludeMissing
    fun _phoneNumberPrefix(): JsonField<String> = phoneNumberPrefix

    /**
     * Returns the raw JSON value of [primaryUseCase].
     *
     * Unlike [primaryUseCase], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("deprecated")
    @JsonProperty("primary_use_case")
    @ExcludeMissing
    fun _primaryUseCase(): JsonField<String> = primaryUseCase

    /**
     * Returns the raw JSON value of [vertical].
     *
     * Unlike [vertical], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("vertical")
    @ExcludeMissing
    fun _vertical(): JsonField<Vertical> = vertical

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
      additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /** Returns a mutable builder for constructing an instance of [BrandCompliance]. */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [BrandCompliance]. */
    class Builder internal constructor() {

        private var brandRelationship: JsonField<BrandRelationship> = JsonMissing.of()
        private var destinationCountries: JsonField<MutableList<DestinationCountry>>? = null
        private var isTcrApplication: JsonField<Boolean> = JsonMissing.of()
        private var notes: JsonField<String> = JsonMissing.of()
        private var phoneNumberPrefix: JsonField<String> = JsonMissing.of()
        private var primaryUseCase: JsonField<String> = JsonMissing.of()
        private var vertical: JsonField<Vertical> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(brandCompliance: BrandCompliance) =
            apply {
                brandRelationship = brandCompliance.brandRelationship
                destinationCountries = brandCompliance.destinationCountries.map { it.toMutableList() }
                isTcrApplication = brandCompliance.isTcrApplication
                notes = brandCompliance.notes
                phoneNumberPrefix = brandCompliance.phoneNumberPrefix
                primaryUseCase = brandCompliance.primaryUseCase
                vertical = brandCompliance.vertical
                additionalProperties = brandCompliance.additionalProperties.toMutableMap()
            }

        /** Brand relationship level with TCR */
        fun brandRelationship(brandRelationship: BrandRelationship?) = brandRelationship(JsonField.ofNullable(brandRelationship))

        /** Alias for calling [Builder.brandRelationship] with `brandRelationship.orElse(null)`. */
        fun brandRelationship(brandRelationship: Optional<BrandRelationship>) = brandRelationship(brandRelationship.getOrNull())

        /**
         * Sets [Builder.brandRelationship] to an arbitrary JSON value.
         *
         * You should usually call [Builder.brandRelationship] with a well-typed [BrandRelationship] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun brandRelationship(brandRelationship: JsonField<BrandRelationship>) =
            apply {
                this.brandRelationship = brandRelationship
            }

        /** List of destination countries for messaging */
        fun destinationCountries(destinationCountries: List<DestinationCountry>) = destinationCountries(JsonField.of(destinationCountries))

        /**
         * Sets [Builder.destinationCountries] to an arbitrary JSON value.
         *
         * You should usually call [Builder.destinationCountries] with a well-typed `List<DestinationCountry>` value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun destinationCountries(destinationCountries: JsonField<List<DestinationCountry>>) =
            apply {
                this.destinationCountries = destinationCountries.map { it.toMutableList() }
            }

        /**
         * Adds a single [DestinationCountry] to [destinationCountries].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addDestinationCountry(destinationCountry: DestinationCountry) =
            apply {
                destinationCountries = (destinationCountries ?: JsonField.of(mutableListOf())).also {
                    checkKnown("destinationCountries", it).add(destinationCountry)
                }
            }

        /** Whether this is a TCR (Campaign Registry) application */
        fun isTcrApplication(isTcrApplication: Boolean) = isTcrApplication(JsonField.of(isTcrApplication))

        /**
         * Sets [Builder.isTcrApplication] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isTcrApplication] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun isTcrApplication(isTcrApplication: JsonField<Boolean>) =
            apply {
                this.isTcrApplication = isTcrApplication
            }

        /** Additional notes about the business or use case */
        fun notes(notes: String?) = notes(JsonField.ofNullable(notes))

        /** Alias for calling [Builder.notes] with `notes.orElse(null)`. */
        fun notes(notes: Optional<String>) = notes(notes.getOrNull())

        /**
         * Sets [Builder.notes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.notes] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun notes(notes: JsonField<String>) =
            apply {
                this.notes = notes
            }

        /** Phone number prefix for messaging (e.g., "+1") */
        fun phoneNumberPrefix(phoneNumberPrefix: String?) = phoneNumberPrefix(JsonField.ofNullable(phoneNumberPrefix))

        /** Alias for calling [Builder.phoneNumberPrefix] with `phoneNumberPrefix.orElse(null)`. */
        fun phoneNumberPrefix(phoneNumberPrefix: Optional<String>) = phoneNumberPrefix(phoneNumberPrefix.getOrNull())

        /**
         * Sets [Builder.phoneNumberPrefix] to an arbitrary JSON value.
         *
         * You should usually call [Builder.phoneNumberPrefix] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun phoneNumberPrefix(phoneNumberPrefix: JsonField<String>) =
            apply {
                this.phoneNumberPrefix = phoneNumberPrefix
            }

        /**
         * Always null. The brand's free-text primary use case is no longer stored: it reached neither
         * TCR nor any decision, and its column is dropped with no backfill, because the values were prose and
         * the typed equivalent is the campaign's MessagingUseCaseUS.
         *
         * Retained so existing v3 clients reading primary_use_case keep deserializing. Unlike the
         * profile sharing flags, which can answer false truthfully, there is no value to report here —
         * the field is present and empty rather than present and wrong.
         */
        @Deprecated("deprecated")
        fun primaryUseCase(primaryUseCase: String?) = primaryUseCase(JsonField.ofNullable(primaryUseCase))

        /** Alias for calling [Builder.primaryUseCase] with `primaryUseCase.orElse(null)`. */
        @Deprecated("deprecated")
        fun primaryUseCase(primaryUseCase: Optional<String>) = primaryUseCase(primaryUseCase.getOrNull())

        /**
         * Sets [Builder.primaryUseCase] to an arbitrary JSON value.
         *
         * You should usually call [Builder.primaryUseCase] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        @Deprecated("deprecated")
        fun primaryUseCase(primaryUseCase: JsonField<String>) =
            apply {
                this.primaryUseCase = primaryUseCase
            }

        /** Business vertical/industry category */
        fun vertical(vertical: Vertical?) = vertical(JsonField.ofNullable(vertical))

        /** Alias for calling [Builder.vertical] with `vertical.orElse(null)`. */
        fun vertical(vertical: Optional<Vertical>) = vertical(vertical.getOrNull())

        /**
         * Sets [Builder.vertical] to an arbitrary JSON value.
         *
         * You should usually call [Builder.vertical] with a well-typed [Vertical] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun vertical(vertical: JsonField<Vertical>) =
            apply {
                this.vertical = vertical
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
         * Returns an immutable instance of [BrandCompliance].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): BrandCompliance =
            BrandCompliance(
              brandRelationship,
              (destinationCountries?: JsonMissing.of()).map { it.toImmutable() },
              isTcrApplication,
              notes,
              phoneNumberPrefix,
              primaryUseCase,
              vertical,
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
    fun validate(): BrandCompliance =
        apply {
            if (validated) {
              return@apply
            }

            brandRelationship().ifPresent { it.validate() }
            destinationCountries().ifPresent { it.forEach { it.validate() } }
            isTcrApplication()
            notes()
            phoneNumberPrefix()
            primaryUseCase()
            vertical().ifPresent { it.validate() }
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
    internal fun validity(): Int = (brandRelationship.asKnown().getOrNull()?.validity() ?: 0) + (destinationCountries.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) + (if (isTcrApplication.asKnown().isPresent) 1 else 0) + (if (notes.asKnown().isPresent) 1 else 0) + (if (phoneNumberPrefix.asKnown().isPresent) 1 else 0) + (if (primaryUseCase.asKnown().isPresent) 1 else 0) + (vertical.asKnown().getOrNull()?.validity() ?: 0)

    /** Brand relationship level with TCR */
    class BrandRelationship @JsonCreator private constructor(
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

            @JvmField val BASIC_ACCOUNT = of("BASIC_ACCOUNT")

            @JvmField val MEDIUM_ACCOUNT = of("MEDIUM_ACCOUNT")

            @JvmField val LARGE_ACCOUNT = of("LARGE_ACCOUNT")

            @JvmField val SMALL_ACCOUNT = of("SMALL_ACCOUNT")

            @JvmField val KEY_ACCOUNT = of("KEY_ACCOUNT")

            @JvmStatic fun of(value: String) = BrandRelationship(JsonField.of(value))
        }

        /** An enum containing [BrandRelationship]'s known values. */
        enum class Known {
            BASIC_ACCOUNT,
            MEDIUM_ACCOUNT,
            LARGE_ACCOUNT,
            SMALL_ACCOUNT,
            KEY_ACCOUNT,
        }

        /**
         * An enum containing [BrandRelationship]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [BrandRelationship] can contain an unknown value in a couple of cases:
         *
         * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
         *   an older version than the API, then the API may respond with new members that the SDK is unaware
         *   of.
         *
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            BASIC_ACCOUNT,
            MEDIUM_ACCOUNT,
            LARGE_ACCOUNT,
            SMALL_ACCOUNT,
            KEY_ACCOUNT,
            /** An enum member indicating that [BrandRelationship] was instantiated with an unknown value. */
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
                BASIC_ACCOUNT -> Value.BASIC_ACCOUNT
                MEDIUM_ACCOUNT -> Value.MEDIUM_ACCOUNT
                LARGE_ACCOUNT -> Value.LARGE_ACCOUNT
                SMALL_ACCOUNT -> Value.SMALL_ACCOUNT
                KEY_ACCOUNT -> Value.KEY_ACCOUNT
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
                BASIC_ACCOUNT -> Known.BASIC_ACCOUNT
                MEDIUM_ACCOUNT -> Known.MEDIUM_ACCOUNT
                LARGE_ACCOUNT -> Known.LARGE_ACCOUNT
                SMALL_ACCOUNT -> Known.SMALL_ACCOUNT
                KEY_ACCOUNT -> Known.KEY_ACCOUNT
                else -> throw SentInvalidDataException("Unknown BrandRelationship: $value")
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
        fun validate(): BrandRelationship =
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

          return other is BrandRelationship && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Business vertical/industry category */
    class Vertical @JsonCreator private constructor(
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

            @JvmField val PROFESSIONAL = of("PROFESSIONAL")

            @JvmField val REAL_ESTATE = of("REAL_ESTATE")

            @JvmField val HEALTHCARE = of("HEALTHCARE")

            @JvmField val HUMAN_RESOURCES = of("HUMAN_RESOURCES")

            @JvmField val ENERGY = of("ENERGY")

            @JvmField val ENTERTAINMENT = of("ENTERTAINMENT")

            @JvmField val RETAIL = of("RETAIL")

            @JvmField val TRANSPORTATION = of("TRANSPORTATION")

            @JvmField val AGRICULTURE = of("AGRICULTURE")

            @JvmField val INSURANCE = of("INSURANCE")

            @JvmField val POSTAL = of("POSTAL")

            @JvmField val EDUCATION = of("EDUCATION")

            @JvmField val HOSPITALITY = of("HOSPITALITY")

            @JvmField val FINANCIAL = of("FINANCIAL")

            @JvmField val POLITICAL = of("POLITICAL")

            @JvmField val GAMBLING = of("GAMBLING")

            @JvmField val LEGAL = of("LEGAL")

            @JvmField val CONSTRUCTION = of("CONSTRUCTION")

            @JvmField val NGO = of("NGO")

            @JvmField val MANUFACTURING = of("MANUFACTURING")

            @JvmField val GOVERNMENT = of("GOVERNMENT")

            @JvmField val TECHNOLOGY = of("TECHNOLOGY")

            @JvmField val COMMUNICATION = of("COMMUNICATION")

            @JvmStatic fun of(value: String) = Vertical(JsonField.of(value))
        }

        /** An enum containing [Vertical]'s known values. */
        enum class Known {
            PROFESSIONAL,
            REAL_ESTATE,
            HEALTHCARE,
            HUMAN_RESOURCES,
            ENERGY,
            ENTERTAINMENT,
            RETAIL,
            TRANSPORTATION,
            AGRICULTURE,
            INSURANCE,
            POSTAL,
            EDUCATION,
            HOSPITALITY,
            FINANCIAL,
            POLITICAL,
            GAMBLING,
            LEGAL,
            CONSTRUCTION,
            NGO,
            MANUFACTURING,
            GOVERNMENT,
            TECHNOLOGY,
            COMMUNICATION,
        }

        /**
         * An enum containing [Vertical]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Vertical] can contain an unknown value in a couple of cases:
         *
         * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
         *   an older version than the API, then the API may respond with new members that the SDK is unaware
         *   of.
         *
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            PROFESSIONAL,
            REAL_ESTATE,
            HEALTHCARE,
            HUMAN_RESOURCES,
            ENERGY,
            ENTERTAINMENT,
            RETAIL,
            TRANSPORTATION,
            AGRICULTURE,
            INSURANCE,
            POSTAL,
            EDUCATION,
            HOSPITALITY,
            FINANCIAL,
            POLITICAL,
            GAMBLING,
            LEGAL,
            CONSTRUCTION,
            NGO,
            MANUFACTURING,
            GOVERNMENT,
            TECHNOLOGY,
            COMMUNICATION,
            /** An enum member indicating that [Vertical] was instantiated with an unknown value. */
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
                PROFESSIONAL -> Value.PROFESSIONAL
                REAL_ESTATE -> Value.REAL_ESTATE
                HEALTHCARE -> Value.HEALTHCARE
                HUMAN_RESOURCES -> Value.HUMAN_RESOURCES
                ENERGY -> Value.ENERGY
                ENTERTAINMENT -> Value.ENTERTAINMENT
                RETAIL -> Value.RETAIL
                TRANSPORTATION -> Value.TRANSPORTATION
                AGRICULTURE -> Value.AGRICULTURE
                INSURANCE -> Value.INSURANCE
                POSTAL -> Value.POSTAL
                EDUCATION -> Value.EDUCATION
                HOSPITALITY -> Value.HOSPITALITY
                FINANCIAL -> Value.FINANCIAL
                POLITICAL -> Value.POLITICAL
                GAMBLING -> Value.GAMBLING
                LEGAL -> Value.LEGAL
                CONSTRUCTION -> Value.CONSTRUCTION
                NGO -> Value.NGO
                MANUFACTURING -> Value.MANUFACTURING
                GOVERNMENT -> Value.GOVERNMENT
                TECHNOLOGY -> Value.TECHNOLOGY
                COMMUNICATION -> Value.COMMUNICATION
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
                PROFESSIONAL -> Known.PROFESSIONAL
                REAL_ESTATE -> Known.REAL_ESTATE
                HEALTHCARE -> Known.HEALTHCARE
                HUMAN_RESOURCES -> Known.HUMAN_RESOURCES
                ENERGY -> Known.ENERGY
                ENTERTAINMENT -> Known.ENTERTAINMENT
                RETAIL -> Known.RETAIL
                TRANSPORTATION -> Known.TRANSPORTATION
                AGRICULTURE -> Known.AGRICULTURE
                INSURANCE -> Known.INSURANCE
                POSTAL -> Known.POSTAL
                EDUCATION -> Known.EDUCATION
                HOSPITALITY -> Known.HOSPITALITY
                FINANCIAL -> Known.FINANCIAL
                POLITICAL -> Known.POLITICAL
                GAMBLING -> Known.GAMBLING
                LEGAL -> Known.LEGAL
                CONSTRUCTION -> Known.CONSTRUCTION
                NGO -> Known.NGO
                MANUFACTURING -> Known.MANUFACTURING
                GOVERNMENT -> Known.GOVERNMENT
                TECHNOLOGY -> Known.TECHNOLOGY
                COMMUNICATION -> Known.COMMUNICATION
                else -> throw SentInvalidDataException("Unknown Vertical: $value")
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
        fun validate(): Vertical =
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

          return other is Vertical && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is BrandCompliance && brandRelationship == other.brandRelationship && destinationCountries == other.destinationCountries && isTcrApplication == other.isTcrApplication && notes == other.notes && phoneNumberPrefix == other.phoneNumberPrefix && primaryUseCase == other.primaryUseCase && vertical == other.vertical && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(brandRelationship, destinationCountries, isTcrApplication, notes, phoneNumberPrefix, primaryUseCase, vertical, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "BrandCompliance{brandRelationship=$brandRelationship, destinationCountries=$destinationCountries, isTcrApplication=$isTcrApplication, notes=$notes, phoneNumberPrefix=$phoneNumberPrefix, primaryUseCase=$primaryUseCase, vertical=$vertical, additionalProperties=$additionalProperties}"
}
