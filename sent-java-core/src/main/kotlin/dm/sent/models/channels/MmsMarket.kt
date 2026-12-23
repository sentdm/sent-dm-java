// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.channels

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import dm.sent.core.ExcludeMissing
import dm.sent.core.JsonField
import dm.sent.core.JsonMissing
import dm.sent.core.JsonValue
import dm.sent.errors.SentInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * One market the profile can send MMS in.
 *
 * Deliberately not ChannelMarketState: an MMS market carries no compliance of its own. It
 * is the same number, carrier and registration as the SMS market on it in that country — MMS files nothing
 * separately — so a compliance block here would always be null and would invite the question of
 * what an MMS market owes. It owes what the SMS market owes, reported there.
 */
class MmsMarket @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val country: JsonField<String>,
    private val numberType: JsonField<String>,
    private val senderValue: JsonField<String>,
    private val status: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("country") @ExcludeMissing country: JsonField<String> = JsonMissing.of(),
        @JsonProperty("number_type") @ExcludeMissing numberType: JsonField<String> = JsonMissing.of(),
        @JsonProperty("sender_value") @ExcludeMissing senderValue: JsonField<String> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<String> = JsonMissing.of()
    ) : this(
      country,
      numberType,
      senderValue,
      status,
      mutableMapOf(),
    )

    /**
     * ISO-3166 alpha-2 of the market.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun country(): Optional<String> = country.getOptional("country")

    /**
     * The sender type the market sends from, mirroring the SMS sender.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun numberType(): Optional<String> = numberType.getOptional("number_type")

    /**
     * The sending number. Null while the market is still being provisioned.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun senderValue(): Optional<String> = senderValue.getOptional("sender_value")

    /**
     * Where this market's MMS sender stands. Read-only.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun status(): Optional<String> = status.getOptional("status")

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
    fun _numberType(): JsonField<String> = numberType

    /**
     * Returns the raw JSON value of [senderValue].
     *
     * Unlike [senderValue], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sender_value")
    @ExcludeMissing
    fun _senderValue(): JsonField<String> = senderValue

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status")
    @ExcludeMissing
    fun _status(): JsonField<String> = status

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
      additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /** Returns a mutable builder for constructing an instance of [MmsMarket]. */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [MmsMarket]. */
    class Builder internal constructor() {

        private var country: JsonField<String> = JsonMissing.of()
        private var numberType: JsonField<String> = JsonMissing.of()
        private var senderValue: JsonField<String> = JsonMissing.of()
        private var status: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(mmsMarket: MmsMarket) =
            apply {
                country = mmsMarket.country
                numberType = mmsMarket.numberType
                senderValue = mmsMarket.senderValue
                status = mmsMarket.status
                additionalProperties = mmsMarket.additionalProperties.toMutableMap()
            }

        /** ISO-3166 alpha-2 of the market. */
        fun country(country: String?) = country(JsonField.ofNullable(country))

        /** Alias for calling [Builder.country] with `country.orElse(null)`. */
        fun country(country: Optional<String>) = country(country.getOrNull())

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

        /** The sender type the market sends from, mirroring the SMS sender. */
        fun numberType(numberType: String?) = numberType(JsonField.ofNullable(numberType))

        /** Alias for calling [Builder.numberType] with `numberType.orElse(null)`. */
        fun numberType(numberType: Optional<String>) = numberType(numberType.getOrNull())

        /**
         * Sets [Builder.numberType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.numberType] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun numberType(numberType: JsonField<String>) =
            apply {
                this.numberType = numberType
            }

        /** The sending number. Null while the market is still being provisioned. */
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

        /** Where this market's MMS sender stands. Read-only. */
        fun status(status: String?) = status(JsonField.ofNullable(status))

        /** Alias for calling [Builder.status] with `status.orElse(null)`. */
        fun status(status: Optional<String>) = status(status.getOrNull())

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun status(status: JsonField<String>) =
            apply {
                this.status = status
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
         * Returns an immutable instance of [MmsMarket].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): MmsMarket =
            MmsMarket(
              country,
              numberType,
              senderValue,
              status,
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
    fun validate(): MmsMarket =
        apply {
            if (validated) {
              return@apply
            }

            country()
            numberType()
            senderValue()
            status()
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
    internal fun validity(): Int = (if (country.asKnown().isPresent) 1 else 0) + (if (numberType.asKnown().isPresent) 1 else 0) + (if (senderValue.asKnown().isPresent) 1 else 0) + (if (status.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is MmsMarket && country == other.country && numberType == other.numberType && senderValue == other.senderValue && status == other.status && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(country, numberType, senderValue, status, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "MmsMarket{country=$country, numberType=$numberType, senderValue=$senderValue, status=$status, additionalProperties=$additionalProperties}"
}
