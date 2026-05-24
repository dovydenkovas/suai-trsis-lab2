package asd.library.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.net.URI;
import java.time.OffsetDateTime;
import java.util.*;
import java.util.Objects;
import javax.annotation.Generated;

/**
 * ReservationResponse
 */

public class ReservationResponse {

    private Boolean success;

    private String message;

    public ReservationResponse() {
        super();
    }

    /**
     * Constructor with only required parameters
     */
    public ReservationResponse(Boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public ReservationResponse success(Boolean success) {
        this.success = success;
        return this;
    }

    /**
     * Get success
     * @return success
     */
    @NotNull
    @Schema(name = "success", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("success")
    public Boolean getSuccess() {
        return success;
    }

    public void setSuccess(Boolean success) {
        this.success = success;
    }

    public ReservationResponse message(String message) {
        this.message = message;
        return this;
    }

    /**
     * Get message
     * @return message
     */
    @NotNull
    @Schema(name = "message", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("message")
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ReservationResponse reservationResponse = (ReservationResponse) o;
        return (
            Objects.equals(this.success, reservationResponse.success) &&
            Objects.equals(this.message, reservationResponse.message)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(success, message);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ReservationResponse {\n");
        sb.append("    success: ")
            .append(toIndentedString(success))
            .append("\n");
        sb.append("    message: ")
            .append(toIndentedString(message))
            .append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}
