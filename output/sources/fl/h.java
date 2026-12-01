package fl;

import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bl.a f52885b = new bl.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f52886a;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ cl.b f52887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b f52888b;

        public a(cl.b bVar, b bVar2) {
            this.f52887a = bVar;
            this.f52888b = bVar2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            cl.b bVar = this.f52887a;
            byte[] bArr = bVar.f6784d;
            h.this.f52886a.getClass();
            boolean z12 = false;
            String str = bVar.f6781a;
            String str2 = bVar.f6782b;
            try {
                if ((str != null ? el.d.b(str2, bArr) : el.d.a(str, str2, bArr)).f52284a == 0) {
                    z12 = true;
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            b bVar2 = this.f52888b;
            if (z12) {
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
        bl.a aVar = f52885b;
        a aVar2 = new a(bVar, bVar2);
        synchronized (aVar) {
            try {
                if (bl.a.f5958a == null) {
                    bl.a.ThreadFactoryC0067a threadFactoryC0067a = new bl.a.ThreadFactoryC0067a();
                    threadFactoryC0067a.f5960a = 1;
                    bl.a.f5958a = Executors.newScheduledThreadPool(2, threadFactoryC0067a);
                }
                bl.a.f5958a.submit(aVar2);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }
}
