package e2;

import android.os.SystemClock;
import android.view.Choreographer;
import androidx.annotation.RequiresApi;
import androidx.collection.h;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ThreadLocal<a> f12974f = new ThreadLocal<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f12978d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h<b, Long> f12975a = new h<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<b> f12976b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0110a f12977c = new C0110a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12979e = false;

    /* JADX INFO: renamed from: e2.a$a, reason: collision with other inner class name */
    public class C0110a {
        public C0110a() {
        }
    }

    public interface b {
        boolean a(long j10);
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0110a f12981a;

        public c(C0110a c0110a) {
            this.f12981a = c0110a;
        }
    }

    @RequiresApi(16)
    public static class d extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Choreographer f12982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ChoreographerFrameCallbackC0111a f12983c;

        /* JADX INFO: renamed from: e2.a$d$a, reason: collision with other inner class name */
        public class ChoreographerFrameCallbackC0111a implements Choreographer.FrameCallback {
            public ChoreographerFrameCallbackC0111a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                ArrayList<b> arrayList;
                C0110a c0110a = d.this.f12981a;
                c0110a.getClass();
                long jUptimeMillis = SystemClock.uptimeMillis();
                a aVar = a.this;
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                int i10 = 0;
                while (true) {
                    arrayList = aVar.f12976b;
                    if (i10 >= arrayList.size()) {
                        break;
                    }
                    b bVar = arrayList.get(i10);
                    if (bVar != null) {
                        h<b, Long> hVar = aVar.f12975a;
                        Long l10 = hVar.get(bVar);
                        if (l10 == null) {
                            bVar.a(jUptimeMillis);
                        } else if (l10.longValue() < jUptimeMillis2) {
                            hVar.remove(bVar);
                            bVar.a(jUptimeMillis);
                        }
                    }
                    i10++;
                }
                if (aVar.f12979e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    aVar.f12979e = false;
                }
                if (arrayList.size() > 0) {
                    if (aVar.f12978d == null) {
                        aVar.f12978d = new d(aVar.f12977c);
                    }
                    d dVar = aVar.f12978d;
                    dVar.f12982b.postFrameCallback(dVar.f12983c);
                }
            }
        }

        public d(C0110a c0110a) {
            super(c0110a);
            this.f12982b = Choreographer.getInstance();
            this.f12983c = new ChoreographerFrameCallbackC0111a();
        }
    }
}
