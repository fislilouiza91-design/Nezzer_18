package e2;

import android.os.SystemClock;
import android.view.Choreographer;
import androidx.annotation.RequiresApi;
import androidx.collection.h;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ThreadLocal<a> f51828f = new ThreadLocal<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f51832d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h<b, Long> f51829a = new h<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<b> f51830b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0504a f51831c = new C0504a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f51833e = false;

    /* JADX INFO: renamed from: e2.a$a, reason: collision with other inner class name */
    public class C0504a {
        public C0504a() {
        }
    }

    public interface b {
        boolean a(long j12);
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0504a f51835a;

        public c(C0504a c0504a) {
            this.f51835a = c0504a;
        }
    }

    @RequiresApi(16)
    public static class d extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Choreographer f51836b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ChoreographerFrameCallbackC0505a f51837c;

        /* JADX INFO: renamed from: e2.a$d$a, reason: collision with other inner class name */
        public class ChoreographerFrameCallbackC0505a implements Choreographer.FrameCallback {
            public ChoreographerFrameCallbackC0505a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j12) {
                ArrayList<b> arrayList;
                C0504a c0504a = d.this.f51835a;
                c0504a.getClass();
                long jUptimeMillis = SystemClock.uptimeMillis();
                a aVar = a.this;
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                int i12 = 0;
                while (true) {
                    arrayList = aVar.f51830b;
                    if (i12 >= arrayList.size()) {
                        break;
                    }
                    b bVar = arrayList.get(i12);
                    if (bVar != null) {
                        h<b, Long> hVar = aVar.f51829a;
                        Long l12 = hVar.get(bVar);
                        if (l12 == null) {
                            bVar.a(jUptimeMillis);
                        } else if (l12.longValue() < jUptimeMillis2) {
                            hVar.remove(bVar);
                            bVar.a(jUptimeMillis);
                        }
                    }
                    i12++;
                }
                if (aVar.f51833e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    aVar.f51833e = false;
                }
                if (arrayList.size() > 0) {
                    if (aVar.f51832d == null) {
                        aVar.f51832d = new d(aVar.f51831c);
                    }
                    d dVar = aVar.f51832d;
                    dVar.f51836b.postFrameCallback(dVar.f51837c);
                }
            }
        }

        public d(C0504a c0504a) {
            super(c0504a);
            this.f51836b = Choreographer.getInstance();
            this.f51837c = new ChoreographerFrameCallbackC0505a();
        }
    }
}
