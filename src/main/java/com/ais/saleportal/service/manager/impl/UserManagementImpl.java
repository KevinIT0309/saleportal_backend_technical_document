package com.ais.saleportal.service.manager.impl;

import com.ais.saleportal.domain.*;
import com.ais.saleportal.domain.enumeration.*;
import com.ais.saleportal.dto.request.*;
import com.ais.saleportal.dto.response.AttachmentResponseDTO;
import com.ais.saleportal.dto.response.AuthResponseDTO;
import com.ais.saleportal.dto.response.UserDataResponseDTO;
import com.ais.saleportal.errors.BaseError;
import com.ais.saleportal.errors.ErrorSingle;
import com.ais.saleportal.repository.*;
import com.ais.saleportal.security.UserPrinciple;
import com.ais.saleportal.security.jwt.JwtProvider;
import com.ais.saleportal.service.endservice.UserWebService;
import com.ais.saleportal.service.manager.FileUploadManagement;
import com.ais.saleportal.service.manager.UserManagement;
import com.ais.saleportal.service.manager.mapper.CentralMapper;
import io.vavr.control.Option;
import io.vavr.control.Try;
import lombok.val;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.parameters.P;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import javax.transaction.Transactional;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserManagementImpl implements UserManagement {

  private final Logger logger = LoggerFactory.getLogger(this.getClass());

  private final AuthenticationManager authenticationManager;
  private final UserRepository userRepository;
  private final GroupRepository groupRepository;
  private final SapCustomerRepository sapCustomerRepository;
  private final ShipToPartyRepository shipToPartyRepository;
  private final SaleCustomerAssignmentRepository saleCustomerAssignmentRepository;
  private  final ContactPersonCustomerAssignmentRepository contactPersonCustomerAssignmentRepository;
  private final RoleRepository roleRepository;
  private final PasswordEncoder passwordEncoder;
  private final JwtProvider jwtProvider;
  private final CentralMapper centralMapper;
  private final FileUploadManagement fileUploadManagement;
//  private final RefreshTokenService refreshTokenService;

  public UserManagementImpl(AuthenticationManager authenticationManager,
                            UserRepository userRepository,
                            GroupRepository groupRepository,
                            SapCustomerRepository sapCustomerRepository,
                            ShipToPartyRepository shipToPartyRepository,
                            SaleCustomerAssignmentRepository saleCustomerAssignmentRepository,
                            ContactPersonCustomerAssignmentRepository contactPersonCustomerAssignmentRepository,
                            RoleRepository roleRepository,
                            PasswordEncoder passwordEncoder,
                            JwtProvider jwtProvider,
                            CentralMapper centralMapper,
                            FileUploadManagement fileUploadManagement,
                            RestTemplate restTemplate

  ) {
    this.authenticationManager = authenticationManager;
    this.userRepository = userRepository;
    this.groupRepository = groupRepository;
    this.sapCustomerRepository = sapCustomerRepository;
    this.shipToPartyRepository = shipToPartyRepository;
    this.saleCustomerAssignmentRepository = saleCustomerAssignmentRepository;
    this.contactPersonCustomerAssignmentRepository = contactPersonCustomerAssignmentRepository;
    this.roleRepository = roleRepository;
    this.passwordEncoder = passwordEncoder;
    this.jwtProvider = jwtProvider;
    this.centralMapper = centralMapper;
    this.fileUploadManagement = fileUploadManagement;
  }

  // auth space
  @Override
  public Try<AuthResponseDTO> login(LoginRequestDTO dto) {

    Option<User> user_retrieve = userRepository.findByUsernameOrEmail(dto.getUsername().toLowerCase(), dto.getUsername().toLowerCase());
    logger.info("Username = {}", dto.getUsername().toLowerCase());
    Boolean isFoundUser = false;

    if (user_retrieve.isDefined()) {
      if (!user_retrieve.get().getUserStatus().equals(UserStatus.ACTIVE)) {
        return Try.failure(new Exception("Tài khoản không hoạt động"));
      }
      isFoundUser = true;
    }

    if (!isFoundUser) {
      return Try.failure(new Exception("Không tìm thấy người dùng"));
    }
    // check user is external site (customer)
    final Boolean currentUserIsExternal = (user_retrieve.get().getUserType().equals(UserType.EXTERNAL_USER));
    User user = user_retrieve.get();

    return Try.of(() -> {
      Authentication authentication = authenticationManager.authenticate(
              new UsernamePasswordAuthenticationToken(user.getUsername(), dto.getPassword())
      );
      SecurityContextHolder.getContext().setAuthentication(authentication);
      String token = jwtProvider.generateJwtToken(authentication);
//      val refreshToken = refreshTokenService.createRefreshToken(user.getId());
      UserPrinciple userPrinciple = (UserPrinciple) authentication.getPrincipal();

      List<String> roles = userPrinciple.getAuthorities()
              .stream()
              .map(GrantedAuthority::getAuthority).collect(Collectors.toList());

      AuthResponseDTO.SapCustomerInfoEmbedded embedded_mainInfo = null;// have data if users are customer
      List<AuthResponseDTO.SapCustomerInfoEmbedded> partyAddressList = new ArrayList<>();

//      if (currentUserIsExternal) {
//        String sapCustomerId = user.getSapCustomerId();
//        Optional<SapCustomer> sapCustomer = sapCustomerRepository.findByCustomer(sapCustomerId);
//        if (sapCustomer.isPresent()) {
//          logger.info("Sap Customer data : id = {}, customer = {}", sapCustomer.get().getId(), sapCustomer.get().getCustomer());
//
//          embedded_mainInfo = AuthResponseDTO.SapCustomerInfoEmbedded.builder()
//                  .Customer(sapCustomer.get().getCustomer())
//                  .Name1(sapCustomer.get().getName1())
//                  .Name2(sapCustomer.get().getName2())
//                  .Street(sapCustomer.get().getStreet())
//                  .HouseNumber(sapCustomer.get().getHouseNumber())
//                  .PostalCode(sapCustomer.get().getPostalCode())
//                  .City(sapCustomer.get().getCity())
//                  .Country(sapCustomer.get().getCountry())
//                  .CountryDesc(sapCustomer.get().getCountryDesc())
//                  .build();
//
////                    String saleOrg = user.getSaleOrg();
////                    String distribution = user.getDistribution();
////                    String division = user.getDivision();
//
//
//          // TODO: Change logic here to remove saleOrg, distribution, division from context
//          List<ShipToParty> shipToParties_db = shipToPartyRepository.findAllBySapCustomerId(sapCustomer.get().getId());
//          if (shipToParties_db.size() > 0) {
//            partyAddressList = new ArrayList<>();
//          }
//
//          for (ShipToParty shipToParty : shipToParties_db) {
//            AuthResponseDTO.SapCustomerInfoEmbedded partyEntry = null;
//            Optional<SapCustomer> sapCustomer_ = sapCustomerRepository.findByCustomer(shipToParty.getCustomer());
//            if (sapCustomer_.isPresent()) {
//              partyEntry = AuthResponseDTO.SapCustomerInfoEmbedded.builder()
//                      .Customer(sapCustomer_.get().getCustomer())
//                      .Name1(sapCustomer_.get().getName1())
//                      .Name2(sapCustomer_.get().getName2())
//                      .Street(sapCustomer_.get().getStreet())
//                      .HouseNumber(sapCustomer_.get().getHouseNumber())
//                      .PostalCode(sapCustomer_.get().getPostalCode())
//                      .City(sapCustomer_.get().getCity())
//                      .Country(sapCustomer_.get().getCountry())
//                      .CountryDesc(sapCustomer_.get().getCountryDesc())
//                      .build();
//
//              partyAddressList.add(partyEntry);
//            }
//          }
//        } else {
//          throw new Exception("Khách hàng phải có mã SAP customer ID");
//        }
//      }


      // Retrieve user category
      List<AuthResponseDTO.UserInfo> userCategories = new ArrayList<>();

      List<Long> userIdList;
      if (currentUserIsExternal) { // customer user
        String sapCustomerId = user.getSapCustomerId();
        /** retrieve list id of sale person assigned to this customer **/
        userIdList = saleCustomerAssignmentRepository.findAllBySapCustomerNumber(sapCustomerId)
                .stream().map(x -> Long.valueOf(x.getInternalUserNumber())).collect(Collectors.toList());
      } else {
        /** retrieve list id of customer assigned to this sale person **/
        List<String> sapCustomerIdList =
                saleCustomerAssignmentRepository.findAllByInternalUserNumber(String.valueOf(user.getId()))
                        .stream().map(SaleCustomerAssignment::getSapCustomerNumber).collect(Collectors.toList());

        userIdList = userRepository.findAllBySapCustomerIdIn(sapCustomerIdList)
                .stream().map(User::getId).collect(Collectors.toList());
      }

      logger.info("user id list values = {}", Arrays.toString(userIdList.toArray()));
      logger.info("size of id list value = {}", userIdList.size());
      List<User> userList = userRepository.findByIdIn(userIdList);
      for (User u : userList) {

        List<AuthResponseDTO.SapCustomerInfoEmbedded> partyAddressList_ = null;
        if (u.getUserType().equals(UserType.EXTERNAL_USER)) {

          Optional<SapCustomer> sapCustomer = sapCustomerRepository.findByCustomer(u.getSapCustomerId());
          if (sapCustomer.isPresent()) {
            partyAddressList_ = new ArrayList<>();
            List<ShipToParty> shipToParties_db = shipToPartyRepository.findAllBySapCustomerId(sapCustomer.get().getId());
            for (ShipToParty shipToParty : shipToParties_db) {

              AuthResponseDTO.SapCustomerInfoEmbedded partyEntry = null;
              Optional<SapCustomer> sapCustomer_ = sapCustomerRepository.findByCustomer(shipToParty.getCustomer());
              if (sapCustomer_.isPresent()) {
                partyEntry = AuthResponseDTO.SapCustomerInfoEmbedded.builder()
                        .Customer(sapCustomer_.get().getCustomer())
                        .Name1(sapCustomer_.get().getName1())
                        .Name2(sapCustomer_.get().getName2())
                        .Street(sapCustomer_.get().getStreet())
                        .HouseNumber(sapCustomer_.get().getHouseNumber())
                        .PostalCode(sapCustomer_.get().getPostalCode())
                        .City(sapCustomer_.get().getCity())
                        .Country(sapCustomer_.get().getCountry())
                        .CountryDesc(sapCustomer_.get().getCountryDesc())
                        .build();
              }
              partyAddressList_.add(partyEntry);
            }
          }

        }

        userCategories.add(new AuthResponseDTO.UserInfo(
                u.getId(),
                (u.getFirstName() + " " + u.getLastName()),
                u.getFullName(),
                u.getFirstName(),
                u.getLastName(),
                u.getUserType(),
                u.getUserStatus(),
                u.getEmail(),
                u.getPhone(),
                u.getAddress(),
                u.getFsAvatarNameOpt().getOrElse(""),
                u.getSapCustomerId(),
                partyAddressList_,
                u.getRoles()
        ));
      }
      // Retrieve user category


      return AuthResponseDTO.builder()
              .id(userPrinciple.getId())
              .firstName(userPrinciple.getFirstName())
              .lastName(userPrinciple.getLastName())
              .userStatus(userPrinciple.getUserStatus())
              .userType(userPrinciple.getUserType())
              .email(userPrinciple.getEmail())
              .phone(userPrinciple.getPhone())
              .sapCustomerId(userPrinciple.getSapCustomerId())
              .address(userPrinciple.getAddress())
              .page(userPrinciple.getPage())
              .language(userPrinciple.getLanguage())
              .username(userPrinciple.getUsername())
              .token(token)
              .roles(roles)
//              .refreshToken(refreshToken.getToken())
              .notifications(user.getNotifications())
              .userCategories(userCategories)
              .sapCustomerEmbedded(embedded_mainInfo)
              .partyAddressList(partyAddressList)
              .build();

    }).orElse(() -> Try.failure(new Exception("Xác thực thất bại, vui lòng kiểm tra thông tin đăng nhập")));
  }

  @Override
  @Transactional
  public Try<AuthResponseDTO> register(RegisterRequestDTO dto) {

    UserDetails userDetails = null;
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    if (authentication != null) {
      if (authentication.getPrincipal() != null) {
        userDetails = (UserDetails) authentication.getPrincipal();
        System.out.println(">>> Username: " + userDetails.getUsername());
        System.out.println(">>> User has authorities: " + userDetails.getAuthorities());
      }
    }

    // Step 1: Mapping role collection
    Set<String> roleInDTO = dto.getRoles();
    Set<Role> roles = new HashSet<>();
    // roleInDTO need check before this process
    roleInDTO.forEach(
            role -> {
              switch (role) {
                /*****/
                case "ROLE_IT_ADMIN":
                  Role role_IT_ADMIN = roleRepository.findByRoleName(RoleName.ROLE_IT_ADMIN).get();
                  if (role_IT_ADMIN != null) roles.add(role_IT_ADMIN);
                  break;
                /*****/
                case "ROLE_SALE_ADMIN":
                  Role role_SALE_ADMIN = roleRepository.findByRoleName(RoleName.ROLE_SALE_ADMIN).get();
                  if (role_SALE_ADMIN != null) roles.add(role_SALE_ADMIN);
                  break;
                /*****/
                case "ROLE_SALE_PERSON":
                  Role role_SALE_PERSON = roleRepository.findByRoleName(RoleName.ROLE_SALE_PERSON).get();
                  if (role_SALE_PERSON != null) roles.add(role_SALE_PERSON);
                  break;
                /*****/
                case "ROLE_CUSTOMER":
                  Role role_CUSTOMER = roleRepository.findByRoleName(RoleName.ROLE_CUSTOMER).get();
                  if (role_CUSTOMER != null) roles.add(role_CUSTOMER);
                  break;
                /*****/
                case "ROLE_CUSTOMER_ORDER":
                  Role role_CUSTOMER_ORDER = roleRepository.findByRoleName(RoleName.ROLE_CUSTOMER_ORDER).get();
                  if (role_CUSTOMER_ORDER != null) roles.add(role_CUSTOMER_ORDER);
                  break;


              }
            }
    );
    if (roles.isEmpty()) {
      return Try.failure(new Exception("User register need assign role"));
    }

    // Step 2: Set up a new user
    User user = new User();
    if (dto.getUserType().equals(UserType.EXTERNAL_USER.name())) {
//       if user is customer -> force for only one role
      roles.clear();
      for (String role: dto.getRoles()){
        if (role.startsWith("ROLE_CUSTOMER")){
          if (role.equals("ROLE_CUSTOMER") || role.equals("ROLE_CUSTOMER_ORDER")){
            Role role_ = roleRepository.findByRoleName(RoleName.valueOf(role)).get();
            roles.add(role_);
          }
        }
      }

      if (dto.getSapCustomerId() == null || dto.getSapCustomerId().equals("")) {
        return Try.failure(new Exception("Người dùng khách hàng cần được cung cấp mã SAP"));
      }

    } else {
      // exclude Customer user: sapCustomerId field must be null
      if (dto.getSapCustomerId() != null) {
        return Try.failure(new Exception("Nhân viên không cần cung cấp mã SAP"));
      }

      if (dto.getSalePersonAssignmentIds() != null && dto.getSalePersonAssignmentIds().size() > 0) {
        return Try.failure(new Exception("Required assignment not required at this time"));
      }
    }

    if (userDetails != null) {
      user.setCreatedBy(userDetails.getUsername());
    } else {
      user.setCreatedBy("SYSTEM");
    }

    user.setFirstName(dto.getFirstName());
    user.setLastName(dto.getLastName());
    user.setUserStatus(UserStatus.valueOf(dto.getUserStatus()));
    user.setUserType(UserType.valueOf(dto.getUserType()));
    user.setUsername(dto.getUsername().toLowerCase());
    user.setPassword(passwordEncoder.encode(dto.getPassword()));
    if (dto.getEmail() != null && !Objects.equals(dto.getEmail(), "")){
      user.setEmail(dto.getEmail().toLowerCase());
    }

    user.setPhone(dto.getPhone());
    user.setSapCustomerId(dto.getSapCustomerId());
    user.setAddress(dto.getAddress());
    user.setPage(Page.valueOf(dto.getPage()));
    user.setLanguage(Language.valueOf(dto.getLanguage()));
    user.setRoles(roles);

    // logic make association for assignment between sale person and customer when instance is Customer --> force assign from customer side
    if (dto.getUserType().equals(UserType.EXTERNAL_USER.name())) {// ==> Customer
      val sapCustomer = sapCustomerRepository.findByCustomer(dto.getSapCustomerId());
      if (sapCustomer.isPresent()) {
        if (dto.getSalePersonAssignmentIds() == null) {
          return Try.failure(new Exception("Assign at least one sale person for customer"));
        }

        // TODO: Assign sale person to customer
        for (Long id : dto.getSalePersonAssignmentIds()) {
          val salePerson = userRepository.findByIdAndUserType(id, UserType.INTERNAL_USER);
          if (!salePerson.isPresent()) {
            return Try.failure(new Exception("Không tìm thấy sale person"));
          }
          // important logic: need to check unique key to avoid insert
          val saleCustomerAssignment = centralMapper.toSaleCustomerAssignment(
                  String.valueOf(salePerson.get().getId()), dto.getSapCustomerId());

          if (saleCustomerAssignmentRepository.findByInternalUserNumberAndSapCustomerNumber(String.valueOf(salePerson.get().getId()), dto.getSapCustomerId()).isPresent()) {
            logger.info("This assignment has exist already in system -> skip for inserting");
          } else {

            String createdBy = null;
            if (userDetails != null) {
              createdBy = userDetails.getUsername();
            } else {
              user.setCreatedBy("SYSTEM");
            }
            saleCustomerAssignment.setCreatedBy(createdBy);
            saleCustomerAssignmentRepository.save(saleCustomerAssignment);
          }
        }

        // TODO: Assign contact person (also is sale) to customer
        for (Long id : dto.getContactPersonAssignmentIds()){
          val contactPerson = userRepository.findByIdAndUserType(id, UserType.INTERNAL_USER);
          if (!contactPerson.isPresent()) {
            return Try.failure(new Exception("Không tìm thấy người liên hệ"));
          }
            // important logic: need to check unique key to avoid insert
            val contactPersonCustomerAssignment = centralMapper.toContactPersonCustomerAssignment(
                    String.valueOf(contactPerson.get().getId()), dto.getSapCustomerId()
            );
            if (contactPersonCustomerAssignmentRepository.findByContactPersonNumberAndSapCustomerNumber(String.valueOf(contactPerson.get().getId()), dto.getSapCustomerId()).isPresent()){
              logger.info("This assignment has exist already in system -> skip for inserting");
            } else {

              String createdBy = null;
              if (userDetails != null){
                createdBy = userDetails.getUsername();
              } else {
                user.setCreatedBy("SYSTEM");
              }

              contactPersonCustomerAssignment.setCreatedBy(createdBy);
              contactPersonCustomerAssignmentRepository.save(contactPersonCustomerAssignment);
            }
        }


      } else {
        return Try.failure(new Exception("Mã SAP customer id chưa tồn tại trong hệ thống, vui lòng kiểm tra lại và liên hệ admin"));
      }

    }
    // logic make association for assignment between sale person and customer when instance is Customer --> force assign from customer side

    User userSaved = userRepository.save(user);
    return Try.of(() -> {
      return AuthResponseDTO.builder()
              .id(userSaved.getId())
              .firstName(userSaved.getFirstName())
              .lastName(userSaved.getLastName())
              .userStatus(userSaved.getUserStatus())
              .userType(userSaved.getUserType())
              .email(userSaved.getEmail())
              .phone(userSaved.getPhone())
              .sapCustomerId(userSaved.getSapCustomerId())
              .address(userSaved.getAddress())
              .page(userSaved.getPage())
              .language(userSaved.getLanguage())
              .username(userSaved.getUsername())
              .token("get access token via login")
              .roles(userSaved.getRoles().stream()
                      .map(element -> element.getRoleName().name()).collect(Collectors.toList()))
              .sapCustomerEmbedded(null)
              .build();
    }).orElse(() -> Try.failure(new Exception("Đăng ký người dùng thất bại")));

  }



  @Override
  @Transactional
  public Try<AuthResponseDTO> register(RegisterForSapUserRequestDTO dto) {

    UserDetails userDetails = null;
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    if (authentication != null) {
      if (authentication.getPrincipal() != null) {
        userDetails = (UserDetails) authentication.getPrincipal();
        System.out.println(">>> Username: " + userDetails.getUsername());
        System.out.println(">>> User has authorities: " + userDetails.getAuthorities());
      }
    }

    // Step 1: Mapping role collection
    Set<RegisterForSapUserRequestDTO.Roles> rolesInDTO = dto.getRoles();
    Set<Role> roles = new HashSet<>();
    // roleInDTO need check before this process
    rolesInDTO.forEach(
            element -> {
              switch (element.getRole()) {
                /*****/
                case "ROLE_IT_ADMIN":
                  Role role_IT_ADMIN = roleRepository.findByRoleName(RoleName.ROLE_IT_ADMIN).get();
                  if (role_IT_ADMIN != null) roles.add(role_IT_ADMIN);
                  break;
                /*****/
                case "ROLE_SALE_ADMIN":
                  Role role_SALE_ADMIN = roleRepository.findByRoleName(RoleName.ROLE_SALE_ADMIN).get();
                  if (role_SALE_ADMIN != null) roles.add(role_SALE_ADMIN);
                  break;
                /*****/
                case "ROLE_SALE_PERSON":
                  Role role_SALE_PERSON = roleRepository.findByRoleName(RoleName.ROLE_SALE_PERSON).get();
                  if (role_SALE_PERSON != null) roles.add(role_SALE_PERSON);
                  break;
                /*****/
                case "ROLE_CUSTOMER":
                  Role role_CUSTOMER = roleRepository.findByRoleName(RoleName.ROLE_CUSTOMER).get();
                  if (role_CUSTOMER != null) roles.add(role_CUSTOMER);
                  break;
                /*****/
                case "ROLE_CUSTOMER_ORDER":
                  Role role_CUSTOMER_ORDER = roleRepository.findByRoleName(RoleName.ROLE_CUSTOMER_ORDER).get();
                  if (role_CUSTOMER_ORDER != null) roles.add(role_CUSTOMER_ORDER);
                  break;


              }
            }
    );
    if (roles.isEmpty()) {
      return Try.failure(new Exception("User register need assign role"));
    }

    // Step 2: Set up a new user
    User user = new User();
    if (dto.getUsertype().equals(UserType.EXTERNAL_USER.name())) {
//       if user is customer -> force for only one role
      roles.clear();
      for (RegisterForSapUserRequestDTO.Roles role: dto.getRoles()){
        if (role.getRole().startsWith("ROLE_CUSTOMER")){
          if (role.getRole().equals("ROLE_CUSTOMER") || role.getRole().equals("ROLE_CUSTOMER_ORDER")){
            Role role_ = roleRepository.findByRoleName(RoleName.valueOf(role.getRole())).get();
            roles.add(role_);
          }
        }
      }

    }

    if (userDetails != null) {
      user.setCreatedBy(userDetails.getUsername());
    } else {
      user.setCreatedBy("SAP_SYSTEM");
    }
    user.setFullName(dto.getFullname());
    user.setFirstName("sap");
    user.setLastName(dto.getUsername());
    user.setUserStatus(UserStatus.valueOf(dto.getUserstatus()));
    user.setUserType(UserType.valueOf(dto.getUsertype()));
    user.setUsername(dto.getUsername().toLowerCase());
    user.setPassword(passwordEncoder.encode(dto.getPassword()));
    user.setSapCustomerId(dto.getSapcustomerid());

    user.setPage(Page.valueOf(dto.getPage()));
    user.setLanguage(Language.valueOf(dto.getLanguage()));
    user.setRoles(roles);

    User userSaved = userRepository.save(user);
    return Try.of(() -> {
      return AuthResponseDTO.builder()
              .id(userSaved.getId())
              .firstName(userSaved.getFirstName())
              .lastName(userSaved.getLastName())
              .userStatus(userSaved.getUserStatus())
              .userType(userSaved.getUserType())
              .email(userSaved.getEmail())
              .phone(userSaved.getPhone())
              .sapCustomerId(userSaved.getSapCustomerId())
              .address(userSaved.getAddress())
              .page(userSaved.getPage())
              .language(userSaved.getLanguage())
              .username(userSaved.getUsername())
              .token("get access token via login")
              .roles(userSaved.getRoles().stream()
                      .map(element -> element.getRoleName().name()).collect(Collectors.toList()))
              .sapCustomerEmbedded(null)
              .build();
    }).orElse(() -> Try.failure(new Exception("Đăng ký người dùng thất bại")));
  }

  @Override
  public Try<Boolean> resetPassword(ResetPasswordRequestDTO dto) {
    val user = userRepository.findByUsername(dto.getUsername());
    if (!user.isDefined()) {
      return Try.failure(new Exception("Username not exist"));
    }
    if (user.isDefined()) {
      if (!user.get().getUserStatus().equals(UserStatus.DEACTIVE)) {
        return Try.failure(new Exception("User has been DE-ACTIVE account"));
      }
    }
    Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(dto.getUsername(), dto.getCurrentPassword())
    );

    UserPrinciple userPrinciple = (UserPrinciple) authentication.getPrincipal();

    if (userPrinciple == null) {
      return Try.failure(new Exception("User not authenticated!"));
    }

    if (dto.getNewPassword().equalsIgnoreCase(dto.getCurrentPassword())) {
      return Try.failure(new Exception("New password is duplicated with current password"));
    }

    if (!dto.getNewPasswordConfirm().equalsIgnoreCase(dto.getNewPassword())) {
      return Try.failure(new Exception("Password confirm not matched"));
    }

    // setup new password and save
    user.get().setPassword(passwordEncoder.encode(dto.getNewPasswordConfirm()));

    return Try.of(() -> {
      userRepository.save(user.get());
      return true;
    }).orElse(() -> Try.failure(new Exception("Failure when reset password")));
  }

  @Override
  public Try<AuthResponseDTO> profile() {

    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

    if (authentication == null) {
      return Try.failure(new Exception("Failure when authenticate"));
    }
    UserDetails userDetails = (UserDetails) authentication.getPrincipal();
    System.out.println(">>> Username: " + userDetails.getUsername());
    System.out.println(">>> User has authorities: " + userDetails.getAuthorities());

    val user = userRepository.findByUsername(userDetails.getUsername());
    if (!user.isDefined()) {
      return Try.failure(new Exception("Failure when find your profile"));
    } else {
      if (!user.get().getUserStatus().equals(UserStatus.ACTIVE)) {
        return Try.failure(new Exception("User has been DE-ACTIVE account"));
      }
    }

    // check user is external site (customer)
    final Boolean currentUserIsExternal = (user.get().getUserType().equals(UserType.EXTERNAL_USER));

    List<String> roles = userDetails.getAuthorities()
    .stream()
    .map(GrantedAuthority::getAuthority).collect(Collectors.toList());

    AuthResponseDTO.SapCustomerInfoEmbedded embedded_mainInfo = null;
    List<AuthResponseDTO.SapCustomerInfoEmbedded> partyAddressList = new ArrayList<>();

//    if (currentUserIsExternal) {
//      String sapCustomerId = user.get().getSapCustomerId();
//      Optional<SapCustomer> sapCustomer = sapCustomerRepository.findByCustomer(sapCustomerId);
//      if (sapCustomer.isPresent()) {
//        logger.info("Sap Customer data : id = {}, customer = {}", sapCustomer.get().getId(), sapCustomer.get().getCustomer());
//
//        embedded_mainInfo = AuthResponseDTO.SapCustomerInfoEmbedded.builder()
//                .Customer(sapCustomer.get().getCustomer())
//                .Name1(sapCustomer.get().getName1())
//                .Name2(sapCustomer.get().getName2())
//
//                .PhoneNumber(sapCustomer.get().getPhoneNumber())
//                .TelephoneNumber(sapCustomer.get().getTelephoneNumber())
//                .Email(sapCustomer.get().getEmail())
//
//                .Street(sapCustomer.get().getStreet())
//                .HouseNumber(sapCustomer.get().getHouseNumber())
//                .PostalCode(sapCustomer.get().getPostalCode())
//                .City(sapCustomer.get().getCity())
//                .Country(sapCustomer.get().getCountry())
//                .CountryDesc(sapCustomer.get().getCountryDesc())
//                .build();
//
//        // TODO: Change logic here to remove saleOrg, distribution, division from context
//        List<ShipToParty> shipToParties_db = shipToPartyRepository.findAllBySapCustomerId(sapCustomer.get().getId());
//
//        if (shipToParties_db.size() > 0) {
//          partyAddressList = new ArrayList<>();
//        }
//
//        for (ShipToParty shipToParty : shipToParties_db) {
//          AuthResponseDTO.SapCustomerInfoEmbedded partyEntry = null;
//          Optional<SapCustomer> sapCustomer_ = sapCustomerRepository.findByCustomer(shipToParty.getCustomer());
//          if (sapCustomer_.isPresent()) {
//            partyEntry = AuthResponseDTO.SapCustomerInfoEmbedded.builder()
//                    .Customer(sapCustomer_.get().getCustomer())
//                    .Name1(sapCustomer_.get().getName1())
//                    .Name2(sapCustomer_.get().getName2())
//                    .Street(sapCustomer_.get().getStreet())
//                    .HouseNumber(sapCustomer_.get().getHouseNumber())
//                    .PostalCode(sapCustomer_.get().getPostalCode())
//                    .City(sapCustomer_.get().getCity())
//                    .Country(sapCustomer_.get().getCountry())
//                    .CountryDesc(sapCustomer_.get().getCountryDesc())
//                    .build();
//
//            partyAddressList.add(partyEntry);
//          }
//        }
//      } else {
//        return Try.failure(new Exception("Customer user must have sap customer id"));
//      }
//    }


    // Retrieve relationship of current user =======================================
    List<AuthResponseDTO.UserInfo> contactPersons = new ArrayList<>();
    List<AuthResponseDTO.UserInfo> userCategories = new ArrayList<>();

    List<Long> contactPersonIdList;
    List<Long> userIdList;

    if (currentUserIsExternal) { // customer user
      String sapCustomerId = user.get().getSapCustomerId();

      /** Todo - start: Retrieve list of contact person assigned to this customer **/
      contactPersonIdList = contactPersonCustomerAssignmentRepository.findAllBySapCustomerNumber(sapCustomerId)
      .stream().map(x -> Long.valueOf(x.getContactPersonNumber())).collect(Collectors.toList());

      List<User> userList = userRepository.findByIdIn(contactPersonIdList);
      for (User u : userList) {
        contactPersons.add(new AuthResponseDTO.UserInfo(
          u.getId(),
          (u.getFirstName() + " " + u.getLastName()),
          u.getFullName(),
          u.getFirstName(),
          u.getLastName(),
          u.getUserType(),
          u.getUserStatus(),
          u.getEmail(),
          u.getPhone(),
          u.getAddress(),
          u.getFsAvatarNameOpt().getOrElse(""),
          null,
          null,
          u.getRoles()
        ));
      }
      /** Todo - end: Retrieve list of contact person assigned to this customer **/


      /** retrieve list id of sale person assigned to this customer **/
      userIdList = saleCustomerAssignmentRepository.findAllBySapCustomerNumber(sapCustomerId)
              .stream().map(x -> Long.valueOf(x.getInternalUserNumber())).collect(Collectors.toList());
    } else { // sale person
      /** retrieve list id of customer assigned to this sale person **/
      List<String> sapCustomerIdList =
              saleCustomerAssignmentRepository.findAllByInternalUserNumber(String.valueOf(user.get().getId()))
                      .stream().map(SaleCustomerAssignment::getSapCustomerNumber).collect(Collectors.toList());

      userIdList = userRepository.findAllBySapCustomerIdIn(sapCustomerIdList)
              .stream().map(User::getId).collect(Collectors.toList());
    }


//    logger.info(">> user id list values = {}", Arrays.toString(userIdList.toArray()));
//    logger.info(">> size of id list value = {}", userIdList.size());
    List<User> userList = userRepository.findByIdIn(userIdList);

    String credentialName = null;
    for (User u : userList) {

      List<AuthResponseDTO.SapCustomerInfoEmbedded> partyAddressList_ = null;
      if (u.getUserType().equals(UserType.EXTERNAL_USER)) {

        Optional<SapCustomer> sapCustomer = sapCustomerRepository.findByCustomer(u.getSapCustomerId());
        if (sapCustomer.isPresent()) {
          partyAddressList_ = new ArrayList<>();
          List<ShipToParty> shipToParties_db = shipToPartyRepository.findAllBySapCustomerId(sapCustomer.get().getId());
          for (ShipToParty shipToParty : shipToParties_db) {

            if (shipToParty.getCustomer().equals(u.getSapCustomerId())){
              credentialName = sapCustomer.get().getName1();
            }

            AuthResponseDTO.SapCustomerInfoEmbedded partyEntry = null;
            Optional<SapCustomer> sapCustomer_ = sapCustomerRepository.findByCustomer(shipToParty.getCustomer());
            if (sapCustomer_.isPresent() && (sapCustomer_.get().getShipToFlag().equals(false))) {
              partyEntry = AuthResponseDTO.SapCustomerInfoEmbedded.builder()
                      .Customer(sapCustomer_.get().getCustomer())
                      .Name1(sapCustomer_.get().getName1())
                      .Name2(sapCustomer_.get().getName2())
                      .Street(sapCustomer_.get().getStreet())
                      .HouseNumber(sapCustomer_.get().getHouseNumber())
                      .PostalCode(sapCustomer_.get().getPostalCode())
                      .City(sapCustomer_.get().getCity())
                      .Country(sapCustomer_.get().getCountry())
                      .CountryDesc(sapCustomer_.get().getCountryDesc())
                      .build();
            }
            if (partyEntry != null) {
              partyAddressList_.add(partyEntry);
            }
          }
        }
      }

      userCategories.add(new AuthResponseDTO.UserInfo(
              u.getId(),
              (credentialName != null) ? credentialName : u.getFirstName(),
              u.getFullName(),
              u.getFirstName(),
              u.getLastName(),
              u.getUserType(),
              u.getUserStatus(),
              u.getEmail(),
              u.getPhone(),
              u.getAddress(),
              u.getFsAvatarNameOpt().getOrElse(""),
              u.getSapCustomerId(),
              partyAddressList_,
              u.getRoles()
      ));
    }


    // Group Assignment
    Set<AuthResponseDTO.GroupInfo> groups = centralMapper.toGroupInfo(groupRepository.findAllByUsersId(user.get().getId()));
    // Group Assignment

    AuthResponseDTO authResponseDTO = AuthResponseDTO.builder()
            .id(user.get().getId())
            .fullName(user.get().getFullName())
            .firstName(user.get().getFirstName())
            .lastName(user.get().getLastName())
            .userStatus(user.get().getUserStatus())
            .userType(user.get().getUserType())
            .email(user.get().getEmail())
            .phone(user.get().getPhone())
            .sapCustomerId(user.get().getSapCustomerId())
            .address(user.get().getAddress())
            .avatarUrl(fileUploadManagement.getDownloadLink(user.get().getFsAvatarNameOpt().getOrElse("")))
            .page(user.get().getPage())
            .language(user.get().getLanguage())
            .username(user.get().getUsername())
            .roles(roles)
            .notifications(user.get().getNotifications())

            .userCategories(userCategories)
            .contactPersons(contactPersons)
            .groups(groups)
            .sapCustomerEmbedded(embedded_mainInfo)
            .partyAddressList(partyAddressList)
            .build();

    return Try.success(authResponseDTO).orElse(() -> Try.failure(new Exception("Failure when retrieve your profile")));

  }

  // auth space
  @Override
  public Try<User> getOne(Long id) {

    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    UserDetails userDetails = (UserDetails) authentication.getPrincipal();
    System.out.println(">>> Username: " + userDetails.getUsername());
    System.out.println(">>> User has authorities: " + userDetails.getAuthorities());

    if (userDetails.getAuthorities().stream().anyMatch(auth -> auth.getAuthority().equals(RoleName.ROLE_CUSTOMER.name()))) {
      System.out.println("You're CUSTOMER --> retrieve you own profile");
      return Try.of(() -> userRepository.findByUsername(userDetails.getUsername()).get())
              .orElse(() -> Try.failure(new Exception("Failure when find user by id: " + id)));
    } else {
      return Try.of(() -> userRepository.findById(id).get())
              .orElse(() -> Try.failure(new Exception("Failure when find user by id: " + id)));
    }
  }

  @Override
  public List<UserDataResponseDTO> list() {
    List<User> list_user = userRepository.findAll();
    List<User> new_user_list = new ArrayList<>();
    for (User u : list_user) {
//      logger.info("User role = {}", u.getRoles().toString());
      boolean add = true;
      for (Role role : u.getRoles()) {
        if (u.getUserStatus().equals(UserStatus.DEACTIVE)){
          add = false;
          break;
        }
        if (role.getRoleName().equals(RoleName.ROLE_IT_ADMIN)) {
          add = false;
          break;
        }
      }
      if (add) {
        new_user_list.add(u);
      }
    }

    return new_user_list.stream()
            .map(x -> {

              // Retrieve main info from mapstruct
              UserDataResponseDTO userDataResponseDTO = new UserDataResponseDTO();
              userDataResponseDTO = centralMapper.toUserDataResponseDTO(userDataResponseDTO, x);


              /** Todo - start: Retrieve list of contact person assigned to this customer **/
              List<UserDataResponseDTO.UserInfo> contactPersons = new ArrayList<>();
              if (x.getUserType().equals(UserType.EXTERNAL_USER)){

                List<Long> contactPersonIdList;
                String sapCustomerId = x.getSapCustomerId();
                if (sapCustomerId != null){

                  contactPersonIdList = contactPersonCustomerAssignmentRepository.findAllBySapCustomerNumber(sapCustomerId)
                  .stream().map(y -> Long.valueOf(y.getContactPersonNumber())).collect(Collectors.toList());

                  List<User> userList = userRepository.findByIdIn(contactPersonIdList);
                  for (User u : userList) {
                    contactPersons.add(new UserDataResponseDTO.UserInfo(
                      u.getId(),
                      u.getFullName(),
                      u.getFirstName(),
                      u.getLastName(),
                      u.getUserType(),
                      u.getUserStatus(),
                      u.getEmail(),
                      u.getPhone(),
                      u.getAddress(),
                      sapCustomerId
                    ));
                  }
                }

              }
              /** Todo - end: Retrieve list of contact person assigned to this customer **/


              // Retrieve user categories
              List<UserDataResponseDTO.UserInfo> userCategories = new ArrayList<>();
              List<Long> userIdList;

              if (x.getUserType().equals(UserType.EXTERNAL_USER)) { // customer user
                String sapCustomerId = x.getSapCustomerId();
                /** retrieve list id of sale person assigned to this customer **/
                userIdList = saleCustomerAssignmentRepository.findAllBySapCustomerNumber(sapCustomerId)
                        .stream().map(i -> Long.valueOf(i.getInternalUserNumber())).collect(Collectors.toList());
              } else { // sale person
                /** retrieve list id of customer assigned to this sale person **/
                List<String> sapCustomerIdList =
                        saleCustomerAssignmentRepository.findAllByInternalUserNumber(String.valueOf(x.getId()))
                                .stream().map(SaleCustomerAssignment::getSapCustomerNumber).collect(Collectors.toList());

                userIdList = userRepository.findAllBySapCustomerIdIn(sapCustomerIdList)
                        .stream().map(User::getId).collect(Collectors.toList());
              }

//              logger.info(">> user id list values = {}", Arrays.toString(userIdList.toArray()));
//              logger.info(">> size of id list value = {}", userIdList.size());
              List<User> userList = userRepository.findByIdIn(userIdList);
              for (User u : userList) {
                userCategories.add(new UserDataResponseDTO.UserInfo(
                        u.getId(),
                        u.getFullName(),
                        u.getFirstName(),
                        u.getLastName(),
                        u.getUserType(),
                        u.getUserStatus(),
                        u.getEmail(),
                        u.getPhone(),
                        u.getDivision(),
                        u.getSapCustomerId()
                ));
              }
              userDataResponseDTO.setContactPersons(contactPersons);
              userDataResponseDTO.setUserCategories(userCategories);
              userDataResponseDTO.setRoles(x.getRoles().stream().map(r -> r.getRoleName().name()).collect(Collectors.toList()));
              return userDataResponseDTO;

            }).collect(Collectors.toList());
  }

  @Override
  public List<UserDataResponseDTO> list_customer() {
    List<User> list_user = userRepository.findAll().stream().filter(x -> x.getUserType().equals(UserType.EXTERNAL_USER)).collect(Collectors.toList());

    return list_user.stream()
            .map(x -> {

              // Retrieve main info from mapstruct
              UserDataResponseDTO userDataResponseDTO = new UserDataResponseDTO();
              userDataResponseDTO = centralMapper.toUserDataResponseDTO(userDataResponseDTO, x);

              // Retrieve user categories
              List<UserDataResponseDTO.UserInfo> userCategories = new ArrayList<>();
              List<Long> userIdList;

              String sapCustomerId = x.getSapCustomerId();
              /** retrieve list id of sale person assigned to this customer **/
              userIdList = saleCustomerAssignmentRepository.findAllBySapCustomerNumber(sapCustomerId)
                      .stream().map(i -> Long.valueOf(i.getInternalUserNumber())).collect(Collectors.toList());

//              logger.info(">> user id list values = {}", Arrays.toString(userIdList.toArray()));
//              logger.info(">> size of id list value = {}", userIdList.size());
              List<User> userList = userRepository.findByIdIn(userIdList);
              for (User u : userList) {
                userCategories.add(new UserDataResponseDTO.UserInfo(
                        u.getId(),
                        u.getFullName(),
                        u.getFirstName(),
                        u.getLastName(),
                        u.getUserType(),
                        u.getUserStatus(),
                        u.getEmail(),
                        u.getPhone(),
                        u.getAddress(),
                        u.getSapCustomerId()
                ));
              }
              userDataResponseDTO.setUserCategories(userCategories);
              userDataResponseDTO.setRoles(x.getRoles().stream().map(r -> r.getRoleName().name()).collect(Collectors.toList()));
              return userDataResponseDTO;

            }).collect(Collectors.toList());
  }

  @Override
  @Transactional
  public Try<User> update_internal(UserInternalUpdateRequestDTO dto) {

    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    if (!authentication.isAuthenticated()) {
      return Try.failure(new Exception("Bạn không có bất cứ quyền hạn nào để thực hiện thao tác cập nhật"));
    }

    Optional<User> userResult = userRepository.findById(dto.getId());
    if (userResult.isEmpty()) {
      return Try.failure(new Exception("Failure when find user to update by id: " + dto.getId()));
    }

    User userUpdate = userResult.get();
    userUpdate.setFirstName(dto.getFirstName());
    userUpdate.setLastName(dto.getLastName());
    userUpdate.setUserStatus(UserStatus.valueOf(dto.getUserStatus()));
    userUpdate.setUsername(dto.getUsername());
    if (dto.getPassword() != null && !Objects.equals(dto.getPassword(), "")) {
      userUpdate.setPassword(passwordEncoder.encode(dto.getPassword()));
    }

    userUpdate.setEmail(dto.getEmail());
    userUpdate.setPhone(dto.getPhone());
    userUpdate.setAddress(dto.getAddress());
    userUpdate.setPage(Page.valueOf(dto.getPage()));
    userUpdate.setLanguage(Language.valueOf(dto.getLanguage()));

    userUpdate.getRoles().clear();
    Set<String> roleInDTO = dto.getRoles();
    Set<Role> roles = new HashSet<>();
    // roleInDTO need check before this process
    roleInDTO.forEach(
            role -> {
              switch (role) {
                case "ROLE_SALE_ADMIN":
                  Role ROLE_SALE_ADMIN = roleRepository.findByRoleName(RoleName.ROLE_SALE_ADMIN).get();
                  if (ROLE_SALE_ADMIN != null) roles.add(ROLE_SALE_ADMIN);
                  break;
                /*****/
                case "ROLE_SALE_PERSON":
                  Role ROLE_SALE_PERSON = roleRepository.findByRoleName(RoleName.ROLE_SALE_PERSON).get();
                  if (ROLE_SALE_PERSON != null) roles.add(ROLE_SALE_PERSON);
                  break;
                /*****/
                case "ROLE_IT_ADMIN":
                  Role ROLE_IT_ADMIN = roleRepository.findByRoleName(RoleName.ROLE_IT_ADMIN).get();
                  if (ROLE_IT_ADMIN != null) roles.add(ROLE_IT_ADMIN);
                  break;
              }
            }
    );

    if (roles.isEmpty()) {
      return Try.failure(new Exception("Người dùng cần được chỉ định quyền hạn"));
    }
    userUpdate.setRoles(roles);
    User userUpdated = userRepository.save(userUpdate);

    return Try.of(() -> userUpdated)
            .orElse(() -> Try.failure(new Exception("Cập nhật người dùng thất bại")));
  }


  @Override
  @Transactional
  public Try<User> update_external(UserExternalUpdateRequestDTO dto) {

    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    UserDetails userDetails = (UserDetails) authentication.getPrincipal();
    System.out.println(">>> Username: " + userDetails.getUsername());
    System.out.println(">>> User has authorities: " + userDetails.getAuthorities());

    Optional<User> userResult = userRepository.findById(dto.getId());
    if (userResult.isEmpty()) {
      return Try.failure(new Exception("Failure when find user to update by id: " + dto.getId()));
    }

    User userUpdate = userResult.get();
    userUpdate.setFirstName(dto.getFirstName());
    userUpdate.setLastName(dto.getLastName());
    userUpdate.setUserStatus(UserStatus.valueOf(dto.getUserStatus()));

    userUpdate.setUsername(dto.getUsername());
    if (dto.getPassword() != null && !Objects.equals(dto.getPassword(), "")) {
      userUpdate.setPassword(passwordEncoder.encode(dto.getPassword()));
    }
    userUpdate.setEmail(dto.getEmail());
    userUpdate.setPhone(dto.getPhone());
    userUpdate.setSapCustomerId(dto.getSapCustomerId());
    userUpdate.setAddress(dto.getAddress());
    userUpdate.setPage(Page.valueOf(dto.getPage()));
    userUpdate.setLanguage(Language.valueOf(dto.getLanguage()));

    User userUpdated_ = userRepository.save(userUpdate);

    if (!userResult.get().getRoles().contains(RoleName.ROLE_CUSTOMER_ORDER.toString())){

      /* TODO - Start: Logic make association between sale person and customer when instance update is Customer */
      logger.info(":: Logic make association between sale person and customer when instance update is Customer");
      // Step 1: remove previous assignment
      if (dto.getSalePersonAssignmentIds() == null || dto.getSalePersonAssignmentIds().size() <= 0) {
        return Try.failure(new Exception("Chỉ định ít nhất một người bán hàng cho khách hàng"));
      }
      saleCustomerAssignmentRepository.deleteBySapCustomerNumber(userResult.get().getSapCustomerId());

      // Step 2: assign again
      for (Long id : dto.getSalePersonAssignmentIds()) {
        val salePerson = userRepository.findByIdAndUserType(id, UserType.INTERNAL_USER);
        if (salePerson.isPresent()) {
          val saleCustomerAssignment = centralMapper.toSaleCustomerAssignment(
                  String.valueOf(salePerson.get().getId()), userUpdated_.getSapCustomerId());
          saleCustomerAssignment.setCreatedBy(userDetails.getUsername());
          logger.info(":: saleCustomerAssignment: {}", saleCustomerAssignment.toString());
          saleCustomerAssignmentRepository.save(saleCustomerAssignment);
        }
      }
      /* TODO - End: Logic make association between sale person and customer when instance update is Customer */

      /* TODO - Start: Logic make association between contact person and customer when instance update is Customer */
      // Step 1: remove previous assignment
      if (dto.getContactPersonAssignmentIds() == null){
        return Try.failure(new Exception("Chỉ định ít nhất một người liên hệ cho khách hàng"));
      }
      contactPersonCustomerAssignmentRepository.deleteBySapCustomerNumber(userResult.get().getSapCustomerId());

      // Step 2: assign again
      for (Long id: dto.getContactPersonAssignmentIds()){
        val contactPerson = userRepository.findByIdAndUserType(id, UserType.INTERNAL_USER);
        if (contactPerson.isPresent()){
          val contactPersonCustomerAssignment = centralMapper.toContactPersonCustomerAssignment(
                  String.valueOf(contactPerson.get().getId()), userUpdated_.getSapCustomerId());
          contactPersonCustomerAssignment.setCreatedBy(userDetails.getUsername());
          contactPersonCustomerAssignmentRepository.save(contactPersonCustomerAssignment);
        }
      }
      /* TODO - End: Logic make association between contact person and customer when instance update is Customer */

    }
    return Try.success(userUpdated_);
  }

  @Override
  public Try<User> delete_user(Long id) {

    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    UserDetails userDetails = (UserDetails) authentication.getPrincipal();
    System.out.println(">>> Username: " + userDetails.getUsername());
    System.out.println(">>> User has authorities: " + userDetails.getAuthorities());

    Optional<User> userResult = userRepository.findById(id);
    if (userResult.isEmpty()) {
      return Try.failure(new Exception("Failure when find user to delete by id: " + id));
    }

    if (userResult.get().getUserType().equals(UserType.EXTERNAL_USER)){
      saleCustomerAssignmentRepository.deleteBySapCustomerNumber(userResult.get().getSapCustomerId());
      contactPersonCustomerAssignmentRepository.deleteBySapCustomerNumber(userResult.get().getSapCustomerId());
    }

    // not really delete user: 1.set a random UUID for username | 2. status be DE_ACTIVE | 3. remove all role
    userResult.get().getRoles().clear();
    userResult.get().setUserStatus(UserStatus.DEACTIVE);
    userResult.get().setUsername(UUID.randomUUID().toString());

    userRepository.delete(userResult.get());

    return Try.of(userResult::get)
    .orElse(() -> Try.failure(new Exception("Xoá người dùng thất bại")));
  }


  @Override
  @Transactional
  public Try<User> update_customer(CustomerUpdateRequestDTO dto) {

    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    UserDetails userDetails = (UserDetails) authentication.getPrincipal();
    System.out.println(">>> Username: " + userDetails.getUsername());
    System.out.println(">>> User has authorities: " + userDetails.getAuthorities());

    Option<User> userResult = userRepository.findByUsername(userDetails.getUsername());
    if (!userResult.isDefined()) {
      return Try.failure(new Exception("Không tìm thấy người dùng: " + userDetails.getUsername()));
    }

    val userUpdate = centralMapper.toUserUpdate(userResult.get(), dto);
    Boolean hasChangedPassword = (dto.getCurrentPassword() != null && !dto.getCurrentPassword().equals("")) ||
            (dto.getNewPassword() != null && !dto.getNewPassword().equals(""));
    if (hasChangedPassword) {
      userUpdate.setPassword(passwordEncoder.encode(dto.getNewPassword()));
    }

    return Try.of(() -> userRepository.save(userUpdate))
            .orElse(() -> Try.failure(new Exception("Cập nhật thông tin thất bại")));
  }

  @Override
  @Transactional
  public Try<UserAvatarUpdatedDTO> uploadAvatar(Long userId, MultipartFile file) {
    return fileUploadManagement.startTransaction(tx ->
            Try.of(() -> {

              val newAvatarMetadata = tx
                      .saveImageWithPreprocessing(
                              file, ResourceType.USER_AVATAR,
                              (mpf, imageProcessingService) -> imageProcessingService.resizeImage(mpf, 512)
                      )
                      .getOrElseThrow(e -> {
                        if (e instanceof BaseError baseError && !baseError.isSystemError()) {
                          val msg = baseError.getMessage();
                          return new ErrorSingle(false, "Error saving User avatar: " + msg);
                        } else {
                          return e;
                        }
                      });

              val user = Option.ofOptional(userRepository.findById(userId))
                      .getOrElseThrow(() -> new ErrorSingle(false, userNotFoundError));

              if (user.getFsAvatarNameOpt().isDefined()) {
                val oldFsAvatarName = user.getFsAvatarNameOpt().get();

                val oldAvatarRemoved = fileUploadManagement.removeFile(oldFsAvatarName).get();

                if (!oldAvatarRemoved) {
                  throw new ErrorSingle(true, String.format(
                          "Error removing avatar on file system (%s). Most likely because the file no longer exist. This is a data consistency issue",
                          oldFsAvatarName));
                }
              }

              user.setFsAvatarName(newAvatarMetadata.getFsFileName());
              val updatedUser = userRepository.save(user);

              return new UserAvatarUpdatedDTO(updatedUser);

            })
    );
  }

  @Override
  @Transactional
  public Try<AttachmentResponseDTO> uploadFile(MultipartFile file, String resourceType) {
    return fileUploadManagement.startTransaction(tx ->
            Try.of(() -> {

              val newFile = tx
                      .saveFile(
                              file, ResourceType.valueOf(resourceType)
                      )
                      .getOrElseThrow(e -> {
                        if (e instanceof BaseError baseError && !baseError.isSystemError()) {
                          val msg = baseError.getMessage();
                          return new ErrorSingle(false, "Error saving File: " + msg);
                        } else {
                          return e;
                        }
                      });

              return AttachmentResponseDTO.builder()
                      .id(newFile.getId())
                      .nameFile(newFile.getFsFileName())
                      .resourceType(newFile.getResourceType().toString())
                      .isEnabled(newFile.getIsEnabled())
                      .build();

            })
    );
  }

  public List<AttachmentResponseDTO> listFiles(String resourceType) {
    List<ResourceMetadata> files = fileUploadManagement.listFiles(resourceType);
    return files.stream()
            .map(item ->  AttachmentResponseDTO.builder()
                    .id(item.getId())
                    .nameFile(item.getFsFileName())
                    .resourceType(item.getResourceType().toString())
                    .url(fileUploadManagement.getDownloadLink(item.getFsFileName()))
                    .isEnabled(item.getIsEnabled())
                    .build()
            )
            .collect(Collectors.toList());
  }

  public Try<Boolean> setEnabledFile(Long id, Boolean isEnabled) {
    return fileUploadManagement.setEnabledFileById(id, isEnabled);
  }

  public Try<Boolean> deleteFile(Long id) {
    return fileUploadManagement.deleteFileById(id);

  }


}//end class