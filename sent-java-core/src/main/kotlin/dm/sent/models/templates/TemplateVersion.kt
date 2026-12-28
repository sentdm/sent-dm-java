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
import dm.sent.core.getOrThrow
import dm.sent.core.toImmutable
import dm.sent.errors.SentInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** One version of a template. */
class TemplateVersion
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val channelDefinitions: JsonField<ChannelDefinitions>,
    private val channels: JsonField<List<TemplateVersionChannel>>,
    private val definition: JsonField<Definition>,
    private val status: JsonField<String>,
    private val submittedAt: JsonField<OffsetDateTime>,
    private val version: JsonField<Int>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("channel_definitions")
        @ExcludeMissing
        channelDefinitions: JsonField<ChannelDefinitions> = JsonMissing.of(),
        @JsonProperty("channels")
        @ExcludeMissing
        channels: JsonField<List<TemplateVersionChannel>> = JsonMissing.of(),
        @JsonProperty("definition")
        @ExcludeMissing
        definition: JsonField<Definition> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<String> = JsonMissing.of(),
        @JsonProperty("submitted_at")
        @ExcludeMissing
        submittedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("version") @ExcludeMissing version: JsonField<Int> = JsonMissing.of(),
    ) : this(channelDefinitions, channels, definition, status, submittedAt, version, mutableMapOf())

    /**
     * For a template written as content (STL): the content of the channels that have their own, by
     * channel. A channel not listed uses definition. Omitted when there is none.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun channelDefinitions(): Optional<ChannelDefinitions> =
        channelDefinitions.getOptional("channel_definitions")

    /**
     * The review on each channel, in canonical order: sms, whatsapp, rcs, mms. A channel whose
     * content did not change is not reviewed again and stays on its older version, which is listed
     * too.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun channels(): Optional<List<TemplateVersionChannel>> = channels.getOptional("channels")

    /**
     * The version's content
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun definition(): Optional<Definition> = definition.getOptional("definition")

    /**
     * DRAFT for an edit not submitted yet, PENDING while it is in review, APPROVED once at least
     * one channel approved it, REJECTED when no channel approved it or is reviewing it, or
     * SUPERSEDED when a newer version replaced it before it was decided. A legacy template's is the
     * template's own status.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun status(): Optional<String> = status.getOptional("status")

    /**
     * When it was submitted for review. Null for a draft, and for a legacy template, which does not
     * record it.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun submittedAt(): Optional<OffsetDateTime> = submittedAt.getOptional("submitted_at")

    /**
     * 1 for the first version, counting up
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun version(): Optional<Int> = version.getOptional("version")

    /**
     * Returns the raw JSON value of [channelDefinitions].
     *
     * Unlike [channelDefinitions], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("channel_definitions")
    @ExcludeMissing
    fun _channelDefinitions(): JsonField<ChannelDefinitions> = channelDefinitions

    /**
     * Returns the raw JSON value of [channels].
     *
     * Unlike [channels], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("channels")
    @ExcludeMissing
    fun _channels(): JsonField<List<TemplateVersionChannel>> = channels

    /**
     * Returns the raw JSON value of [definition].
     *
     * Unlike [definition], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("definition")
    @ExcludeMissing
    fun _definition(): JsonField<Definition> = definition

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<String> = status

    /**
     * Returns the raw JSON value of [submittedAt].
     *
     * Unlike [submittedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("submitted_at")
    @ExcludeMissing
    fun _submittedAt(): JsonField<OffsetDateTime> = submittedAt

    /**
     * Returns the raw JSON value of [version].
     *
     * Unlike [version], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("version") @ExcludeMissing fun _version(): JsonField<Int> = version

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

        /** Returns a mutable builder for constructing an instance of [TemplateVersion]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [TemplateVersion]. */
    class Builder internal constructor() {

        private var channelDefinitions: JsonField<ChannelDefinitions> = JsonMissing.of()
        private var channels: JsonField<MutableList<TemplateVersionChannel>>? = null
        private var definition: JsonField<Definition> = JsonMissing.of()
        private var status: JsonField<String> = JsonMissing.of()
        private var submittedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var version: JsonField<Int> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(templateVersion: TemplateVersion) = apply {
            channelDefinitions = templateVersion.channelDefinitions
            channels = templateVersion.channels.map { it.toMutableList() }
            definition = templateVersion.definition
            status = templateVersion.status
            submittedAt = templateVersion.submittedAt
            version = templateVersion.version
            additionalProperties = templateVersion.additionalProperties.toMutableMap()
        }

        /**
         * For a template written as content (STL): the content of the channels that have their own,
         * by channel. A channel not listed uses definition. Omitted when there is none.
         */
        fun channelDefinitions(channelDefinitions: ChannelDefinitions?) =
            channelDefinitions(JsonField.ofNullable(channelDefinitions))

        /**
         * Alias for calling [Builder.channelDefinitions] with `channelDefinitions.orElse(null)`.
         */
        fun channelDefinitions(channelDefinitions: Optional<ChannelDefinitions>) =
            channelDefinitions(channelDefinitions.getOrNull())

        /**
         * Sets [Builder.channelDefinitions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.channelDefinitions] with a well-typed
         * [ChannelDefinitions] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun channelDefinitions(channelDefinitions: JsonField<ChannelDefinitions>) = apply {
            this.channelDefinitions = channelDefinitions
        }

        /**
         * The review on each channel, in canonical order: sms, whatsapp, rcs, mms. A channel whose
         * content did not change is not reviewed again and stays on its older version, which is
         * listed too.
         */
        fun channels(channels: List<TemplateVersionChannel>) = channels(JsonField.of(channels))

        /**
         * Sets [Builder.channels] to an arbitrary JSON value.
         *
         * You should usually call [Builder.channels] with a well-typed
         * `List<TemplateVersionChannel>` value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun channels(channels: JsonField<List<TemplateVersionChannel>>) = apply {
            this.channels = channels.map { it.toMutableList() }
        }

        /**
         * Adds a single [TemplateVersionChannel] to [channels].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addChannel(channel: TemplateVersionChannel) = apply {
            channels =
                (channels ?: JsonField.of(mutableListOf())).also {
                    checkKnown("channels", it).add(channel)
                }
        }

        /** The version's content */
        fun definition(definition: Definition?) = definition(JsonField.ofNullable(definition))

        /** Alias for calling [Builder.definition] with `definition.orElse(null)`. */
        fun definition(definition: Optional<Definition>) = definition(definition.getOrNull())

        /**
         * Sets [Builder.definition] to an arbitrary JSON value.
         *
         * You should usually call [Builder.definition] with a well-typed [Definition] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun definition(definition: JsonField<Definition>) = apply { this.definition = definition }

        /** Alias for calling [definition] with `Definition.ofTemplate(template)`. */
        fun definition(template: TemplateDefinition) = definition(Definition.ofTemplate(template))

        /** Alias for calling [definition] with `Definition.ofStlDocument(stlDocument)`. */
        fun definition(stlDocument: StlDocument) = definition(Definition.ofStlDocument(stlDocument))

        /**
         * DRAFT for an edit not submitted yet, PENDING while it is in review, APPROVED once at
         * least one channel approved it, REJECTED when no channel approved it or is reviewing it,
         * or SUPERSEDED when a newer version replaced it before it was decided. A legacy template's
         * is the template's own status.
         */
        fun status(status: String) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun status(status: JsonField<String>) = apply { this.status = status }

        /**
         * When it was submitted for review. Null for a draft, and for a legacy template, which does
         * not record it.
         */
        fun submittedAt(submittedAt: OffsetDateTime?) =
            submittedAt(JsonField.ofNullable(submittedAt))

        /** Alias for calling [Builder.submittedAt] with `submittedAt.orElse(null)`. */
        fun submittedAt(submittedAt: Optional<OffsetDateTime>) =
            submittedAt(submittedAt.getOrNull())

        /**
         * Sets [Builder.submittedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.submittedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun submittedAt(submittedAt: JsonField<OffsetDateTime>) = apply {
            this.submittedAt = submittedAt
        }

        /** 1 for the first version, counting up */
        fun version(version: Int) = version(JsonField.of(version))

        /**
         * Sets [Builder.version] to an arbitrary JSON value.
         *
         * You should usually call [Builder.version] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun version(version: JsonField<Int>) = apply { this.version = version }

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
         * Returns an immutable instance of [TemplateVersion].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): TemplateVersion =
            TemplateVersion(
                channelDefinitions,
                (channels ?: JsonMissing.of()).map { it.toImmutable() },
                definition,
                status,
                submittedAt,
                version,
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
    fun validate(): TemplateVersion = apply {
        if (validated) {
            return@apply
        }

        channelDefinitions().ifPresent { it.validate() }
        channels().ifPresent { it.forEach { it.validate() } }
        definition().ifPresent { it.validate() }
        status()
        submittedAt()
        version()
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
        (channelDefinitions.asKnown().getOrNull()?.validity() ?: 0) +
            (channels.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (definition.asKnown().getOrNull()?.validity() ?: 0) +
            (if (status.asKnown().isPresent) 1 else 0) +
            (if (submittedAt.asKnown().isPresent) 1 else 0) +
            (if (version.asKnown().isPresent) 1 else 0)

    /**
     * For a template written as content (STL): the content of the channels that have their own, by
     * channel. A channel not listed uses definition. Omitted when there is none.
     */
    class ChannelDefinitions
    @JsonCreator
    private constructor(
        @com.fasterxml.jackson.annotation.JsonValue
        private val additionalProperties: Map<String, JsonValue>
    ) {

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [ChannelDefinitions]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [ChannelDefinitions]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(channelDefinitions: ChannelDefinitions) = apply {
                additionalProperties = channelDefinitions.additionalProperties.toMutableMap()
            }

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
             * Returns an immutable instance of [ChannelDefinitions].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): ChannelDefinitions = ChannelDefinitions(additionalProperties.toImmutable())
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SentInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): ChannelDefinitions = apply {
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ChannelDefinitions && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "ChannelDefinitions{additionalProperties=$additionalProperties}"
    }

    /** The version's content */
    @JsonDeserialize(using = Definition.Deserializer::class)
    @JsonSerialize(using = Definition.Serializer::class)
    class Definition
    private constructor(
        private val template: TemplateDefinition? = null,
        private val stlDocument: StlDocument? = null,
        private val _json: JsonValue? = null,
    ) {

        /**
         * Complete definition of a message template including header, body, footer, and buttons
         * (the legacy definition). Legacy definitions are deprecated and stop being accepted on 1
         * March 2027; write templates as STL (an object with `stlVersion`).
         */
        fun template(): Optional<TemplateDefinition> = Optional.ofNullable(template)

        /**
         * One message written in STL. Shared properties work on every channel that has the feature;
         * x_<channel> blocks hold features only one channel has. Channel limits live in the
         * descriptions, not in the shared properties, because they differ per channel. Extension
         * blocks do encode their channel's limits.
         */
        fun stlDocument(): Optional<StlDocument> = Optional.ofNullable(stlDocument)

        fun isTemplate(): Boolean = template != null

        fun isStlDocument(): Boolean = stlDocument != null

        /**
         * Complete definition of a message template including header, body, footer, and buttons
         * (the legacy definition). Legacy definitions are deprecated and stop being accepted on 1
         * March 2027; write templates as STL (an object with `stlVersion`).
         */
        fun asTemplate(): TemplateDefinition = template.getOrThrow("template")

        /**
         * One message written in STL. Shared properties work on every channel that has the feature;
         * x_<channel> blocks hold features only one channel has. Channel limits live in the
         * descriptions, not in the shared properties, because they differ per channel. Extension
         * blocks do encode their channel's limits.
         */
        fun asStlDocument(): StlDocument = stlDocument.getOrThrow("stlDocument")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import dm.sent.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = definition.accept(new Definition.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitTemplate(TemplateDefinition template) {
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
         * @throws SentInvalidDataException if [Visitor.unknown] is not overridden in [visitor] and
         *   the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                template != null -> visitor.visitTemplate(template)
                stlDocument != null -> visitor.visitStlDocument(stlDocument)
                else -> visitor.unknown(_json)
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SentInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Definition = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitTemplate(template: TemplateDefinition) {
                        template.validate()
                    }

                    override fun visitStlDocument(stlDocument: StlDocument) {
                        stlDocument.validate()
                    }
                }
            )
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            accept(
                object : Visitor<Int> {
                    override fun visitTemplate(template: TemplateDefinition) = template.validity()

                    override fun visitStlDocument(stlDocument: StlDocument) = stlDocument.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Definition &&
                template == other.template &&
                stlDocument == other.stlDocument
        }

        override fun hashCode(): Int = Objects.hash(template, stlDocument)

        override fun toString(): String =
            when {
                template != null -> "Definition{template=$template}"
                stlDocument != null -> "Definition{stlDocument=$stlDocument}"
                _json != null -> "Definition{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Definition")
            }

        companion object {

            /**
             * Complete definition of a message template including header, body, footer, and buttons
             * (the legacy definition). Legacy definitions are deprecated and stop being accepted on
             * 1 March 2027; write templates as STL (an object with `stlVersion`).
             */
            @JvmStatic
            fun ofTemplate(template: TemplateDefinition) = Definition(template = template)

            /**
             * One message written in STL. Shared properties work on every channel that has the
             * feature; x_<channel> blocks hold features only one channel has. Channel limits live
             * in the descriptions, not in the shared properties, because they differ per channel.
             * Extension blocks do encode their channel's limits.
             */
            @JvmStatic
            fun ofStlDocument(stlDocument: StlDocument) = Definition(stlDocument = stlDocument)
        }

        /**
         * An interface that defines how to map each variant of [Definition] to a value of type [T].
         */
        interface Visitor<out T> {

            /**
             * Complete definition of a message template including header, body, footer, and buttons
             * (the legacy definition). Legacy definitions are deprecated and stop being accepted on
             * 1 March 2027; write templates as STL (an object with `stlVersion`).
             */
            fun visitTemplate(template: TemplateDefinition): T

            /**
             * One message written in STL. Shared properties work on every channel that has the
             * feature; x_<channel> blocks hold features only one channel has. Channel limits live
             * in the descriptions, not in the shared properties, because they differ per channel.
             * Extension blocks do encode their channel's limits.
             */
            fun visitStlDocument(stlDocument: StlDocument): T

            /**
             * Maps an unknown variant of [Definition] to a value of type [T].
             *
             * An instance of [Definition] can contain an unknown variant if it was deserialized
             * from data that doesn't match any known variant. For example, if the SDK is on an
             * older version than the API, then the API may respond with new variants that the SDK
             * is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw SentInvalidDataException("Unknown Definition: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Definition>(Definition::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Definition {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<TemplateDefinition>())?.let {
                                Definition(template = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<StlDocument>())?.let {
                                Definition(stlDocument = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> Definition(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<Definition>(Definition::class) {

            override fun serialize(
                value: Definition,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.template != null -> generator.writeObject(value.template)
                    value.stlDocument != null -> generator.writeObject(value.stlDocument)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Definition")
                }
            }
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TemplateVersion &&
            channelDefinitions == other.channelDefinitions &&
            channels == other.channels &&
            definition == other.definition &&
            status == other.status &&
            submittedAt == other.submittedAt &&
            version == other.version &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            channelDefinitions,
            channels,
            definition,
            status,
            submittedAt,
            version,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "TemplateVersion{channelDefinitions=$channelDefinitions, channels=$channels, definition=$definition, status=$status, submittedAt=$submittedAt, version=$version, additionalProperties=$additionalProperties}"
}
