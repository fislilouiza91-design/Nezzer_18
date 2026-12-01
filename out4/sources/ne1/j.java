package ne1;

import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import hd1.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final t a;

    public j(@NotNull t tVar) {
        super(tVar.a());
        this.a = tVar;
    }

    public final void S(@NotNull h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1990597925")) {
            iSurgeon.surgeon$dispatch("1990597925", new Object[]{this, hVar});
            return;
        }
        kotlin.jvm.internal.i.f(hVar, "data");
        if (hVar instanceof i) {
            te.g gVarN = te.g.n();
            t tVar = this.a;
            i iVar = (i) hVar;
            gVarN.q(tVar.b, RequestParams.p().O0(iVar.c()));
            te.g.n().q(tVar.c, RequestParams.p().O0(iVar.e()));
            te.g.n().q(tVar.d, RequestParams.p().O0(iVar.f()));
            te.g.n().q(tVar.e, RequestParams.p().O0(iVar.g()));
            tVar.f.setText(iVar.d());
            tVar.g.setText(iVar.h());
        }
    }
}
