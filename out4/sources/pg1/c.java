package pg1;

import com.aliexpress.module.home.kr.tab.v;
import com.facebook.d0;
import com.facebook.internal.o;
import com.facebook.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class c {
    public final /* synthetic */ o a;
    public final /* synthetic */ String b;

    public /* synthetic */ c(o oVar, String str) {
        this.a = oVar;
        this.b = str;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0017  */
    public final void a() {
        boolean z;
        String str = this.b;
        if (dh1.a.b(d.class)) {
            return;
        }
        o oVar = this.a;
        boolean zA = false;
        if (oVar != null) {
            try {
                if (oVar.j) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                dh1.a.a(d.class, th);
            }
        } else {
            z = false;
        }
        p pVar = p.a;
        d0 d0Var = d0.a;
        if (!dh1.a.b(d0.class)) {
            try {
                d0.a.e();
                zA = d0.g.a();
            } catch (Throwable th2) {
                dh1.a.a(d0.class, th2);
            }
        }
        if (z && zA) {
            d dVar = d.a;
            dVar.getClass();
            if (dh1.a.b(dVar)) {
                return;
            }
            try {
                if (d.h) {
                    return;
                }
                d.h = true;
                p.d().execute(new v(str, 3));
                return;
            } catch (Throwable th3) {
                dh1.a.a(dVar, th3);
                return;
            }
            dh1.a.a(d.class, th);
        }
    }
}
