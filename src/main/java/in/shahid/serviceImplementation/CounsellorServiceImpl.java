package in.shahid.serviceImplementation;

import in.shahid.entity.Counsellor;
import in.shahid.entity.Enquiry;
import in.shahid.repo.CounsellorRepo;
import in.shahid.repo.EnquiryRepo;
import in.shahid.response.DashboardResponse;
import in.shahid.serviceInterface.CounsellorService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CounsellorServiceImpl implements CounsellorService {

    private CounsellorRepo counsellorRepo;
    private EnquiryRepo enquiryRepo;
    public CounsellorServiceImpl(CounsellorRepo counsellorRepo, EnquiryRepo enquiryRepo){
        this.counsellorRepo=counsellorRepo;
        this.enquiryRepo=enquiryRepo;
    }
    @Override
    public boolean register(Counsellor counsellor) {

        return counsellorRepo.save(counsellor).getCounsellorId()!=null;
    }

    @Override
    public Counsellor login(String email,String password) {
        return counsellorRepo.findByEmailAndPassword(email,password);
    }

    @Override
    public boolean emailExist(String email) {
        return counsellorRepo.existsByEmail(email);
    }

    @Override
    public DashboardResponse getDashboardData(Integer counsellorId) {

        DashboardResponse response=new DashboardResponse();

        List<Enquiry> enqList = enquiryRepo.getEnquiryByCounsellor(counsellorId);

        int totalEnq = enqList.size();

        int enrolledEnqs = enqList.stream().filter(e -> e.getEnquiryStatus().equals("Enrolled")).collect(Collectors.toList()).size();

        int lostEnqs = enqList.stream().filter(e -> e.getEnquiryStatus().equals("Lost")).collect(Collectors.toList()).size();

        int openEnqs = enqList.stream().filter(e -> e.getEnquiryStatus().equals("Open")).collect(Collectors.toList()).size();


        response.setTotalEnquiries(totalEnq);
        response.setEnrolledEnquiries(enrolledEnqs);
        response.setLostEnquiries(lostEnqs);
        response.setOpenEnquiries(openEnqs);

        return response;
    }
}
