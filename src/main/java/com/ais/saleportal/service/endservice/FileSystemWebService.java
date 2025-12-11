package com.ais.saleportal.service.endservice;

import com.ais.saleportal.service.manager.FileUploadManagement;
import com.ais.saleportal.service.manager.FileUploadManagement.FileDownloadDTO;
import io.vavr.control.Try;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FileSystemWebService {

   private final FileUploadManagement fileUploadManagement;

   public FileSystemWebService(FileUploadManagement fileUploadManagement) {
      this.fileUploadManagement = fileUploadManagement;
   }

   public Try<FileDownloadDTO> loadFile(String downloadId) {
      return fileUploadManagement.loadFile(downloadId);
   }

   public List<String> listFileSystemByDirectory(String directory){
      return fileUploadManagement.listFileSystemByDirectory(directory);
   }

   public Try<FileDownloadDTO> loadMaterialFile(String materialCode) {
      return fileUploadManagement.loadMaterialFile(materialCode);
   }



}
