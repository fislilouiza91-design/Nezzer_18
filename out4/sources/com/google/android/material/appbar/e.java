package com.google.android.material.appbar;

import android.view.View;
import androidx.annotation.NonNull;
import v1.a0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements a0 {
    public final /* synthetic */ AppBarLayout a;
    public final /* synthetic */ boolean b;

    public e(AppBarLayout appBarLayout, boolean z) {
        this.a = appBarLayout;
        this.b = z;
    }

    public final boolean a(@NonNull View view) {
        this.a.setExpanded(this.b);
        return true;
    }
}
