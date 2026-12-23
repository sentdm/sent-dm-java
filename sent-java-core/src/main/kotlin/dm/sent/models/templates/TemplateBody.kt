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
import dm.sent.core.checkKnown
import dm.sent.core.checkRequired
import dm.sent.core.toImmutable
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.templates.TemplateBody
import dm.sent.models.templates.TemplateBodyContent
import dm.sent.models.templates.TemplateMmsBodyContent
import dm.sent.models.templates.TemplateVariable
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
    private val multiChannel: JsonField<MultiChannel>,
    private val rcs: JsonField<Rcs>,
    private val sms: JsonField<Sms>,
    private val whatsapp: JsonField<Whatsapp>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("mms") @ExcludeMissing mms: JsonField<TemplateMmsBodyContent> = JsonMissing.of(),
        @JsonProperty("multiChannel") @ExcludeMissing multiChannel: JsonField<MultiChannel> = JsonMissing.of(),
        @JsonProperty("rcs") @ExcludeMissing rcs: JsonField<Rcs> = JsonMissing.of(),
        @JsonProperty("sms") @ExcludeMissing sms: JsonField<Sms> = JsonMissing.of(),
        @JsonProperty("whatsapp") @ExcludeMissing whatsapp: JsonField<Whatsapp> = JsonMissing.of()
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
    fun multiChannel(): Optional<MultiChannel> = multiChannel.getOptional("multiChannel")

    /**
     * RCS-specific copy that overrides the chosen strategy for RCS only. The one true override:
     * optional on top of either strategy, but it cannot be the only body present. Its length cap is
     * the higher one described on Template.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun rcs(): Optional<Rcs> = rcs.getOptional("rcs")

    /**
     * The SMS body. It does not override multiChannel, it replaces it.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun sms(): Optional<Sms> = sms.getOptional("sms")

    /**
     * The WhatsApp body. It does not override multiChannel, it replaces it.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun whatsapp(): Optional<Whatsapp> = whatsapp.getOptional("whatsapp")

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
    fun _multiChannel(): JsonField<MultiChannel> = multiChannel

    /**
     * Returns the raw JSON value of [rcs].
     *
     * Unlike [rcs], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("rcs")
    @ExcludeMissing
    fun _rcs(): JsonField<Rcs> = rcs

    /**
     * Returns the raw JSON value of [sms].
     *
     * Unlike [sms], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sms")
    @ExcludeMissing
    fun _sms(): JsonField<Sms> = sms

    /**
     * Returns the raw JSON value of [whatsapp].
     *
     * Unlike [whatsapp], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("whatsapp")
    @ExcludeMissing
    fun _whatsapp(): JsonField<Whatsapp> = whatsapp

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
        private var multiChannel: JsonField<MultiChannel> = JsonMissing.of()
        private var rcs: JsonField<Rcs> = JsonMissing.of()
        private var sms: JsonField<Sms> = JsonMissing.of()
        private var whatsapp: JsonField<Whatsapp> = JsonMissing.of()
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
        fun multiChannel(multiChannel: MultiChannel?) = multiChannel(JsonField.ofNullable(multiChannel))

        /** Alias for calling [Builder.multiChannel] with `multiChannel.orElse(null)`. */
        fun multiChannel(multiChannel: Optional<MultiChannel>) = multiChannel(multiChannel.getOrNull())

        /**
         * Sets [Builder.multiChannel] to an arbitrary JSON value.
         *
         * You should usually call [Builder.multiChannel] with a well-typed [MultiChannel] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun multiChannel(multiChannel: JsonField<MultiChannel>) =
            apply {
                this.multiChannel = multiChannel
            }

        /**
         * RCS-specific copy that overrides the chosen strategy for RCS only. The one true override:
         * optional on top of either strategy, but it cannot be the only body present. Its length cap is
         * the higher one described on Template.
         */
        fun rcs(rcs: Rcs?) = rcs(JsonField.ofNullable(rcs))

        /** Alias for calling [Builder.rcs] with `rcs.orElse(null)`. */
        fun rcs(rcs: Optional<Rcs>) = rcs(rcs.getOrNull())

        /**
         * Sets [Builder.rcs] to an arbitrary JSON value.
         *
         * You should usually call [Builder.rcs] with a well-typed [Rcs] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun rcs(rcs: JsonField<Rcs>) =
            apply {
                this.rcs = rcs
            }

        /** The SMS body. It does not override multiChannel, it replaces it. */
        fun sms(sms: Sms?) = sms(JsonField.ofNullable(sms))

        /** Alias for calling [Builder.sms] with `sms.orElse(null)`. */
        fun sms(sms: Optional<Sms>) = sms(sms.getOrNull())

        /**
         * Sets [Builder.sms] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sms] with a well-typed [Sms] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sms(sms: JsonField<Sms>) =
            apply {
                this.sms = sms
            }

        /** The WhatsApp body. It does not override multiChannel, it replaces it. */
        fun whatsapp(whatsapp: Whatsapp?) = whatsapp(JsonField.ofNullable(whatsapp))

        /** Alias for calling [Builder.whatsapp] with `whatsapp.orElse(null)`. */
        fun whatsapp(whatsapp: Optional<Whatsapp>) = whatsapp(whatsapp.getOrNull())

        /**
         * Sets [Builder.whatsapp] to an arbitrary JSON value.
         *
         * You should usually call [Builder.whatsapp] with a well-typed [Whatsapp] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun whatsapp(whatsapp: JsonField<Whatsapp>) =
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

    /** The shared body, used for every channel. One half of the choice described above. */
    class MultiChannel @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val template: JsonField<String>,
        private val type: JsonField<String>,
        private val variables: JsonField<List<TemplateVariable>>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("template") @ExcludeMissing template: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonField<String> = JsonMissing.of(),
            @JsonProperty("variables") @ExcludeMissing variables: JsonField<List<TemplateVariable>> = JsonMissing.of()
        ) : this(
          template,
          type,
          variables,
          mutableMapOf(),
        )

        fun toTemplateBodyContent(): TemplateBodyContent =
            TemplateBodyContent.builder()
                .template(template)
                .type(type)
                .variables(variables)
                .build()

        /**
         * The body copy, with variables written as {{index:variable}}.
         *
         * Up to 1,024 characters for multiChannel, sms and whatsapp, 1,600 for mms and
         * 3,072 for rcs. MMS may omit text when it supplies an attachment.
         *
         * Meta requires every variable to carry surrounding context, so a body is refused unless it also
         * satisfies all of the following (enforced by TemplateDefinitionValidator):
         * At least one letter before the first variable and after the last — trailing punctuation
         * such as "... {{1:variable}}." does not count.
         * At least (2 × variable count) + 1 words once the placeholders are removed.
         * No two variables adjacent with only whitespace between them.
         * No leading or trailing newline, no more than two consecutive line breaks, and no more than
         * four consecutive spaces.
         *
         * Example: "Hello {{0:variable}}! Welcome to {{1:variable}}. We are glad to have you on
         * board." — two variables, so at least five words are required, and the copy after the final
         * variable contains letters.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun template(): String = template.getRequired("template")

        /**
         * The type of body content. Defaults to "text" when omitted, which also fills it in when reading
         * stored bodies saved without it; the template editor refuses to load a body with no type.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun type(): Optional<String> = type.getOptional("type")

        /**
         * The variables referenced by the body copy, one entry per {{index:variable}} placeholder.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun variables(): Optional<List<TemplateVariable>> = variables.getOptional("variables")

        /**
         * Returns the raw JSON value of [template].
         *
         * Unlike [template], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("template")
        @ExcludeMissing
        fun _template(): JsonField<String> = template

        /**
         * Returns the raw JSON value of [type].
         *
         * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("type")
        @ExcludeMissing
        fun _type(): JsonField<String> = type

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

            /**
             * Returns a mutable builder for constructing an instance of [MultiChannel].
             *
             * The following fields are required:
             *
             * ```java
             * .template()
             * ```
             */
            @JvmStatic
            fun builder() = Builder()
        }

        /** A builder for [MultiChannel]. */
        class Builder internal constructor() {

            private var template: JsonField<String>? = null
            private var type: JsonField<String> = JsonMissing.of()
            private var variables: JsonField<MutableList<TemplateVariable>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(multiChannel: MultiChannel) =
                apply {
                    template = multiChannel.template
                    type = multiChannel.type
                    variables = multiChannel.variables.map { it.toMutableList() }
                    additionalProperties = multiChannel.additionalProperties.toMutableMap()
                }

            /**
             * The body copy, with variables written as {{index:variable}}.
             *
             * Up to 1,024 characters for multiChannel, sms and whatsapp, 1,600 for mms and
             * 3,072 for rcs. MMS may omit text when it supplies an attachment.
             *
             * Meta requires every variable to carry surrounding context, so a body is refused unless it also
             * satisfies all of the following (enforced by TemplateDefinitionValidator):
             * At least one letter before the first variable and after the last — trailing punctuation
             * such as "... {{1:variable}}." does not count.
             * At least (2 × variable count) + 1 words once the placeholders are removed.
             * No two variables adjacent with only whitespace between them.
             * No leading or trailing newline, no more than two consecutive line breaks, and no more than
             * four consecutive spaces.
             *
             * Example: "Hello {{0:variable}}! Welcome to {{1:variable}}. We are glad to have you on
             * board." — two variables, so at least five words are required, and the copy after the final
             * variable contains letters.
             */
            fun template(template: String) = template(JsonField.of(template))

            /**
             * Sets [Builder.template] to an arbitrary JSON value.
             *
             * You should usually call [Builder.template] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun template(template: JsonField<String>) =
                apply {
                    this.template = template
                }

            /**
             * The type of body content. Defaults to "text" when omitted, which also fills it in when reading
             * stored bodies saved without it; the template editor refuses to load a body with no type.
             */
            fun type(type: String?) = type(JsonField.ofNullable(type))

            /** Alias for calling [Builder.type] with `type.orElse(null)`. */
            fun type(type: Optional<String>) = type(type.getOrNull())

            /**
             * Sets [Builder.type] to an arbitrary JSON value.
             *
             * You should usually call [Builder.type] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonField<String>) =
                apply {
                    this.type = type
                }

            /** The variables referenced by the body copy, one entry per {{index:variable}} placeholder. */
            fun variables(variables: List<TemplateVariable>?) = variables(JsonField.ofNullable(variables))

            /** Alias for calling [Builder.variables] with `variables.orElse(null)`. */
            fun variables(variables: Optional<List<TemplateVariable>>) = variables(variables.getOrNull())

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
             * Returns an immutable instance of [MultiChannel].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             *
             * ```java
             * .template()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): MultiChannel =
                MultiChannel(
                  checkRequired(
                    "template", template
                  ),
                  type,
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
        fun validate(): MultiChannel =
            apply {
                if (validated) {
                  return@apply
                }

                template()
                type()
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
        internal fun validity(): Int = (if (template.asKnown().isPresent) 1 else 0) + (if (type.asKnown().isPresent) 1 else 0) + (variables.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is MultiChannel && template == other.template && type == other.type && variables == other.variables && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(template, type, variables, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "MultiChannel{template=$template, type=$type, variables=$variables, additionalProperties=$additionalProperties}"
    }

    /**
     * RCS-specific copy that overrides the chosen strategy for RCS only. The one true override:
     * optional on top of either strategy, but it cannot be the only body present. Its length cap is
     * the higher one described on Template.
     */
    class Rcs @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val template: JsonField<String>,
        private val type: JsonField<String>,
        private val variables: JsonField<List<TemplateVariable>>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("template") @ExcludeMissing template: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonField<String> = JsonMissing.of(),
            @JsonProperty("variables") @ExcludeMissing variables: JsonField<List<TemplateVariable>> = JsonMissing.of()
        ) : this(
          template,
          type,
          variables,
          mutableMapOf(),
        )

        fun toTemplateBodyContent(): TemplateBodyContent =
            TemplateBodyContent.builder()
                .template(template)
                .type(type)
                .variables(variables)
                .build()

        /**
         * The body copy, with variables written as {{index:variable}}.
         *
         * Up to 1,024 characters for multiChannel, sms and whatsapp, 1,600 for mms and
         * 3,072 for rcs. MMS may omit text when it supplies an attachment.
         *
         * Meta requires every variable to carry surrounding context, so a body is refused unless it also
         * satisfies all of the following (enforced by TemplateDefinitionValidator):
         * At least one letter before the first variable and after the last — trailing punctuation
         * such as "... {{1:variable}}." does not count.
         * At least (2 × variable count) + 1 words once the placeholders are removed.
         * No two variables adjacent with only whitespace between them.
         * No leading or trailing newline, no more than two consecutive line breaks, and no more than
         * four consecutive spaces.
         *
         * Example: "Hello {{0:variable}}! Welcome to {{1:variable}}. We are glad to have you on
         * board." — two variables, so at least five words are required, and the copy after the final
         * variable contains letters.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun template(): String = template.getRequired("template")

        /**
         * The type of body content. Defaults to "text" when omitted, which also fills it in when reading
         * stored bodies saved without it; the template editor refuses to load a body with no type.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun type(): Optional<String> = type.getOptional("type")

        /**
         * The variables referenced by the body copy, one entry per {{index:variable}} placeholder.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun variables(): Optional<List<TemplateVariable>> = variables.getOptional("variables")

        /**
         * Returns the raw JSON value of [template].
         *
         * Unlike [template], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("template")
        @ExcludeMissing
        fun _template(): JsonField<String> = template

        /**
         * Returns the raw JSON value of [type].
         *
         * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("type")
        @ExcludeMissing
        fun _type(): JsonField<String> = type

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

            /**
             * Returns a mutable builder for constructing an instance of [Rcs].
             *
             * The following fields are required:
             *
             * ```java
             * .template()
             * ```
             */
            @JvmStatic
            fun builder() = Builder()
        }

        /** A builder for [Rcs]. */
        class Builder internal constructor() {

            private var template: JsonField<String>? = null
            private var type: JsonField<String> = JsonMissing.of()
            private var variables: JsonField<MutableList<TemplateVariable>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(rcs: Rcs) =
                apply {
                    template = rcs.template
                    type = rcs.type
                    variables = rcs.variables.map { it.toMutableList() }
                    additionalProperties = rcs.additionalProperties.toMutableMap()
                }

            /**
             * The body copy, with variables written as {{index:variable}}.
             *
             * Up to 1,024 characters for multiChannel, sms and whatsapp, 1,600 for mms and
             * 3,072 for rcs. MMS may omit text when it supplies an attachment.
             *
             * Meta requires every variable to carry surrounding context, so a body is refused unless it also
             * satisfies all of the following (enforced by TemplateDefinitionValidator):
             * At least one letter before the first variable and after the last — trailing punctuation
             * such as "... {{1:variable}}." does not count.
             * At least (2 × variable count) + 1 words once the placeholders are removed.
             * No two variables adjacent with only whitespace between them.
             * No leading or trailing newline, no more than two consecutive line breaks, and no more than
             * four consecutive spaces.
             *
             * Example: "Hello {{0:variable}}! Welcome to {{1:variable}}. We are glad to have you on
             * board." — two variables, so at least five words are required, and the copy after the final
             * variable contains letters.
             */
            fun template(template: String) = template(JsonField.of(template))

            /**
             * Sets [Builder.template] to an arbitrary JSON value.
             *
             * You should usually call [Builder.template] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun template(template: JsonField<String>) =
                apply {
                    this.template = template
                }

            /**
             * The type of body content. Defaults to "text" when omitted, which also fills it in when reading
             * stored bodies saved without it; the template editor refuses to load a body with no type.
             */
            fun type(type: String?) = type(JsonField.ofNullable(type))

            /** Alias for calling [Builder.type] with `type.orElse(null)`. */
            fun type(type: Optional<String>) = type(type.getOrNull())

            /**
             * Sets [Builder.type] to an arbitrary JSON value.
             *
             * You should usually call [Builder.type] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonField<String>) =
                apply {
                    this.type = type
                }

            /** The variables referenced by the body copy, one entry per {{index:variable}} placeholder. */
            fun variables(variables: List<TemplateVariable>?) = variables(JsonField.ofNullable(variables))

            /** Alias for calling [Builder.variables] with `variables.orElse(null)`. */
            fun variables(variables: Optional<List<TemplateVariable>>) = variables(variables.getOrNull())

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
             * Returns an immutable instance of [Rcs].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             *
             * ```java
             * .template()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Rcs =
                Rcs(
                  checkRequired(
                    "template", template
                  ),
                  type,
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
        fun validate(): Rcs =
            apply {
                if (validated) {
                  return@apply
                }

                template()
                type()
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
        internal fun validity(): Int = (if (template.asKnown().isPresent) 1 else 0) + (if (type.asKnown().isPresent) 1 else 0) + (variables.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Rcs && template == other.template && type == other.type && variables == other.variables && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(template, type, variables, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Rcs{template=$template, type=$type, variables=$variables, additionalProperties=$additionalProperties}"
    }

    /** The SMS body. It does not override multiChannel, it replaces it. */
    class Sms @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val template: JsonField<String>,
        private val type: JsonField<String>,
        private val variables: JsonField<List<TemplateVariable>>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("template") @ExcludeMissing template: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonField<String> = JsonMissing.of(),
            @JsonProperty("variables") @ExcludeMissing variables: JsonField<List<TemplateVariable>> = JsonMissing.of()
        ) : this(
          template,
          type,
          variables,
          mutableMapOf(),
        )

        fun toTemplateBodyContent(): TemplateBodyContent =
            TemplateBodyContent.builder()
                .template(template)
                .type(type)
                .variables(variables)
                .build()

        /**
         * The body copy, with variables written as {{index:variable}}.
         *
         * Up to 1,024 characters for multiChannel, sms and whatsapp, 1,600 for mms and
         * 3,072 for rcs. MMS may omit text when it supplies an attachment.
         *
         * Meta requires every variable to carry surrounding context, so a body is refused unless it also
         * satisfies all of the following (enforced by TemplateDefinitionValidator):
         * At least one letter before the first variable and after the last — trailing punctuation
         * such as "... {{1:variable}}." does not count.
         * At least (2 × variable count) + 1 words once the placeholders are removed.
         * No two variables adjacent with only whitespace between them.
         * No leading or trailing newline, no more than two consecutive line breaks, and no more than
         * four consecutive spaces.
         *
         * Example: "Hello {{0:variable}}! Welcome to {{1:variable}}. We are glad to have you on
         * board." — two variables, so at least five words are required, and the copy after the final
         * variable contains letters.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun template(): String = template.getRequired("template")

        /**
         * The type of body content. Defaults to "text" when omitted, which also fills it in when reading
         * stored bodies saved without it; the template editor refuses to load a body with no type.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun type(): Optional<String> = type.getOptional("type")

        /**
         * The variables referenced by the body copy, one entry per {{index:variable}} placeholder.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun variables(): Optional<List<TemplateVariable>> = variables.getOptional("variables")

        /**
         * Returns the raw JSON value of [template].
         *
         * Unlike [template], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("template")
        @ExcludeMissing
        fun _template(): JsonField<String> = template

        /**
         * Returns the raw JSON value of [type].
         *
         * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("type")
        @ExcludeMissing
        fun _type(): JsonField<String> = type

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

            /**
             * Returns a mutable builder for constructing an instance of [Sms].
             *
             * The following fields are required:
             *
             * ```java
             * .template()
             * ```
             */
            @JvmStatic
            fun builder() = Builder()
        }

        /** A builder for [Sms]. */
        class Builder internal constructor() {

            private var template: JsonField<String>? = null
            private var type: JsonField<String> = JsonMissing.of()
            private var variables: JsonField<MutableList<TemplateVariable>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(sms: Sms) =
                apply {
                    template = sms.template
                    type = sms.type
                    variables = sms.variables.map { it.toMutableList() }
                    additionalProperties = sms.additionalProperties.toMutableMap()
                }

            /**
             * The body copy, with variables written as {{index:variable}}.
             *
             * Up to 1,024 characters for multiChannel, sms and whatsapp, 1,600 for mms and
             * 3,072 for rcs. MMS may omit text when it supplies an attachment.
             *
             * Meta requires every variable to carry surrounding context, so a body is refused unless it also
             * satisfies all of the following (enforced by TemplateDefinitionValidator):
             * At least one letter before the first variable and after the last — trailing punctuation
             * such as "... {{1:variable}}." does not count.
             * At least (2 × variable count) + 1 words once the placeholders are removed.
             * No two variables adjacent with only whitespace between them.
             * No leading or trailing newline, no more than two consecutive line breaks, and no more than
             * four consecutive spaces.
             *
             * Example: "Hello {{0:variable}}! Welcome to {{1:variable}}. We are glad to have you on
             * board." — two variables, so at least five words are required, and the copy after the final
             * variable contains letters.
             */
            fun template(template: String) = template(JsonField.of(template))

            /**
             * Sets [Builder.template] to an arbitrary JSON value.
             *
             * You should usually call [Builder.template] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun template(template: JsonField<String>) =
                apply {
                    this.template = template
                }

            /**
             * The type of body content. Defaults to "text" when omitted, which also fills it in when reading
             * stored bodies saved without it; the template editor refuses to load a body with no type.
             */
            fun type(type: String?) = type(JsonField.ofNullable(type))

            /** Alias for calling [Builder.type] with `type.orElse(null)`. */
            fun type(type: Optional<String>) = type(type.getOrNull())

            /**
             * Sets [Builder.type] to an arbitrary JSON value.
             *
             * You should usually call [Builder.type] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonField<String>) =
                apply {
                    this.type = type
                }

            /** The variables referenced by the body copy, one entry per {{index:variable}} placeholder. */
            fun variables(variables: List<TemplateVariable>?) = variables(JsonField.ofNullable(variables))

            /** Alias for calling [Builder.variables] with `variables.orElse(null)`. */
            fun variables(variables: Optional<List<TemplateVariable>>) = variables(variables.getOrNull())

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
             * Returns an immutable instance of [Sms].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             *
             * ```java
             * .template()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Sms =
                Sms(
                  checkRequired(
                    "template", template
                  ),
                  type,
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
        fun validate(): Sms =
            apply {
                if (validated) {
                  return@apply
                }

                template()
                type()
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
        internal fun validity(): Int = (if (template.asKnown().isPresent) 1 else 0) + (if (type.asKnown().isPresent) 1 else 0) + (variables.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Sms && template == other.template && type == other.type && variables == other.variables && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(template, type, variables, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Sms{template=$template, type=$type, variables=$variables, additionalProperties=$additionalProperties}"
    }

    /** The WhatsApp body. It does not override multiChannel, it replaces it. */
    class Whatsapp @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val template: JsonField<String>,
        private val type: JsonField<String>,
        private val variables: JsonField<List<TemplateVariable>>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("template") @ExcludeMissing template: JsonField<String> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonField<String> = JsonMissing.of(),
            @JsonProperty("variables") @ExcludeMissing variables: JsonField<List<TemplateVariable>> = JsonMissing.of()
        ) : this(
          template,
          type,
          variables,
          mutableMapOf(),
        )

        fun toTemplateBodyContent(): TemplateBodyContent =
            TemplateBodyContent.builder()
                .template(template)
                .type(type)
                .variables(variables)
                .build()

        /**
         * The body copy, with variables written as {{index:variable}}.
         *
         * Up to 1,024 characters for multiChannel, sms and whatsapp, 1,600 for mms and
         * 3,072 for rcs. MMS may omit text when it supplies an attachment.
         *
         * Meta requires every variable to carry surrounding context, so a body is refused unless it also
         * satisfies all of the following (enforced by TemplateDefinitionValidator):
         * At least one letter before the first variable and after the last — trailing punctuation
         * such as "... {{1:variable}}." does not count.
         * At least (2 × variable count) + 1 words once the placeholders are removed.
         * No two variables adjacent with only whitespace between them.
         * No leading or trailing newline, no more than two consecutive line breaks, and no more than
         * four consecutive spaces.
         *
         * Example: "Hello {{0:variable}}! Welcome to {{1:variable}}. We are glad to have you on
         * board." — two variables, so at least five words are required, and the copy after the final
         * variable contains letters.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun template(): String = template.getRequired("template")

        /**
         * The type of body content. Defaults to "text" when omitted, which also fills it in when reading
         * stored bodies saved without it; the template editor refuses to load a body with no type.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun type(): Optional<String> = type.getOptional("type")

        /**
         * The variables referenced by the body copy, one entry per {{index:variable}} placeholder.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun variables(): Optional<List<TemplateVariable>> = variables.getOptional("variables")

        /**
         * Returns the raw JSON value of [template].
         *
         * Unlike [template], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("template")
        @ExcludeMissing
        fun _template(): JsonField<String> = template

        /**
         * Returns the raw JSON value of [type].
         *
         * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("type")
        @ExcludeMissing
        fun _type(): JsonField<String> = type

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

            /**
             * Returns a mutable builder for constructing an instance of [Whatsapp].
             *
             * The following fields are required:
             *
             * ```java
             * .template()
             * ```
             */
            @JvmStatic
            fun builder() = Builder()
        }

        /** A builder for [Whatsapp]. */
        class Builder internal constructor() {

            private var template: JsonField<String>? = null
            private var type: JsonField<String> = JsonMissing.of()
            private var variables: JsonField<MutableList<TemplateVariable>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(whatsapp: Whatsapp) =
                apply {
                    template = whatsapp.template
                    type = whatsapp.type
                    variables = whatsapp.variables.map { it.toMutableList() }
                    additionalProperties = whatsapp.additionalProperties.toMutableMap()
                }

            /**
             * The body copy, with variables written as {{index:variable}}.
             *
             * Up to 1,024 characters for multiChannel, sms and whatsapp, 1,600 for mms and
             * 3,072 for rcs. MMS may omit text when it supplies an attachment.
             *
             * Meta requires every variable to carry surrounding context, so a body is refused unless it also
             * satisfies all of the following (enforced by TemplateDefinitionValidator):
             * At least one letter before the first variable and after the last — trailing punctuation
             * such as "... {{1:variable}}." does not count.
             * At least (2 × variable count) + 1 words once the placeholders are removed.
             * No two variables adjacent with only whitespace between them.
             * No leading or trailing newline, no more than two consecutive line breaks, and no more than
             * four consecutive spaces.
             *
             * Example: "Hello {{0:variable}}! Welcome to {{1:variable}}. We are glad to have you on
             * board." — two variables, so at least five words are required, and the copy after the final
             * variable contains letters.
             */
            fun template(template: String) = template(JsonField.of(template))

            /**
             * Sets [Builder.template] to an arbitrary JSON value.
             *
             * You should usually call [Builder.template] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun template(template: JsonField<String>) =
                apply {
                    this.template = template
                }

            /**
             * The type of body content. Defaults to "text" when omitted, which also fills it in when reading
             * stored bodies saved without it; the template editor refuses to load a body with no type.
             */
            fun type(type: String?) = type(JsonField.ofNullable(type))

            /** Alias for calling [Builder.type] with `type.orElse(null)`. */
            fun type(type: Optional<String>) = type(type.getOrNull())

            /**
             * Sets [Builder.type] to an arbitrary JSON value.
             *
             * You should usually call [Builder.type] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun type(type: JsonField<String>) =
                apply {
                    this.type = type
                }

            /** The variables referenced by the body copy, one entry per {{index:variable}} placeholder. */
            fun variables(variables: List<TemplateVariable>?) = variables(JsonField.ofNullable(variables))

            /** Alias for calling [Builder.variables] with `variables.orElse(null)`. */
            fun variables(variables: Optional<List<TemplateVariable>>) = variables(variables.getOrNull())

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
             * Returns an immutable instance of [Whatsapp].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             *
             * ```java
             * .template()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Whatsapp =
                Whatsapp(
                  checkRequired(
                    "template", template
                  ),
                  type,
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
        fun validate(): Whatsapp =
            apply {
                if (validated) {
                  return@apply
                }

                template()
                type()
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
        internal fun validity(): Int = (if (template.asKnown().isPresent) 1 else 0) + (if (type.asKnown().isPresent) 1 else 0) + (variables.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Whatsapp && template == other.template && type == other.type && variables == other.variables && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(template, type, variables, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Whatsapp{template=$template, type=$type, variables=$variables, additionalProperties=$additionalProperties}"
    }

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
