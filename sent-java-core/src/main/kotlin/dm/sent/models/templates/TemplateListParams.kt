// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import dm.sent.core.Params
import dm.sent.core.http.Headers
import dm.sent.core.http.QueryParams
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Retrieves a paginated list of message templates for the authenticated customer. Supports
 * filtering by status, category, and search term. Each template's `channel_statuses` says where it
 * stands on each channel it was submitted for; `definition` is what the template sends now, null
 * for a template written as content (STL) until a version is approved. `GET /v3/templates/{id}` has
 * its versions and their content. `created_by_agent_id` lists the templates one agent created;
 * `created_by_agent_id=none` lists the templates no agent created. Every caller, a deployed agent
 * included, lists and can use every template of its account; the filter only narrows the list.
 */
class TemplateListParams
private constructor(
    private val category: String?,
    private val createdByAgentId: String?,
    private val isWelcomePlayground: Boolean?,
    private val page: Int?,
    private val pageSize: Int?,
    private val search: String?,
    private val status: String?,
    private val xProfileId: String?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** Optional category filter: MARKETING, UTILITY, AUTHENTICATION */
    fun category(): Optional<String> = Optional.ofNullable(category)

    /**
     * Optional creator filter: an agent id lists the templates that agent created; `none` lists the
     * templates no agent created, which every agent of the account can use.
     */
    fun createdByAgentId(): Optional<String> = Optional.ofNullable(createdByAgentId)

    /**
     * Accepted and ignored. It used to filter on the welcome-playground marker inside a template's
     * LOB details; that filter is gone and nothing reads this value, so sending it neither narrows
     * nor widens the result. Retained only so a client still passing is_welcome_playground keeps
     * binding instead of the request shape changing under it.
     */
    fun isWelcomePlayground(): Optional<Boolean> = Optional.ofNullable(isWelcomePlayground)

    /** Page number (1-indexed) */
    fun page(): Optional<Int> = Optional.ofNullable(page)

    /** Number of items per page */
    fun pageSize(): Optional<Int> = Optional.ofNullable(pageSize)

    /** Optional search term for filtering templates */
    fun search(): Optional<String> = Optional.ofNullable(search)

    /** Optional status filter: APPROVED, PENDING, REJECTED */
    fun status(): Optional<String> = Optional.ofNullable(status)

    fun xProfileId(): Optional<String> = Optional.ofNullable(xProfileId)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): TemplateListParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [TemplateListParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [TemplateListParams]. */
    class Builder internal constructor() {

        private var category: String? = null
        private var createdByAgentId: String? = null
        private var isWelcomePlayground: Boolean? = null
        private var page: Int? = null
        private var pageSize: Int? = null
        private var search: String? = null
        private var status: String? = null
        private var xProfileId: String? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(templateListParams: TemplateListParams) = apply {
            category = templateListParams.category
            createdByAgentId = templateListParams.createdByAgentId
            isWelcomePlayground = templateListParams.isWelcomePlayground
            page = templateListParams.page
            pageSize = templateListParams.pageSize
            search = templateListParams.search
            status = templateListParams.status
            xProfileId = templateListParams.xProfileId
            additionalHeaders = templateListParams.additionalHeaders.toBuilder()
            additionalQueryParams = templateListParams.additionalQueryParams.toBuilder()
        }

        /** Optional category filter: MARKETING, UTILITY, AUTHENTICATION */
        fun category(category: String?) = apply { this.category = category }

        /** Alias for calling [Builder.category] with `category.orElse(null)`. */
        fun category(category: Optional<String>) = category(category.getOrNull())

        /**
         * Optional creator filter: an agent id lists the templates that agent created; `none` lists
         * the templates no agent created, which every agent of the account can use.
         */
        fun createdByAgentId(createdByAgentId: String?) = apply {
            this.createdByAgentId = createdByAgentId
        }

        /** Alias for calling [Builder.createdByAgentId] with `createdByAgentId.orElse(null)`. */
        fun createdByAgentId(createdByAgentId: Optional<String>) =
            createdByAgentId(createdByAgentId.getOrNull())

        /**
         * Accepted and ignored. It used to filter on the welcome-playground marker inside a
         * template's LOB details; that filter is gone and nothing reads this value, so sending it
         * neither narrows nor widens the result. Retained only so a client still passing
         * is_welcome_playground keeps binding instead of the request shape changing under it.
         */
        fun isWelcomePlayground(isWelcomePlayground: Boolean?) = apply {
            this.isWelcomePlayground = isWelcomePlayground
        }

        /**
         * Alias for [Builder.isWelcomePlayground].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun isWelcomePlayground(isWelcomePlayground: Boolean) =
            isWelcomePlayground(isWelcomePlayground as Boolean?)

        /**
         * Alias for calling [Builder.isWelcomePlayground] with `isWelcomePlayground.orElse(null)`.
         */
        fun isWelcomePlayground(isWelcomePlayground: Optional<Boolean>) =
            isWelcomePlayground(isWelcomePlayground.getOrNull())

        /** Page number (1-indexed) */
        fun page(page: Int?) = apply { this.page = page }

        /**
         * Alias for [Builder.page].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun page(page: Int) = page(page as Int?)

        /** Alias for calling [Builder.page] with `page.orElse(null)`. */
        fun page(page: Optional<Int>) = page(page.getOrNull())

        /** Number of items per page */
        fun pageSize(pageSize: Int?) = apply { this.pageSize = pageSize }

        /**
         * Alias for [Builder.pageSize].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageSize(pageSize: Int) = pageSize(pageSize as Int?)

        /** Alias for calling [Builder.pageSize] with `pageSize.orElse(null)`. */
        fun pageSize(pageSize: Optional<Int>) = pageSize(pageSize.getOrNull())

        /** Optional search term for filtering templates */
        fun search(search: String?) = apply { this.search = search }

        /** Alias for calling [Builder.search] with `search.orElse(null)`. */
        fun search(search: Optional<String>) = search(search.getOrNull())

        /** Optional status filter: APPROVED, PENDING, REJECTED */
        fun status(status: String?) = apply { this.status = status }

        /** Alias for calling [Builder.status] with `status.orElse(null)`. */
        fun status(status: Optional<String>) = status(status.getOrNull())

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
         * Returns an immutable instance of [TemplateListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): TemplateListParams =
            TemplateListParams(
                category,
                createdByAgentId,
                isWelcomePlayground,
                page,
                pageSize,
                search,
                status,
                xProfileId,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): Headers =
        Headers.builder()
            .apply {
                xProfileId?.let { put("x-profile-id", it) }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                category?.let { put("category", it) }
                createdByAgentId?.let { put("created_by_agent_id", it) }
                isWelcomePlayground?.let { put("is_welcome_playground", it.toString()) }
                page?.let { put("page", it.toString()) }
                pageSize?.let { put("page_size", it.toString()) }
                search?.let { put("search", it) }
                status?.let { put("status", it) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TemplateListParams &&
            category == other.category &&
            createdByAgentId == other.createdByAgentId &&
            isWelcomePlayground == other.isWelcomePlayground &&
            page == other.page &&
            pageSize == other.pageSize &&
            search == other.search &&
            status == other.status &&
            xProfileId == other.xProfileId &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            category,
            createdByAgentId,
            isWelcomePlayground,
            page,
            pageSize,
            search,
            status,
            xProfileId,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "TemplateListParams{category=$category, createdByAgentId=$createdByAgentId, isWelcomePlayground=$isWelcomePlayground, page=$page, pageSize=$pageSize, search=$search, status=$status, xProfileId=$xProfileId, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
