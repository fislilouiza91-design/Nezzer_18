package fp1;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.quickandautoreply.beans.SellerQuickReplyInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f52936b;

    public d(e eVar, int i12) {
        this.f52936b = eVar;
        this.f52935a = i12;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1446031971")) {
            iSurgeon.surgeon$dispatch("-1446031971", new Object[]{this, view});
            return;
        }
        e eVar = this.f52936b;
        com.lazada.msg.ui.quickandautoreply.sellerquickreplypanel.a aVar = eVar.f52939c;
        if (aVar != null) {
            aVar.a((SellerQuickReplyInfo) eVar.f52938b.get(this.f52935a));
        }
    }
}
