package org.jsp.Jnana.repository;

import java.util.List;

import org.jsp.Jnana.model.EnrolledCourse;
import org.jsp.Jnana.model.Learner;
import org.springframework.data.jpa.repository.JpaRepository;


public interface LearnerRepository extends JpaRepository<Learner, Long> {

	boolean existsByMobile(long mobile);

	boolean existsByEmail(String email);

	Learner findByEmail(String email);

	List<Learner> findByEnrolledCoursesIn(List<EnrolledCourse> enrolledCourses);

}