package com.np.OnlineCourseMS.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
@DiscriminatorValue("SITE_OWNER")
public class SiteOwner extends User{

    private BigDecimal paltformShare;
}
