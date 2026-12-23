// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.voice.agents

import dm.sent.core.AutoPagerAsync
import dm.sent.core.PageAsync
import dm.sent.core.checkRequired
import dm.sent.models.voice.agents.AgentListParams
import dm.sent.models.voice.agents.ApiResponseOfVoiceAgentsList
import dm.sent.models.voice.agents.VoiceAgent
import dm.sent.models.voice.agents.VoiceAgentsList
import dm.sent.services.async.voice.AgentServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrDefault
import kotlin.jvm.optionals.getOrNull

/** @see AgentServiceAsync.list */
class AgentListPageAsync private constructor(
    private val service: AgentServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: AgentListParams,
    private val response: ApiResponseOfVoiceAgentsList,

) : PageAsync<VoiceAgent> {

    /**
     * Delegates to [ApiResponseOfVoiceAgentsList], but gracefully handles missing data.
     *
     * @see ApiResponseOfVoiceAgentsList.data
     */
    fun data(): Optional<VoiceAgentsList> = response._data().getOptional("data")

    override fun items(): List<VoiceAgent> = response.agents().getOrNull() ?: emptyList()

    override fun hasNextPage(): Boolean = items().isNotEmpty()

    fun nextPageParams(): AgentListParams {
      val pageNumber = params.page().getOrDefault(1)
      return params.toBuilder()
          .page(pageNumber + 1)
          .build()
    }

    override fun nextPage(): CompletableFuture<AgentListPageAsync> = service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<VoiceAgent> =
        AutoPagerAsync.from(
          this, streamHandlerExecutor
        )

    /** The parameters that were used to request this page. */
    fun params(): AgentListParams = params

    /** The response that this page was parsed from. */
    fun response(): ApiResponseOfVoiceAgentsList = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [AgentListPageAsync].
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

    /** A builder for [AgentListPageAsync]. */
    class Builder internal constructor() {

        private var service: AgentServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: AgentListParams? = null
        private var response: ApiResponseOfVoiceAgentsList? = null

        @JvmSynthetic
        internal fun from(agentListPageAsync: AgentListPageAsync) =
            apply {
                service = agentListPageAsync.service
                streamHandlerExecutor = agentListPageAsync.streamHandlerExecutor
                params = agentListPageAsync.params
                response = agentListPageAsync.response
            }

        fun service(service: AgentServiceAsync) =
            apply {
                this.service = service
            }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) =
            apply {
                this.streamHandlerExecutor = streamHandlerExecutor
            }

        /** The parameters that were used to request this page. */
        fun params(params: AgentListParams) =
            apply {
                this.params = params
            }

        /** The response that this page was parsed from. */
        fun response(response: ApiResponseOfVoiceAgentsList) =
            apply {
                this.response = response
            }

        /**
         * Returns an immutable instance of [AgentListPageAsync].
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
        fun build(): AgentListPageAsync =
            AgentListPageAsync(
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

      return other is AgentListPageAsync && service == other.service && streamHandlerExecutor == other.streamHandlerExecutor && params == other.params && response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() = "AgentListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
