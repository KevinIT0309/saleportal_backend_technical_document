package com.ais.saleportal.service.resource.impl;

import com.ais.saleportal.domain.enumeration.ObjectType;
import com.ais.saleportal.dto.response.FileUploadResponseDTO;
//import com.ais.saleportal.service.resource.FileStorageService;
import com.ais.saleportal.service.resource.FileUploadService;
import io.vavr.control.Try;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FileUploadServiceImpl implements FileUploadService {

//    @Autowired private FileStorageService fileStorageService;

    @Override
    public Try<FileUploadResponseDTO> upLoadSingleFile(MultipartFile file, ObjectType objectType, Long objectId) {
//        return fileStorageService.storageFile(file,objectType,objectId);
        return null;
    }
}
