package site.weidong.model.dify;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DifyRetrieveResponse {

    @JsonDeserialize(using = DifyQueryDeserializer.class)
    private String query;

    private List<DifyRetrieveRecord> records;
}
