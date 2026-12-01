package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.annotation.NonNull;
import v1.a0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements a0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BottomSheetBehavior b;

    public c(BottomSheetBehavior bottomSheetBehavior, int i) {
        this.b = bottomSheetBehavior;
        this.a = i;
    }

    public final boolean a(@NonNull View view) {
        this.b.H(this.a);
        return true;
    }
}
