package ep1;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.quickandautoreply.QuickReplySettingActivity;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.message.kit.OpenKVStore;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ QuickReplySettingActivity a;

    public m(QuickReplySettingActivity quickReplySettingActivity) {
        this.a = quickReplySettingActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "949507110")) {
            iSurgeon.surgeon$dispatch("949507110", new Object[]{this, view});
            return;
        }
        QuickReplySettingActivity quickReplySettingActivity = this.a;
        if (quickReplySettingActivity.j) {
            OpenKVStore.addStringKV("quick_reply_key_match", ConnectionServiceManager.TYPE_NONE);
            quickReplySettingActivity.j = false;
        } else {
            OpenKVStore.addStringKV("quick_reply_key_match", "1");
            quickReplySettingActivity.j = true;
        }
        if (quickReplySettingActivity.j) {
            quickReplySettingActivity.d.setRightSwtichBtnBackground(2131232600);
        } else {
            quickReplySettingActivity.d.setRightSwtichBtnBackground(2131232598);
        }
    }
}
