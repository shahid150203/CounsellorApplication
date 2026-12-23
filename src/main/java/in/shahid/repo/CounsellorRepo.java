package in.shahid.repo;

import in.shahid.entity.Counsellor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CounsellorRepo extends JpaRepository<Counsellor,Integer> {

    public boolean existsByEmail(String email);

    public Counsellor findByEmailAndPassword(String email,String password);

}
