package hy1;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.braintreepayments.api.c3;
import com.taobao.mtop.SsrResponse;
import com.taobao.tao.remotebusiness.login.LoginContext;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import io.reactivex.annotations.SchedulerSupport;
import mtopsdk.mtop.intf.Mtop;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements iy1.b, iy1.a {
    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    @Override // iy1.a
    public final String c(gy1.g gVar) {
        byte b;
        SsrResponse ssrResponse = gVar.f;
        String strA = fx1.a.a("x-retcode", ssrResponse.headers);
        String strA2 = fx1.a.a("x-sec-reason", ssrResponse.headers);
        if (!mtopsdk.mtop.util.a.c(strA) && !mtopsdk.mtop.util.a.c(strA2)) {
            return "CONTINUE";
        }
        gy1.f fVar = gVar.h;
        if (fVar.g != 0) {
            gVar.f = new SsrResponse.Builder().code(ssrResponse.code).netErrorCode(ssrResponse.netErrorCode).headers(ssrResponse.headers).retCode("SSRE_SESSION_EXPIRED").message("Session 过期").build();
            ny1.a.b(gVar);
            return "STOP";
        }
        String str = fVar.l;
        int iHashCode = str.hashCode();
        if (iHashCode != -902327211) {
            if (iHashCode != 3387192) {
                if (iHashCode == 970409740 && str.equals("silent-ui")) {
                    b = 2;
                } else {
                    b = -1;
                }
            } else if (str.equals(SchedulerSupport.NONE)) {
                b = 1;
            } else {
                b = -1;
            }
        } else if (str.equals("silent")) {
            b = 0;
        } else {
            b = -1;
        }
        if (b == 0) {
            my1.b.a().a(gVar.j, gVar.h);
            RemoteLogin.login(gVar.j, null, false, null);
            return "STOP";
        }
        if (b == 1) {
            return "CONTINUE";
        }
        my1.b.a().a(gVar.j, gVar.h);
        RemoteLogin.login(gVar.j, null, true, null);
        return "STOP";
    }

    @Override // iy1.b
    public final String d(gy1.g gVar) {
        LoginContext loginContext;
        try {
            if (TextUtils.equals(gVar.h.l, SchedulerSupport.NONE)) {
                return "CONTINUE";
            }
            Mtop mtop = gVar.j;
            String str = gVar.h.b.userInfo;
            if (!c3.c(mtop.h(str)) || (loginContext = RemoteLogin.getLoginContext(mtop, str)) == null || c3.c(loginContext.sid)) {
                return "CONTINUE";
            }
            mtop.l(str, loginContext.sid, loginContext.userId, null);
            return "CONTINUE";
        } catch (Throwable unused) {
            return "CONTINUE";
        }
    }

    @Override // ix1.c
    @NonNull
    public final String getName() {
        return "ssr.SsrCheckSessionDuplexFilter";
    }
}
