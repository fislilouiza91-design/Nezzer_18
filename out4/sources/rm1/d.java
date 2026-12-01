package rm1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.bottomquickreply.QuickReplyListActivity;
import com.lazada.msg.ui.quickandautoreply.beans.SellerQuickReplyInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements ep1.e.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ QuickReplyListActivity a;

    public d(QuickReplyListActivity quickReplyListActivity) {
        this.a = quickReplyListActivity;
    }

    @Override // ep1.e.c
    public final void a(List<SellerQuickReplyInfo> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1708865220")) {
            iSurgeon.surgeon$dispatch("-1708865220", new Object[]{this, list});
            return;
        }
        ArrayList arrayList = new ArrayList();
        QuickReplyListActivity quickReplyListActivity = this.a;
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < list.size(); i++) {
                arrayList.add(list.get(i).value);
            }
            quickReplyListActivity.c.clear();
            quickReplyListActivity.c.addAll(arrayList);
        }
        quickReplyListActivity.d.notifyDataSetChanged();
    }
}
