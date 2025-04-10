import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class Dependency {

    @JsonProperty("Name")
    private String name;

    @JsonProperty("MinVersion")
    private String minVersion;

    @JsonProperty("MaxVersionTested")
    private String maxVersionTested;

    @JsonProperty("Publisher")
    private String publisher;

}
