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
import dm.sent.core.ExcludeMissing
import dm.sent.core.JsonField
import dm.sent.core.JsonMissing
import dm.sent.core.JsonValue
import dm.sent.core.allMaxBy
import dm.sent.core.checkKnown
import dm.sent.core.checkRequired
import dm.sent.core.getOrThrow
import dm.sent.core.toImmutable
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.templates.Template
import dm.sent.models.templates.TemplateDefinition
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Template response for v3 API */
class Template @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val customerId: JsonField<String>,
    private val id: JsonField<String>,
    private val autoReplyAction: JsonField<String>,
    private val autoReplyChannel: JsonField<String>,
    private val autoReplyNumberType: JsonField<String>,
    private val autoReplySender: JsonField<String>,
    private val category: JsonField<String>,
    private val channels: JsonField<List<String>>,
    private val contentFormat: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val definition: JsonField<Definition>,
    private val isPublished: JsonField<Boolean>,
    private val language: JsonField<String>,
    private val name: JsonField<String>,
    private val pending: JsonField<Pending>,
    private val slug: JsonField<String>,
    private val status: JsonField<String>,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val variables: JsonField<List<String>>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("customer_id") @ExcludeMissing customerId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("auto_reply_action") @ExcludeMissing autoReplyAction: JsonField<String> = JsonMissing.of(),
        @JsonProperty("auto_reply_channel") @ExcludeMissing autoReplyChannel: JsonField<String> = JsonMissing.of(),
        @JsonProperty("auto_reply_number_type") @ExcludeMissing autoReplyNumberType: JsonField<String> = JsonMissing.of(),
        @JsonProperty("auto_reply_sender") @ExcludeMissing autoReplySender: JsonField<String> = JsonMissing.of(),
        @JsonProperty("category") @ExcludeMissing category: JsonField<String> = JsonMissing.of(),
        @JsonProperty("channels") @ExcludeMissing channels: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("content_format") @ExcludeMissing contentFormat: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at") @ExcludeMissing createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("definition") @ExcludeMissing definition: JsonField<Definition> = JsonMissing.of(),
        @JsonProperty("is_published") @ExcludeMissing isPublished: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("language") @ExcludeMissing language: JsonField<String> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("pending") @ExcludeMissing pending: JsonField<Pending> = JsonMissing.of(),
        @JsonProperty("slug") @ExcludeMissing slug: JsonField<String> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<String> = JsonMissing.of(),
        @JsonProperty("updated_at") @ExcludeMissing updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("variables") @ExcludeMissing variables: JsonField<List<String>> = JsonMissing.of()
    ) : this(
      customerId,
      id,
      autoReplyAction,
      autoReplyChannel,
      autoReplyNumberType,
      autoReplySender,
      category,
      channels,
      contentFormat,
      createdAt,
      definition,
      isPublished,
      language,
      name,
      pending,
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
     * @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun customerId(): String = customerId.getRequired("customer_id")

    /**
     * Unique template identifier
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun id(): Optional<String> = id.getOptional("id")

    /**
     * Which consent keyword this template answers, when it is one of Sent's auto-replies:
     * OPT_IN, OPT_OUT, HELP, or OTHER for a customer-defined keyword.
     * Null for an ordinary template, and omitted from the response, so its presence is the answer to
     * "is this an auto-reply".
     *
     * Deliberately not required, unlike CustomerId, even though the
     * same "no single mapper" argument applies: NJsonSchema publishes a C# required member in the
     * schema's required array, so the contract would have advertised a field this response omits
     * for every ordinary template, and a generated client could refuse the common case. A compile-time
     * guard is not worth a wrong published contract. Every mapping site sets it explicitly, and
     * TemplateResponseSchemaTests pins the field as optional so it cannot be reintroduced.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun autoReplyAction(): Optional<String> = autoReplyAction.getOptional("auto_reply_action")

    /**
     * Where the auto-reply applies, with auto_reply_number_type and auto_reply_sender: the
     * channel (sms, whatsapp, rcs), on sms narrowed to one number type or one
     * of the account's own numbers. All absent: the whole account. Read-only here; set in the dashboard.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun autoReplyChannel(): Optional<String> = autoReplyChannel.getOptional("auto_reply_channel")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun autoReplyNumberType(): Optional<String> = autoReplyNumberType.getOptional("auto_reply_number_type")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun autoReplySender(): Optional<String> = autoReplySender.getOptional("auto_reply_sender")

    /**
     * Template category: MARKETING, UTILITY, AUTHENTICATION
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun category(): Optional<String> = category.getOptional("category")

    /**
     * The channels this template's definition can render on, in canonical order: sms,
     * whatsapp, rcs, mms.
     *
     * Derived from the definition's body, mirroring each channel's send-time fallback chain, so a
     * channel is listed only when a real body would be produced for it: SMS reads
     * sms ?? multiChannel, WhatsApp reads whatsapp ?? multiChannel, and RCS and MMS read
     * rcs ?? multiChannel ?? sms and mms ?? multiChannel ?? sms. A multiChannel
     * body therefore reports all four, and the extra SMS fallback is why an sms/whatsapp
     * pair reports RCS and MMS too.
     *
     * This says what the content can render on, not what may be sent: sending also needs the
     * template approved for that channel, and MMS needs an attachment, from media_urls or the
     * template's mms body.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun channels(): Optional<List<String>> = channels.getOptional("channels")

    /**
     * legacy for a template with a definition, or content for one written as content (STL)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun contentFormat(): Optional<String> = contentFormat.getOptional("content_format")

    /**
     * When the template was created
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): Optional<OffsetDateTime> = createdAt.getOptional("created_at")

    /**
     * The template's content per channel, in the shape a create or an update takes, so a caller can
     * read what the template says before it sends it.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun definition(): Optional<Definition> = definition.getOptional("definition")

    /**
     * Whether the template is published and active
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun isPublished(): Optional<Boolean> = isPublished.getOptional("is_published")

    /**
     * Template language code (e.g., en_US)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun language(): Optional<String> = language.getOptional("language")

    /**
     * Template display name
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun name(): Optional<String> = name.getOptional("name")

    /**
     * List and detail reads can return a newer version awaiting review (PENDING) or rejected
     * (REJECTED). Null otherwise, including on creation and update.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun pending(): Optional<Pending> = pending.getOptional("pending")

    /**
     * The template's slug: a stable, URL-safe name a send can use in place of the id (template.slug on
     * POST /v3/messages). Given at creation from the name and never changed.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun slug(): Optional<String> = slug.getOptional("slug")

    /**
     * Template status: DRAFT, PENDING, APPROVED, REJECTED, PAUSED, DISABLED or REVOKED. A template created with
     * submit_for_review: false starts as DRAFT and stays there until it is submitted.
     *
     * Describes what the template sends, as do channels and variables: while an edit of an approved
     * template is in review, or after it was rejected, the template stays APPROVED and keeps sending its approved
     * content, and the edit is described by pending.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun status(): Optional<String> = status.getOptional("status")

    /**
     * When the template was last updated
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun updatedAt(): Optional<OffsetDateTime> = updatedAt.getOptional("updated_at")

    /**
     * Template variables for personalization
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun variables(): Optional<List<String>> = variables.getOptional("variables")

    /**
     * Returns the raw JSON value of [customerId].
     *
     * Unlike [customerId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("customer_id")
    @ExcludeMissing
    fun _customerId(): JsonField<String> = customerId

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id")
    @ExcludeMissing
    fun _id(): JsonField<String> = id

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
     * Unlike [autoReplyChannel], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("auto_reply_channel")
    @ExcludeMissing
    fun _autoReplyChannel(): JsonField<String> = autoReplyChannel

    /**
     * Returns the raw JSON value of [autoReplyNumberType].
     *
     * Unlike [autoReplyNumberType], this method doesn't throw if the JSON field has an unexpected type.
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
    @JsonProperty("category")
    @ExcludeMissing
    fun _category(): JsonField<String> = category

    /**
     * Returns the raw JSON value of [channels].
     *
     * Unlike [channels], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("channels")
    @ExcludeMissing
    fun _channels(): JsonField<List<String>> = channels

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
     * Returns the raw JSON value of [definition].
     *
     * Unlike [definition], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("definition")
    @ExcludeMissing
    fun _definition(): JsonField<Definition> = definition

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
    @JsonProperty("language")
    @ExcludeMissing
    fun _language(): JsonField<String> = language

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name")
    @ExcludeMissing
    fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [pending].
     *
     * Unlike [pending], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("pending")
    @ExcludeMissing
    fun _pending(): JsonField<Pending> = pending

    /**
     * Returns the raw JSON value of [slug].
     *
     * Unlike [slug], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("slug")
    @ExcludeMissing
    fun _slug(): JsonField<String> = slug

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status")
    @ExcludeMissing
    fun _status(): JsonField<String> = status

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
    @JsonProperty("variables")
    @ExcludeMissing
    fun _variables(): JsonField<List<String>> = variables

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
         * Returns a mutable builder for constructing an instance of [Template].
         *
         * The following fields are required:
         *
         * ```java
         * .customerId()
         * ```
         */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [Template]. */
    class Builder internal constructor() {

        private var customerId: JsonField<String>? = null
        private var id: JsonField<String> = JsonMissing.of()
        private var autoReplyAction: JsonField<String> = JsonMissing.of()
        private var autoReplyChannel: JsonField<String> = JsonMissing.of()
        private var autoReplyNumberType: JsonField<String> = JsonMissing.of()
        private var autoReplySender: JsonField<String> = JsonMissing.of()
        private var category: JsonField<String> = JsonMissing.of()
        private var channels: JsonField<MutableList<String>>? = null
        private var contentFormat: JsonField<String> = JsonMissing.of()
        private var createdAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var definition: JsonField<Definition> = JsonMissing.of()
        private var isPublished: JsonField<Boolean> = JsonMissing.of()
        private var language: JsonField<String> = JsonMissing.of()
        private var name: JsonField<String> = JsonMissing.of()
        private var pending: JsonField<Pending> = JsonMissing.of()
        private var slug: JsonField<String> = JsonMissing.of()
        private var status: JsonField<String> = JsonMissing.of()
        private var updatedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var variables: JsonField<MutableList<String>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(template: Template) =
            apply {
                customerId = template.customerId
                id = template.id
                autoReplyAction = template.autoReplyAction
                autoReplyChannel = template.autoReplyChannel
                autoReplyNumberType = template.autoReplyNumberType
                autoReplySender = template.autoReplySender
                category = template.category
                channels = template.channels.map { it.toMutableList() }
                contentFormat = template.contentFormat
                createdAt = template.createdAt
                definition = template.definition
                isPublished = template.isPublished
                language = template.language
                name = template.name
                pending = template.pending
                slug = template.slug
                status = template.status
                updatedAt = template.updatedAt
                variables = template.variables.map { it.toMutableList() }
                additionalProperties = template.additionalProperties.toMutableMap()
            }

        /**
         * Which customer owns this — the key's own, or the profile named in x-profile-id. Says whose
         * resource this is, which the resource's own id does not.
         */
        fun customerId(customerId: String) = customerId(JsonField.of(customerId))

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

        /** Unique template identifier */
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
         * Which consent keyword this template answers, when it is one of Sent's auto-replies:
         * OPT_IN, OPT_OUT, HELP, or OTHER for a customer-defined keyword.
         * Null for an ordinary template, and omitted from the response, so its presence is the answer to
         * "is this an auto-reply".
         *
         * Deliberately not required, unlike CustomerId, even though the
         * same "no single mapper" argument applies: NJsonSchema publishes a C# required member in the
         * schema's required array, so the contract would have advertised a field this response omits
         * for every ordinary template, and a generated client could refuse the common case. A compile-time
         * guard is not worth a wrong published contract. Every mapping site sets it explicitly, and
         * TemplateResponseSchemaTests pins the field as optional so it cannot be reintroduced.
         */
        fun autoReplyAction(autoReplyAction: String?) = autoReplyAction(JsonField.ofNullable(autoReplyAction))

        /** Alias for calling [Builder.autoReplyAction] with `autoReplyAction.orElse(null)`. */
        fun autoReplyAction(autoReplyAction: Optional<String>) = autoReplyAction(autoReplyAction.getOrNull())

        /**
         * Sets [Builder.autoReplyAction] to an arbitrary JSON value.
         *
         * You should usually call [Builder.autoReplyAction] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun autoReplyAction(autoReplyAction: JsonField<String>) =
            apply {
                this.autoReplyAction = autoReplyAction
            }

        /**
         * Where the auto-reply applies, with auto_reply_number_type and auto_reply_sender: the
         * channel (sms, whatsapp, rcs), on sms narrowed to one number type or one
         * of the account's own numbers. All absent: the whole account. Read-only here; set in the dashboard.
         */
        fun autoReplyChannel(autoReplyChannel: String?) = autoReplyChannel(JsonField.ofNullable(autoReplyChannel))

        /** Alias for calling [Builder.autoReplyChannel] with `autoReplyChannel.orElse(null)`. */
        fun autoReplyChannel(autoReplyChannel: Optional<String>) = autoReplyChannel(autoReplyChannel.getOrNull())

        /**
         * Sets [Builder.autoReplyChannel] to an arbitrary JSON value.
         *
         * You should usually call [Builder.autoReplyChannel] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun autoReplyChannel(autoReplyChannel: JsonField<String>) =
            apply {
                this.autoReplyChannel = autoReplyChannel
            }

        fun autoReplyNumberType(autoReplyNumberType: String?) = autoReplyNumberType(JsonField.ofNullable(autoReplyNumberType))

        /** Alias for calling [Builder.autoReplyNumberType] with `autoReplyNumberType.orElse(null)`. */
        fun autoReplyNumberType(autoReplyNumberType: Optional<String>) = autoReplyNumberType(autoReplyNumberType.getOrNull())

        /**
         * Sets [Builder.autoReplyNumberType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.autoReplyNumberType] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun autoReplyNumberType(autoReplyNumberType: JsonField<String>) =
            apply {
                this.autoReplyNumberType = autoReplyNumberType
            }

        fun autoReplySender(autoReplySender: String?) = autoReplySender(JsonField.ofNullable(autoReplySender))

        /** Alias for calling [Builder.autoReplySender] with `autoReplySender.orElse(null)`. */
        fun autoReplySender(autoReplySender: Optional<String>) = autoReplySender(autoReplySender.getOrNull())

        /**
         * Sets [Builder.autoReplySender] to an arbitrary JSON value.
         *
         * You should usually call [Builder.autoReplySender] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun autoReplySender(autoReplySender: JsonField<String>) =
            apply {
                this.autoReplySender = autoReplySender
            }

        /** Template category: MARKETING, UTILITY, AUTHENTICATION */
        fun category(category: String) = category(JsonField.of(category))

        /**
         * Sets [Builder.category] to an arbitrary JSON value.
         *
         * You should usually call [Builder.category] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun category(category: JsonField<String>) =
            apply {
                this.category = category
            }

        /**
         * The channels this template's definition can render on, in canonical order: sms,
         * whatsapp, rcs, mms.
         *
         * Derived from the definition's body, mirroring each channel's send-time fallback chain, so a
         * channel is listed only when a real body would be produced for it: SMS reads
         * sms ?? multiChannel, WhatsApp reads whatsapp ?? multiChannel, and RCS and MMS read
         * rcs ?? multiChannel ?? sms and mms ?? multiChannel ?? sms. A multiChannel
         * body therefore reports all four, and the extra SMS fallback is why an sms/whatsapp
         * pair reports RCS and MMS too.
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
         * You should usually call [Builder.channels] with a well-typed `List<String>` value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun channels(channels: JsonField<List<String>>) =
            apply {
                this.channels = channels.map { it.toMutableList() }
            }

        /**
         * Adds a single [String] to [channels].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addChannel(channel: String) =
            apply {
                channels = (channels ?: JsonField.of(mutableListOf())).also {
                    checkKnown("channels", it).add(channel)
                }
            }

        /** legacy for a template with a definition, or content for one written as content (STL) */
        fun contentFormat(contentFormat: String) = contentFormat(JsonField.of(contentFormat))

        /**
         * Sets [Builder.contentFormat] to an arbitrary JSON value.
         *
         * You should usually call [Builder.contentFormat] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun contentFormat(contentFormat: JsonField<String>) =
            apply {
                this.contentFormat = contentFormat
            }

        /** When the template was created */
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

        /**
         * The template's content per channel, in the shape a create or an update takes, so a caller can
         * read what the template says before it sends it.
         */
        fun definition(definition: Definition?) = definition(JsonField.ofNullable(definition))

        /** Alias for calling [Builder.definition] with `definition.orElse(null)`. */
        fun definition(definition: Optional<Definition>) = definition(definition.getOrNull())

        /**
         * Sets [Builder.definition] to an arbitrary JSON value.
         *
         * You should usually call [Builder.definition] with a well-typed [Definition] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun definition(definition: JsonField<Definition>) =
            apply {
                this.definition = definition
            }

        /** Alias for calling [definition] with `Definition.ofTemplate(template)`. */
        fun definition(template: TemplateDefinition) = definition(Definition.ofTemplate(template))

        /** Alias for calling [definition] with `Definition.ofJsonValue(jsonValue)`. */
        fun definition(jsonValue: JsonValue) = definition(Definition.ofJsonValue(jsonValue))

        /** Whether the template is published and active */
        fun isPublished(isPublished: Boolean) = isPublished(JsonField.of(isPublished))

        /**
         * Sets [Builder.isPublished] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isPublished] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun isPublished(isPublished: JsonField<Boolean>) =
            apply {
                this.isPublished = isPublished
            }

        /** Template language code (e.g., en_US) */
        fun language(language: String) = language(JsonField.of(language))

        /**
         * Sets [Builder.language] to an arbitrary JSON value.
         *
         * You should usually call [Builder.language] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun language(language: JsonField<String>) =
            apply {
                this.language = language
            }

        /** Template display name */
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
         * List and detail reads can return a newer version awaiting review (PENDING) or rejected
         * (REJECTED). Null otherwise, including on creation and update.
         */
        fun pending(pending: Pending?) = pending(JsonField.ofNullable(pending))

        /** Alias for calling [Builder.pending] with `pending.orElse(null)`. */
        fun pending(pending: Optional<Pending>) = pending(pending.getOrNull())

        /**
         * Sets [Builder.pending] to an arbitrary JSON value.
         *
         * You should usually call [Builder.pending] with a well-typed [Pending] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun pending(pending: JsonField<Pending>) =
            apply {
                this.pending = pending
            }

        /** Alias for calling [pending] with `Pending.ofSentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse(sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse)`. */
        fun pending(sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse: Pending.SentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse) = pending(Pending.ofSentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse(sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse))

        /** Alias for calling [pending] with `Pending.ofJsonValue(jsonValue)`. */
        fun pending(jsonValue: JsonValue) = pending(Pending.ofJsonValue(jsonValue))

        /**
         * The template's slug: a stable, URL-safe name a send can use in place of the id (template.slug on
         * POST /v3/messages). Given at creation from the name and never changed.
         */
        fun slug(slug: String?) = slug(JsonField.ofNullable(slug))

        /** Alias for calling [Builder.slug] with `slug.orElse(null)`. */
        fun slug(slug: Optional<String>) = slug(slug.getOrNull())

        /**
         * Sets [Builder.slug] to an arbitrary JSON value.
         *
         * You should usually call [Builder.slug] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun slug(slug: JsonField<String>) =
            apply {
                this.slug = slug
            }

        /**
         * Template status: DRAFT, PENDING, APPROVED, REJECTED, PAUSED, DISABLED or REVOKED. A template created with
         * submit_for_review: false starts as DRAFT and stays there until it is submitted.
         *
         * Describes what the template sends, as do channels and variables: while an edit of an approved
         * template is in review, or after it was rejected, the template stays APPROVED and keeps sending its approved
         * content, and the edit is described by pending.
         */
        fun status(status: String) = status(JsonField.of(status))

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

        /** When the template was last updated */
        fun updatedAt(updatedAt: OffsetDateTime?) = updatedAt(JsonField.ofNullable(updatedAt))

        /** Alias for calling [Builder.updatedAt] with `updatedAt.orElse(null)`. */
        fun updatedAt(updatedAt: Optional<OffsetDateTime>) = updatedAt(updatedAt.getOrNull())

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) =
            apply {
                this.updatedAt = updatedAt
            }

        /** Template variables for personalization */
        fun variables(variables: List<String>?) = variables(JsonField.ofNullable(variables))

        /** Alias for calling [Builder.variables] with `variables.orElse(null)`. */
        fun variables(variables: Optional<List<String>>) = variables(variables.getOrNull())

        /**
         * Sets [Builder.variables] to an arbitrary JSON value.
         *
         * You should usually call [Builder.variables] with a well-typed `List<String>` value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun variables(variables: JsonField<List<String>>) =
            apply {
                this.variables = variables.map { it.toMutableList() }
            }

        /**
         * Adds a single [String] to [variables].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addVariable(variable: String) =
            apply {
                variables = (variables ?: JsonField.of(mutableListOf())).also {
                    checkKnown("variables", it).add(variable)
                }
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
         * Returns an immutable instance of [Template].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         *
         * ```java
         * .customerId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): Template =
            Template(
              checkRequired(
                "customerId", customerId
              ),
              id,
              autoReplyAction,
              autoReplyChannel,
              autoReplyNumberType,
              autoReplySender,
              category,
              (channels?: JsonMissing.of()).map { it.toImmutable() },
              contentFormat,
              createdAt,
              definition,
              isPublished,
              language,
              name,
              pending,
              slug,
              status,
              updatedAt,
              (variables?: JsonMissing.of()).map { it.toImmutable() },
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
    fun validate(): Template =
        apply {
            if (validated) {
              return@apply
            }

            customerId()
            id()
            autoReplyAction()
            autoReplyChannel()
            autoReplyNumberType()
            autoReplySender()
            category()
            channels()
            contentFormat()
            createdAt()
            definition().ifPresent { it.validate() }
            isPublished()
            language()
            name()
            pending().ifPresent { it.validate() }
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
    internal fun validity(): Int = (if (customerId.asKnown().isPresent) 1 else 0) + (if (id.asKnown().isPresent) 1 else 0) + (if (autoReplyAction.asKnown().isPresent) 1 else 0) + (if (autoReplyChannel.asKnown().isPresent) 1 else 0) + (if (autoReplyNumberType.asKnown().isPresent) 1 else 0) + (if (autoReplySender.asKnown().isPresent) 1 else 0) + (if (category.asKnown().isPresent) 1 else 0) + (channels.asKnown().getOrNull()?.size ?: 0) + (if (contentFormat.asKnown().isPresent) 1 else 0) + (if (createdAt.asKnown().isPresent) 1 else 0) + (definition.asKnown().getOrNull()?.validity() ?: 0) + (if (isPublished.asKnown().isPresent) 1 else 0) + (if (language.asKnown().isPresent) 1 else 0) + (if (name.asKnown().isPresent) 1 else 0) + (pending.asKnown().getOrNull()?.validity() ?: 0) + (if (slug.asKnown().isPresent) 1 else 0) + (if (status.asKnown().isPresent) 1 else 0) + (if (updatedAt.asKnown().isPresent) 1 else 0) + (variables.asKnown().getOrNull()?.size ?: 0)

    /**
     * The template's content per channel, in the shape a create or an update takes, so a caller can
     * read what the template says before it sends it.
     */
    @JsonDeserialize(using = Definition.Deserializer::class)
    @JsonSerialize(using = Definition.Serializer::class)
    class Definition private constructor(
        private val template: TemplateDefinition? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /** Complete definition of a message template including header, body, footer, and buttons */
        fun template(): Optional<TemplateDefinition> = Optional.ofNullable(template)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isTemplate(): Boolean = template != null

        fun isJsonValue(): Boolean = jsonValue != null

        /** Complete definition of a message template including header, body, footer, and buttons */
        fun asTemplate(): TemplateDefinition = template.getOrThrow("template")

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
         * Optional<String> result = definition.accept(new Definition.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitTemplate(TemplateDefinition template) {
         *         return Optional.of(template.toString());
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
                template != null -> visitor.visitTemplate(template)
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
        fun validate(): Definition =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitTemplate(template: TemplateDefinition) {
                      template.validate()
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
                override fun visitTemplate(template: TemplateDefinition) = template.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Definition && template == other.template && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(template, jsonValue)

        override fun toString(): String =
            when {
                template != null -> "Definition{template=$template}"
                jsonValue != null -> "Definition{jsonValue=$jsonValue}"
                _json != null -> "Definition{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Definition")
            }

        companion object {

            /** Complete definition of a message template including header, body, footer, and buttons */
            @JvmStatic
            fun ofTemplate(template: TemplateDefinition) = Definition(template = template)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Definition(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Definition] to a value of type [T]. */
        interface Visitor<out T> {

            /** Complete definition of a message template including header, body, footer, and buttons */
            fun visitTemplate(template: TemplateDefinition): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Definition] to a value of type [T].
             *
             * An instance of [Definition] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Definition: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Definition>(Definition::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Definition {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<TemplateDefinition>())
                          ?.let {
                              Definition(template = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Definition(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Definition(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Definition>(Definition::class) {

            override fun serialize(value: Definition, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.template != null -> generator.writeObject(value.template)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Definition")
              }
            }
        }
    }

    /**
     * List and detail reads can return a newer version awaiting review (PENDING) or rejected
     * (REJECTED). Null otherwise, including on creation and update.
     */
    @JsonDeserialize(using = Pending.Deserializer::class)
    @JsonSerialize(using = Pending.Serializer::class)
    class Pending private constructor(
        private val sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse: SentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /** An edit of a template that is not what the template sends yet. */
        fun sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse(): Optional<SentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse> = Optional.ofNullable(sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isSentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse(): Boolean = sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse != null

        fun isJsonValue(): Boolean = jsonValue != null

        /** An edit of a template that is not what the template sends yet. */
        fun asSentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse(): SentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse = sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse.getOrThrow("sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse")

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
         * Optional<String> result = pending.accept(new Pending.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitSentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse(SentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse) {
         *         return Optional.of(sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse.toString());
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
                sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse != null -> visitor.visitSentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse(sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse)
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
        fun validate(): Pending =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitSentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse(sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse: SentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse) {
                      sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse.validate()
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
                override fun visitSentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse(sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse: SentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse) = sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Pending && sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse == other.sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse, jsonValue)

        override fun toString(): String =
            when {
                sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse != null -> "Pending{sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse=$sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse}"
                jsonValue != null -> "Pending{jsonValue=$jsonValue}"
                _json != null -> "Pending{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Pending")
            }

        companion object {

            /** An edit of a template that is not what the template sends yet. */
            @JvmStatic
            fun ofSentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse(sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse: SentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse) = Pending(sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse = sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Pending(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Pending] to a value of type [T]. */
        interface Visitor<out T> {

            /** An edit of a template that is not what the template sends yet. */
            fun visitSentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse(sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse: SentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Pending] to a value of type [T].
             *
             * An instance of [Pending] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Pending: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Pending>(Pending::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Pending {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<SentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse>())
                          ?.let {
                              Pending(sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Pending(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Pending(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Pending>(Pending::class) {

            override fun serialize(value: Pending, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse != null -> generator.writeObject(value.sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Pending")
              }
            }
        }

        /** An edit of a template that is not what the template sends yet. */
        class SentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
            private val reason: JsonField<String>,
            private val status: JsonField<String>,
            private val version: JsonField<Int>,
            private val additionalProperties: MutableMap<String, JsonValue>,

        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("reason") @ExcludeMissing reason: JsonField<String> = JsonMissing.of(),
                @JsonProperty("status") @ExcludeMissing status: JsonField<String> = JsonMissing.of(),
                @JsonProperty("version") @ExcludeMissing version: JsonField<Int> = JsonMissing.of()
            ) : this(
              reason,
              status,
              version,
              mutableMapOf(),
            )

            /**
             * Why it was rejected
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
             */
            fun reason(): Optional<String> = reason.getOptional("reason")

            /**
             * PENDING while it is in review, REJECTED once it was rejected
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
             */
            fun status(): Optional<String> = status.getOptional("status")

            /**
             * The edit's version number
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
             */
            fun version(): Optional<Int> = version.getOptional("version")

            /**
             * Returns the raw JSON value of [reason].
             *
             * Unlike [reason], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("reason")
            @ExcludeMissing
            fun _reason(): JsonField<String> = reason

            /**
             * Returns the raw JSON value of [status].
             *
             * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("status")
            @ExcludeMissing
            fun _status(): JsonField<String> = status

            /**
             * Returns the raw JSON value of [version].
             *
             * Unlike [version], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("version")
            @ExcludeMissing
            fun _version(): JsonField<Int> = version

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
              additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /** Returns a mutable builder for constructing an instance of [SentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse]. */
                @JvmStatic
                fun builder() = Builder()
            }

            /** A builder for [SentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse]. */
            class Builder internal constructor() {

                private var reason: JsonField<String> = JsonMissing.of()
                private var status: JsonField<String> = JsonMissing.of()
                private var version: JsonField<Int> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse: SentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse) =
                    apply {
                        reason = sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse.reason
                        status = sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse.status
                        version = sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse.version
                        additionalProperties = sentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse.additionalProperties.toMutableMap()
                    }

                /** Why it was rejected */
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

                /** PENDING while it is in review, REJECTED once it was rejected */
                fun status(status: String) = status(JsonField.of(status))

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

                /** The edit's version number */
                fun version(version: Int) = version(JsonField.of(version))

                /**
                 * Sets [Builder.version] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.version] with a well-typed [Int] value instead. This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun version(version: JsonField<Int>) =
                    apply {
                        this.version = version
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
                 * Returns an immutable instance of [SentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): SentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse =
                    SentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse(
                      reason,
                      status,
                      version,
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
            fun validate(): SentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse =
                apply {
                    if (validated) {
                      return@apply
                    }

                    reason()
                    status()
                    version()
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
            internal fun validity(): Int = (if (reason.asKnown().isPresent) 1 else 0) + (if (status.asKnown().isPresent) 1 else 0) + (if (version.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
              if (this === other) {
                  return true
              }

              return other is SentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse && reason == other.reason && status == other.status && version == other.version && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(reason, status, version, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "SentDmServicesEndpointsCustomerApIv3TemplatesResponsesTemplatePendingVersionResponse{reason=$reason, status=$status, version=$version, additionalProperties=$additionalProperties}"
        }
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is Template && customerId == other.customerId && id == other.id && autoReplyAction == other.autoReplyAction && autoReplyChannel == other.autoReplyChannel && autoReplyNumberType == other.autoReplyNumberType && autoReplySender == other.autoReplySender && category == other.category && channels == other.channels && contentFormat == other.contentFormat && createdAt == other.createdAt && definition == other.definition && isPublished == other.isPublished && language == other.language && name == other.name && pending == other.pending && slug == other.slug && status == other.status && updatedAt == other.updatedAt && variables == other.variables && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(customerId, id, autoReplyAction, autoReplyChannel, autoReplyNumberType, autoReplySender, category, channels, contentFormat, createdAt, definition, isPublished, language, name, pending, slug, status, updatedAt, variables, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "Template{customerId=$customerId, id=$id, autoReplyAction=$autoReplyAction, autoReplyChannel=$autoReplyChannel, autoReplyNumberType=$autoReplyNumberType, autoReplySender=$autoReplySender, category=$category, channels=$channels, contentFormat=$contentFormat, createdAt=$createdAt, definition=$definition, isPublished=$isPublished, language=$language, name=$name, pending=$pending, slug=$slug, status=$status, updatedAt=$updatedAt, variables=$variables, additionalProperties=$additionalProperties}"
}
