package vr0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.launcher.Constants;
import com.taobao.android.launcher.common.api.switches.ILauncherSwitch;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c implements ILauncherSwitch {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f71696a = new c();

    @Override // com.taobao.android.launcher.common.api.switches.ILauncherSwitch
    public final long getIdleDelay() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "824249496")) {
            return ((Long) iSurgeon.surgeon$dispatch("824249496", new Object[]{this})).longValue();
        }
        return 1000L;
    }

    @Override // com.taobao.android.launcher.common.api.switches.ILauncherSwitch
    public final boolean isDAGReportEnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-830051334")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-830051334", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // com.taobao.android.launcher.common.api.switches.ILauncherSwitch
    public final boolean isStageSwitchOn(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2043706868")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2043706868", new Object[]{this, str})).booleanValue();
        }
        if (i.a(str, Constants.STAGE_MAIN_BOOT_FINISH)) {
            return false;
        }
        i.a(str, Constants.STAGE_MAIN_IDLE);
        return true;
    }

    @Override // com.taobao.android.launcher.common.api.switches.ILauncherSwitch
    public final boolean isSwitchOn(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1942744626")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1942744626", new Object[]{this, str})).booleanValue();
        }
        return true;
    }
}
