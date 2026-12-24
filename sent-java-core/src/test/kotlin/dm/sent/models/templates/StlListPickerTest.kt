// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class StlListPickerTest {

    @Test
    fun create() {
        val stlListPicker =
            StlListPicker.builder()
                .addSection(
                    StlListPicker.Section.builder()
                        .addItem(
                            StlListPicker.Section.Item.builder()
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

        assertThat(stlListPicker.sections())
            .containsExactly(
                StlListPicker.Section.builder()
                    .addItem(
                        StlListPicker.Section.Item.builder()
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
        val stlListPicker =
            StlListPicker.builder()
                .addSection(
                    StlListPicker.Section.builder()
                        .addItem(
                            StlListPicker.Section.Item.builder()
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

        val roundtrippedStlListPicker =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(stlListPicker),
                jacksonTypeRef<StlListPicker>(),
            )

        assertThat(roundtrippedStlListPicker).isEqualTo(stlListPicker)
    }
}
