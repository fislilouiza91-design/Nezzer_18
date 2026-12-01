package um0;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f70881a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f70882b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public sm0.e.C0928e f70883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f70884b;

        public final synchronized void a(sm0.e.C0928e c0928e) {
            this.f70883a = c0928e;
            if (this.f70884b) {
                c0928e.a();
            }
        }

        public final synchronized void b() {
            this.f70884b = true;
            sm0.e.C0928e c0928e = this.f70883a;
            if (c0928e != null) {
                c0928e.a();
            }
        }
    }

    public final synchronized a a() {
        a aVar;
        try {
            aVar = new a();
            if (this.f70882b) {
                aVar.b();
            } else {
                this.f70881a.add(aVar);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return aVar;
    }

    public final synchronized boolean b(a aVar) {
        if (!this.f70881a.remove(aVar)) {
            return false;
        }
        aVar.b();
        return !this.f70882b;
    }

    public final synchronized void c() {
        try {
            if (this.f70882b) {
                return;
            }
            this.f70882b = true;
            Iterator it = new ArrayList(this.f70881a).iterator();
            while (it.hasNext()) {
                ((a) it.next()).b();
            }
            this.f70881a.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
