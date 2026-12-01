package ep1;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.quickandautoreply.QuickReplySettingActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ QuickReplySettingActivity a;

    public n(QuickReplySettingActivity quickReplySettingActivity) {
        this.a = quickReplySettingActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1060596731")) {
            iSurgeon.surgeon$dispatch("-1060596731", new Object[]{this, view});
        } else {
            this.a.finish();
        }
    }
}
