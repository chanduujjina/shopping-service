package com.example.Ikea.entity;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class PurchasedItem {
	
	private Integer productId;
	private String productName;
	private int purchasedQuantity;

}
