package zh0;

import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class k implements zl.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // zl.c
    public final void a(Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1219556192")) {
            iSurgeon.surgeon$dispatch("-1219556192", new Object[]{this, 1099, "", serializable});
        }
    }

    @Override // zl.c
    public final void b(UserInfo userInfo, Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-29858204")) {
            iSurgeon.surgeon$dispatch("-29858204", new Object[]{this, userInfo, serializable});
        }
    }
}
