package rm1;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.bottomquickreply.BottomQuickReplyPanel;
import com.lazada.msg.ui.component.bottomquickreply.QuickReplyListActivity;
import com.lazada.msg.ui.quickandautoreply.QuickReplySettingActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ BottomQuickReplyPanel a;

    public a(BottomQuickReplyPanel bottomQuickReplyPanel) {
        this.a = bottomQuickReplyPanel;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1775712484")) {
            iSurgeon.surgeon$dispatch("-1775712484", new Object[]{this, view});
            return;
        }
        boolean zA = com.lazada.msg.ui.util.e.a("config_param_key_empty_style_lazada");
        BottomQuickReplyPanel bottomQuickReplyPanel = this.a;
        if (!zA) {
            Intent intent = new Intent();
            intent.setClass((Activity) bottomQuickReplyPanel.a, QuickReplyListActivity.class);
            ((Activity) bottomQuickReplyPanel.a).startActivityForResult(intent, 3);
        } else if (bottomQuickReplyPanel.d == null || bottomQuickReplyPanel.d.isEmpty()) {
            Intent intent2 = new Intent();
            intent2.setClass((Activity) bottomQuickReplyPanel.a, QuickReplySettingActivity.class);
            ((Activity) bottomQuickReplyPanel.a).startActivityForResult(intent2, 4);
        } else {
            Intent intent3 = new Intent();
            intent3.setClass((Activity) bottomQuickReplyPanel.a, QuickReplyListActivity.class);
            ((Activity) bottomQuickReplyPanel.a).startActivityForResult(intent3, 3);
        }
    }
}
