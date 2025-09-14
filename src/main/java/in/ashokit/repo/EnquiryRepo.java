package in.ashokit.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ashokit.entities.Enquiry;

/**
 * Repository interface for Enquiry entity.
 * The standard methods provided by JpaRepository (e.g., save, findById, findAll)
 * are sufficient for the current project requirements.
 */
public interface EnquiryRepo extends JpaRepository<Enquiry, Integer> {

}