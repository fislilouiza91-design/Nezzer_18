package m51;

import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.mtop.wvplugin.ANetBridge;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WVCallBackContext f61701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f61702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JSONObject f61703c;

    public d() {
        this.f61701a = null;
        this.f61702b = false;
        this.f61703c = new JSONObject();
    }

    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1534989132")) {
            iSurgeon.surgeon$dispatch("-1534989132", new Object[]{this, "code", str});
        } else {
            if (str == null) {
                return;
            }
            try {
                this.f61703c.put("code", str);
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
        }
    }

    public final void b(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1889566460")) {
            iSurgeon.surgeon$dispatch("-1889566460", new Object[]{this, ANetBridge.RESULT_KEY, jSONArray});
        } else {
            if (jSONArray == null) {
                return;
            }
            try {
                this.f61703c.put(ANetBridge.RESULT_KEY, jSONArray);
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
        }
    }

    public final WVCallBackContext c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-277235740") ? (WVCallBackContext) iSurgeon.surgeon$dispatch("-277235740", new Object[]{this}) : this.f61701a;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1480021034") ? ((Boolean) iSurgeon.surgeon$dispatch("-1480021034", new Object[]{this})).booleanValue() : this.f61702b;
    }

    public final void e(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1964427681")) {
            iSurgeon.surgeon$dispatch("-1964427681", new Object[]{this, jSONObject});
        } else {
            this.f61703c = jSONObject;
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1413740470")) {
            iSurgeon.surgeon$dispatch("1413740470", new Object[]{this, Boolean.TRUE});
        } else {
            this.f61702b = true;
        }
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-37142355") ? (String) iSurgeon.surgeon$dispatch("-37142355", new Object[]{this}) : this.f61703c.toString();
    }

    public d(WVCallBackContext wVCallBackContext) {
        this.f61701a = null;
        this.f61702b = false;
        this.f61703c = new JSONObject();
        this.f61701a = wVCallBackContext;
    }
}
