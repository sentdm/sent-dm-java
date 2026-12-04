import com.vanniktech.maven.publish.JavadocJar
import com.vanniktech.maven.publish.KotlinJvm
import com.vanniktech.maven.publish.MavenPublishBaseExtension
import com.vanniktech.maven.publish.SonatypeHost

plugins {
    id("com.vanniktech.maven.publish")
}

publishing {
  repositories {
      if (project.hasProperty("publishLocal")) {
          maven {
              name = "LocalFileSystem"
              url = uri("${rootProject.layout.buildDirectory.get()}/local-maven-repo")
          }
      }
  }
}

repositories {
    gradlePluginPortal()
    mavenCentral()
}

extra["signingInMemoryKey"] = System.getenv("GPG_SIGNING_KEY")
extra["signingInMemoryKeyId"] = System.getenv("GPG_SIGNING_KEY_ID")
extra["signingInMemoryKeyPassword"] = System.getenv("GPG_SIGNING_PASSWORD")

configure<MavenPublishBaseExtension> {
    if (!project.hasProperty("publishLocal")) {
        signAllPublications()
        publishToMavenCentral(SonatypeHost.CENTRAL_PORTAL)
    }

    coordinates(project.group.toString(), project.name, project.version.toString())
    configure(
        KotlinJvm(
            javadocJar = JavadocJar.Dokka("dokkaJavadoc"),
            sourcesJar = true,
        )
    )

    pom {
        name.set("Sent API - v3")
        description.set("The Sent API enables programmatic SMS and WhatsApp messaging with contact\nmanagement, template-based messaging, compliance (10DLC brand/campaign\nregistration), and webhook delivery tracking.\n\n## Authentication\n\nAll requests require your API key (e.g. `sk_live_...` for production,\n`sk_test_...` for sandbox), sent in either header:\n\n- `x-api-key: sk_live_...`\n- `Authorization: Bearer sk_live_...`\n\nYour account is identified automatically from the key. If both headers are sent,\n`x-api-key` is used.\n\n## Profile Scoping\n\nOrganization API keys can act on behalf of a child profile by passing the\noptional `x-profile-id` header with the profile's UUID. When present, all\noperations are scoped to that profile — contacts, messages, templates, and other\nresources are read and written as if the profile's own API key were used.\n\n- Only **organization** API keys may use this header. Profile API keys will\n  receive `403`.\n- The profile must belong to the calling organization, otherwise `404` is\n  returned.\n- When profile-scoped, the `X-Profile-Id` response header echoes the profile\n  UUID.\n- Rate limits remain on the organization's pool regardless of profile scoping.\n\n## Idempotency\n\nPOST, PUT, and PATCH requests accept an optional `Idempotency-Key` header. When\nprovided, the API guarantees at-most-once execution: duplicate requests with the\nsame key return the original response. Keys are scoped per customer and expire\nafter 24 hours.\n\n## Sandbox Mode\n\nAll mutation endpoints (POST, PUT, DELETE) accept an optional `sandbox` field in\nthe request body. When set to `true`, the API validates the request and returns\na realistic fake response **without executing any side effects** — no database\nwrites, no messages sent, no external API calls.\n\nSandbox mode is useful for:\n\n- **Integration testing** — verify your request payloads and response parsing\n  without affecting real data\n- **CI/CD pipelines** — run end-to-end tests against the live API without\n  consuming resources\n- **Client development** — build and test your integration before going live\n\n```json\n{\n  \"sandbox\": true,\n  \"phone_number\": \"+1234567890\"\n}\n```\n\nSandbox mode responses include the `X-Sandbox: true` header and return the same\nschema as real responses with sample data. Authentication and validation still\nrun normally — only the service-layer execution is skipped.\n\nAgents are the exception: `/v3/agents` has no sandbox mode. Every request there\nacts for real, and one that sends `sandbox: true` is refused with a 400.\n\n## Rate Limiting\n\nAPI requests are rate-limited per customer. Standard endpoints allow **10,000\nrequests/minute**; sensitive endpoints (e.g. secret rotation) allow **10\nrequests/minute**. Number lookups, webhook event listings and message reads\n(`GET /v3/messages/{id}` and its activities, and their v2 counterparts\n`GET /v2/number-lookup` and `GET /v2/messages/{id}`) allow **120\nrequests/minute** between them by default, within the standard limit. When\nlimits are exceeded, the API returns `429 Too Many Requests`.\n\nRate limit headers on `429` responses: | Header | Description |\n|--------|-------------| | `Retry-After` | Seconds until you can retry | |\n`X-RateLimit-Limit` | Maximum requests allowed in the window | |\n`X-RateLimit-Remaining` | Requests remaining (always `0` on 429) | |\n`X-RateLimit-Reset` | Unix timestamp when the window resets |\n\n## Common Response Headers\n\nAll responses include these headers: | Header | Description |\n|--------|-------------| | `X-Request-Id` | Unique request identifier for\nsupport and debugging | | `X-Response-Time` | Server processing time (e.g.\n`12ms`) | | `X-API-Version` | API version (always `v3`) | | `X-Profile-Id` |\nEchoed profile UUID when the request is profile-scoped via `x-profile-id` |\n\nIdempotent replay responses also include: | Header | Description |\n|--------|-------------| | `Idempotent-Replayed` | `true` if this is a cached\nreplay | | `X-Original-Request-Id` | Request ID of the original request |\n\n## Errors\n\nAll errors follow a consistent JSON envelope:\n\n```json\n{\n  \"success\": false,\n  \"error\": {\n    \"code\": \"RESOURCE_001\",\n    \"message\": \"Contact not found\",\n    \"doc_url\": \"https://docs.sent.dm/errors/RESOURCE_001\"\n  },\n  \"meta\": { \"request_id\": \"req_...\", \"timestamp\": \"...\", \"version\": \"v3\" }\n}\n```\n\n### Error Code Reference\n\n| Code               | Description                                                                              |\n| ------------------ | ---------------------------------------------------------------------------------------- |\n| **Authentication** |                                                                                          |\n| `AUTH_001`         | User is not authenticated                                                                |\n| `AUTH_002`         | Invalid or expired API key                                                               |\n| `AUTH_004`         | Insufficient permissions for this operation                                              |\n| **Validation**     |                                                                                          |\n| `VALIDATION_001`   | Request validation failed                                                                |\n| `VALIDATION_002`   | Invalid phone number format                                                              |\n| `VALIDATION_003`   | Invalid GUID format                                                                      |\n| `VALIDATION_004`   | Required field is missing                                                                |\n| `VALIDATION_005`   | Field value out of valid range                                                           |\n| `VALIDATION_006`   | Invalid enum value                                                                       |\n| `VALIDATION_007`   | Invalid Idempotency-Key format                                                           |\n| **Resource**       |                                                                                          |\n| `RESOURCE_001`     | Contact not found                                                                        |\n| `RESOURCE_002`     | Template not found                                                                       |\n| `RESOURCE_003`     | Message not found                                                                        |\n| `RESOURCE_004`     | Customer not found                                                                       |\n| `RESOURCE_005`     | Organization not found                                                                   |\n| `RESOURCE_006`     | User not found                                                                           |\n| `RESOURCE_007`     | Resource already exists (duplicate)                                                      |\n| `RESOURCE_008`     | Webhook not found                                                                        |\n| `RESOURCE_013`     | Resource not found                                                                       |\n| **Business Logic** |                                                                                          |\n| `BUSINESS_002`     | Rate limit exceeded                                                                      |\n| `BUSINESS_003`     | Insufficient account balance                                                             |\n| `BUSINESS_004`     | Contact has opted out of messaging                                                       |\n| `BUSINESS_005`     | Template not approved for sending                                                        |\n| `BUSINESS_006`     | Message cannot be modified in current state                                              |\n| `BUSINESS_007`     | Channel not available for this contact                                                   |\n| `BUSINESS_008`     | Operation would exceed quota                                                             |\n| `BUSINESS_011`     | Calls and messages to the destination country are not allowed                            |\n| **Voice**          |                                                                                          |\n| `VALIDATION_011`   | Voice identity is invalid                                                                |\n| `RESOURCE_015`     | Call not found                                                                           |\n| `RESOURCE_017`     | Participant not found                                                                    |\n| `BUSINESS_022`     | Phone number is not owned by this account                                                |\n| `BUSINESS_023`     | Phone calls are not enabled for this account                                             |\n| `BUSINESS_024`     | Phone number is not voice-enabled for this account                                       |\n| `BUSINESS_025`     | The participant could not be added to the call                                           |\n| `BUSINESS_026`     | Call recording is not available                                                          |\n| `BUSINESS_027`     | The number could not be set up to receive calls; try again shortly                       |\n| `BUSINESS_028`     | No phone number is available for the requested area; try another area code               |\n| `CONFLICT_007`     | The default line for app calls cannot be turned off while other voice numbers are active |\n| `CONFLICT_008`     | Call is no longer active                                                                 |\n| `CONFLICT_009`     | Call is not in a conference                                                              |\n| `CONFLICT_011`     | Call has no phone leg                                                                    |\n| `CONFLICT_015`     | Calls a voice agent answers can't be hung up or recorded through the API                 |\n| **Conflict**       |                                                                                          |\n| `CONFLICT_001`     | Concurrent idempotent request in progress                                                |\n| `CONFLICT_005`     | Idempotency-Key already used for a different request                                     |\n| `CONFLICT_006`     | Template is in review — its definition, category and language are frozen                 |\n| **Service**        |                                                                                          |\n| `SERVICE_001`      | Cache service temporarily unavailable                                                    |\n| **Internal**       |                                                                                          |\n| `INTERNAL_001`     | Unexpected internal server error                                                         |\n| `INTERNAL_002`     | Database operation failed                                                                |\n| `INTERNAL_003`     | External service error (SMS/WhatsApp provider)                                           |\n| `INTERNAL_004`     | Timeout waiting for operation                                                            |\n| `INTERNAL_005`     | Service temporarily unavailable                                                          |")
        url.set("https://docs.sent.dm")

        licenses {
            license {
                name.set("Apache-2.0")
            }
        }

        developers {
            developer {
                name.set("Sent")
                email.set("support@sent.dm")
            }
        }

        scm {
            connection.set("scm:git:git://github.com/sentdm/sent-dm-java.git")
            developerConnection.set("scm:git:git://github.com/sentdm/sent-dm-java.git")
            url.set("https://github.com/sentdm/sent-dm-java")
        }
    }
}

tasks.withType<Zip>().configureEach {
    isZip64 = true
}
