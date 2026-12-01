package qn1;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.Glide;
import com.bumptech.glide.i;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.html.HtmlTextView;
import org.jetbrains.annotations.NotNull;
import uf1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends on1.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // on1.a
    public final void a(@NotNull HtmlTextView htmlTextView, @NotNull String str, @NotNull on1.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "696298720")) {
            iSurgeon.surgeon$dispatch("696298720", new Object[]{this, htmlTextView, str, cVar});
            return;
        }
        d dVar = this.c ? new d(htmlTextView, cVar, this.b, new pn1.a(htmlTextView)) : new d(htmlTextView, cVar, this.b, new pn1.b(htmlTextView));
        dVar.n();
        i<Drawable> iVarR = Glide.with((View) htmlTextView).r(str);
        iVarR.V(dVar, null, iVarR, e.a);
    }
}
