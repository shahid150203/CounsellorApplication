package in.shahid.serviceInterface;

import in.shahid.entity.Counsellor;
import in.shahid.response.DashboardResponse;



public interface CounsellorService {

    public boolean register(Counsellor counsellor);

    public Counsellor login(String email,String password);

    public boolean emailExist(String email);
    public DashboardResponse getDashboardData(Integer counsellorId);

}
