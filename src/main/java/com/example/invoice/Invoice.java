package com.example.invoice;

import jakarta.persistence.*;

@Entity
public class Invoice {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int invoiceId;
	
    private String name;
    private String date;
    private String status;

    public int getInvoiceId(){ return invoiceId; }
    public void setInvoiceId(int id){ this.invoiceId=id; }

    public String getName(){ return name; }
    public void setName(String n){ this.name=n; }

    public String getDate(){ return date; }
    public void setDate(String d){ this.date=d; }

    public String getStatus(){ return status; }
    public void setStatus(String s){ this.status=s; }
}
