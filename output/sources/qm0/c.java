package qm0;

import android.app.Application;
import com.alibaba.global.payment.ui.viewholder2.b1;
import com.aliexpress.module.cointask.account.model.CoinAccountModel;
import com.facebook.u;
import java.util.concurrent.atomic.AtomicBoolean;
import sm0.e;
import um0.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f66622c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile a f66623d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f66624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qm0.a f66625b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Application f66626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final qm0.a f66627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicBoolean f66628c = new AtomicBoolean();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final e f66629d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final vm0.c f66630e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile p f66631f;

        public a(Application application, qm0.a aVar) {
            this.f66626a = application;
            this.f66627b = aVar;
            xm0.a aVar2 = new xm0.a();
            aVar2.f73231a = CoinAccountModel.empty();
            wm0.c cVar = aVar.f66613d;
            u uVar = aVar.f66617h;
            rm0.b bVar = aVar.f66618i;
            e eVar = new e(aVar2, cVar, uVar, bVar);
            this.f66629d = eVar;
            this.f66630e = new vm0.c(new b1(this), aVar.f66611b, uVar, aVar2, eVar, aVar.f66614e, aVar.f66616g, bVar);
        }

        public final boolean a() {
            return this.f66627b.f66610a.c();
        }
    }

    public c(Application application, qm0.a aVar) {
        this.f66624a = application;
        this.f66625b = aVar;
    }

    public final void a() {
        boolean zA;
        Application application = (Application) this.f66625b.f66612c.f67537a;
        if (application == null) {
            zA = false;
        } else {
            try {
                zA = com.aliexpress.service.utils.u.a(application);
            } catch (Throwable unused) {
                zA = false;
            }
        }
        if (zA) {
            a aVar = f66623d;
            if (aVar == null) {
                synchronized (f66622c) {
                    try {
                        aVar = f66623d;
                        if (aVar == null) {
                            aVar = new a(this.f66624a, this.f66625b);
                            f66623d = aVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            if (aVar.f66628c.compareAndSet(false, true)) {
                aVar.f66627b.f66618i.a(new at0.b(aVar, 6));
            }
        }
    }
}
