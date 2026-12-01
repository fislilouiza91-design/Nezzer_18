package ep1;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.quickandautoreply.AutoReplySettingActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AutoReplySettingActivity a;

    public b(AutoReplySettingActivity autoReplySettingActivity) {
        this.a = autoReplySettingActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "935373346")) {
            iSurgeon.surgeon$dispatch("935373346", new Object[]{this, view});
        } else {
            AutoReplySettingActivity autoReplySettingActivity = this.a;
            ((gp1.a) autoReplySettingActivity.f).b(autoReplySettingActivity.p);
        }
    }
}
