package yl;

import com.alibaba.sky.auth.user.pojo.FindAccountInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.sky.user.ui.newloginandregister.view.ForgetPasswordV2Fragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h0 implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ForgetPasswordV2Fragment.c a;

    public class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1273296012")) {
                iSurgeon.surgeon$dispatch("1273296012", new Object[]{this, Integer.valueOf(SecExceptionCode.SEC_ERROR_ATLAS_ENC_UNKNOWN_ERROR), InitSecurityBridge.BLANK_STRING, null});
            } else {
                n0.a.post(new g0(this));
            }
        }

        public final void b(FindAccountInfo findAccountInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "388106869")) {
                iSurgeon.surgeon$dispatch("388106869", new Object[]{this, findAccountInfo, null});
            } else {
                n0.a.post(new f0(this, findAccountInfo));
            }
        }
    }

    public h0(ForgetPasswordV2Fragment.c cVar) {
        this.a = cVar;
    }

    public final Object run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1044859365")) {
            return iSurgeon.surgeon$dispatch("-1044859365", new Object[]{this, bVar});
        }
        yl.a.b().a(new a());
        return null;
    }
}
