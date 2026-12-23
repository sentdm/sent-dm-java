// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.profiles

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
import dm.sent.core.getOrThrow
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.profiles.BillingContact
import dm.sent.models.profiles.BrandWithKyc
import dm.sent.models.profiles.ProfileDetail
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Detailed profile response for v3 API */
class ProfileDetail @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val id: JsonField<String>,
    private val allowContactSharing: JsonField<Boolean>,
    private val allowNumberChangeDuringOnboarding: JsonField<Boolean>,
    private val allowTemplateSharing: JsonField<Boolean>,
    private val billingContact: JsonField<BillingContact>,
    private val billingModel: JsonField<String>,
    private val brand: JsonField<Brand>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val description: JsonField<String>,
    private val email: JsonField<String>,
    private val icon: JsonField<String>,
    private val inheritContacts: JsonField<Boolean>,
    private val inheritTcrBrand: JsonField<Boolean>,
    private val inheritTcrCampaign: JsonField<Boolean>,
    private val inheritTemplates: JsonField<Boolean>,
    private val name: JsonField<String>,
    private val organizationId: JsonField<String>,
    private val sendingPhoneNumber: JsonField<String>,
    private val sendingPhoneNumberProfileId: JsonField<String>,
    private val sendingWhatsappNumberProfileId: JsonField<String>,
    private val shortName: JsonField<String>,
    private val status: JsonField<Status>,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val wabaId: JsonField<String>,
    private val whatsappPhoneNumber: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("allow_contact_sharing") @ExcludeMissing allowContactSharing: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("allow_number_change_during_onboarding") @ExcludeMissing allowNumberChangeDuringOnboarding: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("allow_template_sharing") @ExcludeMissing allowTemplateSharing: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("billing_contact") @ExcludeMissing billingContact: JsonField<BillingContact> = JsonMissing.of(),
        @JsonProperty("billing_model") @ExcludeMissing billingModel: JsonField<String> = JsonMissing.of(),
        @JsonProperty("brand") @ExcludeMissing brand: JsonField<Brand> = JsonMissing.of(),
        @JsonProperty("created_at") @ExcludeMissing createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("description") @ExcludeMissing description: JsonField<String> = JsonMissing.of(),
        @JsonProperty("email") @ExcludeMissing email: JsonField<String> = JsonMissing.of(),
        @JsonProperty("icon") @ExcludeMissing icon: JsonField<String> = JsonMissing.of(),
        @JsonProperty("inherit_contacts") @ExcludeMissing inheritContacts: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("inherit_tcr_brand") @ExcludeMissing inheritTcrBrand: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("inherit_tcr_campaign") @ExcludeMissing inheritTcrCampaign: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("inherit_templates") @ExcludeMissing inheritTemplates: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("organization_id") @ExcludeMissing organizationId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("sending_phone_number") @ExcludeMissing sendingPhoneNumber: JsonField<String> = JsonMissing.of(),
        @JsonProperty("sending_phone_number_profile_id") @ExcludeMissing sendingPhoneNumberProfileId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("sending_whatsapp_number_profile_id") @ExcludeMissing sendingWhatsappNumberProfileId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("short_name") @ExcludeMissing shortName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
        @JsonProperty("updated_at") @ExcludeMissing updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("waba_id") @ExcludeMissing wabaId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("whatsapp_phone_number") @ExcludeMissing whatsappPhoneNumber: JsonField<String> = JsonMissing.of()
    ) : this(
      id,
      allowContactSharing,
      allowNumberChangeDuringOnboarding,
      allowTemplateSharing,
      billingContact,
      billingModel,
      brand,
      createdAt,
      description,
      email,
      icon,
      inheritContacts,
      inheritTcrBrand,
      inheritTcrCampaign,
      inheritTemplates,
      name,
      organizationId,
      sendingPhoneNumber,
      sendingPhoneNumberProfileId,
      sendingWhatsappNumberProfileId,
      shortName,
      status,
      updatedAt,
      wabaId,
      whatsappPhoneNumber,
      mutableMapOf(),
    )

    /**
     * Profile unique identifier
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun id(): Optional<String> = id.getOptional("id")

    /**
     * Always false. A profile no longer shares contacts with sibling profiles — it sees only what
     * it owns. Retained so existing v3 clients reading allow_contact_sharing keep deserializing; it
     * carries no information.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    @Deprecated("deprecated")
    fun allowContactSharing(): Optional<Boolean> = allowContactSharing.getOptional("allow_contact_sharing")

    /**
     * Whether number changes are allowed during onboarding. Populated on writes only.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun allowNumberChangeDuringOnboarding(): Optional<Boolean> = allowNumberChangeDuringOnboarding.getOptional("allow_number_change_during_onboarding")

    /**
     * Always false. A profile no longer shares templates with sibling profiles. Retained so
     * existing v3 clients reading allow_template_sharing keep deserializing; it carries no
     * information.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    @Deprecated("deprecated")
    fun allowTemplateSharing(): Optional<Boolean> = allowTemplateSharing.getOptional("allow_template_sharing")

    /**
     * Legacy field. Live profile responses leave it unset for every billing model.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun billingContact(): Optional<BillingContact> = billingContact.getOptional("billing_contact")

    /**
     * Billing model: profile, organization, or profile_and_organization
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun billingModel(): Optional<String> = billingModel.getOptional("billing_model")

    /**
     * Brand associated with this profile. Null if no brand has been configured yet.
     * Includes KYC information and TCR registration status.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun brand(): Optional<Brand> = brand.getOptional("brand")

    /**
     * When the profile was created
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): Optional<OffsetDateTime> = createdAt.getOptional("created_at")

    /**
     * Profile description
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun description(): Optional<String> = description.getOptional("description")

    /**
     * Profile email (inherited from organization)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun email(): Optional<String> = email.getOptional("email")

    /**
     * Profile icon URL
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun icon(): Optional<String> = icon.getOptional("icon")

    /**
     * Always false. A profile no longer inherits its organization's contacts. Retained so existing
     * v3 clients reading inherit_contacts keep deserializing; it carries no information.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    @Deprecated("deprecated")
    fun inheritContacts(): Optional<Boolean> = inheritContacts.getOptional("inherit_contacts")

    /**
     * Whether this profile inherits TCR brand from the organization
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun inheritTcrBrand(): Optional<Boolean> = inheritTcrBrand.getOptional("inherit_tcr_brand")

    /**
     * Whether this profile inherits TCR campaign from the organization
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun inheritTcrCampaign(): Optional<Boolean> = inheritTcrCampaign.getOptional("inherit_tcr_campaign")

    /**
     * Always false. A profile no longer inherits its organization's templates. Retained so existing
     * v3 clients reading inherit_templates keep deserializing; it carries no information.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    @Deprecated("deprecated")
    fun inheritTemplates(): Optional<Boolean> = inheritTemplates.getOptional("inherit_templates")

    /**
     * Profile name
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun name(): Optional<String> = name.getOptional("name")

    /**
     * Parent organization ID
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun organizationId(): Optional<String> = organizationId.getOptional("organization_id")

    /**
     * SMS number when available on create or update. Unset on list and detail reads.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun sendingPhoneNumber(): Optional<String> = sendingPhoneNumber.getOptional("sending_phone_number")

    /**
     * Deprecated. Always null. Sender borrowing is gone: a profile no longer points at another
     * profile for its SMS sender, and every profile owns the sender it sends from.
     *
     * Kept on the wire, and never populated, because those are two different promises. Removing the key
     * changes the response's shape — a generated client loses the property and stops compiling on the next
     * regenerate, for a value that is now null for every profile in existence. Keeping it null costs a key and
     * breaks nobody, and null is the honest answer rather than a placeholder: there is no borrowing left to
     * report.
     *
     * Nothing could populate it. Migration 260813161500 dropped the column and copied each
     * borrower its own channel-provider row; its Down() says outright that the borrower-to-lender
     * pairing is not recoverable. The only surviving trace is a notes string on the copied row.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    @Deprecated("deprecated")
    fun sendingPhoneNumberProfileId(): Optional<String> = sendingPhoneNumberProfileId.getOptional("sending_phone_number_profile_id")

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    @Deprecated("deprecated")
    fun sendingWhatsappNumberProfileId(): Optional<String> = sendingWhatsappNumberProfileId.getOptional("sending_whatsapp_number_profile_id")

    /**
     * Profile short name/abbreviation. 3–11 characters: letters, numbers, and spaces only, with at least one letter.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun shortName(): Optional<String> = shortName.getOptional("short_name")

    /**
     * Profile setup status: incomplete, processing, pending_review or approved.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun status(): Optional<Status> = status.getOptional("status")

    /**
     * When the profile was last updated
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun updatedAt(): Optional<OffsetDateTime> = updatedAt.getOptional("updated_at")

    /**
     * WhatsApp Business Account ID on live creation with supplied credentials. Unset on reads and updates.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun wabaId(): Optional<String> = wabaId.getOptional("waba_id")

    /**
     * WhatsApp number when available on create or update. Unset on list and detail reads.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun whatsappPhoneNumber(): Optional<String> = whatsappPhoneNumber.getOptional("whatsapp_phone_number")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id")
    @ExcludeMissing
    fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [allowContactSharing].
     *
     * Unlike [allowContactSharing], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("deprecated")
    @JsonProperty("allow_contact_sharing")
    @ExcludeMissing
    fun _allowContactSharing(): JsonField<Boolean> = allowContactSharing

    /**
     * Returns the raw JSON value of [allowNumberChangeDuringOnboarding].
     *
     * Unlike [allowNumberChangeDuringOnboarding], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("allow_number_change_during_onboarding")
    @ExcludeMissing
    fun _allowNumberChangeDuringOnboarding(): JsonField<Boolean> = allowNumberChangeDuringOnboarding

    /**
     * Returns the raw JSON value of [allowTemplateSharing].
     *
     * Unlike [allowTemplateSharing], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("deprecated")
    @JsonProperty("allow_template_sharing")
    @ExcludeMissing
    fun _allowTemplateSharing(): JsonField<Boolean> = allowTemplateSharing

    /**
     * Returns the raw JSON value of [billingContact].
     *
     * Unlike [billingContact], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("billing_contact")
    @ExcludeMissing
    fun _billingContact(): JsonField<BillingContact> = billingContact

    /**
     * Returns the raw JSON value of [billingModel].
     *
     * Unlike [billingModel], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("billing_model")
    @ExcludeMissing
    fun _billingModel(): JsonField<String> = billingModel

    /**
     * Returns the raw JSON value of [brand].
     *
     * Unlike [brand], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("brand")
    @ExcludeMissing
    fun _brand(): JsonField<Brand> = brand

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("description")
    @ExcludeMissing
    fun _description(): JsonField<String> = description

    /**
     * Returns the raw JSON value of [email].
     *
     * Unlike [email], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("email")
    @ExcludeMissing
    fun _email(): JsonField<String> = email

    /**
     * Returns the raw JSON value of [icon].
     *
     * Unlike [icon], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("icon")
    @ExcludeMissing
    fun _icon(): JsonField<String> = icon

    /**
     * Returns the raw JSON value of [inheritContacts].
     *
     * Unlike [inheritContacts], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("deprecated")
    @JsonProperty("inherit_contacts")
    @ExcludeMissing
    fun _inheritContacts(): JsonField<Boolean> = inheritContacts

    /**
     * Returns the raw JSON value of [inheritTcrBrand].
     *
     * Unlike [inheritTcrBrand], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("inherit_tcr_brand")
    @ExcludeMissing
    fun _inheritTcrBrand(): JsonField<Boolean> = inheritTcrBrand

    /**
     * Returns the raw JSON value of [inheritTcrCampaign].
     *
     * Unlike [inheritTcrCampaign], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("inherit_tcr_campaign")
    @ExcludeMissing
    fun _inheritTcrCampaign(): JsonField<Boolean> = inheritTcrCampaign

    /**
     * Returns the raw JSON value of [inheritTemplates].
     *
     * Unlike [inheritTemplates], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("deprecated")
    @JsonProperty("inherit_templates")
    @ExcludeMissing
    fun _inheritTemplates(): JsonField<Boolean> = inheritTemplates

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name")
    @ExcludeMissing
    fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [organizationId].
     *
     * Unlike [organizationId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("organization_id")
    @ExcludeMissing
    fun _organizationId(): JsonField<String> = organizationId

    /**
     * Returns the raw JSON value of [sendingPhoneNumber].
     *
     * Unlike [sendingPhoneNumber], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sending_phone_number")
    @ExcludeMissing
    fun _sendingPhoneNumber(): JsonField<String> = sendingPhoneNumber

    /**
     * Returns the raw JSON value of [sendingPhoneNumberProfileId].
     *
     * Unlike [sendingPhoneNumberProfileId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("deprecated")
    @JsonProperty("sending_phone_number_profile_id")
    @ExcludeMissing
    fun _sendingPhoneNumberProfileId(): JsonField<String> = sendingPhoneNumberProfileId

    /**
     * Returns the raw JSON value of [sendingWhatsappNumberProfileId].
     *
     * Unlike [sendingWhatsappNumberProfileId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("deprecated")
    @JsonProperty("sending_whatsapp_number_profile_id")
    @ExcludeMissing
    fun _sendingWhatsappNumberProfileId(): JsonField<String> = sendingWhatsappNumberProfileId

    /**
     * Returns the raw JSON value of [shortName].
     *
     * Unlike [shortName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("short_name")
    @ExcludeMissing
    fun _shortName(): JsonField<String> = shortName

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status")
    @ExcludeMissing
    fun _status(): JsonField<Status> = status

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

    /**
     * Returns the raw JSON value of [wabaId].
     *
     * Unlike [wabaId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("waba_id")
    @ExcludeMissing
    fun _wabaId(): JsonField<String> = wabaId

    /**
     * Returns the raw JSON value of [whatsappPhoneNumber].
     *
     * Unlike [whatsappPhoneNumber], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("whatsapp_phone_number")
    @ExcludeMissing
    fun _whatsappPhoneNumber(): JsonField<String> = whatsappPhoneNumber

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
      additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /** Returns a mutable builder for constructing an instance of [ProfileDetail]. */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [ProfileDetail]. */
    class Builder internal constructor() {

        private var id: JsonField<String> = JsonMissing.of()
        private var allowContactSharing: JsonField<Boolean> = JsonMissing.of()
        private var allowNumberChangeDuringOnboarding: JsonField<Boolean> = JsonMissing.of()
        private var allowTemplateSharing: JsonField<Boolean> = JsonMissing.of()
        private var billingContact: JsonField<BillingContact> = JsonMissing.of()
        private var billingModel: JsonField<String> = JsonMissing.of()
        private var brand: JsonField<Brand> = JsonMissing.of()
        private var createdAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var description: JsonField<String> = JsonMissing.of()
        private var email: JsonField<String> = JsonMissing.of()
        private var icon: JsonField<String> = JsonMissing.of()
        private var inheritContacts: JsonField<Boolean> = JsonMissing.of()
        private var inheritTcrBrand: JsonField<Boolean> = JsonMissing.of()
        private var inheritTcrCampaign: JsonField<Boolean> = JsonMissing.of()
        private var inheritTemplates: JsonField<Boolean> = JsonMissing.of()
        private var name: JsonField<String> = JsonMissing.of()
        private var organizationId: JsonField<String> = JsonMissing.of()
        private var sendingPhoneNumber: JsonField<String> = JsonMissing.of()
        private var sendingPhoneNumberProfileId: JsonField<String> = JsonMissing.of()
        private var sendingWhatsappNumberProfileId: JsonField<String> = JsonMissing.of()
        private var shortName: JsonField<String> = JsonMissing.of()
        private var status: JsonField<Status> = JsonMissing.of()
        private var updatedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var wabaId: JsonField<String> = JsonMissing.of()
        private var whatsappPhoneNumber: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(profileDetail: ProfileDetail) =
            apply {
                id = profileDetail.id
                allowContactSharing = profileDetail.allowContactSharing
                allowNumberChangeDuringOnboarding = profileDetail.allowNumberChangeDuringOnboarding
                allowTemplateSharing = profileDetail.allowTemplateSharing
                billingContact = profileDetail.billingContact
                billingModel = profileDetail.billingModel
                brand = profileDetail.brand
                createdAt = profileDetail.createdAt
                description = profileDetail.description
                email = profileDetail.email
                icon = profileDetail.icon
                inheritContacts = profileDetail.inheritContacts
                inheritTcrBrand = profileDetail.inheritTcrBrand
                inheritTcrCampaign = profileDetail.inheritTcrCampaign
                inheritTemplates = profileDetail.inheritTemplates
                name = profileDetail.name
                organizationId = profileDetail.organizationId
                sendingPhoneNumber = profileDetail.sendingPhoneNumber
                sendingPhoneNumberProfileId = profileDetail.sendingPhoneNumberProfileId
                sendingWhatsappNumberProfileId = profileDetail.sendingWhatsappNumberProfileId
                shortName = profileDetail.shortName
                status = profileDetail.status
                updatedAt = profileDetail.updatedAt
                wabaId = profileDetail.wabaId
                whatsappPhoneNumber = profileDetail.whatsappPhoneNumber
                additionalProperties = profileDetail.additionalProperties.toMutableMap()
            }

        /** Profile unique identifier */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun id(id: JsonField<String>) =
            apply {
                this.id = id
            }

        /**
         * Always false. A profile no longer shares contacts with sibling profiles — it sees only what
         * it owns. Retained so existing v3 clients reading allow_contact_sharing keep deserializing; it
         * carries no information.
         */
        @Deprecated("deprecated")
        fun allowContactSharing(allowContactSharing: Boolean?) = allowContactSharing(JsonField.ofNullable(allowContactSharing))

        /**
         * Alias for [Builder.allowContactSharing].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        @Deprecated("deprecated")
        fun allowContactSharing(allowContactSharing: Boolean) = allowContactSharing(allowContactSharing as Boolean?)

        /** Alias for calling [Builder.allowContactSharing] with `allowContactSharing.orElse(null)`. */
        @Deprecated("deprecated")
        fun allowContactSharing(allowContactSharing: Optional<Boolean>) = allowContactSharing(allowContactSharing.getOrNull())

        /**
         * Sets [Builder.allowContactSharing] to an arbitrary JSON value.
         *
         * You should usually call [Builder.allowContactSharing] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        @Deprecated("deprecated")
        fun allowContactSharing(allowContactSharing: JsonField<Boolean>) =
            apply {
                this.allowContactSharing = allowContactSharing
            }

        /** Whether number changes are allowed during onboarding. Populated on writes only. */
        fun allowNumberChangeDuringOnboarding(allowNumberChangeDuringOnboarding: Boolean?) = allowNumberChangeDuringOnboarding(JsonField.ofNullable(allowNumberChangeDuringOnboarding))

        /**
         * Alias for [Builder.allowNumberChangeDuringOnboarding].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun allowNumberChangeDuringOnboarding(allowNumberChangeDuringOnboarding: Boolean) = allowNumberChangeDuringOnboarding(allowNumberChangeDuringOnboarding as Boolean?)

        /** Alias for calling [Builder.allowNumberChangeDuringOnboarding] with `allowNumberChangeDuringOnboarding.orElse(null)`. */
        fun allowNumberChangeDuringOnboarding(allowNumberChangeDuringOnboarding: Optional<Boolean>) = allowNumberChangeDuringOnboarding(allowNumberChangeDuringOnboarding.getOrNull())

        /**
         * Sets [Builder.allowNumberChangeDuringOnboarding] to an arbitrary JSON value.
         *
         * You should usually call [Builder.allowNumberChangeDuringOnboarding] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun allowNumberChangeDuringOnboarding(allowNumberChangeDuringOnboarding: JsonField<Boolean>) =
            apply {
                this.allowNumberChangeDuringOnboarding = allowNumberChangeDuringOnboarding
            }

        /**
         * Always false. A profile no longer shares templates with sibling profiles. Retained so
         * existing v3 clients reading allow_template_sharing keep deserializing; it carries no
         * information.
         */
        @Deprecated("deprecated")
        fun allowTemplateSharing(allowTemplateSharing: Boolean?) = allowTemplateSharing(JsonField.ofNullable(allowTemplateSharing))

        /**
         * Alias for [Builder.allowTemplateSharing].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        @Deprecated("deprecated")
        fun allowTemplateSharing(allowTemplateSharing: Boolean) = allowTemplateSharing(allowTemplateSharing as Boolean?)

        /** Alias for calling [Builder.allowTemplateSharing] with `allowTemplateSharing.orElse(null)`. */
        @Deprecated("deprecated")
        fun allowTemplateSharing(allowTemplateSharing: Optional<Boolean>) = allowTemplateSharing(allowTemplateSharing.getOrNull())

        /**
         * Sets [Builder.allowTemplateSharing] to an arbitrary JSON value.
         *
         * You should usually call [Builder.allowTemplateSharing] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        @Deprecated("deprecated")
        fun allowTemplateSharing(allowTemplateSharing: JsonField<Boolean>) =
            apply {
                this.allowTemplateSharing = allowTemplateSharing
            }

        /** Legacy field. Live profile responses leave it unset for every billing model. */
        fun billingContact(billingContact: BillingContact?) = billingContact(JsonField.ofNullable(billingContact))

        /** Alias for calling [Builder.billingContact] with `billingContact.orElse(null)`. */
        fun billingContact(billingContact: Optional<BillingContact>) = billingContact(billingContact.getOrNull())

        /**
         * Sets [Builder.billingContact] to an arbitrary JSON value.
         *
         * You should usually call [Builder.billingContact] with a well-typed [BillingContact] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun billingContact(billingContact: JsonField<BillingContact>) =
            apply {
                this.billingContact = billingContact
            }

        /** Alias for calling [Builder.billingContact] with `BillingContact.ofBillingContact(billingContact)`. */
        fun billingContact(billingContact: BillingContact) = billingContact(BillingContact.ofBillingContact(billingContact))

        /** Alias for calling [billingContact] with `BillingContact.ofJsonValue(jsonValue)`. */
        fun billingContact(jsonValue: JsonValue) = billingContact(BillingContact.ofJsonValue(jsonValue))

        /** Billing model: profile, organization, or profile_and_organization */
        fun billingModel(billingModel: String) = billingModel(JsonField.of(billingModel))

        /**
         * Sets [Builder.billingModel] to an arbitrary JSON value.
         *
         * You should usually call [Builder.billingModel] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun billingModel(billingModel: JsonField<String>) =
            apply {
                this.billingModel = billingModel
            }

        /**
         * Brand associated with this profile. Null if no brand has been configured yet.
         * Includes KYC information and TCR registration status.
         */
        fun brand(brand: Brand?) = brand(JsonField.ofNullable(brand))

        /** Alias for calling [Builder.brand] with `brand.orElse(null)`. */
        fun brand(brand: Optional<Brand>) = brand(brand.getOrNull())

        /**
         * Sets [Builder.brand] to an arbitrary JSON value.
         *
         * You should usually call [Builder.brand] with a well-typed [Brand] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun brand(brand: JsonField<Brand>) =
            apply {
                this.brand = brand
            }

        /** Alias for calling [brand] with `Brand.ofWithKyc(withKyc)`. */
        fun brand(withKyc: BrandWithKyc) = brand(Brand.ofWithKyc(withKyc))

        /** Alias for calling [brand] with `Brand.ofJsonValue(jsonValue)`. */
        fun brand(jsonValue: JsonValue) = brand(Brand.ofJsonValue(jsonValue))

        /** When the profile was created */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) =
            apply {
                this.createdAt = createdAt
            }

        /** Profile description */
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

        /** Profile email (inherited from organization) */
        fun email(email: String?) = email(JsonField.ofNullable(email))

        /** Alias for calling [Builder.email] with `email.orElse(null)`. */
        fun email(email: Optional<String>) = email(email.getOrNull())

        /**
         * Sets [Builder.email] to an arbitrary JSON value.
         *
         * You should usually call [Builder.email] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun email(email: JsonField<String>) =
            apply {
                this.email = email
            }

        /** Profile icon URL */
        fun icon(icon: String?) = icon(JsonField.ofNullable(icon))

        /** Alias for calling [Builder.icon] with `icon.orElse(null)`. */
        fun icon(icon: Optional<String>) = icon(icon.getOrNull())

        /**
         * Sets [Builder.icon] to an arbitrary JSON value.
         *
         * You should usually call [Builder.icon] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun icon(icon: JsonField<String>) =
            apply {
                this.icon = icon
            }

        /**
         * Always false. A profile no longer inherits its organization's contacts. Retained so existing
         * v3 clients reading inherit_contacts keep deserializing; it carries no information.
         */
        @Deprecated("deprecated")
        fun inheritContacts(inheritContacts: Boolean?) = inheritContacts(JsonField.ofNullable(inheritContacts))

        /**
         * Alias for [Builder.inheritContacts].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        @Deprecated("deprecated")
        fun inheritContacts(inheritContacts: Boolean) = inheritContacts(inheritContacts as Boolean?)

        /** Alias for calling [Builder.inheritContacts] with `inheritContacts.orElse(null)`. */
        @Deprecated("deprecated")
        fun inheritContacts(inheritContacts: Optional<Boolean>) = inheritContacts(inheritContacts.getOrNull())

        /**
         * Sets [Builder.inheritContacts] to an arbitrary JSON value.
         *
         * You should usually call [Builder.inheritContacts] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        @Deprecated("deprecated")
        fun inheritContacts(inheritContacts: JsonField<Boolean>) =
            apply {
                this.inheritContacts = inheritContacts
            }

        /** Whether this profile inherits TCR brand from the organization */
        fun inheritTcrBrand(inheritTcrBrand: Boolean) = inheritTcrBrand(JsonField.of(inheritTcrBrand))

        /**
         * Sets [Builder.inheritTcrBrand] to an arbitrary JSON value.
         *
         * You should usually call [Builder.inheritTcrBrand] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun inheritTcrBrand(inheritTcrBrand: JsonField<Boolean>) =
            apply {
                this.inheritTcrBrand = inheritTcrBrand
            }

        /** Whether this profile inherits TCR campaign from the organization */
        fun inheritTcrCampaign(inheritTcrCampaign: Boolean) = inheritTcrCampaign(JsonField.of(inheritTcrCampaign))

        /**
         * Sets [Builder.inheritTcrCampaign] to an arbitrary JSON value.
         *
         * You should usually call [Builder.inheritTcrCampaign] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun inheritTcrCampaign(inheritTcrCampaign: JsonField<Boolean>) =
            apply {
                this.inheritTcrCampaign = inheritTcrCampaign
            }

        /**
         * Always false. A profile no longer inherits its organization's templates. Retained so existing
         * v3 clients reading inherit_templates keep deserializing; it carries no information.
         */
        @Deprecated("deprecated")
        fun inheritTemplates(inheritTemplates: Boolean?) = inheritTemplates(JsonField.ofNullable(inheritTemplates))

        /**
         * Alias for [Builder.inheritTemplates].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        @Deprecated("deprecated")
        fun inheritTemplates(inheritTemplates: Boolean) = inheritTemplates(inheritTemplates as Boolean?)

        /** Alias for calling [Builder.inheritTemplates] with `inheritTemplates.orElse(null)`. */
        @Deprecated("deprecated")
        fun inheritTemplates(inheritTemplates: Optional<Boolean>) = inheritTemplates(inheritTemplates.getOrNull())

        /**
         * Sets [Builder.inheritTemplates] to an arbitrary JSON value.
         *
         * You should usually call [Builder.inheritTemplates] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        @Deprecated("deprecated")
        fun inheritTemplates(inheritTemplates: JsonField<Boolean>) =
            apply {
                this.inheritTemplates = inheritTemplates
            }

        /** Profile name */
        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun name(name: JsonField<String>) =
            apply {
                this.name = name
            }

        /** Parent organization ID */
        fun organizationId(organizationId: String?) = organizationId(JsonField.ofNullable(organizationId))

        /** Alias for calling [Builder.organizationId] with `organizationId.orElse(null)`. */
        fun organizationId(organizationId: Optional<String>) = organizationId(organizationId.getOrNull())

        /**
         * Sets [Builder.organizationId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.organizationId] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun organizationId(organizationId: JsonField<String>) =
            apply {
                this.organizationId = organizationId
            }

        /** SMS number when available on create or update. Unset on list and detail reads. */
        fun sendingPhoneNumber(sendingPhoneNumber: String?) = sendingPhoneNumber(JsonField.ofNullable(sendingPhoneNumber))

        /** Alias for calling [Builder.sendingPhoneNumber] with `sendingPhoneNumber.orElse(null)`. */
        fun sendingPhoneNumber(sendingPhoneNumber: Optional<String>) = sendingPhoneNumber(sendingPhoneNumber.getOrNull())

        /**
         * Sets [Builder.sendingPhoneNumber] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sendingPhoneNumber] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sendingPhoneNumber(sendingPhoneNumber: JsonField<String>) =
            apply {
                this.sendingPhoneNumber = sendingPhoneNumber
            }

        /**
         * Deprecated. Always null. Sender borrowing is gone: a profile no longer points at another
         * profile for its SMS sender, and every profile owns the sender it sends from.
         *
         * Kept on the wire, and never populated, because those are two different promises. Removing the key
         * changes the response's shape — a generated client loses the property and stops compiling on the next
         * regenerate, for a value that is now null for every profile in existence. Keeping it null costs a key and
         * breaks nobody, and null is the honest answer rather than a placeholder: there is no borrowing left to
         * report.
         *
         * Nothing could populate it. Migration 260813161500 dropped the column and copied each
         * borrower its own channel-provider row; its Down() says outright that the borrower-to-lender
         * pairing is not recoverable. The only surviving trace is a notes string on the copied row.
         */
        @Deprecated("deprecated")
        fun sendingPhoneNumberProfileId(sendingPhoneNumberProfileId: String?) = sendingPhoneNumberProfileId(JsonField.ofNullable(sendingPhoneNumberProfileId))

        /** Alias for calling [Builder.sendingPhoneNumberProfileId] with `sendingPhoneNumberProfileId.orElse(null)`. */
        @Deprecated("deprecated")
        fun sendingPhoneNumberProfileId(sendingPhoneNumberProfileId: Optional<String>) = sendingPhoneNumberProfileId(sendingPhoneNumberProfileId.getOrNull())

        /**
         * Sets [Builder.sendingPhoneNumberProfileId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sendingPhoneNumberProfileId] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        @Deprecated("deprecated")
        fun sendingPhoneNumberProfileId(sendingPhoneNumberProfileId: JsonField<String>) =
            apply {
                this.sendingPhoneNumberProfileId = sendingPhoneNumberProfileId
            }

        @Deprecated("deprecated")
        fun sendingWhatsappNumberProfileId(sendingWhatsappNumberProfileId: String?) = sendingWhatsappNumberProfileId(JsonField.ofNullable(sendingWhatsappNumberProfileId))

        /** Alias for calling [Builder.sendingWhatsappNumberProfileId] with `sendingWhatsappNumberProfileId.orElse(null)`. */
        @Deprecated("deprecated")
        fun sendingWhatsappNumberProfileId(sendingWhatsappNumberProfileId: Optional<String>) = sendingWhatsappNumberProfileId(sendingWhatsappNumberProfileId.getOrNull())

        /**
         * Sets [Builder.sendingWhatsappNumberProfileId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sendingWhatsappNumberProfileId] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        @Deprecated("deprecated")
        fun sendingWhatsappNumberProfileId(sendingWhatsappNumberProfileId: JsonField<String>) =
            apply {
                this.sendingWhatsappNumberProfileId = sendingWhatsappNumberProfileId
            }

        /** Profile short name/abbreviation. 3–11 characters: letters, numbers, and spaces only, with at least one letter. */
        fun shortName(shortName: String?) = shortName(JsonField.ofNullable(shortName))

        /** Alias for calling [Builder.shortName] with `shortName.orElse(null)`. */
        fun shortName(shortName: Optional<String>) = shortName(shortName.getOrNull())

        /**
         * Sets [Builder.shortName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.shortName] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun shortName(shortName: JsonField<String>) =
            apply {
                this.shortName = shortName
            }

        /** Profile setup status: incomplete, processing, pending_review or approved. */
        fun status(status: Status) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [Status] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun status(status: JsonField<Status>) =
            apply {
                this.status = status
            }

        /** When the profile was last updated */
        fun updatedAt(updatedAt: OffsetDateTime?) = updatedAt(JsonField.ofNullable(updatedAt))

        /** Alias for calling [Builder.updatedAt] with `updatedAt.orElse(null)`. */
        fun updatedAt(updatedAt: Optional<OffsetDateTime>) = updatedAt(updatedAt.getOrNull())

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) =
            apply {
                this.updatedAt = updatedAt
            }

        /** WhatsApp Business Account ID on live creation with supplied credentials. Unset on reads and updates. */
        fun wabaId(wabaId: String?) = wabaId(JsonField.ofNullable(wabaId))

        /** Alias for calling [Builder.wabaId] with `wabaId.orElse(null)`. */
        fun wabaId(wabaId: Optional<String>) = wabaId(wabaId.getOrNull())

        /**
         * Sets [Builder.wabaId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.wabaId] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun wabaId(wabaId: JsonField<String>) =
            apply {
                this.wabaId = wabaId
            }

        /** WhatsApp number when available on create or update. Unset on list and detail reads. */
        fun whatsappPhoneNumber(whatsappPhoneNumber: String?) = whatsappPhoneNumber(JsonField.ofNullable(whatsappPhoneNumber))

        /** Alias for calling [Builder.whatsappPhoneNumber] with `whatsappPhoneNumber.orElse(null)`. */
        fun whatsappPhoneNumber(whatsappPhoneNumber: Optional<String>) = whatsappPhoneNumber(whatsappPhoneNumber.getOrNull())

        /**
         * Sets [Builder.whatsappPhoneNumber] to an arbitrary JSON value.
         *
         * You should usually call [Builder.whatsappPhoneNumber] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun whatsappPhoneNumber(whatsappPhoneNumber: JsonField<String>) =
            apply {
                this.whatsappPhoneNumber = whatsappPhoneNumber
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
         * Returns an immutable instance of [ProfileDetail].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ProfileDetail =
            ProfileDetail(
              id,
              allowContactSharing,
              allowNumberChangeDuringOnboarding,
              allowTemplateSharing,
              billingContact,
              billingModel,
              brand,
              createdAt,
              description,
              email,
              icon,
              inheritContacts,
              inheritTcrBrand,
              inheritTcrCampaign,
              inheritTemplates,
              name,
              organizationId,
              sendingPhoneNumber,
              sendingPhoneNumberProfileId,
              sendingWhatsappNumberProfileId,
              shortName,
              status,
              updatedAt,
              wabaId,
              whatsappPhoneNumber,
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
    fun validate(): ProfileDetail =
        apply {
            if (validated) {
              return@apply
            }

            id()
            allowContactSharing()
            allowNumberChangeDuringOnboarding()
            allowTemplateSharing()
            billingContact().ifPresent { it.validate() }
            billingModel()
            brand().ifPresent { it.validate() }
            createdAt()
            description()
            email()
            icon()
            inheritContacts()
            inheritTcrBrand()
            inheritTcrCampaign()
            inheritTemplates()
            name()
            organizationId()
            sendingPhoneNumber()
            sendingPhoneNumberProfileId()
            sendingWhatsappNumberProfileId()
            shortName()
            status().ifPresent { it.validate() }
            updatedAt()
            wabaId()
            whatsappPhoneNumber()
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
    internal fun validity(): Int = (if (id.asKnown().isPresent) 1 else 0) + (if (allowContactSharing.asKnown().isPresent) 1 else 0) + (if (allowNumberChangeDuringOnboarding.asKnown().isPresent) 1 else 0) + (if (allowTemplateSharing.asKnown().isPresent) 1 else 0) + (billingContact.asKnown().getOrNull()?.validity() ?: 0) + (if (billingModel.asKnown().isPresent) 1 else 0) + (brand.asKnown().getOrNull()?.validity() ?: 0) + (if (createdAt.asKnown().isPresent) 1 else 0) + (if (description.asKnown().isPresent) 1 else 0) + (if (email.asKnown().isPresent) 1 else 0) + (if (icon.asKnown().isPresent) 1 else 0) + (if (inheritContacts.asKnown().isPresent) 1 else 0) + (if (inheritTcrBrand.asKnown().isPresent) 1 else 0) + (if (inheritTcrCampaign.asKnown().isPresent) 1 else 0) + (if (inheritTemplates.asKnown().isPresent) 1 else 0) + (if (name.asKnown().isPresent) 1 else 0) + (if (organizationId.asKnown().isPresent) 1 else 0) + (if (sendingPhoneNumber.asKnown().isPresent) 1 else 0) + (if (sendingPhoneNumberProfileId.asKnown().isPresent) 1 else 0) + (if (sendingWhatsappNumberProfileId.asKnown().isPresent) 1 else 0) + (if (shortName.asKnown().isPresent) 1 else 0) + (status.asKnown().getOrNull()?.validity() ?: 0) + (if (updatedAt.asKnown().isPresent) 1 else 0) + (if (wabaId.asKnown().isPresent) 1 else 0) + (if (whatsappPhoneNumber.asKnown().isPresent) 1 else 0)

    /** Legacy field. Live profile responses leave it unset for every billing model. */
    @JsonDeserialize(using = BillingContact.Deserializer::class)
    @JsonSerialize(using = BillingContact.Serializer::class)
    class BillingContact private constructor(
        private val billingContact: BillingContact? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /** Billing contact info returned in profile responses */
        fun billingContact(): Optional<BillingContact> = Optional.ofNullable(billingContact)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isBillingContact(): Boolean = billingContact != null

        fun isJsonValue(): Boolean = jsonValue != null

        /** Billing contact info returned in profile responses */
        fun asBillingContact(): BillingContact = billingContact.getOrThrow("billingContact")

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
         * Optional<String> result = billingContact.accept(new BillingContact.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitBillingContact(BillingContact billingContact) {
         *         return Optional.of(billingContact.toString());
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
                billingContact != null -> visitor.visitBillingContact(billingContact)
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
        fun validate(): BillingContact =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitBillingContact(billingContact: BillingContact) {
                      billingContact.validate()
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
                override fun visitBillingContact(billingContact: BillingContact) = billingContact.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is BillingContact && billingContact == other.billingContact && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(billingContact, jsonValue)

        override fun toString(): String =
            when {
                billingContact != null -> "BillingContact{billingContact=$billingContact}"
                jsonValue != null -> "BillingContact{jsonValue=$jsonValue}"
                _json != null -> "BillingContact{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid BillingContact")
            }

        companion object {

            /** Billing contact info returned in profile responses */
            @JvmStatic
            fun ofBillingContact(billingContact: BillingContact) = BillingContact(billingContact = billingContact)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = BillingContact(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [BillingContact] to a value of type [T]. */
        interface Visitor<out T> {

            /** Billing contact info returned in profile responses */
            fun visitBillingContact(billingContact: BillingContact): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [BillingContact] to a value of type [T].
             *
             * An instance of [BillingContact] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown BillingContact: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<BillingContact>(BillingContact::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): BillingContact {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<BillingContact>())
                          ?.let {
                              BillingContact(billingContact = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              BillingContact(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> BillingContact(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<BillingContact>(BillingContact::class) {

            override fun serialize(value: BillingContact, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.billingContact != null -> generator.writeObject(value.billingContact)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid BillingContact")
              }
            }
        }
    }

    /**
     * Brand associated with this profile. Null if no brand has been configured yet.
     * Includes KYC information and TCR registration status.
     */
    @JsonDeserialize(using = Brand.Deserializer::class)
    @JsonSerialize(using = Brand.Serializer::class)
    class Brand private constructor(
        private val withKyc: BrandWithKyc? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /** Brand response with nested contact, business, and compliance sections — mirrors the request structure. */
        fun withKyc(): Optional<BrandWithKyc> = Optional.ofNullable(withKyc)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isWithKyc(): Boolean = withKyc != null

        fun isJsonValue(): Boolean = jsonValue != null

        /** Brand response with nested contact, business, and compliance sections — mirrors the request structure. */
        fun asWithKyc(): BrandWithKyc = withKyc.getOrThrow("withKyc")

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
         * Optional<String> result = brand.accept(new Brand.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitWithKyc(BrandWithKyc withKyc) {
         *         return Optional.of(withKyc.toString());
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
                withKyc != null -> visitor.visitWithKyc(withKyc)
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
        fun validate(): Brand =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitWithKyc(withKyc: BrandWithKyc) {
                      withKyc.validate()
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
                override fun visitWithKyc(withKyc: BrandWithKyc) = withKyc.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Brand && withKyc == other.withKyc && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(withKyc, jsonValue)

        override fun toString(): String =
            when {
                withKyc != null -> "Brand{withKyc=$withKyc}"
                jsonValue != null -> "Brand{jsonValue=$jsonValue}"
                _json != null -> "Brand{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Brand")
            }

        companion object {

            /** Brand response with nested contact, business, and compliance sections — mirrors the request structure. */
            @JvmStatic
            fun ofWithKyc(withKyc: BrandWithKyc) = Brand(withKyc = withKyc)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Brand(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Brand] to a value of type [T]. */
        interface Visitor<out T> {

            /** Brand response with nested contact, business, and compliance sections — mirrors the request structure. */
            fun visitWithKyc(withKyc: BrandWithKyc): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Brand] to a value of type [T].
             *
             * An instance of [Brand] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Brand: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Brand>(Brand::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Brand {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<BrandWithKyc>())
                          ?.let {
                              Brand(withKyc = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Brand(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Brand(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Brand>(Brand::class) {

            override fun serialize(value: Brand, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.withKyc != null -> generator.writeObject(value.withKyc)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Brand")
              }
            }
        }
    }

    /** Profile setup status: incomplete, processing, pending_review or approved. */
    class Status @JsonCreator private constructor(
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

            @JvmField val INCOMPLETE = of("incomplete")

            @JvmField val PROCESSING = of("processing")

            @JvmField val PENDING_REVIEW = of("pending_review")

            @JvmField val APPROVED = of("approved")

            @JvmStatic fun of(value: String) = Status(JsonField.of(value))
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            INCOMPLETE,
            PROCESSING,
            PENDING_REVIEW,
            APPROVED,
        }

        /**
         * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Status] can contain an unknown value in a couple of cases:
         *
         * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
         *   an older version than the API, then the API may respond with new members that the SDK is unaware
         *   of.
         *
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            INCOMPLETE,
            PROCESSING,
            PENDING_REVIEW,
            APPROVED,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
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
                INCOMPLETE -> Value.INCOMPLETE
                PROCESSING -> Value.PROCESSING
                PENDING_REVIEW -> Value.PENDING_REVIEW
                APPROVED -> Value.APPROVED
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
                INCOMPLETE -> Known.INCOMPLETE
                PROCESSING -> Known.PROCESSING
                PENDING_REVIEW -> Known.PENDING_REVIEW
                APPROVED -> Known.APPROVED
                else -> throw SentInvalidDataException("Unknown Status: $value")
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
        fun validate(): Status =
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

          return other is Status && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is ProfileDetail && id == other.id && allowContactSharing == other.allowContactSharing && allowNumberChangeDuringOnboarding == other.allowNumberChangeDuringOnboarding && allowTemplateSharing == other.allowTemplateSharing && billingContact == other.billingContact && billingModel == other.billingModel && brand == other.brand && createdAt == other.createdAt && description == other.description && email == other.email && icon == other.icon && inheritContacts == other.inheritContacts && inheritTcrBrand == other.inheritTcrBrand && inheritTcrCampaign == other.inheritTcrCampaign && inheritTemplates == other.inheritTemplates && name == other.name && organizationId == other.organizationId && sendingPhoneNumber == other.sendingPhoneNumber && sendingPhoneNumberProfileId == other.sendingPhoneNumberProfileId && sendingWhatsappNumberProfileId == other.sendingWhatsappNumberProfileId && shortName == other.shortName && status == other.status && updatedAt == other.updatedAt && wabaId == other.wabaId && whatsappPhoneNumber == other.whatsappPhoneNumber && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(id, allowContactSharing, allowNumberChangeDuringOnboarding, allowTemplateSharing, billingContact, billingModel, brand, createdAt, description, email, icon, inheritContacts, inheritTcrBrand, inheritTcrCampaign, inheritTemplates, name, organizationId, sendingPhoneNumber, sendingPhoneNumberProfileId, sendingWhatsappNumberProfileId, shortName, status, updatedAt, wabaId, whatsappPhoneNumber, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "ProfileDetail{id=$id, allowContactSharing=$allowContactSharing, allowNumberChangeDuringOnboarding=$allowNumberChangeDuringOnboarding, allowTemplateSharing=$allowTemplateSharing, billingContact=$billingContact, billingModel=$billingModel, brand=$brand, createdAt=$createdAt, description=$description, email=$email, icon=$icon, inheritContacts=$inheritContacts, inheritTcrBrand=$inheritTcrBrand, inheritTcrCampaign=$inheritTcrCampaign, inheritTemplates=$inheritTemplates, name=$name, organizationId=$organizationId, sendingPhoneNumber=$sendingPhoneNumber, sendingPhoneNumberProfileId=$sendingPhoneNumberProfileId, sendingWhatsappNumberProfileId=$sendingWhatsappNumberProfileId, shortName=$shortName, status=$status, updatedAt=$updatedAt, wabaId=$wabaId, whatsappPhoneNumber=$whatsappPhoneNumber, additionalProperties=$additionalProperties}"
}
