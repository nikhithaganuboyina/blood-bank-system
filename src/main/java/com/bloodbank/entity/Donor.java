package com.bloodbank.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "donors")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Donor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @NotBlank(message = "Blood group is mandatory")
    @Column(nullable = false)
    private String bloodGroup;

    private LocalDate dateOfBirth;

    private String gender;

    @NotBlank(message = "Contact number is mandatory")
    @Pattern(regexp = "^\\d{10}$", message = "Contact number must be 10 digits")
    @Column(nullable = false, unique = true)
    private String contactNumber;

    private String address;

    @NotBlank(message = "City is mandatory")
    @Column(nullable = false)
    private String city;

    private String area;

    private Boolean isAvailable = true;

    private LocalDate lastDonationDate;

    @OneToOne(mappedBy = "donor", cascade = CascadeType.ALL)
    private MedicalHistory medicalHistory;

    @OneToMany(mappedBy = "donor", cascade = CascadeType.ALL)
    private List<Donation> donations;
}
