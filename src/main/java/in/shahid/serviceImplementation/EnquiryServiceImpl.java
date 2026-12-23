package in.shahid.serviceImplementation;

import in.shahid.entity.Counsellor;
import in.shahid.entity.Enquiry;
import in.shahid.repo.CounsellorRepo;
import in.shahid.repo.EnquiryRepo;
import in.shahid.request.ViewEnquiryFilterRequest;
import in.shahid.serviceInterface.EnquiryService;
import io.micrometer.common.util.StringUtils;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EnquiryServiceImpl implements EnquiryService {

    private EnquiryRepo enquiryRepo;
    private CounsellorRepo counsellorRepo;

    public EnquiryServiceImpl(EnquiryRepo enquiryRepo, CounsellorRepo counsellorRepo) {
        this.enquiryRepo = enquiryRepo;
        this.counsellorRepo = counsellorRepo;
    }

    @Override
    public boolean saveEnquiry(Enquiry enquiry, Integer counsellorId) {

        // yaha counsellor id isliye diye hai taki pata rahe konte counsellor ne enquiry save kiya hai isliye set bhi kiya hai

        Counsellor counsellor = counsellorRepo.findById(counsellorId).orElse(null);
        if(counsellor==null){
            throw new RuntimeException("No Counsellor Found");
        }

        enquiry.setCounsellor(counsellor);

        return enquiryRepo.save(enquiry).getEnquiryId()!=null;

    }

    @Override
    public List<Enquiry> getAllEnquiries(Integer counsellorId) {
        return enquiryRepo.getEnquiryByCounsellor(counsellorId);
    }

    @Override
    public Enquiry getEnquiryById(Integer enqId) {
        return enquiryRepo.findById(enqId).orElse(null);
    }

    @Override
    public List<Enquiry> getFilteredEnquiry(Integer counsellorId, ViewEnquiryFilterRequest request) {

        // Query By Example QBE implementation (Dynamic query preparation)

        Enquiry enq = new Enquiry();

        if(StringUtils.isNotEmpty(request.getClassMode())){
            enq.setClassMode(request.getClassMode());
        }

        if(StringUtils.isNotEmpty(request.getCourseName())){
            enq.setCourseName(request.getCourseName());
        }

        if(StringUtils.isNotEmpty(request.getStatus())){
            enq.setEnquiryStatus(request.getStatus());
        }

        Counsellor byId = counsellorRepo.findById(counsellorId).orElse(null);
        enq.setCounsellor(byId);

        Example<Enquiry> of = Example.of(enq);
        List<Enquiry> enqList = enquiryRepo.findAll(of);

        return enqList;
    }

    @Override
    public boolean updateEnquiry(Enquiry enquiry, Integer counsellorId) {

        Enquiry existingEnquiry = enquiryRepo
                .findById(enquiry.getEnquiryId())
                .orElse(null);

        if (existingEnquiry == null) {
            return false;
        }

        // Check: enquiry logged-in counsellor ki hi honi chahiye
        if (existingEnquiry.getCounsellor() == null ||
                !existingEnquiry.getCounsellor().getCounsellorId().equals(counsellorId)) {
            return false;
        }

        // Update only editable fields
        existingEnquiry.setStudentName(enquiry.getStudentName());
        existingEnquiry.setStudentPhno(enquiry.getStudentPhno());
        existingEnquiry.setCourseName(enquiry.getCourseName());
        existingEnquiry.setClassMode(enquiry.getClassMode());
        existingEnquiry.setEnquiryStatus(enquiry.getEnquiryStatus());


        return enquiryRepo.save(existingEnquiry).getEnquiryId()!=null;
    }

}
