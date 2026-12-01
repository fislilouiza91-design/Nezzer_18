package mtopsdk.mtop.domain;

import aq0.a0;
import java.util.Arrays;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BaseOutDo implements a {
    private String api;
    private String[] ret;
    private String v;

    public String getApi() {
        return this.api;
    }

    public abstract Object getData();

    public String[] getRet() {
        return this.ret;
    }

    public String getV() {
        return this.v;
    }

    public void setApi(String str) {
        this.api = str;
    }

    public void setRet(String[] strArr) {
        this.ret = strArr;
    }

    public void setV(String str) {
        this.v = str;
    }

    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(64, "BaseOutDo [api=");
        sbA.append(this.api);
        sbA.append(", v=");
        sbA.append(this.v);
        sbA.append(", ret=");
        return a0.b(sbA, Arrays.toString(this.ret), "]");
    }
}
