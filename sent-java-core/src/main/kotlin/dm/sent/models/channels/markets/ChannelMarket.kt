// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.channels.markets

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
import dm.sent.core.getOrThrow
import dm.sent.core.toImmutable
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.channels.markets.ChannelMarket
import dm.sent.models.channels.sms.SmsNumber
import dm.sent.models.channels.sms.SuppliedCompliance
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * One market the profile sends in on a channel — its sender, where that sender stands, and what the market wants.
 * Named for no one channel, as the routes it answers are not (/v3/channels/{channel}/{country}/{type}); SMS is
 * the channel with markets today.
 *
 * A profile may send in several: it is a tenant, not a market. Each carries its own status, because
 * a profile can be live in one country and mid-registration in another — and each carries what it still owes,
 * rather than that being reported in a separate array a caller has to join on.
 */
class ChannelMarket @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val compliance: JsonField<Compliance>,
    private val country: JsonField<String>,
    private val numberType: JsonField<String>,
    private val numbers: JsonField<List<SmsNumber>>,
    private val reason: JsonField<String>,
    private val reasonCode: JsonField<String>,
    private val status: JsonField<Status>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("compliance") @ExcludeMissing compliance: JsonField<Compliance> = JsonMissing.of(),
        @JsonProperty("country") @ExcludeMissing country: JsonField<String> = JsonMissing.of(),
        @JsonProperty("number_type") @ExcludeMissing numberType: JsonField<String> = JsonMissing.of(),
        @JsonProperty("numbers") @ExcludeMissing numbers: JsonField<List<SmsNumber>> = JsonMissing.of(),
        @JsonProperty("reason") @ExcludeMissing reason: JsonField<String> = JsonMissing.of(),
        @JsonProperty("reason_code") @ExcludeMissing reasonCode: JsonField<String> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of()
    ) : this(
      compliance,
      country,
      numberType,
      numbers,
      reason,
      reasonCode,
      status,
      mutableMapOf(),
    )

    /**
     * Channel reads, including lists, can include this market's identity and documents.
     * Sender profile responses put compliance at the profile root and leave this field unset.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun compliance(): Optional<Compliance> = compliance.getOptional("compliance")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun country(): Optional<String> = country.getOptional("country")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun numberType(): Optional<String> = numberType.getOptional("number_type")

    /**
     * Every number this market holds or is still owed, each with its area code and its own status
     * (ACTIVE once it can send, PROVISIONING while it is still to be assigned, INACTIVE once
     * it could send and no longer can). One entry for a
     * market holding one number. US 10DLC numbers are assigned when the campaign is approved, so they read as
     * owed until then. Read-only.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun numbers(): Optional<List<SmsNumber>> = numbers.getOptional("numbers")

    /**
     * A sentence for reason_code: this market's own explanation, naming what is outstanding where that
     * is you. Omitted while ACTIVE.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun reason(): Optional<String> = reason.getOptional("reason")

    /**
     * Why the market is not ACTIVE, as a stable code: an ErrorCodes CHANNEL_xxx value such
     * as CHANNEL_001 (something you owe) or CHANNEL_009 (under review). Switch on this rather than
     * on reason. Omitted while ACTIVE. Read-only; when nothing more specific is known it is the
     * generic reason for the status.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun reasonCode(): Optional<String> = reasonCode.getOptional("reason_code")

    /**
     * Where this market's sender stands, in terms of who is holding it up — PROVISIONING,
     * ACTION_NEEDED, PENDING_REVIEW, ACTIVE or INACTIVE. Read-only.
     *
     * Resolved rather than reported raw: a live sender reads ACTIVE whatever it still owes, a
     * market with outstanding requirements or an open resubmission request reads ACTION_NEEDED, and a
     * market that registers with a regime reads PENDING_REVIEW once its brand exists — filing to The
     * Campaign Registry is ours to do and need not have happened yet, so a dedicated brand created through
     * this API reads PENDING_REVIEW from the moment it is stored.
     *
     * Describes whether the market can send, not each number: a market holding several numbers reads
     * ACTIVE as soon as one of them is, whatever the others are doing. Each number's own status is in
     * numbers.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun status(): Optional<Status> = status.getOptional("status")

    /**
     * Returns the raw JSON value of [compliance].
     *
     * Unlike [compliance], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("compliance")
    @ExcludeMissing
    fun _compliance(): JsonField<Compliance> = compliance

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
     * Returns the raw JSON value of [numbers].
     *
     * Unlike [numbers], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("numbers")
    @ExcludeMissing
    fun _numbers(): JsonField<List<SmsNumber>> = numbers

    /**
     * Returns the raw JSON value of [reason].
     *
     * Unlike [reason], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reason")
    @ExcludeMissing
    fun _reason(): JsonField<String> = reason

    /**
     * Returns the raw JSON value of [reasonCode].
     *
     * Unlike [reasonCode], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reason_code")
    @ExcludeMissing
    fun _reasonCode(): JsonField<String> = reasonCode

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status")
    @ExcludeMissing
    fun _status(): JsonField<Status> = status

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
      additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /** Returns a mutable builder for constructing an instance of [ChannelMarket]. */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [ChannelMarket]. */
    class Builder internal constructor() {

        private var compliance: JsonField<Compliance> = JsonMissing.of()
        private var country: JsonField<String> = JsonMissing.of()
        private var numberType: JsonField<String> = JsonMissing.of()
        private var numbers: JsonField<MutableList<SmsNumber>>? = null
        private var reason: JsonField<String> = JsonMissing.of()
        private var reasonCode: JsonField<String> = JsonMissing.of()
        private var status: JsonField<Status> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(channelMarket: ChannelMarket) =
            apply {
                compliance = channelMarket.compliance
                country = channelMarket.country
                numberType = channelMarket.numberType
                numbers = channelMarket.numbers.map { it.toMutableList() }
                reason = channelMarket.reason
                reasonCode = channelMarket.reasonCode
                status = channelMarket.status
                additionalProperties = channelMarket.additionalProperties.toMutableMap()
            }

        /**
         * Channel reads, including lists, can include this market's identity and documents.
         * Sender profile responses put compliance at the profile root and leave this field unset.
         */
        fun compliance(compliance: Compliance?) = compliance(JsonField.ofNullable(compliance))

        /** Alias for calling [Builder.compliance] with `compliance.orElse(null)`. */
        fun compliance(compliance: Optional<Compliance>) = compliance(compliance.getOrNull())

        /**
         * Sets [Builder.compliance] to an arbitrary JSON value.
         *
         * You should usually call [Builder.compliance] with a well-typed [Compliance] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun compliance(compliance: JsonField<Compliance>) =
            apply {
                this.compliance = compliance
            }

        /** Alias for calling [compliance] with `Compliance.ofSupplied(supplied)`. */
        fun compliance(supplied: SuppliedCompliance) = compliance(Compliance.ofSupplied(supplied))

        /** Alias for calling [compliance] with `Compliance.ofJsonValue(jsonValue)`. */
        fun compliance(jsonValue: JsonValue) = compliance(Compliance.ofJsonValue(jsonValue))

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

        /**
         * Every number this market holds or is still owed, each with its area code and its own status
         * (ACTIVE once it can send, PROVISIONING while it is still to be assigned, INACTIVE once
         * it could send and no longer can). One entry for a
         * market holding one number. US 10DLC numbers are assigned when the campaign is approved, so they read as
         * owed until then. Read-only.
         */
        fun numbers(numbers: List<SmsNumber>) = numbers(JsonField.of(numbers))

        /**
         * Sets [Builder.numbers] to an arbitrary JSON value.
         *
         * You should usually call [Builder.numbers] with a well-typed `List<SmsNumber>` value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun numbers(numbers: JsonField<List<SmsNumber>>) =
            apply {
                this.numbers = numbers.map { it.toMutableList() }
            }

        /**
         * Adds a single [SmsNumber] to [numbers].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addNumber(number: SmsNumber) =
            apply {
                numbers = (numbers ?: JsonField.of(mutableListOf())).also {
                    checkKnown("numbers", it).add(number)
                }
            }

        /**
         * A sentence for reason_code: this market's own explanation, naming what is outstanding where that
         * is you. Omitted while ACTIVE.
         */
        fun reason(reason: String?) = reason(JsonField.ofNullable(reason))

        /** Alias for calling [Builder.reason] with `reason.orElse(null)`. */
        fun reason(reason: Optional<String>) = reason(reason.getOrNull())

        /**
         * Sets [Builder.reason] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reason] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun reason(reason: JsonField<String>) =
            apply {
                this.reason = reason
            }

        /**
         * Why the market is not ACTIVE, as a stable code: an ErrorCodes CHANNEL_xxx value such
         * as CHANNEL_001 (something you owe) or CHANNEL_009 (under review). Switch on this rather than
         * on reason. Omitted while ACTIVE. Read-only; when nothing more specific is known it is the
         * generic reason for the status.
         */
        fun reasonCode(reasonCode: String?) = reasonCode(JsonField.ofNullable(reasonCode))

        /** Alias for calling [Builder.reasonCode] with `reasonCode.orElse(null)`. */
        fun reasonCode(reasonCode: Optional<String>) = reasonCode(reasonCode.getOrNull())

        /**
         * Sets [Builder.reasonCode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reasonCode] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun reasonCode(reasonCode: JsonField<String>) =
            apply {
                this.reasonCode = reasonCode
            }

        /**
         * Where this market's sender stands, in terms of who is holding it up — PROVISIONING,
         * ACTION_NEEDED, PENDING_REVIEW, ACTIVE or INACTIVE. Read-only.
         *
         * Resolved rather than reported raw: a live sender reads ACTIVE whatever it still owes, a
         * market with outstanding requirements or an open resubmission request reads ACTION_NEEDED, and a
         * market that registers with a regime reads PENDING_REVIEW once its brand exists — filing to The
         * Campaign Registry is ours to do and need not have happened yet, so a dedicated brand created through
         * this API reads PENDING_REVIEW from the moment it is stored.
         *
         * Describes whether the market can send, not each number: a market holding several numbers reads
         * ACTIVE as soon as one of them is, whatever the others are doing. Each number's own status is in
         * numbers.
         */
        fun status(status: Status?) = status(JsonField.ofNullable(status))

        /** Alias for calling [Builder.status] with `status.orElse(null)`. */
        fun status(status: Optional<Status>) = status(status.getOrNull())

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [Status] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun status(status: JsonField<Status>) =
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
         * Returns an immutable instance of [ChannelMarket].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ChannelMarket =
            ChannelMarket(
              compliance,
              country,
              numberType,
              (numbers?: JsonMissing.of()).map { it.toImmutable() },
              reason,
              reasonCode,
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
    fun validate(): ChannelMarket =
        apply {
            if (validated) {
              return@apply
            }

            compliance().ifPresent { it.validate() }
            country()
            numberType()
            numbers().ifPresent { it.forEach { it.validate() } }
            reason()
            reasonCode()
            status().ifPresent { it.validate() }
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
    internal fun validity(): Int = (compliance.asKnown().getOrNull()?.validity() ?: 0) + (if (country.asKnown().isPresent) 1 else 0) + (if (numberType.asKnown().isPresent) 1 else 0) + (numbers.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) + (if (reason.asKnown().isPresent) 1 else 0) + (if (reasonCode.asKnown().isPresent) 1 else 0) + (status.asKnown().getOrNull()?.validity() ?: 0)

    /**
     * Channel reads, including lists, can include this market's identity and documents.
     * Sender profile responses put compliance at the profile root and leave this field unset.
     */
    @JsonDeserialize(using = Compliance.Deserializer::class)
    @JsonSerialize(using = Compliance.Serializer::class)
    class Compliance private constructor(
        private val supplied: SuppliedCompliance? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /**
         * What a market has been given: the identity it registers under, its programme, and any documents attached.
         *
         * What it does not carry is what the market asks for. That is the subject of
         * GET /v3/compliance/requirements, and it is the same answer for every caller — a description of what
         * a compliance regime wants, not a record of one customer's progress through it. It was reported here as
         * well for a while, which put the same array in six response shapes and left a caller deciding which of two
         * sources to believe.
         *
         * Present on a list read for markets that register (carrying brand and campaign), but with
         * documents absent — documents are not fetched for a list, because a catalog lookup and a document
         * read per market would multiply across a page. Absent documents is distinct from an empty list:
         * absent says they were not fetched; empty says the market has been given none. The parent object is null
         * only when the market registers with nobody and compliance was not computed — nothing to show at all.
         */
        fun supplied(): Optional<SuppliedCompliance> = Optional.ofNullable(supplied)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isSupplied(): Boolean = supplied != null

        fun isJsonValue(): Boolean = jsonValue != null

        /**
         * What a market has been given: the identity it registers under, its programme, and any documents attached.
         *
         * What it does not carry is what the market asks for. That is the subject of
         * GET /v3/compliance/requirements, and it is the same answer for every caller — a description of what
         * a compliance regime wants, not a record of one customer's progress through it. It was reported here as
         * well for a while, which put the same array in six response shapes and left a caller deciding which of two
         * sources to believe.
         *
         * Present on a list read for markets that register (carrying brand and campaign), but with
         * documents absent — documents are not fetched for a list, because a catalog lookup and a document
         * read per market would multiply across a page. Absent documents is distinct from an empty list:
         * absent says they were not fetched; empty says the market has been given none. The parent object is null
         * only when the market registers with nobody and compliance was not computed — nothing to show at all.
         */
        fun asSupplied(): SuppliedCompliance = supplied.getOrThrow("supplied")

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
         * Optional<String> result = compliance.accept(new Compliance.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitSupplied(SuppliedCompliance supplied) {
         *         return Optional.of(supplied.toString());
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
                supplied != null -> visitor.visitSupplied(supplied)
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
        fun validate(): Compliance =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitSupplied(supplied: SuppliedCompliance) {
                      supplied.validate()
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
                override fun visitSupplied(supplied: SuppliedCompliance) = supplied.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Compliance && supplied == other.supplied && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(supplied, jsonValue)

        override fun toString(): String =
            when {
                supplied != null -> "Compliance{supplied=$supplied}"
                jsonValue != null -> "Compliance{jsonValue=$jsonValue}"
                _json != null -> "Compliance{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Compliance")
            }

        companion object {

            /**
             * What a market has been given: the identity it registers under, its programme, and any documents attached.
             *
             * What it does not carry is what the market asks for. That is the subject of
             * GET /v3/compliance/requirements, and it is the same answer for every caller — a description of what
             * a compliance regime wants, not a record of one customer's progress through it. It was reported here as
             * well for a while, which put the same array in six response shapes and left a caller deciding which of two
             * sources to believe.
             *
             * Present on a list read for markets that register (carrying brand and campaign), but with
             * documents absent — documents are not fetched for a list, because a catalog lookup and a document
             * read per market would multiply across a page. Absent documents is distinct from an empty list:
             * absent says they were not fetched; empty says the market has been given none. The parent object is null
             * only when the market registers with nobody and compliance was not computed — nothing to show at all.
             */
            @JvmStatic
            fun ofSupplied(supplied: SuppliedCompliance) = Compliance(supplied = supplied)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Compliance(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Compliance] to a value of type [T]. */
        interface Visitor<out T> {

            /**
             * What a market has been given: the identity it registers under, its programme, and any documents attached.
             *
             * What it does not carry is what the market asks for. That is the subject of
             * GET /v3/compliance/requirements, and it is the same answer for every caller — a description of what
             * a compliance regime wants, not a record of one customer's progress through it. It was reported here as
             * well for a while, which put the same array in six response shapes and left a caller deciding which of two
             * sources to believe.
             *
             * Present on a list read for markets that register (carrying brand and campaign), but with
             * documents absent — documents are not fetched for a list, because a catalog lookup and a document
             * read per market would multiply across a page. Absent documents is distinct from an empty list:
             * absent says they were not fetched; empty says the market has been given none. The parent object is null
             * only when the market registers with nobody and compliance was not computed — nothing to show at all.
             */
            fun visitSupplied(supplied: SuppliedCompliance): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Compliance] to a value of type [T].
             *
             * An instance of [Compliance] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Compliance: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Compliance>(Compliance::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Compliance {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<SuppliedCompliance>())
                          ?.let {
                              Compliance(supplied = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Compliance(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Compliance(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Compliance>(Compliance::class) {

            override fun serialize(value: Compliance, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.supplied != null -> generator.writeObject(value.supplied)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Compliance")
              }
            }
        }
    }

    /**
     * Where this market's sender stands, in terms of who is holding it up — PROVISIONING,
     * ACTION_NEEDED, PENDING_REVIEW, ACTIVE or INACTIVE. Read-only.
     *
     * Resolved rather than reported raw: a live sender reads ACTIVE whatever it still owes, a
     * market with outstanding requirements or an open resubmission request reads ACTION_NEEDED, and a
     * market that registers with a regime reads PENDING_REVIEW once its brand exists — filing to The
     * Campaign Registry is ours to do and need not have happened yet, so a dedicated brand created through
     * this API reads PENDING_REVIEW from the moment it is stored.
     *
     * Describes whether the market can send, not each number: a market holding several numbers reads
     * ACTIVE as soon as one of them is, whatever the others are doing. Each number's own status is in
     * numbers.
     */
    class Status @JsonCreator private constructor(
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

            /** We are working on it and there is nothing for you to do — a number is being procured, or a registration is being assembled. Minutes to hours. */
            @JvmField val PROVISIONING = of("PROVISIONING")

            /** **Waiting on you.** Something the market asks for has not been supplied, a regulator rejected what was, or we have asked you to correct and resubmit your identity data. Nothing progresses until you act. For an SMS market, `GET /v3/channels/sms/{country}/{type}` names what it wants and `PATCH` on the same path supplies it — compliance values, documents and numbers alike. */
            @JvmField val ACTION_NEEDED = of("ACTION_NEEDED")

            /** With a regulator or carrier — filed, or assembled and queued for us to file — and their answer is what moves it, to `ACTIVE` or back to `ACTION_NEEDED`. Nothing on your side changes it. Days for SMS, weeks for RCS. */
            @JvmField val PENDING_REVIEW = of("PENDING_REVIEW")

            /** Can carry traffic now. A channel a sender profile runs on its organization's reads `ACTIVE` too — it sends, which is what the field is about. */
            @JvmField val ACTIVE = of("ACTIVE")

            /** **It had a working sender and no longer does** — the number was released, or the campaign it carried lapsed. Distinct from `PROVISIONING`, which means it has never sent yet: the same absence of a sender, opposite news. Sends will fail until it returns to `ACTIVE`. */
            @JvmField val INACTIVE = of("INACTIVE")

            @JvmStatic fun of(value: String) = Status(JsonField.of(value))
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            /** We are working on it and there is nothing for you to do — a number is being procured, or a registration is being assembled. Minutes to hours. */
            PROVISIONING,
            /** **Waiting on you.** Something the market asks for has not been supplied, a regulator rejected what was, or we have asked you to correct and resubmit your identity data. Nothing progresses until you act. For an SMS market, `GET /v3/channels/sms/{country}/{type}` names what it wants and `PATCH` on the same path supplies it — compliance values, documents and numbers alike. */
            ACTION_NEEDED,
            /** With a regulator or carrier — filed, or assembled and queued for us to file — and their answer is what moves it, to `ACTIVE` or back to `ACTION_NEEDED`. Nothing on your side changes it. Days for SMS, weeks for RCS. */
            PENDING_REVIEW,
            /** Can carry traffic now. A channel a sender profile runs on its organization's reads `ACTIVE` too — it sends, which is what the field is about. */
            ACTIVE,
            /** **It had a working sender and no longer does** — the number was released, or the campaign it carried lapsed. Distinct from `PROVISIONING`, which means it has never sent yet: the same absence of a sender, opposite news. Sends will fail until it returns to `ACTIVE`. */
            INACTIVE,
        }

        /**
         * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Status] can contain an unknown value in a couple of cases:
         *
         * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
         *   an older version than the API, then the API may respond with new members that the SDK is unaware
         *   of.
         *
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            /** We are working on it and there is nothing for you to do — a number is being procured, or a registration is being assembled. Minutes to hours. */
            PROVISIONING,
            /** **Waiting on you.** Something the market asks for has not been supplied, a regulator rejected what was, or we have asked you to correct and resubmit your identity data. Nothing progresses until you act. For an SMS market, `GET /v3/channels/sms/{country}/{type}` names what it wants and `PATCH` on the same path supplies it — compliance values, documents and numbers alike. */
            ACTION_NEEDED,
            /** With a regulator or carrier — filed, or assembled and queued for us to file — and their answer is what moves it, to `ACTIVE` or back to `ACTION_NEEDED`. Nothing on your side changes it. Days for SMS, weeks for RCS. */
            PENDING_REVIEW,
            /** Can carry traffic now. A channel a sender profile runs on its organization's reads `ACTIVE` too — it sends, which is what the field is about. */
            ACTIVE,
            /** **It had a working sender and no longer does** — the number was released, or the campaign it carried lapsed. Distinct from `PROVISIONING`, which means it has never sent yet: the same absence of a sender, opposite news. Sends will fail until it returns to `ACTIVE`. */
            INACTIVE,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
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
                PROVISIONING -> Value.PROVISIONING
                ACTION_NEEDED -> Value.ACTION_NEEDED
                PENDING_REVIEW -> Value.PENDING_REVIEW
                ACTIVE -> Value.ACTIVE
                INACTIVE -> Value.INACTIVE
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
                PROVISIONING -> Known.PROVISIONING
                ACTION_NEEDED -> Known.ACTION_NEEDED
                PENDING_REVIEW -> Known.PENDING_REVIEW
                ACTIVE -> Known.ACTIVE
                INACTIVE -> Known.INACTIVE
                else -> throw SentInvalidDataException("Unknown Status: $value")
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
        fun validate(): Status =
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

          return other is Status && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is ChannelMarket && compliance == other.compliance && country == other.country && numberType == other.numberType && numbers == other.numbers && reason == other.reason && reasonCode == other.reasonCode && status == other.status && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(compliance, country, numberType, numbers, reason, reasonCode, status, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "ChannelMarket{compliance=$compliance, country=$country, numberType=$numberType, numbers=$numbers, reason=$reason, reasonCode=$reasonCode, status=$status, additionalProperties=$additionalProperties}"
}
