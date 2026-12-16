package com.govscheme.scheme.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "scheme_eligibility_rules")
public class SchemeEligibilityRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "scheme_id", nullable = false)
    private Scheme scheme;

    /** Profile field to check, for example "age" or "annualIncome". */
    @Column(name = "field", nullable = false, length = 50)
    private String field;

    /** One of: >=  <=  =  IN */
    @Column(name = "operator", nullable = false, length = 5)
    private String operator;

    @Column(name = "rule_value", nullable = false, length = 255)
    private String value;

    /** Rules in the same group must ALL match. Any one group may match (OR). */
    @Column(name = "logical_group", nullable = false)
    private int logicalGroup = 1;

    public Long getId() {
        return id;
    }

    public Scheme getScheme() {
        return scheme;
    }

    public void setScheme(Scheme scheme) {
        this.scheme = scheme;
    }

    public String getField() {
        return field;
    }

    public void setField(String field) {
        this.field = field;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public int getLogicalGroup() {
        return logicalGroup;
    }

    public void setLogicalGroup(int logicalGroup) {
        this.logicalGroup = logicalGroup;
    }
}