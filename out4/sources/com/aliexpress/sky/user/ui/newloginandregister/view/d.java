package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends ClickableSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ SkyBindPhoneFragment b;

    public d(SkyBindPhoneFragment skyBindPhoneFragment, String str) {
        this.b = skyBindPhoneFragment;
        this.a = str;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-414961334")) {
            iSurgeon.surgeon$dispatch("-414961334", new Object[]{this, view});
            return;
        }
        q61.h hVarH = com.aliexpress.sky.user.manager.c0.g().h();
        SkyBindPhoneFragment skyBindPhoneFragment = this.b;
        String str = this.a;
        if (hVarH != null) {
            hVarH.k(skyBindPhoneFragment.getHostActivity(), str);
        } else {
            Nav.d(skyBindPhoneFragment.getHostActivity()).z(str);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(@NonNull TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-865345363")) {
            iSurgeon.surgeon$dispatch("-865345363", new Object[]{this, textPaint});
        } else {
            textPaint.setColor(this.b.getResources().getColor(2131101014));
            textPaint.setUnderlineText(true);
        }
    }
}
