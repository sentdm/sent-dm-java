// File generated from our OpenAPI spec by Stainless.

package dm.sent.models.profiles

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
import dm.sent.core.Enum
import dm.sent.core.ExcludeMissing
import dm.sent.core.JsonField
import dm.sent.core.JsonMissing
import dm.sent.core.JsonValue
import dm.sent.core.allMaxBy
import dm.sent.core.getOrThrow
import dm.sent.errors.SentInvalidDataException
import dm.sent.models.profiles.BrandBusiness
import dm.sent.models.profiles.BrandCompliance
import dm.sent.models.profiles.BrandContact
import dm.sent.models.profiles.BrandWithKyc
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Brand response with nested contact, business, and compliance sections — mirrors the request structure. */
class BrandWithKyc @JsonCreator(mode = JsonCreator.Mode.DISABLED) private constructor(
    private val id: JsonField<String>,
    private val business: JsonField<Business>,
    private val compliance: JsonField<Compliance>,
    private val contact: JsonField<Contact>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val cspId: JsonField<String>,
    private val identityStatus: JsonField<IdentityStatus>,
    private val isInherited: JsonField<Boolean>,
    private val status: JsonField<Status>,
    private val submittedAt: JsonField<OffsetDateTime>,
    private val submittedToTcr: JsonField<Boolean>,
    private val tcrBrandId: JsonField<String>,
    private val universalEin: JsonField<String>,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val additionalProperties: MutableMap<String, JsonValue>,

) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("business") @ExcludeMissing business: JsonField<Business> = JsonMissing.of(),
        @JsonProperty("compliance") @ExcludeMissing compliance: JsonField<Compliance> = JsonMissing.of(),
        @JsonProperty("contact") @ExcludeMissing contact: JsonField<Contact> = JsonMissing.of(),
        @JsonProperty("created_at") @ExcludeMissing createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("csp_id") @ExcludeMissing cspId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("identity_status") @ExcludeMissing identityStatus: JsonField<IdentityStatus> = JsonMissing.of(),
        @JsonProperty("is_inherited") @ExcludeMissing isInherited: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
        @JsonProperty("submitted_at") @ExcludeMissing submittedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("submitted_to_tcr") @ExcludeMissing submittedToTcr: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("tcr_brand_id") @ExcludeMissing tcrBrandId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("universal_ein") @ExcludeMissing universalEin: JsonField<String> = JsonMissing.of(),
        @JsonProperty("updated_at") @ExcludeMissing updatedAt: JsonField<OffsetDateTime> = JsonMissing.of()
    ) : this(
      id,
      business,
      compliance,
      contact,
      createdAt,
      cspId,
      identityStatus,
      isInherited,
      status,
      submittedAt,
      submittedToTcr,
      tcrBrandId,
      universalEin,
      updatedAt,
      mutableMapOf(),
    )

    /**
     * Unique identifier for the brand
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun id(): Optional<String> = id.getOptional("id")

    /**
     * Business details and address information
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun business(): Optional<Business> = business.getOptional("business")

    /**
     * Compliance and TCR-related information
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun compliance(): Optional<Compliance> = compliance.getOptional("compliance")

    /**
     * Contact information for the brand
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun contact(): Optional<Contact> = contact.getOptional("contact")

    /**
     * When the brand was created
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): Optional<OffsetDateTime> = createdAt.getOptional("created_at")

    /**
     * Deprecated and scheduled for removal. Identifies the Campaign Service Provider that
     * registered the brand, which is Sent, so the value is the same for every brand and every
     * account. Nothing on your side can act on it and there is no replacement. Stop reading it.
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    @Deprecated("deprecated")
    fun cspId(): Optional<String> = cspId.getOptional("csp_id")

    /**
     * TCR brand identity verification status
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun identityStatus(): Optional<IdentityStatus> = identityStatus.getOptional("identity_status")

    /**
     * Whether this brand is inherited from the parent organization
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun isInherited(): Optional<Boolean> = isInherited.getOptional("is_inherited")

    /**
     * TCR brand status
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun status(): Optional<Status> = status.getOptional("status")

    /**
     * When the brand was submitted to TCR
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun submittedAt(): Optional<OffsetDateTime> = submittedAt.getOptional("submitted_at")

    /**
     * Whether this brand has been submitted to TCR
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun submittedToTcr(): Optional<Boolean> = submittedToTcr.getOptional("submitted_to_tcr")

    /**
     * TCR brand ID (populated after TCR submission)
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun tcrBrandId(): Optional<String> = tcrBrandId.getOptional("tcr_brand_id")

    /**
     * Universal EIN from TCR
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun universalEin(): Optional<String> = universalEin.getOptional("universal_ein")

    /**
     * When the brand was last updated
     *
     * @throws SentInvalidDataException if the JSON field has an unexpected type (e.g. if the server responded with an unexpected value).
     */
    fun updatedAt(): Optional<OffsetDateTime> = updatedAt.getOptional("updated_at")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id")
    @ExcludeMissing
    fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [business].
     *
     * Unlike [business], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("business")
    @ExcludeMissing
    fun _business(): JsonField<Business> = business

    /**
     * Returns the raw JSON value of [compliance].
     *
     * Unlike [compliance], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("compliance")
    @ExcludeMissing
    fun _compliance(): JsonField<Compliance> = compliance

    /**
     * Returns the raw JSON value of [contact].
     *
     * Unlike [contact], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("contact")
    @ExcludeMissing
    fun _contact(): JsonField<Contact> = contact

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [cspId].
     *
     * Unlike [cspId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @Deprecated("deprecated")
    @JsonProperty("csp_id")
    @ExcludeMissing
    fun _cspId(): JsonField<String> = cspId

    /**
     * Returns the raw JSON value of [identityStatus].
     *
     * Unlike [identityStatus], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("identity_status")
    @ExcludeMissing
    fun _identityStatus(): JsonField<IdentityStatus> = identityStatus

    /**
     * Returns the raw JSON value of [isInherited].
     *
     * Unlike [isInherited], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("is_inherited")
    @ExcludeMissing
    fun _isInherited(): JsonField<Boolean> = isInherited

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status")
    @ExcludeMissing
    fun _status(): JsonField<Status> = status

    /**
     * Returns the raw JSON value of [submittedAt].
     *
     * Unlike [submittedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("submitted_at")
    @ExcludeMissing
    fun _submittedAt(): JsonField<OffsetDateTime> = submittedAt

    /**
     * Returns the raw JSON value of [submittedToTcr].
     *
     * Unlike [submittedToTcr], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("submitted_to_tcr")
    @ExcludeMissing
    fun _submittedToTcr(): JsonField<Boolean> = submittedToTcr

    /**
     * Returns the raw JSON value of [tcrBrandId].
     *
     * Unlike [tcrBrandId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tcr_brand_id")
    @ExcludeMissing
    fun _tcrBrandId(): JsonField<String> = tcrBrandId

    /**
     * Returns the raw JSON value of [universalEin].
     *
     * Unlike [universalEin], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("universal_ein")
    @ExcludeMissing
    fun _universalEin(): JsonField<String> = universalEin

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
      additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> = Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /** Returns a mutable builder for constructing an instance of [BrandWithKyc]. */
        @JvmStatic
        fun builder() = Builder()
    }

    /** A builder for [BrandWithKyc]. */
    class Builder internal constructor() {

        private var id: JsonField<String> = JsonMissing.of()
        private var business: JsonField<Business> = JsonMissing.of()
        private var compliance: JsonField<Compliance> = JsonMissing.of()
        private var contact: JsonField<Contact> = JsonMissing.of()
        private var createdAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var cspId: JsonField<String> = JsonMissing.of()
        private var identityStatus: JsonField<IdentityStatus> = JsonMissing.of()
        private var isInherited: JsonField<Boolean> = JsonMissing.of()
        private var status: JsonField<Status> = JsonMissing.of()
        private var submittedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var submittedToTcr: JsonField<Boolean> = JsonMissing.of()
        private var tcrBrandId: JsonField<String> = JsonMissing.of()
        private var universalEin: JsonField<String> = JsonMissing.of()
        private var updatedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(brandWithKyc: BrandWithKyc) =
            apply {
                id = brandWithKyc.id
                business = brandWithKyc.business
                compliance = brandWithKyc.compliance
                contact = brandWithKyc.contact
                createdAt = brandWithKyc.createdAt
                cspId = brandWithKyc.cspId
                identityStatus = brandWithKyc.identityStatus
                isInherited = brandWithKyc.isInherited
                status = brandWithKyc.status
                submittedAt = brandWithKyc.submittedAt
                submittedToTcr = brandWithKyc.submittedToTcr
                tcrBrandId = brandWithKyc.tcrBrandId
                universalEin = brandWithKyc.universalEin
                updatedAt = brandWithKyc.updatedAt
                additionalProperties = brandWithKyc.additionalProperties.toMutableMap()
            }

        /** Unique identifier for the brand */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun id(id: JsonField<String>) =
            apply {
                this.id = id
            }

        /** Business details and address information */
        fun business(business: Business?) = business(JsonField.ofNullable(business))

        /** Alias for calling [Builder.business] with `business.orElse(null)`. */
        fun business(business: Optional<Business>) = business(business.getOrNull())

        /**
         * Sets [Builder.business] to an arbitrary JSON value.
         *
         * You should usually call [Builder.business] with a well-typed [Business] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun business(business: JsonField<Business>) =
            apply {
                this.business = business
            }

        /** Alias for calling [business] with `Business.ofBrand(brand)`. */
        fun business(brand: BrandBusiness) = business(Business.ofBrand(brand))

        /** Alias for calling [business] with `Business.ofJsonValue(jsonValue)`. */
        fun business(jsonValue: JsonValue) = business(Business.ofJsonValue(jsonValue))

        /** Compliance and TCR-related information */
        fun compliance(compliance: Compliance?) = compliance(JsonField.ofNullable(compliance))

        /** Alias for calling [Builder.compliance] with `compliance.orElse(null)`. */
        fun compliance(compliance: Optional<Compliance>) = compliance(compliance.getOrNull())

        /**
         * Sets [Builder.compliance] to an arbitrary JSON value.
         *
         * You should usually call [Builder.compliance] with a well-typed [Compliance] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun compliance(compliance: JsonField<Compliance>) =
            apply {
                this.compliance = compliance
            }

        /** Alias for calling [compliance] with `Compliance.ofBrand(brand)`. */
        fun compliance(brand: BrandCompliance) = compliance(Compliance.ofBrand(brand))

        /** Alias for calling [compliance] with `Compliance.ofJsonValue(jsonValue)`. */
        fun compliance(jsonValue: JsonValue) = compliance(Compliance.ofJsonValue(jsonValue))

        /** Contact information for the brand */
        fun contact(contact: Contact?) = contact(JsonField.ofNullable(contact))

        /** Alias for calling [Builder.contact] with `contact.orElse(null)`. */
        fun contact(contact: Optional<Contact>) = contact(contact.getOrNull())

        /**
         * Sets [Builder.contact] to an arbitrary JSON value.
         *
         * You should usually call [Builder.contact] with a well-typed [Contact] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun contact(contact: JsonField<Contact>) =
            apply {
                this.contact = contact
            }

        /** Alias for calling [contact] with `Contact.ofBrand(brand)`. */
        fun contact(brand: BrandContact) = contact(Contact.ofBrand(brand))

        /** Alias for calling [contact] with `Contact.ofJsonValue(jsonValue)`. */
        fun contact(jsonValue: JsonValue) = contact(Contact.ofJsonValue(jsonValue))

        /** When the brand was created */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) =
            apply {
                this.createdAt = createdAt
            }

        /**
         * Deprecated and scheduled for removal. Identifies the Campaign Service Provider that
         * registered the brand, which is Sent, so the value is the same for every brand and every
         * account. Nothing on your side can act on it and there is no replacement. Stop reading it.
         */
        @Deprecated("deprecated")
        fun cspId(cspId: String?) = cspId(JsonField.ofNullable(cspId))

        /** Alias for calling [Builder.cspId] with `cspId.orElse(null)`. */
        @Deprecated("deprecated")
        fun cspId(cspId: Optional<String>) = cspId(cspId.getOrNull())

        /**
         * Sets [Builder.cspId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cspId] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        @Deprecated("deprecated")
        fun cspId(cspId: JsonField<String>) =
            apply {
                this.cspId = cspId
            }

        /** TCR brand identity verification status */
        fun identityStatus(identityStatus: IdentityStatus?) = identityStatus(JsonField.ofNullable(identityStatus))

        /** Alias for calling [Builder.identityStatus] with `identityStatus.orElse(null)`. */
        fun identityStatus(identityStatus: Optional<IdentityStatus>) = identityStatus(identityStatus.getOrNull())

        /**
         * Sets [Builder.identityStatus] to an arbitrary JSON value.
         *
         * You should usually call [Builder.identityStatus] with a well-typed [IdentityStatus] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun identityStatus(identityStatus: JsonField<IdentityStatus>) =
            apply {
                this.identityStatus = identityStatus
            }

        /** Whether this brand is inherited from the parent organization */
        fun isInherited(isInherited: Boolean) = isInherited(JsonField.of(isInherited))

        /**
         * Sets [Builder.isInherited] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isInherited] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun isInherited(isInherited: JsonField<Boolean>) =
            apply {
                this.isInherited = isInherited
            }

        /** TCR brand status */
        fun status(status: Status?) = status(JsonField.ofNullable(status))

        /** Alias for calling [Builder.status] with `status.orElse(null)`. */
        fun status(status: Optional<Status>) = status(status.getOrNull())

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [Status] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun status(status: JsonField<Status>) =
            apply {
                this.status = status
            }

        /** When the brand was submitted to TCR */
        fun submittedAt(submittedAt: OffsetDateTime?) = submittedAt(JsonField.ofNullable(submittedAt))

        /** Alias for calling [Builder.submittedAt] with `submittedAt.orElse(null)`. */
        fun submittedAt(submittedAt: Optional<OffsetDateTime>) = submittedAt(submittedAt.getOrNull())

        /**
         * Sets [Builder.submittedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.submittedAt] with a well-typed [OffsetDateTime] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun submittedAt(submittedAt: JsonField<OffsetDateTime>) =
            apply {
                this.submittedAt = submittedAt
            }

        /** Whether this brand has been submitted to TCR */
        fun submittedToTcr(submittedToTcr: Boolean) = submittedToTcr(JsonField.of(submittedToTcr))

        /**
         * Sets [Builder.submittedToTcr] to an arbitrary JSON value.
         *
         * You should usually call [Builder.submittedToTcr] with a well-typed [Boolean] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun submittedToTcr(submittedToTcr: JsonField<Boolean>) =
            apply {
                this.submittedToTcr = submittedToTcr
            }

        /** TCR brand ID (populated after TCR submission) */
        fun tcrBrandId(tcrBrandId: String?) = tcrBrandId(JsonField.ofNullable(tcrBrandId))

        /** Alias for calling [Builder.tcrBrandId] with `tcrBrandId.orElse(null)`. */
        fun tcrBrandId(tcrBrandId: Optional<String>) = tcrBrandId(tcrBrandId.getOrNull())

        /**
         * Sets [Builder.tcrBrandId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tcrBrandId] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun tcrBrandId(tcrBrandId: JsonField<String>) =
            apply {
                this.tcrBrandId = tcrBrandId
            }

        /** Universal EIN from TCR */
        fun universalEin(universalEin: String?) = universalEin(JsonField.ofNullable(universalEin))

        /** Alias for calling [Builder.universalEin] with `universalEin.orElse(null)`. */
        fun universalEin(universalEin: Optional<String>) = universalEin(universalEin.getOrNull())

        /**
         * Sets [Builder.universalEin] to an arbitrary JSON value.
         *
         * You should usually call [Builder.universalEin] with a well-typed [String] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun universalEin(universalEin: JsonField<String>) =
            apply {
                this.universalEin = universalEin
            }

        /** When the brand was last updated */
        fun updatedAt(updatedAt: OffsetDateTime?) = updatedAt(JsonField.ofNullable(updatedAt))

        /** Alias for calling [Builder.updatedAt] with `updatedAt.orElse(null)`. */
        fun updatedAt(updatedAt: Optional<OffsetDateTime>) = updatedAt(updatedAt.getOrNull())

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) =
            apply {
                this.updatedAt = updatedAt
            }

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
         * Returns an immutable instance of [BrandWithKyc].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): BrandWithKyc =
            BrandWithKyc(
              id,
              business,
              compliance,
              contact,
              createdAt,
              cspId,
              identityStatus,
              isInherited,
              status,
              submittedAt,
              submittedToTcr,
              tcrBrandId,
              universalEin,
              updatedAt,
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
    fun validate(): BrandWithKyc =
        apply {
            if (validated) {
              return@apply
            }

            id()
            business().ifPresent { it.validate() }
            compliance().ifPresent { it.validate() }
            contact().ifPresent { it.validate() }
            createdAt()
            cspId()
            identityStatus().ifPresent { it.validate() }
            isInherited()
            status().ifPresent { it.validate() }
            submittedAt()
            submittedToTcr()
            tcrBrandId()
            universalEin()
            updatedAt()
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
    internal fun validity(): Int = (if (id.asKnown().isPresent) 1 else 0) + (business.asKnown().getOrNull()?.validity() ?: 0) + (compliance.asKnown().getOrNull()?.validity() ?: 0) + (contact.asKnown().getOrNull()?.validity() ?: 0) + (if (createdAt.asKnown().isPresent) 1 else 0) + (if (cspId.asKnown().isPresent) 1 else 0) + (identityStatus.asKnown().getOrNull()?.validity() ?: 0) + (if (isInherited.asKnown().isPresent) 1 else 0) + (status.asKnown().getOrNull()?.validity() ?: 0) + (if (submittedAt.asKnown().isPresent) 1 else 0) + (if (submittedToTcr.asKnown().isPresent) 1 else 0) + (if (tcrBrandId.asKnown().isPresent) 1 else 0) + (if (universalEin.asKnown().isPresent) 1 else 0) + (if (updatedAt.asKnown().isPresent) 1 else 0)

    /** Business details and address information */
    @JsonDeserialize(using = Business.Deserializer::class)
    @JsonSerialize(using = Business.Serializer::class)
    class Business private constructor(
        private val brand: BrandBusiness? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        fun brand(): Optional<BrandBusiness> = Optional.ofNullable(brand)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isBrand(): Boolean = brand != null

        fun isJsonValue(): Boolean = jsonValue != null

        fun asBrand(): BrandBusiness = brand.getOrThrow("brand")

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
         * Optional<String> result = business.accept(new Business.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitBrand(BrandBusiness brand) {
         *         return Optional.of(brand.toString());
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
                brand != null -> visitor.visitBrand(brand)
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
        fun validate(): Business =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitBrand(brand: BrandBusiness) {
                      brand.validate()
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
                override fun visitBrand(brand: BrandBusiness) = brand.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Business && brand == other.brand && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(brand, jsonValue)

        override fun toString(): String =
            when {
                brand != null -> "Business{brand=$brand}"
                jsonValue != null -> "Business{jsonValue=$jsonValue}"
                _json != null -> "Business{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Business")
            }

        companion object {

            @JvmStatic
            fun ofBrand(brand: BrandBusiness) = Business(brand = brand)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Business(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Business] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitBrand(brand: BrandBusiness): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Business] to a value of type [T].
             *
             * An instance of [Business] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Business: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Business>(Business::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Business {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<BrandBusiness>())
                          ?.let {
                              Business(brand = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Business(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Business(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Business>(Business::class) {

            override fun serialize(value: Business, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.brand != null -> generator.writeObject(value.brand)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Business")
              }
            }
        }
    }

    /** Compliance and TCR-related information */
    @JsonDeserialize(using = Compliance.Deserializer::class)
    @JsonSerialize(using = Compliance.Serializer::class)
    class Compliance private constructor(
        private val brand: BrandCompliance? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        fun brand(): Optional<BrandCompliance> = Optional.ofNullable(brand)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isBrand(): Boolean = brand != null

        fun isJsonValue(): Boolean = jsonValue != null

        fun asBrand(): BrandCompliance = brand.getOrThrow("brand")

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
         * Optional<String> result = compliance.accept(new Compliance.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitBrand(BrandCompliance brand) {
         *         return Optional.of(brand.toString());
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
                brand != null -> visitor.visitBrand(brand)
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
        fun validate(): Compliance =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitBrand(brand: BrandCompliance) {
                      brand.validate()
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
                override fun visitBrand(brand: BrandCompliance) = brand.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Compliance && brand == other.brand && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(brand, jsonValue)

        override fun toString(): String =
            when {
                brand != null -> "Compliance{brand=$brand}"
                jsonValue != null -> "Compliance{jsonValue=$jsonValue}"
                _json != null -> "Compliance{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Compliance")
            }

        companion object {

            @JvmStatic
            fun ofBrand(brand: BrandCompliance) = Compliance(brand = brand)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Compliance(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Compliance] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitBrand(brand: BrandCompliance): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Compliance] to a value of type [T].
             *
             * An instance of [Compliance] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Compliance: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Compliance>(Compliance::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Compliance {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<BrandCompliance>())
                          ?.let {
                              Compliance(brand = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Compliance(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Compliance(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Compliance>(Compliance::class) {

            override fun serialize(value: Compliance, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.brand != null -> generator.writeObject(value.brand)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Compliance")
              }
            }
        }
    }

    /** Contact information for the brand */
    @JsonDeserialize(using = Contact.Deserializer::class)
    @JsonSerialize(using = Contact.Serializer::class)
    class Contact private constructor(
        private val brand: BrandContact? = null,
        private val jsonValue: JsonValue? = null,
        private val _json: JsonValue? = null,

    ) {

        fun brand(): Optional<BrandContact> = Optional.ofNullable(brand)

        fun jsonValue(): Optional<JsonValue> = Optional.ofNullable(jsonValue)

        fun isBrand(): Boolean = brand != null

        fun isJsonValue(): Boolean = jsonValue != null

        fun asBrand(): BrandContact = brand.getOrThrow("brand")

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
         * Optional<String> result = contact.accept(new Contact.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitBrand(BrandContact brand) {
         *         return Optional.of(brand.toString());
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
                brand != null -> visitor.visitBrand(brand)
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
        fun validate(): Contact =
            apply {
                if (validated) {
                  return@apply
                }

                accept(object : Visitor<Unit> {
                    override fun visitBrand(brand: BrandContact) {
                      brand.validate()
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
                override fun visitBrand(brand: BrandContact) = brand.validity()

                override fun visitJsonValue(jsonValue: JsonValue) = 1

                override fun unknown(json: JsonValue?) = 0
            })

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Contact && brand == other.brand && jsonValue == other.jsonValue
        }

        override fun hashCode(): Int = Objects.hash(brand, jsonValue)

        override fun toString(): String =
            when {
                brand != null -> "Contact{brand=$brand}"
                jsonValue != null -> "Contact{jsonValue=$jsonValue}"
                _json != null -> "Contact{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Contact")
            }

        companion object {

            @JvmStatic
            fun ofBrand(brand: BrandContact) = Contact(brand = brand)

            @JvmStatic
            fun ofJsonValue(jsonValue: JsonValue) = Contact(jsonValue = jsonValue)
        }

        /** An interface that defines how to map each variant of [Contact] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitBrand(brand: BrandContact): T

            fun visitJsonValue(jsonValue: JsonValue): T

            /**
             * Maps an unknown variant of [Contact] to a value of type [T].
             *
             * An instance of [Contact] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version than the
             * API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws SentInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
              throw SentInvalidDataException("Unknown Contact: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Contact>(Contact::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Contact {
              val json = JsonValue.fromJsonNode(node)

              val bestMatches = sequenceOf(
                      tryDeserialize(node, jacksonTypeRef<BrandContact>())
                          ?.let {
                              Contact(brand = it, _json = json)
                          },
                      tryDeserialize(node, jacksonTypeRef<JsonValue>())
                          ?.let {
                              Contact(jsonValue = it, _json = json)
                          }
                  )
                  .filterNotNull()
                  .allMaxBy { it.validity() }
                  .toList()
              return when (bestMatches.size) {
                  // This can happen if what we're deserializing is completely incompatible with all the possible variants.
                  0 -> Contact(_json = json)
                  1 -> bestMatches.single()
                  // If there's more than one match with the highest validity, then use the first completely valid match, or simply the first match if none are completely valid.
                  else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
              }
            }
        }

        internal class Serializer : BaseSerializer<Contact>(Contact::class) {

            override fun serialize(value: Contact, generator: JsonGenerator, provider: SerializerProvider) {
              when {
                  value.brand != null -> generator.writeObject(value.brand)
                  value.jsonValue != null -> generator.writeObject(value.jsonValue)
                  value._json != null -> generator.writeObject(value._json)
                  else -> throw IllegalStateException("Invalid Contact")
              }
            }
        }
    }

    /** TCR brand identity verification status */
    class IdentityStatus @JsonCreator private constructor(
        private val value: JsonField<String>,

    ) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't match any known
         * member, and you want to know that value. For example, if the SDK is on an older version than the
         * API, then the API may respond with new members that the SDK is unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue
        fun _value(): JsonField<String> = value

        companion object {

            @JvmField val SELF_DECLARED = of("SELF_DECLARED")

            @JvmField val UNVERIFIED = of("UNVERIFIED")

            @JvmField val VERIFIED = of("VERIFIED")

            @JvmField val VETTED_VERIFIED = of("VETTED_VERIFIED")

            @JvmStatic fun of(value: String) = IdentityStatus(JsonField.of(value))
        }

        /** An enum containing [IdentityStatus]'s known values. */
        enum class Known {
            SELF_DECLARED,
            UNVERIFIED,
            VERIFIED,
            VETTED_VERIFIED,
        }

        /**
         * An enum containing [IdentityStatus]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [IdentityStatus] can contain an unknown value in a couple of cases:
         *
         * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
         *   an older version than the API, then the API may respond with new members that the SDK is unaware
         *   of.
         *
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            SELF_DECLARED,
            UNVERIFIED,
            VERIFIED,
            VETTED_VERIFIED,
            /** An enum member indicating that [IdentityStatus] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN] if the
         * class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want to throw
         * for the unknown case.
         */
        fun value(): Value =
            when (this) {
                SELF_DECLARED -> Value.SELF_DECLARED
                UNVERIFIED -> Value.UNVERIFIED
                VERIFIED -> Value.VERIFIED
                VETTED_VERIFIED -> Value.VETTED_VERIFIED
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't want to throw
         * for the unknown case.
         *
         * @throws SentInvalidDataException if this class instance's value is a not a known member.
         */
        fun known(): Known =
            when (this) {
                SELF_DECLARED -> Known.SELF_DECLARED
                UNVERIFIED -> Known.UNVERIFIED
                VERIFIED -> Known.VERIFIED
                VETTED_VERIFIED -> Known.VETTED_VERIFIED
                else -> throw SentInvalidDataException("Unknown IdentityStatus: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging and generally
         * doesn't throw.
         *
         * @throws SentInvalidDataException if this class instance's value does not have the expected
         *   primitive type.
         */
        fun asString(): String = _value().asString().orElseThrow { SentInvalidDataException("Value is not a String") }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SentInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): IdentityStatus =
            apply {
                if (validated) {
                  return@apply
                }

                known()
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
        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is IdentityStatus && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** TCR brand status */
    class Status @JsonCreator private constructor(
        private val value: JsonField<String>,

    ) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't match any known
         * member, and you want to know that value. For example, if the SDK is on an older version than the
         * API, then the API may respond with new members that the SDK is unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue
        fun _value(): JsonField<String> = value

        companion object {

            @JvmField val ACTIVE = of("ACTIVE")

            @JvmField val INACTIVE = of("INACTIVE")

            @JvmField val SUSPENDED = of("SUSPENDED")

            @JvmStatic fun of(value: String) = Status(JsonField.of(value))
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            ACTIVE,
            INACTIVE,
            SUSPENDED,
        }

        /**
         * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Status] can contain an unknown value in a couple of cases:
         *
         * - It was deserialized from data that doesn't match any known member. For example, if the SDK is on
         *   an older version than the API, then the API may respond with new members that the SDK is unaware
         *   of.
         *
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            ACTIVE,
            INACTIVE,
            SUSPENDED,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN] if the
         * class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want to throw
         * for the unknown case.
         */
        fun value(): Value =
            when (this) {
                ACTIVE -> Value.ACTIVE
                INACTIVE -> Value.INACTIVE
                SUSPENDED -> Value.SUSPENDED
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't want to throw
         * for the unknown case.
         *
         * @throws SentInvalidDataException if this class instance's value is a not a known member.
         */
        fun known(): Known =
            when (this) {
                ACTIVE -> Known.ACTIVE
                INACTIVE -> Known.INACTIVE
                SUSPENDED -> Known.SUSPENDED
                else -> throw SentInvalidDataException("Unknown Status: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging and generally
         * doesn't throw.
         *
         * @throws SentInvalidDataException if this class instance's value does not have the expected
         *   primitive type.
         */
        fun asString(): String = _value().asString().orElseThrow { SentInvalidDataException("Value is not a String") }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SentInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Status =
            apply {
                if (validated) {
                  return@apply
                }

                known()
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
        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
          if (this === other) {
              return true
          }

          return other is Status && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
      if (this === other) {
          return true
      }

      return other is BrandWithKyc && id == other.id && business == other.business && compliance == other.compliance && contact == other.contact && createdAt == other.createdAt && cspId == other.cspId && identityStatus == other.identityStatus && isInherited == other.isInherited && status == other.status && submittedAt == other.submittedAt && submittedToTcr == other.submittedToTcr && tcrBrandId == other.tcrBrandId && universalEin == other.universalEin && updatedAt == other.updatedAt && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(id, business, compliance, contact, createdAt, cspId, identityStatus, isInherited, status, submittedAt, submittedToTcr, tcrBrandId, universalEin, updatedAt, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "BrandWithKyc{id=$id, business=$business, compliance=$compliance, contact=$contact, createdAt=$createdAt, cspId=$cspId, identityStatus=$identityStatus, isInherited=$isInherited, status=$status, submittedAt=$submittedAt, submittedToTcr=$submittedToTcr, tcrBrandId=$tcrBrandId, universalEin=$universalEin, updatedAt=$updatedAt, additionalProperties=$additionalProperties}"
}
