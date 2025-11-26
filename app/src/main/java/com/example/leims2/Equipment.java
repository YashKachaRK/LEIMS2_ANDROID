package com.example.leims2;

public class Equipment {
    private String name;
    private String type;
    private String quantity;
    private String status;

    public Equipment(String name, String type, String quantity, String status) {
        this.name = name;
        this.type = type;
        this.quantity = quantity;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getQuantity() {
        return quantity;
    }

    public String getStatus() {
        return status;
    }
}
