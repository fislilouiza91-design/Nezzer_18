package ep1;

import android.content.Intent;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.quickandautoreply.QuickReplyEditActivity;
import com.lazada.msg.ui.quickandautoreply.QuickReplySettingActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ QuickReplySettingActivity a;

    public l(QuickReplySettingActivity quickReplySettingActivity) {
        this.a = quickReplySettingActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1335356345")) {
            iSurgeon.surgeon$dispatch("-1335356345", new Object[]{this, view});
            return;
        }
        Intent intent = new Intent();
        QuickReplySettingActivity quickReplySettingActivity = this.a;
        intent.setClass(quickReplySettingActivity, QuickReplyEditActivity.class);
        quickReplySettingActivity.startActivityForResult(intent, 1);
        quickReplySettingActivity.overridePendingTransition(0, 0);
    }
}
