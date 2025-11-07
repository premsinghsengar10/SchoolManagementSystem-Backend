package com.manhattan.bean;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name = "fees")
public class Fees {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String adminNo; // Links to Student's adminNo
    private double totalFees;
    private double feesPaid;
    private double balance;
    private String month; // e.g., "June", "July"
    private String status; // e.g., "Paid", "Pending", "Unpaid"

    /**
     * Calculates the balance and sets the status based on payment.
     * This method should be called before saving the entity.
     */
    public void calculateBalanceAndStatus() {
        this.balance = this.totalFees - this.feesPaid;
        
        if (this.balance <= 0) {
            this.status = "Paid";
            this.balance = 0; // Ensure balance doesn't go negative
        } else if (this.feesPaid > 0) {
            this.status = "Pending"; // Indicates partial payment
        } else {
            this.status = "Unpaid";
        }
    }
}