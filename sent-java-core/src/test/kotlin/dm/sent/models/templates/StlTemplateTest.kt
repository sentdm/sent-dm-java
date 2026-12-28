// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.JsonValue
import dm.sent.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class StlTemplateTest {

    @Test
    fun create() {
        val stlTemplate =
            StlTemplate.builder()
                .category(StlTemplate.Category.MARKETING)
                .name("name")
                .variables(
                    StlTemplate.Variables.builder()
                        .putAdditionalProperty(
                            "foo",
                            JsonValue.from(
                                mapOf(
                                    "example" to "example",
                                    "default" to "default",
                                    "pattern" to "x",
                                )
                            ),
                        )
                        .build()
                )
                .build()

        assertThat(stlTemplate.category()).contains(StlTemplate.Category.MARKETING)
        assertThat(stlTemplate.name()).contains("name")
        assertThat(stlTemplate.variables())
            .contains(
                StlTemplate.Variables.builder()
                    .putAdditionalProperty(
                        "foo",
                        JsonValue.from(
                            mapOf("example" to "example", "default" to "default", "pattern" to "x")
                        ),
                    )
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val stlTemplate =
            StlTemplate.builder()
                .category(StlTemplate.Category.MARKETING)
                .name("name")
                .variables(
                    StlTemplate.Variables.builder()
                        .putAdditionalProperty(
                            "foo",
                            JsonValue.from(
                                mapOf(
                                    "example" to "example",
                                    "default" to "default",
                                    "pattern" to "x",
                                )
                            ),
                        )
                        .build()
                )
                .build()

        val roundtrippedStlTemplate =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(stlTemplate),
                jacksonTypeRef<StlTemplate>(),
            )

        assertThat(roundtrippedStlTemplate).isEqualTo(stlTemplate)
    }
}
