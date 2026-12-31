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
import dm.sent.core.Params
import dm.sent.core.checkKnown
import dm.sent.core.http.Headers
import dm.sent.core.http.QueryParams
import dm.sent.core.toImmutable
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.webhooks.MutationRequest
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Creates a new message template with header, body, footer, and buttons. The template can be
 * submitted for review immediately or saved as draft for later submission. `name` is optional: when
 * omitted or blank, a name is generated from the template's content. It can be changed afterwards
 * with `PUT /v3/templates/{id}`. `definition` is either a legacy definition or an STL document (an
 * object with `stlVersion`, see stl.schema.json). An STL template left without `name` or `language`
 * (or with `language` set to `AUTO`) gets them from its text, and one left without `category` gets
 * one too; its optional `channel_definitions` gives channels STL documents of their own (for
 * example `sms`), and `submit_for_review` submits it. It answers `content_format: content` with the
 * STL under `pending` until a version is approved. An STL template's `language` can be changed with
 * `PUT /v3/templates/{id}`; WhatsApp takes it with the next version submitted. An STL document that
 * is not valid answers 400 VALIDATION_001 with `details` keyed by the path inside it (for example
 * `definition.buttons.0.url`, or `channel_definitions.sms.body` for a channel's own).
 * `created_by_agent_id` in the answer is read-only and not a request field: Sent sets it to the
 * deployed agent whose conversation creates the template (or to the agent the Composer is
 * building), and to null for anyone else. It is a label, not a limit: every agent of the account
 * can see and use every template.
 *
 * To create an auto-reply, the fixed answer to a keyword a contact sends, set `auto_reply_action`
 * and give `auto_reply_keywords`. A template created without `auto_reply_action` is an ordinary
 * one: it never answers a keyword, whatever its name or text says, and cannot be turned into an
 * auto-reply afterwards. An auto-reply takes a legacy `definition` only (for example `{"body":
 * {"multiChannel": {"type": "text", "template": "We are open 9 to 5."}}}`), its text cannot use
 * variables, and it is reviewed by Sent on every channel once submitted and answers only when
 * approved. Left without `name` it is called `Auto-Reply (ACTION)`, for example `Auto-Reply
 * (HELP)`, and left without `category` it is `UTILITY`. The advice below to write templates as STL
 * is not for auto-replies yet.
 *
 * Legacy definitions are deprecated and stop being accepted on 1 March 2027; write templates as STL
 * (an object with `stlVersion`). A request whose `definition` is a legacy one is answered with the
 * headers `Deprecation: true` and `Link: <https://sent.dm/stl/1.0/stl.schema.json>;
 * rel="successor-version"`.
 */
class TemplateCreateParams
private constructor(
    private val idempotencyKey: String?,
    private val xProfileId: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun idempotencyKey(): Optional<String> = Optional.ofNullable(idempotencyKey)

    fun xProfileId(): Optional<String> = Optional.ofNullable(xProfileId)

    /**
     * Set to true to simulate this change. Validation can read live data. Rate limits and replay
     * handling still apply.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun sandbox(): Optional<Boolean> = body.sandbox()

    /**
     * Create this template automatically on every sender profile of the organization, now and in
     * future (default: false). Accepted only from an organization that has been enabled for it, and
     * only at creation — it cannot be changed afterwards.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun autoCreateForSp(): Optional<Boolean> = body.autoCreateForSp()

    /**
     * Makes this template an auto-reply: the category of keyword it answers. `OPT_OUT` (STOP),
     * `OPT_IN` (START), `HELP`, or `OTHER` for keywords of your own. Leave it out for an ordinary
     * template, which never answers a keyword. Set at creation only. An auto-reply is written as a
     * legacy `definition`, not an STL document, and its text cannot use variables: a keyword
     * supplies no values.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun autoReplyAction(): Optional<String> = body.autoReplyAction()

    /**
     * Where the auto-reply applies: `sms`, `whatsapp` or `rcs`. Left out, it answers on the whole
     * account. Set at creation only. Only with `auto_reply_action`.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun autoReplyChannel(): Optional<String> = body.autoReplyChannel()

    /**
     * The words that trigger the auto-reply (for example `["HOURS", "OPEN"]`), matched on the whole
     * message in any case. Required unless `auto_reply_channel` is given with `OPT_OUT`, `OPT_IN`
     * or `HELP`, which then default to their standard words. On the whole account those standard
     * words belong to Sent's default replies, which are added first when the account has none yet:
     * edit the default with `PUT /v3/templates/{id}` to change what it says, or give words of your
     * own here. Letters, digits, spaces, hyphens and underscores, up to 50 characters each and 500
     * together. Only with `auto_reply_action`.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun autoReplyKeywords(): Optional<List<String>> = body.autoReplyKeywords()

    /**
     * Narrows an `sms` auto-reply to one type of number: `SHORT_CODE`, `SHORT_CODE_SHARED`,
     * `TOLL_FREE`, `TEN_DLC`, `LOCAL`, `NATIONAL` or `MOBILE`. Only with `auto_reply_channel`
     * `sms`.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun autoReplyNumberType(): Optional<String> = body.autoReplyNumberType()

    /**
     * Narrows an `sms` auto-reply to one number or short code the account holds (for example
     * `+15550100200`). Only with `auto_reply_channel` `sms`.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun autoReplySender(): Optional<String> = body.autoReplySender()

    /**
     * Template category: MARKETING, UTILITY, AUTHENTICATION (optional, auto-detected if not
     * provided; an auto-reply is UTILITY) When nonblank, use MARKETING, UTILITY or AUTHENTICATION.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun category(): Optional<String> = body.category()

    /**
     * STL documents of channels that send content of their own instead of definition, by channel
     * name (for example sms). Only with an STL definition; a null value gives that channel nothing
     * of its own.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun channelDefinitions(): Optional<ChannelDefinitions> = body.channelDefinitions()

    /**
     * Reserved after trimming, ignoring case: from-org-template, from-inherited-template,
     * from-agent and from-mcp.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun creationSource(): Optional<String> = body.creationSource()

    /**
     * What a template sends: a legacy definition, or an STL document (an object with `stlVersion`).
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun definition(): Optional<AnyTemplateDefinition> = body.definition()

    /**
     * Template language code (e.g., en_US) (optional, auto-detected if not provided)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun language(): Optional<String> = body.language()

    /**
     * Template display name (optional). When omitted or blank, a name is generated from the
     * template's content, and an auto-reply is called `Auto-Reply (ACTION)`, for example
     * `Auto-Reply (HELP)`. It can be changed afterwards with PUT /v3/templates/{id}. Up to 255
     * characters after trimming.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun name(): Optional<String> = body.name()

    /**
     * Whether to submit the template for review after creation (default: false)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun submitForReview(): Optional<Boolean> = body.submitForReview()

    /**
     * Returns the raw JSON value of [sandbox].
     *
     * Unlike [sandbox], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _sandbox(): JsonField<Boolean> = body._sandbox()

    /**
     * Returns the raw JSON value of [autoCreateForSp].
     *
     * Unlike [autoCreateForSp], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _autoCreateForSp(): JsonField<Boolean> = body._autoCreateForSp()

    /**
     * Returns the raw JSON value of [autoReplyAction].
     *
     * Unlike [autoReplyAction], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _autoReplyAction(): JsonField<String> = body._autoReplyAction()

    /**
     * Returns the raw JSON value of [autoReplyChannel].
     *
     * Unlike [autoReplyChannel], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _autoReplyChannel(): JsonField<String> = body._autoReplyChannel()

    /**
     * Returns the raw JSON value of [autoReplyKeywords].
     *
     * Unlike [autoReplyKeywords], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _autoReplyKeywords(): JsonField<List<String>> = body._autoReplyKeywords()

    /**
     * Returns the raw JSON value of [autoReplyNumberType].
     *
     * Unlike [autoReplyNumberType], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _autoReplyNumberType(): JsonField<String> = body._autoReplyNumberType()

    /**
     * Returns the raw JSON value of [autoReplySender].
     *
     * Unlike [autoReplySender], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _autoReplySender(): JsonField<String> = body._autoReplySender()

    /**
     * Returns the raw JSON value of [category].
     *
     * Unlike [category], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _category(): JsonField<String> = body._category()

    /**
     * Returns the raw JSON value of [channelDefinitions].
     *
     * Unlike [channelDefinitions], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _channelDefinitions(): JsonField<ChannelDefinitions> = body._channelDefinitions()

    /**
     * Returns the raw JSON value of [creationSource].
     *
     * Unlike [creationSource], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _creationSource(): JsonField<String> = body._creationSource()

    /**
     * Returns the raw JSON value of [definition].
     *
     * Unlike [definition], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _definition(): JsonField<AnyTemplateDefinition> = body._definition()

    /**
     * Returns the raw JSON value of [language].
     *
     * Unlike [language], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _language(): JsonField<String> = body._language()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    /**
     * Returns the raw JSON value of [submitForReview].
     *
     * Unlike [submitForReview], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _submitForReview(): JsonField<Boolean> = body._submitForReview()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): TemplateCreateParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [TemplateCreateParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [TemplateCreateParams]. */
    class Builder internal constructor() {

        private var idempotencyKey: String? = null
        private var xProfileId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(templateCreateParams: TemplateCreateParams) = apply {
            idempotencyKey = templateCreateParams.idempotencyKey
            xProfileId = templateCreateParams.xProfileId
            body = templateCreateParams.body.toBuilder()
            additionalHeaders = templateCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = templateCreateParams.additionalQueryParams.toBuilder()
        }

        fun idempotencyKey(idempotencyKey: String?) = apply { this.idempotencyKey = idempotencyKey }

        /** Alias for calling [Builder.idempotencyKey] with `idempotencyKey.orElse(null)`. */
        fun idempotencyKey(idempotencyKey: Optional<String>) =
            idempotencyKey(idempotencyKey.getOrNull())

        fun xProfileId(xProfileId: String?) = apply { this.xProfileId = xProfileId }

        /** Alias for calling [Builder.xProfileId] with `xProfileId.orElse(null)`. */
        fun xProfileId(xProfileId: Optional<String>) = xProfileId(xProfileId.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [sandbox]
         * - [autoCreateForSp]
         * - [autoReplyAction]
         * - [autoReplyChannel]
         * - [autoReplyKeywords]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * Set to true to simulate this change. Validation can read live data. Rate limits and
         * replay handling still apply.
         */
        fun sandbox(sandbox: Boolean) = apply { body.sandbox(sandbox) }

        /**
         * Sets [Builder.sandbox] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sandbox] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun sandbox(sandbox: JsonField<Boolean>) = apply { body.sandbox(sandbox) }

        /**
         * Create this template automatically on every sender profile of the organization, now and
         * in future (default: false). Accepted only from an organization that has been enabled for
         * it, and only at creation — it cannot be changed afterwards.
         */
        fun autoCreateForSp(autoCreateForSp: Boolean) = apply {
            body.autoCreateForSp(autoCreateForSp)
        }

        /**
         * Sets [Builder.autoCreateForSp] to an arbitrary JSON value.
         *
         * You should usually call [Builder.autoCreateForSp] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun autoCreateForSp(autoCreateForSp: JsonField<Boolean>) = apply {
            body.autoCreateForSp(autoCreateForSp)
        }

        /**
         * Makes this template an auto-reply: the category of keyword it answers. `OPT_OUT` (STOP),
         * `OPT_IN` (START), `HELP`, or `OTHER` for keywords of your own. Leave it out for an
         * ordinary template, which never answers a keyword. Set at creation only. An auto-reply is
         * written as a legacy `definition`, not an STL document, and its text cannot use variables:
         * a keyword supplies no values.
         */
        fun autoReplyAction(autoReplyAction: String?) = apply {
            body.autoReplyAction(autoReplyAction)
        }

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
            body.autoReplyAction(autoReplyAction)
        }

        /**
         * Where the auto-reply applies: `sms`, `whatsapp` or `rcs`. Left out, it answers on the
         * whole account. Set at creation only. Only with `auto_reply_action`.
         */
        fun autoReplyChannel(autoReplyChannel: String?) = apply {
            body.autoReplyChannel(autoReplyChannel)
        }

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
            body.autoReplyChannel(autoReplyChannel)
        }

        /**
         * The words that trigger the auto-reply (for example `["HOURS", "OPEN"]`), matched on the
         * whole message in any case. Required unless `auto_reply_channel` is given with `OPT_OUT`,
         * `OPT_IN` or `HELP`, which then default to their standard words. On the whole account
         * those standard words belong to Sent's default replies, which are added first when the
         * account has none yet: edit the default with `PUT /v3/templates/{id}` to change what it
         * says, or give words of your own here. Letters, digits, spaces, hyphens and underscores,
         * up to 50 characters each and 500 together. Only with `auto_reply_action`.
         */
        fun autoReplyKeywords(autoReplyKeywords: List<String>?) = apply {
            body.autoReplyKeywords(autoReplyKeywords)
        }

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
            body.autoReplyKeywords(autoReplyKeywords)
        }

        /**
         * Adds a single [String] to [autoReplyKeywords].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addAutoReplyKeyword(autoReplyKeyword: String) = apply {
            body.addAutoReplyKeyword(autoReplyKeyword)
        }

        /**
         * Narrows an `sms` auto-reply to one type of number: `SHORT_CODE`, `SHORT_CODE_SHARED`,
         * `TOLL_FREE`, `TEN_DLC`, `LOCAL`, `NATIONAL` or `MOBILE`. Only with `auto_reply_channel`
         * `sms`.
         */
        fun autoReplyNumberType(autoReplyNumberType: String?) = apply {
            body.autoReplyNumberType(autoReplyNumberType)
        }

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
            body.autoReplyNumberType(autoReplyNumberType)
        }

        /**
         * Narrows an `sms` auto-reply to one number or short code the account holds (for example
         * `+15550100200`). Only with `auto_reply_channel` `sms`.
         */
        fun autoReplySender(autoReplySender: String?) = apply {
            body.autoReplySender(autoReplySender)
        }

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
            body.autoReplySender(autoReplySender)
        }

        /**
         * Template category: MARKETING, UTILITY, AUTHENTICATION (optional, auto-detected if not
         * provided; an auto-reply is UTILITY) When nonblank, use MARKETING, UTILITY or
         * AUTHENTICATION.
         */
        fun category(category: String?) = apply { body.category(category) }

        /** Alias for calling [Builder.category] with `category.orElse(null)`. */
        fun category(category: Optional<String>) = category(category.getOrNull())

        /**
         * Sets [Builder.category] to an arbitrary JSON value.
         *
         * You should usually call [Builder.category] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun category(category: JsonField<String>) = apply { body.category(category) }

        /**
         * STL documents of channels that send content of their own instead of definition, by
         * channel name (for example sms). Only with an STL definition; a null value gives that
         * channel nothing of its own.
         */
        fun channelDefinitions(channelDefinitions: ChannelDefinitions?) = apply {
            body.channelDefinitions(channelDefinitions)
        }

        /**
         * Alias for calling [Builder.channelDefinitions] with `channelDefinitions.orElse(null)`.
         */
        fun channelDefinitions(channelDefinitions: Optional<ChannelDefinitions>) =
            channelDefinitions(channelDefinitions.getOrNull())

        /**
         * Sets [Builder.channelDefinitions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.channelDefinitions] with a well-typed
         * [ChannelDefinitions] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun channelDefinitions(channelDefinitions: JsonField<ChannelDefinitions>) = apply {
            body.channelDefinitions(channelDefinitions)
        }

        /**
         * Reserved after trimming, ignoring case: from-org-template, from-inherited-template,
         * from-agent and from-mcp.
         */
        fun creationSource(creationSource: String?) = apply { body.creationSource(creationSource) }

        /** Alias for calling [Builder.creationSource] with `creationSource.orElse(null)`. */
        fun creationSource(creationSource: Optional<String>) =
            creationSource(creationSource.getOrNull())

        /**
         * Sets [Builder.creationSource] to an arbitrary JSON value.
         *
         * You should usually call [Builder.creationSource] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun creationSource(creationSource: JsonField<String>) = apply {
            body.creationSource(creationSource)
        }

        /**
         * What a template sends: a legacy definition, or an STL document (an object with
         * `stlVersion`).
         */
        fun definition(definition: AnyTemplateDefinition) = apply { body.definition(definition) }

        /**
         * Sets [Builder.definition] to an arbitrary JSON value.
         *
         * You should usually call [Builder.definition] with a well-typed [AnyTemplateDefinition]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun definition(definition: JsonField<AnyTemplateDefinition>) = apply {
            body.definition(definition)
        }

        /**
         * Alias for calling [definition] with
         * `AnyTemplateDefinition.ofTemplateDefinition(templateDefinition)`.
         */
        fun definition(templateDefinition: TemplateDefinition) = apply {
            body.definition(templateDefinition)
        }

        /**
         * Alias for calling [definition] with `AnyTemplateDefinition.ofStlDocument(stlDocument)`.
         */
        fun definition(stlDocument: StlDocument) = apply { body.definition(stlDocument) }

        /** Template language code (e.g., en_US) (optional, auto-detected if not provided) */
        fun language(language: String?) = apply { body.language(language) }

        /** Alias for calling [Builder.language] with `language.orElse(null)`. */
        fun language(language: Optional<String>) = language(language.getOrNull())

        /**
         * Sets [Builder.language] to an arbitrary JSON value.
         *
         * You should usually call [Builder.language] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun language(language: JsonField<String>) = apply { body.language(language) }

        /**
         * Template display name (optional). When omitted or blank, a name is generated from the
         * template's content, and an auto-reply is called `Auto-Reply (ACTION)`, for example
         * `Auto-Reply (HELP)`. It can be changed afterwards with PUT /v3/templates/{id}. Up to 255
         * characters after trimming.
         */
        fun name(name: String?) = apply { body.name(name) }

        /** Alias for calling [Builder.name] with `name.orElse(null)`. */
        fun name(name: Optional<String>) = name(name.getOrNull())

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

        /** Whether to submit the template for review after creation (default: false) */
        fun submitForReview(submitForReview: Boolean) = apply {
            body.submitForReview(submitForReview)
        }

        /**
         * Sets [Builder.submitForReview] to an arbitrary JSON value.
         *
         * You should usually call [Builder.submitForReview] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun submitForReview(submitForReview: JsonField<Boolean>) = apply {
            body.submitForReview(submitForReview)
        }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [TemplateCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): TemplateCreateParams =
            TemplateCreateParams(
                idempotencyKey,
                xProfileId,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers =
        Headers.builder()
            .apply {
                idempotencyKey?.let { put("Idempotency-Key", it) }
                xProfileId?.let { put("x-profile-id", it) }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams = additionalQueryParams

    /** Request to create a new template */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val sandbox: JsonField<Boolean>,
        private val autoCreateForSp: JsonField<Boolean>,
        private val autoReplyAction: JsonField<String>,
        private val autoReplyChannel: JsonField<String>,
        private val autoReplyKeywords: JsonField<List<String>>,
        private val autoReplyNumberType: JsonField<String>,
        private val autoReplySender: JsonField<String>,
        private val category: JsonField<String>,
        private val channelDefinitions: JsonField<ChannelDefinitions>,
        private val creationSource: JsonField<String>,
        private val definition: JsonField<AnyTemplateDefinition>,
        private val language: JsonField<String>,
        private val name: JsonField<String>,
        private val submitForReview: JsonField<Boolean>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("sandbox") @ExcludeMissing sandbox: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("auto_create_for_sp")
            @ExcludeMissing
            autoCreateForSp: JsonField<Boolean> = JsonMissing.of(),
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
            @JsonProperty("category")
            @ExcludeMissing
            category: JsonField<String> = JsonMissing.of(),
            @JsonProperty("channel_definitions")
            @ExcludeMissing
            channelDefinitions: JsonField<ChannelDefinitions> = JsonMissing.of(),
            @JsonProperty("creation_source")
            @ExcludeMissing
            creationSource: JsonField<String> = JsonMissing.of(),
            @JsonProperty("definition")
            @ExcludeMissing
            definition: JsonField<AnyTemplateDefinition> = JsonMissing.of(),
            @JsonProperty("language")
            @ExcludeMissing
            language: JsonField<String> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("submit_for_review")
            @ExcludeMissing
            submitForReview: JsonField<Boolean> = JsonMissing.of(),
        ) : this(
            sandbox,
            autoCreateForSp,
            autoReplyAction,
            autoReplyChannel,
            autoReplyKeywords,
            autoReplyNumberType,
            autoReplySender,
            category,
            channelDefinitions,
            creationSource,
            definition,
            language,
            name,
            submitForReview,
            mutableMapOf(),
        )

        fun toMutationRequest(): MutationRequest =
            MutationRequest.builder().sandbox(sandbox).build()

        /**
         * Set to true to simulate this change. Validation can read live data. Rate limits and
         * replay handling still apply.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun sandbox(): Optional<Boolean> = sandbox.getOptional("sandbox")

        /**
         * Create this template automatically on every sender profile of the organization, now and
         * in future (default: false). Accepted only from an organization that has been enabled for
         * it, and only at creation — it cannot be changed afterwards.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun autoCreateForSp(): Optional<Boolean> = autoCreateForSp.getOptional("auto_create_for_sp")

        /**
         * Makes this template an auto-reply: the category of keyword it answers. `OPT_OUT` (STOP),
         * `OPT_IN` (START), `HELP`, or `OTHER` for keywords of your own. Leave it out for an
         * ordinary template, which never answers a keyword. Set at creation only. An auto-reply is
         * written as a legacy `definition`, not an STL document, and its text cannot use variables:
         * a keyword supplies no values.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun autoReplyAction(): Optional<String> = autoReplyAction.getOptional("auto_reply_action")

        /**
         * Where the auto-reply applies: `sms`, `whatsapp` or `rcs`. Left out, it answers on the
         * whole account. Set at creation only. Only with `auto_reply_action`.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun autoReplyChannel(): Optional<String> =
            autoReplyChannel.getOptional("auto_reply_channel")

        /**
         * The words that trigger the auto-reply (for example `["HOURS", "OPEN"]`), matched on the
         * whole message in any case. Required unless `auto_reply_channel` is given with `OPT_OUT`,
         * `OPT_IN` or `HELP`, which then default to their standard words. On the whole account
         * those standard words belong to Sent's default replies, which are added first when the
         * account has none yet: edit the default with `PUT /v3/templates/{id}` to change what it
         * says, or give words of your own here. Letters, digits, spaces, hyphens and underscores,
         * up to 50 characters each and 500 together. Only with `auto_reply_action`.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun autoReplyKeywords(): Optional<List<String>> =
            autoReplyKeywords.getOptional("auto_reply_keywords")

        /**
         * Narrows an `sms` auto-reply to one type of number: `SHORT_CODE`, `SHORT_CODE_SHARED`,
         * `TOLL_FREE`, `TEN_DLC`, `LOCAL`, `NATIONAL` or `MOBILE`. Only with `auto_reply_channel`
         * `sms`.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun autoReplyNumberType(): Optional<String> =
            autoReplyNumberType.getOptional("auto_reply_number_type")

        /**
         * Narrows an `sms` auto-reply to one number or short code the account holds (for example
         * `+15550100200`). Only with `auto_reply_channel` `sms`.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun autoReplySender(): Optional<String> = autoReplySender.getOptional("auto_reply_sender")

        /**
         * Template category: MARKETING, UTILITY, AUTHENTICATION (optional, auto-detected if not
         * provided; an auto-reply is UTILITY) When nonblank, use MARKETING, UTILITY or
         * AUTHENTICATION.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun category(): Optional<String> = category.getOptional("category")

        /**
         * STL documents of channels that send content of their own instead of definition, by
         * channel name (for example sms). Only with an STL definition; a null value gives that
         * channel nothing of its own.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun channelDefinitions(): Optional<ChannelDefinitions> =
            channelDefinitions.getOptional("channel_definitions")

        /**
         * Reserved after trimming, ignoring case: from-org-template, from-inherited-template,
         * from-agent and from-mcp.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun creationSource(): Optional<String> = creationSource.getOptional("creation_source")

        /**
         * What a template sends: a legacy definition, or an STL document (an object with
         * `stlVersion`).
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun definition(): Optional<AnyTemplateDefinition> = definition.getOptional("definition")

        /**
         * Template language code (e.g., en_US) (optional, auto-detected if not provided)
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun language(): Optional<String> = language.getOptional("language")

        /**
         * Template display name (optional). When omitted or blank, a name is generated from the
         * template's content, and an auto-reply is called `Auto-Reply (ACTION)`, for example
         * `Auto-Reply (HELP)`. It can be changed afterwards with PUT /v3/templates/{id}. Up to 255
         * characters after trimming.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

        /**
         * Whether to submit the template for review after creation (default: false)
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun submitForReview(): Optional<Boolean> = submitForReview.getOptional("submit_for_review")

        /**
         * Returns the raw JSON value of [sandbox].
         *
         * Unlike [sandbox], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("sandbox") @ExcludeMissing fun _sandbox(): JsonField<Boolean> = sandbox

        /**
         * Returns the raw JSON value of [autoCreateForSp].
         *
         * Unlike [autoCreateForSp], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("auto_create_for_sp")
        @ExcludeMissing
        fun _autoCreateForSp(): JsonField<Boolean> = autoCreateForSp

        /**
         * Returns the raw JSON value of [autoReplyAction].
         *
         * Unlike [autoReplyAction], this method doesn't throw if the JSON field has an unexpected
         * type.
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
         * Unlike [autoReplyNumberType], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("auto_reply_number_type")
        @ExcludeMissing
        fun _autoReplyNumberType(): JsonField<String> = autoReplyNumberType

        /**
         * Returns the raw JSON value of [autoReplySender].
         *
         * Unlike [autoReplySender], this method doesn't throw if the JSON field has an unexpected
         * type.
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
         * Returns the raw JSON value of [channelDefinitions].
         *
         * Unlike [channelDefinitions], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("channel_definitions")
        @ExcludeMissing
        fun _channelDefinitions(): JsonField<ChannelDefinitions> = channelDefinitions

        /**
         * Returns the raw JSON value of [creationSource].
         *
         * Unlike [creationSource], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("creation_source")
        @ExcludeMissing
        fun _creationSource(): JsonField<String> = creationSource

        /**
         * Returns the raw JSON value of [definition].
         *
         * Unlike [definition], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("definition")
        @ExcludeMissing
        fun _definition(): JsonField<AnyTemplateDefinition> = definition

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
         * Returns the raw JSON value of [submitForReview].
         *
         * Unlike [submitForReview], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("submit_for_review")
        @ExcludeMissing
        fun _submitForReview(): JsonField<Boolean> = submitForReview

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

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var sandbox: JsonField<Boolean> = JsonMissing.of()
            private var autoCreateForSp: JsonField<Boolean> = JsonMissing.of()
            private var autoReplyAction: JsonField<String> = JsonMissing.of()
            private var autoReplyChannel: JsonField<String> = JsonMissing.of()
            private var autoReplyKeywords: JsonField<MutableList<String>>? = null
            private var autoReplyNumberType: JsonField<String> = JsonMissing.of()
            private var autoReplySender: JsonField<String> = JsonMissing.of()
            private var category: JsonField<String> = JsonMissing.of()
            private var channelDefinitions: JsonField<ChannelDefinitions> = JsonMissing.of()
            private var creationSource: JsonField<String> = JsonMissing.of()
            private var definition: JsonField<AnyTemplateDefinition> = JsonMissing.of()
            private var language: JsonField<String> = JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var submitForReview: JsonField<Boolean> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                sandbox = body.sandbox
                autoCreateForSp = body.autoCreateForSp
                autoReplyAction = body.autoReplyAction
                autoReplyChannel = body.autoReplyChannel
                autoReplyKeywords = body.autoReplyKeywords.map { it.toMutableList() }
                autoReplyNumberType = body.autoReplyNumberType
                autoReplySender = body.autoReplySender
                category = body.category
                channelDefinitions = body.channelDefinitions
                creationSource = body.creationSource
                definition = body.definition
                language = body.language
                name = body.name
                submitForReview = body.submitForReview
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * Set to true to simulate this change. Validation can read live data. Rate limits and
             * replay handling still apply.
             */
            fun sandbox(sandbox: Boolean) = sandbox(JsonField.of(sandbox))

            /**
             * Sets [Builder.sandbox] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sandbox] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sandbox(sandbox: JsonField<Boolean>) = apply { this.sandbox = sandbox }

            /**
             * Create this template automatically on every sender profile of the organization, now
             * and in future (default: false). Accepted only from an organization that has been
             * enabled for it, and only at creation — it cannot be changed afterwards.
             */
            fun autoCreateForSp(autoCreateForSp: Boolean) =
                autoCreateForSp(JsonField.of(autoCreateForSp))

            /**
             * Sets [Builder.autoCreateForSp] to an arbitrary JSON value.
             *
             * You should usually call [Builder.autoCreateForSp] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun autoCreateForSp(autoCreateForSp: JsonField<Boolean>) = apply {
                this.autoCreateForSp = autoCreateForSp
            }

            /**
             * Makes this template an auto-reply: the category of keyword it answers. `OPT_OUT`
             * (STOP), `OPT_IN` (START), `HELP`, or `OTHER` for keywords of your own. Leave it out
             * for an ordinary template, which never answers a keyword. Set at creation only. An
             * auto-reply is written as a legacy `definition`, not an STL document, and its text
             * cannot use variables: a keyword supplies no values.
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
             * Where the auto-reply applies: `sms`, `whatsapp` or `rcs`. Left out, it answers on the
             * whole account. Set at creation only. Only with `auto_reply_action`.
             */
            fun autoReplyChannel(autoReplyChannel: String?) =
                autoReplyChannel(JsonField.ofNullable(autoReplyChannel))

            /**
             * Alias for calling [Builder.autoReplyChannel] with `autoReplyChannel.orElse(null)`.
             */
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
             * The words that trigger the auto-reply (for example `["HOURS", "OPEN"]`), matched on
             * the whole message in any case. Required unless `auto_reply_channel` is given with
             * `OPT_OUT`, `OPT_IN` or `HELP`, which then default to their standard words. On the
             * whole account those standard words belong to Sent's default replies, which are added
             * first when the account has none yet: edit the default with `PUT /v3/templates/{id}`
             * to change what it says, or give words of your own here. Letters, digits, spaces,
             * hyphens and underscores, up to 50 characters each and 500 together. Only with
             * `auto_reply_action`.
             */
            fun autoReplyKeywords(autoReplyKeywords: List<String>?) =
                autoReplyKeywords(JsonField.ofNullable(autoReplyKeywords))

            /**
             * Alias for calling [Builder.autoReplyKeywords] with `autoReplyKeywords.orElse(null)`.
             */
            fun autoReplyKeywords(autoReplyKeywords: Optional<List<String>>) =
                autoReplyKeywords(autoReplyKeywords.getOrNull())

            /**
             * Sets [Builder.autoReplyKeywords] to an arbitrary JSON value.
             *
             * You should usually call [Builder.autoReplyKeywords] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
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

            /**
             * Narrows an `sms` auto-reply to one type of number: `SHORT_CODE`, `SHORT_CODE_SHARED`,
             * `TOLL_FREE`, `TEN_DLC`, `LOCAL`, `NATIONAL` or `MOBILE`. Only with
             * `auto_reply_channel` `sms`.
             */
            fun autoReplyNumberType(autoReplyNumberType: String?) =
                autoReplyNumberType(JsonField.ofNullable(autoReplyNumberType))

            /**
             * Alias for calling [Builder.autoReplyNumberType] with
             * `autoReplyNumberType.orElse(null)`.
             */
            fun autoReplyNumberType(autoReplyNumberType: Optional<String>) =
                autoReplyNumberType(autoReplyNumberType.getOrNull())

            /**
             * Sets [Builder.autoReplyNumberType] to an arbitrary JSON value.
             *
             * You should usually call [Builder.autoReplyNumberType] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun autoReplyNumberType(autoReplyNumberType: JsonField<String>) = apply {
                this.autoReplyNumberType = autoReplyNumberType
            }

            /**
             * Narrows an `sms` auto-reply to one number or short code the account holds (for
             * example `+15550100200`). Only with `auto_reply_channel` `sms`.
             */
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

            /**
             * Template category: MARKETING, UTILITY, AUTHENTICATION (optional, auto-detected if not
             * provided; an auto-reply is UTILITY) When nonblank, use MARKETING, UTILITY or
             * AUTHENTICATION.
             */
            fun category(category: String?) = category(JsonField.ofNullable(category))

            /** Alias for calling [Builder.category] with `category.orElse(null)`. */
            fun category(category: Optional<String>) = category(category.getOrNull())

            /**
             * Sets [Builder.category] to an arbitrary JSON value.
             *
             * You should usually call [Builder.category] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun category(category: JsonField<String>) = apply { this.category = category }

            /**
             * STL documents of channels that send content of their own instead of definition, by
             * channel name (for example sms). Only with an STL definition; a null value gives that
             * channel nothing of its own.
             */
            fun channelDefinitions(channelDefinitions: ChannelDefinitions?) =
                channelDefinitions(JsonField.ofNullable(channelDefinitions))

            /**
             * Alias for calling [Builder.channelDefinitions] with
             * `channelDefinitions.orElse(null)`.
             */
            fun channelDefinitions(channelDefinitions: Optional<ChannelDefinitions>) =
                channelDefinitions(channelDefinitions.getOrNull())

            /**
             * Sets [Builder.channelDefinitions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.channelDefinitions] with a well-typed
             * [ChannelDefinitions] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun channelDefinitions(channelDefinitions: JsonField<ChannelDefinitions>) = apply {
                this.channelDefinitions = channelDefinitions
            }

            /**
             * Reserved after trimming, ignoring case: from-org-template, from-inherited-template,
             * from-agent and from-mcp.
             */
            fun creationSource(creationSource: String?) =
                creationSource(JsonField.ofNullable(creationSource))

            /** Alias for calling [Builder.creationSource] with `creationSource.orElse(null)`. */
            fun creationSource(creationSource: Optional<String>) =
                creationSource(creationSource.getOrNull())

            /**
             * Sets [Builder.creationSource] to an arbitrary JSON value.
             *
             * You should usually call [Builder.creationSource] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun creationSource(creationSource: JsonField<String>) = apply {
                this.creationSource = creationSource
            }

            /**
             * What a template sends: a legacy definition, or an STL document (an object with
             * `stlVersion`).
             */
            fun definition(definition: AnyTemplateDefinition) = definition(JsonField.of(definition))

            /**
             * Sets [Builder.definition] to an arbitrary JSON value.
             *
             * You should usually call [Builder.definition] with a well-typed
             * [AnyTemplateDefinition] value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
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
             * Alias for calling [definition] with
             * `AnyTemplateDefinition.ofStlDocument(stlDocument)`.
             */
            fun definition(stlDocument: StlDocument) =
                definition(AnyTemplateDefinition.ofStlDocument(stlDocument))

            /** Template language code (e.g., en_US) (optional, auto-detected if not provided) */
            fun language(language: String?) = language(JsonField.ofNullable(language))

            /** Alias for calling [Builder.language] with `language.orElse(null)`. */
            fun language(language: Optional<String>) = language(language.getOrNull())

            /**
             * Sets [Builder.language] to an arbitrary JSON value.
             *
             * You should usually call [Builder.language] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun language(language: JsonField<String>) = apply { this.language = language }

            /**
             * Template display name (optional). When omitted or blank, a name is generated from the
             * template's content, and an auto-reply is called `Auto-Reply (ACTION)`, for example
             * `Auto-Reply (HELP)`. It can be changed afterwards with PUT /v3/templates/{id}. Up to
             * 255 characters after trimming.
             */
            fun name(name: String?) = name(JsonField.ofNullable(name))

            /** Alias for calling [Builder.name] with `name.orElse(null)`. */
            fun name(name: Optional<String>) = name(name.getOrNull())

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            /** Whether to submit the template for review after creation (default: false) */
            fun submitForReview(submitForReview: Boolean) =
                submitForReview(JsonField.of(submitForReview))

            /**
             * Sets [Builder.submitForReview] to an arbitrary JSON value.
             *
             * You should usually call [Builder.submitForReview] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun submitForReview(submitForReview: JsonField<Boolean>) = apply {
                this.submitForReview = submitForReview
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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Body =
                Body(
                    sandbox,
                    autoCreateForSp,
                    autoReplyAction,
                    autoReplyChannel,
                    (autoReplyKeywords ?: JsonMissing.of()).map { it.toImmutable() },
                    autoReplyNumberType,
                    autoReplySender,
                    category,
                    channelDefinitions,
                    creationSource,
                    definition,
                    language,
                    name,
                    submitForReview,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SentInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            sandbox()
            autoCreateForSp()
            autoReplyAction()
            autoReplyChannel()
            autoReplyKeywords()
            autoReplyNumberType()
            autoReplySender()
            category()
            channelDefinitions().ifPresent { it.validate() }
            creationSource()
            definition().ifPresent { it.validate() }
            language()
            name()
            submitForReview()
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (sandbox.asKnown().isPresent) 1 else 0) +
                (if (autoCreateForSp.asKnown().isPresent) 1 else 0) +
                (if (autoReplyAction.asKnown().isPresent) 1 else 0) +
                (if (autoReplyChannel.asKnown().isPresent) 1 else 0) +
                (autoReplyKeywords.asKnown().getOrNull()?.size ?: 0) +
                (if (autoReplyNumberType.asKnown().isPresent) 1 else 0) +
                (if (autoReplySender.asKnown().isPresent) 1 else 0) +
                (if (category.asKnown().isPresent) 1 else 0) +
                (channelDefinitions.asKnown().getOrNull()?.validity() ?: 0) +
                (if (creationSource.asKnown().isPresent) 1 else 0) +
                (definition.asKnown().getOrNull()?.validity() ?: 0) +
                (if (language.asKnown().isPresent) 1 else 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (if (submitForReview.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                sandbox == other.sandbox &&
                autoCreateForSp == other.autoCreateForSp &&
                autoReplyAction == other.autoReplyAction &&
                autoReplyChannel == other.autoReplyChannel &&
                autoReplyKeywords == other.autoReplyKeywords &&
                autoReplyNumberType == other.autoReplyNumberType &&
                autoReplySender == other.autoReplySender &&
                category == other.category &&
                channelDefinitions == other.channelDefinitions &&
                creationSource == other.creationSource &&
                definition == other.definition &&
                language == other.language &&
                name == other.name &&
                submitForReview == other.submitForReview &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                sandbox,
                autoCreateForSp,
                autoReplyAction,
                autoReplyChannel,
                autoReplyKeywords,
                autoReplyNumberType,
                autoReplySender,
                category,
                channelDefinitions,
                creationSource,
                definition,
                language,
                name,
                submitForReview,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{sandbox=$sandbox, autoCreateForSp=$autoCreateForSp, autoReplyAction=$autoReplyAction, autoReplyChannel=$autoReplyChannel, autoReplyKeywords=$autoReplyKeywords, autoReplyNumberType=$autoReplyNumberType, autoReplySender=$autoReplySender, category=$category, channelDefinitions=$channelDefinitions, creationSource=$creationSource, definition=$definition, language=$language, name=$name, submitForReview=$submitForReview, additionalProperties=$additionalProperties}"
    }

    /**
     * STL documents of channels that send content of their own instead of definition, by channel
     * name (for example sms). Only with an STL definition; a null value gives that channel nothing
     * of its own.
     */
    class ChannelDefinitions
    @JsonCreator
    private constructor(
        @com.fasterxml.jackson.annotation.JsonValue
        private val additionalProperties: Map<String, JsonValue>
    ) {

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [ChannelDefinitions]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [ChannelDefinitions]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(channelDefinitions: ChannelDefinitions) = apply {
                additionalProperties = channelDefinitions.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [ChannelDefinitions].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): ChannelDefinitions = ChannelDefinitions(additionalProperties.toImmutable())
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SentInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): ChannelDefinitions = apply {
            if (validated) {
                return@apply
            }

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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ChannelDefinitions && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "ChannelDefinitions{additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TemplateCreateParams &&
            idempotencyKey == other.idempotencyKey &&
            xProfileId == other.xProfileId &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(idempotencyKey, xProfileId, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "TemplateCreateParams{idempotencyKey=$idempotencyKey, xProfileId=$xProfileId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
