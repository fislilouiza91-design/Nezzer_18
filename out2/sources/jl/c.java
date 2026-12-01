package jl;

import android.util.Base64;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;
import com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent;
import com.alibaba.wireless.security.open.securesignature.SecureSignatureDefine;
import java.util.HashMap;
import java.util.concurrent.ThreadPoolExecutor;
import ol.g;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    public final long a;
    public String b;

    public c(long j) {
        this.a = j;
    }

    public final String a() {
        if (this.b == null) {
            synchronized (c.class) {
                try {
                    if (this.b == null) {
                        this.b = b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.b;
    }

    public final String b() {
        String string;
        String strSignRequest = null;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appkey", (Object) null);
            jSONObject.put("expiration", this.a);
            string = jSONObject.toString();
        } catch (Exception unused) {
            string = null;
        }
        int i = ol.c.a;
        String strEncodeToString = Base64.encodeToString(string.getBytes(), 10);
        ThreadPoolExecutor threadPoolExecutor = a.a;
        try {
            ISecureSignatureComponent secureSignatureComp = SecurityGuardManager.getInstance(null).getSecureSignatureComp();
            if (secureSignatureComp != null) {
                HashMap map = new HashMap();
                map.put(SecureSignatureDefine.OPEN_KEY_SIGN_INPUT, strEncodeToString);
                SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
                securityGuardParamContext.appKey = null;
                securityGuardParamContext.paramMap = map;
                securityGuardParamContext.requestType = 3;
                strSignRequest = secureSignatureComp.signRequest(securityGuardParamContext, null);
            }
        } catch (Throwable th) {
            g.b(th);
        }
        return Base64.encodeToString((string + ":" + strSignRequest).getBytes(), 10);
    }
}
