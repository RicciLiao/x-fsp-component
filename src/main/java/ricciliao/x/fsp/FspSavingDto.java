package ricciliao.x.fsp;

import ricciliao.x.component.payload.PayloadData;

import java.io.Serial;
import java.util.Objects;

public class FspSavingDto implements PayloadData {
    @Serial
    private static final long serialVersionUID = -3154284532768348027L;

    private String name;
    private String token;
    private String message;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof FspSavingDto dto)) return false;
        return Objects.equals(getName(), dto.getName()) && Objects.equals(getToken(), dto.getToken()) && Objects.equals(getMessage(), dto.getMessage());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getToken(), getMessage());
    }
}
