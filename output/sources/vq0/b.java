package vq0;

import android.graphics.drawable.Drawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b extends xq0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // qe.e
    public final void c(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1633018154")) {
            iSurgeon.surgeon$dispatch("-1633018154", new Object[]{this, obj});
        } else {
            boolean z12 = obj instanceof Drawable;
        }
    }
}
