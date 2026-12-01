package com.alibaba.global.verifysdk.card;

import android.text.SpannableStringBuilder;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.ahe.view.AHEAEDetailImageTextBannerWidgetNode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14669c;

    public /* synthetic */ c(Object obj, Object obj2, int i12) {
        this.f14667a = i12;
        this.f14668b = obj;
        this.f14669c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14667a) {
            case 0:
                i.T2((i) this.f14669c, (String) this.f14668b);
                break;
            case 1:
                com.aliexpress.android.placeorder.ui.m.a((com.aliexpress.android.placeorder.ui.m) this.f14668b, (OrderTotalData.PriceReminder) this.f14669c);
                break;
            default:
                AHEAEDetailImageTextBannerWidgetNode.lambda$addTextSpan$0((SpannableStringBuilder) this.f14668b, (AEDetailRichTextBannerItem) this.f14669c);
                break;
        }
    }
}
