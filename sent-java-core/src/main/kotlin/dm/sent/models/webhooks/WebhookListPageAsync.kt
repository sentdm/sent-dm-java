// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.webhooks

import dm.sent.core.AutoPagerAsync
import dm.sent.core.PageAsync
import dm.sent.core.checkRequired
import dm.sent.models.webhooks.ApiResponseOfWebhooksList
import dm.sent.models.webhooks.WebhookListParams
import dm.sent.models.webhooks.WebhookResponse
import dm.sent.models.webhooks.WebhooksList
import dm.sent.services.async.WebhookServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrDefault
import kotlin.jvm.optionals.getOrNull

/** @see WebhookServiceAsync.list */
class WebhookListPageAsync private constructor(
    private val service: WebhookServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: WebhookListParams,
    private val response: ApiResponseOfWebhooksList,

) : PageAsync<WebhookResponse> {

    /**
     * Delegates to [ApiResponseOfWebhooksList], but gracefully handles missing data.
     *
     * @see ApiResponseOfWebhooksList.data
     */
    fun data(): Optional<WebhooksList> = response._data().getOptional("data")

    override fun items(): List<WebhookResponse> = response.webhooks().getOrNull() ?: emptyList()

    override fun hasNextPage(): Boolean = items().isNotEmpty()

    fun nextPageParams(): WebhookListParams {
      val pageNumber = params.page().getOrDefault(1)
      return params.toBuilder()
          .page(pageNumber + 1)
          .build()
    }

    override fun nextPage(): CompletableFuture<WebhookListPageAsync> = service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<WebhookResponse> =
        AutoPagerAsync.from(
          this, streamHandlerExecutor
        )

    /** The parameters that were used to request this page. */
    fun params(): WebhookListParams = params

    /** The response that this page was parsed from. */
    fun response(): ApiResponseOfWebhooksList = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [WebhookListPageAsync].
         *
         * The following fields are required:
         *
         * ```java
         * .service()
         * .streamHandlerExecutor()
         * .params()
         * .response()
         * ```
         */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [WebhookListPageAsync]. */
    class Builder internal constructor() {

        private var service: WebhookServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: WebhookListParams? = null
        private var response: ApiResponseOfWebhooksList? = null

        @JvmSynthetic
        internal fun from(webhookListPageAsync: WebhookListPageAsync) =
            apply {
                service = webhookListPageAsync.service
                streamHandlerExecutor = webhookListPageAsync.streamHandlerExecutor
                params = webhookListPageAsync.params
                response = webhookListPageAsync.response
            }

        fun service(service: WebhookServiceAsync) =
            apply {
                this.service = service
            }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) =
            apply {
                this.streamHandlerExecutor = streamHandlerExecutor
            }

        /** The parameters that were used to request this page. */
        fun params(params: WebhookListParams) =
            apply {
                this.params = params
            }

        /** The response that this page was parsed from. */
        fun response(response: ApiResponseOfWebhooksList) =
            apply {
                this.response = response
            }

        /**
         * Returns an immutable instance of [WebhookListPageAsync].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         *
         * ```java
         * .service()
         * .streamHandlerExecutor()
         * .params()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): WebhookListPageAsync =
            WebhookListPageAsync(
              checkRequired(
                "service", service
              ),
              checkRequired(
                "streamHandlerExecutor", streamHandlerExecutor
              ),
              checkRequired(
                "params", params
              ),
              checkRequired(
                "response", response
              ),
            )
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is WebhookListPageAsync && service == other.service && streamHandlerExecutor == other.streamHandlerExecutor && params == other.params && response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() = "WebhookListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
