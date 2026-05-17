package com.np.OnlineCourseMS.repos;

import com.np.OnlineCourseMS.entities.SiteOwner;
import com.np.OnlineCourseMS.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SiteOwnerRepo extends JpaRepository<SiteOwner,Long> {
    Optional<SiteOwner> findByUsername(String username);
}
