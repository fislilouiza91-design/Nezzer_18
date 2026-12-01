package fp1;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.quickandautoreply.beans.SellerQuickReplyInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ int a;
    public final /* synthetic */ e b;

    public d(e eVar, int i) {
        this.b = eVar;
        this.a = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1446031971")) {
            iSurgeon.surgeon$dispatch("-1446031971", new Object[]{this, view});
            return;
        }
        e eVar = this.b;
        com.lazada.msg.ui.quickandautoreply.sellerquickreplypanel.a aVar = eVar.c;
        if (aVar != null) {
            aVar.a((SellerQuickReplyInfo) eVar.b.get(this.a));
        }
    }
}
