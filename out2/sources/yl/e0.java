package yl;

import com.alibaba.sky.auth.user.pojo.RetrievePasswordInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e0 implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ zl.b a;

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
                n0.a.post(new c0(this, retrievePasswordInfo));
            }
        }

        @Override // zl.b
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2066150005")) {
                iSurgeon.surgeon$dispatch("-2066150005", new Object[]{this, Integer.valueOf(SecExceptionCode.SEC_ERROR_ATLAS_ENC_UNKNOWN_ERROR), InitSecurityBridge.BLANK_STRING, null});
            } else {
                n0.a.post(new d0(this));
            }
        }
    }

    public e0(zl.b bVar) {
        this.a = bVar;
    }

    public final Object run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2042189756")) {
            return iSurgeon.surgeon$dispatch("2042189756", new Object[]{this, bVar});
        }
        yl.a.b().c(new a());
        return null;
    }
}
