// File generated from our OpenAPI spec by Stainless.

package dm.sent.services.async

import dm.sent.core.ClientOptions
import dm.sent.core.RequestOptions
import dm.sent.core.http.HttpResponse
import dm.sent.core.http.HttpResponseFor
import dm.sent.models.users.ApiResponseOfUser
import dm.sent.models.users.ApiResponseOfUsersList
import dm.sent.models.users.UserInviteParams
import dm.sent.models.users.UserListParams
import dm.sent.models.users.UserRemoveParams
import dm.sent.models.users.UserRetrieveParams
import dm.sent.models.users.UserUpdateRoleParams
import dm.sent.services.async.UserServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/**
 * The people who can sign in to your organization, and what each may do.
 *
 * Users are dashboard access and nothing else — they do not send, and removing one does not affect traffic. An API key is not a user: it belongs to the organization or to a sender profile, so revoking a person's access leaves your integration running.
 */
interface UserServiceAsync {

    /** Returns a view of this service that provides access to raw HTTP responses for each method. */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): UserServiceAsync

    /** Retrieves detailed information about a specific user in an organization or profile. Any account role can read a member. The owner entry in the list uses the account ID and has no membership record here. */
    fun retrieve(userId: String): CompletableFuture<ApiResponseOfUser> =
        retrieve(
          userId, UserRetrieveParams.none()
        )

    /** @see retrieve */
    fun retrieve(userId: String, params: UserRetrieveParams = UserRetrieveParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<ApiResponseOfUser> =
        retrieve(
          params.toBuilder()
              .userId(userId)
              .build(), requestOptions
        )

    /** @see retrieve */
    fun retrieve(userId: String, params: UserRetrieveParams = UserRetrieveParams.none()): CompletableFuture<ApiResponseOfUser> =
        retrieve(
          userId,
          params,
          RequestOptions.none(),
        )

    /** @see retrieve */
    fun retrieve(params: UserRetrieveParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<ApiResponseOfUser>

    /** @see retrieve */
    fun retrieve(params: UserRetrieveParams): CompletableFuture<ApiResponseOfUser> =
        retrieve(
          params, RequestOptions.none()
        )

    /** @see retrieve */
    fun retrieve(userId: String, requestOptions: RequestOptions): CompletableFuture<ApiResponseOfUser> =
        retrieve(
          userId,
          UserRetrieveParams.none(),
          requestOptions,
        )

    /** Lists users of the selected account, including pending invitations. Any account role can read the list. The first entry represents the owner and uses the account ID. It cannot be managed through the individual user routes. */
    fun list(): CompletableFuture<ApiResponseOfUsersList> = list(UserListParams.none())

    /** @see list */
    fun list(params: UserListParams = UserListParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<ApiResponseOfUsersList>

    /** @see list */
    fun list(params: UserListParams = UserListParams.none()): CompletableFuture<ApiResponseOfUsersList> =
        list(
          params, RequestOptions.none()
        )

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<ApiResponseOfUsersList> =
        list(
          UserListParams.none(), requestOptions
        )

    /** Sends an invitation to a user to join the organization or profile with a specific role. Requires an owner, an admin or an admin API key. A successful response records the invitation; email delivery is asynchronous. Tokens expire after 7 days. Reinviting a pending member replaces the token and updates the role, keeping the original ID and creation time. An email that is already an active member is refused with 409, and their role is changed with PATCH /v3/users/{userId}. */
    fun invite(): CompletableFuture<ApiResponseOfUser> = invite(UserInviteParams.none())

    /** @see invite */
    fun invite(params: UserInviteParams = UserInviteParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<ApiResponseOfUser>

    /** @see invite */
    fun invite(params: UserInviteParams = UserInviteParams.none()): CompletableFuture<ApiResponseOfUser> =
        invite(
          params, RequestOptions.none()
        )

    /** @see invite */
    fun invite(requestOptions: RequestOptions): CompletableFuture<ApiResponseOfUser> =
        invite(
          UserInviteParams.none(), requestOptions
        )

    /** Removes a user's access to an organization or profile. Requires admin role: a signed-in admin, or an API key issued with the admin role. You cannot remove yourself or remove the last admin. */
    fun remove(userId: String): CompletableFuture<Void?> =
        remove(
          userId, UserRemoveParams.none()
        )

    /** @see remove */
    fun remove(userId: String, params: UserRemoveParams = UserRemoveParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<Void?> =
        remove(
          params.toBuilder()
              .userId(userId)
              .build(), requestOptions
        )

    /** @see remove */
    fun remove(userId: String, params: UserRemoveParams = UserRemoveParams.none()): CompletableFuture<Void?> =
        remove(
          userId,
          params,
          RequestOptions.none(),
        )

    /** @see remove */
    fun remove(params: UserRemoveParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<Void?>

    /** @see remove */
    fun remove(params: UserRemoveParams): CompletableFuture<Void?> =
        remove(
          params, RequestOptions.none()
        )

    /** @see remove */
    fun remove(userId: String, requestOptions: RequestOptions): CompletableFuture<Void?> =
        remove(
          userId,
          UserRemoveParams.none(),
          requestOptions,
        )

    /** Updates a user's role in the organization or profile. Requires admin role: a signed-in admin, or an API key issued with the admin role. You cannot change your own role or demote the last admin. */
    fun updateRole(userId: String): CompletableFuture<ApiResponseOfUser> =
        updateRole(
          userId, UserUpdateRoleParams.none()
        )

    /** @see updateRole */
    fun updateRole(userId: String, params: UserUpdateRoleParams = UserUpdateRoleParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<ApiResponseOfUser> =
        updateRole(
          params.toBuilder()
              .userId(userId)
              .build(), requestOptions
        )

    /** @see updateRole */
    fun updateRole(userId: String, params: UserUpdateRoleParams = UserUpdateRoleParams.none()): CompletableFuture<ApiResponseOfUser> =
        updateRole(
          userId,
          params,
          RequestOptions.none(),
        )

    /** @see updateRole */
    fun updateRole(params: UserUpdateRoleParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<ApiResponseOfUser>

    /** @see updateRole */
    fun updateRole(params: UserUpdateRoleParams): CompletableFuture<ApiResponseOfUser> =
        updateRole(
          params, RequestOptions.none()
        )

    /** @see updateRole */
    fun updateRole(userId: String, requestOptions: RequestOptions): CompletableFuture<ApiResponseOfUser> =
        updateRole(
          userId,
          UserUpdateRoleParams.none(),
          requestOptions,
        )

    /** A view of [UserServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): UserServiceAsync.WithRawResponse

        /** Returns a raw HTTP response for `get /v3/users/{userId}`, but is otherwise the             same as [UserServiceAsync.retrieve]. */
        fun retrieve(userId: String): CompletableFuture<HttpResponseFor<ApiResponseOfUser>> =
            retrieve(
              userId, UserRetrieveParams.none()
            )

        /** @see retrieve */
        fun retrieve(userId: String, params: UserRetrieveParams = UserRetrieveParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponseFor<ApiResponseOfUser>> =
            retrieve(
              params.toBuilder()
                  .userId(userId)
                  .build(), requestOptions
            )

        /** @see retrieve */
        fun retrieve(userId: String, params: UserRetrieveParams = UserRetrieveParams.none()): CompletableFuture<HttpResponseFor<ApiResponseOfUser>> =
            retrieve(
              userId,
              params,
              RequestOptions.none(),
            )

        /** @see retrieve */
        fun retrieve(params: UserRetrieveParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponseFor<ApiResponseOfUser>>

        /** @see retrieve */
        fun retrieve(params: UserRetrieveParams): CompletableFuture<HttpResponseFor<ApiResponseOfUser>> =
            retrieve(
              params, RequestOptions.none()
            )

        /** @see retrieve */
        fun retrieve(userId: String, requestOptions: RequestOptions): CompletableFuture<HttpResponseFor<ApiResponseOfUser>> =
            retrieve(
              userId,
              UserRetrieveParams.none(),
              requestOptions,
            )

        /** Returns a raw HTTP response for `get /v3/users`, but is otherwise the             same as [UserServiceAsync.list]. */
        fun list(): CompletableFuture<HttpResponseFor<ApiResponseOfUsersList>> = list(UserListParams.none())

        /** @see list */
        fun list(params: UserListParams = UserListParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponseFor<ApiResponseOfUsersList>>

        /** @see list */
        fun list(params: UserListParams = UserListParams.none()): CompletableFuture<HttpResponseFor<ApiResponseOfUsersList>> =
            list(
              params, RequestOptions.none()
            )

        /** @see list */
        fun list(requestOptions: RequestOptions): CompletableFuture<HttpResponseFor<ApiResponseOfUsersList>> =
            list(
              UserListParams.none(), requestOptions
            )

        /** Returns a raw HTTP response for `post /v3/users`, but is otherwise the             same as [UserServiceAsync.invite]. */
        fun invite(): CompletableFuture<HttpResponseFor<ApiResponseOfUser>> = invite(UserInviteParams.none())

        /** @see invite */
        fun invite(params: UserInviteParams = UserInviteParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponseFor<ApiResponseOfUser>>

        /** @see invite */
        fun invite(params: UserInviteParams = UserInviteParams.none()): CompletableFuture<HttpResponseFor<ApiResponseOfUser>> =
            invite(
              params, RequestOptions.none()
            )

        /** @see invite */
        fun invite(requestOptions: RequestOptions): CompletableFuture<HttpResponseFor<ApiResponseOfUser>> =
            invite(
              UserInviteParams.none(), requestOptions
            )

        /** Returns a raw HTTP response for `delete /v3/users/{userId}`, but is otherwise the             same as [UserServiceAsync.remove]. */
        fun remove(userId: String): CompletableFuture<HttpResponse> =
            remove(
              userId, UserRemoveParams.none()
            )

        /** @see remove */
        fun remove(userId: String, params: UserRemoveParams = UserRemoveParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponse> =
            remove(
              params.toBuilder()
                  .userId(userId)
                  .build(), requestOptions
            )

        /** @see remove */
        fun remove(userId: String, params: UserRemoveParams = UserRemoveParams.none()): CompletableFuture<HttpResponse> =
            remove(
              userId,
              params,
              RequestOptions.none(),
            )

        /** @see remove */
        fun remove(params: UserRemoveParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponse>

        /** @see remove */
        fun remove(params: UserRemoveParams): CompletableFuture<HttpResponse> =
            remove(
              params, RequestOptions.none()
            )

        /** @see remove */
        fun remove(userId: String, requestOptions: RequestOptions): CompletableFuture<HttpResponse> =
            remove(
              userId,
              UserRemoveParams.none(),
              requestOptions,
            )

        /** Returns a raw HTTP response for `patch /v3/users/{userId}`, but is otherwise the             same as [UserServiceAsync.updateRole]. */
        fun updateRole(userId: String): CompletableFuture<HttpResponseFor<ApiResponseOfUser>> =
            updateRole(
              userId, UserUpdateRoleParams.none()
            )

        /** @see updateRole */
        fun updateRole(userId: String, params: UserUpdateRoleParams = UserUpdateRoleParams.none(), requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponseFor<ApiResponseOfUser>> =
            updateRole(
              params.toBuilder()
                  .userId(userId)
                  .build(), requestOptions
            )

        /** @see updateRole */
        fun updateRole(userId: String, params: UserUpdateRoleParams = UserUpdateRoleParams.none()): CompletableFuture<HttpResponseFor<ApiResponseOfUser>> =
            updateRole(
              userId,
              params,
              RequestOptions.none(),
            )

        /** @see updateRole */
        fun updateRole(params: UserUpdateRoleParams, requestOptions: RequestOptions = RequestOptions.none()): CompletableFuture<HttpResponseFor<ApiResponseOfUser>>

        /** @see updateRole */
        fun updateRole(params: UserUpdateRoleParams): CompletableFuture<HttpResponseFor<ApiResponseOfUser>> =
            updateRole(
              params, RequestOptions.none()
            )

        /** @see updateRole */
        fun updateRole(userId: String, requestOptions: RequestOptions): CompletableFuture<HttpResponseFor<ApiResponseOfUser>> =
            updateRole(
              userId,
              UserUpdateRoleParams.none(),
              requestOptions,
            )
    }
}
