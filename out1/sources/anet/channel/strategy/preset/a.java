package anet.channel.strategy.preset;

import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AEStrategyPresetIp f4071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f4072b;

    public a(b bVar, AEStrategyPresetIp aEStrategyPresetIp) {
        this.f4072b = bVar;
        this.f4071a = aEStrategyPresetIp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1660817644")) {
            iSurgeon.surgeon$dispatch("-1660817644", new Object[]{this});
            return;
        }
        try {
            ALog.f("awcn.PresetIpInstance", "initPresetIpMap initialize started.", null, new Object[0]);
            b.a(this.f4072b, this.f4071a);
            ALog.f("awcn.PresetIpInstance", "initPresetIpMap initialize finished.", null, new Object[0]);
        } catch (Exception e10) {
            ALog.d("awcn.PresetIpInstance", "initPresetIpMap initialize failed.", null, e10, new Object[0]);
        }
    }
}
