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
import dm.sent.core.checkRequired
import dm.sent.errors.SentInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Interactive button in a message template */
class TemplateButton
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val props: JsonField<TemplateButtonProps>,
    private val type: JsonField<String>,
    private val id: JsonField<Int>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("props")
        @ExcludeMissing
        props: JsonField<TemplateButtonProps> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonField<String> = JsonMissing.of(),
        @JsonProperty("id") @ExcludeMissing id: JsonField<Int> = JsonMissing.of(),
    ) : this(props, type, id, mutableMapOf())

    /**
     * Except for OTP, include text. QUICK_REPLY needs quickReplyType, PHONE_NUMBER needs
     * countryCode and phoneNumber, COPY_CODE needs offerCode, VOICE_CALL needs activeFor, and URL
     * needs urlType and url. A dynamic URL needs one trailing variable.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly
     *   missing or null (e.g. if the server responded with an unexpected value).
     */
    fun props(): TemplateButtonProps = props.getRequired("props")

    /**
     * Use QUICK_REPLY, URL, VOICE_CALL, PHONE_NUMBER, COPY_CODE or OTP. Button types are
     * case-sensitive.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly
     *   missing or null (e.g. if the server responded with an unexpected value).
     */
    fun type(): String = type.getRequired("type")

    /**
     * The button's identifier (1-based index), unique within the template.
     *
     * Omitting it is only safe for a template holding a single button. The field is a non-nullable
     * int, so every button that leaves it out defaults to 0, and two such buttons are refused by
     * the unique-id rule ("Button IDs must be unique"). Number them from 1 in the order they should
     * appear — order matters on RCS, where only the first four buttons render.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun id(): Optional<Int> = id.getOptional("id")

    /**
     * Returns the raw JSON value of [props].
     *
     * Unlike [props], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("props") @ExcludeMissing fun _props(): JsonField<TemplateButtonProps> = props

    /**
     * Returns the raw JSON value of [type].
     *
     * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<String> = type

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<Int> = id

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
         * Returns a mutable builder for constructing an instance of [TemplateButton].
         *
         * The following fields are required:
         * ```java
         * .props()
         * .type()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [TemplateButton]. */
    class Builder internal constructor() {

        private var props: JsonField<TemplateButtonProps>? = null
        private var type: JsonField<String>? = null
        private var id: JsonField<Int> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(templateButton: TemplateButton) = apply {
            props = templateButton.props
            type = templateButton.type
            id = templateButton.id
            additionalProperties = templateButton.additionalProperties.toMutableMap()
        }

        /**
         * Except for OTP, include text. QUICK_REPLY needs quickReplyType, PHONE_NUMBER needs
         * countryCode and phoneNumber, COPY_CODE needs offerCode, VOICE_CALL needs activeFor, and
         * URL needs urlType and url. A dynamic URL needs one trailing variable.
         */
        fun props(props: TemplateButtonProps) = props(JsonField.of(props))

        /**
         * Sets [Builder.props] to an arbitrary JSON value.
         *
         * You should usually call [Builder.props] with a well-typed [TemplateButtonProps] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun props(props: JsonField<TemplateButtonProps>) = apply { this.props = props }

        /**
         * Use QUICK_REPLY, URL, VOICE_CALL, PHONE_NUMBER, COPY_CODE or OTP. Button types are
         * case-sensitive.
         */
        fun type(type: String) = type(JsonField.of(type))

        /**
         * Sets [Builder.type] to an arbitrary JSON value.
         *
         * You should usually call [Builder.type] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun type(type: JsonField<String>) = apply { this.type = type }

        /**
         * The button's identifier (1-based index), unique within the template.
         *
         * Omitting it is only safe for a template holding a single button. The field is a
         * non-nullable int, so every button that leaves it out defaults to 0, and two such buttons
         * are refused by the unique-id rule ("Button IDs must be unique"). Number them from 1 in
         * the order they should appear — order matters on RCS, where only the first four buttons
         * render.
         */
        fun id(id: Int) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [Int] value instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<Int>) = apply { this.id = id }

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
         * Returns an immutable instance of [TemplateButton].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .props()
         * .type()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): TemplateButton =
            TemplateButton(
                checkRequired("props", props),
                checkRequired("type", type),
                id,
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
    fun validate(): TemplateButton = apply {
        if (validated) {
            return@apply
        }

        props().validate()
        type()
        id()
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
        (props.asKnown().getOrNull()?.validity() ?: 0) +
            (if (type.asKnown().isPresent) 1 else 0) +
            (if (id.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TemplateButton &&
            props == other.props &&
            type == other.type &&
            id == other.id &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(props, type, id, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "TemplateButton{props=$props, type=$type, id=$id, additionalProperties=$additionalProperties}"
}
