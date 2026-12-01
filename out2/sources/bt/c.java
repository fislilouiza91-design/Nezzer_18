package bt;

import android.content.Context;
import c1.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.jscore.uniapi.util.AHEUniAPIUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    public final void a(@NotNull Context context, @NotNull String str, @Nullable AHEUniAPIUtil.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "860184229")) {
            iSurgeon.surgeon$dispatch("860184229", new Object[]{this, context, str, aVar});
        } else {
            i.f(context, str, aVar);
        }
    }
}
