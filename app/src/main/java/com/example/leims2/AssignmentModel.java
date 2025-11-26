package com.example.leims2;

public class AssignmentModel {

    private int id;            // assign_history id
    private int equipId;       // equipment_data id
    private String equipName;
    private String username;
    private String userCode;
    private String userContact;
    private String assignDate;
    private String returnDate;

    public AssignmentModel(int id, int equipId, String equipName, String username,
                           String userCode, String userContact, String assignDate, String returnDate) {
        this.id = id;
        this.equipId = equipId;
        this.equipName = equipName;
        this.username = username;
        this.userCode = userCode;
        this.userContact = userContact;
        this.assignDate = assignDate;
        this.returnDate = returnDate;
    }

    // Getters
    public int getId() { return id; }
    public int getEquipId() { return equipId; }
    public String getEquipName() { return equipName; }
    public String getUsername() { return username; }
    public String getUserCode() { return userCode; }
    public String getUserContact() { return userContact; }
    public String getAssignDate() { return assignDate; }
    public String getReturnDate() { return returnDate; }

    // Setters (optional)
    public void setEquipName(String equipName) { this.equipName = equipName; }
    public void setUsername(String username) { this.username = username; }
}
