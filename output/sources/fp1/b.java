package fp1;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.quickandautoreply.beans.SellerQuickReplyInfo;
import ep1.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements View.OnLongClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f52930b;

    public b(c cVar, int i12) {
        this.f52930b = cVar;
        this.f52929a = i12;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1533860533")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1533860533", new Object[]{this, view})).booleanValue();
        }
        c cVar = this.f52930b;
        k kVar = cVar.f52933c;
        if (kVar != null) {
            kVar.b(((SellerQuickReplyInfo) cVar.f52931a.get(this.f52929a)).id);
        }
        return false;
    }
}
