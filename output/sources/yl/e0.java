package yl;

import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.sky.auth.user.pojo.RetrievePasswordInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e0 implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zl.b f74361a;

    public class a implements zl.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // zl.b
        public final void a(RetrievePasswordInfo retrievePasswordInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-633812371")) {
                iSurgeon.surgeon$dispatch("-633812371", new Object[]{this, retrievePasswordInfo, null});
            } else {
                n0.f74438a.post(new c0(this, retrievePasswordInfo));
            }
        }

        @Override // zl.b
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2066150005")) {
                iSurgeon.surgeon$dispatch("-2066150005", new Object[]{this, 1099, "", null});
            } else {
                n0.f74438a.post(new d0(this));
            }
        }
    }

    public e0(zl.b bVar) {
        this.f74361a = bVar;
    }

    @Override // d61.f.a
    public final Object run(d61.f.b bVar) throws GdmBaseException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2042189756")) {
            return iSurgeon.surgeon$dispatch("2042189756", new Object[]{this, bVar});
        }
        yl.a.b().c(new a());
        return null;
    }
}
