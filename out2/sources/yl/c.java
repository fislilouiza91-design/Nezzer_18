package yl;

import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ zl.a a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ d c;

    public class a implements zl.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: yl.c$a$a, reason: collision with other inner class name */
        public class RunnableC0240a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ LoginConfigs a;

            public RunnableC0240a(LoginConfigs loginConfigs) {
                this.a = loginConfigs;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1429557681")) {
                    iSurgeon.surgeon$dispatch("-1429557681", new Object[]{this});
                    return;
                }
                zl.a aVar = c.this.a;
                if (aVar != null) {
                    aVar.a(this.a);
                }
            }
        }

        public class b implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1057955152")) {
                    iSurgeon.surgeon$dispatch("1057955152", new Object[]{this});
                    return;
                }
                zl.a aVar = c.this.a;
                if (aVar != null) {
                    aVar.b();
                }
            }
        }

        public a() {
        }

        @Override // zl.a
        public final void a(LoginConfigs loginConfigs) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "746444609")) {
                iSurgeon.surgeon$dispatch("746444609", new Object[]{this, loginConfigs});
            } else {
                c.this.c.a.post(new RunnableC0240a(loginConfigs));
            }
        }

        @Override // zl.a
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-595944528")) {
                iSurgeon.surgeon$dispatch("-595944528", new Object[]{this});
            } else {
                c.this.c.a.post(new b());
            }
        }
    }

    public c(d dVar, zl.a aVar, HashMap map) {
        this.c = dVar;
        this.a = aVar;
        this.b = map;
    }

    public final Object run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1017686810")) {
            return iSurgeon.surgeon$dispatch("1017686810", new Object[]{this, bVar});
        }
        this.c.e(new a(), this.b);
        return null;
    }
}
