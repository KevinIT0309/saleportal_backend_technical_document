package com.ais.saleportal.service.endservice.impl;

import com.ais.saleportal.domain.Ticket;
import com.ais.saleportal.dto.request.SapEmailRequestDTO;
import com.ais.saleportal.dto.request.TicketRequestDTO;
import com.ais.saleportal.dto.response.TicketResponseDTO;
import com.ais.saleportal.service.endservice.TicketService;
import com.ais.saleportal.service.manager.FileUploadManagement;
import com.ais.saleportal.service.manager.SapManagementService;
import com.ais.saleportal.service.manager.TicketManagement;
import io.vavr.collection.List;
import io.vavr.control.Option;
import io.vavr.control.Try;
import lombok.RequiredArgsConstructor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {

    private final TicketManagement ticketManagement;

    private final SapManagementService sapManagementService;

    private final TicketResponseDTOMapper ticketResponseDTOMapper;

    public Try<TicketResponseDTO> insertTicket(TicketRequestDTO dto) {
        Try<TicketResponseDTO> result = ticketManagement.insertTicket(dto)
                .map(ticketResponseDTOMapper::toDTO);
        if (result.isSuccess()) {
            sapManagementService.sapApiPost("ZALP_SALES_ORDER_SRV/SupportUserSet"
                    , SapEmailRequestDTO.builder()
                            .Fullname(result.get().getName())
                            .Username(result.get().getUserName())
                            .Phonenumber(result.get().getPhone())
                            .Area(result.get().getLocation())
                            .Content(result.get().getContent())
                        .build());
        }
        return result;
    }

    public List<TicketResponseDTO> listTicket() {
        return ticketManagement.listTicket()
                .map(ticketResponseDTOMapper::toDTO);
    }

    public Option<TicketResponseDTO> detailTicket(Long id) {
        return ticketManagement.detailTicket(id)
                .map(ticketResponseDTOMapper::toDTO);
    }

    public Try<Boolean> setEnabledTicket(Long id, Boolean isEnabled) {
        return ticketManagement.setEnabledTicket(id, isEnabled);
    }

    public Try<Boolean> deleteTicket(Long id) {
        return ticketManagement.deleteTicket(id);
    }

    @Mapper(componentModel = "spring")
    public static abstract class TicketResponseDTOMapper {

        @Autowired
        protected FileUploadManagement fileUploadManagement;

        @Mapping(target = "userName", source = "createdBy")
        public abstract TicketResponseDTO toDTO(Ticket ticket);

    }
}
