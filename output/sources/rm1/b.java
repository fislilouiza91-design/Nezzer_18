package rm1;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.bottomquickreply.QuickReplyListActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ QuickReplyListActivity f67546a;

    public b(QuickReplyListActivity quickReplyListActivity) {
        this.f67546a = quickReplyListActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1236892974")) {
            iSurgeon.surgeon$dispatch("1236892974", new Object[]{this, view});
        } else {
            this.f67546a.finish();
        }
    }
}
