package com.ais.saleportal.service.manager;

import com.ais.saleportal.domain.Notification;
import com.ais.saleportal.dto.request.NotificationCreateRequestDTO;
import io.vavr.control.Try;

public interface NotificationManagement {

    Try<Notification> create(NotificationCreateRequestDTO dto);

    Try<Notification> getOne(Long id);

    Try<Notification> setRead(Long id);

    Try<Boolean> delete(Long id);

}
