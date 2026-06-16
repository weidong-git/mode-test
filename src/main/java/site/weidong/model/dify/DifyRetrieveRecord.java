package site.weidong.model.dify;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DifyRetrieveRecord {

    private DifyRetrieveSegment segment;

    private Double score;

    private DifyRetrieveDocument document;
}
