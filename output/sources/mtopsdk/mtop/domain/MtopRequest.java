package mtopsdk.mtop.domain;

import aa0.z0;
import com.braintreepayments.api.c3;
import java.io.Serializable;
import java.util.Map;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopRequest implements Serializable, a {
    private static final long serialVersionUID = -439476282014493612L;
    private String apiName;
    public Map<String, String> dataParams;
    private boolean needEcode;
    private boolean needSession;
    private String version;
    private String data = "{}";
    private String requestLog = "";

    public String getApiName() {
        return this.apiName;
    }

    public String getData() {
        return this.data;
    }

    public String getKey() {
        if (c3.c(this.apiName) || c3.c(this.version)) {
            return null;
        }
        return c3.b(this.apiName, this.version);
    }

    public String getRequestLog() {
        if (c3.c(this.requestLog)) {
            StringBuilder sbA = androidx.fragment.app.a.a(64, "MtopRequest [apiName=");
            sbA.append(this.apiName);
            sbA.append(", version=");
            sbA.append(this.version);
            sbA.append(", needEcode=");
            sbA.append(this.needEcode);
            sbA.append(", needSession=");
            this.requestLog = z0.c(sbA, "]", this.needSession);
        }
        return this.requestLog;
    }

    public String getVersion() {
        return this.version;
    }

    public boolean isLegalRequest() {
        return c3.e(this.apiName) && c3.e(this.version) && c3.e(this.data);
    }

    public boolean isNeedEcode() {
        return this.needEcode;
    }

    public boolean isNeedSession() {
        return this.needSession;
    }

    public void setApiName(String str) {
        this.apiName = str;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setNeedEcode(boolean z12) {
        this.needEcode = z12;
    }

    public void setNeedSession(boolean z12) {
        this.needSession = z12;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(64, "MtopRequest [apiName=");
        sbA.append(this.apiName);
        sbA.append(", version=");
        sbA.append(this.version);
        sbA.append(", data=");
        sbA.append(this.data);
        sbA.append(", needEcode=");
        sbA.append(this.needEcode);
        sbA.append(", needSession=");
        return z0.c(sbA, "]", this.needSession);
    }
}
