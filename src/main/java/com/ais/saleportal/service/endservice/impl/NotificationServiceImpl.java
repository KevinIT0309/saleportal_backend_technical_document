package com.ais.saleportal.service.endservice.impl;

import com.ais.saleportal.domain.Notification;
import com.ais.saleportal.dto.request.NotificationCreateRequestDTO;
import com.ais.saleportal.service.endservice.NotificationService;
import com.ais.saleportal.service.manager.NotificationManagement;
import io.vavr.control.Try;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceImpl implements NotificationService {

    @Autowired
    private NotificationManagement notificationManagement;

    @Override
    public Try<Notification> create(NotificationCreateRequestDTO dto) {
        return notificationManagement.create(dto);
    }

    @Override
    public Try<Notification> getOne(Long id) {
        return notificationManagement.getOne(id);
    }

    @Override
    public Try<Notification> setRead(Long id) {
        return notificationManagement.setRead(id);
    }

    @Override
    public Try<Boolean> delete(Long id) {
        return notificationManagement.delete(id);
    }
}
