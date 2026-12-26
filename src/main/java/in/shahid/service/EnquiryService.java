package in.shahid.service;
import in.shahid.entity.Enquiry;
import in.shahid.request.ViewEnquiryFilterRequest;
import java.util.List;
public interface EnquiryService {

    public boolean saveEnquiry(Enquiry enquiry, Integer counsellorId);
    public List<Enquiry> getAllEnquiries(Integer counsellorId);
    public List<Enquiry> getFilteredEnquiry(Integer counsellorId, ViewEnquiryFilterRequest request);

    public Enquiry getEnquiryById(Integer enqId);

    public boolean updateEnquiry(Enquiry enquiry, Integer counsellorId);

}
