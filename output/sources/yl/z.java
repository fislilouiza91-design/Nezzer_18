package yl;

import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class z implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Serializable f74541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zl.c f74542b;

    public class a implements zl.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // zl.c
        public final void a(Serializable serializable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "940523630")) {
                iSurgeon.surgeon$dispatch("940523630", new Object[]{this, 1099, "", serializable});
            } else {
                n0.f74438a.post(new y(serializable, this));
            }
        }

        @Override // zl.c
        public final void b(UserInfo userInfo, Serializable serializable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1104164138")) {
                iSurgeon.surgeon$dispatch("-1104164138", new Object[]{this, userInfo, serializable});
            } else {
                n0.f74438a.post(new x(this, userInfo, serializable));
            }
        }
    }

    public z(Serializable serializable, zl.c cVar) {
        this.f74541a = serializable;
        this.f74542b = cVar;
    }

    @Override // d61.f.a
    public final Object run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1581564769")) {
            return iSurgeon.surgeon$dispatch("-1581564769", new Object[]{this, bVar});
        }
        yl.a.b().d(this.f74541a, new a());
        return null;
    }
}
