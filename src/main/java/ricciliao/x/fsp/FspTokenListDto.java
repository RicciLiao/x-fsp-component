package ricciliao.x.fsp;

import ricciliao.x.component.payload.PayloadData;

import java.io.Serial;
import java.util.List;
import java.util.Objects;

public class FspTokenListDto implements PayloadData {
    @Serial
    private static final long serialVersionUID = -1063807696096849328L;

    public FspTokenListDto() {
    }

    public FspTokenListDto(List<String> tokenList) {
        this.tokenList = tokenList;
    }

    private List<String> tokenList;

    public List<String> getTokenList() {
        return tokenList;
    }

    public void setTokenList(List<String> tokenList) {
        this.tokenList = tokenList;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof FspTokenListDto that)) return false;
        return Objects.equals(getTokenList(), that.getTokenList());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getTokenList());
    }

}
