// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.templates

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import dm.sent.core.BaseDeserializer
import dm.sent.core.BaseSerializer
import dm.sent.core.ExcludeMissing
import dm.sent.core.JsonField
import dm.sent.core.JsonMissing
import dm.sent.core.JsonValue
import dm.sent.core.allMaxBy
import dm.sent.core.checkKnown
import dm.sent.core.checkRequired
import dm.sent.core.getOrThrow
import dm.sent.core.toImmutable
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.templates.AuthenticationConfig
import dm.sent.models.templates.TemplateBody
import dm.sent.models.templates.TemplateButton
import dm.sent.models.templates.TemplateDefinition
import dm.sent.models.templates.TemplateFooter
import dm.sent.models.templates.TemplateHeader
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Complete definition of a message template including header, body, footer, and buttons */
class TemplateDefinition @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val body: JsonField<TemplateBody>,
    private val authenticationConfig: JsonField<AuthenticationConfig>,
    private val buttons: JsonField<List<TemplateButton>>,
    private val definitionVersion: JsonField<String>,
    private val footer: JsonField<Footer>,
    private val header: JsonField<Header>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("body") @ExcludeMissing body: JsonField<TemplateBody> = JsonMissing.of(),
        @JsonProperty("authenticationConfig") @ExcludeMissing authenticationConfig: JsonField<AuthenticationConfig> = JsonMissing.of(),
        @JsonProperty("buttons") @ExcludeMissing buttons: JsonField<List<TemplateButton>> = JsonMissing.of(),
        @JsonProperty("definitionVersion") @ExcludeMissing definitionVersion: JsonField<String> = JsonMissing.of(),
        @JsonProperty("footer") @ExcludeMissing footer: JsonField<Footer> = JsonMissing.of(),
        @JsonProperty("header") @ExcludeMissing header: JsonField<Header> = JsonMissing.of()
    ) : this(
      body,
      authenticationConfig,
      buttons,
      definitionVersion,
      footer,
      header,
      mutableMapOf(),
    )

    /**
     * Body section of a message template.
     *
     * A body picks one of two authoring strategies, and mixing them is refused
     * (TemplateDefinitionValidator.HaveValidChannelConfiguration):
     * a shared multiChannel body on its own, or
     * an explicit sms + whatsapp pair, both present.
     *
     * multiChannel together with sms or whatsapp is rejected, and so is
     * sms or whatsapp on its own — every template is expected to be deliverable on every
     * channel. rcs is the one true override: it may accompany either strategy to vary the copy,
     * but cannot stand alone.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type or is unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun body(): TemplateBody = body.getRequired("body")

    /**
     * Configuration specific to AUTHENTICATION category templates (optional)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun authenticationConfig(): Optional<AuthenticationConfig> = authenticationConfig.getOptional("authenticationConfig")

    /**
     * Optional list of interactive buttons (e.g., quick replies, URLs, phone numbers)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun buttons(): Optional<List<TemplateButton>> = buttons.getOptional("buttons")

    /**
     * The version of the template definition format
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun definitionVersion(): Optional<String> = definitionVersion.getOptional("definitionVersion")

    /**
     * Optional template footer with optional variables
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun footer(): Optional<Footer> = footer.getOptional("footer")

    /**
     * Optional template header with optional variables
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun header(): Optional<Header> = header.getOptional("header")

    /**
     * Returns the raw JSON value of [body].
     *
     * Unlike [body], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("body")
    @ExcludeMissing
    fun _body(): JsonField<TemplateBody> = body

    /**
     * Returns the raw JSON value of [authenticationConfig].
     *
     * Unlike [authenticationConfig], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("authenticationConfig")
    @ExcludeMissing
    fun _authenticationConfig(): JsonField<AuthenticationConfig> = authenticationConfig

    /**
     * Returns the raw JSON value of [buttons].
     *
     * Unlike [buttons], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("buttons")
    @ExcludeMissing
    fun _buttons(): JsonField<List<TemplateButton>> = buttons

    /**
     * Returns the raw JSON value of [definitionVersion].
     *
     * Unlike [definitionVersion], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("definitionVersion")
    @ExcludeMissing
    fun _definitionVersion(): JsonField<String> = definitionVersion

    /**
     * Returns the raw JSON value of [footer].
     *
     * Unlike [footer], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("footer")
    @ExcludeMissing
    fun _footer(): JsonField<Footer> = footer

    /**
     * Returns the raw JSON value of [header].
     *
     * Unlike [header], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("header")
    @ExcludeMissing
    fun _header(): JsonField<Header> = header

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
      additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [TemplateDefinition].
         *
         * The following fields are required:
         *
         * ```java
         * .body()
         * ```
         */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [TemplateDefinition]. */
    class Builder internal constructor() {

        private var body: JsonField<TemplateBody>? = null
        private var authenticationConfig: JsonField<AuthenticationConfig> = JsonMissing.of()
        private var buttons: JsonField<MutableList<TemplateButton>>? = null
        private var definitionVersion: JsonField<String> = JsonMissing.of()
        private var footer: JsonField<Footer> = JsonMissing.of()
        private var header: JsonField<Header> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(templateDefinition: TemplateDefinition) =
            apply {
                body = templateDefinition.body
                authenticationConfig = templateDefinition.authenticationConfig
                buttons = templateDefinition.buttons.map { it.toMutableList() }
                definitionVersion = templateDefinition.definitionVersion
                footer = templateDefinition.footer
                header = templateDefinition.header
                additionalProperties = templateDefinition.additionalProperties.toMutableMap()
            }

        /**
         * Body section of a message template.
         *
         * A body picks one of two authoring strategies, and mixing them is refused
         * (TemplateDefinitionValidator.HaveValidChannelConfiguration):
         * a shared multiChannel body on its own, or
         * an explicit sms + whatsapp pair, both present.
         *
         * multiChannel together with sms or whatsapp is rejected, and so is
         * sms or whatsapp on its own — every template is expected to be deliverable on every
         * channel. rcs is the one true override: it may accompany either strategy to vary the copy,
         * but cannot stand alone.
         */
        fun body(body: TemplateBody) = body(JsonField.of(body))

        /**
         * Sets [Builder.body] to an arbitrary JSON value.
         *
         * You should usually call [Builder.body] with a well-typed [TemplateBody] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun body(body: JsonField<TemplateBody>) =
            apply {
                this.body = body
            }

        /** Configuration specific to AUTHENTICATION category templates (optional) */
        fun authenticationConfig(authenticationConfig: AuthenticationConfig?) = authenticationConfig(JsonField.ofNullable(authenticationConfig))

        /** Alias for calling [Builder.authenticationConfig] with `authenticationConfig.orElse(null)`. */
        fun authenticationConfig(authenticationConfig: Optional<AuthenticationConfig>) = authenticationConfig(authenticationConfig.getOrNull())

        /**
         * Sets [Builder.authenticationConfig] to an arbitrary JSON value.
         *
         * You should usually call [Builder.authenticationConfig] with a well-typed [AuthenticationConfig] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun authenticationConfig(authenticationConfig: JsonField<AuthenticationConfig>) =
            apply {
                this.authenticationConfig = authenticationConfig
            }

        /** Alias for calling [Builder.authenticationConfig] with `AuthenticationConfig.ofAuthenticationConfig(authenticationConfig)`. */
        fun authenticationConfig(authenticationConfig: AuthenticationConfig) = authenticationConfig(AuthenticationConfig.ofAuthenticationConfig(authenticationConfig))

        /** Alias for calling [authenticationConfig] with `AuthenticationConfig.ofJsonValue(jsonValue)`. */
        fun authenticationConfig(jsonValue: JsonValue) = authenticationConfig(AuthenticationConfig.ofJsonValue(jsonValue))

        /** Optional list of interactive buttons (e.g., quick replies, URLs, phone numbers) */
        fun buttons(buttons: List<TemplateButton>?) = buttons(JsonField.ofNullable(buttons))

        /** Alias for calling [Builder.buttons] with `buttons.orElse(null)`. */
        fun buttons(buttons: Optional<List<TemplateButton>>) = buttons(buttons.getOrNull())

        /**
         * Sets [Builder.buttons] to an arbitrary JSON value.
         *
         * You should usually call [Builder.buttons] with a well-typed `List<TemplateButton>` value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun buttons(buttons: JsonField<List<TemplateButton>>) =
            apply {
                this.buttons = buttons.map { it.toMutableList() }
            }

        /**
         * Adds a single [TemplateButton] to [buttons].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addButton(button: TemplateButton) =
            apply {
                buttons = (buttons ?: JsonField.of(mutableListOf())).also {
                    checkKnown("buttons", it).add(button)
                }
            }

        /** Alias for calling [addButton] with `TemplateButton.ofUnionMember0(unionMember0)`. */
        fun addButton(unionMember0: TemplateButton.UnionMember0) = addButton(TemplateButton.ofUnionMember0(unionMember0))

        /** Alias for calling [addButton] with `TemplateButton.ofUnionMember1(unionMember1)`. */
        fun addButton(unionMember1: TemplateButton.UnionMember1) = addButton(TemplateButton.ofUnionMember1(unionMember1))

        /** Alias for calling [addButton] with `TemplateButton.ofUnionMember2(unionMember2)`. */
        fun addButton(unionMember2: TemplateButton.UnionMember2) = addButton(TemplateButton.ofUnionMember2(unionMember2))

        /** Alias for calling [addButton] with `TemplateButton.ofUnionMember3(unionMember3)`. */
        fun addButton(unionMember3: TemplateButton.UnionMember3) = addButton(TemplateButton.ofUnionMember3(unionMember3))

        /** Alias for calling [addButton] with `TemplateButton.ofUnionMember4(unionMember4)`. */
        fun addButton(unionMember4: TemplateButton.UnionMember4) = addButton(TemplateButton.ofUnionMember4(unionMember4))

        /** Alias for calling [addButton] with `TemplateButton.ofUnionMember5(unionMember5)`. */
        fun addButton(unionMember5: TemplateButton.UnionMember5) = addButton(TemplateButton.ofUnionMember5(unionMember5))

        /** The version of the template definition format */
        fun definitionVersion(definitionVersion: String?) = definitionVersion(JsonField.ofNullable(definitionVersion))

        /** Alias for calling [Builder.definitionVersion] with `definitionVersion.orElse(null)`. */
        fun definitionVersion(definitionVersion: Optional<String>) = definitionVersion(definitionVersion.getOrNull())

        /**
         * Sets [Builder.definitionVersion] to an arbitrary JSON value.
         *
         * You should usually call [Builder.definitionVersion] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun definitionVersion(definitionVersion: JsonField<String>) =
            apply {
                this.definitionVersion = definitionVersion
            }

        /** Optional template footer with optional variables */
        fun footer(footer: Footer?) = footer(JsonField.ofNullable(footer))

        /** Alias for calling [Builder.footer] with `footer.orElse(null)`. */
        fun footer(footer: Optional<Footer>) = footer(footer.getOrNull())

        /**
         * Sets [Builder.footer] to an arbitrary JSON value.
         *
         * You should usually call [Builder.footer] with a well-typed [Footer] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun footer(footer: JsonField<Footer>) =
            apply {
                this.footer = footer
            }

        /** Alias for calling [footer] with `Footer.ofTemplate(template)`. */
        fun footer(template: TemplateFooter) = footer(Footer.ofTemplate(template))

        /** Alias for calling [footer] with `Footer.ofJsonValue(jsonValue)`. */
        fun footer(jsonValue: JsonValue) = footer(Footer.ofJsonValue(jsonValue))

        /** Optional template header with optional variables */
        fun header(header: Header?) = header(JsonField.ofNullable(header))

        /** Alias for calling [Builder.header] with `header.orElse(null)`. */
        fun header(header: Optional<Header>) = header(header.getOrNull())

        /**
         * Sets [Builder.header] to an arbitrary JSON value.
         *
         * You should usually call [Builder.header] with a well-typed [Header] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun header(header: JsonField<Header>) =
            apply {
                this.header = header
            }

        /** Alias for calling [header] with `Header.ofTemplate(template)`. */
        fun header(template: TemplateHeader) = header(Header.ofTemplate(template))

        /** Alias for calling [header] with `Header.ofJsonValue(jsonValue)`. */
        fun header(jsonValue: JsonValue) = header(Header.ofJsonValue(jsonValue))

        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
            apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

        fun putAdditionalProperty(key: String, value: JsonValue) =
            apply {
                additionalProperties.put(key, value)
            }

        fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
            apply {
                this.additionalProperties.putAll(additionalProperties)
            }

        fun removeAdditionalProperty(key: String) =
            apply {
                additionalProperties.remove(key)
            }

        fun removeAllAdditionalProperties(keys: Set<String>) =
            apply {
                keys.forEach(::removeAdditionalProperty)
            }

        /**
         * Returns an immutable instance of [TemplateDefinition].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         *
         * ```java
         * .body()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): TemplateDefinition =
            TemplateDefinition(
              checkRequired(
                "body", body
              ),
              authenticationConfig,
              (buttons?: JsonMissing.of()).map { it.toImmutable() },
              definitionVersion,
              footer,
              header,
              additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws SentInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): TemplateDefinition =
        apply {
            if (validated) {
              return@apply
            }

            body().validate()
            authenticationConfig().ifPresent { it.validate() }
            buttons().ifPresent { it.forEach { it.validate() } }
            definitionVersion()
            footer().ifPresent { it.validate() }
            header().ifPresent { it.validate() }
            validated = true
        }

    fun isValid(): Boolean =
        try {
            validate()
            true
        } catch (e: SentInvalidDataException) {
            false
        }

    /**
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int = (body.asKnown().getOrNull()?.validity() ?: 0) + (authenticationConfig.asKnown().getOrNull()?.validity() ?: 0) + (buttons.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) + (if (definitionVersion.asKnown().isPresent) 1 else 0) + (footer.asKnown().getOrNull()?.validity() ?: 0) + (header.asKnown().getOrNull()?.validity() ?: 0)

    /** Configuration specific to AUTHENTICATION category templates (optional) */
    @JsonDeserialize(using = AuthenticationConfig.Deserializer::class)
    @JsonSerialize(using = AuthenticationConfig.Serializer::class)
    class AuthenticationConfig private constructor(
        private val authenticationConfig: AuthenticationConfig? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /** Configuration for AUTHENTICATION category templates */
        fun authenticationConfig(): Optional<AuthenticationConfig> = Optional.ofNullable(authenticationConfig)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isAuthenticationConfig(): Boolean = authenticationConfig != null

        fun isJsonValue(): Boolean = jsonValue != null

        /** Configuration for AUTHENTICATION category templates */
        fun asAuthenticationConfig(): AuthenticationConfig = authenticationConfig.getOrThrow("authenticationConfig")

        fun asJsonValue(): JsonValue = jsonValue.getOrThrow("jsonValue")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the SDK
         * gracefully, consider overriding [Visitor.unknown]:
         *
         * ```java
         * import dm.sent.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = authenticationConfig.accept(new AuthenticationConfig.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitAuthenticationConfig(AuthenticationConfig authenticationConfig) {
         *         return Optional.of(authenticationConfig.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws SentInvalidDataException if [Visitor.unknown] is not overridden in
         *   [visitor] and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                authenticationConfig != null -> visitor.visitAuthenticationConfig(authenticationConfig)
                jsonValue != null -> visitor.visitJsonValue(jsonValue)
                else -> visitor.unknown(_json)
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SentInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): AuthenticationConfig =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitAuthenticationConfig(authenticationConfig: AuthenticationConfig) {
                      authenticationConfig.validate()
                    }

                    override fun visitJsonValue(jsonValue: JsonValue) {

                    }
                })
                validated = true
            }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: SentInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            accept(object : Visitor<Int> {
                override fun visitAuthenticationConfig(authenticationConfig: AuthenticationConfig) = authenticationConfig.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is AuthenticationConfig && authenticationConfig == other.authenticationConfig && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(authenticationConfig, jsonValue)

        override fun toString(): String =
            when {
                authenticationConfig != null -> "AuthenticationConfig{authenticationConfig=$authenticationConfig}"
                jsonValue != null -> "AuthenticationConfig{jsonValue=$jsonValue}"
                _json != null -> "AuthenticationConfig{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid AuthenticationConfig")
            }

        companion object {

            /** Configuration for AUTHENTICATION category templates */
            @JvmStatic
            fun ofAuthenticationConfig(authenticationConfig: AuthenticationConfig) = AuthenticationConfig(authenticationConfig = authenticationConfig)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = AuthenticationConfig(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [AuthenticationConfig] to a value of type [T]. */
        interface Visitor<out T> {

            /** Configuration for AUTHENTICATION category templates */
            fun visitAuthenticationConfig(authenticationConfig: AuthenticationConfig): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [AuthenticationConfig] to a value of type [T].
             *
             * An instance of [AuthenticationConfig] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown AuthenticationConfig: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<AuthenticationConfig>(AuthenticationConfig::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): AuthenticationConfig {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<AuthenticationConfig>())
                          ?.let {
                              AuthenticationConfig(authenticationConfig = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              AuthenticationConfig(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> AuthenticationConfig(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<AuthenticationConfig>(AuthenticationConfig::class) {

            override fun serialize(value: AuthenticationConfig, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.authenticationConfig != null -> generator.writeObject(value.authenticationConfig)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid AuthenticationConfig")
              }
            }
        }
    }

    /** Optional template footer with optional variables */
    @JsonDeserialize(using = Footer.Deserializer::class)
    @JsonSerialize(using = Footer.Serializer::class)
    class Footer private constructor(
        private val template: TemplateFooter? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /** Footer section of a message template */
        fun template(): Optional<TemplateFooter> = Optional.ofNullable(template)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isTemplate(): Boolean = template != null

        fun isJsonValue(): Boolean = jsonValue != null

        /** Footer section of a message template */
        fun asTemplate(): TemplateFooter = template.getOrThrow("template")

        fun asJsonValue(): JsonValue = jsonValue.getOrThrow("jsonValue")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the SDK
         * gracefully, consider overriding [Visitor.unknown]:
         *
         * ```java
         * import dm.sent.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = footer.accept(new Footer.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitTemplate(TemplateFooter template) {
         *         return Optional.of(template.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws SentInvalidDataException if [Visitor.unknown] is not overridden in
         *   [visitor] and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                template != null -> visitor.visitTemplate(template)
                jsonValue != null -> visitor.visitJsonValue(jsonValue)
                else -> visitor.unknown(_json)
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SentInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Footer =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitTemplate(template: TemplateFooter) {
                      template.validate()
                    }

                    override fun visitJsonValue(jsonValue: JsonValue) {

                    }
                })
                validated = true
            }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: SentInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            accept(object : Visitor<Int> {
                override fun visitTemplate(template: TemplateFooter) = template.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Footer && template == other.template && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(template, jsonValue)

        override fun toString(): String =
            when {
                template != null -> "Footer{template=$template}"
                jsonValue != null -> "Footer{jsonValue=$jsonValue}"
                _json != null -> "Footer{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Footer")
            }

        companion object {

            /** Footer section of a message template */
            @JvmStatic
            fun ofTemplate(template: TemplateFooter) = Footer(template = template)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Footer(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Footer] to a value of type [T]. */
        interface Visitor<out T> {

            /** Footer section of a message template */
            fun visitTemplate(template: TemplateFooter): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Footer] to a value of type [T].
             *
             * An instance of [Footer] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Footer: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Footer>(Footer::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Footer {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<TemplateFooter>())
                          ?.let {
                              Footer(template = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Footer(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Footer(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Footer>(Footer::class) {

            override fun serialize(value: Footer, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.template != null -> generator.writeObject(value.template)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Footer")
              }
            }
        }
    }

    /** Optional template header with optional variables */
    @JsonDeserialize(using = Header.Deserializer::class)
    @JsonSerialize(using = Header.Serializer::class)
    class Header private constructor(
        private val template: TemplateHeader? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        /** Header section of a message template */
        fun template(): Optional<TemplateHeader> = Optional.ofNullable(template)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isTemplate(): Boolean = template != null

        fun isJsonValue(): Boolean = jsonValue != null

        /** Header section of a message template */
        fun asTemplate(): TemplateHeader = template.getOrThrow("template")

        fun asJsonValue(): JsonValue = jsonValue.getOrThrow("jsonValue")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the SDK
         * gracefully, consider overriding [Visitor.unknown]:
         *
         * ```java
         * import dm.sent.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = header.accept(new Header.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitTemplate(TemplateHeader template) {
         *         return Optional.of(template.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws SentInvalidDataException if [Visitor.unknown] is not overridden in
         *   [visitor] and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                template != null -> visitor.visitTemplate(template)
                jsonValue != null -> visitor.visitJsonValue(jsonValue)
                else -> visitor.unknown(_json)
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SentInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Header =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitTemplate(template: TemplateHeader) {
                      template.validate()
                    }

                    override fun visitJsonValue(jsonValue: JsonValue) {

                    }
                })
                validated = true
            }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: SentInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            accept(object : Visitor<Int> {
                override fun visitTemplate(template: TemplateHeader) = template.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Header && template == other.template && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(template, jsonValue)

        override fun toString(): String =
            when {
                template != null -> "Header{template=$template}"
                jsonValue != null -> "Header{jsonValue=$jsonValue}"
                _json != null -> "Header{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Header")
            }

        companion object {

            /** Header section of a message template */
            @JvmStatic
            fun ofTemplate(template: TemplateHeader) = Header(template = template)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Header(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Header] to a value of type [T]. */
        interface Visitor<out T> {

            /** Header section of a message template */
            fun visitTemplate(template: TemplateHeader): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Header] to a value of type [T].
             *
             * An instance of [Header] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Header: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Header>(Header::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Header {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<TemplateHeader>())
                          ?.let {
                              Header(template = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Header(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Header(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Header>(Header::class) {

            override fun serialize(value: Header, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.template != null -> generator.writeObject(value.template)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Header")
              }
            }
        }
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is TemplateDefinition && body == other.body && authenticationConfig == other.authenticationConfig && buttons == other.buttons && definitionVersion == other.definitionVersion && footer == other.footer && header == other.header && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(body, authenticationConfig, buttons, definitionVersion, footer, header, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "TemplateDefinition{body=$body, authenticationConfig=$authenticationConfig, buttons=$buttons, definitionVersion=$definitionVersion, footer=$footer, header=$header, additionalProperties=$additionalProperties}"
}
