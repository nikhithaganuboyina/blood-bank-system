package com.bloodbank.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "donations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Donation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "donor_id", nullable = false)
    private Donor donor;

    private LocalDate donationDate = LocalDate.now();

    @Column(nullable = false)
    private String bloodGroup;

    @Column(nullable = false)
    private Integer unitsDonated;

    @Column(nullable = false)
    private String status = "COMPLETED"; // e.g., PENDING, COMPLETED, CANCELLED
}
