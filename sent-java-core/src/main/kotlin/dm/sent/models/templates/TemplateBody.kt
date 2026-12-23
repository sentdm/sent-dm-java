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
import dm.sent.core.ExcludeMissing
import dm.sent.core.JsonField
import dm.sent.core.JsonMissing
import dm.sent.core.JsonValue
import dm.sent.core.allMaxBy
import dm.sent.core.checkKnown
import dm.sent.core.checkRequired
import dm.sent.core.getOrThrow
import dm.sent.core.toImmutable
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.templates.TemplateBody
import dm.sent.models.templates.TemplateBodyContent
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
    private val mms: JsonField<Mms>,
    private val multiChannel: JsonField<MultiChannel>,
    private val rcs: JsonField<Rcs>,
    private val sms: JsonField<Sms>,
    private val whatsapp: JsonField<Whatsapp>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("mms") @ExcludeMissing mms: JsonField<Mms> = JsonMissing.of(),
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
    fun mms(): Optional<Mms> = mms.getOptional("mms")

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
    fun _mms(): JsonField<Mms> = mms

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

        private var mms: JsonField<Mms> = JsonMissing.of()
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
        fun mms(mms: Mms?) = mms(JsonField.ofNullable(mms))

        /** Alias for calling [Builder.mms] with `mms.orElse(null)`. */
        fun mms(mms: Optional<Mms>) = mms(mms.getOrNull())

        /**
         * Sets [Builder.mms] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mms] with a well-typed [Mms] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun mms(mms: JsonField<Mms>) =
            apply {
                this.mms = mms
            }

        /** Alias for calling [mms] with `Mms.ofTemplate(template)`. */
        fun mms(template: Mms.Template) = mms(Mms.ofTemplate(template))

        /** Alias for calling [mms] with `Mms.ofMedia(media)`. */
        fun mms(media: Mms.Media) = mms(Mms.ofMedia(media))

        /** Alias for calling [mms] with `Mms.ofJsonValue(jsonValue)`. */
        fun mms(jsonValue: JsonValue) = mms(Mms.ofJsonValue(jsonValue))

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

        /** Alias for calling [multiChannel] with `MultiChannel.ofTemplatesTemplateBodyContent(templatesTemplateBodyContent)`. */
        fun multiChannel(templatesTemplateBodyContent: MultiChannel.TemplatesTemplateBodyContent) = multiChannel(MultiChannel.ofTemplatesTemplateBodyContent(templatesTemplateBodyContent))

        /** Alias for calling [multiChannel] with `MultiChannel.ofTemplate(template)`. */
        fun multiChannel(template: MultiChannel.Template) = multiChannel(MultiChannel.ofTemplate(template))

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

        /** Alias for calling [rcs] with `Rcs.ofTemplatesTemplateBodyContent(templatesTemplateBodyContent)`. */
        fun rcs(templatesTemplateBodyContent: Rcs.TemplatesTemplateBodyContent) = rcs(Rcs.ofTemplatesTemplateBodyContent(templatesTemplateBodyContent))

        /** Alias for calling [rcs] with `Rcs.ofTemplate(template)`. */
        fun rcs(template: Rcs.Template) = rcs(Rcs.ofTemplate(template))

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

        /** Alias for calling [sms] with `Sms.ofTemplatesTemplateBodyContent(templatesTemplateBodyContent)`. */
        fun sms(templatesTemplateBodyContent: Sms.TemplatesTemplateBodyContent) = sms(Sms.ofTemplatesTemplateBodyContent(templatesTemplateBodyContent))

        /** Alias for calling [sms] with `Sms.ofTemplate(template)`. */
        fun sms(template: Sms.Template) = sms(Sms.ofTemplate(template))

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

        /** Alias for calling [whatsapp] with `Whatsapp.ofTemplatesTemplateBodyContent(templatesTemplateBodyContent)`. */
        fun whatsapp(templatesTemplateBodyContent: Whatsapp.TemplatesTemplateBodyContent) = whatsapp(Whatsapp.ofTemplatesTemplateBodyContent(templatesTemplateBodyContent))

        /** Alias for calling [whatsapp] with `Whatsapp.ofTemplate(template)`. */
        fun whatsapp(template: Whatsapp.Template) = whatsapp(Whatsapp.ofTemplate(template))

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

    /**
     * MMS-specific content — subject, text and attachments.
     *
     * Like Rcs, an override that cannot stand on its own: a template still needs a
     * MultiChannel body or the Sms + Whatsapp pair to be
     * deliverable at all. Without this slot MMS renders the shared or SMS body, so it is only needed for
     * MMS-specific copy, a subject or attachments. When present it replaces that body on MMS rather than
     * adding to it.
     */
    @JsonDeserialize(using = Mms.Deserializer::class)
    @JsonSerialize(using = Mms.Serializer::class)
    class Mms private constructor(
        private val template: Template? = null,
        private val media: Media? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        fun template(): Optional<Template> = Optional.ofNullable(template)

        fun media(): Optional<Media> = Optional.ofNullable(media)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isTemplate(): Boolean = template != null

        fun isMedia(): Boolean = media != null

        fun isJsonValue(): Boolean = jsonValue != null

        fun asTemplate(): Template = template.getOrThrow("template")

        fun asMedia(): Media = media.getOrThrow("media")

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
         * Optional<String> result = mms.accept(new Mms.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitTemplate(Template template) {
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
         * @throws SentInvalidDataException if [Visitor.unknown] is not overridden in
         *   [visitor] and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                template != null -> visitor.visitTemplate(template)
                media != null -> visitor.visitMedia(media)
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
        fun validate(): Mms =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitTemplate(template: Template) {
                      template.validate()
                    }

                    override fun visitMedia(media: Media) {
                      media.validate()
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
                override fun visitTemplate(template: Template) = template.validity()

                override fun visitMedia(media: Media) = media.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Mms && template == other.template && media == other.media && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(template, media, jsonValue)

        override fun toString(): String =
            when {
                template != null -> "Mms{template=$template}"
                media != null -> "Mms{media=$media}"
                jsonValue != null -> "Mms{jsonValue=$jsonValue}"
                _json != null -> "Mms{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Mms")
            }

        companion object {

            @JvmStatic
            fun ofTemplate(template: Template) = Mms(template = template)

            @JvmStatic
            fun ofMedia(media: Media) = Mms(media = media)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Mms(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Mms] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitTemplate(template: Template): T

            fun visitMedia(media: Media): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Mms] to a value of type [T].
             *
             * An instance of [Mms] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Mms: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Mms>(Mms::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Mms {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<Template>())
                          ?.let {
                              Mms(template = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<Media>())
                          ?.let {
                              Mms(media = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Mms(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Mms(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Mms>(Mms::class) {

            override fun serialize(value: Mms, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.template != null -> generator.writeObject(value.template)
                  value.media != null -> generator.writeObject(value.media)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Mms")
              }
            }
        }

        class Template @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
            private val template: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,

        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("template") @ExcludeMissing template: JsonField<String> = JsonMissing.of()
            ) : this(
              template, mutableMapOf()
            )

            /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
            fun template(): String = template.getRequired("template")

            /**
             * Returns the raw JSON value of [template].
             *
             * Unlike [template], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("template")
            @ExcludeMissing
            fun _template(): JsonField<String> = template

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
                 * Returns a mutable builder for constructing an instance of [Template].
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

            /** A builder for [Template]. */
            class Builder internal constructor() {

                private var template: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(template: Template) =
                    apply {
                        this.template = template.template
                        additionalProperties = template.additionalProperties.toMutableMap()
                    }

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
                 * Returns an immutable instance of [Template].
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
                fun build(): Template =
                    Template(
                      checkRequired(
                        "template", template
                      ), additionalProperties.toMutableMap()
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
            fun validate(): Template =
                apply {
                    if (validated) {
                      return@apply
                    }

                    template()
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
            internal fun validity(): Int = (if (template.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
              if (this === other) {
                  return true
              }

              return other is Template && template == other.template && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(template, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "Template{template=$template, additionalProperties=$additionalProperties}"
        }

        class Media @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
            private val media: JsonField<List<JsonValue>>,
            private val additionalProperties: MutableMap<String, JsonValue>,

        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("media") @ExcludeMissing media: JsonField<List<JsonValue>> = JsonMissing.of()
            ) : this(
              media, mutableMapOf()
            )

            /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
            fun media(): List<JsonValue> = media.getRequired("media")

            /**
             * Returns the raw JSON value of [media].
             *
             * Unlike [media], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("media")
            @ExcludeMissing
            fun _media(): JsonField<List<JsonValue>> = media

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
                 * Returns a mutable builder for constructing an instance of [Media].
                 *
                 * The following fields are required:
                 *
                 * ```java
                 * .media()
                 * ```
                 */
                @JvmStatic
                fun builder() = Builder()
            }

            /** A builder for [Media]. */
            class Builder internal constructor() {

                private var media: JsonField<MutableList<JsonValue>>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(media: Media) =
                    apply {
                        this.media = media.media.map { it.toMutableList() }
                        additionalProperties = media.additionalProperties.toMutableMap()
                    }

                fun media(media: List<JsonValue>) = media(JsonField.of(media))

                /**
                 * Sets [Builder.media] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.media] with a well-typed `List<JsonValue>` value instead. This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun media(media: JsonField<List<JsonValue>>) =
                    apply {
                        this.media = media.map { it.toMutableList() }
                    }

                /**
                 * Adds a single [JsonValue] to [Builder.media].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addMedia(media: JsonValue) =
                    apply {
                        this.media = (this.media ?: JsonField.of(mutableListOf())).also {
                            checkKnown("media", it).add(media)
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
                 * Returns an immutable instance of [Media].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 *
                 * ```java
                 * .media()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Media =
                    Media(
                      checkRequired(
                        "media", media
                      ).map { it.toImmutable() }, additionalProperties.toMutableMap()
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
            fun validate(): Media =
                apply {
                    if (validated) {
                      return@apply
                    }

                    media()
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
            internal fun validity(): Int = (media.asKnown().getOrNull()?.size ?: 0)

            override fun equals(other: Any?): Boolean {
              if (this === other) {
                  return true
              }

              return other is Media && media == other.media && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(media, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "Media{media=$media, additionalProperties=$additionalProperties}"
        }
    }

    /** The shared body, used for every channel. One half of the choice described above. */
    @JsonDeserialize(using = MultiChannel.Deserializer::class)
    @JsonSerialize(using = MultiChannel.Serializer::class)
    class MultiChannel private constructor(
        private val templatesTemplateBodyContent: TemplatesTemplateBodyContent? = null,
        private val template: Template? = null,
        private val _json: JsonValue? = null,

    ) {

        fun templatesTemplateBodyContent(): Optional<TemplatesTemplateBodyContent> = Optional.ofNullable(templatesTemplateBodyContent)

        fun template(): Optional<Template> = Optional.ofNullable(template)

        fun isTemplatesTemplateBodyContent(): Boolean = templatesTemplateBodyContent != null

        fun isTemplate(): Boolean = template != null

        fun asTemplatesTemplateBodyContent(): TemplatesTemplateBodyContent = templatesTemplateBodyContent.getOrThrow("templatesTemplateBodyContent")

        fun asTemplate(): Template = template.getOrThrow("template")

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
         * Optional<String> result = multiChannel.accept(new MultiChannel.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitTemplatesTemplateBodyContent(TemplatesTemplateBodyContent templatesTemplateBodyContent) {
         *         return Optional.of(templatesTemplateBodyContent.toString());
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
                templatesTemplateBodyContent != null -> visitor.visitTemplatesTemplateBodyContent(templatesTemplateBodyContent)
                template != null -> visitor.visitTemplate(template)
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
        fun validate(): MultiChannel =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitTemplatesTemplateBodyContent(templatesTemplateBodyContent: TemplatesTemplateBodyContent) {
                      templatesTemplateBodyContent.validate()
                    }

                    override fun visitTemplate(template: Template) {
                      template.validate()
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
                override fun visitTemplatesTemplateBodyContent(templatesTemplateBodyContent: TemplatesTemplateBodyContent) = templatesTemplateBodyContent.validity()

                override fun visitTemplate(template: Template) = template.validity()

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is MultiChannel && templatesTemplateBodyContent == other.templatesTemplateBodyContent && template == other.template
        }

        override fun hashCode(): Int = Objects.hash(templatesTemplateBodyContent, template)

        override fun toString(): String =
            when {
                templatesTemplateBodyContent != null -> "MultiChannel{templatesTemplateBodyContent=$templatesTemplateBodyContent}"
                template != null -> "MultiChannel{template=$template}"
                _json != null -> "MultiChannel{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid MultiChannel")
            }

        companion object {

            @JvmStatic
            fun ofTemplatesTemplateBodyContent(templatesTemplateBodyContent: TemplatesTemplateBodyContent) = MultiChannel(templatesTemplateBodyContent = templatesTemplateBodyContent)

            @JvmStatic
            fun ofTemplate(template: Template) = MultiChannel(template = template)
        }

        /** An interface that defines how to map each variant of [MultiChannel] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitTemplatesTemplateBodyContent(templatesTemplateBodyContent: TemplatesTemplateBodyContent): T

            fun visitTemplate(template: Template): T

            /**
             * Maps an unknown variant of [MultiChannel] to a value of type [T].
             *
             * An instance of [MultiChannel] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown MultiChannel: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<MultiChannel>(MultiChannel::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): MultiChannel {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<TemplatesTemplateBodyContent>())
                          ?.let {
                              MultiChannel(templatesTemplateBodyContent = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<Template>())
                          ?.let {
                              MultiChannel(template = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants (e.g. deserializing from boolean).
                  0 -> MultiChannel(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<MultiChannel>(MultiChannel::class) {

            override fun serialize(value: MultiChannel, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.templatesTemplateBodyContent != null -> generator.writeObject(value.templatesTemplateBodyContent)
                  value.template != null -> generator.writeObject(value.template)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid MultiChannel")
              }
            }
        }

        class TemplatesTemplateBodyContent @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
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
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
             */
            fun template(): Optional<String> = template.getOptional("template")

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

                /** Returns a mutable builder for constructing an instance of [TemplatesTemplateBodyContent]. */
                @JvmStatic
                fun builder() = Builder()
            }

            /** A builder for [TemplatesTemplateBodyContent]. */
            class Builder internal constructor() {

                private var template: JsonField<String> = JsonMissing.of()
                private var type: JsonField<String> = JsonMissing.of()
                private var variables: JsonField<MutableList<TemplateVariable>>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(templatesTemplateBodyContent: TemplatesTemplateBodyContent) =
                    apply {
                        template = templatesTemplateBodyContent.template
                        type = templatesTemplateBodyContent.type
                        variables = templatesTemplateBodyContent.variables.map { it.toMutableList() }
                        additionalProperties = templatesTemplateBodyContent.additionalProperties.toMutableMap()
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
                 * Returns an immutable instance of [TemplatesTemplateBodyContent].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): TemplatesTemplateBodyContent =
                    TemplatesTemplateBodyContent(
                      template,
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
            fun validate(): TemplatesTemplateBodyContent =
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

              return other is TemplatesTemplateBodyContent && template == other.template && type == other.type && variables == other.variables && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(template, type, variables, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "TemplatesTemplateBodyContent{template=$template, type=$type, variables=$variables, additionalProperties=$additionalProperties}"
        }

        class Template @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
            private val template: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,

        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("template") @ExcludeMissing template: JsonField<String> = JsonMissing.of()
            ) : this(
              template, mutableMapOf()
            )

            /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
            fun template(): String = template.getRequired("template")

            /**
             * Returns the raw JSON value of [template].
             *
             * Unlike [template], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("template")
            @ExcludeMissing
            fun _template(): JsonField<String> = template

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
                 * Returns a mutable builder for constructing an instance of [Template].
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

            /** A builder for [Template]. */
            class Builder internal constructor() {

                private var template: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(template: Template) =
                    apply {
                        this.template = template.template
                        additionalProperties = template.additionalProperties.toMutableMap()
                    }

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
                 * Returns an immutable instance of [Template].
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
                fun build(): Template =
                    Template(
                      checkRequired(
                        "template", template
                      ), additionalProperties.toMutableMap()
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
            fun validate(): Template =
                apply {
                    if (validated) {
                      return@apply
                    }

                    template()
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
            internal fun validity(): Int = (if (template.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
              if (this === other) {
                  return true
              }

              return other is Template && template == other.template && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(template, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "Template{template=$template, additionalProperties=$additionalProperties}"
        }
    }

    /**
     * RCS-specific copy that overrides the chosen strategy for RCS only. The one true override:
     * optional on top of either strategy, but it cannot be the only body present. Its length cap is
     * the higher one described on Template.
     */
    @JsonDeserialize(using = Rcs.Deserializer::class)
    @JsonSerialize(using = Rcs.Serializer::class)
    class Rcs private constructor(
        private val templatesTemplateBodyContent: TemplatesTemplateBodyContent? = null,
        private val template: Template? = null,
        private val _json: JsonValue? = null,

    ) {

        fun templatesTemplateBodyContent(): Optional<TemplatesTemplateBodyContent> = Optional.ofNullable(templatesTemplateBodyContent)

        fun template(): Optional<Template> = Optional.ofNullable(template)

        fun isTemplatesTemplateBodyContent(): Boolean = templatesTemplateBodyContent != null

        fun isTemplate(): Boolean = template != null

        fun asTemplatesTemplateBodyContent(): TemplatesTemplateBodyContent = templatesTemplateBodyContent.getOrThrow("templatesTemplateBodyContent")

        fun asTemplate(): Template = template.getOrThrow("template")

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
         * Optional<String> result = rcs.accept(new Rcs.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitTemplatesTemplateBodyContent(TemplatesTemplateBodyContent templatesTemplateBodyContent) {
         *         return Optional.of(templatesTemplateBodyContent.toString());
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
                templatesTemplateBodyContent != null -> visitor.visitTemplatesTemplateBodyContent(templatesTemplateBodyContent)
                template != null -> visitor.visitTemplate(template)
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
        fun validate(): Rcs =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitTemplatesTemplateBodyContent(templatesTemplateBodyContent: TemplatesTemplateBodyContent) {
                      templatesTemplateBodyContent.validate()
                    }

                    override fun visitTemplate(template: Template) {
                      template.validate()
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
                override fun visitTemplatesTemplateBodyContent(templatesTemplateBodyContent: TemplatesTemplateBodyContent) = templatesTemplateBodyContent.validity()

                override fun visitTemplate(template: Template) = template.validity()

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Rcs && templatesTemplateBodyContent == other.templatesTemplateBodyContent && template == other.template
        }

        override fun hashCode(): Int = Objects.hash(templatesTemplateBodyContent, template)

        override fun toString(): String =
            when {
                templatesTemplateBodyContent != null -> "Rcs{templatesTemplateBodyContent=$templatesTemplateBodyContent}"
                template != null -> "Rcs{template=$template}"
                _json != null -> "Rcs{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Rcs")
            }

        companion object {

            @JvmStatic
            fun ofTemplatesTemplateBodyContent(templatesTemplateBodyContent: TemplatesTemplateBodyContent) = Rcs(templatesTemplateBodyContent = templatesTemplateBodyContent)

            @JvmStatic
            fun ofTemplate(template: Template) = Rcs(template = template)
        }

        /** An interface that defines how to map each variant of [Rcs] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitTemplatesTemplateBodyContent(templatesTemplateBodyContent: TemplatesTemplateBodyContent): T

            fun visitTemplate(template: Template): T

            /**
             * Maps an unknown variant of [Rcs] to a value of type [T].
             *
             * An instance of [Rcs] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Rcs: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Rcs>(Rcs::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Rcs {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<TemplatesTemplateBodyContent>())
                          ?.let {
                              Rcs(templatesTemplateBodyContent = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<Template>())
                          ?.let {
                              Rcs(template = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants (e.g. deserializing from boolean).
                  0 -> Rcs(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Rcs>(Rcs::class) {

            override fun serialize(value: Rcs, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.templatesTemplateBodyContent != null -> generator.writeObject(value.templatesTemplateBodyContent)
                  value.template != null -> generator.writeObject(value.template)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Rcs")
              }
            }
        }

        class TemplatesTemplateBodyContent @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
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
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
             */
            fun template(): Optional<String> = template.getOptional("template")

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

                /** Returns a mutable builder for constructing an instance of [TemplatesTemplateBodyContent]. */
                @JvmStatic
                fun builder() = Builder()
            }

            /** A builder for [TemplatesTemplateBodyContent]. */
            class Builder internal constructor() {

                private var template: JsonField<String> = JsonMissing.of()
                private var type: JsonField<String> = JsonMissing.of()
                private var variables: JsonField<MutableList<TemplateVariable>>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(templatesTemplateBodyContent: TemplatesTemplateBodyContent) =
                    apply {
                        template = templatesTemplateBodyContent.template
                        type = templatesTemplateBodyContent.type
                        variables = templatesTemplateBodyContent.variables.map { it.toMutableList() }
                        additionalProperties = templatesTemplateBodyContent.additionalProperties.toMutableMap()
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
                 * Returns an immutable instance of [TemplatesTemplateBodyContent].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): TemplatesTemplateBodyContent =
                    TemplatesTemplateBodyContent(
                      template,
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
            fun validate(): TemplatesTemplateBodyContent =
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

              return other is TemplatesTemplateBodyContent && template == other.template && type == other.type && variables == other.variables && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(template, type, variables, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "TemplatesTemplateBodyContent{template=$template, type=$type, variables=$variables, additionalProperties=$additionalProperties}"
        }

        class Template @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
            private val template: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,

        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("template") @ExcludeMissing template: JsonField<String> = JsonMissing.of()
            ) : this(
              template, mutableMapOf()
            )

            /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
            fun template(): String = template.getRequired("template")

            /**
             * Returns the raw JSON value of [template].
             *
             * Unlike [template], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("template")
            @ExcludeMissing
            fun _template(): JsonField<String> = template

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
                 * Returns a mutable builder for constructing an instance of [Template].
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

            /** A builder for [Template]. */
            class Builder internal constructor() {

                private var template: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(template: Template) =
                    apply {
                        this.template = template.template
                        additionalProperties = template.additionalProperties.toMutableMap()
                    }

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
                 * Returns an immutable instance of [Template].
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
                fun build(): Template =
                    Template(
                      checkRequired(
                        "template", template
                      ), additionalProperties.toMutableMap()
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
            fun validate(): Template =
                apply {
                    if (validated) {
                      return@apply
                    }

                    template()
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
            internal fun validity(): Int = (if (template.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
              if (this === other) {
                  return true
              }

              return other is Template && template == other.template && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(template, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "Template{template=$template, additionalProperties=$additionalProperties}"
        }
    }

    /** The SMS body. It does not override multiChannel, it replaces it. */
    @JsonDeserialize(using = Sms.Deserializer::class)
    @JsonSerialize(using = Sms.Serializer::class)
    class Sms private constructor(
        private val templatesTemplateBodyContent: TemplatesTemplateBodyContent? = null,
        private val template: Template? = null,
        private val _json: JsonValue? = null,

    ) {

        fun templatesTemplateBodyContent(): Optional<TemplatesTemplateBodyContent> = Optional.ofNullable(templatesTemplateBodyContent)

        fun template(): Optional<Template> = Optional.ofNullable(template)

        fun isTemplatesTemplateBodyContent(): Boolean = templatesTemplateBodyContent != null

        fun isTemplate(): Boolean = template != null

        fun asTemplatesTemplateBodyContent(): TemplatesTemplateBodyContent = templatesTemplateBodyContent.getOrThrow("templatesTemplateBodyContent")

        fun asTemplate(): Template = template.getOrThrow("template")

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
         * Optional<String> result = sms.accept(new Sms.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitTemplatesTemplateBodyContent(TemplatesTemplateBodyContent templatesTemplateBodyContent) {
         *         return Optional.of(templatesTemplateBodyContent.toString());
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
                templatesTemplateBodyContent != null -> visitor.visitTemplatesTemplateBodyContent(templatesTemplateBodyContent)
                template != null -> visitor.visitTemplate(template)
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
        fun validate(): Sms =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitTemplatesTemplateBodyContent(templatesTemplateBodyContent: TemplatesTemplateBodyContent) {
                      templatesTemplateBodyContent.validate()
                    }

                    override fun visitTemplate(template: Template) {
                      template.validate()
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
                override fun visitTemplatesTemplateBodyContent(templatesTemplateBodyContent: TemplatesTemplateBodyContent) = templatesTemplateBodyContent.validity()

                override fun visitTemplate(template: Template) = template.validity()

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Sms && templatesTemplateBodyContent == other.templatesTemplateBodyContent && template == other.template
        }

        override fun hashCode(): Int = Objects.hash(templatesTemplateBodyContent, template)

        override fun toString(): String =
            when {
                templatesTemplateBodyContent != null -> "Sms{templatesTemplateBodyContent=$templatesTemplateBodyContent}"
                template != null -> "Sms{template=$template}"
                _json != null -> "Sms{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Sms")
            }

        companion object {

            @JvmStatic
            fun ofTemplatesTemplateBodyContent(templatesTemplateBodyContent: TemplatesTemplateBodyContent) = Sms(templatesTemplateBodyContent = templatesTemplateBodyContent)

            @JvmStatic
            fun ofTemplate(template: Template) = Sms(template = template)
        }

        /** An interface that defines how to map each variant of [Sms] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitTemplatesTemplateBodyContent(templatesTemplateBodyContent: TemplatesTemplateBodyContent): T

            fun visitTemplate(template: Template): T

            /**
             * Maps an unknown variant of [Sms] to a value of type [T].
             *
             * An instance of [Sms] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Sms: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Sms>(Sms::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Sms {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<TemplatesTemplateBodyContent>())
                          ?.let {
                              Sms(templatesTemplateBodyContent = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<Template>())
                          ?.let {
                              Sms(template = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants (e.g. deserializing from boolean).
                  0 -> Sms(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Sms>(Sms::class) {

            override fun serialize(value: Sms, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.templatesTemplateBodyContent != null -> generator.writeObject(value.templatesTemplateBodyContent)
                  value.template != null -> generator.writeObject(value.template)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Sms")
              }
            }
        }

        class TemplatesTemplateBodyContent @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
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
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
             */
            fun template(): Optional<String> = template.getOptional("template")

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

                /** Returns a mutable builder for constructing an instance of [TemplatesTemplateBodyContent]. */
                @JvmStatic
                fun builder() = Builder()
            }

            /** A builder for [TemplatesTemplateBodyContent]. */
            class Builder internal constructor() {

                private var template: JsonField<String> = JsonMissing.of()
                private var type: JsonField<String> = JsonMissing.of()
                private var variables: JsonField<MutableList<TemplateVariable>>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(templatesTemplateBodyContent: TemplatesTemplateBodyContent) =
                    apply {
                        template = templatesTemplateBodyContent.template
                        type = templatesTemplateBodyContent.type
                        variables = templatesTemplateBodyContent.variables.map { it.toMutableList() }
                        additionalProperties = templatesTemplateBodyContent.additionalProperties.toMutableMap()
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
                 * Returns an immutable instance of [TemplatesTemplateBodyContent].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): TemplatesTemplateBodyContent =
                    TemplatesTemplateBodyContent(
                      template,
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
            fun validate(): TemplatesTemplateBodyContent =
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

              return other is TemplatesTemplateBodyContent && template == other.template && type == other.type && variables == other.variables && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(template, type, variables, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "TemplatesTemplateBodyContent{template=$template, type=$type, variables=$variables, additionalProperties=$additionalProperties}"
        }

        class Template @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
            private val template: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,

        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("template") @ExcludeMissing template: JsonField<String> = JsonMissing.of()
            ) : this(
              template, mutableMapOf()
            )

            /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
            fun template(): String = template.getRequired("template")

            /**
             * Returns the raw JSON value of [template].
             *
             * Unlike [template], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("template")
            @ExcludeMissing
            fun _template(): JsonField<String> = template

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
                 * Returns a mutable builder for constructing an instance of [Template].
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

            /** A builder for [Template]. */
            class Builder internal constructor() {

                private var template: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(template: Template) =
                    apply {
                        this.template = template.template
                        additionalProperties = template.additionalProperties.toMutableMap()
                    }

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
                 * Returns an immutable instance of [Template].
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
                fun build(): Template =
                    Template(
                      checkRequired(
                        "template", template
                      ), additionalProperties.toMutableMap()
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
            fun validate(): Template =
                apply {
                    if (validated) {
                      return@apply
                    }

                    template()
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
            internal fun validity(): Int = (if (template.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
              if (this === other) {
                  return true
              }

              return other is Template && template == other.template && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(template, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "Template{template=$template, additionalProperties=$additionalProperties}"
        }
    }

    /** The WhatsApp body. It does not override multiChannel, it replaces it. */
    @JsonDeserialize(using = Whatsapp.Deserializer::class)
    @JsonSerialize(using = Whatsapp.Serializer::class)
    class Whatsapp private constructor(
        private val templatesTemplateBodyContent: TemplatesTemplateBodyContent? = null,
        private val template: Template? = null,
        private val _json: JsonValue? = null,

    ) {

        fun templatesTemplateBodyContent(): Optional<TemplatesTemplateBodyContent> = Optional.ofNullable(templatesTemplateBodyContent)

        fun template(): Optional<Template> = Optional.ofNullable(template)

        fun isTemplatesTemplateBodyContent(): Boolean = templatesTemplateBodyContent != null

        fun isTemplate(): Boolean = template != null

        fun asTemplatesTemplateBodyContent(): TemplatesTemplateBodyContent = templatesTemplateBodyContent.getOrThrow("templatesTemplateBodyContent")

        fun asTemplate(): Template = template.getOrThrow("template")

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
         * Optional<String> result = whatsapp.accept(new Whatsapp.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitTemplatesTemplateBodyContent(TemplatesTemplateBodyContent templatesTemplateBodyContent) {
         *         return Optional.of(templatesTemplateBodyContent.toString());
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
                templatesTemplateBodyContent != null -> visitor.visitTemplatesTemplateBodyContent(templatesTemplateBodyContent)
                template != null -> visitor.visitTemplate(template)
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
        fun validate(): Whatsapp =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitTemplatesTemplateBodyContent(templatesTemplateBodyContent: TemplatesTemplateBodyContent) {
                      templatesTemplateBodyContent.validate()
                    }

                    override fun visitTemplate(template: Template) {
                      template.validate()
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
                override fun visitTemplatesTemplateBodyContent(templatesTemplateBodyContent: TemplatesTemplateBodyContent) = templatesTemplateBodyContent.validity()

                override fun visitTemplate(template: Template) = template.validity()

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Whatsapp && templatesTemplateBodyContent == other.templatesTemplateBodyContent && template == other.template
        }

        override fun hashCode(): Int = Objects.hash(templatesTemplateBodyContent, template)

        override fun toString(): String =
            when {
                templatesTemplateBodyContent != null -> "Whatsapp{templatesTemplateBodyContent=$templatesTemplateBodyContent}"
                template != null -> "Whatsapp{template=$template}"
                _json != null -> "Whatsapp{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Whatsapp")
            }

        companion object {

            @JvmStatic
            fun ofTemplatesTemplateBodyContent(templatesTemplateBodyContent: TemplatesTemplateBodyContent) = Whatsapp(templatesTemplateBodyContent = templatesTemplateBodyContent)

            @JvmStatic
            fun ofTemplate(template: Template) = Whatsapp(template = template)
        }

        /** An interface that defines how to map each variant of [Whatsapp] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitTemplatesTemplateBodyContent(templatesTemplateBodyContent: TemplatesTemplateBodyContent): T

            fun visitTemplate(template: Template): T

            /**
             * Maps an unknown variant of [Whatsapp] to a value of type [T].
             *
             * An instance of [Whatsapp] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Whatsapp: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Whatsapp>(Whatsapp::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Whatsapp {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<TemplatesTemplateBodyContent>())
                          ?.let {
                              Whatsapp(templatesTemplateBodyContent = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<Template>())
                          ?.let {
                              Whatsapp(template = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants (e.g. deserializing from boolean).
                  0 -> Whatsapp(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Whatsapp>(Whatsapp::class) {

            override fun serialize(value: Whatsapp, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.templatesTemplateBodyContent != null -> generator.writeObject(value.templatesTemplateBodyContent)
                  value.template != null -> generator.writeObject(value.template)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Whatsapp")
              }
            }
        }

        class TemplatesTemplateBodyContent @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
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
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
             */
            fun template(): Optional<String> = template.getOptional("template")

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

                /** Returns a mutable builder for constructing an instance of [TemplatesTemplateBodyContent]. */
                @JvmStatic
                fun builder() = Builder()
            }

            /** A builder for [TemplatesTemplateBodyContent]. */
            class Builder internal constructor() {

                private var template: JsonField<String> = JsonMissing.of()
                private var type: JsonField<String> = JsonMissing.of()
                private var variables: JsonField<MutableList<TemplateVariable>>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(templatesTemplateBodyContent: TemplatesTemplateBodyContent) =
                    apply {
                        template = templatesTemplateBodyContent.template
                        type = templatesTemplateBodyContent.type
                        variables = templatesTemplateBodyContent.variables.map { it.toMutableList() }
                        additionalProperties = templatesTemplateBodyContent.additionalProperties.toMutableMap()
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
                 * Returns an immutable instance of [TemplatesTemplateBodyContent].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): TemplatesTemplateBodyContent =
                    TemplatesTemplateBodyContent(
                      template,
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
            fun validate(): TemplatesTemplateBodyContent =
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

              return other is TemplatesTemplateBodyContent && template == other.template && type == other.type && variables == other.variables && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(template, type, variables, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "TemplatesTemplateBodyContent{template=$template, type=$type, variables=$variables, additionalProperties=$additionalProperties}"
        }

        class Template @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
            private val template: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,

        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("template") @ExcludeMissing template: JsonField<String> = JsonMissing.of()
            ) : this(
              template, mutableMapOf()
            )

            /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
            fun template(): String = template.getRequired("template")

            /**
             * Returns the raw JSON value of [template].
             *
             * Unlike [template], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("template")
            @ExcludeMissing
            fun _template(): JsonField<String> = template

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
                 * Returns a mutable builder for constructing an instance of [Template].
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

            /** A builder for [Template]. */
            class Builder internal constructor() {

                private var template: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(template: Template) =
                    apply {
                        this.template = template.template
                        additionalProperties = template.additionalProperties.toMutableMap()
                    }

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
                 * Returns an immutable instance of [Template].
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
                fun build(): Template =
                    Template(
                      checkRequired(
                        "template", template
                      ), additionalProperties.toMutableMap()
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
            fun validate(): Template =
                apply {
                    if (validated) {
                      return@apply
                    }

                    template()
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
            internal fun validity(): Int = (if (template.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
              if (this === other) {
                  return true
              }

              return other is Template && template == other.template && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(template, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "Template{template=$template, additionalProperties=$additionalProperties}"
        }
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
