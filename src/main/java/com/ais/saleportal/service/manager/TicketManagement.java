package com.ais.saleportal.service.manager;

import com.ais.saleportal.domain.Ticket;
import com.ais.saleportal.dto.request.TicketRequestDTO;
import io.vavr.collection.List;
import io.vavr.control.Option;
import io.vavr.control.Try;

public interface TicketManagement {

    Try<Ticket> insertTicket(TicketRequestDTO dto);

    List<Ticket> listTicket();

    Option<Ticket> detailTicket(Long id);

    Try<Boolean> setEnabledTicket(Long id, Boolean isEnabled);

    Try<Boolean> deleteTicket(Long id);
}
