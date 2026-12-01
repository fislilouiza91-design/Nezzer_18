package sl;

import bm.r0;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmOceanServerHeaderException;
import com.alibaba.sky.auth.snsuser.bean.SnsBindResult;
import com.alibaba.sky.auth.snsuser.ui.f;
import com.alibaba.snsauth.user.bean.SnsAuthInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.service.utils.l;
import com.aliexpress.sky.user.ui.fragments.SkySnsEmailExistLoginFragmentV2;
import d61.e;
import dm.j;
import java.util.HashMap;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static volatile c a;

    public static c a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1257901108")) {
            return (c) iSurgeon.surgeon$dispatch("-1257901108", new Object[0]);
        }
        if (a == null) {
            synchronized (c.class) {
                try {
                    if (a == null) {
                        a = new c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public final void b(int i, SkySnsEmailExistLoginFragmentV2.a.a aVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-781794754")) {
            iSurgeon.surgeon$dispatch("-781794754", new Object[]{this, Integer.valueOf(i), str, null, aVar});
        } else {
            aVar.a(i, str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00c4 A[Catch: NumberFormatException -> 0x00c8, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x00c8, blocks: (B:21:0x0091, B:23:0x00a5, B:26:0x00bd, B:27:0x00c0, B:28:0x00c4), top: B:41:0x0091 }] */
    public final void c(String str, String str2, String str3, String str4, SkySnsEmailExistLoginFragmentV2.a.a aVar) {
        SnsBindResult snsBindResult;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2035139492")) {
            iSurgeon.surgeon$dispatch("2035139492", new Object[]{this, str, str2, str3, str4, null, aVar});
            return;
        }
        i.f(str4, InitSecurityBridge.ARGS_USER_ID);
        r0 r0Var = new r0("snsBind", "mtop.aliexpress.account.sns.bind", "1.0", NetType.POST);
        r0Var.putRequest(InitSecurityBridge.ARGS_USER_ID, str4);
        if (str2 != null) {
            r0Var.putRequest("snsToken", str2);
        }
        if (str != null) {
            r0Var.putRequest("snsType", str);
        }
        if (str3 != null) {
            r0Var.putRequest("snsTokenSecret", str3);
        }
        try {
            snsBindResult = (SnsBindResult) r0Var.request();
            e = null;
        } catch (Exception e) {
            e = e;
            j.a("SnsUserApi_SnsBind_Error", e);
            snsBindResult = null;
        }
        if (!(e instanceof GdmOceanServerHeaderException)) {
            if (snsBindResult == null) {
                b(-1, aVar, InitSecurityBridge.BLANK_STRING);
                return;
            } else if (snsBindResult.success) {
                aVar.b();
                return;
            } else {
                b(snsBindResult.code, aVar, snsBindResult.codeInfo);
                return;
            }
        }
        GdmOceanServerHeaderException gdmOceanServerHeaderException = (GdmOceanServerHeaderException) e;
        if (!"500".equals(gdmOceanServerHeaderException.code)) {
            b(-1, aVar, InitSecurityBridge.BLANK_STRING);
            return;
        }
        try {
            int i = Integer.parseInt(gdmOceanServerHeaderException.serverErrorCode);
            String message = gdmOceanServerHeaderException.getMessage();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1279139541")) {
                iSurgeon2.surgeon$dispatch("1279139541", new Object[]{this, Integer.valueOf(i), message, null, aVar});
            } else if (i != 5000) {
                switch (i) {
                    case SecExceptionCode.SEC_ERROR_PAGE_TRACK_ERROR_PAGE_NOT_MATCH /* 2002 */:
                    case SecExceptionCode.SEC_ERROR_PAGE_TRACK_ERROR_NO_MEMORY /* 2003 */:
                    case 2004:
                    case 2005:
                        b(i, aVar, message);
                        break;
                    default:
                        b(-1, aVar, InitSecurityBridge.BLANK_STRING);
                        break;
                }
            } else {
                b(i, aVar, message);
            }
        } catch (NumberFormatException e2) {
            j.a("SnsUserApi_SnsBind_Error", e2);
            b(-1, aVar, InitSecurityBridge.BLANK_STRING);
        }
    }

    public final void d(SnsAuthInfo snsAuthInfo, String str, HashMap map, tl.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1223267389")) {
            iSurgeon.surgeon$dispatch("-1223267389", new Object[]{this, snsAuthInfo, str, Boolean.FALSE, map, aVar});
        } else {
            l.e("SnsUserApi", "snsLogin begin", new Object[0]);
            e.b().b(new a(snsAuthInfo, str, map, aVar));
        }
    }

    public final void e(SnsAuthInfo snsAuthInfo, String str, HashMap map, f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-873588196")) {
            iSurgeon.surgeon$dispatch("-873588196", new Object[]{this, snsAuthInfo, str, Boolean.FALSE, map, fVar});
        } else {
            l.e("SnsUserApi", "snsOIDCLogin begin", new Object[0]);
            e.b().b(new b(snsAuthInfo, str, map, fVar));
        }
    }
}
