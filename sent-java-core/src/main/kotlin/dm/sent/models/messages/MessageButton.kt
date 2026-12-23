// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.messages

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import dm.sent.core.ExcludeMissing
import dm.sent.core.JsonField
import dm.sent.core.JsonMissing
import dm.sent.core.JsonValue
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.messages.MessageButton
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class MessageButton @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val event: JsonField<Event>,
    private val location: JsonField<Location>,
    private val postbackData: JsonField<String>,
    private val text: JsonField<String>,
    private val type: JsonField<String>,
    private val value: JsonField<String>,
    private val webview: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("event") @ExcludeMissing event: JsonField<Event> = JsonMissing.of(),
        @JsonProperty("location") @ExcludeMissing location: JsonField<Location> = JsonMissing.of(),
        @JsonProperty("postbackData") @ExcludeMissing postbackData: JsonField<String> = JsonMissing.of(),
        @JsonProperty("text") @ExcludeMissing text: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonField<String> = JsonMissing.of(),
        @JsonProperty("value") @ExcludeMissing value: JsonField<String> = JsonMissing.of(),
        @JsonProperty("webview") @ExcludeMissing webview: JsonField<String> = JsonMissing.of()
    ) : this(
      event,
      location,
      postbackData,
      text,
      type,
      value,
      webview,
      mutableMapOf(),
    )

    /**
     * The event a calendar button adds: title, start and end as ISO 8601 date-times, and a description.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun event(): Optional<Event> = event.getOptional("event")

    /**
     * The place a view_location button shows: its coordinates, and the label on the pin.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun location(): Optional<Location> = location.getOptional("location")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun postbackData(): Optional<String> = postbackData.getOptional("postbackData")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun text(): Optional<String> = text.getOptional("text")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun type(): Optional<String> = type.getOptional("type")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun value(): Optional<String> = value.getOptional("value")

    /**
     * A url button whose page RCS opens inside the chat: FULL, HALF or TALL, as Google names the sizes. Null
     * opens it in the browser.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun webview(): Optional<String> = webview.getOptional("webview")

    /**
     * Returns the raw JSON value of [event].
     *
     * Unlike [event], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("event")
    @ExcludeMissing
    fun _event(): JsonField<Event> = event

    /**
     * Returns the raw JSON value of [location].
     *
     * Unlike [location], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("location")
    @ExcludeMissing
    fun _location(): JsonField<Location> = location

    /**
     * Returns the raw JSON value of [postbackData].
     *
     * Unlike [postbackData], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("postbackData")
    @ExcludeMissing
    fun _postbackData(): JsonField<String> = postbackData

    /**
     * Returns the raw JSON value of [text].
     *
     * Unlike [text], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("text")
    @ExcludeMissing
    fun _text(): JsonField<String> = text

    /**
     * Returns the raw JSON value of [type].
     *
     * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("type")
    @ExcludeMissing
    fun _type(): JsonField<String> = type

    /**
     * Returns the raw JSON value of [value].
     *
     * Unlike [value], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("value")
    @ExcludeMissing
    fun _value(): JsonField<String> = value

    /**
     * Returns the raw JSON value of [webview].
     *
     * Unlike [webview], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("webview")
    @ExcludeMissing
    fun _webview(): JsonField<String> = webview

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
      additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /** Returns a mutable builder for constructing an instance of [MessageButton]. */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [MessageButton]. */
    class Builder internal constructor() {

        private var event: JsonField<Event> = JsonMissing.of()
        private var location: JsonField<Location> = JsonMissing.of()
        private var postbackData: JsonField<String> = JsonMissing.of()
        private var text: JsonField<String> = JsonMissing.of()
        private var type: JsonField<String> = JsonMissing.of()
        private var value: JsonField<String> = JsonMissing.of()
        private var webview: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(messageButton: MessageButton) =
            apply {
                event = messageButton.event
                location = messageButton.location
                postbackData = messageButton.postbackData
                text = messageButton.text
                type = messageButton.type
                value = messageButton.value
                webview = messageButton.webview
                additionalProperties = messageButton.additionalProperties.toMutableMap()
            }

        /** The event a calendar button adds: title, start and end as ISO 8601 date-times, and a description. */
        fun event(event: Event?) = event(JsonField.ofNullable(event))

        /** Alias for calling [Builder.event] with `event.orElse(null)`. */
        fun event(event: Optional<Event>) = event(event.getOrNull())

        /**
         * Sets [Builder.event] to an arbitrary JSON value.
         *
         * You should usually call [Builder.event] with a well-typed [Event] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun event(event: JsonField<Event>) =
            apply {
                this.event = event
            }

        /** The place a view_location button shows: its coordinates, and the label on the pin. */
        fun location(location: Location?) = location(JsonField.ofNullable(location))

        /** Alias for calling [Builder.location] with `location.orElse(null)`. */
        fun location(location: Optional<Location>) = location(location.getOrNull())

        /**
         * Sets [Builder.location] to an arbitrary JSON value.
         *
         * You should usually call [Builder.location] with a well-typed [Location] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun location(location: JsonField<Location>) =
            apply {
                this.location = location
            }

        fun postbackData(postbackData: String?) = postbackData(JsonField.ofNullable(postbackData))

        /** Alias for calling [Builder.postbackData] with `postbackData.orElse(null)`. */
        fun postbackData(postbackData: Optional<String>) = postbackData(postbackData.getOrNull())

        /**
         * Sets [Builder.postbackData] to an arbitrary JSON value.
         *
         * You should usually call [Builder.postbackData] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun postbackData(postbackData: JsonField<String>) =
            apply {
                this.postbackData = postbackData
            }

        fun text(text: String?) = text(JsonField.ofNullable(text))

        /** Alias for calling [Builder.text] with `text.orElse(null)`. */
        fun text(text: Optional<String>) = text(text.getOrNull())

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

        fun type(type: String) = type(JsonField.of(type))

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

        fun value(value: String) = value(JsonField.of(value))

        /**
         * Sets [Builder.value] to an arbitrary JSON value.
         *
         * You should usually call [Builder.value] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun value(value: JsonField<String>) =
            apply {
                this.value = value
            }

        /**
         * A url button whose page RCS opens inside the chat: FULL, HALF or TALL, as Google names the sizes. Null
         * opens it in the browser.
         */
        fun webview(webview: String?) = webview(JsonField.ofNullable(webview))

        /** Alias for calling [Builder.webview] with `webview.orElse(null)`. */
        fun webview(webview: Optional<String>) = webview(webview.getOrNull())

        /**
         * Sets [Builder.webview] to an arbitrary JSON value.
         *
         * You should usually call [Builder.webview] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun webview(webview: JsonField<String>) =
            apply {
                this.webview = webview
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
         * Returns an immutable instance of [MessageButton].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): MessageButton =
            MessageButton(
              event,
              location,
              postbackData,
              text,
              type,
              value,
              webview,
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
    fun validate(): MessageButton =
        apply {
            if (validated) {
              return@apply
            }

            event().ifPresent { it.validate() }
            location().ifPresent { it.validate() }
            postbackData()
            text()
            type()
            value()
            webview()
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
    internal fun validity(): Int = (event.asKnown().getOrNull()?.validity() ?: 0) + (location.asKnown().getOrNull()?.validity() ?: 0) + (if (postbackData.asKnown().isPresent) 1 else 0) + (if (text.asKnown().isPresent) 1 else 0) + (if (type.asKnown().isPresent) 1 else 0) + (if (value.asKnown().isPresent) 1 else 0) + (if (webview.asKnown().isPresent) 1 else 0)

    /** The event a calendar button adds: title, start and end as ISO 8601 date-times, and a description. */
    class Event @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val description: JsonField<String>,
        private val end: JsonField<String>,
        private val start: JsonField<String>,
        private val title: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("description") @ExcludeMissing description: JsonField<String> = JsonMissing.of(),
            @JsonProperty("end") @ExcludeMissing end: JsonField<String> = JsonMissing.of(),
            @JsonProperty("start") @ExcludeMissing start: JsonField<String> = JsonMissing.of(),
            @JsonProperty("title") @ExcludeMissing title: JsonField<String> = JsonMissing.of()
        ) : this(
          description,
          end,
          start,
          title,
          mutableMapOf(),
        )

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun description(): Optional<String> = description.getOptional("description")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun end(): Optional<String> = end.getOptional("end")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun start(): Optional<String> = start.getOptional("start")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun title(): Optional<String> = title.getOptional("title")

        /**
         * Returns the raw JSON value of [description].
         *
         * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("description")
        @ExcludeMissing
        fun _description(): JsonField<String> = description

        /**
         * Returns the raw JSON value of [end].
         *
         * Unlike [end], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("end")
        @ExcludeMissing
        fun _end(): JsonField<String> = end

        /**
         * Returns the raw JSON value of [start].
         *
         * Unlike [start], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("start")
        @ExcludeMissing
        fun _start(): JsonField<String> = start

        /**
         * Returns the raw JSON value of [title].
         *
         * Unlike [title], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("title")
        @ExcludeMissing
        fun _title(): JsonField<String> = title

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
          additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Event]. */
            @JvmStatic
            fun builder() = Builder()
        }

        /** A builder for [Event]. */
        class Builder internal constructor() {

            private var description: JsonField<String> = JsonMissing.of()
            private var end: JsonField<String> = JsonMissing.of()
            private var start: JsonField<String> = JsonMissing.of()
            private var title: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(event: Event) =
                apply {
                    description = event.description
                    end = event.end
                    start = event.start
                    title = event.title
                    additionalProperties = event.additionalProperties.toMutableMap()
                }

            fun description(description: String?) = description(JsonField.ofNullable(description))

            /** Alias for calling [Builder.description] with `description.orElse(null)`. */
            fun description(description: Optional<String>) = description(description.getOrNull())

            /**
             * Sets [Builder.description] to an arbitrary JSON value.
             *
             * You should usually call [Builder.description] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun description(description: JsonField<String>) =
                apply {
                    this.description = description
                }

            fun end(end: String) = end(JsonField.of(end))

            /**
             * Sets [Builder.end] to an arbitrary JSON value.
             *
             * You should usually call [Builder.end] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun end(end: JsonField<String>) =
                apply {
                    this.end = end
                }

            fun start(start: String) = start(JsonField.of(start))

            /**
             * Sets [Builder.start] to an arbitrary JSON value.
             *
             * You should usually call [Builder.start] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun start(start: JsonField<String>) =
                apply {
                    this.start = start
                }

            fun title(title: String) = title(JsonField.of(title))

            /**
             * Sets [Builder.title] to an arbitrary JSON value.
             *
             * You should usually call [Builder.title] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun title(title: JsonField<String>) =
                apply {
                    this.title = title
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
             * Returns an immutable instance of [Event].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Event =
                Event(
                  description,
                  end,
                  start,
                  title,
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
        fun validate(): Event =
            apply {
                if (validated) {
                  return@apply
                }

                description()
                end()
                start()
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
         * Returns a score indicating how many valid values are contained in this object recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int = (if (description.asKnown().isPresent) 1 else 0) + (if (end.asKnown().isPresent) 1 else 0) + (if (start.asKnown().isPresent) 1 else 0) + (if (title.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Event && description == other.description && end == other.end && start == other.start && title == other.title && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(description, end, start, title, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Event{description=$description, end=$end, start=$start, title=$title, additionalProperties=$additionalProperties}"
    }

    /** The place a view_location button shows: its coordinates, and the label on the pin. */
    class Location @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val label: JsonField<String>,
        private val latitude: JsonField<String>,
        private val longitude: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("label") @ExcludeMissing label: JsonField<String> = JsonMissing.of(),
            @JsonProperty("latitude") @ExcludeMissing latitude: JsonField<String> = JsonMissing.of(),
            @JsonProperty("longitude") @ExcludeMissing longitude: JsonField<String> = JsonMissing.of()
        ) : this(
          label,
          latitude,
          longitude,
          mutableMapOf(),
        )

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun label(): Optional<String> = label.getOptional("label")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun latitude(): Optional<String> = latitude.getOptional("latitude")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun longitude(): Optional<String> = longitude.getOptional("longitude")

        /**
         * Returns the raw JSON value of [label].
         *
         * Unlike [label], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("label")
        @ExcludeMissing
        fun _label(): JsonField<String> = label

        /**
         * Returns the raw JSON value of [latitude].
         *
         * Unlike [latitude], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("latitude")
        @ExcludeMissing
        fun _latitude(): JsonField<String> = latitude

        /**
         * Returns the raw JSON value of [longitude].
         *
         * Unlike [longitude], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("longitude")
        @ExcludeMissing
        fun _longitude(): JsonField<String> = longitude

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
          additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Location]. */
            @JvmStatic
            fun builder() = Builder()
        }

        /** A builder for [Location]. */
        class Builder internal constructor() {

            private var label: JsonField<String> = JsonMissing.of()
            private var latitude: JsonField<String> = JsonMissing.of()
            private var longitude: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(location: Location) =
                apply {
                    label = location.label
                    latitude = location.latitude
                    longitude = location.longitude
                    additionalProperties = location.additionalProperties.toMutableMap()
                }

            fun label(label: String?) = label(JsonField.ofNullable(label))

            /** Alias for calling [Builder.label] with `label.orElse(null)`. */
            fun label(label: Optional<String>) = label(label.getOrNull())

            /**
             * Sets [Builder.label] to an arbitrary JSON value.
             *
             * You should usually call [Builder.label] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun label(label: JsonField<String>) =
                apply {
                    this.label = label
                }

            fun latitude(latitude: String) = latitude(JsonField.of(latitude))

            /**
             * Sets [Builder.latitude] to an arbitrary JSON value.
             *
             * You should usually call [Builder.latitude] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun latitude(latitude: JsonField<String>) =
                apply {
                    this.latitude = latitude
                }

            fun longitude(longitude: String) = longitude(JsonField.of(longitude))

            /**
             * Sets [Builder.longitude] to an arbitrary JSON value.
             *
             * You should usually call [Builder.longitude] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun longitude(longitude: JsonField<String>) =
                apply {
                    this.longitude = longitude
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
             * Returns an immutable instance of [Location].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Location =
                Location(
                  label,
                  latitude,
                  longitude,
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
        fun validate(): Location =
            apply {
                if (validated) {
                  return@apply
                }

                label()
                latitude()
                longitude()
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
        internal fun validity(): Int = (if (label.asKnown().isPresent) 1 else 0) + (if (latitude.asKnown().isPresent) 1 else 0) + (if (longitude.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Location && label == other.label && latitude == other.latitude && longitude == other.longitude && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(label, latitude, longitude, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Location{label=$label, latitude=$latitude, longitude=$longitude, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is MessageButton && event == other.event && location == other.location && postbackData == other.postbackData && text == other.text && type == other.type && value == other.value && webview == other.webview && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(event, location, postbackData, text, type, value, webview, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "MessageButton{event=$event, location=$location, postbackData=$postbackData, text=$text, type=$type, value=$value, webview=$webview, additionalProperties=$additionalProperties}"
}
