package ep1;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.quickandautoreply.QuickReplyEditActivity;
import com.lazada.msg.ui.quickandautoreply.QuickReplySettingActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ QuickReplyEditActivity f52361a;

    public h(QuickReplyEditActivity quickReplyEditActivity) {
        this.f52361a = quickReplyEditActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1629557682")) {
            iSurgeon.surgeon$dispatch("-1629557682", new Object[]{this, view});
            return;
        }
        QuickReplyEditActivity quickReplyEditActivity = this.f52361a;
        if (TextUtils.isEmpty(quickReplyEditActivity.f48155c.getText().toString())) {
            quickReplyEditActivity.finish();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra(QuickReplySettingActivity.REQ_SETTING_KEY_VALUE, quickReplyEditActivity.f48155c.getText().toString());
        intent.putExtra(QuickReplySettingActivity.REQ_SETTING_KEY_ID, quickReplyEditActivity.f48160h);
        quickReplyEditActivity.setResult(-1, intent);
        quickReplyEditActivity.finish();
    }
}
