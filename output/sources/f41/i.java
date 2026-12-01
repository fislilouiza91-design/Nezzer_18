package f41;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.view.im.ImChooseProductFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class i extends com.aliexpress.framework.module.adapter.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImChooseProductFragment.a f52676i;

    public i(@NonNull ImChooseProductFragment.a aVar) {
        super(aVar);
        this.f52676i = aVar;
    }

    @Override // com.aliexpress.framework.module.adapter.c, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1088917116") ? ((Integer) iSurgeon.surgeon$dispatch("1088917116", new Object[]{this})).intValue() : this.f52676i.getItemCount() + 1;
    }
}
