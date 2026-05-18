package com.example.NTT_SERVICE_PROVISIONING.Model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SummaryTable {

    private String orderNo;
    private String customerName;
    private String circuitID;
    private String aEndLocation;
    private String bEndLocation;
    private String BW;
    private String stage;



    // Getters
    public String getOrderNo() { return orderNo; }
    public String getCustomerName() { return customerName; }
    public String getCircuitID() { return circuitID; }
    public String getAEndLocation() { return aEndLocation; }
    public String getBEndLocation() { return bEndLocation; }
    public String getBW() { return BW; }
    public String getStage() { return stage; }

}
