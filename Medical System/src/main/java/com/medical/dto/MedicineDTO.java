package com.medical.dto;

public class MedicineDTO {
	private int medId;
    public int getMedId() {
		return medId;
	}
	public void setMedId(int i) {
		this.medId = i;
	}
	private String medName;
    private String medType;
    private String dosage;
    private double price;
    private int quantity;
    private String manufacturer;
    private String expiryDate;
    private String description;
    private String createdBy;
    private String status;

    
	public String getMedName() { return medName; }
    public void setMedName(String medName) { this.medName = medName; }

    public String getMedType() { return medType; }
    public void setMedType(String medType) { this.medType = medType; }

    public String getDosage() { return dosage; }
    public void setDosage(String dosage) { this.dosage = dosage; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }

    public String getExpiryDate() { return expiryDate; }
    public void setExpiryDate(String expiryDate) { this.expiryDate = expiryDate; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
    public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
}