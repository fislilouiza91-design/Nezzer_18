package com.aliexpress.component.ahe.view;

import android.text.SpannableStringBuilder;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25596a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f25598c;

    public /* synthetic */ b(SpannableStringBuilder spannableStringBuilder, AEDetailRichTextBannerItem aEDetailRichTextBannerItem) {
        this.f25597b = spannableStringBuilder;
        this.f25598c = aEDetailRichTextBannerItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25596a) {
            case 0:
                AHEAEDetailImageTextBannerWidgetNode.lambda$addSeparatorSpan$1((SpannableStringBuilder) this.f25597b, (AEDetailRichTextBannerItem) this.f25598c);
                break;
            default:
                ((dm.d) this.f25597b).a(this.f25598c);
                break;
        }
    }

    public /* synthetic */ b(dm.d dVar, Serializable serializable) {
        this.f25597b = dVar;
        this.f25598c = serializable;
    }
}
