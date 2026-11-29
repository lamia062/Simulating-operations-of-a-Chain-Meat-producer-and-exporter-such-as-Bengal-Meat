package com.example.modelClass;

import java.util.Objects;

public class RawMaterial {

    private String materialName;
    private double quantity;

    public RawMaterial(String materialName, double quantity) {
        this.materialName = materialName;
        this.quantity = quantity;
    }

    public String getMaterialName() {
        return materialName;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "RawMaterial{" +
                "materialName='" + materialName + '\'' +
                ", quantity=" + quantity +
                '}';
    }
    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if(o==null || getClass()!= o.getClass()) return false;
        ProductionTask that = (RawMaterial) o;
        return java.util.Objects.equals(materialName,that.materialName);

    }
    @Override
    public int hashCode(){
        return Objects.hash(materialName);
    }
}
