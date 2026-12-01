package q0;

import android.taobao.windvane.config.WVConfigManager;
import android.taobao.windvane.config.WVConfigUpdateCallback;
import android.text.TextUtils;
import com.taobao.accs.common.Constants;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile j f66085a = null;
    public i config = new i();

    public class a extends y.h {
        public a() {
        }

        @Override // y.h
        public void update(String str, WVConfigUpdateCallback wVConfigUpdateCallback) {
            String snapshotN = getSnapshotN();
            j jVar = j.f66085a;
            j jVar2 = j.this;
            if (y.f.f73589a.f73593c != 2) {
                ((WVConfigManager.b) wVConfigUpdateCallback).b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.UPDATE_DISABLED, 0);
                return;
            }
            if (TextUtils.isEmpty(str)) {
                str = WVConfigManager.c().b("3", jVar2.config.f66084v, y.i.b(), snapshotN);
            }
            android.taobao.windvane.connect.b bVarC = android.taobao.windvane.connect.b.c();
            k kVar = new k(jVar2, wVConfigUpdateCallback, str);
            bVarC.getClass();
            android.taobao.windvane.connect.b.a(str, kVar);
        }
    }

    public static class b implements z0.b {
        @Override // z0.b
        public z0.c onEvent(int i12, z0.a aVar, Object... objArr) {
            if (i12 != 1002) {
                return null;
            }
            try {
                double d12 = j.getInstance().config.perfCheckSampleRate;
                String str = j.getInstance().config.perfCheckURL;
                if (TextUtils.isEmpty("scriptUrl") || d12 <= Math.random()) {
                    return null;
                }
                aVar.f75006a.evaluateJavascript("(function(d){var s = d.createElement('script');s.src='" + str + "';d.head.appendChild(s);})(document)");
                return null;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public static j getInstance() {
        if (f66085a == null) {
            synchronized (j.class) {
                try {
                    if (f66085a == null) {
                        f66085a = new j();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f66085a;
    }

    public void init() {
        try {
            String strE = c1.b.e("monitorwv-data", "");
            if (!TextUtils.isEmpty(strE)) {
                this.config = parseRule(strE);
            }
        } catch (Exception unused) {
        }
        WVConfigManager wVConfigManagerC = WVConfigManager.c();
        wVConfigManagerC.f741b.put(Constants.KEY_MONIROT, new a());
        z0.d.c().a(new b());
    }

    public i parseRule(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            i iVar = new i();
            String strOptString = jSONObject.optString(MtopJSBridge.MtopJSParam.V, "");
            iVar.f66084v = strOptString;
            if (TextUtils.isEmpty(strOptString)) {
                return null;
            }
            iVar.stat.onLoad = jSONObject.optLong("minLoadTime", 0L);
            iVar.stat.onDomLoad = jSONObject.optLong("minDomLoadTime", 0L);
            iVar.stat.resTime = jSONObject.optLong("minResTime", 0L);
            iVar.stat.netstat = jSONObject.optBoolean("reportNetStat", false);
            iVar.stat.resSample = jSONObject.optInt("resSample", 100);
            iVar.isErrorBlacklist = jSONObject.optString("errorType", "b").equals("b");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("errorRule");
            if (jSONArrayOptJSONArray != null) {
                for (int i12 = 0; i12 < jSONArrayOptJSONArray.length(); i12++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i12);
                    if (jSONObjectOptJSONObject != null) {
                        iVar.errorRule.add(iVar.newErrorRuleInstance(jSONObjectOptJSONObject.optString("url", ""), jSONObjectOptJSONObject.optString("msg", ""), jSONObjectOptJSONObject.optString("code", "")));
                    }
                }
            }
            iVar.perfCheckSampleRate = jSONObject.optDouble("perfCheckSampleRate", 0.0d);
            iVar.perfCheckURL = jSONObject.optString("perfCheckURL", "");
            return iVar;
        } catch (JSONException unused) {
            c1.n.g();
            return null;
        }
    }
}
