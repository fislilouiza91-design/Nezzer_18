package com.alibaba.aliexpress.android.search.widget;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.ImageBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends te.d<Bitmap> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageBean f7599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CommonSearchBox f7600c;

    public d(ImageBean imageBean, CommonSearchBox commonSearchBox) {
        this.f7599b = imageBean;
        this.f7600c = commonSearchBox;
    }

    public static void b(Bitmap bitmap, ImageBean imageBean, CommonSearchBox commonSearchBox) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "116999382")) {
            iSurgeon.surgeon$dispatch("116999382", new Object[]{bitmap, imageBean, commonSearchBox});
            return;
        }
        kotlin.jvm.internal.i.f(commonSearchBox, "this$0");
        BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmap);
        try {
            String str = imageBean.width;
            kotlin.jvm.internal.i.e(str, "image.width");
            int i10 = Integer.parseInt(str);
            String str2 = imageBean.height;
            kotlin.jvm.internal.i.e(str2, "image.height");
            int i11 = Integer.parseInt(str2);
            int iA = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 16.0f);
            int iA2 = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 2.0f);
            bitmapDrawable.setBounds(0, 0, (i10 * iA) / i11, iA);
            TextView textView = commonSearchBox.f7563g;
            l lVar = null;
            if (textView != null) {
                textView.setCompoundDrawablesRelative(null, null, bitmapDrawable, null);
            }
            TextView textView2 = commonSearchBox.f7563g;
            if (textView2 != null) {
                textView2.setCompoundDrawablePadding(iA2);
                lVar = l.a;
            }
            obj = Result.constructor-impl(lVar);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            ph.e.h("CommonSearchBox", th3, new Object[0]);
        }
    }

    @Override // qe.e
    public final void c(Object obj) {
        final Bitmap bitmap = (Bitmap) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1144452806")) {
            iSurgeon.surgeon$dispatch("1144452806", new Object[]{this, bitmap});
            return;
        }
        Handler handler = new Handler(Looper.getMainLooper());
        final ImageBean imageBean = this.f7599b;
        final CommonSearchBox commonSearchBox = this.f7600c;
        handler.post(new Runnable() { // from class: com.alibaba.aliexpress.android.search.widget.c
            @Override // java.lang.Runnable
            public final void run() {
                d.b(bitmap, imageBean, commonSearchBox);
            }
        });
    }
}
