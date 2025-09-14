package in.ashokit.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import in.ashokit.entities.Counsellor;

public interface CounsellorRepo extends JpaRepository<Counsellor, Integer> {
    public Counsellor findByEmail(String email);
    public Counsellor findByEmailAndPwd(String email, String pwd);
}