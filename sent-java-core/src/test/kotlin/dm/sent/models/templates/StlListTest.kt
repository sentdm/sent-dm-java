// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class StlListTest {

    @Test
    fun create() {
        val stlList =
            StlList.builder()
                .addSection(
                    StlList.Section.builder()
                        .addItem(
                            StlList.Section.Item.builder()
                                .id("id")
                                .title("title")
                                .image("https://example.com")
                                .subtitle("subtitle")
                                .build()
                        )
                        .multiple(true)
                        .title("title")
                        .build()
                )
                .build()

        assertThat(stlList.sections())
            .containsExactly(
                StlList.Section.builder()
                    .addItem(
                        StlList.Section.Item.builder()
                            .id("id")
                            .title("title")
                            .image("https://example.com")
                            .subtitle("subtitle")
                            .build()
                    )
                    .multiple(true)
                    .title("title")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val stlList =
            StlList.builder()
                .addSection(
                    StlList.Section.builder()
                        .addItem(
                            StlList.Section.Item.builder()
                                .id("id")
                                .title("title")
                                .image("https://example.com")
                                .subtitle("subtitle")
                                .build()
                        )
                        .multiple(true)
                        .title("title")
                        .build()
                )
                .build()

        val roundtrippedStlList =
            jsonMapper.readValue(jsonMapper.writeValueAsString(stlList), jacksonTypeRef<StlList>())

        assertThat(roundtrippedStlList).isEqualTo(stlList)
    }
}
