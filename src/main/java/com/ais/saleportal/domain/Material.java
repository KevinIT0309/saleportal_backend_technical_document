package com.ais.saleportal.domain;


import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/*
 *** Created by DuyKhanh
 */
@Entity
@Table(name = "materials")
public class Material extends AbstractAuditingEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull @NotBlank
    @Column(name = "material_number", unique = true, nullable = false)
    private String materialNumber;

    @NotNull @NotBlank
    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description", nullable = false)
    private String description;

    @NotNull @NotBlank
    @Column(name = "unit_of_measure", nullable = false)
    private String unitOfMeasure;

    @Column(name = "net_weight")
    private String netWeight;

    @Column(name = "weight_unit")
    private String weightUnit;

    @Column(name = "gross_weight")
    private String grossWeight;


    @Column(name = "fs_image_name")
    private String fsImageName;

    /***********************************************************/
    public Material() {
    }

    public Material(String materialNumber, String name, String description, String unitOfMeasure, String netWeight, String weightUnit, String grossWeight) {
        this.materialNumber = materialNumber;
        this.name = name;
        this.description = description;
        this.unitOfMeasure = unitOfMeasure;
        this.netWeight = netWeight;
        this.weightUnit = weightUnit;
        this.grossWeight = grossWeight;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMaterialNumber() {
        return materialNumber;
    }

    public void setMaterialNumber(String materialNumber) {
        this.materialNumber = materialNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getUnitOfMeasure() {
        return unitOfMeasure;
    }

    public void setUnitOfMeasure(String unitOfMeasure) {
        this.unitOfMeasure = unitOfMeasure;
    }

    public String getNetWeight() {
        return netWeight;
    }

    public void setNetWeight(String netWeight) {
        this.netWeight = netWeight;
    }

    public String getWeightUnit() {
        return weightUnit;
    }

    public void setWeightUnit(String weightUnit) {
        this.weightUnit = weightUnit;
    }

    public String getGrossWeight() {
        return grossWeight;
    }

    public void setGrossWeight(String grossWeight) {
        this.grossWeight = grossWeight;
    }

    @Override
    public String toString() {
        return "Material{" +
                "id=" + id +
                ", materialNumber='" + materialNumber + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", unitOfMeasure='" + unitOfMeasure + '\'' +
                ", netWeight='" + netWeight + '\'' +
                ", weightUnit='" + weightUnit + '\'' +
                ", grossWeight='" + grossWeight + '\'' +
                '}';
    }

    public String getFsImageName() {
        return fsImageName;
    }

    public void setFsImageName(String fsImageName) {
        this.fsImageName = fsImageName;
    }
}
