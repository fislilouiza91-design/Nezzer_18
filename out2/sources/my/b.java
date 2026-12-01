package my;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ny.d;
import org.jetbrains.annotations.NotNull;
import py.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @NotNull
    public final a a(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "223158383")) {
            return (a) iSurgeon.surgeon$dispatch("223158383", new Object[]{this, context});
        }
        h hVar = new h(new ny.b(new ny.h(), ny.a.b.a(context)));
        return new a(hVar, hVar, new d(context));
    }
}
