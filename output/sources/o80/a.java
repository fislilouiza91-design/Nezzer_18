package o80;

import android.widget.PopupWindow;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends PopupWindow {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.widget.PopupWindow
    public final void update(int i12, int i13, int i14, int i15, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1462141551")) {
            iSurgeon.surgeon$dispatch("-1462141551", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), Boolean.valueOf(z12)});
            return;
        }
        try {
            super.update(i12, i13, i14, i15, z12);
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }
}
