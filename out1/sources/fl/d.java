package fl;

import com.taobao.tao.log.TLog;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cl.b f13404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ fl.a f13405b;

    public class a implements h.b {
        public a() {
        }

        @Override // fl.h.b
        public final void a(cl.b bVar) {
            d dVar = d.this;
            ExecutorService executorService = fl.a.f13388g;
            fl.a aVar = dVar.f13405b;
            aVar.getClass();
            fl.a.f13388g.execute(new c(aVar, bVar));
        }

        @Override // fl.h.b
        public final void b(cl.b bVar) {
            d dVar = d.this;
            ExecutorService executorService = fl.a.f13388g;
            fl.a aVar = dVar.f13405b;
            aVar.getClass();
            fl.a.f13388g.execute(new d(aVar, bVar));
        }
    }

    public d(fl.a aVar, cl.b bVar) {
        this.f13405b = aVar;
        this.f13404a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cl.b bVar = this.f13404a;
        fl.a aVar = this.f13405b;
        int i10 = aVar.f13393e;
        int i11 = bVar.f4747c;
        int i12 = i10 + i11;
        aVar.f13393e = i12;
        try {
            TLog.loge("tbrest", "success", android.taobao.windvane.cache.b.e("totalCount", Integer.valueOf(i12), "currentCount", Integer.valueOf(i11)));
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        cl.d<cl.b> dVar = aVar.f13392d;
        int i13 = dVar.f4756b;
        Object obj = null;
        if (i13 != 0) {
            int i14 = ((dVar.f4755a - i13) + 100) % 100;
            Object[] objArr = dVar.f4757c;
            Object obj2 = objArr[i14];
            objArr[i14] = null;
            dVar.f4756b = i13 - 1;
            obj = obj2;
        }
        cl.b bVar2 = (cl.b) obj;
        if (bVar2 != null) {
            aVar.f13391c.a(bVar2, new a());
        }
    }
}
