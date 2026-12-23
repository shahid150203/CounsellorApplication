package in.shahid.repo;

import in.shahid.entity.Counsellor;
import in.shahid.entity.Enquiry;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EnquiryRepo extends JpaRepository<Enquiry,Integer> {

    @Query(value = "select * from enquiry_tbl where counsellor_id=:counsellorId", nativeQuery = true)
    List<Enquiry> getEnquiryByCounsellor(@Param("counsellorId") Integer counsellorId);

}
