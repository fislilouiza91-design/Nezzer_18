package com.alibaba.felin.core.foreground;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: com.alibaba.felin.core.foreground.a$a, reason: collision with other inner class name */
    public interface InterfaceC0126a {
        Drawable a();

        int b();
    }

    public static void a(ViewGroup viewGroup, Canvas canvas) {
        InterfaceC0126a interfaceC0126a;
        Drawable drawableA;
        int childCount = viewGroup.getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = viewGroup.getChildAt(i12);
            if (childAt.getVisibility() == 0 && (drawableA = (interfaceC0126a = (InterfaceC0126a) childAt.getLayoutParams()).a()) != null) {
                if (interfaceC0126a.b() == 0) {
                    drawableA.setBounds(childAt.getLeft(), childAt.getBottom(), childAt.getRight(), viewGroup.getBottom());
                } else {
                    drawableA.setBounds(childAt.getLeft(), viewGroup.getTop(), childAt.getRight(), childAt.getTop());
                }
                drawableA.draw(canvas);
            }
        }
    }
}
