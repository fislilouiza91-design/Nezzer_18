package ep1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.quickandautoreply.AutoReplySettingActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AutoReplySettingActivity a;

    public d(AutoReplySettingActivity autoReplySettingActivity) {
        this.a = autoReplySettingActivity;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1184556404")) {
            iSurgeon.surgeon$dispatch("1184556404", new Object[]{this});
        } else {
            this.a.finish();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "311186333")) {
            iSurgeon.surgeon$dispatch("311186333", new Object[]{this});
            return;
        }
        AutoReplySettingActivity autoReplySettingActivity = this.a;
        if (autoReplySettingActivity.f != null) {
            ((gp1.a) autoReplySettingActivity.f).b(autoReplySettingActivity.p);
        }
    }
}
