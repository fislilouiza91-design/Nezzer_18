package ep1;

import android.content.Intent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.quickandautoreply.QuickReplyEditActivity;
import com.lazada.msg.ui.quickandautoreply.QuickReplySettingActivity;
import com.lazada.msg.ui.quickandautoreply.beans.SellerQuickReplyInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ QuickReplySettingActivity f52363a;

    public k(QuickReplySettingActivity quickReplySettingActivity) {
        this.f52363a = quickReplySettingActivity;
    }

    public final void a(SellerQuickReplyInfo sellerQuickReplyInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-224509324")) {
            iSurgeon.surgeon$dispatch("-224509324", new Object[]{this, sellerQuickReplyInfo});
            return;
        }
        if (sellerQuickReplyInfo == null) {
            return;
        }
        Intent intent = new Intent();
        QuickReplySettingActivity quickReplySettingActivity = this.f52363a;
        intent.setClass(quickReplySettingActivity, QuickReplyEditActivity.class);
        intent.putExtra(QuickReplySettingActivity.REQ_SETTING_KEY_VALUE, sellerQuickReplyInfo.value);
        intent.putExtra(QuickReplySettingActivity.REQ_SETTING_KEY_ID, sellerQuickReplyInfo.id);
        quickReplySettingActivity.startActivityForResult(intent, 1);
        quickReplySettingActivity.overridePendingTransition(0, 0);
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-463534652")) {
            iSurgeon.surgeon$dispatch("-463534652", new Object[]{this, str});
        } else {
            QuickReplySettingActivity.access$000(this.f52363a, str);
        }
    }
}
