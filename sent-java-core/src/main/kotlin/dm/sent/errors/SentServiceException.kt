// File generated from our OpenAPI spec by Stainless.

package dm.sent.errors

import dm.sent.core.JsonValue
import dm.sent.core.http.Headers
import dm.sent.errors.SentException

abstract class SentServiceException protected constructor(
    message: String,
    cause: Throwable? = null,

) : SentException(
  message, cause
) {

    abstract fun statusCode(): Int

    abstract fun headers(): Headers

    abstract fun body(): JsonValue
}
