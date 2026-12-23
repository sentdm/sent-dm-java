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
import dm.sent.models.channels.ChannelsState
import dm.sent.models.channels.sms.SuppliedCompliance
import dm.sent.models.senderprofiles.SenderProfile
import dm.sent.models.senderprofiles.SenderProfileBilling
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * A sender profile as the API reports it — the same document the create call accepts, plus the read-only
 * facts it cannot: each market's status and what it still owes.
 *
 * No status at the profile, brand or campaign level. Brand and campaign are identity, and
 * identity has no lifecycle. What has one is the registration of a sender in a market, and the approval of
 * a channel — so status lives there, where it says which specific thing is blocked rather than flattening
 * several answers into one.
 */
class SenderProfile @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val id: JsonField<String>,
    private val agentError: JsonField<String>,
    private val agentId: JsonField<String>,
    private val apiKey: JsonField<String>,
    private val billing: JsonField<Billing>,
    private val channels: JsonField<Channels>,
    private val compliance: JsonField<Compliance>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val description: JsonField<String>,
    private val name: JsonField<String>,
    private val notifications: JsonField<String>,
    private val organizationId: JsonField<String>,
    private val shortName: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("agent_error") @ExcludeMissing agentError: JsonField<String> = JsonMissing.of(),
        @JsonProperty("agent_id") @ExcludeMissing agentId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("api_key") @ExcludeMissing apiKey: JsonField<String> = JsonMissing.of(),
        @JsonProperty("billing") @ExcludeMissing billing: JsonField<Billing> = JsonMissing.of(),
        @JsonProperty("channels") @ExcludeMissing channels: JsonField<Channels> = JsonMissing.of(),
        @JsonProperty("compliance") @ExcludeMissing compliance: JsonField<Compliance> = JsonMissing.of(),
        @JsonProperty("created_at") @ExcludeMissing createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("description") @ExcludeMissing description: JsonField<String> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("notifications") @ExcludeMissing notifications: JsonField<String> = JsonMissing.of(),
        @JsonProperty("organization_id") @ExcludeMissing organizationId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("short_name") @ExcludeMissing shortName: JsonField<String> = JsonMissing.of()
    ) : this(
      id,
      agentError,
      agentId,
      apiKey,
      billing,
      channels,
      compliance,
      createdAt,
      description,
      name,
      notifications,
      organizationId,
      shortName,
      mutableMapOf(),
    )

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun id(): Optional<String> = id.getOptional("id")

    /**
     * Why no agent was made from agent_template_id, when the profile was created and the agent could not be:
     * the profile stands, and the agent can be made with POST /v3/agents and template_id.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun agentError(): Optional<String> = agentError.getOptional("agent_error")

    /**
     * The draft agent made from agent_template_id when the profile was created. Only on that answer, and
     * left out when none was asked for.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun agentId(): Optional<String> = agentId.getOptional("agent_id")

    /**
     * The API key for this profile.
     *
     * Returned by create and by nothing else. It is shown once; a read that repeated it would
     * turn every profile list into a credential dump and put the key into any log or cache that keeps a
     * response body.
     *
     * Omitted rather than null on a read. A key field that is always present and always empty
     * suggests it could be populated, which is an invitation to populate it; absent says there is nothing
     * to look for. Doing it with a serializer condition rather than a second response type keeps create and
     * read on one shape, which is what stops them drifting.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun apiKey(): Optional<String> = apiKey.getOptional("api_key")

    /**
     * inherit: true for organization billing. False for both profile-only billing and
     * profile billing with organization fallback.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun billing(): Optional<Billing> = billing.getOptional("billing")

    /**
     * The channels a profile sends on. SMS is a list because a profile can send in several markets; WhatsApp
     * and RCS are single, because a profile has one business account and one agent.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun channels(): Optional<Channels> = channels.getOptional("channels")

    /**
     * Brand, campaign, and compliance documents lifted from all SMS markets to the profile root, so a
     * caller finds everything in one place rather than walking channels.sms[n].compliance.
     * Per-market compliance is always null in profile responses after the lift.
     * Profile lists can include brands and campaigns but omit documents.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun compliance(): Optional<Compliance> = compliance.getOptional("compliance")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun createdAt(): Optional<OffsetDateTime> = createdAt.getOptional("created_at")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun description(): Optional<String> = description.getOptional("description")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun name(): Optional<String> = name.getOptional("name")

    /**
     * Who is notified about this profile's events: ORGANIZATION, SENDER_PROFILE, or
     * ORGANIZATION_AND_SENDER_PROFILE. Always present — a profile that never chose reports as
     * ORGANIZATION, the value a create would send to get the default behaviour.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun notifications(): Optional<String> = notifications.getOptional("notifications")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun organizationId(): Optional<String> = organizationId.getOptional("organization_id")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun shortName(): Optional<String> = shortName.getOptional("short_name")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id")
    @ExcludeMissing
    fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [agentError].
     *
     * Unlike [agentError], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("agent_error")
    @ExcludeMissing
    fun _agentError(): JsonField<String> = agentError

    /**
     * Returns the raw JSON value of [agentId].
     *
     * Unlike [agentId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("agent_id")
    @ExcludeMissing
    fun _agentId(): JsonField<String> = agentId

    /**
     * Returns the raw JSON value of [apiKey].
     *
     * Unlike [apiKey], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("api_key")
    @ExcludeMissing
    fun _apiKey(): JsonField<String> = apiKey

    /**
     * Returns the raw JSON value of [billing].
     *
     * Unlike [billing], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("billing")
    @ExcludeMissing
    fun _billing(): JsonField<Billing> = billing

    /**
     * Returns the raw JSON value of [channels].
     *
     * Unlike [channels], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("channels")
    @ExcludeMissing
    fun _channels(): JsonField<Channels> = channels

    /**
     * Returns the raw JSON value of [compliance].
     *
     * Unlike [compliance], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("compliance")
    @ExcludeMissing
    fun _compliance(): JsonField<Compliance> = compliance

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("description")
    @ExcludeMissing
    fun _description(): JsonField<String> = description

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name")
    @ExcludeMissing
    fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [notifications].
     *
     * Unlike [notifications], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("notifications")
    @ExcludeMissing
    fun _notifications(): JsonField<String> = notifications

    /**
     * Returns the raw JSON value of [organizationId].
     *
     * Unlike [organizationId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("organization_id")
    @ExcludeMissing
    fun _organizationId(): JsonField<String> = organizationId

    /**
     * Returns the raw JSON value of [shortName].
     *
     * Unlike [shortName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("short_name")
    @ExcludeMissing
    fun _shortName(): JsonField<String> = shortName

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
      additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /** Returns a mutable builder for constructing an instance of [SenderProfile]. */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [SenderProfile]. */
    class Builder internal constructor() {

        private var id: JsonField<String> = JsonMissing.of()
        private var agentError: JsonField<String> = JsonMissing.of()
        private var agentId: JsonField<String> = JsonMissing.of()
        private var apiKey: JsonField<String> = JsonMissing.of()
        private var billing: JsonField<Billing> = JsonMissing.of()
        private var channels: JsonField<Channels> = JsonMissing.of()
        private var compliance: JsonField<Compliance> = JsonMissing.of()
        private var createdAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var description: JsonField<String> = JsonMissing.of()
        private var name: JsonField<String> = JsonMissing.of()
        private var notifications: JsonField<String> = JsonMissing.of()
        private var organizationId: JsonField<String> = JsonMissing.of()
        private var shortName: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(senderProfile: SenderProfile) =
            apply {
                id = senderProfile.id
                agentError = senderProfile.agentError
                agentId = senderProfile.agentId
                apiKey = senderProfile.apiKey
                billing = senderProfile.billing
                channels = senderProfile.channels
                compliance = senderProfile.compliance
                createdAt = senderProfile.createdAt
                description = senderProfile.description
                name = senderProfile.name
                notifications = senderProfile.notifications
                organizationId = senderProfile.organizationId
                shortName = senderProfile.shortName
                additionalProperties = senderProfile.additionalProperties.toMutableMap()
            }

        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun id(id: JsonField<String>) =
            apply {
                this.id = id
            }

        /**
         * Why no agent was made from agent_template_id, when the profile was created and the agent could not be:
         * the profile stands, and the agent can be made with POST /v3/agents and template_id.
         */
        fun agentError(agentError: String?) = agentError(JsonField.ofNullable(agentError))

        /** Alias for calling [Builder.agentError] with `agentError.orElse(null)`. */
        fun agentError(agentError: Optional<String>) = agentError(agentError.getOrNull())

        /**
         * Sets [Builder.agentError] to an arbitrary JSON value.
         *
         * You should usually call [Builder.agentError] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun agentError(agentError: JsonField<String>) =
            apply {
                this.agentError = agentError
            }

        /**
         * The draft agent made from agent_template_id when the profile was created. Only on that answer, and
         * left out when none was asked for.
         */
        fun agentId(agentId: String?) = agentId(JsonField.ofNullable(agentId))

        /** Alias for calling [Builder.agentId] with `agentId.orElse(null)`. */
        fun agentId(agentId: Optional<String>) = agentId(agentId.getOrNull())

        /**
         * Sets [Builder.agentId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.agentId] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun agentId(agentId: JsonField<String>) =
            apply {
                this.agentId = agentId
            }

        /**
         * The API key for this profile.
         *
         * Returned by create and by nothing else. It is shown once; a read that repeated it would
         * turn every profile list into a credential dump and put the key into any log or cache that keeps a
         * response body.
         *
         * Omitted rather than null on a read. A key field that is always present and always empty
         * suggests it could be populated, which is an invitation to populate it; absent says there is nothing
         * to look for. Doing it with a serializer condition rather than a second response type keeps create and
         * read on one shape, which is what stops them drifting.
         */
        fun apiKey(apiKey: String?) = apiKey(JsonField.ofNullable(apiKey))

        /** Alias for calling [Builder.apiKey] with `apiKey.orElse(null)`. */
        fun apiKey(apiKey: Optional<String>) = apiKey(apiKey.getOrNull())

        /**
         * Sets [Builder.apiKey] to an arbitrary JSON value.
         *
         * You should usually call [Builder.apiKey] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun apiKey(apiKey: JsonField<String>) =
            apply {
                this.apiKey = apiKey
            }

        /**
         * inherit: true for organization billing. False for both profile-only billing and
         * profile billing with organization fallback.
         */
        fun billing(billing: Billing?) = billing(JsonField.ofNullable(billing))

        /** Alias for calling [Builder.billing] with `billing.orElse(null)`. */
        fun billing(billing: Optional<Billing>) = billing(billing.getOrNull())

        /**
         * Sets [Builder.billing] to an arbitrary JSON value.
         *
         * You should usually call [Builder.billing] with a well-typed [Billing] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun billing(billing: JsonField<Billing>) =
            apply {
                this.billing = billing
            }

        /** Alias for calling [billing] with `Billing.ofSenderProfile(senderProfile)`. */
        fun billing(senderProfile: SenderProfileBilling) = billing(Billing.ofSenderProfile(senderProfile))

        /** Alias for calling [billing] with `Billing.ofJsonValue(jsonValue)`. */
        fun billing(jsonValue: JsonValue) = billing(Billing.ofJsonValue(jsonValue))

        /**
         * The channels a profile sends on. SMS is a list because a profile can send in several markets; WhatsApp
         * and RCS are single, because a profile has one business account and one agent.
         */
        fun channels(channels: Channels?) = channels(JsonField.ofNullable(channels))

        /** Alias for calling [Builder.channels] with `channels.orElse(null)`. */
        fun channels(channels: Optional<Channels>) = channels(channels.getOrNull())

        /**
         * Sets [Builder.channels] to an arbitrary JSON value.
         *
         * You should usually call [Builder.channels] with a well-typed [Channels] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun channels(channels: JsonField<Channels>) =
            apply {
                this.channels = channels
            }

        /** Alias for calling [channels] with `Channels.ofState(state)`. */
        fun channels(state: ChannelsState) = channels(Channels.ofState(state))

        /** Alias for calling [channels] with `Channels.ofJsonValue(jsonValue)`. */
        fun channels(jsonValue: JsonValue) = channels(Channels.ofJsonValue(jsonValue))

        /**
         * Brand, campaign, and compliance documents lifted from all SMS markets to the profile root, so a
         * caller finds everything in one place rather than walking channels.sms[n].compliance.
         * Per-market compliance is always null in profile responses after the lift.
         * Profile lists can include brands and campaigns but omit documents.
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

        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) =
            apply {
                this.createdAt = createdAt
            }

        fun description(description: String?) = description(JsonField.ofNullable(description))

        /** Alias for calling [Builder.description] with `description.orElse(null)`. */
        fun description(description: Optional<String>) = description(description.getOrNull())

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun description(description: JsonField<String>) =
            apply {
                this.description = description
            }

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

        /**
         * Who is notified about this profile's events: ORGANIZATION, SENDER_PROFILE, or
         * ORGANIZATION_AND_SENDER_PROFILE. Always present — a profile that never chose reports as
         * ORGANIZATION, the value a create would send to get the default behaviour.
         */
        fun notifications(notifications: String?) = notifications(JsonField.ofNullable(notifications))

        /** Alias for calling [Builder.notifications] with `notifications.orElse(null)`. */
        fun notifications(notifications: Optional<String>) = notifications(notifications.getOrNull())

        /**
         * Sets [Builder.notifications] to an arbitrary JSON value.
         *
         * You should usually call [Builder.notifications] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun notifications(notifications: JsonField<String>) =
            apply {
                this.notifications = notifications
            }

        fun organizationId(organizationId: String?) = organizationId(JsonField.ofNullable(organizationId))

        /** Alias for calling [Builder.organizationId] with `organizationId.orElse(null)`. */
        fun organizationId(organizationId: Optional<String>) = organizationId(organizationId.getOrNull())

        /**
         * Sets [Builder.organizationId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.organizationId] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun organizationId(organizationId: JsonField<String>) =
            apply {
                this.organizationId = organizationId
            }

        fun shortName(shortName: String?) = shortName(JsonField.ofNullable(shortName))

        /** Alias for calling [Builder.shortName] with `shortName.orElse(null)`. */
        fun shortName(shortName: Optional<String>) = shortName(shortName.getOrNull())

        /**
         * Sets [Builder.shortName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.shortName] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun shortName(shortName: JsonField<String>) =
            apply {
                this.shortName = shortName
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
         * Returns an immutable instance of [SenderProfile].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): SenderProfile =
            SenderProfile(
              id,
              agentError,
              agentId,
              apiKey,
              billing,
              channels,
              compliance,
              createdAt,
              description,
              name,
              notifications,
              organizationId,
              shortName,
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
    fun validate(): SenderProfile =
        apply {
            if (validated) {
              return@apply
            }

            id()
            agentError()
            agentId()
            apiKey()
            billing().ifPresent { it.validate() }
            channels().ifPresent { it.validate() }
            compliance().ifPresent { it.validate() }
            createdAt()
            description()
            name()
            notifications()
            organizationId()
            shortName()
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
    internal fun validity(): Int = (if (id.asKnown().isPresent) 1 else 0) + (if (agentError.asKnown().isPresent) 1 else 0) + (if (agentId.asKnown().isPresent) 1 else 0) + (if (apiKey.asKnown().isPresent) 1 else 0) + (billing.asKnown().getOrNull()?.validity() ?: 0) + (channels.asKnown().getOrNull()?.validity() ?: 0) + (compliance.asKnown().getOrNull()?.validity() ?: 0) + (if (createdAt.asKnown().isPresent) 1 else 0) + (if (description.asKnown().isPresent) 1 else 0) + (if (name.asKnown().isPresent) 1 else 0) + (if (notifications.asKnown().isPresent) 1 else 0) + (if (organizationId.asKnown().isPresent) 1 else 0) + (if (shortName.asKnown().isPresent) 1 else 0)

    /**
     * inherit: true for organization billing. False for both profile-only billing and
     * profile billing with organization fallback.
     */
    @JsonDeserialize(using = Billing.Deserializer::class)
    @JsonSerialize(using = Billing.Serializer::class)
    class Billing private constructor(
        private val senderProfile: SenderProfileBilling? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /**
         * Who pays for a sender profile's traffic, as a read reports it.
         *
         * Its own type, field for field the same as
         * BillingRequest. Same reason as the brand: a response is not
         * a request, whatever it carries.
         */
        fun senderProfile(): Optional<SenderProfileBilling> = Optional.ofNullable(senderProfile)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isSenderProfile(): Boolean = senderProfile != null

        fun isJsonValue(): Boolean = jsonValue != null

        /**
         * Who pays for a sender profile's traffic, as a read reports it.
         *
         * Its own type, field for field the same as
         * BillingRequest. Same reason as the brand: a response is not
         * a request, whatever it carries.
         */
        fun asSenderProfile(): SenderProfileBilling = senderProfile.getOrThrow("senderProfile")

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
         * Optional<String> result = billing.accept(new Billing.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitSenderProfile(SenderProfileBilling senderProfile) {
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
        fun validate(): Billing =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitSenderProfile(senderProfile: SenderProfileBilling) {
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
                override fun visitSenderProfile(senderProfile: SenderProfileBilling) = senderProfile.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Billing && senderProfile == other.senderProfile && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(senderProfile, jsonValue)

        override fun toString(): String =
            when {
                senderProfile != null -> "Billing{senderProfile=$senderProfile}"
                jsonValue != null -> "Billing{jsonValue=$jsonValue}"
                _json != null -> "Billing{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Billing")
            }

        companion object {

            /**
             * Who pays for a sender profile's traffic, as a read reports it.
             *
             * Its own type, field for field the same as
             * BillingRequest. Same reason as the brand: a response is not
             * a request, whatever it carries.
             */
            @JvmStatic
            fun ofSenderProfile(senderProfile: SenderProfileBilling) = Billing(senderProfile = senderProfile)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Billing(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Billing] to a value of type [T]. */
        interface Visitor<out T> {

            /**
             * Who pays for a sender profile's traffic, as a read reports it.
             *
             * Its own type, field for field the same as
             * BillingRequest. Same reason as the brand: a response is not
             * a request, whatever it carries.
             */
            fun visitSenderProfile(senderProfile: SenderProfileBilling): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Billing] to a value of type [T].
             *
             * An instance of [Billing] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Billing: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Billing>(Billing::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Billing {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<SenderProfileBilling>())
                          ?.let {
                              Billing(senderProfile = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Billing(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Billing(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Billing>(Billing::class) {

            override fun serialize(value: Billing, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.senderProfile != null -> generator.writeObject(value.senderProfile)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Billing")
              }
            }
        }
    }

    /**
     * The channels a profile sends on. SMS is a list because a profile can send in several markets; WhatsApp
     * and RCS are single, because a profile has one business account and one agent.
     */
    @JsonDeserialize(using = Channels.Deserializer::class)
    @JsonSerialize(using = Channels.Serializer::class)
    class Channels private constructor(
        private val state: ChannelsState? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /**
         * The channels a profile sends on. SMS is a list because a profile can send in several markets; WhatsApp
         * and RCS are single, because a profile has one business account and one agent.
         */
        fun state(): Optional<ChannelsState> = Optional.ofNullable(state)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isState(): Boolean = state != null

        fun isJsonValue(): Boolean = jsonValue != null

        /**
         * The channels a profile sends on. SMS is a list because a profile can send in several markets; WhatsApp
         * and RCS are single, because a profile has one business account and one agent.
         */
        fun asState(): ChannelsState = state.getOrThrow("state")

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
         * Optional<String> result = channels.accept(new Channels.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitState(ChannelsState state) {
         *         return Optional.of(state.toString());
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
                state != null -> visitor.visitState(state)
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
        fun validate(): Channels =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitState(state: ChannelsState) {
                      state.validate()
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
                override fun visitState(state: ChannelsState) = state.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Channels && state == other.state && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(state, jsonValue)

        override fun toString(): String =
            when {
                state != null -> "Channels{state=$state}"
                jsonValue != null -> "Channels{jsonValue=$jsonValue}"
                _json != null -> "Channels{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Channels")
            }

        companion object {

            /**
             * The channels a profile sends on. SMS is a list because a profile can send in several markets; WhatsApp
             * and RCS are single, because a profile has one business account and one agent.
             */
            @JvmStatic
            fun ofState(state: ChannelsState) = Channels(state = state)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Channels(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Channels] to a value of type [T]. */
        interface Visitor<out T> {

            /**
             * The channels a profile sends on. SMS is a list because a profile can send in several markets; WhatsApp
             * and RCS are single, because a profile has one business account and one agent.
             */
            fun visitState(state: ChannelsState): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Channels] to a value of type [T].
             *
             * An instance of [Channels] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Channels: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Channels>(Channels::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Channels {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<ChannelsState>())
                          ?.let {
                              Channels(state = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Channels(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Channels(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Channels>(Channels::class) {

            override fun serialize(value: Channels, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.state != null -> generator.writeObject(value.state)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Channels")
              }
            }
        }
    }

    /**
     * Brand, campaign, and compliance documents lifted from all SMS markets to the profile root, so a
     * caller finds everything in one place rather than walking channels.sms[n].compliance.
     * Per-market compliance is always null in profile responses after the lift.
     * Profile lists can include brands and campaigns but omit documents.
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

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is SenderProfile && id == other.id && agentError == other.agentError && agentId == other.agentId && apiKey == other.apiKey && billing == other.billing && channels == other.channels && compliance == other.compliance && createdAt == other.createdAt && description == other.description && name == other.name && notifications == other.notifications && organizationId == other.organizationId && shortName == other.shortName && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(id, agentError, agentId, apiKey, billing, channels, compliance, createdAt, description, name, notifications, organizationId, shortName, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "SenderProfile{id=$id, agentError=$agentError, agentId=$agentId, apiKey=$apiKey, billing=$billing, channels=$channels, compliance=$compliance, createdAt=$createdAt, description=$description, name=$name, notifications=$notifications, organizationId=$organizationId, shortName=$shortName, additionalProperties=$additionalProperties}"
}
