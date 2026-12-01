package eo1;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.t;
import com.lazada.msg.ui.view.viewwraper.MessageUrlImageView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ View a;
    public final /* synthetic */ MessageUrlImageView b;
    public final /* synthetic */ String c;

    public b(View view, MessageUrlImageView messageUrlImageView, String str) {
        this.a = view;
        this.b = messageUrlImageView;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "101249385")) {
            iSurgeon.surgeon$dispatch("101249385", new Object[]{this});
            return;
        }
        int measuredWidth = this.a.getMeasuredWidth();
        int i = (measuredWidth * 9) / 16;
        MessageUrlImageView messageUrlImageView = this.b;
        if (measuredWidth > 0 && i > 0) {
            ViewGroup.LayoutParams layoutParams = messageUrlImageView.getLayoutParams();
            layoutParams.height = i;
            messageUrlImageView.setLayoutParams(layoutParams);
        }
        t.d(messageUrlImageView, this.c, 2131232564, 2131232564);
    }
}
