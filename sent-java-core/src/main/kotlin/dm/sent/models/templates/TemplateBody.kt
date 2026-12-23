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
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.templates.TemplateBodyContent
import dm.sent.models.templates.TemplateMmsBodyContent
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Body section of a message template.
 *
 * A body picks one of two authoring strategies, and mixing them is refused
 * (TemplateDefinitionValidator.HaveValidChannelConfiguration):
 * a shared multiChannel body on its own, or
 * an explicit sms + whatsapp pair, both present.
 *
 * multiChannel together with sms or whatsapp is rejected, and so is
 * sms or whatsapp on its own — every template is expected to be deliverable on every
 * channel. rcs is the one true override: it may accompany either strategy to vary the copy,
 * but cannot stand alone.
 */
class TemplateBody @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val mms: JsonField<TemplateMmsBodyContent>,
    private val multiChannel: JsonField<TemplateBodyContent>,
    private val rcs: JsonField<TemplateBodyContent>,
    private val sms: JsonField<TemplateBodyContent>,
    private val whatsapp: JsonField<TemplateBodyContent>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("mms") @ExcludeMissing mms: JsonField<TemplateMmsBodyContent> = JsonMissing.of(),
        @JsonProperty("multiChannel") @ExcludeMissing multiChannel: JsonField<TemplateBodyContent> = JsonMissing.of(),
        @JsonProperty("rcs") @ExcludeMissing rcs: JsonField<TemplateBodyContent> = JsonMissing.of(),
        @JsonProperty("sms") @ExcludeMissing sms: JsonField<TemplateBodyContent> = JsonMissing.of(),
        @JsonProperty("whatsapp") @ExcludeMissing whatsapp: JsonField<TemplateBodyContent> = JsonMissing.of()
    ) : this(
      mms,
      multiChannel,
      rcs,
      sms,
      whatsapp,
      mutableMapOf(),
    )

    /**
     * MMS-specific content — subject, text and attachments.
     *
     * Like Rcs, an override that cannot stand on its own: a template still needs a
     * MultiChannel body or the Sms + Whatsapp pair to be
     * deliverable at all. Without this slot MMS renders the shared or SMS body, so it is only needed for
     * MMS-specific copy, a subject or attachments. When present it replaces that body on MMS rather than
     * adding to it.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun mms(): Optional<TemplateMmsBodyContent> = mms.getOptional("mms")

    /**
     * The shared body, used for every channel. One half of the choice described above.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun multiChannel(): Optional<TemplateBodyContent> = multiChannel.getOptional("multiChannel")

    /**
     * RCS-specific copy that overrides the chosen strategy for RCS only. The one true override:
     * optional on top of either strategy, but it cannot be the only body present. Its length cap is
     * the higher one described on Template.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun rcs(): Optional<TemplateBodyContent> = rcs.getOptional("rcs")

    /**
     * The SMS body. It does not override multiChannel, it replaces it.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun sms(): Optional<TemplateBodyContent> = sms.getOptional("sms")

    /**
     * The WhatsApp body. It does not override multiChannel, it replaces it.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun whatsapp(): Optional<TemplateBodyContent> = whatsapp.getOptional("whatsapp")

    /**
     * Returns the raw JSON value of [mms].
     *
     * Unlike [mms], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("mms")
    @ExcludeMissing
    fun _mms(): JsonField<TemplateMmsBodyContent> = mms

    /**
     * Returns the raw JSON value of [multiChannel].
     *
     * Unlike [multiChannel], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("multiChannel")
    @ExcludeMissing
    fun _multiChannel(): JsonField<TemplateBodyContent> = multiChannel

    /**
     * Returns the raw JSON value of [rcs].
     *
     * Unlike [rcs], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("rcs")
    @ExcludeMissing
    fun _rcs(): JsonField<TemplateBodyContent> = rcs

    /**
     * Returns the raw JSON value of [sms].
     *
     * Unlike [sms], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sms")
    @ExcludeMissing
    fun _sms(): JsonField<TemplateBodyContent> = sms

    /**
     * Returns the raw JSON value of [whatsapp].
     *
     * Unlike [whatsapp], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("whatsapp")
    @ExcludeMissing
    fun _whatsapp(): JsonField<TemplateBodyContent> = whatsapp

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
      additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /** Returns a mutable builder for constructing an instance of [TemplateBody]. */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [TemplateBody]. */
    class Builder internal constructor() {

        private var mms: JsonField<TemplateMmsBodyContent> = JsonMissing.of()
        private var multiChannel: JsonField<TemplateBodyContent> = JsonMissing.of()
        private var rcs: JsonField<TemplateBodyContent> = JsonMissing.of()
        private var sms: JsonField<TemplateBodyContent> = JsonMissing.of()
        private var whatsapp: JsonField<TemplateBodyContent> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(templateBody: TemplateBody) =
            apply {
                mms = templateBody.mms
                multiChannel = templateBody.multiChannel
                rcs = templateBody.rcs
                sms = templateBody.sms
                whatsapp = templateBody.whatsapp
                additionalProperties = templateBody.additionalProperties.toMutableMap()
            }

        /**
         * MMS-specific content — subject, text and attachments.
         *
         * Like Rcs, an override that cannot stand on its own: a template still needs a
         * MultiChannel body or the Sms + Whatsapp pair to be
         * deliverable at all. Without this slot MMS renders the shared or SMS body, so it is only needed for
         * MMS-specific copy, a subject or attachments. When present it replaces that body on MMS rather than
         * adding to it.
         */
        fun mms(mms: TemplateMmsBodyContent?) = mms(JsonField.ofNullable(mms))

        /** Alias for calling [Builder.mms] with `mms.orElse(null)`. */
        fun mms(mms: Optional<TemplateMmsBodyContent>) = mms(mms.getOrNull())

        /**
         * Sets [Builder.mms] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mms] with a well-typed [TemplateMmsBodyContent] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun mms(mms: JsonField<TemplateMmsBodyContent>) =
            apply {
                this.mms = mms
            }

        /** The shared body, used for every channel. One half of the choice described above. */
        fun multiChannel(multiChannel: TemplateBodyContent?) = multiChannel(JsonField.ofNullable(multiChannel))

        /** Alias for calling [Builder.multiChannel] with `multiChannel.orElse(null)`. */
        fun multiChannel(multiChannel: Optional<TemplateBodyContent>) = multiChannel(multiChannel.getOrNull())

        /**
         * Sets [Builder.multiChannel] to an arbitrary JSON value.
         *
         * You should usually call [Builder.multiChannel] with a well-typed [TemplateBodyContent] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun multiChannel(multiChannel: JsonField<TemplateBodyContent>) =
            apply {
                this.multiChannel = multiChannel
            }

        /**
         * RCS-specific copy that overrides the chosen strategy for RCS only. The one true override:
         * optional on top of either strategy, but it cannot be the only body present. Its length cap is
         * the higher one described on Template.
         */
        fun rcs(rcs: TemplateBodyContent?) = rcs(JsonField.ofNullable(rcs))

        /** Alias for calling [Builder.rcs] with `rcs.orElse(null)`. */
        fun rcs(rcs: Optional<TemplateBodyContent>) = rcs(rcs.getOrNull())

        /**
         * Sets [Builder.rcs] to an arbitrary JSON value.
         *
         * You should usually call [Builder.rcs] with a well-typed [TemplateBodyContent] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun rcs(rcs: JsonField<TemplateBodyContent>) =
            apply {
                this.rcs = rcs
            }

        /** The SMS body. It does not override multiChannel, it replaces it. */
        fun sms(sms: TemplateBodyContent?) = sms(JsonField.ofNullable(sms))

        /** Alias for calling [Builder.sms] with `sms.orElse(null)`. */
        fun sms(sms: Optional<TemplateBodyContent>) = sms(sms.getOrNull())

        /**
         * Sets [Builder.sms] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sms] with a well-typed [TemplateBodyContent] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sms(sms: JsonField<TemplateBodyContent>) =
            apply {
                this.sms = sms
            }

        /** The WhatsApp body. It does not override multiChannel, it replaces it. */
        fun whatsapp(whatsapp: TemplateBodyContent?) = whatsapp(JsonField.ofNullable(whatsapp))

        /** Alias for calling [Builder.whatsapp] with `whatsapp.orElse(null)`. */
        fun whatsapp(whatsapp: Optional<TemplateBodyContent>) = whatsapp(whatsapp.getOrNull())

        /**
         * Sets [Builder.whatsapp] to an arbitrary JSON value.
         *
         * You should usually call [Builder.whatsapp] with a well-typed [TemplateBodyContent] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun whatsapp(whatsapp: JsonField<TemplateBodyContent>) =
            apply {
                this.whatsapp = whatsapp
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
         * Returns an immutable instance of [TemplateBody].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): TemplateBody =
            TemplateBody(
              mms,
              multiChannel,
              rcs,
              sms,
              whatsapp,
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
    fun validate(): TemplateBody =
        apply {
            if (validated) {
              return@apply
            }

            mms().ifPresent { it.validate() }
            multiChannel().ifPresent { it.validate() }
            rcs().ifPresent { it.validate() }
            sms().ifPresent { it.validate() }
            whatsapp().ifPresent { it.validate() }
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
    internal fun validity(): Int = (mms.asKnown().getOrNull()?.validity() ?: 0) + (multiChannel.asKnown().getOrNull()?.validity() ?: 0) + (rcs.asKnown().getOrNull()?.validity() ?: 0) + (sms.asKnown().getOrNull()?.validity() ?: 0) + (whatsapp.asKnown().getOrNull()?.validity() ?: 0)

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is TemplateBody && mms == other.mms && multiChannel == other.multiChannel && rcs == other.rcs && sms == other.sms && whatsapp == other.whatsapp && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(mms, multiChannel, rcs, sms, whatsapp, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "TemplateBody{mms=$mms, multiChannel=$multiChannel, rcs=$rcs, sms=$sms, whatsapp=$whatsapp, additionalProperties=$additionalProperties}"
}
