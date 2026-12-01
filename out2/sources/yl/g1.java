package yl;

import com.alibaba.sky.auth.user.pojo.AccountActiveInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g1 implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ HashMap d;
    public final /* synthetic */ p61.a.a e;

    public class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void a(int i, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1208425948")) {
                iSurgeon.surgeon$dispatch("-1208425948", new Object[]{this, Integer.valueOf(i), str, null});
            } else {
                n0.a.post(new f1(i, str, this));
            }
        }

        public final void b(AccountActiveInfo accountActiveInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-802090290")) {
                iSurgeon.surgeon$dispatch("-802090290", new Object[]{this, accountActiveInfo, null});
            } else {
                n0.a.post(new e1(this, accountActiveInfo));
            }
        }
    }

    public g1(String str, String str2, String str3, HashMap map, p61.a.a aVar) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = map;
        this.e = aVar;
    }

    public final Object run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1183273359")) {
            return iSurgeon.surgeon$dispatch("-1183273359", new Object[]{this, bVar});
        }
        o.d().a(this.a, this.b, this.c, this.d, new a());
        return null;
    }
}
