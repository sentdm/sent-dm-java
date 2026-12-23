// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.webhooks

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
import dm.sent.core.getOrThrow
import dm.sent.core.http.Headers
import dm.sent.core.http.QueryParams
import dm.sent.core.toImmutable
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.webhooks.MutationRequest
import dm.sent.models.webhooks.WebhookSenderProfileConfig
import dm.sent.models.webhooks.WebhookUpdateParams
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Updates an existing webhook for the authenticated customer. sender_profile, retry_count and timeout_seconds are accepted and ignored: a webhook reaches sender profiles through is_inheritable, and deliveries are retried on a fixed schedule. */
class WebhookUpdateParams private constructor(
    private val id: String?,
    private val idempotencyKey: String?,
    private val xProfileId: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,

) : Params {

    fun id(): Optional<String> = Optional.ofNullable(id)

    fun idempotencyKey(): Optional<String> = Optional.ofNullable(idempotencyKey)

    fun xProfileId(): Optional<String> = Optional.ofNullable(xProfileId)

    /**
     * Set to true to simulate this change. Validation can read live data. Rate limits and replay handling still apply.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun sandbox(): Optional<Boolean> = body.sandbox()

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun displayName(): Optional<String> = body.displayName()

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun endpointUrl(): Optional<String> = body.endpointUrl()

    /**
     * Keys must be recognized customer event parents. Values are subtype lists.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun eventFilters(): Optional<EventFilters> = body.eventFilters()

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun eventTypes(): Optional<List<EventType>> = body.eventTypes()

    /**
     * Makes this webhook inheritable by the organization's sender profiles (see create), or stops it being
     * inheritable. Omit or pass null to keep it as it is. Only a version 2 webhook can be inheritable, and never an
     * agent's.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun isInheritable(): Optional<Boolean> = body.isInheritable()

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun retryCount(): Optional<Int> = body.retryCount()

    /**
     * Accepted and ignored. A version 1 webhook keeps the sender profile selection and the copies it already
     * has, and other changes to it are still copied onto them. To reach sender profiles, set is_inheritable.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun senderProfile(): Optional<SenderProfile> = body.senderProfile()

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun timeoutSeconds(): Optional<Int> = body.timeoutSeconds()

    /**
     * Returns the raw JSON value of [sandbox].
     *
     * Unlike [sandbox], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _sandbox(): JsonField<Boolean> = body._sandbox()

    /**
     * Returns the raw JSON value of [displayName].
     *
     * Unlike [displayName], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _displayName(): JsonField<String> = body._displayName()

    /**
     * Returns the raw JSON value of [endpointUrl].
     *
     * Unlike [endpointUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _endpointUrl(): JsonField<String> = body._endpointUrl()

    /**
     * Returns the raw JSON value of [eventFilters].
     *
     * Unlike [eventFilters], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _eventFilters(): JsonField<EventFilters> = body._eventFilters()

    /**
     * Returns the raw JSON value of [eventTypes].
     *
     * Unlike [eventTypes], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _eventTypes(): JsonField<List<EventType>> = body._eventTypes()

    /**
     * Returns the raw JSON value of [isInheritable].
     *
     * Unlike [isInheritable], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _isInheritable(): JsonField<Boolean> = body._isInheritable()

    /**
     * Returns the raw JSON value of [retryCount].
     *
     * Unlike [retryCount], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _retryCount(): JsonField<Int> = body._retryCount()

    /**
     * Returns the raw JSON value of [senderProfile].
     *
     * Unlike [senderProfile], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _senderProfile(): JsonField<SenderProfile> = body._senderProfile()

    /**
     * Returns the raw JSON value of [timeoutSeconds].
     *
     * Unlike [timeoutSeconds], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _timeoutSeconds(): JsonField<Int> = body._timeoutSeconds()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic
        fun none(): WebhookUpdateParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [WebhookUpdateParams]. */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [WebhookUpdateParams]. */
    class Builder internal constructor() {

        private var id: String? = null
        private var idempotencyKey: String? = null
        private var xProfileId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(webhookUpdateParams: WebhookUpdateParams) =
            apply {
                id = webhookUpdateParams.id
                idempotencyKey = webhookUpdateParams.idempotencyKey
                xProfileId = webhookUpdateParams.xProfileId
                body = webhookUpdateParams.body.toBuilder()
                additionalHeaders = webhookUpdateParams.additionalHeaders.toBuilder()
                additionalQueryParams = webhookUpdateParams.additionalQueryParams.toBuilder()
            }

        fun id(id: String?) =
            apply {
                this.id = id
            }

        /** Alias for calling [Builder.id] with `id.orElse(null)`. */
        fun id(id: Optional<String>) = id(id.getOrNull())

        fun idempotencyKey(idempotencyKey: String?) =
            apply {
                this.idempotencyKey = idempotencyKey
            }

        /** Alias for calling [Builder.idempotencyKey] with `idempotencyKey.orElse(null)`. */
        fun idempotencyKey(idempotencyKey: Optional<String>) = idempotencyKey(idempotencyKey.getOrNull())

        fun xProfileId(xProfileId: String?) =
            apply {
                this.xProfileId = xProfileId
            }

        /** Alias for calling [Builder.xProfileId] with `xProfileId.orElse(null)`. */
        fun xProfileId(xProfileId: Optional<String>) = xProfileId(xProfileId.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately. Otherwise,
         * it's more convenient to use the top-level setters instead:
         * - [sandbox]
         * - [displayName]
         * - [endpointUrl]
         * - [eventFilters]
         * - [eventTypes]
         * - etc.
         */
        fun body(body: Body) =
            apply {
                this.body = body.toBuilder()
            }

        /** Set to true to simulate this change. Validation can read live data. Rate limits and replay handling still apply. */
        fun sandbox(sandbox: Boolean) =
            apply {
                body.sandbox(sandbox)
            }

        /**
         * Sets [Builder.sandbox] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sandbox] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sandbox(sandbox: JsonField<Boolean>) =
            apply {
                body.sandbox(sandbox)
            }

        fun displayName(displayName: String) =
            apply {
                body.displayName(displayName)
            }

        /**
         * Sets [Builder.displayName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.displayName] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun displayName(displayName: JsonField<String>) =
            apply {
                body.displayName(displayName)
            }

        fun endpointUrl(endpointUrl: String) =
            apply {
                body.endpointUrl(endpointUrl)
            }

        /**
         * Sets [Builder.endpointUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.endpointUrl] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun endpointUrl(endpointUrl: JsonField<String>) =
            apply {
                body.endpointUrl(endpointUrl)
            }

        /** Keys must be recognized customer event parents. Values are subtype lists. */
        fun eventFilters(eventFilters: EventFilters?) =
            apply {
                body.eventFilters(eventFilters)
            }

        /** Alias for calling [Builder.eventFilters] with `eventFilters.orElse(null)`. */
        fun eventFilters(eventFilters: Optional<EventFilters>) = eventFilters(eventFilters.getOrNull())

        /**
         * Sets [Builder.eventFilters] to an arbitrary JSON value.
         *
         * You should usually call [Builder.eventFilters] with a well-typed [EventFilters] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun eventFilters(eventFilters: JsonField<EventFilters>) =
            apply {
                body.eventFilters(eventFilters)
            }

        fun eventTypes(eventTypes: List<EventType>) =
            apply {
                body.eventTypes(eventTypes)
            }

        /**
         * Sets [Builder.eventTypes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.eventTypes] with a well-typed `List<EventType>` value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun eventTypes(eventTypes: JsonField<List<EventType>>) =
            apply {
                body.eventTypes(eventTypes)
            }

        /**
         * Adds a single [EventType] to [eventTypes].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addEventType(eventType: EventType) =
            apply {
                body.addEventType(eventType)
            }

        /**
         * Makes this webhook inheritable by the organization's sender profiles (see create), or stops it being
         * inheritable. Omit or pass null to keep it as it is. Only a version 2 webhook can be inheritable, and never an
         * agent's.
         */
        fun isInheritable(isInheritable: Boolean?) =
            apply {
                body.isInheritable(isInheritable)
            }

        /**
         * Alias for [Builder.isInheritable].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun isInheritable(isInheritable: Boolean) = isInheritable(isInheritable as Boolean?)

        /** Alias for calling [Builder.isInheritable] with `isInheritable.orElse(null)`. */
        fun isInheritable(isInheritable: Optional<Boolean>) = isInheritable(isInheritable.getOrNull())

        /**
         * Sets [Builder.isInheritable] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isInheritable] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun isInheritable(isInheritable: JsonField<Boolean>) =
            apply {
                body.isInheritable(isInheritable)
            }

        fun retryCount(retryCount: Int) =
            apply {
                body.retryCount(retryCount)
            }

        /**
         * Sets [Builder.retryCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.retryCount] with a well-typed [Int] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun retryCount(retryCount: JsonField<Int>) =
            apply {
                body.retryCount(retryCount)
            }

        /**
         * Accepted and ignored. A version 1 webhook keeps the sender profile selection and the copies it already
         * has, and other changes to it are still copied onto them. To reach sender profiles, set is_inheritable.
         */
        fun senderProfile(senderProfile: SenderProfile?) =
            apply {
                body.senderProfile(senderProfile)
            }

        /** Alias for calling [Builder.senderProfile] with `senderProfile.orElse(null)`. */
        fun senderProfile(senderProfile: Optional<SenderProfile>) = senderProfile(senderProfile.getOrNull())

        /**
         * Sets [Builder.senderProfile] to an arbitrary JSON value.
         *
         * You should usually call [Builder.senderProfile] with a well-typed [SenderProfile] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun senderProfile(senderProfile: JsonField<SenderProfile>) =
            apply {
                body.senderProfile(senderProfile)
            }

        /** Alias for calling [senderProfile] with `SenderProfile.ofWebhookSenderProfileConfig(webhookSenderProfileConfig)`. */
        fun senderProfile(webhookSenderProfileConfig: WebhookSenderProfileConfig) =
            apply {
                body.senderProfile(webhookSenderProfileConfig)
            }

        /** Alias for calling [senderProfile] with `SenderProfile.ofJsonValue(jsonValue)`. */
        fun senderProfile(jsonValue: JsonValue) =
            apply {
                body.senderProfile(jsonValue)
            }

        fun timeoutSeconds(timeoutSeconds: Int) =
            apply {
                body.timeoutSeconds(timeoutSeconds)
            }

        /**
         * Sets [Builder.timeoutSeconds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.timeoutSeconds] with a well-typed [Int] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun timeoutSeconds(timeoutSeconds: JsonField<Int>) =
            apply {
                body.timeoutSeconds(timeoutSeconds)
            }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.additionalProperties(additionalBodyProperties)
            }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) =
            apply {
                body.putAdditionalProperty(
                  key, value
                )
            }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) =
            apply {
                body.removeAdditionalProperty(key)
            }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) =
            apply {
                body.removeAllAdditionalProperties(keys)
            }

        fun additionalHeaders(additionalHeaders: Headers) =
            apply {
                this.additionalHeaders.clear()
                putAllAdditionalHeaders(additionalHeaders)
            }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) =
            apply {
                this.additionalHeaders.clear()
                putAllAdditionalHeaders(additionalHeaders)
            }

        fun putAdditionalHeader(name: String, value: String) =
            apply {
                additionalHeaders.put(name, value)
            }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) =
            apply {
                additionalHeaders.put(name, values)
            }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) =
            apply {
                this.additionalHeaders.putAll(additionalHeaders)
            }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) =
            apply {
                this.additionalHeaders.putAll(additionalHeaders)
            }

        fun replaceAdditionalHeaders(name: String, value: String) =
            apply {
                additionalHeaders.replace(name, value)
            }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) =
            apply {
                additionalHeaders.replace(name, values)
            }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) =
            apply {
                this.additionalHeaders.replaceAll(additionalHeaders)
            }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) =
            apply {
                this.additionalHeaders.replaceAll(additionalHeaders)
            }

        fun removeAdditionalHeaders(name: String) =
            apply {
                additionalHeaders.remove(name)
            }

        fun removeAllAdditionalHeaders(names: Set<String>) =
            apply {
                additionalHeaders.removeAll(names)
            }

        fun additionalQueryParams(additionalQueryParams: QueryParams) =
            apply {
                this.additionalQueryParams.clear()
                putAllAdditionalQueryParams(additionalQueryParams)
            }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.clear()
                putAllAdditionalQueryParams(additionalQueryParams)
            }

        fun putAdditionalQueryParam(key: String, value: String) =
            apply {
                additionalQueryParams.put(key, value)
            }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) =
            apply {
                additionalQueryParams.put(key, values)
            }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) =
            apply {
                additionalQueryParams.replace(key, value)
            }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) =
            apply {
                additionalQueryParams.replace(key, values)
            }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) =
            apply {
                additionalQueryParams.remove(key)
            }

        fun removeAllAdditionalQueryParams(keys: Set<String>) =
            apply {
                additionalQueryParams.removeAll(keys)
            }

        /**
         * Returns an immutable instance of [WebhookUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): WebhookUpdateParams =
            WebhookUpdateParams(
              id,
              idempotencyKey,
              xProfileId,
              body.build(),
              additionalHeaders.build(),
              additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> id ?: ""
            else -> ""
        }

    override fun _headers(): Headers =
        Headers.builder()
            .apply {
                idempotencyKey?.let { put("Idempotency-Key", it) }
                xProfileId?.let { put("x-profile-id", it) }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val sandbox: JsonField<Boolean>,
        private val displayName: JsonField<String>,
        private val endpointUrl: JsonField<String>,
        private val eventFilters: JsonField<EventFilters>,
        private val eventTypes: JsonField<List<EventType>>,
        private val isInheritable: JsonField<Boolean>,
        private val retryCount: JsonField<Int>,
        private val senderProfile: JsonField<SenderProfile>,
        private val timeoutSeconds: JsonField<Int>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("sandbox") @ExcludeMissing sandbox: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("display_name") @ExcludeMissing displayName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("endpoint_url") @ExcludeMissing endpointUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("event_filters") @ExcludeMissing eventFilters: JsonField<EventFilters> = JsonMissing.of(),
            @JsonProperty("event_types") @ExcludeMissing eventTypes: JsonField<List<EventType>> = JsonMissing.of(),
            @JsonProperty("is_inheritable") @ExcludeMissing isInheritable: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("retry_count") @ExcludeMissing retryCount: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("sender_profile") @ExcludeMissing senderProfile: JsonField<SenderProfile> = JsonMissing.of(),
            @JsonProperty("timeout_seconds") @ExcludeMissing timeoutSeconds: JsonField<Int> = JsonMissing.of()
        ) : this(
          sandbox,
          displayName,
          endpointUrl,
          eventFilters,
          eventTypes,
          isInheritable,
          retryCount,
          senderProfile,
          timeoutSeconds,
          mutableMapOf(),
        )

        fun toMutationRequest(): MutationRequest =
            MutationRequest.builder()
                .sandbox(sandbox)
                .build()

        /**
         * Set to true to simulate this change. Validation can read live data. Rate limits and replay handling still apply.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun sandbox(): Optional<Boolean> = sandbox.getOptional("sandbox")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun displayName(): Optional<String> = displayName.getOptional("display_name")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun endpointUrl(): Optional<String> = endpointUrl.getOptional("endpoint_url")

        /**
         * Keys must be recognized customer event parents. Values are subtype lists.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun eventFilters(): Optional<EventFilters> = eventFilters.getOptional("event_filters")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun eventTypes(): Optional<List<EventType>> = eventTypes.getOptional("event_types")

        /**
         * Makes this webhook inheritable by the organization's sender profiles (see create), or stops it being
         * inheritable. Omit or pass null to keep it as it is. Only a version 2 webhook can be inheritable, and never an
         * agent's.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun isInheritable(): Optional<Boolean> = isInheritable.getOptional("is_inheritable")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun retryCount(): Optional<Int> = retryCount.getOptional("retry_count")

        /**
         * Accepted and ignored. A version 1 webhook keeps the sender profile selection and the copies it already
         * has, and other changes to it are still copied onto them. To reach sender profiles, set is_inheritable.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun senderProfile(): Optional<SenderProfile> = senderProfile.getOptional("sender_profile")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun timeoutSeconds(): Optional<Int> = timeoutSeconds.getOptional("timeout_seconds")

        /**
         * Returns the raw JSON value of [sandbox].
         *
         * Unlike [sandbox], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("sandbox")
        @ExcludeMissing
        fun _sandbox(): JsonField<Boolean> = sandbox

        /**
         * Returns the raw JSON value of [displayName].
         *
         * Unlike [displayName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("display_name")
        @ExcludeMissing
        fun _displayName(): JsonField<String> = displayName

        /**
         * Returns the raw JSON value of [endpointUrl].
         *
         * Unlike [endpointUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("endpoint_url")
        @ExcludeMissing
        fun _endpointUrl(): JsonField<String> = endpointUrl

        /**
         * Returns the raw JSON value of [eventFilters].
         *
         * Unlike [eventFilters], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_filters")
        @ExcludeMissing
        fun _eventFilters(): JsonField<EventFilters> = eventFilters

        /**
         * Returns the raw JSON value of [eventTypes].
         *
         * Unlike [eventTypes], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event_types")
        @ExcludeMissing
        fun _eventTypes(): JsonField<List<EventType>> = eventTypes

        /**
         * Returns the raw JSON value of [isInheritable].
         *
         * Unlike [isInheritable], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("is_inheritable")
        @ExcludeMissing
        fun _isInheritable(): JsonField<Boolean> = isInheritable

        /**
         * Returns the raw JSON value of [retryCount].
         *
         * Unlike [retryCount], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("retry_count")
        @ExcludeMissing
        fun _retryCount(): JsonField<Int> = retryCount

        /**
         * Returns the raw JSON value of [senderProfile].
         *
         * Unlike [senderProfile], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("sender_profile")
        @ExcludeMissing
        fun _senderProfile(): JsonField<SenderProfile> = senderProfile

        /**
         * Returns the raw JSON value of [timeoutSeconds].
         *
         * Unlike [timeoutSeconds], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("timeout_seconds")
        @ExcludeMissing
        fun _timeoutSeconds(): JsonField<Int> = timeoutSeconds

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
          additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic
            fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var sandbox: JsonField<Boolean> = JsonMissing.of()
            private var displayName: JsonField<String> = JsonMissing.of()
            private var endpointUrl: JsonField<String> = JsonMissing.of()
            private var eventFilters: JsonField<EventFilters> = JsonMissing.of()
            private var eventTypes: JsonField<MutableList<EventType>>? = null
            private var isInheritable: JsonField<Boolean> = JsonMissing.of()
            private var retryCount: JsonField<Int> = JsonMissing.of()
            private var senderProfile: JsonField<SenderProfile> = JsonMissing.of()
            private var timeoutSeconds: JsonField<Int> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) =
                apply {
                    sandbox = body.sandbox
                    displayName = body.displayName
                    endpointUrl = body.endpointUrl
                    eventFilters = body.eventFilters
                    eventTypes = body.eventTypes.map { it.toMutableList() }
                    isInheritable = body.isInheritable
                    retryCount = body.retryCount
                    senderProfile = body.senderProfile
                    timeoutSeconds = body.timeoutSeconds
                    additionalProperties = body.additionalProperties.toMutableMap()
                }

            /** Set to true to simulate this change. Validation can read live data. Rate limits and replay handling still apply. */
            fun sandbox(sandbox: Boolean) = sandbox(JsonField.of(sandbox))

            /**
             * Sets [Builder.sandbox] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sandbox] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sandbox(sandbox: JsonField<Boolean>) =
                apply {
                    this.sandbox = sandbox
                }

            fun displayName(displayName: String) = displayName(JsonField.of(displayName))

            /**
             * Sets [Builder.displayName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.displayName] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun displayName(displayName: JsonField<String>) =
                apply {
                    this.displayName = displayName
                }

            fun endpointUrl(endpointUrl: String) = endpointUrl(JsonField.of(endpointUrl))

            /**
             * Sets [Builder.endpointUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.endpointUrl] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun endpointUrl(endpointUrl: JsonField<String>) =
                apply {
                    this.endpointUrl = endpointUrl
                }

            /** Keys must be recognized customer event parents. Values are subtype lists. */
            fun eventFilters(eventFilters: EventFilters?) = eventFilters(JsonField.ofNullable(eventFilters))

            /** Alias for calling [Builder.eventFilters] with `eventFilters.orElse(null)`. */
            fun eventFilters(eventFilters: Optional<EventFilters>) = eventFilters(eventFilters.getOrNull())

            /**
             * Sets [Builder.eventFilters] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventFilters] with a well-typed [EventFilters] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventFilters(eventFilters: JsonField<EventFilters>) =
                apply {
                    this.eventFilters = eventFilters
                }

            fun eventTypes(eventTypes: List<EventType>) = eventTypes(JsonField.of(eventTypes))

            /**
             * Sets [Builder.eventTypes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventTypes] with a well-typed `List<EventType>` value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun eventTypes(eventTypes: JsonField<List<EventType>>) =
                apply {
                    this.eventTypes = eventTypes.map { it.toMutableList() }
                }

            /**
             * Adds a single [EventType] to [eventTypes].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addEventType(eventType: EventType) =
                apply {
                    eventTypes = (eventTypes ?: JsonField.of(mutableListOf())).also {
                        checkKnown("eventTypes", it).add(eventType)
                    }
                }

            /**
             * Makes this webhook inheritable by the organization's sender profiles (see create), or stops it being
             * inheritable. Omit or pass null to keep it as it is. Only a version 2 webhook can be inheritable, and never an
             * agent's.
             */
            fun isInheritable(isInheritable: Boolean?) = isInheritable(JsonField.ofNullable(isInheritable))

            /**
             * Alias for [Builder.isInheritable].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun isInheritable(isInheritable: Boolean) = isInheritable(isInheritable as Boolean?)

            /** Alias for calling [Builder.isInheritable] with `isInheritable.orElse(null)`. */
            fun isInheritable(isInheritable: Optional<Boolean>) = isInheritable(isInheritable.getOrNull())

            /**
             * Sets [Builder.isInheritable] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isInheritable] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isInheritable(isInheritable: JsonField<Boolean>) =
                apply {
                    this.isInheritable = isInheritable
                }

            fun retryCount(retryCount: Int) = retryCount(JsonField.of(retryCount))

            /**
             * Sets [Builder.retryCount] to an arbitrary JSON value.
             *
             * You should usually call [Builder.retryCount] with a well-typed [Int] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun retryCount(retryCount: JsonField<Int>) =
                apply {
                    this.retryCount = retryCount
                }

            /**
             * Accepted and ignored. A version 1 webhook keeps the sender profile selection and the copies it already
             * has, and other changes to it are still copied onto them. To reach sender profiles, set is_inheritable.
             */
            fun senderProfile(senderProfile: SenderProfile?) = senderProfile(JsonField.ofNullable(senderProfile))

            /** Alias for calling [Builder.senderProfile] with `senderProfile.orElse(null)`. */
            fun senderProfile(senderProfile: Optional<SenderProfile>) = senderProfile(senderProfile.getOrNull())

            /**
             * Sets [Builder.senderProfile] to an arbitrary JSON value.
             *
             * You should usually call [Builder.senderProfile] with a well-typed [SenderProfile] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun senderProfile(senderProfile: JsonField<SenderProfile>) =
                apply {
                    this.senderProfile = senderProfile
                }

            /** Alias for calling [senderProfile] with `SenderProfile.ofWebhookSenderProfileConfig(webhookSenderProfileConfig)`. */
            fun senderProfile(webhookSenderProfileConfig: WebhookSenderProfileConfig) = senderProfile(SenderProfile.ofWebhookSenderProfileConfig(webhookSenderProfileConfig))

            /** Alias for calling [senderProfile] with `SenderProfile.ofJsonValue(jsonValue)`. */
            fun senderProfile(jsonValue: JsonValue) = senderProfile(SenderProfile.ofJsonValue(jsonValue))

            fun timeoutSeconds(timeoutSeconds: Int) = timeoutSeconds(JsonField.of(timeoutSeconds))

            /**
             * Sets [Builder.timeoutSeconds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.timeoutSeconds] with a well-typed [Int] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun timeoutSeconds(timeoutSeconds: JsonField<Int>) =
                apply {
                    this.timeoutSeconds = timeoutSeconds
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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Body =
                Body(
                  sandbox,
                  displayName,
                  endpointUrl,
                  eventFilters,
                  (eventTypes?: JsonMissing.of()).map { it.toImmutable() },
                  isInheritable,
                  retryCount,
                  senderProfile,
                  timeoutSeconds,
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
        fun validate(): Body =
            apply {
                if (validated) {
                  return@apply
                }

                sandbox()
                displayName()
                endpointUrl()
                eventFilters().ifPresent { it.validate() }
                eventTypes().ifPresent { it.forEach { it.validate() } }
                isInheritable()
                retryCount()
                senderProfile().ifPresent { it.validate() }
                timeoutSeconds()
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
        internal fun validity(): Int = (if (sandbox.asKnown().isPresent) 1 else 0) + (if (displayName.asKnown().isPresent) 1 else 0) + (if (endpointUrl.asKnown().isPresent) 1 else 0) + (eventFilters.asKnown().getOrNull()?.validity() ?: 0) + (eventTypes.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) + (if (isInheritable.asKnown().isPresent) 1 else 0) + (if (retryCount.asKnown().isPresent) 1 else 0) + (senderProfile.asKnown().getOrNull()?.validity() ?: 0) + (if (timeoutSeconds.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Body && sandbox == other.sandbox && displayName == other.displayName && endpointUrl == other.endpointUrl && eventFilters == other.eventFilters && eventTypes == other.eventTypes && isInheritable == other.isInheritable && retryCount == other.retryCount && senderProfile == other.senderProfile && timeoutSeconds == other.timeoutSeconds && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(sandbox, displayName, endpointUrl, eventFilters, eventTypes, isInheritable, retryCount, senderProfile, timeoutSeconds, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Body{sandbox=$sandbox, displayName=$displayName, endpointUrl=$endpointUrl, eventFilters=$eventFilters, eventTypes=$eventTypes, isInheritable=$isInheritable, retryCount=$retryCount, senderProfile=$senderProfile, timeoutSeconds=$timeoutSeconds, additionalProperties=$additionalProperties}"
    }

    /** Keys must be recognized customer event parents. Values are subtype lists. */
    class EventFilters @JsonCreator private constructor(
        @com.fasterxml.jackson.annotation.JsonValue private val additionalProperties: Map<String, JsonValue>,

    ) {

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [EventFilters]. */
            @JvmStatic
            fun builder() = Builder()
        }

        /** A builder for [EventFilters]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(eventFilters: EventFilters) =
                apply {
                    additionalProperties = eventFilters.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [EventFilters].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): EventFilters = EventFilters(additionalProperties.toImmutable())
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
        fun validate(): EventFilters =
            apply {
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
         * Returns a score indicating how many valid values are contained in this object recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int = additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is EventFilters && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "EventFilters{additionalProperties=$additionalProperties}"
    }

    class EventType @JsonCreator private constructor(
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

            @JvmField val AGENT = of("agent")

            @JvmField val CALL = of("call")

            @JvmField val CHANNEL = of("channel")

            @JvmField val CONTACT = of("contact")

            @JvmField val LINK = of("link")

            @JvmField val MESSAGE = of("message")

            @JvmField val TEMPLATES = of("templates")

            @JvmStatic fun of(value: String) = EventType(JsonField.of(value))
        }

        /** An enum containing [EventType]'s known values. */
        enum class Known {
            AGENT,
            CALL,
            CHANNEL,
            CONTACT,
            LINK,
            MESSAGE,
            TEMPLATES,
        }

        /**
         * An enum containing [EventType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [EventType] can contain an unknown value in a couple of cases:
         *
         * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
         *   an older version than the API, then the API may respond with new members that the SDK is unaware
         *   of.
         *
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            AGENT,
            CALL,
            CHANNEL,
            CONTACT,
            LINK,
            MESSAGE,
            TEMPLATES,
            /** An enum member indicating that [EventType] was instantiated with an unknown value. */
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
                AGENT -> Value.AGENT
                CALL -> Value.CALL
                CHANNEL -> Value.CHANNEL
                CONTACT -> Value.CONTACT
                LINK -> Value.LINK
                MESSAGE -> Value.MESSAGE
                TEMPLATES -> Value.TEMPLATES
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
                AGENT -> Known.AGENT
                CALL -> Known.CALL
                CHANNEL -> Known.CHANNEL
                CONTACT -> Known.CONTACT
                LINK -> Known.LINK
                MESSAGE -> Known.MESSAGE
                TEMPLATES -> Known.TEMPLATES
                else -> throw SentInvalidDataException("Unknown EventType: $value")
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
        fun validate(): EventType =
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

          return other is EventType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Accepted and ignored. A version 1 webhook keeps the sender profile selection and the copies it already
     * has, and other changes to it are still copied onto them. To reach sender profiles, set is_inheritable.
     */
    @JsonDeserialize(using = SenderProfile.Deserializer::class)
    @JsonSerialize(using = SenderProfile.Serializer::class)
    class SenderProfile private constructor(
        private val webhookSenderProfileConfig: WebhookSenderProfileConfig? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /** Request-only, accepted and ignored: the selection sender profile copies of a webhook once received. */
        fun webhookSenderProfileConfig(): Optional<WebhookSenderProfileConfig> = Optional.ofNullable(webhookSenderProfileConfig)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isWebhookSenderProfileConfig(): Boolean = webhookSenderProfileConfig != null

        fun isJsonValue(): Boolean = jsonValue != null

        /** Request-only, accepted and ignored: the selection sender profile copies of a webhook once received. */
        fun asWebhookSenderProfileConfig(): WebhookSenderProfileConfig = webhookSenderProfileConfig.getOrThrow("webhookSenderProfileConfig")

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
         * Optional<String> result = senderProfile.accept(new SenderProfile.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitWebhookSenderProfileConfig(WebhookSenderProfileConfig webhookSenderProfileConfig) {
         *         return Optional.of(webhookSenderProfileConfig.toString());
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
                webhookSenderProfileConfig != null -> visitor.visitWebhookSenderProfileConfig(webhookSenderProfileConfig)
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
        fun validate(): SenderProfile =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitWebhookSenderProfileConfig(webhookSenderProfileConfig: WebhookSenderProfileConfig) {
                      webhookSenderProfileConfig.validate()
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
                override fun visitWebhookSenderProfileConfig(webhookSenderProfileConfig: WebhookSenderProfileConfig) = webhookSenderProfileConfig.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is SenderProfile && webhookSenderProfileConfig == other.webhookSenderProfileConfig && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(webhookSenderProfileConfig, jsonValue)

        override fun toString(): String =
            when {
                webhookSenderProfileConfig != null -> "SenderProfile{webhookSenderProfileConfig=$webhookSenderProfileConfig}"
                jsonValue != null -> "SenderProfile{jsonValue=$jsonValue}"
                _json != null -> "SenderProfile{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid SenderProfile")
            }

        companion object {

            /** Request-only, accepted and ignored: the selection sender profile copies of a webhook once received. */
            @JvmStatic
            fun ofWebhookSenderProfileConfig(webhookSenderProfileConfig: WebhookSenderProfileConfig) = SenderProfile(webhookSenderProfileConfig = webhookSenderProfileConfig)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = SenderProfile(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [SenderProfile] to a value of type [T]. */
        interface Visitor<out T> {

            /** Request-only, accepted and ignored: the selection sender profile copies of a webhook once received. */
            fun visitWebhookSenderProfileConfig(webhookSenderProfileConfig: WebhookSenderProfileConfig): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [SenderProfile] to a value of type [T].
             *
             * An instance of [SenderProfile] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown SenderProfile: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<SenderProfile>(SenderProfile::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): SenderProfile {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<WebhookSenderProfileConfig>())
                          ?.let {
                              SenderProfile(webhookSenderProfileConfig = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              SenderProfile(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> SenderProfile(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<SenderProfile>(SenderProfile::class) {

            override fun serialize(value: SenderProfile, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.webhookSenderProfileConfig != null -> generator.writeObject(value.webhookSenderProfileConfig)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid SenderProfile")
              }
            }
        }
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is WebhookUpdateParams && id == other.id && idempotencyKey == other.idempotencyKey && xProfileId == other.xProfileId && body == other.body && additionalHeaders == other.additionalHeaders && additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(id, idempotencyKey, xProfileId, body, additionalHeaders, additionalQueryParams)

    override fun toString() = "WebhookUpdateParams{id=$id, idempotencyKey=$idempotencyKey, xProfileId=$xProfileId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
