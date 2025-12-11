package com.ais.saleportal.service.validation;

import com.ais.saleportal.domain.User;
import com.ais.saleportal.domain.enumeration.Language;
import com.ais.saleportal.domain.enumeration.Page;
import com.ais.saleportal.domain.enumeration.UserStatus;
import com.ais.saleportal.domain.enumeration.UserType;
import com.ais.saleportal.dto.request.CustomerUpdateRequestDTO;
import com.ais.saleportal.dto.request.RegisterRequestDTO;
import com.ais.saleportal.dto.request.UserExternalUpdateRequestDTO;
import com.ais.saleportal.dto.request.UserInternalUpdateRequestDTO;
import com.ais.saleportal.repository.SapCustomerRepository;
import com.ais.saleportal.repository.UserRepository;
import io.vavr.control.Option;
import io.vavr.control.Try;
import lombok.val;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class UserValidation {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private SapCustomerRepository sapCustomerRepository;
    @Autowired
    private AuthenticationManager authenticationManager;

    // ================ LOGIC SPACE ================ //
    public static final Pattern VALID_EMAIL_ADDRESS_REGEX =
        Pattern.compile("^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,6}$", Pattern.CASE_INSENSITIVE);

    private static final Pattern VALID_PHONE_NUMBER_REGEX =
        Pattern.compile("-?\\d+(\\.\\d+)?");

    public static boolean validateEmail(String emailStr) {
        Matcher matcher = VALID_EMAIL_ADDRESS_REGEX.matcher(emailStr);
        return matcher.find();
    }

//    public boolean isNumeric(String strNum) {
//        if (strNum == null) {
//            return false;
//        }
//
//        return VALID_PHONE_NUMBER_REGEX.matcher(strNum).matches();
//    }

    // ================ BUSINESS SPACE ================ //

    public String validationRegister(RegisterRequestDTO dto){

        // firstName
        if (dto.getFirstName() == null){
            return "Họ tên không được để trống";
        }
//        if (dto.getFirstName().length() < 1 || dto.getFirstName().length() > 50){
//            return "Họ tên tối thiểu 1 ký tự và tối đa 50 ký tự";
//        }

        // userStatus
        if (dto.getUserStatus() == null){
            return "Phải xác định trạng thái người dùng";
        }
        if (!UserStatus.isMember(dto.getUserStatus())){
            return "Trạng thái người dùng không hợp lệ";
        }

        // userType
        if (dto.getUserType() == null){
            return "Phải xác định loại người dùng";
        }
        if (!UserType.isMember(dto.getUserType())){
            return "Loại người dùng không hợp lệ";
        }

        // username
        if (dto.getUsername() == null){
            return "Tên người dùng không được để trống";
        }
        if (dto.getUsername().length() < 3 || dto.getUsername().length() > 30){
            return "Tên người dùng tối thiểu 3 ký tự và tối đa 30 ký tự";
        }
        if (userRepository.findByUsername(dto.getUsername().toLowerCase()).isDefined()){
            return "Tên người dùng đã được sử dụng";
        }

        // password
        if (dto.getPassword() == null){
            return "Mật khẩu không được để trống";
        }
        if (dto.getPassword().length() < 6 || dto.getPassword().length() > 50){
            return "Mật khẩu tối thiểu 6 ký tự và tối đa 50 ký tự";
        }

        // email
//        if (dto.getEmail() == null){
//            return "Email không được để trống";
//        }
//        if (dto.getEmail().length() < 10 || dto.getEmail().length() > 40){
//            return "Email tối thiểu 10 ký tự và tối đa 40 ký tự";
//        }
//        if (!validateEmail(dto.getEmail())){
//            return "Định dạng email không hợp lệ";
//        }
//        if (userRepository.findByEmail(dto.getEmail().toLowerCase()).isDefined()){
//            return "Email đã được sử dụng";
//        }

        if (dto.getEmail() != null && !Objects.equals(dto.getEmail(), "")){
            if (!validateEmail(dto.getEmail())){
                return "Định dạng email không hợp lệ";
            }

            if (userRepository.findByEmail(dto.getEmail().toLowerCase()).isDefined()){
                return "Email đã được sử dụng";
            }
        }

        // phone
//        if (dto.getPhone() != null && dto.getPhone().length() > 0){
//            if (!isNumeric(dto.getPhone())){
//                return "Số điện thoại không hợp lệ";
//            }
//        }

        // sapCustomerId
        if (dto.getUserType().equals(UserType.EXTERNAL_USER.name())){
            if (dto.getSapCustomerId() == null){
                return "Không được bỏ trống mã khách hàng sap khi tạo khách hàng";
            }
            /* @Note: Comment this logic because we have additional requirement
             ROLE_CUSTOMER_ORDER will be added, and it can assign duplicate sapCustomerID in customer users
            */
//            if (userRepository.findAllBySapCustomerId(dto.getSapCustomerId()).size() > 0){
//                return "Sap Customer đã được chỉ định cho một user khác";
//            }
        }
        if (dto.getUserType().equals(UserType.INTERNAL_USER.name())){
            if (dto.getSapCustomerId() != null){
                return "Không được cung cấp mã khách hàng sap khi tạo nhân viên";
            }
        }

        // address: current no validation

        if (!dto.getRoles().contains("ROLE_CUSTOMER_ORDER")){
            // page
            if (dto.getPage() == null){
                return "Không được bỏ trống trang";
            }
            if (!Page.isMember(dto.getPage())){
                return "Trang không hợp lệ";
            }
        }

        // language
        if (dto.getLanguage() == null){
            return "Không được bỏ trống ngôn ngữ";
        }
        if (!Language.isMember(dto.getLanguage())){
            return "Ngôn ngữ không hợp lệ";
        }

        // role
        if (dto.getRoles() == null){
            return "Người dùng phải được xác định quyền hạn";
        }
        if (dto.getRoles().isEmpty()){
            return "Danh sách quyền hạn bị trống";
        }



        return "success";
    }

    public String validationUpdateInternal(UserInternalUpdateRequestDTO dto){

        // id
        if (dto.getId() == null){
            return "Phải cung cấp mã người dùng để thực hiện cập nhật";
        }

        Optional<User> userResult = userRepository.findById(dto.getId());
        if (userResult.isEmpty()){
            return "Không tìm thấy người dùng với id đã cung cấp";
        }
        if (!userResult.get().getUserType().equals(UserType.INTERNAL_USER)){
            return "Người dùng không phải INTERNAL USER";
        }

        // firstName
        if (dto.getFirstName() == null){
            return "Họ tên không được để trống";
        }
//        if (dto.getFirstName().length() < 1 || dto.getFirstName().length() > 50){
//            return "Họ tên tối thiểu 1 ký tự và tối đa 50 ký tự";
//        }


        // userStatus
        if (dto.getUserStatus() == null){
            return "Phải xác định trạng thái người dùng";
        }
        if (!UserStatus.isMember(dto.getUserStatus())){
            return "Trạng thái người dùng không hợp lệ";
        }

        // username
        if (dto.getUsername() == null){
            return "Tên người dùng không được để trống";
        }
        if (dto.getUsername().length() < 3 || dto.getUsername().length() > 30){
            return "Tên người dùng tối thiểu 3 ký tự và tối đa 30 ký tự";
        }
        Option<User>userChecking = userRepository.findByUsername(dto.getUsername());
        if (userChecking.isDefined()){
            if (!userChecking.get().getId().equals(dto.getId())){
                return "Tên người dùng đã được sử dụng";
            }
        }

        // password
        if (dto.getPassword() != null){
            if (dto.getPassword().length() > 0){
                if (dto.getPassword().length() < 6 || dto.getPassword().length() > 50){
                    return "Mật khẩu tối thiểu 6 ký tự và tối đa 50 ký tự";
                }
            }
        }

        // email
        if (dto.getEmail() != null && !Objects.equals(dto.getEmail(), "")){
            if (!validateEmail(dto.getEmail())){
                return "Định dạng email không hợp lệ";
            }
            userChecking = userRepository.findByEmail(dto.getEmail());
            if (userChecking.isDefined()){
                if (!userChecking.get().getId().equals(dto.getId())){
                    return "Email đã được sử dụng";
                }
            }
        }


        // phone
//        if (dto.getPhone() != null && dto.getPhone().length() > 0){
//            if (!isNumeric(dto.getPhone())){
//                return "Số điện thoại không hợp lệ";
//            }
//        }

        // address: currently no validation

        // page
        if (dto.getPage() == null){
            return "Không được bỏ trống trang";
        }
        if (!Page.isMember(dto.getPage())){
            return "Trang không hợp lệ";
        }

        // language
        if (dto.getLanguage() == null){
            return "Không được bỏ trống ngôn ngữ";
        }
        if (!Language.isMember(dto.getLanguage())){
            return "Ngôn ngữ không hợp lệ";
        }

        // role
        if (dto.getRoles() == null){
            return "Người dùng phải được xác định quyền hạn";
        }
        if (dto.getRoles().isEmpty()){
            return "Danh sách quyền hạn bị trống";
        }

        return "success";
    }

    public String validationUpdateExternal(UserExternalUpdateRequestDTO dto){

        // id
        if (dto.getId() == null){
            return "Phải cung cấp mã người dùng để thực hiện cập nhật";
        }

        Optional<User> userResult = userRepository.findById(dto.getId());
        if (userResult.isEmpty()){
            return "Không tìm thấy người dùng với id đã cung cấp";
        }
        if (!userResult.get().getUserType().equals(UserType.EXTERNAL_USER)){
            return "Người dùng không phải EXTERNAL USER";
        }

        // firstName
        if (dto.getFirstName() == null){
            return "Họ tên không được để trống";
        }
//        if (dto.getFirstName().length() < 1 || dto.getFirstName().length() > 50){
//            return "Họ tên tối thiểu 1 ký tự và tối đa 50 ký tự";
//        }

        // userStatus
        if (dto.getUserStatus() == null){
            return "Phải xác định trạng thái người dùng";
        }
        if (!UserStatus.isMember(dto.getUserStatus())){
            return "Trạng thái người dùng không hợp lệ";
        }

        // username
        if (dto.getUsername() == null){
            return "Tên người dùng không được để trống";
        }
        if (dto.getUsername().length() < 3 || dto.getUsername().length() > 30){
            return "Tên người dùng tối thiểu 3 ký tự và tối đa 30 ký tự";
        }
        Option<User>userChecking = userRepository.findByUsername(dto.getUsername());
        if (userChecking.isDefined()){
            if (!userChecking.get().getId().equals(dto.getId())){
                return "Tên người dùng đã được sử dụng";
            }
        }

        // password
        if (dto.getPassword() != null){
            if (dto.getPassword().length() > 0){
                if (dto.getPassword().length() < 6 || dto.getPassword().length() > 50){
                    return "Mật khẩu tối thiểu 6 ký tự và tối đa 50 ký tự";
                }
            }
        }

        // email
        if (dto.getEmail() != null && !Objects.equals(dto.getEmail(), "")){

            if (!validateEmail(dto.getEmail())){
                return "Định dạng email không hợp lệ";
            }
            userChecking = userRepository.findByEmail(dto.getEmail());
            if (userChecking.isDefined()){
                if (!userChecking.get().getId().equals(dto.getId())){
                    return "Email đã được sử dụng";
                }
            }
        }

        // phone
//        if (dto.getPhone() != null && dto.getPhone().length() > 0){
//            if (!isNumeric(dto.getPhone())){
//                return "Số điện thoại không hợp lệ";
//            }
//        }

        // sapCustomerId
        if (dto.getSapCustomerId() == null){
            return "Cần cung cấp mã khách hàng sap";
        }
        val sapCustomer = sapCustomerRepository.findByCustomer(dto.getSapCustomerId());
        if (sapCustomer.isEmpty()){
            return "Không tìm thấy khách hàng với mã sap cung cấp";
        }

        // address: currently no validation

        // language
        if (dto.getLanguage() == null){
            return "Không được bỏ trống ngôn ngữ";
        }
        if (!Language.isMember(dto.getLanguage())){
            return "Ngôn ngữ không hợp lệ";
        }

        /* @Note: Comment this logic because we have additional requirement
         ROLE_CUSTOMER_ORDER will be added, and it can assign duplicate sapCustomerID in customer users
        */
//        boolean isConflict = false;
//        List<User> userListBySapCustomer = userRepository.findAllBySapCustomerId(dto.getSapCustomerId());
//        if (userListBySapCustomer.size() > 0){
//            for (User user: userListBySapCustomer){
//                if (!user.getId().equals(dto.getId())){
//                    isConflict = true;break;
//                }
//            }
//        }
//        if (isConflict == true){
//            return "Sap Customer đã được chỉ định cho một user khác";
//        }

//        User user = userRepository.findBySapCustomerId(dto.getSapCustomerId()).orElse(null);
//        if (user != null){
//            if (!user.getId().equals(dto.getId())){
//                return "Sap Customer đã được chỉ định cho một user khác";
//            }
//        }

        return "success";
    }


    public String validationUpdateCustomer(CustomerUpdateRequestDTO dto){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        System.out.println(">>> Username: " + userDetails.getUsername());
        System.out.println(">>> User has authorities: " + userDetails.getAuthorities());

        Option<User> userResult = userRepository.findByUsername(userDetails.getUsername());
        if (!userResult.isDefined()){
            return "Không được phép";
        }

        // firstName
        if (dto.getFirstName() == null){
            return "Họ tên không được để trống";
        }
//        if (dto.getFirstName().length() < 1 || dto.getFirstName().length() > 50){
//            return "Họ tên tối thiểu 1 ký tự và tối đa 50 ký tự";
//        }

        // email
        if (dto.getEmail() != null && !Objects.equals(dto.getEmail(), "")){
            if (!validateEmail(dto.getEmail())){
                return "Định dạng email không hợp lệ";
            }
            Option<User> userChecking = userRepository.findByEmail(dto.getEmail());
            if (userChecking.isDefined()){
                if (!userChecking.get().getId().equals(userResult.get().getId())){
                    return "Email đã được sử dụng";
                }
            }
        }

        // phone
//        if (dto.getPhone() != null && dto.getPhone().length() > 0){
//            if (!isNumeric(dto.getPhone())){
//                return "Số điện thoại không hợp lệ";
//            }
//        }

        // address: currently no validation

        // language
        if (dto.getLanguage() == null){
            return "Không được bỏ trống ngôn ngữ";
        }
        if (!Language.isMember(dto.getLanguage())){
            return "Ngôn ngữ không hợp lệ";
        }

        // password

        Boolean hasChangedPassword = (dto.getCurrentPassword() != null && !dto.getCurrentPassword().equals("")) ||
            (dto.getNewPassword() != null && !dto.getNewPassword().equals(""));

        if (hasChangedPassword) {
            try {
                Authentication authentication_ = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(userDetails.getUsername(), dto.getCurrentPassword())
                );
            } catch (AuthenticationException exception){
                return "Mật khẩu hiện tại không chính xác";
            }

            if (dto.getNewPassword() == null){
                return "Mật khẩu mới không được để trống";
            }
            if (dto.getNewPassword().length() < 6 || dto.getNewPassword().length() > 50){
                return "Mật khẩu mới tối thiểu 6 ký tự và tối đa 50 ký tự";
            }
        }

        return "success";
    }


}
