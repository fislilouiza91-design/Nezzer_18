package com.ut.mini.core.sign;

import android.content.Context;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;
import com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent;
import com.taobao.orange.OConstant;
import fh.c;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class SecuritySDK {
    private static final String TAG = "SecuritySDK";
    private String mAppkey;
    private String mAuthcode;
    private Object s_securityGuardManagerObj = null;
    private Object s_secureSignatureCompObj = null;
    private Class s_securityGuardParamContextClz = null;
    private Field s_securityGuardParamContext_appKey = null;
    private Field s_securityGuardParamContext_paramMap = null;
    private Field s_securityGuardParamContext_requestType = null;
    private Method s_signRequestMethod = null;
    private int s_secureIndex = 3;
    private boolean isInitSecurityCheck = false;

    public SecuritySDK(String str, String str2) {
        this.mAppkey = str;
        this.mAuthcode = str2;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    private synchronized void initSecurityCheck() {
        try {
            if (this.isInitSecurityCheck) {
                return;
            }
            try {
                this.s_securityGuardManagerObj = SecurityGuardManager.class.getMethod("getInstance", Context.class).invoke(null, c.E.b);
                this.s_secureSignatureCompObj = SecurityGuardManager.class.getMethod("getSecureSignatureComp", new Class[0]).invoke(this.s_securityGuardManagerObj, new Object[0]);
            } catch (Throwable th) {
                e.m(TAG, new Object[]{"initSecurityCheck", th});
            }
            if (SecurityGuardManager.class != 0) {
                try {
                    this.s_securityGuardParamContextClz = SecurityGuardParamContext.class;
                    this.s_securityGuardParamContext_appKey = SecurityGuardParamContext.class.getDeclaredField(OConstant.KEY_APPKEY);
                    this.s_securityGuardParamContext_paramMap = this.s_securityGuardParamContextClz.getDeclaredField("paramMap");
                    this.s_securityGuardParamContext_requestType = this.s_securityGuardParamContextClz.getDeclaredField("requestType");
                    this.s_signRequestMethod = ISecureSignatureComponent.class.getMethod("signRequest", this.s_securityGuardParamContextClz, String.class);
                } catch (Throwable th2) {
                    e.m(TAG, new Object[]{"initSecurityCheck", th2});
                }
            }
            this.isInitSecurityCheck = true;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public String getSign(String str) {
        Class cls;
        e.f(TAG, new Object[]{"toBeSignedStr", str});
        if (!this.isInitSecurityCheck) {
            initSecurityCheck();
        }
        String str2 = null;
        if (this.mAppkey == null) {
            e.f(TAG, new Object[]{"There is no appkey,please check it!"});
            return null;
        }
        if (str == null) {
            return null;
        }
        Object obj = this.s_securityGuardManagerObj;
        if (obj == null || (cls = this.s_securityGuardParamContextClz) == null || this.s_securityGuardParamContext_appKey == null || this.s_securityGuardParamContext_paramMap == null || this.s_securityGuardParamContext_requestType == null || this.s_signRequestMethod == null || this.s_secureSignatureCompObj == null) {
            e.m(TAG, new Object[]{"UTSecurityThridRequestAuthentication.getSign s_securityGuardManagerObj", obj, "s_securityGuardParamContextClz", this.s_securityGuardParamContextClz, "s_securityGuardParamContext_appKey", this.s_securityGuardParamContext_appKey, "s_securityGuardParamContext_paramMap", this.s_securityGuardParamContext_paramMap, "s_securityGuardParamContext_requestType", this.s_securityGuardParamContext_requestType, "s_signRequestMethod", this.s_signRequestMethod});
        } else {
            try {
                Object objNewInstance = cls.newInstance();
                this.s_securityGuardParamContext_appKey.set(objNewInstance, this.mAppkey);
                ((Map) this.s_securityGuardParamContext_paramMap.get(objNewInstance)).put("INPUT", str);
                this.s_securityGuardParamContext_requestType.set(objNewInstance, Integer.valueOf(this.s_secureIndex));
                str2 = (String) this.s_signRequestMethod.invoke(this.s_secureSignatureCompObj, objNewInstance, this.mAuthcode);
            } catch (Exception e) {
                e.h(TAG, e, new Object[0]);
            }
        }
        e.f(TAG, new Object[]{"lSignedStr", str2});
        return str2;
    }
}
