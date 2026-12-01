package jl;

import android.util.Base64;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;
import com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent;
import com.taobao.analysis.v3.Constants;
import java.util.HashMap;
import java.util.concurrent.ThreadPoolExecutor;
import ol.g;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f57077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f57078b;

    public c(long j12) {
        this.f57077a = j12;
    }

    public final String a() {
        if (this.f57078b == null) {
            synchronized (c.class) {
                try {
                    if (this.f57078b == null) {
                        this.f57078b = b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f57078b;
    }

    public final String b() {
        String string;
        String strSignRequest = null;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appkey", (Object) null);
            jSONObject.put("expiration", this.f57077a);
            string = jSONObject.toString();
        } catch (Exception unused) {
            string = null;
        }
        int i12 = ol.c.f64862a;
        String strEncodeToString = Base64.encodeToString(string.getBytes(), 10);
        ThreadPoolExecutor threadPoolExecutor = a.f57075a;
        try {
            ISecureSignatureComponent secureSignatureComp = SecurityGuardManager.getInstance(null).getSecureSignatureComp();
            if (secureSignatureComp != null) {
                HashMap map = new HashMap();
                map.put("INPUT", strEncodeToString);
                SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
                securityGuardParamContext.appKey = null;
                securityGuardParamContext.paramMap = map;
                securityGuardParamContext.requestType = 3;
                strSignRequest = secureSignatureComp.signRequest(securityGuardParamContext, null);
            }
        } catch (Throwable th2) {
            g.b(th2);
        }
        return Base64.encodeToString((string + Constants.Symbol.COLON + strSignRequest).getBytes(), 10);
    }
}
