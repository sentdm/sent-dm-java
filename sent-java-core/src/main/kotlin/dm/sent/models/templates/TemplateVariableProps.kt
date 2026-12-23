// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import dm.sent.core.Enum
import dm.sent.core.ExcludeMissing
import dm.sent.core.JsonField
import dm.sent.core.JsonMissing
import dm.sent.core.JsonValue
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.templates.TemplateVariableProps
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class TemplateVariableProps @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val alt: JsonField<String>,
    private val mediaType: JsonField<String>,
    private val regex: JsonField<String>,
    private val sample: JsonField<String>,
    private val shortUrl: JsonField<String>,
    private val url: JsonField<String>,
    private val variableType: JsonField<VariableType>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("alt") @ExcludeMissing alt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("mediaType") @ExcludeMissing mediaType: JsonField<String> = JsonMissing.of(),
        @JsonProperty("regex") @ExcludeMissing regex: JsonField<String> = JsonMissing.of(),
        @JsonProperty("sample") @ExcludeMissing sample: JsonField<String> = JsonMissing.of(),
        @JsonProperty("shortUrl") @ExcludeMissing shortUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("url") @ExcludeMissing url: JsonField<String> = JsonMissing.of(),
        @JsonProperty("variableType") @ExcludeMissing variableType: JsonField<VariableType> = JsonMissing.of()
    ) : this(
      alt,
      mediaType,
      regex,
      sample,
      shortUrl,
      url,
      variableType,
      mutableMapOf(),
    )

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun alt(): Optional<String> = alt.getOptional("alt")

    /**
     * Media format. A header media slot can supply a sample without a static URL.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun mediaType(): Optional<String> = mediaType.getOptional("mediaType")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun regex(): Optional<String> = regex.getOptional("regex")

    /**
     * Example value substituted into the template when previewing it and when submitting it to
     * Meta for review. Free text by nature, so the converter accepts a JSON number or boolean here
     * and normalizes it — see JsonScalarToStringConverter for why — and guarantees it
     * is always serialized back out as a JSON string.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun sample(): Optional<String> = sample.getOptional("sample")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun shortUrl(): Optional<String> = shortUrl.getOptional("shortUrl")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun url(): Optional<String> = url.getOptional("url")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun variableType(): Optional<VariableType> = variableType.getOptional("variableType")

    /**
     * Returns the raw JSON value of [alt].
     *
     * Unlike [alt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("alt")
    @ExcludeMissing
    fun _alt(): JsonField<String> = alt

    /**
     * Returns the raw JSON value of [mediaType].
     *
     * Unlike [mediaType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("mediaType")
    @ExcludeMissing
    fun _mediaType(): JsonField<String> = mediaType

    /**
     * Returns the raw JSON value of [regex].
     *
     * Unlike [regex], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("regex")
    @ExcludeMissing
    fun _regex(): JsonField<String> = regex

    /**
     * Returns the raw JSON value of [sample].
     *
     * Unlike [sample], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sample")
    @ExcludeMissing
    fun _sample(): JsonField<String> = sample

    /**
     * Returns the raw JSON value of [shortUrl].
     *
     * Unlike [shortUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("shortUrl")
    @ExcludeMissing
    fun _shortUrl(): JsonField<String> = shortUrl

    /**
     * Returns the raw JSON value of [url].
     *
     * Unlike [url], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("url")
    @ExcludeMissing
    fun _url(): JsonField<String> = url

    /**
     * Returns the raw JSON value of [variableType].
     *
     * Unlike [variableType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("variableType")
    @ExcludeMissing
    fun _variableType(): JsonField<VariableType> = variableType

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
      additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /** Returns a mutable builder for constructing an instance of [TemplateVariableProps]. */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [TemplateVariableProps]. */
    class Builder internal constructor() {

        private var alt: JsonField<String> = JsonMissing.of()
        private var mediaType: JsonField<String> = JsonMissing.of()
        private var regex: JsonField<String> = JsonMissing.of()
        private var sample: JsonField<String> = JsonMissing.of()
        private var shortUrl: JsonField<String> = JsonMissing.of()
        private var url: JsonField<String> = JsonMissing.of()
        private var variableType: JsonField<VariableType> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(templateVariableProps: TemplateVariableProps) =
            apply {
                alt = templateVariableProps.alt
                mediaType = templateVariableProps.mediaType
                regex = templateVariableProps.regex
                sample = templateVariableProps.sample
                shortUrl = templateVariableProps.shortUrl
                url = templateVariableProps.url
                variableType = templateVariableProps.variableType
                additionalProperties = templateVariableProps.additionalProperties.toMutableMap()
            }

        fun alt(alt: String?) = alt(JsonField.ofNullable(alt))

        /** Alias for calling [Builder.alt] with `alt.orElse(null)`. */
        fun alt(alt: Optional<String>) = alt(alt.getOrNull())

        /**
         * Sets [Builder.alt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.alt] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun alt(alt: JsonField<String>) =
            apply {
                this.alt = alt
            }

        /** Media format. A header media slot can supply a sample without a static URL. */
        fun mediaType(mediaType: String) = mediaType(JsonField.of(mediaType))

        /**
         * Sets [Builder.mediaType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mediaType] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun mediaType(mediaType: JsonField<String>) =
            apply {
                this.mediaType = mediaType
            }

        fun regex(regex: String?) = regex(JsonField.ofNullable(regex))

        /** Alias for calling [Builder.regex] with `regex.orElse(null)`. */
        fun regex(regex: Optional<String>) = regex(regex.getOrNull())

        /**
         * Sets [Builder.regex] to an arbitrary JSON value.
         *
         * You should usually call [Builder.regex] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun regex(regex: JsonField<String>) =
            apply {
                this.regex = regex
            }

        /**
         * Example value substituted into the template when previewing it and when submitting it to
         * Meta for review. Free text by nature, so the converter accepts a JSON number or boolean here
         * and normalizes it — see JsonScalarToStringConverter for why — and guarantees it
         * is always serialized back out as a JSON string.
         */
        fun sample(sample: String) = sample(JsonField.of(sample))

        /**
         * Sets [Builder.sample] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sample] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sample(sample: JsonField<String>) =
            apply {
                this.sample = sample
            }

        fun shortUrl(shortUrl: String?) = shortUrl(JsonField.ofNullable(shortUrl))

        /** Alias for calling [Builder.shortUrl] with `shortUrl.orElse(null)`. */
        fun shortUrl(shortUrl: Optional<String>) = shortUrl(shortUrl.getOrNull())

        /**
         * Sets [Builder.shortUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.shortUrl] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun shortUrl(shortUrl: JsonField<String>) =
            apply {
                this.shortUrl = shortUrl
            }

        fun url(url: String) = url(JsonField.of(url))

        /**
         * Sets [Builder.url] to an arbitrary JSON value.
         *
         * You should usually call [Builder.url] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun url(url: JsonField<String>) =
            apply {
                this.url = url
            }

        fun variableType(variableType: VariableType) = variableType(JsonField.of(variableType))

        /**
         * Sets [Builder.variableType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.variableType] with a well-typed [VariableType] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun variableType(variableType: JsonField<VariableType>) =
            apply {
                this.variableType = variableType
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
         * Returns an immutable instance of [TemplateVariableProps].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): TemplateVariableProps =
            TemplateVariableProps(
              alt,
              mediaType,
              regex,
              sample,
              shortUrl,
              url,
              variableType,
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
    fun validate(): TemplateVariableProps =
        apply {
            if (validated) {
              return@apply
            }

            alt()
            mediaType()
            regex()
            sample()
            shortUrl()
            url()
            variableType().ifPresent { it.validate() }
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
    internal fun validity(): Int = (if (alt.asKnown().isPresent) 1 else 0) + (if (mediaType.asKnown().isPresent) 1 else 0) + (if (regex.asKnown().isPresent) 1 else 0) + (if (sample.asKnown().isPresent) 1 else 0) + (if (shortUrl.asKnown().isPresent) 1 else 0) + (if (url.asKnown().isPresent) 1 else 0) + (variableType.asKnown().getOrNull()?.validity() ?: 0)

    class VariableType @JsonCreator private constructor(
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

            @JvmField val TEXT = of("text")

            @JvmField val LINK = of("link")

            @JvmField val IMAGE = of("image")

            @JvmField val FILE = of("file")

            @JvmStatic fun of(value: String) = VariableType(JsonField.of(value))
        }

        /** An enum containing [VariableType]'s known values. */
        enum class Known {
            TEXT,
            LINK,
            IMAGE,
            FILE,
        }

        /**
         * An enum containing [VariableType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [VariableType] can contain an unknown value in a couple of cases:
         *
         * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
         *   an older version than the API, then the API may respond with new members that the SDK is unaware
         *   of.
         *
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            TEXT,
            LINK,
            IMAGE,
            FILE,
            /** An enum member indicating that [VariableType] was instantiated with an unknown value. */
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
                TEXT -> Value.TEXT
                LINK -> Value.LINK
                IMAGE -> Value.IMAGE
                FILE -> Value.FILE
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
                TEXT -> Known.TEXT
                LINK -> Known.LINK
                IMAGE -> Known.IMAGE
                FILE -> Known.FILE
                else -> throw SentInvalidDataException("Unknown VariableType: $value")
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
        fun validate(): VariableType =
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

          return other is VariableType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is TemplateVariableProps && alt == other.alt && mediaType == other.mediaType && regex == other.regex && sample == other.sample && shortUrl == other.shortUrl && url == other.url && variableType == other.variableType && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(alt, mediaType, regex, sample, shortUrl, url, variableType, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "TemplateVariableProps{alt=$alt, mediaType=$mediaType, regex=$regex, sample=$sample, shortUrl=$shortUrl, url=$url, variableType=$variableType, additionalProperties=$additionalProperties}"
}
