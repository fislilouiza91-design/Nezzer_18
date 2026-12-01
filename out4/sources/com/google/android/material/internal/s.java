package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.graphics.PorterDuff;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class s {

    public static class a implements g0 {
        public final /* synthetic */ b a;
        public final /* synthetic */ c b;

        public a(b bVar, c cVar) {
            this.a = bVar;
            this.b = cVar;
        }

        public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
            c cVar = new c();
            c cVar2 = this.b;
            cVar.a = cVar2.a;
            cVar.b = cVar2.b;
            cVar.c = cVar2.c;
            cVar.d = cVar2.d;
            return this.a.b(view, windowInsetsCompat, cVar);
        }
    }

    public interface b {
        WindowInsetsCompat b(View view, WindowInsetsCompat windowInsetsCompat, c cVar);
    }

    public static class c {
        public int a;
        public int b;
        public int c;
        public int d;

        public final void a(View view) {
            int i = this.a;
            int i2 = this.b;
            int i3 = this.c;
            int i4 = this.d;
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.e.k(view, i, i2, i3, i4);
        }
    }

    public static void a(@NonNull View view, @NonNull b bVar) {
        WeakHashMap weakHashMap = ViewCompat.a;
        int iF = ViewCompat.e.f(view);
        int paddingTop = view.getPaddingTop();
        int iE = ViewCompat.e.e(view);
        int paddingBottom = view.getPaddingBottom();
        c cVar = new c();
        cVar.a = iF;
        cVar.b = paddingTop;
        cVar.c = iE;
        cVar.d = paddingBottom;
        ViewCompat.i.u(view, new a(bVar, cVar));
        if (ViewCompat.g.b(view)) {
            ViewCompat.h.c(view);
        } else {
            view.addOnAttachStateChangeListener(new t());
        }
    }

    public static float b(@Dimension(unit = 0) int i, @NonNull Context context) {
        return TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    @Nullable
    public static ViewGroup c(@Nullable View view) {
        if (view == null) {
            return null;
        }
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(R.id.content);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == view || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }

    public static boolean d(View view) {
        WeakHashMap weakHashMap = ViewCompat.a;
        return ViewCompat.e.d(view) == 1;
    }

    public static PorterDuff.Mode e(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
