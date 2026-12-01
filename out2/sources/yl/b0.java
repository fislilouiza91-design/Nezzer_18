package yl;

import com.alibaba.sky.auth.user.pojo.RefreshTokenInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b0 implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ zl.g c;

    public class a implements zl.g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: yl.b0$a$a, reason: collision with other inner class name */
        public class RunnableC0239a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ RefreshTokenInfo a;

            public RunnableC0239a(RefreshTokenInfo refreshTokenInfo) {
                this.a = refreshTokenInfo;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1522467476")) {
                    iSurgeon.surgeon$dispatch("-1522467476", new Object[]{this});
                    return;
                }
                zl.g gVar = b0.this.c;
                if (gVar != null) {
                    gVar.a(this.a);
                }
            }
        }

        public class b implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;

            public b(int i, String str) {
                this.a = i;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "965045357")) {
                    iSurgeon.surgeon$dispatch("965045357", new Object[]{this});
                } else {
                    b0.this.c.b(this.a, this.b);
                }
            }
        }

        public a() {
        }

        @Override // zl.g
        public final void a(RefreshTokenInfo refreshTokenInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "273810226")) {
                iSurgeon.surgeon$dispatch("273810226", new Object[]{this, refreshTokenInfo});
            } else {
                ql.a.e().t(refreshTokenInfo);
                n0.a.post(new RunnableC0239a(refreshTokenInfo));
            }
        }

        @Override // zl.g
        public final void b(int i, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2053002681")) {
                iSurgeon.surgeon$dispatch("-2053002681", new Object[]{this, Integer.valueOf(i), str});
            } else {
                n0.a.post(new b(i, str));
            }
        }
    }

    public b0(String str, String str2, zl.g gVar) {
        this.a = str;
        this.b = str2;
        this.c = gVar;
    }

    public final Object run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "834271581")) {
            return iSurgeon.surgeon$dispatch("834271581", new Object[]{this, bVar});
        }
        q.b().c(this.a, this.b, 3, new a());
        return null;
    }
}
