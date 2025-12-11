package com.ais.saleportal.service.endservice;

import com.ais.saleportal.domain.Notification;
import com.ais.saleportal.dto.request.NotificationCreateRequestDTO;
import io.vavr.control.Try;

public interface NotificationService {

    Try<Notification> create(NotificationCreateRequestDTO dto);

    Try<Notification> getOne(Long id);

    Try<Notification> setRead(Long id);

    Try<Boolean> delete(Long id);
}
