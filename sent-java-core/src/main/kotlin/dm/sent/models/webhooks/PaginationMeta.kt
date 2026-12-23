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
import dm.sent.core.ExcludeMissing
import dm.sent.core.JsonField
import dm.sent.core.JsonMissing
import dm.sent.core.JsonValue
import dm.sent.core.allMaxBy
import dm.sent.core.getOrThrow
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.webhooks.PaginationCursors
import dm.sent.models.webhooks.PaginationMeta
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Pagination metadata for list responses */
class PaginationMeta @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val cursors: JsonField<Cursors>,
    private val hasMore: JsonField<Boolean>,
    private val page: JsonField<Int>,
    private val pageSize: JsonField<Int>,
    private val totalCount: JsonField<Int>,
    private val totalPages: JsonField<Int>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("cursors") @ExcludeMissing cursors: JsonField<Cursors> = JsonMissing.of(),
        @JsonProperty("has_more") @ExcludeMissing hasMore: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("page") @ExcludeMissing page: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("page_size") @ExcludeMissing pageSize: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("total_count") @ExcludeMissing totalCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("total_pages") @ExcludeMissing totalPages: JsonField<Int> = JsonMissing.of()
    ) : this(
      cursors,
      hasMore,
      page,
      pageSize,
      totalCount,
      totalPages,
      mutableMapOf(),
    )

    /**
     * Always null. v3 pages by page and page_size; no endpoint has ever produced a
     * cursor, so nothing was ever populated here.
     *
     * Retained because every paginated v3 response published "cursors": null, and a field going
     * from null to absent is the kind of difference that is invisible until some client's schema
     * validation is stricter than ours. It is deprecated rather than removed so that stops being true on a
     * date somebody chooses.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    @Deprecated("deprecated")
    fun cursors(): Optional<Cursors> = cursors.getOptional("cursors")

    /**
     * Whether there are more pages after this one
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun hasMore(): Optional<Boolean> = hasMore.getOptional("has_more")

    /**
     * Current page number (1-indexed)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun page(): Optional<Int> = page.getOptional("page")

    /**
     * Number of items per page
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun pageSize(): Optional<Int> = pageSize.getOptional("page_size")

    /**
     * Total number of items across all pages
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun totalCount(): Optional<Int> = totalCount.getOptional("total_count")

    /**
     * Total number of pages
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun totalPages(): Optional<Int> = totalPages.getOptional("total_pages")

    /**
     * Returns the raw JSON value of [cursors].
     *
     * Unlike [cursors], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("deprecated")
    @JsonProperty("cursors")
    @ExcludeMissing
    fun _cursors(): JsonField<Cursors> = cursors

    /**
     * Returns the raw JSON value of [hasMore].
     *
     * Unlike [hasMore], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("has_more")
    @ExcludeMissing
    fun _hasMore(): JsonField<Boolean> = hasMore

    /**
     * Returns the raw JSON value of [page].
     *
     * Unlike [page], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("page")
    @ExcludeMissing
    fun _page(): JsonField<Int> = page

    /**
     * Returns the raw JSON value of [pageSize].
     *
     * Unlike [pageSize], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("page_size")
    @ExcludeMissing
    fun _pageSize(): JsonField<Int> = pageSize

    /**
     * Returns the raw JSON value of [totalCount].
     *
     * Unlike [totalCount], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("total_count")
    @ExcludeMissing
    fun _totalCount(): JsonField<Int> = totalCount

    /**
     * Returns the raw JSON value of [totalPages].
     *
     * Unlike [totalPages], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("total_pages")
    @ExcludeMissing
    fun _totalPages(): JsonField<Int> = totalPages

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
      additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /** Returns a mutable builder for constructing an instance of [PaginationMeta]. */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [PaginationMeta]. */
    class Builder internal constructor() {

        private var cursors: JsonField<Cursors> = JsonMissing.of()
        private var hasMore: JsonField<Boolean> = JsonMissing.of()
        private var page: JsonField<Int> = JsonMissing.of()
        private var pageSize: JsonField<Int> = JsonMissing.of()
        private var totalCount: JsonField<Int> = JsonMissing.of()
        private var totalPages: JsonField<Int> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(paginationMeta: PaginationMeta) =
            apply {
                cursors = paginationMeta.cursors
                hasMore = paginationMeta.hasMore
                page = paginationMeta.page
                pageSize = paginationMeta.pageSize
                totalCount = paginationMeta.totalCount
                totalPages = paginationMeta.totalPages
                additionalProperties = paginationMeta.additionalProperties.toMutableMap()
            }

        /**
         * Always null. v3 pages by page and page_size; no endpoint has ever produced a
         * cursor, so nothing was ever populated here.
         *
         * Retained because every paginated v3 response published "cursors": null, and a field going
         * from null to absent is the kind of difference that is invisible until some client's schema
         * validation is stricter than ours. It is deprecated rather than removed so that stops being true on a
         * date somebody chooses.
         */
        @Deprecated("deprecated")
        fun cursors(cursors: Cursors?) = cursors(JsonField.ofNullable(cursors))

        /** Alias for calling [Builder.cursors] with `cursors.orElse(null)`. */
        @Deprecated("deprecated")
        fun cursors(cursors: Optional<Cursors>) = cursors(cursors.getOrNull())

        /**
         * Sets [Builder.cursors] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cursors] with a well-typed [Cursors] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        @Deprecated("deprecated")
        fun cursors(cursors: JsonField<Cursors>) =
            apply {
                this.cursors = cursors
            }

        /** Alias for calling [cursors] with `Cursors.ofPagination(pagination)`. */
        @Deprecated("deprecated")
        fun cursors(pagination: PaginationCursors) = cursors(Cursors.ofPagination(pagination))

        /** Alias for calling [cursors] with `Cursors.ofJsonValue(jsonValue)`. */
        @Deprecated("deprecated")
        fun cursors(jsonValue: JsonValue) = cursors(Cursors.ofJsonValue(jsonValue))

        /** Whether there are more pages after this one */
        fun hasMore(hasMore: Boolean) = hasMore(JsonField.of(hasMore))

        /**
         * Sets [Builder.hasMore] to an arbitrary JSON value.
         *
         * You should usually call [Builder.hasMore] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun hasMore(hasMore: JsonField<Boolean>) =
            apply {
                this.hasMore = hasMore
            }

        /** Current page number (1-indexed) */
        fun page(page: Int) = page(JsonField.of(page))

        /**
         * Sets [Builder.page] to an arbitrary JSON value.
         *
         * You should usually call [Builder.page] with a well-typed [Int] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun page(page: JsonField<Int>) =
            apply {
                this.page = page
            }

        /** Number of items per page */
        fun pageSize(pageSize: Int) = pageSize(JsonField.of(pageSize))

        /**
         * Sets [Builder.pageSize] to an arbitrary JSON value.
         *
         * You should usually call [Builder.pageSize] with a well-typed [Int] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun pageSize(pageSize: JsonField<Int>) =
            apply {
                this.pageSize = pageSize
            }

        /** Total number of items across all pages */
        fun totalCount(totalCount: Int) = totalCount(JsonField.of(totalCount))

        /**
         * Sets [Builder.totalCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.totalCount] with a well-typed [Int] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun totalCount(totalCount: JsonField<Int>) =
            apply {
                this.totalCount = totalCount
            }

        /** Total number of pages */
        fun totalPages(totalPages: Int) = totalPages(JsonField.of(totalPages))

        /**
         * Sets [Builder.totalPages] to an arbitrary JSON value.
         *
         * You should usually call [Builder.totalPages] with a well-typed [Int] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun totalPages(totalPages: JsonField<Int>) =
            apply {
                this.totalPages = totalPages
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
         * Returns an immutable instance of [PaginationMeta].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): PaginationMeta =
            PaginationMeta(
              cursors,
              hasMore,
              page,
              pageSize,
              totalCount,
              totalPages,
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
    fun validate(): PaginationMeta =
        apply {
            if (validated) {
              return@apply
            }

            cursors().ifPresent { it.validate() }
            hasMore()
            page()
            pageSize()
            totalCount()
            totalPages()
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
    internal fun validity(): Int = (cursors.asKnown().getOrNull()?.validity() ?: 0) + (if (hasMore.asKnown().isPresent) 1 else 0) + (if (page.asKnown().isPresent) 1 else 0) + (if (pageSize.asKnown().isPresent) 1 else 0) + (if (totalCount.asKnown().isPresent) 1 else 0) + (if (totalPages.asKnown().isPresent) 1 else 0)

    /**
     * Always null. v3 pages by page and page_size; no endpoint has ever produced a
     * cursor, so nothing was ever populated here.
     *
     * Retained because every paginated v3 response published "cursors": null, and a field going
     * from null to absent is the kind of difference that is invisible until some client's schema
     * validation is stricter than ours. It is deprecated rather than removed so that stops being true on a
     * date somebody chooses.
     */
    @Deprecated("deprecated")
    @JsonDeserialize(using = Cursors.Deserializer::class)
    @JsonSerialize(using = Cursors.Serializer::class)
    class Cursors private constructor(
        private val pagination: PaginationCursors? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /** Cursor-based pagination. Never populated — see Cursors. */
        @Deprecated("deprecated")
        fun pagination(): Optional<PaginationCursors> = Optional.ofNullable(pagination)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        @Deprecated("deprecated")
        fun isPagination(): Boolean = pagination != null

        fun isJsonValue(): Boolean = jsonValue != null

        /** Cursor-based pagination. Never populated — see Cursors. */
        @Deprecated("deprecated")
        fun asPagination(): PaginationCursors = pagination.getOrThrow("pagination")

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
         * Optional<String> result = cursors.accept(new Cursors.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitPagination(PaginationCursors pagination) {
         *         return Optional.of(pagination.toString());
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
                pagination != null -> visitor.visitPagination(pagination)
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
        fun validate(): Cursors =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitPagination(pagination: PaginationCursors) {
                      pagination.validate()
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
                override fun visitPagination(pagination: PaginationCursors) = pagination.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Cursors && pagination == other.pagination && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(pagination, jsonValue)

        override fun toString(): String =
            when {
                pagination != null -> "Cursors{pagination=$pagination}"
                jsonValue != null -> "Cursors{jsonValue=$jsonValue}"
                _json != null -> "Cursors{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Cursors")
            }

        companion object {

            /** Cursor-based pagination. Never populated — see Cursors. */
            @Deprecated("deprecated")
            @JvmStatic
            fun ofPagination(pagination: PaginationCursors) = Cursors(pagination = pagination)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Cursors(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Cursors] to a value of type [T]. */
        interface Visitor<out T> {

            /** Cursor-based pagination. Never populated — see Cursors. */
            @Deprecated("deprecated")
            fun visitPagination(pagination: PaginationCursors): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Cursors] to a value of type [T].
             *
             * An instance of [Cursors] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Cursors: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Cursors>(Cursors::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Cursors {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<PaginationCursors>())
                          ?.let {
                              Cursors(pagination = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Cursors(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Cursors(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Cursors>(Cursors::class) {

            override fun serialize(value: Cursors, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.pagination != null -> generator.writeObject(value.pagination)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Cursors")
              }
            }
        }
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is PaginationMeta && cursors == other.cursors && hasMore == other.hasMore && page == other.page && pageSize == other.pageSize && totalCount == other.totalCount && totalPages == other.totalPages && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(cursors, hasMore, page, pageSize, totalCount, totalPages, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "PaginationMeta{cursors=$cursors, hasMore=$hasMore, page=$page, pageSize=$pageSize, totalCount=$totalCount, totalPages=$totalPages, additionalProperties=$additionalProperties}"
}
