// File generated from our OpenAPI spec by Stainless.

package dm.sent.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import dm.sent.core.ClientOptions
import dm.sent.core.RequestOptions
import dm.sent.core.http.HttpResponse
import dm.sent.core.http.HttpResponseFor
import dm.sent.models.contacts.ApiResponseOfContact
import dm.sent.models.contacts.ApiResponseOfContactMessageSummary
import dm.sent.models.contacts.ContactCreateParams
import dm.sent.models.contacts.ContactDeleteParams
import dm.sent.models.contacts.ContactListPage
import dm.sent.models.contacts.ContactListParams
import dm.sent.models.contacts.ContactRetrieveMessageSummaryParams
import dm.sent.models.contacts.ContactRetrieveParams
import dm.sent.models.contacts.ContactUpdateParams
import dm.sent.services.blocking.ContactService
import java.util.function.Consumer

/**
 * The people you message, and their channel identities.
 *
 * A contact holds one identity per channel — a phone number, a WhatsApp number — so routing can choose between them for the same person. Opt-out is recorded against the contact and honoured on every send, whichever channel it came through.
 *
 * `GET /v3/contacts/{id}/message-summary` is the per-contact view of what you have sent and what happened to it.
 */
interface ContactService {

    /** Returns a view of this service that provides access to raw HTTP responses for each method. */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ContactService

    /** Creates a new contact by phone number and associates it with the authenticated customer. */
    fun create(params: ContactCreateParams): ApiResponseOfContact =
        create(
          params, RequestOptions.none()
        )

    /** @see create */
    fun create(params: ContactCreateParams, requestOptions: RequestOptions = RequestOptions.none()): ApiResponseOfContact

    /** Retrieves a specific contact by their unique identifier. Returns detailed contact information including phone formats, available channels, and opt-out status. */
    fun retrieve(id: String): ApiResponseOfContact =
        retrieve(
          id, ContactRetrieveParams.none()
        )

    /** @see retrieve */
    fun retrieve(id: String, params: ContactRetrieveParams = ContactRetrieveParams.none(), requestOptions: RequestOptions = RequestOptions.none()): ApiResponseOfContact =
        retrieve(
          params.toBuilder()
              .id(id)
              .build(), requestOptions
        )

    /** @see retrieve */
    fun retrieve(id: String, params: ContactRetrieveParams = ContactRetrieveParams.none()): ApiResponseOfContact =
        retrieve(
          id,
          params,
          RequestOptions.none(),
        )

    /** @see retrieve */
    fun retrieve(params: ContactRetrieveParams, requestOptions: RequestOptions = RequestOptions.none()): ApiResponseOfContact

    /** @see retrieve */
    fun retrieve(params: ContactRetrieveParams): ApiResponseOfContact =
        retrieve(
          params, RequestOptions.none()
        )

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): ApiResponseOfContact =
        retrieve(
          id,
          ContactRetrieveParams.none(),
          requestOptions,
        )

    /** Updates a contact's default channel and/or opt-out status. */
    fun update(id: String): ApiResponseOfContact =
        update(
          id, ContactUpdateParams.none()
        )

    /** @see update */
    fun update(id: String, params: ContactUpdateParams = ContactUpdateParams.none(), requestOptions: RequestOptions = RequestOptions.none()): ApiResponseOfContact =
        update(
          params.toBuilder()
              .id(id)
              .build(), requestOptions
        )

    /** @see update */
    fun update(id: String, params: ContactUpdateParams = ContactUpdateParams.none()): ApiResponseOfContact =
        update(
          id,
          params,
          RequestOptions.none(),
        )

    /** @see update */
    fun update(params: ContactUpdateParams, requestOptions: RequestOptions = RequestOptions.none()): ApiResponseOfContact

    /** @see update */
    fun update(params: ContactUpdateParams): ApiResponseOfContact =
        update(
          params, RequestOptions.none()
        )

    /** @see update */
    fun update(id: String, requestOptions: RequestOptions): ApiResponseOfContact =
        update(
          id,
          ContactUpdateParams.none(),
          requestOptions,
        )

    /** Lists contacts by search term and channel. A nonblank `phone` selects a single contact instead, bypassing those filters and paging. An unmatched phone returns 404. */
    fun list(): ContactListPage = list(ContactListParams.none())

    /** @see list */
    fun list(params: ContactListParams = ContactListParams.none(), requestOptions: RequestOptions = RequestOptions.none()): ContactListPage

    /** @see list */
    fun list(params: ContactListParams = ContactListParams.none()): ContactListPage =
        list(
          params, RequestOptions.none()
        )

    /** @see list */
    fun list(requestOptions: RequestOptions): ContactListPage =
        list(
          ContactListParams.none(), requestOptions
        )

    /**
     * **Deprecated.** Use `PATCH /v3/contacts/{id}` with `{"opt_out": true}` instead, and expect this to be removed in a future release. It still behaves exactly as before, so nothing needs to change today.
     *
     * Opting out stops sends while keeping the contact visible. Deletion removes the association. Sent retains opt-out history and restores the opt-out when the contact is added again.
     *
     * Dissociates a contact from the authenticated customer.
     */
    @Deprecated("deprecated")
    fun delete(id: String) =
        delete(
          id, ContactDeleteParams.none()
        )

    /** @see delete */
    @Deprecated("deprecated")
    fun delete(id: String, params: ContactDeleteParams = ContactDeleteParams.none(), requestOptions: RequestOptions = RequestOptions.none()) =
        delete(
          params.toBuilder()
              .id(id)
              .build(), requestOptions
        )

    /** @see delete */
    @Deprecated("deprecated")
    fun delete(id: String, params: ContactDeleteParams = ContactDeleteParams.none()) =
        delete(
          id,
          params,
          RequestOptions.none(),
        )

    /** @see delete */
    @Deprecated("deprecated")
    fun delete(params: ContactDeleteParams, requestOptions: RequestOptions = RequestOptions.none())

    /** @see delete */
    @Deprecated("deprecated")
    fun delete(params: ContactDeleteParams) =
        delete(
          params, RequestOptions.none()
        )

    /** @see delete */
    @Deprecated("deprecated")
    fun delete(id: String, requestOptions: RequestOptions) =
        delete(
          id,
          ContactDeleteParams.none(),
          requestOptions,
        )

    /** Returns counts, time bounds and channels. Per-channel percentages exclude FILTERED, BLOCKED, SCHEDULED and CANCELLED from the denominator; counts and channels include them. Success: SENT, DELIVERED or READ outbound, RECEIVED inbound. Failure: FAILED. */
    fun retrieveMessageSummary(contactId: String): ApiResponseOfContactMessageSummary =
        retrieveMessageSummary(
          contactId, ContactRetrieveMessageSummaryParams.none()
        )

    /** @see retrieveMessageSummary */
    fun retrieveMessageSummary(contactId: String, params: ContactRetrieveMessageSummaryParams = ContactRetrieveMessageSummaryParams.none(), requestOptions: RequestOptions = RequestOptions.none()): ApiResponseOfContactMessageSummary =
        retrieveMessageSummary(
          params.toBuilder()
              .contactId(contactId)
              .build(), requestOptions
        )

    /** @see retrieveMessageSummary */
    fun retrieveMessageSummary(contactId: String, params: ContactRetrieveMessageSummaryParams = ContactRetrieveMessageSummaryParams.none()): ApiResponseOfContactMessageSummary =
        retrieveMessageSummary(
          contactId,
          params,
          RequestOptions.none(),
        )

    /** @see retrieveMessageSummary */
    fun retrieveMessageSummary(params: ContactRetrieveMessageSummaryParams, requestOptions: RequestOptions = RequestOptions.none()): ApiResponseOfContactMessageSummary

    /** @see retrieveMessageSummary */
    fun retrieveMessageSummary(params: ContactRetrieveMessageSummaryParams): ApiResponseOfContactMessageSummary =
        retrieveMessageSummary(
          params, RequestOptions.none()
        )

    /** @see retrieveMessageSummary */
    fun retrieveMessageSummary(contactId: String, requestOptions: RequestOptions): ApiResponseOfContactMessageSummary =
        retrieveMessageSummary(
          contactId,
          ContactRetrieveMessageSummaryParams.none(),
          requestOptions,
        )

    /** A view of [ContactService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ContactService.WithRawResponse

        /** Returns a raw HTTP response for `post /v3/contacts`, but is otherwise the             same as [ContactService.create]. */
        @MustBeClosed
        fun create(params: ContactCreateParams): HttpResponseFor<ApiResponseOfContact> =
            create(
              params, RequestOptions.none()
            )

        /** @see create */
        @MustBeClosed
        fun create(params: ContactCreateParams, requestOptions: RequestOptions = RequestOptions.none()): HttpResponseFor<ApiResponseOfContact>

        /** Returns a raw HTTP response for `get /v3/contacts/{id}`, but is otherwise the             same as [ContactService.retrieve]. */
        @MustBeClosed
        fun retrieve(id: String): HttpResponseFor<ApiResponseOfContact> =
            retrieve(
              id, ContactRetrieveParams.none()
            )

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(id: String, params: ContactRetrieveParams = ContactRetrieveParams.none(), requestOptions: RequestOptions = RequestOptions.none()): HttpResponseFor<ApiResponseOfContact> =
            retrieve(
              params.toBuilder()
                  .id(id)
                  .build(), requestOptions
            )

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(id: String, params: ContactRetrieveParams = ContactRetrieveParams.none()): HttpResponseFor<ApiResponseOfContact> =
            retrieve(
              id,
              params,
              RequestOptions.none(),
            )

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: ContactRetrieveParams, requestOptions: RequestOptions = RequestOptions.none()): HttpResponseFor<ApiResponseOfContact>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: ContactRetrieveParams): HttpResponseFor<ApiResponseOfContact> =
            retrieve(
              params, RequestOptions.none()
            )

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(id: String, requestOptions: RequestOptions): HttpResponseFor<ApiResponseOfContact> =
            retrieve(
              id,
              ContactRetrieveParams.none(),
              requestOptions,
            )

        /** Returns a raw HTTP response for `patch /v3/contacts/{id}`, but is otherwise the             same as [ContactService.update]. */
        @MustBeClosed
        fun update(id: String): HttpResponseFor<ApiResponseOfContact> =
            update(
              id, ContactUpdateParams.none()
            )

        /** @see update */
        @MustBeClosed
        fun update(id: String, params: ContactUpdateParams = ContactUpdateParams.none(), requestOptions: RequestOptions = RequestOptions.none()): HttpResponseFor<ApiResponseOfContact> =
            update(
              params.toBuilder()
                  .id(id)
                  .build(), requestOptions
            )

        /** @see update */
        @MustBeClosed
        fun update(id: String, params: ContactUpdateParams = ContactUpdateParams.none()): HttpResponseFor<ApiResponseOfContact> =
            update(
              id,
              params,
              RequestOptions.none(),
            )

        /** @see update */
        @MustBeClosed
        fun update(params: ContactUpdateParams, requestOptions: RequestOptions = RequestOptions.none()): HttpResponseFor<ApiResponseOfContact>

        /** @see update */
        @MustBeClosed
        fun update(params: ContactUpdateParams): HttpResponseFor<ApiResponseOfContact> =
            update(
              params, RequestOptions.none()
            )

        /** @see update */
        @MustBeClosed
        fun update(id: String, requestOptions: RequestOptions): HttpResponseFor<ApiResponseOfContact> =
            update(
              id,
              ContactUpdateParams.none(),
              requestOptions,
            )

        /** Returns a raw HTTP response for `get /v3/contacts`, but is otherwise the             same as [ContactService.list]. */
        @MustBeClosed
        fun list(): HttpResponseFor<ContactListPage> = list(ContactListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(params: ContactListParams = ContactListParams.none(), requestOptions: RequestOptions = RequestOptions.none()): HttpResponseFor<ContactListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: ContactListParams = ContactListParams.none()): HttpResponseFor<ContactListPage> =
            list(
              params, RequestOptions.none()
            )

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<ContactListPage> =
            list(
              ContactListParams.none(), requestOptions
            )

        /** Returns a raw HTTP response for `delete /v3/contacts/{id}`, but is otherwise the             same as [ContactService.delete]. */
        @Deprecated("deprecated")
        @MustBeClosed
        fun delete(id: String): HttpResponse =
            delete(
              id, ContactDeleteParams.none()
            )

        /** @see delete */
        @Deprecated("deprecated")
        @MustBeClosed
        fun delete(id: String, params: ContactDeleteParams = ContactDeleteParams.none(), requestOptions: RequestOptions = RequestOptions.none()): HttpResponse =
            delete(
              params.toBuilder()
                  .id(id)
                  .build(), requestOptions
            )

        /** @see delete */
        @Deprecated("deprecated")
        @MustBeClosed
        fun delete(id: String, params: ContactDeleteParams = ContactDeleteParams.none()): HttpResponse =
            delete(
              id,
              params,
              RequestOptions.none(),
            )

        /** @see delete */
        @Deprecated("deprecated")
        @MustBeClosed
        fun delete(params: ContactDeleteParams, requestOptions: RequestOptions = RequestOptions.none()): HttpResponse

        /** @see delete */
        @Deprecated("deprecated")
        @MustBeClosed
        fun delete(params: ContactDeleteParams): HttpResponse =
            delete(
              params, RequestOptions.none()
            )

        /** @see delete */
        @Deprecated("deprecated")
        @MustBeClosed
        fun delete(id: String, requestOptions: RequestOptions): HttpResponse =
            delete(
              id,
              ContactDeleteParams.none(),
              requestOptions,
            )

        /** Returns a raw HTTP response for `get /v3/contacts/{contactId}/message-summary`, but is otherwise the             same as [ContactService.retrieveMessageSummary]. */
        @MustBeClosed
        fun retrieveMessageSummary(contactId: String): HttpResponseFor<ApiResponseOfContactMessageSummary> =
            retrieveMessageSummary(
              contactId, ContactRetrieveMessageSummaryParams.none()
            )

        /** @see retrieveMessageSummary */
        @MustBeClosed
        fun retrieveMessageSummary(contactId: String, params: ContactRetrieveMessageSummaryParams = ContactRetrieveMessageSummaryParams.none(), requestOptions: RequestOptions = RequestOptions.none()): HttpResponseFor<ApiResponseOfContactMessageSummary> =
            retrieveMessageSummary(
              params.toBuilder()
                  .contactId(contactId)
                  .build(), requestOptions
            )

        /** @see retrieveMessageSummary */
        @MustBeClosed
        fun retrieveMessageSummary(contactId: String, params: ContactRetrieveMessageSummaryParams = ContactRetrieveMessageSummaryParams.none()): HttpResponseFor<ApiResponseOfContactMessageSummary> =
            retrieveMessageSummary(
              contactId,
              params,
              RequestOptions.none(),
            )

        /** @see retrieveMessageSummary */
        @MustBeClosed
        fun retrieveMessageSummary(params: ContactRetrieveMessageSummaryParams, requestOptions: RequestOptions = RequestOptions.none()): HttpResponseFor<ApiResponseOfContactMessageSummary>

        /** @see retrieveMessageSummary */
        @MustBeClosed
        fun retrieveMessageSummary(params: ContactRetrieveMessageSummaryParams): HttpResponseFor<ApiResponseOfContactMessageSummary> =
            retrieveMessageSummary(
              params, RequestOptions.none()
            )

        /** @see retrieveMessageSummary */
        @MustBeClosed
        fun retrieveMessageSummary(contactId: String, requestOptions: RequestOptions): HttpResponseFor<ApiResponseOfContactMessageSummary> =
            retrieveMessageSummary(
              contactId,
              ContactRetrieveMessageSummaryParams.none(),
              requestOptions,
            )
    }
}
