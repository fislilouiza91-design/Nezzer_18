package ub0;

import android.content.Context;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2029941343")) {
            iSurgeon.surgeon$dispatch("2029941343", new Object[]{this, view});
        } else {
            dh0.f.j(view);
        }
    }

    public final boolean b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-893501664") ? ((Boolean) iSurgeon.surgeon$dispatch("-893501664", new Object[]{this, context})).booleanValue() : dh0.f.d();
    }
}
