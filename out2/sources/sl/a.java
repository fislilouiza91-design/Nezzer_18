package sl;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmOceanServerHeaderException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.aliexpress.gundam.ocean.h;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.sky.auth.snsuser.bean.internal.SnsLoginErrorInfo;
import com.alibaba.sky.util.e;
import com.alibaba.snsauth.user.bean.SnsAuthInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import d61.f;
import dm.j;
import java.util.HashMap;
import java.util.Map;
import ql.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SnsAuthInfo a;
    public final /* synthetic */ String b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ tl.a d;

    public a(SnsAuthInfo snsAuthInfo, String str, HashMap map, tl.a aVar) {
        this.a = snsAuthInfo;
        this.b = str;
        this.c = map;
        this.d = aVar;
    }

    public final Object run(f.b bVar) {
        tl.a aVar = this.d;
        SnsAuthInfo snsAuthInfo = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1757918921")) {
            return iSurgeon.surgeon$dispatch("-1757918921", new Object[]{this, bVar});
        }
        try {
            l.e("SnsUserApi", "snsLogin snsAuthInfo: " + snsAuthInfo, new Object[0]);
            vl.a aVar2 = new vl.a();
            aVar2.e(this.b);
            aVar2.c(y51.c.b().c().c());
            aVar2.h(snsAuthInfo.from);
            aVar2.l(snsAuthInfo.accessToken);
            aVar2.f(snsAuthInfo.email);
            aVar2.o(snsAuthInfo.userId);
            aVar2.g(snsAuthInfo.firstName);
            aVar2.j(snsAuthInfo.lastName);
            aVar2.i(snsAuthInfo.gender);
            Context contextA = d.a();
            if (contextA != null) {
                aVar2.setUmidToken(h.f(contextA));
            }
            if (!TextUtils.isEmpty(snsAuthInfo.snsTokenSecret)) {
                aVar2.m(snsAuthInfo.snsTokenSecret);
            }
            Map<String, String> map = snsAuthInfo.extra;
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    aVar2.putRequest(entry.getKey(), entry.getValue());
                }
            }
            aVar2.d("android.Phone.App");
            aVar2.n();
            aVar2.b();
            aVar2.k(this.c);
            SnsLoginInfo snsLoginInfo = (SnsLoginInfo) aVar2.request();
            if (snsLoginInfo == null || snsLoginInfo.authInfo == null || snsLoginInfo.userInfo == null) {
                l.e("SnsUserApi", "snsLogin failed server return data error snsLoginInfo: " + snsLoginInfo, new Object[0]);
                SnsLoginErrorInfo snsLoginErrorInfo = new SnsLoginErrorInfo();
                snsLoginErrorInfo.err_code = 4000;
                snsLoginErrorInfo.err_msg = InitSecurityBridge.BLANK_STRING;
                snsLoginErrorInfo.snsAuthInfo = snsAuthInfo;
                aVar.a(snsLoginErrorInfo);
            } else {
                l.e("SnsUserApi", "snsLogin success snsLoginInfo: " + snsLoginInfo, new Object[0]);
                aVar.b(snsLoginInfo);
            }
        } catch (GdmBaseException e) {
            l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
            if (e instanceof GdmServerStatusException) {
                GdmServerStatusException gdmServerStatusException = e;
                l.e("SnsUserApi", "snsLogin failed GdmServerStatusException http code: " + gdmServerStatusException.code + " err_msg: " + gdmServerStatusException.getMessage(), new Object[0]);
                SnsLoginErrorInfo snsLoginErrorInfo2 = new SnsLoginErrorInfo();
                snsLoginErrorInfo2.err_code = 4002;
                snsLoginErrorInfo2.err_msg = gdmServerStatusException.getMessage();
                snsLoginErrorInfo2.snsAuthInfo = snsAuthInfo;
                j.a("SnsUserApi_SnsLogin_Error", e);
                aVar.a(snsLoginErrorInfo2);
            } else if (e instanceof GdmRequestException) {
                l.e("SnsUserApi", "snsLogin failed GdmRequestException", new Object[0]);
                SnsLoginErrorInfo snsLoginErrorInfo3 = new SnsLoginErrorInfo();
                snsLoginErrorInfo3.err_code = 4001;
                snsLoginErrorInfo3.err_msg = e.getMessage();
                snsLoginErrorInfo3.snsAuthInfo = snsAuthInfo;
                j.a("SnsUserApi_SnsLogin_Error", e);
                aVar.a(snsLoginErrorInfo3);
            } else if (e instanceof GdmOceanServerHeaderException) {
                GdmOceanServerHeaderException gdmOceanServerHeaderException = (GdmOceanServerHeaderException) e;
                SnsLoginErrorInfo snsLoginErrorInfo4 = new SnsLoginErrorInfo();
                if ("500".equals(gdmOceanServerHeaderException.code)) {
                    if (e.a(gdmOceanServerHeaderException.serverErrorCode)) {
                        try {
                            snsLoginErrorInfo4.err_code = Integer.valueOf(gdmOceanServerHeaderException.serverErrorCode).intValue();
                        } catch (Exception e2) {
                            j.a("SnsUserApi_SnsLogin_Error", e2);
                        }
                    }
                    snsLoginErrorInfo4.err_msg = gdmOceanServerHeaderException.getMessage();
                } else {
                    snsLoginErrorInfo4.err_code = 4003;
                    snsLoginErrorInfo4.err_msg = gdmOceanServerHeaderException.getMessage();
                    j.a("SnsUserApi_SnsLogin_Error", e);
                }
                snsLoginErrorInfo4.snsAuthInfo = snsAuthInfo;
                l.e("SnsUserApi", "snsLogin failed GdmOceanServerHeaderException err_code: " + snsLoginErrorInfo4.err_code + " err_msg: " + snsLoginErrorInfo4.err_msg, new Object[0]);
                aVar.a(snsLoginErrorInfo4);
            } else {
                l.e("SnsUserApi", "snsLogin failed other GdmBaseException", new Object[0]);
                SnsLoginErrorInfo snsLoginErrorInfo5 = new SnsLoginErrorInfo();
                snsLoginErrorInfo5.err_code = 4099;
                snsLoginErrorInfo5.err_msg = e.getMessage();
                snsLoginErrorInfo5.snsAuthInfo = snsAuthInfo;
                j.a("SnsUserApi_SnsLogin_Error", e);
                aVar.a(snsLoginErrorInfo5);
            }
        } catch (Exception e3) {
            l.e("SnsUserApi", "snsLogin failed other Exception", new Object[0]);
            SnsLoginErrorInfo snsLoginErrorInfo6 = new SnsLoginErrorInfo();
            snsLoginErrorInfo6.err_code = 4099;
            snsLoginErrorInfo6.err_msg = e3.getMessage();
            snsLoginErrorInfo6.snsAuthInfo = snsAuthInfo;
            j.a("SnsUserApi_SnsLogin_Error", e3);
            aVar.a(snsLoginErrorInfo6);
        }
        l.e("SnsUserApi", "snsLogin end", new Object[0]);
        return null;
    }
}
