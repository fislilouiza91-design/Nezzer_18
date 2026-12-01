package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableStringBuilder;
import bc0.n;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends te.d<Bitmap> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AHEAEDetailRichTextBannerView b;
    public final /* synthetic */ String c;
    public final /* synthetic */ SpannableStringBuilder d;
    public final /* synthetic */ AHEAEDetailRichTextBannerView e;
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AHEAEDetailRichTextBannerView aHEAEDetailRichTextBannerView, String str, SpannableStringBuilder spannableStringBuilder, AHEAEDetailRichTextBannerView aHEAEDetailRichTextBannerView2, int i, Context context) {
        super(context);
        this.b = aHEAEDetailRichTextBannerView;
        this.c = str;
        this.d = spannableStringBuilder;
        this.e = aHEAEDetailRichTextBannerView2;
        this.f = i;
    }

    public final void c(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1118648041")) {
            iSurgeon.surgeon$dispatch("-1118648041", new Object[]{this, bitmap});
        } else if (kotlin.jvm.internal.i.a(this.b.getImageTag(), this.c)) {
            l lVar = new l(getContext(), n.a(bitmap, this.f), 1);
            SpannableStringBuilder spannableStringBuilder = this.d;
            spannableStringBuilder.setSpan(lVar, 0, 2, 33);
            this.e.setText(spannableStringBuilder);
        }
    }
}
