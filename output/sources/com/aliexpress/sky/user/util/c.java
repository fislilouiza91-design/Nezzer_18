package com.aliexpress.sky.user.util;

import androidx.credentials.exceptions.CreateCredentialException;
import androidx.credentials.exceptions.GetCredentialException;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.sky.auth.snsuser.bean.internal.SnsLoginErrorInfo;
import com.alibaba.snsauth.user.bean.SnsAuthInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import com.taobao.wireless.security.sdk.indiekit.IndieKitDefine;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f40173a = new c();

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1319475076")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1319475076", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1537647628")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1537647628", new Object[]{this})).booleanValue();
        }
        try {
            OrangeConfig orangeConfig = OrangeConfig.getInstance();
            if (orangeConfig == null) {
                return false;
            }
            return kotlin.jvm.internal.i.a(orangeConfig.getConfig("ae_sky_credentials", "credentialsManagerOpen", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES), MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        } catch (Exception e12) {
            dm.j.a("isCredentialsManagerOpened", e12);
            return false;
        }
    }

    public final void c(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-94182561")) {
            iSurgeon.surgeon$dispatch("-94182561", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("isCredentialsManagerOpened", z12 ? MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES : "false");
        aj1.j.e("AECredentialsManager", linkedHashMap);
    }

    public final synchronized void d(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1946517379")) {
            iSurgeon.surgeon$dispatch("1946517379", new Object[]{this, Boolean.valueOf(z12)});
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-273261842")) {
            iSurgeon.surgeon$dispatch("-273261842", new Object[]{this});
        } else {
            aj1.j.d("CredentialsManagerUtil", "onCredentialAuthFailed", null);
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1178682756")) {
            iSurgeon.surgeon$dispatch("-1178682756", new Object[]{this});
        } else {
            aj1.j.d("CredentialsManagerUtil", "onCredentialAuthSuccess", null);
        }
    }

    public final void g(@Nullable Integer num, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "415738776")) {
            iSurgeon.surgeon$dispatch("415738776", new Object[]{this, num, str});
            return;
        }
        HashMap map = new HashMap();
        map.put(TLogEventConst.PARAM_ERR_CODE, String.valueOf(num));
        map.put(TLogEventConst.PARAM_ERR_MSG, str);
        aj1.j.d("CredentialsManagerUtil", "onEmailPasswordLoginFailed", map);
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-374018495")) {
            iSurgeon.surgeon$dispatch("-374018495", new Object[]{this});
        } else {
            aj1.j.d("CredentialsManagerUtil", "onEmailPasswordLoginSuccess", null);
        }
    }

    public final void i(@Nullable GetCredentialException getCredentialException) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-477028984")) {
            iSurgeon.surgeon$dispatch("-477028984", new Object[]{this, getCredentialException});
            return;
        }
        HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder("message_");
        sb2.append(getCredentialException != null ? getCredentialException.getMessage() : null);
        map.put(TLogEventConst.PARAM_UPLOAD_REASON, sb2.toString());
        StringBuilder sb3 = new StringBuilder("type_");
        sb3.append(getCredentialException != null ? getCredentialException.getType() : null);
        map.put("type", sb3.toString());
        c0.o("CredentialsManagerUtil", "onGetCredentialFailed", map);
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "986318045")) {
            iSurgeon.surgeon$dispatch("986318045", new Object[]{this});
        } else {
            c0.o("CredentialsManagerUtil", "onGetCredentialSuccess", null);
        }
    }

    public final void k(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "345981525")) {
            iSurgeon.surgeon$dispatch("345981525", new Object[]{this, str});
            return;
        }
        HashMap map = new HashMap();
        map.put(TLogEventConst.PARAM_UPLOAD_REASON, str);
        aj1.j.d("CredentialsManagerUtil", "onGetTokenException", map);
    }

    public final void l(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1773813023")) {
            iSurgeon.surgeon$dispatch("-1773813023", new Object[]{this, str});
            return;
        }
        HashMap map = new HashMap();
        map.put(TLogEventConst.PARAM_UPLOAD_REASON, str);
        aj1.j.d("CredentialsManagerUtil", "onHandleCredentialFailed", map);
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1068297046")) {
            iSurgeon.surgeon$dispatch("-1068297046", new Object[]{this});
        } else {
            aj1.j.d("CredentialsManagerUtil", "onClearCredentialStateFailed", null);
        }
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-54970304")) {
            iSurgeon.surgeon$dispatch("-54970304", new Object[]{this});
        } else {
            aj1.j.d("CredentialsManagerUtil", "onClearCredentialStateSuccess", null);
        }
    }

    public final void o(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "484522442")) {
            iSurgeon.surgeon$dispatch("484522442", new Object[]{this, str});
            return;
        }
        HashMap map = new HashMap();
        map.put("type", str);
        c0.o("CredentialsManagerUtil", "onUserSelectedCredentials", map);
    }

    public final void p(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "488460175")) {
            iSurgeon.surgeon$dispatch("488460175", new Object[]{this, str});
            return;
        }
        HashMap map = new HashMap();
        map.put(IndieKitDefine.SG_KEY_INDIE_KIT_USERNAME, str);
        aj1.j.d("CredentialsManagerUtil", "onUserSelectedEmailPassword", map);
    }

    public final void q(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "515557117")) {
            iSurgeon.surgeon$dispatch("515557117", new Object[]{this, str});
            return;
        }
        HashMap map = new HashMap();
        map.put(IndieKitDefine.SG_KEY_INDIE_KIT_USERNAME, str);
        aj1.j.d("CredentialsManagerUtil", "onUserSelectedPhonePassword", map);
    }

    public final void r(@Nullable Integer num, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1177664646")) {
            iSurgeon.surgeon$dispatch("1177664646", new Object[]{this, num, str});
            return;
        }
        HashMap map = new HashMap();
        map.put(TLogEventConst.PARAM_ERR_CODE, String.valueOf(num));
        map.put(TLogEventConst.PARAM_ERR_MSG, str);
        aj1.j.d("CredentialsManagerUtil", "onPhonePasswordLoginFailed", map);
    }

    public final void s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "27516463")) {
            iSurgeon.surgeon$dispatch("27516463", new Object[]{this});
        } else {
            aj1.j.d("CredentialsManagerUtil", "onPhonePasswordLoginSuccess", null);
        }
    }

    public final void t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1972627428")) {
            iSurgeon.surgeon$dispatch("-1972627428", new Object[]{this});
        } else {
            aj1.j.d("CredentialsManagerUtil", "onRegisterPasswordCanceled", null);
        }
    }

    public final void u(@Nullable CreateCredentialException createCredentialException) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1961175553")) {
            iSurgeon.surgeon$dispatch("-1961175553", new Object[]{this, createCredentialException});
        } else {
            dm.j.a("onRegisterPasswordFailed", createCredentialException);
        }
    }

    public final void v(@Nullable androidx.credentials.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1268978718")) {
            iSurgeon.surgeon$dispatch("-1268978718", new Object[]{this, cVar});
        } else {
            aj1.j.d("CredentialsManagerUtil", "onRegisterPasswordSuccess", null);
        }
    }

    public final void w(@Nullable SnsAuthInfo snsAuthInfo, @Nullable SnsLoginErrorInfo snsLoginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-131182598")) {
            iSurgeon.surgeon$dispatch("-131182598", new Object[]{this, snsAuthInfo, snsLoginErrorInfo});
            return;
        }
        HashMap map = new HashMap();
        map.put(TLogEventConst.PARAM_ERR_CODE, String.valueOf(snsLoginErrorInfo.err_code));
        map.put(TLogEventConst.PARAM_ERR_MSG, snsLoginErrorInfo.err_msg);
        map.put("snsType", "googleAccount");
        c0.o("CredentialsManagerUtil", "onCredentialLoginFailed", map);
    }

    public final void x(@Nullable SnsAuthInfo snsAuthInfo, @Nullable SnsLoginInfo snsLoginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "288405390")) {
            iSurgeon.surgeon$dispatch("288405390", new Object[]{this, snsAuthInfo, snsLoginInfo});
            return;
        }
        HashMap map = new HashMap();
        map.put("newSnsRegister", String.valueOf(snsLoginInfo.newSnsRegister));
        map.put("loginType", "googleAccount");
        SnsLoginInfo.UserInfo userInfo = snsLoginInfo.userInfo;
        map.put("memberid", String.valueOf(userInfo != null ? Long.valueOf(userInfo.memberSeq) : null));
        c0.o("CredentialsManagerUtil", "onCredentialLoginSuccess", map);
    }

    public final void y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "17902991")) {
            iSurgeon.surgeon$dispatch("17902991", new Object[]{this});
        } else {
            aj1.j.d("CredentialsManagerUtil", "onUserCanceled", null);
        }
    }
}
