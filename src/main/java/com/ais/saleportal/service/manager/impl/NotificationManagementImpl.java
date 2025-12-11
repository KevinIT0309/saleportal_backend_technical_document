package com.ais.saleportal.service.manager.impl;

import com.ais.saleportal.domain.Notification;
import com.ais.saleportal.domain.User;
import com.ais.saleportal.dto.request.NotificationCreateRequestDTO;
import com.ais.saleportal.repository.NotificationRepository;
import com.ais.saleportal.repository.UserRepository;
import com.ais.saleportal.service.manager.NotificationManagement;
import io.vavr.control.Option;
import io.vavr.control.Try;
import lombok.val;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class NotificationManagementImpl implements NotificationManagement {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private NotificationRepository notificationRepository;
    @Autowired
    private UserRepository userRepository;

    @Override
    public Try<Notification> create(NotificationCreateRequestDTO dto) {


        List<User> userCustomers = userRepository.findAllBySapCustomerId(dto.getSapCustomerId());
        if (userCustomers.size() < 1){
            logger.info("Not found any user customer match with sap customer id = {}", dto.getSapCustomerId());
            return null;
        }

        User user = userCustomers.get(0);

        Notification notification = new Notification(
            dto.getObjectType(),
            dto.getObjectID(),
            dto.getShortMessage(),
            dto.getDescription(),
            null,// at create time
            user
        );
        notification.setCreatedBy("SAP_SYSTEM");

        return Try.of(() -> notificationRepository.save(notification))
        .orElse(() -> Try.failure(new Exception("Failure when save notification")));
    }

    @Override
    public Try<Notification> getOne(Long id) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        System.out.println(">>> Username: " + userDetails.getUsername());
        System.out.println(">>> User has authorities: " + userDetails.getAuthorities());

        Optional<Notification> notification = notificationRepository.findById(id);
        if (!notification.isPresent()){
            return Try.failure(new Exception("Not found notification by id: "+id));
        }
        logger.info("User inside notification : {}", notification.get().getUser().getUsername());

        if (!userDetails.getUsername().equals(notification.get().getUser().getUsername())){
            return Try.failure(new Exception("Unauthorized when read notification"));
        }
        return Try.success(notification.get());

    }

    @Override
    @Transactional
    public Try<Notification> setRead(Long id) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        System.out.println(">>> Username: " + userDetails.getUsername());
        System.out.println(">>> User has authorities: " + userDetails.getAuthorities());

        Optional<Notification> notification = notificationRepository.findById(id);
        if (!notification.isPresent()){
            return Try.failure(new Exception("Not found notification by id: "+id));
        }

        if (!userDetails.getUsername().equals(notification.get().getUser().getUsername())){
            return Try.failure(new Exception("Unauthorized when delete notification"));
        }

        if (notification.get().getReadTime() != null){
            logger.info("---> Notification has set read already before");
            return Try.success(notification.get());
        }
        notification.get().setReadTime(Instant.now());
        return Try.of(() -> notificationRepository.save(notification.get()))
        .orElse(() -> Try.failure(new Exception("Failure when set read notification")));
    }

    @Override
    public Try<Boolean> delete(Long id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        System.out.println(">>> Username: " + userDetails.getUsername());
        System.out.println(">>> User has authorities: " + userDetails.getAuthorities());

        Optional<Notification> notification = notificationRepository.findById(id);
        if (!notification.isPresent()){
            return Try.failure(new Exception("Not found notification by id: "+id));
        }
        logger.info("User inside notification : {}", notification.get().getUser().getUsername());

        if (!userDetails.getUsername().equals(notification.get().getUser().getUsername())){
            return Try.failure(new Exception("Unauthorized when delete notification"));
        }

        return Try.of(() -> {
            notificationRepository.deleteById(id);
            return true;
        }).orElse(() -> Try.failure(new Exception("Failure when delete delete with id: "+id)));
    }


}
