package fp1;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.quickandautoreply.beans.SellerQuickReplyInfo;
import ep1.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements View.OnLongClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;

    public b(c cVar, int i) {
        this.b = cVar;
        this.a = i;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1533860533")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1533860533", new Object[]{this, view})).booleanValue();
        }
        c cVar = this.b;
        k kVar = cVar.c;
        if (kVar != null) {
            kVar.b(((SellerQuickReplyInfo) cVar.a.get(this.a)).id);
        }
        return false;
    }
}
