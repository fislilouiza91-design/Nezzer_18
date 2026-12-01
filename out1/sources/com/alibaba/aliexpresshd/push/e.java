package com.alibaba.aliexpresshd.push;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ManageWhatsAppSubscriptionsFragment f8761a;

    public e(ManageWhatsAppSubscriptionsFragment manageWhatsAppSubscriptionsFragment) {
        this.f8761a = manageWhatsAppSubscriptionsFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1793062121")) {
            iSurgeon.surgeon$dispatch("1793062121", new Object[]{this, view});
            return;
        }
        aj1.j.c("AENotificationSetttingWhatsapp", "whatsappBindPhoneEnableNowClick", (Map) null);
        ManageWhatsAppSubscriptionsFragment manageWhatsAppSubscriptionsFragment = this.f8761a;
        manageWhatsAppSubscriptionsFragment.f8669s.clearFocus();
        manageWhatsAppSubscriptionsFragment.O2();
        ManageWhatsAppSubscriptionsFragment.G2(manageWhatsAppSubscriptionsFragment);
    }
}
