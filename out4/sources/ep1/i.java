package ep1;

import android.text.Editable;
import android.text.TextWatcher;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.quickandautoreply.QuickReplyEditActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements TextWatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ QuickReplyEditActivity a;

    public i(QuickReplyEditActivity quickReplyEditActivity) {
        this.a = quickReplyEditActivity;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1584257334")) {
            iSurgeon.surgeon$dispatch("-1584257334", new Object[]{this, editable});
            return;
        }
        int length = editable.length();
        this.a.i.setText(length + "/2000");
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1755429959")) {
            iSurgeon.surgeon$dispatch("-1755429959", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-831996711")) {
            iSurgeon.surgeon$dispatch("-831996711", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        }
    }
}
