package z0;

import android.taobao.windvane.webview.h;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile d f17368d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f17369a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f17370b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f17371c = new ArrayList();

    public static d c() {
        if (f17368d == null) {
            synchronized (d.class) {
                try {
                    if (f17368d == null) {
                        f17368d = new d();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f17368d;
    }

    public final synchronized void a(b bVar) {
        b(bVar, 0);
    }

    public final synchronized void b(b bVar, int i10) {
        if (bVar != null) {
            try {
                if (i10 == 1) {
                    this.f17369a.add(bVar);
                } else if (i10 == 0) {
                    this.f17370b.add(bVar);
                } else if (i10 == -1) {
                    this.f17371c.add(bVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final c d(int i10) {
        return e(i10, null, null, new Object[0]);
    }

    public final synchronized c e(int i10, h hVar, String str, Object... objArr) {
        c cVarOnEvent;
        c cVarOnEvent2;
        c cVarOnEvent3;
        a aVar = new a();
        aVar.f17364a = hVar;
        aVar.f17365b = str;
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f17369a;
            if (arrayList == null || i11 >= arrayList.size()) {
                break;
            }
            if (this.f17369a.get(i11) != null && (cVarOnEvent3 = ((b) this.f17369a.get(i11)).onEvent(i10, aVar, objArr)) != null && cVarOnEvent3.f17366a) {
                return cVarOnEvent3;
            }
            i11++;
        }
        int i12 = 0;
        while (true) {
            ArrayList arrayList2 = this.f17370b;
            if (arrayList2 == null || i12 >= arrayList2.size()) {
                break;
            }
            if (this.f17370b.get(i12) != null && (cVarOnEvent2 = ((b) this.f17370b.get(i12)).onEvent(i10, aVar, objArr)) != null && cVarOnEvent2.f17366a) {
                return cVarOnEvent2;
            }
            i12++;
        }
        int i13 = 0;
        while (true) {
            ArrayList arrayList3 = this.f17371c;
            if (arrayList3 == null || i13 >= arrayList3.size()) {
                break;
            }
            if (this.f17371c.get(i13) != null && (cVarOnEvent = ((b) this.f17371c.get(i13)).onEvent(i10, aVar, objArr)) != null && cVarOnEvent.f17366a) {
                return cVarOnEvent;
            }
            i13++;
        }
        return new c(false);
    }

    public final synchronized void f(b bVar) {
        if (bVar != null) {
            try {
                int iIndexOf = this.f17370b.indexOf(bVar);
                if (-1 != iIndexOf) {
                    this.f17370b.remove(iIndexOf);
                }
                int iIndexOf2 = this.f17369a.indexOf(bVar);
                if (-1 != iIndexOf2) {
                    this.f17369a.remove(iIndexOf2);
                }
                int iIndexOf3 = this.f17371c.indexOf(bVar);
                if (-1 != this.f17371c.indexOf(bVar)) {
                    this.f17371c.remove(iIndexOf3);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
