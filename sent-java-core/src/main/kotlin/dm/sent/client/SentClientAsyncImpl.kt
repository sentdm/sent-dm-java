// File generated from our OpenAPI spec by Stainless.

package dm.sent.client

import dm.sent.core.ClientOptions
import dm.sent.core.getPackageVersion
import dm.sent.services.async.ChannelServiceAsync
import dm.sent.services.async.ChannelServiceAsyncImpl
import dm.sent.services.async.ComplianceServiceAsync
import dm.sent.services.async.ComplianceServiceAsyncImpl
import dm.sent.services.async.ContactServiceAsync
import dm.sent.services.async.ContactServiceAsyncImpl
import dm.sent.services.async.ConversationServiceAsync
import dm.sent.services.async.ConversationServiceAsyncImpl
import dm.sent.services.async.MeServiceAsync
import dm.sent.services.async.MeServiceAsyncImpl
import dm.sent.services.async.MessageServiceAsync
import dm.sent.services.async.MessageServiceAsyncImpl
import dm.sent.services.async.NumberServiceAsync
import dm.sent.services.async.NumberServiceAsyncImpl
import dm.sent.services.async.ProfileServiceAsync
import dm.sent.services.async.ProfileServiceAsyncImpl
import dm.sent.services.async.SenderProfileServiceAsync
import dm.sent.services.async.SenderProfileServiceAsyncImpl
import dm.sent.services.async.TemplateServiceAsync
import dm.sent.services.async.TemplateServiceAsyncImpl
import dm.sent.services.async.UserServiceAsync
import dm.sent.services.async.UserServiceAsyncImpl
import dm.sent.services.async.VoiceServiceAsync
import dm.sent.services.async.VoiceServiceAsyncImpl
import dm.sent.services.async.WebhookServiceAsync
import dm.sent.services.async.WebhookServiceAsyncImpl
import java.util.function.Consumer

class SentClientAsyncImpl(private val clientOptions: ClientOptions) : SentClientAsync {

    private val clientOptionsWithUserAgent =
        if (clientOptions.headers.names().contains("User-Agent")) clientOptions
        else
            clientOptions
                .toBuilder()
                .putHeader("User-Agent", "${javaClass.simpleName}/Java ${getPackageVersion()}")
                .build()

    // Pass the original clientOptions so that this client sets its own User-Agent.
    private val sync: SentClient by lazy { SentClientImpl(clientOptions) }

    private val withRawResponse: SentClientAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val webhooks: WebhookServiceAsync by lazy {
        WebhookServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val users: UserServiceAsync by lazy { UserServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val templates: TemplateServiceAsync by lazy {
        TemplateServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val profiles: ProfileServiceAsync by lazy {
        ProfileServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val senderProfiles: SenderProfileServiceAsync by lazy {
        SenderProfileServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val numbers: NumberServiceAsync by lazy {
        NumberServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val messages: MessageServiceAsync by lazy {
        MessageServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val contacts: ContactServiceAsync by lazy {
        ContactServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val conversations: ConversationServiceAsync by lazy {
        ConversationServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val voice: VoiceServiceAsync by lazy {
        VoiceServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val channels: ChannelServiceAsync by lazy {
        ChannelServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val compliance: ComplianceServiceAsync by lazy {
        ComplianceServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val me: MeServiceAsync by lazy { MeServiceAsyncImpl(clientOptionsWithUserAgent) }

    override fun sync(): SentClient = sync

    override fun withRawResponse(): SentClientAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): SentClientAsync =
        SentClientAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /**
     * Delivery reports and inbound messages, pushed to you.
     *
     * Subscribe an endpoint to the event types you care about — `GET /v3/webhooks/event-types`
     * lists them — and we POST each one as it happens, retrying on failure. Polling `GET
     * /v3/messages/{id}` works and does not scale.
     *
     * **Verify the signature.** Every delivery is signed with your endpoint's secret; an unverified
     * endpoint is one anybody can post to. `rotate-secret` replaces it, `test` sends a specimen
     * event, and `GET /v3/webhooks/{id}/events` shows what we tried to deliver and what your
     * endpoint answered — which is the first place to look when something appears to be missing.
     */
    override fun webhooks(): WebhookServiceAsync = webhooks

    /**
     * The people who can sign in to your organization, and what each may do.
     *
     * Users are dashboard access and nothing else — they do not send, and removing one does not
     * affect traffic. An API key is not a user: it belongs to the organization or to a sender
     * profile, so revoking a person's access leaves your integration running.
     */
    override fun users(): UserServiceAsync = users

    /**
     * Reusable message bodies with named variables.
     *
     * A template is substituted at send time from the values you pass, so the copy lives here
     * rather than in your application. WhatsApp templates additionally need Meta's approval before
     * they can be sent, and a template's channel status reports where that stands — an approved SMS
     * template and an unapproved WhatsApp one are the same template in two states.
     */
    override fun templates(): TemplateServiceAsync = templates

    /**
     * **Deprecated — use Sender Profiles.**
     *
     * The original profile resource, kept because it has live callers. It still works, and its
     * replacement is `/v3/sender-profiles`, which takes the identity and the campaign in one call
     * instead of across three.
     *
     * New integrations should not start here.
     */
    override fun profiles(): ProfileServiceAsync = profiles

    /**
     * Your customers, each sending as itself.
     *
     * A sender profile is a tenant of yours: it has its own API key, its own balance, and can have
     * its own identity and senders — so your customers send under their own brand and never see
     * Sent. Depth is one; a profile cannot create profiles.
     *
     * **Everything is inherited unless the profile owns it.** `{ "name": "…" }` alone gives you a
     * usable profile immediately, running on your identity, your inbox and your billing. Supply a
     * capability's fields and the profile owns that one instead.
     *
     * **A sender is the exception.** A brand and a campaign can be inherited; a number cannot. A
     * profile either has a sender of its own or reaches only the countries Sent runs a shared route
     * for, and the US is not one of them.
     *
     * To act for a profile on any other resource, send `x-profile-id` with your organization key
     * rather than looking for a parallel set of endpoints.
     */
    override fun senderProfiles(): SenderProfileServiceAsync = senderProfiles

    /**
     * What a phone number actually is, before you send to it.
     *
     * A lookup returns the number's country, line type and carrier, which is what decides whether
     * it is reachable on a channel and what it costs. Worth doing on import rather than on send: a
     * landline in a contact list is a message that can never be delivered.
     */
    override fun numbers(): NumberServiceAsync = numbers

    /**
     * Send a message and follow what happened to it.
     *
     * One endpoint sends on any channel: pass `channel: "sent"` and we pick between SMS, WhatsApp
     * and RCS per recipient using your routing rules, or name a channel to pin it. A send is
     * accepted asynchronously — `POST /v3/messages` returns an id, and delivery is reported through
     * `GET /v3/messages/{id}`, its activities, or a webhook.
     *
     * **A message needs a sender.** What you can send, where, and at what cost is decided by the
     * markets under **Channels**. A `202` can be followed by a routing failure if there is no
     * sender for the destination. Check the individual message status.
     *
     * **A message can be resent.** `POST /v3/messages/{id}/resend` sends a finished message —
     * typically one BLOCKED for insufficient balance — again, as a new message with its own id. It
     * is a new send, not a free retry: every policy runs again, the new message is billed, and its
     * status webhooks fire for its own id. A FILTERED message is never resendable.
     *
     * **A scheduled message can be called off.** `POST /v3/messages/{id}/cancel` cancels a send you
     * scheduled with `scheduled_at`, as long as it has not been released yet. Cancelling is free,
     * fires `message.cancelled`, and is final — a cancelled message cannot be resent.
     */
    override fun messages(): MessageServiceAsync = messages

    /**
     * The people you message, and their channel identities.
     *
     * A contact holds one identity per channel — a phone number, a WhatsApp number — so routing can
     * choose between them for the same person. Opt-out is recorded against the contact and honoured
     * on every send, whichever channel it came through.
     *
     * `GET /v3/contacts/{id}/message-summary` is the per-contact view of what you have sent and
     * what happened to it.
     */
    override fun contacts(): ContactServiceAsync = contacts

    /**
     * Inbound and outbound messages, grouped by the person they are with.
     *
     * A conversation is the thread for one contact across every channel — a reply by SMS and one by
     * WhatsApp belong to the same conversation, because they are the same person talking to you.
     *
     * Read-only. Sending is **Messages**; a reply arrives here and through your webhooks.
     */
    override fun conversations(): ConversationServiceAsync = conversations

    override fun voice(): VoiceServiceAsync = voice

    /**
     * The senders you send from, one per channel.
     *
     * **SMS is a list of markets**, each keyed by `(country, number_type)` — a customer can hold
     * `us/10dlc` and `gb/alphanumeric` at once, so a market is addressed by the pair rather than by
     * country alone. **WhatsApp and RCS are single**: a customer has one business account and one
     * agent. **Voice is per number**: each number you hold can carry phone calls on its own (`POST
     * /v3/channels/voice`), each with the callback URL Sent asks what to do with its calls, one of
     * them is the default line for calls placed from your app, and voice tokens are minted with
     * `POST /v3/voice/tokens`. Read your voice numbers with `GET /v3/channels/voice` and change one
     * with `PATCH /v3/channels/voice/{number}`.
     *
     * ## Compliance lives on the market
     *
     * Adding a market records everything that market registers with, in its `compliance` object.
     * Only **US `TEN_DLC`** registers with a regime — The Campaign Registry — and it is the only
     * market whose compliance carries `brand` and `campaign`. Everywhere else compliance is
     * documents, and many markets ask for none at all.
     *
     * `GET` and `PATCH` on a market return and accept the same shape, so what comes back can be
     * sent back: an omitted key is left alone, and a key reported in `requirements` is the path
     * into the body that clears it.
     *
     * Call `GET /v3/compliance/requirements` first — it answers what a market demands before you
     * hold it, with a body you can fill in and post.
     */
    override fun channels(): ChannelServiceAsync = channels

    /**
     * What a market demands, before you have it.
     *
     * Requirements vary enormously and change without notice. US `TEN_DLC` registers a brand and a
     * campaign with The Campaign Registry and asks a substantial set of questions; an alphanumeric
     * sender pre-registers with documents in one country and needs nothing in another.
     *
     * This is the authoritative answer for whichever market you ask about, and it is generated from
     * the same declaration that validates the calls themselves — so it cannot drift from what is
     * actually enforced. The response includes the request body to send, with every key that market
     * wants already present and blank.
     *
     * What you supplied, as opposed to what is asked of you, is reported on the market under
     * **Channels**.
     */
    override fun compliance(): ComplianceServiceAsync = compliance

    /**
     * Who the current key is.
     *
     * `GET /v3/me` answers with the account the key authenticates as, which is the quickest way to
     * tell a live key from a test one, an organization key from a sender profile's, and to confirm
     * `x-profile-id` resolved to the profile you meant.
     */
    override fun me(): MeServiceAsync = me

    override fun close() = clientOptions.close()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        SentClientAsync.WithRawResponse {

        private val webhooks: WebhookServiceAsync.WithRawResponse by lazy {
            WebhookServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val users: UserServiceAsync.WithRawResponse by lazy {
            UserServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val templates: TemplateServiceAsync.WithRawResponse by lazy {
            TemplateServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val profiles: ProfileServiceAsync.WithRawResponse by lazy {
            ProfileServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val senderProfiles: SenderProfileServiceAsync.WithRawResponse by lazy {
            SenderProfileServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val numbers: NumberServiceAsync.WithRawResponse by lazy {
            NumberServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val messages: MessageServiceAsync.WithRawResponse by lazy {
            MessageServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val contacts: ContactServiceAsync.WithRawResponse by lazy {
            ContactServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val conversations: ConversationServiceAsync.WithRawResponse by lazy {
            ConversationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val voice: VoiceServiceAsync.WithRawResponse by lazy {
            VoiceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val channels: ChannelServiceAsync.WithRawResponse by lazy {
            ChannelServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val compliance: ComplianceServiceAsync.WithRawResponse by lazy {
            ComplianceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val me: MeServiceAsync.WithRawResponse by lazy {
            MeServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SentClientAsync.WithRawResponse =
            SentClientAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /**
         * Delivery reports and inbound messages, pushed to you.
         *
         * Subscribe an endpoint to the event types you care about — `GET /v3/webhooks/event-types`
         * lists them — and we POST each one as it happens, retrying on failure. Polling `GET
         * /v3/messages/{id}` works and does not scale.
         *
         * **Verify the signature.** Every delivery is signed with your endpoint's secret; an
         * unverified endpoint is one anybody can post to. `rotate-secret` replaces it, `test` sends
         * a specimen event, and `GET /v3/webhooks/{id}/events` shows what we tried to deliver and
         * what your endpoint answered — which is the first place to look when something appears to
         * be missing.
         */
        override fun webhooks(): WebhookServiceAsync.WithRawResponse = webhooks

        /**
         * The people who can sign in to your organization, and what each may do.
         *
         * Users are dashboard access and nothing else — they do not send, and removing one does not
         * affect traffic. An API key is not a user: it belongs to the organization or to a sender
         * profile, so revoking a person's access leaves your integration running.
         */
        override fun users(): UserServiceAsync.WithRawResponse = users

        /**
         * Reusable message bodies with named variables.
         *
         * A template is substituted at send time from the values you pass, so the copy lives here
         * rather than in your application. WhatsApp templates additionally need Meta's approval
         * before they can be sent, and a template's channel status reports where that stands — an
         * approved SMS template and an unapproved WhatsApp one are the same template in two states.
         */
        override fun templates(): TemplateServiceAsync.WithRawResponse = templates

        /**
         * **Deprecated — use Sender Profiles.**
         *
         * The original profile resource, kept because it has live callers. It still works, and its
         * replacement is `/v3/sender-profiles`, which takes the identity and the campaign in one
         * call instead of across three.
         *
         * New integrations should not start here.
         */
        override fun profiles(): ProfileServiceAsync.WithRawResponse = profiles

        /**
         * Your customers, each sending as itself.
         *
         * A sender profile is a tenant of yours: it has its own API key, its own balance, and can
         * have its own identity and senders — so your customers send under their own brand and
         * never see Sent. Depth is one; a profile cannot create profiles.
         *
         * **Everything is inherited unless the profile owns it.** `{ "name": "…" }` alone gives you
         * a usable profile immediately, running on your identity, your inbox and your billing.
         * Supply a capability's fields and the profile owns that one instead.
         *
         * **A sender is the exception.** A brand and a campaign can be inherited; a number cannot.
         * A profile either has a sender of its own or reaches only the countries Sent runs a shared
         * route for, and the US is not one of them.
         *
         * To act for a profile on any other resource, send `x-profile-id` with your organization
         * key rather than looking for a parallel set of endpoints.
         */
        override fun senderProfiles(): SenderProfileServiceAsync.WithRawResponse = senderProfiles

        /**
         * What a phone number actually is, before you send to it.
         *
         * A lookup returns the number's country, line type and carrier, which is what decides
         * whether it is reachable on a channel and what it costs. Worth doing on import rather than
         * on send: a landline in a contact list is a message that can never be delivered.
         */
        override fun numbers(): NumberServiceAsync.WithRawResponse = numbers

        /**
         * Send a message and follow what happened to it.
         *
         * One endpoint sends on any channel: pass `channel: "sent"` and we pick between SMS,
         * WhatsApp and RCS per recipient using your routing rules, or name a channel to pin it. A
         * send is accepted asynchronously — `POST /v3/messages` returns an id, and delivery is
         * reported through `GET /v3/messages/{id}`, its activities, or a webhook.
         *
         * **A message needs a sender.** What you can send, where, and at what cost is decided by
         * the markets under **Channels**. A `202` can be followed by a routing failure if there is
         * no sender for the destination. Check the individual message status.
         *
         * **A message can be resent.** `POST /v3/messages/{id}/resend` sends a finished message —
         * typically one BLOCKED for insufficient balance — again, as a new message with its own id.
         * It is a new send, not a free retry: every policy runs again, the new message is billed,
         * and its status webhooks fire for its own id. A FILTERED message is never resendable.
         *
         * **A scheduled message can be called off.** `POST /v3/messages/{id}/cancel` cancels a send
         * you scheduled with `scheduled_at`, as long as it has not been released yet. Cancelling is
         * free, fires `message.cancelled`, and is final — a cancelled message cannot be resent.
         */
        override fun messages(): MessageServiceAsync.WithRawResponse = messages

        /**
         * The people you message, and their channel identities.
         *
         * A contact holds one identity per channel — a phone number, a WhatsApp number — so routing
         * can choose between them for the same person. Opt-out is recorded against the contact and
         * honoured on every send, whichever channel it came through.
         *
         * `GET /v3/contacts/{id}/message-summary` is the per-contact view of what you have sent and
         * what happened to it.
         */
        override fun contacts(): ContactServiceAsync.WithRawResponse = contacts

        /**
         * Inbound and outbound messages, grouped by the person they are with.
         *
         * A conversation is the thread for one contact across every channel — a reply by SMS and
         * one by WhatsApp belong to the same conversation, because they are the same person talking
         * to you.
         *
         * Read-only. Sending is **Messages**; a reply arrives here and through your webhooks.
         */
        override fun conversations(): ConversationServiceAsync.WithRawResponse = conversations

        override fun voice(): VoiceServiceAsync.WithRawResponse = voice

        /**
         * The senders you send from, one per channel.
         *
         * **SMS is a list of markets**, each keyed by `(country, number_type)` — a customer can
         * hold `us/10dlc` and `gb/alphanumeric` at once, so a market is addressed by the pair
         * rather than by country alone. **WhatsApp and RCS are single**: a customer has one
         * business account and one agent. **Voice is per number**: each number you hold can carry
         * phone calls on its own (`POST /v3/channels/voice`), each with the callback URL Sent asks
         * what to do with its calls, one of them is the default line for calls placed from your
         * app, and voice tokens are minted with `POST /v3/voice/tokens`. Read your voice numbers
         * with `GET /v3/channels/voice` and change one with `PATCH /v3/channels/voice/{number}`.
         *
         * ## Compliance lives on the market
         *
         * Adding a market records everything that market registers with, in its `compliance`
         * object. Only **US `TEN_DLC`** registers with a regime — The Campaign Registry — and it is
         * the only market whose compliance carries `brand` and `campaign`. Everywhere else
         * compliance is documents, and many markets ask for none at all.
         *
         * `GET` and `PATCH` on a market return and accept the same shape, so what comes back can be
         * sent back: an omitted key is left alone, and a key reported in `requirements` is the path
         * into the body that clears it.
         *
         * Call `GET /v3/compliance/requirements` first — it answers what a market demands before
         * you hold it, with a body you can fill in and post.
         */
        override fun channels(): ChannelServiceAsync.WithRawResponse = channels

        /**
         * What a market demands, before you have it.
         *
         * Requirements vary enormously and change without notice. US `TEN_DLC` registers a brand
         * and a campaign with The Campaign Registry and asks a substantial set of questions; an
         * alphanumeric sender pre-registers with documents in one country and needs nothing in
         * another.
         *
         * This is the authoritative answer for whichever market you ask about, and it is generated
         * from the same declaration that validates the calls themselves — so it cannot drift from
         * what is actually enforced. The response includes the request body to send, with every key
         * that market wants already present and blank.
         *
         * What you supplied, as opposed to what is asked of you, is reported on the market under
         * **Channels**.
         */
        override fun compliance(): ComplianceServiceAsync.WithRawResponse = compliance

        /**
         * Who the current key is.
         *
         * `GET /v3/me` answers with the account the key authenticates as, which is the quickest way
         * to tell a live key from a test one, an organization key from a sender profile's, and to
         * confirm `x-profile-id` resolved to the profile you meant.
         */
        override fun me(): MeServiceAsync.WithRawResponse = me
    }
}
