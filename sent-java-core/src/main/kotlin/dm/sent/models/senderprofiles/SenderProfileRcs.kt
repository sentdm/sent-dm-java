// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.senderprofiles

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
import dm.sent.core.Enum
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
import dm.sent.models.channels.rcs.RcsAddress
import dm.sent.models.senderprofiles.SenderProfileRcs
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Asks for an RCS agent of the profile's own, optionally with the full order form inline.
 *
 * Two modes, distinguished by whether any field is populated:
 * "rcs": {} — intent only. Records that the profile wants its own agent; the order form is
 * submitted separately through POST /v3/channels/rcs once the fields are ready.
 * "rcs": { ...fields... } — full form. All required fields must be present; the agent is
 * created alongside the profile in one call. Omitting opt_in_screenshot_url is allowed.
 */
@JsonDeserialize(using = SenderProfileRcs.Deserializer::class)
@JsonSerialize(using = SenderProfileRcs.Serializer::class)
class SenderProfileRcs private constructor(
    private val unionMember0: UnionMember0? = null,
    private val unionMember1: UnionMember1? = null,
    private val _json: JsonValue? = null,

) {

    fun unionMember0(): Optional<UnionMember0> = Optional.ofNullable(unionMember0)

    fun unionMember1(): Optional<UnionMember1> = Optional.ofNullable(unionMember1)

    fun isUnionMember0(): Boolean = unionMember0 != null

    fun isUnionMember1(): Boolean = unionMember1 != null

    fun asUnionMember0(): UnionMember0 = unionMember0.getOrThrow("unionMember0")

    fun asUnionMember1(): UnionMember1 = unionMember1.getOrThrow("unionMember1")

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
     * Optional<String> result = senderProfileRcs.accept(new SenderProfileRcs.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitUnionMember0(UnionMember0 unionMember0) {
     *         return Optional.of(unionMember0.toString());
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
            unionMember0 != null -> visitor.visitUnionMember0(unionMember0)
            unionMember1 != null -> visitor.visitUnionMember1(unionMember1)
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
    fun validate(): SenderProfileRcs =
        apply {
            if (validated) {
              return@apply
            }

            accept(object : Visitor<Unit> {
                override fun visitUnionMember0(unionMember0: UnionMember0) {
                  unionMember0.validate()
                }

                override fun visitUnionMember1(unionMember1: UnionMember1) {
                  unionMember1.validate()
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
            override fun visitUnionMember0(unionMember0: UnionMember0) = unionMember0.validity()

            override fun visitUnionMember1(unionMember1: UnionMember1) = unionMember1.validity()

            override fun unknown(json: JsonValue?) = 0
        })

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is SenderProfileRcs && unionMember0 == other.unionMember0 && unionMember1 == other.unionMember1
    }

    override fun hashCode(): Int = Objects.hash(unionMember0, unionMember1)

    override fun toString(): String =
        when {
            unionMember0 != null -> "SenderProfileRcs{unionMember0=$unionMember0}"
            unionMember1 != null -> "SenderProfileRcs{unionMember1=$unionMember1}"
            _json != null -> "SenderProfileRcs{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid SenderProfileRcs")
        }

    companion object {

        @JvmStatic
        fun ofUnionMember0(unionMember0: UnionMember0) = SenderProfileRcs(unionMember0 = unionMember0)

        @JvmStatic
        fun ofUnionMember1(unionMember1: UnionMember1) = SenderProfileRcs(unionMember1 = unionMember1)
    }

    /** An interface that defines how to map each variant of [SenderProfileRcs] to a value of type [T]. */
    interface Visitor<out T> {

        fun visitUnionMember0(unionMember0: UnionMember0): T

        fun visitUnionMember1(unionMember1: UnionMember1): T

        /**
         * Maps an unknown variant of [SenderProfileRcs] to a value of type [T].
         *
         * An instance of [SenderProfileRcs] can contain an unknown variant if it was deserialized from data
         * that doesn't match any known variant. For example, if the SDK is on an older version than the
         * API, then the API may respond with new variants that the SDK is unaware of.
         *
         * @throws SentInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
          throw SentInvalidDataException("Unknown SenderProfileRcs: $json")
        }
    }

    internal class Deserializer : BaseDeserializer<SenderProfileRcs>(SenderProfileRcs::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): SenderProfileRcs {
          val json = JsonValue.fromJsonNode(node)

          val bestMatches = sequenceOf(
                  tryDeserialize(node, jacksonTypeRef<UnionMember0>())
                      ?.let {
                          SenderProfileRcs(unionMember0 = it, _json = json)
                      },
                  tryDeserialize(node, jacksonTypeRef<UnionMember1>())
                      ?.let {
                          SenderProfileRcs(unionMember1 = it, _json = json)
                      }
              )
              .filterNotNull()
              .allMaxBy { it.validity() }
              .toList()
          return when (bestMatches.size) {
              // This can happen if what we're deserializing is completely incompatible with all the possible variants (e.g. deserializing from boolean).
              0 -> SenderProfileRcs(_json = json)
              1 -> bestMatches.single()
              // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
              else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
          }
        }
    }

    internal class Serializer : BaseSerializer<SenderProfileRcs>(SenderProfileRcs::class) {

        override fun serialize(value: SenderProfileRcs, generator: JsonGenerator, provider: SerializerProvider) {
          when {
              value.unionMember0 != null -> generator.writeObject(value.unionMember0)
              value.unionMember1 != null -> generator.writeObject(value.unionMember1)
              value._json != null -> generator.writeObject(value._json)
              else -> throw IllegalStateException("Invalid SenderProfileRcs")
          }
        }
    }

    class UnionMember0 @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val agentUseCase: JsonField<AgentUseCase>,
        private val bannerUrl: JsonField<String>,
        private val billingCategory: JsonField<BillingCategory>,
        private val brandColor: JsonField<String>,
        private val brandEmail: JsonField<String>,
        private val brandName: JsonField<String>,
        private val brandPhoneNumber: JsonField<String>,
        private val briefCompanyDescription: JsonField<String>,
        private val companyEin: JsonField<String>,
        private val contactNameAndTitle: JsonField<String>,
        private val customerSupportEmail: JsonField<String>,
        private val customerSupportPhoneNumber: JsonField<String>,
        private val description: JsonField<String>,
        private val displayName: JsonField<String>,
        private val entityType: JsonField<String>,
        private val helpMessage: JsonField<String>,
        private val hostingRegion: JsonField<HostingRegion>,
        private val logoUrl: JsonField<String>,
        private val officialAddress: JsonField<RcsAddress>,
        private val optInProcessDescription: JsonField<String>,
        private val optInScreenshotUrl: JsonField<String>,
        private val privacyPolicyUrl: JsonField<String>,
        private val sampleMessages: JsonField<List<String>>,
        private val startMessage: JsonField<String>,
        private val stopMessage: JsonField<String>,
        private val termsAndConditionsUrl: JsonField<String>,
        private val websiteUrl: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("agent_use_case") @ExcludeMissing agentUseCase: JsonField<AgentUseCase> = JsonMissing.of(),
            @JsonProperty("banner_url") @ExcludeMissing bannerUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("billing_category") @ExcludeMissing billingCategory: JsonField<BillingCategory> = JsonMissing.of(),
            @JsonProperty("brand_color") @ExcludeMissing brandColor: JsonField<String> = JsonMissing.of(),
            @JsonProperty("brand_email") @ExcludeMissing brandEmail: JsonField<String> = JsonMissing.of(),
            @JsonProperty("brand_name") @ExcludeMissing brandName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("brand_phone_number") @ExcludeMissing brandPhoneNumber: JsonField<String> = JsonMissing.of(),
            @JsonProperty("brief_company_description") @ExcludeMissing briefCompanyDescription: JsonField<String> = JsonMissing.of(),
            @JsonProperty("company_ein") @ExcludeMissing companyEin: JsonField<String> = JsonMissing.of(),
            @JsonProperty("contact_name_and_title") @ExcludeMissing contactNameAndTitle: JsonField<String> = JsonMissing.of(),
            @JsonProperty("customer_support_email") @ExcludeMissing customerSupportEmail: JsonField<String> = JsonMissing.of(),
            @JsonProperty("customer_support_phone_number") @ExcludeMissing customerSupportPhoneNumber: JsonField<String> = JsonMissing.of(),
            @JsonProperty("description") @ExcludeMissing description: JsonField<String> = JsonMissing.of(),
            @JsonProperty("display_name") @ExcludeMissing displayName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("entity_type") @ExcludeMissing entityType: JsonField<String> = JsonMissing.of(),
            @JsonProperty("help_message") @ExcludeMissing helpMessage: JsonField<String> = JsonMissing.of(),
            @JsonProperty("hosting_region") @ExcludeMissing hostingRegion: JsonField<HostingRegion> = JsonMissing.of(),
            @JsonProperty("logo_url") @ExcludeMissing logoUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("official_address") @ExcludeMissing officialAddress: JsonField<RcsAddress> = JsonMissing.of(),
            @JsonProperty("opt_in_process_description") @ExcludeMissing optInProcessDescription: JsonField<String> = JsonMissing.of(),
            @JsonProperty("opt_in_screenshot_url") @ExcludeMissing optInScreenshotUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("privacy_policy_url") @ExcludeMissing privacyPolicyUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("sample_messages") @ExcludeMissing sampleMessages: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("start_message") @ExcludeMissing startMessage: JsonField<String> = JsonMissing.of(),
            @JsonProperty("stop_message") @ExcludeMissing stopMessage: JsonField<String> = JsonMissing.of(),
            @JsonProperty("terms_and_conditions_url") @ExcludeMissing termsAndConditionsUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("website_url") @ExcludeMissing websiteUrl: JsonField<String> = JsonMissing.of()
        ) : this(
          agentUseCase,
          bannerUrl,
          billingCategory,
          brandColor,
          brandEmail,
          brandName,
          brandPhoneNumber,
          briefCompanyDescription,
          companyEin,
          contactNameAndTitle,
          customerSupportEmail,
          customerSupportPhoneNumber,
          description,
          displayName,
          entityType,
          helpMessage,
          hostingRegion,
          logoUrl,
          officialAddress,
          optInProcessDescription,
          optInScreenshotUrl,
          privacyPolicyUrl,
          sampleMessages,
          startMessage,
          stopMessage,
          termsAndConditionsUrl,
          websiteUrl,
          mutableMapOf(),
        )

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun agentUseCase(): Optional<AgentUseCase> = agentUseCase.getOptional("agent_use_case")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun bannerUrl(): Optional<String> = bannerUrl.getOptional("banner_url")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun billingCategory(): Optional<BillingCategory> = billingCategory.getOptional("billing_category")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun brandColor(): Optional<String> = brandColor.getOptional("brand_color")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun brandEmail(): Optional<String> = brandEmail.getOptional("brand_email")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun brandName(): Optional<String> = brandName.getOptional("brand_name")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun brandPhoneNumber(): Optional<String> = brandPhoneNumber.getOptional("brand_phone_number")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun briefCompanyDescription(): Optional<String> = briefCompanyDescription.getOptional("brief_company_description")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun companyEin(): Optional<String> = companyEin.getOptional("company_ein")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun contactNameAndTitle(): Optional<String> = contactNameAndTitle.getOptional("contact_name_and_title")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun customerSupportEmail(): Optional<String> = customerSupportEmail.getOptional("customer_support_email")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun customerSupportPhoneNumber(): Optional<String> = customerSupportPhoneNumber.getOptional("customer_support_phone_number")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun description(): Optional<String> = description.getOptional("description")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun displayName(): Optional<String> = displayName.getOptional("display_name")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun entityType(): Optional<String> = entityType.getOptional("entity_type")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun helpMessage(): Optional<String> = helpMessage.getOptional("help_message")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun hostingRegion(): Optional<HostingRegion> = hostingRegion.getOptional("hosting_region")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun logoUrl(): Optional<String> = logoUrl.getOptional("logo_url")

        /**
         * The registered address of the company behind the agent.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun officialAddress(): Optional<RcsAddress> = officialAddress.getOptional("official_address")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun optInProcessDescription(): Optional<String> = optInProcessDescription.getOptional("opt_in_process_description")

        /**
         * Optional — uploaded separately and its URL may not be known at submission time.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun optInScreenshotUrl(): Optional<String> = optInScreenshotUrl.getOptional("opt_in_screenshot_url")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun privacyPolicyUrl(): Optional<String> = privacyPolicyUrl.getOptional("privacy_policy_url")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun sampleMessages(): Optional<List<String>> = sampleMessages.getOptional("sample_messages")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun startMessage(): Optional<String> = startMessage.getOptional("start_message")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun stopMessage(): Optional<String> = stopMessage.getOptional("stop_message")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun termsAndConditionsUrl(): Optional<String> = termsAndConditionsUrl.getOptional("terms_and_conditions_url")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun websiteUrl(): Optional<String> = websiteUrl.getOptional("website_url")

        /**
         * Returns the raw JSON value of [agentUseCase].
         *
         * Unlike [agentUseCase], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("agent_use_case")
        @ExcludeMissing
        fun _agentUseCase(): JsonField<AgentUseCase> = agentUseCase

        /**
         * Returns the raw JSON value of [bannerUrl].
         *
         * Unlike [bannerUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("banner_url")
        @ExcludeMissing
        fun _bannerUrl(): JsonField<String> = bannerUrl

        /**
         * Returns the raw JSON value of [billingCategory].
         *
         * Unlike [billingCategory], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("billing_category")
        @ExcludeMissing
        fun _billingCategory(): JsonField<BillingCategory> = billingCategory

        /**
         * Returns the raw JSON value of [brandColor].
         *
         * Unlike [brandColor], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("brand_color")
        @ExcludeMissing
        fun _brandColor(): JsonField<String> = brandColor

        /**
         * Returns the raw JSON value of [brandEmail].
         *
         * Unlike [brandEmail], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("brand_email")
        @ExcludeMissing
        fun _brandEmail(): JsonField<String> = brandEmail

        /**
         * Returns the raw JSON value of [brandName].
         *
         * Unlike [brandName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("brand_name")
        @ExcludeMissing
        fun _brandName(): JsonField<String> = brandName

        /**
         * Returns the raw JSON value of [brandPhoneNumber].
         *
         * Unlike [brandPhoneNumber], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("brand_phone_number")
        @ExcludeMissing
        fun _brandPhoneNumber(): JsonField<String> = brandPhoneNumber

        /**
         * Returns the raw JSON value of [briefCompanyDescription].
         *
         * Unlike [briefCompanyDescription], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("brief_company_description")
        @ExcludeMissing
        fun _briefCompanyDescription(): JsonField<String> = briefCompanyDescription

        /**
         * Returns the raw JSON value of [companyEin].
         *
         * Unlike [companyEin], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("company_ein")
        @ExcludeMissing
        fun _companyEin(): JsonField<String> = companyEin

        /**
         * Returns the raw JSON value of [contactNameAndTitle].
         *
         * Unlike [contactNameAndTitle], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("contact_name_and_title")
        @ExcludeMissing
        fun _contactNameAndTitle(): JsonField<String> = contactNameAndTitle

        /**
         * Returns the raw JSON value of [customerSupportEmail].
         *
         * Unlike [customerSupportEmail], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("customer_support_email")
        @ExcludeMissing
        fun _customerSupportEmail(): JsonField<String> = customerSupportEmail

        /**
         * Returns the raw JSON value of [customerSupportPhoneNumber].
         *
         * Unlike [customerSupportPhoneNumber], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("customer_support_phone_number")
        @ExcludeMissing
        fun _customerSupportPhoneNumber(): JsonField<String> = customerSupportPhoneNumber

        /**
         * Returns the raw JSON value of [description].
         *
         * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("description")
        @ExcludeMissing
        fun _description(): JsonField<String> = description

        /**
         * Returns the raw JSON value of [displayName].
         *
         * Unlike [displayName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("display_name")
        @ExcludeMissing
        fun _displayName(): JsonField<String> = displayName

        /**
         * Returns the raw JSON value of [entityType].
         *
         * Unlike [entityType], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("entity_type")
        @ExcludeMissing
        fun _entityType(): JsonField<String> = entityType

        /**
         * Returns the raw JSON value of [helpMessage].
         *
         * Unlike [helpMessage], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("help_message")
        @ExcludeMissing
        fun _helpMessage(): JsonField<String> = helpMessage

        /**
         * Returns the raw JSON value of [hostingRegion].
         *
         * Unlike [hostingRegion], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("hosting_region")
        @ExcludeMissing
        fun _hostingRegion(): JsonField<HostingRegion> = hostingRegion

        /**
         * Returns the raw JSON value of [logoUrl].
         *
         * Unlike [logoUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("logo_url")
        @ExcludeMissing
        fun _logoUrl(): JsonField<String> = logoUrl

        /**
         * Returns the raw JSON value of [officialAddress].
         *
         * Unlike [officialAddress], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("official_address")
        @ExcludeMissing
        fun _officialAddress(): JsonField<RcsAddress> = officialAddress

        /**
         * Returns the raw JSON value of [optInProcessDescription].
         *
         * Unlike [optInProcessDescription], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("opt_in_process_description")
        @ExcludeMissing
        fun _optInProcessDescription(): JsonField<String> = optInProcessDescription

        /**
         * Returns the raw JSON value of [optInScreenshotUrl].
         *
         * Unlike [optInScreenshotUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("opt_in_screenshot_url")
        @ExcludeMissing
        fun _optInScreenshotUrl(): JsonField<String> = optInScreenshotUrl

        /**
         * Returns the raw JSON value of [privacyPolicyUrl].
         *
         * Unlike [privacyPolicyUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("privacy_policy_url")
        @ExcludeMissing
        fun _privacyPolicyUrl(): JsonField<String> = privacyPolicyUrl

        /**
         * Returns the raw JSON value of [sampleMessages].
         *
         * Unlike [sampleMessages], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("sample_messages")
        @ExcludeMissing
        fun _sampleMessages(): JsonField<List<String>> = sampleMessages

        /**
         * Returns the raw JSON value of [startMessage].
         *
         * Unlike [startMessage], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("start_message")
        @ExcludeMissing
        fun _startMessage(): JsonField<String> = startMessage

        /**
         * Returns the raw JSON value of [stopMessage].
         *
         * Unlike [stopMessage], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("stop_message")
        @ExcludeMissing
        fun _stopMessage(): JsonField<String> = stopMessage

        /**
         * Returns the raw JSON value of [termsAndConditionsUrl].
         *
         * Unlike [termsAndConditionsUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("terms_and_conditions_url")
        @ExcludeMissing
        fun _termsAndConditionsUrl(): JsonField<String> = termsAndConditionsUrl

        /**
         * Returns the raw JSON value of [websiteUrl].
         *
         * Unlike [websiteUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("website_url")
        @ExcludeMissing
        fun _websiteUrl(): JsonField<String> = websiteUrl

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
          additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [UnionMember0]. */
            @JvmStatic
            fun builder() = Builder()
        }

        /** A builder for [UnionMember0]. */
        class Builder internal constructor() {

            private var agentUseCase: JsonField<AgentUseCase> = JsonMissing.of()
            private var bannerUrl: JsonField<String> = JsonMissing.of()
            private var billingCategory: JsonField<BillingCategory> = JsonMissing.of()
            private var brandColor: JsonField<String> = JsonMissing.of()
            private var brandEmail: JsonField<String> = JsonMissing.of()
            private var brandName: JsonField<String> = JsonMissing.of()
            private var brandPhoneNumber: JsonField<String> = JsonMissing.of()
            private var briefCompanyDescription: JsonField<String> = JsonMissing.of()
            private var companyEin: JsonField<String> = JsonMissing.of()
            private var contactNameAndTitle: JsonField<String> = JsonMissing.of()
            private var customerSupportEmail: JsonField<String> = JsonMissing.of()
            private var customerSupportPhoneNumber: JsonField<String> = JsonMissing.of()
            private var description: JsonField<String> = JsonMissing.of()
            private var displayName: JsonField<String> = JsonMissing.of()
            private var entityType: JsonField<String> = JsonMissing.of()
            private var helpMessage: JsonField<String> = JsonMissing.of()
            private var hostingRegion: JsonField<HostingRegion> = JsonMissing.of()
            private var logoUrl: JsonField<String> = JsonMissing.of()
            private var officialAddress: JsonField<RcsAddress> = JsonMissing.of()
            private var optInProcessDescription: JsonField<String> = JsonMissing.of()
            private var optInScreenshotUrl: JsonField<String> = JsonMissing.of()
            private var privacyPolicyUrl: JsonField<String> = JsonMissing.of()
            private var sampleMessages: JsonField<MutableList<String>>? = null
            private var startMessage: JsonField<String> = JsonMissing.of()
            private var stopMessage: JsonField<String> = JsonMissing.of()
            private var termsAndConditionsUrl: JsonField<String> = JsonMissing.of()
            private var websiteUrl: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(unionMember0: UnionMember0) =
                apply {
                    agentUseCase = unionMember0.agentUseCase
                    bannerUrl = unionMember0.bannerUrl
                    billingCategory = unionMember0.billingCategory
                    brandColor = unionMember0.brandColor
                    brandEmail = unionMember0.brandEmail
                    brandName = unionMember0.brandName
                    brandPhoneNumber = unionMember0.brandPhoneNumber
                    briefCompanyDescription = unionMember0.briefCompanyDescription
                    companyEin = unionMember0.companyEin
                    contactNameAndTitle = unionMember0.contactNameAndTitle
                    customerSupportEmail = unionMember0.customerSupportEmail
                    customerSupportPhoneNumber = unionMember0.customerSupportPhoneNumber
                    description = unionMember0.description
                    displayName = unionMember0.displayName
                    entityType = unionMember0.entityType
                    helpMessage = unionMember0.helpMessage
                    hostingRegion = unionMember0.hostingRegion
                    logoUrl = unionMember0.logoUrl
                    officialAddress = unionMember0.officialAddress
                    optInProcessDescription = unionMember0.optInProcessDescription
                    optInScreenshotUrl = unionMember0.optInScreenshotUrl
                    privacyPolicyUrl = unionMember0.privacyPolicyUrl
                    sampleMessages = unionMember0.sampleMessages.map { it.toMutableList() }
                    startMessage = unionMember0.startMessage
                    stopMessage = unionMember0.stopMessage
                    termsAndConditionsUrl = unionMember0.termsAndConditionsUrl
                    websiteUrl = unionMember0.websiteUrl
                    additionalProperties = unionMember0.additionalProperties.toMutableMap()
                }

            fun agentUseCase(agentUseCase: AgentUseCase) = agentUseCase(JsonField.of(agentUseCase))

            /**
             * Sets [Builder.agentUseCase] to an arbitrary JSON value.
             *
             * You should usually call [Builder.agentUseCase] with a well-typed [AgentUseCase] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun agentUseCase(agentUseCase: JsonField<AgentUseCase>) =
                apply {
                    this.agentUseCase = agentUseCase
                }

            fun bannerUrl(bannerUrl: String) = bannerUrl(JsonField.of(bannerUrl))

            /**
             * Sets [Builder.bannerUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.bannerUrl] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun bannerUrl(bannerUrl: JsonField<String>) =
                apply {
                    this.bannerUrl = bannerUrl
                }

            fun billingCategory(billingCategory: BillingCategory?) = billingCategory(JsonField.ofNullable(billingCategory))

            /** Alias for calling [Builder.billingCategory] with `billingCategory.orElse(null)`. */
            fun billingCategory(billingCategory: Optional<BillingCategory>) = billingCategory(billingCategory.getOrNull())

            /**
             * Sets [Builder.billingCategory] to an arbitrary JSON value.
             *
             * You should usually call [Builder.billingCategory] with a well-typed [BillingCategory] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun billingCategory(billingCategory: JsonField<BillingCategory>) =
                apply {
                    this.billingCategory = billingCategory
                }

            fun brandColor(brandColor: String) = brandColor(JsonField.of(brandColor))

            /**
             * Sets [Builder.brandColor] to an arbitrary JSON value.
             *
             * You should usually call [Builder.brandColor] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun brandColor(brandColor: JsonField<String>) =
                apply {
                    this.brandColor = brandColor
                }

            fun brandEmail(brandEmail: String) = brandEmail(JsonField.of(brandEmail))

            /**
             * Sets [Builder.brandEmail] to an arbitrary JSON value.
             *
             * You should usually call [Builder.brandEmail] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun brandEmail(brandEmail: JsonField<String>) =
                apply {
                    this.brandEmail = brandEmail
                }

            fun brandName(brandName: String) = brandName(JsonField.of(brandName))

            /**
             * Sets [Builder.brandName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.brandName] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun brandName(brandName: JsonField<String>) =
                apply {
                    this.brandName = brandName
                }

            fun brandPhoneNumber(brandPhoneNumber: String) = brandPhoneNumber(JsonField.of(brandPhoneNumber))

            /**
             * Sets [Builder.brandPhoneNumber] to an arbitrary JSON value.
             *
             * You should usually call [Builder.brandPhoneNumber] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun brandPhoneNumber(brandPhoneNumber: JsonField<String>) =
                apply {
                    this.brandPhoneNumber = brandPhoneNumber
                }

            fun briefCompanyDescription(briefCompanyDescription: String) = briefCompanyDescription(JsonField.of(briefCompanyDescription))

            /**
             * Sets [Builder.briefCompanyDescription] to an arbitrary JSON value.
             *
             * You should usually call [Builder.briefCompanyDescription] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun briefCompanyDescription(briefCompanyDescription: JsonField<String>) =
                apply {
                    this.briefCompanyDescription = briefCompanyDescription
                }

            fun companyEin(companyEin: String) = companyEin(JsonField.of(companyEin))

            /**
             * Sets [Builder.companyEin] to an arbitrary JSON value.
             *
             * You should usually call [Builder.companyEin] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun companyEin(companyEin: JsonField<String>) =
                apply {
                    this.companyEin = companyEin
                }

            fun contactNameAndTitle(contactNameAndTitle: String) = contactNameAndTitle(JsonField.of(contactNameAndTitle))

            /**
             * Sets [Builder.contactNameAndTitle] to an arbitrary JSON value.
             *
             * You should usually call [Builder.contactNameAndTitle] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun contactNameAndTitle(contactNameAndTitle: JsonField<String>) =
                apply {
                    this.contactNameAndTitle = contactNameAndTitle
                }

            fun customerSupportEmail(customerSupportEmail: String) = customerSupportEmail(JsonField.of(customerSupportEmail))

            /**
             * Sets [Builder.customerSupportEmail] to an arbitrary JSON value.
             *
             * You should usually call [Builder.customerSupportEmail] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun customerSupportEmail(customerSupportEmail: JsonField<String>) =
                apply {
                    this.customerSupportEmail = customerSupportEmail
                }

            fun customerSupportPhoneNumber(customerSupportPhoneNumber: String) = customerSupportPhoneNumber(JsonField.of(customerSupportPhoneNumber))

            /**
             * Sets [Builder.customerSupportPhoneNumber] to an arbitrary JSON value.
             *
             * You should usually call [Builder.customerSupportPhoneNumber] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun customerSupportPhoneNumber(customerSupportPhoneNumber: JsonField<String>) =
                apply {
                    this.customerSupportPhoneNumber = customerSupportPhoneNumber
                }

            fun description(description: String) = description(JsonField.of(description))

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

            fun displayName(displayName: String) = displayName(JsonField.of(displayName))

            /**
             * Sets [Builder.displayName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.displayName] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun displayName(displayName: JsonField<String>) =
                apply {
                    this.displayName = displayName
                }

            fun entityType(entityType: String) = entityType(JsonField.of(entityType))

            /**
             * Sets [Builder.entityType] to an arbitrary JSON value.
             *
             * You should usually call [Builder.entityType] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun entityType(entityType: JsonField<String>) =
                apply {
                    this.entityType = entityType
                }

            fun helpMessage(helpMessage: String) = helpMessage(JsonField.of(helpMessage))

            /**
             * Sets [Builder.helpMessage] to an arbitrary JSON value.
             *
             * You should usually call [Builder.helpMessage] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun helpMessage(helpMessage: JsonField<String>) =
                apply {
                    this.helpMessage = helpMessage
                }

            fun hostingRegion(hostingRegion: HostingRegion?) = hostingRegion(JsonField.ofNullable(hostingRegion))

            /** Alias for calling [Builder.hostingRegion] with `hostingRegion.orElse(null)`. */
            fun hostingRegion(hostingRegion: Optional<HostingRegion>) = hostingRegion(hostingRegion.getOrNull())

            /**
             * Sets [Builder.hostingRegion] to an arbitrary JSON value.
             *
             * You should usually call [Builder.hostingRegion] with a well-typed [HostingRegion] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun hostingRegion(hostingRegion: JsonField<HostingRegion>) =
                apply {
                    this.hostingRegion = hostingRegion
                }

            fun logoUrl(logoUrl: String) = logoUrl(JsonField.of(logoUrl))

            /**
             * Sets [Builder.logoUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.logoUrl] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun logoUrl(logoUrl: JsonField<String>) =
                apply {
                    this.logoUrl = logoUrl
                }

            /** The registered address of the company behind the agent. */
            fun officialAddress(officialAddress: RcsAddress) = officialAddress(JsonField.of(officialAddress))

            /**
             * Sets [Builder.officialAddress] to an arbitrary JSON value.
             *
             * You should usually call [Builder.officialAddress] with a well-typed [RcsAddress] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun officialAddress(officialAddress: JsonField<RcsAddress>) =
                apply {
                    this.officialAddress = officialAddress
                }

            fun optInProcessDescription(optInProcessDescription: String) = optInProcessDescription(JsonField.of(optInProcessDescription))

            /**
             * Sets [Builder.optInProcessDescription] to an arbitrary JSON value.
             *
             * You should usually call [Builder.optInProcessDescription] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun optInProcessDescription(optInProcessDescription: JsonField<String>) =
                apply {
                    this.optInProcessDescription = optInProcessDescription
                }

            /** Optional — uploaded separately and its URL may not be known at submission time. */
            fun optInScreenshotUrl(optInScreenshotUrl: String?) = optInScreenshotUrl(JsonField.ofNullable(optInScreenshotUrl))

            /** Alias for calling [Builder.optInScreenshotUrl] with `optInScreenshotUrl.orElse(null)`. */
            fun optInScreenshotUrl(optInScreenshotUrl: Optional<String>) = optInScreenshotUrl(optInScreenshotUrl.getOrNull())

            /**
             * Sets [Builder.optInScreenshotUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.optInScreenshotUrl] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun optInScreenshotUrl(optInScreenshotUrl: JsonField<String>) =
                apply {
                    this.optInScreenshotUrl = optInScreenshotUrl
                }

            fun privacyPolicyUrl(privacyPolicyUrl: String) = privacyPolicyUrl(JsonField.of(privacyPolicyUrl))

            /**
             * Sets [Builder.privacyPolicyUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.privacyPolicyUrl] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun privacyPolicyUrl(privacyPolicyUrl: JsonField<String>) =
                apply {
                    this.privacyPolicyUrl = privacyPolicyUrl
                }

            fun sampleMessages(sampleMessages: List<String>) = sampleMessages(JsonField.of(sampleMessages))

            /**
             * Sets [Builder.sampleMessages] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sampleMessages] with a well-typed `List<String>` value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sampleMessages(sampleMessages: JsonField<List<String>>) =
                apply {
                    this.sampleMessages = sampleMessages.map { it.toMutableList() }
                }

            /**
             * Adds a single [String] to [sampleMessages].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addSampleMessage(sampleMessage: String) =
                apply {
                    sampleMessages = (sampleMessages ?: JsonField.of(mutableListOf())).also {
                        checkKnown("sampleMessages", it).add(sampleMessage)
                    }
                }

            fun startMessage(startMessage: String) = startMessage(JsonField.of(startMessage))

            /**
             * Sets [Builder.startMessage] to an arbitrary JSON value.
             *
             * You should usually call [Builder.startMessage] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun startMessage(startMessage: JsonField<String>) =
                apply {
                    this.startMessage = startMessage
                }

            fun stopMessage(stopMessage: String) = stopMessage(JsonField.of(stopMessage))

            /**
             * Sets [Builder.stopMessage] to an arbitrary JSON value.
             *
             * You should usually call [Builder.stopMessage] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun stopMessage(stopMessage: JsonField<String>) =
                apply {
                    this.stopMessage = stopMessage
                }

            fun termsAndConditionsUrl(termsAndConditionsUrl: String) = termsAndConditionsUrl(JsonField.of(termsAndConditionsUrl))

            /**
             * Sets [Builder.termsAndConditionsUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.termsAndConditionsUrl] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun termsAndConditionsUrl(termsAndConditionsUrl: JsonField<String>) =
                apply {
                    this.termsAndConditionsUrl = termsAndConditionsUrl
                }

            fun websiteUrl(websiteUrl: String) = websiteUrl(JsonField.of(websiteUrl))

            /**
             * Sets [Builder.websiteUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.websiteUrl] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun websiteUrl(websiteUrl: JsonField<String>) =
                apply {
                    this.websiteUrl = websiteUrl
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
             * Returns an immutable instance of [UnionMember0].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): UnionMember0 =
                UnionMember0(
                  agentUseCase,
                  bannerUrl,
                  billingCategory,
                  brandColor,
                  brandEmail,
                  brandName,
                  brandPhoneNumber,
                  briefCompanyDescription,
                  companyEin,
                  contactNameAndTitle,
                  customerSupportEmail,
                  customerSupportPhoneNumber,
                  description,
                  displayName,
                  entityType,
                  helpMessage,
                  hostingRegion,
                  logoUrl,
                  officialAddress,
                  optInProcessDescription,
                  optInScreenshotUrl,
                  privacyPolicyUrl,
                  (sampleMessages?: JsonMissing.of()).map { it.toImmutable() },
                  startMessage,
                  stopMessage,
                  termsAndConditionsUrl,
                  websiteUrl,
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
        fun validate(): UnionMember0 =
            apply {
                if (validated) {
                  return@apply
                }

                agentUseCase().ifPresent { it.validate() }
                bannerUrl()
                billingCategory().ifPresent { it.validate() }
                brandColor()
                brandEmail()
                brandName()
                brandPhoneNumber()
                briefCompanyDescription()
                companyEin()
                contactNameAndTitle()
                customerSupportEmail()
                customerSupportPhoneNumber()
                description()
                displayName()
                entityType()
                helpMessage()
                hostingRegion().ifPresent { it.validate() }
                logoUrl()
                officialAddress().ifPresent { it.validate() }
                optInProcessDescription()
                optInScreenshotUrl()
                privacyPolicyUrl()
                sampleMessages()
                startMessage()
                stopMessage()
                termsAndConditionsUrl()
                websiteUrl()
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
        internal fun validity(): Int = (agentUseCase.asKnown().getOrNull()?.validity() ?: 0) + (if (bannerUrl.asKnown().isPresent) 1 else 0) + (billingCategory.asKnown().getOrNull()?.validity() ?: 0) + (if (brandColor.asKnown().isPresent) 1 else 0) + (if (brandEmail.asKnown().isPresent) 1 else 0) + (if (brandName.asKnown().isPresent) 1 else 0) + (if (brandPhoneNumber.asKnown().isPresent) 1 else 0) + (if (briefCompanyDescription.asKnown().isPresent) 1 else 0) + (if (companyEin.asKnown().isPresent) 1 else 0) + (if (contactNameAndTitle.asKnown().isPresent) 1 else 0) + (if (customerSupportEmail.asKnown().isPresent) 1 else 0) + (if (customerSupportPhoneNumber.asKnown().isPresent) 1 else 0) + (if (description.asKnown().isPresent) 1 else 0) + (if (displayName.asKnown().isPresent) 1 else 0) + (if (entityType.asKnown().isPresent) 1 else 0) + (if (helpMessage.asKnown().isPresent) 1 else 0) + (hostingRegion.asKnown().getOrNull()?.validity() ?: 0) + (if (logoUrl.asKnown().isPresent) 1 else 0) + (officialAddress.asKnown().getOrNull()?.validity() ?: 0) + (if (optInProcessDescription.asKnown().isPresent) 1 else 0) + (if (optInScreenshotUrl.asKnown().isPresent) 1 else 0) + (if (privacyPolicyUrl.asKnown().isPresent) 1 else 0) + (sampleMessages.asKnown().getOrNull()?.size ?: 0) + (if (startMessage.asKnown().isPresent) 1 else 0) + (if (stopMessage.asKnown().isPresent) 1 else 0) + (if (termsAndConditionsUrl.asKnown().isPresent) 1 else 0) + (if (websiteUrl.asKnown().isPresent) 1 else 0)

        class AgentUseCase @JsonCreator private constructor(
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

                @JvmField val VERIFICATION = of("VERIFICATION")

                @JvmField val NOTIFICATIONS = of("NOTIFICATIONS")

                @JvmField val MARKETING = of("MARKETING")

                @JvmField val MULTI_USE = of("MULTI_USE")

                @JvmStatic fun of(value: String) = AgentUseCase(JsonField.of(value))
            }

            /** An enum containing [AgentUseCase]'s known values. */
            enum class Known {
                VERIFICATION,
                NOTIFICATIONS,
                MARKETING,
                MULTI_USE,
            }

            /**
             * An enum containing [AgentUseCase]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [AgentUseCase] can contain an unknown value in a couple of cases:
             *
             * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
             *   an older version than the API, then the API may respond with new members that the SDK is unaware
             *   of.
             *
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                VERIFICATION,
                NOTIFICATIONS,
                MARKETING,
                MULTI_USE,
                /** An enum member indicating that [AgentUseCase] was instantiated with an unknown value. */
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
                    VERIFICATION -> Value.VERIFICATION
                    NOTIFICATIONS -> Value.NOTIFICATIONS
                    MARKETING -> Value.MARKETING
                    MULTI_USE -> Value.MULTI_USE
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
                    VERIFICATION -> Known.VERIFICATION
                    NOTIFICATIONS -> Known.NOTIFICATIONS
                    MARKETING -> Known.MARKETING
                    MULTI_USE -> Known.MULTI_USE
                    else -> throw SentInvalidDataException("Unknown AgentUseCase: $value")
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
            fun validate(): AgentUseCase =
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

              return other is AgentUseCase && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        class BillingCategory @JsonCreator private constructor(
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

                @JvmField val CONVERSATIONAL = of("CONVERSATIONAL")

                @JvmField val SINGLE_MESSAGE = of("SINGLE_MESSAGE")

                @JvmField val BASIC_MESSAGE = of("BASIC_MESSAGE")

                @JvmStatic fun of(value: String) = BillingCategory(JsonField.of(value))
            }

            /** An enum containing [BillingCategory]'s known values. */
            enum class Known {
                CONVERSATIONAL,
                SINGLE_MESSAGE,
                BASIC_MESSAGE,
            }

            /**
             * An enum containing [BillingCategory]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [BillingCategory] can contain an unknown value in a couple of cases:
             *
             * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
             *   an older version than the API, then the API may respond with new members that the SDK is unaware
             *   of.
             *
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                CONVERSATIONAL,
                SINGLE_MESSAGE,
                BASIC_MESSAGE,
                /** An enum member indicating that [BillingCategory] was instantiated with an unknown value. */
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
                    CONVERSATIONAL -> Value.CONVERSATIONAL
                    SINGLE_MESSAGE -> Value.SINGLE_MESSAGE
                    BASIC_MESSAGE -> Value.BASIC_MESSAGE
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
                    CONVERSATIONAL -> Known.CONVERSATIONAL
                    SINGLE_MESSAGE -> Known.SINGLE_MESSAGE
                    BASIC_MESSAGE -> Known.BASIC_MESSAGE
                    else -> throw SentInvalidDataException("Unknown BillingCategory: $value")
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
            fun validate(): BillingCategory =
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

              return other is BillingCategory && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        class HostingRegion @JsonCreator private constructor(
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

                @JvmField val US = of("us")

                @JvmField val EU = of("eu")

                @JvmStatic fun of(value: String) = HostingRegion(JsonField.of(value))
            }

            /** An enum containing [HostingRegion]'s known values. */
            enum class Known {
                US,
                EU,
            }

            /**
             * An enum containing [HostingRegion]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [HostingRegion] can contain an unknown value in a couple of cases:
             *
             * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
             *   an older version than the API, then the API may respond with new members that the SDK is unaware
             *   of.
             *
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                US,
                EU,
                /** An enum member indicating that [HostingRegion] was instantiated with an unknown value. */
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
                    US -> Value.US
                    EU -> Value.EU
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
                    US -> Known.US
                    EU -> Known.EU
                    else -> throw SentInvalidDataException("Unknown HostingRegion: $value")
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
            fun validate(): HostingRegion =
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

              return other is HostingRegion && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is UnionMember0 && agentUseCase == other.agentUseCase && bannerUrl == other.bannerUrl && billingCategory == other.billingCategory && brandColor == other.brandColor && brandEmail == other.brandEmail && brandName == other.brandName && brandPhoneNumber == other.brandPhoneNumber && briefCompanyDescription == other.briefCompanyDescription && companyEin == other.companyEin && contactNameAndTitle == other.contactNameAndTitle && customerSupportEmail == other.customerSupportEmail && customerSupportPhoneNumber == other.customerSupportPhoneNumber && description == other.description && displayName == other.displayName && entityType == other.entityType && helpMessage == other.helpMessage && hostingRegion == other.hostingRegion && logoUrl == other.logoUrl && officialAddress == other.officialAddress && optInProcessDescription == other.optInProcessDescription && optInScreenshotUrl == other.optInScreenshotUrl && privacyPolicyUrl == other.privacyPolicyUrl && sampleMessages == other.sampleMessages && startMessage == other.startMessage && stopMessage == other.stopMessage && termsAndConditionsUrl == other.termsAndConditionsUrl && websiteUrl == other.websiteUrl && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(agentUseCase, bannerUrl, billingCategory, brandColor, brandEmail, brandName, brandPhoneNumber, briefCompanyDescription, companyEin, contactNameAndTitle, customerSupportEmail, customerSupportPhoneNumber, description, displayName, entityType, helpMessage, hostingRegion, logoUrl, officialAddress, optInProcessDescription, optInScreenshotUrl, privacyPolicyUrl, sampleMessages, startMessage, stopMessage, termsAndConditionsUrl, websiteUrl, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "UnionMember0{agentUseCase=$agentUseCase, bannerUrl=$bannerUrl, billingCategory=$billingCategory, brandColor=$brandColor, brandEmail=$brandEmail, brandName=$brandName, brandPhoneNumber=$brandPhoneNumber, briefCompanyDescription=$briefCompanyDescription, companyEin=$companyEin, contactNameAndTitle=$contactNameAndTitle, customerSupportEmail=$customerSupportEmail, customerSupportPhoneNumber=$customerSupportPhoneNumber, description=$description, displayName=$displayName, entityType=$entityType, helpMessage=$helpMessage, hostingRegion=$hostingRegion, logoUrl=$logoUrl, officialAddress=$officialAddress, optInProcessDescription=$optInProcessDescription, optInScreenshotUrl=$optInScreenshotUrl, privacyPolicyUrl=$privacyPolicyUrl, sampleMessages=$sampleMessages, startMessage=$startMessage, stopMessage=$stopMessage, termsAndConditionsUrl=$termsAndConditionsUrl, websiteUrl=$websiteUrl, additionalProperties=$additionalProperties}"
    }

    class UnionMember1 @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val agentUseCase: JsonField<AgentUseCase>,
        private val bannerUrl: JsonField<String>,
        private val brandColor: JsonField<String>,
        private val brandEmail: JsonField<String>,
        private val brandName: JsonField<String>,
        private val brandPhoneNumber: JsonField<String>,
        private val briefCompanyDescription: JsonField<String>,
        private val companyEin: JsonField<String>,
        private val contactNameAndTitle: JsonField<String>,
        private val customerSupportEmail: JsonField<String>,
        private val customerSupportPhoneNumber: JsonField<String>,
        private val description: JsonField<String>,
        private val displayName: JsonField<String>,
        private val entityType: JsonField<String>,
        private val helpMessage: JsonField<String>,
        private val logoUrl: JsonField<String>,
        private val officialAddress: JsonField<RcsAddress>,
        private val optInProcessDescription: JsonField<String>,
        private val privacyPolicyUrl: JsonField<String>,
        private val sampleMessages: JsonField<List<String>>,
        private val startMessage: JsonField<String>,
        private val stopMessage: JsonField<String>,
        private val termsAndConditionsUrl: JsonField<String>,
        private val websiteUrl: JsonField<String>,
        private val billingCategory: JsonField<BillingCategory>,
        private val hostingRegion: JsonField<HostingRegion>,
        private val optInScreenshotUrl: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("agent_use_case") @ExcludeMissing agentUseCase: JsonField<AgentUseCase> = JsonMissing.of(),
            @JsonProperty("banner_url") @ExcludeMissing bannerUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("brand_color") @ExcludeMissing brandColor: JsonField<String> = JsonMissing.of(),
            @JsonProperty("brand_email") @ExcludeMissing brandEmail: JsonField<String> = JsonMissing.of(),
            @JsonProperty("brand_name") @ExcludeMissing brandName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("brand_phone_number") @ExcludeMissing brandPhoneNumber: JsonField<String> = JsonMissing.of(),
            @JsonProperty("brief_company_description") @ExcludeMissing briefCompanyDescription: JsonField<String> = JsonMissing.of(),
            @JsonProperty("company_ein") @ExcludeMissing companyEin: JsonField<String> = JsonMissing.of(),
            @JsonProperty("contact_name_and_title") @ExcludeMissing contactNameAndTitle: JsonField<String> = JsonMissing.of(),
            @JsonProperty("customer_support_email") @ExcludeMissing customerSupportEmail: JsonField<String> = JsonMissing.of(),
            @JsonProperty("customer_support_phone_number") @ExcludeMissing customerSupportPhoneNumber: JsonField<String> = JsonMissing.of(),
            @JsonProperty("description") @ExcludeMissing description: JsonField<String> = JsonMissing.of(),
            @JsonProperty("display_name") @ExcludeMissing displayName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("entity_type") @ExcludeMissing entityType: JsonField<String> = JsonMissing.of(),
            @JsonProperty("help_message") @ExcludeMissing helpMessage: JsonField<String> = JsonMissing.of(),
            @JsonProperty("logo_url") @ExcludeMissing logoUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("official_address") @ExcludeMissing officialAddress: JsonField<RcsAddress> = JsonMissing.of(),
            @JsonProperty("opt_in_process_description") @ExcludeMissing optInProcessDescription: JsonField<String> = JsonMissing.of(),
            @JsonProperty("privacy_policy_url") @ExcludeMissing privacyPolicyUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("sample_messages") @ExcludeMissing sampleMessages: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("start_message") @ExcludeMissing startMessage: JsonField<String> = JsonMissing.of(),
            @JsonProperty("stop_message") @ExcludeMissing stopMessage: JsonField<String> = JsonMissing.of(),
            @JsonProperty("terms_and_conditions_url") @ExcludeMissing termsAndConditionsUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("website_url") @ExcludeMissing websiteUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("billing_category") @ExcludeMissing billingCategory: JsonField<BillingCategory> = JsonMissing.of(),
            @JsonProperty("hosting_region") @ExcludeMissing hostingRegion: JsonField<HostingRegion> = JsonMissing.of(),
            @JsonProperty("opt_in_screenshot_url") @ExcludeMissing optInScreenshotUrl: JsonField<String> = JsonMissing.of()
        ) : this(
          agentUseCase,
          bannerUrl,
          brandColor,
          brandEmail,
          brandName,
          brandPhoneNumber,
          briefCompanyDescription,
          companyEin,
          contactNameAndTitle,
          customerSupportEmail,
          customerSupportPhoneNumber,
          description,
          displayName,
          entityType,
          helpMessage,
          logoUrl,
          officialAddress,
          optInProcessDescription,
          privacyPolicyUrl,
          sampleMessages,
          startMessage,
          stopMessage,
          termsAndConditionsUrl,
          websiteUrl,
          billingCategory,
          hostingRegion,
          optInScreenshotUrl,
          mutableMapOf(),
        )

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun agentUseCase(): AgentUseCase = agentUseCase.getRequired("agent_use_case")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun bannerUrl(): String = bannerUrl.getRequired("banner_url")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun brandColor(): String = brandColor.getRequired("brand_color")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun brandEmail(): String = brandEmail.getRequired("brand_email")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun brandName(): String = brandName.getRequired("brand_name")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun brandPhoneNumber(): String = brandPhoneNumber.getRequired("brand_phone_number")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun briefCompanyDescription(): String = briefCompanyDescription.getRequired("brief_company_description")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun companyEin(): String = companyEin.getRequired("company_ein")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun contactNameAndTitle(): String = contactNameAndTitle.getRequired("contact_name_and_title")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun customerSupportEmail(): String = customerSupportEmail.getRequired("customer_support_email")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun customerSupportPhoneNumber(): String = customerSupportPhoneNumber.getRequired("customer_support_phone_number")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun description(): String = description.getRequired("description")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun displayName(): String = displayName.getRequired("display_name")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun entityType(): String = entityType.getRequired("entity_type")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun helpMessage(): String = helpMessage.getRequired("help_message")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun logoUrl(): String = logoUrl.getRequired("logo_url")

        /**
         * The registered address of the company behind the agent.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun officialAddress(): RcsAddress = officialAddress.getRequired("official_address")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun optInProcessDescription(): String = optInProcessDescription.getRequired("opt_in_process_description")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun privacyPolicyUrl(): String = privacyPolicyUrl.getRequired("privacy_policy_url")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun sampleMessages(): List<String> = sampleMessages.getRequired("sample_messages")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun startMessage(): String = startMessage.getRequired("start_message")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun stopMessage(): String = stopMessage.getRequired("stop_message")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun termsAndConditionsUrl(): String = termsAndConditionsUrl.getRequired("terms_and_conditions_url")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value). */
        fun websiteUrl(): String = websiteUrl.getRequired("website_url")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun billingCategory(): Optional<BillingCategory> = billingCategory.getOptional("billing_category")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        fun hostingRegion(): Optional<HostingRegion> = hostingRegion.getOptional("hosting_region")

        /**
         * Optional — uploaded separately and its URL may not be known at submission time.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun optInScreenshotUrl(): Optional<String> = optInScreenshotUrl.getOptional("opt_in_screenshot_url")

        /**
         * Returns the raw JSON value of [agentUseCase].
         *
         * Unlike [agentUseCase], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("agent_use_case")
        @ExcludeMissing
        fun _agentUseCase(): JsonField<AgentUseCase> = agentUseCase

        /**
         * Returns the raw JSON value of [bannerUrl].
         *
         * Unlike [bannerUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("banner_url")
        @ExcludeMissing
        fun _bannerUrl(): JsonField<String> = bannerUrl

        /**
         * Returns the raw JSON value of [brandColor].
         *
         * Unlike [brandColor], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("brand_color")
        @ExcludeMissing
        fun _brandColor(): JsonField<String> = brandColor

        /**
         * Returns the raw JSON value of [brandEmail].
         *
         * Unlike [brandEmail], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("brand_email")
        @ExcludeMissing
        fun _brandEmail(): JsonField<String> = brandEmail

        /**
         * Returns the raw JSON value of [brandName].
         *
         * Unlike [brandName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("brand_name")
        @ExcludeMissing
        fun _brandName(): JsonField<String> = brandName

        /**
         * Returns the raw JSON value of [brandPhoneNumber].
         *
         * Unlike [brandPhoneNumber], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("brand_phone_number")
        @ExcludeMissing
        fun _brandPhoneNumber(): JsonField<String> = brandPhoneNumber

        /**
         * Returns the raw JSON value of [briefCompanyDescription].
         *
         * Unlike [briefCompanyDescription], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("brief_company_description")
        @ExcludeMissing
        fun _briefCompanyDescription(): JsonField<String> = briefCompanyDescription

        /**
         * Returns the raw JSON value of [companyEin].
         *
         * Unlike [companyEin], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("company_ein")
        @ExcludeMissing
        fun _companyEin(): JsonField<String> = companyEin

        /**
         * Returns the raw JSON value of [contactNameAndTitle].
         *
         * Unlike [contactNameAndTitle], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("contact_name_and_title")
        @ExcludeMissing
        fun _contactNameAndTitle(): JsonField<String> = contactNameAndTitle

        /**
         * Returns the raw JSON value of [customerSupportEmail].
         *
         * Unlike [customerSupportEmail], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("customer_support_email")
        @ExcludeMissing
        fun _customerSupportEmail(): JsonField<String> = customerSupportEmail

        /**
         * Returns the raw JSON value of [customerSupportPhoneNumber].
         *
         * Unlike [customerSupportPhoneNumber], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("customer_support_phone_number")
        @ExcludeMissing
        fun _customerSupportPhoneNumber(): JsonField<String> = customerSupportPhoneNumber

        /**
         * Returns the raw JSON value of [description].
         *
         * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("description")
        @ExcludeMissing
        fun _description(): JsonField<String> = description

        /**
         * Returns the raw JSON value of [displayName].
         *
         * Unlike [displayName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("display_name")
        @ExcludeMissing
        fun _displayName(): JsonField<String> = displayName

        /**
         * Returns the raw JSON value of [entityType].
         *
         * Unlike [entityType], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("entity_type")
        @ExcludeMissing
        fun _entityType(): JsonField<String> = entityType

        /**
         * Returns the raw JSON value of [helpMessage].
         *
         * Unlike [helpMessage], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("help_message")
        @ExcludeMissing
        fun _helpMessage(): JsonField<String> = helpMessage

        /**
         * Returns the raw JSON value of [logoUrl].
         *
         * Unlike [logoUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("logo_url")
        @ExcludeMissing
        fun _logoUrl(): JsonField<String> = logoUrl

        /**
         * Returns the raw JSON value of [officialAddress].
         *
         * Unlike [officialAddress], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("official_address")
        @ExcludeMissing
        fun _officialAddress(): JsonField<RcsAddress> = officialAddress

        /**
         * Returns the raw JSON value of [optInProcessDescription].
         *
         * Unlike [optInProcessDescription], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("opt_in_process_description")
        @ExcludeMissing
        fun _optInProcessDescription(): JsonField<String> = optInProcessDescription

        /**
         * Returns the raw JSON value of [privacyPolicyUrl].
         *
         * Unlike [privacyPolicyUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("privacy_policy_url")
        @ExcludeMissing
        fun _privacyPolicyUrl(): JsonField<String> = privacyPolicyUrl

        /**
         * Returns the raw JSON value of [sampleMessages].
         *
         * Unlike [sampleMessages], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("sample_messages")
        @ExcludeMissing
        fun _sampleMessages(): JsonField<List<String>> = sampleMessages

        /**
         * Returns the raw JSON value of [startMessage].
         *
         * Unlike [startMessage], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("start_message")
        @ExcludeMissing
        fun _startMessage(): JsonField<String> = startMessage

        /**
         * Returns the raw JSON value of [stopMessage].
         *
         * Unlike [stopMessage], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("stop_message")
        @ExcludeMissing
        fun _stopMessage(): JsonField<String> = stopMessage

        /**
         * Returns the raw JSON value of [termsAndConditionsUrl].
         *
         * Unlike [termsAndConditionsUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("terms_and_conditions_url")
        @ExcludeMissing
        fun _termsAndConditionsUrl(): JsonField<String> = termsAndConditionsUrl

        /**
         * Returns the raw JSON value of [websiteUrl].
         *
         * Unlike [websiteUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("website_url")
        @ExcludeMissing
        fun _websiteUrl(): JsonField<String> = websiteUrl

        /**
         * Returns the raw JSON value of [billingCategory].
         *
         * Unlike [billingCategory], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("billing_category")
        @ExcludeMissing
        fun _billingCategory(): JsonField<BillingCategory> = billingCategory

        /**
         * Returns the raw JSON value of [hostingRegion].
         *
         * Unlike [hostingRegion], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("hosting_region")
        @ExcludeMissing
        fun _hostingRegion(): JsonField<HostingRegion> = hostingRegion

        /**
         * Returns the raw JSON value of [optInScreenshotUrl].
         *
         * Unlike [optInScreenshotUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("opt_in_screenshot_url")
        @ExcludeMissing
        fun _optInScreenshotUrl(): JsonField<String> = optInScreenshotUrl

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
             * Returns a mutable builder for constructing an instance of [UnionMember1].
             *
             * The following fields are required:
             *
             * ```java
             * .agentUseCase()
             * .bannerUrl()
             * .brandColor()
             * .brandEmail()
             * .brandName()
             * .brandPhoneNumber()
             * .briefCompanyDescription()
             * .companyEin()
             * .contactNameAndTitle()
             * .customerSupportEmail()
             * .customerSupportPhoneNumber()
             * .description()
             * .displayName()
             * .entityType()
             * .helpMessage()
             * .logoUrl()
             * .officialAddress()
             * .optInProcessDescription()
             * .privacyPolicyUrl()
             * .sampleMessages()
             * .startMessage()
             * .stopMessage()
             * .termsAndConditionsUrl()
             * .websiteUrl()
             * ```
             */
            @JvmStatic
            fun builder() = Builder()
        }

        /** A builder for [UnionMember1]. */
        class Builder internal constructor() {

            private var agentUseCase: JsonField<AgentUseCase>? = null
            private var bannerUrl: JsonField<String>? = null
            private var brandColor: JsonField<String>? = null
            private var brandEmail: JsonField<String>? = null
            private var brandName: JsonField<String>? = null
            private var brandPhoneNumber: JsonField<String>? = null
            private var briefCompanyDescription: JsonField<String>? = null
            private var companyEin: JsonField<String>? = null
            private var contactNameAndTitle: JsonField<String>? = null
            private var customerSupportEmail: JsonField<String>? = null
            private var customerSupportPhoneNumber: JsonField<String>? = null
            private var description: JsonField<String>? = null
            private var displayName: JsonField<String>? = null
            private var entityType: JsonField<String>? = null
            private var helpMessage: JsonField<String>? = null
            private var logoUrl: JsonField<String>? = null
            private var officialAddress: JsonField<RcsAddress>? = null
            private var optInProcessDescription: JsonField<String>? = null
            private var privacyPolicyUrl: JsonField<String>? = null
            private var sampleMessages: JsonField<MutableList<String>>? = null
            private var startMessage: JsonField<String>? = null
            private var stopMessage: JsonField<String>? = null
            private var termsAndConditionsUrl: JsonField<String>? = null
            private var websiteUrl: JsonField<String>? = null
            private var billingCategory: JsonField<BillingCategory> = JsonMissing.of()
            private var hostingRegion: JsonField<HostingRegion> = JsonMissing.of()
            private var optInScreenshotUrl: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(unionMember1: UnionMember1) =
                apply {
                    agentUseCase = unionMember1.agentUseCase
                    bannerUrl = unionMember1.bannerUrl
                    brandColor = unionMember1.brandColor
                    brandEmail = unionMember1.brandEmail
                    brandName = unionMember1.brandName
                    brandPhoneNumber = unionMember1.brandPhoneNumber
                    briefCompanyDescription = unionMember1.briefCompanyDescription
                    companyEin = unionMember1.companyEin
                    contactNameAndTitle = unionMember1.contactNameAndTitle
                    customerSupportEmail = unionMember1.customerSupportEmail
                    customerSupportPhoneNumber = unionMember1.customerSupportPhoneNumber
                    description = unionMember1.description
                    displayName = unionMember1.displayName
                    entityType = unionMember1.entityType
                    helpMessage = unionMember1.helpMessage
                    logoUrl = unionMember1.logoUrl
                    officialAddress = unionMember1.officialAddress
                    optInProcessDescription = unionMember1.optInProcessDescription
                    privacyPolicyUrl = unionMember1.privacyPolicyUrl
                    sampleMessages = unionMember1.sampleMessages.map { it.toMutableList() }
                    startMessage = unionMember1.startMessage
                    stopMessage = unionMember1.stopMessage
                    termsAndConditionsUrl = unionMember1.termsAndConditionsUrl
                    websiteUrl = unionMember1.websiteUrl
                    billingCategory = unionMember1.billingCategory
                    hostingRegion = unionMember1.hostingRegion
                    optInScreenshotUrl = unionMember1.optInScreenshotUrl
                    additionalProperties = unionMember1.additionalProperties.toMutableMap()
                }

            fun agentUseCase(agentUseCase: AgentUseCase) = agentUseCase(JsonField.of(agentUseCase))

            /**
             * Sets [Builder.agentUseCase] to an arbitrary JSON value.
             *
             * You should usually call [Builder.agentUseCase] with a well-typed [AgentUseCase] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun agentUseCase(agentUseCase: JsonField<AgentUseCase>) =
                apply {
                    this.agentUseCase = agentUseCase
                }

            fun bannerUrl(bannerUrl: String) = bannerUrl(JsonField.of(bannerUrl))

            /**
             * Sets [Builder.bannerUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.bannerUrl] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun bannerUrl(bannerUrl: JsonField<String>) =
                apply {
                    this.bannerUrl = bannerUrl
                }

            fun brandColor(brandColor: String) = brandColor(JsonField.of(brandColor))

            /**
             * Sets [Builder.brandColor] to an arbitrary JSON value.
             *
             * You should usually call [Builder.brandColor] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun brandColor(brandColor: JsonField<String>) =
                apply {
                    this.brandColor = brandColor
                }

            fun brandEmail(brandEmail: String) = brandEmail(JsonField.of(brandEmail))

            /**
             * Sets [Builder.brandEmail] to an arbitrary JSON value.
             *
             * You should usually call [Builder.brandEmail] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun brandEmail(brandEmail: JsonField<String>) =
                apply {
                    this.brandEmail = brandEmail
                }

            fun brandName(brandName: String) = brandName(JsonField.of(brandName))

            /**
             * Sets [Builder.brandName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.brandName] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun brandName(brandName: JsonField<String>) =
                apply {
                    this.brandName = brandName
                }

            fun brandPhoneNumber(brandPhoneNumber: String) = brandPhoneNumber(JsonField.of(brandPhoneNumber))

            /**
             * Sets [Builder.brandPhoneNumber] to an arbitrary JSON value.
             *
             * You should usually call [Builder.brandPhoneNumber] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun brandPhoneNumber(brandPhoneNumber: JsonField<String>) =
                apply {
                    this.brandPhoneNumber = brandPhoneNumber
                }

            fun briefCompanyDescription(briefCompanyDescription: String) = briefCompanyDescription(JsonField.of(briefCompanyDescription))

            /**
             * Sets [Builder.briefCompanyDescription] to an arbitrary JSON value.
             *
             * You should usually call [Builder.briefCompanyDescription] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun briefCompanyDescription(briefCompanyDescription: JsonField<String>) =
                apply {
                    this.briefCompanyDescription = briefCompanyDescription
                }

            fun companyEin(companyEin: String) = companyEin(JsonField.of(companyEin))

            /**
             * Sets [Builder.companyEin] to an arbitrary JSON value.
             *
             * You should usually call [Builder.companyEin] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun companyEin(companyEin: JsonField<String>) =
                apply {
                    this.companyEin = companyEin
                }

            fun contactNameAndTitle(contactNameAndTitle: String) = contactNameAndTitle(JsonField.of(contactNameAndTitle))

            /**
             * Sets [Builder.contactNameAndTitle] to an arbitrary JSON value.
             *
             * You should usually call [Builder.contactNameAndTitle] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun contactNameAndTitle(contactNameAndTitle: JsonField<String>) =
                apply {
                    this.contactNameAndTitle = contactNameAndTitle
                }

            fun customerSupportEmail(customerSupportEmail: String) = customerSupportEmail(JsonField.of(customerSupportEmail))

            /**
             * Sets [Builder.customerSupportEmail] to an arbitrary JSON value.
             *
             * You should usually call [Builder.customerSupportEmail] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun customerSupportEmail(customerSupportEmail: JsonField<String>) =
                apply {
                    this.customerSupportEmail = customerSupportEmail
                }

            fun customerSupportPhoneNumber(customerSupportPhoneNumber: String) = customerSupportPhoneNumber(JsonField.of(customerSupportPhoneNumber))

            /**
             * Sets [Builder.customerSupportPhoneNumber] to an arbitrary JSON value.
             *
             * You should usually call [Builder.customerSupportPhoneNumber] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun customerSupportPhoneNumber(customerSupportPhoneNumber: JsonField<String>) =
                apply {
                    this.customerSupportPhoneNumber = customerSupportPhoneNumber
                }

            fun description(description: String) = description(JsonField.of(description))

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

            fun displayName(displayName: String) = displayName(JsonField.of(displayName))

            /**
             * Sets [Builder.displayName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.displayName] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun displayName(displayName: JsonField<String>) =
                apply {
                    this.displayName = displayName
                }

            fun entityType(entityType: String) = entityType(JsonField.of(entityType))

            /**
             * Sets [Builder.entityType] to an arbitrary JSON value.
             *
             * You should usually call [Builder.entityType] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun entityType(entityType: JsonField<String>) =
                apply {
                    this.entityType = entityType
                }

            fun helpMessage(helpMessage: String) = helpMessage(JsonField.of(helpMessage))

            /**
             * Sets [Builder.helpMessage] to an arbitrary JSON value.
             *
             * You should usually call [Builder.helpMessage] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun helpMessage(helpMessage: JsonField<String>) =
                apply {
                    this.helpMessage = helpMessage
                }

            fun logoUrl(logoUrl: String) = logoUrl(JsonField.of(logoUrl))

            /**
             * Sets [Builder.logoUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.logoUrl] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun logoUrl(logoUrl: JsonField<String>) =
                apply {
                    this.logoUrl = logoUrl
                }

            /** The registered address of the company behind the agent. */
            fun officialAddress(officialAddress: RcsAddress) = officialAddress(JsonField.of(officialAddress))

            /**
             * Sets [Builder.officialAddress] to an arbitrary JSON value.
             *
             * You should usually call [Builder.officialAddress] with a well-typed [RcsAddress] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun officialAddress(officialAddress: JsonField<RcsAddress>) =
                apply {
                    this.officialAddress = officialAddress
                }

            fun optInProcessDescription(optInProcessDescription: String) = optInProcessDescription(JsonField.of(optInProcessDescription))

            /**
             * Sets [Builder.optInProcessDescription] to an arbitrary JSON value.
             *
             * You should usually call [Builder.optInProcessDescription] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun optInProcessDescription(optInProcessDescription: JsonField<String>) =
                apply {
                    this.optInProcessDescription = optInProcessDescription
                }

            fun privacyPolicyUrl(privacyPolicyUrl: String) = privacyPolicyUrl(JsonField.of(privacyPolicyUrl))

            /**
             * Sets [Builder.privacyPolicyUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.privacyPolicyUrl] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun privacyPolicyUrl(privacyPolicyUrl: JsonField<String>) =
                apply {
                    this.privacyPolicyUrl = privacyPolicyUrl
                }

            fun sampleMessages(sampleMessages: List<String>) = sampleMessages(JsonField.of(sampleMessages))

            /**
             * Sets [Builder.sampleMessages] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sampleMessages] with a well-typed `List<String>` value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sampleMessages(sampleMessages: JsonField<List<String>>) =
                apply {
                    this.sampleMessages = sampleMessages.map { it.toMutableList() }
                }

            /**
             * Adds a single [String] to [sampleMessages].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addSampleMessage(sampleMessage: String) =
                apply {
                    sampleMessages = (sampleMessages ?: JsonField.of(mutableListOf())).also {
                        checkKnown("sampleMessages", it).add(sampleMessage)
                    }
                }

            fun startMessage(startMessage: String) = startMessage(JsonField.of(startMessage))

            /**
             * Sets [Builder.startMessage] to an arbitrary JSON value.
             *
             * You should usually call [Builder.startMessage] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun startMessage(startMessage: JsonField<String>) =
                apply {
                    this.startMessage = startMessage
                }

            fun stopMessage(stopMessage: String) = stopMessage(JsonField.of(stopMessage))

            /**
             * Sets [Builder.stopMessage] to an arbitrary JSON value.
             *
             * You should usually call [Builder.stopMessage] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun stopMessage(stopMessage: JsonField<String>) =
                apply {
                    this.stopMessage = stopMessage
                }

            fun termsAndConditionsUrl(termsAndConditionsUrl: String) = termsAndConditionsUrl(JsonField.of(termsAndConditionsUrl))

            /**
             * Sets [Builder.termsAndConditionsUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.termsAndConditionsUrl] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun termsAndConditionsUrl(termsAndConditionsUrl: JsonField<String>) =
                apply {
                    this.termsAndConditionsUrl = termsAndConditionsUrl
                }

            fun websiteUrl(websiteUrl: String) = websiteUrl(JsonField.of(websiteUrl))

            /**
             * Sets [Builder.websiteUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.websiteUrl] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun websiteUrl(websiteUrl: JsonField<String>) =
                apply {
                    this.websiteUrl = websiteUrl
                }

            fun billingCategory(billingCategory: BillingCategory?) = billingCategory(JsonField.ofNullable(billingCategory))

            /** Alias for calling [Builder.billingCategory] with `billingCategory.orElse(null)`. */
            fun billingCategory(billingCategory: Optional<BillingCategory>) = billingCategory(billingCategory.getOrNull())

            /**
             * Sets [Builder.billingCategory] to an arbitrary JSON value.
             *
             * You should usually call [Builder.billingCategory] with a well-typed [BillingCategory] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun billingCategory(billingCategory: JsonField<BillingCategory>) =
                apply {
                    this.billingCategory = billingCategory
                }

            fun hostingRegion(hostingRegion: HostingRegion?) = hostingRegion(JsonField.ofNullable(hostingRegion))

            /** Alias for calling [Builder.hostingRegion] with `hostingRegion.orElse(null)`. */
            fun hostingRegion(hostingRegion: Optional<HostingRegion>) = hostingRegion(hostingRegion.getOrNull())

            /**
             * Sets [Builder.hostingRegion] to an arbitrary JSON value.
             *
             * You should usually call [Builder.hostingRegion] with a well-typed [HostingRegion] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun hostingRegion(hostingRegion: JsonField<HostingRegion>) =
                apply {
                    this.hostingRegion = hostingRegion
                }

            /** Optional — uploaded separately and its URL may not be known at submission time. */
            fun optInScreenshotUrl(optInScreenshotUrl: String?) = optInScreenshotUrl(JsonField.ofNullable(optInScreenshotUrl))

            /** Alias for calling [Builder.optInScreenshotUrl] with `optInScreenshotUrl.orElse(null)`. */
            fun optInScreenshotUrl(optInScreenshotUrl: Optional<String>) = optInScreenshotUrl(optInScreenshotUrl.getOrNull())

            /**
             * Sets [Builder.optInScreenshotUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.optInScreenshotUrl] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun optInScreenshotUrl(optInScreenshotUrl: JsonField<String>) =
                apply {
                    this.optInScreenshotUrl = optInScreenshotUrl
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
             * Returns an immutable instance of [UnionMember1].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             *
             * ```java
             * .agentUseCase()
             * .bannerUrl()
             * .brandColor()
             * .brandEmail()
             * .brandName()
             * .brandPhoneNumber()
             * .briefCompanyDescription()
             * .companyEin()
             * .contactNameAndTitle()
             * .customerSupportEmail()
             * .customerSupportPhoneNumber()
             * .description()
             * .displayName()
             * .entityType()
             * .helpMessage()
             * .logoUrl()
             * .officialAddress()
             * .optInProcessDescription()
             * .privacyPolicyUrl()
             * .sampleMessages()
             * .startMessage()
             * .stopMessage()
             * .termsAndConditionsUrl()
             * .websiteUrl()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): UnionMember1 =
                UnionMember1(
                  checkRequired(
                    "agentUseCase", agentUseCase
                  ),
                  checkRequired(
                    "bannerUrl", bannerUrl
                  ),
                  checkRequired(
                    "brandColor", brandColor
                  ),
                  checkRequired(
                    "brandEmail", brandEmail
                  ),
                  checkRequired(
                    "brandName", brandName
                  ),
                  checkRequired(
                    "brandPhoneNumber", brandPhoneNumber
                  ),
                  checkRequired(
                    "briefCompanyDescription", briefCompanyDescription
                  ),
                  checkRequired(
                    "companyEin", companyEin
                  ),
                  checkRequired(
                    "contactNameAndTitle", contactNameAndTitle
                  ),
                  checkRequired(
                    "customerSupportEmail", customerSupportEmail
                  ),
                  checkRequired(
                    "customerSupportPhoneNumber", customerSupportPhoneNumber
                  ),
                  checkRequired(
                    "description", description
                  ),
                  checkRequired(
                    "displayName", displayName
                  ),
                  checkRequired(
                    "entityType", entityType
                  ),
                  checkRequired(
                    "helpMessage", helpMessage
                  ),
                  checkRequired(
                    "logoUrl", logoUrl
                  ),
                  checkRequired(
                    "officialAddress", officialAddress
                  ),
                  checkRequired(
                    "optInProcessDescription", optInProcessDescription
                  ),
                  checkRequired(
                    "privacyPolicyUrl", privacyPolicyUrl
                  ),
                  checkRequired(
                    "sampleMessages", sampleMessages
                  ).map { it.toImmutable() },
                  checkRequired(
                    "startMessage", startMessage
                  ),
                  checkRequired(
                    "stopMessage", stopMessage
                  ),
                  checkRequired(
                    "termsAndConditionsUrl", termsAndConditionsUrl
                  ),
                  checkRequired(
                    "websiteUrl", websiteUrl
                  ),
                  billingCategory,
                  hostingRegion,
                  optInScreenshotUrl,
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
        fun validate(): UnionMember1 =
            apply {
                if (validated) {
                  return@apply
                }

                agentUseCase().validate()
                bannerUrl()
                brandColor()
                brandEmail()
                brandName()
                brandPhoneNumber()
                briefCompanyDescription()
                companyEin()
                contactNameAndTitle()
                customerSupportEmail()
                customerSupportPhoneNumber()
                description()
                displayName()
                entityType()
                helpMessage()
                logoUrl()
                officialAddress().validate()
                optInProcessDescription()
                privacyPolicyUrl()
                sampleMessages()
                startMessage()
                stopMessage()
                termsAndConditionsUrl()
                websiteUrl()
                billingCategory().ifPresent { it.validate() }
                hostingRegion().ifPresent { it.validate() }
                optInScreenshotUrl()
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
        internal fun validity(): Int = (agentUseCase.asKnown().getOrNull()?.validity() ?: 0) + (if (bannerUrl.asKnown().isPresent) 1 else 0) + (if (brandColor.asKnown().isPresent) 1 else 0) + (if (brandEmail.asKnown().isPresent) 1 else 0) + (if (brandName.asKnown().isPresent) 1 else 0) + (if (brandPhoneNumber.asKnown().isPresent) 1 else 0) + (if (briefCompanyDescription.asKnown().isPresent) 1 else 0) + (if (companyEin.asKnown().isPresent) 1 else 0) + (if (contactNameAndTitle.asKnown().isPresent) 1 else 0) + (if (customerSupportEmail.asKnown().isPresent) 1 else 0) + (if (customerSupportPhoneNumber.asKnown().isPresent) 1 else 0) + (if (description.asKnown().isPresent) 1 else 0) + (if (displayName.asKnown().isPresent) 1 else 0) + (if (entityType.asKnown().isPresent) 1 else 0) + (if (helpMessage.asKnown().isPresent) 1 else 0) + (if (logoUrl.asKnown().isPresent) 1 else 0) + (officialAddress.asKnown().getOrNull()?.validity() ?: 0) + (if (optInProcessDescription.asKnown().isPresent) 1 else 0) + (if (privacyPolicyUrl.asKnown().isPresent) 1 else 0) + (sampleMessages.asKnown().getOrNull()?.size ?: 0) + (if (startMessage.asKnown().isPresent) 1 else 0) + (if (stopMessage.asKnown().isPresent) 1 else 0) + (if (termsAndConditionsUrl.asKnown().isPresent) 1 else 0) + (if (websiteUrl.asKnown().isPresent) 1 else 0) + (billingCategory.asKnown().getOrNull()?.validity() ?: 0) + (hostingRegion.asKnown().getOrNull()?.validity() ?: 0) + (if (optInScreenshotUrl.asKnown().isPresent) 1 else 0)

        class AgentUseCase @JsonCreator private constructor(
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

                @JvmField val VERIFICATION = of("VERIFICATION")

                @JvmField val NOTIFICATIONS = of("NOTIFICATIONS")

                @JvmField val MARKETING = of("MARKETING")

                @JvmField val MULTI_USE = of("MULTI_USE")

                @JvmStatic fun of(value: String) = AgentUseCase(JsonField.of(value))
            }

            /** An enum containing [AgentUseCase]'s known values. */
            enum class Known {
                VERIFICATION,
                NOTIFICATIONS,
                MARKETING,
                MULTI_USE,
            }

            /**
             * An enum containing [AgentUseCase]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [AgentUseCase] can contain an unknown value in a couple of cases:
             *
             * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
             *   an older version than the API, then the API may respond with new members that the SDK is unaware
             *   of.
             *
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                VERIFICATION,
                NOTIFICATIONS,
                MARKETING,
                MULTI_USE,
                /** An enum member indicating that [AgentUseCase] was instantiated with an unknown value. */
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
                    VERIFICATION -> Value.VERIFICATION
                    NOTIFICATIONS -> Value.NOTIFICATIONS
                    MARKETING -> Value.MARKETING
                    MULTI_USE -> Value.MULTI_USE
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
                    VERIFICATION -> Known.VERIFICATION
                    NOTIFICATIONS -> Known.NOTIFICATIONS
                    MARKETING -> Known.MARKETING
                    MULTI_USE -> Known.MULTI_USE
                    else -> throw SentInvalidDataException("Unknown AgentUseCase: $value")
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
            fun validate(): AgentUseCase =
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

              return other is AgentUseCase && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        class BillingCategory @JsonCreator private constructor(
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

                @JvmField val CONVERSATIONAL = of("CONVERSATIONAL")

                @JvmField val SINGLE_MESSAGE = of("SINGLE_MESSAGE")

                @JvmField val BASIC_MESSAGE = of("BASIC_MESSAGE")

                @JvmStatic fun of(value: String) = BillingCategory(JsonField.of(value))
            }

            /** An enum containing [BillingCategory]'s known values. */
            enum class Known {
                CONVERSATIONAL,
                SINGLE_MESSAGE,
                BASIC_MESSAGE,
            }

            /**
             * An enum containing [BillingCategory]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [BillingCategory] can contain an unknown value in a couple of cases:
             *
             * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
             *   an older version than the API, then the API may respond with new members that the SDK is unaware
             *   of.
             *
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                CONVERSATIONAL,
                SINGLE_MESSAGE,
                BASIC_MESSAGE,
                /** An enum member indicating that [BillingCategory] was instantiated with an unknown value. */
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
                    CONVERSATIONAL -> Value.CONVERSATIONAL
                    SINGLE_MESSAGE -> Value.SINGLE_MESSAGE
                    BASIC_MESSAGE -> Value.BASIC_MESSAGE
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
                    CONVERSATIONAL -> Known.CONVERSATIONAL
                    SINGLE_MESSAGE -> Known.SINGLE_MESSAGE
                    BASIC_MESSAGE -> Known.BASIC_MESSAGE
                    else -> throw SentInvalidDataException("Unknown BillingCategory: $value")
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
            fun validate(): BillingCategory =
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

              return other is BillingCategory && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        class HostingRegion @JsonCreator private constructor(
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

                @JvmField val US = of("us")

                @JvmField val EU = of("eu")

                @JvmStatic fun of(value: String) = HostingRegion(JsonField.of(value))
            }

            /** An enum containing [HostingRegion]'s known values. */
            enum class Known {
                US,
                EU,
            }

            /**
             * An enum containing [HostingRegion]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [HostingRegion] can contain an unknown value in a couple of cases:
             *
             * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
             *   an older version than the API, then the API may respond with new members that the SDK is unaware
             *   of.
             *
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                US,
                EU,
                /** An enum member indicating that [HostingRegion] was instantiated with an unknown value. */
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
                    US -> Value.US
                    EU -> Value.EU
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
                    US -> Known.US
                    EU -> Known.EU
                    else -> throw SentInvalidDataException("Unknown HostingRegion: $value")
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
            fun validate(): HostingRegion =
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

              return other is HostingRegion && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is UnionMember1 && agentUseCase == other.agentUseCase && bannerUrl == other.bannerUrl && brandColor == other.brandColor && brandEmail == other.brandEmail && brandName == other.brandName && brandPhoneNumber == other.brandPhoneNumber && briefCompanyDescription == other.briefCompanyDescription && companyEin == other.companyEin && contactNameAndTitle == other.contactNameAndTitle && customerSupportEmail == other.customerSupportEmail && customerSupportPhoneNumber == other.customerSupportPhoneNumber && description == other.description && displayName == other.displayName && entityType == other.entityType && helpMessage == other.helpMessage && logoUrl == other.logoUrl && officialAddress == other.officialAddress && optInProcessDescription == other.optInProcessDescription && privacyPolicyUrl == other.privacyPolicyUrl && sampleMessages == other.sampleMessages && startMessage == other.startMessage && stopMessage == other.stopMessage && termsAndConditionsUrl == other.termsAndConditionsUrl && websiteUrl == other.websiteUrl && billingCategory == other.billingCategory && hostingRegion == other.hostingRegion && optInScreenshotUrl == other.optInScreenshotUrl && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(agentUseCase, bannerUrl, brandColor, brandEmail, brandName, brandPhoneNumber, briefCompanyDescription, companyEin, contactNameAndTitle, customerSupportEmail, customerSupportPhoneNumber, description, displayName, entityType, helpMessage, logoUrl, officialAddress, optInProcessDescription, privacyPolicyUrl, sampleMessages, startMessage, stopMessage, termsAndConditionsUrl, websiteUrl, billingCategory, hostingRegion, optInScreenshotUrl, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "UnionMember1{agentUseCase=$agentUseCase, bannerUrl=$bannerUrl, brandColor=$brandColor, brandEmail=$brandEmail, brandName=$brandName, brandPhoneNumber=$brandPhoneNumber, briefCompanyDescription=$briefCompanyDescription, companyEin=$companyEin, contactNameAndTitle=$contactNameAndTitle, customerSupportEmail=$customerSupportEmail, customerSupportPhoneNumber=$customerSupportPhoneNumber, description=$description, displayName=$displayName, entityType=$entityType, helpMessage=$helpMessage, logoUrl=$logoUrl, officialAddress=$officialAddress, optInProcessDescription=$optInProcessDescription, privacyPolicyUrl=$privacyPolicyUrl, sampleMessages=$sampleMessages, startMessage=$startMessage, stopMessage=$stopMessage, termsAndConditionsUrl=$termsAndConditionsUrl, websiteUrl=$websiteUrl, billingCategory=$billingCategory, hostingRegion=$hostingRegion, optInScreenshotUrl=$optInScreenshotUrl, additionalProperties=$additionalProperties}"
    }
}
