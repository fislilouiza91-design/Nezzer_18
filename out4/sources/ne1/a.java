package ne1;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.fragment.OpenBindCardFragment$adapter$1;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final hd1.k a;

    public a(@NotNull hd1.k kVar) {
        super(kVar.a());
        this.a = kVar;
    }

    public static void S(OpenBindCardFragment$adapter$1 openBindCardFragment$adapter$1, h hVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1589733541")) {
            iSurgeon.surgeon$dispatch("-1589733541", new Object[]{openBindCardFragment$adapter$1, hVar, view});
            return;
        }
        kotlin.jvm.internal.i.f(openBindCardFragment$adapter$1, "$onAddCard");
        kotlin.jvm.internal.i.f(hVar, "$data");
        openBindCardFragment$adapter$1.invoke(((b) hVar).e());
    }

    public final void T(@NotNull h hVar, @NotNull l<? super String, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "356446894")) {
            iSurgeon.surgeon$dispatch("356446894", new Object[]{this, hVar, lVar});
            return;
        }
        kotlin.jvm.internal.i.f(hVar, "data");
        kotlin.jvm.internal.i.f(lVar, "onAddCard");
        if (hVar instanceof b) {
            te.g gVarN = te.g.n();
            hd1.k kVar = this.a;
            b bVar = (b) hVar;
            gVarN.q(kVar.b, RequestParams.p().O0(bVar.c()));
            kVar.c.setText(bVar.d());
            kVar.a().setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.headerimage.g((OpenBindCardFragment$adapter$1) lVar, hVar, 4));
            kVar.a().setBackground(k.a());
        }
    }
}
