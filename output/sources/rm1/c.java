package rm1;

import android.content.Intent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.bottomquickreply.QuickReplyListActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ QuickReplyListActivity f67547a;

    public c(QuickReplyListActivity quickReplyListActivity) {
        this.f67547a = quickReplyListActivity;
    }

    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1131795549")) {
            iSurgeon.surgeon$dispatch("-1131795549", new Object[]{this, str});
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("quickreply_item_clicked_value", str);
        QuickReplyListActivity quickReplyListActivity = this.f67547a;
        quickReplyListActivity.setResult(-1, intent);
        quickReplyListActivity.finish();
    }
}
