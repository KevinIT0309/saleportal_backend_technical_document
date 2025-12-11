package com.ais.saleportal.service.manager;

import com.ais.saleportal.domain.F4HelpField;
import com.ais.saleportal.domain.F4HelpPossibleEntry;
import com.ais.saleportal.domain.enumeration.ObjectType;
import com.ais.saleportal.dto.request.F4HelpFieldCreateRequestDTO;
import com.ais.saleportal.dto.request.F4HelpPossibleEntryCreateRequestDTO;
import com.ais.saleportal.errors.ErrorSingle;
import com.ais.saleportal.repository.F4HelpFieldRepository;
import com.ais.saleportal.repository.F4HelpPossibleEntryRepository;
import io.vavr.collection.List;
import io.vavr.control.Try;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.val;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;

@Service
public class MasterSettingManagement {

    private final F4HelpFieldRepository f4HelpFieldRepository;
    private final F4HelpPossibleEntryRepository f4HelpPossibleEntryRepository;

    public MasterSettingManagement(F4HelpFieldRepository f4HelpFieldRepository, F4HelpPossibleEntryRepository f4HelpPossibleEntryRepository) {
        this.f4HelpFieldRepository = f4HelpFieldRepository;
        this.f4HelpPossibleEntryRepository = f4HelpPossibleEntryRepository;
    }

    @Transactional
    public List<F4HelpFieldBO> listF4Help() {
        val res = List.ofAll(f4HelpFieldRepository.findAll())
           .groupBy(F4HelpField::getObjectType)
           .map(tup -> new F4HelpFieldBO(
              tup._1,
              tup._2.map(dbField -> new F4HelpFieldBO.Field(
                 dbField,
                 List.ofAll(dbField.getF4HelpPossibleEntries())))));
        return res.toList();
    }


    public Try<F4HelpField> create(F4HelpFieldCreateRequestDTO dto) {
        val f4HelpPossibleField = new F4HelpField();

        f4HelpPossibleField.setObjectType(dto.getObjectType());
        f4HelpPossibleField.setFieldName(dto.getFieldName());
        f4HelpPossibleField.setFieldDescription(dto.getFieldDescription());

        val now = Instant.now();
        f4HelpPossibleField.setCreatedBy("SAP_SYSTEM");
        f4HelpPossibleField.setCreatedDate(now);
        f4HelpPossibleField.setLastModifiedBy("");
        f4HelpPossibleField.setLastModifiedDate(now);

        return Try.of(() -> f4HelpFieldRepository.save(f4HelpPossibleField))
            .orElse(() -> Try.failure(new Exception("Failure when save f4 help field")));
    }

    public Try<F4HelpPossibleEntry> create(F4HelpPossibleEntryCreateRequestDTO dto) {
        Optional<F4HelpField> parent = f4HelpFieldRepository.findById(dto.getParentID());
        if (parent.isEmpty()){
            return Try.failure(new Exception("Not found f4 help field with id = " + dto.getParentID()));
        }

        val f4HelpPossibleEntry = new F4HelpPossibleEntry();
        f4HelpPossibleEntry.setEntryValue(dto.getEntryValue());
        f4HelpPossibleEntry.setEntryDescription(dto.getEntryDescription());
        f4HelpPossibleEntry.setF4HelpField(parent.get());

        val now = Instant.now();
        f4HelpPossibleEntry.setCreatedBy("SAP_SYSTEM");
        f4HelpPossibleEntry.setCreatedDate(now);
        f4HelpPossibleEntry.setLastModifiedBy("");
        f4HelpPossibleEntry.setLastModifiedDate(now);

        return Try.of(() -> f4HelpPossibleEntryRepository.save(f4HelpPossibleEntry))
            .orElse(() -> Try.failure(new Exception("Failure when save f4 help entry")));
    }

    @Transactional
    public Try<Boolean> deleteF4HelpField(Long id) {
        return Try.of(() -> {
            val f4HelpFieldOpt = f4HelpFieldRepository.findById(id);
            if (f4HelpFieldOpt.isPresent()) {
                val f4HelpField =f4HelpFieldOpt.get();
                f4HelpPossibleEntryRepository.deleteAllByF4HelpFieldId(f4HelpField.getId());
                f4HelpFieldRepository.delete(f4HelpField);
                return true;
            } else {
                throw new ErrorSingle(false, "Master Setting field not found");
            }
        });
    }

    @Transactional
    public Try<Boolean> deleteF4HelpPossibleEntry(Long id) {
        return Try.of(() -> {
            val f4HelpPossibleEntryOpt = f4HelpPossibleEntryRepository.findById(id);
            if (f4HelpPossibleEntryOpt.isPresent()) {
                val f4HelpPossibleEntry = f4HelpPossibleEntryOpt.get();
                f4HelpPossibleEntryRepository.delete(f4HelpPossibleEntry);
                return true;
            } else {
                throw new ErrorSingle(false, "Master Setting possible entry not found");
            }
        });
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class F4HelpFieldBO {
        private ObjectType objectType;

        private List<Field> fields;

        @Data
        @AllArgsConstructor
        @NoArgsConstructor
        public static class Field {
            private F4HelpField f4HelpField;
            private List<F4HelpPossibleEntry> entries;
        }

    }
}
