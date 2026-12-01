package com.alibaba.felin.core.foreground;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: com.alibaba.felin.core.foreground.a$a, reason: collision with other inner class name */
    public interface InterfaceC0086a {
        Drawable a();

        int b();
    }

    public static void a(ViewGroup viewGroup, Canvas canvas) {
        InterfaceC0086a interfaceC0086a;
        Drawable drawableA;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt.getVisibility() == 0 && (drawableA = (interfaceC0086a = (InterfaceC0086a) childAt.getLayoutParams()).a()) != null) {
                if (interfaceC0086a.b() == 0) {
                    drawableA.setBounds(childAt.getLeft(), childAt.getBottom(), childAt.getRight(), viewGroup.getBottom());
                } else {
                    drawableA.setBounds(childAt.getLeft(), viewGroup.getTop(), childAt.getRight(), childAt.getTop());
                }
                drawableA.draw(canvas);
            }
        }
    }
}
