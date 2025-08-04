	package org.jsp.Jnana.repository;

import java.util.List;

import org.jsp.Jnana.model.Course;
import org.jsp.Jnana.model.Section;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SectionRepository extends JpaRepository<Section, Long> {

	List<Section> findByCourse(Course course);

	List<Section> findByCourseIn(List<Course> courses);
}