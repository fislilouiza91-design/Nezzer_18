package fl;

import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bl.a f13410b = new bl.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f13411a;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ cl.b f13412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b f13413b;

        public a(cl.b bVar, b bVar2) {
            this.f13412a = bVar;
            this.f13413b = bVar2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            cl.b bVar = this.f13412a;
            byte[] bArr = bVar.f4748d;
            h.this.f13411a.getClass();
            boolean z10 = false;
            String str = bVar.f4745a;
            String str2 = bVar.f4746b;
            try {
                if ((str != null ? el.d.b(str2, bArr) : el.d.a(str, str2, bArr)).f13232a == 0) {
                    z10 = true;
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            b bVar2 = this.f13413b;
            if (z10) {
                bVar2.b(bVar);
            } else {
                bVar2.a(bVar);
            }
        }
    }

    public interface b {
        void a(cl.b bVar);

        void b(cl.b bVar);
    }

    public static class c {
    }

    public final void a(cl.b bVar, b bVar2) {
        bl.a aVar = f13410b;
        a aVar2 = new a(bVar, bVar2);
        synchronized (aVar) {
            try {
                if (bl.a.f4554a == null) {
                    bl.a.ThreadFactoryC0045a threadFactoryC0045a = new bl.a.ThreadFactoryC0045a();
                    threadFactoryC0045a.f4556a = 1;
                    bl.a.f4554a = Executors.newScheduledThreadPool(2, threadFactoryC0045a);
                }
                bl.a.f4554a.submit(aVar2);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }
}
