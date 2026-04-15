package ricciliao.x.fsp;

import ricciliao.x.component.payload.PayloadData;

import java.io.Serial;
import java.util.Arrays;
import java.util.Objects;

public class FspContentDto implements PayloadData {
    @Serial
    private static final long serialVersionUID = 5938814119296008388L;

    private String name;
    private byte[] content;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public byte[] getContent() {
        return content;
    }

    public void setContent(byte[] content) {
        this.content = content;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof FspContentDto that)) return false;
        return Objects.equals(getName(), that.getName()) && Objects.deepEquals(getContent(), that.getContent());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), Arrays.hashCode(getContent()));
    }
}
