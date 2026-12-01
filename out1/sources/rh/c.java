package rh;

import android.view.View;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f15674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f15676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object[] f15677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f15678e;

    public c(d dVar, View view, String str, Object obj, h.a aVar, Map map, Object[] objArr) {
        this.f15678e = dVar;
        this.f15674a = view;
        this.f15675b = obj;
        this.f15676c = map;
        this.f15677d = objArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator<d.a> it = this.f15678e.f15681b.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }
}
