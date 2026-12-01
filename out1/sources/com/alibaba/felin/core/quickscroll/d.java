package com.alibaba.felin.core.quickscroll;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    public static int a(Context context, float f10) {
        try {
            f10 *= context.getResources().getDisplayMetrics().density;
        } catch (Exception unused) {
        }
        return (int) (f10 + 0.5f);
    }

    public static void b(View view, float f10) {
        if (!a.f9960i) {
            view.setTranslationY(f10);
            return;
        }
        WeakHashMap<View, a> weakHashMap = a.f9961j;
        a aVar = weakHashMap.get(view);
        if (aVar == null || aVar != view.getAnimation()) {
            aVar = new a(view);
            weakHashMap.put(view, aVar);
        }
        if (aVar.f9966e != f10) {
            WeakReference<View> weakReference = aVar.f9962a;
            View view2 = weakReference.get();
            RectF rectF = aVar.f9967f;
            if (view2 != null) {
                aVar.a(rectF, view2);
            }
            aVar.f9966e = f10;
            View view3 = weakReference.get();
            if (view3 == null || view3.getParent() == null) {
                return;
            }
            RectF rectF2 = aVar.f9968g;
            aVar.a(rectF2, view3);
            rectF2.union(rectF);
            ((View) view3.getParent()).invalidate((int) Math.floor(rectF2.left), (int) Math.floor(rectF2.top), (int) Math.ceil(rectF2.right), (int) Math.ceil(rectF2.bottom));
        }
    }
}
