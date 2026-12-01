package m3;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import anet.channel.g;
import anet.channel.statist.AmdcAesStatistic;
import anet.channel.util.ALog;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;
import com.alibaba.wireless.security.open.dynamicdataencrypt.IDynamicDataEncryptComponent;
import com.alibaba.wireless.security.open.dynamicdatastore.IDynamicDataStoreComponent;
import com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent;
import com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f14633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f14634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f14635d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static SharedPreferences f14636e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f14637a;

    static {
        try {
            f14633b = true;
            HashMap map = new HashMap();
            f14634c = map;
            map.put("HMAC_SHA1", 3);
            map.put("ASE128", 16);
        } catch (Throwable unused) {
            f14633b = false;
        }
    }

    public static void h(long j10, String str, String str2) {
        try {
            AmdcAesStatistic amdcAesStatistic = new AmdcAesStatistic();
            amdcAesStatistic.amdcAesResult = str2;
            amdcAesStatistic.amdcAesTime = j10;
            amdcAesStatistic.amdcAesType = str;
            y2.a.f17057a.commitStat(amdcAesStatistic);
        } catch (Exception unused) {
        }
    }

    public static byte[] i(Context context, String str) {
        IDynamicDataStoreComponent dynamicDataStoreComp;
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(context);
                if (securityGuardManager != null && (dynamicDataStoreComp = securityGuardManager.getDynamicDataStoreComp()) != null) {
                    return dynamicDataStoreComp.getByteArray(str);
                }
            } catch (Throwable th2) {
                ALog.d("awcn.DefaultSecurityGuard", "getBytes", null, th2, new Object[0]);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002d  */
    public static boolean j(Context context, String str, byte[] bArr) {
        byte[] bArrDynamicEncryptByteArray;
        IDynamicDataEncryptComponent dynamicDataEncryptComp;
        if (bArr == null || bArr.length <= 0) {
            bArrDynamicEncryptByteArray = null;
        } else {
            f14635d.put(str, bArr);
            if (context == null || bArr.length == 0) {
                bArrDynamicEncryptByteArray = null;
            } else {
                try {
                    SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(context);
                    if (securityGuardManager == null || (dynamicDataEncryptComp = securityGuardManager.getDynamicDataEncryptComp()) == null) {
                        bArrDynamicEncryptByteArray = null;
                    } else {
                        bArrDynamicEncryptByteArray = dynamicDataEncryptComp.dynamicEncryptByteArray(bArr);
                    }
                } catch (Throwable th2) {
                    ALog.d("awcn.DefaultSecurityGuard", "dynamicEncryptByteArray", null, th2, new Object[0]);
                }
            }
        }
        if (bArrDynamicEncryptByteArray == null || bArrDynamicEncryptByteArray.length == 0) {
            return false;
        }
        try {
            SharedPreferences sharedPreferences = f14636e;
            if (sharedPreferences == null) {
                return true;
            }
            sharedPreferences.edit().putString(str, new String(bArrDynamicEncryptByteArray, "UTF-8")).apply();
            return true;
        } catch (Exception e10) {
            ALog.d("awcn.DefaultSecurityGuard", "putSSLMeta error", null, e10, new Object[0]);
            return true;
        }
    }

    @Override // m3.a
    public final String a(String str, String str2) {
        IStaticDataEncryptComponent staticDataEncryptComp;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(str2)) {
            try {
                SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(g.d());
                if (securityGuardManager != null && (staticDataEncryptComp = securityGuardManager.getStaticDataEncryptComp()) != null) {
                    String strStaticSafeEncrypt = staticDataEncryptComp.staticSafeEncrypt(16, str, str2, CodeInputView.EMPTY_TEXT);
                    h(System.currentTimeMillis() - jCurrentTimeMillis, "AES_ENCRYPT", "encrypt success");
                    return strStaticSafeEncrypt;
                }
            } catch (SecException e10) {
                h(System.currentTimeMillis() - jCurrentTimeMillis, "AES_ENCRYPT", "encrypt fail");
                ALog.d("awcn.DefaultSecurityGuard", "ASEEncryptStr error", null, e10, new Object[0]);
            }
        }
        return null;
    }

    @Override // m3.a
    public final boolean b() {
        return false;
    }

    @Override // m3.a
    public final boolean c(Context context, String str, byte[] bArr) {
        IDynamicDataStoreComponent dynamicDataStoreComp;
        if (anet.channel.b.m1()) {
            return j(context, str, bArr);
        }
        if (context != null && bArr != null && !TextUtils.isEmpty(str)) {
            try {
                SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(context);
                if (securityGuardManager != null && (dynamicDataStoreComp = securityGuardManager.getDynamicDataStoreComp()) != null && dynamicDataStoreComp.putByteArray(str, bArr) != 0) {
                    return true;
                }
            } catch (Throwable th2) {
                ALog.d("awcn.DefaultSecurityGuard", "saveBytes", null, th2, new Object[0]);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    @Override // m3.a
    public final byte[] d(Context context, String str) {
        IDynamicDataEncryptComponent dynamicDataEncryptComp;
        if (!anet.channel.b.m1()) {
            return i(context, str);
        }
        Context contextD = g.d();
        ConcurrentHashMap concurrentHashMap = f14635d;
        byte[] bArrI = (byte[]) concurrentHashMap.get(str);
        if (bArrI == null && contextD != null) {
            try {
                SharedPreferences sharedPreferences = f14636e;
                if (sharedPreferences != null) {
                    String string = sharedPreferences.getString(str, null);
                    byte[] bytes = (string == null || string.length() <= 0) ? null : string.getBytes("UTF-8");
                    if (bytes == null || bytes.length == 0) {
                        bArrI = null;
                        if (bArrI != null && bArrI.length > 0) {
                            concurrentHashMap.put(str, bArrI);
                        }
                    } else {
                        try {
                            SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(contextD);
                            if (securityGuardManager == null || (dynamicDataEncryptComp = securityGuardManager.getDynamicDataEncryptComp()) == null) {
                                bArrI = null;
                            } else {
                                bArrI = dynamicDataEncryptComp.dynamicDecryptByteArray(bytes);
                            }
                        } catch (Throwable th2) {
                            ALog.d("awcn.DefaultSecurityGuard", "dynamicEncryptByteArray", null, th2, new Object[0]);
                        }
                        if (bArrI != null) {
                            concurrentHashMap.put(str, bArrI);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        if ((bArrI == null || bArrI.length == 0) && (bArrI = i(context, str)) != null && bArrI.length > 0) {
            j(context, str, bArrI);
        }
        return bArrI;
    }

    @Override // m3.a
    public final String e(String str, String str2) {
        IStaticDataEncryptComponent staticDataEncryptComp;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(str2)) {
            try {
                SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(g.d());
                if (securityGuardManager != null && (staticDataEncryptComp = securityGuardManager.getStaticDataEncryptComp()) != null) {
                    String strStaticSafeDecrypt = staticDataEncryptComp.staticSafeDecrypt(16, str, str2, CodeInputView.EMPTY_TEXT);
                    h(System.currentTimeMillis() - jCurrentTimeMillis, "AES_DECRYPT", "decrypt success");
                    return strStaticSafeDecrypt;
                }
            } catch (SecException e10) {
                h(System.currentTimeMillis() - jCurrentTimeMillis, "AES_DECRYPT", "decrypt fail");
                ALog.d("awcn.DefaultSecurityGuard", "ASEDecryptStr error", null, e10, new Object[0]);
            }
        }
        return null;
    }

    @Override // m3.a
    public final byte[] f(Context context, byte[] bArr) {
        Integer num;
        IStaticDataEncryptComponent staticDataEncryptComp;
        if (f14633b && context != null && bArr != null && !TextUtils.isEmpty("tnet_pksg_key")) {
            HashMap map = f14634c;
            if (map.containsKey("ASE128") && (num = (Integer) map.get("ASE128")) != null) {
                try {
                    SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(context);
                    if (securityGuardManager != null && (staticDataEncryptComp = securityGuardManager.getStaticDataEncryptComp()) != null) {
                        return staticDataEncryptComp.staticBinarySafeDecryptNoB64(num.intValue(), "tnet_pksg_key", bArr, this.f14637a);
                    }
                } catch (Throwable th2) {
                    ALog.d("awcn.DefaultSecurityGuard", "staticBinarySafeDecryptNoB64", null, th2, new Object[0]);
                }
            }
        }
        return null;
    }

    @Override // m3.a
    public final String g(Context context, String str, String str2) {
        if (f14633b && context != null && !TextUtils.isEmpty(str)) {
            HashMap map = f14634c;
            if (map.containsKey("HMAC_SHA1")) {
                try {
                    ISecureSignatureComponent secureSignatureComp = SecurityGuardManager.getInstance(context).getSecureSignatureComp();
                    if (secureSignatureComp != null) {
                        SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
                        securityGuardParamContext.appKey = str;
                        securityGuardParamContext.paramMap.put("INPUT", str2);
                        securityGuardParamContext.requestType = ((Integer) map.get("HMAC_SHA1")).intValue();
                        return secureSignatureComp.signRequest(securityGuardParamContext, this.f14637a);
                    }
                } catch (Throwable th2) {
                    ALog.d("awcn.DefaultSecurityGuard", "Securityguard sign request failed.", null, th2, new Object[0]);
                }
            }
        }
        return null;
    }
}
