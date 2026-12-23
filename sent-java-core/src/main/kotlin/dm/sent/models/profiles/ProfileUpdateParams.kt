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
import dm.sent.core.Params
import dm.sent.core.allMaxBy
import dm.sent.core.getOrThrow
import dm.sent.core.http.Headers
import dm.sent.core.http.QueryParams
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.profiles.BillingContactInfo
import dm.sent.models.profiles.BrandsBrandData
import dm.sent.models.profiles.PaymentDetails
import dm.sent.models.profiles.ProfileUpdateParams
import dm.sent.models.webhooks.MutationRequest
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * **Deprecated.** This endpoint is replaced by `/v3/sender-profiles` and will be removed in a future release. It still behaves exactly as before, so nothing needs to change today — but new integrations should use `/v3/sender-profiles`, which models a profile's markets, compliance, brand, campaigns and billing explicitly.
 *
 * Updates a profile's configuration and settings. Requires admin role in the organization: a signed-in admin, or an API key issued with the admin role. Supply at least one supported change. An SMS number can be changed on its own. Number transfers involve separate operations. If release or association fails, other profile edits may already be saved and the old number may have been released. Check assignments before retrying. Replace an existing US SMS sender with a US number. Blank SMS input is ignored. Set `short_name` to `""` to clear it. Omission, null and whitespace-only input leave it unchanged.
 *
 * ## Brand Management
 *
 * Include the optional `brand` field to create or update the brand associated with this profile. The brand holds KYC and TCR compliance data (legal business info, contact details, messaging vertical). Once a brand has been submitted to TCR it cannot be modified. Setting `inherit_tcr_brand: true` and providing `brand` in the same request is not allowed.
 *
 * ## Payment Details
 *
 * Only `billing_model` changes billing. Switching to `profile` or `profile_and_organization` requires `billing_contact`. It is validated for compatibility but does not change the invoice recipient. A request with only `billing_contact` returns `400`. Do not send `payment_details`: this route does not register a card. Manage payment methods in the dashboard.
 *
 * ## Deprecated fields
 *
 * `sending_phone_number_profile_id` and `sending_whatsapp_number_profile_id` are **accepted and ignored**. Sender borrowing is gone: a profile cannot send from another profile's number, because two profiles behind one sender makes an inbound reply and a delivery receipt ambiguous about whose they are.
 *
 * Neither field counts as a change. Sending only retired fields returns `400`. Both read back as `null`.
 *
 * Give the profile a sender of its own instead — `POST /v3/channels/sms` or `POST /v3/channels/whatsapp`, sent with the `x-profile-id` header naming it.
 */
@Deprecated("deprecated")
class ProfileUpdateParams private constructor(
    private val profileId: String?,
    private val idempotencyKey: String?,
    private val xProfileId: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,

) : Params {

    fun profileId(): Optional<String> = Optional.ofNullable(profileId)

    fun idempotencyKey(): Optional<String> = Optional.ofNullable(idempotencyKey)

    fun xProfileId(): Optional<String> = Optional.ofNullable(xProfileId)

    /**
     * Set to true to simulate this change. Validation can read live data. Rate limits and replay handling still apply.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun sandbox(): Optional<Boolean> = body.sandbox()

    /**
     * Deprecated. Accepted and ignored. Contact and template sharing between sender profiles is gone
     * — a profile sees only what it owns, and the organization still sees all of its profiles' contacts and
     * templates through read-time widening. The four columns behind these flags were dropped by
     * M260720120000.
     *
     * Retired the same way as SendingPhoneNumberProfileId, and for the same reason: the
     * properties stay bound so an SDK that assigns them keeps compiling, and a 400 would break a
     * working integration over a capability that is gone regardless. Every profile reports all four as
     * false, so a caller that checks its own write can see it did not take.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    @Deprecated("deprecated")
    fun allowContactSharing(): Optional<Boolean> = body.allowContactSharing()

    /**
     * Whether number changes are allowed during onboarding (optional)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun allowNumberChangeDuringOnboarding(): Optional<Boolean> = body.allowNumberChangeDuringOnboarding()

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    @Deprecated("deprecated")
    fun allowTemplateSharing(): Optional<Boolean> = body.allowTemplateSharing()

    /**
     * Required when switching to profile or profile_and_organization. Validated but never saved.
     * A request with only this field returns 400, including in sandbox.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun billingContact(): Optional<BillingContact> = body.billingContact()

    /**
     * Billing model: profile, organization, or profile_and_organization (optional).
     * Switching to either profile billing model requires billing_contact.
     * - "organization": the organization's billing details are used; no profile-level billing info needed.
     * - "profile": the profile is billed independently.
     * - "profile_and_organization": the profile is billed first with the organization as fallback.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun billingModel(): Optional<BillingModel> = body.billingModel()

    /**
     * Brand and KYC information for this profile (optional).
     * When provided, creates or updates the brand associated with this profile.
     * Cannot be set when inherit_tcr_brand is true.
     * Once a brand has been submitted to TCR it cannot be modified.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun brand(): Optional<Brand> = body.brand()

    /**
     * Profile description (optional)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun description(): Optional<String> = body.description()

    /**
     * Profile icon URL (optional)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun icon(): Optional<String> = body.icon()

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    @Deprecated("deprecated")
    fun inheritContacts(): Optional<Boolean> = body.inheritContacts()

    /**
     * Whether this profile inherits TCR brand from organization (optional)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun inheritTcrBrand(): Optional<Boolean> = body.inheritTcrBrand()

    /**
     * Whether this profile inherits TCR campaign from organization (optional)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun inheritTcrCampaign(): Optional<Boolean> = body.inheritTcrCampaign()

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    @Deprecated("deprecated")
    fun inheritTemplates(): Optional<Boolean> = body.inheritTemplates()

    /**
     * Profile name (optional)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun name(): Optional<String> = body.name()

    /**
     * Deprecated. Omit this field. No card is registered or forwarded to a payment processor.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    @Deprecated("deprecated")
    fun paymentDetails(): Optional<PaymentDetails> = body.paymentDetails()

    /**
     * Direct phone number for SMS sending (optional). Replace a US sender with another US number.
     * Blank input leaves the current number in place and does not count as a change.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun sendingPhoneNumber(): Optional<String> = body.sendingPhoneNumber()

    /**
     * Deprecated. Accepted and ignored. Sender borrowing is gone: a profile cannot send from another
     * profile's SMS number. This field reads back as null. A request with only retired fields returns 400.
     *
     * Give the profile a sender of its own instead: POST /v3/channels/sms with the
     * x-profile-id header naming it.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    @Deprecated("deprecated")
    fun sendingPhoneNumberProfileId(): Optional<String> = body.sendingPhoneNumberProfileId()

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    @Deprecated("deprecated")
    fun sendingWhatsappNumberProfileId(): Optional<String> = body.sendingWhatsappNumberProfileId()

    /**
     * Set to an empty string to clear. Omit or send null to leave unchanged. A new name must be
     * 3–11 ASCII letters, digits and spaces, including at least one letter. Whitespace alone is ignored.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun shortName(): Optional<String> = body.shortName()

    /**
     * Direct phone number for WhatsApp sending (optional)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun whatsappPhoneNumber(): Optional<String> = body.whatsappPhoneNumber()

    /**
     * Returns the raw JSON value of [sandbox].
     *
     * Unlike [sandbox], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _sandbox(): JsonField<Boolean> = body._sandbox()

    /**
     * Returns the raw JSON value of [allowContactSharing].
     *
     * Unlike [allowContactSharing], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("deprecated")
    fun _allowContactSharing(): JsonField<Boolean> = body._allowContactSharing()

    /**
     * Returns the raw JSON value of [allowNumberChangeDuringOnboarding].
     *
     * Unlike [allowNumberChangeDuringOnboarding], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _allowNumberChangeDuringOnboarding(): JsonField<Boolean> = body._allowNumberChangeDuringOnboarding()

    /**
     * Returns the raw JSON value of [allowTemplateSharing].
     *
     * Unlike [allowTemplateSharing], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("deprecated")
    fun _allowTemplateSharing(): JsonField<Boolean> = body._allowTemplateSharing()

    /**
     * Returns the raw JSON value of [billingContact].
     *
     * Unlike [billingContact], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _billingContact(): JsonField<BillingContact> = body._billingContact()

    /**
     * Returns the raw JSON value of [billingModel].
     *
     * Unlike [billingModel], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _billingModel(): JsonField<BillingModel> = body._billingModel()

    /**
     * Returns the raw JSON value of [brand].
     *
     * Unlike [brand], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _brand(): JsonField<Brand> = body._brand()

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _description(): JsonField<String> = body._description()

    /**
     * Returns the raw JSON value of [icon].
     *
     * Unlike [icon], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _icon(): JsonField<String> = body._icon()

    /**
     * Returns the raw JSON value of [inheritContacts].
     *
     * Unlike [inheritContacts], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("deprecated")
    fun _inheritContacts(): JsonField<Boolean> = body._inheritContacts()

    /**
     * Returns the raw JSON value of [inheritTcrBrand].
     *
     * Unlike [inheritTcrBrand], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _inheritTcrBrand(): JsonField<Boolean> = body._inheritTcrBrand()

    /**
     * Returns the raw JSON value of [inheritTcrCampaign].
     *
     * Unlike [inheritTcrCampaign], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _inheritTcrCampaign(): JsonField<Boolean> = body._inheritTcrCampaign()

    /**
     * Returns the raw JSON value of [inheritTemplates].
     *
     * Unlike [inheritTemplates], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("deprecated")
    fun _inheritTemplates(): JsonField<Boolean> = body._inheritTemplates()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    /**
     * Returns the raw JSON value of [paymentDetails].
     *
     * Unlike [paymentDetails], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("deprecated")
    fun _paymentDetails(): JsonField<PaymentDetails> = body._paymentDetails()

    /**
     * Returns the raw JSON value of [sendingPhoneNumber].
     *
     * Unlike [sendingPhoneNumber], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _sendingPhoneNumber(): JsonField<String> = body._sendingPhoneNumber()

    /**
     * Returns the raw JSON value of [sendingPhoneNumberProfileId].
     *
     * Unlike [sendingPhoneNumberProfileId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("deprecated")
    fun _sendingPhoneNumberProfileId(): JsonField<String> = body._sendingPhoneNumberProfileId()

    /**
     * Returns the raw JSON value of [sendingWhatsappNumberProfileId].
     *
     * Unlike [sendingWhatsappNumberProfileId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("deprecated")
    fun _sendingWhatsappNumberProfileId(): JsonField<String> = body._sendingWhatsappNumberProfileId()

    /**
     * Returns the raw JSON value of [shortName].
     *
     * Unlike [shortName], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _shortName(): JsonField<String> = body._shortName()

    /**
     * Returns the raw JSON value of [whatsappPhoneNumber].
     *
     * Unlike [whatsappPhoneNumber], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _whatsappPhoneNumber(): JsonField<String> = body._whatsappPhoneNumber()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic
        fun none(): ProfileUpdateParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [ProfileUpdateParams]. */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [ProfileUpdateParams]. */
    class Builder internal constructor() {

        private var profileId: String? = null
        private var idempotencyKey: String? = null
        private var xProfileId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(profileUpdateParams: ProfileUpdateParams) =
            apply {
                profileId = profileUpdateParams.profileId
                idempotencyKey = profileUpdateParams.idempotencyKey
                xProfileId = profileUpdateParams.xProfileId
                body = profileUpdateParams.body.toBuilder()
                additionalHeaders = profileUpdateParams.additionalHeaders.toBuilder()
                additionalQueryParams = profileUpdateParams.additionalQueryParams.toBuilder()
            }

        fun profileId(profileId: String?) =
            apply {
                this.profileId = profileId
            }

        /** Alias for calling [Builder.profileId] with `profileId.orElse(null)`. */
        fun profileId(profileId: Optional<String>) = profileId(profileId.getOrNull())

        fun idempotencyKey(idempotencyKey: String?) =
            apply {
                this.idempotencyKey = idempotencyKey
            }

        /** Alias for calling [Builder.idempotencyKey] with `idempotencyKey.orElse(null)`. */
        fun idempotencyKey(idempotencyKey: Optional<String>) = idempotencyKey(idempotencyKey.getOrNull())

        fun xProfileId(xProfileId: String?) =
            apply {
                this.xProfileId = xProfileId
            }

        /** Alias for calling [Builder.xProfileId] with `xProfileId.orElse(null)`. */
        fun xProfileId(xProfileId: Optional<String>) = xProfileId(xProfileId.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately. Otherwise,
         * it's more convenient to use the top-level setters instead:
         * - [sandbox]
         * - [allowContactSharing]
         * - [allowNumberChangeDuringOnboarding]
         * - [allowTemplateSharing]
         * - [billingContact]
         * - etc.
         */
        fun body(body: Body) =
            apply {
                this.body = body.toBuilder()
            }

        /** Set to true to simulate this change. Validation can read live data. Rate limits and replay handling still apply. */
        fun sandbox(sandbox: Boolean) =
            apply {
                body.sandbox(sandbox)
            }

        /**
         * Sets [Builder.sandbox] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sandbox] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sandbox(sandbox: JsonField<Boolean>) =
            apply {
                body.sandbox(sandbox)
            }

        /**
         * Deprecated. Accepted and ignored. Contact and template sharing between sender profiles is gone
         * — a profile sees only what it owns, and the organization still sees all of its profiles' contacts and
         * templates through read-time widening. The four columns behind these flags were dropped by
         * M260720120000.
         *
         * Retired the same way as SendingPhoneNumberProfileId, and for the same reason: the
         * properties stay bound so an SDK that assigns them keeps compiling, and a 400 would break a
         * working integration over a capability that is gone regardless. Every profile reports all four as
         * false, so a caller that checks its own write can see it did not take.
         */
        @Deprecated("deprecated")
        fun allowContactSharing(allowContactSharing: Boolean?) =
            apply {
                body.allowContactSharing(allowContactSharing)
            }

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
                body.allowContactSharing(allowContactSharing)
            }

        /** Whether number changes are allowed during onboarding (optional) */
        fun allowNumberChangeDuringOnboarding(allowNumberChangeDuringOnboarding: Boolean?) =
            apply {
                body.allowNumberChangeDuringOnboarding(allowNumberChangeDuringOnboarding)
            }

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
                body.allowNumberChangeDuringOnboarding(allowNumberChangeDuringOnboarding)
            }

        @Deprecated("deprecated")
        fun allowTemplateSharing(allowTemplateSharing: Boolean?) =
            apply {
                body.allowTemplateSharing(allowTemplateSharing)
            }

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
                body.allowTemplateSharing(allowTemplateSharing)
            }

        /**
         * Required when switching to profile or profile_and_organization. Validated but never saved.
         * A request with only this field returns 400, including in sandbox.
         */
        fun billingContact(billingContact: BillingContact?) =
            apply {
                body.billingContact(billingContact)
            }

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
                body.billingContact(billingContact)
            }

        /** Alias for calling [billingContact] with `BillingContact.ofInfo(info)`. */
        fun billingContact(info: BillingContactInfo) =
            apply {
                body.billingContact(info)
            }

        /** Alias for calling [billingContact] with `BillingContact.ofJsonValue(jsonValue)`. */
        fun billingContact(jsonValue: JsonValue) =
            apply {
                body.billingContact(jsonValue)
            }

        /**
         * Billing model: profile, organization, or profile_and_organization (optional).
         * Switching to either profile billing model requires billing_contact.
         * - "organization": the organization's billing details are used; no profile-level billing info needed.
         * - "profile": the profile is billed independently.
         * - "profile_and_organization": the profile is billed first with the organization as fallback.
         */
        fun billingModel(billingModel: BillingModel?) =
            apply {
                body.billingModel(billingModel)
            }

        /** Alias for calling [Builder.billingModel] with `billingModel.orElse(null)`. */
        fun billingModel(billingModel: Optional<BillingModel>) = billingModel(billingModel.getOrNull())

        /**
         * Sets [Builder.billingModel] to an arbitrary JSON value.
         *
         * You should usually call [Builder.billingModel] with a well-typed [BillingModel] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun billingModel(billingModel: JsonField<BillingModel>) =
            apply {
                body.billingModel(billingModel)
            }

        /**
         * Brand and KYC information for this profile (optional).
         * When provided, creates or updates the brand associated with this profile.
         * Cannot be set when inherit_tcr_brand is true.
         * Once a brand has been submitted to TCR it cannot be modified.
         */
        fun brand(brand: Brand?) =
            apply {
                body.brand(brand)
            }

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
                body.brand(brand)
            }

        /** Alias for calling [brand] with `Brand.ofBrandsBrandData(brandsBrandData)`. */
        fun brand(brandsBrandData: BrandsBrandData) =
            apply {
                body.brand(brandsBrandData)
            }

        /** Alias for calling [brand] with `Brand.ofJsonValue(jsonValue)`. */
        fun brand(jsonValue: JsonValue) =
            apply {
                body.brand(jsonValue)
            }

        /** Profile description (optional) */
        fun description(description: String?) =
            apply {
                body.description(description)
            }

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
                body.description(description)
            }

        /** Profile icon URL (optional) */
        fun icon(icon: String?) =
            apply {
                body.icon(icon)
            }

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
                body.icon(icon)
            }

        @Deprecated("deprecated")
        fun inheritContacts(inheritContacts: Boolean?) =
            apply {
                body.inheritContacts(inheritContacts)
            }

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
                body.inheritContacts(inheritContacts)
            }

        /** Whether this profile inherits TCR brand from organization (optional) */
        fun inheritTcrBrand(inheritTcrBrand: Boolean?) =
            apply {
                body.inheritTcrBrand(inheritTcrBrand)
            }

        /**
         * Alias for [Builder.inheritTcrBrand].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun inheritTcrBrand(inheritTcrBrand: Boolean) = inheritTcrBrand(inheritTcrBrand as Boolean?)

        /** Alias for calling [Builder.inheritTcrBrand] with `inheritTcrBrand.orElse(null)`. */
        fun inheritTcrBrand(inheritTcrBrand: Optional<Boolean>) = inheritTcrBrand(inheritTcrBrand.getOrNull())

        /**
         * Sets [Builder.inheritTcrBrand] to an arbitrary JSON value.
         *
         * You should usually call [Builder.inheritTcrBrand] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun inheritTcrBrand(inheritTcrBrand: JsonField<Boolean>) =
            apply {
                body.inheritTcrBrand(inheritTcrBrand)
            }

        /** Whether this profile inherits TCR campaign from organization (optional) */
        fun inheritTcrCampaign(inheritTcrCampaign: Boolean?) =
            apply {
                body.inheritTcrCampaign(inheritTcrCampaign)
            }

        /**
         * Alias for [Builder.inheritTcrCampaign].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun inheritTcrCampaign(inheritTcrCampaign: Boolean) = inheritTcrCampaign(inheritTcrCampaign as Boolean?)

        /** Alias for calling [Builder.inheritTcrCampaign] with `inheritTcrCampaign.orElse(null)`. */
        fun inheritTcrCampaign(inheritTcrCampaign: Optional<Boolean>) = inheritTcrCampaign(inheritTcrCampaign.getOrNull())

        /**
         * Sets [Builder.inheritTcrCampaign] to an arbitrary JSON value.
         *
         * You should usually call [Builder.inheritTcrCampaign] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun inheritTcrCampaign(inheritTcrCampaign: JsonField<Boolean>) =
            apply {
                body.inheritTcrCampaign(inheritTcrCampaign)
            }

        @Deprecated("deprecated")
        fun inheritTemplates(inheritTemplates: Boolean?) =
            apply {
                body.inheritTemplates(inheritTemplates)
            }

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
                body.inheritTemplates(inheritTemplates)
            }

        /** Profile name (optional) */
        fun name(name: String?) =
            apply {
                body.name(name)
            }

        /** Alias for calling [Builder.name] with `name.orElse(null)`. */
        fun name(name: Optional<String>) = name(name.getOrNull())

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun name(name: JsonField<String>) =
            apply {
                body.name(name)
            }

        /** Deprecated. Omit this field. No card is registered or forwarded to a payment processor. */
        @Deprecated("deprecated")
        fun paymentDetails(paymentDetails: PaymentDetails?) =
            apply {
                body.paymentDetails(paymentDetails)
            }

        /** Alias for calling [Builder.paymentDetails] with `paymentDetails.orElse(null)`. */
        @Deprecated("deprecated")
        fun paymentDetails(paymentDetails: Optional<PaymentDetails>) = paymentDetails(paymentDetails.getOrNull())

        /**
         * Sets [Builder.paymentDetails] to an arbitrary JSON value.
         *
         * You should usually call [Builder.paymentDetails] with a well-typed [PaymentDetails] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        @Deprecated("deprecated")
        fun paymentDetails(paymentDetails: JsonField<PaymentDetails>) =
            apply {
                body.paymentDetails(paymentDetails)
            }

        /** Alias for calling [Builder.paymentDetails] with `PaymentDetails.ofPaymentDetails(paymentDetails)`. */
        @Deprecated("deprecated")
        fun paymentDetails(paymentDetails: PaymentDetails) =
            apply {
                body.paymentDetails(paymentDetails)
            }

        /** Alias for calling [paymentDetails] with `PaymentDetails.ofJsonValue(jsonValue)`. */
        @Deprecated("deprecated")
        fun paymentDetails(jsonValue: JsonValue) =
            apply {
                body.paymentDetails(jsonValue)
            }

        /**
         * Direct phone number for SMS sending (optional). Replace a US sender with another US number.
         * Blank input leaves the current number in place and does not count as a change.
         */
        fun sendingPhoneNumber(sendingPhoneNumber: String?) =
            apply {
                body.sendingPhoneNumber(sendingPhoneNumber)
            }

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
                body.sendingPhoneNumber(sendingPhoneNumber)
            }

        /**
         * Deprecated. Accepted and ignored. Sender borrowing is gone: a profile cannot send from another
         * profile's SMS number. This field reads back as null. A request with only retired fields returns 400.
         *
         * Give the profile a sender of its own instead: POST /v3/channels/sms with the
         * x-profile-id header naming it.
         */
        @Deprecated("deprecated")
        fun sendingPhoneNumberProfileId(sendingPhoneNumberProfileId: String?) =
            apply {
                body.sendingPhoneNumberProfileId(sendingPhoneNumberProfileId)
            }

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
                body.sendingPhoneNumberProfileId(sendingPhoneNumberProfileId)
            }

        @Deprecated("deprecated")
        fun sendingWhatsappNumberProfileId(sendingWhatsappNumberProfileId: String?) =
            apply {
                body.sendingWhatsappNumberProfileId(sendingWhatsappNumberProfileId)
            }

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
                body.sendingWhatsappNumberProfileId(sendingWhatsappNumberProfileId)
            }

        /**
         * Set to an empty string to clear. Omit or send null to leave unchanged. A new name must be
         * 3–11 ASCII letters, digits and spaces, including at least one letter. Whitespace alone is ignored.
         */
        fun shortName(shortName: String?) =
            apply {
                body.shortName(shortName)
            }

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
                body.shortName(shortName)
            }

        /** Direct phone number for WhatsApp sending (optional) */
        fun whatsappPhoneNumber(whatsappPhoneNumber: String?) =
            apply {
                body.whatsappPhoneNumber(whatsappPhoneNumber)
            }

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
                body.whatsappPhoneNumber(whatsappPhoneNumber)
            }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.additionalProperties(additionalBodyProperties)
            }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) =
            apply {
                body.putAdditionalProperty(
                  key, value
                )
            }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) =
            apply {
                body.removeAdditionalProperty(key)
            }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) =
            apply {
                body.removeAllAdditionalProperties(keys)
            }

        fun additionalHeaders(additionalHeaders: Headers) =
            apply {
                this.additionalHeaders.clear()
                putAllAdditionalHeaders(additionalHeaders)
            }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) =
            apply {
                this.additionalHeaders.clear()
                putAllAdditionalHeaders(additionalHeaders)
            }

        fun putAdditionalHeader(name: String, value: String) =
            apply {
                additionalHeaders.put(name, value)
            }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) =
            apply {
                additionalHeaders.put(name, values)
            }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) =
            apply {
                this.additionalHeaders.putAll(additionalHeaders)
            }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) =
            apply {
                this.additionalHeaders.putAll(additionalHeaders)
            }

        fun replaceAdditionalHeaders(name: String, value: String) =
            apply {
                additionalHeaders.replace(name, value)
            }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) =
            apply {
                additionalHeaders.replace(name, values)
            }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) =
            apply {
                this.additionalHeaders.replaceAll(additionalHeaders)
            }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) =
            apply {
                this.additionalHeaders.replaceAll(additionalHeaders)
            }

        fun removeAdditionalHeaders(name: String) =
            apply {
                additionalHeaders.remove(name)
            }

        fun removeAllAdditionalHeaders(names: Set<String>) =
            apply {
                additionalHeaders.removeAll(names)
            }

        fun additionalQueryParams(additionalQueryParams: QueryParams) =
            apply {
                this.additionalQueryParams.clear()
                putAllAdditionalQueryParams(additionalQueryParams)
            }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.clear()
                putAllAdditionalQueryParams(additionalQueryParams)
            }

        fun putAdditionalQueryParam(key: String, value: String) =
            apply {
                additionalQueryParams.put(key, value)
            }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) =
            apply {
                additionalQueryParams.put(key, values)
            }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) =
            apply {
                additionalQueryParams.replace(key, value)
            }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) =
            apply {
                additionalQueryParams.replace(key, values)
            }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) =
            apply {
                additionalQueryParams.remove(key)
            }

        fun removeAllAdditionalQueryParams(keys: Set<String>) =
            apply {
                additionalQueryParams.removeAll(keys)
            }

        /**
         * Returns an immutable instance of [ProfileUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ProfileUpdateParams =
            ProfileUpdateParams(
              profileId,
              idempotencyKey,
              xProfileId,
              body.build(),
              additionalHeaders.build(),
              additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> profileId ?: ""
            else -> ""
        }

    override fun _headers(): Headers =
        Headers.builder()
            .apply {
                idempotencyKey?.let { put("Idempotency-Key", it) }
                xProfileId?.let { put("x-profile-id", it) }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams = additionalQueryParams

    /** Request to update a profile */
    class Body @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val sandbox: JsonField<Boolean>,
        private val allowContactSharing: JsonField<Boolean>,
        private val allowNumberChangeDuringOnboarding: JsonField<Boolean>,
        private val allowTemplateSharing: JsonField<Boolean>,
        private val billingContact: JsonField<BillingContact>,
        private val billingModel: JsonField<BillingModel>,
        private val brand: JsonField<Brand>,
        private val description: JsonField<String>,
        private val icon: JsonField<String>,
        private val inheritContacts: JsonField<Boolean>,
        private val inheritTcrBrand: JsonField<Boolean>,
        private val inheritTcrCampaign: JsonField<Boolean>,
        private val inheritTemplates: JsonField<Boolean>,
        private val name: JsonField<String>,
        private val paymentDetails: JsonField<PaymentDetails>,
        private val sendingPhoneNumber: JsonField<String>,
        private val sendingPhoneNumberProfileId: JsonField<String>,
        private val sendingWhatsappNumberProfileId: JsonField<String>,
        private val shortName: JsonField<String>,
        private val whatsappPhoneNumber: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("sandbox") @ExcludeMissing sandbox: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("allow_contact_sharing") @ExcludeMissing allowContactSharing: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("allow_number_change_during_onboarding") @ExcludeMissing allowNumberChangeDuringOnboarding: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("allow_template_sharing") @ExcludeMissing allowTemplateSharing: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("billing_contact") @ExcludeMissing billingContact: JsonField<BillingContact> = JsonMissing.of(),
            @JsonProperty("billing_model") @ExcludeMissing billingModel: JsonField<BillingModel> = JsonMissing.of(),
            @JsonProperty("brand") @ExcludeMissing brand: JsonField<Brand> = JsonMissing.of(),
            @JsonProperty("description") @ExcludeMissing description: JsonField<String> = JsonMissing.of(),
            @JsonProperty("icon") @ExcludeMissing icon: JsonField<String> = JsonMissing.of(),
            @JsonProperty("inherit_contacts") @ExcludeMissing inheritContacts: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("inherit_tcr_brand") @ExcludeMissing inheritTcrBrand: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("inherit_tcr_campaign") @ExcludeMissing inheritTcrCampaign: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("inherit_templates") @ExcludeMissing inheritTemplates: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("payment_details") @ExcludeMissing paymentDetails: JsonField<PaymentDetails> = JsonMissing.of(),
            @JsonProperty("sending_phone_number") @ExcludeMissing sendingPhoneNumber: JsonField<String> = JsonMissing.of(),
            @JsonProperty("sending_phone_number_profile_id") @ExcludeMissing sendingPhoneNumberProfileId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("sending_whatsapp_number_profile_id") @ExcludeMissing sendingWhatsappNumberProfileId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("short_name") @ExcludeMissing shortName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("whatsapp_phone_number") @ExcludeMissing whatsappPhoneNumber: JsonField<String> = JsonMissing.of()
        ) : this(
          sandbox,
          allowContactSharing,
          allowNumberChangeDuringOnboarding,
          allowTemplateSharing,
          billingContact,
          billingModel,
          brand,
          description,
          icon,
          inheritContacts,
          inheritTcrBrand,
          inheritTcrCampaign,
          inheritTemplates,
          name,
          paymentDetails,
          sendingPhoneNumber,
          sendingPhoneNumberProfileId,
          sendingWhatsappNumberProfileId,
          shortName,
          whatsappPhoneNumber,
          mutableMapOf(),
        )

        fun toMutationRequest(): MutationRequest =
            MutationRequest.builder()
                .sandbox(sandbox)
                .build()

        /**
         * Set to true to simulate this change. Validation can read live data. Rate limits and replay handling still apply.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun sandbox(): Optional<Boolean> = sandbox.getOptional("sandbox")

        /**
         * Deprecated. Accepted and ignored. Contact and template sharing between sender profiles is gone
         * — a profile sees only what it owns, and the organization still sees all of its profiles' contacts and
         * templates through read-time widening. The four columns behind these flags were dropped by
         * M260720120000.
         *
         * Retired the same way as SendingPhoneNumberProfileId, and for the same reason: the
         * properties stay bound so an SDK that assigns them keeps compiling, and a 400 would break a
         * working integration over a capability that is gone regardless. Every profile reports all four as
         * false, so a caller that checks its own write can see it did not take.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        @Deprecated("deprecated")
        fun allowContactSharing(): Optional<Boolean> = allowContactSharing.getOptional("allow_contact_sharing")

        /**
         * Whether number changes are allowed during onboarding (optional)
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun allowNumberChangeDuringOnboarding(): Optional<Boolean> = allowNumberChangeDuringOnboarding.getOptional("allow_number_change_during_onboarding")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        @Deprecated("deprecated")
        fun allowTemplateSharing(): Optional<Boolean> = allowTemplateSharing.getOptional("allow_template_sharing")

        /**
         * Required when switching to profile or profile_and_organization. Validated but never saved.
         * A request with only this field returns 400, including in sandbox.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun billingContact(): Optional<BillingContact> = billingContact.getOptional("billing_contact")

        /**
         * Billing model: profile, organization, or profile_and_organization (optional).
         * Switching to either profile billing model requires billing_contact.
         * - "organization": the organization's billing details are used; no profile-level billing info needed.
         * - "profile": the profile is billed independently.
         * - "profile_and_organization": the profile is billed first with the organization as fallback.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun billingModel(): Optional<BillingModel> = billingModel.getOptional("billing_model")

        /**
         * Brand and KYC information for this profile (optional).
         * When provided, creates or updates the brand associated with this profile.
         * Cannot be set when inherit_tcr_brand is true.
         * Once a brand has been submitted to TCR it cannot be modified.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun brand(): Optional<Brand> = brand.getOptional("brand")

        /**
         * Profile description (optional)
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun description(): Optional<String> = description.getOptional("description")

        /**
         * Profile icon URL (optional)
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun icon(): Optional<String> = icon.getOptional("icon")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        @Deprecated("deprecated")
        fun inheritContacts(): Optional<Boolean> = inheritContacts.getOptional("inherit_contacts")

        /**
         * Whether this profile inherits TCR brand from organization (optional)
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun inheritTcrBrand(): Optional<Boolean> = inheritTcrBrand.getOptional("inherit_tcr_brand")

        /**
         * Whether this profile inherits TCR campaign from organization (optional)
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun inheritTcrCampaign(): Optional<Boolean> = inheritTcrCampaign.getOptional("inherit_tcr_campaign")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        @Deprecated("deprecated")
        fun inheritTemplates(): Optional<Boolean> = inheritTemplates.getOptional("inherit_templates")

        /**
         * Profile name (optional)
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

        /**
         * Deprecated. Omit this field. No card is registered or forwarded to a payment processor.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        @Deprecated("deprecated")
        fun paymentDetails(): Optional<PaymentDetails> = paymentDetails.getOptional("payment_details")

        /**
         * Direct phone number for SMS sending (optional). Replace a US sender with another US number.
         * Blank input leaves the current number in place and does not count as a change.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun sendingPhoneNumber(): Optional<String> = sendingPhoneNumber.getOptional("sending_phone_number")

        /**
         * Deprecated. Accepted and ignored. Sender borrowing is gone: a profile cannot send from another
         * profile's SMS number. This field reads back as null. A request with only retired fields returns 400.
         *
         * Give the profile a sender of its own instead: POST /v3/channels/sms with the
         * x-profile-id header naming it.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        @Deprecated("deprecated")
        fun sendingPhoneNumberProfileId(): Optional<String> = sendingPhoneNumberProfileId.getOptional("sending_phone_number_profile_id")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        @Deprecated("deprecated")
        fun sendingWhatsappNumberProfileId(): Optional<String> = sendingWhatsappNumberProfileId.getOptional("sending_whatsapp_number_profile_id")

        /**
         * Set to an empty string to clear. Omit or send null to leave unchanged. A new name must be
         * 3–11 ASCII letters, digits and spaces, including at least one letter. Whitespace alone is ignored.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun shortName(): Optional<String> = shortName.getOptional("short_name")

        /**
         * Direct phone number for WhatsApp sending (optional)
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun whatsappPhoneNumber(): Optional<String> = whatsappPhoneNumber.getOptional("whatsapp_phone_number")

        /**
         * Returns the raw JSON value of [sandbox].
         *
         * Unlike [sandbox], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("sandbox")
        @ExcludeMissing
        fun _sandbox(): JsonField<Boolean> = sandbox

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
        fun _billingModel(): JsonField<BillingModel> = billingModel

        /**
         * Returns the raw JSON value of [brand].
         *
         * Unlike [brand], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("brand")
        @ExcludeMissing
        fun _brand(): JsonField<Brand> = brand

        /**
         * Returns the raw JSON value of [description].
         *
         * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("description")
        @ExcludeMissing
        fun _description(): JsonField<String> = description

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
         * Returns the raw JSON value of [paymentDetails].
         *
         * Unlike [paymentDetails], this method doesn't throw if the JSON field has an unexpected type.
         */
        @Deprecated("deprecated")
        @JsonProperty("payment_details")
        @ExcludeMissing
        fun _paymentDetails(): JsonField<PaymentDetails> = paymentDetails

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

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic
            fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var sandbox: JsonField<Boolean> = JsonMissing.of()
            private var allowContactSharing: JsonField<Boolean> = JsonMissing.of()
            private var allowNumberChangeDuringOnboarding: JsonField<Boolean> = JsonMissing.of()
            private var allowTemplateSharing: JsonField<Boolean> = JsonMissing.of()
            private var billingContact: JsonField<BillingContact> = JsonMissing.of()
            private var billingModel: JsonField<BillingModel> = JsonMissing.of()
            private var brand: JsonField<Brand> = JsonMissing.of()
            private var description: JsonField<String> = JsonMissing.of()
            private var icon: JsonField<String> = JsonMissing.of()
            private var inheritContacts: JsonField<Boolean> = JsonMissing.of()
            private var inheritTcrBrand: JsonField<Boolean> = JsonMissing.of()
            private var inheritTcrCampaign: JsonField<Boolean> = JsonMissing.of()
            private var inheritTemplates: JsonField<Boolean> = JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var paymentDetails: JsonField<PaymentDetails> = JsonMissing.of()
            private var sendingPhoneNumber: JsonField<String> = JsonMissing.of()
            private var sendingPhoneNumberProfileId: JsonField<String> = JsonMissing.of()
            private var sendingWhatsappNumberProfileId: JsonField<String> = JsonMissing.of()
            private var shortName: JsonField<String> = JsonMissing.of()
            private var whatsappPhoneNumber: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) =
                apply {
                    sandbox = body.sandbox
                    allowContactSharing = body.allowContactSharing
                    allowNumberChangeDuringOnboarding = body.allowNumberChangeDuringOnboarding
                    allowTemplateSharing = body.allowTemplateSharing
                    billingContact = body.billingContact
                    billingModel = body.billingModel
                    brand = body.brand
                    description = body.description
                    icon = body.icon
                    inheritContacts = body.inheritContacts
                    inheritTcrBrand = body.inheritTcrBrand
                    inheritTcrCampaign = body.inheritTcrCampaign
                    inheritTemplates = body.inheritTemplates
                    name = body.name
                    paymentDetails = body.paymentDetails
                    sendingPhoneNumber = body.sendingPhoneNumber
                    sendingPhoneNumberProfileId = body.sendingPhoneNumberProfileId
                    sendingWhatsappNumberProfileId = body.sendingWhatsappNumberProfileId
                    shortName = body.shortName
                    whatsappPhoneNumber = body.whatsappPhoneNumber
                    additionalProperties = body.additionalProperties.toMutableMap()
                }

            /** Set to true to simulate this change. Validation can read live data. Rate limits and replay handling still apply. */
            fun sandbox(sandbox: Boolean) = sandbox(JsonField.of(sandbox))

            /**
             * Sets [Builder.sandbox] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sandbox] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sandbox(sandbox: JsonField<Boolean>) =
                apply {
                    this.sandbox = sandbox
                }

            /**
             * Deprecated. Accepted and ignored. Contact and template sharing between sender profiles is gone
             * — a profile sees only what it owns, and the organization still sees all of its profiles' contacts and
             * templates through read-time widening. The four columns behind these flags were dropped by
             * M260720120000.
             *
             * Retired the same way as SendingPhoneNumberProfileId, and for the same reason: the
             * properties stay bound so an SDK that assigns them keeps compiling, and a 400 would break a
             * working integration over a capability that is gone regardless. Every profile reports all four as
             * false, so a caller that checks its own write can see it did not take.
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

            /** Whether number changes are allowed during onboarding (optional) */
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

            /**
             * Required when switching to profile or profile_and_organization. Validated but never saved.
             * A request with only this field returns 400, including in sandbox.
             */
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

            /** Alias for calling [billingContact] with `BillingContact.ofInfo(info)`. */
            fun billingContact(info: BillingContactInfo) = billingContact(BillingContact.ofInfo(info))

            /** Alias for calling [billingContact] with `BillingContact.ofJsonValue(jsonValue)`. */
            fun billingContact(jsonValue: JsonValue) = billingContact(BillingContact.ofJsonValue(jsonValue))

            /**
             * Billing model: profile, organization, or profile_and_organization (optional).
             * Switching to either profile billing model requires billing_contact.
             * - "organization": the organization's billing details are used; no profile-level billing info needed.
             * - "profile": the profile is billed independently.
             * - "profile_and_organization": the profile is billed first with the organization as fallback.
             */
            fun billingModel(billingModel: BillingModel?) = billingModel(JsonField.ofNullable(billingModel))

            /** Alias for calling [Builder.billingModel] with `billingModel.orElse(null)`. */
            fun billingModel(billingModel: Optional<BillingModel>) = billingModel(billingModel.getOrNull())

            /**
             * Sets [Builder.billingModel] to an arbitrary JSON value.
             *
             * You should usually call [Builder.billingModel] with a well-typed [BillingModel] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun billingModel(billingModel: JsonField<BillingModel>) =
                apply {
                    this.billingModel = billingModel
                }

            /**
             * Brand and KYC information for this profile (optional).
             * When provided, creates or updates the brand associated with this profile.
             * Cannot be set when inherit_tcr_brand is true.
             * Once a brand has been submitted to TCR it cannot be modified.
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

            /** Alias for calling [brand] with `Brand.ofBrandsBrandData(brandsBrandData)`. */
            fun brand(brandsBrandData: BrandsBrandData) = brand(Brand.ofBrandsBrandData(brandsBrandData))

            /** Alias for calling [brand] with `Brand.ofJsonValue(jsonValue)`. */
            fun brand(jsonValue: JsonValue) = brand(Brand.ofJsonValue(jsonValue))

            /** Profile description (optional) */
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

            /** Profile icon URL (optional) */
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

            /** Whether this profile inherits TCR brand from organization (optional) */
            fun inheritTcrBrand(inheritTcrBrand: Boolean?) = inheritTcrBrand(JsonField.ofNullable(inheritTcrBrand))

            /**
             * Alias for [Builder.inheritTcrBrand].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun inheritTcrBrand(inheritTcrBrand: Boolean) = inheritTcrBrand(inheritTcrBrand as Boolean?)

            /** Alias for calling [Builder.inheritTcrBrand] with `inheritTcrBrand.orElse(null)`. */
            fun inheritTcrBrand(inheritTcrBrand: Optional<Boolean>) = inheritTcrBrand(inheritTcrBrand.getOrNull())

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

            /** Whether this profile inherits TCR campaign from organization (optional) */
            fun inheritTcrCampaign(inheritTcrCampaign: Boolean?) = inheritTcrCampaign(JsonField.ofNullable(inheritTcrCampaign))

            /**
             * Alias for [Builder.inheritTcrCampaign].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun inheritTcrCampaign(inheritTcrCampaign: Boolean) = inheritTcrCampaign(inheritTcrCampaign as Boolean?)

            /** Alias for calling [Builder.inheritTcrCampaign] with `inheritTcrCampaign.orElse(null)`. */
            fun inheritTcrCampaign(inheritTcrCampaign: Optional<Boolean>) = inheritTcrCampaign(inheritTcrCampaign.getOrNull())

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

            /** Profile name (optional) */
            fun name(name: String?) = name(JsonField.ofNullable(name))

            /** Alias for calling [Builder.name] with `name.orElse(null)`. */
            fun name(name: Optional<String>) = name(name.getOrNull())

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

            /** Deprecated. Omit this field. No card is registered or forwarded to a payment processor. */
            @Deprecated("deprecated")
            fun paymentDetails(paymentDetails: PaymentDetails?) = paymentDetails(JsonField.ofNullable(paymentDetails))

            /** Alias for calling [Builder.paymentDetails] with `paymentDetails.orElse(null)`. */
            @Deprecated("deprecated")
            fun paymentDetails(paymentDetails: Optional<PaymentDetails>) = paymentDetails(paymentDetails.getOrNull())

            /**
             * Sets [Builder.paymentDetails] to an arbitrary JSON value.
             *
             * You should usually call [Builder.paymentDetails] with a well-typed [PaymentDetails] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            @Deprecated("deprecated")
            fun paymentDetails(paymentDetails: JsonField<PaymentDetails>) =
                apply {
                    this.paymentDetails = paymentDetails
                }

            /** Alias for calling [Builder.paymentDetails] with `PaymentDetails.ofPaymentDetails(paymentDetails)`. */
            @Deprecated("deprecated")
            fun paymentDetails(paymentDetails: PaymentDetails) = paymentDetails(PaymentDetails.ofPaymentDetails(paymentDetails))

            /** Alias for calling [paymentDetails] with `PaymentDetails.ofJsonValue(jsonValue)`. */
            @Deprecated("deprecated")
            fun paymentDetails(jsonValue: JsonValue) = paymentDetails(PaymentDetails.ofJsonValue(jsonValue))

            /**
             * Direct phone number for SMS sending (optional). Replace a US sender with another US number.
             * Blank input leaves the current number in place and does not count as a change.
             */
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
             * Deprecated. Accepted and ignored. Sender borrowing is gone: a profile cannot send from another
             * profile's SMS number. This field reads back as null. A request with only retired fields returns 400.
             *
             * Give the profile a sender of its own instead: POST /v3/channels/sms with the
             * x-profile-id header naming it.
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

            /**
             * Set to an empty string to clear. Omit or send null to leave unchanged. A new name must be
             * 3–11 ASCII letters, digits and spaces, including at least one letter. Whitespace alone is ignored.
             */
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

            /** Direct phone number for WhatsApp sending (optional) */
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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Body =
                Body(
                  sandbox,
                  allowContactSharing,
                  allowNumberChangeDuringOnboarding,
                  allowTemplateSharing,
                  billingContact,
                  billingModel,
                  brand,
                  description,
                  icon,
                  inheritContacts,
                  inheritTcrBrand,
                  inheritTcrCampaign,
                  inheritTemplates,
                  name,
                  paymentDetails,
                  sendingPhoneNumber,
                  sendingPhoneNumberProfileId,
                  sendingWhatsappNumberProfileId,
                  shortName,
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
        fun validate(): Body =
            apply {
                if (validated) {
                  return@apply
                }

                sandbox()
                allowContactSharing()
                allowNumberChangeDuringOnboarding()
                allowTemplateSharing()
                billingContact().ifPresent { it.validate() }
                billingModel().ifPresent { it.validate() }
                brand().ifPresent { it.validate() }
                description()
                icon()
                inheritContacts()
                inheritTcrBrand()
                inheritTcrCampaign()
                inheritTemplates()
                name()
                paymentDetails().ifPresent { it.validate() }
                sendingPhoneNumber()
                sendingPhoneNumberProfileId()
                sendingWhatsappNumberProfileId()
                shortName()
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
        internal fun validity(): Int = (if (sandbox.asKnown().isPresent) 1 else 0) + (if (allowContactSharing.asKnown().isPresent) 1 else 0) + (if (allowNumberChangeDuringOnboarding.asKnown().isPresent) 1 else 0) + (if (allowTemplateSharing.asKnown().isPresent) 1 else 0) + (billingContact.asKnown().getOrNull()?.validity() ?: 0) + (billingModel.asKnown().getOrNull()?.validity() ?: 0) + (brand.asKnown().getOrNull()?.validity() ?: 0) + (if (description.asKnown().isPresent) 1 else 0) + (if (icon.asKnown().isPresent) 1 else 0) + (if (inheritContacts.asKnown().isPresent) 1 else 0) + (if (inheritTcrBrand.asKnown().isPresent) 1 else 0) + (if (inheritTcrCampaign.asKnown().isPresent) 1 else 0) + (if (inheritTemplates.asKnown().isPresent) 1 else 0) + (if (name.asKnown().isPresent) 1 else 0) + (paymentDetails.asKnown().getOrNull()?.validity() ?: 0) + (if (sendingPhoneNumber.asKnown().isPresent) 1 else 0) + (if (sendingPhoneNumberProfileId.asKnown().isPresent) 1 else 0) + (if (sendingWhatsappNumberProfileId.asKnown().isPresent) 1 else 0) + (if (shortName.asKnown().isPresent) 1 else 0) + (if (whatsappPhoneNumber.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Body && sandbox == other.sandbox && allowContactSharing == other.allowContactSharing && allowNumberChangeDuringOnboarding == other.allowNumberChangeDuringOnboarding && allowTemplateSharing == other.allowTemplateSharing && billingContact == other.billingContact && billingModel == other.billingModel && brand == other.brand && description == other.description && icon == other.icon && inheritContacts == other.inheritContacts && inheritTcrBrand == other.inheritTcrBrand && inheritTcrCampaign == other.inheritTcrCampaign && inheritTemplates == other.inheritTemplates && name == other.name && paymentDetails == other.paymentDetails && sendingPhoneNumber == other.sendingPhoneNumber && sendingPhoneNumberProfileId == other.sendingPhoneNumberProfileId && sendingWhatsappNumberProfileId == other.sendingWhatsappNumberProfileId && shortName == other.shortName && whatsappPhoneNumber == other.whatsappPhoneNumber && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(sandbox, allowContactSharing, allowNumberChangeDuringOnboarding, allowTemplateSharing, billingContact, billingModel, brand, description, icon, inheritContacts, inheritTcrBrand, inheritTcrCampaign, inheritTemplates, name, paymentDetails, sendingPhoneNumber, sendingPhoneNumberProfileId, sendingWhatsappNumberProfileId, shortName, whatsappPhoneNumber, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Body{sandbox=$sandbox, allowContactSharing=$allowContactSharing, allowNumberChangeDuringOnboarding=$allowNumberChangeDuringOnboarding, allowTemplateSharing=$allowTemplateSharing, billingContact=$billingContact, billingModel=$billingModel, brand=$brand, description=$description, icon=$icon, inheritContacts=$inheritContacts, inheritTcrBrand=$inheritTcrBrand, inheritTcrCampaign=$inheritTcrCampaign, inheritTemplates=$inheritTemplates, name=$name, paymentDetails=$paymentDetails, sendingPhoneNumber=$sendingPhoneNumber, sendingPhoneNumberProfileId=$sendingPhoneNumberProfileId, sendingWhatsappNumberProfileId=$sendingWhatsappNumberProfileId, shortName=$shortName, whatsappPhoneNumber=$whatsappPhoneNumber, additionalProperties=$additionalProperties}"
    }

    /**
     * Required when switching to profile or profile_and_organization. Validated but never saved.
     * A request with only this field returns 400, including in sandbox.
     */
    @JsonDeserialize(using = BillingContact.Deserializer::class)
    @JsonSerialize(using = BillingContact.Serializer::class)
    class BillingContact private constructor(
        private val info: BillingContactInfo? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /**
         * Legacy contact validated on explicit profile billing selections at creation and on
         * switches to profile billing. Supplying a contact does not update invoice delivery.
         */
        fun info(): Optional<BillingContactInfo> = Optional.ofNullable(info)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isInfo(): Boolean = info != null

        fun isJsonValue(): Boolean = jsonValue != null

        /**
         * Legacy contact validated on explicit profile billing selections at creation and on
         * switches to profile billing. Supplying a contact does not update invoice delivery.
         */
        fun asInfo(): BillingContactInfo = info.getOrThrow("info")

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
         *     public Optional<String> visitInfo(BillingContactInfo info) {
         *         return Optional.of(info.toString());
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
                info != null -> visitor.visitInfo(info)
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
                    override fun visitInfo(info: BillingContactInfo) {
                      info.validate()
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
                override fun visitInfo(info: BillingContactInfo) = info.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is BillingContact && info == other.info && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(info, jsonValue)

        override fun toString(): String =
            when {
                info != null -> "BillingContact{info=$info}"
                jsonValue != null -> "BillingContact{jsonValue=$jsonValue}"
                _json != null -> "BillingContact{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid BillingContact")
            }

        companion object {

            /**
             * Legacy contact validated on explicit profile billing selections at creation and on
             * switches to profile billing. Supplying a contact does not update invoice delivery.
             */
            @JvmStatic
            fun ofInfo(info: BillingContactInfo) = BillingContact(info = info)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = BillingContact(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [BillingContact] to a value of type [T]. */
        interface Visitor<out T> {

            /**
             * Legacy contact validated on explicit profile billing selections at creation and on
             * switches to profile billing. Supplying a contact does not update invoice delivery.
             */
            fun visitInfo(info: BillingContactInfo): T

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
                      tryDeserialize(node, jacksonTypeRef<BillingContactInfo>())
                          ?.let {
                              BillingContact(info = it, _json = json)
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
                  value.info != null -> generator.writeObject(value.info)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid BillingContact")
              }
            }
        }
    }

    /**
     * Billing model: profile, organization, or profile_and_organization (optional).
     * Switching to either profile billing model requires billing_contact.
     * - "organization": the organization's billing details are used; no profile-level billing info needed.
     * - "profile": the profile is billed independently.
     * - "profile_and_organization": the profile is billed first with the organization as fallback.
     */
    class BillingModel @JsonCreator private constructor(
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

            @JvmField val PROFILE = of("profile")

            @JvmField val ORGANIZATION = of("organization")

            @JvmField val PROFILE_AND_ORGANIZATION = of("profile_and_organization")

            @JvmStatic fun of(value: String) = BillingModel(JsonField.of(value))
        }

        /** An enum containing [BillingModel]'s known values. */
        enum class Known {
            PROFILE,
            ORGANIZATION,
            PROFILE_AND_ORGANIZATION,
        }

        /**
         * An enum containing [BillingModel]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [BillingModel] can contain an unknown value in a couple of cases:
         *
         * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
         *   an older version than the API, then the API may respond with new members that the SDK is unaware
         *   of.
         *
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            PROFILE,
            ORGANIZATION,
            PROFILE_AND_ORGANIZATION,
            /** An enum member indicating that [BillingModel] was instantiated with an unknown value. */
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
                PROFILE -> Value.PROFILE
                ORGANIZATION -> Value.ORGANIZATION
                PROFILE_AND_ORGANIZATION -> Value.PROFILE_AND_ORGANIZATION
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
                PROFILE -> Known.PROFILE
                ORGANIZATION -> Known.ORGANIZATION
                PROFILE_AND_ORGANIZATION -> Known.PROFILE_AND_ORGANIZATION
                else -> throw SentInvalidDataException("Unknown BillingModel: $value")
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
        fun validate(): BillingModel =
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

          return other is BillingModel && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Brand and KYC information for this profile (optional).
     * When provided, creates or updates the brand associated with this profile.
     * Cannot be set when inherit_tcr_brand is true.
     * Once a brand has been submitted to TCR it cannot be modified.
     */
    @JsonDeserialize(using = Brand.Deserializer::class)
    @JsonSerialize(using = Brand.Serializer::class)
    class Brand private constructor(
        private val brandsBrandData: BrandsBrandData? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /** Brand and KYC data grouped into contact, business, and compliance sections */
        fun brandsBrandData(): Optional<BrandsBrandData> = Optional.ofNullable(brandsBrandData)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isBrandsBrandData(): Boolean = brandsBrandData != null

        fun isJsonValue(): Boolean = jsonValue != null

        /** Brand and KYC data grouped into contact, business, and compliance sections */
        fun asBrandsBrandData(): BrandsBrandData = brandsBrandData.getOrThrow("brandsBrandData")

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
         *     public Optional<String> visitBrandsBrandData(BrandsBrandData brandsBrandData) {
         *         return Optional.of(brandsBrandData.toString());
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
                brandsBrandData != null -> visitor.visitBrandsBrandData(brandsBrandData)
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
                    override fun visitBrandsBrandData(brandsBrandData: BrandsBrandData) {
                      brandsBrandData.validate()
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
                override fun visitBrandsBrandData(brandsBrandData: BrandsBrandData) = brandsBrandData.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Brand && brandsBrandData == other.brandsBrandData && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(brandsBrandData, jsonValue)

        override fun toString(): String =
            when {
                brandsBrandData != null -> "Brand{brandsBrandData=$brandsBrandData}"
                jsonValue != null -> "Brand{jsonValue=$jsonValue}"
                _json != null -> "Brand{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Brand")
            }

        companion object {

            /** Brand and KYC data grouped into contact, business, and compliance sections */
            @JvmStatic
            fun ofBrandsBrandData(brandsBrandData: BrandsBrandData) = Brand(brandsBrandData = brandsBrandData)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Brand(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Brand] to a value of type [T]. */
        interface Visitor<out T> {

            /** Brand and KYC data grouped into contact, business, and compliance sections */
            fun visitBrandsBrandData(brandsBrandData: BrandsBrandData): T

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
                      tryDeserialize(node, jacksonTypeRef<BrandsBrandData>())
                          ?.let {
                              Brand(brandsBrandData = it, _json = json)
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
                  value.brandsBrandData != null -> generator.writeObject(value.brandsBrandData)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Brand")
              }
            }
        }
    }

    /** Deprecated. Omit this field. No card is registered or forwarded to a payment processor. */
    @Deprecated("deprecated")
    @JsonDeserialize(using = PaymentDetails.Deserializer::class)
    @JsonSerialize(using = PaymentDetails.Serializer::class)
    class PaymentDetails private constructor(
        private val paymentDetails: PaymentDetails? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        fun paymentDetails(): Optional<PaymentDetails> = Optional.ofNullable(paymentDetails)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isPaymentDetails(): Boolean = paymentDetails != null

        fun isJsonValue(): Boolean = jsonValue != null

        fun asPaymentDetails(): PaymentDetails = paymentDetails.getOrThrow("paymentDetails")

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
         * Optional<String> result = paymentDetails.accept(new PaymentDetails.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitPaymentDetails(PaymentDetails paymentDetails) {
         *         return Optional.of(paymentDetails.toString());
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
                paymentDetails != null -> visitor.visitPaymentDetails(paymentDetails)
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
        fun validate(): PaymentDetails =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitPaymentDetails(paymentDetails: PaymentDetails) {
                      paymentDetails.validate()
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
                override fun visitPaymentDetails(paymentDetails: PaymentDetails) = paymentDetails.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is PaymentDetails && paymentDetails == other.paymentDetails && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(paymentDetails, jsonValue)

        override fun toString(): String =
            when {
                paymentDetails != null -> "PaymentDetails{paymentDetails=$paymentDetails}"
                jsonValue != null -> "PaymentDetails{jsonValue=$jsonValue}"
                _json != null -> "PaymentDetails{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid PaymentDetails")
            }

        companion object {

            @JvmStatic
            fun ofPaymentDetails(paymentDetails: PaymentDetails) = PaymentDetails(paymentDetails = paymentDetails)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = PaymentDetails(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [PaymentDetails] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitPaymentDetails(paymentDetails: PaymentDetails): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [PaymentDetails] to a value of type [T].
             *
             * An instance of [PaymentDetails] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown PaymentDetails: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<PaymentDetails>(PaymentDetails::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): PaymentDetails {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<PaymentDetails>())
                          ?.let {
                              PaymentDetails(paymentDetails = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              PaymentDetails(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> PaymentDetails(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<PaymentDetails>(PaymentDetails::class) {

            override fun serialize(value: PaymentDetails, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.paymentDetails != null -> generator.writeObject(value.paymentDetails)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid PaymentDetails")
              }
            }
        }
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is ProfileUpdateParams && profileId == other.profileId && idempotencyKey == other.idempotencyKey && xProfileId == other.xProfileId && body == other.body && additionalHeaders == other.additionalHeaders && additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(profileId, idempotencyKey, xProfileId, body, additionalHeaders, additionalQueryParams)

    override fun toString() = "ProfileUpdateParams{profileId=$profileId, idempotencyKey=$idempotencyKey, xProfileId=$xProfileId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
