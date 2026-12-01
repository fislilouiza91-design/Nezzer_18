package c30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.Event;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements c30.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        public static final c a = new c();
    }

    public static c a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1201151238") ? (c) iSurgeon.surgeon$dispatch("1201151238", new Object[0]) : a.a;
    }

    @Override // c30.a
    public final void onJumpPagePause(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1171512738")) {
            iSurgeon.surgeon$dispatch("1171512738", new Object[]{this, str});
        } else {
            y20.a.X().m0(str);
        }
    }

    @Override // c30.a
    public final void onJumpPageResume(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1037195065")) {
            iSurgeon.surgeon$dispatch("1037195065", new Object[]{this, str});
        } else {
            y20.a.X().n0(str);
        }
    }

    @Override // c30.a
    public final void startJump(BaseConfigItem baseConfigItem, Event event, String str, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2005873045")) {
            iSurgeon.surgeon$dispatch("-2005873045", new Object[]{this, baseConfigItem, event, str, Integer.valueOf(i)});
        } else {
            y20.a.X().D0(baseConfigItem, event, str, i);
        }
    }

    @Override // c30.a
    public final void updateJumpInfo(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-404180911")) {
            iSurgeon.surgeon$dispatch("-404180911", new Object[]{this, str, str2, str3});
        } else {
            y20.a.X().I0(str, str2, str3);
        }
    }
}
