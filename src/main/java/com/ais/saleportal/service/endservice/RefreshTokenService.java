//package com.ais.saleportal.service.endservice;
//
//import com.ais.saleportal.domain.RefreshToken;
//import com.ais.saleportal.exception.TokenRefreshException;
//import com.ais.saleportal.repository.RefreshTokenRepository;
//import com.ais.saleportal.repository.UserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//
//import javax.transaction.Transactional;
//import java.time.Instant;
//import java.util.Optional;
//import java.util.UUID;
//
///**
// * RefreshTokenService.
// *
// * @author duy123.
// * @version 1.0.
// * @since 12/09/2022 - 12:09 AM.
// * ^^ an effective coding day :))
// */
//@Service
//public class RefreshTokenService {
//  @Value("${asset.app.jwtExpiration}")
//  private Long refreshTokenDurationMs;
//  @Autowired
//  private RefreshTokenRepository refreshTokenRepository;
//  @Autowired
//  private UserRepository userRepository;
//
//  public Optional<RefreshToken> findByToken(String token) {
//    return refreshTokenRepository.findByToken(token);
//  }
//
//  public RefreshToken createRefreshToken(Long userId) {
//    RefreshToken refreshToken = new RefreshToken();
//    refreshToken.setUser(userRepository.findById(userId).get());
//    refreshToken.setExpiryDate(Instant.now().plusMillis(refreshTokenDurationMs));
//    refreshToken.setToken(UUID.randomUUID().toString());
//    refreshToken = refreshTokenRepository.save(refreshToken);
//    return refreshToken;
//  }
//
//  public RefreshToken verifyExpiration(RefreshToken token) {
//    if (token.getExpiryDate().compareTo(Instant.now()) < 0) {
//      refreshTokenRepository.delete(token);
//      throw new TokenRefreshException(token.getToken(), "Refresh token was expired. Please make a new signin request");
//    }
//    return token;
//  }
//
//  @Transactional
//  public Long deleteByUserId(Long userId) {
//    refreshTokenRepository.deleteByUser(userRepository.findById(userId).get());
//    return userId;
//  }
//}
