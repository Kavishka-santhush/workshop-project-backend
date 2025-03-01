package com.omis.workshopManagementSystemOUSL.payload.response.job_responce;

import com.omis.workshopManagementSystemOUSL.payload.response.user_responce.userDetailsShortDTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AcknowledgementDTO {
    Long jobId;
    String itemType;
    String ItemBrand;
    String ItemSerialNumber;
    String ItemModel;
    String OtherAccessory;
    String DateOfReceived;
    String Fault;
    userDetailsShortDTO ContactPerson;
    userDetailsShortDTO AuthorizedPerson;
    String remarks;
    String currentStatus;
    Long jobNo;
}
