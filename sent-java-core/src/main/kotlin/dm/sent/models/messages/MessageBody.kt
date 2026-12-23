// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.messages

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
import dm.sent.models.messages.MessageBody
import dm.sent.models.messages.MessageButton
import dm.sent.models.messages.MessageHeaderMedia
import dm.sent.models.messages.MessageMedia
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Structured message body format for database storage.
 * Preserves channel-specific components (header, header media, body, footer, buttons, MMS subject
 * and media).
 *
 * Persisted as the messageBody jsonb column on Messages. Every write path goes
 * through MessageUtils.MessageBodyJsonOptions, which writes nulls, so the envelope shape is
 * stable regardless of channel or status. Anything that rebuilds this object field by field — the
 * four IMessageBodyStrategy implementations and MessageUtils.BuildSegmentBody — has to
 * carry every member, or that member is silently dropped on whichever path forgot it.
 */
class MessageBody @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val buttons: JsonField<List<MessageButton>>,
    private val cardCount: JsonField<Int>,
    private val cardMedia: JsonField<List<MessageMedia>>,
    private val content: JsonField<String>,
    private val flowResponse: JsonField<FlowResponse>,
    private val footer: JsonField<String>,
    private val header: JsonField<String>,
    private val headerMedia: JsonField<HeaderMedia>,
    private val media: JsonField<List<MessageMedia>>,
    private val subject: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("buttons") @ExcludeMissing buttons: JsonField<List<MessageButton>> = JsonMissing.of(),
        @JsonProperty("cardCount") @ExcludeMissing cardCount: JsonField<Int> = JsonMissing.of(),
        @JsonProperty("cardMedia") @ExcludeMissing cardMedia: JsonField<List<MessageMedia>> = JsonMissing.of(),
        @JsonProperty("content") @ExcludeMissing content: JsonField<String> = JsonMissing.of(),
        @JsonProperty("flowResponse") @ExcludeMissing flowResponse: JsonField<FlowResponse> = JsonMissing.of(),
        @JsonProperty("footer") @ExcludeMissing footer: JsonField<String> = JsonMissing.of(),
        @JsonProperty("header") @ExcludeMissing header: JsonField<String> = JsonMissing.of(),
        @JsonProperty("headerMedia") @ExcludeMissing headerMedia: JsonField<HeaderMedia> = JsonMissing.of(),
        @JsonProperty("media") @ExcludeMissing media: JsonField<List<MessageMedia>> = JsonMissing.of(),
        @JsonProperty("subject") @ExcludeMissing subject: JsonField<String> = JsonMissing.of()
    ) : this(
      buttons,
      cardCount,
      cardMedia,
      content,
      flowResponse,
      footer,
      header,
      headerMedia,
      media,
      subject,
      mutableMapOf(),
    )

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun buttons(): Optional<List<MessageButton>> = buttons.getOptional("buttons")

    /**
     * How many RCS rich cards the message sent in its card message: one is a standalone card, more is a carousel. Null
     * on every other message, and on a card message recorded before it was kept (RcsBillingUnits then counts
     * CardMedia). CardMedia cannot say it, as a card needs no image.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun cardCount(): Optional<Int> = cardCount.getOptional("cardCount")

    /**
     * The images and videos of the RCS rich cards a message sent, in card order; null on every other message. The
     * cards' titles and descriptions are lines of Content and their suggestions are in
     * Buttons, so history and the inbox show them as they show any message.
     *
     * Not Media: a replay resends that as the request's attachments
     * (MessageReplayCommandBuilder), which would turn a card's picture into an MMS attachment or a WhatsApp
     * header on the next attempt.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun cardMedia(): Optional<List<MessageMedia>> = cardMedia.getOptional("cardMedia")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun content(): Optional<String> = content.getOptional("content")

    /**
     * WhatsApp only: what a contact submitted in a Flow, on the inbound message that carried it; null on every other
     * message. Written once, when the inbound message is stored, so the outbound rebuilds never meet it.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun flowResponse(): Optional<FlowResponse> = flowResponse.getOptional("flowResponse")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun footer(): Optional<String> = footer.getOptional("footer")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    fun header(): Optional<String> = header.getOptional("header")

    /**
     * The asset delivered on a media header, when the template has one.
     *
     * Deliberately a separate field rather than part of Header: that is rendered
     * *text* which RcsChannelOrchestrator prepends as a line of the body, so putting a URL
     * there would leak a raw link into RCS and SMS transcripts. Keeping the asset out of the text
     * means display surfaces can show the image while every text path stays clean.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun headerMedia(): Optional<HeaderMedia> = headerMedia.getOptional("headerMedia")

    /**
     * Media recorded with the message, including MMS attachments, RCS files and template media,
     * and captured inbound attachments.
     *
     * Persisted rather than derived because a resend and a curfew release rebuild the send from
     * the stored row — MessageReplayCommandBuilder reads templateId and
     * templateVariables and nothing else — so media that lives only on the original request
     * would silently turn a replayed MMS into a text message.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun media(): Optional<List<MessageMedia>> = media.getOptional("media")

    /**
     * MMS subject line. Null on every other channel.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun subject(): Optional<String> = subject.getOptional("subject")

    /**
     * Returns the raw JSON value of [buttons].
     *
     * Unlike [buttons], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("buttons")
    @ExcludeMissing
    fun _buttons(): JsonField<List<MessageButton>> = buttons

    /**
     * Returns the raw JSON value of [cardCount].
     *
     * Unlike [cardCount], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("cardCount")
    @ExcludeMissing
    fun _cardCount(): JsonField<Int> = cardCount

    /**
     * Returns the raw JSON value of [cardMedia].
     *
     * Unlike [cardMedia], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("cardMedia")
    @ExcludeMissing
    fun _cardMedia(): JsonField<List<MessageMedia>> = cardMedia

    /**
     * Returns the raw JSON value of [content].
     *
     * Unlike [content], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("content")
    @ExcludeMissing
    fun _content(): JsonField<String> = content

    /**
     * Returns the raw JSON value of [flowResponse].
     *
     * Unlike [flowResponse], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("flowResponse")
    @ExcludeMissing
    fun _flowResponse(): JsonField<FlowResponse> = flowResponse

    /**
     * Returns the raw JSON value of [footer].
     *
     * Unlike [footer], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("footer")
    @ExcludeMissing
    fun _footer(): JsonField<String> = footer

    /**
     * Returns the raw JSON value of [header].
     *
     * Unlike [header], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("header")
    @ExcludeMissing
    fun _header(): JsonField<String> = header

    /**
     * Returns the raw JSON value of [headerMedia].
     *
     * Unlike [headerMedia], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("headerMedia")
    @ExcludeMissing
    fun _headerMedia(): JsonField<HeaderMedia> = headerMedia

    /**
     * Returns the raw JSON value of [media].
     *
     * Unlike [media], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("media")
    @ExcludeMissing
    fun _media(): JsonField<List<MessageMedia>> = media

    /**
     * Returns the raw JSON value of [subject].
     *
     * Unlike [subject], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("subject")
    @ExcludeMissing
    fun _subject(): JsonField<String> = subject

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
      additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /** Returns a mutable builder for constructing an instance of [MessageBody]. */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [MessageBody]. */
    class Builder internal constructor() {

        private var buttons: JsonField<MutableList<MessageButton>>? = null
        private var cardCount: JsonField<Int> = JsonMissing.of()
        private var cardMedia: JsonField<MutableList<MessageMedia>>? = null
        private var content: JsonField<String> = JsonMissing.of()
        private var flowResponse: JsonField<FlowResponse> = JsonMissing.of()
        private var footer: JsonField<String> = JsonMissing.of()
        private var header: JsonField<String> = JsonMissing.of()
        private var headerMedia: JsonField<HeaderMedia> = JsonMissing.of()
        private var media: JsonField<MutableList<MessageMedia>>? = null
        private var subject: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(messageBody: MessageBody) =
            apply {
                buttons = messageBody.buttons.map { it.toMutableList() }
                cardCount = messageBody.cardCount
                cardMedia = messageBody.cardMedia.map { it.toMutableList() }
                content = messageBody.content
                flowResponse = messageBody.flowResponse
                footer = messageBody.footer
                header = messageBody.header
                headerMedia = messageBody.headerMedia
                media = messageBody.media.map { it.toMutableList() }
                subject = messageBody.subject
                additionalProperties = messageBody.additionalProperties.toMutableMap()
            }

        fun buttons(buttons: List<MessageButton>?) = buttons(JsonField.ofNullable(buttons))

        /** Alias for calling [Builder.buttons] with `buttons.orElse(null)`. */
        fun buttons(buttons: Optional<List<MessageButton>>) = buttons(buttons.getOrNull())

        /**
         * Sets [Builder.buttons] to an arbitrary JSON value.
         *
         * You should usually call [Builder.buttons] with a well-typed `List<MessageButton>` value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun buttons(buttons: JsonField<List<MessageButton>>) =
            apply {
                this.buttons = buttons.map { it.toMutableList() }
            }

        /**
         * Adds a single [MessageButton] to [buttons].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addButton(button: MessageButton) =
            apply {
                buttons = (buttons ?: JsonField.of(mutableListOf())).also {
                    checkKnown("buttons", it).add(button)
                }
            }

        /**
         * How many RCS rich cards the message sent in its card message: one is a standalone card, more is a carousel. Null
         * on every other message, and on a card message recorded before it was kept (RcsBillingUnits then counts
         * CardMedia). CardMedia cannot say it, as a card needs no image.
         */
        fun cardCount(cardCount: Int?) = cardCount(JsonField.ofNullable(cardCount))

        /**
         * Alias for [Builder.cardCount].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun cardCount(cardCount: Int) = cardCount(cardCount as Int?)

        /** Alias for calling [Builder.cardCount] with `cardCount.orElse(null)`. */
        fun cardCount(cardCount: Optional<Int>) = cardCount(cardCount.getOrNull())

        /**
         * Sets [Builder.cardCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cardCount] with a well-typed [Int] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun cardCount(cardCount: JsonField<Int>) =
            apply {
                this.cardCount = cardCount
            }

        /**
         * The images and videos of the RCS rich cards a message sent, in card order; null on every other message. The
         * cards' titles and descriptions are lines of Content and their suggestions are in
         * Buttons, so history and the inbox show them as they show any message.
         *
         * Not Media: a replay resends that as the request's attachments
         * (MessageReplayCommandBuilder), which would turn a card's picture into an MMS attachment or a WhatsApp
         * header on the next attempt.
         */
        fun cardMedia(cardMedia: List<MessageMedia>?) = cardMedia(JsonField.ofNullable(cardMedia))

        /** Alias for calling [Builder.cardMedia] with `cardMedia.orElse(null)`. */
        fun cardMedia(cardMedia: Optional<List<MessageMedia>>) = cardMedia(cardMedia.getOrNull())

        /**
         * Sets [Builder.cardMedia] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cardMedia] with a well-typed `List<MessageMedia>` value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun cardMedia(cardMedia: JsonField<List<MessageMedia>>) =
            apply {
                this.cardMedia = cardMedia.map { it.toMutableList() }
            }

        /**
         * Adds a single [MessageMedia] to [Builder.cardMedia].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addCardMedia(cardMedia: MessageMedia) =
            apply {
                this.cardMedia = (this.cardMedia ?: JsonField.of(mutableListOf())).also {
                    checkKnown("cardMedia", it).add(cardMedia)
                }
            }

        fun content(content: String) = content(JsonField.of(content))

        /**
         * Sets [Builder.content] to an arbitrary JSON value.
         *
         * You should usually call [Builder.content] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun content(content: JsonField<String>) =
            apply {
                this.content = content
            }

        /**
         * WhatsApp only: what a contact submitted in a Flow, on the inbound message that carried it; null on every other
         * message. Written once, when the inbound message is stored, so the outbound rebuilds never meet it.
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

        /** Alias for calling [flowResponse] with `FlowResponse.ofSentDmServicesCommonEntitiesMessage(sentDmServicesCommonEntitiesMessage)`. */
        fun flowResponse(sentDmServicesCommonEntitiesMessage: FlowResponse.SentDmServicesCommonEntitiesMessageFlowResponse) = flowResponse(FlowResponse.ofSentDmServicesCommonEntitiesMessage(sentDmServicesCommonEntitiesMessage))

        /** Alias for calling [flowResponse] with `FlowResponse.ofJsonValue(jsonValue)`. */
        fun flowResponse(jsonValue: JsonValue) = flowResponse(FlowResponse.ofJsonValue(jsonValue))

        fun footer(footer: String?) = footer(JsonField.ofNullable(footer))

        /** Alias for calling [Builder.footer] with `footer.orElse(null)`. */
        fun footer(footer: Optional<String>) = footer(footer.getOrNull())

        /**
         * Sets [Builder.footer] to an arbitrary JSON value.
         *
         * You should usually call [Builder.footer] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun footer(footer: JsonField<String>) =
            apply {
                this.footer = footer
            }

        fun header(header: String?) = header(JsonField.ofNullable(header))

        /** Alias for calling [Builder.header] with `header.orElse(null)`. */
        fun header(header: Optional<String>) = header(header.getOrNull())

        /**
         * Sets [Builder.header] to an arbitrary JSON value.
         *
         * You should usually call [Builder.header] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun header(header: JsonField<String>) =
            apply {
                this.header = header
            }

        /**
         * The asset delivered on a media header, when the template has one.
         *
         * Deliberately a separate field rather than part of Header: that is rendered
         * *text* which RcsChannelOrchestrator prepends as a line of the body, so putting a URL
         * there would leak a raw link into RCS and SMS transcripts. Keeping the asset out of the text
         * means display surfaces can show the image while every text path stays clean.
         */
        fun headerMedia(headerMedia: HeaderMedia?) = headerMedia(JsonField.ofNullable(headerMedia))

        /** Alias for calling [Builder.headerMedia] with `headerMedia.orElse(null)`. */
        fun headerMedia(headerMedia: Optional<HeaderMedia>) = headerMedia(headerMedia.getOrNull())

        /**
         * Sets [Builder.headerMedia] to an arbitrary JSON value.
         *
         * You should usually call [Builder.headerMedia] with a well-typed [HeaderMedia] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun headerMedia(headerMedia: JsonField<HeaderMedia>) =
            apply {
                this.headerMedia = headerMedia
            }

        /** Alias for calling [headerMedia] with `HeaderMedia.ofMessage(message)`. */
        fun headerMedia(message: MessageHeaderMedia) = headerMedia(HeaderMedia.ofMessage(message))

        /** Alias for calling [headerMedia] with `HeaderMedia.ofJsonValue(jsonValue)`. */
        fun headerMedia(jsonValue: JsonValue) = headerMedia(HeaderMedia.ofJsonValue(jsonValue))

        /**
         * Media recorded with the message, including MMS attachments, RCS files and template media,
         * and captured inbound attachments.
         *
         * Persisted rather than derived because a resend and a curfew release rebuild the send from
         * the stored row — MessageReplayCommandBuilder reads templateId and
         * templateVariables and nothing else — so media that lives only on the original request
         * would silently turn a replayed MMS into a text message.
         */
        fun media(media: List<MessageMedia>?) = media(JsonField.ofNullable(media))

        /** Alias for calling [Builder.media] with `media.orElse(null)`. */
        fun media(media: Optional<List<MessageMedia>>) = media(media.getOrNull())

        /**
         * Sets [Builder.media] to an arbitrary JSON value.
         *
         * You should usually call [Builder.media] with a well-typed `List<MessageMedia>` value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun media(media: JsonField<List<MessageMedia>>) =
            apply {
                this.media = media.map { it.toMutableList() }
            }

        /**
         * Adds a single [MessageMedia] to [Builder.media].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addMedia(media: MessageMedia) =
            apply {
                this.media = (this.media ?: JsonField.of(mutableListOf())).also {
                    checkKnown("media", it).add(media)
                }
            }

        /** MMS subject line. Null on every other channel. */
        fun subject(subject: String?) = subject(JsonField.ofNullable(subject))

        /** Alias for calling [Builder.subject] with `subject.orElse(null)`. */
        fun subject(subject: Optional<String>) = subject(subject.getOrNull())

        /**
         * Sets [Builder.subject] to an arbitrary JSON value.
         *
         * You should usually call [Builder.subject] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun subject(subject: JsonField<String>) =
            apply {
                this.subject = subject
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
         * Returns an immutable instance of [MessageBody].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): MessageBody =
            MessageBody(
              (buttons?: JsonMissing.of()).map { it.toImmutable() },
              cardCount,
              (cardMedia?: JsonMissing.of()).map { it.toImmutable() },
              content,
              flowResponse,
              footer,
              header,
              headerMedia,
              (media?: JsonMissing.of()).map { it.toImmutable() },
              subject,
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
    fun validate(): MessageBody =
        apply {
            if (validated) {
              return@apply
            }

            buttons().ifPresent { it.forEach { it.validate() } }
            cardCount()
            cardMedia().ifPresent { it.forEach { it.validate() } }
            content()
            flowResponse().ifPresent { it.validate() }
            footer()
            header()
            headerMedia().ifPresent { it.validate() }
            media().ifPresent { it.forEach { it.validate() } }
            subject()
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
    internal fun validity(): Int = (buttons.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) + (if (cardCount.asKnown().isPresent) 1 else 0) + (cardMedia.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) + (if (content.asKnown().isPresent) 1 else 0) + (flowResponse.asKnown().getOrNull()?.validity() ?: 0) + (if (footer.asKnown().isPresent) 1 else 0) + (if (header.asKnown().isPresent) 1 else 0) + (headerMedia.asKnown().getOrNull()?.validity() ?: 0) + (media.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) + (if (subject.asKnown().isPresent) 1 else 0)

    /**
     * WhatsApp only: what a contact submitted in a Flow, on the inbound message that carried it; null on every other
     * message. Written once, when the inbound message is stored, so the outbound rebuilds never meet it.
     */
    @JsonDeserialize(using = FlowResponse.Deserializer::class)
    @JsonSerialize(using = FlowResponse.Serializer::class)
    class FlowResponse private constructor(
        private val sentDmServicesCommonEntitiesMessage: SentDmServicesCommonEntitiesMessageFlowResponse? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /**
         * The answers to a WhatsApp Flow, with the message the contact answered. The answers are kept as WhatsApp returned them,
         * keyed by the Flow's own field names, which only the customer who built the Flow knows the meaning of.
         */
        fun sentDmServicesCommonEntitiesMessage(): Optional<SentDmServicesCommonEntitiesMessageFlowResponse> = Optional.ofNullable(sentDmServicesCommonEntitiesMessage)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isSentDmServicesCommonEntitiesMessage(): Boolean = sentDmServicesCommonEntitiesMessage != null

        fun isJsonValue(): Boolean = jsonValue != null

        /**
         * The answers to a WhatsApp Flow, with the message the contact answered. The answers are kept as WhatsApp returned them,
         * keyed by the Flow's own field names, which only the customer who built the Flow knows the meaning of.
         */
        fun asSentDmServicesCommonEntitiesMessage(): SentDmServicesCommonEntitiesMessageFlowResponse = sentDmServicesCommonEntitiesMessage.getOrThrow("sentDmServicesCommonEntitiesMessage")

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
         *     public Optional<String> visitSentDmServicesCommonEntitiesMessage(SentDmServicesCommonEntitiesMessageFlowResponse sentDmServicesCommonEntitiesMessage) {
         *         return Optional.of(sentDmServicesCommonEntitiesMessage.toString());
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
                sentDmServicesCommonEntitiesMessage != null -> visitor.visitSentDmServicesCommonEntitiesMessage(sentDmServicesCommonEntitiesMessage)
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
                    override fun visitSentDmServicesCommonEntitiesMessage(sentDmServicesCommonEntitiesMessage: SentDmServicesCommonEntitiesMessageFlowResponse) {
                      sentDmServicesCommonEntitiesMessage.validate()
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
                override fun visitSentDmServicesCommonEntitiesMessage(sentDmServicesCommonEntitiesMessage: SentDmServicesCommonEntitiesMessageFlowResponse) = sentDmServicesCommonEntitiesMessage.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is FlowResponse && sentDmServicesCommonEntitiesMessage == other.sentDmServicesCommonEntitiesMessage && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(sentDmServicesCommonEntitiesMessage, jsonValue)

        override fun toString(): String =
            when {
                sentDmServicesCommonEntitiesMessage != null -> "FlowResponse{sentDmServicesCommonEntitiesMessage=$sentDmServicesCommonEntitiesMessage}"
                jsonValue != null -> "FlowResponse{jsonValue=$jsonValue}"
                _json != null -> "FlowResponse{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid FlowResponse")
            }

        companion object {

            /**
             * The answers to a WhatsApp Flow, with the message the contact answered. The answers are kept as WhatsApp returned them,
             * keyed by the Flow's own field names, which only the customer who built the Flow knows the meaning of.
             */
            @JvmStatic
            fun ofSentDmServicesCommonEntitiesMessage(sentDmServicesCommonEntitiesMessage: SentDmServicesCommonEntitiesMessageFlowResponse) = FlowResponse(sentDmServicesCommonEntitiesMessage = sentDmServicesCommonEntitiesMessage)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = FlowResponse(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [FlowResponse] to a value of type [T]. */
        interface Visitor<out T> {

            /**
             * The answers to a WhatsApp Flow, with the message the contact answered. The answers are kept as WhatsApp returned them,
             * keyed by the Flow's own field names, which only the customer who built the Flow knows the meaning of.
             */
            fun visitSentDmServicesCommonEntitiesMessage(sentDmServicesCommonEntitiesMessage: SentDmServicesCommonEntitiesMessageFlowResponse): T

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
                      tryDeserialize(node, jacksonTypeRef<SentDmServicesCommonEntitiesMessageFlowResponse>())
                          ?.let {
                              FlowResponse(sentDmServicesCommonEntitiesMessage = it, _json = json)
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
                  value.sentDmServicesCommonEntitiesMessage != null -> generator.writeObject(value.sentDmServicesCommonEntitiesMessage)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid FlowResponse")
              }
            }
        }

        /**
         * The answers to a WhatsApp Flow, with the message the contact answered. The answers are kept as WhatsApp returned them,
         * keyed by the Flow's own field names, which only the customer who built the Flow knows the meaning of.
         */
        class SentDmServicesCommonEntitiesMessageFlowResponse @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
            private val answers: JsonValue,
            private val flowId: JsonField<String>,
            private val inReplyTo: JsonField<String>,
            private val templateId: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,

        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("answers") @ExcludeMissing answers: JsonValue = JsonMissing.of(),
                @JsonProperty("flowId") @ExcludeMissing flowId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("inReplyTo") @ExcludeMissing inReplyTo: JsonField<String> = JsonMissing.of(),
                @JsonProperty("templateId") @ExcludeMissing templateId: JsonField<String> = JsonMissing.of()
            ) : this(
              answers,
              flowId,
              inReplyTo,
              templateId,
              mutableMapOf(),
            )

            /**
             * This arbitrary value can be deserialized into a custom type using the `convert` method:
             * ```java
             * MyClass myObject = sentDmServicesCommonEntitiesMessageFlowResponse.answers().convert(MyClass.class);
             * ```
             */
            @JsonProperty("answers")
            @ExcludeMissing
            fun _answers(): JsonValue = answers

            /**
             * The Flow the message's button opened, as the message recorded it.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
             */
            fun flowId(): Optional<String> = flowId.getOptional("flowId")

            /**
             * The message whose Flow was submitted; null when the reply names none this customer sent.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
             */
            fun inReplyTo(): Optional<String> = inReplyTo.getOptional("inReplyTo")

            /**
             * The template that message was sent from.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
             */
            fun templateId(): Optional<String> = templateId.getOptional("templateId")

            /**
             * Returns the raw JSON value of [flowId].
             *
             * Unlike [flowId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("flowId")
            @ExcludeMissing
            fun _flowId(): JsonField<String> = flowId

            /**
             * Returns the raw JSON value of [inReplyTo].
             *
             * Unlike [inReplyTo], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("inReplyTo")
            @ExcludeMissing
            fun _inReplyTo(): JsonField<String> = inReplyTo

            /**
             * Returns the raw JSON value of [templateId].
             *
             * Unlike [templateId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("templateId")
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

                /** Returns a mutable builder for constructing an instance of [SentDmServicesCommonEntitiesMessageFlowResponse]. */
                @JvmStatic
                fun builder() = Builder()
            }

            /** A builder for [SentDmServicesCommonEntitiesMessageFlowResponse]. */
            class Builder internal constructor() {

                private var answers: JsonValue = JsonMissing.of()
                private var flowId: JsonField<String> = JsonMissing.of()
                private var inReplyTo: JsonField<String> = JsonMissing.of()
                private var templateId: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(sentDmServicesCommonEntitiesMessageFlowResponse: SentDmServicesCommonEntitiesMessageFlowResponse) =
                    apply {
                        answers = sentDmServicesCommonEntitiesMessageFlowResponse.answers
                        flowId = sentDmServicesCommonEntitiesMessageFlowResponse.flowId
                        inReplyTo = sentDmServicesCommonEntitiesMessageFlowResponse.inReplyTo
                        templateId = sentDmServicesCommonEntitiesMessageFlowResponse.templateId
                        additionalProperties = sentDmServicesCommonEntitiesMessageFlowResponse.additionalProperties.toMutableMap()
                    }

                fun answers(answers: JsonValue) =
                    apply {
                        this.answers = answers
                    }

                /** The Flow the message's button opened, as the message recorded it. */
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

                /** The message whose Flow was submitted; null when the reply names none this customer sent. */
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

                /** The template that message was sent from. */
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
                 * Returns an immutable instance of [SentDmServicesCommonEntitiesMessageFlowResponse].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): SentDmServicesCommonEntitiesMessageFlowResponse =
                    SentDmServicesCommonEntitiesMessageFlowResponse(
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
            fun validate(): SentDmServicesCommonEntitiesMessageFlowResponse =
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

              return other is SentDmServicesCommonEntitiesMessageFlowResponse && answers == other.answers && flowId == other.flowId && inReplyTo == other.inReplyTo && templateId == other.templateId && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(answers, flowId, inReplyTo, templateId, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "SentDmServicesCommonEntitiesMessageFlowResponse{answers=$answers, flowId=$flowId, inReplyTo=$inReplyTo, templateId=$templateId, additionalProperties=$additionalProperties}"
        }
    }

    /**
     * The asset delivered on a media header, when the template has one.
     *
     * Deliberately a separate field rather than part of Header: that is rendered
     * *text* which RcsChannelOrchestrator prepends as a line of the body, so putting a URL
     * there would leak a raw link into RCS and SMS transcripts. Keeping the asset out of the text
     * means display surfaces can show the image while every text path stays clean.
     */
    @JsonDeserialize(using = HeaderMedia.Deserializer::class)
    @JsonSerialize(using = HeaderMedia.Serializer::class)
    class HeaderMedia private constructor(
        private val message: MessageHeaderMedia? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /** The media asset that rode a message's header, recorded as sent. */
        fun message(): Optional<MessageHeaderMedia> = Optional.ofNullable(message)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isMessage(): Boolean = message != null

        fun isJsonValue(): Boolean = jsonValue != null

        /** The media asset that rode a message's header, recorded as sent. */
        fun asMessage(): MessageHeaderMedia = message.getOrThrow("message")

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
         * Optional<String> result = headerMedia.accept(new HeaderMedia.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitMessage(MessageHeaderMedia message) {
         *         return Optional.of(message.toString());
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
                message != null -> visitor.visitMessage(message)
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
        fun validate(): HeaderMedia =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitMessage(message: MessageHeaderMedia) {
                      message.validate()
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
                override fun visitMessage(message: MessageHeaderMedia) = message.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is HeaderMedia && message == other.message && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(message, jsonValue)

        override fun toString(): String =
            when {
                message != null -> "HeaderMedia{message=$message}"
                jsonValue != null -> "HeaderMedia{jsonValue=$jsonValue}"
                _json != null -> "HeaderMedia{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid HeaderMedia")
            }

        companion object {

            /** The media asset that rode a message's header, recorded as sent. */
            @JvmStatic
            fun ofMessage(message: MessageHeaderMedia) = HeaderMedia(message = message)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = HeaderMedia(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [HeaderMedia] to a value of type [T]. */
        interface Visitor<out T> {

            /** The media asset that rode a message's header, recorded as sent. */
            fun visitMessage(message: MessageHeaderMedia): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [HeaderMedia] to a value of type [T].
             *
             * An instance of [HeaderMedia] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown HeaderMedia: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<HeaderMedia>(HeaderMedia::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): HeaderMedia {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<MessageHeaderMedia>())
                          ?.let {
                              HeaderMedia(message = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              HeaderMedia(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> HeaderMedia(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<HeaderMedia>(HeaderMedia::class) {

            override fun serialize(value: HeaderMedia, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.message != null -> generator.writeObject(value.message)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid HeaderMedia")
              }
            }
        }
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is MessageBody && buttons == other.buttons && cardCount == other.cardCount && cardMedia == other.cardMedia && content == other.content && flowResponse == other.flowResponse && footer == other.footer && header == other.header && headerMedia == other.headerMedia && media == other.media && subject == other.subject && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(buttons, cardCount, cardMedia, content, flowResponse, footer, header, headerMedia, media, subject, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "MessageBody{buttons=$buttons, cardCount=$cardCount, cardMedia=$cardMedia, content=$content, flowResponse=$flowResponse, footer=$footer, header=$header, headerMedia=$headerMedia, media=$media, subject=$subject, additionalProperties=$additionalProperties}"
}
