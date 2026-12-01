package com.aliexpress.android.aesearch.srp.module.appbar.suggestbar;

import android.text.style.ClickableSpan;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends ClickableSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SuggestQueryHolder a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public d(SuggestQueryHolder suggestQueryHolder, String str, String str2) {
        this.a = suggestQueryHolder;
        this.b = str;
        this.c = str2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1350959716")) {
            iSurgeon.surgeon$dispatch("-1350959716", new Object[]{this, view});
            return;
        }
        i.f(view, "widget");
        SuggestQueryHolder suggestQueryHolder = this.a;
        SuggestQueryHolder.T(suggestQueryHolder, this.b);
        String str = this.c;
        i.e(str, "clickUrl");
        SuggestQueryHolder.S(suggestQueryHolder, str);
    }
}
