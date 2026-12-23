// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.profiles

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.jsonMapper
import dm.sent.models.profiles.DestinationCountry
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DestinationCountryTest {

    @Test
    fun create() {
      val destinationCountry = DestinationCountry.builder()
          .id("id")
          .isMain(true)
          .build()

      assertThat(destinationCountry.id()).contains("id")
      assertThat(destinationCountry.isMain()).contains(true)
    }

    @Test
    fun roundtrip() {
      val jsonMapper = jsonMapper()
      val destinationCountry = DestinationCountry.builder()
          .id("id")
          .isMain(true)
          .build()

      val roundtrippedDestinationCountry = jsonMapper.readValue(jsonMapper.writeValueAsString(destinationCountry), jacksonTypeRef<DestinationCountry>())

      assertThat(roundtrippedDestinationCountry).isEqualTo(destinationCountry)
    }
}
