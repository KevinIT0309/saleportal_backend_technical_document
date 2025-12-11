package com.ais.saleportal.service.endservice;

import com.ais.saleportal.service.manager.MaterialImageManagement;
import io.vavr.control.Try;
import org.springframework.stereotype.Service;

@Service
public class MaterialImageWebService {

   private final MaterialImageManagement materialImageManagement;

   public MaterialImageWebService(MaterialImageManagement materialImageManagement) {
      this.materialImageManagement = materialImageManagement;
   }

   public Try<MaterialImageManagement.FileDownloadDTO> loadMaterialImage(String materialNumber) {
      return materialImageManagement.loadMaterialImage(materialNumber);
   }

   public Try<MaterialImageManagement.FileDownloadDTO> loadSapMaterialImage(String materialCode) {
      return materialImageManagement.loadSapMaterialImage(materialCode);
   }
}
