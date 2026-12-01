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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f52328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MessageUrlImageView f52329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f52330c;

    public b(View view, MessageUrlImageView messageUrlImageView, String str) {
        this.f52328a = view;
        this.f52329b = messageUrlImageView;
        this.f52330c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "101249385")) {
            iSurgeon.surgeon$dispatch("101249385", new Object[]{this});
            return;
        }
        int measuredWidth = this.f52328a.getMeasuredWidth();
        int i12 = (measuredWidth * 9) / 16;
        MessageUrlImageView messageUrlImageView = this.f52329b;
        if (measuredWidth > 0 && i12 > 0) {
            ViewGroup.LayoutParams layoutParams = messageUrlImageView.getLayoutParams();
            layoutParams.height = i12;
            messageUrlImageView.setLayoutParams(layoutParams);
        }
        t.d(messageUrlImageView, this.f52330c, 2131232564, 2131232564);
    }
}
