package in.shahid.response;

import jakarta.persistence.NamedStoredProcedureQueries;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class DashboardResponse {

    private Integer totalEnquiries;
    private Integer openEnquiries;
    private Integer enrolledEnquiries;
    private Integer lostEnquiries;

}
