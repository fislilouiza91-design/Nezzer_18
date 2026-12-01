package e20;

import android.content.ContextWrapper;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import x40.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(ContextWrapper contextWrapper) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-438016658")) {
            iSurgeon.surgeon$dispatch("-438016658", new Object[]{contextWrapper});
        } else if (e.a.k()) {
            f20.a.a(contextWrapper).a();
            f20.a.d(contextWrapper);
        }
    }

    public static View b(ContextWrapper contextWrapper, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-118521527")) {
            return (View) iSurgeon.surgeon$dispatch("-118521527", new Object[]{contextWrapper, Integer.valueOf(i)});
        }
        if (e.a.k()) {
            return f20.a.a(contextWrapper).b(i);
        }
        return null;
    }
}
