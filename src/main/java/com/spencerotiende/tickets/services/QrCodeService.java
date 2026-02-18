package com.spencerotiende.tickets.services;

import com.spencerotiende.tickets.domain.entities.QrCode;
import com.spencerotiende.tickets.domain.entities.Ticket;
import java.util.UUID;

public interface QrCodeService {

  QrCode generateQrCode(Ticket ticket);

  byte[] getQrCodeImageForUserAndTicket(UUID userId, UUID ticketId);
}
