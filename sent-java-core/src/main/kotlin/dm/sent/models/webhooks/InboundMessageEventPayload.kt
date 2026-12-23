// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.webhooks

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
import dm.sent.models.webhooks.InboundMedia
import dm.sent.models.webhooks.InboundMessageEventPayload
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Body of a message.received event. Delivered when a contact messages one of your numbers. */
class InboundMessageEventPayload @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val inboundNumber: JsonField<String>,
    private val receivedAt: JsonField<String>,
    private val accountId: JsonField<String>,
    private val channel: JsonField<String>,
    private val currency: JsonField<String>,
    private val flowResponse: JsonField<FlowResponse>,
    private val media: JsonField<List<InboundMedia>>,
    private val messageId: JsonField<String>,
    private val outboundNumber: JsonField<String>,
    private val price: JsonField<Double>,
    private val referral: JsonField<Referral>,
    private val segments: JsonField<Int>,
    private val sentAgentId: JsonField<String>,
    private val sentInstanceId: JsonField<String>,
    private val text: JsonField<String>,
    private val updatedAt: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("inbound_number") @ExcludeMissing inboundNumber: JsonField<String> = JsonMissing.of(),
        @JsonProperty("received_at") @ExcludeMissing receivedAt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("account_id") @ExcludeMissing accountId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("channel") @ExcludeMissing channel: JsonField<String> = JsonMissing.of(),
        @JsonProperty("currency") @ExcludeMissing currency: JsonField<String> = JsonMissing.of(),
        @JsonProperty("flow_response") @ExcludeMissing flowResponse: JsonField<FlowResponse> = JsonMissing.of(),
        @JsonProperty("media") @ExcludeMissing media: JsonField<List<InboundMedia>> = JsonMissing.of(),
        @JsonProperty("message_id") @ExcludeMissing messageId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("outbound_number") @ExcludeMissing outboundNumber: JsonField<String> = JsonMissing.of(),
        @JsonProperty("price") @ExcludeMissing price: JsonField<Double> = JsonMissing.of(),
        @JsonProperty("referral") @ExcludeMissing referral: JsonField<Referral> = JsonMissing.of(),
        @JsonProperty("segments") @ExcludeMissing segments: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("sent_agent_id") @ExcludeMissing sentAgentId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("sent_instance_id") @ExcludeMissing sentInstanceId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("text") @ExcludeMissing text: JsonField<String> = JsonMissing.of(),
        @JsonProperty("updated_at") @ExcludeMissing updatedAt: JsonField<String> = JsonMissing.of()
    ) : this(
      inboundNumber,
      receivedAt,
      accountId,
      channel,
      currency,
      flowResponse,
      media,
      messageId,
      outboundNumber,
      price,
      referral,
      segments,
      sentAgentId,
      sentInstanceId,
      text,
      updatedAt,
      mutableMapOf(),
    )

    /**
     * The contact's number in E.164 format, meaning the number the message came from.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun inboundNumber(): String = inboundNumber.getRequired("inbound_number")

    /**
     * When the message was received, in UTC (yyyy-MM-ddTHH:mm:ssZ).
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun receivedAt(): String = receivedAt.getRequired("received_at")

    /**
     * The account the message belongs to.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun accountId(): Optional<String> = accountId.getOptional("account_id")

    /**
     * The channel the message arrived on, for example sms or mms.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun channel(): Optional<String> = channel.getOptional("channel")

    /**
     * The currency of price: always USD. Sent with price and omitted without it.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun currency(): Optional<String> = currency.getOptional("currency")

    /**
     * WhatsApp only: what the contact submitted in a Flow. Omitted on every other message, so their payloads keep the
     * shape they have always had.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun flowResponse(): Optional<FlowResponse> = flowResponse.getOptional("flow_response")

    /**
     * Attachments the contact sent, present only on channels that carry them (mms today) and
     * omitted otherwise. Some inbound MMS routes forward text only: their attachments are unavailable
     * both here and on the stored message.
     *
     * Each url points at the carrier's own copy of the file — sent.dm records where the
     * attachment is, not the attachment itself. The link is unauthenticated and expires on the
     * carrier's schedule, which differs between them: assume days, not months. Download what you need
     * on receipt; re-reading the message through GET /v3/messages/{id} returns the same stored
     * link, not a fresh one, so once it lapses the entry remains with whatever the carrier declared
     * about the file but the file is no longer reachable.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun media(): Optional<List<InboundMedia>> = media.getOptional("media")

    /**
     * The inbound message.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun messageId(): Optional<String> = messageId.getOptional("message_id")

    /**
     * Your number in E.164 format, meaning the number the message was addressed to.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun outboundNumber(): Optional<String> = outboundNumber.getOptional("outbound_number")

    /**
     * What receiving this message was charged, in USD. Omitted when it cost nothing.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun price(): Optional<Double> = price.getOptional("price")

    /**
     * The ad the contact tapped to start the conversation, present only on whatsapp
     * messages sent from a Click to WhatsApp ad and omitted entirely otherwise.
     *
     * This is Meta's referral object passed through unchanged, with Meta's field names and
     * nesting: source_url, source_id, source_type, headline, body,
     * media_type, image_url (image ads), video_url and thumbnail_url (video
     * ads), ctwa_clid and welcome_message.text. Which fields appear is Meta's decision:
     * ctwa_clid in particular is not sent for ads shown in WhatsApp Status, so treat every field
     * as optional.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun referral(): Optional<Referral> = referral.getOptional("referral")

    /**
     * The segments Price was charged for: always 1 for a received message. Omitted with
     *             price.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun segments(): Optional<Int> = segments.getOptional("segments")

    /**
     * The Sent agent whose conversation this reply arrived in, when the contact is in one, as on the messages it sent.
     * Absent otherwise.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun sentAgentId(): Optional<String> = sentAgentId.getOptional("sent_agent_id")

    /**
     * The conversation (agent × contact) the reply belongs to, when it belongs to one.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun sentInstanceId(): Optional<String> = sentInstanceId.getOptional("sent_instance_id")

    /**
     * The message body. Sent as null when the inbound message carried no text, for
     * example a media-only message. The field is always present, so read it and check for null
     * rather than checking whether the key exists.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun text(): Optional<String> = text.getOptional("text")

    /**
     * When the message was received, in UTC (yyyy-MM-ddTHH:mm:ssZ). Same value as
     * ReceivedAt, kept for envelope consistency with outbound events.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun updatedAt(): Optional<String> = updatedAt.getOptional("updated_at")

    /**
     * Returns the raw JSON value of [inboundNumber].
     *
     * Unlike [inboundNumber], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("inbound_number")
    @ExcludeMissing
    fun _inboundNumber(): JsonField<String> = inboundNumber

    /**
     * Returns the raw JSON value of [receivedAt].
     *
     * Unlike [receivedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("received_at")
    @ExcludeMissing
    fun _receivedAt(): JsonField<String> = receivedAt

    /**
     * Returns the raw JSON value of [accountId].
     *
     * Unlike [accountId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("account_id")
    @ExcludeMissing
    fun _accountId(): JsonField<String> = accountId

    /**
     * Returns the raw JSON value of [channel].
     *
     * Unlike [channel], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("channel")
    @ExcludeMissing
    fun _channel(): JsonField<String> = channel

    /**
     * Returns the raw JSON value of [currency].
     *
     * Unlike [currency], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("currency")
    @ExcludeMissing
    fun _currency(): JsonField<String> = currency

    /**
     * Returns the raw JSON value of [flowResponse].
     *
     * Unlike [flowResponse], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("flow_response")
    @ExcludeMissing
    fun _flowResponse(): JsonField<FlowResponse> = flowResponse

    /**
     * Returns the raw JSON value of [media].
     *
     * Unlike [media], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("media")
    @ExcludeMissing
    fun _media(): JsonField<List<InboundMedia>> = media

    /**
     * Returns the raw JSON value of [messageId].
     *
     * Unlike [messageId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("message_id")
    @ExcludeMissing
    fun _messageId(): JsonField<String> = messageId

    /**
     * Returns the raw JSON value of [outboundNumber].
     *
     * Unlike [outboundNumber], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("outbound_number")
    @ExcludeMissing
    fun _outboundNumber(): JsonField<String> = outboundNumber

    /**
     * Returns the raw JSON value of [price].
     *
     * Unlike [price], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("price")
    @ExcludeMissing
    fun _price(): JsonField<Double> = price

    /**
     * Returns the raw JSON value of [referral].
     *
     * Unlike [referral], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("referral")
    @ExcludeMissing
    fun _referral(): JsonField<Referral> = referral

    /**
     * Returns the raw JSON value of [segments].
     *
     * Unlike [segments], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("segments")
    @ExcludeMissing
    fun _segments(): JsonField<Int> = segments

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
     * Returns the raw JSON value of [text].
     *
     * Unlike [text], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("text")
    @ExcludeMissing
    fun _text(): JsonField<String> = text

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<String> = updatedAt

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
         * Returns a mutable builder for constructing an instance of [InboundMessageEventPayload].
         *
         * The following fields are required:
         *
         * ```java
         * .inboundNumber()
         * .receivedAt()
         * ```
         */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [InboundMessageEventPayload]. */
    class Builder internal constructor() {

        private var inboundNumber: JsonField<String>? = null
        private var receivedAt: JsonField<String>? = null
        private var accountId: JsonField<String> = JsonMissing.of()
        private var channel: JsonField<String> = JsonMissing.of()
        private var currency: JsonField<String> = JsonMissing.of()
        private var flowResponse: JsonField<FlowResponse> = JsonMissing.of()
        private var media: JsonField<MutableList<InboundMedia>>? = null
        private var messageId: JsonField<String> = JsonMissing.of()
        private var outboundNumber: JsonField<String> = JsonMissing.of()
        private var price: JsonField<Double> = JsonMissing.of()
        private var referral: JsonField<Referral> = JsonMissing.of()
        private var segments: JsonField<Int> = JsonMissing.of()
        private var sentAgentId: JsonField<String> = JsonMissing.of()
        private var sentInstanceId: JsonField<String> = JsonMissing.of()
        private var text: JsonField<String> = JsonMissing.of()
        private var updatedAt: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(inboundMessageEventPayload: InboundMessageEventPayload) =
            apply {
                inboundNumber = inboundMessageEventPayload.inboundNumber
                receivedAt = inboundMessageEventPayload.receivedAt
                accountId = inboundMessageEventPayload.accountId
                channel = inboundMessageEventPayload.channel
                currency = inboundMessageEventPayload.currency
                flowResponse = inboundMessageEventPayload.flowResponse
                media = inboundMessageEventPayload.media.map { it.toMutableList() }
                messageId = inboundMessageEventPayload.messageId
                outboundNumber = inboundMessageEventPayload.outboundNumber
                price = inboundMessageEventPayload.price
                referral = inboundMessageEventPayload.referral
                segments = inboundMessageEventPayload.segments
                sentAgentId = inboundMessageEventPayload.sentAgentId
                sentInstanceId = inboundMessageEventPayload.sentInstanceId
                text = inboundMessageEventPayload.text
                updatedAt = inboundMessageEventPayload.updatedAt
                additionalProperties = inboundMessageEventPayload.additionalProperties.toMutableMap()
            }

        /** The contact's number in E.164 format, meaning the number the message came from. */
        fun inboundNumber(inboundNumber: String) = inboundNumber(JsonField.of(inboundNumber))

        /**
         * Sets [Builder.inboundNumber] to an arbitrary JSON value.
         *
         * You should usually call [Builder.inboundNumber] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun inboundNumber(inboundNumber: JsonField<String>) =
            apply {
                this.inboundNumber = inboundNumber
            }

        /** When the message was received, in UTC (yyyy-MM-ddTHH:mm:ssZ). */
        fun receivedAt(receivedAt: String) = receivedAt(JsonField.of(receivedAt))

        /**
         * Sets [Builder.receivedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.receivedAt] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun receivedAt(receivedAt: JsonField<String>) =
            apply {
                this.receivedAt = receivedAt
            }

        /** The account the message belongs to. */
        fun accountId(accountId: String) = accountId(JsonField.of(accountId))

        /**
         * Sets [Builder.accountId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.accountId] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun accountId(accountId: JsonField<String>) =
            apply {
                this.accountId = accountId
            }

        /** The channel the message arrived on, for example sms or mms. */
        fun channel(channel: String) = channel(JsonField.of(channel))

        /**
         * Sets [Builder.channel] to an arbitrary JSON value.
         *
         * You should usually call [Builder.channel] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun channel(channel: JsonField<String>) =
            apply {
                this.channel = channel
            }

        /** The currency of price: always USD. Sent with price and omitted without it. */
        fun currency(currency: String?) = currency(JsonField.ofNullable(currency))

        /** Alias for calling [Builder.currency] with `currency.orElse(null)`. */
        fun currency(currency: Optional<String>) = currency(currency.getOrNull())

        /**
         * Sets [Builder.currency] to an arbitrary JSON value.
         *
         * You should usually call [Builder.currency] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun currency(currency: JsonField<String>) =
            apply {
                this.currency = currency
            }

        /**
         * WhatsApp only: what the contact submitted in a Flow. Omitted on every other message, so their payloads keep the
         * shape they have always had.
         */
        fun flowResponse(flowResponse: FlowResponse?) = flowResponse(JsonField.ofNullable(flowResponse))

        /** Alias for calling [Builder.flowResponse] with `flowResponse.orElse(null)`. */
        fun flowResponse(flowResponse: Optional<FlowResponse>) = flowResponse(flowResponse.getOrNull())

        /**
         * Sets [Builder.flowResponse] to an arbitrary JSON value.
         *
         * You should usually call [Builder.flowResponse] with a well-typed [FlowResponse] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun flowResponse(flowResponse: JsonField<FlowResponse>) =
            apply {
                this.flowResponse = flowResponse
            }

        /** Alias for calling [flowResponse] with `FlowResponse.ofSentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload(sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload)`. */
        fun flowResponse(sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload: FlowResponse.SentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload) = flowResponse(FlowResponse.ofSentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload(sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload))

        /** Alias for calling [flowResponse] with `FlowResponse.ofJsonValue(jsonValue)`. */
        fun flowResponse(jsonValue: JsonValue) = flowResponse(FlowResponse.ofJsonValue(jsonValue))

        /**
         * Attachments the contact sent, present only on channels that carry them (mms today) and
         * omitted otherwise. Some inbound MMS routes forward text only: their attachments are unavailable
         * both here and on the stored message.
         *
         * Each url points at the carrier's own copy of the file — sent.dm records where the
         * attachment is, not the attachment itself. The link is unauthenticated and expires on the
         * carrier's schedule, which differs between them: assume days, not months. Download what you need
         * on receipt; re-reading the message through GET /v3/messages/{id} returns the same stored
         * link, not a fresh one, so once it lapses the entry remains with whatever the carrier declared
         * about the file but the file is no longer reachable.
         */
        fun media(media: List<InboundMedia>?) = media(JsonField.ofNullable(media))

        /** Alias for calling [Builder.media] with `media.orElse(null)`. */
        fun media(media: Optional<List<InboundMedia>>) = media(media.getOrNull())

        /**
         * Sets [Builder.media] to an arbitrary JSON value.
         *
         * You should usually call [Builder.media] with a well-typed `List<InboundMedia>` value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun media(media: JsonField<List<InboundMedia>>) =
            apply {
                this.media = media.map { it.toMutableList() }
            }

        /**
         * Adds a single [InboundMedia] to [Builder.media].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addMedia(media: InboundMedia) =
            apply {
                this.media = (this.media ?: JsonField.of(mutableListOf())).also {
                    checkKnown("media", it).add(media)
                }
            }

        /** The inbound message. */
        fun messageId(messageId: String) = messageId(JsonField.of(messageId))

        /**
         * Sets [Builder.messageId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.messageId] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun messageId(messageId: JsonField<String>) =
            apply {
                this.messageId = messageId
            }

        /** Your number in E.164 format, meaning the number the message was addressed to. */
        fun outboundNumber(outboundNumber: String) = outboundNumber(JsonField.of(outboundNumber))

        /**
         * Sets [Builder.outboundNumber] to an arbitrary JSON value.
         *
         * You should usually call [Builder.outboundNumber] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun outboundNumber(outboundNumber: JsonField<String>) =
            apply {
                this.outboundNumber = outboundNumber
            }

        /** What receiving this message was charged, in USD. Omitted when it cost nothing. */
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
         * You should usually call [Builder.price] with a well-typed [Double] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun price(price: JsonField<Double>) =
            apply {
                this.price = price
            }

        /**
         * The ad the contact tapped to start the conversation, present only on whatsapp
         * messages sent from a Click to WhatsApp ad and omitted entirely otherwise.
         *
         * This is Meta's referral object passed through unchanged, with Meta's field names and
         * nesting: source_url, source_id, source_type, headline, body,
         * media_type, image_url (image ads), video_url and thumbnail_url (video
         * ads), ctwa_clid and welcome_message.text. Which fields appear is Meta's decision:
         * ctwa_clid in particular is not sent for ads shown in WhatsApp Status, so treat every field
         * as optional.
         */
        fun referral(referral: Referral?) = referral(JsonField.ofNullable(referral))

        /** Alias for calling [Builder.referral] with `referral.orElse(null)`. */
        fun referral(referral: Optional<Referral>) = referral(referral.getOrNull())

        /**
         * Sets [Builder.referral] to an arbitrary JSON value.
         *
         * You should usually call [Builder.referral] with a well-typed [Referral] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun referral(referral: JsonField<Referral>) =
            apply {
                this.referral = referral
            }

        /** Alias for calling [referral] with `Referral.ofSystemTextJsonJsonElement(systemTextJsonJsonElement)`. */
        fun referral(systemTextJsonJsonElement: JsonValue) = referral(Referral.ofSystemTextJsonJsonElement(systemTextJsonJsonElement))

        /** Alias for calling [referral] with `Referral.ofJsonValue(jsonValue)`. */
        fun referral(jsonValue: JsonValue) = referral(Referral.ofJsonValue(jsonValue))

        /**
         * The segments Price was charged for: always 1 for a received message. Omitted with
         *             price.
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
         * You should usually call [Builder.segments] with a well-typed [Int] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun segments(segments: JsonField<Int>) =
            apply {
                this.segments = segments
            }

        /**
         * The Sent agent whose conversation this reply arrived in, when the contact is in one, as on the messages it sent.
         * Absent otherwise.
         */
        fun sentAgentId(sentAgentId: String?) = sentAgentId(JsonField.ofNullable(sentAgentId))

        /** Alias for calling [Builder.sentAgentId] with `sentAgentId.orElse(null)`. */
        fun sentAgentId(sentAgentId: Optional<String>) = sentAgentId(sentAgentId.getOrNull())

        /**
         * Sets [Builder.sentAgentId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sentAgentId] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sentAgentId(sentAgentId: JsonField<String>) =
            apply {
                this.sentAgentId = sentAgentId
            }

        /** The conversation (agent × contact) the reply belongs to, when it belongs to one. */
        fun sentInstanceId(sentInstanceId: String?) = sentInstanceId(JsonField.ofNullable(sentInstanceId))

        /** Alias for calling [Builder.sentInstanceId] with `sentInstanceId.orElse(null)`. */
        fun sentInstanceId(sentInstanceId: Optional<String>) = sentInstanceId(sentInstanceId.getOrNull())

        /**
         * Sets [Builder.sentInstanceId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sentInstanceId] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sentInstanceId(sentInstanceId: JsonField<String>) =
            apply {
                this.sentInstanceId = sentInstanceId
            }

        /**
         * The message body. Sent as null when the inbound message carried no text, for
         * example a media-only message. The field is always present, so read it and check for null
         * rather than checking whether the key exists.
         */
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

        /**
         * When the message was received, in UTC (yyyy-MM-ddTHH:mm:ssZ). Same value as
         * ReceivedAt, kept for envelope consistency with outbound events.
         */
        fun updatedAt(updatedAt: String) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<String>) =
            apply {
                this.updatedAt = updatedAt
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
         * Returns an immutable instance of [InboundMessageEventPayload].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         *
         * ```java
         * .inboundNumber()
         * .receivedAt()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): InboundMessageEventPayload =
            InboundMessageEventPayload(
              checkRequired(
                "inboundNumber", inboundNumber
              ),
              checkRequired(
                "receivedAt", receivedAt
              ),
              accountId,
              channel,
              currency,
              flowResponse,
              (media?: JsonMissing.of()).map { it.toImmutable() },
              messageId,
              outboundNumber,
              price,
              referral,
              segments,
              sentAgentId,
              sentInstanceId,
              text,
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
     * @throws SentInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): InboundMessageEventPayload =
        apply {
            if (validated) {
              return@apply
            }

            inboundNumber()
            receivedAt()
            accountId()
            channel()
            currency()
            flowResponse().ifPresent { it.validate() }
            media().ifPresent { it.forEach { it.validate() } }
            messageId()
            outboundNumber()
            price()
            referral().ifPresent { it.validate() }
            segments()
            sentAgentId()
            sentInstanceId()
            text()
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
    internal fun validity(): Int = (if (inboundNumber.asKnown().isPresent) 1 else 0) + (if (receivedAt.asKnown().isPresent) 1 else 0) + (if (accountId.asKnown().isPresent) 1 else 0) + (if (channel.asKnown().isPresent) 1 else 0) + (if (currency.asKnown().isPresent) 1 else 0) + (flowResponse.asKnown().getOrNull()?.validity() ?: 0) + (media.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) + (if (messageId.asKnown().isPresent) 1 else 0) + (if (outboundNumber.asKnown().isPresent) 1 else 0) + (if (price.asKnown().isPresent) 1 else 0) + (referral.asKnown().getOrNull()?.validity() ?: 0) + (if (segments.asKnown().isPresent) 1 else 0) + (if (sentAgentId.asKnown().isPresent) 1 else 0) + (if (sentInstanceId.asKnown().isPresent) 1 else 0) + (if (text.asKnown().isPresent) 1 else 0) + (if (updatedAt.asKnown().isPresent) 1 else 0)

    /**
     * WhatsApp only: what the contact submitted in a Flow. Omitted on every other message, so their payloads keep the
     * shape they have always had.
     */
    @JsonDeserialize(using = FlowResponse.Deserializer::class)
    @JsonSerialize(using = FlowResponse.Serializer::class)
    class FlowResponse private constructor(
        private val sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload: SentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /** The answers to a WhatsApp Flow and the message whose Flow was submitted. */
        fun sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload(): Optional<SentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload> = Optional.ofNullable(sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isSentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload(): Boolean = sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload != null

        fun isJsonValue(): Boolean = jsonValue != null

        /** The answers to a WhatsApp Flow and the message whose Flow was submitted. */
        fun asSentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload(): SentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload = sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload.getOrThrow("sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload")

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
         * Optional<String> result = flowResponse.accept(new FlowResponse.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitSentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload(SentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload) {
         *         return Optional.of(sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload.toString());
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
                sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload != null -> visitor.visitSentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload(sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload)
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
        fun validate(): FlowResponse =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitSentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload(sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload: SentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload) {
                      sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload.validate()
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
                override fun visitSentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload(sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload: SentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload) = sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is FlowResponse && sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload == other.sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload, jsonValue)

        override fun toString(): String =
            when {
                sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload != null -> "FlowResponse{sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload=$sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload}"
                jsonValue != null -> "FlowResponse{jsonValue=$jsonValue}"
                _json != null -> "FlowResponse{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid FlowResponse")
            }

        companion object {

            /** The answers to a WhatsApp Flow and the message whose Flow was submitted. */
            @JvmStatic
            fun ofSentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload(sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload: SentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload) = FlowResponse(sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload = sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = FlowResponse(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [FlowResponse] to a value of type [T]. */
        interface Visitor<out T> {

            /** The answers to a WhatsApp Flow and the message whose Flow was submitted. */
            fun visitSentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload(sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload: SentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [FlowResponse] to a value of type [T].
             *
             * An instance of [FlowResponse] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown FlowResponse: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<FlowResponse>(FlowResponse::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): FlowResponse {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<SentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload>())
                          ?.let {
                              FlowResponse(sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              FlowResponse(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> FlowResponse(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<FlowResponse>(FlowResponse::class) {

            override fun serialize(value: FlowResponse, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload != null -> generator.writeObject(value.sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid FlowResponse")
              }
            }
        }

        /** The answers to a WhatsApp Flow and the message whose Flow was submitted. */
        class SentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
            private val answers: JsonValue,
            private val flowId: JsonField<String>,
            private val inReplyTo: JsonField<String>,
            private val templateId: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,

        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("answers") @ExcludeMissing answers: JsonValue = JsonMissing.of(),
                @JsonProperty("flow_id") @ExcludeMissing flowId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("in_reply_to") @ExcludeMissing inReplyTo: JsonField<String> = JsonMissing.of(),
                @JsonProperty("template_id") @ExcludeMissing templateId: JsonField<String> = JsonMissing.of()
            ) : this(
              answers,
              flowId,
              inReplyTo,
              templateId,
              mutableMapOf(),
            )

            /**
             * The answers as WhatsApp returns them, keyed by the Flow's own field names.
             *
             * This arbitrary value can be deserialized into a custom type using the `convert` method:
             * ```java
             * MyClass myObject = sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload.answers().convert(MyClass.class);
             * ```
             */
            @JsonProperty("answers")
            @ExcludeMissing
            fun _answers(): JsonValue = answers

            /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
            fun flowId(): Optional<String> = flowId.getOptional("flow_id")

            /**
             * The Sent message whose Flow was submitted; null when the reply names none this account sent.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
             */
            fun inReplyTo(): Optional<String> = inReplyTo.getOptional("in_reply_to")

            /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
            fun templateId(): Optional<String> = templateId.getOptional("template_id")

            /**
             * Returns the raw JSON value of [flowId].
             *
             * Unlike [flowId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("flow_id")
            @ExcludeMissing
            fun _flowId(): JsonField<String> = flowId

            /**
             * Returns the raw JSON value of [inReplyTo].
             *
             * Unlike [inReplyTo], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("in_reply_to")
            @ExcludeMissing
            fun _inReplyTo(): JsonField<String> = inReplyTo

            /**
             * Returns the raw JSON value of [templateId].
             *
             * Unlike [templateId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("template_id")
            @ExcludeMissing
            fun _templateId(): JsonField<String> = templateId

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
              additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /** Returns a mutable builder for constructing an instance of [SentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload]. */
                @JvmStatic
                fun builder() = Builder()
            }

            /** A builder for [SentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload]. */
            class Builder internal constructor() {

                private var answers: JsonValue = JsonMissing.of()
                private var flowId: JsonField<String> = JsonMissing.of()
                private var inReplyTo: JsonField<String> = JsonMissing.of()
                private var templateId: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload: SentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload) =
                    apply {
                        answers = sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload.answers
                        flowId = sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload.flowId
                        inReplyTo = sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload.inReplyTo
                        templateId = sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload.templateId
                        additionalProperties = sentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload.additionalProperties.toMutableMap()
                    }

                /** The answers as WhatsApp returns them, keyed by the Flow's own field names. */
                fun answers(answers: JsonValue) =
                    apply {
                        this.answers = answers
                    }

                fun flowId(flowId: String?) = flowId(JsonField.ofNullable(flowId))

                /** Alias for calling [Builder.flowId] with `flowId.orElse(null)`. */
                fun flowId(flowId: Optional<String>) = flowId(flowId.getOrNull())

                /**
                 * Sets [Builder.flowId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.flowId] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun flowId(flowId: JsonField<String>) =
                    apply {
                        this.flowId = flowId
                    }

                /** The Sent message whose Flow was submitted; null when the reply names none this account sent. */
                fun inReplyTo(inReplyTo: String?) = inReplyTo(JsonField.ofNullable(inReplyTo))

                /** Alias for calling [Builder.inReplyTo] with `inReplyTo.orElse(null)`. */
                fun inReplyTo(inReplyTo: Optional<String>) = inReplyTo(inReplyTo.getOrNull())

                /**
                 * Sets [Builder.inReplyTo] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.inReplyTo] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun inReplyTo(inReplyTo: JsonField<String>) =
                    apply {
                        this.inReplyTo = inReplyTo
                    }

                fun templateId(templateId: String?) = templateId(JsonField.ofNullable(templateId))

                /** Alias for calling [Builder.templateId] with `templateId.orElse(null)`. */
                fun templateId(templateId: Optional<String>) = templateId(templateId.getOrNull())

                /**
                 * Sets [Builder.templateId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.templateId] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun templateId(templateId: JsonField<String>) =
                    apply {
                        this.templateId = templateId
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
                 * Returns an immutable instance of [SentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): SentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload =
                    SentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload(
                      answers,
                      flowId,
                      inReplyTo,
                      templateId,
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
            fun validate(): SentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload =
                apply {
                    if (validated) {
                      return@apply
                    }

                    flowId()
                    inReplyTo()
                    templateId()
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
            internal fun validity(): Int = (if (flowId.asKnown().isPresent) 1 else 0) + (if (inReplyTo.asKnown().isPresent) 1 else 0) + (if (templateId.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
              if (this === other) {
                  return true
              }

              return other is SentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload && answers == other.answers && flowId == other.flowId && inReplyTo == other.inReplyTo && templateId == other.templateId && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(answers, flowId, inReplyTo, templateId, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "SentDmServicesCommonServicesWebhooksContractsInboundFlowResponseWebhookPayload{answers=$answers, flowId=$flowId, inReplyTo=$inReplyTo, templateId=$templateId, additionalProperties=$additionalProperties}"
        }
    }

    /**
     * The ad the contact tapped to start the conversation, present only on whatsapp
     * messages sent from a Click to WhatsApp ad and omitted entirely otherwise.
     *
     * This is Meta's referral object passed through unchanged, with Meta's field names and
     * nesting: source_url, source_id, source_type, headline, body,
     * media_type, image_url (image ads), video_url and thumbnail_url (video
     * ads), ctwa_clid and welcome_message.text. Which fields appear is Meta's decision:
     * ctwa_clid in particular is not sent for ads shown in WhatsApp Status, so treat every field
     * as optional.
     */
    @JsonDeserialize(using = Referral.Deserializer::class)
    @JsonSerialize(using = Referral.Serializer::class)
    class Referral private constructor(
        private val systemTextJsonJsonElement: JsonValue? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        fun systemTextJsonJsonElement(): Optional<JsonValue> = Optional.ofNullable(systemTextJsonJsonElement)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isSystemTextJsonJsonElement(): Boolean = systemTextJsonJsonElement != null

        fun isJsonValue(): Boolean = jsonValue != null

        fun asSystemTextJsonJsonElement(): JsonValue = systemTextJsonJsonElement.getOrThrow("systemTextJsonJsonElement")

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
         * Optional<String> result = referral.accept(new Referral.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitSystemTextJsonJsonElement(JsonValue systemTextJsonJsonElement) {
         *         return Optional.of(systemTextJsonJsonElement.toString());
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
                systemTextJsonJsonElement != null -> visitor.visitSystemTextJsonJsonElement(systemTextJsonJsonElement)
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
        fun validate(): Referral =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitSystemTextJsonJsonElement(systemTextJsonJsonElement: JsonValue) {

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
                override fun visitSystemTextJsonJsonElement(systemTextJsonJsonElement: JsonValue) = 1

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Referral && systemTextJsonJsonElement == other.systemTextJsonJsonElement && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(systemTextJsonJsonElement, jsonValue)

        override fun toString(): String =
            when {
                systemTextJsonJsonElement != null -> "Referral{systemTextJsonJsonElement=$systemTextJsonJsonElement}"
                jsonValue != null -> "Referral{jsonValue=$jsonValue}"
                _json != null -> "Referral{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Referral")
            }

        companion object {

            @JvmStatic
            fun ofSystemTextJsonJsonElement(systemTextJsonJsonElement: JsonValue) = Referral(systemTextJsonJsonElement = systemTextJsonJsonElement)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Referral(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Referral] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitSystemTextJsonJsonElement(systemTextJsonJsonElement: JsonValue): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Referral] to a value of type [T].
             *
             * An instance of [Referral] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Referral: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Referral>(Referral::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Referral {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Referral(systemTextJsonJsonElement = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Referral(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Referral(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Referral>(Referral::class) {

            override fun serialize(value: Referral, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.systemTextJsonJsonElement != null -> generator.writeObject(value.systemTextJsonJsonElement)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Referral")
              }
            }
        }
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is InboundMessageEventPayload && inboundNumber == other.inboundNumber && receivedAt == other.receivedAt && accountId == other.accountId && channel == other.channel && currency == other.currency && flowResponse == other.flowResponse && media == other.media && messageId == other.messageId && outboundNumber == other.outboundNumber && price == other.price && referral == other.referral && segments == other.segments && sentAgentId == other.sentAgentId && sentInstanceId == other.sentInstanceId && text == other.text && updatedAt == other.updatedAt && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(inboundNumber, receivedAt, accountId, channel, currency, flowResponse, media, messageId, outboundNumber, price, referral, segments, sentAgentId, sentInstanceId, text, updatedAt, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "InboundMessageEventPayload{inboundNumber=$inboundNumber, receivedAt=$receivedAt, accountId=$accountId, channel=$channel, currency=$currency, flowResponse=$flowResponse, media=$media, messageId=$messageId, outboundNumber=$outboundNumber, price=$price, referral=$referral, segments=$segments, sentAgentId=$sentAgentId, sentInstanceId=$sentInstanceId, text=$text, updatedAt=$updatedAt, additionalProperties=$additionalProperties}"
}
