// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.channels.markets

import dm.sent.core.Params
import dm.sent.core.checkRequired
import dm.sent.core.http.Headers
import dm.sent.core.http.QueryParams
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Reads one market you send in — its sender, where that sender stands, and everything its
 * compliance holds.
 *
 * ## What `compliance` carries
 *
 * For US 10DLC, `brand` is the registered identity and `campaigns` lists the campaigns filed under
 * it. `inherit` tells you whether each belongs to your organization. The legacy `campaign` field
 * shows only one campaign and has no `id`.
 *
 * `compliance.brand.vetting` is the brand's external vetting at The Campaign Registry, read-only:
 * `score` (0-100, the figure US carriers set 10DLC throughput by), `status` (`PENDING`, `UNSCORE`,
 * `ACTIVE`, `FAILED` or `EXPIRED`; carriers read the score of an `ACTIVE` vet only), `vetted_at`
 * and `expires_at`. It is `null` while no vetting record is held for the brand, and `score` is
 * `null` for a vet that has none yet. A profile on your organization's brand reads your
 * organization's vetting.
 *
 * Markets without a registration regime omit the brand and campaign fields. Check `documents` for
 * uploaded files.
 *
 * In any market, your answers to the fields its requirements list (`GET
 * /v3/channels/{channel}/{country}/compliance`) sit directly under `compliance`, each by the
 * field's key, beside the members above.
 *
 * ## Making corrections
 *
 * Use `PATCH` on this path for brand fields, answers and documents. Omit unchanged fields. For
 * example, to correct a brand's tax ID:
 * ```json
 * { "compliance": { "brand": { "tax_id": "12-3456789" } } }
 * ```
 *
 * The market `PATCH` rejects `compliance.campaign` and `numbers` with `400`. For US 10DLC, choose
 * the `id` of a campaign you own from `compliance.campaigns` and send the changed fields at the top
 * level of `PATCH /v3/channels/sms/US/TEN_DLC/campaigns/{campaignId}`. Once filed, a campaign can
 * be edited only when Sent requests a correction.
 *
 * Use `POST /v3/channels/sms/{country}/{type}/numbers` to add numbers or `PATCH` on that path to
 * replace the request. For US 10DLC, include `campaign_id`.
 *
 * Send `x-profile-id` with an organization key to read one of your profiles' markets.
 */
class MarketRetrieveParams
private constructor(
    private val channel: String,
    private val country: String,
    private val type: String?,
    private val xProfileId: String?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun channel(): String = channel

    fun country(): String = country

    fun type(): Optional<String> = Optional.ofNullable(type)

    fun xProfileId(): Optional<String> = Optional.ofNullable(xProfileId)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [MarketRetrieveParams].
         *
         * The following fields are required:
         * ```java
         * .channel()
         * .country()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [MarketRetrieveParams]. */
    class Builder internal constructor() {

        private var channel: String? = null
        private var country: String? = null
        private var type: String? = null
        private var xProfileId: String? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(marketRetrieveParams: MarketRetrieveParams) = apply {
            channel = marketRetrieveParams.channel
            country = marketRetrieveParams.country
            type = marketRetrieveParams.type
            xProfileId = marketRetrieveParams.xProfileId
            additionalHeaders = marketRetrieveParams.additionalHeaders.toBuilder()
            additionalQueryParams = marketRetrieveParams.additionalQueryParams.toBuilder()
        }

        fun channel(channel: String) = apply { this.channel = channel }

        fun country(country: String) = apply { this.country = country }

        fun type(type: String?) = apply { this.type = type }

        /** Alias for calling [Builder.type] with `type.orElse(null)`. */
        fun type(type: Optional<String>) = type(type.getOrNull())

        fun xProfileId(xProfileId: String?) = apply { this.xProfileId = xProfileId }

        /** Alias for calling [Builder.xProfileId] with `xProfileId.orElse(null)`. */
        fun xProfileId(xProfileId: Optional<String>) = xProfileId(xProfileId.getOrNull())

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
         * Returns an immutable instance of [MarketRetrieveParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .channel()
         * .country()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): MarketRetrieveParams =
            MarketRetrieveParams(
                checkRequired("channel", channel),
                checkRequired("country", country),
                type,
                xProfileId,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> channel
            1 -> country
            2 -> type ?: ""
            else -> ""
        }

    override fun _headers(): Headers =
        Headers.builder()
            .apply {
                xProfileId?.let { put("x-profile-id", it) }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams = additionalQueryParams

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is MarketRetrieveParams &&
            channel == other.channel &&
            country == other.country &&
            type == other.type &&
            xProfileId == other.xProfileId &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(channel, country, type, xProfileId, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "MarketRetrieveParams{channel=$channel, country=$country, type=$type, xProfileId=$xProfileId, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
