package com.ais.saleportal.web.rest.v1;

import com.ais.saleportal.dto.request.TicketRequestDTO;
import com.ais.saleportal.service.endservice.TicketService;
import com.ais.saleportal.web.rest.dto.BaseResponse;
import com.ais.saleportal.web.rest.dto.ResponseEntityUtils;
import lombok.val;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "*", maxAge = 3600)
public class TicketResourceAPI {

   private final TicketService ticketService;

   public TicketResourceAPI(TicketService ticketService) {
      this.ticketService = ticketService;
   }

   @PostMapping("/ticket:create")
   public ResponseEntity<?> insertTicket(
           @RequestBody TicketRequestDTO dto
   ) throws Throwable {
       return ResponseEntityUtils.processTry(
               ticketService.insertTicket(dto));
   }

   @GetMapping("/ticket:list")
   public ResponseEntity<?> listTicket() {
      val res = ticketService.listTicket();
      return ResponseEntityUtils.processList(res);
   }

   @GetMapping("/ticket:detail")
   public ResponseEntity<?> detailTicket(@RequestParam Long id) {
      val res = ticketService.detailTicket(id);
      return new ResponseEntity<>(BaseResponse.data(res), HttpStatus.OK);
   }

   @PutMapping("/ticket:enable")
   public ResponseEntity<?> enableTicket(@RequestParam Long id) throws Throwable {
      return ResponseEntityUtils.processTryBoolean(
              ticketService.setEnabledTicket(id, true));
   }

   @PutMapping("/ticket:disable")
   public ResponseEntity<?> disableTicket(@RequestParam Long id) throws Throwable {
      return ResponseEntityUtils.processTryBoolean(
              ticketService.setEnabledTicket(id, false));
   }

   @PutMapping("/ticket:delete")
   public ResponseEntity<?> deleteTicket(@RequestParam Long id) throws Throwable {
      return ResponseEntityUtils.processTryBoolean(
              ticketService.deleteTicket(id));
   }

}
