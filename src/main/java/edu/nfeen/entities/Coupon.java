package edu.nfeen.entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "coupons")
public class Coupon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code")
    private String code;

    @Column(name = "discount")
    private Double discount;

    @ManyToMany(mappedBy = "couponList")
    private List<Client> clientList;
}
