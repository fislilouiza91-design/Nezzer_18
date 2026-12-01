package yl;

import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.sky.auth.user.pojo.AccountActiveInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g1 implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f74376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f74377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f74378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f74379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p61.a.C0846a f74380e;

    public class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void a(int i12, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1208425948")) {
                iSurgeon.surgeon$dispatch("-1208425948", new Object[]{this, Integer.valueOf(i12), str, null});
            } else {
                n0.f74438a.post(new f1(i12, str, this));
            }
        }

        public final void b(AccountActiveInfo accountActiveInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-802090290")) {
                iSurgeon.surgeon$dispatch("-802090290", new Object[]{this, accountActiveInfo, null});
            } else {
                n0.f74438a.post(new e1(this, accountActiveInfo));
            }
        }
    }

    public g1(String str, String str2, String str3, HashMap map, p61.a.C0846a c0846a) {
        this.f74376a = str;
        this.f74377b = str2;
        this.f74378c = str3;
        this.f74379d = map;
        this.f74380e = c0846a;
    }

    @Override // d61.f.a
    public final Object run(d61.f.b bVar) throws GdmBaseException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1183273359")) {
            return iSurgeon.surgeon$dispatch("-1183273359", new Object[]{this, bVar});
        }
        o.d().a(this.f74376a, this.f74377b, this.f74378c, this.f74379d, new a());
        return null;
    }
}
