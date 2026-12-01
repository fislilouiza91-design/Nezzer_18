package ep1;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.quickandautoreply.AutoReplySettingActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AutoReplySettingActivity f52346a;

    public c(AutoReplySettingActivity autoReplySettingActivity) {
        this.f52346a = autoReplySettingActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1074730495")) {
            iSurgeon.surgeon$dispatch("-1074730495", new Object[]{this, view});
            return;
        }
        AutoReplySettingActivity autoReplySettingActivity = this.f52346a;
        if (autoReplySettingActivity.f48141t) {
            AutoReplySettingActivity.access$300(autoReplySettingActivity);
        } else {
            autoReplySettingActivity.finish();
        }
    }
}
