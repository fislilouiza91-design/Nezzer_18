package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.internal.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements s.b {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ BottomSheetBehavior b;

    public b(BottomSheetBehavior bottomSheetBehavior, boolean z) {
        this.b = bottomSheetBehavior;
        this.a = z;
    }

    @Override // com.google.android.material.internal.s.b
    public final WindowInsetsCompat b(View view, WindowInsetsCompat windowInsetsCompat, s.c cVar) {
        int iD = windowInsetsCompat.d();
        BottomSheetBehavior bottomSheetBehavior = this.b;
        bottomSheetBehavior.r = iD;
        boolean zD = s.d(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        if (bottomSheetBehavior.m) {
            int iA = windowInsetsCompat.a();
            bottomSheetBehavior.q = iA;
            paddingBottom = iA + cVar.d;
        }
        if (bottomSheetBehavior.n) {
            paddingLeft = (zD ? cVar.c : cVar.a) + windowInsetsCompat.b();
        }
        if (bottomSheetBehavior.o) {
            paddingRight = windowInsetsCompat.c() + (zD ? cVar.a : cVar.c);
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        boolean z = this.a;
        if (z) {
            bottomSheetBehavior.k = windowInsetsCompat.a.g().d;
        }
        if (!bottomSheetBehavior.m && !z) {
            return windowInsetsCompat;
        }
        bottomSheetBehavior.P();
        return windowInsetsCompat;
    }
}
