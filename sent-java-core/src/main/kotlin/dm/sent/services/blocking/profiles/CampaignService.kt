// File generated from our OpenAPI spec by Stainless.

package dm.sent.services.blocking.profiles

import com.google.errorprone.annotations.MustBeClosed
import dm.sent.core.ClientOptions
import dm.sent.core.RequestOptions
import dm.sent.core.http.HttpResponse
import dm.sent.core.http.HttpResponseFor
import dm.sent.models.profiles.campaigns.ApiResponseOfBrandCampaign
import dm.sent.models.profiles.campaigns.ApiResponseOfListOfBrandCampaign
import dm.sent.models.profiles.campaigns.CampaignCreateParams
import dm.sent.models.profiles.campaigns.CampaignDeleteParams
import dm.sent.models.profiles.campaigns.CampaignListParams
import dm.sent.models.profiles.campaigns.CampaignUpdateParams
import dm.sent.services.blocking.profiles.CampaignService
import java.util.function.Consumer

/**
 * **Deprecated — use Sender Profiles.**
 *
 * The original profile resource, kept because it has live callers. It still works, and its replacement is `/v3/sender-profiles`, which takes the identity and the campaign in one call instead of across three.
 *
 * New integrations should not start here.
 */
interface CampaignService {

    /** Returns a view of this service that provides access to raw HTTP responses for each method. */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CampaignService

    /**
     * **Deprecated.** This endpoint is replaced by `/v3/sender-profiles` and will be removed in a future release. It still behaves exactly as before, so nothing needs to change today — but new integrations should use `/v3/sender-profiles`, which models a profile's markets, compliance, brand, campaigns and billing explicitly.
     *
     * Creates a new campaign scoped under the brand of the specified profile. Each campaign must include at least one use case with sample messages.
     */
    @Deprecated("deprecated")
    fun create(profileId: String, params: CampaignCreateParams): ApiResponseOfBrandCampaign =
        create(
          profileId,
          params,
          RequestOptions.none(),
        )

    /** @see create */
    @Deprecated("deprecated")
    fun create(profileId: String, params: CampaignCreateParams, requestOptions: RequestOptions = RequestOptions.none()): ApiResponseOfBrandCampaign =
        create(
          params.toBuilder()
              .profileId(profileId)
              .build(), requestOptions
        )

    /** @see create */
    @Deprecated("deprecated")
    fun create(params: CampaignCreateParams): ApiResponseOfBrandCampaign =
        create(
          params, RequestOptions.none()
        )

    /** @see create */
    @Deprecated("deprecated")
    fun create(params: CampaignCreateParams, requestOptions: RequestOptions = RequestOptions.none()): ApiResponseOfBrandCampaign

    /**
     * **Deprecated.** This endpoint is replaced by `/v3/sender-profiles` and will be removed in a future release. It still behaves exactly as before, so nothing needs to change today — but new integrations should use `/v3/sender-profiles`, which models a profile's markets, compliance, brand, campaigns and billing explicitly.
     *
     * Updates an existing campaign under the brand of the specified profile. Once the campaign has been submitted to TCR its volume can no longer move between low volume (under 2,000 messages a day) and high volume.
     */
    @Deprecated("deprecated")
    fun update(campaignId: String, params: CampaignUpdateParams): ApiResponseOfBrandCampaign =
        update(
          campaignId,
          params,
          RequestOptions.none(),
        )

    /** @see update */
    @Deprecated("deprecated")
    fun update(campaignId: String, params: CampaignUpdateParams, requestOptions: RequestOptions = RequestOptions.none()): ApiResponseOfBrandCampaign =
        update(
          params.toBuilder()
              .campaignId(campaignId)
              .build(), requestOptions
        )

    /** @see update */
    @Deprecated("deprecated")
    fun update(params: CampaignUpdateParams): ApiResponseOfBrandCampaign =
        update(
          params, RequestOptions.none()
        )

    /** @see update */
    @Deprecated("deprecated")
    fun update(params: CampaignUpdateParams, requestOptions: RequestOptions = RequestOptions.none()): ApiResponseOfBrandCampaign

    /**
     * **Deprecated.** This endpoint is replaced by `/v3/sender-profiles` and will be removed in a future release. It still behaves exactly as before, so nothing needs to change today — but new integrations should use `/v3/sender-profiles`, which models a profile's markets, compliance, brand, campaigns and billing explicitly.
     *
     * Retrieves all campaigns linked to the profile's brand, including use cases and sample messages. A profile with inherit_tcr_campaign=true gets its organization's campaigns and, beside them, any campaign of its own (added with POST /v3/channels/sms/US/TEN_DLC/campaigns); `isInherited` says which is which.
     */
    @Deprecated("deprecated")
    fun list(profileId: String): ApiResponseOfListOfBrandCampaign =
        list(
          profileId, CampaignListParams.none()
        )

    /** @see list */
    @Deprecated("deprecated")
    fun list(profileId: String, params: CampaignListParams = CampaignListParams.none(), requestOptions: RequestOptions = RequestOptions.none()): ApiResponseOfListOfBrandCampaign =
        list(
          params.toBuilder()
              .profileId(profileId)
              .build(), requestOptions
        )

    /** @see list */
    @Deprecated("deprecated")
    fun list(profileId: String, params: CampaignListParams = CampaignListParams.none()): ApiResponseOfListOfBrandCampaign =
        list(
          profileId,
          params,
          RequestOptions.none(),
        )

    /** @see list */
    @Deprecated("deprecated")
    fun list(params: CampaignListParams, requestOptions: RequestOptions = RequestOptions.none()): ApiResponseOfListOfBrandCampaign

    /** @see list */
    @Deprecated("deprecated")
    fun list(params: CampaignListParams): ApiResponseOfListOfBrandCampaign =
        list(
          params, RequestOptions.none()
        )

    /** @see list */
    @Deprecated("deprecated")
    fun list(profileId: String, requestOptions: RequestOptions): ApiResponseOfListOfBrandCampaign =
        list(
          profileId,
          CampaignListParams.none(),
          requestOptions,
        )

    /**
     * **Deprecated.** This endpoint is replaced by `/v3/sender-profiles` and will be removed in a future release. It still behaves exactly as before, so nothing needs to change today — but new integrations should use `/v3/sender-profiles`, which models a profile's markets, compliance, brand, campaigns and billing explicitly.
     *
     * Deletes a campaign from the profile's own brand. A profile with only an inherited brand can list campaigns but gets 404 here. Numbers are detached before deregistration. If some remain bound, the campaign stays and the request can return 400 with other numbers already detached. Check assignments before retrying.
     */
    @Deprecated("deprecated")
    fun delete(campaignId: String, params: CampaignDeleteParams) =
        delete(
          campaignId,
          params,
          RequestOptions.none(),
        )

    /** @see delete */
    @Deprecated("deprecated")
    fun delete(campaignId: String, params: CampaignDeleteParams, requestOptions: RequestOptions = RequestOptions.none()) =
        delete(
          params.toBuilder()
              .campaignId(campaignId)
              .build(), requestOptions
        )

    /** @see delete */
    @Deprecated("deprecated")
    fun delete(params: CampaignDeleteParams) =
        delete(
          params, RequestOptions.none()
        )

    /** @see delete */
    @Deprecated("deprecated")
    fun delete(params: CampaignDeleteParams, requestOptions: RequestOptions = RequestOptions.none())

    /** A view of [CampaignService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): CampaignService.WithRawResponse

        /** Returns a raw HTTP response for `post /v3/profiles/{profileId}/campaigns`, but is otherwise the             same as [CampaignService.create]. */
        @Deprecated("deprecated")
        @MustBeClosed
        fun create(profileId: String, params: CampaignCreateParams): HttpResponseFor<ApiResponseOfBrandCampaign> =
            create(
              profileId,
              params,
              RequestOptions.none(),
            )

        /** @see create */
        @Deprecated("deprecated")
        @MustBeClosed
        fun create(profileId: String, params: CampaignCreateParams, requestOptions: RequestOptions = RequestOptions.none()): HttpResponseFor<ApiResponseOfBrandCampaign> =
            create(
              params.toBuilder()
                  .profileId(profileId)
                  .build(), requestOptions
            )

        /** @see create */
        @Deprecated("deprecated")
        @MustBeClosed
        fun create(params: CampaignCreateParams): HttpResponseFor<ApiResponseOfBrandCampaign> =
            create(
              params, RequestOptions.none()
            )

        /** @see create */
        @Deprecated("deprecated")
        @MustBeClosed
        fun create(params: CampaignCreateParams, requestOptions: RequestOptions = RequestOptions.none()): HttpResponseFor<ApiResponseOfBrandCampaign>

        /** Returns a raw HTTP response for `put /v3/profiles/{profileId}/campaigns/{campaignId}`, but is otherwise the             same as [CampaignService.update]. */
        @Deprecated("deprecated")
        @MustBeClosed
        fun update(campaignId: String, params: CampaignUpdateParams): HttpResponseFor<ApiResponseOfBrandCampaign> =
            update(
              campaignId,
              params,
              RequestOptions.none(),
            )

        /** @see update */
        @Deprecated("deprecated")
        @MustBeClosed
        fun update(campaignId: String, params: CampaignUpdateParams, requestOptions: RequestOptions = RequestOptions.none()): HttpResponseFor<ApiResponseOfBrandCampaign> =
            update(
              params.toBuilder()
                  .campaignId(campaignId)
                  .build(), requestOptions
            )

        /** @see update */
        @Deprecated("deprecated")
        @MustBeClosed
        fun update(params: CampaignUpdateParams): HttpResponseFor<ApiResponseOfBrandCampaign> =
            update(
              params, RequestOptions.none()
            )

        /** @see update */
        @Deprecated("deprecated")
        @MustBeClosed
        fun update(params: CampaignUpdateParams, requestOptions: RequestOptions = RequestOptions.none()): HttpResponseFor<ApiResponseOfBrandCampaign>

        /** Returns a raw HTTP response for `get /v3/profiles/{profileId}/campaigns`, but is otherwise the             same as [CampaignService.list]. */
        @Deprecated("deprecated")
        @MustBeClosed
        fun list(profileId: String): HttpResponseFor<ApiResponseOfListOfBrandCampaign> =
            list(
              profileId, CampaignListParams.none()
            )

        /** @see list */
        @Deprecated("deprecated")
        @MustBeClosed
        fun list(profileId: String, params: CampaignListParams = CampaignListParams.none(), requestOptions: RequestOptions = RequestOptions.none()): HttpResponseFor<ApiResponseOfListOfBrandCampaign> =
            list(
              params.toBuilder()
                  .profileId(profileId)
                  .build(), requestOptions
            )

        /** @see list */
        @Deprecated("deprecated")
        @MustBeClosed
        fun list(profileId: String, params: CampaignListParams = CampaignListParams.none()): HttpResponseFor<ApiResponseOfListOfBrandCampaign> =
            list(
              profileId,
              params,
              RequestOptions.none(),
            )

        /** @see list */
        @Deprecated("deprecated")
        @MustBeClosed
        fun list(params: CampaignListParams, requestOptions: RequestOptions = RequestOptions.none()): HttpResponseFor<ApiResponseOfListOfBrandCampaign>

        /** @see list */
        @Deprecated("deprecated")
        @MustBeClosed
        fun list(params: CampaignListParams): HttpResponseFor<ApiResponseOfListOfBrandCampaign> =
            list(
              params, RequestOptions.none()
            )

        /** @see list */
        @Deprecated("deprecated")
        @MustBeClosed
        fun list(profileId: String, requestOptions: RequestOptions): HttpResponseFor<ApiResponseOfListOfBrandCampaign> =
            list(
              profileId,
              CampaignListParams.none(),
              requestOptions,
            )

        /** Returns a raw HTTP response for `delete /v3/profiles/{profileId}/campaigns/{campaignId}`, but is otherwise the             same as [CampaignService.delete]. */
        @Deprecated("deprecated")
        @MustBeClosed
        fun delete(campaignId: String, params: CampaignDeleteParams): HttpResponse =
            delete(
              campaignId,
              params,
              RequestOptions.none(),
            )

        /** @see delete */
        @Deprecated("deprecated")
        @MustBeClosed
        fun delete(campaignId: String, params: CampaignDeleteParams, requestOptions: RequestOptions = RequestOptions.none()): HttpResponse =
            delete(
              params.toBuilder()
                  .campaignId(campaignId)
                  .build(), requestOptions
            )

        /** @see delete */
        @Deprecated("deprecated")
        @MustBeClosed
        fun delete(params: CampaignDeleteParams): HttpResponse =
            delete(
              params, RequestOptions.none()
            )

        /** @see delete */
        @Deprecated("deprecated")
        @MustBeClosed
        fun delete(params: CampaignDeleteParams, requestOptions: RequestOptions = RequestOptions.none()): HttpResponse
    }
}
