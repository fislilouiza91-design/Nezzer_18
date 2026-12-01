package pp1;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends GridLayoutManager.SpanSizeLookup {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public WeakReference<i> a;

    @NonNull
    public final WeakReference<GridLayoutManager> b;

    public a(@NonNull i iVar, @NonNull GridLayoutManager gridLayoutManager) {
        this.a = new WeakReference<>(iVar);
        this.b = new WeakReference<>(gridLayoutManager);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1168044579")) {
            iSurgeon.surgeon$dispatch("1168044579", new Object[]{this});
        } else {
            this.a.clear();
        }
    }

    public final void b(@NonNull i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-294807155")) {
            iSurgeon.surgeon$dispatch("-294807155", new Object[]{this, iVar});
        } else {
            this.a.clear();
            this.a = new WeakReference<>(iVar);
        }
    }

    public final int getSpanSize(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1191535586")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1191535586", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        i iVar = this.a.get();
        GridLayoutManager gridLayoutManager = this.b.get();
        if (iVar == null || gridLayoutManager == null) {
            return 1;
        }
        return iVar.g(i, gridLayoutManager.getSpanCount());
    }
}
