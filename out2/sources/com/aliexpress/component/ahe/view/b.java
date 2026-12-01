package com.aliexpress.component.ahe.view;

import android.text.SpannableStringBuilder;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Serializable c;

    public /* synthetic */ b(SpannableStringBuilder spannableStringBuilder, AEDetailRichTextBannerItem aEDetailRichTextBannerItem) {
        this.b = spannableStringBuilder;
        this.c = aEDetailRichTextBannerItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                AHEAEDetailImageTextBannerWidgetNode.lambda$addSeparatorSpan$1((SpannableStringBuilder) this.b, (AEDetailRichTextBannerItem) this.c);
                break;
            default:
                ((dm.d) this.b).a(this.c);
                break;
        }
    }

    public /* synthetic */ b(dm.d dVar, Serializable serializable) {
        this.b = dVar;
        this.c = serializable;
    }
}
