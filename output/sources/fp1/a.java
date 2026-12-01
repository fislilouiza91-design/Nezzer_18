package fp1;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.quickandautoreply.beans.SellerQuickReplyInfo;
import ep1.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f52928b;

    public a(c cVar, int i12) {
        this.f52928b = cVar;
        this.f52927a = i12;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1765666948")) {
            iSurgeon.surgeon$dispatch("1765666948", new Object[]{this, view});
            return;
        }
        c cVar = this.f52928b;
        k kVar = cVar.f52933c;
        if (kVar != null) {
            kVar.a((SellerQuickReplyInfo) cVar.f52931a.get(this.f52927a));
        }
    }
}
