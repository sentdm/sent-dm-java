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
import dm.sent.core.checkKnown
import dm.sent.core.toImmutable
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.templates.TemplateButtonProps
import dm.sent.models.templates.TemplateVariable
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class TemplateButtonProps @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val activeFor: JsonField<Int>,
    private val autofillText: JsonField<String>,
    private val countryCode: JsonField<String>,
    private val offerCode: JsonField<String>,
    private val otpType: JsonField<String>,
    private val packageName: JsonField<String>,
    private val phoneNumber: JsonField<String>,
    private val quickReplyType: JsonField<QuickReplyType>,
    private val signatureHash: JsonField<String>,
    private val text: JsonField<String>,
    private val url: JsonField<String>,
    private val urlType: JsonField<UrlType>,
    private val variables: JsonField<List<TemplateVariable>>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("activeFor") @ExcludeMissing activeFor: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("autofillText") @ExcludeMissing autofillText: JsonField<String> = JsonMissing.of(),
        @JsonProperty("countryCode") @ExcludeMissing countryCode: JsonField<String> = JsonMissing.of(),
        @JsonProperty("offerCode") @ExcludeMissing offerCode: JsonField<String> = JsonMissing.of(),
        @JsonProperty("otpType") @ExcludeMissing otpType: JsonField<String> = JsonMissing.of(),
        @JsonProperty("packageName") @ExcludeMissing packageName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("phoneNumber") @ExcludeMissing phoneNumber: JsonField<String> = JsonMissing.of(),
        @JsonProperty("quickReplyType") @ExcludeMissing quickReplyType: JsonField<QuickReplyType> = JsonMissing.of(),
        @JsonProperty("signatureHash") @ExcludeMissing signatureHash: JsonField<String> = JsonMissing.of(),
        @JsonProperty("text") @ExcludeMissing text: JsonField<String> = JsonMissing.of(),
        @JsonProperty("url") @ExcludeMissing url: JsonField<String> = JsonMissing.of(),
        @JsonProperty("urlType") @ExcludeMissing urlType: JsonField<UrlType> = JsonMissing.of(),
        @JsonProperty("variables") @ExcludeMissing variables: JsonField<List<TemplateVariable>> = JsonMissing.of()
    ) : this(
      activeFor,
      autofillText,
      countryCode,
      offerCode,
      otpType,
      packageName,
      phoneNumber,
      quickReplyType,
      signatureHash,
      text,
      url,
      urlType,
      variables,
      mutableMapOf(),
    )

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun activeFor(): Optional<Int> = activeFor.getOptional("activeFor")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun autofillText(): Optional<String> = autofillText.getOptional("autofillText")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun countryCode(): Optional<String> = countryCode.getOptional("countryCode")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun offerCode(): Optional<String> = offerCode.getOptional("offerCode")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun otpType(): Optional<String> = otpType.getOptional("otpType")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun packageName(): Optional<String> = packageName.getOptional("packageName")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun phoneNumber(): Optional<String> = phoneNumber.getOptional("phoneNumber")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun quickReplyType(): Optional<QuickReplyType> = quickReplyType.getOptional("quickReplyType")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun signatureHash(): Optional<String> = signatureHash.getOptional("signatureHash")

    /**
     * The button's label. Required for every button type, and capped at
     * TemplateContentLimits.MaxButtonTextLength (25) characters.
     *
     * Meta accepts only static text here, so a label is refused when it contains a
     * {{...}} variable placeholder, a newline, an emoji, or WhatsApp formatting markup
     * (*, _, ~) — enforced by ApplyButtonLabelContentRules in
     * TemplateButtonValidator. Meta reports all four as one error: "Buttons can't have any
     * variables, newlines, emojis, or formatting characters."
     *
     * AUTHENTICATION OTP buttons are the exception: Meta auto-localizes their label from the
     * template language, and the converter drops whatever text was sent.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun text(): Optional<String> = text.getOptional("text")

    /**
     * Static URLs have no variables. A dynamic URL ends in its single variable placeholder.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun url(): Optional<String> = url.getOptional("url")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun urlType(): Optional<UrlType> = urlType.getOptional("urlType")

    /**
     * Variables embedded in a dynamic URL button (only when UrlType = dynamic).
     * Count is capped by TemplateContentLimits.MaxUrlButtonVariables; the placeholder must
     * appear at the end of Url (validated in TemplateDefinitionValidator).
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun variables(): Optional<List<TemplateVariable>> = variables.getOptional("variables")

    /**
     * Returns the raw JSON value of [activeFor].
     *
     * Unlike [activeFor], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("activeFor")
    @ExcludeMissing
    fun _activeFor(): JsonField<Int> = activeFor

    /**
     * Returns the raw JSON value of [autofillText].
     *
     * Unlike [autofillText], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("autofillText")
    @ExcludeMissing
    fun _autofillText(): JsonField<String> = autofillText

    /**
     * Returns the raw JSON value of [countryCode].
     *
     * Unlike [countryCode], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("countryCode")
    @ExcludeMissing
    fun _countryCode(): JsonField<String> = countryCode

    /**
     * Returns the raw JSON value of [offerCode].
     *
     * Unlike [offerCode], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("offerCode")
    @ExcludeMissing
    fun _offerCode(): JsonField<String> = offerCode

    /**
     * Returns the raw JSON value of [otpType].
     *
     * Unlike [otpType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("otpType")
    @ExcludeMissing
    fun _otpType(): JsonField<String> = otpType

    /**
     * Returns the raw JSON value of [packageName].
     *
     * Unlike [packageName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("packageName")
    @ExcludeMissing
    fun _packageName(): JsonField<String> = packageName

    /**
     * Returns the raw JSON value of [phoneNumber].
     *
     * Unlike [phoneNumber], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("phoneNumber")
    @ExcludeMissing
    fun _phoneNumber(): JsonField<String> = phoneNumber

    /**
     * Returns the raw JSON value of [quickReplyType].
     *
     * Unlike [quickReplyType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("quickReplyType")
    @ExcludeMissing
    fun _quickReplyType(): JsonField<QuickReplyType> = quickReplyType

    /**
     * Returns the raw JSON value of [signatureHash].
     *
     * Unlike [signatureHash], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("signatureHash")
    @ExcludeMissing
    fun _signatureHash(): JsonField<String> = signatureHash

    /**
     * Returns the raw JSON value of [text].
     *
     * Unlike [text], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("text")
    @ExcludeMissing
    fun _text(): JsonField<String> = text

    /**
     * Returns the raw JSON value of [url].
     *
     * Unlike [url], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("url")
    @ExcludeMissing
    fun _url(): JsonField<String> = url

    /**
     * Returns the raw JSON value of [urlType].
     *
     * Unlike [urlType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("urlType")
    @ExcludeMissing
    fun _urlType(): JsonField<UrlType> = urlType

    /**
     * Returns the raw JSON value of [variables].
     *
     * Unlike [variables], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("variables")
    @ExcludeMissing
    fun _variables(): JsonField<List<TemplateVariable>> = variables

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
      additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /** Returns a mutable builder for constructing an instance of [TemplateButtonProps]. */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [TemplateButtonProps]. */
    class Builder internal constructor() {

        private var activeFor: JsonField<Int> = JsonMissing.of()
        private var autofillText: JsonField<String> = JsonMissing.of()
        private var countryCode: JsonField<String> = JsonMissing.of()
        private var offerCode: JsonField<String> = JsonMissing.of()
        private var otpType: JsonField<String> = JsonMissing.of()
        private var packageName: JsonField<String> = JsonMissing.of()
        private var phoneNumber: JsonField<String> = JsonMissing.of()
        private var quickReplyType: JsonField<QuickReplyType> = JsonMissing.of()
        private var signatureHash: JsonField<String> = JsonMissing.of()
        private var text: JsonField<String> = JsonMissing.of()
        private var url: JsonField<String> = JsonMissing.of()
        private var urlType: JsonField<UrlType> = JsonMissing.of()
        private var variables: JsonField<MutableList<TemplateVariable>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(templateButtonProps: TemplateButtonProps) =
            apply {
                activeFor = templateButtonProps.activeFor
                autofillText = templateButtonProps.autofillText
                countryCode = templateButtonProps.countryCode
                offerCode = templateButtonProps.offerCode
                otpType = templateButtonProps.otpType
                packageName = templateButtonProps.packageName
                phoneNumber = templateButtonProps.phoneNumber
                quickReplyType = templateButtonProps.quickReplyType
                signatureHash = templateButtonProps.signatureHash
                text = templateButtonProps.text
                url = templateButtonProps.url
                urlType = templateButtonProps.urlType
                variables = templateButtonProps.variables.map { it.toMutableList() }
                additionalProperties = templateButtonProps.additionalProperties.toMutableMap()
            }

        fun activeFor(activeFor: Int) = activeFor(JsonField.of(activeFor))

        /**
         * Sets [Builder.activeFor] to an arbitrary JSON value.
         *
         * You should usually call [Builder.activeFor] with a well-typed [Int] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun activeFor(activeFor: JsonField<Int>) =
            apply {
                this.activeFor = activeFor
            }

        fun autofillText(autofillText: String?) = autofillText(JsonField.ofNullable(autofillText))

        /** Alias for calling [Builder.autofillText] with `autofillText.orElse(null)`. */
        fun autofillText(autofillText: Optional<String>) = autofillText(autofillText.getOrNull())

        /**
         * Sets [Builder.autofillText] to an arbitrary JSON value.
         *
         * You should usually call [Builder.autofillText] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun autofillText(autofillText: JsonField<String>) =
            apply {
                this.autofillText = autofillText
            }

        fun countryCode(countryCode: String) = countryCode(JsonField.of(countryCode))

        /**
         * Sets [Builder.countryCode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.countryCode] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun countryCode(countryCode: JsonField<String>) =
            apply {
                this.countryCode = countryCode
            }

        fun offerCode(offerCode: String) = offerCode(JsonField.of(offerCode))

        /**
         * Sets [Builder.offerCode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.offerCode] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun offerCode(offerCode: JsonField<String>) =
            apply {
                this.offerCode = offerCode
            }

        fun otpType(otpType: String?) = otpType(JsonField.ofNullable(otpType))

        /** Alias for calling [Builder.otpType] with `otpType.orElse(null)`. */
        fun otpType(otpType: Optional<String>) = otpType(otpType.getOrNull())

        /**
         * Sets [Builder.otpType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.otpType] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun otpType(otpType: JsonField<String>) =
            apply {
                this.otpType = otpType
            }

        fun packageName(packageName: String?) = packageName(JsonField.ofNullable(packageName))

        /** Alias for calling [Builder.packageName] with `packageName.orElse(null)`. */
        fun packageName(packageName: Optional<String>) = packageName(packageName.getOrNull())

        /**
         * Sets [Builder.packageName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.packageName] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun packageName(packageName: JsonField<String>) =
            apply {
                this.packageName = packageName
            }

        fun phoneNumber(phoneNumber: String) = phoneNumber(JsonField.of(phoneNumber))

        /**
         * Sets [Builder.phoneNumber] to an arbitrary JSON value.
         *
         * You should usually call [Builder.phoneNumber] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun phoneNumber(phoneNumber: JsonField<String>) =
            apply {
                this.phoneNumber = phoneNumber
            }

        fun quickReplyType(quickReplyType: QuickReplyType) = quickReplyType(JsonField.of(quickReplyType))

        /**
         * Sets [Builder.quickReplyType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.quickReplyType] with a well-typed [QuickReplyType] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun quickReplyType(quickReplyType: JsonField<QuickReplyType>) =
            apply {
                this.quickReplyType = quickReplyType
            }

        fun signatureHash(signatureHash: String?) = signatureHash(JsonField.ofNullable(signatureHash))

        /** Alias for calling [Builder.signatureHash] with `signatureHash.orElse(null)`. */
        fun signatureHash(signatureHash: Optional<String>) = signatureHash(signatureHash.getOrNull())

        /**
         * Sets [Builder.signatureHash] to an arbitrary JSON value.
         *
         * You should usually call [Builder.signatureHash] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun signatureHash(signatureHash: JsonField<String>) =
            apply {
                this.signatureHash = signatureHash
            }

        /**
         * The button's label. Required for every button type, and capped at
         * TemplateContentLimits.MaxButtonTextLength (25) characters.
         *
         * Meta accepts only static text here, so a label is refused when it contains a
         * {{...}} variable placeholder, a newline, an emoji, or WhatsApp formatting markup
         * (*, _, ~) — enforced by ApplyButtonLabelContentRules in
         * TemplateButtonValidator. Meta reports all four as one error: "Buttons can't have any
         * variables, newlines, emojis, or formatting characters."
         *
         * AUTHENTICATION OTP buttons are the exception: Meta auto-localizes their label from the
         * template language, and the converter drops whatever text was sent.
         */
        fun text(text: String) = text(JsonField.of(text))

        /**
         * Sets [Builder.text] to an arbitrary JSON value.
         *
         * You should usually call [Builder.text] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun text(text: JsonField<String>) =
            apply {
                this.text = text
            }

        /** Static URLs have no variables. A dynamic URL ends in its single variable placeholder. */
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

        fun urlType(urlType: UrlType) = urlType(JsonField.of(urlType))

        /**
         * Sets [Builder.urlType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.urlType] with a well-typed [UrlType] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun urlType(urlType: JsonField<UrlType>) =
            apply {
                this.urlType = urlType
            }

        /**
         * Variables embedded in a dynamic URL button (only when UrlType = dynamic).
         * Count is capped by TemplateContentLimits.MaxUrlButtonVariables; the placeholder must
         * appear at the end of Url (validated in TemplateDefinitionValidator).
         */
        fun variables(variables: List<TemplateVariable>) = variables(JsonField.of(variables))

        /**
         * Sets [Builder.variables] to an arbitrary JSON value.
         *
         * You should usually call [Builder.variables] with a well-typed `List<TemplateVariable>` value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun variables(variables: JsonField<List<TemplateVariable>>) =
            apply {
                this.variables = variables.map { it.toMutableList() }
            }

        /**
         * Adds a single [TemplateVariable] to [variables].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addVariable(variable: TemplateVariable) =
            apply {
                variables = (variables ?: JsonField.of(mutableListOf())).also {
                    checkKnown("variables", it).add(variable)
                }
            }

        /** Alias for calling [addVariable] with `TemplateVariable.ofUnionMember0(unionMember0)`. */
        fun addVariable(unionMember0: TemplateVariable.UnionMember0) = addVariable(TemplateVariable.ofUnionMember0(unionMember0))

        /** Alias for calling [addVariable] with `TemplateVariable.ofUnionMember1(unionMember1)`. */
        fun addVariable(unionMember1: TemplateVariable.UnionMember1) = addVariable(TemplateVariable.ofUnionMember1(unionMember1))

        /** Alias for calling [addVariable] with `TemplateVariable.ofUnionMember2(unionMember2)`. */
        fun addVariable(unionMember2: TemplateVariable.UnionMember2) = addVariable(TemplateVariable.ofUnionMember2(unionMember2))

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
         * Returns an immutable instance of [TemplateButtonProps].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): TemplateButtonProps =
            TemplateButtonProps(
              activeFor,
              autofillText,
              countryCode,
              offerCode,
              otpType,
              packageName,
              phoneNumber,
              quickReplyType,
              signatureHash,
              text,
              url,
              urlType,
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
    fun validate(): TemplateButtonProps =
        apply {
            if (validated) {
              return@apply
            }

            activeFor()
            autofillText()
            countryCode()
            offerCode()
            otpType()
            packageName()
            phoneNumber()
            quickReplyType().ifPresent { it.validate() }
            signatureHash()
            text()
            url()
            urlType().ifPresent { it.validate() }
            variables().ifPresent { it.forEach { it.validate() } }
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
    internal fun validity(): Int = (if (activeFor.asKnown().isPresent) 1 else 0) + (if (autofillText.asKnown().isPresent) 1 else 0) + (if (countryCode.asKnown().isPresent) 1 else 0) + (if (offerCode.asKnown().isPresent) 1 else 0) + (if (otpType.asKnown().isPresent) 1 else 0) + (if (packageName.asKnown().isPresent) 1 else 0) + (if (phoneNumber.asKnown().isPresent) 1 else 0) + (quickReplyType.asKnown().getOrNull()?.validity() ?: 0) + (if (signatureHash.asKnown().isPresent) 1 else 0) + (if (text.asKnown().isPresent) 1 else 0) + (if (url.asKnown().isPresent) 1 else 0) + (urlType.asKnown().getOrNull()?.validity() ?: 0) + (variables.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

    class QuickReplyType @JsonCreator private constructor(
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

            @JvmField val CUSTOM = of("custom")

            @JvmField val PRE_CONFIGURED = of("pre-configured")

            @JvmStatic fun of(value: String) = QuickReplyType(JsonField.of(value))
        }

        /** An enum containing [QuickReplyType]'s known values. */
        enum class Known {
            CUSTOM,
            PRE_CONFIGURED,
        }

        /**
         * An enum containing [QuickReplyType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [QuickReplyType] can contain an unknown value in a couple of cases:
         *
         * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
         *   an older version than the API, then the API may respond with new members that the SDK is unaware
         *   of.
         *
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            CUSTOM,
            PRE_CONFIGURED,
            /** An enum member indicating that [QuickReplyType] was instantiated with an unknown value. */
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
                CUSTOM -> Value.CUSTOM
                PRE_CONFIGURED -> Value.PRE_CONFIGURED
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
                CUSTOM -> Known.CUSTOM
                PRE_CONFIGURED -> Known.PRE_CONFIGURED
                else -> throw SentInvalidDataException("Unknown QuickReplyType: $value")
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
        fun validate(): QuickReplyType =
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

          return other is QuickReplyType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    class UrlType @JsonCreator private constructor(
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

            @JvmField val STATIC = of("static")

            @JvmField val DYNAMIC = of("dynamic")

            @JvmStatic fun of(value: String) = UrlType(JsonField.of(value))
        }

        /** An enum containing [UrlType]'s known values. */
        enum class Known {
            STATIC,
            DYNAMIC,
        }

        /**
         * An enum containing [UrlType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [UrlType] can contain an unknown value in a couple of cases:
         *
         * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
         *   an older version than the API, then the API may respond with new members that the SDK is unaware
         *   of.
         *
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            STATIC,
            DYNAMIC,
            /** An enum member indicating that [UrlType] was instantiated with an unknown value. */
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
                STATIC -> Value.STATIC
                DYNAMIC -> Value.DYNAMIC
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
                STATIC -> Known.STATIC
                DYNAMIC -> Known.DYNAMIC
                else -> throw SentInvalidDataException("Unknown UrlType: $value")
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
        fun validate(): UrlType =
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

          return other is UrlType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is TemplateButtonProps && activeFor == other.activeFor && autofillText == other.autofillText && countryCode == other.countryCode && offerCode == other.offerCode && otpType == other.otpType && packageName == other.packageName && phoneNumber == other.phoneNumber && quickReplyType == other.quickReplyType && signatureHash == other.signatureHash && text == other.text && url == other.url && urlType == other.urlType && variables == other.variables && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(activeFor, autofillText, countryCode, offerCode, otpType, packageName, phoneNumber, quickReplyType, signatureHash, text, url, urlType, variables, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "TemplateButtonProps{activeFor=$activeFor, autofillText=$autofillText, countryCode=$countryCode, offerCode=$offerCode, otpType=$otpType, packageName=$packageName, phoneNumber=$phoneNumber, quickReplyType=$quickReplyType, signatureHash=$signatureHash, text=$text, url=$url, urlType=$urlType, variables=$variables, additionalProperties=$additionalProperties}"
}
