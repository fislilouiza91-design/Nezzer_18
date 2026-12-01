package com.alibaba.global.payment.ui.widgets;

import android.view.KeyEvent;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class u0 implements View.OnKeyListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MobileNumberVerificationCodeView f14587a;

    public u0(MobileNumberVerificationCodeView mobileNumberVerificationCodeView) {
        this.f14587a = mobileNumberVerificationCodeView;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i12, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-53584545")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-53584545", new Object[]{this, view, Integer.valueOf(i12), keyEvent})).booleanValue();
        }
        if (i12 != 67 || keyEvent.getAction() != 0) {
            return false;
        }
        MobileNumberVerificationCodeView.access$100(this.f14587a);
        return true;
    }
}
