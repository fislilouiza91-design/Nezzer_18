package z0;

import android.taobao.windvane.webview.h;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile d f75010d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f75011a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f75012b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f75013c = new ArrayList();

    public static d c() {
        if (f75010d == null) {
            synchronized (d.class) {
                try {
                    if (f75010d == null) {
                        f75010d = new d();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f75010d;
    }

    public final synchronized void a(b bVar) {
        b(bVar, 0);
    }

    public final synchronized void b(b bVar, int i12) {
        if (bVar != null) {
            try {
                if (i12 == 1) {
                    this.f75011a.add(bVar);
                } else if (i12 == 0) {
                    this.f75012b.add(bVar);
                } else if (i12 == -1) {
                    this.f75013c.add(bVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final c d(int i12) {
        return e(i12, null, null, new Object[0]);
    }

    public final synchronized c e(int i12, h hVar, String str, Object... objArr) {
        c cVarOnEvent;
        c cVarOnEvent2;
        c cVarOnEvent3;
        a aVar = new a();
        aVar.f75006a = hVar;
        aVar.f75007b = str;
        int i13 = 0;
        while (true) {
            ArrayList arrayList = this.f75011a;
            if (arrayList == null || i13 >= arrayList.size()) {
                break;
            }
            if (this.f75011a.get(i13) != null && (cVarOnEvent3 = ((b) this.f75011a.get(i13)).onEvent(i12, aVar, objArr)) != null && cVarOnEvent3.f75008a) {
                return cVarOnEvent3;
            }
            i13++;
        }
        int i14 = 0;
        while (true) {
            ArrayList arrayList2 = this.f75012b;
            if (arrayList2 == null || i14 >= arrayList2.size()) {
                break;
            }
            if (this.f75012b.get(i14) != null && (cVarOnEvent2 = ((b) this.f75012b.get(i14)).onEvent(i12, aVar, objArr)) != null && cVarOnEvent2.f75008a) {
                return cVarOnEvent2;
            }
            i14++;
        }
        int i15 = 0;
        while (true) {
            ArrayList arrayList3 = this.f75013c;
            if (arrayList3 == null || i15 >= arrayList3.size()) {
                break;
            }
            if (this.f75013c.get(i15) != null && (cVarOnEvent = ((b) this.f75013c.get(i15)).onEvent(i12, aVar, objArr)) != null && cVarOnEvent.f75008a) {
                return cVarOnEvent;
            }
            i15++;
        }
        return new c(false);
    }

    public final synchronized void f(b bVar) {
        if (bVar != null) {
            try {
                int iIndexOf = this.f75012b.indexOf(bVar);
                if (-1 != iIndexOf) {
                    this.f75012b.remove(iIndexOf);
                }
                int iIndexOf2 = this.f75011a.indexOf(bVar);
                if (-1 != iIndexOf2) {
                    this.f75011a.remove(iIndexOf2);
                }
                int iIndexOf3 = this.f75013c.indexOf(bVar);
                if (-1 != this.f75013c.indexOf(bVar)) {
                    this.f75013c.remove(iIndexOf3);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
