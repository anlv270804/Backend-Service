package com.lean2708.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "tbl_address")
@Entity
public class AddressEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    @Column(name = "apartment_Number")
     String apartmentNumber;

    @Column(name = "floor")
     String floor;

    @Column(name = "building")
     String building;

    @Column(name = "street_number")
     String streetNumber;

    @Column(name = "street")
     String street;

    @Column(name = "city")
     String city;

    @Column(name = "country")
     String country;

    @Column(name = "address_type")
     Integer addressType;

    @Column(name = "created_at", length = 255)
    @Temporal(TemporalType.TIMESTAMP)
    @CreationTimestamp
     Date createdAt;

    @Column(name = "updated_at", length = 255)
    @Temporal(TemporalType.TIMESTAMP)
    @UpdateTimestamp
     Date updatedAt;

    @Column(name = "user_id")
    private Long userId;
}
