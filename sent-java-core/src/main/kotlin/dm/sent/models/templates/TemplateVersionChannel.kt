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
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** The review of one version of a template on one channel. */
class TemplateVersionChannel
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val channel: JsonField<String>,
    private val live: JsonField<Boolean>,
    private val reason: JsonField<String>,
    private val reviewer: JsonField<String>,
    private val status: JsonField<String>,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("channel") @ExcludeMissing channel: JsonField<String> = JsonMissing.of(),
        @JsonProperty("live") @ExcludeMissing live: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("reason") @ExcludeMissing reason: JsonField<String> = JsonMissing.of(),
        @JsonProperty("reviewer") @ExcludeMissing reviewer: JsonField<String> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<String> = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
    ) : this(channel, live, reason, reviewer, status, updatedAt, mutableMapOf())

    /**
     * The channel: sms, whatsapp, rcs or mms
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun channel(): Optional<String> = channel.getOptional("channel")

    /**
     * Whether this is the version the channel sends, when it sends: approved there and not stopped
     * by Meta. Whether the account can send on the channel (an active sender) is not part of it
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun live(): Optional<Boolean> = live.getOptional("live")

    /**
     * Why the channel is not approved, when a reason was given
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun reason(): Optional<String> = reason.getOptional("reason")

    /**
     * Who a channel in review is waiting on: meta once it was submitted to Meta, or sent for Sent's
     * own review. Null for a channel not in review, and for WhatsApp while it was not submitted to
     * Meta
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun reviewer(): Optional<String> = reviewer.getOptional("reviewer")

    /**
     * PENDING, APPROVED, REJECTED, REVOKED when an approval was withdrawn, SUPERSEDED when a newer
     * version replaced it before a decision, or the state WhatsApp reports for the template
     * (PAUSED, DISABLED, DELETED and the like)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun status(): Optional<String> = status.getOptional("status")

    /**
     * When the channel was decided, or submitted while it is in review
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun updatedAt(): Optional<OffsetDateTime> = updatedAt.getOptional("updated_at")

    /**
     * Returns the raw JSON value of [channel].
     *
     * Unlike [channel], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("channel") @ExcludeMissing fun _channel(): JsonField<String> = channel

    /**
     * Returns the raw JSON value of [live].
     *
     * Unlike [live], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("live") @ExcludeMissing fun _live(): JsonField<Boolean> = live

    /**
     * Returns the raw JSON value of [reason].
     *
     * Unlike [reason], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reason") @ExcludeMissing fun _reason(): JsonField<String> = reason

    /**
     * Returns the raw JSON value of [reviewer].
     *
     * Unlike [reviewer], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reviewer") @ExcludeMissing fun _reviewer(): JsonField<String> = reviewer

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<String> = status

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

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

        /** Returns a mutable builder for constructing an instance of [TemplateVersionChannel]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [TemplateVersionChannel]. */
    class Builder internal constructor() {

        private var channel: JsonField<String> = JsonMissing.of()
        private var live: JsonField<Boolean> = JsonMissing.of()
        private var reason: JsonField<String> = JsonMissing.of()
        private var reviewer: JsonField<String> = JsonMissing.of()
        private var status: JsonField<String> = JsonMissing.of()
        private var updatedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(templateVersionChannel: TemplateVersionChannel) = apply {
            channel = templateVersionChannel.channel
            live = templateVersionChannel.live
            reason = templateVersionChannel.reason
            reviewer = templateVersionChannel.reviewer
            status = templateVersionChannel.status
            updatedAt = templateVersionChannel.updatedAt
            additionalProperties = templateVersionChannel.additionalProperties.toMutableMap()
        }

        /** The channel: sms, whatsapp, rcs or mms */
        fun channel(channel: String) = channel(JsonField.of(channel))

        /**
         * Sets [Builder.channel] to an arbitrary JSON value.
         *
         * You should usually call [Builder.channel] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun channel(channel: JsonField<String>) = apply { this.channel = channel }

        /**
         * Whether this is the version the channel sends, when it sends: approved there and not
         * stopped by Meta. Whether the account can send on the channel (an active sender) is not
         * part of it
         */
        fun live(live: Boolean) = live(JsonField.of(live))

        /**
         * Sets [Builder.live] to an arbitrary JSON value.
         *
         * You should usually call [Builder.live] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun live(live: JsonField<Boolean>) = apply { this.live = live }

        /** Why the channel is not approved, when a reason was given */
        fun reason(reason: String?) = reason(JsonField.ofNullable(reason))

        /** Alias for calling [Builder.reason] with `reason.orElse(null)`. */
        fun reason(reason: Optional<String>) = reason(reason.getOrNull())

        /**
         * Sets [Builder.reason] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reason] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun reason(reason: JsonField<String>) = apply { this.reason = reason }

        /**
         * Who a channel in review is waiting on: meta once it was submitted to Meta, or sent for
         * Sent's own review. Null for a channel not in review, and for WhatsApp while it was not
         * submitted to Meta
         */
        fun reviewer(reviewer: String?) = reviewer(JsonField.ofNullable(reviewer))

        /** Alias for calling [Builder.reviewer] with `reviewer.orElse(null)`. */
        fun reviewer(reviewer: Optional<String>) = reviewer(reviewer.getOrNull())

        /**
         * Sets [Builder.reviewer] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reviewer] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun reviewer(reviewer: JsonField<String>) = apply { this.reviewer = reviewer }

        /**
         * PENDING, APPROVED, REJECTED, REVOKED when an approval was withdrawn, SUPERSEDED when a
         * newer version replaced it before a decision, or the state WhatsApp reports for the
         * template (PAUSED, DISABLED, DELETED and the like)
         */
        fun status(status: String) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun status(status: JsonField<String>) = apply { this.status = status }

        /** When the channel was decided, or submitted while it is in review */
        fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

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
         * Returns an immutable instance of [TemplateVersionChannel].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): TemplateVersionChannel =
            TemplateVersionChannel(
                channel,
                live,
                reason,
                reviewer,
                status,
                updatedAt,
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
    fun validate(): TemplateVersionChannel = apply {
        if (validated) {
            return@apply
        }

        channel()
        live()
        reason()
        reviewer()
        status()
        updatedAt()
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
        (if (channel.asKnown().isPresent) 1 else 0) +
            (if (live.asKnown().isPresent) 1 else 0) +
            (if (reason.asKnown().isPresent) 1 else 0) +
            (if (reviewer.asKnown().isPresent) 1 else 0) +
            (if (status.asKnown().isPresent) 1 else 0) +
            (if (updatedAt.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TemplateVersionChannel &&
            channel == other.channel &&
            live == other.live &&
            reason == other.reason &&
            reviewer == other.reviewer &&
            status == other.status &&
            updatedAt == other.updatedAt &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(channel, live, reason, reviewer, status, updatedAt, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "TemplateVersionChannel{channel=$channel, live=$live, reason=$reason, reviewer=$reviewer, status=$status, updatedAt=$updatedAt, additionalProperties=$additionalProperties}"
}
