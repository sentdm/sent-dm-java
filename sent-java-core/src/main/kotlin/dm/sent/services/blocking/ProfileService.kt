// File generated from our OpenAPI spec by Stainless.

package dm.sent.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import dm.sent.core.ClientOptions
import dm.sent.core.RequestOptions
import dm.sent.core.http.HttpResponse
import dm.sent.core.http.HttpResponseFor
import dm.sent.models.profiles.ApiResponseOfProfileCompletionResult
import dm.sent.models.profiles.ApiResponseOfProfileDetail
import dm.sent.models.profiles.ApiResponseOfProfilesList
import dm.sent.models.profiles.ProfileCompleteParams
import dm.sent.models.profiles.ProfileCreateParams
import dm.sent.models.profiles.ProfileDeleteParams
import dm.sent.models.profiles.ProfileListParams
import dm.sent.models.profiles.ProfileRetrieveParams
import dm.sent.models.profiles.ProfileUpdateParams
import dm.sent.services.blocking.profiles.CampaignService
import java.util.function.Consumer

/**
 * **Deprecated — use Sender Profiles.**
 *
 * The original profile resource, kept because it has live callers. It still works, and its
 * replacement is `/v3/sender-profiles`, which takes the identity and the campaign in one call
 * instead of across three.
 *
 * New integrations should not start here.
 */
interface ProfileService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ProfileService

    /**
     * **Deprecated — use Sender Profiles.**
     *
     * The original profile resource, kept because it has live callers. It still works, and its
     * replacement is `/v3/sender-profiles`, which takes the identity and the campaign in one call
     * instead of across three.
     *
     * New integrations should not start here.
     */
    fun campaigns(): CampaignService

    /**
     * **Deprecated.** This endpoint is replaced by `/v3/sender-profiles` and will be removed in a
     * future release. New integrations should use `/v3/sender-profiles`, which models a profile's
     * markets, compliance, brand, campaigns and billing explicitly.
     *
     * Creates a new sender profile within an organization. Profiles represent different brands,
     * departments, or use cases, each with their own messaging configuration and settings. Requires
     * admin role in the organization: a signed-in admin, or an API key issued with the admin role.
     *
     * ## WhatsApp Business Account
     *
     * To connect WhatsApp, provide `whatsapp_business_account` with `waba_id` and `access_token`.
     * You can also supply `phone_number_id` for an existing number. Obtain these from Meta Business
     * Manager by creating a System User with `whatsapp_business_messaging` and
     * `whatsapp_business_management` permissions.
     *
     * Omit the object to create a profile without WhatsApp. The organization’s account is never
     * inherited. Only creation with credentials returns a live `waba_id`. Profile reads and updates
     * omit it. Sandbox creation can return a placeholder ID.
     *
     * ## Brand
     *
     * Include the optional `brand` field to create the brand for this profile at the same time.
     * Cannot be used when `inherit_tcr_brand` is `true`.
     *
     * ## Payment Details
     *
     * `billing_model` defaults to `profile`. Explicit `profile` and `profile_and_organization`
     * require `billing_contact` for validation. This legacy route does not save an invoice
     * recipient or register a card. Omit `payment_details` and manage payment methods in the
     * dashboard.
     */
    @Deprecated("deprecated")
    fun create(): ApiResponseOfProfileDetail = create(ProfileCreateParams.none())

    /** @see create */
    @Deprecated("deprecated")
    fun create(
        params: ProfileCreateParams = ProfileCreateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ApiResponseOfProfileDetail

    /** @see create */
    @Deprecated("deprecated")
    fun create(
        params: ProfileCreateParams = ProfileCreateParams.none()
    ): ApiResponseOfProfileDetail = create(params, RequestOptions.none())

    /** @see create */
    @Deprecated("deprecated")
    fun create(requestOptions: RequestOptions): ApiResponseOfProfileDetail =
        create(ProfileCreateParams.none(), requestOptions)

    /**
     * **Deprecated.** This endpoint is replaced by `/v3/sender-profiles` and will be removed in a
     * future release. New integrations should use `/v3/sender-profiles`, which models a profile's
     * markets, compliance, brand, campaigns and billing explicitly.
     *
     * Retrieves detailed information about a specific sender profile within an organization,
     * including brand and KYC information if a brand has been configured.
     */
    @Deprecated("deprecated")
    fun retrieve(profileId: String): ApiResponseOfProfileDetail =
        retrieve(profileId, ProfileRetrieveParams.none())

    /** @see retrieve */
    @Deprecated("deprecated")
    fun retrieve(
        profileId: String,
        params: ProfileRetrieveParams = ProfileRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ApiResponseOfProfileDetail =
        retrieve(params.toBuilder().profileId(profileId).build(), requestOptions)

    /** @see retrieve */
    @Deprecated("deprecated")
    fun retrieve(
        profileId: String,
        params: ProfileRetrieveParams = ProfileRetrieveParams.none(),
    ): ApiResponseOfProfileDetail = retrieve(profileId, params, RequestOptions.none())

    /** @see retrieve */
    @Deprecated("deprecated")
    fun retrieve(
        params: ProfileRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ApiResponseOfProfileDetail

    /** @see retrieve */
    @Deprecated("deprecated")
    fun retrieve(params: ProfileRetrieveParams): ApiResponseOfProfileDetail =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    @Deprecated("deprecated")
    fun retrieve(profileId: String, requestOptions: RequestOptions): ApiResponseOfProfileDetail =
        retrieve(profileId, ProfileRetrieveParams.none(), requestOptions)

    /**
     * **Deprecated.** This endpoint is replaced by `/v3/sender-profiles` and will be removed in a
     * future release. New integrations should use `/v3/sender-profiles`, which models a profile's
     * markets, compliance, brand, campaigns and billing explicitly.
     *
     * Updates a profile's configuration and settings. Requires admin role in the organization: a
     * signed-in admin, or an API key issued with the admin role. Supply at least one supported
     * change. An SMS number can be changed on its own. Number transfers involve separate
     * operations. If release or association fails, other profile edits may already be saved and the
     * old number may have been released. Check assignments before retrying. Replace an existing US
     * SMS sender with a US number. Without a US sender, a first non-US assignment adds a sender in
     * that market and `sending_phone_number` stays null. Check `GET /v3/channels/sms` for market
     * senders. A number being released cannot be the final sender on the other channel. A
     * WhatsApp-only change cannot release a number used by SMS in any market, MMS or voice.
     * Configure WhatsApp on the profile before assigning a WhatsApp number. Changing the number
     * clears its old Meta phone number ID. The new number needs registration before it can send. An
     * empty `sending_phone_number` releases the current US sender when paired with another
     * supported edit. Empty input alone returns 400. Whitespace alone is ignored. Set `short_name`
     * to `""` to clear it. Omission, null and whitespace-only input leave it unchanged.
     *
     * ## Brand Management
     *
     * Include the optional `brand` field to create or update the brand associated with this
     * profile. The brand holds KYC and TCR compliance data (legal business info, contact details,
     * messaging vertical). Once a brand has been submitted to TCR it cannot be modified. Setting
     * `inherit_tcr_brand: true` and providing `brand` in the same request is not allowed.
     *
     * ## Payment Details
     *
     * Only `billing_model` changes billing. Switching to `profile` or `profile_and_organization`
     * requires `billing_contact`. It is validated for compatibility but does not change the invoice
     * recipient. Sandbox checks billing transitions only for an existing profile you administer in
     * this organization. A request with only `billing_contact` returns `400`. Do not send
     * `payment_details`: this route does not register a card. Manage payment methods in the
     * dashboard.
     *
     * ## Deprecated fields
     *
     * `sending_phone_number_profile_id` and `sending_whatsapp_number_profile_id` are **accepted and
     * ignored**. Sender borrowing is gone: a profile cannot send from another profile's number,
     * because two profiles behind one sender makes an inbound reply and a delivery receipt
     * ambiguous about whose they are.
     *
     * Neither field counts as a change. Sending only retired fields returns `400`. Both read back
     * as `null`.
     *
     * Give the profile a sender of its own instead — `POST /v3/channels/sms` or `POST
     * /v3/channels/whatsapp`, sent with the `x-profile-id` header naming it.
     */
    @Deprecated("deprecated")
    fun update(profileId: String): ApiResponseOfProfileDetail =
        update(profileId, ProfileUpdateParams.none())

    /** @see update */
    @Deprecated("deprecated")
    fun update(
        profileId: String,
        params: ProfileUpdateParams = ProfileUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ApiResponseOfProfileDetail =
        update(params.toBuilder().profileId(profileId).build(), requestOptions)

    /** @see update */
    @Deprecated("deprecated")
    fun update(
        profileId: String,
        params: ProfileUpdateParams = ProfileUpdateParams.none(),
    ): ApiResponseOfProfileDetail = update(profileId, params, RequestOptions.none())

    /** @see update */
    @Deprecated("deprecated")
    fun update(
        params: ProfileUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ApiResponseOfProfileDetail

    /** @see update */
    @Deprecated("deprecated")
    fun update(params: ProfileUpdateParams): ApiResponseOfProfileDetail =
        update(params, RequestOptions.none())

    /** @see update */
    @Deprecated("deprecated")
    fun update(profileId: String, requestOptions: RequestOptions): ApiResponseOfProfileDetail =
        update(profileId, ProfileUpdateParams.none(), requestOptions)

    /**
     * **Deprecated.** This endpoint is replaced by `/v3/sender-profiles` and will be removed in a
     * future release. New integrations should use `/v3/sender-profiles`, which models a profile's
     * markets, compliance, brand, campaigns and billing explicitly.
     *
     * Retrieves all sender profiles within an organization, including brand information for each
     * profile. Profiles represent different brands, departments, or use cases within an
     * organization, each with their own messaging configuration.
     */
    @Deprecated("deprecated") fun list(): ApiResponseOfProfilesList = list(ProfileListParams.none())

    /** @see list */
    @Deprecated("deprecated")
    fun list(
        params: ProfileListParams = ProfileListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ApiResponseOfProfilesList

    /** @see list */
    @Deprecated("deprecated")
    fun list(params: ProfileListParams = ProfileListParams.none()): ApiResponseOfProfilesList =
        list(params, RequestOptions.none())

    /** @see list */
    @Deprecated("deprecated")
    fun list(requestOptions: RequestOptions): ApiResponseOfProfilesList =
        list(ProfileListParams.none(), requestOptions)

    /**
     * **Deprecated.** This endpoint is replaced by `/v3/sender-profiles` and will be removed in a
     * future release. New integrations should use `/v3/sender-profiles`, which models a profile's
     * markets, compliance, brand, campaigns and billing explicitly.
     *
     * Soft deletes a sender profile. The profile will be marked as deleted but data is retained.
     * Resource cleanup is best effort. Numbers may remain assigned. WhatsApp deregistration is
     * attempted only for the last live account using the number. Requires admin role in the
     * organization: a signed-in admin, or an API key issued with the admin role.
     *
     * A number it holds that your WhatsApp Business Account still carries refuses the delete with a
     * `409 CONFLICT_012`, and nothing is deleted: the number would return to our shared inventory
     * while Meta still routes WhatsApp to it, and only you can take it off the account — deregister
     * **and** delete it in WhatsApp Manager, then try again. A `409 CONFLICT_013` means the account
     * could not be read, so we cannot tell.
     */
    @Deprecated("deprecated")
    fun delete(profileId: String) = delete(profileId, ProfileDeleteParams.none())

    /** @see delete */
    @Deprecated("deprecated")
    fun delete(
        profileId: String,
        params: ProfileDeleteParams = ProfileDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = delete(params.toBuilder().profileId(profileId).build(), requestOptions)

    /** @see delete */
    @Deprecated("deprecated")
    fun delete(profileId: String, params: ProfileDeleteParams = ProfileDeleteParams.none()) =
        delete(profileId, params, RequestOptions.none())

    /** @see delete */
    @Deprecated("deprecated")
    fun delete(params: ProfileDeleteParams, requestOptions: RequestOptions = RequestOptions.none())

    /** @see delete */
    @Deprecated("deprecated")
    fun delete(params: ProfileDeleteParams) = delete(params, RequestOptions.none())

    /** @see delete */
    @Deprecated("deprecated")
    fun delete(profileId: String, requestOptions: RequestOptions) =
        delete(profileId, ProfileDeleteParams.none(), requestOptions)

    /**
     * **Deprecated.** This endpoint is replaced by `/v3/sender-profiles` and will be removed in a
     * future release. New integrations should use `/v3/sender-profiles`, which models a profile's
     * markets, compliance, brand, campaigns and billing explicitly.
     *
     * Checks setup prerequisites in order. A failure returns 400 at that step; correct it and retry
     * to check the remaining steps. An already onboarded profile that passes the initial checks
     * returns 200. Otherwise a successful request returns 202 and starts background provisioning.
     * Sent attempts to report the outcome to `webHookUrl`. A 202 does not guarantee activation or
     * callback delivery.
     *
     * Requires admin role: a signed-in admin, or an API key issued with the admin role. The key can
     * be the organization's or the profile's own, and its account must be an admin or owner of the
     * profile, or of the organization it belongs to. The key a new profile is issued is a developer
     * key and is refused.
     *
     * Live setup checks the following prerequisites. The last check applies only to profiles that
     * still need onboarding. Sandbox returns a simulated 202 after access checks and skips
     * provisioning.
     * - Profile must have a name, short name, and description (short name max 50 characters,
     *   description max 5000)
     * - webHookUrl must be supplied on the request
     * - A KYC form submission is required
     * - A brand is required, either on the profile or inherited from the parent organization
     * - TCR applications must have at least one campaign, own or inherited
     * - Main destinations outside the US must satisfy the applicable document groups
     * - TCR applications must state whether they inherit the organization's TCR brand and campaign
     *
     * Outcome:
     * - Successful onboarding sets the profile's public status to `approved`. Check the brand,
     *   campaigns and channels separately for registration and availability.
     * - A profile can complete setup without WhatsApp.
     * - If the callback does not arrive, read the profile before retrying. A failed attempt can
     *   leave some setup steps complete.
     */
    @Deprecated("deprecated")
    fun complete(
        profileId: String,
        params: ProfileCompleteParams,
    ): ApiResponseOfProfileCompletionResult = complete(profileId, params, RequestOptions.none())

    /** @see complete */
    @Deprecated("deprecated")
    fun complete(
        profileId: String,
        params: ProfileCompleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ApiResponseOfProfileCompletionResult =
        complete(params.toBuilder().profileId(profileId).build(), requestOptions)

    /** @see complete */
    @Deprecated("deprecated")
    fun complete(params: ProfileCompleteParams): ApiResponseOfProfileCompletionResult =
        complete(params, RequestOptions.none())

    /** @see complete */
    @Deprecated("deprecated")
    fun complete(
        params: ProfileCompleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ApiResponseOfProfileCompletionResult

    /** A view of [ProfileService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ProfileService.WithRawResponse

        /**
         * **Deprecated — use Sender Profiles.**
         *
         * The original profile resource, kept because it has live callers. It still works, and its
         * replacement is `/v3/sender-profiles`, which takes the identity and the campaign in one
         * call instead of across three.
         *
         * New integrations should not start here.
         */
        fun campaigns(): CampaignService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /v3/profiles`, but is otherwise the same as
         * [ProfileService.create].
         */
        @Deprecated("deprecated")
        @MustBeClosed
        fun create(): HttpResponseFor<ApiResponseOfProfileDetail> =
            create(ProfileCreateParams.none())

        /** @see create */
        @Deprecated("deprecated")
        @MustBeClosed
        fun create(
            params: ProfileCreateParams = ProfileCreateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ApiResponseOfProfileDetail>

        /** @see create */
        @Deprecated("deprecated")
        @MustBeClosed
        fun create(
            params: ProfileCreateParams = ProfileCreateParams.none()
        ): HttpResponseFor<ApiResponseOfProfileDetail> = create(params, RequestOptions.none())

        /** @see create */
        @Deprecated("deprecated")
        @MustBeClosed
        fun create(requestOptions: RequestOptions): HttpResponseFor<ApiResponseOfProfileDetail> =
            create(ProfileCreateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v3/profiles/{profileId}`, but is otherwise the same
         * as [ProfileService.retrieve].
         */
        @Deprecated("deprecated")
        @MustBeClosed
        fun retrieve(profileId: String): HttpResponseFor<ApiResponseOfProfileDetail> =
            retrieve(profileId, ProfileRetrieveParams.none())

        /** @see retrieve */
        @Deprecated("deprecated")
        @MustBeClosed
        fun retrieve(
            profileId: String,
            params: ProfileRetrieveParams = ProfileRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ApiResponseOfProfileDetail> =
            retrieve(params.toBuilder().profileId(profileId).build(), requestOptions)

        /** @see retrieve */
        @Deprecated("deprecated")
        @MustBeClosed
        fun retrieve(
            profileId: String,
            params: ProfileRetrieveParams = ProfileRetrieveParams.none(),
        ): HttpResponseFor<ApiResponseOfProfileDetail> =
            retrieve(profileId, params, RequestOptions.none())

        /** @see retrieve */
        @Deprecated("deprecated")
        @MustBeClosed
        fun retrieve(
            params: ProfileRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ApiResponseOfProfileDetail>

        /** @see retrieve */
        @Deprecated("deprecated")
        @MustBeClosed
        fun retrieve(params: ProfileRetrieveParams): HttpResponseFor<ApiResponseOfProfileDetail> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @Deprecated("deprecated")
        @MustBeClosed
        fun retrieve(
            profileId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ApiResponseOfProfileDetail> =
            retrieve(profileId, ProfileRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /v3/profiles/{profileId}`, but is otherwise the
         * same as [ProfileService.update].
         */
        @Deprecated("deprecated")
        @MustBeClosed
        fun update(profileId: String): HttpResponseFor<ApiResponseOfProfileDetail> =
            update(profileId, ProfileUpdateParams.none())

        /** @see update */
        @Deprecated("deprecated")
        @MustBeClosed
        fun update(
            profileId: String,
            params: ProfileUpdateParams = ProfileUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ApiResponseOfProfileDetail> =
            update(params.toBuilder().profileId(profileId).build(), requestOptions)

        /** @see update */
        @Deprecated("deprecated")
        @MustBeClosed
        fun update(
            profileId: String,
            params: ProfileUpdateParams = ProfileUpdateParams.none(),
        ): HttpResponseFor<ApiResponseOfProfileDetail> =
            update(profileId, params, RequestOptions.none())

        /** @see update */
        @Deprecated("deprecated")
        @MustBeClosed
        fun update(
            params: ProfileUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ApiResponseOfProfileDetail>

        /** @see update */
        @Deprecated("deprecated")
        @MustBeClosed
        fun update(params: ProfileUpdateParams): HttpResponseFor<ApiResponseOfProfileDetail> =
            update(params, RequestOptions.none())

        /** @see update */
        @Deprecated("deprecated")
        @MustBeClosed
        fun update(
            profileId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ApiResponseOfProfileDetail> =
            update(profileId, ProfileUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v3/profiles`, but is otherwise the same as
         * [ProfileService.list].
         */
        @Deprecated("deprecated")
        @MustBeClosed
        fun list(): HttpResponseFor<ApiResponseOfProfilesList> = list(ProfileListParams.none())

        /** @see list */
        @Deprecated("deprecated")
        @MustBeClosed
        fun list(
            params: ProfileListParams = ProfileListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ApiResponseOfProfilesList>

        /** @see list */
        @Deprecated("deprecated")
        @MustBeClosed
        fun list(
            params: ProfileListParams = ProfileListParams.none()
        ): HttpResponseFor<ApiResponseOfProfilesList> = list(params, RequestOptions.none())

        /** @see list */
        @Deprecated("deprecated")
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<ApiResponseOfProfilesList> =
            list(ProfileListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /v3/profiles/{profileId}`, but is otherwise the
         * same as [ProfileService.delete].
         */
        @Deprecated("deprecated")
        @MustBeClosed
        fun delete(profileId: String): HttpResponse = delete(profileId, ProfileDeleteParams.none())

        /** @see delete */
        @Deprecated("deprecated")
        @MustBeClosed
        fun delete(
            profileId: String,
            params: ProfileDeleteParams = ProfileDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = delete(params.toBuilder().profileId(profileId).build(), requestOptions)

        /** @see delete */
        @Deprecated("deprecated")
        @MustBeClosed
        fun delete(
            profileId: String,
            params: ProfileDeleteParams = ProfileDeleteParams.none(),
        ): HttpResponse = delete(profileId, params, RequestOptions.none())

        /** @see delete */
        @Deprecated("deprecated")
        @MustBeClosed
        fun delete(
            params: ProfileDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see delete */
        @Deprecated("deprecated")
        @MustBeClosed
        fun delete(params: ProfileDeleteParams): HttpResponse =
            delete(params, RequestOptions.none())

        /** @see delete */
        @Deprecated("deprecated")
        @MustBeClosed
        fun delete(profileId: String, requestOptions: RequestOptions): HttpResponse =
            delete(profileId, ProfileDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v3/profiles/{profileId}/complete`, but is
         * otherwise the same as [ProfileService.complete].
         */
        @Deprecated("deprecated")
        @MustBeClosed
        fun complete(
            profileId: String,
            params: ProfileCompleteParams,
        ): HttpResponseFor<ApiResponseOfProfileCompletionResult> =
            complete(profileId, params, RequestOptions.none())

        /** @see complete */
        @Deprecated("deprecated")
        @MustBeClosed
        fun complete(
            profileId: String,
            params: ProfileCompleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ApiResponseOfProfileCompletionResult> =
            complete(params.toBuilder().profileId(profileId).build(), requestOptions)

        /** @see complete */
        @Deprecated("deprecated")
        @MustBeClosed
        fun complete(
            params: ProfileCompleteParams
        ): HttpResponseFor<ApiResponseOfProfileCompletionResult> =
            complete(params, RequestOptions.none())

        /** @see complete */
        @Deprecated("deprecated")
        @MustBeClosed
        fun complete(
            params: ProfileCompleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ApiResponseOfProfileCompletionResult>
    }
}
