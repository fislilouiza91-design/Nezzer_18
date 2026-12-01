package r0;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.zcache.ZCacheInitTask;
import com.taobao.zcache.ZCacheManager;
import com.taobao.zcache.ZCacheSDK;
import org.json.JSONException;
import org.json.JSONObject;
import y.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static c f66965b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s0.a f66966a;

    public static c getInstance() {
        if (f66965b == null) {
            synchronized (c.class) {
                try {
                    if (f66965b == null) {
                        f66965b = new c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f66965b;
    }

    public s0.a getUpdateFinishCallback() {
        return this.f66966a;
    }

    public void init(Context context, boolean z12) {
        try {
            if (c1.a.b(context)) {
                p pVarA = p.a();
                pVarA.getClass();
                try {
                    String strD = c1.b.d("wv_main_config", "locale");
                    if (!TextUtils.isEmpty(strD)) {
                        JSONObject jSONObject = new JSONObject(strD);
                        pVarA.f73632a = jSONObject.optString("currentLocale", null);
                        pVarA.f73633b = jSONObject.optString("lastLocale", null);
                    }
                } catch (JSONException e12) {
                    e12.printStackTrace();
                }
                ZCacheInitTask.getInstance().init();
                y.f.a();
                if (y.f.f73589a.f73615y) {
                    return;
                }
                ZCacheSDK.initExtra();
                ZCacheManager.instance().installPreload("preloadpackageapp.zip");
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void registerUpdateFinishCallback(s0.a aVar) {
        this.f66966a = aVar;
    }

    public void setPackageZipPrefixAdapter(e.a aVar) {
        e.f66970b = aVar;
    }
}
