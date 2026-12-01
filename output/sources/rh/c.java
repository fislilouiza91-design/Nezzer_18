package rh;

import android.view.View;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f67429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f67430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f67431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object[] f67432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f67433e;

    public c(d dVar, View view, String str, Object obj, h.a aVar, Map map, Object[] objArr) {
        this.f67433e = dVar;
        this.f67429a = view;
        this.f67430b = obj;
        this.f67431c = map;
        this.f67432d = objArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator<d.a> it = this.f67433e.f67436b.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }
}
