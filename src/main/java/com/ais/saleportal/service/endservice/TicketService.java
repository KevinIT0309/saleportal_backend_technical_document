package com.ais.saleportal.service.endservice;

import com.ais.saleportal.dto.request.TicketRequestDTO;
import com.ais.saleportal.dto.response.TicketResponseDTO;
import io.vavr.collection.List;
import io.vavr.control.Option;
import io.vavr.control.Try;

public interface TicketService {

    Try<TicketResponseDTO> insertTicket(TicketRequestDTO dto);

    List<TicketResponseDTO> listTicket();

    Option<TicketResponseDTO> detailTicket(Long id);

    Try<Boolean> setEnabledTicket(Long id, Boolean isEnabled);

    Try<Boolean> deleteTicket(Long id);

}
