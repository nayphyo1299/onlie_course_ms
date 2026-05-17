package com.np.OnlineCourseMS;

import com.np.OnlineCourseMS.entities.Role;
import com.np.OnlineCourseMS.entities.SiteOwner;
import com.np.OnlineCourseMS.repos.RoleRepo;
import com.np.OnlineCourseMS.repos.SiteOwnerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;

@SpringBootApplication
public class OnlineCourseMsApplication {

	@Autowired
	private SiteOwnerRepo siteOwnerRepo;
	@Autowired
	private RoleRepo roleRepo;
	@Autowired
	private PasswordEncoder passwordEncoder;


//	@Bean
//	public ApplicationRunner runner() {
//		return r ->{
//			SiteOwner siteOwner=new SiteOwner();
//			siteOwner.setUsername("james");
//			siteOwner.setEmail("james@mail.com");
//			siteOwner.setPaltformShare(BigDecimal.valueOf(0));
//			siteOwner.setPassword(passwordEncoder.encode("12345"));
//			Role adminRole=new Role();
//			adminRole.setRoleName("ROLE_ADMIN");
//			siteOwner.addRole(roleRepo.save(adminRole));
//			siteOwnerRepo.save(siteOwner);
//
//		};
//	}

	public static void main(String[] args) {
		SpringApplication.run(OnlineCourseMsApplication.class, args);
	}

}
