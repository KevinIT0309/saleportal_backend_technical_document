//package com.ais.saleportal.service.resource.impl;
//
//import com.ais.saleportal.configuration.PropertiesFileConfig;
//import com.ais.saleportal.domain.Resource;
//import com.ais.saleportal.domain.enumeration.ObjectType;
//import com.ais.saleportal.dto.response.FileUploadResponseDTO;
//import com.ais.saleportal.exception.FileStorageException;
//import com.ais.saleportal.repository.ResourceRepository;
//import com.ais.saleportal.service.resource.FileStorageService;
//import com.ais.saleportal.util.ConvertUnicodeUtil;
//import com.ais.saleportal.util.UUIDUtil;
//import io.vavr.control.Try;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.stereotype.Service;
//import org.springframework.util.StringUtils;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.File;
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.nio.file.Paths;
//import java.nio.file.StandardCopyOption;
//import java.util.Arrays;
//import java.util.List;
//import java.util.Objects;
//
//@Service
//public class FileStorageServiceImpl implements FileStorageService {
//
//    private final Logger logger = LoggerFactory.getLogger(this.getClass());
//
//    @Autowired
//    private ResourceRepository resourceRepository;
//
//    @Value("${file.storage-dir}")
//    private String PATH_ROOT;
//
//    private final UUIDUtil uuidUtil;
//    private final ConvertUnicodeUtil convertUnicodeUtil;
//    private final PropertiesFileConfig propertiesFileConfig;
//    private final Path fileStorageLocation;
//
////    @Autowired
//    public FileStorageServiceImpl(UUIDUtil uuidUtil, ConvertUnicodeUtil convertUnicodeUtil, PropertiesFileConfig propertiesFileConfig){
//        this.uuidUtil = uuidUtil;
//        this.convertUnicodeUtil = convertUnicodeUtil;
//        this.propertiesFileConfig = propertiesFileConfig;
//
//        this.fileStorageLocation = Paths.get(propertiesFileConfig.getStorageDir()).toAbsolutePath().normalize();
//
//        try {
//            Files.createDirectories(this.fileStorageLocation);
//        }
//        catch (Exception ex) {
//            throw new FileStorageException("Could not create the directory where the uploaded files will be stored.",ex);
//        }
//    }
//
//
//    @Override
//    public Try<FileUploadResponseDTO> storageFile(MultipartFile file, ObjectType objectType, Long objectId) {
//
//        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
//        System.out.println(">>> Username: " + userDetails.getUsername());
//        System.out.println(">>> User has authorities: " + userDetails.getAuthorities());
//        // check file content
//        if (file.isEmpty()) {
//            return Try.failure(new Exception("Detected file is empty, please check again"));
//        }
//        // check file name
//        String fileName = StringUtils.cleanPath(Objects.requireNonNull(file.getOriginalFilename()));
//        if (fileName.contains("..")){
//            return Try.failure(new Exception("File illegal"));
//        }
//        // check file type
//        if (! checkTypeFile(getSuffixes(fileName))){
//            return Try.failure(new Exception("File Format Invalid"));
//        }
//
//        // check available of directory align with Object Type -> if not exist: create new
//        generateFolderFoodImage(objectType);
//        String fileNameUUID = uuidUtil.generatorUUID() + "." + getSuffixes(fileName);
//
//        Resource resource = new Resource(
//                fileNameUUID,
//                objectType,
//                objectId,
//                "/resources/files/"+ objectType + "/" + fileNameUUID
//        );
//        resource.setCreatedBy(userDetails.getUsername());
//        resourceRepository.save(resource);
//
//        return Try.of(() -> {
//            String pathSave = propertiesFileConfig.getStorageDir() + objectType.name();
//            Path targetLocation = Paths.get(pathSave).resolve(fileNameUUID);
//            Files.copy(file.getInputStream(),targetLocation, StandardCopyOption.REPLACE_EXISTING);
//
//            return new FileUploadResponseDTO(fileName,file.getSize(),"/resources/files/"+ objectType + "/" + fileNameUUID);
//
//        });
//    }
//
//    public Boolean generateFolderFoodImage(ObjectType objectType) {
//        String path = propertiesFileConfig.getStorageDir() + objectType.name();
//        File directory = new File(path);
//        if (!directory.exists()) {
//            return directory.mkdirs();
//        }
//        return true;
//    }
//
//
//    // TODO : =========================================== SUPPORT
//    public String getSuffixes(String fileName) {
//        String[] suf = fileName.split("\\.");
//        return suf[(suf.length - 1)];// Type Format
//    }
//    public Boolean checkTypeFile(String type){
//        return type.equalsIgnoreCase("png")
//                || type.equalsIgnoreCase("jpg")
//                || type.equalsIgnoreCase("jpeg");
//    }
//
//}
