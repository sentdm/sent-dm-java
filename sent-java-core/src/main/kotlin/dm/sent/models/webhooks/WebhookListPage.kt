// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.webhooks

import dm.sent.core.AutoPager
import dm.sent.core.Page
import dm.sent.core.checkRequired
import dm.sent.models.webhooks.ApiResponseOfWebhooksList
import dm.sent.models.webhooks.WebhookListParams
import dm.sent.models.webhooks.WebhookResponse
import dm.sent.models.webhooks.WebhooksList
import dm.sent.services.blocking.WebhookService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrDefault
import kotlin.jvm.optionals.getOrNull

/** @see WebhookService.list */
class WebhookListPage private constructor(
    private val service: WebhookService,
    private val params: WebhookListParams,
    private val response: ApiResponseOfWebhooksList,

) : Page<WebhookResponse> {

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

    override fun nextPage(): WebhookListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<WebhookResponse> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): WebhookListParams = params

    /** The response that this page was parsed from. */
    fun response(): ApiResponseOfWebhooksList = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [WebhookListPage].
         *
         * The following fields are required:
         *
         * ```java
         * .service()
         * .params()
         * .response()
         * ```
         */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [WebhookListPage]. */
    class Builder internal constructor() {

        private var service: WebhookService? = null
        private var params: WebhookListParams? = null
        private var response: ApiResponseOfWebhooksList? = null

        @JvmSynthetic
        internal fun from(webhookListPage: WebhookListPage) =
            apply {
                service = webhookListPage.service
                params = webhookListPage.params
                response = webhookListPage.response
            }

        fun service(service: WebhookService) =
            apply {
                this.service = service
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
         * Returns an immutable instance of [WebhookListPage].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         *
         * ```java
         * .service()
         * .params()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): WebhookListPage =
            WebhookListPage(
              checkRequired(
                "service", service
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

      return other is WebhookListPage && service == other.service && params == other.params && response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() = "WebhookListPage{service=$service, params=$params, response=$response}"
}
