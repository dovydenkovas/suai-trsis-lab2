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
 * ReservationRequest
 */

public class ReservationRequest {

    private Integer userId;

    public ReservationRequest() {
        super();
    }

    /**
     * Constructor with only required parameters
     */
    public ReservationRequest(Integer userId) {
        this.userId = userId;
    }

    public ReservationRequest userId(Integer userId) {
        this.userId = userId;
        return this;
    }

    /**
     * User performing the action
     * @return userId
     */
    @NotNull
    @Schema(
        name = "userId",
        description = "User performing the action",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @JsonProperty("userId")
    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ReservationRequest reservationRequest = (ReservationRequest) o;
        return Objects.equals(this.userId, reservationRequest.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ReservationRequest {\n");
        sb.append("    userId: ").append(toIndentedString(userId)).append("\n");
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
