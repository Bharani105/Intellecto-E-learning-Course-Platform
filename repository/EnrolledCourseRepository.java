package org.jsp.Jnana.repository;


import java.util.List;

import org.jsp.Jnana.model.Course;
import org.jsp.Jnana.model.EnrolledCourse;
import org.jsp.Jnana.model.EnrolledSection;
import org.springframework.data.jpa.repository.JpaRepository;



public interface EnrolledCourseRepository extends JpaRepository<EnrolledCourse, Long> {

	EnrolledCourse findByEnrolledSections(EnrolledSection section);

	List<EnrolledCourse> findByCourseIn(List<Course> courses);

}
