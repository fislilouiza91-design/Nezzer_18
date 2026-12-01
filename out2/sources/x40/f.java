package x40;

import android.annotation.SuppressLint;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SuppressLint({"StaticFieldLeak"})
public final class f extends ib0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f d = new f();

    @NotNull
    public static final String e = "pref_key_home_tab_ae_icon";

    @NotNull
    public static final String f = "homeRenderByAHE";

    @Override // ib0.b
    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-414235429") ? (String) iSurgeon.surgeon$dispatch("-414235429", new Object[]{this}) : "com.alibaba.aliexpresshd.home";
    }

    @NotNull
    public final String r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "388668787") ? (String) iSurgeon.surgeon$dispatch("388668787", new Object[]{this}) : f;
    }

    @NotNull
    public final String s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "907121247") ? (String) iSurgeon.surgeon$dispatch("907121247", new Object[]{this}) : e;
    }
}
