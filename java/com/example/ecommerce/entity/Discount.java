package com.example.ecommerce.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "discounts")
public class Discount {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique=true)
    private String code;

    // PERCENT or FIXED
    private String type;
    private BigDecimal value;

    private BigDecimal minOrderValue;
    private Integer maxUses; // 0 = unlimited
    private Integer usedCount = 0;

    private LocalDate validFrom;
    private LocalDate validTo;
	/**
	 * @return the id
	 */
	public Long getId() {
		return id;
	}
	/**
	 * @param id the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * @return the code
	 */
	public String getCode() {
		return code;
	}
	/**
	 * @param code the code to set
	 */
	public void setCode(String code) {
		this.code = code;
	}
	/**
	 * @return the type
	 */
	public String getType() {
		return type;
	}
	/**
	 * @param type the type to set
	 */
	public void setType(String type) {
		this.type = type;
	}
	/**
	 * @return the value
	 */
	public BigDecimal getValue() {
		return value;
	}
	/**
	 * @param value the value to set
	 */
	public void setValue(BigDecimal value) {
		this.value = value;
	}
	/**
	 * @return the minOrderValue
	 */
	public BigDecimal getMinOrderValue() {
		return minOrderValue;
	}
	/**
	 * @param minOrderValue the minOrderValue to set
	 */
	public void setMinOrderValue(BigDecimal minOrderValue) {
		this.minOrderValue = minOrderValue;
	}
	/**
	 * @return the maxUses
	 */
	public Integer getMaxUses() {
		return maxUses;
	}
	/**
	 * @param maxUses the maxUses to set
	 */
	public void setMaxUses(Integer maxUses) {
		this.maxUses = maxUses;
	}
	/**
	 * @return the usedCount
	 */
	public Integer getUsedCount() {
		return usedCount;
	}
	/**
	 * @param usedCount the usedCount to set
	 */
	public void setUsedCount(Integer usedCount) {
		this.usedCount = usedCount;
	}
	/**
	 * @return the validFrom
	 */
	public LocalDate getValidFrom() {
		return validFrom;
	}
	/**
	 * @param validFrom the validFrom to set
	 */
	public void setValidFrom(LocalDate validFrom) {
		this.validFrom = validFrom;
	}
	/**
	 * @return the validTo
	 */
	public LocalDate getValidTo() {
		return validTo;
	}
	/**
	 * @param validTo the validTo to set
	 */
	public void setValidTo(LocalDate validTo) {
		this.validTo = validTo;
	}
	@Override
	public String toString() {
		return "Discount [id=" + id + ", code=" + code + ", type=" + type + ", value=" + value + ", minOrderValue="
				+ minOrderValue + ", maxUses=" + maxUses + ", usedCount=" + usedCount + ", validFrom=" + validFrom
				+ ", validTo=" + validTo + "]";
	}
	public Discount() {
		super();
		// TODO Auto-generated constructor stub
	}
    
}

