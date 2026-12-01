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
import com.aliexpress.service.utils.x;
import d61.f;
import dm.j;
import java.util.HashMap;
import java.util.Map;
import ql.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SnsAuthInfo a;
    public final /* synthetic */ String b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ com.alibaba.sky.auth.snsuser.ui.f d;

    public b(SnsAuthInfo snsAuthInfo, String str, HashMap map, com.alibaba.sky.auth.snsuser.ui.f fVar) {
        this.a = snsAuthInfo;
        this.b = str;
        this.c = map;
        this.d = fVar;
    }

    public final Object run(f.b bVar) {
        SnsLoginInfo.DataForBind dataForBind;
        SnsLoginInfo.SnsUserInfoForBind snsUserInfoForBind;
        int i;
        com.alibaba.sky.auth.snsuser.ui.f fVar = this.d;
        SnsAuthInfo snsAuthInfo = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-550000746")) {
            return iSurgeon.surgeon$dispatch("-550000746", new Object[]{this, bVar});
        }
        try {
            l.e("SnsUserApi", "snsLogin snsAuthInfo: " + snsAuthInfo, new Object[0]);
            vl.b bVar2 = new vl.b();
            bVar2.e(this.b);
            bVar2.c(y51.c.b().c().c());
            bVar2.f(snsAuthInfo.from);
            bVar2.i(snsAuthInfo.from);
            Context contextA = d.a();
            if (contextA != null) {
                bVar2.setUmidToken(h.f(contextA));
            }
            if (!TextUtils.isEmpty(snsAuthInfo.snsTokenSecret)) {
                bVar2.h(snsAuthInfo.snsTokenSecret);
            }
            Map<String, String> map = snsAuthInfo.extra;
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    bVar2.putRequest(entry.getKey(), entry.getValue());
                }
            }
            bVar2.d("android.Phone.App");
            bVar2.j();
            bVar2.b();
            bVar2.g(this.c);
            SnsLoginInfo snsLoginInfo = (SnsLoginInfo) bVar2.request();
            if (snsLoginInfo == null || snsLoginInfo.authInfo == null || snsLoginInfo.userInfo == null) {
                int i2 = 4000;
                if (snsLoginInfo != null) {
                    if (!snsLoginInfo.success && (i = snsLoginInfo.code) != 0) {
                        i2 = i;
                    }
                    if (i2 == 1012 && (dataForBind = snsLoginInfo.data) != null && (snsUserInfoForBind = dataForBind.snsUserInfo) != null && dataForBind.userInfo != null) {
                        snsAuthInfo.accessToken = snsUserInfoForBind.accessToken;
                        if (x.f(snsUserInfoForBind.tokenSecret)) {
                            snsAuthInfo.snsTokenSecret = snsLoginInfo.data.snsUserInfo.tokenSecret;
                        }
                        SnsLoginInfo.DataForBind dataForBind2 = snsLoginInfo.data;
                        snsAuthInfo.email = dataForBind2.userInfo.email;
                        snsAuthInfo.userId = String.valueOf(dataForBind2.snsUserInfo.oauthOpenId);
                        SnsLoginInfo.UserInfoForBind userInfoForBind = snsLoginInfo.data.userInfo;
                        snsAuthInfo.firstName = userInfoForBind.firstName;
                        snsAuthInfo.lastName = userInfoForBind.lastName;
                        snsAuthInfo.gender = userInfoForBind.gender;
                    }
                }
                l.e("SnsUserApi", "snsLogin failed server return data error snsLoginInfo: " + snsLoginInfo, new Object[0]);
                SnsLoginErrorInfo snsLoginErrorInfo = new SnsLoginErrorInfo();
                snsLoginErrorInfo.err_code = i2;
                snsLoginErrorInfo.err_msg = InitSecurityBridge.BLANK_STRING;
                snsLoginErrorInfo.snsAuthInfo = snsAuthInfo;
                fVar.a(snsLoginErrorInfo);
            } else {
                l.e("SnsUserApi", "snsLogin success snsLoginInfo: " + snsLoginInfo, new Object[0]);
                fVar.b(snsLoginInfo);
            }
        } catch (Exception e) {
            l.e("SnsUserApi", "snsLogin failed other Exception", new Object[0]);
            SnsLoginErrorInfo snsLoginErrorInfo2 = new SnsLoginErrorInfo();
            snsLoginErrorInfo2.err_code = 4099;
            snsLoginErrorInfo2.err_msg = e.getMessage();
            snsLoginErrorInfo2.snsAuthInfo = snsAuthInfo;
            j.a("SnsUserApi_SnsLogin_Error", e);
            fVar.a(snsLoginErrorInfo2);
        } catch (GdmBaseException e2) {
            l.d(InitSecurityBridge.BLANK_STRING, e2, new Object[0]);
            if (e2 instanceof GdmServerStatusException) {
                GdmServerStatusException gdmServerStatusException = e2;
                l.e("SnsUserApi", "snsLogin failed GdmServerStatusException http code: " + gdmServerStatusException.code + " err_msg: " + gdmServerStatusException.getMessage(), new Object[0]);
                SnsLoginErrorInfo snsLoginErrorInfo3 = new SnsLoginErrorInfo();
                snsLoginErrorInfo3.err_code = 4002;
                snsLoginErrorInfo3.err_msg = gdmServerStatusException.getMessage();
                snsLoginErrorInfo3.snsAuthInfo = snsAuthInfo;
                j.a("SnsUserApi_SnsLogin_Error", e2);
                fVar.a(snsLoginErrorInfo3);
            } else if (e2 instanceof GdmRequestException) {
                l.e("SnsUserApi", "snsLogin failed GdmRequestException", new Object[0]);
                SnsLoginErrorInfo snsLoginErrorInfo4 = new SnsLoginErrorInfo();
                snsLoginErrorInfo4.err_code = 4001;
                snsLoginErrorInfo4.err_msg = e2.getMessage();
                snsLoginErrorInfo4.snsAuthInfo = snsAuthInfo;
                j.a("SnsUserApi_SnsLogin_Error", e2);
                fVar.a(snsLoginErrorInfo4);
            } else if (e2 instanceof GdmOceanServerHeaderException) {
                GdmOceanServerHeaderException gdmOceanServerHeaderException = (GdmOceanServerHeaderException) e2;
                SnsLoginErrorInfo snsLoginErrorInfo5 = new SnsLoginErrorInfo();
                if ("500".equals(gdmOceanServerHeaderException.code)) {
                    if (e.a(gdmOceanServerHeaderException.serverErrorCode)) {
                        try {
                            snsLoginErrorInfo5.err_code = Integer.valueOf(gdmOceanServerHeaderException.serverErrorCode).intValue();
                        } catch (Exception e3) {
                            j.a("SnsUserApi_SnsLogin_Error", e3);
                        }
                    }
                    snsLoginErrorInfo5.err_msg = gdmOceanServerHeaderException.getMessage();
                } else {
                    snsLoginErrorInfo5.err_code = 4003;
                    snsLoginErrorInfo5.err_msg = gdmOceanServerHeaderException.getMessage();
                    j.a("SnsUserApi_SnsLogin_Error", e2);
                }
                snsLoginErrorInfo5.snsAuthInfo = snsAuthInfo;
                l.e("SnsUserApi", "snsLogin failed GdmOceanServerHeaderException err_code: " + snsLoginErrorInfo5.err_code + " err_msg: " + snsLoginErrorInfo5.err_msg, new Object[0]);
                fVar.a(snsLoginErrorInfo5);
            } else {
                l.e("SnsUserApi", "snsLogin failed other GdmBaseException", new Object[0]);
                SnsLoginErrorInfo snsLoginErrorInfo6 = new SnsLoginErrorInfo();
                snsLoginErrorInfo6.err_code = 4099;
                snsLoginErrorInfo6.err_msg = e2.getMessage();
                snsLoginErrorInfo6.snsAuthInfo = snsAuthInfo;
                j.a("SnsUserApi_SnsLogin_Error", e2);
                fVar.a(snsLoginErrorInfo6);
            }
        }
        l.e("SnsUserApi", "snsLogin end", new Object[0]);
        return null;
    }
}
