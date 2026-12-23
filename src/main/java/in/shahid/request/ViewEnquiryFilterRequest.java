package in.shahid.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ViewEnquiryFilterRequest {

    private String classMode;
    private String courseName;
    private String status;

}
