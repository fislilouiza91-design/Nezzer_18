package ep1;

import android.content.DialogInterface;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.quickandautoreply.QuickReplySettingActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o implements DialogInterface.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ QuickReplySettingActivity b;

    public o(QuickReplySettingActivity quickReplySettingActivity, String str) {
        this.b = quickReplySettingActivity;
        this.a = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1163098101")) {
            iSurgeon.surgeon$dispatch("-1163098101", new Object[]{this, dialogInterface, Integer.valueOf(i)});
        } else if (i == 0) {
            ((gp1.f) this.b.g).a(this.a);
        }
    }
}
