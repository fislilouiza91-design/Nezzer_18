package xu;

import com.ahe.android.hybridengine.r0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends r0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public WeakReference<com.aliexpress.android.aeaicart.viewmodel.a> a;

    public a() {
        this(0);
    }

    @Nullable
    public final com.aliexpress.android.aeaicart.viewmodel.a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "969679643")) {
            return (com.aliexpress.android.aeaicart.viewmodel.a) iSurgeon.surgeon$dispatch("969679643", new Object[]{this});
        }
        WeakReference<com.aliexpress.android.aeaicart.viewmodel.a> weakReference = this.a;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void b(@Nullable com.aliexpress.android.aeaicart.viewmodel.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1576421163")) {
            iSurgeon.surgeon$dispatch("-1576421163", new Object[]{this, aVar});
        } else {
            this.a = aVar != null ? new WeakReference<>(aVar) : null;
        }
    }

    public a(int i) {
        this.a = null;
    }
}
