package l6;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends RecyclerView.OnScrollListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f14579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f14580b = 0;

    public e(b bVar) {
        this.f14579a = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(@NonNull RecyclerView recyclerView, int i10, int i11) {
        b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "466054369")) {
            iSurgeon.surgeon$dispatch("466054369", new Object[]{this, recyclerView, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        super.onScrolled(recyclerView, i10, i11);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f14580b <= 500 || (bVar = this.f14579a) == null) {
            return;
        }
        bVar.a();
        this.f14580b = jCurrentTimeMillis;
    }
}
