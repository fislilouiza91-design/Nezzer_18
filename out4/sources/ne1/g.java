package ne1;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.fragment.OpenBindCardFragment$adapter$2;
import hd1.s;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final s a;

    public g(@NotNull s sVar) {
        super(sVar.a());
        this.a = sVar;
    }

    public static void S(h hVar, OpenBindCardFragment$adapter$2 openBindCardFragment$adapter$2, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2144493238")) {
            iSurgeon.surgeon$dispatch("-2144493238", new Object[]{hVar, openBindCardFragment$adapter$2, view});
            return;
        }
        kotlin.jvm.internal.i.f(hVar, "$data");
        kotlin.jvm.internal.i.f(openBindCardFragment$adapter$2, "$onCardSelected");
        if (((c) hVar).i()) {
            openBindCardFragment$adapter$2.invoke(hVar);
        }
    }

    public final void T(@NotNull h hVar, @NotNull l<? super c, kotlin.l> lVar) {
        int i = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-53072279")) {
            iSurgeon.surgeon$dispatch("-53072279", new Object[]{this, hVar, lVar});
            return;
        }
        kotlin.jvm.internal.i.f(hVar, "data");
        kotlin.jvm.internal.i.f(lVar, "onCardSelected");
        if (hVar instanceof c) {
            c cVar = (c) hVar;
            if (!cVar.i()) {
                i = 3;
            } else if (!cVar.j()) {
                i = 1;
            }
            s sVar = this.a;
            sVar.d.select(i);
            int length = cVar.c().length();
            ImageView imageView = sVar.c;
            if (length == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                te.g.n().q(imageView, RequestParams.p().O0(cVar.c()));
            }
            sVar.e.setText(cVar.h());
            boolean zIsEmpty = TextUtils.isEmpty(cVar.e());
            ImageView imageView2 = sVar.b;
            TextView textView = sVar.f;
            if (zIsEmpty || TextUtils.isEmpty(cVar.g())) {
                textView.setVisibility(8);
                imageView2.setVisibility(8);
            } else {
                textView.setVisibility(0);
                imageView2.setVisibility(0);
                textView.setText(cVar.e());
                te.g.n().q(imageView2, RequestParams.p().O0(cVar.g()));
            }
            sVar.a().setBackground(cVar.i() ? k.a() : k.b());
            sVar.a().setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.headerimage.h(hVar, (OpenBindCardFragment$adapter$2) lVar, 3));
        }
    }
}
