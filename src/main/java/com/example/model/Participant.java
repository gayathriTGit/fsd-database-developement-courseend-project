package com.example.model;

public class Participant {

    int Id;
    String fullName;
    String address;
    String cityState;
    String email;
    String phone;
    int batchId;
    String batchInfo;

    public Participant(String fullName, String address, String cityState, String email, String phone) {
        this.fullName = fullName;
        this.address = address;
        this.cityState = cityState;
        this.email = email;
        this.phone = phone;
    }

    public Participant(int participantId, String fullName, String email, String batchInfo) {
        this.Id = participantId;
        this.fullName = fullName;
        this.email = email;
        this.batchInfo = batchInfo;
    }

    public Participant(String fullName, String address,
                       String cityState, String email, String phone, int batchId) {
        this.fullName = fullName;
        this.address = address;
        this.cityState = cityState;
        this.email = email;
        this.phone = phone;
        this.batchId = batchId;
    }

    public Participant(int participantId, String fullName, String address,
                       String cityState, String email, String phone, int batchId) {
        this.Id = participantId;
        this.fullName = fullName;
        this.address = address;
        this.cityState = cityState;
        this.email = email;
        this.phone = phone;
        this.batchId = batchId;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        this.Id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCityState() {
        return cityState;
    }

    public void setCityState(String cityState) {
        this.cityState = cityState;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getBatchId() {
        return batchId;
    }

    public void setBatchId(int batchId) {
        this.batchId = batchId;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getBatchInfo() {
        return batchInfo;
    }

    public void setBatchInfo(String batchInfo) {
        this.batchInfo = batchInfo;
    }
}
