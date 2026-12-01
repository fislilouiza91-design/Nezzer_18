package ey1;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import aq0.a0;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.avmp.IAVMPGenericComponent;
import com.alibaba.wireless.security.open.middletier.IMiddleTierGenericComponent;
import com.alibaba.wireless.security.open.middletier.IUnifiedSecurityComponent;
import com.alibaba.wireless.security.open.middletier.fc.IFCComponent;
import com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent;
import com.alibaba.wireless.security.open.umid.IUMIDComponent;
import com.alibaba.wireless.security.open.umid.IUMIDInitListenerEx;
import com.braintreepayments.api.c3;
import com.lazada.msg.ui.component.translationpanel.i;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import fy1.c;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.util.e;
import org.android.agoo.common.Config;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b extends ey1.a {
    public SecurityGuardManager c;
    public volatile IAVMPGenericComponent.IAVMPGenericInstance d;
    public IMiddleTierGenericComponent e;
    public IUnifiedSecurityComponent f;

    public class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;

        public a(Context context, String str) {
            this.a = context;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                b.this.e(this.a);
            } catch (Throwable th) {
                TBSdkLog.e("mtopsdk.InnerSignImpl", null, a0.b(new StringBuilder(), this.b, " [init]getAVMPInstance error when async init AVMP."), th);
            }
        }
    }

    /* JADX INFO: renamed from: ey1.b$b, reason: collision with other inner class name */
    public class C0069b implements IUMIDInitListenerEx {
        public final /* synthetic */ String a;

        public C0069b(String str) {
            this.a = str;
        }

        public final void onUMIDInitFinishedEx(String str, int i) {
            String str2 = this.a;
            if (i != 200) {
                TBSdkLog.i("mtopsdk.InnerSignImpl", null, str2 + " [initUmidToken]IUMIDComponent initUMID error,resultCode :" + i);
                return;
            }
            mtopsdk.xstate.b.f(str2, "umt", str);
            TBSdkLog.g("mtopsdk.InnerSignImpl", null, str2 + " [initUmidToken]IUMIDComponent initUMID succeed,UMID token=" + str);
        }
    }

    public b() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.e = null;
        this.f = null;
    }

    public static HashMap c(String str, HashMap map, boolean z) {
        if (map.size() < 1) {
            return null;
        }
        String str2 = (String) map.get("utdid");
        String str3 = (String) map.get("uid");
        String str4 = (String) map.get("reqbiz-ext");
        String str5 = (String) map.get("data");
        String str6 = (String) map.get("t");
        String str7 = (String) map.get("api");
        String str8 = (String) map.get(MtopJSBridge.MtopJSParam.V);
        String str9 = (String) map.get("sid");
        String str10 = (String) map.get(MtopJSBridge.MtopJSParam.TTID);
        String str11 = (String) map.get(Config.KEY_DEVICE_TOKEN);
        String str12 = (String) map.get("lat");
        String str13 = (String) map.get("lng");
        String str14 = (String) map.get("extdata");
        String str15 = (String) map.get("x-features");
        String str16 = (String) map.get("routerId");
        String str17 = (String) map.get("placeId");
        String str18 = (String) map.get("open-biz");
        String str19 = (String) map.get("mini-appkey");
        String str20 = (String) map.get("req-appkey");
        String str21 = (String) map.get("accessToken");
        String str22 = (String) map.get("open-biz-data");
        StringBuilder sb = new StringBuilder(64);
        sb.append(str2 != null ? str2 : "");
        sb.append("&");
        if (str3 == null) {
            str3 = "";
        }
        sb.append(str3);
        sb.append("&");
        if (str4 == null) {
            str4 = "";
        }
        i.b(sb, str4, "&", str, "&");
        sb.append(fy1.a.b(str5));
        sb.append("&");
        sb.append(str6);
        sb.append("&");
        i.b(sb, str7, "&", str8, "&");
        if (str9 == null) {
            str9 = "";
        }
        sb.append(str9);
        sb.append("&");
        if (str10 == null) {
            str10 = "";
        }
        sb.append(str10);
        sb.append("&");
        if (str11 == null) {
            str11 = "";
        }
        sb.append(str11);
        sb.append("&");
        if (str12 == null) {
            str12 = "";
        }
        sb.append(str12);
        sb.append("&");
        if (str13 == null) {
            str13 = "";
        }
        sb.append(str13);
        sb.append("&");
        if (z) {
            if (str14 == null) {
                str14 = "";
            }
            sb.append(str14);
            sb.append("&");
        } else if (c3.e(str14)) {
            sb.append(str14);
            sb.append("&");
        }
        sb.append(str15);
        sb.append("&");
        if (str16 == null) {
            str16 = "";
        }
        sb.append(str16);
        sb.append("&");
        sb.append(str17 == null ? "" : str17);
        sb.append("&");
        sb.append(str18 == null ? "" : str18);
        sb.append("&");
        sb.append(str19 == null ? "" : str19);
        sb.append("&");
        sb.append(str20 == null ? "" : str20);
        sb.append("&");
        sb.append(str21 == null ? "" : str21);
        sb.append("&");
        sb.append(str22 == null ? "" : str22);
        HashMap map2 = new HashMap(2);
        map2.put("INPUT", sb.toString());
        return map2;
    }

    public static HashMap d(String str, HashMap map) {
        if (map.size() < 1) {
            return null;
        }
        String str2 = (String) map.get("utdid");
        String str3 = (String) map.get("uid");
        String str4 = (String) map.get("data");
        String str5 = (String) map.get("t");
        String str6 = (String) map.get("sid");
        String str7 = (String) map.get(MtopJSBridge.MtopJSParam.TTID);
        StringBuilder sb = new StringBuilder(64);
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        sb.append("&");
        if (str3 == null) {
            str3 = "";
        }
        i.b(sb, str3, "&&", str, "&");
        sb.append(fy1.a.b(str4));
        sb.append("&");
        sb.append(str5);
        sb.append("&&&");
        if (str6 == null) {
            str6 = "";
        }
        sb.append(str6);
        sb.append("&");
        if (str7 == null) {
            str7 = "";
        }
        sb.append(str7);
        sb.append("&&&&&&&&&&&&");
        HashMap map2 = new HashMap(2);
        map2.put("INPUT", sb.toString());
        return map2;
    }

    public final IAVMPGenericComponent.IAVMPGenericInstance e(@NonNull Context context) {
        if (this.d == null) {
            synchronized (b.class) {
                if (this.d == null) {
                    try {
                        try {
                            this.d = ((IAVMPGenericComponent) SecurityGuardManager.getInstance(context).getInterface(IAVMPGenericComponent.class)).createAVMPInstance("mwua", "sgcipher");
                            if (this.d == null) {
                                TBSdkLog.d("mtopsdk.InnerSignImpl", null, b() + " [getAVMPInstance] call createAVMPInstance return null.");
                            }
                        } catch (SecException e) {
                            int errorCode = e.getErrorCode();
                            c.a("AVMPInstance", String.valueOf(errorCode), "");
                            TBSdkLog.e("mtopsdk.InnerSignImpl", null, b() + " [getAVMPInstance] call createAVMPInstance error,errorCode=" + errorCode, e);
                        }
                    } catch (Exception e2) {
                        TBSdkLog.e("mtopsdk.InnerSignImpl", null, b() + " [getAVMPInstance] call createAVMPInstance error.", e2);
                    }
                }
            }
        }
        return this.d;
    }

    public final String f(int i, String str) {
        String appKeyByIndex;
        String strB = b();
        try {
            appKeyByIndex = this.c.getStaticDataStoreComp().getAppKeyByIndex(i, str);
            try {
                if (!TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                    return appKeyByIndex;
                }
                TBSdkLog.g("mtopsdk.InnerSignImpl", null, strB + " [getAppKeyByIndex]getAppKeyByIndex  appKey=" + appKeyByIndex + ",appKeyIndex=" + i + ",authCode=" + str);
                return appKeyByIndex;
            } catch (SecException e) {
                e = e;
                int errorCode = e.getErrorCode();
                c.a("GetAppKey", String.valueOf(errorCode), "");
                TBSdkLog.e("mtopsdk.InnerSignImpl", null, strB + " [getAppKeyByIndex]getAppKeyByIndex error.errorCode=" + errorCode + ",appKeyIndex=" + i + ",authCode=" + str, e);
                return appKeyByIndex;
            } catch (Exception e2) {
                e = e2;
                TBSdkLog.e("mtopsdk.InnerSignImpl", null, strB + " [getAppKeyByIndex]getAppKeyByIndex error.appKeyIndex=" + i + ",authCode=" + str, e);
                return appKeyByIndex;
            }
        } catch (SecException e3) {
            e = e3;
            appKeyByIndex = null;
        } catch (Exception e4) {
            e = e4;
            appKeyByIndex = null;
        }
    }

    public final int g() {
        if (a() == EnvModeEnum.PREPARE.getEnvMode()) {
            return 1;
        }
        return (a() == EnvModeEnum.TEST.getEnvMode() || a() == EnvModeEnum.TEST_SANDBOX.getEnvMode()) ? 2 : 0;
    }

    public final String h(HashMap<String, String> map, HashMap<String, String> map2) {
        String str = "";
        try {
            if (this.e == null) {
                String str2 = b() + " [getMiniWua]middleTier ";
                this.a.getClass();
                TBSdkLog.d("mtopsdk.InnerSignImpl", str2, "appKeyIndex=" + this.a.i + ",authCode=null");
                return "";
            }
            HashMap map3 = new HashMap();
            map3.put("env", Integer.valueOf(g()));
            map2.put("api_name", map.get("api"));
            map3.put("extend_paras", map2);
            HashMap miniWua = this.e.getMiniWua(map3);
            if (miniWua != null && !miniWua.isEmpty()) {
                String str3 = (String) miniWua.remove("x-miniwua");
                try {
                    if (!c3.e(str3)) {
                        return str3;
                    }
                    map.putAll(miniWua);
                    return str3;
                } catch (SecException e) {
                    e = e;
                    str = str3;
                    this.a.getClass();
                    TBSdkLog.e("mtopsdk.InnerSignImpl", null, b() + " [getMiniWua]get miniwua failed and SecException errorCode " + e.getErrorCode() + ",appKeyIndex=" + this.a.i + ",authCode=null", e);
                    return str;
                }
            }
            String str4 = b() + " [getMiniWua]get miniwua failed with no output ";
            this.a.getClass();
            TBSdkLog.d("mtopsdk.InnerSignImpl", str4, "appKeyIndex=" + this.a.i + ",authCode=null");
            return "";
        } catch (SecException e2) {
            e = e2;
        }
    }

    public final String i(String str, int i, HashMap map, String str2, String str3) {
        int i2;
        try {
            i2 = i;
            try {
                return ((ISecurityBodyComponent) this.c.getInterface(ISecurityBodyComponent.class)).getSecurityBodyDataEx(str, str2, str3, map, i2, a());
            } catch (Exception e) {
                e = e;
                TBSdkLog.e("mtopsdk.InnerSignImpl", null, b() + " [getSecBodyDataEx] ISecurityBodyComponent getSecurityBodyDataEx  error,flag=" + i2, e);
                return null;
            } catch (SecException e2) {
                e = e2;
                SecException secException = e;
                c.a("GetSecBody", String.valueOf(secException.getErrorCode()), String.valueOf(i2));
                TBSdkLog.e("mtopsdk.InnerSignImpl", null, b() + " [getSecBodyDataEx] ISecurityBodyComponent getSecurityBodyDataEx  error.errorCode=" + secException.getErrorCode() + ", flag=" + i2, secException);
                return null;
            }
        } catch (SecException e3) {
            e = e3;
            i2 = i;
        } catch (Exception e4) {
            e = e4;
            i2 = i;
        }
    }

    public final String j(String str, HashMap map) {
        String str2 = "";
        String str3 = (String) c(str, map, false).get("INPUT");
        try {
            if (this.e != null && !c3.c(str3)) {
                HashMap map2 = new HashMap();
                map2.put("data", str3.getBytes("UTF-8"));
                map2.put("env", Integer.valueOf(g()));
                map2.put("appkey", str);
                HashMap sign = this.e.getSign(map2);
                if (sign != null && !sign.isEmpty()) {
                    String str4 = (String) sign.remove("x-sign");
                    try {
                        if (!c3.e(str4)) {
                            return str4;
                        }
                        map.putAll(sign);
                        return str4;
                    } catch (UnsupportedEncodingException e) {
                        e = e;
                        str2 = str4;
                        String str5 = b() + " [getSign]your input data transfer to byte utf-8 failed ";
                        this.a.getClass();
                        TBSdkLog.e("mtopsdk.InnerSignImpl", str5, "appKeyIndex=" + this.a.i + ",authCode=null", e);
                        return str2;
                    } catch (SecException e2) {
                        e = e2;
                        str2 = str4;
                        this.a.getClass();
                        TBSdkLog.e("mtopsdk.InnerSignImpl", null, b() + " [getSign]get sign failed and SecException errorCode " + e.getErrorCode() + ",appKeyIndex=" + this.a.i + ",authCode=null", e);
                        return str2;
                    }
                }
                String str6 = b() + " [getSign]get sign failed with no output ";
                this.a.getClass();
                TBSdkLog.d("mtopsdk.InnerSignImpl", str6, "appKeyIndex=" + this.a.i + ",authCode=null");
                return "";
            }
            String str7 = b() + " [getSign]middleTier null or data data ";
            this.a.getClass();
            TBSdkLog.d("mtopsdk.InnerSignImpl", str7, "appKeyIndex=" + this.a.i + ",authCode=null");
            return "";
        } catch (SecException e3) {
            e = e3;
        } catch (UnsupportedEncodingException e4) {
            e = e4;
        }
    }

    public final HashMap<String, String> k(HashMap<String, String> map, HashMap<String, String> map2, String str, String str2, boolean z, String str3) {
        String strB = b();
        if (str == null) {
            map.put("SG_ERROR_CODE", "AppKey is null");
            TBSdkLog.d("mtopsdk.InnerSignImpl", null, strB + " [getUnifiedSign] AppKey is null.");
            return null;
        }
        if (this.f == null) {
            map.put("SG_ERROR_CODE", "unified is null");
            TBSdkLog.d("mtopsdk.InnerSignImpl", null, strB + " [getUnifiedSign]sg unified sign is null, please call ISign init()");
            return null;
        }
        try {
            HashMap map3 = new HashMap();
            String str4 = TextUtils.isEmpty(map.get("ssr-pv")) ? (String) c(str, map, true).get("INPUT") : (String) d(str, map).get("INPUT");
            if (c3.c(str4)) {
                String str5 = b() + " [getUnifiedSign]get sign failed with sign data empty ";
                this.a.getClass();
                TBSdkLog.d("mtopsdk.InnerSignImpl", str5, "appKeyIndex=" + this.a.i + ",authCode=null");
                return null;
            }
            map3.put("appkey", str);
            map3.put("data", str4);
            map3.put("useWua", Boolean.valueOf(z));
            map3.put("env", Integer.valueOf(g()));
            map3.put("authCode", str2);
            map3.put("extendParas", map2);
            map3.put("requestId", str3);
            map3.put("api", map.get("api"));
            map3.put("mtopBusiness", map.get("mtopBusiness"));
            try {
                String str6 = map.get("bizId");
                if (!TextUtils.isEmpty(str6)) {
                    map3.put("bizId", Integer.valueOf(Integer.parseInt(str6)));
                }
            } catch (Throwable unused) {
            }
            HashMap<String, String> securityFactors = this.f.getSecurityFactors(map3);
            if (securityFactors != null && !securityFactors.isEmpty()) {
                return securityFactors;
            }
            String str7 = b() + " [getUnifiedSign]get sign failed with no output ";
            this.a.getClass();
            TBSdkLog.d("mtopsdk.InnerSignImpl", str7, "appKeyIndex=" + this.a.i + ",authCode=null");
            return null;
        } catch (SecException e) {
            this.a.getClass();
            TBSdkLog.e("mtopsdk.InnerSignImpl", null, b() + " [getUnifiedSign]get sign failed and SecException errorCode " + e.getErrorCode() + ",appKeyIndex=" + this.a.i + ",authCode=null", e);
        } catch (Throwable th) {
            this.a.getClass();
            TBSdkLog.e("mtopsdk.InnerSignImpl", null, b() + " [getUnifiedSign]get sign failed exception ,appKeyIndex=" + this.a.i + ",authCode=null", th);
        }
    }

    public final void l(@NonNull tx1.a aVar) {
        String strF;
        this.a = aVar;
        if (aVar != null) {
            this.b = aVar.c;
        }
        String strB = b();
        try {
            c.b(aVar.r);
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.c = SecurityGuardManager.getInstance(this.a.e);
            if (c3.d(aVar.h)) {
                strF = f(aVar.i, this.a != null ? null : "");
            } else {
                strF = aVar.h;
            }
            n(strF, this.a != null ? null : "");
            e.h(new a(this.a.e, strB));
            m(aVar);
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.InnerSignImpl", null, strB + " [init]ISign init SecurityGuard succeed.init time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        } catch (Exception e) {
            TBSdkLog.e("mtopsdk.InnerSignImpl", null, strB + " [init]ISign init SecurityGuard error.", e);
        } catch (SecException e2) {
            int errorCode = e2.getErrorCode();
            c.a("SGManager", String.valueOf(errorCode), "");
            TBSdkLog.e("mtopsdk.InnerSignImpl", null, strB + " [init]ISign init SecurityGuard error.errorCode=" + errorCode, e2);
        }
    }

    public final void m(tx1.a aVar) {
        if (aVar == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            HashMap map = new HashMap();
            map.put("auth_code", this.a != null ? null : "");
            if (this.e == null) {
                IMiddleTierGenericComponent iMiddleTierGenericComponent = (IMiddleTierGenericComponent) SecurityGuardManager.getInstance(aVar.e).getInterface(IMiddleTierGenericComponent.class);
                this.e = iMiddleTierGenericComponent;
                if (iMiddleTierGenericComponent != null && !iMiddleTierGenericComponent.init(map) && TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.d("mtopsdk.InnerSignImpl", null, b() + " [initMiddleTier]init middle tier failed");
                }
            }
            HashMap map2 = new HashMap();
            map2.put("authCode", this.a != null ? null : "");
            if (this.f == null) {
                IUnifiedSecurityComponent iUnifiedSecurityComponent = (IUnifiedSecurityComponent) SecurityGuardManager.getInstance(aVar.e).getInterface(IUnifiedSecurityComponent.class);
                this.f = iUnifiedSecurityComponent;
                if (iUnifiedSecurityComponent != null) {
                    iUnifiedSecurityComponent.init(map2);
                } else if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.d("mtopsdk.InnerSignImpl", null, b() + " [initMiddleTier]init sign failed");
                }
            }
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append(b());
            sb.append(" [initMiddleTier]init middleTier failed with unknown exception, appKeyIndex=");
            TBSdkLog.e("mtopsdk.InnerSignImpl", null, com.alibaba.fastjson.serializer.b.c(aVar.i, ",authCode=null", sb), e);
        } catch (SecException e2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(b());
            sb2.append(" [initMiddleTier]init middleTier failed with errorCode ");
            sb2.append(e2.getErrorCode());
            sb2.append(",appKeyIndex=");
            TBSdkLog.e("mtopsdk.InnerSignImpl", null, com.alibaba.fastjson.serializer.b.c(aVar.i, ",authCode=null", sb2), e2);
        }
        try {
            HashMap map3 = new HashMap();
            map3.put("key_login_module", Boolean.valueOf(RemoteLogin.getLogin(aVar.b) != null));
            IFCComponent iFCComponent = (IFCComponent) SecurityGuardManager.getInstance(aVar.e).getInterface(IFCComponent.class);
            if (iFCComponent != null) {
                iFCComponent.setUp(aVar.e, map3);
                aVar.y.put("x-bx-version", iFCComponent.getFCPluginVersion());
            }
        } catch (SecException e3) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(b());
            sb3.append(" [initMiddleTier]init ifcComponent failed with errorCode ");
            sb3.append(e3.getErrorCode());
            sb3.append(",appKeyIndex=");
            TBSdkLog.e("mtopsdk.InnerSignImpl", null, com.alibaba.fastjson.serializer.b.c(aVar.i, ",authCode=null", sb3), e3);
        } catch (Exception e4) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(b());
            sb4.append(" [initMiddleTier]init ifcComponent failed with unknown exception, appKeyIndex=");
            TBSdkLog.e("mtopsdk.InnerSignImpl", null, com.alibaba.fastjson.serializer.b.c(aVar.i, ",authCode=null", sb4), e4);
        }
        TBSdkLog.d("mtopsdk.InnerSignImpl", "[initMiddleTier] execute initMiddleTier cost time ", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public final void n(String str, String str2) {
        String strB = b();
        try {
            IUMIDComponent uMIDComp = this.c.getUMIDComp();
            if (uMIDComp != null) {
                int iA = a();
                if (str2 == null) {
                    str2 = "";
                }
                uMIDComp.initUMID(str, iA, str2, new C0069b(strB));
            }
        } catch (SecException e) {
            int errorCode = e.getErrorCode();
            c.a("InitUMID", String.valueOf(errorCode), "");
            TBSdkLog.e("mtopsdk.InnerSignImpl", null, strB + "[initUmidToken]IUMIDComponent initUMID error,errorCode=" + errorCode, e);
        } catch (Exception e2) {
            TBSdkLog.e("mtopsdk.InnerSignImpl", null, strB + "[initUmidToken]IUMIDComponent initUMID error.", e2);
        }
    }
}
