// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.JsonValue
import dm.sent.core.jsonMapper
import dm.sent.errors.SentInvalidDataException
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class TemplateRefTest {

    @Test
    fun ofUnionMember0() {
        val unionMember0 =
            TemplateRef.UnionMember0.builder()
                .id("P")
                .name("name")
                .parameters(
                    TemplateRef.UnionMember0.Parameters.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .slug("slug")
                .build()

        val templateRef = TemplateRef.ofUnionMember0(unionMember0)

        assertThat(templateRef.unionMember0()).contains(unionMember0)
        assertThat(templateRef.unionMember1()).isEmpty
        assertThat(templateRef.unionMember2()).isEmpty
    }

    @Test
    fun ofUnionMember0Roundtrip() {
        val jsonMapper = jsonMapper()
        val templateRef =
            TemplateRef.ofUnionMember0(
                TemplateRef.UnionMember0.builder()
                    .id("P")
                    .name("name")
                    .parameters(
                        TemplateRef.UnionMember0.Parameters.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .slug("slug")
                    .build()
            )

        val roundtrippedTemplateRef =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(templateRef),
                jacksonTypeRef<TemplateRef>(),
            )

        assertThat(roundtrippedTemplateRef).isEqualTo(templateRef)
    }

    @Test
    fun ofUnionMember1() {
        val unionMember1 =
            TemplateRef.UnionMember1.builder()
                .slug("P")
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .name("name")
                .parameters(
                    TemplateRef.UnionMember1.Parameters.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .build()

        val templateRef = TemplateRef.ofUnionMember1(unionMember1)

        assertThat(templateRef.unionMember0()).isEmpty
        assertThat(templateRef.unionMember1()).contains(unionMember1)
        assertThat(templateRef.unionMember2()).isEmpty
    }

    @Test
    fun ofUnionMember1Roundtrip() {
        val jsonMapper = jsonMapper()
        val templateRef =
            TemplateRef.ofUnionMember1(
                TemplateRef.UnionMember1.builder()
                    .slug("P")
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .name("name")
                    .parameters(
                        TemplateRef.UnionMember1.Parameters.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .build()
            )

        val roundtrippedTemplateRef =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(templateRef),
                jacksonTypeRef<TemplateRef>(),
            )

        assertThat(roundtrippedTemplateRef).isEqualTo(templateRef)
    }

    @Test
    fun ofUnionMember2() {
        val unionMember2 =
            TemplateRef.UnionMember2.builder()
                .name("P")
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .parameters(
                    TemplateRef.UnionMember2.Parameters.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .slug("slug")
                .build()

        val templateRef = TemplateRef.ofUnionMember2(unionMember2)

        assertThat(templateRef.unionMember0()).isEmpty
        assertThat(templateRef.unionMember1()).isEmpty
        assertThat(templateRef.unionMember2()).contains(unionMember2)
    }

    @Test
    fun ofUnionMember2Roundtrip() {
        val jsonMapper = jsonMapper()
        val templateRef =
            TemplateRef.ofUnionMember2(
                TemplateRef.UnionMember2.builder()
                    .name("P")
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .parameters(
                        TemplateRef.UnionMember2.Parameters.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .slug("slug")
                    .build()
            )

        val roundtrippedTemplateRef =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(templateRef),
                jacksonTypeRef<TemplateRef>(),
            )

        assertThat(roundtrippedTemplateRef).isEqualTo(templateRef)
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val templateRef = jsonMapper().convertValue(testCase.value, jacksonTypeRef<TemplateRef>())

        val e = assertThrows<SentInvalidDataException> { templateRef.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
