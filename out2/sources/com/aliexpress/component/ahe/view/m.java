package com.aliexpress.component.ahe.view;

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.LruCache;
import android.widget.TextView;
import com.alibaba.felin.optional.draweetext.DraweeSpan;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m extends DraweeSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final LruCache<String, a> k = new LruCache<>(32);
    public int i;
    public WeakReference<TextView> j;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public int a;
        public int b;

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2144309030")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-2144309030", new Object[]{this})).booleanValue();
            }
            return this.a > 0 && this.b > 0;
        }
    }

    public static int e(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "884223913")) {
            return ((Integer) iSurgeon.surgeon$dispatch("884223913", new Object[]{str, Integer.valueOf(i)})).intValue();
        }
        if (i <= 0) {
            return -1;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        a aVar = InstrumentAPI.support(iSurgeon2, "2108987016") ? (a) iSurgeon2.surgeon$dispatch("2108987016", new Object[]{str}) : k.get(str);
        if (aVar == null || !aVar.a()) {
            return -1;
        }
        return (int) ((((((double) aVar.a) * 1.0d) / ((double) aVar.b)) * ((double) i)) + 0.5d);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0089  */
    public final void c(BitmapDrawable bitmapDrawable) {
        TextView textView;
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-178699924")) {
            iSurgeon.surgeon$dispatch("-178699924", new Object[]{this, bitmapDrawable});
            return;
        }
        if (bitmapDrawable.getIntrinsicHeight() > 0) {
            double intrinsicWidth = (((double) bitmapDrawable.getIntrinsicWidth()) * 1.0d) / ((double) bitmapDrawable.getIntrinsicHeight());
            int i = this.i;
            d((int) ((intrinsicWidth * ((double) i)) + 0.5d), i);
        }
        super.c(bitmapDrawable);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-89250030")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-89250030", new Object[]{this, bitmapDrawable})).booleanValue();
        } else if (bitmapDrawable.getIntrinsicHeight() <= 0 || bitmapDrawable.getIntrinsicWidth() <= 0) {
            zBooleanValue = false;
        } else {
            String str = ((DraweeSpan) this).f;
            if (TextUtils.isEmpty(str)) {
                zBooleanValue = false;
            } else {
                LruCache<String, a> lruCache = k;
                if (lruCache.get(str) == null) {
                    int intrinsicWidth2 = bitmapDrawable.getIntrinsicWidth();
                    int intrinsicHeight = bitmapDrawable.getIntrinsicHeight();
                    a aVar = new a();
                    aVar.a = intrinsicWidth2;
                    aVar.b = intrinsicHeight;
                    lruCache.put(str, aVar);
                } else {
                    zBooleanValue = false;
                }
            }
        }
        if (!zBooleanValue || (textView = this.j.get()) == null) {
            return;
        }
        Object tag = textView.getTag(2131363342);
        if (tag instanceof AHEAEDetailImageTextBannerWidgetNode) {
            ((AHEAEDetailImageTextBannerWidgetNode) tag).requestLayout();
        }
    }
}
