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
import dm.sent.core.Enum
import dm.sent.core.ExcludeMissing
import dm.sent.core.JsonField
import dm.sent.core.JsonMissing
import dm.sent.core.JsonValue
import dm.sent.core.Params
import dm.sent.core.allMaxBy
import dm.sent.core.checkKnown
import dm.sent.core.checkRequired
import dm.sent.core.getOrThrow
import dm.sent.core.http.Headers
import dm.sent.core.http.QueryParams
import dm.sent.core.toImmutable
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.webhooks.MutationRequest
import java.time.OffsetDateTime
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
     * Template category: MARKETING, UTILITY, AUTHENTICATION (optional, auto-detected if not
     * provided) When nonblank, use MARKETING, UTILITY or AUTHENTICATION.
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
     * A legacy definition, or an STL document (an object with `stlVersion`, see stl.schema.json).
     * Legacy definitions are deprecated and stop being accepted on 1 March 2027; write templates as
     * STL (an object with `stlVersion`).
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun definition(): Optional<Definition> = body.definition()

    /**
     * Template language code (e.g., en_US) (optional, auto-detected if not provided)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun language(): Optional<String> = body.language()

    /**
     * Template display name (optional). When omitted or blank, a name is generated from the
     * template's content. It can be changed afterwards with PUT /v3/templates/{id}. Up to 255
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
    fun _definition(): JsonField<Definition> = body._definition()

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
         * - [category]
         * - [channelDefinitions]
         * - [creationSource]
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
         * Template category: MARKETING, UTILITY, AUTHENTICATION (optional, auto-detected if not
         * provided) When nonblank, use MARKETING, UTILITY or AUTHENTICATION.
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
         * A legacy definition, or an STL document (an object with `stlVersion`, see
         * stl.schema.json). Legacy definitions are deprecated and stop being accepted on 1 March
         * 2027; write templates as STL (an object with `stlVersion`).
         */
        fun definition(definition: Definition) = apply { body.definition(definition) }

        /**
         * Sets [Builder.definition] to an arbitrary JSON value.
         *
         * You should usually call [Builder.definition] with a well-typed [Definition] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun definition(definition: JsonField<Definition>) = apply { body.definition(definition) }

        /** Alias for calling [definition] with `Definition.ofTemplate(template)`. */
        fun definition(template: TemplateDefinition) = apply { body.definition(template) }

        /** Alias for calling [definition] with `Definition.ofStlMessage(stlMessage)`. */
        fun definition(stlMessage: Definition.StlMessage) = apply { body.definition(stlMessage) }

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
         * template's content. It can be changed afterwards with PUT /v3/templates/{id}. Up to 255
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
        private val category: JsonField<String>,
        private val channelDefinitions: JsonField<ChannelDefinitions>,
        private val creationSource: JsonField<String>,
        private val definition: JsonField<Definition>,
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
            definition: JsonField<Definition> = JsonMissing.of(),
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
         * Template category: MARKETING, UTILITY, AUTHENTICATION (optional, auto-detected if not
         * provided) When nonblank, use MARKETING, UTILITY or AUTHENTICATION.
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
         * A legacy definition, or an STL document (an object with `stlVersion`, see
         * stl.schema.json). Legacy definitions are deprecated and stop being accepted on 1 March
         * 2027; write templates as STL (an object with `stlVersion`).
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun definition(): Optional<Definition> = definition.getOptional("definition")

        /**
         * Template language code (e.g., en_US) (optional, auto-detected if not provided)
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun language(): Optional<String> = language.getOptional("language")

        /**
         * Template display name (optional). When omitted or blank, a name is generated from the
         * template's content. It can be changed afterwards with PUT /v3/templates/{id}. Up to 255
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
        fun _definition(): JsonField<Definition> = definition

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
            private var category: JsonField<String> = JsonMissing.of()
            private var channelDefinitions: JsonField<ChannelDefinitions> = JsonMissing.of()
            private var creationSource: JsonField<String> = JsonMissing.of()
            private var definition: JsonField<Definition> = JsonMissing.of()
            private var language: JsonField<String> = JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var submitForReview: JsonField<Boolean> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                sandbox = body.sandbox
                autoCreateForSp = body.autoCreateForSp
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
             * Template category: MARKETING, UTILITY, AUTHENTICATION (optional, auto-detected if not
             * provided) When nonblank, use MARKETING, UTILITY or AUTHENTICATION.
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
             * A legacy definition, or an STL document (an object with `stlVersion`, see
             * stl.schema.json). Legacy definitions are deprecated and stop being accepted on 1
             * March 2027; write templates as STL (an object with `stlVersion`).
             */
            fun definition(definition: Definition) = definition(JsonField.of(definition))

            /**
             * Sets [Builder.definition] to an arbitrary JSON value.
             *
             * You should usually call [Builder.definition] with a well-typed [Definition] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun definition(definition: JsonField<Definition>) = apply {
                this.definition = definition
            }

            /** Alias for calling [definition] with `Definition.ofTemplate(template)`. */
            fun definition(template: TemplateDefinition) =
                definition(Definition.ofTemplate(template))

            /** Alias for calling [definition] with `Definition.ofStlMessage(stlMessage)`. */
            fun definition(stlMessage: Definition.StlMessage) =
                definition(Definition.ofStlMessage(stlMessage))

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
             * template's content. It can be changed afterwards with PUT /v3/templates/{id}. Up to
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
            "Body{sandbox=$sandbox, autoCreateForSp=$autoCreateForSp, category=$category, channelDefinitions=$channelDefinitions, creationSource=$creationSource, definition=$definition, language=$language, name=$name, submitForReview=$submitForReview, additionalProperties=$additionalProperties}"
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

    /**
     * A legacy definition, or an STL document (an object with `stlVersion`, see stl.schema.json).
     * Legacy definitions are deprecated and stop being accepted on 1 March 2027; write templates as
     * STL (an object with `stlVersion`).
     */
    @JsonDeserialize(using = Definition.Deserializer::class)
    @JsonSerialize(using = Definition.Serializer::class)
    class Definition
    private constructor(
        private val template: TemplateDefinition? = null,
        private val stlMessage: StlMessage? = null,
        private val _json: JsonValue? = null,
    ) {

        /**
         * Complete definition of a message template including header, body, footer, and buttons
         * (the legacy definition). Legacy definitions are deprecated and stop being accepted on 1
         * March 2027; write templates as STL (an object with `stlVersion`).
         */
        fun template(): Optional<TemplateDefinition> = Optional.ofNullable(template)

        /**
         * One message written in STL. Shared properties work on every channel that has the feature;
         * x_<channel> blocks hold features only one channel has. Channel limits live in the
         * descriptions, not in the shared properties, because they differ per channel. Extension
         * blocks do encode their channel's limits.
         */
        fun stlMessage(): Optional<StlMessage> = Optional.ofNullable(stlMessage)

        fun isTemplate(): Boolean = template != null

        fun isStlMessage(): Boolean = stlMessage != null

        /**
         * Complete definition of a message template including header, body, footer, and buttons
         * (the legacy definition). Legacy definitions are deprecated and stop being accepted on 1
         * March 2027; write templates as STL (an object with `stlVersion`).
         */
        fun asTemplate(): TemplateDefinition = template.getOrThrow("template")

        /**
         * One message written in STL. Shared properties work on every channel that has the feature;
         * x_<channel> blocks hold features only one channel has. Channel limits live in the
         * descriptions, not in the shared properties, because they differ per channel. Extension
         * blocks do encode their channel's limits.
         */
        fun asStlMessage(): StlMessage = stlMessage.getOrThrow("stlMessage")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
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
         * @throws SentInvalidDataException if [Visitor.unknown] is not overridden in [visitor] and
         *   the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                template != null -> visitor.visitTemplate(template)
                stlMessage != null -> visitor.visitStlMessage(stlMessage)
                else -> visitor.unknown(_json)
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
        fun validate(): Definition = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitTemplate(template: TemplateDefinition) {
                        template.validate()
                    }

                    override fun visitStlMessage(stlMessage: StlMessage) {
                        stlMessage.validate()
                    }
                }
            )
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
            accept(
                object : Visitor<Int> {
                    override fun visitTemplate(template: TemplateDefinition) = template.validity()

                    override fun visitStlMessage(stlMessage: StlMessage) = stlMessage.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Definition &&
                template == other.template &&
                stlMessage == other.stlMessage
        }

        override fun hashCode(): Int = Objects.hash(template, stlMessage)

        override fun toString(): String =
            when {
                template != null -> "Definition{template=$template}"
                stlMessage != null -> "Definition{stlMessage=$stlMessage}"
                _json != null -> "Definition{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Definition")
            }

        companion object {

            /**
             * Complete definition of a message template including header, body, footer, and buttons
             * (the legacy definition). Legacy definitions are deprecated and stop being accepted on
             * 1 March 2027; write templates as STL (an object with `stlVersion`).
             */
            @JvmStatic
            fun ofTemplate(template: TemplateDefinition) = Definition(template = template)

            /**
             * One message written in STL. Shared properties work on every channel that has the
             * feature; x_<channel> blocks hold features only one channel has. Channel limits live
             * in the descriptions, not in the shared properties, because they differ per channel.
             * Extension blocks do encode their channel's limits.
             */
            @JvmStatic
            fun ofStlMessage(stlMessage: StlMessage) = Definition(stlMessage = stlMessage)
        }

        /**
         * An interface that defines how to map each variant of [Definition] to a value of type [T].
         */
        interface Visitor<out T> {

            /**
             * Complete definition of a message template including header, body, footer, and buttons
             * (the legacy definition). Legacy definitions are deprecated and stop being accepted on
             * 1 March 2027; write templates as STL (an object with `stlVersion`).
             */
            fun visitTemplate(template: TemplateDefinition): T

            /**
             * One message written in STL. Shared properties work on every channel that has the
             * feature; x_<channel> blocks hold features only one channel has. Channel limits live
             * in the descriptions, not in the shared properties, because they differ per channel.
             * Extension blocks do encode their channel's limits.
             */
            fun visitStlMessage(stlMessage: StlMessage): T

            /**
             * Maps an unknown variant of [Definition] to a value of type [T].
             *
             * An instance of [Definition] can contain an unknown variant if it was deserialized
             * from data that doesn't match any known variant. For example, if the SDK is on an
             * older version than the API, then the API may respond with new variants that the SDK
             * is unaware of.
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

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<TemplateDefinition>())?.let {
                                Definition(template = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<StlMessage>())?.let {
                                Definition(stlMessage = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> Definition(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<Definition>(Definition::class) {

            override fun serialize(
                value: Definition,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.template != null -> generator.writeObject(value.template)
                    value.stlMessage != null -> generator.writeObject(value.stlMessage)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Definition")
                }
            }
        }

        /**
         * One message written in STL. Shared properties work on every channel that has the feature;
         * x_<channel> blocks hold features only one channel has. Channel limits live in the
         * descriptions, not in the shared properties, because they differ per channel. Extension
         * blocks do encode their channel's limits.
         */
        class StlMessage
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val body: JsonField<String>,
            private val stlVersion: JsonField<StlVersion>,
            private val auth: JsonField<Auth>,
            private val buttons: JsonField<List<Button>>,
            private val card: JsonField<Card>,
            private val carousel: JsonField<Carousel>,
            private val contact: JsonField<Contact>,
            private val footer: JsonField<String>,
            private val format: JsonField<Format>,
            private val header: JsonField<String>,
            private val link: JsonField<Link>,
            private val list: JsonField<List>,
            private val location: JsonField<Location>,
            private val media: JsonField<List<Media>>,
            private val offer: JsonField<Offer>,
            private val subject: JsonField<String>,
            private val template: JsonField<Template>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("body") @ExcludeMissing body: JsonField<String> = JsonMissing.of(),
                @JsonProperty("stlVersion")
                @ExcludeMissing
                stlVersion: JsonField<StlVersion> = JsonMissing.of(),
                @JsonProperty("auth") @ExcludeMissing auth: JsonField<Auth> = JsonMissing.of(),
                @JsonProperty("buttons")
                @ExcludeMissing
                buttons: JsonField<List<Button>> = JsonMissing.of(),
                @JsonProperty("card") @ExcludeMissing card: JsonField<Card> = JsonMissing.of(),
                @JsonProperty("carousel")
                @ExcludeMissing
                carousel: JsonField<Carousel> = JsonMissing.of(),
                @JsonProperty("contact")
                @ExcludeMissing
                contact: JsonField<Contact> = JsonMissing.of(),
                @JsonProperty("footer")
                @ExcludeMissing
                footer: JsonField<String> = JsonMissing.of(),
                @JsonProperty("format")
                @ExcludeMissing
                format: JsonField<Format> = JsonMissing.of(),
                @JsonProperty("header")
                @ExcludeMissing
                header: JsonField<String> = JsonMissing.of(),
                @JsonProperty("link") @ExcludeMissing link: JsonField<Link> = JsonMissing.of(),
                @JsonProperty("list") @ExcludeMissing list: JsonField<List> = JsonMissing.of(),
                @JsonProperty("location")
                @ExcludeMissing
                location: JsonField<Location> = JsonMissing.of(),
                @JsonProperty("media")
                @ExcludeMissing
                media: JsonField<List<Media>> = JsonMissing.of(),
                @JsonProperty("offer") @ExcludeMissing offer: JsonField<Offer> = JsonMissing.of(),
                @JsonProperty("subject")
                @ExcludeMissing
                subject: JsonField<String> = JsonMissing.of(),
                @JsonProperty("template")
                @ExcludeMissing
                template: JsonField<Template> = JsonMissing.of(),
            ) : this(
                body,
                stlVersion,
                auth,
                buttons,
                card,
                carousel,
                contact,
                footer,
                format,
                header,
                link,
                list,
                location,
                media,
                offer,
                subject,
                template,
                mutableMapOf(),
            )

            /**
             * Aliases: Body, SMS body, Text, Caption, Content, Description, Prompt, Paragraph.
             * Group: Text and length limits. Usage: Map it to the channel's main text field (body,
             * text, caption, card description or list prompt). Show the main message text; every
             * channel supports it, so never remove it.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun body(): String = body.getRequired("body")

            /**
             * Aliases: none. Group: none (document). Usage: Read it first to choose the parsing
             * rules for the rest of the message. Never remove it.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun stlVersion(): StlVersion = stlVersion.getRequired("stlVersion")

            /**
             * Aliases: Authentication template. Group: Payments and authentication. Usage: Map it
             * to the WhatsApp authentication template or an RCS one-time code read by the SMS
             * Retriever API. Give the recipient a one-time code; where a channel has no code
             * feature, a good candidate to fall back to a code in the body.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun auth(): Optional<Auth> = auth.getOptional("auth")

            /**
             * Aliases: Buttons, Suggestions, Suggested actions, Keyboards, CTA. Group: Buttons and
             * suggested replies. Usage: Map each item to the channel's buttons, suggestions,
             * keyboard or quick replies. Let the recipient reply or act in one tap; past a
             * channel's limit, drop the last items first. Where a channel lacks a type, put its
             * link, number or code in the body, or drop it.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun buttons(): Optional<List<Button>> = buttons.getOptional("buttons")

            /**
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun card(): Optional<Card> = card.getOptional("card")

            /**
             * Aliases: Carousel, Media card carousel, Rich media, Slideshow. Group: Carousel.
             * Usage: Map it to the WhatsApp media card carousel, the RCS carousel, the Viber
             * carousel or a Telegram media group or slideshow. Show several cards to swipe through;
             * where a channel has no carousel, a good candidate to cut to its first card or to turn
             * into a list.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun carousel(): Optional<Carousel> = carousel.getOptional("carousel")

            /**
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun contact(): Optional<Contact> = contact.getOptional("contact")

            /**
             * Aliases: Footer. Group: Footer. Usage: Map it to the WhatsApp footer. Show a short
             * static note under the body; a good candidate for removal, or for folding into the
             * body, elsewhere.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun footer(): Optional<String> = footer.getOptional("footer")

            /**
             * Aliases: Formatting; Markdown (markdown). Group: Text formatting. Usage: Read it to
             * turn STL marks in the text into the channel's markup. Where a channel has no
             * formatting, strip the marks and keep the words; a good candidate to simplify to
             * plain.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun format(): Optional<Format> = format.getOptional("format")

            /**
             * Aliases: Header, Bubble title. Group: Header. Usage: Map it to the WhatsApp text
             * header, the RCS card title, or the Apple bubble title (on a text message, its bold
             * subject). Show a short title above the body; a good candidate to fold into the first
             * line of the body where a channel has no header.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun header(): Optional<String> = header.getOptional("header")

            /**
             * Aliases: Link preview, Rich link, URL message. Group: Other message types. Usage: Map
             * it to an RCS link preview, an Apple rich link or a Viber URL message. Show a web page
             * as a tappable preview; elsewhere a good candidate to simplify into the URL in the
             * body.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun link(): Optional<Link> = link.getOptional("link")

            /**
             * Aliases: List message, List picker. Group: Lists and pickers. Usage: Map it to the
             * Viber list message or the Apple list picker; the body is the list's prompt. Let the
             * recipient pick from a menu; elsewhere a good candidate to simplify into reply buttons
             * or numbered lines in the body.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun list(): Optional<List> = list.getOptional("list")

            /**
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun location(): Optional<Location> = location.getOptional("location")

            /**
             * Aliases: Media, Attachments, Header media, Media group. Group: Media attachments.
             * Usage: Map each item to the channel's media field (header media, attachment, picture,
             * file, or a Telegram media group). Show files with the message; where a channel takes
             * fewer items, send the rest as messages of their own or drop them.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun media(): Optional<List<Media>> = media.getOptional("media")

            /**
             * Aliases: Limited-time offer. Group: Commerce and offers. Usage: Map it to the
             * WhatsApp limited-time offer's expiry date and countdown timer; elsewhere write the
             * expiry as a date in the body. Show how long an offer lasts; elsewhere a good
             * candidate to simplify into a date in the body.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun offer(): Optional<Offer> = offer.getOptional("offer")

            /**
             * Aliases: Subject, MMS subject. Group: Header. Usage: Map it to the MMS subject line.
             * Show a short line above the message where the channel has a subject; channels without
             * one ignore it, so never fold it into the body.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun subject(): Optional<String> = subject.getOptional("subject")

            /**
             * Aliases: Message template, Templates. Group: Approved templates and free-form
             * messages. Usage: Map it to the channel's template object where one exists (WhatsApp;
             * Viber in Russia, Ukraine and Belarus) to submit for approval; free-form channels read
             * only its variables. Leave it out for a free-form message.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun template(): Optional<Template> = template.getOptional("template")

            /**
             * Returns the raw JSON value of [body].
             *
             * Unlike [body], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("body") @ExcludeMissing fun _body(): JsonField<String> = body

            /**
             * Returns the raw JSON value of [stlVersion].
             *
             * Unlike [stlVersion], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("stlVersion")
            @ExcludeMissing
            fun _stlVersion(): JsonField<StlVersion> = stlVersion

            /**
             * Returns the raw JSON value of [auth].
             *
             * Unlike [auth], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("auth") @ExcludeMissing fun _auth(): JsonField<Auth> = auth

            /**
             * Returns the raw JSON value of [buttons].
             *
             * Unlike [buttons], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("buttons")
            @ExcludeMissing
            fun _buttons(): JsonField<List<Button>> = buttons

            /**
             * Returns the raw JSON value of [card].
             *
             * Unlike [card], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("card") @ExcludeMissing fun _card(): JsonField<Card> = card

            /**
             * Returns the raw JSON value of [carousel].
             *
             * Unlike [carousel], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("carousel")
            @ExcludeMissing
            fun _carousel(): JsonField<Carousel> = carousel

            /**
             * Returns the raw JSON value of [contact].
             *
             * Unlike [contact], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("contact") @ExcludeMissing fun _contact(): JsonField<Contact> = contact

            /**
             * Returns the raw JSON value of [footer].
             *
             * Unlike [footer], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("footer") @ExcludeMissing fun _footer(): JsonField<String> = footer

            /**
             * Returns the raw JSON value of [format].
             *
             * Unlike [format], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("format") @ExcludeMissing fun _format(): JsonField<Format> = format

            /**
             * Returns the raw JSON value of [header].
             *
             * Unlike [header], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("header") @ExcludeMissing fun _header(): JsonField<String> = header

            /**
             * Returns the raw JSON value of [link].
             *
             * Unlike [link], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("link") @ExcludeMissing fun _link(): JsonField<Link> = link

            /**
             * Returns the raw JSON value of [list].
             *
             * Unlike [list], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("list") @ExcludeMissing fun _list(): JsonField<List> = list

            /**
             * Returns the raw JSON value of [location].
             *
             * Unlike [location], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("location")
            @ExcludeMissing
            fun _location(): JsonField<Location> = location

            /**
             * Returns the raw JSON value of [media].
             *
             * Unlike [media], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("media") @ExcludeMissing fun _media(): JsonField<List<Media>> = media

            /**
             * Returns the raw JSON value of [offer].
             *
             * Unlike [offer], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("offer") @ExcludeMissing fun _offer(): JsonField<Offer> = offer

            /**
             * Returns the raw JSON value of [subject].
             *
             * Unlike [subject], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("subject") @ExcludeMissing fun _subject(): JsonField<String> = subject

            /**
             * Returns the raw JSON value of [template].
             *
             * Unlike [template], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("template")
            @ExcludeMissing
            fun _template(): JsonField<Template> = template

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
                 * Returns a mutable builder for constructing an instance of [StlMessage].
                 *
                 * The following fields are required:
                 * ```java
                 * .body()
                 * .stlVersion()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [StlMessage]. */
            class Builder internal constructor() {

                private var body: JsonField<String>? = null
                private var stlVersion: JsonField<StlVersion>? = null
                private var auth: JsonField<Auth> = JsonMissing.of()
                private var buttons: JsonField<MutableList<Button>>? = null
                private var card: JsonField<Card> = JsonMissing.of()
                private var carousel: JsonField<Carousel> = JsonMissing.of()
                private var contact: JsonField<Contact> = JsonMissing.of()
                private var footer: JsonField<String> = JsonMissing.of()
                private var format: JsonField<Format> = JsonMissing.of()
                private var header: JsonField<String> = JsonMissing.of()
                private var link: JsonField<Link> = JsonMissing.of()
                private var list: JsonField<List> = JsonMissing.of()
                private var location: JsonField<Location> = JsonMissing.of()
                private var media: JsonField<MutableList<Media>>? = null
                private var offer: JsonField<Offer> = JsonMissing.of()
                private var subject: JsonField<String> = JsonMissing.of()
                private var template: JsonField<Template> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(stlMessage: StlMessage) = apply {
                    body = stlMessage.body
                    stlVersion = stlMessage.stlVersion
                    auth = stlMessage.auth
                    buttons = stlMessage.buttons.map { it.toMutableList() }
                    card = stlMessage.card
                    carousel = stlMessage.carousel
                    contact = stlMessage.contact
                    footer = stlMessage.footer
                    format = stlMessage.format
                    header = stlMessage.header
                    link = stlMessage.link
                    list = stlMessage.list
                    location = stlMessage.location
                    media = stlMessage.media.map { it.toMutableList() }
                    offer = stlMessage.offer
                    subject = stlMessage.subject
                    template = stlMessage.template
                    additionalProperties = stlMessage.additionalProperties.toMutableMap()
                }

                /**
                 * Aliases: Body, SMS body, Text, Caption, Content, Description, Prompt, Paragraph.
                 * Group: Text and length limits. Usage: Map it to the channel's main text field
                 * (body, text, caption, card description or list prompt). Show the main message
                 * text; every channel supports it, so never remove it.
                 */
                fun body(body: String) = body(JsonField.of(body))

                /**
                 * Sets [Builder.body] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.body] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun body(body: JsonField<String>) = apply { this.body = body }

                /**
                 * Aliases: none. Group: none (document). Usage: Read it first to choose the parsing
                 * rules for the rest of the message. Never remove it.
                 */
                fun stlVersion(stlVersion: StlVersion) = stlVersion(JsonField.of(stlVersion))

                /**
                 * Sets [Builder.stlVersion] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.stlVersion] with a well-typed [StlVersion] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun stlVersion(stlVersion: JsonField<StlVersion>) = apply {
                    this.stlVersion = stlVersion
                }

                /**
                 * Aliases: Authentication template. Group: Payments and authentication. Usage: Map
                 * it to the WhatsApp authentication template or an RCS one-time code read by the
                 * SMS Retriever API. Give the recipient a one-time code; where a channel has no
                 * code feature, a good candidate to fall back to a code in the body.
                 */
                fun auth(auth: Auth) = auth(JsonField.of(auth))

                /**
                 * Sets [Builder.auth] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.auth] with a well-typed [Auth] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun auth(auth: JsonField<Auth>) = apply { this.auth = auth }

                /**
                 * Aliases: Buttons, Suggestions, Suggested actions, Keyboards, CTA. Group: Buttons
                 * and suggested replies. Usage: Map each item to the channel's buttons,
                 * suggestions, keyboard or quick replies. Let the recipient reply or act in one
                 * tap; past a channel's limit, drop the last items first. Where a channel lacks a
                 * type, put its link, number or code in the body, or drop it.
                 */
                fun buttons(buttons: List<Button>) = buttons(JsonField.of(buttons))

                /**
                 * Sets [Builder.buttons] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.buttons] with a well-typed `List<Button>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun buttons(buttons: JsonField<List<Button>>) = apply {
                    this.buttons = buttons.map { it.toMutableList() }
                }

                /**
                 * Adds a single [Button] to [buttons].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addButton(button: Button) = apply {
                    buttons =
                        (buttons ?: JsonField.of(mutableListOf())).also {
                            checkKnown("buttons", it).add(button)
                        }
                }

                fun card(card: Card) = card(JsonField.of(card))

                /**
                 * Sets [Builder.card] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.card] with a well-typed [Card] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun card(card: JsonField<Card>) = apply { this.card = card }

                /**
                 * Aliases: Carousel, Media card carousel, Rich media, Slideshow. Group: Carousel.
                 * Usage: Map it to the WhatsApp media card carousel, the RCS carousel, the Viber
                 * carousel or a Telegram media group or slideshow. Show several cards to swipe
                 * through; where a channel has no carousel, a good candidate to cut to its first
                 * card or to turn into a list.
                 */
                fun carousel(carousel: Carousel) = carousel(JsonField.of(carousel))

                /**
                 * Sets [Builder.carousel] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.carousel] with a well-typed [Carousel] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun carousel(carousel: JsonField<Carousel>) = apply { this.carousel = carousel }

                fun contact(contact: Contact) = contact(JsonField.of(contact))

                /**
                 * Sets [Builder.contact] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.contact] with a well-typed [Contact] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun contact(contact: JsonField<Contact>) = apply { this.contact = contact }

                /**
                 * Aliases: Footer. Group: Footer. Usage: Map it to the WhatsApp footer. Show a
                 * short static note under the body; a good candidate for removal, or for folding
                 * into the body, elsewhere.
                 */
                fun footer(footer: String) = footer(JsonField.of(footer))

                /**
                 * Sets [Builder.footer] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.footer] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun footer(footer: JsonField<String>) = apply { this.footer = footer }

                /**
                 * Aliases: Formatting; Markdown (markdown). Group: Text formatting. Usage: Read it
                 * to turn STL marks in the text into the channel's markup. Where a channel has no
                 * formatting, strip the marks and keep the words; a good candidate to simplify to
                 * plain.
                 */
                fun format(format: Format) = format(JsonField.of(format))

                /**
                 * Sets [Builder.format] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.format] with a well-typed [Format] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun format(format: JsonField<Format>) = apply { this.format = format }

                /**
                 * Aliases: Header, Bubble title. Group: Header. Usage: Map it to the WhatsApp text
                 * header, the RCS card title, or the Apple bubble title (on a text message, its
                 * bold subject). Show a short title above the body; a good candidate to fold into
                 * the first line of the body where a channel has no header.
                 */
                fun header(header: String) = header(JsonField.of(header))

                /**
                 * Sets [Builder.header] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.header] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun header(header: JsonField<String>) = apply { this.header = header }

                /**
                 * Aliases: Link preview, Rich link, URL message. Group: Other message types. Usage:
                 * Map it to an RCS link preview, an Apple rich link or a Viber URL message. Show a
                 * web page as a tappable preview; elsewhere a good candidate to simplify into the
                 * URL in the body.
                 */
                fun link(link: Link) = link(JsonField.of(link))

                /**
                 * Sets [Builder.link] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.link] with a well-typed [Link] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun link(link: JsonField<Link>) = apply { this.link = link }

                /**
                 * Aliases: List message, List picker. Group: Lists and pickers. Usage: Map it to
                 * the Viber list message or the Apple list picker; the body is the list's prompt.
                 * Let the recipient pick from a menu; elsewhere a good candidate to simplify into
                 * reply buttons or numbered lines in the body.
                 */
                fun list(list: List) = list(JsonField.of(list))

                /**
                 * Sets [Builder.list] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.list] with a well-typed [List] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun list(list: JsonField<List>) = apply { this.list = list }

                fun location(location: Location) = location(JsonField.of(location))

                /**
                 * Sets [Builder.location] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.location] with a well-typed [Location] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun location(location: JsonField<Location>) = apply { this.location = location }

                /**
                 * Aliases: Media, Attachments, Header media, Media group. Group: Media attachments.
                 * Usage: Map each item to the channel's media field (header media, attachment,
                 * picture, file, or a Telegram media group). Show files with the message; where a
                 * channel takes fewer items, send the rest as messages of their own or drop them.
                 */
                fun media(media: List<Media>) = media(JsonField.of(media))

                /**
                 * Sets [Builder.media] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.media] with a well-typed `List<Media>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun media(media: JsonField<List<Media>>) = apply {
                    this.media = media.map { it.toMutableList() }
                }

                /**
                 * Adds a single [Media] to [Builder.media].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addMedia(media: Media) = apply {
                    this.media =
                        (this.media ?: JsonField.of(mutableListOf())).also {
                            checkKnown("media", it).add(media)
                        }
                }

                /**
                 * Aliases: Limited-time offer. Group: Commerce and offers. Usage: Map it to the
                 * WhatsApp limited-time offer's expiry date and countdown timer; elsewhere write
                 * the expiry as a date in the body. Show how long an offer lasts; elsewhere a good
                 * candidate to simplify into a date in the body.
                 */
                fun offer(offer: Offer) = offer(JsonField.of(offer))

                /**
                 * Sets [Builder.offer] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.offer] with a well-typed [Offer] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun offer(offer: JsonField<Offer>) = apply { this.offer = offer }

                /**
                 * Aliases: Subject, MMS subject. Group: Header. Usage: Map it to the MMS subject
                 * line. Show a short line above the message where the channel has a subject;
                 * channels without one ignore it, so never fold it into the body.
                 */
                fun subject(subject: String) = subject(JsonField.of(subject))

                /**
                 * Sets [Builder.subject] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.subject] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun subject(subject: JsonField<String>) = apply { this.subject = subject }

                /**
                 * Aliases: Message template, Templates. Group: Approved templates and free-form
                 * messages. Usage: Map it to the channel's template object where one exists
                 * (WhatsApp; Viber in Russia, Ukraine and Belarus) to submit for approval;
                 * free-form channels read only its variables. Leave it out for a free-form message.
                 */
                fun template(template: Template) = template(JsonField.of(template))

                /**
                 * Sets [Builder.template] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.template] with a well-typed [Template] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun template(template: JsonField<Template>) = apply { this.template = template }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [StlMessage].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .body()
                 * .stlVersion()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): StlMessage =
                    StlMessage(
                        checkRequired("body", body),
                        checkRequired("stlVersion", stlVersion),
                        auth,
                        (buttons ?: JsonMissing.of()).map { it.toImmutable() },
                        card,
                        carousel,
                        contact,
                        footer,
                        format,
                        header,
                        link,
                        list,
                        location,
                        (media ?: JsonMissing.of()).map { it.toImmutable() },
                        offer,
                        subject,
                        template,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws SentInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): StlMessage = apply {
                if (validated) {
                    return@apply
                }

                body()
                stlVersion().validate()
                auth().ifPresent { it.validate() }
                buttons().ifPresent { it.forEach { it.validate() } }
                card().ifPresent { it.validate() }
                carousel().ifPresent { it.validate() }
                contact().ifPresent { it.validate() }
                footer()
                format().ifPresent { it.validate() }
                header()
                link().ifPresent { it.validate() }
                list().ifPresent { it.validate() }
                location().ifPresent { it.validate() }
                media().ifPresent { it.forEach { it.validate() } }
                offer().ifPresent { it.validate() }
                subject()
                template().ifPresent { it.validate() }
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
                (if (body.asKnown().isPresent) 1 else 0) +
                    (stlVersion.asKnown().getOrNull()?.validity() ?: 0) +
                    (auth.asKnown().getOrNull()?.validity() ?: 0) +
                    (buttons.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                    (card.asKnown().getOrNull()?.validity() ?: 0) +
                    (carousel.asKnown().getOrNull()?.validity() ?: 0) +
                    (contact.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (footer.asKnown().isPresent) 1 else 0) +
                    (format.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (header.asKnown().isPresent) 1 else 0) +
                    (link.asKnown().getOrNull()?.validity() ?: 0) +
                    (list.asKnown().getOrNull()?.validity() ?: 0) +
                    (location.asKnown().getOrNull()?.validity() ?: 0) +
                    (media.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                    (offer.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (subject.asKnown().isPresent) 1 else 0) +
                    (template.asKnown().getOrNull()?.validity() ?: 0)

            /**
             * Aliases: none. Group: none (document). Usage: Read it first to choose the parsing
             * rules for the rest of the message. Never remove it.
             */
            class StlVersion
            @JsonCreator
            private constructor(private val value: JsonField<String>) : Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    @JvmField val _1_0 = of("1.0")

                    @JvmStatic fun of(value: String) = StlVersion(JsonField.of(value))
                }

                /** An enum containing [StlVersion]'s known values. */
                enum class Known {
                    _1_0
                }

                /**
                 * An enum containing [StlVersion]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [StlVersion] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    _1_0,
                    /**
                     * An enum member indicating that [StlVersion] was instantiated with an unknown
                     * value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        _1_0 -> Value._1_0
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws SentInvalidDataException if this class instance's value is a not a known
                 *   member.
                 */
                fun known(): Known =
                    when (this) {
                        _1_0 -> Known._1_0
                        else -> throw SentInvalidDataException("Unknown StlVersion: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws SentInvalidDataException if this class instance's value does not have the
                 *   expected primitive type.
                 */
                fun asString(): String =
                    _value().asString().orElseThrow {
                        SentInvalidDataException("Value is not a String")
                    }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws SentInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): StlVersion = apply {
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
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is StlVersion && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            /**
             * Aliases: Authentication template. Group: Payments and authentication. Usage: Map it
             * to the WhatsApp authentication template or an RCS one-time code read by the SMS
             * Retriever API. Give the recipient a one-time code; where a channel has no code
             * feature, a good candidate to fall back to a code in the body.
             */
            class Auth
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val code: JsonField<String>,
                private val method: JsonField<Method>,
                private val apps: JsonField<List<App>>,
                private val delivery: JsonField<Delivery>,
                private val expiryMinutes: JsonField<Long>,
                private val label: JsonField<String>,
                private val securityNote: JsonField<Boolean>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("code")
                    @ExcludeMissing
                    code: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("method")
                    @ExcludeMissing
                    method: JsonField<Method> = JsonMissing.of(),
                    @JsonProperty("apps")
                    @ExcludeMissing
                    apps: JsonField<List<App>> = JsonMissing.of(),
                    @JsonProperty("delivery")
                    @ExcludeMissing
                    delivery: JsonField<Delivery> = JsonMissing.of(),
                    @JsonProperty("expiryMinutes")
                    @ExcludeMissing
                    expiryMinutes: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("label")
                    @ExcludeMissing
                    label: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("securityNote")
                    @ExcludeMissing
                    securityNote: JsonField<Boolean> = JsonMissing.of(),
                ) : this(
                    code,
                    method,
                    apps,
                    delivery,
                    expiryMinutes,
                    label,
                    securityNote,
                    mutableMapOf(),
                )

                /**
                 * Aliases: OTP code. Group: Payments and authentication. Usage: Map it to the
                 * one-time code (on WhatsApp, the only variable). Give the recipient the code;
                 * never remove it.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun code(): String = code.getRequired("code")

                /**
                 * Aliases: OTP (otp). Group: Payments and authentication. Usage: Read it to choose
                 * the kind of authentication; STL 1.0 has one-time codes only. Never remove it.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun method(): Method = method.getRequired("method")

                /**
                 * Aliases: Supported apps, Autofill apps. Group: Payments and authentication.
                 * Usage: Map it to WhatsApp's supported apps for a one-tap button. Needed for
                 * one-tap; other channels ignore it today.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun apps(): Optional<List<App>> = apps.getOptional("apps")

                /**
                 * Aliases: OTP button; Copy code (copyCode); One-tap (oneTap). Group: Payments and
                 * authentication. Usage: Map it to the WhatsApp authentication button type. Let the
                 * recipient copy or autofill the code in one tap; drop it on channels without code
                 * buttons.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun delivery(): Optional<Delivery> = delivery.getOptional("delivery")

                /**
                 * Aliases: Code expiration, Expiry note. Group: Payments and authentication. Usage:
                 * Map it to the expiry footer WhatsApp adds ("This code expires in 10 minutes.").
                 * Say how long the code lasts; other channels ignore it, since their text is the
                 * body.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun expiryMinutes(): Optional<Long> = expiryMinutes.getOptional("expiryMinutes")

                /**
                 * Aliases: Button label. Group: Payments and authentication. Usage: Map it to the
                 * label of the code button. Name the action; channels that set their own label
                 * ignore it.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun label(): Optional<String> = label.getOptional("label")

                /**
                 * Aliases: Security recommendation. Group: Payments and authentication. Usage: Map
                 * it to the security line WhatsApp adds after the code ("For your security, do not
                 * share this code."). Warn the recipient not to share the code; other channels
                 * ignore it, since their text is the body.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun securityNote(): Optional<Boolean> = securityNote.getOptional("securityNote")

                /**
                 * Returns the raw JSON value of [code].
                 *
                 * Unlike [code], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("code") @ExcludeMissing fun _code(): JsonField<String> = code

                /**
                 * Returns the raw JSON value of [method].
                 *
                 * Unlike [method], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("method") @ExcludeMissing fun _method(): JsonField<Method> = method

                /**
                 * Returns the raw JSON value of [apps].
                 *
                 * Unlike [apps], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("apps") @ExcludeMissing fun _apps(): JsonField<List<App>> = apps

                /**
                 * Returns the raw JSON value of [delivery].
                 *
                 * Unlike [delivery], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("delivery")
                @ExcludeMissing
                fun _delivery(): JsonField<Delivery> = delivery

                /**
                 * Returns the raw JSON value of [expiryMinutes].
                 *
                 * Unlike [expiryMinutes], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("expiryMinutes")
                @ExcludeMissing
                fun _expiryMinutes(): JsonField<Long> = expiryMinutes

                /**
                 * Returns the raw JSON value of [label].
                 *
                 * Unlike [label], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("label") @ExcludeMissing fun _label(): JsonField<String> = label

                /**
                 * Returns the raw JSON value of [securityNote].
                 *
                 * Unlike [securityNote], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("securityNote")
                @ExcludeMissing
                fun _securityNote(): JsonField<Boolean> = securityNote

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
                     * Returns a mutable builder for constructing an instance of [Auth].
                     *
                     * The following fields are required:
                     * ```java
                     * .code()
                     * .method()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Auth]. */
                class Builder internal constructor() {

                    private var code: JsonField<String>? = null
                    private var method: JsonField<Method>? = null
                    private var apps: JsonField<MutableList<App>>? = null
                    private var delivery: JsonField<Delivery> = JsonMissing.of()
                    private var expiryMinutes: JsonField<Long> = JsonMissing.of()
                    private var label: JsonField<String> = JsonMissing.of()
                    private var securityNote: JsonField<Boolean> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(auth: Auth) = apply {
                        code = auth.code
                        method = auth.method
                        apps = auth.apps.map { it.toMutableList() }
                        delivery = auth.delivery
                        expiryMinutes = auth.expiryMinutes
                        label = auth.label
                        securityNote = auth.securityNote
                        additionalProperties = auth.additionalProperties.toMutableMap()
                    }

                    /**
                     * Aliases: OTP code. Group: Payments and authentication. Usage: Map it to the
                     * one-time code (on WhatsApp, the only variable). Give the recipient the code;
                     * never remove it.
                     */
                    fun code(code: String) = code(JsonField.of(code))

                    /**
                     * Sets [Builder.code] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.code] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun code(code: JsonField<String>) = apply { this.code = code }

                    /**
                     * Aliases: OTP (otp). Group: Payments and authentication. Usage: Read it to
                     * choose the kind of authentication; STL 1.0 has one-time codes only. Never
                     * remove it.
                     */
                    fun method(method: Method) = method(JsonField.of(method))

                    /**
                     * Sets [Builder.method] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.method] with a well-typed [Method] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun method(method: JsonField<Method>) = apply { this.method = method }

                    /**
                     * Aliases: Supported apps, Autofill apps. Group: Payments and authentication.
                     * Usage: Map it to WhatsApp's supported apps for a one-tap button. Needed for
                     * one-tap; other channels ignore it today.
                     */
                    fun apps(apps: List<App>) = apps(JsonField.of(apps))

                    /**
                     * Sets [Builder.apps] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.apps] with a well-typed `List<App>` value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun apps(apps: JsonField<List<App>>) = apply {
                        this.apps = apps.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [App] to [apps].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addApp(app: App) = apply {
                        apps =
                            (apps ?: JsonField.of(mutableListOf())).also {
                                checkKnown("apps", it).add(app)
                            }
                    }

                    /**
                     * Aliases: OTP button; Copy code (copyCode); One-tap (oneTap). Group: Payments
                     * and authentication. Usage: Map it to the WhatsApp authentication button type.
                     * Let the recipient copy or autofill the code in one tap; drop it on channels
                     * without code buttons.
                     */
                    fun delivery(delivery: Delivery) = delivery(JsonField.of(delivery))

                    /**
                     * Sets [Builder.delivery] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.delivery] with a well-typed [Delivery] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun delivery(delivery: JsonField<Delivery>) = apply { this.delivery = delivery }

                    /**
                     * Aliases: Code expiration, Expiry note. Group: Payments and authentication.
                     * Usage: Map it to the expiry footer WhatsApp adds ("This code expires in 10
                     * minutes."). Say how long the code lasts; other channels ignore it, since
                     * their text is the body.
                     */
                    fun expiryMinutes(expiryMinutes: Long) =
                        expiryMinutes(JsonField.of(expiryMinutes))

                    /**
                     * Sets [Builder.expiryMinutes] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.expiryMinutes] with a well-typed [Long]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun expiryMinutes(expiryMinutes: JsonField<Long>) = apply {
                        this.expiryMinutes = expiryMinutes
                    }

                    /**
                     * Aliases: Button label. Group: Payments and authentication. Usage: Map it to
                     * the label of the code button. Name the action; channels that set their own
                     * label ignore it.
                     */
                    fun label(label: String) = label(JsonField.of(label))

                    /**
                     * Sets [Builder.label] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.label] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun label(label: JsonField<String>) = apply { this.label = label }

                    /**
                     * Aliases: Security recommendation. Group: Payments and authentication. Usage:
                     * Map it to the security line WhatsApp adds after the code ("For your security,
                     * do not share this code."). Warn the recipient not to share the code; other
                     * channels ignore it, since their text is the body.
                     */
                    fun securityNote(securityNote: Boolean) =
                        securityNote(JsonField.of(securityNote))

                    /**
                     * Sets [Builder.securityNote] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.securityNote] with a well-typed [Boolean]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun securityNote(securityNote: JsonField<Boolean>) = apply {
                        this.securityNote = securityNote
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Auth].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .code()
                     * .method()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Auth =
                        Auth(
                            checkRequired("code", code),
                            checkRequired("method", method),
                            (apps ?: JsonMissing.of()).map { it.toImmutable() },
                            delivery,
                            expiryMinutes,
                            label,
                            securityNote,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws SentInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Auth = apply {
                    if (validated) {
                        return@apply
                    }

                    code()
                    method().validate()
                    apps().ifPresent { it.forEach { it.validate() } }
                    delivery().ifPresent { it.validate() }
                    expiryMinutes()
                    label()
                    securityNote()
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
                    (if (code.asKnown().isPresent) 1 else 0) +
                        (method.asKnown().getOrNull()?.validity() ?: 0) +
                        (apps.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                        (delivery.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (expiryMinutes.asKnown().isPresent) 1 else 0) +
                        (if (label.asKnown().isPresent) 1 else 0) +
                        (if (securityNote.asKnown().isPresent) 1 else 0)

                /**
                 * Aliases: OTP (otp). Group: Payments and authentication. Usage: Read it to choose
                 * the kind of authentication; STL 1.0 has one-time codes only. Never remove it.
                 */
                class Method
                @JsonCreator
                private constructor(private val value: JsonField<String>) : Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val OTP = of("otp")

                        @JvmStatic fun of(value: String) = Method(JsonField.of(value))
                    }

                    /** An enum containing [Method]'s known values. */
                    enum class Known {
                        OTP
                    }

                    /**
                     * An enum containing [Method]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Method] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        OTP,
                        /**
                         * An enum member indicating that [Method] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            OTP -> Value.OTP
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws SentInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            OTP -> Known.OTP
                            else -> throw SentInvalidDataException("Unknown Method: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws SentInvalidDataException if this class instance's value does not have
                     *   the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            SentInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws SentInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Method = apply {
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
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Method && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                class App
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val packageName: JsonField<String>,
                    private val signatureHash: JsonField<String>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("packageName")
                        @ExcludeMissing
                        packageName: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("signatureHash")
                        @ExcludeMissing
                        signatureHash: JsonField<String> = JsonMissing.of(),
                    ) : this(packageName, signatureHash, mutableMapOf())

                    /**
                     * Aliases: Package name. Group: Payments and authentication. Usage: Map it to
                     * the Android package name of the app that fills in the code. Name the app;
                     * never remove it.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type or
                     *   is unexpectedly missing or null (e.g. if the server responded with an
                     *   unexpected value).
                     */
                    fun packageName(): String = packageName.getRequired("packageName")

                    /**
                     * Aliases: App signature hash. Group: Payments and authentication. Usage: Map
                     * it to the app's 11-character signing-key hash, the one Android's SMS
                     * Retriever uses. Prove the app is the one named; never remove it.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type or
                     *   is unexpectedly missing or null (e.g. if the server responded with an
                     *   unexpected value).
                     */
                    fun signatureHash(): String = signatureHash.getRequired("signatureHash")

                    /**
                     * Returns the raw JSON value of [packageName].
                     *
                     * Unlike [packageName], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("packageName")
                    @ExcludeMissing
                    fun _packageName(): JsonField<String> = packageName

                    /**
                     * Returns the raw JSON value of [signatureHash].
                     *
                     * Unlike [signatureHash], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("signatureHash")
                    @ExcludeMissing
                    fun _signatureHash(): JsonField<String> = signatureHash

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
                         * Returns a mutable builder for constructing an instance of [App].
                         *
                         * The following fields are required:
                         * ```java
                         * .packageName()
                         * .signatureHash()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [App]. */
                    class Builder internal constructor() {

                        private var packageName: JsonField<String>? = null
                        private var signatureHash: JsonField<String>? = null
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(app: App) = apply {
                            packageName = app.packageName
                            signatureHash = app.signatureHash
                            additionalProperties = app.additionalProperties.toMutableMap()
                        }

                        /**
                         * Aliases: Package name. Group: Payments and authentication. Usage: Map it
                         * to the Android package name of the app that fills in the code. Name the
                         * app; never remove it.
                         */
                        fun packageName(packageName: String) =
                            packageName(JsonField.of(packageName))

                        /**
                         * Sets [Builder.packageName] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.packageName] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun packageName(packageName: JsonField<String>) = apply {
                            this.packageName = packageName
                        }

                        /**
                         * Aliases: App signature hash. Group: Payments and authentication. Usage:
                         * Map it to the app's 11-character signing-key hash, the one Android's SMS
                         * Retriever uses. Prove the app is the one named; never remove it.
                         */
                        fun signatureHash(signatureHash: String) =
                            signatureHash(JsonField.of(signatureHash))

                        /**
                         * Sets [Builder.signatureHash] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.signatureHash] with a well-typed
                         * [String] value instead. This method is primarily for setting the field to
                         * an undocumented or not yet supported value.
                         */
                        fun signatureHash(signatureHash: JsonField<String>) = apply {
                            this.signatureHash = signatureHash
                        }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [App].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .packageName()
                         * .signatureHash()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): App =
                            App(
                                checkRequired("packageName", packageName),
                                checkRequired("signatureHash", signatureHash),
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws SentInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): App = apply {
                        if (validated) {
                            return@apply
                        }

                        packageName()
                        signatureHash()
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
                        (if (packageName.asKnown().isPresent) 1 else 0) +
                            (if (signatureHash.asKnown().isPresent) 1 else 0)

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is App &&
                            packageName == other.packageName &&
                            signatureHash == other.signatureHash &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(packageName, signatureHash, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "App{packageName=$packageName, signatureHash=$signatureHash, additionalProperties=$additionalProperties}"
                }

                /**
                 * Aliases: OTP button; Copy code (copyCode); One-tap (oneTap). Group: Payments and
                 * authentication. Usage: Map it to the WhatsApp authentication button type. Let the
                 * recipient copy or autofill the code in one tap; drop it on channels without code
                 * buttons.
                 */
                class Delivery
                @JsonCreator
                private constructor(private val value: JsonField<String>) : Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val COPY_CODE = of("copyCode")

                        @JvmField val ONE_TAP = of("oneTap")

                        @JvmStatic fun of(value: String) = Delivery(JsonField.of(value))
                    }

                    /** An enum containing [Delivery]'s known values. */
                    enum class Known {
                        COPY_CODE,
                        ONE_TAP,
                    }

                    /**
                     * An enum containing [Delivery]'s known values, as well as an [_UNKNOWN]
                     * member.
                     *
                     * An instance of [Delivery] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        COPY_CODE,
                        ONE_TAP,
                        /**
                         * An enum member indicating that [Delivery] was instantiated with an
                         * unknown value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            COPY_CODE -> Value.COPY_CODE
                            ONE_TAP -> Value.ONE_TAP
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws SentInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            COPY_CODE -> Known.COPY_CODE
                            ONE_TAP -> Known.ONE_TAP
                            else -> throw SentInvalidDataException("Unknown Delivery: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws SentInvalidDataException if this class instance's value does not have
                     *   the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            SentInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws SentInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Delivery = apply {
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
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Delivery && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Auth &&
                        code == other.code &&
                        method == other.method &&
                        apps == other.apps &&
                        delivery == other.delivery &&
                        expiryMinutes == other.expiryMinutes &&
                        label == other.label &&
                        securityNote == other.securityNote &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        code,
                        method,
                        apps,
                        delivery,
                        expiryMinutes,
                        label,
                        securityNote,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Auth{code=$code, method=$method, apps=$apps, delivery=$delivery, expiryMinutes=$expiryMinutes, label=$label, securityNote=$securityNote, additionalProperties=$additionalProperties}"
            }

            class Button
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val label: JsonField<String>,
                private val type: JsonField<Type>,
                private val code: JsonField<String>,
                private val event: JsonField<Event>,
                private val flowId: JsonField<String>,
                private val location: JsonField<Location>,
                private val open: JsonField<Open>,
                private val payload: JsonField<String>,
                private val phone: JsonField<String>,
                private val size: JsonField<Size>,
                private val url: JsonValue,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("label")
                    @ExcludeMissing
                    label: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                    @JsonProperty("code")
                    @ExcludeMissing
                    code: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("event")
                    @ExcludeMissing
                    event: JsonField<Event> = JsonMissing.of(),
                    @JsonProperty("flowId")
                    @ExcludeMissing
                    flowId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("location")
                    @ExcludeMissing
                    location: JsonField<Location> = JsonMissing.of(),
                    @JsonProperty("open") @ExcludeMissing open: JsonField<Open> = JsonMissing.of(),
                    @JsonProperty("payload")
                    @ExcludeMissing
                    payload: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("phone")
                    @ExcludeMissing
                    phone: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("size") @ExcludeMissing size: JsonField<Size> = JsonMissing.of(),
                    @JsonProperty("url") @ExcludeMissing url: JsonValue = JsonMissing.of(),
                ) : this(
                    label,
                    type,
                    code,
                    event,
                    flowId,
                    location,
                    open,
                    payload,
                    phone,
                    size,
                    url,
                    mutableMapOf(),
                )

                /**
                 * Aliases: Button label. Group: Buttons and suggested replies. Usage: Map it to the
                 * button's text. Name the action; never remove it, and shorten it to the channel's
                 * limit (25 on WhatsApp and RCS, 30 on Viber).
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun label(): String = label.getRequired("label")

                /**
                 * Aliases: Quick reply, Suggested reply, Callback (reply); URL button, Open URL,
                 * Mini App, Web app (url); Phone number, Dial (call); Copy code, Copy-text, Coupon
                 * code (copyCode); Share location, Request location (shareLocation); View location
                 * (viewLocation); Create calendar event (calendar); WhatsApp Flow (flow). Group:
                 * Buttons and suggested replies. Usage: Read it to pick the channel's button kind.
                 * Do the right thing on tap; drop the button where a channel lacks the kind.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun type(): Type = type.getRequired("type")

                /**
                 * Aliases: Code. Group: Buttons and suggested replies. Usage: Map it to the code a
                 * copyCode button copies (WhatsApp up to 20 characters). Put the code on the
                 * clipboard; required for copyCode.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun code(): Optional<String> = code.getOptional("code")

                /**
                 * Aliases: Calendar event. Group: Buttons and suggested replies. Usage: Map it to
                 * the event an RCS create-calendar-event action adds. Save the event to the
                 * recipient's calendar; required for calendar.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun event(): Optional<Event> = event.getOptional("event")

                /**
                 * Aliases: Flow ID. Group: Buttons and suggested replies. Usage: Map it to the
                 * flow_id of a WhatsApp FLOW button: the id WhatsApp Manager shows for a Flow
                 * published on the WhatsApp account that sends the template. Open the Flow;
                 * required for flow. Only WhatsApp shows a flow button; drop it on every other
                 * channel.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun flowId(): Optional<String> = flowId.getOptional("flowId")

                /**
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun location(): Optional<Location> = location.getOptional("location")

                /**
                 * Aliases: Webview (webview). Group: Buttons and suggested replies. Usage: Map it
                 * to the RCS browser or webview choice, or a Telegram Mini App for webview. Open
                 * the page in a browser or inside the chat; where a channel opens a browser only, a
                 * good candidate to remove.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun open(): Optional<Open> = open.getOptional("open")

                /**
                 * Aliases: Postback data, Callback data. Group: Buttons and suggested replies.
                 * Usage: Send it back when a reply button is tapped (RCS up to 2,048 characters;
                 * Telegram 1–64 bytes). Tell the replies apart; where a channel sends back the
                 * label only, a good candidate to remove.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun payload(): Optional<String> = payload.getOptional("payload")

                /**
                 * Aliases: Number. Group: Buttons and suggested replies. Usage: Map it to the
                 * number a call button dials (WhatsApp 20 characters). Start a phone call; required
                 * for call.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun phone(): Optional<String> = phone.getOptional("phone")

                /**
                 * Aliases: Webview mode. Group: Buttons and suggested replies. Usage: Map it to the
                 * RCS webview mode. Size the in-chat page; drop it on every other channel.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun size(): Optional<Size> = size.getOptional("size")

                /**
                 * Aliases: none. Group: Buttons and suggested replies. Usage: Map it to the address
                 * a url button opens (WhatsApp up to 2,000 characters with 1 variable at the end;
                 * Viber 1,000). Open the page; required for url.
                 *
                 * This arbitrary value can be deserialized into a custom type using the `convert`
                 * method:
                 * ```java
                 * MyClass myObject = button.url().convert(MyClass.class);
                 * ```
                 */
                @JsonProperty("url") @ExcludeMissing fun _url(): JsonValue = url

                /**
                 * Returns the raw JSON value of [label].
                 *
                 * Unlike [label], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("label") @ExcludeMissing fun _label(): JsonField<String> = label

                /**
                 * Returns the raw JSON value of [type].
                 *
                 * Unlike [type], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

                /**
                 * Returns the raw JSON value of [code].
                 *
                 * Unlike [code], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("code") @ExcludeMissing fun _code(): JsonField<String> = code

                /**
                 * Returns the raw JSON value of [event].
                 *
                 * Unlike [event], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("event") @ExcludeMissing fun _event(): JsonField<Event> = event

                /**
                 * Returns the raw JSON value of [flowId].
                 *
                 * Unlike [flowId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("flowId") @ExcludeMissing fun _flowId(): JsonField<String> = flowId

                /**
                 * Returns the raw JSON value of [location].
                 *
                 * Unlike [location], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("location")
                @ExcludeMissing
                fun _location(): JsonField<Location> = location

                /**
                 * Returns the raw JSON value of [open].
                 *
                 * Unlike [open], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("open") @ExcludeMissing fun _open(): JsonField<Open> = open

                /**
                 * Returns the raw JSON value of [payload].
                 *
                 * Unlike [payload], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("payload") @ExcludeMissing fun _payload(): JsonField<String> = payload

                /**
                 * Returns the raw JSON value of [phone].
                 *
                 * Unlike [phone], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("phone") @ExcludeMissing fun _phone(): JsonField<String> = phone

                /**
                 * Returns the raw JSON value of [size].
                 *
                 * Unlike [size], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("size") @ExcludeMissing fun _size(): JsonField<Size> = size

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
                     * Returns a mutable builder for constructing an instance of [Button].
                     *
                     * The following fields are required:
                     * ```java
                     * .label()
                     * .type()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Button]. */
                class Builder internal constructor() {

                    private var label: JsonField<String>? = null
                    private var type: JsonField<Type>? = null
                    private var code: JsonField<String> = JsonMissing.of()
                    private var event: JsonField<Event> = JsonMissing.of()
                    private var flowId: JsonField<String> = JsonMissing.of()
                    private var location: JsonField<Location> = JsonMissing.of()
                    private var open: JsonField<Open> = JsonMissing.of()
                    private var payload: JsonField<String> = JsonMissing.of()
                    private var phone: JsonField<String> = JsonMissing.of()
                    private var size: JsonField<Size> = JsonMissing.of()
                    private var url: JsonValue = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(button: Button) = apply {
                        label = button.label
                        type = button.type
                        code = button.code
                        event = button.event
                        flowId = button.flowId
                        location = button.location
                        open = button.open
                        payload = button.payload
                        phone = button.phone
                        size = button.size
                        url = button.url
                        additionalProperties = button.additionalProperties.toMutableMap()
                    }

                    /**
                     * Aliases: Button label. Group: Buttons and suggested replies. Usage: Map it to
                     * the button's text. Name the action; never remove it, and shorten it to the
                     * channel's limit (25 on WhatsApp and RCS, 30 on Viber).
                     */
                    fun label(label: String) = label(JsonField.of(label))

                    /**
                     * Sets [Builder.label] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.label] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun label(label: JsonField<String>) = apply { this.label = label }

                    /**
                     * Aliases: Quick reply, Suggested reply, Callback (reply); URL button, Open
                     * URL, Mini App, Web app (url); Phone number, Dial (call); Copy code,
                     * Copy-text, Coupon code (copyCode); Share location, Request location
                     * (shareLocation); View location (viewLocation); Create calendar event
                     * (calendar); WhatsApp Flow (flow). Group: Buttons and suggested replies.
                     * Usage: Read it to pick the channel's button kind. Do the right thing on tap;
                     * drop the button where a channel lacks the kind.
                     */
                    fun type(type: Type) = type(JsonField.of(type))

                    /**
                     * Sets [Builder.type] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.type] with a well-typed [Type] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun type(type: JsonField<Type>) = apply { this.type = type }

                    /**
                     * Aliases: Code. Group: Buttons and suggested replies. Usage: Map it to the
                     * code a copyCode button copies (WhatsApp up to 20 characters). Put the code on
                     * the clipboard; required for copyCode.
                     */
                    fun code(code: String) = code(JsonField.of(code))

                    /**
                     * Sets [Builder.code] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.code] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun code(code: JsonField<String>) = apply { this.code = code }

                    /**
                     * Aliases: Calendar event. Group: Buttons and suggested replies. Usage: Map it
                     * to the event an RCS create-calendar-event action adds. Save the event to the
                     * recipient's calendar; required for calendar.
                     */
                    fun event(event: Event) = event(JsonField.of(event))

                    /**
                     * Sets [Builder.event] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.event] with a well-typed [Event] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun event(event: JsonField<Event>) = apply { this.event = event }

                    /**
                     * Aliases: Flow ID. Group: Buttons and suggested replies. Usage: Map it to the
                     * flow_id of a WhatsApp FLOW button: the id WhatsApp Manager shows for a Flow
                     * published on the WhatsApp account that sends the template. Open the Flow;
                     * required for flow. Only WhatsApp shows a flow button; drop it on every other
                     * channel.
                     */
                    fun flowId(flowId: String) = flowId(JsonField.of(flowId))

                    /**
                     * Sets [Builder.flowId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.flowId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun flowId(flowId: JsonField<String>) = apply { this.flowId = flowId }

                    fun location(location: Location) = location(JsonField.of(location))

                    /**
                     * Sets [Builder.location] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.location] with a well-typed [Location] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun location(location: JsonField<Location>) = apply { this.location = location }

                    /**
                     * Aliases: Webview (webview). Group: Buttons and suggested replies. Usage: Map
                     * it to the RCS browser or webview choice, or a Telegram Mini App for webview.
                     * Open the page in a browser or inside the chat; where a channel opens a
                     * browser only, a good candidate to remove.
                     */
                    fun open(open: Open) = open(JsonField.of(open))

                    /**
                     * Sets [Builder.open] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.open] with a well-typed [Open] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun open(open: JsonField<Open>) = apply { this.open = open }

                    /**
                     * Aliases: Postback data, Callback data. Group: Buttons and suggested replies.
                     * Usage: Send it back when a reply button is tapped (RCS up to 2,048
                     * characters; Telegram 1–64 bytes). Tell the replies apart; where a channel
                     * sends back the label only, a good candidate to remove.
                     */
                    fun payload(payload: String) = payload(JsonField.of(payload))

                    /**
                     * Sets [Builder.payload] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.payload] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun payload(payload: JsonField<String>) = apply { this.payload = payload }

                    /**
                     * Aliases: Number. Group: Buttons and suggested replies. Usage: Map it to the
                     * number a call button dials (WhatsApp 20 characters). Start a phone call;
                     * required for call.
                     */
                    fun phone(phone: String) = phone(JsonField.of(phone))

                    /**
                     * Sets [Builder.phone] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.phone] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun phone(phone: JsonField<String>) = apply { this.phone = phone }

                    /**
                     * Aliases: Webview mode. Group: Buttons and suggested replies. Usage: Map it to
                     * the RCS webview mode. Size the in-chat page; drop it on every other channel.
                     */
                    fun size(size: Size) = size(JsonField.of(size))

                    /**
                     * Sets [Builder.size] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.size] with a well-typed [Size] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun size(size: JsonField<Size>) = apply { this.size = size }

                    /**
                     * Aliases: none. Group: Buttons and suggested replies. Usage: Map it to the
                     * address a url button opens (WhatsApp up to 2,000 characters with 1 variable
                     * at the end; Viber 1,000). Open the page; required for url.
                     */
                    fun url(url: JsonValue) = apply { this.url = url }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Button].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .label()
                     * .type()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Button =
                        Button(
                            checkRequired("label", label),
                            checkRequired("type", type),
                            code,
                            event,
                            flowId,
                            location,
                            open,
                            payload,
                            phone,
                            size,
                            url,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws SentInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Button = apply {
                    if (validated) {
                        return@apply
                    }

                    label()
                    type().validate()
                    code()
                    event().ifPresent { it.validate() }
                    flowId()
                    location().ifPresent { it.validate() }
                    open().ifPresent { it.validate() }
                    payload()
                    phone()
                    size().ifPresent { it.validate() }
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
                    (if (label.asKnown().isPresent) 1 else 0) +
                        (type.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (code.asKnown().isPresent) 1 else 0) +
                        (event.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (flowId.asKnown().isPresent) 1 else 0) +
                        (location.asKnown().getOrNull()?.validity() ?: 0) +
                        (open.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (payload.asKnown().isPresent) 1 else 0) +
                        (if (phone.asKnown().isPresent) 1 else 0) +
                        (size.asKnown().getOrNull()?.validity() ?: 0)

                /**
                 * Aliases: Quick reply, Suggested reply, Callback (reply); URL button, Open URL,
                 * Mini App, Web app (url); Phone number, Dial (call); Copy code, Copy-text, Coupon
                 * code (copyCode); Share location, Request location (shareLocation); View location
                 * (viewLocation); Create calendar event (calendar); WhatsApp Flow (flow). Group:
                 * Buttons and suggested replies. Usage: Read it to pick the channel's button kind.
                 * Do the right thing on tap; drop the button where a channel lacks the kind.
                 */
                class Type @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val REPLY = of("reply")

                        @JvmField val URL = of("url")

                        @JvmField val CALL = of("call")

                        @JvmField val COPY_CODE = of("copyCode")

                        @JvmField val SHARE_LOCATION = of("shareLocation")

                        @JvmField val VIEW_LOCATION = of("viewLocation")

                        @JvmField val CALENDAR = of("calendar")

                        @JvmField val FLOW = of("flow")

                        @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                    }

                    /** An enum containing [Type]'s known values. */
                    enum class Known {
                        REPLY,
                        URL,
                        CALL,
                        COPY_CODE,
                        SHARE_LOCATION,
                        VIEW_LOCATION,
                        CALENDAR,
                        FLOW,
                    }

                    /**
                     * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Type] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        REPLY,
                        URL,
                        CALL,
                        COPY_CODE,
                        SHARE_LOCATION,
                        VIEW_LOCATION,
                        CALENDAR,
                        FLOW,
                        /**
                         * An enum member indicating that [Type] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            REPLY -> Value.REPLY
                            URL -> Value.URL
                            CALL -> Value.CALL
                            COPY_CODE -> Value.COPY_CODE
                            SHARE_LOCATION -> Value.SHARE_LOCATION
                            VIEW_LOCATION -> Value.VIEW_LOCATION
                            CALENDAR -> Value.CALENDAR
                            FLOW -> Value.FLOW
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws SentInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            REPLY -> Known.REPLY
                            URL -> Known.URL
                            CALL -> Known.CALL
                            COPY_CODE -> Known.COPY_CODE
                            SHARE_LOCATION -> Known.SHARE_LOCATION
                            VIEW_LOCATION -> Known.VIEW_LOCATION
                            CALENDAR -> Known.CALENDAR
                            FLOW -> Known.FLOW
                            else -> throw SentInvalidDataException("Unknown Type: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws SentInvalidDataException if this class instance's value does not have
                     *   the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            SentInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws SentInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Type = apply {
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
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Type && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                /**
                 * Aliases: Calendar event. Group: Buttons and suggested replies. Usage: Map it to
                 * the event an RCS create-calendar-event action adds. Save the event to the
                 * recipient's calendar; required for calendar.
                 */
                class Event
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val end: JsonField<OffsetDateTime>,
                    private val start: JsonField<OffsetDateTime>,
                    private val title: JsonField<String>,
                    private val body: JsonField<String>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("end")
                        @ExcludeMissing
                        end: JsonField<OffsetDateTime> = JsonMissing.of(),
                        @JsonProperty("start")
                        @ExcludeMissing
                        start: JsonField<OffsetDateTime> = JsonMissing.of(),
                        @JsonProperty("title")
                        @ExcludeMissing
                        title: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("body")
                        @ExcludeMissing
                        body: JsonField<String> = JsonMissing.of(),
                    ) : this(end, start, title, body, mutableMapOf())

                    /**
                     * Aliases: none. Group: Buttons and suggested replies. Usage: Map it to the
                     * event's end time. Place the event in the calendar; never remove it.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type or
                     *   is unexpectedly missing or null (e.g. if the server responded with an
                     *   unexpected value).
                     */
                    fun end(): OffsetDateTime = end.getRequired("end")

                    /**
                     * Aliases: none. Group: Buttons and suggested replies. Usage: Map it to the
                     * event's start time. Place the event in the calendar; never remove it.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type or
                     *   is unexpectedly missing or null (e.g. if the server responded with an
                     *   unexpected value).
                     */
                    fun start(): OffsetDateTime = start.getRequired("start")

                    /**
                     * Aliases: Event title. Group: Buttons and suggested replies. Usage: Map it to
                     * the event title (RCS up to 100 characters). Name the event; never remove it.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type or
                     *   is unexpectedly missing or null (e.g. if the server responded with an
                     *   unexpected value).
                     */
                    fun title(): String = title.getRequired("title")

                    /**
                     * Aliases: Event description. Group: Buttons and suggested replies. Usage: Map
                     * it to the event description (RCS up to 500 characters). Describe the event; a
                     * good candidate to remove when space is short.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type
                     *   (e.g. if the server responded with an unexpected value).
                     */
                    fun body(): Optional<String> = body.getOptional("body")

                    /**
                     * Returns the raw JSON value of [end].
                     *
                     * Unlike [end], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("end") @ExcludeMissing fun _end(): JsonField<OffsetDateTime> = end

                    /**
                     * Returns the raw JSON value of [start].
                     *
                     * Unlike [start], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("start")
                    @ExcludeMissing
                    fun _start(): JsonField<OffsetDateTime> = start

                    /**
                     * Returns the raw JSON value of [title].
                     *
                     * Unlike [title], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("title") @ExcludeMissing fun _title(): JsonField<String> = title

                    /**
                     * Returns the raw JSON value of [body].
                     *
                     * Unlike [body], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("body") @ExcludeMissing fun _body(): JsonField<String> = body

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
                         * Returns a mutable builder for constructing an instance of [Event].
                         *
                         * The following fields are required:
                         * ```java
                         * .end()
                         * .start()
                         * .title()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Event]. */
                    class Builder internal constructor() {

                        private var end: JsonField<OffsetDateTime>? = null
                        private var start: JsonField<OffsetDateTime>? = null
                        private var title: JsonField<String>? = null
                        private var body: JsonField<String> = JsonMissing.of()
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(event: Event) = apply {
                            end = event.end
                            start = event.start
                            title = event.title
                            body = event.body
                            additionalProperties = event.additionalProperties.toMutableMap()
                        }

                        /**
                         * Aliases: none. Group: Buttons and suggested replies. Usage: Map it to the
                         * event's end time. Place the event in the calendar; never remove it.
                         */
                        fun end(end: OffsetDateTime) = end(JsonField.of(end))

                        /**
                         * Sets [Builder.end] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.end] with a well-typed [OffsetDateTime]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun end(end: JsonField<OffsetDateTime>) = apply { this.end = end }

                        /**
                         * Aliases: none. Group: Buttons and suggested replies. Usage: Map it to the
                         * event's start time. Place the event in the calendar; never remove it.
                         */
                        fun start(start: OffsetDateTime) = start(JsonField.of(start))

                        /**
                         * Sets [Builder.start] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.start] with a well-typed
                         * [OffsetDateTime] value instead. This method is primarily for setting the
                         * field to an undocumented or not yet supported value.
                         */
                        fun start(start: JsonField<OffsetDateTime>) = apply { this.start = start }

                        /**
                         * Aliases: Event title. Group: Buttons and suggested replies. Usage: Map it
                         * to the event title (RCS up to 100 characters). Name the event; never
                         * remove it.
                         */
                        fun title(title: String) = title(JsonField.of(title))

                        /**
                         * Sets [Builder.title] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.title] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun title(title: JsonField<String>) = apply { this.title = title }

                        /**
                         * Aliases: Event description. Group: Buttons and suggested replies. Usage:
                         * Map it to the event description (RCS up to 500 characters). Describe the
                         * event; a good candidate to remove when space is short.
                         */
                        fun body(body: String) = body(JsonField.of(body))

                        /**
                         * Sets [Builder.body] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.body] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun body(body: JsonField<String>) = apply { this.body = body }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [Event].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .end()
                         * .start()
                         * .title()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): Event =
                            Event(
                                checkRequired("end", end),
                                checkRequired("start", start),
                                checkRequired("title", title),
                                body,
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws SentInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Event = apply {
                        if (validated) {
                            return@apply
                        }

                        end()
                        start()
                        title()
                        body()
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
                        (if (end.asKnown().isPresent) 1 else 0) +
                            (if (start.asKnown().isPresent) 1 else 0) +
                            (if (title.asKnown().isPresent) 1 else 0) +
                            (if (body.asKnown().isPresent) 1 else 0)

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Event &&
                            end == other.end &&
                            start == other.start &&
                            title == other.title &&
                            body == other.body &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(end, start, title, body, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "Event{end=$end, start=$start, title=$title, body=$body, additionalProperties=$additionalProperties}"
                }

                class Location
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val latitude: JsonField<Latitude>,
                    private val longitude: JsonField<Longitude>,
                    private val address: JsonField<String>,
                    private val name: JsonField<String>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("latitude")
                        @ExcludeMissing
                        latitude: JsonField<Latitude> = JsonMissing.of(),
                        @JsonProperty("longitude")
                        @ExcludeMissing
                        longitude: JsonField<Longitude> = JsonMissing.of(),
                        @JsonProperty("address")
                        @ExcludeMissing
                        address: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("name")
                        @ExcludeMissing
                        name: JsonField<String> = JsonMissing.of(),
                    ) : this(latitude, longitude, address, name, mutableMapOf())

                    /**
                     * Aliases: none. Group: Location and contact. Usage: Map it to the location's
                     * latitude. Place the pin; never remove it. May be a variable ({{name}}) filled
                     * with a number per send.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type or
                     *   is unexpectedly missing or null (e.g. if the server responded with an
                     *   unexpected value).
                     */
                    fun latitude(): Latitude = latitude.getRequired("latitude")

                    /**
                     * Aliases: none. Group: Location and contact. Usage: Map it to the location's
                     * longitude. Place the pin; never remove it. May be a variable ({{name}})
                     * filled with a number per send.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type or
                     *   is unexpectedly missing or null (e.g. if the server responded with an
                     *   unexpected value).
                     */
                    fun longitude(): Longitude = longitude.getRequired("longitude")

                    /**
                     * Aliases: Venue address. Group: Location and contact. Usage: Map it to the
                     * place's address (a Telegram venue's address). Describe where the place is;
                     * drop it where a channel shows the pin only.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type
                     *   (e.g. if the server responded with an unexpected value).
                     */
                    fun address(): Optional<String> = address.getOptional("address")

                    /**
                     * Aliases: Place name, Venue title. Group: Location and contact. Usage: Map it
                     * to the place's name (a Telegram venue's title). Name the place; drop it where
                     * a channel shows the pin only.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type
                     *   (e.g. if the server responded with an unexpected value).
                     */
                    fun name(): Optional<String> = name.getOptional("name")

                    /**
                     * Returns the raw JSON value of [latitude].
                     *
                     * Unlike [latitude], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("latitude")
                    @ExcludeMissing
                    fun _latitude(): JsonField<Latitude> = latitude

                    /**
                     * Returns the raw JSON value of [longitude].
                     *
                     * Unlike [longitude], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("longitude")
                    @ExcludeMissing
                    fun _longitude(): JsonField<Longitude> = longitude

                    /**
                     * Returns the raw JSON value of [address].
                     *
                     * Unlike [address], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("address")
                    @ExcludeMissing
                    fun _address(): JsonField<String> = address

                    /**
                     * Returns the raw JSON value of [name].
                     *
                     * Unlike [name], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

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
                         * Returns a mutable builder for constructing an instance of [Location].
                         *
                         * The following fields are required:
                         * ```java
                         * .latitude()
                         * .longitude()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Location]. */
                    class Builder internal constructor() {

                        private var latitude: JsonField<Latitude>? = null
                        private var longitude: JsonField<Longitude>? = null
                        private var address: JsonField<String> = JsonMissing.of()
                        private var name: JsonField<String> = JsonMissing.of()
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(location: Location) = apply {
                            latitude = location.latitude
                            longitude = location.longitude
                            address = location.address
                            name = location.name
                            additionalProperties = location.additionalProperties.toMutableMap()
                        }

                        /**
                         * Aliases: none. Group: Location and contact. Usage: Map it to the
                         * location's latitude. Place the pin; never remove it. May be a variable
                         * ({{name}}) filled with a number per send.
                         */
                        fun latitude(latitude: Latitude) = latitude(JsonField.of(latitude))

                        /**
                         * Sets [Builder.latitude] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.latitude] with a well-typed [Latitude]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun latitude(latitude: JsonField<Latitude>) = apply {
                            this.latitude = latitude
                        }

                        /** Alias for calling [latitude] with `Latitude.ofNumber(number)`. */
                        fun latitude(number: Double) = latitude(Latitude.ofNumber(number))

                        /** Alias for calling [latitude] with `Latitude.ofString(string)`. */
                        fun latitude(string: String) = latitude(Latitude.ofString(string))

                        /**
                         * Aliases: none. Group: Location and contact. Usage: Map it to the
                         * location's longitude. Place the pin; never remove it. May be a variable
                         * ({{name}}) filled with a number per send.
                         */
                        fun longitude(longitude: Longitude) = longitude(JsonField.of(longitude))

                        /**
                         * Sets [Builder.longitude] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.longitude] with a well-typed [Longitude]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun longitude(longitude: JsonField<Longitude>) = apply {
                            this.longitude = longitude
                        }

                        /** Alias for calling [longitude] with `Longitude.ofNumber(number)`. */
                        fun longitude(number: Double) = longitude(Longitude.ofNumber(number))

                        /** Alias for calling [longitude] with `Longitude.ofString(string)`. */
                        fun longitude(string: String) = longitude(Longitude.ofString(string))

                        /**
                         * Aliases: Venue address. Group: Location and contact. Usage: Map it to the
                         * place's address (a Telegram venue's address). Describe where the place
                         * is; drop it where a channel shows the pin only.
                         */
                        fun address(address: String) = address(JsonField.of(address))

                        /**
                         * Sets [Builder.address] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.address] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun address(address: JsonField<String>) = apply { this.address = address }

                        /**
                         * Aliases: Place name, Venue title. Group: Location and contact. Usage: Map
                         * it to the place's name (a Telegram venue's title). Name the place; drop
                         * it where a channel shows the pin only.
                         */
                        fun name(name: String) = name(JsonField.of(name))

                        /**
                         * Sets [Builder.name] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.name] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun name(name: JsonField<String>) = apply { this.name = name }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [Location].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .latitude()
                         * .longitude()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): Location =
                            Location(
                                checkRequired("latitude", latitude),
                                checkRequired("longitude", longitude),
                                address,
                                name,
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws SentInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Location = apply {
                        if (validated) {
                            return@apply
                        }

                        latitude().validate()
                        longitude().validate()
                        address()
                        name()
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
                        (latitude.asKnown().getOrNull()?.validity() ?: 0) +
                            (longitude.asKnown().getOrNull()?.validity() ?: 0) +
                            (if (address.asKnown().isPresent) 1 else 0) +
                            (if (name.asKnown().isPresent) 1 else 0)

                    /**
                     * Aliases: none. Group: Location and contact. Usage: Map it to the location's
                     * latitude. Place the pin; never remove it. May be a variable ({{name}}) filled
                     * with a number per send.
                     */
                    @JsonDeserialize(using = Latitude.Deserializer::class)
                    @JsonSerialize(using = Latitude.Serializer::class)
                    class Latitude
                    private constructor(
                        private val number: Double? = null,
                        private val string: String? = null,
                        private val _json: JsonValue? = null,
                    ) {

                        fun number(): Optional<Double> = Optional.ofNullable(number)

                        /**
                         * A variable standing for a whole value, filled per send: the same names as
                         * template.variables.
                         */
                        fun string(): Optional<String> = Optional.ofNullable(string)

                        fun isNumber(): Boolean = number != null

                        fun isString(): Boolean = string != null

                        fun asNumber(): Double = number.getOrThrow("number")

                        /**
                         * A variable standing for a whole value, filled per send: the same names as
                         * template.variables.
                         */
                        fun asString(): String = string.getOrThrow("string")

                        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

                        /**
                         * Maps this instance's current variant to a value of type [T] using the
                         * given [visitor].
                         *
                         * Note that this method is _not_ forwards compatible with new variants from
                         * the API, unless [visitor] overrides [Visitor.unknown]. To handle variants
                         * not known to this version of the SDK gracefully, consider overriding
                         * [Visitor.unknown]:
                         * ```java
                         * import dm.sent.core.JsonValue;
                         * import java.util.Optional;
                         *
                         * Optional<String> result = latitude.accept(new Latitude.Visitor<Optional<String>>() {
                         *     @Override
                         *     public Optional<String> visitNumber(Double number) {
                         *         return Optional.of(number.toString());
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
                         * @throws SentInvalidDataException if [Visitor.unknown] is not overridden
                         *   in [visitor] and the current variant is unknown.
                         */
                        fun <T> accept(visitor: Visitor<T>): T =
                            when {
                                number != null -> visitor.visitNumber(number)
                                string != null -> visitor.visitString(string)
                                else -> visitor.unknown(_json)
                            }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws SentInvalidDataException if any value type in this object doesn't
                         *   match its expected type.
                         */
                        fun validate(): Latitude = apply {
                            if (validated) {
                                return@apply
                            }

                            accept(
                                object : Visitor<Unit> {
                                    override fun visitNumber(number: Double) {}

                                    override fun visitString(string: String) {}
                                }
                            )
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int =
                            accept(
                                object : Visitor<Int> {
                                    override fun visitNumber(number: Double) = 1

                                    override fun visitString(string: String) = 1

                                    override fun unknown(json: JsonValue?) = 0
                                }
                            )

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Latitude &&
                                number == other.number &&
                                string == other.string
                        }

                        override fun hashCode(): Int = Objects.hash(number, string)

                        override fun toString(): String =
                            when {
                                number != null -> "Latitude{number=$number}"
                                string != null -> "Latitude{string=$string}"
                                _json != null -> "Latitude{_unknown=$_json}"
                                else -> throw IllegalStateException("Invalid Latitude")
                            }

                        companion object {

                            @JvmStatic fun ofNumber(number: Double) = Latitude(number = number)

                            /**
                             * A variable standing for a whole value, filled per send: the same
                             * names as template.variables.
                             */
                            @JvmStatic fun ofString(string: String) = Latitude(string = string)
                        }

                        /**
                         * An interface that defines how to map each variant of [Latitude] to a
                         * value of type [T].
                         */
                        interface Visitor<out T> {

                            fun visitNumber(number: Double): T

                            /**
                             * A variable standing for a whole value, filled per send: the same
                             * names as template.variables.
                             */
                            fun visitString(string: String): T

                            /**
                             * Maps an unknown variant of [Latitude] to a value of type [T].
                             *
                             * An instance of [Latitude] can contain an unknown variant if it was
                             * deserialized from data that doesn't match any known variant. For
                             * example, if the SDK is on an older version than the API, then the API
                             * may respond with new variants that the SDK is unaware of.
                             *
                             * @throws SentInvalidDataException in the default implementation.
                             */
                            fun unknown(json: JsonValue?): T {
                                throw SentInvalidDataException("Unknown Latitude: $json")
                            }
                        }

                        internal class Deserializer : BaseDeserializer<Latitude>(Latitude::class) {

                            override fun ObjectCodec.deserialize(node: JsonNode): Latitude {
                                val json = JsonValue.fromJsonNode(node)

                                val bestMatches =
                                    sequenceOf(
                                            tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                                Latitude(string = it, _json = json)
                                            },
                                            tryDeserialize(node, jacksonTypeRef<Double>())?.let {
                                                Latitude(number = it, _json = json)
                                            },
                                        )
                                        .filterNotNull()
                                        .allMaxBy { it.validity() }
                                        .toList()
                                return when (bestMatches.size) {
                                    // This can happen if what we're deserializing is completely
                                    // incompatible with all the possible variants (e.g.
                                    // deserializing from boolean).
                                    0 -> Latitude(_json = json)
                                    1 -> bestMatches.single()
                                    // If there's more than one match with the highest validity,
                                    // then use the first completely valid match, or simply the
                                    // first match if none are completely valid.
                                    else ->
                                        bestMatches.firstOrNull { it.isValid() }
                                            ?: bestMatches.first()
                                }
                            }
                        }

                        internal class Serializer : BaseSerializer<Latitude>(Latitude::class) {

                            override fun serialize(
                                value: Latitude,
                                generator: JsonGenerator,
                                provider: SerializerProvider,
                            ) {
                                when {
                                    value.number != null -> generator.writeObject(value.number)
                                    value.string != null -> generator.writeObject(value.string)
                                    value._json != null -> generator.writeObject(value._json)
                                    else -> throw IllegalStateException("Invalid Latitude")
                                }
                            }
                        }
                    }

                    /**
                     * Aliases: none. Group: Location and contact. Usage: Map it to the location's
                     * longitude. Place the pin; never remove it. May be a variable ({{name}})
                     * filled with a number per send.
                     */
                    @JsonDeserialize(using = Longitude.Deserializer::class)
                    @JsonSerialize(using = Longitude.Serializer::class)
                    class Longitude
                    private constructor(
                        private val number: Double? = null,
                        private val string: String? = null,
                        private val _json: JsonValue? = null,
                    ) {

                        fun number(): Optional<Double> = Optional.ofNullable(number)

                        /**
                         * A variable standing for a whole value, filled per send: the same names as
                         * template.variables.
                         */
                        fun string(): Optional<String> = Optional.ofNullable(string)

                        fun isNumber(): Boolean = number != null

                        fun isString(): Boolean = string != null

                        fun asNumber(): Double = number.getOrThrow("number")

                        /**
                         * A variable standing for a whole value, filled per send: the same names as
                         * template.variables.
                         */
                        fun asString(): String = string.getOrThrow("string")

                        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

                        /**
                         * Maps this instance's current variant to a value of type [T] using the
                         * given [visitor].
                         *
                         * Note that this method is _not_ forwards compatible with new variants from
                         * the API, unless [visitor] overrides [Visitor.unknown]. To handle variants
                         * not known to this version of the SDK gracefully, consider overriding
                         * [Visitor.unknown]:
                         * ```java
                         * import dm.sent.core.JsonValue;
                         * import java.util.Optional;
                         *
                         * Optional<String> result = longitude.accept(new Longitude.Visitor<Optional<String>>() {
                         *     @Override
                         *     public Optional<String> visitNumber(Double number) {
                         *         return Optional.of(number.toString());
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
                         * @throws SentInvalidDataException if [Visitor.unknown] is not overridden
                         *   in [visitor] and the current variant is unknown.
                         */
                        fun <T> accept(visitor: Visitor<T>): T =
                            when {
                                number != null -> visitor.visitNumber(number)
                                string != null -> visitor.visitString(string)
                                else -> visitor.unknown(_json)
                            }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws SentInvalidDataException if any value type in this object doesn't
                         *   match its expected type.
                         */
                        fun validate(): Longitude = apply {
                            if (validated) {
                                return@apply
                            }

                            accept(
                                object : Visitor<Unit> {
                                    override fun visitNumber(number: Double) {}

                                    override fun visitString(string: String) {}
                                }
                            )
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int =
                            accept(
                                object : Visitor<Int> {
                                    override fun visitNumber(number: Double) = 1

                                    override fun visitString(string: String) = 1

                                    override fun unknown(json: JsonValue?) = 0
                                }
                            )

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Longitude &&
                                number == other.number &&
                                string == other.string
                        }

                        override fun hashCode(): Int = Objects.hash(number, string)

                        override fun toString(): String =
                            when {
                                number != null -> "Longitude{number=$number}"
                                string != null -> "Longitude{string=$string}"
                                _json != null -> "Longitude{_unknown=$_json}"
                                else -> throw IllegalStateException("Invalid Longitude")
                            }

                        companion object {

                            @JvmStatic fun ofNumber(number: Double) = Longitude(number = number)

                            /**
                             * A variable standing for a whole value, filled per send: the same
                             * names as template.variables.
                             */
                            @JvmStatic fun ofString(string: String) = Longitude(string = string)
                        }

                        /**
                         * An interface that defines how to map each variant of [Longitude] to a
                         * value of type [T].
                         */
                        interface Visitor<out T> {

                            fun visitNumber(number: Double): T

                            /**
                             * A variable standing for a whole value, filled per send: the same
                             * names as template.variables.
                             */
                            fun visitString(string: String): T

                            /**
                             * Maps an unknown variant of [Longitude] to a value of type [T].
                             *
                             * An instance of [Longitude] can contain an unknown variant if it was
                             * deserialized from data that doesn't match any known variant. For
                             * example, if the SDK is on an older version than the API, then the API
                             * may respond with new variants that the SDK is unaware of.
                             *
                             * @throws SentInvalidDataException in the default implementation.
                             */
                            fun unknown(json: JsonValue?): T {
                                throw SentInvalidDataException("Unknown Longitude: $json")
                            }
                        }

                        internal class Deserializer :
                            BaseDeserializer<Longitude>(Longitude::class) {

                            override fun ObjectCodec.deserialize(node: JsonNode): Longitude {
                                val json = JsonValue.fromJsonNode(node)

                                val bestMatches =
                                    sequenceOf(
                                            tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                                Longitude(string = it, _json = json)
                                            },
                                            tryDeserialize(node, jacksonTypeRef<Double>())?.let {
                                                Longitude(number = it, _json = json)
                                            },
                                        )
                                        .filterNotNull()
                                        .allMaxBy { it.validity() }
                                        .toList()
                                return when (bestMatches.size) {
                                    // This can happen if what we're deserializing is completely
                                    // incompatible with all the possible variants (e.g.
                                    // deserializing from boolean).
                                    0 -> Longitude(_json = json)
                                    1 -> bestMatches.single()
                                    // If there's more than one match with the highest validity,
                                    // then use the first completely valid match, or simply the
                                    // first match if none are completely valid.
                                    else ->
                                        bestMatches.firstOrNull { it.isValid() }
                                            ?: bestMatches.first()
                                }
                            }
                        }

                        internal class Serializer : BaseSerializer<Longitude>(Longitude::class) {

                            override fun serialize(
                                value: Longitude,
                                generator: JsonGenerator,
                                provider: SerializerProvider,
                            ) {
                                when {
                                    value.number != null -> generator.writeObject(value.number)
                                    value.string != null -> generator.writeObject(value.string)
                                    value._json != null -> generator.writeObject(value._json)
                                    else -> throw IllegalStateException("Invalid Longitude")
                                }
                            }
                        }
                    }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Location &&
                            latitude == other.latitude &&
                            longitude == other.longitude &&
                            address == other.address &&
                            name == other.name &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(latitude, longitude, address, name, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "Location{latitude=$latitude, longitude=$longitude, address=$address, name=$name, additionalProperties=$additionalProperties}"
                }

                /**
                 * Aliases: Webview (webview). Group: Buttons and suggested replies. Usage: Map it
                 * to the RCS browser or webview choice, or a Telegram Mini App for webview. Open
                 * the page in a browser or inside the chat; where a channel opens a browser only, a
                 * good candidate to remove.
                 */
                class Open @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val BROWSER = of("browser")

                        @JvmField val WEBVIEW = of("webview")

                        @JvmStatic fun of(value: String) = Open(JsonField.of(value))
                    }

                    /** An enum containing [Open]'s known values. */
                    enum class Known {
                        BROWSER,
                        WEBVIEW,
                    }

                    /**
                     * An enum containing [Open]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Open] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        BROWSER,
                        WEBVIEW,
                        /**
                         * An enum member indicating that [Open] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            BROWSER -> Value.BROWSER
                            WEBVIEW -> Value.WEBVIEW
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws SentInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            BROWSER -> Known.BROWSER
                            WEBVIEW -> Known.WEBVIEW
                            else -> throw SentInvalidDataException("Unknown Open: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws SentInvalidDataException if this class instance's value does not have
                     *   the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            SentInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws SentInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Open = apply {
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
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Open && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                /**
                 * Aliases: Webview mode. Group: Buttons and suggested replies. Usage: Map it to the
                 * RCS webview mode. Size the in-chat page; drop it on every other channel.
                 */
                class Size @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val FULL = of("full")

                        @JvmField val HALF = of("half")

                        @JvmField val TALL = of("tall")

                        @JvmStatic fun of(value: String) = Size(JsonField.of(value))
                    }

                    /** An enum containing [Size]'s known values. */
                    enum class Known {
                        FULL,
                        HALF,
                        TALL,
                    }

                    /**
                     * An enum containing [Size]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Size] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        FULL,
                        HALF,
                        TALL,
                        /**
                         * An enum member indicating that [Size] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            FULL -> Value.FULL
                            HALF -> Value.HALF
                            TALL -> Value.TALL
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws SentInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            FULL -> Known.FULL
                            HALF -> Known.HALF
                            TALL -> Known.TALL
                            else -> throw SentInvalidDataException("Unknown Size: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws SentInvalidDataException if this class instance's value does not have
                     *   the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            SentInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws SentInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Size = apply {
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
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Size && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Button &&
                        label == other.label &&
                        type == other.type &&
                        code == other.code &&
                        event == other.event &&
                        flowId == other.flowId &&
                        location == other.location &&
                        open == other.open &&
                        payload == other.payload &&
                        phone == other.phone &&
                        size == other.size &&
                        url == other.url &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        label,
                        type,
                        code,
                        event,
                        flowId,
                        location,
                        open,
                        payload,
                        phone,
                        size,
                        url,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Button{label=$label, type=$type, code=$code, event=$event, flowId=$flowId, location=$location, open=$open, payload=$payload, phone=$phone, size=$size, url=$url, additionalProperties=$additionalProperties}"
            }

            class Card
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val body: JsonField<String>,
                private val buttons: JsonField<List<Button>>,
                private val layout: JsonField<Layout>,
                private val media: JsonField<Media>,
                private val title: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("body")
                    @ExcludeMissing
                    body: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("buttons")
                    @ExcludeMissing
                    buttons: JsonField<List<Button>> = JsonMissing.of(),
                    @JsonProperty("layout")
                    @ExcludeMissing
                    layout: JsonField<Layout> = JsonMissing.of(),
                    @JsonProperty("media")
                    @ExcludeMissing
                    media: JsonField<Media> = JsonMissing.of(),
                    @JsonProperty("title")
                    @ExcludeMissing
                    title: JsonField<String> = JsonMissing.of(),
                ) : this(body, buttons, layout, media, title, mutableMapOf())

                /**
                 * Aliases: Card body. Group: Rich card. Usage: Map it to the card text (RCS
                 * description 2,000; WhatsApp card body 160; Viber content 1,000, 200 recommended).
                 * Describe the card; shorten it to the channel's limit.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun body(): Optional<String> = body.getOptional("body")

                /**
                 * Aliases: Card buttons, Card suggestions. Group: Rich card. Usage: Map each item
                 * to a card button (RCS up to 4, WhatsApp carousel up to 2). Let the recipient act
                 * on this card; past the limit, drop the last items.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun buttons(): Optional<List<Button>> = buttons.getOptional("buttons")

                /**
                 * Aliases: Card layout. Group: Rich card. Usage: Map it to the RCS standalone
                 * card's orientation and media height. Arrange the card; drop it on every other
                 * channel.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun layout(): Optional<Layout> = layout.getOptional("layout")

                /**
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun media(): Optional<Media> = media.getOptional("media")

                /**
                 * Aliases: Title, Card title. Group: Rich card. Usage: Map it to the card title
                 * (RCS 200 characters; Viber 38). Name the card; a good candidate to fold into the
                 * card text where a channel has no card title (WhatsApp).
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun title(): Optional<String> = title.getOptional("title")

                /**
                 * Returns the raw JSON value of [body].
                 *
                 * Unlike [body], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("body") @ExcludeMissing fun _body(): JsonField<String> = body

                /**
                 * Returns the raw JSON value of [buttons].
                 *
                 * Unlike [buttons], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("buttons")
                @ExcludeMissing
                fun _buttons(): JsonField<List<Button>> = buttons

                /**
                 * Returns the raw JSON value of [layout].
                 *
                 * Unlike [layout], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("layout") @ExcludeMissing fun _layout(): JsonField<Layout> = layout

                /**
                 * Returns the raw JSON value of [media].
                 *
                 * Unlike [media], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("media") @ExcludeMissing fun _media(): JsonField<Media> = media

                /**
                 * Returns the raw JSON value of [title].
                 *
                 * Unlike [title], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("title") @ExcludeMissing fun _title(): JsonField<String> = title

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

                    /** Returns a mutable builder for constructing an instance of [Card]. */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Card]. */
                class Builder internal constructor() {

                    private var body: JsonField<String> = JsonMissing.of()
                    private var buttons: JsonField<MutableList<Button>>? = null
                    private var layout: JsonField<Layout> = JsonMissing.of()
                    private var media: JsonField<Media> = JsonMissing.of()
                    private var title: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(card: Card) = apply {
                        body = card.body
                        buttons = card.buttons.map { it.toMutableList() }
                        layout = card.layout
                        media = card.media
                        title = card.title
                        additionalProperties = card.additionalProperties.toMutableMap()
                    }

                    /**
                     * Aliases: Card body. Group: Rich card. Usage: Map it to the card text (RCS
                     * description 2,000; WhatsApp card body 160; Viber content 1,000, 200
                     * recommended). Describe the card; shorten it to the channel's limit.
                     */
                    fun body(body: String) = body(JsonField.of(body))

                    /**
                     * Sets [Builder.body] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.body] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun body(body: JsonField<String>) = apply { this.body = body }

                    /**
                     * Aliases: Card buttons, Card suggestions. Group: Rich card. Usage: Map each
                     * item to a card button (RCS up to 4, WhatsApp carousel up to 2). Let the
                     * recipient act on this card; past the limit, drop the last items.
                     */
                    fun buttons(buttons: List<Button>) = buttons(JsonField.of(buttons))

                    /**
                     * Sets [Builder.buttons] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.buttons] with a well-typed `List<Button>`
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun buttons(buttons: JsonField<List<Button>>) = apply {
                        this.buttons = buttons.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [Button] to [buttons].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addButton(button: Button) = apply {
                        buttons =
                            (buttons ?: JsonField.of(mutableListOf())).also {
                                checkKnown("buttons", it).add(button)
                            }
                    }

                    /**
                     * Aliases: Card layout. Group: Rich card. Usage: Map it to the RCS standalone
                     * card's orientation and media height. Arrange the card; drop it on every other
                     * channel.
                     */
                    fun layout(layout: Layout) = layout(JsonField.of(layout))

                    /**
                     * Sets [Builder.layout] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.layout] with a well-typed [Layout] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun layout(layout: JsonField<Layout>) = apply { this.layout = layout }

                    fun media(media: Media) = media(JsonField.of(media))

                    /**
                     * Sets [Builder.media] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.media] with a well-typed [Media] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun media(media: JsonField<Media>) = apply { this.media = media }

                    /**
                     * Aliases: Title, Card title. Group: Rich card. Usage: Map it to the card title
                     * (RCS 200 characters; Viber 38). Name the card; a good candidate to fold into
                     * the card text where a channel has no card title (WhatsApp).
                     */
                    fun title(title: String) = title(JsonField.of(title))

                    /**
                     * Sets [Builder.title] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.title] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun title(title: JsonField<String>) = apply { this.title = title }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Card].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): Card =
                        Card(
                            body,
                            (buttons ?: JsonMissing.of()).map { it.toImmutable() },
                            layout,
                            media,
                            title,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws SentInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Card = apply {
                    if (validated) {
                        return@apply
                    }

                    body()
                    buttons().ifPresent { it.forEach { it.validate() } }
                    layout().ifPresent { it.validate() }
                    media().ifPresent { it.validate() }
                    title()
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
                    (if (body.asKnown().isPresent) 1 else 0) +
                        (buttons.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                        (layout.asKnown().getOrNull()?.validity() ?: 0) +
                        (media.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (title.asKnown().isPresent) 1 else 0)

                class Button
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val label: JsonField<String>,
                    private val type: JsonField<Type>,
                    private val code: JsonField<String>,
                    private val event: JsonField<Event>,
                    private val flowId: JsonField<String>,
                    private val location: JsonField<Location>,
                    private val open: JsonField<Open>,
                    private val payload: JsonField<String>,
                    private val phone: JsonField<String>,
                    private val size: JsonField<Size>,
                    private val url: JsonValue,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("label")
                        @ExcludeMissing
                        label: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("type")
                        @ExcludeMissing
                        type: JsonField<Type> = JsonMissing.of(),
                        @JsonProperty("code")
                        @ExcludeMissing
                        code: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("event")
                        @ExcludeMissing
                        event: JsonField<Event> = JsonMissing.of(),
                        @JsonProperty("flowId")
                        @ExcludeMissing
                        flowId: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("location")
                        @ExcludeMissing
                        location: JsonField<Location> = JsonMissing.of(),
                        @JsonProperty("open")
                        @ExcludeMissing
                        open: JsonField<Open> = JsonMissing.of(),
                        @JsonProperty("payload")
                        @ExcludeMissing
                        payload: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("phone")
                        @ExcludeMissing
                        phone: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("size")
                        @ExcludeMissing
                        size: JsonField<Size> = JsonMissing.of(),
                        @JsonProperty("url") @ExcludeMissing url: JsonValue = JsonMissing.of(),
                    ) : this(
                        label,
                        type,
                        code,
                        event,
                        flowId,
                        location,
                        open,
                        payload,
                        phone,
                        size,
                        url,
                        mutableMapOf(),
                    )

                    /**
                     * Aliases: Button label. Group: Buttons and suggested replies. Usage: Map it to
                     * the button's text. Name the action; never remove it, and shorten it to the
                     * channel's limit (25 on WhatsApp and RCS, 30 on Viber).
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type or
                     *   is unexpectedly missing or null (e.g. if the server responded with an
                     *   unexpected value).
                     */
                    fun label(): String = label.getRequired("label")

                    /**
                     * Aliases: Quick reply, Suggested reply, Callback (reply); URL button, Open
                     * URL, Mini App, Web app (url); Phone number, Dial (call); Copy code,
                     * Copy-text, Coupon code (copyCode); Share location, Request location
                     * (shareLocation); View location (viewLocation); Create calendar event
                     * (calendar); WhatsApp Flow (flow). Group: Buttons and suggested replies.
                     * Usage: Read it to pick the channel's button kind. Do the right thing on tap;
                     * drop the button where a channel lacks the kind.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type or
                     *   is unexpectedly missing or null (e.g. if the server responded with an
                     *   unexpected value).
                     */
                    fun type(): Type = type.getRequired("type")

                    /**
                     * Aliases: Code. Group: Buttons and suggested replies. Usage: Map it to the
                     * code a copyCode button copies (WhatsApp up to 20 characters). Put the code on
                     * the clipboard; required for copyCode.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type
                     *   (e.g. if the server responded with an unexpected value).
                     */
                    fun code(): Optional<String> = code.getOptional("code")

                    /**
                     * Aliases: Calendar event. Group: Buttons and suggested replies. Usage: Map it
                     * to the event an RCS create-calendar-event action adds. Save the event to the
                     * recipient's calendar; required for calendar.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type
                     *   (e.g. if the server responded with an unexpected value).
                     */
                    fun event(): Optional<Event> = event.getOptional("event")

                    /**
                     * Aliases: Flow ID. Group: Buttons and suggested replies. Usage: Map it to the
                     * flow_id of a WhatsApp FLOW button: the id WhatsApp Manager shows for a Flow
                     * published on the WhatsApp account that sends the template. Open the Flow;
                     * required for flow. Only WhatsApp shows a flow button; drop it on every other
                     * channel.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type
                     *   (e.g. if the server responded with an unexpected value).
                     */
                    fun flowId(): Optional<String> = flowId.getOptional("flowId")

                    /**
                     * @throws SentInvalidDataException if the JSON field has an unexpected type
                     *   (e.g. if the server responded with an unexpected value).
                     */
                    fun location(): Optional<Location> = location.getOptional("location")

                    /**
                     * Aliases: Webview (webview). Group: Buttons and suggested replies. Usage: Map
                     * it to the RCS browser or webview choice, or a Telegram Mini App for webview.
                     * Open the page in a browser or inside the chat; where a channel opens a
                     * browser only, a good candidate to remove.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type
                     *   (e.g. if the server responded with an unexpected value).
                     */
                    fun open(): Optional<Open> = open.getOptional("open")

                    /**
                     * Aliases: Postback data, Callback data. Group: Buttons and suggested replies.
                     * Usage: Send it back when a reply button is tapped (RCS up to 2,048
                     * characters; Telegram 1–64 bytes). Tell the replies apart; where a channel
                     * sends back the label only, a good candidate to remove.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type
                     *   (e.g. if the server responded with an unexpected value).
                     */
                    fun payload(): Optional<String> = payload.getOptional("payload")

                    /**
                     * Aliases: Number. Group: Buttons and suggested replies. Usage: Map it to the
                     * number a call button dials (WhatsApp 20 characters). Start a phone call;
                     * required for call.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type
                     *   (e.g. if the server responded with an unexpected value).
                     */
                    fun phone(): Optional<String> = phone.getOptional("phone")

                    /**
                     * Aliases: Webview mode. Group: Buttons and suggested replies. Usage: Map it to
                     * the RCS webview mode. Size the in-chat page; drop it on every other channel.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type
                     *   (e.g. if the server responded with an unexpected value).
                     */
                    fun size(): Optional<Size> = size.getOptional("size")

                    /**
                     * Aliases: none. Group: Buttons and suggested replies. Usage: Map it to the
                     * address a url button opens (WhatsApp up to 2,000 characters with 1 variable
                     * at the end; Viber 1,000). Open the page; required for url.
                     *
                     * This arbitrary value can be deserialized into a custom type using the
                     * `convert` method:
                     * ```java
                     * MyClass myObject = button.url().convert(MyClass.class);
                     * ```
                     */
                    @JsonProperty("url") @ExcludeMissing fun _url(): JsonValue = url

                    /**
                     * Returns the raw JSON value of [label].
                     *
                     * Unlike [label], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("label") @ExcludeMissing fun _label(): JsonField<String> = label

                    /**
                     * Returns the raw JSON value of [type].
                     *
                     * Unlike [type], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

                    /**
                     * Returns the raw JSON value of [code].
                     *
                     * Unlike [code], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("code") @ExcludeMissing fun _code(): JsonField<String> = code

                    /**
                     * Returns the raw JSON value of [event].
                     *
                     * Unlike [event], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("event") @ExcludeMissing fun _event(): JsonField<Event> = event

                    /**
                     * Returns the raw JSON value of [flowId].
                     *
                     * Unlike [flowId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("flowId")
                    @ExcludeMissing
                    fun _flowId(): JsonField<String> = flowId

                    /**
                     * Returns the raw JSON value of [location].
                     *
                     * Unlike [location], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("location")
                    @ExcludeMissing
                    fun _location(): JsonField<Location> = location

                    /**
                     * Returns the raw JSON value of [open].
                     *
                     * Unlike [open], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("open") @ExcludeMissing fun _open(): JsonField<Open> = open

                    /**
                     * Returns the raw JSON value of [payload].
                     *
                     * Unlike [payload], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("payload")
                    @ExcludeMissing
                    fun _payload(): JsonField<String> = payload

                    /**
                     * Returns the raw JSON value of [phone].
                     *
                     * Unlike [phone], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("phone") @ExcludeMissing fun _phone(): JsonField<String> = phone

                    /**
                     * Returns the raw JSON value of [size].
                     *
                     * Unlike [size], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("size") @ExcludeMissing fun _size(): JsonField<Size> = size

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
                         * Returns a mutable builder for constructing an instance of [Button].
                         *
                         * The following fields are required:
                         * ```java
                         * .label()
                         * .type()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Button]. */
                    class Builder internal constructor() {

                        private var label: JsonField<String>? = null
                        private var type: JsonField<Type>? = null
                        private var code: JsonField<String> = JsonMissing.of()
                        private var event: JsonField<Event> = JsonMissing.of()
                        private var flowId: JsonField<String> = JsonMissing.of()
                        private var location: JsonField<Location> = JsonMissing.of()
                        private var open: JsonField<Open> = JsonMissing.of()
                        private var payload: JsonField<String> = JsonMissing.of()
                        private var phone: JsonField<String> = JsonMissing.of()
                        private var size: JsonField<Size> = JsonMissing.of()
                        private var url: JsonValue = JsonMissing.of()
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(button: Button) = apply {
                            label = button.label
                            type = button.type
                            code = button.code
                            event = button.event
                            flowId = button.flowId
                            location = button.location
                            open = button.open
                            payload = button.payload
                            phone = button.phone
                            size = button.size
                            url = button.url
                            additionalProperties = button.additionalProperties.toMutableMap()
                        }

                        /**
                         * Aliases: Button label. Group: Buttons and suggested replies. Usage: Map
                         * it to the button's text. Name the action; never remove it, and shorten it
                         * to the channel's limit (25 on WhatsApp and RCS, 30 on Viber).
                         */
                        fun label(label: String) = label(JsonField.of(label))

                        /**
                         * Sets [Builder.label] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.label] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun label(label: JsonField<String>) = apply { this.label = label }

                        /**
                         * Aliases: Quick reply, Suggested reply, Callback (reply); URL button, Open
                         * URL, Mini App, Web app (url); Phone number, Dial (call); Copy code,
                         * Copy-text, Coupon code (copyCode); Share location, Request location
                         * (shareLocation); View location (viewLocation); Create calendar event
                         * (calendar); WhatsApp Flow (flow). Group: Buttons and suggested replies.
                         * Usage: Read it to pick the channel's button kind. Do the right thing on
                         * tap; drop the button where a channel lacks the kind.
                         */
                        fun type(type: Type) = type(JsonField.of(type))

                        /**
                         * Sets [Builder.type] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.type] with a well-typed [Type] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun type(type: JsonField<Type>) = apply { this.type = type }

                        /**
                         * Aliases: Code. Group: Buttons and suggested replies. Usage: Map it to the
                         * code a copyCode button copies (WhatsApp up to 20 characters). Put the
                         * code on the clipboard; required for copyCode.
                         */
                        fun code(code: String) = code(JsonField.of(code))

                        /**
                         * Sets [Builder.code] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.code] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun code(code: JsonField<String>) = apply { this.code = code }

                        /**
                         * Aliases: Calendar event. Group: Buttons and suggested replies. Usage: Map
                         * it to the event an RCS create-calendar-event action adds. Save the event
                         * to the recipient's calendar; required for calendar.
                         */
                        fun event(event: Event) = event(JsonField.of(event))

                        /**
                         * Sets [Builder.event] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.event] with a well-typed [Event] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun event(event: JsonField<Event>) = apply { this.event = event }

                        /**
                         * Aliases: Flow ID. Group: Buttons and suggested replies. Usage: Map it to
                         * the flow_id of a WhatsApp FLOW button: the id WhatsApp Manager shows for
                         * a Flow published on the WhatsApp account that sends the template. Open
                         * the Flow; required for flow. Only WhatsApp shows a flow button; drop it
                         * on every other channel.
                         */
                        fun flowId(flowId: String) = flowId(JsonField.of(flowId))

                        /**
                         * Sets [Builder.flowId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.flowId] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun flowId(flowId: JsonField<String>) = apply { this.flowId = flowId }

                        fun location(location: Location) = location(JsonField.of(location))

                        /**
                         * Sets [Builder.location] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.location] with a well-typed [Location]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun location(location: JsonField<Location>) = apply {
                            this.location = location
                        }

                        /**
                         * Aliases: Webview (webview). Group: Buttons and suggested replies. Usage:
                         * Map it to the RCS browser or webview choice, or a Telegram Mini App for
                         * webview. Open the page in a browser or inside the chat; where a channel
                         * opens a browser only, a good candidate to remove.
                         */
                        fun open(open: Open) = open(JsonField.of(open))

                        /**
                         * Sets [Builder.open] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.open] with a well-typed [Open] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun open(open: JsonField<Open>) = apply { this.open = open }

                        /**
                         * Aliases: Postback data, Callback data. Group: Buttons and suggested
                         * replies. Usage: Send it back when a reply button is tapped (RCS up to
                         * 2,048 characters; Telegram 1–64 bytes). Tell the replies apart; where a
                         * channel sends back the label only, a good candidate to remove.
                         */
                        fun payload(payload: String) = payload(JsonField.of(payload))

                        /**
                         * Sets [Builder.payload] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.payload] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun payload(payload: JsonField<String>) = apply { this.payload = payload }

                        /**
                         * Aliases: Number. Group: Buttons and suggested replies. Usage: Map it to
                         * the number a call button dials (WhatsApp 20 characters). Start a phone
                         * call; required for call.
                         */
                        fun phone(phone: String) = phone(JsonField.of(phone))

                        /**
                         * Sets [Builder.phone] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.phone] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun phone(phone: JsonField<String>) = apply { this.phone = phone }

                        /**
                         * Aliases: Webview mode. Group: Buttons and suggested replies. Usage: Map
                         * it to the RCS webview mode. Size the in-chat page; drop it on every other
                         * channel.
                         */
                        fun size(size: Size) = size(JsonField.of(size))

                        /**
                         * Sets [Builder.size] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.size] with a well-typed [Size] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun size(size: JsonField<Size>) = apply { this.size = size }

                        /**
                         * Aliases: none. Group: Buttons and suggested replies. Usage: Map it to the
                         * address a url button opens (WhatsApp up to 2,000 characters with 1
                         * variable at the end; Viber 1,000). Open the page; required for url.
                         */
                        fun url(url: JsonValue) = apply { this.url = url }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [Button].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .label()
                         * .type()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): Button =
                            Button(
                                checkRequired("label", label),
                                checkRequired("type", type),
                                code,
                                event,
                                flowId,
                                location,
                                open,
                                payload,
                                phone,
                                size,
                                url,
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws SentInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Button = apply {
                        if (validated) {
                            return@apply
                        }

                        label()
                        type().validate()
                        code()
                        event().ifPresent { it.validate() }
                        flowId()
                        location().ifPresent { it.validate() }
                        open().ifPresent { it.validate() }
                        payload()
                        phone()
                        size().ifPresent { it.validate() }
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
                        (if (label.asKnown().isPresent) 1 else 0) +
                            (type.asKnown().getOrNull()?.validity() ?: 0) +
                            (if (code.asKnown().isPresent) 1 else 0) +
                            (event.asKnown().getOrNull()?.validity() ?: 0) +
                            (if (flowId.asKnown().isPresent) 1 else 0) +
                            (location.asKnown().getOrNull()?.validity() ?: 0) +
                            (open.asKnown().getOrNull()?.validity() ?: 0) +
                            (if (payload.asKnown().isPresent) 1 else 0) +
                            (if (phone.asKnown().isPresent) 1 else 0) +
                            (size.asKnown().getOrNull()?.validity() ?: 0)

                    /**
                     * Aliases: Quick reply, Suggested reply, Callback (reply); URL button, Open
                     * URL, Mini App, Web app (url); Phone number, Dial (call); Copy code,
                     * Copy-text, Coupon code (copyCode); Share location, Request location
                     * (shareLocation); View location (viewLocation); Create calendar event
                     * (calendar); WhatsApp Flow (flow). Group: Buttons and suggested replies.
                     * Usage: Read it to pick the channel's button kind. Do the right thing on tap;
                     * drop the button where a channel lacks the kind.
                     */
                    class Type
                    @JsonCreator
                    private constructor(private val value: JsonField<String>) : Enum {

                        /**
                         * Returns this class instance's raw value.
                         *
                         * This is usually only useful if this instance was deserialized from data
                         * that doesn't match any known member, and you want to know that value. For
                         * example, if the SDK is on an older version than the API, then the API may
                         * respond with new members that the SDK is unaware of.
                         */
                        @com.fasterxml.jackson.annotation.JsonValue
                        fun _value(): JsonField<String> = value

                        companion object {

                            @JvmField val REPLY = of("reply")

                            @JvmField val URL = of("url")

                            @JvmField val CALL = of("call")

                            @JvmField val COPY_CODE = of("copyCode")

                            @JvmField val SHARE_LOCATION = of("shareLocation")

                            @JvmField val VIEW_LOCATION = of("viewLocation")

                            @JvmField val CALENDAR = of("calendar")

                            @JvmField val FLOW = of("flow")

                            @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                        }

                        /** An enum containing [Type]'s known values. */
                        enum class Known {
                            REPLY,
                            URL,
                            CALL,
                            COPY_CODE,
                            SHARE_LOCATION,
                            VIEW_LOCATION,
                            CALENDAR,
                            FLOW,
                        }

                        /**
                         * An enum containing [Type]'s known values, as well as an [_UNKNOWN]
                         * member.
                         *
                         * An instance of [Type] can contain an unknown value in a couple of cases:
                         * - It was deserialized from data that doesn't match any known member. For
                         *   example, if the SDK is on an older version than the API, then the API
                         *   may respond with new members that the SDK is unaware of.
                         * - It was constructed with an arbitrary value using the [of] method.
                         */
                        enum class Value {
                            REPLY,
                            URL,
                            CALL,
                            COPY_CODE,
                            SHARE_LOCATION,
                            VIEW_LOCATION,
                            CALENDAR,
                            FLOW,
                            /**
                             * An enum member indicating that [Type] was instantiated with an
                             * unknown value.
                             */
                            _UNKNOWN,
                        }

                        /**
                         * Returns an enum member corresponding to this class instance's value, or
                         * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                         *
                         * Use the [known] method instead if you're certain the value is always
                         * known or if you want to throw for the unknown case.
                         */
                        fun value(): Value =
                            when (this) {
                                REPLY -> Value.REPLY
                                URL -> Value.URL
                                CALL -> Value.CALL
                                COPY_CODE -> Value.COPY_CODE
                                SHARE_LOCATION -> Value.SHARE_LOCATION
                                VIEW_LOCATION -> Value.VIEW_LOCATION
                                CALENDAR -> Value.CALENDAR
                                FLOW -> Value.FLOW
                                else -> Value._UNKNOWN
                            }

                        /**
                         * Returns an enum member corresponding to this class instance's value.
                         *
                         * Use the [value] method instead if you're uncertain the value is always
                         * known and don't want to throw for the unknown case.
                         *
                         * @throws SentInvalidDataException if this class instance's value is a not
                         *   a known member.
                         */
                        fun known(): Known =
                            when (this) {
                                REPLY -> Known.REPLY
                                URL -> Known.URL
                                CALL -> Known.CALL
                                COPY_CODE -> Known.COPY_CODE
                                SHARE_LOCATION -> Known.SHARE_LOCATION
                                VIEW_LOCATION -> Known.VIEW_LOCATION
                                CALENDAR -> Known.CALENDAR
                                FLOW -> Known.FLOW
                                else -> throw SentInvalidDataException("Unknown Type: $value")
                            }

                        /**
                         * Returns this class instance's primitive wire representation.
                         *
                         * This differs from the [toString] method because that method is primarily
                         * for debugging and generally doesn't throw.
                         *
                         * @throws SentInvalidDataException if this class instance's value does not
                         *   have the expected primitive type.
                         */
                        fun asString(): String =
                            _value().asString().orElseThrow {
                                SentInvalidDataException("Value is not a String")
                            }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws SentInvalidDataException if any value type in this object doesn't
                         *   match its expected type.
                         */
                        fun validate(): Type = apply {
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Type && value == other.value
                        }

                        override fun hashCode() = value.hashCode()

                        override fun toString() = value.toString()
                    }

                    /**
                     * Aliases: Calendar event. Group: Buttons and suggested replies. Usage: Map it
                     * to the event an RCS create-calendar-event action adds. Save the event to the
                     * recipient's calendar; required for calendar.
                     */
                    class Event
                    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                    private constructor(
                        private val end: JsonField<OffsetDateTime>,
                        private val start: JsonField<OffsetDateTime>,
                        private val title: JsonField<String>,
                        private val body: JsonField<String>,
                        private val additionalProperties: MutableMap<String, JsonValue>,
                    ) {

                        @JsonCreator
                        private constructor(
                            @JsonProperty("end")
                            @ExcludeMissing
                            end: JsonField<OffsetDateTime> = JsonMissing.of(),
                            @JsonProperty("start")
                            @ExcludeMissing
                            start: JsonField<OffsetDateTime> = JsonMissing.of(),
                            @JsonProperty("title")
                            @ExcludeMissing
                            title: JsonField<String> = JsonMissing.of(),
                            @JsonProperty("body")
                            @ExcludeMissing
                            body: JsonField<String> = JsonMissing.of(),
                        ) : this(end, start, title, body, mutableMapOf())

                        /**
                         * Aliases: none. Group: Buttons and suggested replies. Usage: Map it to the
                         * event's end time. Place the event in the calendar; never remove it.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   or is unexpectedly missing or null (e.g. if the server responded with
                         *   an unexpected value).
                         */
                        fun end(): OffsetDateTime = end.getRequired("end")

                        /**
                         * Aliases: none. Group: Buttons and suggested replies. Usage: Map it to the
                         * event's start time. Place the event in the calendar; never remove it.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   or is unexpectedly missing or null (e.g. if the server responded with
                         *   an unexpected value).
                         */
                        fun start(): OffsetDateTime = start.getRequired("start")

                        /**
                         * Aliases: Event title. Group: Buttons and suggested replies. Usage: Map it
                         * to the event title (RCS up to 100 characters). Name the event; never
                         * remove it.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   or is unexpectedly missing or null (e.g. if the server responded with
                         *   an unexpected value).
                         */
                        fun title(): String = title.getRequired("title")

                        /**
                         * Aliases: Event description. Group: Buttons and suggested replies. Usage:
                         * Map it to the event description (RCS up to 500 characters). Describe the
                         * event; a good candidate to remove when space is short.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   (e.g. if the server responded with an unexpected value).
                         */
                        fun body(): Optional<String> = body.getOptional("body")

                        /**
                         * Returns the raw JSON value of [end].
                         *
                         * Unlike [end], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("end")
                        @ExcludeMissing
                        fun _end(): JsonField<OffsetDateTime> = end

                        /**
                         * Returns the raw JSON value of [start].
                         *
                         * Unlike [start], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("start")
                        @ExcludeMissing
                        fun _start(): JsonField<OffsetDateTime> = start

                        /**
                         * Returns the raw JSON value of [title].
                         *
                         * Unlike [title], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("title")
                        @ExcludeMissing
                        fun _title(): JsonField<String> = title

                        /**
                         * Returns the raw JSON value of [body].
                         *
                         * Unlike [body], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("body") @ExcludeMissing fun _body(): JsonField<String> = body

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
                             * Returns a mutable builder for constructing an instance of [Event].
                             *
                             * The following fields are required:
                             * ```java
                             * .end()
                             * .start()
                             * .title()
                             * ```
                             */
                            @JvmStatic fun builder() = Builder()
                        }

                        /** A builder for [Event]. */
                        class Builder internal constructor() {

                            private var end: JsonField<OffsetDateTime>? = null
                            private var start: JsonField<OffsetDateTime>? = null
                            private var title: JsonField<String>? = null
                            private var body: JsonField<String> = JsonMissing.of()
                            private var additionalProperties: MutableMap<String, JsonValue> =
                                mutableMapOf()

                            @JvmSynthetic
                            internal fun from(event: Event) = apply {
                                end = event.end
                                start = event.start
                                title = event.title
                                body = event.body
                                additionalProperties = event.additionalProperties.toMutableMap()
                            }

                            /**
                             * Aliases: none. Group: Buttons and suggested replies. Usage: Map it to
                             * the event's end time. Place the event in the calendar; never remove
                             * it.
                             */
                            fun end(end: OffsetDateTime) = end(JsonField.of(end))

                            /**
                             * Sets [Builder.end] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.end] with a well-typed
                             * [OffsetDateTime] value instead. This method is primarily for setting
                             * the field to an undocumented or not yet supported value.
                             */
                            fun end(end: JsonField<OffsetDateTime>) = apply { this.end = end }

                            /**
                             * Aliases: none. Group: Buttons and suggested replies. Usage: Map it to
                             * the event's start time. Place the event in the calendar; never remove
                             * it.
                             */
                            fun start(start: OffsetDateTime) = start(JsonField.of(start))

                            /**
                             * Sets [Builder.start] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.start] with a well-typed
                             * [OffsetDateTime] value instead. This method is primarily for setting
                             * the field to an undocumented or not yet supported value.
                             */
                            fun start(start: JsonField<OffsetDateTime>) = apply {
                                this.start = start
                            }

                            /**
                             * Aliases: Event title. Group: Buttons and suggested replies. Usage:
                             * Map it to the event title (RCS up to 100 characters). Name the event;
                             * never remove it.
                             */
                            fun title(title: String) = title(JsonField.of(title))

                            /**
                             * Sets [Builder.title] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.title] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun title(title: JsonField<String>) = apply { this.title = title }

                            /**
                             * Aliases: Event description. Group: Buttons and suggested replies.
                             * Usage: Map it to the event description (RCS up to 500 characters).
                             * Describe the event; a good candidate to remove when space is short.
                             */
                            fun body(body: String) = body(JsonField.of(body))

                            /**
                             * Sets [Builder.body] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.body] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun body(body: JsonField<String>) = apply { this.body = body }

                            fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                                apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                additionalProperties.put(key, value)
                            }

                            fun putAllAdditionalProperties(
                                additionalProperties: Map<String, JsonValue>
                            ) = apply { this.additionalProperties.putAll(additionalProperties) }

                            fun removeAdditionalProperty(key: String) = apply {
                                additionalProperties.remove(key)
                            }

                            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                keys.forEach(::removeAdditionalProperty)
                            }

                            /**
                             * Returns an immutable instance of [Event].
                             *
                             * Further updates to this [Builder] will not mutate the returned
                             * instance.
                             *
                             * The following fields are required:
                             * ```java
                             * .end()
                             * .start()
                             * .title()
                             * ```
                             *
                             * @throws IllegalStateException if any required field is unset.
                             */
                            fun build(): Event =
                                Event(
                                    checkRequired("end", end),
                                    checkRequired("start", start),
                                    checkRequired("title", title),
                                    body,
                                    additionalProperties.toMutableMap(),
                                )
                        }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws SentInvalidDataException if any value type in this object doesn't
                         *   match its expected type.
                         */
                        fun validate(): Event = apply {
                            if (validated) {
                                return@apply
                            }

                            end()
                            start()
                            title()
                            body()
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int =
                            (if (end.asKnown().isPresent) 1 else 0) +
                                (if (start.asKnown().isPresent) 1 else 0) +
                                (if (title.asKnown().isPresent) 1 else 0) +
                                (if (body.asKnown().isPresent) 1 else 0)

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Event &&
                                end == other.end &&
                                start == other.start &&
                                title == other.title &&
                                body == other.body &&
                                additionalProperties == other.additionalProperties
                        }

                        private val hashCode: Int by lazy {
                            Objects.hash(end, start, title, body, additionalProperties)
                        }

                        override fun hashCode(): Int = hashCode

                        override fun toString() =
                            "Event{end=$end, start=$start, title=$title, body=$body, additionalProperties=$additionalProperties}"
                    }

                    class Location
                    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                    private constructor(
                        private val latitude: JsonField<Latitude>,
                        private val longitude: JsonField<Longitude>,
                        private val address: JsonField<String>,
                        private val name: JsonField<String>,
                        private val additionalProperties: MutableMap<String, JsonValue>,
                    ) {

                        @JsonCreator
                        private constructor(
                            @JsonProperty("latitude")
                            @ExcludeMissing
                            latitude: JsonField<Latitude> = JsonMissing.of(),
                            @JsonProperty("longitude")
                            @ExcludeMissing
                            longitude: JsonField<Longitude> = JsonMissing.of(),
                            @JsonProperty("address")
                            @ExcludeMissing
                            address: JsonField<String> = JsonMissing.of(),
                            @JsonProperty("name")
                            @ExcludeMissing
                            name: JsonField<String> = JsonMissing.of(),
                        ) : this(latitude, longitude, address, name, mutableMapOf())

                        /**
                         * Aliases: none. Group: Location and contact. Usage: Map it to the
                         * location's latitude. Place the pin; never remove it. May be a variable
                         * ({{name}}) filled with a number per send.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   or is unexpectedly missing or null (e.g. if the server responded with
                         *   an unexpected value).
                         */
                        fun latitude(): Latitude = latitude.getRequired("latitude")

                        /**
                         * Aliases: none. Group: Location and contact. Usage: Map it to the
                         * location's longitude. Place the pin; never remove it. May be a variable
                         * ({{name}}) filled with a number per send.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   or is unexpectedly missing or null (e.g. if the server responded with
                         *   an unexpected value).
                         */
                        fun longitude(): Longitude = longitude.getRequired("longitude")

                        /**
                         * Aliases: Venue address. Group: Location and contact. Usage: Map it to the
                         * place's address (a Telegram venue's address). Describe where the place
                         * is; drop it where a channel shows the pin only.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   (e.g. if the server responded with an unexpected value).
                         */
                        fun address(): Optional<String> = address.getOptional("address")

                        /**
                         * Aliases: Place name, Venue title. Group: Location and contact. Usage: Map
                         * it to the place's name (a Telegram venue's title). Name the place; drop
                         * it where a channel shows the pin only.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   (e.g. if the server responded with an unexpected value).
                         */
                        fun name(): Optional<String> = name.getOptional("name")

                        /**
                         * Returns the raw JSON value of [latitude].
                         *
                         * Unlike [latitude], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("latitude")
                        @ExcludeMissing
                        fun _latitude(): JsonField<Latitude> = latitude

                        /**
                         * Returns the raw JSON value of [longitude].
                         *
                         * Unlike [longitude], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("longitude")
                        @ExcludeMissing
                        fun _longitude(): JsonField<Longitude> = longitude

                        /**
                         * Returns the raw JSON value of [address].
                         *
                         * Unlike [address], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("address")
                        @ExcludeMissing
                        fun _address(): JsonField<String> = address

                        /**
                         * Returns the raw JSON value of [name].
                         *
                         * Unlike [name], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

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
                             * Returns a mutable builder for constructing an instance of [Location].
                             *
                             * The following fields are required:
                             * ```java
                             * .latitude()
                             * .longitude()
                             * ```
                             */
                            @JvmStatic fun builder() = Builder()
                        }

                        /** A builder for [Location]. */
                        class Builder internal constructor() {

                            private var latitude: JsonField<Latitude>? = null
                            private var longitude: JsonField<Longitude>? = null
                            private var address: JsonField<String> = JsonMissing.of()
                            private var name: JsonField<String> = JsonMissing.of()
                            private var additionalProperties: MutableMap<String, JsonValue> =
                                mutableMapOf()

                            @JvmSynthetic
                            internal fun from(location: Location) = apply {
                                latitude = location.latitude
                                longitude = location.longitude
                                address = location.address
                                name = location.name
                                additionalProperties = location.additionalProperties.toMutableMap()
                            }

                            /**
                             * Aliases: none. Group: Location and contact. Usage: Map it to the
                             * location's latitude. Place the pin; never remove it. May be a
                             * variable ({{name}}) filled with a number per send.
                             */
                            fun latitude(latitude: Latitude) = latitude(JsonField.of(latitude))

                            /**
                             * Sets [Builder.latitude] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.latitude] with a well-typed
                             * [Latitude] value instead. This method is primarily for setting the
                             * field to an undocumented or not yet supported value.
                             */
                            fun latitude(latitude: JsonField<Latitude>) = apply {
                                this.latitude = latitude
                            }

                            /** Alias for calling [latitude] with `Latitude.ofNumber(number)`. */
                            fun latitude(number: Double) = latitude(Latitude.ofNumber(number))

                            /** Alias for calling [latitude] with `Latitude.ofString(string)`. */
                            fun latitude(string: String) = latitude(Latitude.ofString(string))

                            /**
                             * Aliases: none. Group: Location and contact. Usage: Map it to the
                             * location's longitude. Place the pin; never remove it. May be a
                             * variable ({{name}}) filled with a number per send.
                             */
                            fun longitude(longitude: Longitude) = longitude(JsonField.of(longitude))

                            /**
                             * Sets [Builder.longitude] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.longitude] with a well-typed
                             * [Longitude] value instead. This method is primarily for setting the
                             * field to an undocumented or not yet supported value.
                             */
                            fun longitude(longitude: JsonField<Longitude>) = apply {
                                this.longitude = longitude
                            }

                            /** Alias for calling [longitude] with `Longitude.ofNumber(number)`. */
                            fun longitude(number: Double) = longitude(Longitude.ofNumber(number))

                            /** Alias for calling [longitude] with `Longitude.ofString(string)`. */
                            fun longitude(string: String) = longitude(Longitude.ofString(string))

                            /**
                             * Aliases: Venue address. Group: Location and contact. Usage: Map it to
                             * the place's address (a Telegram venue's address). Describe where the
                             * place is; drop it where a channel shows the pin only.
                             */
                            fun address(address: String) = address(JsonField.of(address))

                            /**
                             * Sets [Builder.address] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.address] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun address(address: JsonField<String>) = apply {
                                this.address = address
                            }

                            /**
                             * Aliases: Place name, Venue title. Group: Location and contact. Usage:
                             * Map it to the place's name (a Telegram venue's title). Name the
                             * place; drop it where a channel shows the pin only.
                             */
                            fun name(name: String) = name(JsonField.of(name))

                            /**
                             * Sets [Builder.name] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.name] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun name(name: JsonField<String>) = apply { this.name = name }

                            fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                                apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                additionalProperties.put(key, value)
                            }

                            fun putAllAdditionalProperties(
                                additionalProperties: Map<String, JsonValue>
                            ) = apply { this.additionalProperties.putAll(additionalProperties) }

                            fun removeAdditionalProperty(key: String) = apply {
                                additionalProperties.remove(key)
                            }

                            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                keys.forEach(::removeAdditionalProperty)
                            }

                            /**
                             * Returns an immutable instance of [Location].
                             *
                             * Further updates to this [Builder] will not mutate the returned
                             * instance.
                             *
                             * The following fields are required:
                             * ```java
                             * .latitude()
                             * .longitude()
                             * ```
                             *
                             * @throws IllegalStateException if any required field is unset.
                             */
                            fun build(): Location =
                                Location(
                                    checkRequired("latitude", latitude),
                                    checkRequired("longitude", longitude),
                                    address,
                                    name,
                                    additionalProperties.toMutableMap(),
                                )
                        }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws SentInvalidDataException if any value type in this object doesn't
                         *   match its expected type.
                         */
                        fun validate(): Location = apply {
                            if (validated) {
                                return@apply
                            }

                            latitude().validate()
                            longitude().validate()
                            address()
                            name()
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int =
                            (latitude.asKnown().getOrNull()?.validity() ?: 0) +
                                (longitude.asKnown().getOrNull()?.validity() ?: 0) +
                                (if (address.asKnown().isPresent) 1 else 0) +
                                (if (name.asKnown().isPresent) 1 else 0)

                        /**
                         * Aliases: none. Group: Location and contact. Usage: Map it to the
                         * location's latitude. Place the pin; never remove it. May be a variable
                         * ({{name}}) filled with a number per send.
                         */
                        @JsonDeserialize(using = Latitude.Deserializer::class)
                        @JsonSerialize(using = Latitude.Serializer::class)
                        class Latitude
                        private constructor(
                            private val number: Double? = null,
                            private val string: String? = null,
                            private val _json: JsonValue? = null,
                        ) {

                            fun number(): Optional<Double> = Optional.ofNullable(number)

                            /**
                             * A variable standing for a whole value, filled per send: the same
                             * names as template.variables.
                             */
                            fun string(): Optional<String> = Optional.ofNullable(string)

                            fun isNumber(): Boolean = number != null

                            fun isString(): Boolean = string != null

                            fun asNumber(): Double = number.getOrThrow("number")

                            /**
                             * A variable standing for a whole value, filled per send: the same
                             * names as template.variables.
                             */
                            fun asString(): String = string.getOrThrow("string")

                            fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

                            /**
                             * Maps this instance's current variant to a value of type [T] using the
                             * given [visitor].
                             *
                             * Note that this method is _not_ forwards compatible with new variants
                             * from the API, unless [visitor] overrides [Visitor.unknown]. To handle
                             * variants not known to this version of the SDK gracefully, consider
                             * overriding [Visitor.unknown]:
                             * ```java
                             * import dm.sent.core.JsonValue;
                             * import java.util.Optional;
                             *
                             * Optional<String> result = latitude.accept(new Latitude.Visitor<Optional<String>>() {
                             *     @Override
                             *     public Optional<String> visitNumber(Double number) {
                             *         return Optional.of(number.toString());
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
                             * @throws SentInvalidDataException if [Visitor.unknown] is not
                             *   overridden in [visitor] and the current variant is unknown.
                             */
                            fun <T> accept(visitor: Visitor<T>): T =
                                when {
                                    number != null -> visitor.visitNumber(number)
                                    string != null -> visitor.visitString(string)
                                    else -> visitor.unknown(_json)
                                }

                            private var validated: Boolean = false

                            /**
                             * Validates that the types of all values in this object match their
                             * expected types recursively.
                             *
                             * This method is _not_ forwards compatible with new types from the API
                             * for existing fields.
                             *
                             * @throws SentInvalidDataException if any value type in this object
                             *   doesn't match its expected type.
                             */
                            fun validate(): Latitude = apply {
                                if (validated) {
                                    return@apply
                                }

                                accept(
                                    object : Visitor<Unit> {
                                        override fun visitNumber(number: Double) {}

                                        override fun visitString(string: String) {}
                                    }
                                )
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
                             * Returns a score indicating how many valid values are contained in
                             * this object recursively.
                             *
                             * Used for best match union deserialization.
                             */
                            @JvmSynthetic
                            internal fun validity(): Int =
                                accept(
                                    object : Visitor<Int> {
                                        override fun visitNumber(number: Double) = 1

                                        override fun visitString(string: String) = 1

                                        override fun unknown(json: JsonValue?) = 0
                                    }
                                )

                            override fun equals(other: Any?): Boolean {
                                if (this === other) {
                                    return true
                                }

                                return other is Latitude &&
                                    number == other.number &&
                                    string == other.string
                            }

                            override fun hashCode(): Int = Objects.hash(number, string)

                            override fun toString(): String =
                                when {
                                    number != null -> "Latitude{number=$number}"
                                    string != null -> "Latitude{string=$string}"
                                    _json != null -> "Latitude{_unknown=$_json}"
                                    else -> throw IllegalStateException("Invalid Latitude")
                                }

                            companion object {

                                @JvmStatic fun ofNumber(number: Double) = Latitude(number = number)

                                /**
                                 * A variable standing for a whole value, filled per send: the same
                                 * names as template.variables.
                                 */
                                @JvmStatic fun ofString(string: String) = Latitude(string = string)
                            }

                            /**
                             * An interface that defines how to map each variant of [Latitude] to a
                             * value of type [T].
                             */
                            interface Visitor<out T> {

                                fun visitNumber(number: Double): T

                                /**
                                 * A variable standing for a whole value, filled per send: the same
                                 * names as template.variables.
                                 */
                                fun visitString(string: String): T

                                /**
                                 * Maps an unknown variant of [Latitude] to a value of type [T].
                                 *
                                 * An instance of [Latitude] can contain an unknown variant if it
                                 * was deserialized from data that doesn't match any known variant.
                                 * For example, if the SDK is on an older version than the API, then
                                 * the API may respond with new variants that the SDK is unaware of.
                                 *
                                 * @throws SentInvalidDataException in the default implementation.
                                 */
                                fun unknown(json: JsonValue?): T {
                                    throw SentInvalidDataException("Unknown Latitude: $json")
                                }
                            }

                            internal class Deserializer :
                                BaseDeserializer<Latitude>(Latitude::class) {

                                override fun ObjectCodec.deserialize(node: JsonNode): Latitude {
                                    val json = JsonValue.fromJsonNode(node)

                                    val bestMatches =
                                        sequenceOf(
                                                tryDeserialize(node, jacksonTypeRef<String>())
                                                    ?.let { Latitude(string = it, _json = json) },
                                                tryDeserialize(node, jacksonTypeRef<Double>())
                                                    ?.let { Latitude(number = it, _json = json) },
                                            )
                                            .filterNotNull()
                                            .allMaxBy { it.validity() }
                                            .toList()
                                    return when (bestMatches.size) {
                                        // This can happen if what we're deserializing is completely
                                        // incompatible with all the possible variants (e.g.
                                        // deserializing from boolean).
                                        0 -> Latitude(_json = json)
                                        1 -> bestMatches.single()
                                        // If there's more than one match with the highest validity,
                                        // then use the first completely valid match, or simply the
                                        // first match if none are completely valid.
                                        else ->
                                            bestMatches.firstOrNull { it.isValid() }
                                                ?: bestMatches.first()
                                    }
                                }
                            }

                            internal class Serializer : BaseSerializer<Latitude>(Latitude::class) {

                                override fun serialize(
                                    value: Latitude,
                                    generator: JsonGenerator,
                                    provider: SerializerProvider,
                                ) {
                                    when {
                                        value.number != null -> generator.writeObject(value.number)
                                        value.string != null -> generator.writeObject(value.string)
                                        value._json != null -> generator.writeObject(value._json)
                                        else -> throw IllegalStateException("Invalid Latitude")
                                    }
                                }
                            }
                        }

                        /**
                         * Aliases: none. Group: Location and contact. Usage: Map it to the
                         * location's longitude. Place the pin; never remove it. May be a variable
                         * ({{name}}) filled with a number per send.
                         */
                        @JsonDeserialize(using = Longitude.Deserializer::class)
                        @JsonSerialize(using = Longitude.Serializer::class)
                        class Longitude
                        private constructor(
                            private val number: Double? = null,
                            private val string: String? = null,
                            private val _json: JsonValue? = null,
                        ) {

                            fun number(): Optional<Double> = Optional.ofNullable(number)

                            /**
                             * A variable standing for a whole value, filled per send: the same
                             * names as template.variables.
                             */
                            fun string(): Optional<String> = Optional.ofNullable(string)

                            fun isNumber(): Boolean = number != null

                            fun isString(): Boolean = string != null

                            fun asNumber(): Double = number.getOrThrow("number")

                            /**
                             * A variable standing for a whole value, filled per send: the same
                             * names as template.variables.
                             */
                            fun asString(): String = string.getOrThrow("string")

                            fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

                            /**
                             * Maps this instance's current variant to a value of type [T] using the
                             * given [visitor].
                             *
                             * Note that this method is _not_ forwards compatible with new variants
                             * from the API, unless [visitor] overrides [Visitor.unknown]. To handle
                             * variants not known to this version of the SDK gracefully, consider
                             * overriding [Visitor.unknown]:
                             * ```java
                             * import dm.sent.core.JsonValue;
                             * import java.util.Optional;
                             *
                             * Optional<String> result = longitude.accept(new Longitude.Visitor<Optional<String>>() {
                             *     @Override
                             *     public Optional<String> visitNumber(Double number) {
                             *         return Optional.of(number.toString());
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
                             * @throws SentInvalidDataException if [Visitor.unknown] is not
                             *   overridden in [visitor] and the current variant is unknown.
                             */
                            fun <T> accept(visitor: Visitor<T>): T =
                                when {
                                    number != null -> visitor.visitNumber(number)
                                    string != null -> visitor.visitString(string)
                                    else -> visitor.unknown(_json)
                                }

                            private var validated: Boolean = false

                            /**
                             * Validates that the types of all values in this object match their
                             * expected types recursively.
                             *
                             * This method is _not_ forwards compatible with new types from the API
                             * for existing fields.
                             *
                             * @throws SentInvalidDataException if any value type in this object
                             *   doesn't match its expected type.
                             */
                            fun validate(): Longitude = apply {
                                if (validated) {
                                    return@apply
                                }

                                accept(
                                    object : Visitor<Unit> {
                                        override fun visitNumber(number: Double) {}

                                        override fun visitString(string: String) {}
                                    }
                                )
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
                             * Returns a score indicating how many valid values are contained in
                             * this object recursively.
                             *
                             * Used for best match union deserialization.
                             */
                            @JvmSynthetic
                            internal fun validity(): Int =
                                accept(
                                    object : Visitor<Int> {
                                        override fun visitNumber(number: Double) = 1

                                        override fun visitString(string: String) = 1

                                        override fun unknown(json: JsonValue?) = 0
                                    }
                                )

                            override fun equals(other: Any?): Boolean {
                                if (this === other) {
                                    return true
                                }

                                return other is Longitude &&
                                    number == other.number &&
                                    string == other.string
                            }

                            override fun hashCode(): Int = Objects.hash(number, string)

                            override fun toString(): String =
                                when {
                                    number != null -> "Longitude{number=$number}"
                                    string != null -> "Longitude{string=$string}"
                                    _json != null -> "Longitude{_unknown=$_json}"
                                    else -> throw IllegalStateException("Invalid Longitude")
                                }

                            companion object {

                                @JvmStatic fun ofNumber(number: Double) = Longitude(number = number)

                                /**
                                 * A variable standing for a whole value, filled per send: the same
                                 * names as template.variables.
                                 */
                                @JvmStatic fun ofString(string: String) = Longitude(string = string)
                            }

                            /**
                             * An interface that defines how to map each variant of [Longitude] to a
                             * value of type [T].
                             */
                            interface Visitor<out T> {

                                fun visitNumber(number: Double): T

                                /**
                                 * A variable standing for a whole value, filled per send: the same
                                 * names as template.variables.
                                 */
                                fun visitString(string: String): T

                                /**
                                 * Maps an unknown variant of [Longitude] to a value of type [T].
                                 *
                                 * An instance of [Longitude] can contain an unknown variant if it
                                 * was deserialized from data that doesn't match any known variant.
                                 * For example, if the SDK is on an older version than the API, then
                                 * the API may respond with new variants that the SDK is unaware of.
                                 *
                                 * @throws SentInvalidDataException in the default implementation.
                                 */
                                fun unknown(json: JsonValue?): T {
                                    throw SentInvalidDataException("Unknown Longitude: $json")
                                }
                            }

                            internal class Deserializer :
                                BaseDeserializer<Longitude>(Longitude::class) {

                                override fun ObjectCodec.deserialize(node: JsonNode): Longitude {
                                    val json = JsonValue.fromJsonNode(node)

                                    val bestMatches =
                                        sequenceOf(
                                                tryDeserialize(node, jacksonTypeRef<String>())
                                                    ?.let { Longitude(string = it, _json = json) },
                                                tryDeserialize(node, jacksonTypeRef<Double>())
                                                    ?.let { Longitude(number = it, _json = json) },
                                            )
                                            .filterNotNull()
                                            .allMaxBy { it.validity() }
                                            .toList()
                                    return when (bestMatches.size) {
                                        // This can happen if what we're deserializing is completely
                                        // incompatible with all the possible variants (e.g.
                                        // deserializing from boolean).
                                        0 -> Longitude(_json = json)
                                        1 -> bestMatches.single()
                                        // If there's more than one match with the highest validity,
                                        // then use the first completely valid match, or simply the
                                        // first match if none are completely valid.
                                        else ->
                                            bestMatches.firstOrNull { it.isValid() }
                                                ?: bestMatches.first()
                                    }
                                }
                            }

                            internal class Serializer :
                                BaseSerializer<Longitude>(Longitude::class) {

                                override fun serialize(
                                    value: Longitude,
                                    generator: JsonGenerator,
                                    provider: SerializerProvider,
                                ) {
                                    when {
                                        value.number != null -> generator.writeObject(value.number)
                                        value.string != null -> generator.writeObject(value.string)
                                        value._json != null -> generator.writeObject(value._json)
                                        else -> throw IllegalStateException("Invalid Longitude")
                                    }
                                }
                            }
                        }

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Location &&
                                latitude == other.latitude &&
                                longitude == other.longitude &&
                                address == other.address &&
                                name == other.name &&
                                additionalProperties == other.additionalProperties
                        }

                        private val hashCode: Int by lazy {
                            Objects.hash(latitude, longitude, address, name, additionalProperties)
                        }

                        override fun hashCode(): Int = hashCode

                        override fun toString() =
                            "Location{latitude=$latitude, longitude=$longitude, address=$address, name=$name, additionalProperties=$additionalProperties}"
                    }

                    /**
                     * Aliases: Webview (webview). Group: Buttons and suggested replies. Usage: Map
                     * it to the RCS browser or webview choice, or a Telegram Mini App for webview.
                     * Open the page in a browser or inside the chat; where a channel opens a
                     * browser only, a good candidate to remove.
                     */
                    class Open
                    @JsonCreator
                    private constructor(private val value: JsonField<String>) : Enum {

                        /**
                         * Returns this class instance's raw value.
                         *
                         * This is usually only useful if this instance was deserialized from data
                         * that doesn't match any known member, and you want to know that value. For
                         * example, if the SDK is on an older version than the API, then the API may
                         * respond with new members that the SDK is unaware of.
                         */
                        @com.fasterxml.jackson.annotation.JsonValue
                        fun _value(): JsonField<String> = value

                        companion object {

                            @JvmField val BROWSER = of("browser")

                            @JvmField val WEBVIEW = of("webview")

                            @JvmStatic fun of(value: String) = Open(JsonField.of(value))
                        }

                        /** An enum containing [Open]'s known values. */
                        enum class Known {
                            BROWSER,
                            WEBVIEW,
                        }

                        /**
                         * An enum containing [Open]'s known values, as well as an [_UNKNOWN]
                         * member.
                         *
                         * An instance of [Open] can contain an unknown value in a couple of cases:
                         * - It was deserialized from data that doesn't match any known member. For
                         *   example, if the SDK is on an older version than the API, then the API
                         *   may respond with new members that the SDK is unaware of.
                         * - It was constructed with an arbitrary value using the [of] method.
                         */
                        enum class Value {
                            BROWSER,
                            WEBVIEW,
                            /**
                             * An enum member indicating that [Open] was instantiated with an
                             * unknown value.
                             */
                            _UNKNOWN,
                        }

                        /**
                         * Returns an enum member corresponding to this class instance's value, or
                         * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                         *
                         * Use the [known] method instead if you're certain the value is always
                         * known or if you want to throw for the unknown case.
                         */
                        fun value(): Value =
                            when (this) {
                                BROWSER -> Value.BROWSER
                                WEBVIEW -> Value.WEBVIEW
                                else -> Value._UNKNOWN
                            }

                        /**
                         * Returns an enum member corresponding to this class instance's value.
                         *
                         * Use the [value] method instead if you're uncertain the value is always
                         * known and don't want to throw for the unknown case.
                         *
                         * @throws SentInvalidDataException if this class instance's value is a not
                         *   a known member.
                         */
                        fun known(): Known =
                            when (this) {
                                BROWSER -> Known.BROWSER
                                WEBVIEW -> Known.WEBVIEW
                                else -> throw SentInvalidDataException("Unknown Open: $value")
                            }

                        /**
                         * Returns this class instance's primitive wire representation.
                         *
                         * This differs from the [toString] method because that method is primarily
                         * for debugging and generally doesn't throw.
                         *
                         * @throws SentInvalidDataException if this class instance's value does not
                         *   have the expected primitive type.
                         */
                        fun asString(): String =
                            _value().asString().orElseThrow {
                                SentInvalidDataException("Value is not a String")
                            }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws SentInvalidDataException if any value type in this object doesn't
                         *   match its expected type.
                         */
                        fun validate(): Open = apply {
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Open && value == other.value
                        }

                        override fun hashCode() = value.hashCode()

                        override fun toString() = value.toString()
                    }

                    /**
                     * Aliases: Webview mode. Group: Buttons and suggested replies. Usage: Map it to
                     * the RCS webview mode. Size the in-chat page; drop it on every other channel.
                     */
                    class Size
                    @JsonCreator
                    private constructor(private val value: JsonField<String>) : Enum {

                        /**
                         * Returns this class instance's raw value.
                         *
                         * This is usually only useful if this instance was deserialized from data
                         * that doesn't match any known member, and you want to know that value. For
                         * example, if the SDK is on an older version than the API, then the API may
                         * respond with new members that the SDK is unaware of.
                         */
                        @com.fasterxml.jackson.annotation.JsonValue
                        fun _value(): JsonField<String> = value

                        companion object {

                            @JvmField val FULL = of("full")

                            @JvmField val HALF = of("half")

                            @JvmField val TALL = of("tall")

                            @JvmStatic fun of(value: String) = Size(JsonField.of(value))
                        }

                        /** An enum containing [Size]'s known values. */
                        enum class Known {
                            FULL,
                            HALF,
                            TALL,
                        }

                        /**
                         * An enum containing [Size]'s known values, as well as an [_UNKNOWN]
                         * member.
                         *
                         * An instance of [Size] can contain an unknown value in a couple of cases:
                         * - It was deserialized from data that doesn't match any known member. For
                         *   example, if the SDK is on an older version than the API, then the API
                         *   may respond with new members that the SDK is unaware of.
                         * - It was constructed with an arbitrary value using the [of] method.
                         */
                        enum class Value {
                            FULL,
                            HALF,
                            TALL,
                            /**
                             * An enum member indicating that [Size] was instantiated with an
                             * unknown value.
                             */
                            _UNKNOWN,
                        }

                        /**
                         * Returns an enum member corresponding to this class instance's value, or
                         * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                         *
                         * Use the [known] method instead if you're certain the value is always
                         * known or if you want to throw for the unknown case.
                         */
                        fun value(): Value =
                            when (this) {
                                FULL -> Value.FULL
                                HALF -> Value.HALF
                                TALL -> Value.TALL
                                else -> Value._UNKNOWN
                            }

                        /**
                         * Returns an enum member corresponding to this class instance's value.
                         *
                         * Use the [value] method instead if you're uncertain the value is always
                         * known and don't want to throw for the unknown case.
                         *
                         * @throws SentInvalidDataException if this class instance's value is a not
                         *   a known member.
                         */
                        fun known(): Known =
                            when (this) {
                                FULL -> Known.FULL
                                HALF -> Known.HALF
                                TALL -> Known.TALL
                                else -> throw SentInvalidDataException("Unknown Size: $value")
                            }

                        /**
                         * Returns this class instance's primitive wire representation.
                         *
                         * This differs from the [toString] method because that method is primarily
                         * for debugging and generally doesn't throw.
                         *
                         * @throws SentInvalidDataException if this class instance's value does not
                         *   have the expected primitive type.
                         */
                        fun asString(): String =
                            _value().asString().orElseThrow {
                                SentInvalidDataException("Value is not a String")
                            }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws SentInvalidDataException if any value type in this object doesn't
                         *   match its expected type.
                         */
                        fun validate(): Size = apply {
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Size && value == other.value
                        }

                        override fun hashCode() = value.hashCode()

                        override fun toString() = value.toString()
                    }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Button &&
                            label == other.label &&
                            type == other.type &&
                            code == other.code &&
                            event == other.event &&
                            flowId == other.flowId &&
                            location == other.location &&
                            open == other.open &&
                            payload == other.payload &&
                            phone == other.phone &&
                            size == other.size &&
                            url == other.url &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(
                            label,
                            type,
                            code,
                            event,
                            flowId,
                            location,
                            open,
                            payload,
                            phone,
                            size,
                            url,
                            additionalProperties,
                        )
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "Button{label=$label, type=$type, code=$code, event=$event, flowId=$flowId, location=$location, open=$open, payload=$payload, phone=$phone, size=$size, url=$url, additionalProperties=$additionalProperties}"
                }

                /**
                 * Aliases: Card layout. Group: Rich card. Usage: Map it to the RCS standalone
                 * card's orientation and media height. Arrange the card; drop it on every other
                 * channel.
                 */
                class Layout
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val mediaHeight: JsonField<MediaHeight>,
                    private val orientation: JsonField<Orientation>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("mediaHeight")
                        @ExcludeMissing
                        mediaHeight: JsonField<MediaHeight> = JsonMissing.of(),
                        @JsonProperty("orientation")
                        @ExcludeMissing
                        orientation: JsonField<Orientation> = JsonMissing.of(),
                    ) : this(mediaHeight, orientation, mutableMapOf())

                    /**
                     * Aliases: Media height. Group: Rich card. Usage: Map it to the RCS media
                     * height (short 112, medium 168, tall 264 DP). Size the card's media; drop it
                     * elsewhere.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type
                     *   (e.g. if the server responded with an unexpected value).
                     */
                    fun mediaHeight(): Optional<MediaHeight> =
                        mediaHeight.getOptional("mediaHeight")

                    /**
                     * Aliases: Card orientation. Group: Rich card. Usage: Map it to the RCS card
                     * orientation. Put the media above or beside the text; drop it elsewhere.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type
                     *   (e.g. if the server responded with an unexpected value).
                     */
                    fun orientation(): Optional<Orientation> =
                        orientation.getOptional("orientation")

                    /**
                     * Returns the raw JSON value of [mediaHeight].
                     *
                     * Unlike [mediaHeight], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("mediaHeight")
                    @ExcludeMissing
                    fun _mediaHeight(): JsonField<MediaHeight> = mediaHeight

                    /**
                     * Returns the raw JSON value of [orientation].
                     *
                     * Unlike [orientation], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("orientation")
                    @ExcludeMissing
                    fun _orientation(): JsonField<Orientation> = orientation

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

                        /** Returns a mutable builder for constructing an instance of [Layout]. */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Layout]. */
                    class Builder internal constructor() {

                        private var mediaHeight: JsonField<MediaHeight> = JsonMissing.of()
                        private var orientation: JsonField<Orientation> = JsonMissing.of()
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(layout: Layout) = apply {
                            mediaHeight = layout.mediaHeight
                            orientation = layout.orientation
                            additionalProperties = layout.additionalProperties.toMutableMap()
                        }

                        /**
                         * Aliases: Media height. Group: Rich card. Usage: Map it to the RCS media
                         * height (short 112, medium 168, tall 264 DP). Size the card's media; drop
                         * it elsewhere.
                         */
                        fun mediaHeight(mediaHeight: MediaHeight) =
                            mediaHeight(JsonField.of(mediaHeight))

                        /**
                         * Sets [Builder.mediaHeight] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.mediaHeight] with a well-typed
                         * [MediaHeight] value instead. This method is primarily for setting the
                         * field to an undocumented or not yet supported value.
                         */
                        fun mediaHeight(mediaHeight: JsonField<MediaHeight>) = apply {
                            this.mediaHeight = mediaHeight
                        }

                        /**
                         * Aliases: Card orientation. Group: Rich card. Usage: Map it to the RCS
                         * card orientation. Put the media above or beside the text; drop it
                         * elsewhere.
                         */
                        fun orientation(orientation: Orientation) =
                            orientation(JsonField.of(orientation))

                        /**
                         * Sets [Builder.orientation] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.orientation] with a well-typed
                         * [Orientation] value instead. This method is primarily for setting the
                         * field to an undocumented or not yet supported value.
                         */
                        fun orientation(orientation: JsonField<Orientation>) = apply {
                            this.orientation = orientation
                        }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [Layout].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         */
                        fun build(): Layout =
                            Layout(mediaHeight, orientation, additionalProperties.toMutableMap())
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws SentInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Layout = apply {
                        if (validated) {
                            return@apply
                        }

                        mediaHeight().ifPresent { it.validate() }
                        orientation().ifPresent { it.validate() }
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
                        (mediaHeight.asKnown().getOrNull()?.validity() ?: 0) +
                            (orientation.asKnown().getOrNull()?.validity() ?: 0)

                    /**
                     * Aliases: Media height. Group: Rich card. Usage: Map it to the RCS media
                     * height (short 112, medium 168, tall 264 DP). Size the card's media; drop it
                     * elsewhere.
                     */
                    class MediaHeight
                    @JsonCreator
                    private constructor(private val value: JsonField<String>) : Enum {

                        /**
                         * Returns this class instance's raw value.
                         *
                         * This is usually only useful if this instance was deserialized from data
                         * that doesn't match any known member, and you want to know that value. For
                         * example, if the SDK is on an older version than the API, then the API may
                         * respond with new members that the SDK is unaware of.
                         */
                        @com.fasterxml.jackson.annotation.JsonValue
                        fun _value(): JsonField<String> = value

                        companion object {

                            @JvmField val SHORT = of("short")

                            @JvmField val MEDIUM = of("medium")

                            @JvmField val TALL = of("tall")

                            @JvmStatic fun of(value: String) = MediaHeight(JsonField.of(value))
                        }

                        /** An enum containing [MediaHeight]'s known values. */
                        enum class Known {
                            SHORT,
                            MEDIUM,
                            TALL,
                        }

                        /**
                         * An enum containing [MediaHeight]'s known values, as well as an [_UNKNOWN]
                         * member.
                         *
                         * An instance of [MediaHeight] can contain an unknown value in a couple of
                         * cases:
                         * - It was deserialized from data that doesn't match any known member. For
                         *   example, if the SDK is on an older version than the API, then the API
                         *   may respond with new members that the SDK is unaware of.
                         * - It was constructed with an arbitrary value using the [of] method.
                         */
                        enum class Value {
                            SHORT,
                            MEDIUM,
                            TALL,
                            /**
                             * An enum member indicating that [MediaHeight] was instantiated with an
                             * unknown value.
                             */
                            _UNKNOWN,
                        }

                        /**
                         * Returns an enum member corresponding to this class instance's value, or
                         * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                         *
                         * Use the [known] method instead if you're certain the value is always
                         * known or if you want to throw for the unknown case.
                         */
                        fun value(): Value =
                            when (this) {
                                SHORT -> Value.SHORT
                                MEDIUM -> Value.MEDIUM
                                TALL -> Value.TALL
                                else -> Value._UNKNOWN
                            }

                        /**
                         * Returns an enum member corresponding to this class instance's value.
                         *
                         * Use the [value] method instead if you're uncertain the value is always
                         * known and don't want to throw for the unknown case.
                         *
                         * @throws SentInvalidDataException if this class instance's value is a not
                         *   a known member.
                         */
                        fun known(): Known =
                            when (this) {
                                SHORT -> Known.SHORT
                                MEDIUM -> Known.MEDIUM
                                TALL -> Known.TALL
                                else ->
                                    throw SentInvalidDataException("Unknown MediaHeight: $value")
                            }

                        /**
                         * Returns this class instance's primitive wire representation.
                         *
                         * This differs from the [toString] method because that method is primarily
                         * for debugging and generally doesn't throw.
                         *
                         * @throws SentInvalidDataException if this class instance's value does not
                         *   have the expected primitive type.
                         */
                        fun asString(): String =
                            _value().asString().orElseThrow {
                                SentInvalidDataException("Value is not a String")
                            }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws SentInvalidDataException if any value type in this object doesn't
                         *   match its expected type.
                         */
                        fun validate(): MediaHeight = apply {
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is MediaHeight && value == other.value
                        }

                        override fun hashCode() = value.hashCode()

                        override fun toString() = value.toString()
                    }

                    /**
                     * Aliases: Card orientation. Group: Rich card. Usage: Map it to the RCS card
                     * orientation. Put the media above or beside the text; drop it elsewhere.
                     */
                    class Orientation
                    @JsonCreator
                    private constructor(private val value: JsonField<String>) : Enum {

                        /**
                         * Returns this class instance's raw value.
                         *
                         * This is usually only useful if this instance was deserialized from data
                         * that doesn't match any known member, and you want to know that value. For
                         * example, if the SDK is on an older version than the API, then the API may
                         * respond with new members that the SDK is unaware of.
                         */
                        @com.fasterxml.jackson.annotation.JsonValue
                        fun _value(): JsonField<String> = value

                        companion object {

                            @JvmField val VERTICAL = of("vertical")

                            @JvmField val HORIZONTAL = of("horizontal")

                            @JvmStatic fun of(value: String) = Orientation(JsonField.of(value))
                        }

                        /** An enum containing [Orientation]'s known values. */
                        enum class Known {
                            VERTICAL,
                            HORIZONTAL,
                        }

                        /**
                         * An enum containing [Orientation]'s known values, as well as an [_UNKNOWN]
                         * member.
                         *
                         * An instance of [Orientation] can contain an unknown value in a couple of
                         * cases:
                         * - It was deserialized from data that doesn't match any known member. For
                         *   example, if the SDK is on an older version than the API, then the API
                         *   may respond with new members that the SDK is unaware of.
                         * - It was constructed with an arbitrary value using the [of] method.
                         */
                        enum class Value {
                            VERTICAL,
                            HORIZONTAL,
                            /**
                             * An enum member indicating that [Orientation] was instantiated with an
                             * unknown value.
                             */
                            _UNKNOWN,
                        }

                        /**
                         * Returns an enum member corresponding to this class instance's value, or
                         * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                         *
                         * Use the [known] method instead if you're certain the value is always
                         * known or if you want to throw for the unknown case.
                         */
                        fun value(): Value =
                            when (this) {
                                VERTICAL -> Value.VERTICAL
                                HORIZONTAL -> Value.HORIZONTAL
                                else -> Value._UNKNOWN
                            }

                        /**
                         * Returns an enum member corresponding to this class instance's value.
                         *
                         * Use the [value] method instead if you're uncertain the value is always
                         * known and don't want to throw for the unknown case.
                         *
                         * @throws SentInvalidDataException if this class instance's value is a not
                         *   a known member.
                         */
                        fun known(): Known =
                            when (this) {
                                VERTICAL -> Known.VERTICAL
                                HORIZONTAL -> Known.HORIZONTAL
                                else ->
                                    throw SentInvalidDataException("Unknown Orientation: $value")
                            }

                        /**
                         * Returns this class instance's primitive wire representation.
                         *
                         * This differs from the [toString] method because that method is primarily
                         * for debugging and generally doesn't throw.
                         *
                         * @throws SentInvalidDataException if this class instance's value does not
                         *   have the expected primitive type.
                         */
                        fun asString(): String =
                            _value().asString().orElseThrow {
                                SentInvalidDataException("Value is not a String")
                            }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws SentInvalidDataException if any value type in this object doesn't
                         *   match its expected type.
                         */
                        fun validate(): Orientation = apply {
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Orientation && value == other.value
                        }

                        override fun hashCode() = value.hashCode()

                        override fun toString() = value.toString()
                    }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Layout &&
                            mediaHeight == other.mediaHeight &&
                            orientation == other.orientation &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(mediaHeight, orientation, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "Layout{mediaHeight=$mediaHeight, orientation=$orientation, additionalProperties=$additionalProperties}"
                }

                class Media
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val type: JsonField<Type>,
                    private val url: JsonField<Url>,
                    private val thumbnail: JsonField<String>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("type")
                        @ExcludeMissing
                        type: JsonField<Type> = JsonMissing.of(),
                        @JsonProperty("url") @ExcludeMissing url: JsonField<Url> = JsonMissing.of(),
                        @JsonProperty("thumbnail")
                        @ExcludeMissing
                        thumbnail: JsonField<String> = JsonMissing.of(),
                    ) : this(type, url, thumbnail, mutableMapOf())

                    /**
                     * Aliases: Picture, Photos (image); File (document); GIF (animation); Voice
                     * note (voice). Group: Media attachments. Usage: Read it to pick the channel's
                     * media kind. Show the file the right way; where a channel lacks the kind, fall
                     * back (voice and videoNote to audio and video, livePhoto to image, animation
                     * to video) or drop the item.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type or
                     *   is unexpectedly missing or null (e.g. if the server responded with an
                     *   unexpected value).
                     */
                    fun type(): Type = type.getRequired("type")

                    /**
                     * Aliases: Media URL. Group: Media attachments. Usage: Read it to fetch or
                     * upload the file for the channel. Point to the file; never remove it. May be a
                     * variable alone ({{name}}) or contain variables, filled per send, so an
                     * approved template can send a different file each time.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type or
                     *   is unexpectedly missing or null (e.g. if the server responded with an
                     *   unexpected value).
                     */
                    fun url(): Url = url.getRequired("url")

                    /**
                     * Aliases: Thumbnail. Group: Media attachments. Usage: Map it to the RCS
                     * thumbnail or the Viber video thumbnail. Show a preview while the file loads;
                     * drop it where a channel makes its own.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type
                     *   (e.g. if the server responded with an unexpected value).
                     */
                    fun thumbnail(): Optional<String> = thumbnail.getOptional("thumbnail")

                    /**
                     * Returns the raw JSON value of [type].
                     *
                     * Unlike [type], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

                    /**
                     * Returns the raw JSON value of [url].
                     *
                     * Unlike [url], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("url") @ExcludeMissing fun _url(): JsonField<Url> = url

                    /**
                     * Returns the raw JSON value of [thumbnail].
                     *
                     * Unlike [thumbnail], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("thumbnail")
                    @ExcludeMissing
                    fun _thumbnail(): JsonField<String> = thumbnail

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
                         * Returns a mutable builder for constructing an instance of [Media].
                         *
                         * The following fields are required:
                         * ```java
                         * .type()
                         * .url()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Media]. */
                    class Builder internal constructor() {

                        private var type: JsonField<Type>? = null
                        private var url: JsonField<Url>? = null
                        private var thumbnail: JsonField<String> = JsonMissing.of()
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(media: Media) = apply {
                            type = media.type
                            url = media.url
                            thumbnail = media.thumbnail
                            additionalProperties = media.additionalProperties.toMutableMap()
                        }

                        /**
                         * Aliases: Picture, Photos (image); File (document); GIF (animation); Voice
                         * note (voice). Group: Media attachments. Usage: Read it to pick the
                         * channel's media kind. Show the file the right way; where a channel lacks
                         * the kind, fall back (voice and videoNote to audio and video, livePhoto to
                         * image, animation to video) or drop the item.
                         */
                        fun type(type: Type) = type(JsonField.of(type))

                        /**
                         * Sets [Builder.type] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.type] with a well-typed [Type] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun type(type: JsonField<Type>) = apply { this.type = type }

                        /**
                         * Aliases: Media URL. Group: Media attachments. Usage: Read it to fetch or
                         * upload the file for the channel. Point to the file; never remove it. May
                         * be a variable alone ({{name}}) or contain variables, filled per send, so
                         * an approved template can send a different file each time.
                         */
                        fun url(url: Url) = url(JsonField.of(url))

                        /**
                         * Sets [Builder.url] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.url] with a well-typed [Url] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun url(url: JsonField<Url>) = apply { this.url = url }

                        /** Alias for calling [url] with `Url.ofJsonValue(jsonValue)`. */
                        fun url(jsonValue: JsonValue) = url(Url.ofJsonValue(jsonValue))

                        /** Alias for calling [url] with `Url.ofString(string)`. */
                        fun url(string: String) = url(Url.ofString(string))

                        /**
                         * Aliases: Thumbnail. Group: Media attachments. Usage: Map it to the RCS
                         * thumbnail or the Viber video thumbnail. Show a preview while the file
                         * loads; drop it where a channel makes its own.
                         */
                        fun thumbnail(thumbnail: String) = thumbnail(JsonField.of(thumbnail))

                        /**
                         * Sets [Builder.thumbnail] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.thumbnail] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun thumbnail(thumbnail: JsonField<String>) = apply {
                            this.thumbnail = thumbnail
                        }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [Media].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .type()
                         * .url()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): Media =
                            Media(
                                checkRequired("type", type),
                                checkRequired("url", url),
                                thumbnail,
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws SentInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Media = apply {
                        if (validated) {
                            return@apply
                        }

                        type().validate()
                        url().validate()
                        thumbnail()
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
                        (type.asKnown().getOrNull()?.validity() ?: 0) +
                            (url.asKnown().getOrNull()?.validity() ?: 0) +
                            (if (thumbnail.asKnown().isPresent) 1 else 0)

                    /**
                     * Aliases: Picture, Photos (image); File (document); GIF (animation); Voice
                     * note (voice). Group: Media attachments. Usage: Read it to pick the channel's
                     * media kind. Show the file the right way; where a channel lacks the kind, fall
                     * back (voice and videoNote to audio and video, livePhoto to image, animation
                     * to video) or drop the item.
                     */
                    class Type
                    @JsonCreator
                    private constructor(private val value: JsonField<String>) : Enum {

                        /**
                         * Returns this class instance's raw value.
                         *
                         * This is usually only useful if this instance was deserialized from data
                         * that doesn't match any known member, and you want to know that value. For
                         * example, if the SDK is on an older version than the API, then the API may
                         * respond with new members that the SDK is unaware of.
                         */
                        @com.fasterxml.jackson.annotation.JsonValue
                        fun _value(): JsonField<String> = value

                        companion object {

                            @JvmField val IMAGE = of("image")

                            @JvmField val VIDEO = of("video")

                            @JvmField val AUDIO = of("audio")

                            @JvmField val DOCUMENT = of("document")

                            @JvmField val ANIMATION = of("animation")

                            @JvmField val STICKER = of("sticker")

                            @JvmField val VOICE = of("voice")

                            @JvmField val VIDEO_NOTE = of("videoNote")

                            @JvmField val LIVE_PHOTO = of("livePhoto")

                            @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                        }

                        /** An enum containing [Type]'s known values. */
                        enum class Known {
                            IMAGE,
                            VIDEO,
                            AUDIO,
                            DOCUMENT,
                            ANIMATION,
                            STICKER,
                            VOICE,
                            VIDEO_NOTE,
                            LIVE_PHOTO,
                        }

                        /**
                         * An enum containing [Type]'s known values, as well as an [_UNKNOWN]
                         * member.
                         *
                         * An instance of [Type] can contain an unknown value in a couple of cases:
                         * - It was deserialized from data that doesn't match any known member. For
                         *   example, if the SDK is on an older version than the API, then the API
                         *   may respond with new members that the SDK is unaware of.
                         * - It was constructed with an arbitrary value using the [of] method.
                         */
                        enum class Value {
                            IMAGE,
                            VIDEO,
                            AUDIO,
                            DOCUMENT,
                            ANIMATION,
                            STICKER,
                            VOICE,
                            VIDEO_NOTE,
                            LIVE_PHOTO,
                            /**
                             * An enum member indicating that [Type] was instantiated with an
                             * unknown value.
                             */
                            _UNKNOWN,
                        }

                        /**
                         * Returns an enum member corresponding to this class instance's value, or
                         * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                         *
                         * Use the [known] method instead if you're certain the value is always
                         * known or if you want to throw for the unknown case.
                         */
                        fun value(): Value =
                            when (this) {
                                IMAGE -> Value.IMAGE
                                VIDEO -> Value.VIDEO
                                AUDIO -> Value.AUDIO
                                DOCUMENT -> Value.DOCUMENT
                                ANIMATION -> Value.ANIMATION
                                STICKER -> Value.STICKER
                                VOICE -> Value.VOICE
                                VIDEO_NOTE -> Value.VIDEO_NOTE
                                LIVE_PHOTO -> Value.LIVE_PHOTO
                                else -> Value._UNKNOWN
                            }

                        /**
                         * Returns an enum member corresponding to this class instance's value.
                         *
                         * Use the [value] method instead if you're uncertain the value is always
                         * known and don't want to throw for the unknown case.
                         *
                         * @throws SentInvalidDataException if this class instance's value is a not
                         *   a known member.
                         */
                        fun known(): Known =
                            when (this) {
                                IMAGE -> Known.IMAGE
                                VIDEO -> Known.VIDEO
                                AUDIO -> Known.AUDIO
                                DOCUMENT -> Known.DOCUMENT
                                ANIMATION -> Known.ANIMATION
                                STICKER -> Known.STICKER
                                VOICE -> Known.VOICE
                                VIDEO_NOTE -> Known.VIDEO_NOTE
                                LIVE_PHOTO -> Known.LIVE_PHOTO
                                else -> throw SentInvalidDataException("Unknown Type: $value")
                            }

                        /**
                         * Returns this class instance's primitive wire representation.
                         *
                         * This differs from the [toString] method because that method is primarily
                         * for debugging and generally doesn't throw.
                         *
                         * @throws SentInvalidDataException if this class instance's value does not
                         *   have the expected primitive type.
                         */
                        fun asString(): String =
                            _value().asString().orElseThrow {
                                SentInvalidDataException("Value is not a String")
                            }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws SentInvalidDataException if any value type in this object doesn't
                         *   match its expected type.
                         */
                        fun validate(): Type = apply {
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Type && value == other.value
                        }

                        override fun hashCode() = value.hashCode()

                        override fun toString() = value.toString()
                    }

                    /**
                     * Aliases: Media URL. Group: Media attachments. Usage: Read it to fetch or
                     * upload the file for the channel. Point to the file; never remove it. May be a
                     * variable alone ({{name}}) or contain variables, filled per send, so an
                     * approved template can send a different file each time.
                     */
                    @JsonDeserialize(using = Url.Deserializer::class)
                    @JsonSerialize(using = Url.Serializer::class)
                    class Url
                    private constructor(
                        private val jsonValue: JsonValue? = null,
                        private val string: String? = null,
                        private val _json: JsonValue? = null,
                    ) {

                        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

                        /**
                         * A variable standing for a whole value, filled per send: the same names as
                         * template.variables.
                         */
                        fun string(): Optional<String> = Optional.ofNullable(string)

                        fun isJsonValue(): Boolean = jsonValue != null

                        fun isString(): Boolean = string != null

                        fun asJsonValue(): JsonValue = jsonValue.getOrThrow("jsonValue")

                        /**
                         * A variable standing for a whole value, filled per send: the same names as
                         * template.variables.
                         */
                        fun asString(): String = string.getOrThrow("string")

                        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

                        /**
                         * Maps this instance's current variant to a value of type [T] using the
                         * given [visitor].
                         *
                         * Note that this method is _not_ forwards compatible with new variants from
                         * the API, unless [visitor] overrides [Visitor.unknown]. To handle variants
                         * not known to this version of the SDK gracefully, consider overriding
                         * [Visitor.unknown]:
                         * ```java
                         * import dm.sent.core.JsonValue;
                         * import java.util.Optional;
                         *
                         * Optional<String> result = url.accept(new Url.Visitor<Optional<String>>() {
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
                         * @throws SentInvalidDataException if [Visitor.unknown] is not overridden
                         *   in [visitor] and the current variant is unknown.
                         */
                        fun <T> accept(visitor: Visitor<T>): T =
                            when {
                                jsonValue != null -> visitor.visitJsonValue(jsonValue)
                                string != null -> visitor.visitString(string)
                                else -> visitor.unknown(_json)
                            }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws SentInvalidDataException if any value type in this object doesn't
                         *   match its expected type.
                         */
                        fun validate(): Url = apply {
                            if (validated) {
                                return@apply
                            }

                            accept(
                                object : Visitor<Unit> {
                                    override fun visitJsonValue(jsonValue: JsonValue) {}

                                    override fun visitString(string: String) {}
                                }
                            )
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int =
                            accept(
                                object : Visitor<Int> {
                                    override fun visitJsonValue(jsonValue: JsonValue) = 1

                                    override fun visitString(string: String) = 1

                                    override fun unknown(json: JsonValue?) = 0
                                }
                            )

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Url &&
                                jsonValue == other.jsonValue &&
                                string == other.string
                        }

                        override fun hashCode(): Int = Objects.hash(jsonValue, string)

                        override fun toString(): String =
                            when {
                                jsonValue != null -> "Url{jsonValue=$jsonValue}"
                                string != null -> "Url{string=$string}"
                                _json != null -> "Url{_unknown=$_json}"
                                else -> throw IllegalStateException("Invalid Url")
                            }

                        companion object {

                            @JvmStatic
                            fun ofJsonValue(jsonValue: JsonValue) = Url(jsonValue = jsonValue)

                            /**
                             * A variable standing for a whole value, filled per send: the same
                             * names as template.variables.
                             */
                            @JvmStatic fun ofString(string: String) = Url(string = string)
                        }

                        /**
                         * An interface that defines how to map each variant of [Url] to a value of
                         * type [T].
                         */
                        interface Visitor<out T> {

                            fun visitJsonValue(jsonValue: JsonValue): T

                            /**
                             * A variable standing for a whole value, filled per send: the same
                             * names as template.variables.
                             */
                            fun visitString(string: String): T

                            /**
                             * Maps an unknown variant of [Url] to a value of type [T].
                             *
                             * An instance of [Url] can contain an unknown variant if it was
                             * deserialized from data that doesn't match any known variant. For
                             * example, if the SDK is on an older version than the API, then the API
                             * may respond with new variants that the SDK is unaware of.
                             *
                             * @throws SentInvalidDataException in the default implementation.
                             */
                            fun unknown(json: JsonValue?): T {
                                throw SentInvalidDataException("Unknown Url: $json")
                            }
                        }

                        internal class Deserializer : BaseDeserializer<Url>(Url::class) {

                            override fun ObjectCodec.deserialize(node: JsonNode): Url {
                                val json = JsonValue.fromJsonNode(node)

                                val bestMatches =
                                    sequenceOf(
                                            tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                                Url(string = it, _json = json)
                                            },
                                            tryDeserialize(node, jacksonTypeRef<JsonValue>())?.let {
                                                Url(jsonValue = it, _json = json)
                                            },
                                        )
                                        .filterNotNull()
                                        .allMaxBy { it.validity() }
                                        .toList()
                                return when (bestMatches.size) {
                                    // This can happen if what we're deserializing is completely
                                    // incompatible with all the possible variants.
                                    0 -> Url(_json = json)
                                    1 -> bestMatches.single()
                                    // If there's more than one match with the highest validity,
                                    // then use the first completely valid match, or simply the
                                    // first match if none are completely valid.
                                    else ->
                                        bestMatches.firstOrNull { it.isValid() }
                                            ?: bestMatches.first()
                                }
                            }
                        }

                        internal class Serializer : BaseSerializer<Url>(Url::class) {

                            override fun serialize(
                                value: Url,
                                generator: JsonGenerator,
                                provider: SerializerProvider,
                            ) {
                                when {
                                    value.jsonValue != null ->
                                        generator.writeObject(value.jsonValue)
                                    value.string != null -> generator.writeObject(value.string)
                                    value._json != null -> generator.writeObject(value._json)
                                    else -> throw IllegalStateException("Invalid Url")
                                }
                            }
                        }
                    }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Media &&
                            type == other.type &&
                            url == other.url &&
                            thumbnail == other.thumbnail &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(type, url, thumbnail, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "Media{type=$type, url=$url, thumbnail=$thumbnail, additionalProperties=$additionalProperties}"
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Card &&
                        body == other.body &&
                        buttons == other.buttons &&
                        layout == other.layout &&
                        media == other.media &&
                        title == other.title &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(body, buttons, layout, media, title, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Card{body=$body, buttons=$buttons, layout=$layout, media=$media, title=$title, additionalProperties=$additionalProperties}"
            }

            /**
             * Aliases: Carousel, Media card carousel, Rich media, Slideshow. Group: Carousel.
             * Usage: Map it to the WhatsApp media card carousel, the RCS carousel, the Viber
             * carousel or a Telegram media group or slideshow. Show several cards to swipe through;
             * where a channel has no carousel, a good candidate to cut to its first card or to turn
             * into a list.
             */
            class Carousel
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val cards: JsonField<List<Card>>,
                private val width: JsonField<Width>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("cards")
                    @ExcludeMissing
                    cards: JsonField<List<Card>> = JsonMissing.of(),
                    @JsonProperty("width")
                    @ExcludeMissing
                    width: JsonField<Width> = JsonMissing.of(),
                ) : this(cards, width, mutableMapOf())

                /**
                 * Aliases: Cards. Group: Carousel. Usage: Map each item to one carousel card, in
                 * order. Show one swipeable card per item; past a channel's count (Viber 2–5), drop
                 * the last cards.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun cards(): List<Card> = cards.getRequired("cards")

                /**
                 * Aliases: Card width. Group: Carousel. Usage: Map it to the RCS carousel card
                 * width (small 180 DP, medium 296 DP). Size the cards; drop it on every other
                 * channel.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun width(): Optional<Width> = width.getOptional("width")

                /**
                 * Returns the raw JSON value of [cards].
                 *
                 * Unlike [cards], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("cards") @ExcludeMissing fun _cards(): JsonField<List<Card>> = cards

                /**
                 * Returns the raw JSON value of [width].
                 *
                 * Unlike [width], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("width") @ExcludeMissing fun _width(): JsonField<Width> = width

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
                     * Returns a mutable builder for constructing an instance of [Carousel].
                     *
                     * The following fields are required:
                     * ```java
                     * .cards()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Carousel]. */
                class Builder internal constructor() {

                    private var cards: JsonField<MutableList<Card>>? = null
                    private var width: JsonField<Width> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(carousel: Carousel) = apply {
                        cards = carousel.cards.map { it.toMutableList() }
                        width = carousel.width
                        additionalProperties = carousel.additionalProperties.toMutableMap()
                    }

                    /**
                     * Aliases: Cards. Group: Carousel. Usage: Map each item to one carousel card,
                     * in order. Show one swipeable card per item; past a channel's count (Viber
                     * 2–5), drop the last cards.
                     */
                    fun cards(cards: List<Card>) = cards(JsonField.of(cards))

                    /**
                     * Sets [Builder.cards] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.cards] with a well-typed `List<Card>` value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun cards(cards: JsonField<List<Card>>) = apply {
                        this.cards = cards.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [Card] to [cards].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addCard(card: Card) = apply {
                        cards =
                            (cards ?: JsonField.of(mutableListOf())).also {
                                checkKnown("cards", it).add(card)
                            }
                    }

                    /**
                     * Aliases: Card width. Group: Carousel. Usage: Map it to the RCS carousel card
                     * width (small 180 DP, medium 296 DP). Size the cards; drop it on every other
                     * channel.
                     */
                    fun width(width: Width) = width(JsonField.of(width))

                    /**
                     * Sets [Builder.width] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.width] with a well-typed [Width] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun width(width: JsonField<Width>) = apply { this.width = width }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Carousel].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .cards()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Carousel =
                        Carousel(
                            checkRequired("cards", cards).map { it.toImmutable() },
                            width,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws SentInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Carousel = apply {
                    if (validated) {
                        return@apply
                    }

                    cards().forEach { it.validate() }
                    width().ifPresent { it.validate() }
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
                    (cards.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                        (width.asKnown().getOrNull()?.validity() ?: 0)

                class Card
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val body: JsonField<String>,
                    private val buttons: JsonField<List<Button>>,
                    private val media: JsonField<Media>,
                    private val title: JsonField<String>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("body")
                        @ExcludeMissing
                        body: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("buttons")
                        @ExcludeMissing
                        buttons: JsonField<List<Button>> = JsonMissing.of(),
                        @JsonProperty("media")
                        @ExcludeMissing
                        media: JsonField<Media> = JsonMissing.of(),
                        @JsonProperty("title")
                        @ExcludeMissing
                        title: JsonField<String> = JsonMissing.of(),
                    ) : this(body, buttons, media, title, mutableMapOf())

                    /**
                     * Aliases: Card body. Group: Rich card. Usage: Map it to the card text (RCS
                     * description 2,000; WhatsApp card body 160; Viber content 1,000, 200
                     * recommended). Describe the card; shorten it to the channel's limit.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type
                     *   (e.g. if the server responded with an unexpected value).
                     */
                    fun body(): Optional<String> = body.getOptional("body")

                    /**
                     * Aliases: Card buttons, Card suggestions. Group: Rich card. Usage: Map each
                     * item to a card button (RCS up to 4, WhatsApp carousel up to 2). Let the
                     * recipient act on this card; past the limit, drop the last items.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type
                     *   (e.g. if the server responded with an unexpected value).
                     */
                    fun buttons(): Optional<List<Button>> = buttons.getOptional("buttons")

                    /**
                     * @throws SentInvalidDataException if the JSON field has an unexpected type
                     *   (e.g. if the server responded with an unexpected value).
                     */
                    fun media(): Optional<Media> = media.getOptional("media")

                    /**
                     * Aliases: Title, Card title. Group: Rich card. Usage: Map it to the card title
                     * (RCS 200 characters; Viber 38). Name the card; a good candidate to fold into
                     * the card text where a channel has no card title (WhatsApp).
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type
                     *   (e.g. if the server responded with an unexpected value).
                     */
                    fun title(): Optional<String> = title.getOptional("title")

                    /**
                     * Returns the raw JSON value of [body].
                     *
                     * Unlike [body], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("body") @ExcludeMissing fun _body(): JsonField<String> = body

                    /**
                     * Returns the raw JSON value of [buttons].
                     *
                     * Unlike [buttons], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("buttons")
                    @ExcludeMissing
                    fun _buttons(): JsonField<List<Button>> = buttons

                    /**
                     * Returns the raw JSON value of [media].
                     *
                     * Unlike [media], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("media") @ExcludeMissing fun _media(): JsonField<Media> = media

                    /**
                     * Returns the raw JSON value of [title].
                     *
                     * Unlike [title], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("title") @ExcludeMissing fun _title(): JsonField<String> = title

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

                        /** Returns a mutable builder for constructing an instance of [Card]. */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Card]. */
                    class Builder internal constructor() {

                        private var body: JsonField<String> = JsonMissing.of()
                        private var buttons: JsonField<MutableList<Button>>? = null
                        private var media: JsonField<Media> = JsonMissing.of()
                        private var title: JsonField<String> = JsonMissing.of()
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(card: Card) = apply {
                            body = card.body
                            buttons = card.buttons.map { it.toMutableList() }
                            media = card.media
                            title = card.title
                            additionalProperties = card.additionalProperties.toMutableMap()
                        }

                        /**
                         * Aliases: Card body. Group: Rich card. Usage: Map it to the card text (RCS
                         * description 2,000; WhatsApp card body 160; Viber content 1,000, 200
                         * recommended). Describe the card; shorten it to the channel's limit.
                         */
                        fun body(body: String) = body(JsonField.of(body))

                        /**
                         * Sets [Builder.body] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.body] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun body(body: JsonField<String>) = apply { this.body = body }

                        /**
                         * Aliases: Card buttons, Card suggestions. Group: Rich card. Usage: Map
                         * each item to a card button (RCS up to 4, WhatsApp carousel up to 2). Let
                         * the recipient act on this card; past the limit, drop the last items.
                         */
                        fun buttons(buttons: List<Button>) = buttons(JsonField.of(buttons))

                        /**
                         * Sets [Builder.buttons] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.buttons] with a well-typed
                         * `List<Button>` value instead. This method is primarily for setting the
                         * field to an undocumented or not yet supported value.
                         */
                        fun buttons(buttons: JsonField<List<Button>>) = apply {
                            this.buttons = buttons.map { it.toMutableList() }
                        }

                        /**
                         * Adds a single [Button] to [buttons].
                         *
                         * @throws IllegalStateException if the field was previously set to a
                         *   non-list.
                         */
                        fun addButton(button: Button) = apply {
                            buttons =
                                (buttons ?: JsonField.of(mutableListOf())).also {
                                    checkKnown("buttons", it).add(button)
                                }
                        }

                        fun media(media: Media) = media(JsonField.of(media))

                        /**
                         * Sets [Builder.media] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.media] with a well-typed [Media] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun media(media: JsonField<Media>) = apply { this.media = media }

                        /**
                         * Aliases: Title, Card title. Group: Rich card. Usage: Map it to the card
                         * title (RCS 200 characters; Viber 38). Name the card; a good candidate to
                         * fold into the card text where a channel has no card title (WhatsApp).
                         */
                        fun title(title: String) = title(JsonField.of(title))

                        /**
                         * Sets [Builder.title] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.title] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun title(title: JsonField<String>) = apply { this.title = title }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [Card].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         */
                        fun build(): Card =
                            Card(
                                body,
                                (buttons ?: JsonMissing.of()).map { it.toImmutable() },
                                media,
                                title,
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws SentInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Card = apply {
                        if (validated) {
                            return@apply
                        }

                        body()
                        buttons().ifPresent { it.forEach { it.validate() } }
                        media().ifPresent { it.validate() }
                        title()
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
                        (if (body.asKnown().isPresent) 1 else 0) +
                            (buttons.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                            (media.asKnown().getOrNull()?.validity() ?: 0) +
                            (if (title.asKnown().isPresent) 1 else 0)

                    class Button
                    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                    private constructor(
                        private val label: JsonField<String>,
                        private val type: JsonField<Type>,
                        private val code: JsonField<String>,
                        private val event: JsonField<Event>,
                        private val flowId: JsonField<String>,
                        private val location: JsonField<Location>,
                        private val open: JsonField<Open>,
                        private val payload: JsonField<String>,
                        private val phone: JsonField<String>,
                        private val size: JsonField<Size>,
                        private val url: JsonValue,
                        private val additionalProperties: MutableMap<String, JsonValue>,
                    ) {

                        @JsonCreator
                        private constructor(
                            @JsonProperty("label")
                            @ExcludeMissing
                            label: JsonField<String> = JsonMissing.of(),
                            @JsonProperty("type")
                            @ExcludeMissing
                            type: JsonField<Type> = JsonMissing.of(),
                            @JsonProperty("code")
                            @ExcludeMissing
                            code: JsonField<String> = JsonMissing.of(),
                            @JsonProperty("event")
                            @ExcludeMissing
                            event: JsonField<Event> = JsonMissing.of(),
                            @JsonProperty("flowId")
                            @ExcludeMissing
                            flowId: JsonField<String> = JsonMissing.of(),
                            @JsonProperty("location")
                            @ExcludeMissing
                            location: JsonField<Location> = JsonMissing.of(),
                            @JsonProperty("open")
                            @ExcludeMissing
                            open: JsonField<Open> = JsonMissing.of(),
                            @JsonProperty("payload")
                            @ExcludeMissing
                            payload: JsonField<String> = JsonMissing.of(),
                            @JsonProperty("phone")
                            @ExcludeMissing
                            phone: JsonField<String> = JsonMissing.of(),
                            @JsonProperty("size")
                            @ExcludeMissing
                            size: JsonField<Size> = JsonMissing.of(),
                            @JsonProperty("url") @ExcludeMissing url: JsonValue = JsonMissing.of(),
                        ) : this(
                            label,
                            type,
                            code,
                            event,
                            flowId,
                            location,
                            open,
                            payload,
                            phone,
                            size,
                            url,
                            mutableMapOf(),
                        )

                        /**
                         * Aliases: Button label. Group: Buttons and suggested replies. Usage: Map
                         * it to the button's text. Name the action; never remove it, and shorten it
                         * to the channel's limit (25 on WhatsApp and RCS, 30 on Viber).
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   or is unexpectedly missing or null (e.g. if the server responded with
                         *   an unexpected value).
                         */
                        fun label(): String = label.getRequired("label")

                        /**
                         * Aliases: Quick reply, Suggested reply, Callback (reply); URL button, Open
                         * URL, Mini App, Web app (url); Phone number, Dial (call); Copy code,
                         * Copy-text, Coupon code (copyCode); Share location, Request location
                         * (shareLocation); View location (viewLocation); Create calendar event
                         * (calendar); WhatsApp Flow (flow). Group: Buttons and suggested replies.
                         * Usage: Read it to pick the channel's button kind. Do the right thing on
                         * tap; drop the button where a channel lacks the kind.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   or is unexpectedly missing or null (e.g. if the server responded with
                         *   an unexpected value).
                         */
                        fun type(): Type = type.getRequired("type")

                        /**
                         * Aliases: Code. Group: Buttons and suggested replies. Usage: Map it to the
                         * code a copyCode button copies (WhatsApp up to 20 characters). Put the
                         * code on the clipboard; required for copyCode.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   (e.g. if the server responded with an unexpected value).
                         */
                        fun code(): Optional<String> = code.getOptional("code")

                        /**
                         * Aliases: Calendar event. Group: Buttons and suggested replies. Usage: Map
                         * it to the event an RCS create-calendar-event action adds. Save the event
                         * to the recipient's calendar; required for calendar.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   (e.g. if the server responded with an unexpected value).
                         */
                        fun event(): Optional<Event> = event.getOptional("event")

                        /**
                         * Aliases: Flow ID. Group: Buttons and suggested replies. Usage: Map it to
                         * the flow_id of a WhatsApp FLOW button: the id WhatsApp Manager shows for
                         * a Flow published on the WhatsApp account that sends the template. Open
                         * the Flow; required for flow. Only WhatsApp shows a flow button; drop it
                         * on every other channel.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   (e.g. if the server responded with an unexpected value).
                         */
                        fun flowId(): Optional<String> = flowId.getOptional("flowId")

                        /**
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   (e.g. if the server responded with an unexpected value).
                         */
                        fun location(): Optional<Location> = location.getOptional("location")

                        /**
                         * Aliases: Webview (webview). Group: Buttons and suggested replies. Usage:
                         * Map it to the RCS browser or webview choice, or a Telegram Mini App for
                         * webview. Open the page in a browser or inside the chat; where a channel
                         * opens a browser only, a good candidate to remove.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   (e.g. if the server responded with an unexpected value).
                         */
                        fun open(): Optional<Open> = open.getOptional("open")

                        /**
                         * Aliases: Postback data, Callback data. Group: Buttons and suggested
                         * replies. Usage: Send it back when a reply button is tapped (RCS up to
                         * 2,048 characters; Telegram 1–64 bytes). Tell the replies apart; where a
                         * channel sends back the label only, a good candidate to remove.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   (e.g. if the server responded with an unexpected value).
                         */
                        fun payload(): Optional<String> = payload.getOptional("payload")

                        /**
                         * Aliases: Number. Group: Buttons and suggested replies. Usage: Map it to
                         * the number a call button dials (WhatsApp 20 characters). Start a phone
                         * call; required for call.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   (e.g. if the server responded with an unexpected value).
                         */
                        fun phone(): Optional<String> = phone.getOptional("phone")

                        /**
                         * Aliases: Webview mode. Group: Buttons and suggested replies. Usage: Map
                         * it to the RCS webview mode. Size the in-chat page; drop it on every other
                         * channel.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   (e.g. if the server responded with an unexpected value).
                         */
                        fun size(): Optional<Size> = size.getOptional("size")

                        /**
                         * Aliases: none. Group: Buttons and suggested replies. Usage: Map it to the
                         * address a url button opens (WhatsApp up to 2,000 characters with 1
                         * variable at the end; Viber 1,000). Open the page; required for url.
                         *
                         * This arbitrary value can be deserialized into a custom type using the
                         * `convert` method:
                         * ```java
                         * MyClass myObject = button.url().convert(MyClass.class);
                         * ```
                         */
                        @JsonProperty("url") @ExcludeMissing fun _url(): JsonValue = url

                        /**
                         * Returns the raw JSON value of [label].
                         *
                         * Unlike [label], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("label")
                        @ExcludeMissing
                        fun _label(): JsonField<String> = label

                        /**
                         * Returns the raw JSON value of [type].
                         *
                         * Unlike [type], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

                        /**
                         * Returns the raw JSON value of [code].
                         *
                         * Unlike [code], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("code") @ExcludeMissing fun _code(): JsonField<String> = code

                        /**
                         * Returns the raw JSON value of [event].
                         *
                         * Unlike [event], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("event")
                        @ExcludeMissing
                        fun _event(): JsonField<Event> = event

                        /**
                         * Returns the raw JSON value of [flowId].
                         *
                         * Unlike [flowId], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("flowId")
                        @ExcludeMissing
                        fun _flowId(): JsonField<String> = flowId

                        /**
                         * Returns the raw JSON value of [location].
                         *
                         * Unlike [location], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("location")
                        @ExcludeMissing
                        fun _location(): JsonField<Location> = location

                        /**
                         * Returns the raw JSON value of [open].
                         *
                         * Unlike [open], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("open") @ExcludeMissing fun _open(): JsonField<Open> = open

                        /**
                         * Returns the raw JSON value of [payload].
                         *
                         * Unlike [payload], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("payload")
                        @ExcludeMissing
                        fun _payload(): JsonField<String> = payload

                        /**
                         * Returns the raw JSON value of [phone].
                         *
                         * Unlike [phone], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("phone")
                        @ExcludeMissing
                        fun _phone(): JsonField<String> = phone

                        /**
                         * Returns the raw JSON value of [size].
                         *
                         * Unlike [size], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("size") @ExcludeMissing fun _size(): JsonField<Size> = size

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
                             * Returns a mutable builder for constructing an instance of [Button].
                             *
                             * The following fields are required:
                             * ```java
                             * .label()
                             * .type()
                             * ```
                             */
                            @JvmStatic fun builder() = Builder()
                        }

                        /** A builder for [Button]. */
                        class Builder internal constructor() {

                            private var label: JsonField<String>? = null
                            private var type: JsonField<Type>? = null
                            private var code: JsonField<String> = JsonMissing.of()
                            private var event: JsonField<Event> = JsonMissing.of()
                            private var flowId: JsonField<String> = JsonMissing.of()
                            private var location: JsonField<Location> = JsonMissing.of()
                            private var open: JsonField<Open> = JsonMissing.of()
                            private var payload: JsonField<String> = JsonMissing.of()
                            private var phone: JsonField<String> = JsonMissing.of()
                            private var size: JsonField<Size> = JsonMissing.of()
                            private var url: JsonValue = JsonMissing.of()
                            private var additionalProperties: MutableMap<String, JsonValue> =
                                mutableMapOf()

                            @JvmSynthetic
                            internal fun from(button: Button) = apply {
                                label = button.label
                                type = button.type
                                code = button.code
                                event = button.event
                                flowId = button.flowId
                                location = button.location
                                open = button.open
                                payload = button.payload
                                phone = button.phone
                                size = button.size
                                url = button.url
                                additionalProperties = button.additionalProperties.toMutableMap()
                            }

                            /**
                             * Aliases: Button label. Group: Buttons and suggested replies. Usage:
                             * Map it to the button's text. Name the action; never remove it, and
                             * shorten it to the channel's limit (25 on WhatsApp and RCS, 30 on
                             * Viber).
                             */
                            fun label(label: String) = label(JsonField.of(label))

                            /**
                             * Sets [Builder.label] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.label] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun label(label: JsonField<String>) = apply { this.label = label }

                            /**
                             * Aliases: Quick reply, Suggested reply, Callback (reply); URL button,
                             * Open URL, Mini App, Web app (url); Phone number, Dial (call); Copy
                             * code, Copy-text, Coupon code (copyCode); Share location, Request
                             * location (shareLocation); View location (viewLocation); Create
                             * calendar event (calendar); WhatsApp Flow (flow). Group: Buttons and
                             * suggested replies. Usage: Read it to pick the channel's button kind.
                             * Do the right thing on tap; drop the button where a channel lacks the
                             * kind.
                             */
                            fun type(type: Type) = type(JsonField.of(type))

                            /**
                             * Sets [Builder.type] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.type] with a well-typed [Type] value
                             * instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun type(type: JsonField<Type>) = apply { this.type = type }

                            /**
                             * Aliases: Code. Group: Buttons and suggested replies. Usage: Map it to
                             * the code a copyCode button copies (WhatsApp up to 20 characters). Put
                             * the code on the clipboard; required for copyCode.
                             */
                            fun code(code: String) = code(JsonField.of(code))

                            /**
                             * Sets [Builder.code] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.code] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun code(code: JsonField<String>) = apply { this.code = code }

                            /**
                             * Aliases: Calendar event. Group: Buttons and suggested replies. Usage:
                             * Map it to the event an RCS create-calendar-event action adds. Save
                             * the event to the recipient's calendar; required for calendar.
                             */
                            fun event(event: Event) = event(JsonField.of(event))

                            /**
                             * Sets [Builder.event] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.event] with a well-typed [Event]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun event(event: JsonField<Event>) = apply { this.event = event }

                            /**
                             * Aliases: Flow ID. Group: Buttons and suggested replies. Usage: Map it
                             * to the flow_id of a WhatsApp FLOW button: the id WhatsApp Manager
                             * shows for a Flow published on the WhatsApp account that sends the
                             * template. Open the Flow; required for flow. Only WhatsApp shows a
                             * flow button; drop it on every other channel.
                             */
                            fun flowId(flowId: String) = flowId(JsonField.of(flowId))

                            /**
                             * Sets [Builder.flowId] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.flowId] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun flowId(flowId: JsonField<String>) = apply { this.flowId = flowId }

                            fun location(location: Location) = location(JsonField.of(location))

                            /**
                             * Sets [Builder.location] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.location] with a well-typed
                             * [Location] value instead. This method is primarily for setting the
                             * field to an undocumented or not yet supported value.
                             */
                            fun location(location: JsonField<Location>) = apply {
                                this.location = location
                            }

                            /**
                             * Aliases: Webview (webview). Group: Buttons and suggested replies.
                             * Usage: Map it to the RCS browser or webview choice, or a Telegram
                             * Mini App for webview. Open the page in a browser or inside the chat;
                             * where a channel opens a browser only, a good candidate to remove.
                             */
                            fun open(open: Open) = open(JsonField.of(open))

                            /**
                             * Sets [Builder.open] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.open] with a well-typed [Open] value
                             * instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun open(open: JsonField<Open>) = apply { this.open = open }

                            /**
                             * Aliases: Postback data, Callback data. Group: Buttons and suggested
                             * replies. Usage: Send it back when a reply button is tapped (RCS up to
                             * 2,048 characters; Telegram 1–64 bytes). Tell the replies apart; where
                             * a channel sends back the label only, a good candidate to remove.
                             */
                            fun payload(payload: String) = payload(JsonField.of(payload))

                            /**
                             * Sets [Builder.payload] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.payload] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun payload(payload: JsonField<String>) = apply {
                                this.payload = payload
                            }

                            /**
                             * Aliases: Number. Group: Buttons and suggested replies. Usage: Map it
                             * to the number a call button dials (WhatsApp 20 characters). Start a
                             * phone call; required for call.
                             */
                            fun phone(phone: String) = phone(JsonField.of(phone))

                            /**
                             * Sets [Builder.phone] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.phone] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun phone(phone: JsonField<String>) = apply { this.phone = phone }

                            /**
                             * Aliases: Webview mode. Group: Buttons and suggested replies. Usage:
                             * Map it to the RCS webview mode. Size the in-chat page; drop it on
                             * every other channel.
                             */
                            fun size(size: Size) = size(JsonField.of(size))

                            /**
                             * Sets [Builder.size] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.size] with a well-typed [Size] value
                             * instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun size(size: JsonField<Size>) = apply { this.size = size }

                            /**
                             * Aliases: none. Group: Buttons and suggested replies. Usage: Map it to
                             * the address a url button opens (WhatsApp up to 2,000 characters with
                             * 1 variable at the end; Viber 1,000). Open the page; required for url.
                             */
                            fun url(url: JsonValue) = apply { this.url = url }

                            fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                                apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                additionalProperties.put(key, value)
                            }

                            fun putAllAdditionalProperties(
                                additionalProperties: Map<String, JsonValue>
                            ) = apply { this.additionalProperties.putAll(additionalProperties) }

                            fun removeAdditionalProperty(key: String) = apply {
                                additionalProperties.remove(key)
                            }

                            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                keys.forEach(::removeAdditionalProperty)
                            }

                            /**
                             * Returns an immutable instance of [Button].
                             *
                             * Further updates to this [Builder] will not mutate the returned
                             * instance.
                             *
                             * The following fields are required:
                             * ```java
                             * .label()
                             * .type()
                             * ```
                             *
                             * @throws IllegalStateException if any required field is unset.
                             */
                            fun build(): Button =
                                Button(
                                    checkRequired("label", label),
                                    checkRequired("type", type),
                                    code,
                                    event,
                                    flowId,
                                    location,
                                    open,
                                    payload,
                                    phone,
                                    size,
                                    url,
                                    additionalProperties.toMutableMap(),
                                )
                        }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws SentInvalidDataException if any value type in this object doesn't
                         *   match its expected type.
                         */
                        fun validate(): Button = apply {
                            if (validated) {
                                return@apply
                            }

                            label()
                            type().validate()
                            code()
                            event().ifPresent { it.validate() }
                            flowId()
                            location().ifPresent { it.validate() }
                            open().ifPresent { it.validate() }
                            payload()
                            phone()
                            size().ifPresent { it.validate() }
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int =
                            (if (label.asKnown().isPresent) 1 else 0) +
                                (type.asKnown().getOrNull()?.validity() ?: 0) +
                                (if (code.asKnown().isPresent) 1 else 0) +
                                (event.asKnown().getOrNull()?.validity() ?: 0) +
                                (if (flowId.asKnown().isPresent) 1 else 0) +
                                (location.asKnown().getOrNull()?.validity() ?: 0) +
                                (open.asKnown().getOrNull()?.validity() ?: 0) +
                                (if (payload.asKnown().isPresent) 1 else 0) +
                                (if (phone.asKnown().isPresent) 1 else 0) +
                                (size.asKnown().getOrNull()?.validity() ?: 0)

                        /**
                         * Aliases: Quick reply, Suggested reply, Callback (reply); URL button, Open
                         * URL, Mini App, Web app (url); Phone number, Dial (call); Copy code,
                         * Copy-text, Coupon code (copyCode); Share location, Request location
                         * (shareLocation); View location (viewLocation); Create calendar event
                         * (calendar); WhatsApp Flow (flow). Group: Buttons and suggested replies.
                         * Usage: Read it to pick the channel's button kind. Do the right thing on
                         * tap; drop the button where a channel lacks the kind.
                         */
                        class Type
                        @JsonCreator
                        private constructor(private val value: JsonField<String>) : Enum {

                            /**
                             * Returns this class instance's raw value.
                             *
                             * This is usually only useful if this instance was deserialized from
                             * data that doesn't match any known member, and you want to know that
                             * value. For example, if the SDK is on an older version than the API,
                             * then the API may respond with new members that the SDK is unaware of.
                             */
                            @com.fasterxml.jackson.annotation.JsonValue
                            fun _value(): JsonField<String> = value

                            companion object {

                                @JvmField val REPLY = of("reply")

                                @JvmField val URL = of("url")

                                @JvmField val CALL = of("call")

                                @JvmField val COPY_CODE = of("copyCode")

                                @JvmField val SHARE_LOCATION = of("shareLocation")

                                @JvmField val VIEW_LOCATION = of("viewLocation")

                                @JvmField val CALENDAR = of("calendar")

                                @JvmField val FLOW = of("flow")

                                @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                            }

                            /** An enum containing [Type]'s known values. */
                            enum class Known {
                                REPLY,
                                URL,
                                CALL,
                                COPY_CODE,
                                SHARE_LOCATION,
                                VIEW_LOCATION,
                                CALENDAR,
                                FLOW,
                            }

                            /**
                             * An enum containing [Type]'s known values, as well as an [_UNKNOWN]
                             * member.
                             *
                             * An instance of [Type] can contain an unknown value in a couple of
                             * cases:
                             * - It was deserialized from data that doesn't match any known member.
                             *   For example, if the SDK is on an older version than the API, then
                             *   the API may respond with new members that the SDK is unaware of.
                             * - It was constructed with an arbitrary value using the [of] method.
                             */
                            enum class Value {
                                REPLY,
                                URL,
                                CALL,
                                COPY_CODE,
                                SHARE_LOCATION,
                                VIEW_LOCATION,
                                CALENDAR,
                                FLOW,
                                /**
                                 * An enum member indicating that [Type] was instantiated with an
                                 * unknown value.
                                 */
                                _UNKNOWN,
                            }

                            /**
                             * Returns an enum member corresponding to this class instance's value,
                             * or [Value._UNKNOWN] if the class was instantiated with an unknown
                             * value.
                             *
                             * Use the [known] method instead if you're certain the value is always
                             * known or if you want to throw for the unknown case.
                             */
                            fun value(): Value =
                                when (this) {
                                    REPLY -> Value.REPLY
                                    URL -> Value.URL
                                    CALL -> Value.CALL
                                    COPY_CODE -> Value.COPY_CODE
                                    SHARE_LOCATION -> Value.SHARE_LOCATION
                                    VIEW_LOCATION -> Value.VIEW_LOCATION
                                    CALENDAR -> Value.CALENDAR
                                    FLOW -> Value.FLOW
                                    else -> Value._UNKNOWN
                                }

                            /**
                             * Returns an enum member corresponding to this class instance's value.
                             *
                             * Use the [value] method instead if you're uncertain the value is
                             * always known and don't want to throw for the unknown case.
                             *
                             * @throws SentInvalidDataException if this class instance's value is a
                             *   not a known member.
                             */
                            fun known(): Known =
                                when (this) {
                                    REPLY -> Known.REPLY
                                    URL -> Known.URL
                                    CALL -> Known.CALL
                                    COPY_CODE -> Known.COPY_CODE
                                    SHARE_LOCATION -> Known.SHARE_LOCATION
                                    VIEW_LOCATION -> Known.VIEW_LOCATION
                                    CALENDAR -> Known.CALENDAR
                                    FLOW -> Known.FLOW
                                    else -> throw SentInvalidDataException("Unknown Type: $value")
                                }

                            /**
                             * Returns this class instance's primitive wire representation.
                             *
                             * This differs from the [toString] method because that method is
                             * primarily for debugging and generally doesn't throw.
                             *
                             * @throws SentInvalidDataException if this class instance's value does
                             *   not have the expected primitive type.
                             */
                            fun asString(): String =
                                _value().asString().orElseThrow {
                                    SentInvalidDataException("Value is not a String")
                                }

                            private var validated: Boolean = false

                            /**
                             * Validates that the types of all values in this object match their
                             * expected types recursively.
                             *
                             * This method is _not_ forwards compatible with new types from the API
                             * for existing fields.
                             *
                             * @throws SentInvalidDataException if any value type in this object
                             *   doesn't match its expected type.
                             */
                            fun validate(): Type = apply {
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
                             * Returns a score indicating how many valid values are contained in
                             * this object recursively.
                             *
                             * Used for best match union deserialization.
                             */
                            @JvmSynthetic
                            internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                            override fun equals(other: Any?): Boolean {
                                if (this === other) {
                                    return true
                                }

                                return other is Type && value == other.value
                            }

                            override fun hashCode() = value.hashCode()

                            override fun toString() = value.toString()
                        }

                        /**
                         * Aliases: Calendar event. Group: Buttons and suggested replies. Usage: Map
                         * it to the event an RCS create-calendar-event action adds. Save the event
                         * to the recipient's calendar; required for calendar.
                         */
                        class Event
                        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                        private constructor(
                            private val end: JsonField<OffsetDateTime>,
                            private val start: JsonField<OffsetDateTime>,
                            private val title: JsonField<String>,
                            private val body: JsonField<String>,
                            private val additionalProperties: MutableMap<String, JsonValue>,
                        ) {

                            @JsonCreator
                            private constructor(
                                @JsonProperty("end")
                                @ExcludeMissing
                                end: JsonField<OffsetDateTime> = JsonMissing.of(),
                                @JsonProperty("start")
                                @ExcludeMissing
                                start: JsonField<OffsetDateTime> = JsonMissing.of(),
                                @JsonProperty("title")
                                @ExcludeMissing
                                title: JsonField<String> = JsonMissing.of(),
                                @JsonProperty("body")
                                @ExcludeMissing
                                body: JsonField<String> = JsonMissing.of(),
                            ) : this(end, start, title, body, mutableMapOf())

                            /**
                             * Aliases: none. Group: Buttons and suggested replies. Usage: Map it to
                             * the event's end time. Place the event in the calendar; never remove
                             * it.
                             *
                             * @throws SentInvalidDataException if the JSON field has an unexpected
                             *   type or is unexpectedly missing or null (e.g. if the server
                             *   responded with an unexpected value).
                             */
                            fun end(): OffsetDateTime = end.getRequired("end")

                            /**
                             * Aliases: none. Group: Buttons and suggested replies. Usage: Map it to
                             * the event's start time. Place the event in the calendar; never remove
                             * it.
                             *
                             * @throws SentInvalidDataException if the JSON field has an unexpected
                             *   type or is unexpectedly missing or null (e.g. if the server
                             *   responded with an unexpected value).
                             */
                            fun start(): OffsetDateTime = start.getRequired("start")

                            /**
                             * Aliases: Event title. Group: Buttons and suggested replies. Usage:
                             * Map it to the event title (RCS up to 100 characters). Name the event;
                             * never remove it.
                             *
                             * @throws SentInvalidDataException if the JSON field has an unexpected
                             *   type or is unexpectedly missing or null (e.g. if the server
                             *   responded with an unexpected value).
                             */
                            fun title(): String = title.getRequired("title")

                            /**
                             * Aliases: Event description. Group: Buttons and suggested replies.
                             * Usage: Map it to the event description (RCS up to 500 characters).
                             * Describe the event; a good candidate to remove when space is short.
                             *
                             * @throws SentInvalidDataException if the JSON field has an unexpected
                             *   type (e.g. if the server responded with an unexpected value).
                             */
                            fun body(): Optional<String> = body.getOptional("body")

                            /**
                             * Returns the raw JSON value of [end].
                             *
                             * Unlike [end], this method doesn't throw if the JSON field has an
                             * unexpected type.
                             */
                            @JsonProperty("end")
                            @ExcludeMissing
                            fun _end(): JsonField<OffsetDateTime> = end

                            /**
                             * Returns the raw JSON value of [start].
                             *
                             * Unlike [start], this method doesn't throw if the JSON field has an
                             * unexpected type.
                             */
                            @JsonProperty("start")
                            @ExcludeMissing
                            fun _start(): JsonField<OffsetDateTime> = start

                            /**
                             * Returns the raw JSON value of [title].
                             *
                             * Unlike [title], this method doesn't throw if the JSON field has an
                             * unexpected type.
                             */
                            @JsonProperty("title")
                            @ExcludeMissing
                            fun _title(): JsonField<String> = title

                            /**
                             * Returns the raw JSON value of [body].
                             *
                             * Unlike [body], this method doesn't throw if the JSON field has an
                             * unexpected type.
                             */
                            @JsonProperty("body")
                            @ExcludeMissing
                            fun _body(): JsonField<String> = body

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
                                 * Returns a mutable builder for constructing an instance of
                                 * [Event].
                                 *
                                 * The following fields are required:
                                 * ```java
                                 * .end()
                                 * .start()
                                 * .title()
                                 * ```
                                 */
                                @JvmStatic fun builder() = Builder()
                            }

                            /** A builder for [Event]. */
                            class Builder internal constructor() {

                                private var end: JsonField<OffsetDateTime>? = null
                                private var start: JsonField<OffsetDateTime>? = null
                                private var title: JsonField<String>? = null
                                private var body: JsonField<String> = JsonMissing.of()
                                private var additionalProperties: MutableMap<String, JsonValue> =
                                    mutableMapOf()

                                @JvmSynthetic
                                internal fun from(event: Event) = apply {
                                    end = event.end
                                    start = event.start
                                    title = event.title
                                    body = event.body
                                    additionalProperties = event.additionalProperties.toMutableMap()
                                }

                                /**
                                 * Aliases: none. Group: Buttons and suggested replies. Usage: Map
                                 * it to the event's end time. Place the event in the calendar;
                                 * never remove it.
                                 */
                                fun end(end: OffsetDateTime) = end(JsonField.of(end))

                                /**
                                 * Sets [Builder.end] to an arbitrary JSON value.
                                 *
                                 * You should usually call [Builder.end] with a well-typed
                                 * [OffsetDateTime] value instead. This method is primarily for
                                 * setting the field to an undocumented or not yet supported value.
                                 */
                                fun end(end: JsonField<OffsetDateTime>) = apply { this.end = end }

                                /**
                                 * Aliases: none. Group: Buttons and suggested replies. Usage: Map
                                 * it to the event's start time. Place the event in the calendar;
                                 * never remove it.
                                 */
                                fun start(start: OffsetDateTime) = start(JsonField.of(start))

                                /**
                                 * Sets [Builder.start] to an arbitrary JSON value.
                                 *
                                 * You should usually call [Builder.start] with a well-typed
                                 * [OffsetDateTime] value instead. This method is primarily for
                                 * setting the field to an undocumented or not yet supported value.
                                 */
                                fun start(start: JsonField<OffsetDateTime>) = apply {
                                    this.start = start
                                }

                                /**
                                 * Aliases: Event title. Group: Buttons and suggested replies.
                                 * Usage: Map it to the event title (RCS up to 100 characters). Name
                                 * the event; never remove it.
                                 */
                                fun title(title: String) = title(JsonField.of(title))

                                /**
                                 * Sets [Builder.title] to an arbitrary JSON value.
                                 *
                                 * You should usually call [Builder.title] with a well-typed
                                 * [String] value instead. This method is primarily for setting the
                                 * field to an undocumented or not yet supported value.
                                 */
                                fun title(title: JsonField<String>) = apply { this.title = title }

                                /**
                                 * Aliases: Event description. Group: Buttons and suggested replies.
                                 * Usage: Map it to the event description (RCS up to 500
                                 * characters). Describe the event; a good candidate to remove when
                                 * space is short.
                                 */
                                fun body(body: String) = body(JsonField.of(body))

                                /**
                                 * Sets [Builder.body] to an arbitrary JSON value.
                                 *
                                 * You should usually call [Builder.body] with a well-typed [String]
                                 * value instead. This method is primarily for setting the field to
                                 * an undocumented or not yet supported value.
                                 */
                                fun body(body: JsonField<String>) = apply { this.body = body }

                                fun additionalProperties(
                                    additionalProperties: Map<String, JsonValue>
                                ) = apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                    additionalProperties.put(key, value)
                                }

                                fun putAllAdditionalProperties(
                                    additionalProperties: Map<String, JsonValue>
                                ) = apply { this.additionalProperties.putAll(additionalProperties) }

                                fun removeAdditionalProperty(key: String) = apply {
                                    additionalProperties.remove(key)
                                }

                                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                    keys.forEach(::removeAdditionalProperty)
                                }

                                /**
                                 * Returns an immutable instance of [Event].
                                 *
                                 * Further updates to this [Builder] will not mutate the returned
                                 * instance.
                                 *
                                 * The following fields are required:
                                 * ```java
                                 * .end()
                                 * .start()
                                 * .title()
                                 * ```
                                 *
                                 * @throws IllegalStateException if any required field is unset.
                                 */
                                fun build(): Event =
                                    Event(
                                        checkRequired("end", end),
                                        checkRequired("start", start),
                                        checkRequired("title", title),
                                        body,
                                        additionalProperties.toMutableMap(),
                                    )
                            }

                            private var validated: Boolean = false

                            /**
                             * Validates that the types of all values in this object match their
                             * expected types recursively.
                             *
                             * This method is _not_ forwards compatible with new types from the API
                             * for existing fields.
                             *
                             * @throws SentInvalidDataException if any value type in this object
                             *   doesn't match its expected type.
                             */
                            fun validate(): Event = apply {
                                if (validated) {
                                    return@apply
                                }

                                end()
                                start()
                                title()
                                body()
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
                             * Returns a score indicating how many valid values are contained in
                             * this object recursively.
                             *
                             * Used for best match union deserialization.
                             */
                            @JvmSynthetic
                            internal fun validity(): Int =
                                (if (end.asKnown().isPresent) 1 else 0) +
                                    (if (start.asKnown().isPresent) 1 else 0) +
                                    (if (title.asKnown().isPresent) 1 else 0) +
                                    (if (body.asKnown().isPresent) 1 else 0)

                            override fun equals(other: Any?): Boolean {
                                if (this === other) {
                                    return true
                                }

                                return other is Event &&
                                    end == other.end &&
                                    start == other.start &&
                                    title == other.title &&
                                    body == other.body &&
                                    additionalProperties == other.additionalProperties
                            }

                            private val hashCode: Int by lazy {
                                Objects.hash(end, start, title, body, additionalProperties)
                            }

                            override fun hashCode(): Int = hashCode

                            override fun toString() =
                                "Event{end=$end, start=$start, title=$title, body=$body, additionalProperties=$additionalProperties}"
                        }

                        class Location
                        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                        private constructor(
                            private val latitude: JsonField<Latitude>,
                            private val longitude: JsonField<Longitude>,
                            private val address: JsonField<String>,
                            private val name: JsonField<String>,
                            private val additionalProperties: MutableMap<String, JsonValue>,
                        ) {

                            @JsonCreator
                            private constructor(
                                @JsonProperty("latitude")
                                @ExcludeMissing
                                latitude: JsonField<Latitude> = JsonMissing.of(),
                                @JsonProperty("longitude")
                                @ExcludeMissing
                                longitude: JsonField<Longitude> = JsonMissing.of(),
                                @JsonProperty("address")
                                @ExcludeMissing
                                address: JsonField<String> = JsonMissing.of(),
                                @JsonProperty("name")
                                @ExcludeMissing
                                name: JsonField<String> = JsonMissing.of(),
                            ) : this(latitude, longitude, address, name, mutableMapOf())

                            /**
                             * Aliases: none. Group: Location and contact. Usage: Map it to the
                             * location's latitude. Place the pin; never remove it. May be a
                             * variable ({{name}}) filled with a number per send.
                             *
                             * @throws SentInvalidDataException if the JSON field has an unexpected
                             *   type or is unexpectedly missing or null (e.g. if the server
                             *   responded with an unexpected value).
                             */
                            fun latitude(): Latitude = latitude.getRequired("latitude")

                            /**
                             * Aliases: none. Group: Location and contact. Usage: Map it to the
                             * location's longitude. Place the pin; never remove it. May be a
                             * variable ({{name}}) filled with a number per send.
                             *
                             * @throws SentInvalidDataException if the JSON field has an unexpected
                             *   type or is unexpectedly missing or null (e.g. if the server
                             *   responded with an unexpected value).
                             */
                            fun longitude(): Longitude = longitude.getRequired("longitude")

                            /**
                             * Aliases: Venue address. Group: Location and contact. Usage: Map it to
                             * the place's address (a Telegram venue's address). Describe where the
                             * place is; drop it where a channel shows the pin only.
                             *
                             * @throws SentInvalidDataException if the JSON field has an unexpected
                             *   type (e.g. if the server responded with an unexpected value).
                             */
                            fun address(): Optional<String> = address.getOptional("address")

                            /**
                             * Aliases: Place name, Venue title. Group: Location and contact. Usage:
                             * Map it to the place's name (a Telegram venue's title). Name the
                             * place; drop it where a channel shows the pin only.
                             *
                             * @throws SentInvalidDataException if the JSON field has an unexpected
                             *   type (e.g. if the server responded with an unexpected value).
                             */
                            fun name(): Optional<String> = name.getOptional("name")

                            /**
                             * Returns the raw JSON value of [latitude].
                             *
                             * Unlike [latitude], this method doesn't throw if the JSON field has an
                             * unexpected type.
                             */
                            @JsonProperty("latitude")
                            @ExcludeMissing
                            fun _latitude(): JsonField<Latitude> = latitude

                            /**
                             * Returns the raw JSON value of [longitude].
                             *
                             * Unlike [longitude], this method doesn't throw if the JSON field has
                             * an unexpected type.
                             */
                            @JsonProperty("longitude")
                            @ExcludeMissing
                            fun _longitude(): JsonField<Longitude> = longitude

                            /**
                             * Returns the raw JSON value of [address].
                             *
                             * Unlike [address], this method doesn't throw if the JSON field has an
                             * unexpected type.
                             */
                            @JsonProperty("address")
                            @ExcludeMissing
                            fun _address(): JsonField<String> = address

                            /**
                             * Returns the raw JSON value of [name].
                             *
                             * Unlike [name], this method doesn't throw if the JSON field has an
                             * unexpected type.
                             */
                            @JsonProperty("name")
                            @ExcludeMissing
                            fun _name(): JsonField<String> = name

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
                                 * Returns a mutable builder for constructing an instance of
                                 * [Location].
                                 *
                                 * The following fields are required:
                                 * ```java
                                 * .latitude()
                                 * .longitude()
                                 * ```
                                 */
                                @JvmStatic fun builder() = Builder()
                            }

                            /** A builder for [Location]. */
                            class Builder internal constructor() {

                                private var latitude: JsonField<Latitude>? = null
                                private var longitude: JsonField<Longitude>? = null
                                private var address: JsonField<String> = JsonMissing.of()
                                private var name: JsonField<String> = JsonMissing.of()
                                private var additionalProperties: MutableMap<String, JsonValue> =
                                    mutableMapOf()

                                @JvmSynthetic
                                internal fun from(location: Location) = apply {
                                    latitude = location.latitude
                                    longitude = location.longitude
                                    address = location.address
                                    name = location.name
                                    additionalProperties =
                                        location.additionalProperties.toMutableMap()
                                }

                                /**
                                 * Aliases: none. Group: Location and contact. Usage: Map it to the
                                 * location's latitude. Place the pin; never remove it. May be a
                                 * variable ({{name}}) filled with a number per send.
                                 */
                                fun latitude(latitude: Latitude) = latitude(JsonField.of(latitude))

                                /**
                                 * Sets [Builder.latitude] to an arbitrary JSON value.
                                 *
                                 * You should usually call [Builder.latitude] with a well-typed
                                 * [Latitude] value instead. This method is primarily for setting
                                 * the field to an undocumented or not yet supported value.
                                 */
                                fun latitude(latitude: JsonField<Latitude>) = apply {
                                    this.latitude = latitude
                                }

                                /**
                                 * Alias for calling [latitude] with `Latitude.ofNumber(number)`.
                                 */
                                fun latitude(number: Double) = latitude(Latitude.ofNumber(number))

                                /**
                                 * Alias for calling [latitude] with `Latitude.ofString(string)`.
                                 */
                                fun latitude(string: String) = latitude(Latitude.ofString(string))

                                /**
                                 * Aliases: none. Group: Location and contact. Usage: Map it to the
                                 * location's longitude. Place the pin; never remove it. May be a
                                 * variable ({{name}}) filled with a number per send.
                                 */
                                fun longitude(longitude: Longitude) =
                                    longitude(JsonField.of(longitude))

                                /**
                                 * Sets [Builder.longitude] to an arbitrary JSON value.
                                 *
                                 * You should usually call [Builder.longitude] with a well-typed
                                 * [Longitude] value instead. This method is primarily for setting
                                 * the field to an undocumented or not yet supported value.
                                 */
                                fun longitude(longitude: JsonField<Longitude>) = apply {
                                    this.longitude = longitude
                                }

                                /**
                                 * Alias for calling [longitude] with `Longitude.ofNumber(number)`.
                                 */
                                fun longitude(number: Double) =
                                    longitude(Longitude.ofNumber(number))

                                /**
                                 * Alias for calling [longitude] with `Longitude.ofString(string)`.
                                 */
                                fun longitude(string: String) =
                                    longitude(Longitude.ofString(string))

                                /**
                                 * Aliases: Venue address. Group: Location and contact. Usage: Map
                                 * it to the place's address (a Telegram venue's address). Describe
                                 * where the place is; drop it where a channel shows the pin only.
                                 */
                                fun address(address: String) = address(JsonField.of(address))

                                /**
                                 * Sets [Builder.address] to an arbitrary JSON value.
                                 *
                                 * You should usually call [Builder.address] with a well-typed
                                 * [String] value instead. This method is primarily for setting the
                                 * field to an undocumented or not yet supported value.
                                 */
                                fun address(address: JsonField<String>) = apply {
                                    this.address = address
                                }

                                /**
                                 * Aliases: Place name, Venue title. Group: Location and contact.
                                 * Usage: Map it to the place's name (a Telegram venue's title).
                                 * Name the place; drop it where a channel shows the pin only.
                                 */
                                fun name(name: String) = name(JsonField.of(name))

                                /**
                                 * Sets [Builder.name] to an arbitrary JSON value.
                                 *
                                 * You should usually call [Builder.name] with a well-typed [String]
                                 * value instead. This method is primarily for setting the field to
                                 * an undocumented or not yet supported value.
                                 */
                                fun name(name: JsonField<String>) = apply { this.name = name }

                                fun additionalProperties(
                                    additionalProperties: Map<String, JsonValue>
                                ) = apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                    additionalProperties.put(key, value)
                                }

                                fun putAllAdditionalProperties(
                                    additionalProperties: Map<String, JsonValue>
                                ) = apply { this.additionalProperties.putAll(additionalProperties) }

                                fun removeAdditionalProperty(key: String) = apply {
                                    additionalProperties.remove(key)
                                }

                                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                    keys.forEach(::removeAdditionalProperty)
                                }

                                /**
                                 * Returns an immutable instance of [Location].
                                 *
                                 * Further updates to this [Builder] will not mutate the returned
                                 * instance.
                                 *
                                 * The following fields are required:
                                 * ```java
                                 * .latitude()
                                 * .longitude()
                                 * ```
                                 *
                                 * @throws IllegalStateException if any required field is unset.
                                 */
                                fun build(): Location =
                                    Location(
                                        checkRequired("latitude", latitude),
                                        checkRequired("longitude", longitude),
                                        address,
                                        name,
                                        additionalProperties.toMutableMap(),
                                    )
                            }

                            private var validated: Boolean = false

                            /**
                             * Validates that the types of all values in this object match their
                             * expected types recursively.
                             *
                             * This method is _not_ forwards compatible with new types from the API
                             * for existing fields.
                             *
                             * @throws SentInvalidDataException if any value type in this object
                             *   doesn't match its expected type.
                             */
                            fun validate(): Location = apply {
                                if (validated) {
                                    return@apply
                                }

                                latitude().validate()
                                longitude().validate()
                                address()
                                name()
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
                             * Returns a score indicating how many valid values are contained in
                             * this object recursively.
                             *
                             * Used for best match union deserialization.
                             */
                            @JvmSynthetic
                            internal fun validity(): Int =
                                (latitude.asKnown().getOrNull()?.validity() ?: 0) +
                                    (longitude.asKnown().getOrNull()?.validity() ?: 0) +
                                    (if (address.asKnown().isPresent) 1 else 0) +
                                    (if (name.asKnown().isPresent) 1 else 0)

                            /**
                             * Aliases: none. Group: Location and contact. Usage: Map it to the
                             * location's latitude. Place the pin; never remove it. May be a
                             * variable ({{name}}) filled with a number per send.
                             */
                            @JsonDeserialize(using = Latitude.Deserializer::class)
                            @JsonSerialize(using = Latitude.Serializer::class)
                            class Latitude
                            private constructor(
                                private val number: Double? = null,
                                private val string: String? = null,
                                private val _json: JsonValue? = null,
                            ) {

                                fun number(): Optional<Double> = Optional.ofNullable(number)

                                /**
                                 * A variable standing for a whole value, filled per send: the same
                                 * names as template.variables.
                                 */
                                fun string(): Optional<String> = Optional.ofNullable(string)

                                fun isNumber(): Boolean = number != null

                                fun isString(): Boolean = string != null

                                fun asNumber(): Double = number.getOrThrow("number")

                                /**
                                 * A variable standing for a whole value, filled per send: the same
                                 * names as template.variables.
                                 */
                                fun asString(): String = string.getOrThrow("string")

                                fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

                                /**
                                 * Maps this instance's current variant to a value of type [T] using
                                 * the given [visitor].
                                 *
                                 * Note that this method is _not_ forwards compatible with new
                                 * variants from the API, unless [visitor] overrides
                                 * [Visitor.unknown]. To handle variants not known to this version
                                 * of the SDK gracefully, consider overriding [Visitor.unknown]:
                                 * ```java
                                 * import dm.sent.core.JsonValue;
                                 * import java.util.Optional;
                                 *
                                 * Optional<String> result = latitude.accept(new Latitude.Visitor<Optional<String>>() {
                                 *     @Override
                                 *     public Optional<String> visitNumber(Double number) {
                                 *         return Optional.of(number.toString());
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
                                 * @throws SentInvalidDataException if [Visitor.unknown] is not
                                 *   overridden in [visitor] and the current variant is unknown.
                                 */
                                fun <T> accept(visitor: Visitor<T>): T =
                                    when {
                                        number != null -> visitor.visitNumber(number)
                                        string != null -> visitor.visitString(string)
                                        else -> visitor.unknown(_json)
                                    }

                                private var validated: Boolean = false

                                /**
                                 * Validates that the types of all values in this object match their
                                 * expected types recursively.
                                 *
                                 * This method is _not_ forwards compatible with new types from the
                                 * API for existing fields.
                                 *
                                 * @throws SentInvalidDataException if any value type in this object
                                 *   doesn't match its expected type.
                                 */
                                fun validate(): Latitude = apply {
                                    if (validated) {
                                        return@apply
                                    }

                                    accept(
                                        object : Visitor<Unit> {
                                            override fun visitNumber(number: Double) {}

                                            override fun visitString(string: String) {}
                                        }
                                    )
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
                                 * Returns a score indicating how many valid values are contained in
                                 * this object recursively.
                                 *
                                 * Used for best match union deserialization.
                                 */
                                @JvmSynthetic
                                internal fun validity(): Int =
                                    accept(
                                        object : Visitor<Int> {
                                            override fun visitNumber(number: Double) = 1

                                            override fun visitString(string: String) = 1

                                            override fun unknown(json: JsonValue?) = 0
                                        }
                                    )

                                override fun equals(other: Any?): Boolean {
                                    if (this === other) {
                                        return true
                                    }

                                    return other is Latitude &&
                                        number == other.number &&
                                        string == other.string
                                }

                                override fun hashCode(): Int = Objects.hash(number, string)

                                override fun toString(): String =
                                    when {
                                        number != null -> "Latitude{number=$number}"
                                        string != null -> "Latitude{string=$string}"
                                        _json != null -> "Latitude{_unknown=$_json}"
                                        else -> throw IllegalStateException("Invalid Latitude")
                                    }

                                companion object {

                                    @JvmStatic
                                    fun ofNumber(number: Double) = Latitude(number = number)

                                    /**
                                     * A variable standing for a whole value, filled per send: the
                                     * same names as template.variables.
                                     */
                                    @JvmStatic
                                    fun ofString(string: String) = Latitude(string = string)
                                }

                                /**
                                 * An interface that defines how to map each variant of [Latitude]
                                 * to a value of type [T].
                                 */
                                interface Visitor<out T> {

                                    fun visitNumber(number: Double): T

                                    /**
                                     * A variable standing for a whole value, filled per send: the
                                     * same names as template.variables.
                                     */
                                    fun visitString(string: String): T

                                    /**
                                     * Maps an unknown variant of [Latitude] to a value of type [T].
                                     *
                                     * An instance of [Latitude] can contain an unknown variant if
                                     * it was deserialized from data that doesn't match any known
                                     * variant. For example, if the SDK is on an older version than
                                     * the API, then the API may respond with new variants that the
                                     * SDK is unaware of.
                                     *
                                     * @throws SentInvalidDataException in the default
                                     *   implementation.
                                     */
                                    fun unknown(json: JsonValue?): T {
                                        throw SentInvalidDataException("Unknown Latitude: $json")
                                    }
                                }

                                internal class Deserializer :
                                    BaseDeserializer<Latitude>(Latitude::class) {

                                    override fun ObjectCodec.deserialize(node: JsonNode): Latitude {
                                        val json = JsonValue.fromJsonNode(node)

                                        val bestMatches =
                                            sequenceOf(
                                                    tryDeserialize(node, jacksonTypeRef<String>())
                                                        ?.let {
                                                            Latitude(string = it, _json = json)
                                                        },
                                                    tryDeserialize(node, jacksonTypeRef<Double>())
                                                        ?.let {
                                                            Latitude(number = it, _json = json)
                                                        },
                                                )
                                                .filterNotNull()
                                                .allMaxBy { it.validity() }
                                                .toList()
                                        return when (bestMatches.size) {
                                            // This can happen if what we're deserializing is
                                            // completely incompatible with all the possible
                                            // variants (e.g. deserializing from boolean).
                                            0 -> Latitude(_json = json)
                                            1 -> bestMatches.single()
                                            // If there's more than one match with the highest
                                            // validity, then use the first completely valid match,
                                            // or simply the first match if none are completely
                                            // valid.
                                            else ->
                                                bestMatches.firstOrNull { it.isValid() }
                                                    ?: bestMatches.first()
                                        }
                                    }
                                }

                                internal class Serializer :
                                    BaseSerializer<Latitude>(Latitude::class) {

                                    override fun serialize(
                                        value: Latitude,
                                        generator: JsonGenerator,
                                        provider: SerializerProvider,
                                    ) {
                                        when {
                                            value.number != null ->
                                                generator.writeObject(value.number)
                                            value.string != null ->
                                                generator.writeObject(value.string)
                                            value._json != null ->
                                                generator.writeObject(value._json)
                                            else -> throw IllegalStateException("Invalid Latitude")
                                        }
                                    }
                                }
                            }

                            /**
                             * Aliases: none. Group: Location and contact. Usage: Map it to the
                             * location's longitude. Place the pin; never remove it. May be a
                             * variable ({{name}}) filled with a number per send.
                             */
                            @JsonDeserialize(using = Longitude.Deserializer::class)
                            @JsonSerialize(using = Longitude.Serializer::class)
                            class Longitude
                            private constructor(
                                private val number: Double? = null,
                                private val string: String? = null,
                                private val _json: JsonValue? = null,
                            ) {

                                fun number(): Optional<Double> = Optional.ofNullable(number)

                                /**
                                 * A variable standing for a whole value, filled per send: the same
                                 * names as template.variables.
                                 */
                                fun string(): Optional<String> = Optional.ofNullable(string)

                                fun isNumber(): Boolean = number != null

                                fun isString(): Boolean = string != null

                                fun asNumber(): Double = number.getOrThrow("number")

                                /**
                                 * A variable standing for a whole value, filled per send: the same
                                 * names as template.variables.
                                 */
                                fun asString(): String = string.getOrThrow("string")

                                fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

                                /**
                                 * Maps this instance's current variant to a value of type [T] using
                                 * the given [visitor].
                                 *
                                 * Note that this method is _not_ forwards compatible with new
                                 * variants from the API, unless [visitor] overrides
                                 * [Visitor.unknown]. To handle variants not known to this version
                                 * of the SDK gracefully, consider overriding [Visitor.unknown]:
                                 * ```java
                                 * import dm.sent.core.JsonValue;
                                 * import java.util.Optional;
                                 *
                                 * Optional<String> result = longitude.accept(new Longitude.Visitor<Optional<String>>() {
                                 *     @Override
                                 *     public Optional<String> visitNumber(Double number) {
                                 *         return Optional.of(number.toString());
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
                                 * @throws SentInvalidDataException if [Visitor.unknown] is not
                                 *   overridden in [visitor] and the current variant is unknown.
                                 */
                                fun <T> accept(visitor: Visitor<T>): T =
                                    when {
                                        number != null -> visitor.visitNumber(number)
                                        string != null -> visitor.visitString(string)
                                        else -> visitor.unknown(_json)
                                    }

                                private var validated: Boolean = false

                                /**
                                 * Validates that the types of all values in this object match their
                                 * expected types recursively.
                                 *
                                 * This method is _not_ forwards compatible with new types from the
                                 * API for existing fields.
                                 *
                                 * @throws SentInvalidDataException if any value type in this object
                                 *   doesn't match its expected type.
                                 */
                                fun validate(): Longitude = apply {
                                    if (validated) {
                                        return@apply
                                    }

                                    accept(
                                        object : Visitor<Unit> {
                                            override fun visitNumber(number: Double) {}

                                            override fun visitString(string: String) {}
                                        }
                                    )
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
                                 * Returns a score indicating how many valid values are contained in
                                 * this object recursively.
                                 *
                                 * Used for best match union deserialization.
                                 */
                                @JvmSynthetic
                                internal fun validity(): Int =
                                    accept(
                                        object : Visitor<Int> {
                                            override fun visitNumber(number: Double) = 1

                                            override fun visitString(string: String) = 1

                                            override fun unknown(json: JsonValue?) = 0
                                        }
                                    )

                                override fun equals(other: Any?): Boolean {
                                    if (this === other) {
                                        return true
                                    }

                                    return other is Longitude &&
                                        number == other.number &&
                                        string == other.string
                                }

                                override fun hashCode(): Int = Objects.hash(number, string)

                                override fun toString(): String =
                                    when {
                                        number != null -> "Longitude{number=$number}"
                                        string != null -> "Longitude{string=$string}"
                                        _json != null -> "Longitude{_unknown=$_json}"
                                        else -> throw IllegalStateException("Invalid Longitude")
                                    }

                                companion object {

                                    @JvmStatic
                                    fun ofNumber(number: Double) = Longitude(number = number)

                                    /**
                                     * A variable standing for a whole value, filled per send: the
                                     * same names as template.variables.
                                     */
                                    @JvmStatic
                                    fun ofString(string: String) = Longitude(string = string)
                                }

                                /**
                                 * An interface that defines how to map each variant of [Longitude]
                                 * to a value of type [T].
                                 */
                                interface Visitor<out T> {

                                    fun visitNumber(number: Double): T

                                    /**
                                     * A variable standing for a whole value, filled per send: the
                                     * same names as template.variables.
                                     */
                                    fun visitString(string: String): T

                                    /**
                                     * Maps an unknown variant of [Longitude] to a value of type
                                     * [T].
                                     *
                                     * An instance of [Longitude] can contain an unknown variant if
                                     * it was deserialized from data that doesn't match any known
                                     * variant. For example, if the SDK is on an older version than
                                     * the API, then the API may respond with new variants that the
                                     * SDK is unaware of.
                                     *
                                     * @throws SentInvalidDataException in the default
                                     *   implementation.
                                     */
                                    fun unknown(json: JsonValue?): T {
                                        throw SentInvalidDataException("Unknown Longitude: $json")
                                    }
                                }

                                internal class Deserializer :
                                    BaseDeserializer<Longitude>(Longitude::class) {

                                    override fun ObjectCodec.deserialize(
                                        node: JsonNode
                                    ): Longitude {
                                        val json = JsonValue.fromJsonNode(node)

                                        val bestMatches =
                                            sequenceOf(
                                                    tryDeserialize(node, jacksonTypeRef<String>())
                                                        ?.let {
                                                            Longitude(string = it, _json = json)
                                                        },
                                                    tryDeserialize(node, jacksonTypeRef<Double>())
                                                        ?.let {
                                                            Longitude(number = it, _json = json)
                                                        },
                                                )
                                                .filterNotNull()
                                                .allMaxBy { it.validity() }
                                                .toList()
                                        return when (bestMatches.size) {
                                            // This can happen if what we're deserializing is
                                            // completely incompatible with all the possible
                                            // variants (e.g. deserializing from boolean).
                                            0 -> Longitude(_json = json)
                                            1 -> bestMatches.single()
                                            // If there's more than one match with the highest
                                            // validity, then use the first completely valid match,
                                            // or simply the first match if none are completely
                                            // valid.
                                            else ->
                                                bestMatches.firstOrNull { it.isValid() }
                                                    ?: bestMatches.first()
                                        }
                                    }
                                }

                                internal class Serializer :
                                    BaseSerializer<Longitude>(Longitude::class) {

                                    override fun serialize(
                                        value: Longitude,
                                        generator: JsonGenerator,
                                        provider: SerializerProvider,
                                    ) {
                                        when {
                                            value.number != null ->
                                                generator.writeObject(value.number)
                                            value.string != null ->
                                                generator.writeObject(value.string)
                                            value._json != null ->
                                                generator.writeObject(value._json)
                                            else -> throw IllegalStateException("Invalid Longitude")
                                        }
                                    }
                                }
                            }

                            override fun equals(other: Any?): Boolean {
                                if (this === other) {
                                    return true
                                }

                                return other is Location &&
                                    latitude == other.latitude &&
                                    longitude == other.longitude &&
                                    address == other.address &&
                                    name == other.name &&
                                    additionalProperties == other.additionalProperties
                            }

                            private val hashCode: Int by lazy {
                                Objects.hash(
                                    latitude,
                                    longitude,
                                    address,
                                    name,
                                    additionalProperties,
                                )
                            }

                            override fun hashCode(): Int = hashCode

                            override fun toString() =
                                "Location{latitude=$latitude, longitude=$longitude, address=$address, name=$name, additionalProperties=$additionalProperties}"
                        }

                        /**
                         * Aliases: Webview (webview). Group: Buttons and suggested replies. Usage:
                         * Map it to the RCS browser or webview choice, or a Telegram Mini App for
                         * webview. Open the page in a browser or inside the chat; where a channel
                         * opens a browser only, a good candidate to remove.
                         */
                        class Open
                        @JsonCreator
                        private constructor(private val value: JsonField<String>) : Enum {

                            /**
                             * Returns this class instance's raw value.
                             *
                             * This is usually only useful if this instance was deserialized from
                             * data that doesn't match any known member, and you want to know that
                             * value. For example, if the SDK is on an older version than the API,
                             * then the API may respond with new members that the SDK is unaware of.
                             */
                            @com.fasterxml.jackson.annotation.JsonValue
                            fun _value(): JsonField<String> = value

                            companion object {

                                @JvmField val BROWSER = of("browser")

                                @JvmField val WEBVIEW = of("webview")

                                @JvmStatic fun of(value: String) = Open(JsonField.of(value))
                            }

                            /** An enum containing [Open]'s known values. */
                            enum class Known {
                                BROWSER,
                                WEBVIEW,
                            }

                            /**
                             * An enum containing [Open]'s known values, as well as an [_UNKNOWN]
                             * member.
                             *
                             * An instance of [Open] can contain an unknown value in a couple of
                             * cases:
                             * - It was deserialized from data that doesn't match any known member.
                             *   For example, if the SDK is on an older version than the API, then
                             *   the API may respond with new members that the SDK is unaware of.
                             * - It was constructed with an arbitrary value using the [of] method.
                             */
                            enum class Value {
                                BROWSER,
                                WEBVIEW,
                                /**
                                 * An enum member indicating that [Open] was instantiated with an
                                 * unknown value.
                                 */
                                _UNKNOWN,
                            }

                            /**
                             * Returns an enum member corresponding to this class instance's value,
                             * or [Value._UNKNOWN] if the class was instantiated with an unknown
                             * value.
                             *
                             * Use the [known] method instead if you're certain the value is always
                             * known or if you want to throw for the unknown case.
                             */
                            fun value(): Value =
                                when (this) {
                                    BROWSER -> Value.BROWSER
                                    WEBVIEW -> Value.WEBVIEW
                                    else -> Value._UNKNOWN
                                }

                            /**
                             * Returns an enum member corresponding to this class instance's value.
                             *
                             * Use the [value] method instead if you're uncertain the value is
                             * always known and don't want to throw for the unknown case.
                             *
                             * @throws SentInvalidDataException if this class instance's value is a
                             *   not a known member.
                             */
                            fun known(): Known =
                                when (this) {
                                    BROWSER -> Known.BROWSER
                                    WEBVIEW -> Known.WEBVIEW
                                    else -> throw SentInvalidDataException("Unknown Open: $value")
                                }

                            /**
                             * Returns this class instance's primitive wire representation.
                             *
                             * This differs from the [toString] method because that method is
                             * primarily for debugging and generally doesn't throw.
                             *
                             * @throws SentInvalidDataException if this class instance's value does
                             *   not have the expected primitive type.
                             */
                            fun asString(): String =
                                _value().asString().orElseThrow {
                                    SentInvalidDataException("Value is not a String")
                                }

                            private var validated: Boolean = false

                            /**
                             * Validates that the types of all values in this object match their
                             * expected types recursively.
                             *
                             * This method is _not_ forwards compatible with new types from the API
                             * for existing fields.
                             *
                             * @throws SentInvalidDataException if any value type in this object
                             *   doesn't match its expected type.
                             */
                            fun validate(): Open = apply {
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
                             * Returns a score indicating how many valid values are contained in
                             * this object recursively.
                             *
                             * Used for best match union deserialization.
                             */
                            @JvmSynthetic
                            internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                            override fun equals(other: Any?): Boolean {
                                if (this === other) {
                                    return true
                                }

                                return other is Open && value == other.value
                            }

                            override fun hashCode() = value.hashCode()

                            override fun toString() = value.toString()
                        }

                        /**
                         * Aliases: Webview mode. Group: Buttons and suggested replies. Usage: Map
                         * it to the RCS webview mode. Size the in-chat page; drop it on every other
                         * channel.
                         */
                        class Size
                        @JsonCreator
                        private constructor(private val value: JsonField<String>) : Enum {

                            /**
                             * Returns this class instance's raw value.
                             *
                             * This is usually only useful if this instance was deserialized from
                             * data that doesn't match any known member, and you want to know that
                             * value. For example, if the SDK is on an older version than the API,
                             * then the API may respond with new members that the SDK is unaware of.
                             */
                            @com.fasterxml.jackson.annotation.JsonValue
                            fun _value(): JsonField<String> = value

                            companion object {

                                @JvmField val FULL = of("full")

                                @JvmField val HALF = of("half")

                                @JvmField val TALL = of("tall")

                                @JvmStatic fun of(value: String) = Size(JsonField.of(value))
                            }

                            /** An enum containing [Size]'s known values. */
                            enum class Known {
                                FULL,
                                HALF,
                                TALL,
                            }

                            /**
                             * An enum containing [Size]'s known values, as well as an [_UNKNOWN]
                             * member.
                             *
                             * An instance of [Size] can contain an unknown value in a couple of
                             * cases:
                             * - It was deserialized from data that doesn't match any known member.
                             *   For example, if the SDK is on an older version than the API, then
                             *   the API may respond with new members that the SDK is unaware of.
                             * - It was constructed with an arbitrary value using the [of] method.
                             */
                            enum class Value {
                                FULL,
                                HALF,
                                TALL,
                                /**
                                 * An enum member indicating that [Size] was instantiated with an
                                 * unknown value.
                                 */
                                _UNKNOWN,
                            }

                            /**
                             * Returns an enum member corresponding to this class instance's value,
                             * or [Value._UNKNOWN] if the class was instantiated with an unknown
                             * value.
                             *
                             * Use the [known] method instead if you're certain the value is always
                             * known or if you want to throw for the unknown case.
                             */
                            fun value(): Value =
                                when (this) {
                                    FULL -> Value.FULL
                                    HALF -> Value.HALF
                                    TALL -> Value.TALL
                                    else -> Value._UNKNOWN
                                }

                            /**
                             * Returns an enum member corresponding to this class instance's value.
                             *
                             * Use the [value] method instead if you're uncertain the value is
                             * always known and don't want to throw for the unknown case.
                             *
                             * @throws SentInvalidDataException if this class instance's value is a
                             *   not a known member.
                             */
                            fun known(): Known =
                                when (this) {
                                    FULL -> Known.FULL
                                    HALF -> Known.HALF
                                    TALL -> Known.TALL
                                    else -> throw SentInvalidDataException("Unknown Size: $value")
                                }

                            /**
                             * Returns this class instance's primitive wire representation.
                             *
                             * This differs from the [toString] method because that method is
                             * primarily for debugging and generally doesn't throw.
                             *
                             * @throws SentInvalidDataException if this class instance's value does
                             *   not have the expected primitive type.
                             */
                            fun asString(): String =
                                _value().asString().orElseThrow {
                                    SentInvalidDataException("Value is not a String")
                                }

                            private var validated: Boolean = false

                            /**
                             * Validates that the types of all values in this object match their
                             * expected types recursively.
                             *
                             * This method is _not_ forwards compatible with new types from the API
                             * for existing fields.
                             *
                             * @throws SentInvalidDataException if any value type in this object
                             *   doesn't match its expected type.
                             */
                            fun validate(): Size = apply {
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
                             * Returns a score indicating how many valid values are contained in
                             * this object recursively.
                             *
                             * Used for best match union deserialization.
                             */
                            @JvmSynthetic
                            internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                            override fun equals(other: Any?): Boolean {
                                if (this === other) {
                                    return true
                                }

                                return other is Size && value == other.value
                            }

                            override fun hashCode() = value.hashCode()

                            override fun toString() = value.toString()
                        }

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Button &&
                                label == other.label &&
                                type == other.type &&
                                code == other.code &&
                                event == other.event &&
                                flowId == other.flowId &&
                                location == other.location &&
                                open == other.open &&
                                payload == other.payload &&
                                phone == other.phone &&
                                size == other.size &&
                                url == other.url &&
                                additionalProperties == other.additionalProperties
                        }

                        private val hashCode: Int by lazy {
                            Objects.hash(
                                label,
                                type,
                                code,
                                event,
                                flowId,
                                location,
                                open,
                                payload,
                                phone,
                                size,
                                url,
                                additionalProperties,
                            )
                        }

                        override fun hashCode(): Int = hashCode

                        override fun toString() =
                            "Button{label=$label, type=$type, code=$code, event=$event, flowId=$flowId, location=$location, open=$open, payload=$payload, phone=$phone, size=$size, url=$url, additionalProperties=$additionalProperties}"
                    }

                    class Media
                    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                    private constructor(
                        private val type: JsonField<Type>,
                        private val url: JsonField<Url>,
                        private val thumbnail: JsonField<String>,
                        private val additionalProperties: MutableMap<String, JsonValue>,
                    ) {

                        @JsonCreator
                        private constructor(
                            @JsonProperty("type")
                            @ExcludeMissing
                            type: JsonField<Type> = JsonMissing.of(),
                            @JsonProperty("url")
                            @ExcludeMissing
                            url: JsonField<Url> = JsonMissing.of(),
                            @JsonProperty("thumbnail")
                            @ExcludeMissing
                            thumbnail: JsonField<String> = JsonMissing.of(),
                        ) : this(type, url, thumbnail, mutableMapOf())

                        /**
                         * Aliases: Picture, Photos (image); File (document); GIF (animation); Voice
                         * note (voice). Group: Media attachments. Usage: Read it to pick the
                         * channel's media kind. Show the file the right way; where a channel lacks
                         * the kind, fall back (voice and videoNote to audio and video, livePhoto to
                         * image, animation to video) or drop the item.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   or is unexpectedly missing or null (e.g. if the server responded with
                         *   an unexpected value).
                         */
                        fun type(): Type = type.getRequired("type")

                        /**
                         * Aliases: Media URL. Group: Media attachments. Usage: Read it to fetch or
                         * upload the file for the channel. Point to the file; never remove it. May
                         * be a variable alone ({{name}}) or contain variables, filled per send, so
                         * an approved template can send a different file each time.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   or is unexpectedly missing or null (e.g. if the server responded with
                         *   an unexpected value).
                         */
                        fun url(): Url = url.getRequired("url")

                        /**
                         * Aliases: Thumbnail. Group: Media attachments. Usage: Map it to the RCS
                         * thumbnail or the Viber video thumbnail. Show a preview while the file
                         * loads; drop it where a channel makes its own.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   (e.g. if the server responded with an unexpected value).
                         */
                        fun thumbnail(): Optional<String> = thumbnail.getOptional("thumbnail")

                        /**
                         * Returns the raw JSON value of [type].
                         *
                         * Unlike [type], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

                        /**
                         * Returns the raw JSON value of [url].
                         *
                         * Unlike [url], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("url") @ExcludeMissing fun _url(): JsonField<Url> = url

                        /**
                         * Returns the raw JSON value of [thumbnail].
                         *
                         * Unlike [thumbnail], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("thumbnail")
                        @ExcludeMissing
                        fun _thumbnail(): JsonField<String> = thumbnail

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
                             * Returns a mutable builder for constructing an instance of [Media].
                             *
                             * The following fields are required:
                             * ```java
                             * .type()
                             * .url()
                             * ```
                             */
                            @JvmStatic fun builder() = Builder()
                        }

                        /** A builder for [Media]. */
                        class Builder internal constructor() {

                            private var type: JsonField<Type>? = null
                            private var url: JsonField<Url>? = null
                            private var thumbnail: JsonField<String> = JsonMissing.of()
                            private var additionalProperties: MutableMap<String, JsonValue> =
                                mutableMapOf()

                            @JvmSynthetic
                            internal fun from(media: Media) = apply {
                                type = media.type
                                url = media.url
                                thumbnail = media.thumbnail
                                additionalProperties = media.additionalProperties.toMutableMap()
                            }

                            /**
                             * Aliases: Picture, Photos (image); File (document); GIF (animation);
                             * Voice note (voice). Group: Media attachments. Usage: Read it to pick
                             * the channel's media kind. Show the file the right way; where a
                             * channel lacks the kind, fall back (voice and videoNote to audio and
                             * video, livePhoto to image, animation to video) or drop the item.
                             */
                            fun type(type: Type) = type(JsonField.of(type))

                            /**
                             * Sets [Builder.type] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.type] with a well-typed [Type] value
                             * instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun type(type: JsonField<Type>) = apply { this.type = type }

                            /**
                             * Aliases: Media URL. Group: Media attachments. Usage: Read it to fetch
                             * or upload the file for the channel. Point to the file; never remove
                             * it. May be a variable alone ({{name}}) or contain variables, filled
                             * per send, so an approved template can send a different file each
                             * time.
                             */
                            fun url(url: Url) = url(JsonField.of(url))

                            /**
                             * Sets [Builder.url] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.url] with a well-typed [Url] value
                             * instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun url(url: JsonField<Url>) = apply { this.url = url }

                            /** Alias for calling [url] with `Url.ofJsonValue(jsonValue)`. */
                            fun url(jsonValue: JsonValue) = url(Url.ofJsonValue(jsonValue))

                            /** Alias for calling [url] with `Url.ofString(string)`. */
                            fun url(string: String) = url(Url.ofString(string))

                            /**
                             * Aliases: Thumbnail. Group: Media attachments. Usage: Map it to the
                             * RCS thumbnail or the Viber video thumbnail. Show a preview while the
                             * file loads; drop it where a channel makes its own.
                             */
                            fun thumbnail(thumbnail: String) = thumbnail(JsonField.of(thumbnail))

                            /**
                             * Sets [Builder.thumbnail] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.thumbnail] with a well-typed
                             * [String] value instead. This method is primarily for setting the
                             * field to an undocumented or not yet supported value.
                             */
                            fun thumbnail(thumbnail: JsonField<String>) = apply {
                                this.thumbnail = thumbnail
                            }

                            fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                                apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                additionalProperties.put(key, value)
                            }

                            fun putAllAdditionalProperties(
                                additionalProperties: Map<String, JsonValue>
                            ) = apply { this.additionalProperties.putAll(additionalProperties) }

                            fun removeAdditionalProperty(key: String) = apply {
                                additionalProperties.remove(key)
                            }

                            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                keys.forEach(::removeAdditionalProperty)
                            }

                            /**
                             * Returns an immutable instance of [Media].
                             *
                             * Further updates to this [Builder] will not mutate the returned
                             * instance.
                             *
                             * The following fields are required:
                             * ```java
                             * .type()
                             * .url()
                             * ```
                             *
                             * @throws IllegalStateException if any required field is unset.
                             */
                            fun build(): Media =
                                Media(
                                    checkRequired("type", type),
                                    checkRequired("url", url),
                                    thumbnail,
                                    additionalProperties.toMutableMap(),
                                )
                        }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws SentInvalidDataException if any value type in this object doesn't
                         *   match its expected type.
                         */
                        fun validate(): Media = apply {
                            if (validated) {
                                return@apply
                            }

                            type().validate()
                            url().validate()
                            thumbnail()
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int =
                            (type.asKnown().getOrNull()?.validity() ?: 0) +
                                (url.asKnown().getOrNull()?.validity() ?: 0) +
                                (if (thumbnail.asKnown().isPresent) 1 else 0)

                        /**
                         * Aliases: Picture, Photos (image); File (document); GIF (animation); Voice
                         * note (voice). Group: Media attachments. Usage: Read it to pick the
                         * channel's media kind. Show the file the right way; where a channel lacks
                         * the kind, fall back (voice and videoNote to audio and video, livePhoto to
                         * image, animation to video) or drop the item.
                         */
                        class Type
                        @JsonCreator
                        private constructor(private val value: JsonField<String>) : Enum {

                            /**
                             * Returns this class instance's raw value.
                             *
                             * This is usually only useful if this instance was deserialized from
                             * data that doesn't match any known member, and you want to know that
                             * value. For example, if the SDK is on an older version than the API,
                             * then the API may respond with new members that the SDK is unaware of.
                             */
                            @com.fasterxml.jackson.annotation.JsonValue
                            fun _value(): JsonField<String> = value

                            companion object {

                                @JvmField val IMAGE = of("image")

                                @JvmField val VIDEO = of("video")

                                @JvmField val AUDIO = of("audio")

                                @JvmField val DOCUMENT = of("document")

                                @JvmField val ANIMATION = of("animation")

                                @JvmField val STICKER = of("sticker")

                                @JvmField val VOICE = of("voice")

                                @JvmField val VIDEO_NOTE = of("videoNote")

                                @JvmField val LIVE_PHOTO = of("livePhoto")

                                @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                            }

                            /** An enum containing [Type]'s known values. */
                            enum class Known {
                                IMAGE,
                                VIDEO,
                                AUDIO,
                                DOCUMENT,
                                ANIMATION,
                                STICKER,
                                VOICE,
                                VIDEO_NOTE,
                                LIVE_PHOTO,
                            }

                            /**
                             * An enum containing [Type]'s known values, as well as an [_UNKNOWN]
                             * member.
                             *
                             * An instance of [Type] can contain an unknown value in a couple of
                             * cases:
                             * - It was deserialized from data that doesn't match any known member.
                             *   For example, if the SDK is on an older version than the API, then
                             *   the API may respond with new members that the SDK is unaware of.
                             * - It was constructed with an arbitrary value using the [of] method.
                             */
                            enum class Value {
                                IMAGE,
                                VIDEO,
                                AUDIO,
                                DOCUMENT,
                                ANIMATION,
                                STICKER,
                                VOICE,
                                VIDEO_NOTE,
                                LIVE_PHOTO,
                                /**
                                 * An enum member indicating that [Type] was instantiated with an
                                 * unknown value.
                                 */
                                _UNKNOWN,
                            }

                            /**
                             * Returns an enum member corresponding to this class instance's value,
                             * or [Value._UNKNOWN] if the class was instantiated with an unknown
                             * value.
                             *
                             * Use the [known] method instead if you're certain the value is always
                             * known or if you want to throw for the unknown case.
                             */
                            fun value(): Value =
                                when (this) {
                                    IMAGE -> Value.IMAGE
                                    VIDEO -> Value.VIDEO
                                    AUDIO -> Value.AUDIO
                                    DOCUMENT -> Value.DOCUMENT
                                    ANIMATION -> Value.ANIMATION
                                    STICKER -> Value.STICKER
                                    VOICE -> Value.VOICE
                                    VIDEO_NOTE -> Value.VIDEO_NOTE
                                    LIVE_PHOTO -> Value.LIVE_PHOTO
                                    else -> Value._UNKNOWN
                                }

                            /**
                             * Returns an enum member corresponding to this class instance's value.
                             *
                             * Use the [value] method instead if you're uncertain the value is
                             * always known and don't want to throw for the unknown case.
                             *
                             * @throws SentInvalidDataException if this class instance's value is a
                             *   not a known member.
                             */
                            fun known(): Known =
                                when (this) {
                                    IMAGE -> Known.IMAGE
                                    VIDEO -> Known.VIDEO
                                    AUDIO -> Known.AUDIO
                                    DOCUMENT -> Known.DOCUMENT
                                    ANIMATION -> Known.ANIMATION
                                    STICKER -> Known.STICKER
                                    VOICE -> Known.VOICE
                                    VIDEO_NOTE -> Known.VIDEO_NOTE
                                    LIVE_PHOTO -> Known.LIVE_PHOTO
                                    else -> throw SentInvalidDataException("Unknown Type: $value")
                                }

                            /**
                             * Returns this class instance's primitive wire representation.
                             *
                             * This differs from the [toString] method because that method is
                             * primarily for debugging and generally doesn't throw.
                             *
                             * @throws SentInvalidDataException if this class instance's value does
                             *   not have the expected primitive type.
                             */
                            fun asString(): String =
                                _value().asString().orElseThrow {
                                    SentInvalidDataException("Value is not a String")
                                }

                            private var validated: Boolean = false

                            /**
                             * Validates that the types of all values in this object match their
                             * expected types recursively.
                             *
                             * This method is _not_ forwards compatible with new types from the API
                             * for existing fields.
                             *
                             * @throws SentInvalidDataException if any value type in this object
                             *   doesn't match its expected type.
                             */
                            fun validate(): Type = apply {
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
                             * Returns a score indicating how many valid values are contained in
                             * this object recursively.
                             *
                             * Used for best match union deserialization.
                             */
                            @JvmSynthetic
                            internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                            override fun equals(other: Any?): Boolean {
                                if (this === other) {
                                    return true
                                }

                                return other is Type && value == other.value
                            }

                            override fun hashCode() = value.hashCode()

                            override fun toString() = value.toString()
                        }

                        /**
                         * Aliases: Media URL. Group: Media attachments. Usage: Read it to fetch or
                         * upload the file for the channel. Point to the file; never remove it. May
                         * be a variable alone ({{name}}) or contain variables, filled per send, so
                         * an approved template can send a different file each time.
                         */
                        @JsonDeserialize(using = Url.Deserializer::class)
                        @JsonSerialize(using = Url.Serializer::class)
                        class Url
                        private constructor(
                            private val jsonValue: JsonValue? = null,
                            private val string: String? = null,
                            private val _json: JsonValue? = null,
                        ) {

                            fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

                            /**
                             * A variable standing for a whole value, filled per send: the same
                             * names as template.variables.
                             */
                            fun string(): Optional<String> = Optional.ofNullable(string)

                            fun isJsonValue(): Boolean = jsonValue != null

                            fun isString(): Boolean = string != null

                            fun asJsonValue(): JsonValue = jsonValue.getOrThrow("jsonValue")

                            /**
                             * A variable standing for a whole value, filled per send: the same
                             * names as template.variables.
                             */
                            fun asString(): String = string.getOrThrow("string")

                            fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

                            /**
                             * Maps this instance's current variant to a value of type [T] using the
                             * given [visitor].
                             *
                             * Note that this method is _not_ forwards compatible with new variants
                             * from the API, unless [visitor] overrides [Visitor.unknown]. To handle
                             * variants not known to this version of the SDK gracefully, consider
                             * overriding [Visitor.unknown]:
                             * ```java
                             * import dm.sent.core.JsonValue;
                             * import java.util.Optional;
                             *
                             * Optional<String> result = url.accept(new Url.Visitor<Optional<String>>() {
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
                             * @throws SentInvalidDataException if [Visitor.unknown] is not
                             *   overridden in [visitor] and the current variant is unknown.
                             */
                            fun <T> accept(visitor: Visitor<T>): T =
                                when {
                                    jsonValue != null -> visitor.visitJsonValue(jsonValue)
                                    string != null -> visitor.visitString(string)
                                    else -> visitor.unknown(_json)
                                }

                            private var validated: Boolean = false

                            /**
                             * Validates that the types of all values in this object match their
                             * expected types recursively.
                             *
                             * This method is _not_ forwards compatible with new types from the API
                             * for existing fields.
                             *
                             * @throws SentInvalidDataException if any value type in this object
                             *   doesn't match its expected type.
                             */
                            fun validate(): Url = apply {
                                if (validated) {
                                    return@apply
                                }

                                accept(
                                    object : Visitor<Unit> {
                                        override fun visitJsonValue(jsonValue: JsonValue) {}

                                        override fun visitString(string: String) {}
                                    }
                                )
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
                             * Returns a score indicating how many valid values are contained in
                             * this object recursively.
                             *
                             * Used for best match union deserialization.
                             */
                            @JvmSynthetic
                            internal fun validity(): Int =
                                accept(
                                    object : Visitor<Int> {
                                        override fun visitJsonValue(jsonValue: JsonValue) = 1

                                        override fun visitString(string: String) = 1

                                        override fun unknown(json: JsonValue?) = 0
                                    }
                                )

                            override fun equals(other: Any?): Boolean {
                                if (this === other) {
                                    return true
                                }

                                return other is Url &&
                                    jsonValue == other.jsonValue &&
                                    string == other.string
                            }

                            override fun hashCode(): Int = Objects.hash(jsonValue, string)

                            override fun toString(): String =
                                when {
                                    jsonValue != null -> "Url{jsonValue=$jsonValue}"
                                    string != null -> "Url{string=$string}"
                                    _json != null -> "Url{_unknown=$_json}"
                                    else -> throw IllegalStateException("Invalid Url")
                                }

                            companion object {

                                @JvmStatic
                                fun ofJsonValue(jsonValue: JsonValue) = Url(jsonValue = jsonValue)

                                /**
                                 * A variable standing for a whole value, filled per send: the same
                                 * names as template.variables.
                                 */
                                @JvmStatic fun ofString(string: String) = Url(string = string)
                            }

                            /**
                             * An interface that defines how to map each variant of [Url] to a value
                             * of type [T].
                             */
                            interface Visitor<out T> {

                                fun visitJsonValue(jsonValue: JsonValue): T

                                /**
                                 * A variable standing for a whole value, filled per send: the same
                                 * names as template.variables.
                                 */
                                fun visitString(string: String): T

                                /**
                                 * Maps an unknown variant of [Url] to a value of type [T].
                                 *
                                 * An instance of [Url] can contain an unknown variant if it was
                                 * deserialized from data that doesn't match any known variant. For
                                 * example, if the SDK is on an older version than the API, then the
                                 * API may respond with new variants that the SDK is unaware of.
                                 *
                                 * @throws SentInvalidDataException in the default implementation.
                                 */
                                fun unknown(json: JsonValue?): T {
                                    throw SentInvalidDataException("Unknown Url: $json")
                                }
                            }

                            internal class Deserializer : BaseDeserializer<Url>(Url::class) {

                                override fun ObjectCodec.deserialize(node: JsonNode): Url {
                                    val json = JsonValue.fromJsonNode(node)

                                    val bestMatches =
                                        sequenceOf(
                                                tryDeserialize(node, jacksonTypeRef<String>())
                                                    ?.let { Url(string = it, _json = json) },
                                                tryDeserialize(node, jacksonTypeRef<JsonValue>())
                                                    ?.let { Url(jsonValue = it, _json = json) },
                                            )
                                            .filterNotNull()
                                            .allMaxBy { it.validity() }
                                            .toList()
                                    return when (bestMatches.size) {
                                        // This can happen if what we're deserializing is completely
                                        // incompatible with all the possible variants.
                                        0 -> Url(_json = json)
                                        1 -> bestMatches.single()
                                        // If there's more than one match with the highest validity,
                                        // then use the first completely valid match, or simply the
                                        // first match if none are completely valid.
                                        else ->
                                            bestMatches.firstOrNull { it.isValid() }
                                                ?: bestMatches.first()
                                    }
                                }
                            }

                            internal class Serializer : BaseSerializer<Url>(Url::class) {

                                override fun serialize(
                                    value: Url,
                                    generator: JsonGenerator,
                                    provider: SerializerProvider,
                                ) {
                                    when {
                                        value.jsonValue != null ->
                                            generator.writeObject(value.jsonValue)
                                        value.string != null -> generator.writeObject(value.string)
                                        value._json != null -> generator.writeObject(value._json)
                                        else -> throw IllegalStateException("Invalid Url")
                                    }
                                }
                            }
                        }

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Media &&
                                type == other.type &&
                                url == other.url &&
                                thumbnail == other.thumbnail &&
                                additionalProperties == other.additionalProperties
                        }

                        private val hashCode: Int by lazy {
                            Objects.hash(type, url, thumbnail, additionalProperties)
                        }

                        override fun hashCode(): Int = hashCode

                        override fun toString() =
                            "Media{type=$type, url=$url, thumbnail=$thumbnail, additionalProperties=$additionalProperties}"
                    }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Card &&
                            body == other.body &&
                            buttons == other.buttons &&
                            media == other.media &&
                            title == other.title &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(body, buttons, media, title, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "Card{body=$body, buttons=$buttons, media=$media, title=$title, additionalProperties=$additionalProperties}"
                }

                /**
                 * Aliases: Card width. Group: Carousel. Usage: Map it to the RCS carousel card
                 * width (small 180 DP, medium 296 DP). Size the cards; drop it on every other
                 * channel.
                 */
                class Width @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val SMALL = of("small")

                        @JvmField val MEDIUM = of("medium")

                        @JvmStatic fun of(value: String) = Width(JsonField.of(value))
                    }

                    /** An enum containing [Width]'s known values. */
                    enum class Known {
                        SMALL,
                        MEDIUM,
                    }

                    /**
                     * An enum containing [Width]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Width] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        SMALL,
                        MEDIUM,
                        /**
                         * An enum member indicating that [Width] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            SMALL -> Value.SMALL
                            MEDIUM -> Value.MEDIUM
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws SentInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            SMALL -> Known.SMALL
                            MEDIUM -> Known.MEDIUM
                            else -> throw SentInvalidDataException("Unknown Width: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws SentInvalidDataException if this class instance's value does not have
                     *   the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            SentInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws SentInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Width = apply {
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
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Width && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Carousel &&
                        cards == other.cards &&
                        width == other.width &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(cards, width, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Carousel{cards=$cards, width=$width, additionalProperties=$additionalProperties}"
            }

            class Contact
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val name: JsonField<String>,
                private val phone: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("name")
                    @ExcludeMissing
                    name: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("phone")
                    @ExcludeMissing
                    phone: JsonField<String> = JsonMissing.of(),
                ) : this(name, phone, mutableMapOf())

                /**
                 * Aliases: none. Group: Location and contact. Usage: Map it to the contact card's
                 * name. Name the contact; never remove it.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun name(): String = name.getRequired("name")

                /**
                 * Aliases: none. Group: Location and contact. Usage: Map it to the contact card's
                 * phone number. Let the recipient save or call the number; keep it where the
                 * channel's card takes one.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun phone(): Optional<String> = phone.getOptional("phone")

                /**
                 * Returns the raw JSON value of [name].
                 *
                 * Unlike [name], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

                /**
                 * Returns the raw JSON value of [phone].
                 *
                 * Unlike [phone], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("phone") @ExcludeMissing fun _phone(): JsonField<String> = phone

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
                     * Returns a mutable builder for constructing an instance of [Contact].
                     *
                     * The following fields are required:
                     * ```java
                     * .name()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Contact]. */
                class Builder internal constructor() {

                    private var name: JsonField<String>? = null
                    private var phone: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(contact: Contact) = apply {
                        name = contact.name
                        phone = contact.phone
                        additionalProperties = contact.additionalProperties.toMutableMap()
                    }

                    /**
                     * Aliases: none. Group: Location and contact. Usage: Map it to the contact
                     * card's name. Name the contact; never remove it.
                     */
                    fun name(name: String) = name(JsonField.of(name))

                    /**
                     * Sets [Builder.name] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.name] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun name(name: JsonField<String>) = apply { this.name = name }

                    /**
                     * Aliases: none. Group: Location and contact. Usage: Map it to the contact
                     * card's phone number. Let the recipient save or call the number; keep it where
                     * the channel's card takes one.
                     */
                    fun phone(phone: String) = phone(JsonField.of(phone))

                    /**
                     * Sets [Builder.phone] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.phone] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun phone(phone: JsonField<String>) = apply { this.phone = phone }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Contact].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .name()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Contact =
                        Contact(
                            checkRequired("name", name),
                            phone,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws SentInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Contact = apply {
                    if (validated) {
                        return@apply
                    }

                    name()
                    phone()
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
                    (if (name.asKnown().isPresent) 1 else 0) +
                        (if (phone.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Contact &&
                        name == other.name &&
                        phone == other.phone &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(name, phone, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Contact{name=$name, phone=$phone, additionalProperties=$additionalProperties}"
            }

            /**
             * Aliases: Formatting; Markdown (markdown). Group: Text formatting. Usage: Read it to
             * turn STL marks in the text into the channel's markup. Where a channel has no
             * formatting, strip the marks and keep the words; a good candidate to simplify to
             * plain.
             */
            class Format @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    @JvmField val PLAIN = of("plain")

                    @JvmField val MARKDOWN = of("markdown")

                    @JvmStatic fun of(value: String) = Format(JsonField.of(value))
                }

                /** An enum containing [Format]'s known values. */
                enum class Known {
                    PLAIN,
                    MARKDOWN,
                }

                /**
                 * An enum containing [Format]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Format] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    PLAIN,
                    MARKDOWN,
                    /**
                     * An enum member indicating that [Format] was instantiated with an unknown
                     * value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        PLAIN -> Value.PLAIN
                        MARKDOWN -> Value.MARKDOWN
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws SentInvalidDataException if this class instance's value is a not a known
                 *   member.
                 */
                fun known(): Known =
                    when (this) {
                        PLAIN -> Known.PLAIN
                        MARKDOWN -> Known.MARKDOWN
                        else -> throw SentInvalidDataException("Unknown Format: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws SentInvalidDataException if this class instance's value does not have the
                 *   expected primitive type.
                 */
                fun asString(): String =
                    _value().asString().orElseThrow {
                        SentInvalidDataException("Value is not a String")
                    }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws SentInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Format = apply {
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
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Format && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            /**
             * Aliases: Link preview, Rich link, URL message. Group: Other message types. Usage: Map
             * it to an RCS link preview, an Apple rich link or a Viber URL message. Show a web page
             * as a tappable preview; elsewhere a good candidate to simplify into the URL in the
             * body.
             */
            class Link
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val url: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("url") @ExcludeMissing url: JsonField<String> = JsonMissing.of()
                ) : this(url, mutableMapOf())

                /**
                 * Aliases: none. Group: Other message types. Usage: Map it to the previewed page's
                 * address. Open the page; never remove it.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun url(): String = url.getRequired("url")

                /**
                 * Returns the raw JSON value of [url].
                 *
                 * Unlike [url], this method doesn't throw if the JSON field has an unexpected type.
                 */
                @JsonProperty("url") @ExcludeMissing fun _url(): JsonField<String> = url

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
                     * Returns a mutable builder for constructing an instance of [Link].
                     *
                     * The following fields are required:
                     * ```java
                     * .url()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Link]. */
                class Builder internal constructor() {

                    private var url: JsonField<String>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(link: Link) = apply {
                        url = link.url
                        additionalProperties = link.additionalProperties.toMutableMap()
                    }

                    /**
                     * Aliases: none. Group: Other message types. Usage: Map it to the previewed
                     * page's address. Open the page; never remove it.
                     */
                    fun url(url: String) = url(JsonField.of(url))

                    /**
                     * Sets [Builder.url] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.url] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun url(url: JsonField<String>) = apply { this.url = url }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Link].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .url()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Link =
                        Link(checkRequired("url", url), additionalProperties.toMutableMap())
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws SentInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Link = apply {
                    if (validated) {
                        return@apply
                    }

                    url()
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
                @JvmSynthetic internal fun validity(): Int = (if (url.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Link &&
                        url == other.url &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(url, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Link{url=$url, additionalProperties=$additionalProperties}"
            }

            /**
             * Aliases: List message, List picker. Group: Lists and pickers. Usage: Map it to the
             * Viber list message or the Apple list picker; the body is the list's prompt. Let the
             * recipient pick from a menu; elsewhere a good candidate to simplify into reply buttons
             * or numbered lines in the body.
             */
            class List
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val sections: JsonField<List<Section>>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("sections")
                    @ExcludeMissing
                    sections: JsonField<List<Section>> = JsonMissing.of()
                ) : this(sections, mutableMapOf())

                /**
                 * Aliases: Sections. Group: Lists and pickers. Usage: Map each item to an Apple
                 * list picker section; Viber takes one section. Group the options; merge them into
                 * one section where a channel has no sections.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun sections(): List<Section> = sections.getRequired("sections")

                /**
                 * Returns the raw JSON value of [sections].
                 *
                 * Unlike [sections], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("sections")
                @ExcludeMissing
                fun _sections(): JsonField<List<Section>> = sections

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
                     * Returns a mutable builder for constructing an instance of [List].
                     *
                     * The following fields are required:
                     * ```java
                     * .sections()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [List]. */
                class Builder internal constructor() {

                    private var sections: JsonField<MutableList<Section>>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(list: List) = apply {
                        sections = list.sections.map { it.toMutableList() }
                        additionalProperties = list.additionalProperties.toMutableMap()
                    }

                    /**
                     * Aliases: Sections. Group: Lists and pickers. Usage: Map each item to an Apple
                     * list picker section; Viber takes one section. Group the options; merge them
                     * into one section where a channel has no sections.
                     */
                    fun sections(sections: List<Section>) = sections(JsonField.of(sections))

                    /**
                     * Sets [Builder.sections] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.sections] with a well-typed `List<Section>`
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun sections(sections: JsonField<List<Section>>) = apply {
                        this.sections = sections.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [Section] to [sections].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addSection(section: Section) = apply {
                        sections =
                            (sections ?: JsonField.of(mutableListOf())).also {
                                checkKnown("sections", it).add(section)
                            }
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [List].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .sections()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): List =
                        List(
                            checkRequired("sections", sections).map { it.toImmutable() },
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws SentInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): List = apply {
                    if (validated) {
                        return@apply
                    }

                    sections().forEach { it.validate() }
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
                    (sections.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

                class Section
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val items: JsonField<List<Item>>,
                    private val multiple: JsonField<Boolean>,
                    private val title: JsonField<String>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("items")
                        @ExcludeMissing
                        items: JsonField<List<Item>> = JsonMissing.of(),
                        @JsonProperty("multiple")
                        @ExcludeMissing
                        multiple: JsonField<Boolean> = JsonMissing.of(),
                        @JsonProperty("title")
                        @ExcludeMissing
                        title: JsonField<String> = JsonMissing.of(),
                    ) : this(items, multiple, title, mutableMapOf())

                    /**
                     * Aliases: Selectable replies, Items. Group: Lists and pickers. Usage: Map each
                     * item to one list option. Show the options to pick from; past a channel's
                     * count (Viber 2–5), drop the last items.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type or
                     *   is unexpectedly missing or null (e.g. if the server responded with an
                     *   unexpected value).
                     */
                    fun items(): List<Item> = items.getRequired("items")

                    /**
                     * Aliases: Multi-select. Group: Lists and pickers. Usage: Map it to the Apple
                     * per-section multi-select flag. Let the recipient pick more than one option;
                     * where a channel allows one pick only, a good candidate to remove.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type
                     *   (e.g. if the server responded with an unexpected value).
                     */
                    fun multiple(): Optional<Boolean> = multiple.getOptional("multiple")

                    /**
                     * Aliases: Section title. Group: Lists and pickers. Usage: Map it to the Apple
                     * list picker section title. Name a group of options; drop it where a channel
                     * has no sections.
                     *
                     * @throws SentInvalidDataException if the JSON field has an unexpected type
                     *   (e.g. if the server responded with an unexpected value).
                     */
                    fun title(): Optional<String> = title.getOptional("title")

                    /**
                     * Returns the raw JSON value of [items].
                     *
                     * Unlike [items], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("items")
                    @ExcludeMissing
                    fun _items(): JsonField<List<Item>> = items

                    /**
                     * Returns the raw JSON value of [multiple].
                     *
                     * Unlike [multiple], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("multiple")
                    @ExcludeMissing
                    fun _multiple(): JsonField<Boolean> = multiple

                    /**
                     * Returns the raw JSON value of [title].
                     *
                     * Unlike [title], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("title") @ExcludeMissing fun _title(): JsonField<String> = title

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
                         * Returns a mutable builder for constructing an instance of [Section].
                         *
                         * The following fields are required:
                         * ```java
                         * .items()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Section]. */
                    class Builder internal constructor() {

                        private var items: JsonField<MutableList<Item>>? = null
                        private var multiple: JsonField<Boolean> = JsonMissing.of()
                        private var title: JsonField<String> = JsonMissing.of()
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(section: Section) = apply {
                            items = section.items.map { it.toMutableList() }
                            multiple = section.multiple
                            title = section.title
                            additionalProperties = section.additionalProperties.toMutableMap()
                        }

                        /**
                         * Aliases: Selectable replies, Items. Group: Lists and pickers. Usage: Map
                         * each item to one list option. Show the options to pick from; past a
                         * channel's count (Viber 2–5), drop the last items.
                         */
                        fun items(items: List<Item>) = items(JsonField.of(items))

                        /**
                         * Sets [Builder.items] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.items] with a well-typed `List<Item>`
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun items(items: JsonField<List<Item>>) = apply {
                            this.items = items.map { it.toMutableList() }
                        }

                        /**
                         * Adds a single [Item] to [items].
                         *
                         * @throws IllegalStateException if the field was previously set to a
                         *   non-list.
                         */
                        fun addItem(item: Item) = apply {
                            items =
                                (items ?: JsonField.of(mutableListOf())).also {
                                    checkKnown("items", it).add(item)
                                }
                        }

                        /**
                         * Aliases: Multi-select. Group: Lists and pickers. Usage: Map it to the
                         * Apple per-section multi-select flag. Let the recipient pick more than one
                         * option; where a channel allows one pick only, a good candidate to remove.
                         */
                        fun multiple(multiple: Boolean) = multiple(JsonField.of(multiple))

                        /**
                         * Sets [Builder.multiple] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.multiple] with a well-typed [Boolean]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun multiple(multiple: JsonField<Boolean>) = apply {
                            this.multiple = multiple
                        }

                        /**
                         * Aliases: Section title. Group: Lists and pickers. Usage: Map it to the
                         * Apple list picker section title. Name a group of options; drop it where a
                         * channel has no sections.
                         */
                        fun title(title: String) = title(JsonField.of(title))

                        /**
                         * Sets [Builder.title] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.title] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun title(title: JsonField<String>) = apply { this.title = title }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [Section].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .items()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): Section =
                            Section(
                                checkRequired("items", items).map { it.toImmutable() },
                                multiple,
                                title,
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws SentInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Section = apply {
                        if (validated) {
                            return@apply
                        }

                        items().forEach { it.validate() }
                        multiple()
                        title()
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
                        (items.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                            (if (multiple.asKnown().isPresent) 1 else 0) +
                            (if (title.asKnown().isPresent) 1 else 0)

                    class Item
                    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                    private constructor(
                        private val id: JsonField<String>,
                        private val title: JsonField<String>,
                        private val image: JsonField<String>,
                        private val subtitle: JsonField<String>,
                        private val additionalProperties: MutableMap<String, JsonValue>,
                    ) {

                        @JsonCreator
                        private constructor(
                            @JsonProperty("id")
                            @ExcludeMissing
                            id: JsonField<String> = JsonMissing.of(),
                            @JsonProperty("title")
                            @ExcludeMissing
                            title: JsonField<String> = JsonMissing.of(),
                            @JsonProperty("image")
                            @ExcludeMissing
                            image: JsonField<String> = JsonMissing.of(),
                            @JsonProperty("subtitle")
                            @ExcludeMissing
                            subtitle: JsonField<String> = JsonMissing.of(),
                        ) : this(id, title, image, subtitle, mutableMapOf())

                        /**
                         * Aliases: none. Group: Lists and pickers. Usage: Send it back as the
                         * answer when the option is picked. Keep it on every channel that has
                         * lists.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   or is unexpectedly missing or null (e.g. if the server responded with
                         *   an unexpected value).
                         */
                        fun id(): String = id.getRequired("id")

                        /**
                         * Aliases: Item title. Group: Lists and pickers. Usage: Map it to the
                         * option's text. Name the option; never remove it.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   or is unexpectedly missing or null (e.g. if the server responded with
                         *   an unexpected value).
                         */
                        fun title(): String = title.getRequired("title")

                        /**
                         * Aliases: Item image. Group: Lists and pickers. Usage: Map it to the Apple
                         * list picker item image (60×60 pt, 180 px @3x). Show a picture beside the
                         * option; drop it on Viber.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   (e.g. if the server responded with an unexpected value).
                         */
                        fun image(): Optional<String> = image.getOptional("image")

                        /**
                         * Aliases: Item subtitle. Group: Lists and pickers. Usage: Map it to the
                         * WhatsApp list row description (72 characters) or the Apple list picker
                         * item subtitle. Add a second line to the option; drop it on Viber.
                         *
                         * @throws SentInvalidDataException if the JSON field has an unexpected type
                         *   (e.g. if the server responded with an unexpected value).
                         */
                        fun subtitle(): Optional<String> = subtitle.getOptional("subtitle")

                        /**
                         * Returns the raw JSON value of [id].
                         *
                         * Unlike [id], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

                        /**
                         * Returns the raw JSON value of [title].
                         *
                         * Unlike [title], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("title")
                        @ExcludeMissing
                        fun _title(): JsonField<String> = title

                        /**
                         * Returns the raw JSON value of [image].
                         *
                         * Unlike [image], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("image")
                        @ExcludeMissing
                        fun _image(): JsonField<String> = image

                        /**
                         * Returns the raw JSON value of [subtitle].
                         *
                         * Unlike [subtitle], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("subtitle")
                        @ExcludeMissing
                        fun _subtitle(): JsonField<String> = subtitle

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
                             * Returns a mutable builder for constructing an instance of [Item].
                             *
                             * The following fields are required:
                             * ```java
                             * .id()
                             * .title()
                             * ```
                             */
                            @JvmStatic fun builder() = Builder()
                        }

                        /** A builder for [Item]. */
                        class Builder internal constructor() {

                            private var id: JsonField<String>? = null
                            private var title: JsonField<String>? = null
                            private var image: JsonField<String> = JsonMissing.of()
                            private var subtitle: JsonField<String> = JsonMissing.of()
                            private var additionalProperties: MutableMap<String, JsonValue> =
                                mutableMapOf()

                            @JvmSynthetic
                            internal fun from(item: Item) = apply {
                                id = item.id
                                title = item.title
                                image = item.image
                                subtitle = item.subtitle
                                additionalProperties = item.additionalProperties.toMutableMap()
                            }

                            /**
                             * Aliases: none. Group: Lists and pickers. Usage: Send it back as the
                             * answer when the option is picked. Keep it on every channel that has
                             * lists.
                             */
                            fun id(id: String) = id(JsonField.of(id))

                            /**
                             * Sets [Builder.id] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.id] with a well-typed [String] value
                             * instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun id(id: JsonField<String>) = apply { this.id = id }

                            /**
                             * Aliases: Item title. Group: Lists and pickers. Usage: Map it to the
                             * option's text. Name the option; never remove it.
                             */
                            fun title(title: String) = title(JsonField.of(title))

                            /**
                             * Sets [Builder.title] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.title] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun title(title: JsonField<String>) = apply { this.title = title }

                            /**
                             * Aliases: Item image. Group: Lists and pickers. Usage: Map it to the
                             * Apple list picker item image (60×60 pt, 180 px @3x). Show a picture
                             * beside the option; drop it on Viber.
                             */
                            fun image(image: String) = image(JsonField.of(image))

                            /**
                             * Sets [Builder.image] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.image] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun image(image: JsonField<String>) = apply { this.image = image }

                            /**
                             * Aliases: Item subtitle. Group: Lists and pickers. Usage: Map it to
                             * the WhatsApp list row description (72 characters) or the Apple list
                             * picker item subtitle. Add a second line to the option; drop it on
                             * Viber.
                             */
                            fun subtitle(subtitle: String) = subtitle(JsonField.of(subtitle))

                            /**
                             * Sets [Builder.subtitle] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.subtitle] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun subtitle(subtitle: JsonField<String>) = apply {
                                this.subtitle = subtitle
                            }

                            fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                                apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                additionalProperties.put(key, value)
                            }

                            fun putAllAdditionalProperties(
                                additionalProperties: Map<String, JsonValue>
                            ) = apply { this.additionalProperties.putAll(additionalProperties) }

                            fun removeAdditionalProperty(key: String) = apply {
                                additionalProperties.remove(key)
                            }

                            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                keys.forEach(::removeAdditionalProperty)
                            }

                            /**
                             * Returns an immutable instance of [Item].
                             *
                             * Further updates to this [Builder] will not mutate the returned
                             * instance.
                             *
                             * The following fields are required:
                             * ```java
                             * .id()
                             * .title()
                             * ```
                             *
                             * @throws IllegalStateException if any required field is unset.
                             */
                            fun build(): Item =
                                Item(
                                    checkRequired("id", id),
                                    checkRequired("title", title),
                                    image,
                                    subtitle,
                                    additionalProperties.toMutableMap(),
                                )
                        }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws SentInvalidDataException if any value type in this object doesn't
                         *   match its expected type.
                         */
                        fun validate(): Item = apply {
                            if (validated) {
                                return@apply
                            }

                            id()
                            title()
                            image()
                            subtitle()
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int =
                            (if (id.asKnown().isPresent) 1 else 0) +
                                (if (title.asKnown().isPresent) 1 else 0) +
                                (if (image.asKnown().isPresent) 1 else 0) +
                                (if (subtitle.asKnown().isPresent) 1 else 0)

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Item &&
                                id == other.id &&
                                title == other.title &&
                                image == other.image &&
                                subtitle == other.subtitle &&
                                additionalProperties == other.additionalProperties
                        }

                        private val hashCode: Int by lazy {
                            Objects.hash(id, title, image, subtitle, additionalProperties)
                        }

                        override fun hashCode(): Int = hashCode

                        override fun toString() =
                            "Item{id=$id, title=$title, image=$image, subtitle=$subtitle, additionalProperties=$additionalProperties}"
                    }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Section &&
                            items == other.items &&
                            multiple == other.multiple &&
                            title == other.title &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(items, multiple, title, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "Section{items=$items, multiple=$multiple, title=$title, additionalProperties=$additionalProperties}"
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is List &&
                        sections == other.sections &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(sections, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "List{sections=$sections, additionalProperties=$additionalProperties}"
            }

            class Location
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val latitude: JsonField<Latitude>,
                private val longitude: JsonField<Longitude>,
                private val address: JsonField<String>,
                private val name: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("latitude")
                    @ExcludeMissing
                    latitude: JsonField<Latitude> = JsonMissing.of(),
                    @JsonProperty("longitude")
                    @ExcludeMissing
                    longitude: JsonField<Longitude> = JsonMissing.of(),
                    @JsonProperty("address")
                    @ExcludeMissing
                    address: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
                ) : this(latitude, longitude, address, name, mutableMapOf())

                /**
                 * Aliases: none. Group: Location and contact. Usage: Map it to the location's
                 * latitude. Place the pin; never remove it. May be a variable ({{name}}) filled
                 * with a number per send.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun latitude(): Latitude = latitude.getRequired("latitude")

                /**
                 * Aliases: none. Group: Location and contact. Usage: Map it to the location's
                 * longitude. Place the pin; never remove it. May be a variable ({{name}}) filled
                 * with a number per send.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun longitude(): Longitude = longitude.getRequired("longitude")

                /**
                 * Aliases: Venue address. Group: Location and contact. Usage: Map it to the place's
                 * address (a Telegram venue's address). Describe where the place is; drop it where
                 * a channel shows the pin only.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun address(): Optional<String> = address.getOptional("address")

                /**
                 * Aliases: Place name, Venue title. Group: Location and contact. Usage: Map it to
                 * the place's name (a Telegram venue's title). Name the place; drop it where a
                 * channel shows the pin only.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun name(): Optional<String> = name.getOptional("name")

                /**
                 * Returns the raw JSON value of [latitude].
                 *
                 * Unlike [latitude], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("latitude")
                @ExcludeMissing
                fun _latitude(): JsonField<Latitude> = latitude

                /**
                 * Returns the raw JSON value of [longitude].
                 *
                 * Unlike [longitude], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("longitude")
                @ExcludeMissing
                fun _longitude(): JsonField<Longitude> = longitude

                /**
                 * Returns the raw JSON value of [address].
                 *
                 * Unlike [address], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("address") @ExcludeMissing fun _address(): JsonField<String> = address

                /**
                 * Returns the raw JSON value of [name].
                 *
                 * Unlike [name], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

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
                     * Returns a mutable builder for constructing an instance of [Location].
                     *
                     * The following fields are required:
                     * ```java
                     * .latitude()
                     * .longitude()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Location]. */
                class Builder internal constructor() {

                    private var latitude: JsonField<Latitude>? = null
                    private var longitude: JsonField<Longitude>? = null
                    private var address: JsonField<String> = JsonMissing.of()
                    private var name: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(location: Location) = apply {
                        latitude = location.latitude
                        longitude = location.longitude
                        address = location.address
                        name = location.name
                        additionalProperties = location.additionalProperties.toMutableMap()
                    }

                    /**
                     * Aliases: none. Group: Location and contact. Usage: Map it to the location's
                     * latitude. Place the pin; never remove it. May be a variable ({{name}}) filled
                     * with a number per send.
                     */
                    fun latitude(latitude: Latitude) = latitude(JsonField.of(latitude))

                    /**
                     * Sets [Builder.latitude] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.latitude] with a well-typed [Latitude] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun latitude(latitude: JsonField<Latitude>) = apply { this.latitude = latitude }

                    /** Alias for calling [latitude] with `Latitude.ofNumber(number)`. */
                    fun latitude(number: Double) = latitude(Latitude.ofNumber(number))

                    /** Alias for calling [latitude] with `Latitude.ofString(string)`. */
                    fun latitude(string: String) = latitude(Latitude.ofString(string))

                    /**
                     * Aliases: none. Group: Location and contact. Usage: Map it to the location's
                     * longitude. Place the pin; never remove it. May be a variable ({{name}})
                     * filled with a number per send.
                     */
                    fun longitude(longitude: Longitude) = longitude(JsonField.of(longitude))

                    /**
                     * Sets [Builder.longitude] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.longitude] with a well-typed [Longitude]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun longitude(longitude: JsonField<Longitude>) = apply {
                        this.longitude = longitude
                    }

                    /** Alias for calling [longitude] with `Longitude.ofNumber(number)`. */
                    fun longitude(number: Double) = longitude(Longitude.ofNumber(number))

                    /** Alias for calling [longitude] with `Longitude.ofString(string)`. */
                    fun longitude(string: String) = longitude(Longitude.ofString(string))

                    /**
                     * Aliases: Venue address. Group: Location and contact. Usage: Map it to the
                     * place's address (a Telegram venue's address). Describe where the place is;
                     * drop it where a channel shows the pin only.
                     */
                    fun address(address: String) = address(JsonField.of(address))

                    /**
                     * Sets [Builder.address] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.address] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun address(address: JsonField<String>) = apply { this.address = address }

                    /**
                     * Aliases: Place name, Venue title. Group: Location and contact. Usage: Map it
                     * to the place's name (a Telegram venue's title). Name the place; drop it where
                     * a channel shows the pin only.
                     */
                    fun name(name: String) = name(JsonField.of(name))

                    /**
                     * Sets [Builder.name] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.name] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun name(name: JsonField<String>) = apply { this.name = name }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Location].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .latitude()
                     * .longitude()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Location =
                        Location(
                            checkRequired("latitude", latitude),
                            checkRequired("longitude", longitude),
                            address,
                            name,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws SentInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Location = apply {
                    if (validated) {
                        return@apply
                    }

                    latitude().validate()
                    longitude().validate()
                    address()
                    name()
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
                    (latitude.asKnown().getOrNull()?.validity() ?: 0) +
                        (longitude.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (address.asKnown().isPresent) 1 else 0) +
                        (if (name.asKnown().isPresent) 1 else 0)

                /**
                 * Aliases: none. Group: Location and contact. Usage: Map it to the location's
                 * latitude. Place the pin; never remove it. May be a variable ({{name}}) filled
                 * with a number per send.
                 */
                @JsonDeserialize(using = Latitude.Deserializer::class)
                @JsonSerialize(using = Latitude.Serializer::class)
                class Latitude
                private constructor(
                    private val number: Double? = null,
                    private val string: String? = null,
                    private val _json: JsonValue? = null,
                ) {

                    fun number(): Optional<Double> = Optional.ofNullable(number)

                    /**
                     * A variable standing for a whole value, filled per send: the same names as
                     * template.variables.
                     */
                    fun string(): Optional<String> = Optional.ofNullable(string)

                    fun isNumber(): Boolean = number != null

                    fun isString(): Boolean = string != null

                    fun asNumber(): Double = number.getOrThrow("number")

                    /**
                     * A variable standing for a whole value, filled per send: the same names as
                     * template.variables.
                     */
                    fun asString(): String = string.getOrThrow("string")

                    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

                    /**
                     * Maps this instance's current variant to a value of type [T] using the given
                     * [visitor].
                     *
                     * Note that this method is _not_ forwards compatible with new variants from the
                     * API, unless [visitor] overrides [Visitor.unknown]. To handle variants not
                     * known to this version of the SDK gracefully, consider overriding
                     * [Visitor.unknown]:
                     * ```java
                     * import dm.sent.core.JsonValue;
                     * import java.util.Optional;
                     *
                     * Optional<String> result = latitude.accept(new Latitude.Visitor<Optional<String>>() {
                     *     @Override
                     *     public Optional<String> visitNumber(Double number) {
                     *         return Optional.of(number.toString());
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
                            number != null -> visitor.visitNumber(number)
                            string != null -> visitor.visitString(string)
                            else -> visitor.unknown(_json)
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws SentInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Latitude = apply {
                        if (validated) {
                            return@apply
                        }

                        accept(
                            object : Visitor<Unit> {
                                override fun visitNumber(number: Double) {}

                                override fun visitString(string: String) {}
                            }
                        )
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
                        accept(
                            object : Visitor<Int> {
                                override fun visitNumber(number: Double) = 1

                                override fun visitString(string: String) = 1

                                override fun unknown(json: JsonValue?) = 0
                            }
                        )

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Latitude && number == other.number && string == other.string
                    }

                    override fun hashCode(): Int = Objects.hash(number, string)

                    override fun toString(): String =
                        when {
                            number != null -> "Latitude{number=$number}"
                            string != null -> "Latitude{string=$string}"
                            _json != null -> "Latitude{_unknown=$_json}"
                            else -> throw IllegalStateException("Invalid Latitude")
                        }

                    companion object {

                        @JvmStatic fun ofNumber(number: Double) = Latitude(number = number)

                        /**
                         * A variable standing for a whole value, filled per send: the same names as
                         * template.variables.
                         */
                        @JvmStatic fun ofString(string: String) = Latitude(string = string)
                    }

                    /**
                     * An interface that defines how to map each variant of [Latitude] to a value of
                     * type [T].
                     */
                    interface Visitor<out T> {

                        fun visitNumber(number: Double): T

                        /**
                         * A variable standing for a whole value, filled per send: the same names as
                         * template.variables.
                         */
                        fun visitString(string: String): T

                        /**
                         * Maps an unknown variant of [Latitude] to a value of type [T].
                         *
                         * An instance of [Latitude] can contain an unknown variant if it was
                         * deserialized from data that doesn't match any known variant. For example,
                         * if the SDK is on an older version than the API, then the API may respond
                         * with new variants that the SDK is unaware of.
                         *
                         * @throws SentInvalidDataException in the default implementation.
                         */
                        fun unknown(json: JsonValue?): T {
                            throw SentInvalidDataException("Unknown Latitude: $json")
                        }
                    }

                    internal class Deserializer : BaseDeserializer<Latitude>(Latitude::class) {

                        override fun ObjectCodec.deserialize(node: JsonNode): Latitude {
                            val json = JsonValue.fromJsonNode(node)

                            val bestMatches =
                                sequenceOf(
                                        tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                            Latitude(string = it, _json = json)
                                        },
                                        tryDeserialize(node, jacksonTypeRef<Double>())?.let {
                                            Latitude(number = it, _json = json)
                                        },
                                    )
                                    .filterNotNull()
                                    .allMaxBy { it.validity() }
                                    .toList()
                            return when (bestMatches.size) {
                                // This can happen if what we're deserializing is completely
                                // incompatible with all the possible variants (e.g. deserializing
                                // from boolean).
                                0 -> Latitude(_json = json)
                                1 -> bestMatches.single()
                                // If there's more than one match with the highest validity, then
                                // use the first completely valid match, or simply the first match
                                // if none are completely valid.
                                else ->
                                    bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                            }
                        }
                    }

                    internal class Serializer : BaseSerializer<Latitude>(Latitude::class) {

                        override fun serialize(
                            value: Latitude,
                            generator: JsonGenerator,
                            provider: SerializerProvider,
                        ) {
                            when {
                                value.number != null -> generator.writeObject(value.number)
                                value.string != null -> generator.writeObject(value.string)
                                value._json != null -> generator.writeObject(value._json)
                                else -> throw IllegalStateException("Invalid Latitude")
                            }
                        }
                    }
                }

                /**
                 * Aliases: none. Group: Location and contact. Usage: Map it to the location's
                 * longitude. Place the pin; never remove it. May be a variable ({{name}}) filled
                 * with a number per send.
                 */
                @JsonDeserialize(using = Longitude.Deserializer::class)
                @JsonSerialize(using = Longitude.Serializer::class)
                class Longitude
                private constructor(
                    private val number: Double? = null,
                    private val string: String? = null,
                    private val _json: JsonValue? = null,
                ) {

                    fun number(): Optional<Double> = Optional.ofNullable(number)

                    /**
                     * A variable standing for a whole value, filled per send: the same names as
                     * template.variables.
                     */
                    fun string(): Optional<String> = Optional.ofNullable(string)

                    fun isNumber(): Boolean = number != null

                    fun isString(): Boolean = string != null

                    fun asNumber(): Double = number.getOrThrow("number")

                    /**
                     * A variable standing for a whole value, filled per send: the same names as
                     * template.variables.
                     */
                    fun asString(): String = string.getOrThrow("string")

                    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

                    /**
                     * Maps this instance's current variant to a value of type [T] using the given
                     * [visitor].
                     *
                     * Note that this method is _not_ forwards compatible with new variants from the
                     * API, unless [visitor] overrides [Visitor.unknown]. To handle variants not
                     * known to this version of the SDK gracefully, consider overriding
                     * [Visitor.unknown]:
                     * ```java
                     * import dm.sent.core.JsonValue;
                     * import java.util.Optional;
                     *
                     * Optional<String> result = longitude.accept(new Longitude.Visitor<Optional<String>>() {
                     *     @Override
                     *     public Optional<String> visitNumber(Double number) {
                     *         return Optional.of(number.toString());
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
                            number != null -> visitor.visitNumber(number)
                            string != null -> visitor.visitString(string)
                            else -> visitor.unknown(_json)
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws SentInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Longitude = apply {
                        if (validated) {
                            return@apply
                        }

                        accept(
                            object : Visitor<Unit> {
                                override fun visitNumber(number: Double) {}

                                override fun visitString(string: String) {}
                            }
                        )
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
                        accept(
                            object : Visitor<Int> {
                                override fun visitNumber(number: Double) = 1

                                override fun visitString(string: String) = 1

                                override fun unknown(json: JsonValue?) = 0
                            }
                        )

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Longitude &&
                            number == other.number &&
                            string == other.string
                    }

                    override fun hashCode(): Int = Objects.hash(number, string)

                    override fun toString(): String =
                        when {
                            number != null -> "Longitude{number=$number}"
                            string != null -> "Longitude{string=$string}"
                            _json != null -> "Longitude{_unknown=$_json}"
                            else -> throw IllegalStateException("Invalid Longitude")
                        }

                    companion object {

                        @JvmStatic fun ofNumber(number: Double) = Longitude(number = number)

                        /**
                         * A variable standing for a whole value, filled per send: the same names as
                         * template.variables.
                         */
                        @JvmStatic fun ofString(string: String) = Longitude(string = string)
                    }

                    /**
                     * An interface that defines how to map each variant of [Longitude] to a value
                     * of type [T].
                     */
                    interface Visitor<out T> {

                        fun visitNumber(number: Double): T

                        /**
                         * A variable standing for a whole value, filled per send: the same names as
                         * template.variables.
                         */
                        fun visitString(string: String): T

                        /**
                         * Maps an unknown variant of [Longitude] to a value of type [T].
                         *
                         * An instance of [Longitude] can contain an unknown variant if it was
                         * deserialized from data that doesn't match any known variant. For example,
                         * if the SDK is on an older version than the API, then the API may respond
                         * with new variants that the SDK is unaware of.
                         *
                         * @throws SentInvalidDataException in the default implementation.
                         */
                        fun unknown(json: JsonValue?): T {
                            throw SentInvalidDataException("Unknown Longitude: $json")
                        }
                    }

                    internal class Deserializer : BaseDeserializer<Longitude>(Longitude::class) {

                        override fun ObjectCodec.deserialize(node: JsonNode): Longitude {
                            val json = JsonValue.fromJsonNode(node)

                            val bestMatches =
                                sequenceOf(
                                        tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                            Longitude(string = it, _json = json)
                                        },
                                        tryDeserialize(node, jacksonTypeRef<Double>())?.let {
                                            Longitude(number = it, _json = json)
                                        },
                                    )
                                    .filterNotNull()
                                    .allMaxBy { it.validity() }
                                    .toList()
                            return when (bestMatches.size) {
                                // This can happen if what we're deserializing is completely
                                // incompatible with all the possible variants (e.g. deserializing
                                // from boolean).
                                0 -> Longitude(_json = json)
                                1 -> bestMatches.single()
                                // If there's more than one match with the highest validity, then
                                // use the first completely valid match, or simply the first match
                                // if none are completely valid.
                                else ->
                                    bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                            }
                        }
                    }

                    internal class Serializer : BaseSerializer<Longitude>(Longitude::class) {

                        override fun serialize(
                            value: Longitude,
                            generator: JsonGenerator,
                            provider: SerializerProvider,
                        ) {
                            when {
                                value.number != null -> generator.writeObject(value.number)
                                value.string != null -> generator.writeObject(value.string)
                                value._json != null -> generator.writeObject(value._json)
                                else -> throw IllegalStateException("Invalid Longitude")
                            }
                        }
                    }
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Location &&
                        latitude == other.latitude &&
                        longitude == other.longitude &&
                        address == other.address &&
                        name == other.name &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(latitude, longitude, address, name, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Location{latitude=$latitude, longitude=$longitude, address=$address, name=$name, additionalProperties=$additionalProperties}"
            }

            class Media
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val type: JsonField<Type>,
                private val url: JsonField<Url>,
                private val thumbnail: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                    @JsonProperty("url") @ExcludeMissing url: JsonField<Url> = JsonMissing.of(),
                    @JsonProperty("thumbnail")
                    @ExcludeMissing
                    thumbnail: JsonField<String> = JsonMissing.of(),
                ) : this(type, url, thumbnail, mutableMapOf())

                /**
                 * Aliases: Picture, Photos (image); File (document); GIF (animation); Voice note
                 * (voice). Group: Media attachments. Usage: Read it to pick the channel's media
                 * kind. Show the file the right way; where a channel lacks the kind, fall back
                 * (voice and videoNote to audio and video, livePhoto to image, animation to video)
                 * or drop the item.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun type(): Type = type.getRequired("type")

                /**
                 * Aliases: Media URL. Group: Media attachments. Usage: Read it to fetch or upload
                 * the file for the channel. Point to the file; never remove it. May be a variable
                 * alone ({{name}}) or contain variables, filled per send, so an approved template
                 * can send a different file each time.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun url(): Url = url.getRequired("url")

                /**
                 * Aliases: Thumbnail. Group: Media attachments. Usage: Map it to the RCS thumbnail
                 * or the Viber video thumbnail. Show a preview while the file loads; drop it where
                 * a channel makes its own.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun thumbnail(): Optional<String> = thumbnail.getOptional("thumbnail")

                /**
                 * Returns the raw JSON value of [type].
                 *
                 * Unlike [type], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

                /**
                 * Returns the raw JSON value of [url].
                 *
                 * Unlike [url], this method doesn't throw if the JSON field has an unexpected type.
                 */
                @JsonProperty("url") @ExcludeMissing fun _url(): JsonField<Url> = url

                /**
                 * Returns the raw JSON value of [thumbnail].
                 *
                 * Unlike [thumbnail], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("thumbnail")
                @ExcludeMissing
                fun _thumbnail(): JsonField<String> = thumbnail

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
                     * Returns a mutable builder for constructing an instance of [Media].
                     *
                     * The following fields are required:
                     * ```java
                     * .type()
                     * .url()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Media]. */
                class Builder internal constructor() {

                    private var type: JsonField<Type>? = null
                    private var url: JsonField<Url>? = null
                    private var thumbnail: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(media: Media) = apply {
                        type = media.type
                        url = media.url
                        thumbnail = media.thumbnail
                        additionalProperties = media.additionalProperties.toMutableMap()
                    }

                    /**
                     * Aliases: Picture, Photos (image); File (document); GIF (animation); Voice
                     * note (voice). Group: Media attachments. Usage: Read it to pick the channel's
                     * media kind. Show the file the right way; where a channel lacks the kind, fall
                     * back (voice and videoNote to audio and video, livePhoto to image, animation
                     * to video) or drop the item.
                     */
                    fun type(type: Type) = type(JsonField.of(type))

                    /**
                     * Sets [Builder.type] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.type] with a well-typed [Type] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun type(type: JsonField<Type>) = apply { this.type = type }

                    /**
                     * Aliases: Media URL. Group: Media attachments. Usage: Read it to fetch or
                     * upload the file for the channel. Point to the file; never remove it. May be a
                     * variable alone ({{name}}) or contain variables, filled per send, so an
                     * approved template can send a different file each time.
                     */
                    fun url(url: Url) = url(JsonField.of(url))

                    /**
                     * Sets [Builder.url] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.url] with a well-typed [Url] value instead.
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun url(url: JsonField<Url>) = apply { this.url = url }

                    /** Alias for calling [url] with `Url.ofJsonValue(jsonValue)`. */
                    fun url(jsonValue: JsonValue) = url(Url.ofJsonValue(jsonValue))

                    /** Alias for calling [url] with `Url.ofString(string)`. */
                    fun url(string: String) = url(Url.ofString(string))

                    /**
                     * Aliases: Thumbnail. Group: Media attachments. Usage: Map it to the RCS
                     * thumbnail or the Viber video thumbnail. Show a preview while the file loads;
                     * drop it where a channel makes its own.
                     */
                    fun thumbnail(thumbnail: String) = thumbnail(JsonField.of(thumbnail))

                    /**
                     * Sets [Builder.thumbnail] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.thumbnail] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun thumbnail(thumbnail: JsonField<String>) = apply {
                        this.thumbnail = thumbnail
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Media].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .type()
                     * .url()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Media =
                        Media(
                            checkRequired("type", type),
                            checkRequired("url", url),
                            thumbnail,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws SentInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Media = apply {
                    if (validated) {
                        return@apply
                    }

                    type().validate()
                    url().validate()
                    thumbnail()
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
                    (type.asKnown().getOrNull()?.validity() ?: 0) +
                        (url.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (thumbnail.asKnown().isPresent) 1 else 0)

                /**
                 * Aliases: Picture, Photos (image); File (document); GIF (animation); Voice note
                 * (voice). Group: Media attachments. Usage: Read it to pick the channel's media
                 * kind. Show the file the right way; where a channel lacks the kind, fall back
                 * (voice and videoNote to audio and video, livePhoto to image, animation to video)
                 * or drop the item.
                 */
                class Type @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val IMAGE = of("image")

                        @JvmField val VIDEO = of("video")

                        @JvmField val AUDIO = of("audio")

                        @JvmField val DOCUMENT = of("document")

                        @JvmField val ANIMATION = of("animation")

                        @JvmField val STICKER = of("sticker")

                        @JvmField val VOICE = of("voice")

                        @JvmField val VIDEO_NOTE = of("videoNote")

                        @JvmField val LIVE_PHOTO = of("livePhoto")

                        @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                    }

                    /** An enum containing [Type]'s known values. */
                    enum class Known {
                        IMAGE,
                        VIDEO,
                        AUDIO,
                        DOCUMENT,
                        ANIMATION,
                        STICKER,
                        VOICE,
                        VIDEO_NOTE,
                        LIVE_PHOTO,
                    }

                    /**
                     * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Type] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        IMAGE,
                        VIDEO,
                        AUDIO,
                        DOCUMENT,
                        ANIMATION,
                        STICKER,
                        VOICE,
                        VIDEO_NOTE,
                        LIVE_PHOTO,
                        /**
                         * An enum member indicating that [Type] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            IMAGE -> Value.IMAGE
                            VIDEO -> Value.VIDEO
                            AUDIO -> Value.AUDIO
                            DOCUMENT -> Value.DOCUMENT
                            ANIMATION -> Value.ANIMATION
                            STICKER -> Value.STICKER
                            VOICE -> Value.VOICE
                            VIDEO_NOTE -> Value.VIDEO_NOTE
                            LIVE_PHOTO -> Value.LIVE_PHOTO
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws SentInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            IMAGE -> Known.IMAGE
                            VIDEO -> Known.VIDEO
                            AUDIO -> Known.AUDIO
                            DOCUMENT -> Known.DOCUMENT
                            ANIMATION -> Known.ANIMATION
                            STICKER -> Known.STICKER
                            VOICE -> Known.VOICE
                            VIDEO_NOTE -> Known.VIDEO_NOTE
                            LIVE_PHOTO -> Known.LIVE_PHOTO
                            else -> throw SentInvalidDataException("Unknown Type: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws SentInvalidDataException if this class instance's value does not have
                     *   the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            SentInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws SentInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Type = apply {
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
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Type && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                /**
                 * Aliases: Media URL. Group: Media attachments. Usage: Read it to fetch or upload
                 * the file for the channel. Point to the file; never remove it. May be a variable
                 * alone ({{name}}) or contain variables, filled per send, so an approved template
                 * can send a different file each time.
                 */
                @JsonDeserialize(using = Url.Deserializer::class)
                @JsonSerialize(using = Url.Serializer::class)
                class Url
                private constructor(
                    private val jsonValue: JsonValue? = null,
                    private val string: String? = null,
                    private val _json: JsonValue? = null,
                ) {

                    fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

                    /**
                     * A variable standing for a whole value, filled per send: the same names as
                     * template.variables.
                     */
                    fun string(): Optional<String> = Optional.ofNullable(string)

                    fun isJsonValue(): Boolean = jsonValue != null

                    fun isString(): Boolean = string != null

                    fun asJsonValue(): JsonValue = jsonValue.getOrThrow("jsonValue")

                    /**
                     * A variable standing for a whole value, filled per send: the same names as
                     * template.variables.
                     */
                    fun asString(): String = string.getOrThrow("string")

                    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

                    /**
                     * Maps this instance's current variant to a value of type [T] using the given
                     * [visitor].
                     *
                     * Note that this method is _not_ forwards compatible with new variants from the
                     * API, unless [visitor] overrides [Visitor.unknown]. To handle variants not
                     * known to this version of the SDK gracefully, consider overriding
                     * [Visitor.unknown]:
                     * ```java
                     * import dm.sent.core.JsonValue;
                     * import java.util.Optional;
                     *
                     * Optional<String> result = url.accept(new Url.Visitor<Optional<String>>() {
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
                            string != null -> visitor.visitString(string)
                            else -> visitor.unknown(_json)
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws SentInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Url = apply {
                        if (validated) {
                            return@apply
                        }

                        accept(
                            object : Visitor<Unit> {
                                override fun visitJsonValue(jsonValue: JsonValue) {}

                                override fun visitString(string: String) {}
                            }
                        )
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
                        accept(
                            object : Visitor<Int> {
                                override fun visitJsonValue(jsonValue: JsonValue) = 1

                                override fun visitString(string: String) = 1

                                override fun unknown(json: JsonValue?) = 0
                            }
                        )

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Url &&
                            jsonValue == other.jsonValue &&
                            string == other.string
                    }

                    override fun hashCode(): Int = Objects.hash(jsonValue, string)

                    override fun toString(): String =
                        when {
                            jsonValue != null -> "Url{jsonValue=$jsonValue}"
                            string != null -> "Url{string=$string}"
                            _json != null -> "Url{_unknown=$_json}"
                            else -> throw IllegalStateException("Invalid Url")
                        }

                    companion object {

                        @JvmStatic
                        fun ofJsonValue(jsonValue: JsonValue) = Url(jsonValue = jsonValue)

                        /**
                         * A variable standing for a whole value, filled per send: the same names as
                         * template.variables.
                         */
                        @JvmStatic fun ofString(string: String) = Url(string = string)
                    }

                    /**
                     * An interface that defines how to map each variant of [Url] to a value of type
                     * [T].
                     */
                    interface Visitor<out T> {

                        fun visitJsonValue(jsonValue: JsonValue): T

                        /**
                         * A variable standing for a whole value, filled per send: the same names as
                         * template.variables.
                         */
                        fun visitString(string: String): T

                        /**
                         * Maps an unknown variant of [Url] to a value of type [T].
                         *
                         * An instance of [Url] can contain an unknown variant if it was
                         * deserialized from data that doesn't match any known variant. For example,
                         * if the SDK is on an older version than the API, then the API may respond
                         * with new variants that the SDK is unaware of.
                         *
                         * @throws SentInvalidDataException in the default implementation.
                         */
                        fun unknown(json: JsonValue?): T {
                            throw SentInvalidDataException("Unknown Url: $json")
                        }
                    }

                    internal class Deserializer : BaseDeserializer<Url>(Url::class) {

                        override fun ObjectCodec.deserialize(node: JsonNode): Url {
                            val json = JsonValue.fromJsonNode(node)

                            val bestMatches =
                                sequenceOf(
                                        tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                            Url(string = it, _json = json)
                                        },
                                        tryDeserialize(node, jacksonTypeRef<JsonValue>())?.let {
                                            Url(jsonValue = it, _json = json)
                                        },
                                    )
                                    .filterNotNull()
                                    .allMaxBy { it.validity() }
                                    .toList()
                            return when (bestMatches.size) {
                                // This can happen if what we're deserializing is completely
                                // incompatible with all the possible variants.
                                0 -> Url(_json = json)
                                1 -> bestMatches.single()
                                // If there's more than one match with the highest validity, then
                                // use the first completely valid match, or simply the first match
                                // if none are completely valid.
                                else ->
                                    bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                            }
                        }
                    }

                    internal class Serializer : BaseSerializer<Url>(Url::class) {

                        override fun serialize(
                            value: Url,
                            generator: JsonGenerator,
                            provider: SerializerProvider,
                        ) {
                            when {
                                value.jsonValue != null -> generator.writeObject(value.jsonValue)
                                value.string != null -> generator.writeObject(value.string)
                                value._json != null -> generator.writeObject(value._json)
                                else -> throw IllegalStateException("Invalid Url")
                            }
                        }
                    }
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Media &&
                        type == other.type &&
                        url == other.url &&
                        thumbnail == other.thumbnail &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(type, url, thumbnail, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Media{type=$type, url=$url, thumbnail=$thumbnail, additionalProperties=$additionalProperties}"
            }

            /**
             * Aliases: Limited-time offer. Group: Commerce and offers. Usage: Map it to the
             * WhatsApp limited-time offer's expiry date and countdown timer; elsewhere write the
             * expiry as a date in the body. Show how long an offer lasts; elsewhere a good
             * candidate to simplify into a date in the body.
             */
            class Offer
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val countdown: JsonField<Boolean>,
                private val expiry: JsonField<Expiry>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("countdown")
                    @ExcludeMissing
                    countdown: JsonField<Boolean> = JsonMissing.of(),
                    @JsonProperty("expiry")
                    @ExcludeMissing
                    expiry: JsonField<Expiry> = JsonMissing.of(),
                ) : this(countdown, expiry, mutableMapOf())

                /**
                 * Aliases: Countdown timer. Group: Commerce and offers. Usage: Map it to the
                 * offer's countdown timer (WhatsApp's has_expiration). Show the time left; false
                 * shows no expiry, and an offer without a countdown may leave out expiry.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun countdown(): Optional<Boolean> = countdown.getOptional("countdown")

                /**
                 * Aliases: Expiry date. Group: Commerce and offers. Usage: Map it to the offer's
                 * expiry date. Say when the offer ends. May be a variable ({{name}}) filled with an
                 * ISO 8601 date-time per send. Required unless countdown is false.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun expiry(): Optional<Expiry> = expiry.getOptional("expiry")

                /**
                 * Returns the raw JSON value of [countdown].
                 *
                 * Unlike [countdown], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("countdown")
                @ExcludeMissing
                fun _countdown(): JsonField<Boolean> = countdown

                /**
                 * Returns the raw JSON value of [expiry].
                 *
                 * Unlike [expiry], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("expiry") @ExcludeMissing fun _expiry(): JsonField<Expiry> = expiry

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

                    /** Returns a mutable builder for constructing an instance of [Offer]. */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Offer]. */
                class Builder internal constructor() {

                    private var countdown: JsonField<Boolean> = JsonMissing.of()
                    private var expiry: JsonField<Expiry> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(offer: Offer) = apply {
                        countdown = offer.countdown
                        expiry = offer.expiry
                        additionalProperties = offer.additionalProperties.toMutableMap()
                    }

                    /**
                     * Aliases: Countdown timer. Group: Commerce and offers. Usage: Map it to the
                     * offer's countdown timer (WhatsApp's has_expiration). Show the time left;
                     * false shows no expiry, and an offer without a countdown may leave out expiry.
                     */
                    fun countdown(countdown: Boolean) = countdown(JsonField.of(countdown))

                    /**
                     * Sets [Builder.countdown] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.countdown] with a well-typed [Boolean] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun countdown(countdown: JsonField<Boolean>) = apply {
                        this.countdown = countdown
                    }

                    /**
                     * Aliases: Expiry date. Group: Commerce and offers. Usage: Map it to the
                     * offer's expiry date. Say when the offer ends. May be a variable ({{name}})
                     * filled with an ISO 8601 date-time per send. Required unless countdown is
                     * false.
                     */
                    fun expiry(expiry: Expiry) = expiry(JsonField.of(expiry))

                    /**
                     * Sets [Builder.expiry] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.expiry] with a well-typed [Expiry] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun expiry(expiry: JsonField<Expiry>) = apply { this.expiry = expiry }

                    /** Alias for calling [expiry] with `Expiry.ofJsonValue(jsonValue)`. */
                    fun expiry(jsonValue: JsonValue) = expiry(Expiry.ofJsonValue(jsonValue))

                    /** Alias for calling [expiry] with `Expiry.ofString(string)`. */
                    fun expiry(string: String) = expiry(Expiry.ofString(string))

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Offer].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): Offer =
                        Offer(countdown, expiry, additionalProperties.toMutableMap())
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws SentInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Offer = apply {
                    if (validated) {
                        return@apply
                    }

                    countdown()
                    expiry().ifPresent { it.validate() }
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
                    (if (countdown.asKnown().isPresent) 1 else 0) +
                        (expiry.asKnown().getOrNull()?.validity() ?: 0)

                /**
                 * Aliases: Expiry date. Group: Commerce and offers. Usage: Map it to the offer's
                 * expiry date. Say when the offer ends. May be a variable ({{name}}) filled with an
                 * ISO 8601 date-time per send. Required unless countdown is false.
                 */
                @JsonDeserialize(using = Expiry.Deserializer::class)
                @JsonSerialize(using = Expiry.Serializer::class)
                class Expiry
                private constructor(
                    private val jsonValue: JsonValue? = null,
                    private val string: String? = null,
                    private val _json: JsonValue? = null,
                ) {

                    fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

                    /**
                     * A variable standing for a whole value, filled per send: the same names as
                     * template.variables.
                     */
                    fun string(): Optional<String> = Optional.ofNullable(string)

                    fun isJsonValue(): Boolean = jsonValue != null

                    fun isString(): Boolean = string != null

                    fun asJsonValue(): JsonValue = jsonValue.getOrThrow("jsonValue")

                    /**
                     * A variable standing for a whole value, filled per send: the same names as
                     * template.variables.
                     */
                    fun asString(): String = string.getOrThrow("string")

                    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

                    /**
                     * Maps this instance's current variant to a value of type [T] using the given
                     * [visitor].
                     *
                     * Note that this method is _not_ forwards compatible with new variants from the
                     * API, unless [visitor] overrides [Visitor.unknown]. To handle variants not
                     * known to this version of the SDK gracefully, consider overriding
                     * [Visitor.unknown]:
                     * ```java
                     * import dm.sent.core.JsonValue;
                     * import java.util.Optional;
                     *
                     * Optional<String> result = expiry.accept(new Expiry.Visitor<Optional<String>>() {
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
                            string != null -> visitor.visitString(string)
                            else -> visitor.unknown(_json)
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws SentInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Expiry = apply {
                        if (validated) {
                            return@apply
                        }

                        accept(
                            object : Visitor<Unit> {
                                override fun visitJsonValue(jsonValue: JsonValue) {}

                                override fun visitString(string: String) {}
                            }
                        )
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
                        accept(
                            object : Visitor<Int> {
                                override fun visitJsonValue(jsonValue: JsonValue) = 1

                                override fun visitString(string: String) = 1

                                override fun unknown(json: JsonValue?) = 0
                            }
                        )

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Expiry &&
                            jsonValue == other.jsonValue &&
                            string == other.string
                    }

                    override fun hashCode(): Int = Objects.hash(jsonValue, string)

                    override fun toString(): String =
                        when {
                            jsonValue != null -> "Expiry{jsonValue=$jsonValue}"
                            string != null -> "Expiry{string=$string}"
                            _json != null -> "Expiry{_unknown=$_json}"
                            else -> throw IllegalStateException("Invalid Expiry")
                        }

                    companion object {

                        @JvmStatic
                        fun ofJsonValue(jsonValue: JsonValue) = Expiry(jsonValue = jsonValue)

                        /**
                         * A variable standing for a whole value, filled per send: the same names as
                         * template.variables.
                         */
                        @JvmStatic fun ofString(string: String) = Expiry(string = string)
                    }

                    /**
                     * An interface that defines how to map each variant of [Expiry] to a value of
                     * type [T].
                     */
                    interface Visitor<out T> {

                        fun visitJsonValue(jsonValue: JsonValue): T

                        /**
                         * A variable standing for a whole value, filled per send: the same names as
                         * template.variables.
                         */
                        fun visitString(string: String): T

                        /**
                         * Maps an unknown variant of [Expiry] to a value of type [T].
                         *
                         * An instance of [Expiry] can contain an unknown variant if it was
                         * deserialized from data that doesn't match any known variant. For example,
                         * if the SDK is on an older version than the API, then the API may respond
                         * with new variants that the SDK is unaware of.
                         *
                         * @throws SentInvalidDataException in the default implementation.
                         */
                        fun unknown(json: JsonValue?): T {
                            throw SentInvalidDataException("Unknown Expiry: $json")
                        }
                    }

                    internal class Deserializer : BaseDeserializer<Expiry>(Expiry::class) {

                        override fun ObjectCodec.deserialize(node: JsonNode): Expiry {
                            val json = JsonValue.fromJsonNode(node)

                            val bestMatches =
                                sequenceOf(
                                        tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                            Expiry(string = it, _json = json)
                                        },
                                        tryDeserialize(node, jacksonTypeRef<JsonValue>())?.let {
                                            Expiry(jsonValue = it, _json = json)
                                        },
                                    )
                                    .filterNotNull()
                                    .allMaxBy { it.validity() }
                                    .toList()
                            return when (bestMatches.size) {
                                // This can happen if what we're deserializing is completely
                                // incompatible with all the possible variants.
                                0 -> Expiry(_json = json)
                                1 -> bestMatches.single()
                                // If there's more than one match with the highest validity, then
                                // use the first completely valid match, or simply the first match
                                // if none are completely valid.
                                else ->
                                    bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                            }
                        }
                    }

                    internal class Serializer : BaseSerializer<Expiry>(Expiry::class) {

                        override fun serialize(
                            value: Expiry,
                            generator: JsonGenerator,
                            provider: SerializerProvider,
                        ) {
                            when {
                                value.jsonValue != null -> generator.writeObject(value.jsonValue)
                                value.string != null -> generator.writeObject(value.string)
                                value._json != null -> generator.writeObject(value._json)
                                else -> throw IllegalStateException("Invalid Expiry")
                            }
                        }
                    }
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Offer &&
                        countdown == other.countdown &&
                        expiry == other.expiry &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(countdown, expiry, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Offer{countdown=$countdown, expiry=$expiry, additionalProperties=$additionalProperties}"
            }

            /**
             * Aliases: Message template, Templates. Group: Approved templates and free-form
             * messages. Usage: Map it to the channel's template object where one exists (WhatsApp;
             * Viber in Russia, Ukraine and Belarus) to submit for approval; free-form channels read
             * only its variables. Leave it out for a free-form message.
             */
            class Template
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val category: JsonField<Category>,
                private val name: JsonField<String>,
                private val variables: JsonField<Variables>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("category")
                    @ExcludeMissing
                    category: JsonField<Category> = JsonMissing.of(),
                    @JsonProperty("name")
                    @ExcludeMissing
                    name: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("variables")
                    @ExcludeMissing
                    variables: JsonField<Variables> = JsonMissing.of(),
                ) : this(category, name, variables, mutableMapOf())

                /**
                 * Aliases: Template category. Group: Approved templates and free-form messages.
                 * Usage: Map it to the template category for review, and check category-only
                 * features against it (a carousel is marketing only; a location header is utility
                 * and marketing only). Drop it on free-form channels.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun category(): Optional<Category> = category.getOptional("category")

                /**
                 * Aliases: Template name. Group: Approved templates and free-form messages. Usage:
                 * Map it to the template name when submitting for approval. Not used on free-form
                 * channels; drop it there.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun name(): Optional<String> = name.getOptional("name")

                /**
                 * Aliases: Variables. Group: Approved templates and free-form messages. Usage: Read
                 * it to find each {{name}} in the text and its example value; send the examples for
                 * template review and fill the real values at send time. Keep it on every channel
                 * that sends personalized text.
                 *
                 * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun variables(): Optional<Variables> = variables.getOptional("variables")

                /**
                 * Returns the raw JSON value of [category].
                 *
                 * Unlike [category], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("category")
                @ExcludeMissing
                fun _category(): JsonField<Category> = category

                /**
                 * Returns the raw JSON value of [name].
                 *
                 * Unlike [name], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

                /**
                 * Returns the raw JSON value of [variables].
                 *
                 * Unlike [variables], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("variables")
                @ExcludeMissing
                fun _variables(): JsonField<Variables> = variables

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

                    /** Returns a mutable builder for constructing an instance of [Template]. */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Template]. */
                class Builder internal constructor() {

                    private var category: JsonField<Category> = JsonMissing.of()
                    private var name: JsonField<String> = JsonMissing.of()
                    private var variables: JsonField<Variables> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(template: Template) = apply {
                        category = template.category
                        name = template.name
                        variables = template.variables
                        additionalProperties = template.additionalProperties.toMutableMap()
                    }

                    /**
                     * Aliases: Template category. Group: Approved templates and free-form messages.
                     * Usage: Map it to the template category for review, and check category-only
                     * features against it (a carousel is marketing only; a location header is
                     * utility and marketing only). Drop it on free-form channels.
                     */
                    fun category(category: Category) = category(JsonField.of(category))

                    /**
                     * Sets [Builder.category] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.category] with a well-typed [Category] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun category(category: JsonField<Category>) = apply { this.category = category }

                    /**
                     * Aliases: Template name. Group: Approved templates and free-form messages.
                     * Usage: Map it to the template name when submitting for approval. Not used on
                     * free-form channels; drop it there.
                     */
                    fun name(name: String) = name(JsonField.of(name))

                    /**
                     * Sets [Builder.name] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.name] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun name(name: JsonField<String>) = apply { this.name = name }

                    /**
                     * Aliases: Variables. Group: Approved templates and free-form messages. Usage:
                     * Read it to find each {{name}} in the text and its example value; send the
                     * examples for template review and fill the real values at send time. Keep it
                     * on every channel that sends personalized text.
                     */
                    fun variables(variables: Variables) = variables(JsonField.of(variables))

                    /**
                     * Sets [Builder.variables] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.variables] with a well-typed [Variables]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun variables(variables: JsonField<Variables>) = apply {
                        this.variables = variables
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Template].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): Template =
                        Template(category, name, variables, additionalProperties.toMutableMap())
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws SentInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Template = apply {
                    if (validated) {
                        return@apply
                    }

                    category().ifPresent { it.validate() }
                    name()
                    variables().ifPresent { it.validate() }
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
                    (category.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (name.asKnown().isPresent) 1 else 0) +
                        (variables.asKnown().getOrNull()?.validity() ?: 0)

                /**
                 * Aliases: Template category. Group: Approved templates and free-form messages.
                 * Usage: Map it to the template category for review, and check category-only
                 * features against it (a carousel is marketing only; a location header is utility
                 * and marketing only). Drop it on free-form channels.
                 */
                class Category
                @JsonCreator
                private constructor(private val value: JsonField<String>) : Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val MARKETING = of("marketing")

                        @JvmField val UTILITY = of("utility")

                        @JvmField val AUTHENTICATION = of("authentication")

                        @JvmStatic fun of(value: String) = Category(JsonField.of(value))
                    }

                    /** An enum containing [Category]'s known values. */
                    enum class Known {
                        MARKETING,
                        UTILITY,
                        AUTHENTICATION,
                    }

                    /**
                     * An enum containing [Category]'s known values, as well as an [_UNKNOWN]
                     * member.
                     *
                     * An instance of [Category] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        MARKETING,
                        UTILITY,
                        AUTHENTICATION,
                        /**
                         * An enum member indicating that [Category] was instantiated with an
                         * unknown value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            MARKETING -> Value.MARKETING
                            UTILITY -> Value.UTILITY
                            AUTHENTICATION -> Value.AUTHENTICATION
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws SentInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            MARKETING -> Known.MARKETING
                            UTILITY -> Known.UTILITY
                            AUTHENTICATION -> Known.AUTHENTICATION
                            else -> throw SentInvalidDataException("Unknown Category: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws SentInvalidDataException if this class instance's value does not have
                     *   the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            SentInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws SentInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Category = apply {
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
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Category && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                /**
                 * Aliases: Variables. Group: Approved templates and free-form messages. Usage: Read
                 * it to find each {{name}} in the text and its example value; send the examples for
                 * template review and fill the real values at send time. Keep it on every channel
                 * that sends personalized text.
                 */
                class Variables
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

                        /**
                         * Returns a mutable builder for constructing an instance of [Variables].
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Variables]. */
                    class Builder internal constructor() {

                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(variables: Variables) = apply {
                            additionalProperties = variables.additionalProperties.toMutableMap()
                        }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [Variables].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         */
                        fun build(): Variables = Variables(additionalProperties.toImmutable())
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws SentInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Variables = apply {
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
                        additionalProperties.count { (_, value) ->
                            !value.isNull() && !value.isMissing()
                        }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Variables &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "Variables{additionalProperties=$additionalProperties}"
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Template &&
                        category == other.category &&
                        name == other.name &&
                        variables == other.variables &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(category, name, variables, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Template{category=$category, name=$name, variables=$variables, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is StlMessage &&
                    body == other.body &&
                    stlVersion == other.stlVersion &&
                    auth == other.auth &&
                    buttons == other.buttons &&
                    card == other.card &&
                    carousel == other.carousel &&
                    contact == other.contact &&
                    footer == other.footer &&
                    format == other.format &&
                    header == other.header &&
                    link == other.link &&
                    list == other.list &&
                    location == other.location &&
                    media == other.media &&
                    offer == other.offer &&
                    subject == other.subject &&
                    template == other.template &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    body,
                    stlVersion,
                    auth,
                    buttons,
                    card,
                    carousel,
                    contact,
                    footer,
                    format,
                    header,
                    link,
                    list,
                    location,
                    media,
                    offer,
                    subject,
                    template,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "StlMessage{body=$body, stlVersion=$stlVersion, auth=$auth, buttons=$buttons, card=$card, carousel=$carousel, contact=$contact, footer=$footer, format=$format, header=$header, link=$link, list=$list, location=$location, media=$media, offer=$offer, subject=$subject, template=$template, additionalProperties=$additionalProperties}"
        }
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
