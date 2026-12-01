package anet.channel.strategy;

import android.util.Log;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f4053a;

    public l(k kVar) {
        this.f4053a = kVar;
    }

    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1751155832")) {
            iSurgeon.surgeon$dispatch("-1751155832", new Object[]{this, str});
            return;
        }
        ALog.f("awcn.netd.NetDetectAdapter", "amdc-push AmdcStrategyPushListener收到更新策略", null, new Object[0]);
        try {
            r3.g.f().d(new r3.e(1, (JSONObject) new JSONTokener(str).nextValue()));
        } catch (Throwable th2) {
            ALog.e("awcn.netd.NetDetectAdapter", "amdc-push update error " + Log.getStackTraceString(th2), null, new Object[0]);
        }
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "864040965")) {
            iSurgeon.surgeon$dispatch("864040965", new Object[]{this, str});
            return;
        }
        p pVar = this.f4053a.f4043b;
        if (pVar != null) {
            pVar.x(str);
        }
    }
}
