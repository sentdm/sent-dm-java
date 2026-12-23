// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.webhooks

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
import dm.sent.models.webhooks.WebhookSenderProfileConfig
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Request-only, accepted and ignored: the selection sender profile copies of a webhook once received. */
class WebhookSenderProfileConfig @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val eventFilters: JsonField<EventFilters>,
    private val eventTypes: JsonField<List<EventType>>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("event_filters") @ExcludeMissing eventFilters: JsonField<EventFilters> = JsonMissing.of(),
        @JsonProperty("event_types") @ExcludeMissing eventTypes: JsonField<List<EventType>> = JsonMissing.of()
    ) : this(
      eventFilters,
      eventTypes,
      mutableMapOf(),
    )

    /**
     * Keys must be recognized customer event parents. Values are subtype lists.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun eventFilters(): Optional<EventFilters> = eventFilters.getOptional("event_filters")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun eventTypes(): Optional<List<EventType>> = eventTypes.getOptional("event_types")

    /**
     * Returns the raw JSON value of [eventFilters].
     *
     * Unlike [eventFilters], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("event_filters")
    @ExcludeMissing
    fun _eventFilters(): JsonField<EventFilters> = eventFilters

    /**
     * Returns the raw JSON value of [eventTypes].
     *
     * Unlike [eventTypes], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("event_types")
    @ExcludeMissing
    fun _eventTypes(): JsonField<List<EventType>> = eventTypes

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
      additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /** Returns a mutable builder for constructing an instance of [WebhookSenderProfileConfig]. */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [WebhookSenderProfileConfig]. */
    class Builder internal constructor() {

        private var eventFilters: JsonField<EventFilters> = JsonMissing.of()
        private var eventTypes: JsonField<MutableList<EventType>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(webhookSenderProfileConfig: WebhookSenderProfileConfig) =
            apply {
                eventFilters = webhookSenderProfileConfig.eventFilters
                eventTypes = webhookSenderProfileConfig.eventTypes.map { it.toMutableList() }
                additionalProperties = webhookSenderProfileConfig.additionalProperties.toMutableMap()
            }

        /** Keys must be recognized customer event parents. Values are subtype lists. */
        fun eventFilters(eventFilters: EventFilters?) = eventFilters(JsonField.ofNullable(eventFilters))

        /** Alias for calling [Builder.eventFilters] with `eventFilters.orElse(null)`. */
        fun eventFilters(eventFilters: Optional<EventFilters>) = eventFilters(eventFilters.getOrNull())

        /**
         * Sets [Builder.eventFilters] to an arbitrary JSON value.
         *
         * You should usually call [Builder.eventFilters] with a well-typed [EventFilters] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun eventFilters(eventFilters: JsonField<EventFilters>) =
            apply {
                this.eventFilters = eventFilters
            }

        fun eventTypes(eventTypes: List<EventType>) = eventTypes(JsonField.of(eventTypes))

        /**
         * Sets [Builder.eventTypes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.eventTypes] with a well-typed `List<EventType>` value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun eventTypes(eventTypes: JsonField<List<EventType>>) =
            apply {
                this.eventTypes = eventTypes.map { it.toMutableList() }
            }

        /**
         * Adds a single [EventType] to [eventTypes].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addEventType(eventType: EventType) =
            apply {
                eventTypes = (eventTypes ?: JsonField.of(mutableListOf())).also {
                    checkKnown("eventTypes", it).add(eventType)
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
         * Returns an immutable instance of [WebhookSenderProfileConfig].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): WebhookSenderProfileConfig =
            WebhookSenderProfileConfig(
              eventFilters,
              (eventTypes?: JsonMissing.of()).map { it.toImmutable() },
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
    fun validate(): WebhookSenderProfileConfig =
        apply {
            if (validated) {
              return@apply
            }

            eventFilters().ifPresent { it.validate() }
            eventTypes().ifPresent { it.forEach { it.validate() } }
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
    internal fun validity(): Int = (eventFilters.asKnown().getOrNull()?.validity() ?: 0) + (eventTypes.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

    /** Keys must be recognized customer event parents. Values are subtype lists. */
    class EventFilters @JsonCreator private constructor(
        @com.fasterxml.jackson.annotation.JsonValue private val additionalProperties: Map<String, JsonValue>,

    ) {

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [EventFilters]. */
            @JvmStatic
            fun builder() = Builder()
        }

        /** A builder for [EventFilters]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(eventFilters: EventFilters) =
                apply {
                    additionalProperties = eventFilters.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [EventFilters].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): EventFilters = EventFilters(additionalProperties.toImmutable())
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
        fun validate(): EventFilters =
            apply {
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
         * Returns a score indicating how many valid values are contained in this object recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int = additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is EventFilters && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "EventFilters{additionalProperties=$additionalProperties}"
    }

    class EventType @JsonCreator private constructor(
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

            @JvmField val AGENT = of("agent")

            @JvmField val CALL = of("call")

            @JvmField val CHANNEL = of("channel")

            @JvmField val CONTACT = of("contact")

            @JvmField val LINK = of("link")

            @JvmField val MESSAGE = of("message")

            @JvmField val TEMPLATES = of("templates")

            @JvmStatic fun of(value: String) = EventType(JsonField.of(value))
        }

        /** An enum containing [EventType]'s known values. */
        enum class Known {
            AGENT,
            CALL,
            CHANNEL,
            CONTACT,
            LINK,
            MESSAGE,
            TEMPLATES,
        }

        /**
         * An enum containing [EventType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [EventType] can contain an unknown value in a couple of cases:
         *
         * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
         *   an older version than the API, then the API may respond with new members that the SDK is unaware
         *   of.
         *
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            AGENT,
            CALL,
            CHANNEL,
            CONTACT,
            LINK,
            MESSAGE,
            TEMPLATES,
            /** An enum member indicating that [EventType] was instantiated with an unknown value. */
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
                AGENT -> Value.AGENT
                CALL -> Value.CALL
                CHANNEL -> Value.CHANNEL
                CONTACT -> Value.CONTACT
                LINK -> Value.LINK
                MESSAGE -> Value.MESSAGE
                TEMPLATES -> Value.TEMPLATES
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
                AGENT -> Known.AGENT
                CALL -> Known.CALL
                CHANNEL -> Known.CHANNEL
                CONTACT -> Known.CONTACT
                LINK -> Known.LINK
                MESSAGE -> Known.MESSAGE
                TEMPLATES -> Known.TEMPLATES
                else -> throw SentInvalidDataException("Unknown EventType: $value")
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
        fun validate(): EventType =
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

          return other is EventType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is WebhookSenderProfileConfig && eventFilters == other.eventFilters && eventTypes == other.eventTypes && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(eventFilters, eventTypes, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "WebhookSenderProfileConfig{eventFilters=$eventFilters, eventTypes=$eventTypes, additionalProperties=$additionalProperties}"
}
