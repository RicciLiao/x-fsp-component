package ricciliao.x.fsp;

public class FspConstants {

    private FspConstants() {
        throw new IllegalStateException("Utility class");
    }

    public static final String REQUEST_NAME_FILE = "file";
    public static final String REQUEST_NAME_TOKEN = "token";
    public static final String REQUEST_NAME_FILE_ARRAY = "fileArray";
    public static final String REQUEST_NAME_TOKEN_ARRAY = "tokenArray";
    public static final String DEFAULT_PROVIDER_FILE_PATH = "http://ricci-fsp-svc:8087/file";

}
