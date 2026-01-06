package com.procurepulse.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "departments")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "dept_code", nullable = false, unique = true)
    private String deptCode;

    @Column(nullable = false)
    private String name;

    @Column(name = "yearly_budget", nullable = false)
    private BigDecimal yearlyBudget;

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDeptCode() { return deptCode; }
    public void setDeptCode(String deptCode) { this.deptCode = deptCode; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getYearlyBudget() { return yearlyBudget; }
    public void setYearlyBudget(BigDecimal yearlyBudget) { this.yearlyBudget = yearlyBudget; }
}
