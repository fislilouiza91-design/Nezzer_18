package yl;

import com.alibaba.sky.auth.user.pojo.RefreshTokenInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ zl.g d;
    public final /* synthetic */ q e;

    public class a implements zl.g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // zl.g
        public final void a(RefreshTokenInfo refreshTokenInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1444689223")) {
                iSurgeon.surgeon$dispatch("-1444689223", new Object[]{this, refreshTokenInfo});
                return;
            }
            com.aliexpress.service.utils.l.e("AeTokenApi", String.format("[%d]%s", Long.valueOf(Thread.currentThread().getId()), Thread.currentThread().getName()).concat(", refreshAccessToken onRefreshTokenSuccess"), new Object[0]);
            synchronized (p.this.e.a) {
                p pVar = p.this;
                q qVar = pVar.e;
                qVar.b = false;
                qVar.c = true;
                pVar.d.a(refreshTokenInfo);
                p.this.e.a.notifyAll();
            }
        }

        @Override // zl.g
        public final void b(int i, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2068023392")) {
                iSurgeon.surgeon$dispatch("-2068023392", new Object[]{this, Integer.valueOf(i), str});
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(String.format("[%d]%s", Long.valueOf(Thread.currentThread().getId()), Thread.currentThread().getName()));
            sb.append(", refreshAccessToken onRefreshTokenFailed errCode: ");
            sb.append(i);
            com.aliexpress.service.utils.l.e("AeTokenApi", aq0.a0.b(sb, " errMsg: ", str), new Object[0]);
            synchronized (p.this.e.a) {
                p pVar = p.this;
                q qVar = pVar.e;
                qVar.b = false;
                qVar.c = false;
                pVar.d.b(i, str);
                p.this.e.a.notifyAll();
            }
        }
    }

    public p(q qVar, String str, String str2, int i, zl.g gVar) {
        this.e = qVar;
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1394633003")) {
            iSurgeon.surgeon$dispatch("1394633003", new Object[]{this});
            return;
        }
        com.aliexpress.service.utils.l.e("AeTokenApi", String.format("[%d]%s", Long.valueOf(Thread.currentThread().getId()), Thread.currentThread().getName()).concat(", refreshAccessToken really start"), new Object[0]);
        q.a(this.e, this.a, this.b, this.c, new a());
    }
}
