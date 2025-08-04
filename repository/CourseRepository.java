package org.jsp.Jnana.repository;

import java.util.List;

import org.jsp.Jnana.model.Course;
import org.jsp.Jnana.model.Tutor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {

	List<Course> findByTutor(Tutor attribute);
	
	List<Course> findByPublishedTrue();

}