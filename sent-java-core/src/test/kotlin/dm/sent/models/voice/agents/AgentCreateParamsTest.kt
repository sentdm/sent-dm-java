// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.voice.agents

import dm.sent.core.http.Headers
import dm.sent.models.voice.agents.AgentCreateParams
import dm.sent.models.voice.agents.VoiceAgentPartySpec
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AgentCreateParamsTest {

    @Test
    fun create() {
      AgentCreateParams.builder()
          .idempotencyKey("req_abc123_retry1")
          .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
          .sandbox(false)
          .audio(null)
          .fallback(null)
          .greeting("Thanks for calling Example. How can I help?")
          .limits(null)
          .name("Receptionist")
          .sessionType(AgentCreateParams.SessionType.TEXT)
          .speech(null)
          .addTool("hangup")
          .addTool("transfer")
          .transcripts(null)
          .addTransferTarget(VoiceAgentPartySpec.builder()
              .kind("number")
              .value("+12125550100")
              .build())
          .websocketUrl("wss://agent.example.com/calls")
          .build()
    }

    @Test
    fun headers() {
      val params = AgentCreateParams.builder()
          .idempotencyKey("req_abc123_retry1")
          .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
          .sandbox(false)
          .audio(null)
          .fallback(null)
          .greeting("Thanks for calling Example. How can I help?")
          .limits(null)
          .name("Receptionist")
          .sessionType(AgentCreateParams.SessionType.TEXT)
          .speech(null)
          .addTool("hangup")
          .addTool("transfer")
          .transcripts(null)
          .addTransferTarget(VoiceAgentPartySpec.builder()
              .kind("number")
              .value("+12125550100")
              .build())
          .websocketUrl("wss://agent.example.com/calls")
          .build()

      val headers = params._headers()

      assertThat(headers).isEqualTo(Headers.builder()
          .put("Idempotency-Key", "req_abc123_retry1")
          .put("x-profile-id", "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
          .build())
    }

    @Test
    fun headersWithoutOptionalFields() {
      val params = AgentCreateParams.builder().build()

      val headers = params._headers()

      assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
      val params = AgentCreateParams.builder()
          .idempotencyKey("req_abc123_retry1")
          .xProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
          .sandbox(false)
          .audio(null)
          .fallback(null)
          .greeting("Thanks for calling Example. How can I help?")
          .limits(null)
          .name("Receptionist")
          .sessionType(AgentCreateParams.SessionType.TEXT)
          .speech(null)
          .addTool("hangup")
          .addTool("transfer")
          .transcripts(null)
          .addTransferTarget(VoiceAgentPartySpec.builder()
              .kind("number")
              .value("+12125550100")
              .build())
          .websocketUrl("wss://agent.example.com/calls")
          .build()

      val body = params._body()

      assertThat(body.sandbox()).contains(false)
      assertThat(body.audio()).isEmpty
      assertThat(body.fallback()).isEmpty
      assertThat(body.greeting()).contains("Thanks for calling Example. How can I help?")
      assertThat(body.limits()).isEmpty
      assertThat(body.name()).contains("Receptionist")
      assertThat(body.sessionType()).contains(AgentCreateParams.SessionType.TEXT)
      assertThat(body.speech()).isEmpty
      assertThat(body.tools().getOrNull()).containsExactly("hangup", "transfer")
      assertThat(body.transcripts()).isEmpty
      assertThat(body.transferTargets().getOrNull()).containsExactly(VoiceAgentPartySpec.builder()
          .kind("number")
          .value("+12125550100")
          .build())
      assertThat(body.websocketUrl()).contains("wss://agent.example.com/calls")
    }

    @Test
    fun bodyWithoutOptionalFields() {
      val params = AgentCreateParams.builder().build()

      val body = params._body()
    }
}
