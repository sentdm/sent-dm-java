// File generated from our OpenAPI spec by Stainless.

package dm.sent.services.blocking

import com.google.errorprone.annotations.MustBeClosed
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
import dm.sent.services.blocking.UserService
import java.util.function.Consumer

/**
 * The people who can sign in to your organization, and what each may do.
 *
 * Users are dashboard access and nothing else — they do not send, and removing one does not affect traffic. An API key is not a user: it belongs to the organization or to a sender profile, so revoking a person's access leaves your integration running.
 */
interface UserService {

    /** Returns a view of this service that provides access to raw HTTP responses for each method. */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): UserService

    /** Retrieves detailed information about a specific user in an organization or profile. Any account role can read a member. The owner entry in the list uses the account ID and has no membership record here. */
    fun retrieve(userId: String): ApiResponseOfUser =
        retrieve(
          userId, UserRetrieveParams.none()
        )

    /** @see retrieve */
    fun retrieve(userId: String, params: UserRetrieveParams = UserRetrieveParams.none(), requestOptions: RequestOptions = RequestOptions.none()): ApiResponseOfUser =
        retrieve(
          params.toBuilder()
              .userId(userId)
              .build(), requestOptions
        )

    /** @see retrieve */
    fun retrieve(userId: String, params: UserRetrieveParams = UserRetrieveParams.none()): ApiResponseOfUser =
        retrieve(
          userId,
          params,
          RequestOptions.none(),
        )

    /** @see retrieve */
    fun retrieve(params: UserRetrieveParams, requestOptions: RequestOptions = RequestOptions.none()): ApiResponseOfUser

    /** @see retrieve */
    fun retrieve(params: UserRetrieveParams): ApiResponseOfUser =
        retrieve(
          params, RequestOptions.none()
        )

    /** @see retrieve */
    fun retrieve(userId: String, requestOptions: RequestOptions): ApiResponseOfUser =
        retrieve(
          userId,
          UserRetrieveParams.none(),
          requestOptions,
        )

    /** Lists users of the selected account, including pending invitations. Any account role can read the list. The first entry represents the owner and uses the account ID. It cannot be managed through the individual user routes. */
    fun list(): ApiResponseOfUsersList = list(UserListParams.none())

    /** @see list */
    fun list(params: UserListParams = UserListParams.none(), requestOptions: RequestOptions = RequestOptions.none()): ApiResponseOfUsersList

    /** @see list */
    fun list(params: UserListParams = UserListParams.none()): ApiResponseOfUsersList =
        list(
          params, RequestOptions.none()
        )

    /** @see list */
    fun list(requestOptions: RequestOptions): ApiResponseOfUsersList =
        list(
          UserListParams.none(), requestOptions
        )

    /** Sends an invitation to a user to join the organization or profile with a specific role. Requires an owner, an admin or an admin API key. A successful response records the invitation; email delivery is asynchronous. Tokens expire after 7 days. Reinviting a pending member replaces the token and updates the role, keeping the original ID and creation time. An email that is already an active member is refused with 409, and their role is changed with PATCH /v3/users/{userId}. */
    fun invite(): ApiResponseOfUser = invite(UserInviteParams.none())

    /** @see invite */
    fun invite(params: UserInviteParams = UserInviteParams.none(), requestOptions: RequestOptions = RequestOptions.none()): ApiResponseOfUser

    /** @see invite */
    fun invite(params: UserInviteParams = UserInviteParams.none()): ApiResponseOfUser =
        invite(
          params, RequestOptions.none()
        )

    /** @see invite */
    fun invite(requestOptions: RequestOptions): ApiResponseOfUser =
        invite(
          UserInviteParams.none(), requestOptions
        )

    /** Removes a user's access to an organization or profile. Requires admin role: a signed-in admin, or an API key issued with the admin role. You cannot remove yourself or remove the last admin. */
    fun remove(userId: String) =
        remove(
          userId, UserRemoveParams.none()
        )

    /** @see remove */
    fun remove(userId: String, params: UserRemoveParams = UserRemoveParams.none(), requestOptions: RequestOptions = RequestOptions.none()) =
        remove(
          params.toBuilder()
              .userId(userId)
              .build(), requestOptions
        )

    /** @see remove */
    fun remove(userId: String, params: UserRemoveParams = UserRemoveParams.none()) =
        remove(
          userId,
          params,
          RequestOptions.none(),
        )

    /** @see remove */
    fun remove(params: UserRemoveParams, requestOptions: RequestOptions = RequestOptions.none())

    /** @see remove */
    fun remove(params: UserRemoveParams) =
        remove(
          params, RequestOptions.none()
        )

    /** @see remove */
    fun remove(userId: String, requestOptions: RequestOptions) =
        remove(
          userId,
          UserRemoveParams.none(),
          requestOptions,
        )

    /** Updates a user's role in the organization or profile. Requires admin role: a signed-in admin, or an API key issued with the admin role. You cannot change your own role or demote the last admin. */
    fun updateRole(userId: String): ApiResponseOfUser =
        updateRole(
          userId, UserUpdateRoleParams.none()
        )

    /** @see updateRole */
    fun updateRole(userId: String, params: UserUpdateRoleParams = UserUpdateRoleParams.none(), requestOptions: RequestOptions = RequestOptions.none()): ApiResponseOfUser =
        updateRole(
          params.toBuilder()
              .userId(userId)
              .build(), requestOptions
        )

    /** @see updateRole */
    fun updateRole(userId: String, params: UserUpdateRoleParams = UserUpdateRoleParams.none()): ApiResponseOfUser =
        updateRole(
          userId,
          params,
          RequestOptions.none(),
        )

    /** @see updateRole */
    fun updateRole(params: UserUpdateRoleParams, requestOptions: RequestOptions = RequestOptions.none()): ApiResponseOfUser

    /** @see updateRole */
    fun updateRole(params: UserUpdateRoleParams): ApiResponseOfUser =
        updateRole(
          params, RequestOptions.none()
        )

    /** @see updateRole */
    fun updateRole(userId: String, requestOptions: RequestOptions): ApiResponseOfUser =
        updateRole(
          userId,
          UserUpdateRoleParams.none(),
          requestOptions,
        )

    /** A view of [UserService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): UserService.WithRawResponse

        /** Returns a raw HTTP response for `get /v3/users/{userId}`, but is otherwise the             same as [UserService.retrieve]. */
        @MustBeClosed
        fun retrieve(userId: String): HttpResponseFor<ApiResponseOfUser> =
            retrieve(
              userId, UserRetrieveParams.none()
            )

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(userId: String, params: UserRetrieveParams = UserRetrieveParams.none(), requestOptions: RequestOptions = RequestOptions.none()): HttpResponseFor<ApiResponseOfUser> =
            retrieve(
              params.toBuilder()
                  .userId(userId)
                  .build(), requestOptions
            )

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(userId: String, params: UserRetrieveParams = UserRetrieveParams.none()): HttpResponseFor<ApiResponseOfUser> =
            retrieve(
              userId,
              params,
              RequestOptions.none(),
            )

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: UserRetrieveParams, requestOptions: RequestOptions = RequestOptions.none()): HttpResponseFor<ApiResponseOfUser>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: UserRetrieveParams): HttpResponseFor<ApiResponseOfUser> =
            retrieve(
              params, RequestOptions.none()
            )

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(userId: String, requestOptions: RequestOptions): HttpResponseFor<ApiResponseOfUser> =
            retrieve(
              userId,
              UserRetrieveParams.none(),
              requestOptions,
            )

        /** Returns a raw HTTP response for `get /v3/users`, but is otherwise the             same as [UserService.list]. */
        @MustBeClosed
        fun list(): HttpResponseFor<ApiResponseOfUsersList> = list(UserListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(params: UserListParams = UserListParams.none(), requestOptions: RequestOptions = RequestOptions.none()): HttpResponseFor<ApiResponseOfUsersList>

        /** @see list */
        @MustBeClosed
        fun list(params: UserListParams = UserListParams.none()): HttpResponseFor<ApiResponseOfUsersList> =
            list(
              params, RequestOptions.none()
            )

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<ApiResponseOfUsersList> =
            list(
              UserListParams.none(), requestOptions
            )

        /** Returns a raw HTTP response for `post /v3/users`, but is otherwise the             same as [UserService.invite]. */
        @MustBeClosed
        fun invite(): HttpResponseFor<ApiResponseOfUser> = invite(UserInviteParams.none())

        /** @see invite */
        @MustBeClosed
        fun invite(params: UserInviteParams = UserInviteParams.none(), requestOptions: RequestOptions = RequestOptions.none()): HttpResponseFor<ApiResponseOfUser>

        /** @see invite */
        @MustBeClosed
        fun invite(params: UserInviteParams = UserInviteParams.none()): HttpResponseFor<ApiResponseOfUser> =
            invite(
              params, RequestOptions.none()
            )

        /** @see invite */
        @MustBeClosed
        fun invite(requestOptions: RequestOptions): HttpResponseFor<ApiResponseOfUser> =
            invite(
              UserInviteParams.none(), requestOptions
            )

        /** Returns a raw HTTP response for `delete /v3/users/{userId}`, but is otherwise the             same as [UserService.remove]. */
        @MustBeClosed
        fun remove(userId: String): HttpResponse =
            remove(
              userId, UserRemoveParams.none()
            )

        /** @see remove */
        @MustBeClosed
        fun remove(userId: String, params: UserRemoveParams = UserRemoveParams.none(), requestOptions: RequestOptions = RequestOptions.none()): HttpResponse =
            remove(
              params.toBuilder()
                  .userId(userId)
                  .build(), requestOptions
            )

        /** @see remove */
        @MustBeClosed
        fun remove(userId: String, params: UserRemoveParams = UserRemoveParams.none()): HttpResponse =
            remove(
              userId,
              params,
              RequestOptions.none(),
            )

        /** @see remove */
        @MustBeClosed
        fun remove(params: UserRemoveParams, requestOptions: RequestOptions = RequestOptions.none()): HttpResponse

        /** @see remove */
        @MustBeClosed
        fun remove(params: UserRemoveParams): HttpResponse =
            remove(
              params, RequestOptions.none()
            )

        /** @see remove */
        @MustBeClosed
        fun remove(userId: String, requestOptions: RequestOptions): HttpResponse =
            remove(
              userId,
              UserRemoveParams.none(),
              requestOptions,
            )

        /** Returns a raw HTTP response for `patch /v3/users/{userId}`, but is otherwise the             same as [UserService.updateRole]. */
        @MustBeClosed
        fun updateRole(userId: String): HttpResponseFor<ApiResponseOfUser> =
            updateRole(
              userId, UserUpdateRoleParams.none()
            )

        /** @see updateRole */
        @MustBeClosed
        fun updateRole(userId: String, params: UserUpdateRoleParams = UserUpdateRoleParams.none(), requestOptions: RequestOptions = RequestOptions.none()): HttpResponseFor<ApiResponseOfUser> =
            updateRole(
              params.toBuilder()
                  .userId(userId)
                  .build(), requestOptions
            )

        /** @see updateRole */
        @MustBeClosed
        fun updateRole(userId: String, params: UserUpdateRoleParams = UserUpdateRoleParams.none()): HttpResponseFor<ApiResponseOfUser> =
            updateRole(
              userId,
              params,
              RequestOptions.none(),
            )

        /** @see updateRole */
        @MustBeClosed
        fun updateRole(params: UserUpdateRoleParams, requestOptions: RequestOptions = RequestOptions.none()): HttpResponseFor<ApiResponseOfUser>

        /** @see updateRole */
        @MustBeClosed
        fun updateRole(params: UserUpdateRoleParams): HttpResponseFor<ApiResponseOfUser> =
            updateRole(
              params, RequestOptions.none()
            )

        /** @see updateRole */
        @MustBeClosed
        fun updateRole(userId: String, requestOptions: RequestOptions): HttpResponseFor<ApiResponseOfUser> =
            updateRole(
              userId,
              UserUpdateRoleParams.none(),
              requestOptions,
            )
    }
}
