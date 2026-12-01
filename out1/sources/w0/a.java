package w0;

import android.net.Uri;
import android.taobao.windvane.connect.b;
import android.taobao.windvane.connect.c;
import android.taobao.windvane.connect.e;
import android.taobao.windvane.jsbridge.api.WVAPI;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.weaver.prefetch.PrefetchDataCallback;
import com.taobao.weaver.prefetch.PrefetchDataResponse;
import com.taobao.weaver.prefetch.PrefetchHandler;
import com.taobao.weaver.prefetch.PrefetchType;
import com.taobao.weaver.prefetch.WMLPrefetchDecision;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements PrefetchHandler {

    /* JADX INFO: renamed from: w0.a$a, reason: collision with other inner class name */
    public class C0218a extends c<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PrefetchDataCallback f16706a;

        public C0218a(PrefetchDataCallback prefetchDataCallback) {
            this.f16706a = prefetchDataCallback;
        }

        @Override // android.taobao.windvane.connect.c
        public final void onFinish(e eVar, int i10) {
            e eVar2 = eVar;
            if (eVar2 != null) {
                byte[] bArr = eVar2.f279c;
                if (bArr.length != 0) {
                    try {
                        String str = new String(bArr, "utf-8");
                        PrefetchDataResponse prefetchDataResponse = new PrefetchDataResponse();
                        prefetchDataResponse.data = JSON.parseObject(str);
                        prefetchDataResponse.maxAge = 500;
                        prefetchDataResponse.usageLimit = 10;
                        this.f16706a.onComplete(prefetchDataResponse);
                        return;
                    } catch (UnsupportedEncodingException e10) {
                        e10.printStackTrace();
                        return;
                    }
                }
            }
            this.f16706a.onError("-4", "getData Error");
        }
    }

    public final WMLPrefetchDecision isSupported(String str, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject(map);
        boolean zBooleanValue = jSONObject.getBoolean("isSupport") != null ? jSONObject.getBoolean("isSupport").booleanValue() : false;
        String queryParameter = Uri.parse(str).getQueryParameter("apiName");
        WMLPrefetchDecision wMLPrefetchDecision = new WMLPrefetchDecision();
        if (!"Prefetch.getData".equals(queryParameter) && !"Prefetch.requestData".equals(queryParameter) && !zBooleanValue) {
            return wMLPrefetchDecision;
        }
        wMLPrefetchDecision.externalKey = "test";
        if (map.containsKey("externalKey")) {
            wMLPrefetchDecision.externalKey = jSONObject.getString("externalKey");
        }
        wMLPrefetchDecision.status = PrefetchType.SUPPORTED;
        return wMLPrefetchDecision;
    }

    public final String prefetchData(String str, Map<String, Object> map, PrefetchDataCallback prefetchDataCallback) {
        JSONObject jSONObject = new JSONObject(map);
        if (!(jSONObject.getBoolean("isLocal") != null ? jSONObject.getBoolean("isLocal").booleanValue() : true)) {
            b bVarC = b.c();
            C0218a c0218a = new C0218a(prefetchDataCallback);
            bVarC.getClass();
            if (str == null) {
                return null;
            }
            a1.b.b().a(new android.taobao.windvane.connect.a(str, c0218a));
            return null;
        }
        HashMap mapA = android.taobao.windvane.jsbridge.c.a("client", "TBClient", "apiName", WVAPI.PluginName.API_PREFETCH);
        mapA.put("type", "Local");
        PrefetchDataResponse prefetchDataResponse = new PrefetchDataResponse();
        prefetchDataResponse.data = mapA;
        prefetchDataResponse.usageLimit = 10;
        prefetchDataResponse.maxAge = 500;
        prefetchDataCallback.onComplete(prefetchDataResponse);
        return null;
    }
}
