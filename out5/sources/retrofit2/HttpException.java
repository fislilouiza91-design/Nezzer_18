package retrofit2;

import java.util.Objects;
import javax.annotation.Nullable;
import okhttp3.d0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class HttpException extends RuntimeException {
    private final int code;
    private final String message;
    private final transient z<?> response;

    public HttpException(z<?> zVar) {
        super(getMessage(zVar));
        d0 d0Var = zVar.a;
        this.code = d0Var.e;
        this.message = d0Var.d;
        this.response = zVar;
    }

    private static String getMessage(z<?> zVar) {
        Objects.requireNonNull(zVar, "response == null");
        StringBuilder sb = new StringBuilder("HTTP ");
        d0 d0Var = zVar.a;
        sb.append(d0Var.e);
        sb.append(" ");
        sb.append(d0Var.d);
        return sb.toString();
    }

    public int code() {
        return this.code;
    }

    public String message() {
        return this.message;
    }

    @Nullable
    public z<?> response() {
        return this.response;
    }
}
