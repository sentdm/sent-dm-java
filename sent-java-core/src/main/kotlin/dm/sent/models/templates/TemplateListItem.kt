// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import dm.sent.core.ExcludeMissing
import dm.sent.core.JsonField
import dm.sent.core.JsonMissing
import dm.sent.core.JsonValue
import dm.sent.core.checkKnown
import dm.sent.core.checkRequired
import dm.sent.core.toImmutable
import dm.sent.errors.SentInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * A template as GET /v3/templates lists it: where it stands on each channel, without its versions.
 */
class TemplateListItem
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val customerId: JsonField<String>,
    private val id: JsonField<String>,
    private val autoReplyAction: JsonField<String>,
    private val autoReplyChannel: JsonField<String>,
    private val autoReplyKeywords: JsonField<List<String>>,
    private val autoReplyNumberType: JsonField<String>,
    private val autoReplySender: JsonField<String>,
    private val category: JsonField<String>,
    private val channelStatuses: JsonField<List<TemplateChannelStatus>>,
    private val channels: JsonField<List<String>>,
    private val contentFormat: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val createdByAgentId: JsonField<String>,
    private val definition: JsonField<AnyTemplateDefinition>,
    private val isPublished: JsonField<Boolean>,
    private val language: JsonField<String>,
    private val name: JsonField<String>,
    private val slug: JsonField<String>,
    private val status: JsonField<String>,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val variables: JsonField<List<String>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("customer_id")
        @ExcludeMissing
        customerId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("auto_reply_action")
        @ExcludeMissing
        autoReplyAction: JsonField<String> = JsonMissing.of(),
        @JsonProperty("auto_reply_channel")
        @ExcludeMissing
        autoReplyChannel: JsonField<String> = JsonMissing.of(),
        @JsonProperty("auto_reply_keywords")
        @ExcludeMissing
        autoReplyKeywords: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("auto_reply_number_type")
        @ExcludeMissing
        autoReplyNumberType: JsonField<String> = JsonMissing.of(),
        @JsonProperty("auto_reply_sender")
        @ExcludeMissing
        autoReplySender: JsonField<String> = JsonMissing.of(),
        @JsonProperty("category") @ExcludeMissing category: JsonField<String> = JsonMissing.of(),
        @JsonProperty("channel_statuses")
        @ExcludeMissing
        channelStatuses: JsonField<List<TemplateChannelStatus>> = JsonMissing.of(),
        @JsonProperty("channels")
        @ExcludeMissing
        channels: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("content_format")
        @ExcludeMissing
        contentFormat: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("created_by_agent_id")
        @ExcludeMissing
        createdByAgentId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("definition")
        @ExcludeMissing
        definition: JsonField<AnyTemplateDefinition> = JsonMissing.of(),
        @JsonProperty("is_published")
        @ExcludeMissing
        isPublished: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("language") @ExcludeMissing language: JsonField<String> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("slug") @ExcludeMissing slug: JsonField<String> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<String> = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("variables")
        @ExcludeMissing
        variables: JsonField<List<String>> = JsonMissing.of(),
    ) : this(
        customerId,
        id,
        autoReplyAction,
        autoReplyChannel,
        autoReplyKeywords,
        autoReplyNumberType,
        autoReplySender,
        category,
        channelStatuses,
        channels,
        contentFormat,
        createdAt,
        createdByAgentId,
        definition,
        isPublished,
        language,
        name,
        slug,
        status,
        updatedAt,
        variables,
        mutableMapOf(),
    )

    /**
     * Which customer owns this — the key's own, or the profile named in x-profile-id. Says whose
     * resource this is, which the resource's own id does not.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly
     *   missing or null (e.g. if the server responded with an unexpected value).
     */
    fun customerId(): String = customerId.getRequired("customer_id")

    /**
     * Unique template identifier
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun id(): Optional<String> = id.getOptional("id")

    /**
     * Which consent keyword this template answers, when it is one of Sent's auto-replies: OPT_IN,
     * OPT_OUT, HELP, or OTHER for a customer-defined keyword. Null for an ordinary template, and
     * omitted from the response, so its presence is the answer to "is this an auto-reply".
     *
     * Deliberately not required, unlike CustomerId, even though the same "no single mapper"
     * argument applies: NJsonSchema publishes a C# required member in the schema's required array,
     * so the contract would have advertised a field this response omits for every ordinary
     * template, and a generated client could refuse the common case. A compile-time guard is not
     * worth a wrong published contract. Every mapping site sets it explicitly, and
     * TemplateResponseSchemaTests pins the field as optional so it cannot be reintroduced.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun autoReplyAction(): Optional<String> = autoReplyAction.getOptional("auto_reply_action")

    /**
     * Where the auto-reply applies, with auto_reply_number_type and auto_reply_sender: the channel
     * (sms, whatsapp, rcs), on sms narrowed to one number type or one of the account's own numbers.
     * All absent: the whole account. Set when the auto-reply is created, and fixed after.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun autoReplyChannel(): Optional<String> = autoReplyChannel.getOptional("auto_reply_channel")

    /**
     * The words that trigger the auto-reply, in upper case. Omitted for an ordinary template, like
     * auto_reply_action.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun autoReplyKeywords(): Optional<List<String>> =
        autoReplyKeywords.getOptional("auto_reply_keywords")

    /**
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun autoReplyNumberType(): Optional<String> =
        autoReplyNumberType.getOptional("auto_reply_number_type")

    /**
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun autoReplySender(): Optional<String> = autoReplySender.getOptional("auto_reply_sender")

    /**
     * Template category: MARKETING, UTILITY, AUTHENTICATION
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun category(): Optional<String> = category.getOptional("category")

    /**
     * Where the template stands on each channel it was submitted for, in canonical order (sms,
     * whatsapp, rcs, mms). A channel sends the template only while its entry is APPROVED, whatever
     * status says of the template as a whole. Empty for a template that was never submitted. GET
     * /v3/templates/{id} has it per version, in versions.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun channelStatuses(): Optional<List<TemplateChannelStatus>> =
        channelStatuses.getOptional("channel_statuses")

    /**
     * The channels this template's definition can render on, in canonical order: sms, whatsapp,
     * rcs, mms.
     *
     * Derived from the definition's body, mirroring each channel's send-time fallback chain, so a
     * channel is listed only when a real body would be produced for it: SMS reads sms ??
     * multiChannel, WhatsApp reads whatsapp ?? multiChannel, and RCS and MMS read rcs ??
     * multiChannel ?? sms and mms ?? multiChannel ?? sms. A multiChannel body therefore reports all
     * four, and the extra SMS fallback is why an sms/whatsapp pair reports RCS and MMS too.
     *
     * This says what the content can render on, not what may be sent: sending also needs the
     * template approved for that channel, and MMS needs an attachment, from media_urls or the
     * template's mms body.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun channels(): Optional<List<String>> = channels.getOptional("channels")

    /**
     * legacy for a template with a definition, or content for one written as content (STL)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun contentFormat(): Optional<String> = contentFormat.getOptional("content_format")

    /**
     * When the template was created
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun createdAt(): Optional<OffsetDateTime> = createdAt.getOptional("created_at")

    /**
     * The agent that created this template, or null when every agent of the account can use it.
     * Read-only: set by Sent when a deployed agent, or the Composer for the agent it builds,
     * creates the template, and never changed afterwards.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun createdByAgentId(): Optional<String> = createdByAgentId.getOptional("created_by_agent_id")

    /**
     * What a template sends: a legacy definition, or an STL document (an object with `stlVersion`).
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun definition(): Optional<AnyTemplateDefinition> = definition.getOptional("definition")

    /**
     * Whether the template is published and active
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun isPublished(): Optional<Boolean> = isPublished.getOptional("is_published")

    /**
     * Template language code (e.g., en_US)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun language(): Optional<String> = language.getOptional("language")

    /**
     * Template display name
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun name(): Optional<String> = name.getOptional("name")

    /**
     * The template's slug: a stable, URL-safe name a send can use in place of the id (template.slug
     * on POST /v3/messages). Given at creation from the name and never changed.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun slug(): Optional<String> = slug.getOptional("slug")

    /**
     * Template status: DRAFT, PENDING, APPROVED, REJECTED, PAUSED, DISABLED or REVOKED. A template
     * created with submit_for_review: false starts as DRAFT and stays there until it is submitted.
     *
     * Describes what the template sends, as do channels and variables: while an edit of an approved
     * template is in review, or after it was rejected, the template stays APPROVED and keeps
     * sending its approved content, and GET /v3/templates/{id} lists the edit in versions.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun status(): Optional<String> = status.getOptional("status")

    /**
     * When the template was last updated
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun updatedAt(): Optional<OffsetDateTime> = updatedAt.getOptional("updated_at")

    /**
     * Template variables for personalization
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun variables(): Optional<List<String>> = variables.getOptional("variables")

    /**
     * Returns the raw JSON value of [customerId].
     *
     * Unlike [customerId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("customer_id") @ExcludeMissing fun _customerId(): JsonField<String> = customerId

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [autoReplyAction].
     *
     * Unlike [autoReplyAction], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("auto_reply_action")
    @ExcludeMissing
    fun _autoReplyAction(): JsonField<String> = autoReplyAction

    /**
     * Returns the raw JSON value of [autoReplyChannel].
     *
     * Unlike [autoReplyChannel], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("auto_reply_channel")
    @ExcludeMissing
    fun _autoReplyChannel(): JsonField<String> = autoReplyChannel

    /**
     * Returns the raw JSON value of [autoReplyKeywords].
     *
     * Unlike [autoReplyKeywords], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("auto_reply_keywords")
    @ExcludeMissing
    fun _autoReplyKeywords(): JsonField<List<String>> = autoReplyKeywords

    /**
     * Returns the raw JSON value of [autoReplyNumberType].
     *
     * Unlike [autoReplyNumberType], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("auto_reply_number_type")
    @ExcludeMissing
    fun _autoReplyNumberType(): JsonField<String> = autoReplyNumberType

    /**
     * Returns the raw JSON value of [autoReplySender].
     *
     * Unlike [autoReplySender], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("auto_reply_sender")
    @ExcludeMissing
    fun _autoReplySender(): JsonField<String> = autoReplySender

    /**
     * Returns the raw JSON value of [category].
     *
     * Unlike [category], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("category") @ExcludeMissing fun _category(): JsonField<String> = category

    /**
     * Returns the raw JSON value of [channelStatuses].
     *
     * Unlike [channelStatuses], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("channel_statuses")
    @ExcludeMissing
    fun _channelStatuses(): JsonField<List<TemplateChannelStatus>> = channelStatuses

    /**
     * Returns the raw JSON value of [channels].
     *
     * Unlike [channels], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("channels") @ExcludeMissing fun _channels(): JsonField<List<String>> = channels

    /**
     * Returns the raw JSON value of [contentFormat].
     *
     * Unlike [contentFormat], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("content_format")
    @ExcludeMissing
    fun _contentFormat(): JsonField<String> = contentFormat

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [createdByAgentId].
     *
     * Unlike [createdByAgentId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("created_by_agent_id")
    @ExcludeMissing
    fun _createdByAgentId(): JsonField<String> = createdByAgentId

    /**
     * Returns the raw JSON value of [definition].
     *
     * Unlike [definition], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("definition")
    @ExcludeMissing
    fun _definition(): JsonField<AnyTemplateDefinition> = definition

    /**
     * Returns the raw JSON value of [isPublished].
     *
     * Unlike [isPublished], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("is_published")
    @ExcludeMissing
    fun _isPublished(): JsonField<Boolean> = isPublished

    /**
     * Returns the raw JSON value of [language].
     *
     * Unlike [language], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("language") @ExcludeMissing fun _language(): JsonField<String> = language

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [slug].
     *
     * Unlike [slug], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("slug") @ExcludeMissing fun _slug(): JsonField<String> = slug

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<String> = status

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

    /**
     * Returns the raw JSON value of [variables].
     *
     * Unlike [variables], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("variables") @ExcludeMissing fun _variables(): JsonField<List<String>> = variables

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
        additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [TemplateListItem].
         *
         * The following fields are required:
         * ```java
         * .customerId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [TemplateListItem]. */
    class Builder internal constructor() {

        private var customerId: JsonField<String>? = null
        private var id: JsonField<String> = JsonMissing.of()
        private var autoReplyAction: JsonField<String> = JsonMissing.of()
        private var autoReplyChannel: JsonField<String> = JsonMissing.of()
        private var autoReplyKeywords: JsonField<MutableList<String>>? = null
        private var autoReplyNumberType: JsonField<String> = JsonMissing.of()
        private var autoReplySender: JsonField<String> = JsonMissing.of()
        private var category: JsonField<String> = JsonMissing.of()
        private var channelStatuses: JsonField<MutableList<TemplateChannelStatus>>? = null
        private var channels: JsonField<MutableList<String>>? = null
        private var contentFormat: JsonField<String> = JsonMissing.of()
        private var createdAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var createdByAgentId: JsonField<String> = JsonMissing.of()
        private var definition: JsonField<AnyTemplateDefinition> = JsonMissing.of()
        private var isPublished: JsonField<Boolean> = JsonMissing.of()
        private var language: JsonField<String> = JsonMissing.of()
        private var name: JsonField<String> = JsonMissing.of()
        private var slug: JsonField<String> = JsonMissing.of()
        private var status: JsonField<String> = JsonMissing.of()
        private var updatedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var variables: JsonField<MutableList<String>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(templateListItem: TemplateListItem) = apply {
            customerId = templateListItem.customerId
            id = templateListItem.id
            autoReplyAction = templateListItem.autoReplyAction
            autoReplyChannel = templateListItem.autoReplyChannel
            autoReplyKeywords = templateListItem.autoReplyKeywords.map { it.toMutableList() }
            autoReplyNumberType = templateListItem.autoReplyNumberType
            autoReplySender = templateListItem.autoReplySender
            category = templateListItem.category
            channelStatuses = templateListItem.channelStatuses.map { it.toMutableList() }
            channels = templateListItem.channels.map { it.toMutableList() }
            contentFormat = templateListItem.contentFormat
            createdAt = templateListItem.createdAt
            createdByAgentId = templateListItem.createdByAgentId
            definition = templateListItem.definition
            isPublished = templateListItem.isPublished
            language = templateListItem.language
            name = templateListItem.name
            slug = templateListItem.slug
            status = templateListItem.status
            updatedAt = templateListItem.updatedAt
            variables = templateListItem.variables.map { it.toMutableList() }
            additionalProperties = templateListItem.additionalProperties.toMutableMap()
        }

        /**
         * Which customer owns this — the key's own, or the profile named in x-profile-id. Says
         * whose resource this is, which the resource's own id does not.
         */
        fun customerId(customerId: String) = customerId(JsonField.of(customerId))

        /**
         * Sets [Builder.customerId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.customerId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun customerId(customerId: JsonField<String>) = apply { this.customerId = customerId }

        /** Unique template identifier */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /**
         * Which consent keyword this template answers, when it is one of Sent's auto-replies:
         * OPT_IN, OPT_OUT, HELP, or OTHER for a customer-defined keyword. Null for an ordinary
         * template, and omitted from the response, so its presence is the answer to "is this an
         * auto-reply".
         *
         * Deliberately not required, unlike CustomerId, even though the same "no single mapper"
         * argument applies: NJsonSchema publishes a C# required member in the schema's required
         * array, so the contract would have advertised a field this response omits for every
         * ordinary template, and a generated client could refuse the common case. A compile-time
         * guard is not worth a wrong published contract. Every mapping site sets it explicitly, and
         * TemplateResponseSchemaTests pins the field as optional so it cannot be reintroduced.
         */
        fun autoReplyAction(autoReplyAction: String?) =
            autoReplyAction(JsonField.ofNullable(autoReplyAction))

        /** Alias for calling [Builder.autoReplyAction] with `autoReplyAction.orElse(null)`. */
        fun autoReplyAction(autoReplyAction: Optional<String>) =
            autoReplyAction(autoReplyAction.getOrNull())

        /**
         * Sets [Builder.autoReplyAction] to an arbitrary JSON value.
         *
         * You should usually call [Builder.autoReplyAction] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun autoReplyAction(autoReplyAction: JsonField<String>) = apply {
            this.autoReplyAction = autoReplyAction
        }

        /**
         * Where the auto-reply applies, with auto_reply_number_type and auto_reply_sender: the
         * channel (sms, whatsapp, rcs), on sms narrowed to one number type or one of the account's
         * own numbers. All absent: the whole account. Set when the auto-reply is created, and fixed
         * after.
         */
        fun autoReplyChannel(autoReplyChannel: String?) =
            autoReplyChannel(JsonField.ofNullable(autoReplyChannel))

        /** Alias for calling [Builder.autoReplyChannel] with `autoReplyChannel.orElse(null)`. */
        fun autoReplyChannel(autoReplyChannel: Optional<String>) =
            autoReplyChannel(autoReplyChannel.getOrNull())

        /**
         * Sets [Builder.autoReplyChannel] to an arbitrary JSON value.
         *
         * You should usually call [Builder.autoReplyChannel] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun autoReplyChannel(autoReplyChannel: JsonField<String>) = apply {
            this.autoReplyChannel = autoReplyChannel
        }

        /**
         * The words that trigger the auto-reply, in upper case. Omitted for an ordinary template,
         * like auto_reply_action.
         */
        fun autoReplyKeywords(autoReplyKeywords: List<String>?) =
            autoReplyKeywords(JsonField.ofNullable(autoReplyKeywords))

        /** Alias for calling [Builder.autoReplyKeywords] with `autoReplyKeywords.orElse(null)`. */
        fun autoReplyKeywords(autoReplyKeywords: Optional<List<String>>) =
            autoReplyKeywords(autoReplyKeywords.getOrNull())

        /**
         * Sets [Builder.autoReplyKeywords] to an arbitrary JSON value.
         *
         * You should usually call [Builder.autoReplyKeywords] with a well-typed `List<String>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun autoReplyKeywords(autoReplyKeywords: JsonField<List<String>>) = apply {
            this.autoReplyKeywords = autoReplyKeywords.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [autoReplyKeywords].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addAutoReplyKeyword(autoReplyKeyword: String) = apply {
            autoReplyKeywords =
                (autoReplyKeywords ?: JsonField.of(mutableListOf())).also {
                    checkKnown("autoReplyKeywords", it).add(autoReplyKeyword)
                }
        }

        fun autoReplyNumberType(autoReplyNumberType: String?) =
            autoReplyNumberType(JsonField.ofNullable(autoReplyNumberType))

        /**
         * Alias for calling [Builder.autoReplyNumberType] with `autoReplyNumberType.orElse(null)`.
         */
        fun autoReplyNumberType(autoReplyNumberType: Optional<String>) =
            autoReplyNumberType(autoReplyNumberType.getOrNull())

        /**
         * Sets [Builder.autoReplyNumberType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.autoReplyNumberType] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun autoReplyNumberType(autoReplyNumberType: JsonField<String>) = apply {
            this.autoReplyNumberType = autoReplyNumberType
        }

        fun autoReplySender(autoReplySender: String?) =
            autoReplySender(JsonField.ofNullable(autoReplySender))

        /** Alias for calling [Builder.autoReplySender] with `autoReplySender.orElse(null)`. */
        fun autoReplySender(autoReplySender: Optional<String>) =
            autoReplySender(autoReplySender.getOrNull())

        /**
         * Sets [Builder.autoReplySender] to an arbitrary JSON value.
         *
         * You should usually call [Builder.autoReplySender] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun autoReplySender(autoReplySender: JsonField<String>) = apply {
            this.autoReplySender = autoReplySender
        }

        /** Template category: MARKETING, UTILITY, AUTHENTICATION */
        fun category(category: String) = category(JsonField.of(category))

        /**
         * Sets [Builder.category] to an arbitrary JSON value.
         *
         * You should usually call [Builder.category] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun category(category: JsonField<String>) = apply { this.category = category }

        /**
         * Where the template stands on each channel it was submitted for, in canonical order (sms,
         * whatsapp, rcs, mms). A channel sends the template only while its entry is APPROVED,
         * whatever status says of the template as a whole. Empty for a template that was never
         * submitted. GET /v3/templates/{id} has it per version, in versions.
         */
        fun channelStatuses(channelStatuses: List<TemplateChannelStatus>) =
            channelStatuses(JsonField.of(channelStatuses))

        /**
         * Sets [Builder.channelStatuses] to an arbitrary JSON value.
         *
         * You should usually call [Builder.channelStatuses] with a well-typed
         * `List<TemplateChannelStatus>` value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun channelStatuses(channelStatuses: JsonField<List<TemplateChannelStatus>>) = apply {
            this.channelStatuses = channelStatuses.map { it.toMutableList() }
        }

        /**
         * Adds a single [TemplateChannelStatus] to [channelStatuses].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addChannelStatus(channelStatus: TemplateChannelStatus) = apply {
            channelStatuses =
                (channelStatuses ?: JsonField.of(mutableListOf())).also {
                    checkKnown("channelStatuses", it).add(channelStatus)
                }
        }

        /**
         * The channels this template's definition can render on, in canonical order: sms, whatsapp,
         * rcs, mms.
         *
         * Derived from the definition's body, mirroring each channel's send-time fallback chain, so
         * a channel is listed only when a real body would be produced for it: SMS reads sms ??
         * multiChannel, WhatsApp reads whatsapp ?? multiChannel, and RCS and MMS read rcs ??
         * multiChannel ?? sms and mms ?? multiChannel ?? sms. A multiChannel body therefore reports
         * all four, and the extra SMS fallback is why an sms/whatsapp pair reports RCS and MMS too.
         *
         * This says what the content can render on, not what may be sent: sending also needs the
         * template approved for that channel, and MMS needs an attachment, from media_urls or the
         * template's mms body.
         */
        fun channels(channels: List<String>?) = channels(JsonField.ofNullable(channels))

        /** Alias for calling [Builder.channels] with `channels.orElse(null)`. */
        fun channels(channels: Optional<List<String>>) = channels(channels.getOrNull())

        /**
         * Sets [Builder.channels] to an arbitrary JSON value.
         *
         * You should usually call [Builder.channels] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun channels(channels: JsonField<List<String>>) = apply {
            this.channels = channels.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [channels].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addChannel(channel: String) = apply {
            channels =
                (channels ?: JsonField.of(mutableListOf())).also {
                    checkKnown("channels", it).add(channel)
                }
        }

        /** legacy for a template with a definition, or content for one written as content (STL) */
        fun contentFormat(contentFormat: String) = contentFormat(JsonField.of(contentFormat))

        /**
         * Sets [Builder.contentFormat] to an arbitrary JSON value.
         *
         * You should usually call [Builder.contentFormat] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun contentFormat(contentFormat: JsonField<String>) = apply {
            this.contentFormat = contentFormat
        }

        /** When the template was created */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /**
         * The agent that created this template, or null when every agent of the account can use it.
         * Read-only: set by Sent when a deployed agent, or the Composer for the agent it builds,
         * creates the template, and never changed afterwards.
         */
        fun createdByAgentId(createdByAgentId: String?) =
            createdByAgentId(JsonField.ofNullable(createdByAgentId))

        /** Alias for calling [Builder.createdByAgentId] with `createdByAgentId.orElse(null)`. */
        fun createdByAgentId(createdByAgentId: Optional<String>) =
            createdByAgentId(createdByAgentId.getOrNull())

        /**
         * Sets [Builder.createdByAgentId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdByAgentId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdByAgentId(createdByAgentId: JsonField<String>) = apply {
            this.createdByAgentId = createdByAgentId
        }

        /**
         * What a template sends: a legacy definition, or an STL document (an object with
         * `stlVersion`).
         */
        fun definition(definition: AnyTemplateDefinition?) =
            definition(JsonField.ofNullable(definition))

        /** Alias for calling [Builder.definition] with `definition.orElse(null)`. */
        fun definition(definition: Optional<AnyTemplateDefinition>) =
            definition(definition.getOrNull())

        /**
         * Sets [Builder.definition] to an arbitrary JSON value.
         *
         * You should usually call [Builder.definition] with a well-typed [AnyTemplateDefinition]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun definition(definition: JsonField<AnyTemplateDefinition>) = apply {
            this.definition = definition
        }

        /**
         * Alias for calling [definition] with
         * `AnyTemplateDefinition.ofTemplateDefinition(templateDefinition)`.
         */
        fun definition(templateDefinition: TemplateDefinition) =
            definition(AnyTemplateDefinition.ofTemplateDefinition(templateDefinition))

        /**
         * Alias for calling [definition] with `AnyTemplateDefinition.ofStlDocument(stlDocument)`.
         */
        fun definition(stlDocument: StlDocument) =
            definition(AnyTemplateDefinition.ofStlDocument(stlDocument))

        /** Whether the template is published and active */
        fun isPublished(isPublished: Boolean) = isPublished(JsonField.of(isPublished))

        /**
         * Sets [Builder.isPublished] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isPublished] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isPublished(isPublished: JsonField<Boolean>) = apply { this.isPublished = isPublished }

        /** Template language code (e.g., en_US) */
        fun language(language: String) = language(JsonField.of(language))

        /**
         * Sets [Builder.language] to an arbitrary JSON value.
         *
         * You should usually call [Builder.language] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun language(language: JsonField<String>) = apply { this.language = language }

        /** Template display name */
        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        /**
         * The template's slug: a stable, URL-safe name a send can use in place of the id
         * (template.slug on POST /v3/messages). Given at creation from the name and never changed.
         */
        fun slug(slug: String?) = slug(JsonField.ofNullable(slug))

        /** Alias for calling [Builder.slug] with `slug.orElse(null)`. */
        fun slug(slug: Optional<String>) = slug(slug.getOrNull())

        /**
         * Sets [Builder.slug] to an arbitrary JSON value.
         *
         * You should usually call [Builder.slug] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun slug(slug: JsonField<String>) = apply { this.slug = slug }

        /**
         * Template status: DRAFT, PENDING, APPROVED, REJECTED, PAUSED, DISABLED or REVOKED. A
         * template created with submit_for_review: false starts as DRAFT and stays there until it
         * is submitted.
         *
         * Describes what the template sends, as do channels and variables: while an edit of an
         * approved template is in review, or after it was rejected, the template stays APPROVED and
         * keeps sending its approved content, and GET /v3/templates/{id} lists the edit in
         * versions.
         */
        fun status(status: String) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun status(status: JsonField<String>) = apply { this.status = status }

        /** When the template was last updated */
        fun updatedAt(updatedAt: OffsetDateTime?) = updatedAt(JsonField.ofNullable(updatedAt))

        /** Alias for calling [Builder.updatedAt] with `updatedAt.orElse(null)`. */
        fun updatedAt(updatedAt: Optional<OffsetDateTime>) = updatedAt(updatedAt.getOrNull())

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

        /** Template variables for personalization */
        fun variables(variables: List<String>?) = variables(JsonField.ofNullable(variables))

        /** Alias for calling [Builder.variables] with `variables.orElse(null)`. */
        fun variables(variables: Optional<List<String>>) = variables(variables.getOrNull())

        /**
         * Sets [Builder.variables] to an arbitrary JSON value.
         *
         * You should usually call [Builder.variables] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun variables(variables: JsonField<List<String>>) = apply {
            this.variables = variables.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [variables].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addVariable(variable: String) = apply {
            variables =
                (variables ?: JsonField.of(mutableListOf())).also {
                    checkKnown("variables", it).add(variable)
                }
        }

        fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.clear()
            putAllAdditionalProperties(additionalProperties)
        }

        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
            additionalProperties.put(key, value)
        }

        fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.putAll(additionalProperties)
        }

        fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalProperty)
        }

        /**
         * Returns an immutable instance of [TemplateListItem].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .customerId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): TemplateListItem =
            TemplateListItem(
                checkRequired("customerId", customerId),
                id,
                autoReplyAction,
                autoReplyChannel,
                (autoReplyKeywords ?: JsonMissing.of()).map { it.toImmutable() },
                autoReplyNumberType,
                autoReplySender,
                category,
                (channelStatuses ?: JsonMissing.of()).map { it.toImmutable() },
                (channels ?: JsonMissing.of()).map { it.toImmutable() },
                contentFormat,
                createdAt,
                createdByAgentId,
                definition,
                isPublished,
                language,
                name,
                slug,
                status,
                updatedAt,
                (variables ?: JsonMissing.of()).map { it.toImmutable() },
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws SentInvalidDataException if any value type in this object doesn't match its expected
     *   type.
     */
    fun validate(): TemplateListItem = apply {
        if (validated) {
            return@apply
        }

        customerId()
        id()
        autoReplyAction()
        autoReplyChannel()
        autoReplyKeywords()
        autoReplyNumberType()
        autoReplySender()
        category()
        channelStatuses().ifPresent { it.forEach { it.validate() } }
        channels()
        contentFormat()
        createdAt()
        createdByAgentId()
        definition().ifPresent { it.validate() }
        isPublished()
        language()
        name()
        slug()
        status()
        updatedAt()
        variables()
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
        (if (customerId.asKnown().isPresent) 1 else 0) +
            (if (id.asKnown().isPresent) 1 else 0) +
            (if (autoReplyAction.asKnown().isPresent) 1 else 0) +
            (if (autoReplyChannel.asKnown().isPresent) 1 else 0) +
            (autoReplyKeywords.asKnown().getOrNull()?.size ?: 0) +
            (if (autoReplyNumberType.asKnown().isPresent) 1 else 0) +
            (if (autoReplySender.asKnown().isPresent) 1 else 0) +
            (if (category.asKnown().isPresent) 1 else 0) +
            (channelStatuses.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (channels.asKnown().getOrNull()?.size ?: 0) +
            (if (contentFormat.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (if (createdByAgentId.asKnown().isPresent) 1 else 0) +
            (definition.asKnown().getOrNull()?.validity() ?: 0) +
            (if (isPublished.asKnown().isPresent) 1 else 0) +
            (if (language.asKnown().isPresent) 1 else 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (if (slug.asKnown().isPresent) 1 else 0) +
            (if (status.asKnown().isPresent) 1 else 0) +
            (if (updatedAt.asKnown().isPresent) 1 else 0) +
            (variables.asKnown().getOrNull()?.size ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TemplateListItem &&
            customerId == other.customerId &&
            id == other.id &&
            autoReplyAction == other.autoReplyAction &&
            autoReplyChannel == other.autoReplyChannel &&
            autoReplyKeywords == other.autoReplyKeywords &&
            autoReplyNumberType == other.autoReplyNumberType &&
            autoReplySender == other.autoReplySender &&
            category == other.category &&
            channelStatuses == other.channelStatuses &&
            channels == other.channels &&
            contentFormat == other.contentFormat &&
            createdAt == other.createdAt &&
            createdByAgentId == other.createdByAgentId &&
            definition == other.definition &&
            isPublished == other.isPublished &&
            language == other.language &&
            name == other.name &&
            slug == other.slug &&
            status == other.status &&
            updatedAt == other.updatedAt &&
            variables == other.variables &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            customerId,
            id,
            autoReplyAction,
            autoReplyChannel,
            autoReplyKeywords,
            autoReplyNumberType,
            autoReplySender,
            category,
            channelStatuses,
            channels,
            contentFormat,
            createdAt,
            createdByAgentId,
            definition,
            isPublished,
            language,
            name,
            slug,
            status,
            updatedAt,
            variables,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "TemplateListItem{customerId=$customerId, id=$id, autoReplyAction=$autoReplyAction, autoReplyChannel=$autoReplyChannel, autoReplyKeywords=$autoReplyKeywords, autoReplyNumberType=$autoReplyNumberType, autoReplySender=$autoReplySender, category=$category, channelStatuses=$channelStatuses, channels=$channels, contentFormat=$contentFormat, createdAt=$createdAt, createdByAgentId=$createdByAgentId, definition=$definition, isPublished=$isPublished, language=$language, name=$name, slug=$slug, status=$status, updatedAt=$updatedAt, variables=$variables, additionalProperties=$additionalProperties}"
}
