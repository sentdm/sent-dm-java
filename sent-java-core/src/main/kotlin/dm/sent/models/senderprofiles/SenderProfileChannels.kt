// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.senderprofiles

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
import dm.sent.models.senderprofiles.SenderProfileChannels
import dm.sent.models.senderprofiles.SenderProfileSms
import dm.sent.models.senderprofiles.SenderProfileWhatsapp
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * The channels the profile sends on. Each is independently the profile's own or absent — none can be
 * inherited, so none carries a mode and presence is the whole of the request.
 *
 * A profile can send SMS in several markets, but create takes one — the market it starts in.
 * Further markets are added through POST /v3/channels/sms with x-profile-id, and a read returns
 * them all as a list. Create stays singular permanently rather than being a list that accepts one entry:
 * the constraint is in the type, and there is no later widening to break the contract.
 */
class SenderProfileChannels @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val rcs: JsonField<Rcs>,
    private val sms: JsonField<Sms>,
    private val whatsapp: JsonField<Whatsapp>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("rcs") @ExcludeMissing rcs: JsonField<Rcs> = JsonMissing.of(),
        @JsonProperty("sms") @ExcludeMissing sms: JsonField<Sms> = JsonMissing.of(),
        @JsonProperty("whatsapp") @ExcludeMissing whatsapp: JsonField<Whatsapp> = JsonMissing.of()
    ) : this(
      rcs,
      sms,
      whatsapp,
      mutableMapOf(),
    )

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun rcs(): Optional<Rcs> = rcs.getOptional("rcs")

    /**
     * The market this profile starts sending SMS in — one country and number_type, which is
     * also what the compliance block is answering for. Omit for a profile with no SMS sender of its
     * own.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun sms(): Optional<Sms> = sms.getOptional("sms")

    /**
     * The profile's own WhatsApp Business Account, named by the two identifiers the organization cannot answer
     * for you.
     *
     * No mode: a profile's WABA is its own or it has none. Sharing the organization's would mean
     * sharing its inbox and its throughput, which makes the two indistinguishable to a recipient — so
     * inheriting is not offered rather than refused.
     *
     * Everything derivable is derived. Whenever this block is present, the solution the account
     * arrived through, the client business portfolio that owns it, the access token and that token's expiry are
     * all resolved from the organization by
     * IPartnerSolutionService.ResolveAccountCredentialsAsync — the first two off the org's shared-account
     * listing, the token minted against the org's own solution. They were previously asked for and are no
     * longer accepted: solution_id and owner_business_id are Meta's answer about provenance, so
     * taking them from the caller let a request assert a partnership Meta disagreed with, and the listing has to
     * be consulted regardless because it is what proves the account is one this organization may reach.
     *
     * No access token, and there never was one here: it is minted per client business portfolio and
     * rotates roughly every sixty days, so a pasted value would be stale before it was useful. Asking a
     * customer to mint a System User token in Meta Business Manager is skilled work in a console they were
     * never meant to see, and it would say nothing about which solution the account came from or when it is
     * revoked.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun whatsapp(): Optional<Whatsapp> = whatsapp.getOptional("whatsapp")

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
    fun _sms(): JsonField<Sms> = sms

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

        /** Returns a mutable builder for constructing an instance of [SenderProfileChannels]. */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [SenderProfileChannels]. */
    class Builder internal constructor() {

        private var rcs: JsonField<Rcs> = JsonMissing.of()
        private var sms: JsonField<Sms> = JsonMissing.of()
        private var whatsapp: JsonField<Whatsapp> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(senderProfileChannels: SenderProfileChannels) =
            apply {
                rcs = senderProfileChannels.rcs
                sms = senderProfileChannels.sms
                whatsapp = senderProfileChannels.whatsapp
                additionalProperties = senderProfileChannels.additionalProperties.toMutableMap()
            }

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

        /** Alias for calling [rcs] with `Rcs.ofJsonValue(jsonValue)`. */
        fun rcs(jsonValue: JsonValue) = rcs(Rcs.ofJsonValue(jsonValue))

        /** Alias for calling [rcs] with `Rcs.ofJsonValue(jsonValue)`. */
        fun rcs(jsonValue: JsonValue) = rcs(Rcs.ofJsonValue(jsonValue))

        /** Alias for calling [rcs] with `Rcs.ofJsonValue(jsonValue)`. */
        fun rcs(jsonValue: JsonValue) = rcs(Rcs.ofJsonValue(jsonValue))

        /**
         * The market this profile starts sending SMS in — one country and number_type, which is
         * also what the compliance block is answering for. Omit for a profile with no SMS sender of its
         * own.
         */
        fun sms(sms: Sms?) = sms(JsonField.ofNullable(sms))

        /** Alias for calling [Builder.sms] with `sms.orElse(null)`. */
        fun sms(sms: Optional<Sms>) = sms(sms.getOrNull())

        /**
         * Sets [Builder.sms] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sms] with a well-typed [Sms] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sms(sms: JsonField<Sms>) =
            apply {
                this.sms = sms
            }

        /** Alias for calling [sms] with `Sms.ofSenderProfile(senderProfile)`. */
        fun sms(senderProfile: SenderProfileSms) = sms(Sms.ofSenderProfile(senderProfile))

        /** Alias for calling [sms] with `Sms.ofJsonValue(jsonValue)`. */
        fun sms(jsonValue: JsonValue) = sms(Sms.ofJsonValue(jsonValue))

        /**
         * The profile's own WhatsApp Business Account, named by the two identifiers the organization cannot answer
         * for you.
         *
         * No mode: a profile's WABA is its own or it has none. Sharing the organization's would mean
         * sharing its inbox and its throughput, which makes the two indistinguishable to a recipient — so
         * inheriting is not offered rather than refused.
         *
         * Everything derivable is derived. Whenever this block is present, the solution the account
         * arrived through, the client business portfolio that owns it, the access token and that token's expiry are
         * all resolved from the organization by
         * IPartnerSolutionService.ResolveAccountCredentialsAsync — the first two off the org's shared-account
         * listing, the token minted against the org's own solution. They were previously asked for and are no
         * longer accepted: solution_id and owner_business_id are Meta's answer about provenance, so
         * taking them from the caller let a request assert a partnership Meta disagreed with, and the listing has to
         * be consulted regardless because it is what proves the account is one this organization may reach.
         *
         * No access token, and there never was one here: it is minted per client business portfolio and
         * rotates roughly every sixty days, so a pasted value would be stale before it was useful. Asking a
         * customer to mint a System User token in Meta Business Manager is skilled work in a console they were
         * never meant to see, and it would say nothing about which solution the account came from or when it is
         * revoked.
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

        /** Alias for calling [whatsapp] with `Whatsapp.ofSenderProfile(senderProfile)`. */
        fun whatsapp(senderProfile: SenderProfileWhatsapp) = whatsapp(Whatsapp.ofSenderProfile(senderProfile))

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
         * Returns an immutable instance of [SenderProfileChannels].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): SenderProfileChannels =
            SenderProfileChannels(
              rcs,
              sms,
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
    fun validate(): SenderProfileChannels =
        apply {
            if (validated) {
              return@apply
            }

            rcs().ifPresent { it.validate() }
            sms().ifPresent { it.validate() }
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
    internal fun validity(): Int = (rcs.asKnown().getOrNull()?.validity() ?: 0) + (sms.asKnown().getOrNull()?.validity() ?: 0) + (whatsapp.asKnown().getOrNull()?.validity() ?: 0)

    @JsonDeserialize(using = Rcs.Deserializer::class)
    @JsonSerialize(using = Rcs.Serializer::class)
    class Rcs private constructor(
        private val jsonValue: JsonValue? = null,
        private val jsonValue: JsonValue? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isJsonValue(): Boolean = jsonValue != null

        fun isJsonValue(): Boolean = jsonValue != null

        fun isJsonValue(): Boolean = jsonValue != null

        fun asJsonValue(): JsonValue = jsonValue.getOrThrow("jsonValue")

        fun asJsonValue(): JsonValue = jsonValue.getOrThrow("jsonValue")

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
         *     public Optional<String> visitJsonValue(JsonValue jsonValue) {
         *         return Optional.of(jsonValue.toString());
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
                jsonValue != null -> visitor.visitJsonValue(jsonValue)
                jsonValue != null -> visitor.visitJsonValue(jsonValue)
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
                    override fun visitJsonValue(jsonValue: JsonValue) {

                    }

                    override fun visitJsonValue(jsonValue: JsonValue) {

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
                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Rcs && jsonValue == other.jsonValue && jsonValue == other.jsonValue && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(jsonValue, jsonValue, jsonValue)

        override fun toString(): String =
            when {
                jsonValue != null -> "Rcs{jsonValue=$jsonValue}"
                jsonValue != null -> "Rcs{jsonValue=$jsonValue}"
                jsonValue != null -> "Rcs{jsonValue=$jsonValue}"
                _json != null -> "Rcs{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Rcs")
            }

        companion object {

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Rcs(jsonValue = jsonValue)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Rcs(jsonValue = jsonValue)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Rcs(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Rcs] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitJsonValue(jsonValue: JsonValue): T

            fun visitJsonValue(jsonValue: JsonValue): T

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
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Rcs(jsonValue = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Rcs(jsonValue = it, _json = json)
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
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Rcs")
              }
            }
        }
    }

    /**
     * The market this profile starts sending SMS in — one country and number_type, which is
     * also what the compliance block is answering for. Omit for a profile with no SMS sender of its
     * own.
     */
    @JsonDeserialize(using = Sms.Deserializer::class)
    @JsonSerialize(using = Sms.Serializer::class)
    class Sms private constructor(
        private val senderProfile: SenderProfileSms? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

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
        fun senderProfile(): Optional<SenderProfileSms> = Optional.ofNullable(senderProfile)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isSenderProfile(): Boolean = senderProfile != null

        fun isJsonValue(): Boolean = jsonValue != null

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
        fun asSenderProfile(): SenderProfileSms = senderProfile.getOrThrow("senderProfile")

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
         * Optional<String> result = sms.accept(new Sms.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitSenderProfile(SenderProfileSms senderProfile) {
         *         return Optional.of(senderProfile.toString());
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
                senderProfile != null -> visitor.visitSenderProfile(senderProfile)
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
        fun validate(): Sms =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitSenderProfile(senderProfile: SenderProfileSms) {
                      senderProfile.validate()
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
                override fun visitSenderProfile(senderProfile: SenderProfileSms) = senderProfile.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Sms && senderProfile == other.senderProfile && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(senderProfile, jsonValue)

        override fun toString(): String =
            when {
                senderProfile != null -> "Sms{senderProfile=$senderProfile}"
                jsonValue != null -> "Sms{jsonValue=$jsonValue}"
                _json != null -> "Sms{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Sms")
            }

        companion object {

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
            @JvmStatic
            fun ofSenderProfile(senderProfile: SenderProfileSms) = Sms(senderProfile = senderProfile)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Sms(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Sms] to a value of type [T]. */
        interface Visitor<out T> {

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
            fun visitSenderProfile(senderProfile: SenderProfileSms): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Sms] to a value of type [T].
             *
             * An instance of [Sms] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Sms: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Sms>(Sms::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Sms {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<SenderProfileSms>())
                          ?.let {
                              Sms(senderProfile = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Sms(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Sms(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Sms>(Sms::class) {

            override fun serialize(value: Sms, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.senderProfile != null -> generator.writeObject(value.senderProfile)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Sms")
              }
            }
        }
    }

    /**
     * The profile's own WhatsApp Business Account, named by the two identifiers the organization cannot answer
     * for you.
     *
     * No mode: a profile's WABA is its own or it has none. Sharing the organization's would mean
     * sharing its inbox and its throughput, which makes the two indistinguishable to a recipient — so
     * inheriting is not offered rather than refused.
     *
     * Everything derivable is derived. Whenever this block is present, the solution the account
     * arrived through, the client business portfolio that owns it, the access token and that token's expiry are
     * all resolved from the organization by
     * IPartnerSolutionService.ResolveAccountCredentialsAsync — the first two off the org's shared-account
     * listing, the token minted against the org's own solution. They were previously asked for and are no
     * longer accepted: solution_id and owner_business_id are Meta's answer about provenance, so
     * taking them from the caller let a request assert a partnership Meta disagreed with, and the listing has to
     * be consulted regardless because it is what proves the account is one this organization may reach.
     *
     * No access token, and there never was one here: it is minted per client business portfolio and
     * rotates roughly every sixty days, so a pasted value would be stale before it was useful. Asking a
     * customer to mint a System User token in Meta Business Manager is skilled work in a console they were
     * never meant to see, and it would say nothing about which solution the account came from or when it is
     * revoked.
     */
    @JsonDeserialize(using = Whatsapp.Deserializer::class)
    @JsonSerialize(using = Whatsapp.Serializer::class)
    class Whatsapp private constructor(
        private val senderProfile: SenderProfileWhatsapp? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /**
         * The profile's own WhatsApp Business Account, named by the two identifiers the organization cannot answer
         * for you.
         *
         * No mode: a profile's WABA is its own or it has none. Sharing the organization's would mean
         * sharing its inbox and its throughput, which makes the two indistinguishable to a recipient — so
         * inheriting is not offered rather than refused.
         *
         * Everything derivable is derived. Whenever this block is present, the solution the account
         * arrived through, the client business portfolio that owns it, the access token and that token's expiry are
         * all resolved from the organization by
         * IPartnerSolutionService.ResolveAccountCredentialsAsync — the first two off the org's shared-account
         * listing, the token minted against the org's own solution. They were previously asked for and are no
         * longer accepted: solution_id and owner_business_id are Meta's answer about provenance, so
         * taking them from the caller let a request assert a partnership Meta disagreed with, and the listing has to
         * be consulted regardless because it is what proves the account is one this organization may reach.
         *
         * No access token, and there never was one here: it is minted per client business portfolio and
         * rotates roughly every sixty days, so a pasted value would be stale before it was useful. Asking a
         * customer to mint a System User token in Meta Business Manager is skilled work in a console they were
         * never meant to see, and it would say nothing about which solution the account came from or when it is
         * revoked.
         */
        fun senderProfile(): Optional<SenderProfileWhatsapp> = Optional.ofNullable(senderProfile)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isSenderProfile(): Boolean = senderProfile != null

        fun isJsonValue(): Boolean = jsonValue != null

        /**
         * The profile's own WhatsApp Business Account, named by the two identifiers the organization cannot answer
         * for you.
         *
         * No mode: a profile's WABA is its own or it has none. Sharing the organization's would mean
         * sharing its inbox and its throughput, which makes the two indistinguishable to a recipient — so
         * inheriting is not offered rather than refused.
         *
         * Everything derivable is derived. Whenever this block is present, the solution the account
         * arrived through, the client business portfolio that owns it, the access token and that token's expiry are
         * all resolved from the organization by
         * IPartnerSolutionService.ResolveAccountCredentialsAsync — the first two off the org's shared-account
         * listing, the token minted against the org's own solution. They were previously asked for and are no
         * longer accepted: solution_id and owner_business_id are Meta's answer about provenance, so
         * taking them from the caller let a request assert a partnership Meta disagreed with, and the listing has to
         * be consulted regardless because it is what proves the account is one this organization may reach.
         *
         * No access token, and there never was one here: it is minted per client business portfolio and
         * rotates roughly every sixty days, so a pasted value would be stale before it was useful. Asking a
         * customer to mint a System User token in Meta Business Manager is skilled work in a console they were
         * never meant to see, and it would say nothing about which solution the account came from or when it is
         * revoked.
         */
        fun asSenderProfile(): SenderProfileWhatsapp = senderProfile.getOrThrow("senderProfile")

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
         *     public Optional<String> visitSenderProfile(SenderProfileWhatsapp senderProfile) {
         *         return Optional.of(senderProfile.toString());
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
                senderProfile != null -> visitor.visitSenderProfile(senderProfile)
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
                    override fun visitSenderProfile(senderProfile: SenderProfileWhatsapp) {
                      senderProfile.validate()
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
                override fun visitSenderProfile(senderProfile: SenderProfileWhatsapp) = senderProfile.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Whatsapp && senderProfile == other.senderProfile && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(senderProfile, jsonValue)

        override fun toString(): String =
            when {
                senderProfile != null -> "Whatsapp{senderProfile=$senderProfile}"
                jsonValue != null -> "Whatsapp{jsonValue=$jsonValue}"
                _json != null -> "Whatsapp{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Whatsapp")
            }

        companion object {

            /**
             * The profile's own WhatsApp Business Account, named by the two identifiers the organization cannot answer
             * for you.
             *
             * No mode: a profile's WABA is its own or it has none. Sharing the organization's would mean
             * sharing its inbox and its throughput, which makes the two indistinguishable to a recipient — so
             * inheriting is not offered rather than refused.
             *
             * Everything derivable is derived. Whenever this block is present, the solution the account
             * arrived through, the client business portfolio that owns it, the access token and that token's expiry are
             * all resolved from the organization by
             * IPartnerSolutionService.ResolveAccountCredentialsAsync — the first two off the org's shared-account
             * listing, the token minted against the org's own solution. They were previously asked for and are no
             * longer accepted: solution_id and owner_business_id are Meta's answer about provenance, so
             * taking them from the caller let a request assert a partnership Meta disagreed with, and the listing has to
             * be consulted regardless because it is what proves the account is one this organization may reach.
             *
             * No access token, and there never was one here: it is minted per client business portfolio and
             * rotates roughly every sixty days, so a pasted value would be stale before it was useful. Asking a
             * customer to mint a System User token in Meta Business Manager is skilled work in a console they were
             * never meant to see, and it would say nothing about which solution the account came from or when it is
             * revoked.
             */
            @JvmStatic
            fun ofSenderProfile(senderProfile: SenderProfileWhatsapp) = Whatsapp(senderProfile = senderProfile)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Whatsapp(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Whatsapp] to a value of type [T]. */
        interface Visitor<out T> {

            /**
             * The profile's own WhatsApp Business Account, named by the two identifiers the organization cannot answer
             * for you.
             *
             * No mode: a profile's WABA is its own or it has none. Sharing the organization's would mean
             * sharing its inbox and its throughput, which makes the two indistinguishable to a recipient — so
             * inheriting is not offered rather than refused.
             *
             * Everything derivable is derived. Whenever this block is present, the solution the account
             * arrived through, the client business portfolio that owns it, the access token and that token's expiry are
             * all resolved from the organization by
             * IPartnerSolutionService.ResolveAccountCredentialsAsync — the first two off the org's shared-account
             * listing, the token minted against the org's own solution. They were previously asked for and are no
             * longer accepted: solution_id and owner_business_id are Meta's answer about provenance, so
             * taking them from the caller let a request assert a partnership Meta disagreed with, and the listing has to
             * be consulted regardless because it is what proves the account is one this organization may reach.
             *
             * No access token, and there never was one here: it is minted per client business portfolio and
             * rotates roughly every sixty days, so a pasted value would be stale before it was useful. Asking a
             * customer to mint a System User token in Meta Business Manager is skilled work in a console they were
             * never meant to see, and it would say nothing about which solution the account came from or when it is
             * revoked.
             */
            fun visitSenderProfile(senderProfile: SenderProfileWhatsapp): T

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
                      tryDeserialize(node, jacksonTypeRef<SenderProfileWhatsapp>())
                          ?.let {
                              Whatsapp(senderProfile = it, _json = json)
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
                  value.senderProfile != null -> generator.writeObject(value.senderProfile)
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

      return other is SenderProfileChannels && rcs == other.rcs && sms == other.sms && whatsapp == other.whatsapp && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(rcs, sms, whatsapp, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "SenderProfileChannels{rcs=$rcs, sms=$sms, whatsapp=$whatsapp, additionalProperties=$additionalProperties}"
}
