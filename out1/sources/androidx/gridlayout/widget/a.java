package androidx.gridlayout.widget;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends GridLayout.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GridLayout.h f2795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GridLayout.h f2796b;

    public a(GridLayout.h hVar, GridLayout.h hVar2) {
        this.f2795a = hVar;
        this.f2796b = hVar2;
    }

    @Override // androidx.gridlayout.widget.GridLayout.h
    public final int a(int i10, int i11, View view) {
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        return (ViewCompat.e.d(view) == 1 ? this.f2796b : this.f2795a).a(i10, i11, view);
    }

    @Override // androidx.gridlayout.widget.GridLayout.h
    public final String c() {
        return "SWITCHING[L:" + this.f2795a.c() + ", R:" + this.f2796b.c() + "]";
    }

    @Override // androidx.gridlayout.widget.GridLayout.h
    public final int d(int i10, View view) {
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        return (ViewCompat.e.d(view) == 1 ? this.f2796b : this.f2795a).d(i10, view);
    }
}
