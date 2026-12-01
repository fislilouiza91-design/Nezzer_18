package e30;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.norm.IConfigAdapter;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import org.json.JSONObject;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements IConfigAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final IConfigAdapter a;
    public JSONObject b;

    public a(IConfigAdapter iConfigAdapter, JSONObject jSONObject) {
        this.a = iConfigAdapter;
        this.b = jSONObject;
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IConfigAdapter
    public final void addConfigObserver(Context context, PopLayer popLayer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1298750239")) {
            iSurgeon.surgeon$dispatch("-1298750239", new Object[]{this, context, popLayer});
        }
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IConfigAdapter
    public final String getConfigItemByKey(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1673916361")) {
            return (String) iSurgeon.surgeon$dispatch("-1673916361", new Object[]{this, context, str});
        }
        try {
            boolean zX = PopLayer.m().x();
            IConfigAdapter iConfigAdapter = this.a;
            return zX ? this.b.optString(str, iConfigAdapter.getConfigItemByKey(context, str)) : new JSONObject(y20.a.X().H()).optString(str, iConfigAdapter.getConfigItemByKey(context, str));
        } catch (Throwable th) {
            f.h("FakeIConfigAdapter.getConfigItemByKey.error.", th);
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IConfigAdapter
    public final List<String> getPagePopMutexRules(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1239214523")) {
            return (List) iSurgeon.surgeon$dispatch("1239214523", new Object[]{this, str});
        }
        return null;
    }

    @Override // com.aliexpress.android.globalhouyi.norm.IConfigAdapter
    public final void initializeConfigContainer(Context context, PopLayer popLayer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-54838229")) {
            iSurgeon.surgeon$dispatch("-54838229", new Object[]{this, context, popLayer});
        }
    }
}
