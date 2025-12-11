package com.ais.saleportal.service.endservice;

import com.ais.saleportal.domain.F4HelpPossibleEntry;
import com.ais.saleportal.domain.F4HelpField;
import com.ais.saleportal.domain.enumeration.ObjectType;
import com.ais.saleportal.dto.request.F4HelpPossibleEntryCreateRequestDTO;
import com.ais.saleportal.dto.request.F4HelpFieldCreateRequestDTO;
import com.ais.saleportal.service.manager.MasterSettingManagement;
import io.vavr.collection.List;
import io.vavr.control.Try;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Service;

@Service
public class MasterSettingService {

    private final MasterSettingManagement masterSettingManagement;

    private final DTOMapper dtoMapper;

    public MasterSettingService(MasterSettingManagement masterSettingManagement, DTOMapper dtoMapper) {
        this.masterSettingManagement = masterSettingManagement;
        this.dtoMapper = dtoMapper;
    }

    public List<F4HelpFieldDTO> listF4Help() {
        return masterSettingManagement.listF4Help()
           .map(dtoMapper::toF4HelpFieldDTO);
    }

    public Try<F4HelpField> create(F4HelpFieldCreateRequestDTO dto) {
        return masterSettingManagement.create(dto);
    }

    public Try<F4HelpPossibleEntry> create(F4HelpPossibleEntryCreateRequestDTO dto) {
        return masterSettingManagement.create(dto);
    }

    public Try<Boolean> deleteF4HelpField(Long id) {
        return masterSettingManagement.deleteF4HelpField(id);
    }

    public Try<Boolean> deleteF4HelpPossibleEntry(Long id) {
        return masterSettingManagement.deleteF4HelpPossibleEntry(id);
    }


    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class F4HelpFieldDTO {
        private ObjectType objectType;

        private List<Field> fields;

        @Data
        @AllArgsConstructor
        @NoArgsConstructor
        public static class Field {
            private Long id;
            private String fieldName;
            private String fieldDescription;

            private List<PossibleEntry> possibleEntries;

            @Data
            @AllArgsConstructor
            @NoArgsConstructor
            public static class PossibleEntry {
                private Long id;
                private String entryValue;
                private String entryDescription;
            }

        }
    }

    @Mapper(componentModel = "spring")
    public static abstract class DTOMapper {

        @Mapping(target = "fields", expression = "java( toFields(bo) )")
        public abstract F4HelpFieldDTO toF4HelpFieldDTO(MasterSettingManagement.F4HelpFieldBO bo);

        public List<F4HelpFieldDTO.Field> toFields(MasterSettingManagement.F4HelpFieldBO bo) {
            return bo.getFields().map(field -> this.toField(field.getF4HelpField()));
        }

        @Mapping(target = "possibleEntries", expression = "java( toPossibleEntries(dbField) )")
        public abstract F4HelpFieldDTO.Field toField(F4HelpField dbField);

        public List<F4HelpFieldDTO.Field.PossibleEntry> toPossibleEntries(F4HelpField dbField) {
            return List.ofAll(dbField.getF4HelpPossibleEntries())
               .map(this::toPossibleEntry);
        }

        public abstract F4HelpFieldDTO.Field.PossibleEntry toPossibleEntry(F4HelpPossibleEntry dbEntry);


    }
}
