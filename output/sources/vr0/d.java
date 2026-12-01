package vr0;

import android.app.Activity;
import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.launcher.common.api.OnDemandReceiver;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d implements OnDemandReceiver {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public final void onActivityCreated(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1574211261")) {
            iSurgeon.surgeon$dispatch("1574211261", new Object[]{this, activity});
        }
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public final void onAppCreated(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "592175913")) {
            iSurgeon.surgeon$dispatch("592175913", new Object[]{this, context});
        }
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public final void onAppCreatedBegin(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1657822086")) {
            iSurgeon.surgeon$dispatch("1657822086", new Object[]{this, context});
        }
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public final void onBackground(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-217371190")) {
            iSurgeon.surgeon$dispatch("-217371190", new Object[]{this, activity});
        }
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public final void onBootFinished() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-367622110")) {
            iSurgeon.surgeon$dispatch("-367622110", new Object[]{this});
        }
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public final void onColdLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-483015841")) {
            iSurgeon.surgeon$dispatch("-483015841", new Object[]{this});
        }
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public final void onFirstActivityCreated(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "327057935")) {
            iSurgeon.surgeon$dispatch("327057935", new Object[]{this, activity});
        }
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public final void onFirstActivityDestroyed(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "332019710")) {
            iSurgeon.surgeon$dispatch("332019710", new Object[]{this, activity});
        }
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public final void onFirstActivityStarted(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2079297174")) {
            iSurgeon.surgeon$dispatch("2079297174", new Object[]{this, activity});
        }
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public final void onFirstActivityStopped(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1870465738")) {
            iSurgeon.surgeon$dispatch("1870465738", new Object[]{this, activity});
        }
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public final void onForeground(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "346909525")) {
            iSurgeon.surgeon$dispatch("346909525", new Object[]{this, activity});
        }
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public final void onIdle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-333646638")) {
            iSurgeon.surgeon$dispatch("-333646638", new Object[]{this});
        }
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public final void onLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "215589851")) {
            iSurgeon.surgeon$dispatch("215589851", new Object[]{this});
        }
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public final void onLogout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1726147812")) {
            iSurgeon.surgeon$dispatch("-1726147812", new Object[]{this});
        }
    }

    @Override // com.taobao.android.launcher.common.api.OnDemandReceiver
    public final void onSchemaWaked(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1868561481")) {
            iSurgeon.surgeon$dispatch("-1868561481", new Object[]{this, activity});
        }
    }
}
