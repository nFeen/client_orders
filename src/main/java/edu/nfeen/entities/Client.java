package edu.nfeen.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "clients")
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "email")
    private String email;

    @Column(name = "registration_date")
    private LocalDate registrationDate;

    @OneToOne(mappedBy = "client", cascade = CascadeType.PERSIST, orphanRemoval = true)
    private Profile profile;

    @OneToMany(mappedBy = "client")
    private List<Order> orderList;

    @ManyToMany
    @JoinTable(
            name = "client_coupons",
            joinColumns = @JoinColumn(name = "client_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "coupon_id", referencedColumnName = "id")
    )
    private List<Coupon> couponList;

    public Client() {
    }

    public Client(String name, String email, LocalDate registrationDate, Profile profile) {
        this.name = name;
        this.email = email;
        this.registrationDate = registrationDate;
        this.profile = profile;
        if (profile != null && profile.getClient() != this) {
            profile.setClient(this);
        }
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public Profile getProfile() {
        return profile;
    }

    public List<Order> getOrderList() {
        return orderList;
    }

    public List<Coupon> getCouponList() {
        return couponList;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }

    public void setOrderList(List<Order> orderList) {
        this.orderList = orderList;
    }

    public void setCouponList(List<Coupon> couponList) {
        this.couponList = couponList;
    }
}
