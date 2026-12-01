package g80;

import com.ahe.android.hybridengine.r0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.viewmodel.i;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends r0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public WeakReference<i> a;

    @Nullable
    public final i a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "406471774")) {
            return (i) iSurgeon.surgeon$dispatch("406471774", new Object[]{this});
        }
        WeakReference<i> weakReference = this.a;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void b(@Nullable i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1264653316")) {
            iSurgeon.surgeon$dispatch("1264653316", new Object[]{this, iVar});
        } else {
            this.a = iVar != null ? new WeakReference<>(iVar) : null;
        }
    }
}
