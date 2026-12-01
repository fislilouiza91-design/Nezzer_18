package rn1;

import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.html.HtmlTextView;
import org.jetbrains.annotations.NotNull;
import qe.e;
import te.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends on1.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // on1.a
    public final void a(@NotNull HtmlTextView htmlTextView, @NotNull String str, @NotNull on1.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1049635116")) {
            iSurgeon.surgeon$dispatch("-1049635116", new Object[]{this, htmlTextView, str, cVar});
            return;
        }
        b bVar = this.c ? new b(htmlTextView, cVar, this.b, new pn1.a(htmlTextView)) : new b(htmlTextView, cVar, this.b, new pn1.b(htmlTextView));
        bVar.j();
        RequestParams requestParamsD0 = RequestParams.p().O0(str).d0(true);
        e<?> eVarE = bVar.e();
        if (eVarE != null) {
            eVarE.d();
        }
        bVar.i(bVar);
        g.h(htmlTextView.getContext()).q(bVar, requestParamsD0);
    }
}
