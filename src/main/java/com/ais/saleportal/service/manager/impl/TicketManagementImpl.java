package com.ais.saleportal.service.manager.impl;

import com.ais.saleportal.domain.Ticket;
import com.ais.saleportal.domain.enumeration.ObjectType;
import com.ais.saleportal.dto.request.TicketRequestDTO;
import com.ais.saleportal.errors.ErrorSingle;
import com.ais.saleportal.repository.TicketRepository;
import com.ais.saleportal.service.manager.FileUploadManagement;
import com.ais.saleportal.service.manager.TicketManagement;
import io.vavr.collection.List;
import io.vavr.control.Option;
import io.vavr.control.Try;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class TicketManagementImpl implements TicketManagement {

  private final Logger logger = LoggerFactory.getLogger(this.getClass());

  private final TicketRepository ticketRepository;

  private final FileUploadManagement fileUploadManagement;

    public static String errorNotFound = "Ticket not found";

  @Transactional
    public Try<Ticket> insertTicket(TicketRequestDTO dto) {
        return fileUploadManagement.startTransaction(tx ->
            Try.of(() -> {

                val ticket = new Ticket();

                val now = Instant.now();
                ticket.setCreatedBy(dto.getUserName());
                ticket.setCreatedDate(now);
                ticket.setLastModifiedBy("");
                ticket.setLastModifiedDate(now);

                ticket.setIsEnabled(false);
                ticket.setObjectType(ObjectType.valueOf(dto.getObjectType()));
                ticket.setName(dto.getName());
                ticket.setPhone(dto.getPhone());
                ticket.setLocation(dto.getLocation());
                ticket.setContent(dto.getContent());

              return ticketRepository.save(ticket);

            })
        );
    }

    public List<Ticket> listTicket() {
        return List.ofAll(ticketRepository.findAll());
    }

    public Option<Ticket> detailTicket(Long id) {
        return Option.ofOptional(ticketRepository.findById(id));
    }

    @Transactional
    public Try<Boolean> setEnabledTicket(Long id, Boolean isEnabled) {
        return Try.of(() -> {

            val updatedTicket = ticketRepository.findById(id)
                    .map(ticket -> {
                        ticket.setIsEnabled(isEnabled);
                        return ticket;
                    })
                    .orElseThrow(() -> new ErrorSingle(false, errorNotFound));
            val now = Instant.now();
            updatedTicket.setLastModifiedDate(now);
            ticketRepository.save(updatedTicket);

            return true;
        });
    }

    @Transactional
    public Try<Boolean> deleteTicket(Long id) {
        return Try.of(() -> {
            val ticket = ticketRepository.findById(id)
                    .orElseThrow(() -> new ErrorSingle(false, errorNotFound));

            ticketRepository.delete(ticket);

            return true;

        });
    }

}