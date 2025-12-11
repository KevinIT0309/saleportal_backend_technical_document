//package com.ais.saleportal.repository;
//
//import com.ais.saleportal.domain.RefreshToken;
//import com.ais.saleportal.domain.User;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import java.util.Optional;
//
///**
// * RefreshTokenRepository.
// *
// * @author duy123.
// * @version 1.0.
// * @since 12/09/2022 - 12:08 AM.
// * ^^ an effective coding day :))
// */
//public interface  RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
//  @Override
//  Optional<RefreshToken> findById(Long id);
//  Optional<RefreshToken> findByToken(String token);
//
//  void deleteByUser(User user);
//
//
//}
