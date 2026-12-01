package androidx.fragment.app;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class u0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2710e;

    public u0(int i10, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f2706a = i10;
        this.f2707b = arrayList;
        this.f2708c = arrayList2;
        this.f2709d = arrayList3;
        this.f2710e = arrayList4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (int i10 = 0; i10 < this.f2706a; i10++) {
            View view = (View) this.f2707b.get(i10);
            String str = (String) this.f2708c.get(i10);
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            ViewCompat.i.v(view, str);
            ViewCompat.i.v((View) this.f2709d.get(i10), (String) this.f2710e.get(i10));
        }
    }
}
