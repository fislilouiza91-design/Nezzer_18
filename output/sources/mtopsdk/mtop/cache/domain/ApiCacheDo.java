package mtopsdk.mtop.cache.domain;

import androidx.fragment.app.a;
import com.braintreepayments.api.c3;
import com.taobao.accs.flowcontrol.FlowControl;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ApiCacheDo implements Serializable {
    private static final long serialVersionUID = -6169477447314447135L;
    public String api;
    public String blockName;
    public String cacheControlHeader;
    public List<String> cacheKeyItems;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f62220v;
    public boolean privateScope = true;
    public boolean offline = false;
    public String cacheKeyType = FlowControl.SERVICE_ALL;

    public ApiCacheDo(String str, String str2, String str3) {
        this.api = str;
        this.f62220v = str2;
        this.blockName = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApiCacheDo)) {
            return false;
        }
        ApiCacheDo apiCacheDo = (ApiCacheDo) obj;
        return this.privateScope == apiCacheDo.privateScope && this.offline == apiCacheDo.offline && Objects.equals(this.api, apiCacheDo.api) && Objects.equals(this.f62220v, apiCacheDo.f62220v) && Objects.equals(this.blockName, apiCacheDo.blockName) && Objects.equals(this.cacheControlHeader, apiCacheDo.cacheControlHeader) && Objects.equals(this.cacheKeyType, apiCacheDo.cacheKeyType) && Objects.equals(this.cacheKeyItems, apiCacheDo.cacheKeyItems);
    }

    public String getKey() {
        return c3.b(this.api, this.f62220v);
    }

    public int hashCode() {
        return Objects.hash(this.api, this.f62220v, this.blockName, this.cacheControlHeader, Boolean.valueOf(this.privateScope), Boolean.valueOf(this.offline), this.cacheKeyType, this.cacheKeyItems);
    }

    public String toString() {
        StringBuilder sbA = a.a(64, "ApiCacheDo [ api=");
        sbA.append(this.api);
        sbA.append(", v=");
        sbA.append(this.f62220v);
        sbA.append(", blockName=");
        sbA.append(this.blockName);
        sbA.append(", cacheControlHeader=");
        sbA.append(this.cacheControlHeader);
        sbA.append(", privateScope=");
        sbA.append(this.privateScope);
        sbA.append(", offline=");
        sbA.append(this.offline);
        sbA.append(", cacheKeyType=");
        sbA.append(this.cacheKeyType);
        sbA.append(", cacheKeyItems=");
        sbA.append(this.cacheKeyItems);
        sbA.append("]");
        return sbA.toString();
    }
}
