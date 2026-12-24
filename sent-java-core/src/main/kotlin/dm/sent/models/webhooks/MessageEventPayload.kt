// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.webhooks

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

/**
 * Outbound lifecycle event or message charge. A positive inbound charge also generates
 * message.charged with status RECEIVED.
 */
class MessageEventPayload
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val messageStatus: JsonField<String>,
    private val accountId: JsonField<String>,
    private val agentId: JsonField<String>,
    private val body: JsonField<String>,
    private val channel: JsonField<String>,
    private val chargeId: JsonField<String>,
    private val currency: JsonField<String>,
    private val messageId: JsonField<String>,
    private val outboundNumber: JsonField<String>,
    private val parentMessageId: JsonField<String>,
    private val price: JsonField<Double>,
    private val reason: JsonField<String>,
    private val reasonCode: JsonField<String>,
    private val scheduleReason: JsonField<String>,
    private val scheduledAt: JsonField<String>,
    private val segments: JsonField<Int>,
    private val sentAgentId: JsonField<String>,
    private val sentInstanceId: JsonField<String>,
    private val templateId: JsonField<String>,
    private val templateName: JsonField<String>,
    private val updatedAt: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("message_status")
        @ExcludeMissing
        messageStatus: JsonField<String> = JsonMissing.of(),
        @JsonProperty("account_id") @ExcludeMissing accountId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("agent_id") @ExcludeMissing agentId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("body") @ExcludeMissing body: JsonField<String> = JsonMissing.of(),
        @JsonProperty("channel") @ExcludeMissing channel: JsonField<String> = JsonMissing.of(),
        @JsonProperty("charge_id") @ExcludeMissing chargeId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("currency") @ExcludeMissing currency: JsonField<String> = JsonMissing.of(),
        @JsonProperty("message_id") @ExcludeMissing messageId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("outbound_number")
        @ExcludeMissing
        outboundNumber: JsonField<String> = JsonMissing.of(),
        @JsonProperty("parent_message_id")
        @ExcludeMissing
        parentMessageId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("price") @ExcludeMissing price: JsonField<Double> = JsonMissing.of(),
        @JsonProperty("reason") @ExcludeMissing reason: JsonField<String> = JsonMissing.of(),
        @JsonProperty("reason_code")
        @ExcludeMissing
        reasonCode: JsonField<String> = JsonMissing.of(),
        @JsonProperty("schedule_reason")
        @ExcludeMissing
        scheduleReason: JsonField<String> = JsonMissing.of(),
        @JsonProperty("scheduled_at")
        @ExcludeMissing
        scheduledAt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("segments") @ExcludeMissing segments: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("sent_agent_id")
        @ExcludeMissing
        sentAgentId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("sent_instance_id")
        @ExcludeMissing
        sentInstanceId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("template_id")
        @ExcludeMissing
        templateId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("template_name")
        @ExcludeMissing
        templateName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("updated_at") @ExcludeMissing updatedAt: JsonField<String> = JsonMissing.of(),
    ) : this(
        messageStatus,
        accountId,
        agentId,
        body,
        channel,
        chargeId,
        currency,
        messageId,
        outboundNumber,
        parentMessageId,
        price,
        reason,
        reasonCode,
        scheduleReason,
        scheduledAt,
        segments,
        sentAgentId,
        sentInstanceId,
        templateId,
        templateName,
        updatedAt,
        mutableMapOf(),
    )

    /**
     * The status the message just reached, for example SENT, DELIVERED, or FAILED. Sent means
     * dispatched and delivered means confirmed, so treat them as distinct outcomes.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly
     *   missing or null (e.g. if the server responded with an unexpected value).
     */
    fun messageStatus(): String = messageStatus.getRequired("message_status")

    /**
     * The account the message belongs to.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun accountId(): Optional<String> = accountId.getOptional("account_id")

    /**
     * The agent attributed to the send, when the send was attributed to one.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun agentId(): Optional<String> = agentId.getOptional("agent_id")

    /**
     * The rendered message body, as plain text. Sent as null when we aren't asserting a body for
     * this event. The field is always present, so read it and check for null rather than checking
     * whether the key exists. Truncated to 3072 characters.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun body(): Optional<String> = body.getOptional("body")

    /**
     * The channel the message went out on, for example sms or whatsapp. A message that falls back
     * to another channel reports the channel actually used.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun channel(): Optional<String> = channel.getOptional("channel")

    /**
     * message.charged only: the charge this event reports, stable across a redelivery of it. A
     * message can be charged more than once (a carrier-reported failure, then the delivery of the
     * attempt it was rerouted to), and each charge is its own event with its own charge_id. Omitted
     * on every other sub-type.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun chargeId(): Optional<String> = chargeId.getOptional("charge_id")

    /**
     * The currency of price: always USD. Sent with price and omitted without it.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun currency(): Optional<String> = currency.getOptional("currency")

    /**
     * The message this event describes. Stable across every event in the message's lifecycle, so
     * use it to correlate them.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun messageId(): Optional<String> = messageId.getOptional("message_id")

    /**
     * The recipient's number in E.164 format.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun outboundNumber(): Optional<String> = outboundNumber.getOptional("outbound_number")

    /**
     * When this message is another send of a message you sent earlier, the id of that original
     * message; omitted for every other message. The new send has its own message_id, so this ties
     * its events back to the message you sent. Always the first message, however many sends lie
     * between them.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun parentMessageId(): Optional<String> = parentMessageId.getOptional("parent_message_id")

    /**
     * message.charged only: what the message was charged, in USD, channel cost plus markup, for
     * every segment. Omitted on every other sub-type, message.delivered and message.failed
     * included.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun price(): Optional<Double> = price.getOptional("price")

    /**
     * A human-readable sentence for ReasonCode, for example "The recipient is not registered on
     * this channel". Omitted whenever reason_code is.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun reason(): Optional<String> = reason.getOptional("reason")

    /**
     * Why the message reached this status, as a stable platform code such as DELIVERY_007 or
     * BUSINESS_003. Present on message.failed, message.filtered and message.blocked; omitted on
     * every status that needs no explanation. Switch on this rather than on Reason: the code is
     * stable, the wording may be improved. It is the platform's classification of the outcome and
     * never a carrier or vendor code.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun reasonCode(): Optional<String> = reasonCode.getOptional("reason_code")

    /**
     * message.scheduled only: why the message is held, either because you scheduled it or because
     * the recipient is inside a protected quiet-hours window. Omitted on every other event,
     * including message.cancelled — that is a property of the hold, not of the cancellation, and
     * repeating it there would read as "why was this cancelled", which it does not answer.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun scheduleReason(): Optional<String> = scheduleReason.getOptional("schedule_reason")

    /**
     * message.scheduled and message.cancelled only, in UTC (yyyy-MM-ddTHH:mm:ssZ): on
     * message.scheduled it is when the held message will be released for delivery, on
     * message.cancelled the release instant that was called off — the same instant, before and
     * after. A consumer that recorded a future send from the first event has what it needs to
     * un-record it from the second. Omitted on every other event.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun scheduledAt(): Optional<String> = scheduledAt.getOptional("scheduled_at")

    /**
     * The units Price was charged for: SMS segments, the units of every content type of an outbound
     * RCS message, 1 on every other channel. Sent with price and omitted with it or when not known.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun segments(): Optional<Int> = segments.getOptional("segments")

    /**
     * The Sent agent (Sent Agents) that sent this message, when one did. Not the RCS agent_id
     * above: that names the RCS sender agent, this names the autonomous agent running on the
     * account.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun sentAgentId(): Optional<String> = sentAgentId.getOptional("sent_agent_id")

    /**
     * The conversation (agent × contact) the message belongs to, when a Sent agent sent it.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun sentInstanceId(): Optional<String> = sentInstanceId.getOptional("sent_instance_id")

    /**
     * The template the message was sent from, when it was sent from one.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun templateId(): Optional<String> = templateId.getOptional("template_id")

    /**
     * Name of the template the message was sent from. Omitted when the message wasn't
     * template-based.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun templateName(): Optional<String> = templateName.getOptional("template_name")

    /**
     * When the message reached the status this event reports, in UTC (yyyy-MM-ddTHH:mm:ssZ).
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server
     *   responded with an unexpected value).
     */
    fun updatedAt(): Optional<String> = updatedAt.getOptional("updated_at")

    /**
     * Returns the raw JSON value of [messageStatus].
     *
     * Unlike [messageStatus], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("message_status")
    @ExcludeMissing
    fun _messageStatus(): JsonField<String> = messageStatus

    /**
     * Returns the raw JSON value of [accountId].
     *
     * Unlike [accountId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("account_id") @ExcludeMissing fun _accountId(): JsonField<String> = accountId

    /**
     * Returns the raw JSON value of [agentId].
     *
     * Unlike [agentId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("agent_id") @ExcludeMissing fun _agentId(): JsonField<String> = agentId

    /**
     * Returns the raw JSON value of [body].
     *
     * Unlike [body], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("body") @ExcludeMissing fun _body(): JsonField<String> = body

    /**
     * Returns the raw JSON value of [channel].
     *
     * Unlike [channel], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("channel") @ExcludeMissing fun _channel(): JsonField<String> = channel

    /**
     * Returns the raw JSON value of [chargeId].
     *
     * Unlike [chargeId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("charge_id") @ExcludeMissing fun _chargeId(): JsonField<String> = chargeId

    /**
     * Returns the raw JSON value of [currency].
     *
     * Unlike [currency], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("currency") @ExcludeMissing fun _currency(): JsonField<String> = currency

    /**
     * Returns the raw JSON value of [messageId].
     *
     * Unlike [messageId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("message_id") @ExcludeMissing fun _messageId(): JsonField<String> = messageId

    /**
     * Returns the raw JSON value of [outboundNumber].
     *
     * Unlike [outboundNumber], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("outbound_number")
    @ExcludeMissing
    fun _outboundNumber(): JsonField<String> = outboundNumber

    /**
     * Returns the raw JSON value of [parentMessageId].
     *
     * Unlike [parentMessageId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("parent_message_id")
    @ExcludeMissing
    fun _parentMessageId(): JsonField<String> = parentMessageId

    /**
     * Returns the raw JSON value of [price].
     *
     * Unlike [price], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("price") @ExcludeMissing fun _price(): JsonField<Double> = price

    /**
     * Returns the raw JSON value of [reason].
     *
     * Unlike [reason], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reason") @ExcludeMissing fun _reason(): JsonField<String> = reason

    /**
     * Returns the raw JSON value of [reasonCode].
     *
     * Unlike [reasonCode], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reason_code") @ExcludeMissing fun _reasonCode(): JsonField<String> = reasonCode

    /**
     * Returns the raw JSON value of [scheduleReason].
     *
     * Unlike [scheduleReason], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("schedule_reason")
    @ExcludeMissing
    fun _scheduleReason(): JsonField<String> = scheduleReason

    /**
     * Returns the raw JSON value of [scheduledAt].
     *
     * Unlike [scheduledAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("scheduled_at")
    @ExcludeMissing
    fun _scheduledAt(): JsonField<String> = scheduledAt

    /**
     * Returns the raw JSON value of [segments].
     *
     * Unlike [segments], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("segments") @ExcludeMissing fun _segments(): JsonField<Int> = segments

    /**
     * Returns the raw JSON value of [sentAgentId].
     *
     * Unlike [sentAgentId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sent_agent_id")
    @ExcludeMissing
    fun _sentAgentId(): JsonField<String> = sentAgentId

    /**
     * Returns the raw JSON value of [sentInstanceId].
     *
     * Unlike [sentInstanceId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sent_instance_id")
    @ExcludeMissing
    fun _sentInstanceId(): JsonField<String> = sentInstanceId

    /**
     * Returns the raw JSON value of [templateId].
     *
     * Unlike [templateId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("template_id") @ExcludeMissing fun _templateId(): JsonField<String> = templateId

    /**
     * Returns the raw JSON value of [templateName].
     *
     * Unlike [templateName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("template_name")
    @ExcludeMissing
    fun _templateName(): JsonField<String> = templateName

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at") @ExcludeMissing fun _updatedAt(): JsonField<String> = updatedAt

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
         * Returns a mutable builder for constructing an instance of [MessageEventPayload].
         *
         * The following fields are required:
         * ```java
         * .messageStatus()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [MessageEventPayload]. */
    class Builder internal constructor() {

        private var messageStatus: JsonField<String>? = null
        private var accountId: JsonField<String> = JsonMissing.of()
        private var agentId: JsonField<String> = JsonMissing.of()
        private var body: JsonField<String> = JsonMissing.of()
        private var channel: JsonField<String> = JsonMissing.of()
        private var chargeId: JsonField<String> = JsonMissing.of()
        private var currency: JsonField<String> = JsonMissing.of()
        private var messageId: JsonField<String> = JsonMissing.of()
        private var outboundNumber: JsonField<String> = JsonMissing.of()
        private var parentMessageId: JsonField<String> = JsonMissing.of()
        private var price: JsonField<Double> = JsonMissing.of()
        private var reason: JsonField<String> = JsonMissing.of()
        private var reasonCode: JsonField<String> = JsonMissing.of()
        private var scheduleReason: JsonField<String> = JsonMissing.of()
        private var scheduledAt: JsonField<String> = JsonMissing.of()
        private var segments: JsonField<Int> = JsonMissing.of()
        private var sentAgentId: JsonField<String> = JsonMissing.of()
        private var sentInstanceId: JsonField<String> = JsonMissing.of()
        private var templateId: JsonField<String> = JsonMissing.of()
        private var templateName: JsonField<String> = JsonMissing.of()
        private var updatedAt: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(messageEventPayload: MessageEventPayload) = apply {
            messageStatus = messageEventPayload.messageStatus
            accountId = messageEventPayload.accountId
            agentId = messageEventPayload.agentId
            body = messageEventPayload.body
            channel = messageEventPayload.channel
            chargeId = messageEventPayload.chargeId
            currency = messageEventPayload.currency
            messageId = messageEventPayload.messageId
            outboundNumber = messageEventPayload.outboundNumber
            parentMessageId = messageEventPayload.parentMessageId
            price = messageEventPayload.price
            reason = messageEventPayload.reason
            reasonCode = messageEventPayload.reasonCode
            scheduleReason = messageEventPayload.scheduleReason
            scheduledAt = messageEventPayload.scheduledAt
            segments = messageEventPayload.segments
            sentAgentId = messageEventPayload.sentAgentId
            sentInstanceId = messageEventPayload.sentInstanceId
            templateId = messageEventPayload.templateId
            templateName = messageEventPayload.templateName
            updatedAt = messageEventPayload.updatedAt
            additionalProperties = messageEventPayload.additionalProperties.toMutableMap()
        }

        /**
         * The status the message just reached, for example SENT, DELIVERED, or FAILED. Sent means
         * dispatched and delivered means confirmed, so treat them as distinct outcomes.
         */
        fun messageStatus(messageStatus: String) = messageStatus(JsonField.of(messageStatus))

        /**
         * Sets [Builder.messageStatus] to an arbitrary JSON value.
         *
         * You should usually call [Builder.messageStatus] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun messageStatus(messageStatus: JsonField<String>) = apply {
            this.messageStatus = messageStatus
        }

        /** The account the message belongs to. */
        fun accountId(accountId: String) = accountId(JsonField.of(accountId))

        /**
         * Sets [Builder.accountId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.accountId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun accountId(accountId: JsonField<String>) = apply { this.accountId = accountId }

        /** The agent attributed to the send, when the send was attributed to one. */
        fun agentId(agentId: String?) = agentId(JsonField.ofNullable(agentId))

        /** Alias for calling [Builder.agentId] with `agentId.orElse(null)`. */
        fun agentId(agentId: Optional<String>) = agentId(agentId.getOrNull())

        /**
         * Sets [Builder.agentId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.agentId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun agentId(agentId: JsonField<String>) = apply { this.agentId = agentId }

        /**
         * The rendered message body, as plain text. Sent as null when we aren't asserting a body
         * for this event. The field is always present, so read it and check for null rather than
         * checking whether the key exists. Truncated to 3072 characters.
         */
        fun body(body: String?) = body(JsonField.ofNullable(body))

        /** Alias for calling [Builder.body] with `body.orElse(null)`. */
        fun body(body: Optional<String>) = body(body.getOrNull())

        /**
         * Sets [Builder.body] to an arbitrary JSON value.
         *
         * You should usually call [Builder.body] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun body(body: JsonField<String>) = apply { this.body = body }

        /**
         * The channel the message went out on, for example sms or whatsapp. A message that falls
         * back to another channel reports the channel actually used.
         */
        fun channel(channel: String) = channel(JsonField.of(channel))

        /**
         * Sets [Builder.channel] to an arbitrary JSON value.
         *
         * You should usually call [Builder.channel] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun channel(channel: JsonField<String>) = apply { this.channel = channel }

        /**
         * message.charged only: the charge this event reports, stable across a redelivery of it. A
         * message can be charged more than once (a carrier-reported failure, then the delivery of
         * the attempt it was rerouted to), and each charge is its own event with its own charge_id.
         * Omitted on every other sub-type.
         */
        fun chargeId(chargeId: String?) = chargeId(JsonField.ofNullable(chargeId))

        /** Alias for calling [Builder.chargeId] with `chargeId.orElse(null)`. */
        fun chargeId(chargeId: Optional<String>) = chargeId(chargeId.getOrNull())

        /**
         * Sets [Builder.chargeId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.chargeId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun chargeId(chargeId: JsonField<String>) = apply { this.chargeId = chargeId }

        /** The currency of price: always USD. Sent with price and omitted without it. */
        fun currency(currency: String?) = currency(JsonField.ofNullable(currency))

        /** Alias for calling [Builder.currency] with `currency.orElse(null)`. */
        fun currency(currency: Optional<String>) = currency(currency.getOrNull())

        /**
         * Sets [Builder.currency] to an arbitrary JSON value.
         *
         * You should usually call [Builder.currency] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun currency(currency: JsonField<String>) = apply { this.currency = currency }

        /**
         * The message this event describes. Stable across every event in the message's lifecycle,
         * so use it to correlate them.
         */
        fun messageId(messageId: String) = messageId(JsonField.of(messageId))

        /**
         * Sets [Builder.messageId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.messageId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun messageId(messageId: JsonField<String>) = apply { this.messageId = messageId }

        /** The recipient's number in E.164 format. */
        fun outboundNumber(outboundNumber: String) = outboundNumber(JsonField.of(outboundNumber))

        /**
         * Sets [Builder.outboundNumber] to an arbitrary JSON value.
         *
         * You should usually call [Builder.outboundNumber] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun outboundNumber(outboundNumber: JsonField<String>) = apply {
            this.outboundNumber = outboundNumber
        }

        /**
         * When this message is another send of a message you sent earlier, the id of that original
         * message; omitted for every other message. The new send has its own message_id, so this
         * ties its events back to the message you sent. Always the first message, however many
         * sends lie between them.
         */
        fun parentMessageId(parentMessageId: String?) =
            parentMessageId(JsonField.ofNullable(parentMessageId))

        /** Alias for calling [Builder.parentMessageId] with `parentMessageId.orElse(null)`. */
        fun parentMessageId(parentMessageId: Optional<String>) =
            parentMessageId(parentMessageId.getOrNull())

        /**
         * Sets [Builder.parentMessageId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.parentMessageId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun parentMessageId(parentMessageId: JsonField<String>) = apply {
            this.parentMessageId = parentMessageId
        }

        /**
         * message.charged only: what the message was charged, in USD, channel cost plus markup, for
         * every segment. Omitted on every other sub-type, message.delivered and message.failed
         * included.
         */
        fun price(price: Double?) = price(JsonField.ofNullable(price))

        /**
         * Alias for [Builder.price].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun price(price: Double) = price(price as Double?)

        /** Alias for calling [Builder.price] with `price.orElse(null)`. */
        fun price(price: Optional<Double>) = price(price.getOrNull())

        /**
         * Sets [Builder.price] to an arbitrary JSON value.
         *
         * You should usually call [Builder.price] with a well-typed [Double] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun price(price: JsonField<Double>) = apply { this.price = price }

        /**
         * A human-readable sentence for ReasonCode, for example "The recipient is not registered on
         * this channel". Omitted whenever reason_code is.
         */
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
         * Why the message reached this status, as a stable platform code such as DELIVERY_007 or
         * BUSINESS_003. Present on message.failed, message.filtered and message.blocked; omitted on
         * every status that needs no explanation. Switch on this rather than on Reason: the code is
         * stable, the wording may be improved. It is the platform's classification of the outcome
         * and never a carrier or vendor code.
         */
        fun reasonCode(reasonCode: String?) = reasonCode(JsonField.ofNullable(reasonCode))

        /** Alias for calling [Builder.reasonCode] with `reasonCode.orElse(null)`. */
        fun reasonCode(reasonCode: Optional<String>) = reasonCode(reasonCode.getOrNull())

        /**
         * Sets [Builder.reasonCode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reasonCode] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun reasonCode(reasonCode: JsonField<String>) = apply { this.reasonCode = reasonCode }

        /**
         * message.scheduled only: why the message is held, either because you scheduled it or
         * because the recipient is inside a protected quiet-hours window. Omitted on every other
         * event, including message.cancelled — that is a property of the hold, not of the
         * cancellation, and repeating it there would read as "why was this cancelled", which it
         * does not answer.
         */
        fun scheduleReason(scheduleReason: String?) =
            scheduleReason(JsonField.ofNullable(scheduleReason))

        /** Alias for calling [Builder.scheduleReason] with `scheduleReason.orElse(null)`. */
        fun scheduleReason(scheduleReason: Optional<String>) =
            scheduleReason(scheduleReason.getOrNull())

        /**
         * Sets [Builder.scheduleReason] to an arbitrary JSON value.
         *
         * You should usually call [Builder.scheduleReason] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun scheduleReason(scheduleReason: JsonField<String>) = apply {
            this.scheduleReason = scheduleReason
        }

        /**
         * message.scheduled and message.cancelled only, in UTC (yyyy-MM-ddTHH:mm:ssZ): on
         * message.scheduled it is when the held message will be released for delivery, on
         * message.cancelled the release instant that was called off — the same instant, before and
         * after. A consumer that recorded a future send from the first event has what it needs to
         * un-record it from the second. Omitted on every other event.
         */
        fun scheduledAt(scheduledAt: String?) = scheduledAt(JsonField.ofNullable(scheduledAt))

        /** Alias for calling [Builder.scheduledAt] with `scheduledAt.orElse(null)`. */
        fun scheduledAt(scheduledAt: Optional<String>) = scheduledAt(scheduledAt.getOrNull())

        /**
         * Sets [Builder.scheduledAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.scheduledAt] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun scheduledAt(scheduledAt: JsonField<String>) = apply { this.scheduledAt = scheduledAt }

        /**
         * The units Price was charged for: SMS segments, the units of every content type of an
         * outbound RCS message, 1 on every other channel. Sent with price and omitted with it or
         * when not known.
         */
        fun segments(segments: Int?) = segments(JsonField.ofNullable(segments))

        /**
         * Alias for [Builder.segments].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun segments(segments: Int) = segments(segments as Int?)

        /** Alias for calling [Builder.segments] with `segments.orElse(null)`. */
        fun segments(segments: Optional<Int>) = segments(segments.getOrNull())

        /**
         * Sets [Builder.segments] to an arbitrary JSON value.
         *
         * You should usually call [Builder.segments] with a well-typed [Int] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun segments(segments: JsonField<Int>) = apply { this.segments = segments }

        /**
         * The Sent agent (Sent Agents) that sent this message, when one did. Not the RCS agent_id
         * above: that names the RCS sender agent, this names the autonomous agent running on the
         * account.
         */
        fun sentAgentId(sentAgentId: String?) = sentAgentId(JsonField.ofNullable(sentAgentId))

        /** Alias for calling [Builder.sentAgentId] with `sentAgentId.orElse(null)`. */
        fun sentAgentId(sentAgentId: Optional<String>) = sentAgentId(sentAgentId.getOrNull())

        /**
         * Sets [Builder.sentAgentId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sentAgentId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun sentAgentId(sentAgentId: JsonField<String>) = apply { this.sentAgentId = sentAgentId }

        /** The conversation (agent × contact) the message belongs to, when a Sent agent sent it. */
        fun sentInstanceId(sentInstanceId: String?) =
            sentInstanceId(JsonField.ofNullable(sentInstanceId))

        /** Alias for calling [Builder.sentInstanceId] with `sentInstanceId.orElse(null)`. */
        fun sentInstanceId(sentInstanceId: Optional<String>) =
            sentInstanceId(sentInstanceId.getOrNull())

        /**
         * Sets [Builder.sentInstanceId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sentInstanceId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sentInstanceId(sentInstanceId: JsonField<String>) = apply {
            this.sentInstanceId = sentInstanceId
        }

        /** The template the message was sent from, when it was sent from one. */
        fun templateId(templateId: String?) = templateId(JsonField.ofNullable(templateId))

        /** Alias for calling [Builder.templateId] with `templateId.orElse(null)`. */
        fun templateId(templateId: Optional<String>) = templateId(templateId.getOrNull())

        /**
         * Sets [Builder.templateId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.templateId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun templateId(templateId: JsonField<String>) = apply { this.templateId = templateId }

        /**
         * Name of the template the message was sent from. Omitted when the message wasn't
         * template-based.
         */
        fun templateName(templateName: String?) = templateName(JsonField.ofNullable(templateName))

        /** Alias for calling [Builder.templateName] with `templateName.orElse(null)`. */
        fun templateName(templateName: Optional<String>) = templateName(templateName.getOrNull())

        /**
         * Sets [Builder.templateName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.templateName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun templateName(templateName: JsonField<String>) = apply {
            this.templateName = templateName
        }

        /**
         * When the message reached the status this event reports, in UTC (yyyy-MM-ddTHH:mm:ssZ).
         */
        fun updatedAt(updatedAt: String) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun updatedAt(updatedAt: JsonField<String>) = apply { this.updatedAt = updatedAt }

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
         * Returns an immutable instance of [MessageEventPayload].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .messageStatus()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): MessageEventPayload =
            MessageEventPayload(
                checkRequired("messageStatus", messageStatus),
                accountId,
                agentId,
                body,
                channel,
                chargeId,
                currency,
                messageId,
                outboundNumber,
                parentMessageId,
                price,
                reason,
                reasonCode,
                scheduleReason,
                scheduledAt,
                segments,
                sentAgentId,
                sentInstanceId,
                templateId,
                templateName,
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
    fun validate(): MessageEventPayload = apply {
        if (validated) {
            return@apply
        }

        messageStatus()
        accountId()
        agentId()
        body()
        channel()
        chargeId()
        currency()
        messageId()
        outboundNumber()
        parentMessageId()
        price()
        reason()
        reasonCode()
        scheduleReason()
        scheduledAt()
        segments()
        sentAgentId()
        sentInstanceId()
        templateId()
        templateName()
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
        (if (messageStatus.asKnown().isPresent) 1 else 0) +
            (if (accountId.asKnown().isPresent) 1 else 0) +
            (if (agentId.asKnown().isPresent) 1 else 0) +
            (if (body.asKnown().isPresent) 1 else 0) +
            (if (channel.asKnown().isPresent) 1 else 0) +
            (if (chargeId.asKnown().isPresent) 1 else 0) +
            (if (currency.asKnown().isPresent) 1 else 0) +
            (if (messageId.asKnown().isPresent) 1 else 0) +
            (if (outboundNumber.asKnown().isPresent) 1 else 0) +
            (if (parentMessageId.asKnown().isPresent) 1 else 0) +
            (if (price.asKnown().isPresent) 1 else 0) +
            (if (reason.asKnown().isPresent) 1 else 0) +
            (if (reasonCode.asKnown().isPresent) 1 else 0) +
            (if (scheduleReason.asKnown().isPresent) 1 else 0) +
            (if (scheduledAt.asKnown().isPresent) 1 else 0) +
            (if (segments.asKnown().isPresent) 1 else 0) +
            (if (sentAgentId.asKnown().isPresent) 1 else 0) +
            (if (sentInstanceId.asKnown().isPresent) 1 else 0) +
            (if (templateId.asKnown().isPresent) 1 else 0) +
            (if (templateName.asKnown().isPresent) 1 else 0) +
            (if (updatedAt.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is MessageEventPayload &&
            messageStatus == other.messageStatus &&
            accountId == other.accountId &&
            agentId == other.agentId &&
            body == other.body &&
            channel == other.channel &&
            chargeId == other.chargeId &&
            currency == other.currency &&
            messageId == other.messageId &&
            outboundNumber == other.outboundNumber &&
            parentMessageId == other.parentMessageId &&
            price == other.price &&
            reason == other.reason &&
            reasonCode == other.reasonCode &&
            scheduleReason == other.scheduleReason &&
            scheduledAt == other.scheduledAt &&
            segments == other.segments &&
            sentAgentId == other.sentAgentId &&
            sentInstanceId == other.sentInstanceId &&
            templateId == other.templateId &&
            templateName == other.templateName &&
            updatedAt == other.updatedAt &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            messageStatus,
            accountId,
            agentId,
            body,
            channel,
            chargeId,
            currency,
            messageId,
            outboundNumber,
            parentMessageId,
            price,
            reason,
            reasonCode,
            scheduleReason,
            scheduledAt,
            segments,
            sentAgentId,
            sentInstanceId,
            templateId,
            templateName,
            updatedAt,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "MessageEventPayload{messageStatus=$messageStatus, accountId=$accountId, agentId=$agentId, body=$body, channel=$channel, chargeId=$chargeId, currency=$currency, messageId=$messageId, outboundNumber=$outboundNumber, parentMessageId=$parentMessageId, price=$price, reason=$reason, reasonCode=$reasonCode, scheduleReason=$scheduleReason, scheduledAt=$scheduledAt, segments=$segments, sentAgentId=$sentAgentId, sentInstanceId=$sentInstanceId, templateId=$templateId, templateName=$templateName, updatedAt=$updatedAt, additionalProperties=$additionalProperties}"
}
