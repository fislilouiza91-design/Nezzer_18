package yl;

import androidx.annotation.Nullable;
import com.alibaba.sky.auth.user.pojo.FindAccountInfo;
import com.alibaba.sky.auth.user.pojo.RetrievePasswordInfo;
import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static volatile a a;

    public static a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-443297814")) {
            return (a) iSurgeon.surgeon$dispatch("-443297814", new Object[0]);
        }
        if (a == null) {
            synchronized (a.class) {
                try {
                    if (a == null) {
                        a = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public final void a(@Nullable h0.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        FindAccountInfo findAccountInfo = null;
        if (InstrumentAPI.support(iSurgeon, "-16514260")) {
            iSurgeon.surgeon$dispatch("-16514260", new Object[]{this, null, aVar});
            return;
        }
        try {
            findAccountInfo = (FindAccountInfo) new bm.l().request();
        } catch (Exception e) {
            dm.j.a("getFindAccountInfo", e);
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
        }
        if (findAccountInfo != null) {
            aVar.b(findAccountInfo);
        } else {
            aVar.a();
        }
    }

    public final void c(e0.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        RetrievePasswordInfo retrievePasswordInfo = null;
        if (InstrumentAPI.support(iSurgeon, "-2089639518")) {
            iSurgeon.surgeon$dispatch("-2089639518", new Object[]{this, null, aVar});
            return;
        }
        try {
            retrievePasswordInfo = (RetrievePasswordInfo) new bm.j0().request();
        } catch (Exception e) {
            dm.j.a("getRetrievePasswordInfo", e);
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
        }
        if (retrievePasswordInfo != null) {
            aVar.a(retrievePasswordInfo);
        } else {
            aVar.b();
        }
    }

    public final void d(Serializable serializable, z.a aVar) {
        UserInfo userInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1017877638")) {
            iSurgeon.surgeon$dispatch("-1017877638", new Object[]{this, serializable, aVar});
            return;
        }
        try {
            userInfo = (UserInfo) new bm.e0().request();
        } catch (Exception e) {
            dm.j.a("getUserInfo", e);
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
            userInfo = null;
        }
        if (userInfo != null) {
            aVar.b(userInfo, serializable);
        } else {
            aVar.a(serializable);
        }
    }
}
