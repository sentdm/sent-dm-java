// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import dm.sent.core.http.Headers
import dm.sent.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TemplateListParamsTest {

    @Test
    fun create() {
        TemplateListParams.builder()
            .category("category")
            .createdByAgentId("created_by_agent_id")
            .isWelcomePlayground(true)
            .page(1)
            .pageSize(1)
            .search("search")
            .status("status")
            .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .build()
    }

    @Test
    fun headers() {
        val params =
            TemplateListParams.builder()
                .category("category")
                .createdByAgentId("created_by_agent_id")
                .isWelcomePlayground(true)
                .page(1)
                .pageSize(1)
                .search("search")
                .status("status")
                .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                Headers.builder()
                    .put("x-profile-id", "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params = TemplateListParams.builder().build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun queryParams() {
        val params =
            TemplateListParams.builder()
                .category("category")
                .createdByAgentId("created_by_agent_id")
                .isWelcomePlayground(true)
                .page(1)
                .pageSize(1)
                .search("search")
                .status("status")
                .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("category", "category")
                    .put("created_by_agent_id", "created_by_agent_id")
                    .put("is_welcome_playground", "true")
                    .put("page", "1")
                    .put("page_size", "1")
                    .put("search", "search")
                    .put("status", "status")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = TemplateListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
