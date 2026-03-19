package com.wellsfargo.counselor.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Security {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long securityId;

    @Column(nullable = false)
    private String securityName;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private LocalDate purchaseDate;

    @Column(nullable = false)
    private BigDecimal purchasePrice;

    @Column(nullable = false)
    private int quantity;


    @ManyToOne
    @JoinColumn(name = "portfolio_id")
    private Portfolio portfolio;

    protected Security() {}

    public Security(String securityName, String category,
                    LocalDate purchaseDate, BigDecimal purchasePrice, int quantity,
                    Portfolio portfolio){
        this.securityName = securityName;
        this.category = category;
        this.purchaseDate = purchaseDate;
        this.purchasePrice = purchasePrice;
        this.quantity = quantity;
        this.portfolio = portfolio;
    }

    public Long getSecurityId() {

        return securityId;
    }
    public String getSecurityName() {

        return securityName;
    }

    public void setSecurityName(String securityName) {
        this.securityName = securityName;
    }

    public String getCategory() {

        return category;
    }

    public void setCategory(String category) {

        this.category = category;
    }

    public LocalDate getPurchaseDate() {

        return purchaseDate;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {

        this.purchaseDate = purchaseDate;
    }

    public BigDecimal getPurchasePrice() {

        return purchasePrice;
    }

    public void setPurchasePrice(BigDecimal purchasePrice) {

        this.purchasePrice = purchasePrice;
    }

    public int getQuantity() {

        return quantity;
    }

    public void setQuantity(int quantity) {

        this.quantity = quantity;
    }

    public Portfolio getPortfolio() {

        return portfolio;
    }

    public void setPortfolio(Portfolio portfolio) {

        this.portfolio = portfolio;
    }
}
