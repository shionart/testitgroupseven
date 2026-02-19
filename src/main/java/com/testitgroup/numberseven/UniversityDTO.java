package com.testitgroup.numberseven;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.List;

@Data
public class UniversityDTO {
    private String name;
    
    private String country;
    
    @JsonProperty("alpha_two_code")
    private String alphaTwoCode;
    
    @JsonProperty("state-province")
    private String stateProvince;
    
    private List<String> domains;
    
    @JsonProperty("web_pages")
    private List<String> webPages;
}
