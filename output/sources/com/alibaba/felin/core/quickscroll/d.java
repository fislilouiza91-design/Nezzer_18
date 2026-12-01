package com.alibaba.felin.core.quickscroll;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    public static int a(Context context, float f12) {
        try {
            f12 *= context.getResources().getDisplayMetrics().density;
        } catch (Exception unused) {
        }
        return (int) (f12 + 0.5f);
    }

    public static void b(View view, float f12) {
        if (!a.f12069i) {
            view.setTranslationY(f12);
            return;
        }
        WeakHashMap<View, a> weakHashMap = a.f12070j;
        a aVar = weakHashMap.get(view);
        if (aVar == null || aVar != view.getAnimation()) {
            aVar = new a(view);
            weakHashMap.put(view, aVar);
        }
        if (aVar.f12075e != f12) {
            WeakReference<View> weakReference = aVar.f12071a;
            View view2 = weakReference.get();
            RectF rectF = aVar.f12076f;
            if (view2 != null) {
                aVar.a(rectF, view2);
            }
            aVar.f12075e = f12;
            View view3 = weakReference.get();
            if (view3 == null || view3.getParent() == null) {
                return;
            }
            RectF rectF2 = aVar.f12077g;
            aVar.a(rectF2, view3);
            rectF2.union(rectF);
            ((View) view3.getParent()).invalidate((int) Math.floor(rectF2.left), (int) Math.floor(rectF2.top), (int) Math.ceil(rectF2.right), (int) Math.ceil(rectF2.bottom));
        }
    }
}
