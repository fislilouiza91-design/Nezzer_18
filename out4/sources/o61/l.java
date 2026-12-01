package o61;

import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.sky.auth.snsuser.bean.internal.SnsLoginErrorInfo;
import com.alibaba.snsauth.user.bean.SnsAuthInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l implements tl.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SnsAuthInfo a;
    public final /* synthetic */ i b;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ SnsLoginInfo a;

        public a(SnsLoginInfo snsLoginInfo) {
            this.a = snsLoginInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1634093489")) {
                iSurgeon.surgeon$dispatch("-1634093489", new Object[]{this});
            } else {
                l lVar = l.this;
                i.c(lVar.b, lVar.a, this.a);
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ SnsLoginErrorInfo a;

        public b(SnsLoginErrorInfo snsLoginErrorInfo) {
            this.a = snsLoginErrorInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "853419344")) {
                iSurgeon.surgeon$dispatch("853419344", new Object[]{this});
            } else {
                l lVar = l.this;
                i.d(lVar.b, lVar.a, this.a);
            }
        }
    }

    public l(i iVar, SnsAuthInfo snsAuthInfo) {
        this.b = iVar;
        this.a = snsAuthInfo;
    }

    public final void a(SnsLoginErrorInfo snsLoginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "10186353")) {
            iSurgeon.surgeon$dispatch("10186353", new Object[]{this, snsLoginErrorInfo});
        } else {
            i.o.post(new b(snsLoginErrorInfo));
        }
    }

    public final void b(SnsLoginInfo snsLoginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1795238671")) {
            iSurgeon.surgeon$dispatch("1795238671", new Object[]{this, snsLoginInfo});
        } else {
            ql.a.e().w(this.a, snsLoginInfo);
            i.o.post(new a(snsLoginInfo));
        }
    }
}
