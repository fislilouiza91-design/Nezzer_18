package com.alibaba.global.payment.ui.widgets;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b0 implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f12319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageView f12320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ dp0.j f12321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardNumberLayout f12322d;

    public b0(CardNumberLayout cardNumberLayout, String str, ImageView imageView, dp0.j jVar) {
        this.f12322d = cardNumberLayout;
        this.f12319a = str;
        this.f12320b = imageView;
        this.f12321c = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2093583662")) {
            iSurgeon.surgeon$dispatch("-2093583662", new Object[]{this});
            return;
        }
        CardNumberLayout cardNumberLayout = this.f12322d;
        if (cardNumberLayout.getContext() == null || ((Activity) cardNumberLayout.getContext()).isDestroyed() || ((Activity) cardNumberLayout.getContext()).isFinishing()) {
            return;
        }
        View viewInflate = LayoutInflater.from(cardNumberLayout.getContext()).inflate(2131560399, (ViewGroup) null, false);
        TextView textView = (TextView) viewInflate.findViewById(2131367856);
        if (textView != null) {
            textView.setText(this.f12319a);
        }
        int[] iArr = new int[2];
        ImageView imageView = this.f12320b;
        imageView.getLocationInWindow(iArr);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.getContentView().measure(0, 0);
        View viewFindViewById = popupWindow.getContentView().findViewById(2131364375);
        int iA = com.alibaba.global.payment.sdk.util.h.a(cardNumberLayout.getContext(), 13.0f) + popupWindow.getContentView().getMeasuredHeight() + ((com.alibaba.global.payment.sdk.util.h.b(cardNumberLayout.getContext()) / 2) - iArr[1]);
        if (com.alibaba.global.payment.sdk.util.h.e(cardNumberLayout.getContext())) {
            popupWindow.showAtLocation(imageView, 8388611, (((imageView.getWidth() / 2) + iArr[0]) - com.alibaba.global.payment.sdk.util.h.a(cardNumberLayout.getContext(), 11.5f)) - (viewFindViewById.getMeasuredWidth() / 2), -iA);
        } else {
            popupWindow.showAtLocation(imageView, 8388613, (((com.alibaba.global.payment.sdk.util.h.c(cardNumberLayout.getContext()) - iArr[0]) - (imageView.getWidth() / 2)) - (viewFindViewById.getMeasuredWidth() / 2)) - com.alibaba.global.payment.sdk.util.h.a(cardNumberLayout.getContext(), 11.5f), -iA);
        }
        this.f12321c.b();
    }
}
