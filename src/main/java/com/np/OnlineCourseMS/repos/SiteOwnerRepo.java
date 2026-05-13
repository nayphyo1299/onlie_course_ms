package com.np.OnlineCourseMS.repos;

import com.np.OnlineCourseMS.entities.SiteOwner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SiteOwnerRepo extends JpaRepository<SiteOwner,Long> {
}
