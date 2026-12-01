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
        d0 d0Var = zVar.f67374a;
        this.code = d0Var.f64452e;
        this.message = d0Var.f64451d;
        this.response = zVar;
    }

    private static String getMessage(z<?> zVar) {
        Objects.requireNonNull(zVar, "response == null");
        StringBuilder sb2 = new StringBuilder("HTTP ");
        d0 d0Var = zVar.f67374a;
        sb2.append(d0Var.f64452e);
        sb2.append(" ");
        sb2.append(d0Var.f64451d);
        return sb2.toString();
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
