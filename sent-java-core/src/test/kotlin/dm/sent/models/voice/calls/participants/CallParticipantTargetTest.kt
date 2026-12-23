// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.voice.calls.participants

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.JsonValue
import dm.sent.core.jsonMapper
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.voice.calls.participants.CallParticipantTarget
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class CallParticipantTargetTest {

    @Test
    fun ofUnionMember0() {
      val unionMember0 = CallParticipantTarget.UnionMember0.builder()
          .kind(CallParticipantTarget.UnionMember0.Kind.NUMBER)
          .value("x")
          .build()

      val callParticipantTarget = CallParticipantTarget.ofUnionMember0(unionMember0)

      assertThat(callParticipantTarget.unionMember0()).contains(unionMember0)
      assertThat(callParticipantTarget.unionMember1()).isEmpty
    }

    @Test
    fun ofUnionMember0Roundtrip() {
      val jsonMapper = jsonMapper()
      val callParticipantTarget = CallParticipantTarget.ofUnionMember0(CallParticipantTarget.UnionMember0.builder()
          .kind(CallParticipantTarget.UnionMember0.Kind.NUMBER)
          .value("x")
          .build())

      val roundtrippedCallParticipantTarget = jsonMapper.readValue(jsonMapper.writeValueAsString(callParticipantTarget), jacksonTypeRef<CallParticipantTarget>())

      assertThat(roundtrippedCallParticipantTarget).isEqualTo(callParticipantTarget)
    }

    @Test
    fun ofUnionMember1() {
      val unionMember1 = CallParticipantTarget.UnionMember1.builder()
          .kind(CallParticipantTarget.UnionMember1.Kind.USER)
          .value("value")
          .build()

      val callParticipantTarget = CallParticipantTarget.ofUnionMember1(unionMember1)

      assertThat(callParticipantTarget.unionMember0()).isEmpty
      assertThat(callParticipantTarget.unionMember1()).contains(unionMember1)
    }

    @Test
    fun ofUnionMember1Roundtrip() {
      val jsonMapper = jsonMapper()
      val callParticipantTarget = CallParticipantTarget.ofUnionMember1(CallParticipantTarget.UnionMember1.builder()
          .kind(CallParticipantTarget.UnionMember1.Kind.USER)
          .value("value")
          .build())

      val roundtrippedCallParticipantTarget = jsonMapper.readValue(jsonMapper.writeValueAsString(callParticipantTarget), jacksonTypeRef<CallParticipantTarget>())

      assertThat(roundtrippedCallParticipantTarget).isEqualTo(callParticipantTarget)
    }

    enum class IncompatibleJsonShapeTestCase(
        val value: JsonValue
    ) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf(
          "invalid", "array"
        ))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
      val callParticipantTarget = jsonMapper().convertValue(testCase.value, jacksonTypeRef<CallParticipantTarget>())

      val e = assertThrows<SentInvalidDataException> {
        callParticipantTarget.validate()
      }
      assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
