package com.omis.workshopManagementSystemOUSL.models.type;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "invoice_type")
public class InvoiceType extends Type {
}
