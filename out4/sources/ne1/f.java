package ne1;

import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import hd1.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final u a;

    public f(@NotNull u uVar) {
        super(uVar.a());
        this.a = uVar;
    }

    public final void S(@NotNull h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1985673028")) {
            iSurgeon.surgeon$dispatch("-1985673028", new Object[]{this, hVar});
            return;
        }
        kotlin.jvm.internal.i.f(hVar, "data");
        if (hVar instanceof e) {
            u uVar = this.a;
            e eVar = (e) hVar;
            uVar.b.setText(eVar.d());
            uVar.c.setText(eVar.c());
        }
    }
}
