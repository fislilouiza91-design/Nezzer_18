package w6;

import android.taobao.windvane.jsbridge.WVPluginManager;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    public static void a(JSONObject jSONObject, boolean z10) {
        String string = jSONObject.getString("errCode");
        AppMonitor.Stat.commit("networkPrefer", "netDetectError", DimensionValueSet.create().setValue("host", jSONObject.getString("domain")).setValue(WVPluginManager.KEY_METHOD, jSONObject.getString(WVPluginManager.KEY_METHOD)).setValue("errCode", string).setValue("errMsg", jSONObject.getString("errMsg")), MeasureValueSet.create().setValue("error_count", z10 ? 1.0d : 0.0d));
    }
}
