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
import dm.sent.core.checkRequired
import dm.sent.core.getOrThrow
import dm.sent.core.http.Headers
import dm.sent.core.http.QueryParams
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.profiles.BillingContactInfo
import dm.sent.models.profiles.BrandsBrandData
import dm.sent.models.profiles.PaymentDetails
import dm.sent.models.profiles.ProfileCreateParams
import dm.sent.models.webhooks.MutationRequest
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * **Deprecated.** This endpoint is replaced by `/v3/sender-profiles` and will be removed in a future release. It still behaves exactly as before, so nothing needs to change today — but new integrations should use `/v3/sender-profiles`, which models a profile's markets, compliance, brand, campaigns and billing explicitly.
 *
 * Creates a new sender profile within an organization. Profiles represent different brands, departments, or use cases, each with their own messaging configuration and settings. Requires admin role in the organization: a signed-in admin, or an API key issued with the admin role.
 *
 * ## WhatsApp Business Account
 *
 * To connect WhatsApp, provide `whatsapp_business_account` with `waba_id` and `access_token`. You can also supply `phone_number_id` for an existing number. Obtain these from Meta Business Manager by creating a System User with `whatsapp_business_messaging` and `whatsapp_business_management` permissions.
 *
 * Omit the object to create a profile without WhatsApp. The organization’s account is never inherited. Only creation with credentials returns a live `waba_id`. Profile reads and updates omit it. Sandbox creation can return a placeholder ID.
 *
 * ## Brand
 *
 * Include the optional `brand` field to create the brand for this profile at the same time. Cannot be used when `inherit_tcr_brand` is `true`.
 *
 * ## Payment Details
 *
 * `billing_model` defaults to `profile`. Explicit `profile` and `profile_and_organization` require `billing_contact` for validation. This legacy route does not save an invoice recipient or register a card. Omit `payment_details` and manage payment methods in the dashboard.
 */
@Deprecated("deprecated")
class ProfileCreateParams private constructor(
    private val idempotencyKey: String?,
    private val xProfileId: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,

) : Params {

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
     * Bound rather than dropped so the properties survive on the wire and in a generated client: an
     * SDK that assigns them keeps compiling, which is the compatibility this exists for. Deliberately not
     * refused either — a 400 would break an integration that is otherwise working, and the capability
     * they ask for is gone either way. Same rule as SendingPhoneNumberProfileId.
     *
     * The read is what makes this survivable: every profile reports all four as false, so a
     * caller that checks its own write can see it did not take. Requests carrying one are logged, so we can
     * tell when nobody sends them any more and the fields can go for real.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    @Deprecated("deprecated")
    fun allowContactSharing(): Optional<Boolean> = body.allowContactSharing()

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    @Deprecated("deprecated")
    fun allowTemplateSharing(): Optional<Boolean> = body.allowTemplateSharing()

    /**
     * Required for validation when explicitly selecting profile or profile_and_organization.
     * This legacy field does not change the invoice recipient.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun billingContact(): Optional<BillingContact> = body.billingContact()

    /**
     * Billing model: profile, organization, or profile_and_organization (default: profile).
     * Explicitly selecting either profile billing model requires billing_contact. Omitting the model does not.
     * - "organization": the organization's billing details are used; no profile-level billing info needed.
     * - "profile": the profile is billed independently.
     * - "profile_and_organization": the profile is billed first with the organization as fallback.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun billingModel(): Optional<BillingModel> = body.billingModel()

    /**
     * Brand and KYC information for this profile (optional).
     * When provided, creates the brand associated with this profile.
     * Cannot be set when inherit_tcr_brand is true.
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
     * Whether this profile inherits TCR brand from organization (default: false)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun inheritTcrBrand(): Optional<Boolean> = body.inheritTcrBrand()

    /**
     * Whether this profile inherits TCR campaign from organization (default: false)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun inheritTcrCampaign(): Optional<Boolean> = body.inheritTcrCampaign()

    /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
    @Deprecated("deprecated")
    fun inheritTemplates(): Optional<Boolean> = body.inheritTemplates()

    /**
     * Profile name (required)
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
     * Profile short name/abbreviation (optional). Must be 3–11 characters, contain only letters, numbers,
     * and spaces, and include at least one letter. Example: "SALES", "Mkt 2", "Support1".
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun shortName(): Optional<String> = body.shortName()

    /**
     * Direct WhatsApp Business Account credentials for this profile.
     * When omitted, the profile is created without a WhatsApp account.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun whatsappBusinessAccount(): Optional<WhatsappBusinessAccount> = body.whatsappBusinessAccount()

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
     * Returns the raw JSON value of [shortName].
     *
     * Unlike [shortName], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _shortName(): JsonField<String> = body._shortName()

    /**
     * Returns the raw JSON value of [whatsappBusinessAccount].
     *
     * Unlike [whatsappBusinessAccount], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _whatsappBusinessAccount(): JsonField<WhatsappBusinessAccount> = body._whatsappBusinessAccount()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic
        fun none(): ProfileCreateParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [ProfileCreateParams]. */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [ProfileCreateParams]. */
    class Builder internal constructor() {

        private var idempotencyKey: String? = null
        private var xProfileId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(profileCreateParams: ProfileCreateParams) =
            apply {
                idempotencyKey = profileCreateParams.idempotencyKey
                xProfileId = profileCreateParams.xProfileId
                body = profileCreateParams.body.toBuilder()
                additionalHeaders = profileCreateParams.additionalHeaders.toBuilder()
                additionalQueryParams = profileCreateParams.additionalQueryParams.toBuilder()
            }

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
         * - [allowTemplateSharing]
         * - [billingContact]
         * - [billingModel]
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
         * Bound rather than dropped so the properties survive on the wire and in a generated client: an
         * SDK that assigns them keeps compiling, which is the compatibility this exists for. Deliberately not
         * refused either — a 400 would break an integration that is otherwise working, and the capability
         * they ask for is gone either way. Same rule as SendingPhoneNumberProfileId.
         *
         * The read is what makes this survivable: every profile reports all four as false, so a
         * caller that checks its own write can see it did not take. Requests carrying one are logged, so we can
         * tell when nobody sends them any more and the fields can go for real.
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
         * Required for validation when explicitly selecting profile or profile_and_organization.
         * This legacy field does not change the invoice recipient.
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
         * Billing model: profile, organization, or profile_and_organization (default: profile).
         * Explicitly selecting either profile billing model requires billing_contact. Omitting the model does not.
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
         * When provided, creates the brand associated with this profile.
         * Cannot be set when inherit_tcr_brand is true.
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

        /** Whether this profile inherits TCR brand from organization (default: false) */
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

        /** Whether this profile inherits TCR campaign from organization (default: false) */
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

        /** Profile name (required) */
        fun name(name: String) =
            apply {
                body.name(name)
            }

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
         * Profile short name/abbreviation (optional). Must be 3–11 characters, contain only letters, numbers,
         * and spaces, and include at least one letter. Example: "SALES", "Mkt 2", "Support1".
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

        /**
         * Direct WhatsApp Business Account credentials for this profile.
         * When omitted, the profile is created without a WhatsApp account.
         */
        fun whatsappBusinessAccount(whatsappBusinessAccount: WhatsappBusinessAccount?) =
            apply {
                body.whatsappBusinessAccount(whatsappBusinessAccount)
            }

        /** Alias for calling [Builder.whatsappBusinessAccount] with `whatsappBusinessAccount.orElse(null)`. */
        fun whatsappBusinessAccount(whatsappBusinessAccount: Optional<WhatsappBusinessAccount>) = whatsappBusinessAccount(whatsappBusinessAccount.getOrNull())

        /**
         * Sets [Builder.whatsappBusinessAccount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.whatsappBusinessAccount] with a well-typed [WhatsappBusinessAccount] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun whatsappBusinessAccount(whatsappBusinessAccount: JsonField<WhatsappBusinessAccount>) =
            apply {
                body.whatsappBusinessAccount(whatsappBusinessAccount)
            }

        /** Alias for calling [whatsappBusinessAccount] with `WhatsappBusinessAccount.ofSentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials(sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials)`. */
        fun whatsappBusinessAccount(sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials: WhatsappBusinessAccount.SentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials) =
            apply {
                body.whatsappBusinessAccount(sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials)
            }

        /** Alias for calling [whatsappBusinessAccount] with `WhatsappBusinessAccount.ofJsonValue(jsonValue)`. */
        fun whatsappBusinessAccount(jsonValue: JsonValue) =
            apply {
                body.whatsappBusinessAccount(jsonValue)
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
         * Returns an immutable instance of [ProfileCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ProfileCreateParams =
            ProfileCreateParams(
              idempotencyKey,
              xProfileId,
              body.build(),
              additionalHeaders.build(),
              additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers =
        Headers.builder()
            .apply {
                idempotencyKey?.let { put("Idempotency-Key", it) }
                xProfileId?.let { put("x-profile-id", it) }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams = additionalQueryParams

    /** Request to create a new profile */
    class Body @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
        private val sandbox: JsonField<Boolean>,
        private val allowContactSharing: JsonField<Boolean>,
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
        private val shortName: JsonField<String>,
        private val whatsappBusinessAccount: JsonField<WhatsappBusinessAccount>,
        private val additionalProperties: MutableMap<String, JsonValue>,

    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("sandbox") @ExcludeMissing sandbox: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("allow_contact_sharing") @ExcludeMissing allowContactSharing: JsonField<Boolean> = JsonMissing.of(),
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
            @JsonProperty("short_name") @ExcludeMissing shortName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("whatsapp_business_account") @ExcludeMissing whatsappBusinessAccount: JsonField<WhatsappBusinessAccount> = JsonMissing.of()
        ) : this(
          sandbox,
          allowContactSharing,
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
          shortName,
          whatsappBusinessAccount,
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
         * Bound rather than dropped so the properties survive on the wire and in a generated client: an
         * SDK that assigns them keeps compiling, which is the compatibility this exists for. Deliberately not
         * refused either — a 400 would break an integration that is otherwise working, and the capability
         * they ask for is gone either way. Same rule as SendingPhoneNumberProfileId.
         *
         * The read is what makes this survivable: every profile reports all four as false, so a
         * caller that checks its own write can see it did not take. Requests carrying one are logged, so we can
         * tell when nobody sends them any more and the fields can go for real.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        @Deprecated("deprecated")
        fun allowContactSharing(): Optional<Boolean> = allowContactSharing.getOptional("allow_contact_sharing")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        @Deprecated("deprecated")
        fun allowTemplateSharing(): Optional<Boolean> = allowTemplateSharing.getOptional("allow_template_sharing")

        /**
         * Required for validation when explicitly selecting profile or profile_and_organization.
         * This legacy field does not change the invoice recipient.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun billingContact(): Optional<BillingContact> = billingContact.getOptional("billing_contact")

        /**
         * Billing model: profile, organization, or profile_and_organization (default: profile).
         * Explicitly selecting either profile billing model requires billing_contact. Omitting the model does not.
         * - "organization": the organization's billing details are used; no profile-level billing info needed.
         * - "profile": the profile is billed independently.
         * - "profile_and_organization": the profile is billed first with the organization as fallback.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun billingModel(): Optional<BillingModel> = billingModel.getOptional("billing_model")

        /**
         * Brand and KYC information for this profile (optional).
         * When provided, creates the brand associated with this profile.
         * Cannot be set when inherit_tcr_brand is true.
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
         * Whether this profile inherits TCR brand from organization (default: false)
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun inheritTcrBrand(): Optional<Boolean> = inheritTcrBrand.getOptional("inherit_tcr_brand")

        /**
         * Whether this profile inherits TCR campaign from organization (default: false)
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun inheritTcrCampaign(): Optional<Boolean> = inheritTcrCampaign.getOptional("inherit_tcr_campaign")

        /** @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value). */
        @Deprecated("deprecated")
        fun inheritTemplates(): Optional<Boolean> = inheritTemplates.getOptional("inherit_templates")

        /**
         * Profile name (required)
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
         * Profile short name/abbreviation (optional). Must be 3–11 characters, contain only letters, numbers,
         * and spaces, and include at least one letter. Example: "SALES", "Mkt 2", "Support1".
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun shortName(): Optional<String> = shortName.getOptional("short_name")

        /**
         * Direct WhatsApp Business Account credentials for this profile.
         * When omitted, the profile is created without a WhatsApp account.
         *
         * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
         */
        fun whatsappBusinessAccount(): Optional<WhatsappBusinessAccount> = whatsappBusinessAccount.getOptional("whatsapp_business_account")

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
         * Returns the raw JSON value of [shortName].
         *
         * Unlike [shortName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("short_name")
        @ExcludeMissing
        fun _shortName(): JsonField<String> = shortName

        /**
         * Returns the raw JSON value of [whatsappBusinessAccount].
         *
         * Unlike [whatsappBusinessAccount], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("whatsapp_business_account")
        @ExcludeMissing
        fun _whatsappBusinessAccount(): JsonField<WhatsappBusinessAccount> = whatsappBusinessAccount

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
            private var shortName: JsonField<String> = JsonMissing.of()
            private var whatsappBusinessAccount: JsonField<WhatsappBusinessAccount> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) =
                apply {
                    sandbox = body.sandbox
                    allowContactSharing = body.allowContactSharing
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
                    shortName = body.shortName
                    whatsappBusinessAccount = body.whatsappBusinessAccount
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
             * Bound rather than dropped so the properties survive on the wire and in a generated client: an
             * SDK that assigns them keeps compiling, which is the compatibility this exists for. Deliberately not
             * refused either — a 400 would break an integration that is otherwise working, and the capability
             * they ask for is gone either way. Same rule as SendingPhoneNumberProfileId.
             *
             * The read is what makes this survivable: every profile reports all four as false, so a
             * caller that checks its own write can see it did not take. Requests carrying one are logged, so we can
             * tell when nobody sends them any more and the fields can go for real.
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
             * Required for validation when explicitly selecting profile or profile_and_organization.
             * This legacy field does not change the invoice recipient.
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
             * Billing model: profile, organization, or profile_and_organization (default: profile).
             * Explicitly selecting either profile billing model requires billing_contact. Omitting the model does not.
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
             * When provided, creates the brand associated with this profile.
             * Cannot be set when inherit_tcr_brand is true.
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

            /** Whether this profile inherits TCR brand from organization (default: false) */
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

            /** Whether this profile inherits TCR campaign from organization (default: false) */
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

            /** Profile name (required) */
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
             * Profile short name/abbreviation (optional). Must be 3–11 characters, contain only letters, numbers,
             * and spaces, and include at least one letter. Example: "SALES", "Mkt 2", "Support1".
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

            /**
             * Direct WhatsApp Business Account credentials for this profile.
             * When omitted, the profile is created without a WhatsApp account.
             */
            fun whatsappBusinessAccount(whatsappBusinessAccount: WhatsappBusinessAccount?) = whatsappBusinessAccount(JsonField.ofNullable(whatsappBusinessAccount))

            /** Alias for calling [Builder.whatsappBusinessAccount] with `whatsappBusinessAccount.orElse(null)`. */
            fun whatsappBusinessAccount(whatsappBusinessAccount: Optional<WhatsappBusinessAccount>) = whatsappBusinessAccount(whatsappBusinessAccount.getOrNull())

            /**
             * Sets [Builder.whatsappBusinessAccount] to an arbitrary JSON value.
             *
             * You should usually call [Builder.whatsappBusinessAccount] with a well-typed [WhatsappBusinessAccount] value instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun whatsappBusinessAccount(whatsappBusinessAccount: JsonField<WhatsappBusinessAccount>) =
                apply {
                    this.whatsappBusinessAccount = whatsappBusinessAccount
                }

            /** Alias for calling [whatsappBusinessAccount] with `WhatsappBusinessAccount.ofSentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials(sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials)`. */
            fun whatsappBusinessAccount(sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials: WhatsappBusinessAccount.SentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials) = whatsappBusinessAccount(WhatsappBusinessAccount.ofSentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials(sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials))

            /** Alias for calling [whatsappBusinessAccount] with `WhatsappBusinessAccount.ofJsonValue(jsonValue)`. */
            fun whatsappBusinessAccount(jsonValue: JsonValue) = whatsappBusinessAccount(WhatsappBusinessAccount.ofJsonValue(jsonValue))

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
                  shortName,
                  whatsappBusinessAccount,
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
                shortName()
                whatsappBusinessAccount().ifPresent { it.validate() }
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
        internal fun validity(): Int = (if (sandbox.asKnown().isPresent) 1 else 0) + (if (allowContactSharing.asKnown().isPresent) 1 else 0) + (if (allowTemplateSharing.asKnown().isPresent) 1 else 0) + (billingContact.asKnown().getOrNull()?.validity() ?: 0) + (billingModel.asKnown().getOrNull()?.validity() ?: 0) + (brand.asKnown().getOrNull()?.validity() ?: 0) + (if (description.asKnown().isPresent) 1 else 0) + (if (icon.asKnown().isPresent) 1 else 0) + (if (inheritContacts.asKnown().isPresent) 1 else 0) + (if (inheritTcrBrand.asKnown().isPresent) 1 else 0) + (if (inheritTcrCampaign.asKnown().isPresent) 1 else 0) + (if (inheritTemplates.asKnown().isPresent) 1 else 0) + (if (name.asKnown().isPresent) 1 else 0) + (paymentDetails.asKnown().getOrNull()?.validity() ?: 0) + (if (shortName.asKnown().isPresent) 1 else 0) + (whatsappBusinessAccount.asKnown().getOrNull()?.validity() ?: 0)

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Body && sandbox == other.sandbox && allowContactSharing == other.allowContactSharing && allowTemplateSharing == other.allowTemplateSharing && billingContact == other.billingContact && billingModel == other.billingModel && brand == other.brand && description == other.description && icon == other.icon && inheritContacts == other.inheritContacts && inheritTcrBrand == other.inheritTcrBrand && inheritTcrCampaign == other.inheritTcrCampaign && inheritTemplates == other.inheritTemplates && name == other.name && paymentDetails == other.paymentDetails && shortName == other.shortName && whatsappBusinessAccount == other.whatsappBusinessAccount && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(sandbox, allowContactSharing, allowTemplateSharing, billingContact, billingModel, brand, description, icon, inheritContacts, inheritTcrBrand, inheritTcrCampaign, inheritTemplates, name, paymentDetails, shortName, whatsappBusinessAccount, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Body{sandbox=$sandbox, allowContactSharing=$allowContactSharing, allowTemplateSharing=$allowTemplateSharing, billingContact=$billingContact, billingModel=$billingModel, brand=$brand, description=$description, icon=$icon, inheritContacts=$inheritContacts, inheritTcrBrand=$inheritTcrBrand, inheritTcrCampaign=$inheritTcrCampaign, inheritTemplates=$inheritTemplates, name=$name, paymentDetails=$paymentDetails, shortName=$shortName, whatsappBusinessAccount=$whatsappBusinessAccount, additionalProperties=$additionalProperties}"
    }

    /**
     * Required for validation when explicitly selecting profile or profile_and_organization.
     * This legacy field does not change the invoice recipient.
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
     * Billing model: profile, organization, or profile_and_organization (default: profile).
     * Explicitly selecting either profile billing model requires billing_contact. Omitting the model does not.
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
     * When provided, creates the brand associated with this profile.
     * Cannot be set when inherit_tcr_brand is true.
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

    /**
     * Direct WhatsApp Business Account credentials for this profile.
     * When omitted, the profile is created without a WhatsApp account.
     */
    @JsonDeserialize(using = WhatsappBusinessAccount.Deserializer::class)
    @JsonSerialize(using = WhatsappBusinessAccount.Serializer::class)
    class WhatsappBusinessAccount private constructor(
        private val sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials: SentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /**
         * Direct WhatsApp Business Account credentials for a profile.
         * An omitted account leaves WhatsApp unconfigured; it is never inherited.
         * Credentials must be obtained from Meta Business Manager by creating a System User with
         * whatsapp_business_messaging and whatsapp_business_management scopes.
         */
        fun sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials(): Optional<SentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials> = Optional.ofNullable(sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isSentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials(): Boolean = sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials != null

        fun isJsonValue(): Boolean = jsonValue != null

        /**
         * Direct WhatsApp Business Account credentials for a profile.
         * An omitted account leaves WhatsApp unconfigured; it is never inherited.
         * Credentials must be obtained from Meta Business Manager by creating a System User with
         * whatsapp_business_messaging and whatsapp_business_management scopes.
         */
        fun asSentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials(): SentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials = sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials.getOrThrow("sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials")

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
         * Optional<String> result = whatsappBusinessAccount.accept(new WhatsappBusinessAccount.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitSentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials(SentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials) {
         *         return Optional.of(sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials.toString());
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
                sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials != null -> visitor.visitSentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials(sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials)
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
        fun validate(): WhatsappBusinessAccount =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitSentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials(sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials: SentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials) {
                      sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials.validate()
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
                override fun visitSentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials(sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials: SentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials) = sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is WhatsappBusinessAccount && sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials == other.sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials, jsonValue)

        override fun toString(): String =
            when {
                sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials != null -> "WhatsappBusinessAccount{sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials=$sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials}"
                jsonValue != null -> "WhatsappBusinessAccount{jsonValue=$jsonValue}"
                _json != null -> "WhatsappBusinessAccount{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid WhatsappBusinessAccount")
            }

        companion object {

            /**
             * Direct WhatsApp Business Account credentials for a profile.
             * An omitted account leaves WhatsApp unconfigured; it is never inherited.
             * Credentials must be obtained from Meta Business Manager by creating a System User with
             * whatsapp_business_messaging and whatsapp_business_management scopes.
             */
            @JvmStatic
            fun ofSentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials(sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials: SentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials) = WhatsappBusinessAccount(sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials = sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = WhatsappBusinessAccount(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [WhatsappBusinessAccount] to a value of type [T]. */
        interface Visitor<out T> {

            /**
             * Direct WhatsApp Business Account credentials for a profile.
             * An omitted account leaves WhatsApp unconfigured; it is never inherited.
             * Credentials must be obtained from Meta Business Manager by creating a System User with
             * whatsapp_business_messaging and whatsapp_business_management scopes.
             */
            fun visitSentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials(sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials: SentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [WhatsappBusinessAccount] to a value of type [T].
             *
             * An instance of [WhatsappBusinessAccount] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown WhatsappBusinessAccount: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<WhatsappBusinessAccount>(WhatsappBusinessAccount::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): WhatsappBusinessAccount {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<SentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials>())
                          ?.let {
                              WhatsappBusinessAccount(sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              WhatsappBusinessAccount(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> WhatsappBusinessAccount(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<WhatsappBusinessAccount>(WhatsappBusinessAccount::class) {

            override fun serialize(value: WhatsappBusinessAccount, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials != null -> generator.writeObject(value.sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid WhatsappBusinessAccount")
              }
            }
        }

        /**
         * Direct WhatsApp Business Account credentials for a profile.
         * An omitted account leaves WhatsApp unconfigured; it is never inherited.
         * Credentials must be obtained from Meta Business Manager by creating a System User with
         * whatsapp_business_messaging and whatsapp_business_management scopes.
         */
        class SentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
            private val accessToken: JsonField<String>,
            private val wabaId: JsonField<String>,
            private val phoneNumberId: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,

        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("access_token") @ExcludeMissing accessToken: JsonField<String> = JsonMissing.of(),
                @JsonProperty("waba_id") @ExcludeMissing wabaId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("phone_number_id") @ExcludeMissing phoneNumberId: JsonField<String> = JsonMissing.of()
            ) : this(
              accessToken,
              wabaId,
              phoneNumberId,
              mutableMapOf(),
            )

            /**
             * System User access token with whatsapp_business_messaging and
             * whatsapp_business_management permissions. This value is stored securely
             * and never returned in API responses.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value).
             */
            fun accessToken(): String = accessToken.getRequired("access_token")

            /**
             * WhatsApp Business Account ID from Meta Business Manager
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value).
             */
            fun wabaId(): String = wabaId.getRequired("waba_id")

            /**
             * Phone Number ID of an existing number already registered under this WABA in Meta Business Manager.
             * Optional — when omitted, a number will be provisioned from our pool and registered in the WABA
             * during the onboarding flow. When provided, the number must already exist in the WABA.
             *
             * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
             */
            fun phoneNumberId(): Optional<String> = phoneNumberId.getOptional("phone_number_id")

            /**
             * Returns the raw JSON value of [accessToken].
             *
             * Unlike [accessToken], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("access_token")
            @ExcludeMissing
            fun _accessToken(): JsonField<String> = accessToken

            /**
             * Returns the raw JSON value of [wabaId].
             *
             * Unlike [wabaId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("waba_id")
            @ExcludeMissing
            fun _wabaId(): JsonField<String> = wabaId

            /**
             * Returns the raw JSON value of [phoneNumberId].
             *
             * Unlike [phoneNumberId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("phone_number_id")
            @ExcludeMissing
            fun _phoneNumberId(): JsonField<String> = phoneNumberId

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
                 * Returns a mutable builder for constructing an instance of [SentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials].
                 *
                 * The following fields are required:
                 *
                 * ```java
                 * .accessToken()
                 * .wabaId()
                 * ```
                 */
                @JvmStatic
                fun builder() = Builder()
            }

            /** A builder for [SentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials]. */
            class Builder internal constructor() {

                private var accessToken: JsonField<String>? = null
                private var wabaId: JsonField<String>? = null
                private var phoneNumberId: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials: SentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials) =
                    apply {
                        accessToken = sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials.accessToken
                        wabaId = sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials.wabaId
                        phoneNumberId = sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials.phoneNumberId
                        additionalProperties = sentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials.additionalProperties.toMutableMap()
                    }

                /**
                 * System User access token with whatsapp_business_messaging and
                 * whatsapp_business_management permissions. This value is stored securely
                 * and never returned in API responses.
                 */
                fun accessToken(accessToken: String) = accessToken(JsonField.of(accessToken))

                /**
                 * Sets [Builder.accessToken] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.accessToken] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun accessToken(accessToken: JsonField<String>) =
                    apply {
                        this.accessToken = accessToken
                    }

                /** WhatsApp Business Account ID from Meta Business Manager */
                fun wabaId(wabaId: String) = wabaId(JsonField.of(wabaId))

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

                /**
                 * Phone Number ID of an existing number already registered under this WABA in Meta Business Manager.
                 * Optional — when omitted, a number will be provisioned from our pool and registered in the WABA
                 * during the onboarding flow. When provided, the number must already exist in the WABA.
                 */
                fun phoneNumberId(phoneNumberId: String?) = phoneNumberId(JsonField.ofNullable(phoneNumberId))

                /** Alias for calling [Builder.phoneNumberId] with `phoneNumberId.orElse(null)`. */
                fun phoneNumberId(phoneNumberId: Optional<String>) = phoneNumberId(phoneNumberId.getOrNull())

                /**
                 * Sets [Builder.phoneNumberId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.phoneNumberId] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun phoneNumberId(phoneNumberId: JsonField<String>) =
                    apply {
                        this.phoneNumberId = phoneNumberId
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
                 * Returns an immutable instance of [SentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 *
                 * ```java
                 * .accessToken()
                 * .wabaId()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): SentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials =
                    SentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials(
                      checkRequired(
                        "accessToken", accessToken
                      ),
                      checkRequired(
                        "wabaId", wabaId
                      ),
                      phoneNumberId,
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
            fun validate(): SentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials =
                apply {
                    if (validated) {
                      return@apply
                    }

                    accessToken()
                    wabaId()
                    phoneNumberId()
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
            internal fun validity(): Int = (if (accessToken.asKnown().isPresent) 1 else 0) + (if (wabaId.asKnown().isPresent) 1 else 0) + (if (phoneNumberId.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
              if (this === other) {
                  return true
              }

              return other is SentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials && accessToken == other.accessToken && wabaId == other.wabaId && phoneNumberId == other.phoneNumberId && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(accessToken, wabaId, phoneNumberId, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "SentDmServicesEndpointsCustomerApIv3ProfilesRequestsWhatsappBusinessAccountCredentials{accessToken=$accessToken, wabaId=$wabaId, phoneNumberId=$phoneNumberId, additionalProperties=$additionalProperties}"
        }
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is ProfileCreateParams && idempotencyKey == other.idempotencyKey && xProfileId == other.xProfileId && body == other.body && additionalHeaders == other.additionalHeaders && additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(idempotencyKey, xProfileId, body, additionalHeaders, additionalQueryParams)

    override fun toString() = "ProfileCreateParams{idempotencyKey=$idempotencyKey, xProfileId=$xProfileId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
