package o61;

import android.app.Activity;
import com.alibaba.sky.auth.user.pojo.PasskeyChallengeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o implements m61.f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ i a;

    public o(i iVar) {
        this.a = iVar;
    }

    @Override // m61.f
    public final void a(PasskeyChallengeResult passkeyChallengeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1836847676")) {
            iSurgeon.surgeon$dispatch("1836847676", new Object[]{this, passkeyChallengeResult});
            return;
        }
        i iVar = this.a;
        Activity activityQ = iVar.q();
        if (activityQ == null || activityQ.isFinishing() || activityQ.isDestroyed() || iVar.r() == null) {
            return;
        }
        iVar.m(passkeyChallengeResult);
    }

    @Override // m61.f
    public final void onFailed(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-584639606")) {
            iSurgeon.surgeon$dispatch("-584639606", new Object[]{this, str, str2});
            return;
        }
        i iVar = this.a;
        Activity activityQ = iVar.q();
        if (activityQ == null || activityQ.isFinishing() || activityQ.isDestroyed() || iVar.r() == null) {
            return;
        }
        iVar.m(null);
    }
}
