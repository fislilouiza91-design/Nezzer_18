package vw;

import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements com.ahe.android.hybridengine.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final x0 a;

    public c(@Nullable x0 x0Var) {
        this.a = x0Var;
    }

    @Nullable
    public final x0 a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "672092913") ? (x0) iSurgeon.surgeon$dispatch("672092913", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String[] b() {
        String[] strArr;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1353535110")) {
            return (String[]) iSurgeon.surgeon$dispatch("-1353535110", new Object[]{this});
        }
        String string = com.aidc.immortal.a.a.getSharedPreferences("com.alibaba.aliexpresshd.home", 0).getString("ahePreloadTemplate", InitSecurityBridge.BLANK_STRING);
        return (string == null || (strArr = (String[]) w.M(string, new String[]{","}, 0, 6).toArray(new String[0])) == null) ? new String[0] : strArr;
    }
}
