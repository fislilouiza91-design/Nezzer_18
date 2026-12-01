package mb0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import s90.e;
import za0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: mb0.a$a, reason: collision with other inner class name */
    public static class C0164a {
        public e.a a;
        public e.b b;
    }

    public static class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public e.a a;
        public e.b b;

        public final void a() {
            e.a aVar = e.b;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-408284436")) {
            } else {
                this.a = aVar;
            }
        }

        public final C0164a b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "54478517")) {
                return (C0164a) iSurgeon.surgeon$dispatch("54478517", new Object[]{this});
            }
            C0164a c0164a = new C0164a();
            c0164a.a = this.a;
            c0164a.b = this.b;
            return c0164a;
        }

        public final void c() {
            e.b bVar = e.c;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "44551408")) {
            } else {
                this.b = bVar;
            }
        }
    }

    public static void a(C0164a c0164a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1989541285")) {
            iSurgeon.surgeon$dispatch("1989541285", new Object[]{c0164a});
        } else {
            ug0.c.d(c0164a.b);
            k.c().f(c0164a.a);
        }
    }
}
