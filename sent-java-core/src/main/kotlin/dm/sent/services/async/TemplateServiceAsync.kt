// File generated from our OpenAPI spec by Stainless.

package dm.sent.services.async

import dm.sent.core.ClientOptions
import dm.sent.core.RequestOptions
import dm.sent.core.http.HttpResponse
import dm.sent.core.http.HttpResponseFor
import dm.sent.models.templates.ApiResponseTemplate
import dm.sent.models.templates.TemplateCreateParams
import dm.sent.models.templates.TemplateDeleteParams
import dm.sent.models.templates.TemplateListPageAsync
import dm.sent.models.templates.TemplateListParams
import dm.sent.models.templates.TemplateRetrieveParams
import dm.sent.models.templates.TemplateUpdateParams
import dm.sent.services.async.TemplateServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/**
 * Reusable message bodies with named variables.
 *
 * A template is substituted at send time from the values you pass, so the copy lives here rather than in your application. WhatsApp templates additionally need Meta's approval before they can be sent, and a template's channel status reports where that stands — an approved SMS template and an unapproved WhatsApp one are the same template in two states.
 */
interface TemplateServiceAsync {

    /** Returns a view of this service that provides access to raw HTTP responses for each method. */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): TemplateServiceAsync

    /** Creates a new message template with header, body, footer, and buttons. The template can be submitted for review immediately or saved as draft for later submission. `name` is optional: when omitted or blank, a name is generated from the template's content. It can be changed afterwards with `PUT /v3/templates/{id}`. */
    fun create(): CompletableFuture<ApiResponseTemplate> = create(TemplateCreateParams.none())

    /** @see create */
    fun create(params: TemplateCreateParams = TemplateCreateParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<ApiResponseTemplate>

    /** @see create */
    fun create(params: TemplateCreateParams = TemplateCreateParams.none()): CompletableFuture<ApiResponseTemplate> =
        create(
          params, RequestOptions.none()
        )

    /** @see create */
    fun create(requestOptions: RequestOptions): CompletableFuture<ApiResponseTemplate> =
        create(
          TemplateCreateParams.none(), requestOptions
        )

    /** Retrieves a specific template by its ID. Returns template details including name, category, language, status, and definition. */
    fun retrieve(id: String): CompletableFuture<ApiResponseTemplate> =
        retrieve(
          id, TemplateRetrieveParams.none()
        )

    /** @see retrieve */
    fun retrieve(id: String, params: TemplateRetrieveParams = TemplateRetrieveParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<ApiResponseTemplate> =
        retrieve(
          params.toBuilder()
              .id(id)
              .build(), requestOptions
        )

    /** @see retrieve */
    fun retrieve(id: String, params: TemplateRetrieveParams = TemplateRetrieveParams.none()): CompletableFuture<ApiResponseTemplate> =
        retrieve(
          id,
          params,
          RequestOptions.none(),
        )

    /** @see retrieve */
    fun retrieve(params: TemplateRetrieveParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<ApiResponseTemplate>

    /** @see retrieve */
    fun retrieve(params: TemplateRetrieveParams): CompletableFuture<ApiResponseTemplate> =
        retrieve(
          params, RequestOptions.none()
        )

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): CompletableFuture<ApiResponseTemplate> =
        retrieve(
          id,
          TemplateRetrieveParams.none(),
          requestOptions,
        )

    /**
     * Updates an existing template's name, category, language, definition, or submits it for review. While the template is in review (status PENDING, or any channel awaiting a verdict) its definition, category and language are frozen and a resubmission is refused — those requests answer 409 CONFLICT_006. The display name stays editable throughout.
     *
     * `definition`, `category` and `language` are editable only from status DRAFT, REJECTED or APPROVED. An edit to any of them on a template in another state (PAUSED, DISABLED or REVOKED) is refused with 400 VALIDATION_001 and the detail "Template (except display name) cannot be updated unless it is in draft or rejected status"; `name` stays editable in every state. `submit_for_review` on a PAUSED, DISABLED or REVOKED template is accepted and answers 200, but opens no review and does not move the status — only the reviewer can reinstate it.
     *
     * For legacy templates, save edits first and request review separately. `submit_for_review: true` submits the stored version and can return 200 without applying other edits. Changes to approved content take effect immediately. Channels in re-review stop sending until approved again. A requested AUTHENTICATION category becomes UTILITY when the new or retained definition has a header.
     *
     * On content-format templates, `definition` or `submit_for_review` can return 409 CONFLICT_026. Protected onboarding templates can return 400 BUSINESS_030. Legacy display names reserve the `sent_` prefix.
     */
    fun update(id: String): CompletableFuture<ApiResponseTemplate> =
        update(
          id, TemplateUpdateParams.none()
        )

    /** @see update */
    fun update(id: String, params: TemplateUpdateParams = TemplateUpdateParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<ApiResponseTemplate> =
        update(
          params.toBuilder()
              .id(id)
              .build(), requestOptions
        )

    /** @see update */
    fun update(id: String, params: TemplateUpdateParams = TemplateUpdateParams.none()): CompletableFuture<ApiResponseTemplate> =
        update(
          id,
          params,
          RequestOptions.none(),
        )

    /** @see update */
    fun update(params: TemplateUpdateParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<ApiResponseTemplate>

    /** @see update */
    fun update(params: TemplateUpdateParams): CompletableFuture<ApiResponseTemplate> =
        update(
          params, RequestOptions.none()
        )

    /** @see update */
    fun update(id: String, requestOptions: RequestOptions): CompletableFuture<ApiResponseTemplate> =
        update(
          id,
          TemplateUpdateParams.none(),
          requestOptions,
        )

    /** Retrieves a paginated list of message templates for the authenticated customer. Supports filtering by status, category, and search term. */
    fun list(): CompletableFuture<TemplateListPageAsync> = list(TemplateListParams.none())

    /** @see list */
    fun list(params: TemplateListParams = TemplateListParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<TemplateListPageAsync>

    /** @see list */
    fun list(params: TemplateListParams = TemplateListParams.none()): CompletableFuture<TemplateListPageAsync> =
        list(
          params, RequestOptions.none()
        )

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<TemplateListPageAsync> =
        list(
          TemplateListParams.none(), requestOptions
        )

    /** Soft-deletes a template and can remove its automatic profile copies. Protected onboarding and required auto-reply templates return 400 BUSINESS_030. `delete_from_meta: true` requests best-effort Meta cleanup, skipped for non-imported drafts and previously deleted templates. A 204 confirms local deletion only. */
    fun delete(id: String): CompletableFuture<Void?> =
        delete(
          id, TemplateDeleteParams.none()
        )

    /** @see delete */
    fun delete(id: String, params: TemplateDeleteParams = TemplateDeleteParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<Void?> =
        delete(
          params.toBuilder()
              .id(id)
              .build(), requestOptions
        )

    /** @see delete */
    fun delete(id: String, params: TemplateDeleteParams = TemplateDeleteParams.none()): CompletableFuture<Void?> =
        delete(
          id,
          params,
          RequestOptions.none(),
        )

    /** @see delete */
    fun delete(params: TemplateDeleteParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<Void?>

    /** @see delete */
    fun delete(params: TemplateDeleteParams): CompletableFuture<Void?> =
        delete(
          params, RequestOptions.none()
        )

    /** @see delete */
    fun delete(id: String, requestOptions: RequestOptions): CompletableFuture<Void?> =
        delete(
          id,
          TemplateDeleteParams.none(),
          requestOptions,
        )

    /** A view of [TemplateServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): TemplateServiceAsync.WithRawResponse

        /** Returns a raw HTTP response for `post /v3/templates`, but is otherwise the             same as [TemplateServiceAsync.create]. */
        fun create(): CompletableFuture<HttpResponseFor<ApiResponseTemplate>> = create(TemplateCreateParams.none())

        /** @see create */
        fun create(params: TemplateCreateParams = TemplateCreateParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponseFor<ApiResponseTemplate>>

        /** @see create */
        fun create(params: TemplateCreateParams = TemplateCreateParams.none()): CompletableFuture<HttpResponseFor<ApiResponseTemplate>> =
            create(
              params, RequestOptions.none()
            )

        /** @see create */
        fun create(requestOptions: RequestOptions): CompletableFuture<HttpResponseFor<ApiResponseTemplate>> =
            create(
              TemplateCreateParams.none(), requestOptions
            )

        /** Returns a raw HTTP response for `get /v3/templates/{id}`, but is otherwise the             same as [TemplateServiceAsync.retrieve]. */
        fun retrieve(id: String): CompletableFuture<HttpResponseFor<ApiResponseTemplate>> =
            retrieve(
              id, TemplateRetrieveParams.none()
            )

        /** @see retrieve */
        fun retrieve(id: String, params: TemplateRetrieveParams = TemplateRetrieveParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponseFor<ApiResponseTemplate>> =
            retrieve(
              params.toBuilder()
                  .id(id)
                  .build(), requestOptions
            )

        /** @see retrieve */
        fun retrieve(id: String, params: TemplateRetrieveParams = TemplateRetrieveParams.none()): CompletableFuture<HttpResponseFor<ApiResponseTemplate>> =
            retrieve(
              id,
              params,
              RequestOptions.none(),
            )

        /** @see retrieve */
        fun retrieve(params: TemplateRetrieveParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponseFor<ApiResponseTemplate>>

        /** @see retrieve */
        fun retrieve(params: TemplateRetrieveParams): CompletableFuture<HttpResponseFor<ApiResponseTemplate>> =
            retrieve(
              params, RequestOptions.none()
            )

        /** @see retrieve */
        fun retrieve(id: String, requestOptions: RequestOptions): CompletableFuture<HttpResponseFor<ApiResponseTemplate>> =
            retrieve(
              id,
              TemplateRetrieveParams.none(),
              requestOptions,
            )

        /** Returns a raw HTTP response for `put /v3/templates/{id}`, but is otherwise the             same as [TemplateServiceAsync.update]. */
        fun update(id: String): CompletableFuture<HttpResponseFor<ApiResponseTemplate>> =
            update(
              id, TemplateUpdateParams.none()
            )

        /** @see update */
        fun update(id: String, params: TemplateUpdateParams = TemplateUpdateParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponseFor<ApiResponseTemplate>> =
            update(
              params.toBuilder()
                  .id(id)
                  .build(), requestOptions
            )

        /** @see update */
        fun update(id: String, params: TemplateUpdateParams = TemplateUpdateParams.none()): CompletableFuture<HttpResponseFor<ApiResponseTemplate>> =
            update(
              id,
              params,
              RequestOptions.none(),
            )

        /** @see update */
        fun update(params: TemplateUpdateParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponseFor<ApiResponseTemplate>>

        /** @see update */
        fun update(params: TemplateUpdateParams): CompletableFuture<HttpResponseFor<ApiResponseTemplate>> =
            update(
              params, RequestOptions.none()
            )

        /** @see update */
        fun update(id: String, requestOptions: RequestOptions): CompletableFuture<HttpResponseFor<ApiResponseTemplate>> =
            update(
              id,
              TemplateUpdateParams.none(),
              requestOptions,
            )

        /** Returns a raw HTTP response for `get /v3/templates`, but is otherwise the             same as [TemplateServiceAsync.list]. */
        fun list(): CompletableFuture<HttpResponseFor<TemplateListPageAsync>> = list(TemplateListParams.none())

        /** @see list */
        fun list(params: TemplateListParams = TemplateListParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponseFor<TemplateListPageAsync>>

        /** @see list */
        fun list(params: TemplateListParams = TemplateListParams.none()): CompletableFuture<HttpResponseFor<TemplateListPageAsync>> =
            list(
              params, RequestOptions.none()
            )

        /** @see list */
        fun list(requestOptions: RequestOptions): CompletableFuture<HttpResponseFor<TemplateListPageAsync>> =
            list(
              TemplateListParams.none(), requestOptions
            )

        /** Returns a raw HTTP response for `delete /v3/templates/{id}`, but is otherwise the             same as [TemplateServiceAsync.delete]. */
        fun delete(id: String): CompletableFuture<HttpResponse> =
            delete(
              id, TemplateDeleteParams.none()
            )

        /** @see delete */
        fun delete(id: String, params: TemplateDeleteParams = TemplateDeleteParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponse> =
            delete(
              params.toBuilder()
                  .id(id)
                  .build(), requestOptions
            )

        /** @see delete */
        fun delete(id: String, params: TemplateDeleteParams = TemplateDeleteParams.none()): CompletableFuture<HttpResponse> =
            delete(
              id,
              params,
              RequestOptions.none(),
            )

        /** @see delete */
        fun delete(params: TemplateDeleteParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponse>

        /** @see delete */
        fun delete(params: TemplateDeleteParams): CompletableFuture<HttpResponse> =
            delete(
              params, RequestOptions.none()
            )

        /** @see delete */
        fun delete(id: String, requestOptions: RequestOptions): CompletableFuture<HttpResponse> =
            delete(
              id,
              TemplateDeleteParams.none(),
              requestOptions,
            )
    }
}
