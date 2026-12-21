package com.vantersea.turnaround;

import com.vantersea.app.Topics;
import com.vantersea.contracts.Consumes;

/** Consumes the vts.partner-pushback-request-inbox topic. */
public final class VTSPartnerPushbackRequestInboxConsumer {
    private final VTSTurnaroundFacade facade;

    public VTSPartnerPushbackRequestInboxConsumer(VTSTurnaroundFacade facade) {
        this.facade = facade;
    }

    @Consumes(Topics.VTS_PARTNER_PUSHBACK_REQUEST_INBOX)
    public String onMessage(String payload) {
        return facade.handlePushbackRequest(payload, 4L);
    }
}
