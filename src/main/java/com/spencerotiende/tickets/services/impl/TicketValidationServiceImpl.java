package com.spencerotiende.tickets.services.impl;

import com.spencerotiende.tickets.domain.entities.QrCode;
import com.spencerotiende.tickets.domain.entities.QrCodeStatusEnum;
import com.spencerotiende.tickets.domain.entities.Ticket;
import com.spencerotiende.tickets.domain.entities.TicketValidation;
import com.spencerotiende.tickets.domain.entities.TicketValidationMethod;
import com.spencerotiende.tickets.domain.entities.TicketValidationStatusEnum;
import com.spencerotiende.tickets.exceptions.QrCodeNotFoundException;
import com.spencerotiende.tickets.exceptions.TicketNotFoundException;
import com.spencerotiende.tickets.repositories.QrCodeRepository;
import com.spencerotiende.tickets.repositories.TicketRepository;
import com.spencerotiende.tickets.repositories.TicketValidationRepository;
import com.spencerotiende.tickets.services.TicketValidationService;
import jakarta.transaction.Transactional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class TicketValidationServiceImpl implements TicketValidationService {

  private final QrCodeRepository qrCodeRepository;
  private final TicketValidationRepository ticketValidationRepository;
  private final TicketRepository ticketRepository;

  @Override
  public TicketValidation validateTicketByQrCode(UUID qrCodeId) {
    QrCode qrCode = qrCodeRepository.findByIdAndStatus(qrCodeId, QrCodeStatusEnum.ACTIVE)
        .orElseThrow(() -> new QrCodeNotFoundException(
            String.format(
                "QR Code with ID %s was not found", qrCodeId
            )
        ));

    Ticket ticket = qrCode.getTicket();

    return validateTicket(ticket, TicketValidationMethod.QR_SCAN);
  }

  private TicketValidation validateTicket(Ticket ticket,
      TicketValidationMethod ticketValidationMethod) {
    TicketValidation ticketValidation = new TicketValidation();
    ticketValidation.setTicket(ticket);
    ticketValidation.setValidationMethod(ticketValidationMethod);

    TicketValidationStatusEnum ticketValidationStatus = ticket.getValidations().stream()
        .filter(v -> TicketValidationStatusEnum.VALID.equals(v.getStatus()))
        .findFirst()
        .map(v -> TicketValidationStatusEnum.INVALID)
        .orElse(TicketValidationStatusEnum.VALID);

    ticketValidation.setStatus(ticketValidationStatus);

    return ticketValidationRepository.save(ticketValidation);
  }

  @Override
  public TicketValidation validateTicketManually(UUID ticketId) {
    Ticket ticket = ticketRepository.findById(ticketId)
        .orElseThrow(TicketNotFoundException::new);
    return validateTicket(ticket, TicketValidationMethod.MANUAL);
  }
}
