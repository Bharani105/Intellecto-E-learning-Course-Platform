package org.jsp.Jnana.repository;

import org.jsp.Jnana.model.Certificate;
import org.jsp.Jnana.model.Course;
import org.jsp.Jnana.model.Learner;
import org.springframework.data.jpa.repository.JpaRepository;



public interface CertificateRepository extends JpaRepository<Certificate, Long> {

    Certificate findByLearnerAndCourse(Learner attribute, Course course);
    
}
