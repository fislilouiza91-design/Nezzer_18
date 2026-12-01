package com.google.android.material.internal;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.bottomappbar.BottomAppBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r implements s.b {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ BottomAppBar.c d;

    public r(boolean z, boolean z2, boolean z3, BottomAppBar.c cVar) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = cVar;
    }

    @Override // com.google.android.material.internal.s.b
    @NonNull
    public final WindowInsetsCompat b(View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull s.c cVar) {
        if (this.a) {
            cVar.d = windowInsetsCompat.a() + cVar.d;
        }
        boolean zD = s.d(view);
        if (this.b) {
            if (zD) {
                cVar.c = windowInsetsCompat.b() + cVar.c;
            } else {
                cVar.a = windowInsetsCompat.b() + cVar.a;
            }
        }
        if (this.c) {
            if (zD) {
                cVar.a = windowInsetsCompat.c() + cVar.a;
            } else {
                cVar.c = windowInsetsCompat.c() + cVar.c;
            }
        }
        cVar.a(view);
        this.d.b(view, windowInsetsCompat, cVar);
        return windowInsetsCompat;
    }
}
