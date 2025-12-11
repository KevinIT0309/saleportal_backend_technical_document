//package com.ais.saleportal.domain;
//
//import lombok.Getter;
//import lombok.Setter;
//
//import javax.persistence.Column;
//import javax.persistence.Entity;
//import javax.persistence.GeneratedValue;
//import javax.persistence.GenerationType;
//import javax.persistence.Id;
//import javax.persistence.JoinColumn;
//import javax.persistence.OneToOne;
//import java.time.Instant;
//
///**
// * RefreshToken.
// *
// * @author duy123.
// * @version 1.0.
// * @since 12/09/2022 - 12:07 AM.
// * ^^ an effective coding day :))
// */
//@Entity(name = "refreshtoken")
//@Getter
//@Setter
//public class RefreshToken {
//  @Id
//  @GeneratedValue(strategy = GenerationType.AUTO)
//  private long id;
//  @OneToOne
//  @JoinColumn(name = "user_id", referencedColumnName = "id")
//  private User user;
//  @Column(nullable = false, unique = true)
//  private String token;
//  @Column(nullable = false)
//  private Instant expiryDate;
//  //getters and setters
//}
