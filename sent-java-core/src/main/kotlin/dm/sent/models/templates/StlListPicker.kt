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
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Aliases: List message, List picker. Group: Lists and pickers. Usage: Map it to the Viber list
 * message or the Apple list picker; the body is the list's prompt. Let the recipient pick from a
 * menu; elsewhere a good candidate to simplify into reply buttons or numbered lines in the body.
 */
class StlListPicker
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val sections: JsonField<List<Section>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("sections")
        @ExcludeMissing
        sections: JsonField<List<Section>> = JsonMissing.of()
    ) : this(sections, mutableMapOf())

    /**
     * Aliases: Sections. Group: Lists and pickers. Usage: Map each item to an Apple list picker
     * section; Viber takes one section. Group the options; merge them into one section where a
     * channel has no sections.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly
     *   missing or null (e.g. if the server responded with an unexpected value).
     */
    fun sections(): List<Section> = sections.getRequired("sections")

    /**
     * Returns the raw JSON value of [sections].
     *
     * Unlike [sections], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sections") @ExcludeMissing fun _sections(): JsonField<List<Section>> = sections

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
         * Returns a mutable builder for constructing an instance of [StlListPicker].
         *
         * The following fields are required:
         * ```java
         * .sections()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [StlListPicker]. */
    class Builder internal constructor() {

        private var sections: JsonField<MutableList<Section>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(stlListPicker: StlListPicker) = apply {
            sections = stlListPicker.sections.map { it.toMutableList() }
            additionalProperties = stlListPicker.additionalProperties.toMutableMap()
        }

        /**
         * Aliases: Sections. Group: Lists and pickers. Usage: Map each item to an Apple list picker
         * section; Viber takes one section. Group the options; merge them into one section where a
         * channel has no sections.
         */
        fun sections(sections: List<Section>) = sections(JsonField.of(sections))

        /**
         * Sets [Builder.sections] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sections] with a well-typed `List<Section>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sections(sections: JsonField<List<Section>>) = apply {
            this.sections = sections.map { it.toMutableList() }
        }

        /**
         * Adds a single [Section] to [sections].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSection(section: Section) = apply {
            sections =
                (sections ?: JsonField.of(mutableListOf())).also {
                    checkKnown("sections", it).add(section)
                }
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
         * Returns an immutable instance of [StlListPicker].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .sections()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): StlListPicker =
            StlListPicker(
                checkRequired("sections", sections).map { it.toImmutable() },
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
    fun validate(): StlListPicker = apply {
        if (validated) {
            return@apply
        }

        sections().forEach { it.validate() }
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
        (sections.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

    class Section
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val items: JsonField<List<Item>>,
        private val multiple: JsonField<Boolean>,
        private val title: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("items") @ExcludeMissing items: JsonField<List<Item>> = JsonMissing.of(),
            @JsonProperty("multiple")
            @ExcludeMissing
            multiple: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("title") @ExcludeMissing title: JsonField<String> = JsonMissing.of(),
        ) : this(items, multiple, title, mutableMapOf())

        /**
         * Aliases: Selectable replies, Items. Group: Lists and pickers. Usage: Map each item to one
         * list option. Show the options to pick from; past a channel's count (Viber 2–5), drop the
         * last items.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun items(): List<Item> = items.getRequired("items")

        /**
         * Aliases: Multi-select. Group: Lists and pickers. Usage: Map it to the Apple per-section
         * multi-select flag. Let the recipient pick more than one option; where a channel allows
         * one pick only, a good candidate to remove.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun multiple(): Optional<Boolean> = multiple.getOptional("multiple")

        /**
         * Aliases: Section title. Group: Lists and pickers. Usage: Map it to the Apple list picker
         * section title. Name a group of options; drop it where a channel has no sections.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun title(): Optional<String> = title.getOptional("title")

        /**
         * Returns the raw JSON value of [items].
         *
         * Unlike [items], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("items") @ExcludeMissing fun _items(): JsonField<List<Item>> = items

        /**
         * Returns the raw JSON value of [multiple].
         *
         * Unlike [multiple], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("multiple") @ExcludeMissing fun _multiple(): JsonField<Boolean> = multiple

        /**
         * Returns the raw JSON value of [title].
         *
         * Unlike [title], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("title") @ExcludeMissing fun _title(): JsonField<String> = title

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
             * Returns a mutable builder for constructing an instance of [Section].
             *
             * The following fields are required:
             * ```java
             * .items()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Section]. */
        class Builder internal constructor() {

            private var items: JsonField<MutableList<Item>>? = null
            private var multiple: JsonField<Boolean> = JsonMissing.of()
            private var title: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(section: Section) = apply {
                items = section.items.map { it.toMutableList() }
                multiple = section.multiple
                title = section.title
                additionalProperties = section.additionalProperties.toMutableMap()
            }

            /**
             * Aliases: Selectable replies, Items. Group: Lists and pickers. Usage: Map each item to
             * one list option. Show the options to pick from; past a channel's count (Viber 2–5),
             * drop the last items.
             */
            fun items(items: List<Item>) = items(JsonField.of(items))

            /**
             * Sets [Builder.items] to an arbitrary JSON value.
             *
             * You should usually call [Builder.items] with a well-typed `List<Item>` value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun items(items: JsonField<List<Item>>) = apply {
                this.items = items.map { it.toMutableList() }
            }

            /**
             * Adds a single [Item] to [items].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addItem(item: Item) = apply {
                items =
                    (items ?: JsonField.of(mutableListOf())).also {
                        checkKnown("items", it).add(item)
                    }
            }

            /**
             * Aliases: Multi-select. Group: Lists and pickers. Usage: Map it to the Apple
             * per-section multi-select flag. Let the recipient pick more than one option; where a
             * channel allows one pick only, a good candidate to remove.
             */
            fun multiple(multiple: Boolean) = multiple(JsonField.of(multiple))

            /**
             * Sets [Builder.multiple] to an arbitrary JSON value.
             *
             * You should usually call [Builder.multiple] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun multiple(multiple: JsonField<Boolean>) = apply { this.multiple = multiple }

            /**
             * Aliases: Section title. Group: Lists and pickers. Usage: Map it to the Apple list
             * picker section title. Name a group of options; drop it where a channel has no
             * sections.
             */
            fun title(title: String) = title(JsonField.of(title))

            /**
             * Sets [Builder.title] to an arbitrary JSON value.
             *
             * You should usually call [Builder.title] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun title(title: JsonField<String>) = apply { this.title = title }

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
             * Returns an immutable instance of [Section].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .items()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Section =
                Section(
                    checkRequired("items", items).map { it.toImmutable() },
                    multiple,
                    title,
                    additionalProperties.toMutableMap(),
                )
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
        fun validate(): Section = apply {
            if (validated) {
                return@apply
            }

            items().forEach { it.validate() }
            multiple()
            title()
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
            (items.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (multiple.asKnown().isPresent) 1 else 0) +
                (if (title.asKnown().isPresent) 1 else 0)

        class Item
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val title: JsonField<String>,
            private val image: JsonField<String>,
            private val subtitle: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("title") @ExcludeMissing title: JsonField<String> = JsonMissing.of(),
                @JsonProperty("image") @ExcludeMissing image: JsonField<String> = JsonMissing.of(),
                @JsonProperty("subtitle")
                @ExcludeMissing
                subtitle: JsonField<String> = JsonMissing.of(),
            ) : this(id, title, image, subtitle, mutableMapOf())

            /**
             * Aliases: none. Group: Lists and pickers. Usage: Send it back as the answer when the
             * option is picked. Keep it on every channel that has lists.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun id(): String = id.getRequired("id")

            /**
             * Aliases: Item title. Group: Lists and pickers. Usage: Map it to the option's text.
             * Name the option; never remove it.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun title(): String = title.getRequired("title")

            /**
             * Aliases: Item image. Group: Lists and pickers. Usage: Map it to the Apple list picker
             * item image (60×60 pt, 180 px @3x). Show a picture beside the option; drop it on
             * Viber.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun image(): Optional<String> = image.getOptional("image")

            /**
             * Aliases: Item subtitle. Group: Lists and pickers. Usage: Map it to the WhatsApp list
             * row description (72 characters) or the Apple list picker item subtitle. Add a second
             * line to the option; drop it on Viber.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun subtitle(): Optional<String> = subtitle.getOptional("subtitle")

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [title].
             *
             * Unlike [title], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("title") @ExcludeMissing fun _title(): JsonField<String> = title

            /**
             * Returns the raw JSON value of [image].
             *
             * Unlike [image], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("image") @ExcludeMissing fun _image(): JsonField<String> = image

            /**
             * Returns the raw JSON value of [subtitle].
             *
             * Unlike [subtitle], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("subtitle") @ExcludeMissing fun _subtitle(): JsonField<String> = subtitle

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
                 * Returns a mutable builder for constructing an instance of [Item].
                 *
                 * The following fields are required:
                 * ```java
                 * .id()
                 * .title()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Item]. */
            class Builder internal constructor() {

                private var id: JsonField<String>? = null
                private var title: JsonField<String>? = null
                private var image: JsonField<String> = JsonMissing.of()
                private var subtitle: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(item: Item) = apply {
                    id = item.id
                    title = item.title
                    image = item.image
                    subtitle = item.subtitle
                    additionalProperties = item.additionalProperties.toMutableMap()
                }

                /**
                 * Aliases: none. Group: Lists and pickers. Usage: Send it back as the answer when
                 * the option is picked. Keep it on every channel that has lists.
                 */
                fun id(id: String) = id(JsonField.of(id))

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                /**
                 * Aliases: Item title. Group: Lists and pickers. Usage: Map it to the option's
                 * text. Name the option; never remove it.
                 */
                fun title(title: String) = title(JsonField.of(title))

                /**
                 * Sets [Builder.title] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.title] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun title(title: JsonField<String>) = apply { this.title = title }

                /**
                 * Aliases: Item image. Group: Lists and pickers. Usage: Map it to the Apple list
                 * picker item image (60×60 pt, 180 px @3x). Show a picture beside the option; drop
                 * it on Viber.
                 */
                fun image(image: String) = image(JsonField.of(image))

                /**
                 * Sets [Builder.image] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.image] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun image(image: JsonField<String>) = apply { this.image = image }

                /**
                 * Aliases: Item subtitle. Group: Lists and pickers. Usage: Map it to the WhatsApp
                 * list row description (72 characters) or the Apple list picker item subtitle. Add
                 * a second line to the option; drop it on Viber.
                 */
                fun subtitle(subtitle: String) = subtitle(JsonField.of(subtitle))

                /**
                 * Sets [Builder.subtitle] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.subtitle] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun subtitle(subtitle: JsonField<String>) = apply { this.subtitle = subtitle }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Item].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .id()
                 * .title()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Item =
                    Item(
                        checkRequired("id", id),
                        checkRequired("title", title),
                        image,
                        subtitle,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws SentInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Item = apply {
                if (validated) {
                    return@apply
                }

                id()
                title()
                image()
                subtitle()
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
                (if (id.asKnown().isPresent) 1 else 0) +
                    (if (title.asKnown().isPresent) 1 else 0) +
                    (if (image.asKnown().isPresent) 1 else 0) +
                    (if (subtitle.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Item &&
                    id == other.id &&
                    title == other.title &&
                    image == other.image &&
                    subtitle == other.subtitle &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(id, title, image, subtitle, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Item{id=$id, title=$title, image=$image, subtitle=$subtitle, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Section &&
                items == other.items &&
                multiple == other.multiple &&
                title == other.title &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(items, multiple, title, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Section{items=$items, multiple=$multiple, title=$title, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is StlListPicker &&
            sections == other.sections &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(sections, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "StlListPicker{sections=$sections, additionalProperties=$additionalProperties}"
}
