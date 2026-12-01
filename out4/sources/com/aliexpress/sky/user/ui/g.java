package com.aliexpress.sky.user.ui;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.sky.user.util.c0;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g extends ClickableSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyCreatePasskeyActivity a;

    public g(SkyCreatePasskeyActivity skyCreatePasskeyActivity) {
        this.a = skyCreatePasskeyActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.app.Activity, android.content.Context, com.aliexpress.sky.user.ui.SkyCreatePasskeyActivity] */
    @Override // android.text.style.ClickableSpan
    public void onClick(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "674679962")) {
            iSurgeon.surgeon$dispatch("674679962", new Object[]{this, view});
            return;
        }
        kotlin.jvm.internal.i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        ?? r5 = this.a;
        c0.o(r5.getPage(), "CreatePasskey_LearnMore", r5.getKvMap());
        q61.h hVarH = com.aliexpress.sky.user.manager.c0.g().h();
        if (hVarH != 0) {
            hVarH.k(r5, "https://www.aliexpress.com/ssr/300001014/tBCZcice4x?disableNav=YES&pha_manifest=ssr&_immersiveMode=true&businessCode=guide");
        } else {
            Nav.d((Context) r5).z("https://www.aliexpress.com/ssr/300001014/tBCZcice4x?disableNav=YES&pha_manifest=ssr&_immersiveMode=true&businessCode=guide");
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(@NotNull TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "52176733")) {
            iSurgeon.surgeon$dispatch("52176733", new Object[]{this, textPaint});
            return;
        }
        kotlin.jvm.internal.i.f(textPaint, "ds");
        textPaint.setColor(this.a.getResources().getColor(2131101001));
        textPaint.setUnderlineText(true);
    }
}
