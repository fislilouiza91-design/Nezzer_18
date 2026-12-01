package pp1;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends GridLayoutManager.SpanSizeLookup {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public WeakReference<i> f65922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final WeakReference<GridLayoutManager> f65923b;

    public a(@NonNull i iVar, @NonNull GridLayoutManager gridLayoutManager) {
        this.f65922a = new WeakReference<>(iVar);
        this.f65923b = new WeakReference<>(gridLayoutManager);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1168044579")) {
            iSurgeon.surgeon$dispatch("1168044579", new Object[]{this});
        } else {
            this.f65922a.clear();
        }
    }

    public final void b(@NonNull i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-294807155")) {
            iSurgeon.surgeon$dispatch("-294807155", new Object[]{this, iVar});
        } else {
            this.f65922a.clear();
            this.f65922a = new WeakReference<>(iVar);
        }
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
    public final int getSpanSize(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1191535586")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1191535586", new Object[]{this, Integer.valueOf(i12)})).intValue();
        }
        i iVar = this.f65922a.get();
        GridLayoutManager gridLayoutManager = this.f65923b.get();
        if (iVar == null || gridLayoutManager == null) {
            return 1;
        }
        return iVar.g(i12, gridLayoutManager.getSpanCount());
    }
}
