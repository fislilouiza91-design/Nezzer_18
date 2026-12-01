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
    public static c f15556b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s0.a f15557a;

    public static c getInstance() {
        if (f15556b == null) {
            synchronized (c.class) {
                try {
                    if (f15556b == null) {
                        f15556b = new c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f15556b;
    }

    public s0.a getUpdateFinishCallback() {
        return this.f15557a;
    }

    public void init(Context context, boolean z10) {
        try {
            if (c1.a.b(context)) {
                p pVarA = p.a();
                pVarA.getClass();
                try {
                    String strD = c1.b.d("wv_main_config", "locale");
                    if (!TextUtils.isEmpty(strD)) {
                        JSONObject jSONObject = new JSONObject(strD);
                        pVarA.f17028a = jSONObject.optString("currentLocale", null);
                        pVarA.f17029b = jSONObject.optString("lastLocale", null);
                    }
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
                ZCacheInitTask.getInstance().init();
                y.f.a();
                if (y.f.f16985a.f17011y) {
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
        this.f15557a = aVar;
    }

    public void setPackageZipPrefixAdapter(e.a aVar) {
        e.f15561b = aVar;
    }
}
