package com.aliexpress.android.moduleaisku.ui.component.desc;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxyProductUltronDetail;
import com.aliexpress.service.nav.Nav;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends ClickableSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Context a;
    public final /* synthetic */ GalaxyProductUltronDetail.PropGroups.PropsValue b;

    public b(Context context, GalaxyProductUltronDetail.PropGroups.PropsValue propsValue) {
        this.a = context;
        this.b = propsValue;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1657914563")) {
            iSurgeon.surgeon$dispatch("-1657914563", new Object[]{this, view});
        } else {
            i.f(view, "view");
            Nav.d(this.a).z(this.b.getValue());
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(@NotNull TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1268852326")) {
            iSurgeon.surgeon$dispatch("-1268852326", new Object[]{this, textPaint});
        } else {
            i.f(textPaint, "ds");
            textPaint.setUnderlineText(false);
        }
    }
}
