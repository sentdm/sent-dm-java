// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.BaseDeserializer
import dm.sent.core.BaseSerializer
import dm.sent.core.JsonValue
import dm.sent.core.allMaxBy
import dm.sent.core.getOrThrow
import dm.sent.errors.SentInvalidDataException
import java.util.Objects
import java.util.Optional

/** What a template sends: a legacy definition, or an STL document (an object with `stlVersion`). */
@JsonDeserialize(using = AnyTemplateDefinition.Deserializer::class)
@JsonSerialize(using = AnyTemplateDefinition.Serializer::class)
class AnyTemplateDefinition
private constructor(
    private val templateDefinition: TemplateDefinition? = null,
    private val stlDocument: StlDocument? = null,
    private val _json: JsonValue? = null,
) {

    /**
     * Complete definition of a message template including header, body, footer, and buttons (the
     * legacy definition). Legacy definitions are deprecated and stop being accepted on 1 March
     * 2027; write templates as STL (an object with `stlVersion`).
     */
    fun templateDefinition(): Optional<TemplateDefinition> = Optional.ofNullable(templateDefinition)

    /**
     * One message written in STL. Shared properties work on every channel that has the feature;
     * x_<channel> blocks hold features only one channel has. Channel limits live in the
     * descriptions, not in the shared properties, because they differ per channel. Extension blocks
     * do encode their channel's limits.
     */
    fun stlDocument(): Optional<StlDocument> = Optional.ofNullable(stlDocument)

    fun isTemplateDefinition(): Boolean = templateDefinition != null

    fun isStlDocument(): Boolean = stlDocument != null

    /**
     * Complete definition of a message template including header, body, footer, and buttons (the
     * legacy definition). Legacy definitions are deprecated and stop being accepted on 1 March
     * 2027; write templates as STL (an object with `stlVersion`).
     */
    fun asTemplateDefinition(): TemplateDefinition =
        templateDefinition.getOrThrow("templateDefinition")

    /**
     * One message written in STL. Shared properties work on every channel that has the feature;
     * x_<channel> blocks hold features only one channel has. Channel limits live in the
     * descriptions, not in the shared properties, because they differ per channel. Extension blocks
     * do encode their channel's limits.
     */
    fun asStlDocument(): StlDocument = stlDocument.getOrThrow("stlDocument")

    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

    /**
     * Maps this instance's current variant to a value of type [T] using the given [visitor].
     *
     * Note that this method is _not_ forwards compatible with new variants from the API, unless
     * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the
     * SDK gracefully, consider overriding [Visitor.unknown]:
     * ```java
     * import dm.sent.core.JsonValue;
     * import java.util.Optional;
     *
     * Optional<String> result = anyTemplateDefinition.accept(new AnyTemplateDefinition.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitTemplateDefinition(TemplateDefinition templateDefinition) {
     *         return Optional.of(templateDefinition.toString());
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
     * @throws SentInvalidDataException if [Visitor.unknown] is not overridden in [visitor] and the
     *   current variant is unknown.
     */
    fun <T> accept(visitor: Visitor<T>): T =
        when {
            templateDefinition != null -> visitor.visitTemplateDefinition(templateDefinition)
            stlDocument != null -> visitor.visitStlDocument(stlDocument)
            else -> visitor.unknown(_json)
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
    fun validate(): AnyTemplateDefinition = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitTemplateDefinition(templateDefinition: TemplateDefinition) {
                    templateDefinition.validate()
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        accept(
            object : Visitor<Int> {
                override fun visitTemplateDefinition(templateDefinition: TemplateDefinition) =
                    templateDefinition.validity()

                override fun visitStlDocument(stlDocument: StlDocument) = stlDocument.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AnyTemplateDefinition &&
            templateDefinition == other.templateDefinition &&
            stlDocument == other.stlDocument
    }

    override fun hashCode(): Int = Objects.hash(templateDefinition, stlDocument)

    override fun toString(): String =
        when {
            templateDefinition != null ->
                "AnyTemplateDefinition{templateDefinition=$templateDefinition}"
            stlDocument != null -> "AnyTemplateDefinition{stlDocument=$stlDocument}"
            _json != null -> "AnyTemplateDefinition{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid AnyTemplateDefinition")
        }

    companion object {

        /**
         * Complete definition of a message template including header, body, footer, and buttons
         * (the legacy definition). Legacy definitions are deprecated and stop being accepted on 1
         * March 2027; write templates as STL (an object with `stlVersion`).
         */
        @JvmStatic
        fun ofTemplateDefinition(templateDefinition: TemplateDefinition) =
            AnyTemplateDefinition(templateDefinition = templateDefinition)

        /**
         * One message written in STL. Shared properties work on every channel that has the feature;
         * x_<channel> blocks hold features only one channel has. Channel limits live in the
         * descriptions, not in the shared properties, because they differ per channel. Extension
         * blocks do encode their channel's limits.
         */
        @JvmStatic
        fun ofStlDocument(stlDocument: StlDocument) =
            AnyTemplateDefinition(stlDocument = stlDocument)
    }

    /**
     * An interface that defines how to map each variant of [AnyTemplateDefinition] to a value of
     * type [T].
     */
    interface Visitor<out T> {

        /**
         * Complete definition of a message template including header, body, footer, and buttons
         * (the legacy definition). Legacy definitions are deprecated and stop being accepted on 1
         * March 2027; write templates as STL (an object with `stlVersion`).
         */
        fun visitTemplateDefinition(templateDefinition: TemplateDefinition): T

        /**
         * One message written in STL. Shared properties work on every channel that has the feature;
         * x_<channel> blocks hold features only one channel has. Channel limits live in the
         * descriptions, not in the shared properties, because they differ per channel. Extension
         * blocks do encode their channel's limits.
         */
        fun visitStlDocument(stlDocument: StlDocument): T

        /**
         * Maps an unknown variant of [AnyTemplateDefinition] to a value of type [T].
         *
         * An instance of [AnyTemplateDefinition] can contain an unknown variant if it was
         * deserialized from data that doesn't match any known variant. For example, if the SDK is
         * on an older version than the API, then the API may respond with new variants that the SDK
         * is unaware of.
         *
         * @throws SentInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw SentInvalidDataException("Unknown AnyTemplateDefinition: $json")
        }
    }

    internal class Deserializer :
        BaseDeserializer<AnyTemplateDefinition>(AnyTemplateDefinition::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): AnyTemplateDefinition {
            val json = JsonValue.fromJsonNode(node)

            val bestMatches =
                sequenceOf(
                        tryDeserialize(node, jacksonTypeRef<TemplateDefinition>())?.let {
                            AnyTemplateDefinition(templateDefinition = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<StlDocument>())?.let {
                            AnyTemplateDefinition(stlDocument = it, _json = json)
                        },
                    )
                    .filterNotNull()
                    .allMaxBy { it.validity() }
                    .toList()
            return when (bestMatches.size) {
                // This can happen if what we're deserializing is completely incompatible with all
                // the possible variants (e.g. deserializing from boolean).
                0 -> AnyTemplateDefinition(_json = json)
                1 -> bestMatches.single()
                // If there's more than one match with the highest validity, then use the first
                // completely valid match, or simply the first match if none are completely valid.
                else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
            }
        }
    }

    internal class Serializer :
        BaseSerializer<AnyTemplateDefinition>(AnyTemplateDefinition::class) {

        override fun serialize(
            value: AnyTemplateDefinition,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.templateDefinition != null -> generator.writeObject(value.templateDefinition)
                value.stlDocument != null -> generator.writeObject(value.stlDocument)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid AnyTemplateDefinition")
            }
        }
    }
}
