// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.senderprofiles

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
import dm.sent.core.checkRequired
import dm.sent.core.toImmutable
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.channels.sms.SmsNumberRequest
import dm.sent.models.senderprofiles.SenderProfileSms
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * One SMS market a profile sends in — a country and a sender type.
 *
 * A profile may have several. It is a tenant, not a market: a business sending to two countries is
 * one customer of yours, and forcing it into two profiles would give it two API keys, two inboxes and two
 * contact lists for one business. The platform already assumes many —
 * CustomerChannelProviders is unique on (customer, channel, iso, number).
 *
 * No mode: a sender is the profile's own or it has none. Listing a market is the request
 * for one.
 *
 * Also the discriminator for everything else: the compliance catalog is keyed on (country, number
 * type), and that pair decides which fields brand accepts and what compliance is asked
 * for.
 */
class SenderProfileSms @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val country: JsonField<String>,
    private val numberType: JsonField<NumberType>,
    private val areaCodes: JsonField<List<String>>,
    private val numbers: JsonField<List<SmsNumberRequest>>,
    private val senderValue: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("country") @ExcludeMissing country: JsonField<String> = JsonMissing.of(),
        @JsonProperty("number_type") @ExcludeMissing numberType: JsonField<NumberType> = JsonMissing.of(),
        @JsonProperty("area_codes") @ExcludeMissing areaCodes: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("numbers") @ExcludeMissing numbers: JsonField<List<SmsNumberRequest>> = JsonMissing.of(),
        @JsonProperty("sender_value") @ExcludeMissing senderValue: JsonField<String> = JsonMissing.of()
    ) : this(
      country,
      numberType,
      areaCodes,
      numbers,
      senderValue,
      mutableMapOf(),
    )

    /**
     * Two-letter country code after trimming.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun country(): String = country.getRequired("country")

    /**
     * Provisionable types: LOCAL, TEN_DLC (alias 10DLC) and ALPHANUMERIC, subject to country availability.
     * MOBILE, TOLL_FREE and SHORT_CODE return 422 on profile creation.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun numberType(): NumberType = numberType.getRequired("number_type")

    /**
     * The area codes to put this sender in, in your own order of preference, e.g. ["415", "628"]
     * for the US or ["20"] for London. An empty list is treated as absent. Blank entries are dropped.
     *
     * Ordered, and the order is the request. The claim tries each code in turn and stops at the
     * first that yields a number. Nothing sorts the list and a code listed twice is refused.
     *
     * One to fifty entries, each the area code as digits: 415, with the trunk prefix as
     * 020, or with the country's dialing prefix as +1415 (all are stored as the bare code). A
     * dialing prefix from a different country than country is refused. Each code is checked against
     * the country's numbering plan: it must start real local or mobile numbers there, so toll-free and
     * premium ranges, service codes and another country's codes are refused with a reason.
     *
     * LOCAL senders in any country, and US TEN_DLC senders. No other sender type
     * has a geographic area code, and the list is refused with one rather than accepted and dropped.
     *
     * Honoured exactly or not at all. Ask for 415 and you get a 415 number or you
     * get none, never a neighbouring code you did not name. A miss leaves the market with no sender yet and
     * the codes recorded on it, so it is filled when stock appears rather than filled now from somewhere else.
     * Many countries outside North America require address or business documents before a local number can
     * be bought, which can delay or prevent the fill.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun areaCodes(): Optional<List<String>> = areaCodes.getOptional("area_codes")

    /**
     * The numbers to assign, one entry per area code, e.g.
     * [{"area_code": "212", "quantity": 2}, {"area_code": "415"}, {"quantity": 1}]: two numbers in 212,
     * one in 415 and one in any area code. quantity defaults to 1, and an entry without
     * area_code means any area code. Omit numbers for one number.
     *
     * Only with LOCAL or TEN_DLC, and not together with area_codes. Each area code is
     * validated against country the same way area_codes is and may appear once, and at most one
     * entry may leave area_code out. US TEN_DLC numbers are assigned when the campaign is
     * approved, not at request time. Not available when the profile inherits the organization's
     * campaign. The sum of all quantities must not exceed 49.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun numbers(): Optional<List<SmsNumberRequest>> = numbers.getOptional("numbers")

    /**
     * The sender's identity, where the caller chooses it rather than the carrier assigning it. Required
     * when number_type is ALPHANUMERIC; omit for carrier-assigned types and one is
     * provisioned.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun senderValue(): Optional<String> = senderValue.getOptional("sender_value")

    /**
     * Returns the raw JSON value of [country].
     *
     * Unlike [country], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("country")
    @ExcludeMissing
    fun _country(): JsonField<String> = country

    /**
     * Returns the raw JSON value of [numberType].
     *
     * Unlike [numberType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("number_type")
    @ExcludeMissing
    fun _numberType(): JsonField<NumberType> = numberType

    /**
     * Returns the raw JSON value of [areaCodes].
     *
     * Unlike [areaCodes], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("area_codes")
    @ExcludeMissing
    fun _areaCodes(): JsonField<List<String>> = areaCodes

    /**
     * Returns the raw JSON value of [numbers].
     *
     * Unlike [numbers], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("numbers")
    @ExcludeMissing
    fun _numbers(): JsonField<List<SmsNumberRequest>> = numbers

    /**
     * Returns the raw JSON value of [senderValue].
     *
     * Unlike [senderValue], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sender_value")
    @ExcludeMissing
    fun _senderValue(): JsonField<String> = senderValue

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
         * Returns a mutable builder for constructing an instance of [SenderProfileSms].
         *
         * The following fields are required:
         *
         * ```java
         * .country()
         * .numberType()
         * ```
         */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [SenderProfileSms]. */
    class Builder internal constructor() {

        private var country: JsonField<String>? = null
        private var numberType: JsonField<NumberType>? = null
        private var areaCodes: JsonField<MutableList<String>>? = null
        private var numbers: JsonField<MutableList<SmsNumberRequest>>? = null
        private var senderValue: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(senderProfileSms: SenderProfileSms) =
            apply {
                country = senderProfileSms.country
                numberType = senderProfileSms.numberType
                areaCodes = senderProfileSms.areaCodes.map { it.toMutableList() }
                numbers = senderProfileSms.numbers.map { it.toMutableList() }
                senderValue = senderProfileSms.senderValue
                additionalProperties = senderProfileSms.additionalProperties.toMutableMap()
            }

        /** Two-letter country code after trimming. */
        fun country(country: String) = country(JsonField.of(country))

        /**
         * Sets [Builder.country] to an arbitrary JSON value.
         *
         * You should usually call [Builder.country] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun country(country: JsonField<String>) =
            apply {
                this.country = country
            }

        /**
         * Provisionable types: LOCAL, TEN_DLC (alias 10DLC) and ALPHANUMERIC, subject to country availability.
         * MOBILE, TOLL_FREE and SHORT_CODE return 422 on profile creation.
         */
        fun numberType(numberType: NumberType) = numberType(JsonField.of(numberType))

        /**
         * Sets [Builder.numberType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.numberType] with a well-typed [NumberType] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun numberType(numberType: JsonField<NumberType>) =
            apply {
                this.numberType = numberType
            }

        /**
         * The area codes to put this sender in, in your own order of preference, e.g. ["415", "628"]
         * for the US or ["20"] for London. An empty list is treated as absent. Blank entries are dropped.
         *
         * Ordered, and the order is the request. The claim tries each code in turn and stops at the
         * first that yields a number. Nothing sorts the list and a code listed twice is refused.
         *
         * One to fifty entries, each the area code as digits: 415, with the trunk prefix as
         * 020, or with the country's dialing prefix as +1415 (all are stored as the bare code). A
         * dialing prefix from a different country than country is refused. Each code is checked against
         * the country's numbering plan: it must start real local or mobile numbers there, so toll-free and
         * premium ranges, service codes and another country's codes are refused with a reason.
         *
         * LOCAL senders in any country, and US TEN_DLC senders. No other sender type
         * has a geographic area code, and the list is refused with one rather than accepted and dropped.
         *
         * Honoured exactly or not at all. Ask for 415 and you get a 415 number or you
         * get none, never a neighbouring code you did not name. A miss leaves the market with no sender yet and
         * the codes recorded on it, so it is filled when stock appears rather than filled now from somewhere else.
         * Many countries outside North America require address or business documents before a local number can
         * be bought, which can delay or prevent the fill.
         */
        fun areaCodes(areaCodes: List<String>?) = areaCodes(JsonField.ofNullable(areaCodes))

        /** Alias for calling [Builder.areaCodes] with `areaCodes.orElse(null)`. */
        fun areaCodes(areaCodes: Optional<List<String>>) = areaCodes(areaCodes.getOrNull())

        /**
         * Sets [Builder.areaCodes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.areaCodes] with a well-typed `List<String>` value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun areaCodes(areaCodes: JsonField<List<String>>) =
            apply {
                this.areaCodes = areaCodes.map { it.toMutableList() }
            }

        /**
         * Adds a single [String] to [areaCodes].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addAreaCode(areaCode: String) =
            apply {
                areaCodes = (areaCodes ?: JsonField.of(mutableListOf())).also {
                    checkKnown("areaCodes", it).add(areaCode)
                }
            }

        /**
         * The numbers to assign, one entry per area code, e.g.
         * [{"area_code": "212", "quantity": 2}, {"area_code": "415"}, {"quantity": 1}]: two numbers in 212,
         * one in 415 and one in any area code. quantity defaults to 1, and an entry without
         * area_code means any area code. Omit numbers for one number.
         *
         * Only with LOCAL or TEN_DLC, and not together with area_codes. Each area code is
         * validated against country the same way area_codes is and may appear once, and at most one
         * entry may leave area_code out. US TEN_DLC numbers are assigned when the campaign is
         * approved, not at request time. Not available when the profile inherits the organization's
         * campaign. The sum of all quantities must not exceed 49.
         */
        fun numbers(numbers: List<SmsNumberRequest>?) = numbers(JsonField.ofNullable(numbers))

        /** Alias for calling [Builder.numbers] with `numbers.orElse(null)`. */
        fun numbers(numbers: Optional<List<SmsNumberRequest>>) = numbers(numbers.getOrNull())

        /**
         * Sets [Builder.numbers] to an arbitrary JSON value.
         *
         * You should usually call [Builder.numbers] with a well-typed `List<SmsNumberRequest>` value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun numbers(numbers: JsonField<List<SmsNumberRequest>>) =
            apply {
                this.numbers = numbers.map { it.toMutableList() }
            }

        /**
         * Adds a single [SmsNumberRequest] to [numbers].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addNumber(number: SmsNumberRequest) =
            apply {
                numbers = (numbers ?: JsonField.of(mutableListOf())).also {
                    checkKnown("numbers", it).add(number)
                }
            }

        /**
         * The sender's identity, where the caller chooses it rather than the carrier assigning it. Required
         * when number_type is ALPHANUMERIC; omit for carrier-assigned types and one is
         * provisioned.
         */
        fun senderValue(senderValue: String?) = senderValue(JsonField.ofNullable(senderValue))

        /** Alias for calling [Builder.senderValue] with `senderValue.orElse(null)`. */
        fun senderValue(senderValue: Optional<String>) = senderValue(senderValue.getOrNull())

        /**
         * Sets [Builder.senderValue] to an arbitrary JSON value.
         *
         * You should usually call [Builder.senderValue] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun senderValue(senderValue: JsonField<String>) =
            apply {
                this.senderValue = senderValue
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
         * Returns an immutable instance of [SenderProfileSms].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         *
         * ```java
         * .country()
         * .numberType()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): SenderProfileSms =
            SenderProfileSms(
              checkRequired(
                "country", country
              ),
              checkRequired(
                "numberType", numberType
              ),
              (areaCodes?: JsonMissing.of()).map { it.toImmutable() },
              (numbers?: JsonMissing.of()).map { it.toImmutable() },
              senderValue,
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
    fun validate(): SenderProfileSms =
        apply {
            if (validated) {
              return@apply
            }

            country()
            numberType().validate()
            areaCodes()
            numbers().ifPresent { it.forEach { it.validate() } }
            senderValue()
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
    internal fun validity(): Int = (if (country.asKnown().isPresent) 1 else 0) + (numberType.asKnown().getOrNull()?.validity() ?: 0) + (areaCodes.asKnown().getOrNull()?.size ?: 0) + (numbers.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) + (if (senderValue.asKnown().isPresent) 1 else 0)

    /**
     * Provisionable types: LOCAL, TEN_DLC (alias 10DLC) and ALPHANUMERIC, subject to country availability.
     * MOBILE, TOLL_FREE and SHORT_CODE return 422 on profile creation.
     */
    class NumberType @JsonCreator private constructor(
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

            @JvmField val TEN_DLC = of("TEN_DLC")

            @JvmField val _10_DLC = of("10DLC")

            @JvmField val LOCAL = of("LOCAL")

            @JvmField val ALPHANUMERIC = of("ALPHANUMERIC")

            @JvmStatic fun of(value: String) = NumberType(JsonField.of(value))
        }

        /** An enum containing [NumberType]'s known values. */
        enum class Known {
            TEN_DLC,
            _10_DLC,
            LOCAL,
            ALPHANUMERIC,
        }

        /**
         * An enum containing [NumberType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [NumberType] can contain an unknown value in a couple of cases:
         *
         * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
         *   an older version than the API, then the API may respond with new members that the SDK is unaware
         *   of.
         *
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            TEN_DLC,
            _10_DLC,
            LOCAL,
            ALPHANUMERIC,
            /** An enum member indicating that [NumberType] was instantiated with an unknown value. */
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
                TEN_DLC -> Value.TEN_DLC
                _10_DLC -> Value._10_DLC
                LOCAL -> Value.LOCAL
                ALPHANUMERIC -> Value.ALPHANUMERIC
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
                TEN_DLC -> Known.TEN_DLC
                _10_DLC -> Known._10_DLC
                LOCAL -> Known.LOCAL
                ALPHANUMERIC -> Known.ALPHANUMERIC
                else -> throw SentInvalidDataException("Unknown NumberType: $value")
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
        fun validate(): NumberType =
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

          return other is NumberType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is SenderProfileSms && country == other.country && numberType == other.numberType && areaCodes == other.areaCodes && numbers == other.numbers && senderValue == other.senderValue && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(country, numberType, areaCodes, numbers, senderValue, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "SenderProfileSms{country=$country, numberType=$numberType, areaCodes=$areaCodes, numbers=$numbers, senderValue=$senderValue, additionalProperties=$additionalProperties}"
}
