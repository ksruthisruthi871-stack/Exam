package com.example.exam.Model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity 
public class CateringEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long packageid;

    @Column(nullable = false , length = 50)
    private String packagename;

    @Column(nullable = false)
    private String foodcategory;    

    @Column(nullable = false , length = 100)
    private String mealtype;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal priceperperson;

    @Column(nullable = false)
    private int minimumguests;

    @Column(nullable = false)
    private int maximumguests;

    @Column(nullable = false)
    private String packagedescription;

    public Long getPackageid()
    {
        return packageid;
    }
    public void setPackageid(Long packageid)
    {
        this.packageid=packageid;
    }

    public String getFoodcategory()
    {
        return foodcategory;
    }
    public void setFoodcategory(String foodcategory)
    {
        this.foodcategory=foodcategory;
    }
    public String getPackagename()
    {
        return packagename;
    }
    public void setPackagename(String packagename)
    {
        this.packagename=packagename;
    }


    public String getMealtype()
    {
        return mealtype;
    }
    public void setMealtype(String mealtype)
    {
        this.mealtype=mealtype;
    }
    
    public BigDecimal getPriceperperson()
    {
        return priceperperson;
    }
    public void setPriceperperson(BigDecimal priceperperson)
    {
        this.priceperperson=priceperperson;
    }

    public int getMinimumguests()
    {
        return minimumguests;
    }
    public void setMinimumguests(int minimumguests)
    {
        this.minimumguests=minimumguests;
    }

    public int getMaximumguests()
    {
        return maximumguests;
    }
    public void setMaximumguests(int maximumguests)
    {
        this.maximumguests=maximumguests;
    }

    public String getPackagedescription()
    {
        return packagedescription;
    }
    public void setPackagedescription(String packagedescription)
    {
        this.packagedescription=packagedescription;
    }
    
}
