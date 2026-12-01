package tw;

import android.graphics.drawable.Drawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // qe.e
    public final void c(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "998418133")) {
            iSurgeon.surgeon$dispatch("998418133", new Object[]{this, obj});
        } else {
            boolean z12 = obj instanceof Drawable;
        }
    }
}
