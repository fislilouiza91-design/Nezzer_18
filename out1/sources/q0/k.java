package q0;

import android.taobao.windvane.config.WVConfigManager;
import android.taobao.windvane.config.WVConfigUpdateCallback;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k extends android.taobao.windvane.connect.c<android.taobao.windvane.connect.e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WVConfigUpdateCallback f15368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f15369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f15370c;

    public k(j jVar, WVConfigUpdateCallback wVConfigUpdateCallback, String str) {
        this.f15370c = jVar;
        this.f15368a = wVConfigUpdateCallback;
        this.f15369b = str;
    }

    @Override // android.taobao.windvane.connect.c
    public void onError(int i10, String str) {
        WVConfigUpdateCallback wVConfigUpdateCallback = this.f15368a;
        if (wVConfigUpdateCallback != null) {
            WVConfigManager.b bVar = (WVConfigManager.b) wVConfigUpdateCallback;
            bVar.a(this.f15369b, str);
            bVar.b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.UNKNOWN_ERROR, 0);
        }
        j jVar = j.f15366a;
        c1.n.a();
        super.onError(i10, str);
    }

    @Override // android.taobao.windvane.connect.c
    public void onFinish(android.taobao.windvane.connect.e eVar, int i10) {
        byte[] bArr;
        JSONObject jSONObject;
        boolean z10;
        i rule;
        WVConfigUpdateCallback wVConfigUpdateCallback = this.f15368a;
        if (wVConfigUpdateCallback == null) {
            return;
        }
        if (eVar == null || (bArr = eVar.f279c) == null) {
            ((WVConfigManager.b) wVConfigUpdateCallback).b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.NULL_DATA, 0);
            return;
        }
        try {
            String str = new String(bArr, "utf-8");
            j jVar = this.f15370c;
            if (!TextUtils.isEmpty(str)) {
                try {
                    jSONObject = new JSONObject(str);
                    z10 = true;
                } catch (JSONException unused) {
                    "parseJsonResult fail, str = ".concat(str);
                    c1.n.g();
                    jSONObject = null;
                    z10 = false;
                }
                JSONObject jSONObject2 = z10 ? jSONObject : null;
                if (jSONObject2 != null && (rule = jVar.parseRule(jSONObject2.toString())) != null) {
                    jVar.config = rule;
                    c1.b.h("wv_main_config", "monitorwv-data", str);
                    ((WVConfigManager.b) wVConfigUpdateCallback).b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.SUCCESS, 1);
                    return;
                }
            }
            ((WVConfigManager.b) wVConfigUpdateCallback).b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.NO_VERSION, 0);
        } catch (UnsupportedEncodingException unused2) {
            ((WVConfigManager.b) wVConfigUpdateCallback).b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.ENCODING_ERROR, 0);
        }
    }
}
