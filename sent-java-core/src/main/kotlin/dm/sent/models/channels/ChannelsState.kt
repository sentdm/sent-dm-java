// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.channels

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
import dm.sent.core.checkKnown
import dm.sent.core.getOrThrow
import dm.sent.core.toImmutable
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.channels.ChannelsState
import dm.sent.models.channels.MmsMarket
import dm.sent.models.channels.markets.ChannelMarket
import dm.sent.models.channels.rcs.RcsAgent
import dm.sent.models.channels.voice.VoiceNumber
import dm.sent.models.channels.whatsapp.WhatsappChannel
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * The channels a profile sends on. SMS is a list because a profile can send in several markets; WhatsApp
 * and RCS are single, because a profile has one business account and one agent.
 */
class ChannelsState @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val customerId: JsonField<String>,
    private val mms: JsonField<List<MmsMarket>>,
    private val rcs: JsonField<Rcs>,
    private val sms: JsonField<List<ChannelMarket>>,
    private val voice: JsonField<List<VoiceNumber>>,
    private val whatsapp: JsonField<Whatsapp>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("customer_id") @ExcludeMissing customerId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("mms") @ExcludeMissing mms: JsonField<List<MmsMarket>> = JsonMissing.of(),
        @JsonProperty("rcs") @ExcludeMissing rcs: JsonField<Rcs> = JsonMissing.of(),
        @JsonProperty("sms") @ExcludeMissing sms: JsonField<List<ChannelMarket>> = JsonMissing.of(),
        @JsonProperty("voice") @ExcludeMissing voice: JsonField<List<VoiceNumber>> = JsonMissing.of(),
        @JsonProperty("whatsapp") @ExcludeMissing whatsapp: JsonField<Whatsapp> = JsonMissing.of()
    ) : this(
      customerId,
      mms,
      rcs,
      sms,
      voice,
      whatsapp,
      mutableMapOf(),
    )

    /**
     * Which customer these channels belong to — the key's own, or the profile named in x-profile-id.
     *
     * Same reason the brand carries one: as the response to /v3/channels there is no other id in
     * the document, and under x-profile-id this is the profile the call resolved to rather than the
     * caller. Absent when nested inside a sender profile, whose own id already says whose they are.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun customerId(): Optional<String> = customerId.getOptional("customer_id")

    /**
     * One entry per MMS sender. Several senders can share a country. Empty when none.
     *
     * Appears alongside sms rather than replacing an entry in it: the two are separate senders
     * on the same number and a caller needs to see both — a market can be live for SMS while its MMS row is
     * still provisioning, or MMS-incapable entirely because the market's sender-type SKU does not carry
     * it.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun mms(): Optional<List<MmsMarket>> = mms.getOptional("mms")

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
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun rcs(): Optional<Rcs> = rcs.getOptional("rcs")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun sms(): Optional<List<ChannelMarket>> = sms.getOptional("sms")

    /**
     * The numbers this profile carries phone calls on, one entry per number, or empty when none. Voice is
     * per number like an SMS market is per country: each number is its own channel row, turned on and off
     * on its own, and one of them is the line app-originated calls fall back to.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun voice(): Optional<List<VoiceNumber>> = voice.getOptional("voice")

    /**
     * Local WhatsApp status. An active row is ACTIVE. Otherwise, a missing account or
     *             phone number ID means ACTION_NEEDED, and having both means PROVISIONING.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun whatsapp(): Optional<Whatsapp> = whatsapp.getOptional("whatsapp")

    /**
     * Returns the raw JSON value of [customerId].
     *
     * Unlike [customerId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("customer_id")
    @ExcludeMissing
    fun _customerId(): JsonField<String> = customerId

    /**
     * Returns the raw JSON value of [mms].
     *
     * Unlike [mms], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("mms")
    @ExcludeMissing
    fun _mms(): JsonField<List<MmsMarket>> = mms

    /**
     * Returns the raw JSON value of [rcs].
     *
     * Unlike [rcs], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("rcs")
    @ExcludeMissing
    fun _rcs(): JsonField<Rcs> = rcs

    /**
     * Returns the raw JSON value of [sms].
     *
     * Unlike [sms], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sms")
    @ExcludeMissing
    fun _sms(): JsonField<List<ChannelMarket>> = sms

    /**
     * Returns the raw JSON value of [voice].
     *
     * Unlike [voice], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("voice")
    @ExcludeMissing
    fun _voice(): JsonField<List<VoiceNumber>> = voice

    /**
     * Returns the raw JSON value of [whatsapp].
     *
     * Unlike [whatsapp], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("whatsapp")
    @ExcludeMissing
    fun _whatsapp(): JsonField<Whatsapp> = whatsapp

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
      additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /** Returns a mutable builder for constructing an instance of [ChannelsState]. */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [ChannelsState]. */
    class Builder internal constructor() {

        private var customerId: JsonField<String> = JsonMissing.of()
        private var mms: JsonField<MutableList<MmsMarket>>? = null
        private var rcs: JsonField<Rcs> = JsonMissing.of()
        private var sms: JsonField<MutableList<ChannelMarket>>? = null
        private var voice: JsonField<MutableList<VoiceNumber>>? = null
        private var whatsapp: JsonField<Whatsapp> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(channelsState: ChannelsState) =
            apply {
                customerId = channelsState.customerId
                mms = channelsState.mms.map { it.toMutableList() }
                rcs = channelsState.rcs
                sms = channelsState.sms.map { it.toMutableList() }
                voice = channelsState.voice.map { it.toMutableList() }
                whatsapp = channelsState.whatsapp
                additionalProperties = channelsState.additionalProperties.toMutableMap()
            }

        /**
         * Which customer these channels belong to — the key's own, or the profile named in x-profile-id.
         *
         * Same reason the brand carries one: as the response to /v3/channels there is no other id in
         * the document, and under x-profile-id this is the profile the call resolved to rather than the
         * caller. Absent when nested inside a sender profile, whose own id already says whose they are.
         */
        fun customerId(customerId: String?) = customerId(JsonField.ofNullable(customerId))

        /** Alias for calling [Builder.customerId] with `customerId.orElse(null)`. */
        fun customerId(customerId: Optional<String>) = customerId(customerId.getOrNull())

        /**
         * Sets [Builder.customerId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.customerId] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun customerId(customerId: JsonField<String>) =
            apply {
                this.customerId = customerId
            }

        /**
         * One entry per MMS sender. Several senders can share a country. Empty when none.
         *
         * Appears alongside sms rather than replacing an entry in it: the two are separate senders
         * on the same number and a caller needs to see both — a market can be live for SMS while its MMS row is
         * still provisioning, or MMS-incapable entirely because the market's sender-type SKU does not carry
         * it.
         */
        fun mms(mms: List<MmsMarket>) = mms(JsonField.of(mms))

        /**
         * Sets [Builder.mms] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mms] with a well-typed `List<MmsMarket>` value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun mms(mms: JsonField<List<MmsMarket>>) =
            apply {
                this.mms = mms.map { it.toMutableList() }
            }

        /**
         * Adds a single [MmsMarket] to [mms].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addMm(mm: MmsMarket) =
            apply {
                mms = (mms ?: JsonField.of(mutableListOf())).also {
                    checkKnown("mms", it).add(mm)
                }
            }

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
        fun rcs(rcs: Rcs?) = rcs(JsonField.ofNullable(rcs))

        /** Alias for calling [Builder.rcs] with `rcs.orElse(null)`. */
        fun rcs(rcs: Optional<Rcs>) = rcs(rcs.getOrNull())

        /**
         * Sets [Builder.rcs] to an arbitrary JSON value.
         *
         * You should usually call [Builder.rcs] with a well-typed [Rcs] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun rcs(rcs: JsonField<Rcs>) =
            apply {
                this.rcs = rcs
            }

        /** Alias for calling [rcs] with `Rcs.ofAgent(agent)`. */
        fun rcs(agent: RcsAgent) = rcs(Rcs.ofAgent(agent))

        /** Alias for calling [rcs] with `Rcs.ofJsonValue(jsonValue)`. */
        fun rcs(jsonValue: JsonValue) = rcs(Rcs.ofJsonValue(jsonValue))

        fun sms(sms: List<ChannelMarket>) = sms(JsonField.of(sms))

        /**
         * Sets [Builder.sms] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sms] with a well-typed `List<ChannelMarket>` value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sms(sms: JsonField<List<ChannelMarket>>) =
            apply {
                this.sms = sms.map { it.toMutableList() }
            }

        /**
         * Adds a single [ChannelMarket] to [Builder.sms].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSms(sms: ChannelMarket) =
            apply {
                this.sms = (this.sms ?: JsonField.of(mutableListOf())).also {
                    checkKnown("sms", it).add(sms)
                }
            }

        /**
         * The numbers this profile carries phone calls on, one entry per number, or empty when none. Voice is
         * per number like an SMS market is per country: each number is its own channel row, turned on and off
         * on its own, and one of them is the line app-originated calls fall back to.
         */
        fun voice(voice: List<VoiceNumber>) = voice(JsonField.of(voice))

        /**
         * Sets [Builder.voice] to an arbitrary JSON value.
         *
         * You should usually call [Builder.voice] with a well-typed `List<VoiceNumber>` value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun voice(voice: JsonField<List<VoiceNumber>>) =
            apply {
                this.voice = voice.map { it.toMutableList() }
            }

        /**
         * Adds a single [VoiceNumber] to [Builder.voice].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addVoice(voice: VoiceNumber) =
            apply {
                this.voice = (this.voice ?: JsonField.of(mutableListOf())).also {
                    checkKnown("voice", it).add(voice)
                }
            }

        /**
         * Local WhatsApp status. An active row is ACTIVE. Otherwise, a missing account or
         *             phone number ID means ACTION_NEEDED, and having both means PROVISIONING.
         */
        fun whatsapp(whatsapp: Whatsapp?) = whatsapp(JsonField.ofNullable(whatsapp))

        /** Alias for calling [Builder.whatsapp] with `whatsapp.orElse(null)`. */
        fun whatsapp(whatsapp: Optional<Whatsapp>) = whatsapp(whatsapp.getOrNull())

        /**
         * Sets [Builder.whatsapp] to an arbitrary JSON value.
         *
         * You should usually call [Builder.whatsapp] with a well-typed [Whatsapp] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun whatsapp(whatsapp: JsonField<Whatsapp>) =
            apply {
                this.whatsapp = whatsapp
            }

        /** Alias for calling [whatsapp] with `Whatsapp.ofChannel(channel)`. */
        fun whatsapp(channel: WhatsappChannel) = whatsapp(Whatsapp.ofChannel(channel))

        /** Alias for calling [whatsapp] with `Whatsapp.ofJsonValue(jsonValue)`. */
        fun whatsapp(jsonValue: JsonValue) = whatsapp(Whatsapp.ofJsonValue(jsonValue))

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
         * Returns an immutable instance of [ChannelsState].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ChannelsState =
            ChannelsState(
              customerId,
              (mms?: JsonMissing.of()).map { it.toImmutable() },
              rcs,
              (sms?: JsonMissing.of()).map { it.toImmutable() },
              (voice?: JsonMissing.of()).map { it.toImmutable() },
              whatsapp,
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
    fun validate(): ChannelsState =
        apply {
            if (validated) {
              return@apply
            }

            customerId()
            mms().ifPresent { it.forEach { it.validate() } }
            rcs().ifPresent { it.validate() }
            sms().ifPresent { it.forEach { it.validate() } }
            voice().ifPresent { it.forEach { it.validate() } }
            whatsapp().ifPresent { it.validate() }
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
    internal fun validity(): Int = (if (customerId.asKnown().isPresent) 1 else 0) + (mms.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) + (rcs.asKnown().getOrNull()?.validity() ?: 0) + (sms.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) + (voice.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) + (whatsapp.asKnown().getOrNull()?.validity() ?: 0)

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
    @JsonDeserialize(using = Rcs.Deserializer::class)
    @JsonSerialize(using = Rcs.Serializer::class)
    class Rcs private constructor(
        private val agent: RcsAgent? = null,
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
        fun agent(): Optional<RcsAgent> = Optional.ofNullable(agent)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isAgent(): Boolean = agent != null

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
        fun asAgent(): RcsAgent = agent.getOrThrow("agent")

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
         * Optional<String> result = rcs.accept(new Rcs.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitAgent(RcsAgent agent) {
         *         return Optional.of(agent.toString());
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
                agent != null -> visitor.visitAgent(agent)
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
        fun validate(): Rcs =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitAgent(agent: RcsAgent) {
                      agent.validate()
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
                override fun visitAgent(agent: RcsAgent) = agent.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Rcs && agent == other.agent && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(agent, jsonValue)

        override fun toString(): String =
            when {
                agent != null -> "Rcs{agent=$agent}"
                jsonValue != null -> "Rcs{jsonValue=$jsonValue}"
                _json != null -> "Rcs{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Rcs")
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
            fun ofAgent(agent: RcsAgent) = Rcs(agent = agent)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Rcs(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Rcs] to a value of type [T]. */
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
            fun visitAgent(agent: RcsAgent): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Rcs] to a value of type [T].
             *
             * An instance of [Rcs] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Rcs: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Rcs>(Rcs::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Rcs {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<RcsAgent>())
                          ?.let {
                              Rcs(agent = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Rcs(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Rcs(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Rcs>(Rcs::class) {

            override fun serialize(value: Rcs, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.agent != null -> generator.writeObject(value.agent)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Rcs")
              }
            }
        }
    }

    /**
     * Local WhatsApp status. An active row is ACTIVE. Otherwise, a missing account or
     *             phone number ID means ACTION_NEEDED, and having both means PROVISIONING.
     */
    @JsonDeserialize(using = Whatsapp.Deserializer::class)
    @JsonSerialize(using = Whatsapp.Serializer::class)
    class Whatsapp private constructor(
        private val channel: WhatsappChannel? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /**
         * Local WhatsApp status. An active row is ACTIVE. Otherwise, a missing account or
         *             phone number ID means ACTION_NEEDED, and having both means PROVISIONING.
         */
        fun channel(): Optional<WhatsappChannel> = Optional.ofNullable(channel)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isChannel(): Boolean = channel != null

        fun isJsonValue(): Boolean = jsonValue != null

        /**
         * Local WhatsApp status. An active row is ACTIVE. Otherwise, a missing account or
         *             phone number ID means ACTION_NEEDED, and having both means PROVISIONING.
         */
        fun asChannel(): WhatsappChannel = channel.getOrThrow("channel")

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
         * Optional<String> result = whatsapp.accept(new Whatsapp.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitChannel(WhatsappChannel channel) {
         *         return Optional.of(channel.toString());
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
                channel != null -> visitor.visitChannel(channel)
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
        fun validate(): Whatsapp =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitChannel(channel: WhatsappChannel) {
                      channel.validate()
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
                override fun visitChannel(channel: WhatsappChannel) = channel.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Whatsapp && channel == other.channel && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(channel, jsonValue)

        override fun toString(): String =
            when {
                channel != null -> "Whatsapp{channel=$channel}"
                jsonValue != null -> "Whatsapp{jsonValue=$jsonValue}"
                _json != null -> "Whatsapp{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Whatsapp")
            }

        companion object {

            /**
             * Local WhatsApp status. An active row is ACTIVE. Otherwise, a missing account or
             *             phone number ID means ACTION_NEEDED, and having both means PROVISIONING.
             */
            @JvmStatic
            fun ofChannel(channel: WhatsappChannel) = Whatsapp(channel = channel)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Whatsapp(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Whatsapp] to a value of type [T]. */
        interface Visitor<out T> {

            /**
             * Local WhatsApp status. An active row is ACTIVE. Otherwise, a missing account or
             *             phone number ID means ACTION_NEEDED, and having both means PROVISIONING.
             */
            fun visitChannel(channel: WhatsappChannel): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Whatsapp] to a value of type [T].
             *
             * An instance of [Whatsapp] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Whatsapp: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Whatsapp>(Whatsapp::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Whatsapp {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<WhatsappChannel>())
                          ?.let {
                              Whatsapp(channel = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Whatsapp(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Whatsapp(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Whatsapp>(Whatsapp::class) {

            override fun serialize(value: Whatsapp, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.channel != null -> generator.writeObject(value.channel)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Whatsapp")
              }
            }
        }
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is ChannelsState && customerId == other.customerId && mms == other.mms && rcs == other.rcs && sms == other.sms && voice == other.voice && whatsapp == other.whatsapp && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(customerId, mms, rcs, sms, voice, whatsapp, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "ChannelsState{customerId=$customerId, mms=$mms, rcs=$rcs, sms=$sms, voice=$voice, whatsapp=$whatsapp, additionalProperties=$additionalProperties}"
}
