package com.taobao.securityjni;

import android.content.ContextWrapper;
import android.taobao.windvane.jsbridge.c;
import androidx.appcompat.widget.k;
import com.taobao.securityjni.tools.DataContext;
import com.taobao.wireless.security.sdk.SecurityGuardManager;
import com.taobao.wireless.security.sdk.SecurityGuardParamContext;
import com.taobao.wireless.security.sdk.indiekit.IIndieKitComponent;
import com.taobao.wireless.security.sdk.indiekit.IndieKitDefine;
import com.taobao.wireless.security.sdk.securesignature.ISecureSignatureComponent;
import com.taobao.wireless.security.sdk.securesignature.SecureSignatureDefine;
import com.uc.crashsdk.export.LogType;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Deprecated
public class SecretUtil {
    public static final String M_API = "API";
    public static final String M_DATA = "DATA";
    public static final String M_DEV = "DEV";
    public static final String M_ECODE = "ECODE";
    public static final String M_IMEI = "IMEI";
    public static final String M_IMSI = "IMSI";
    public static final String M_SSO = "SSO";
    public static final String M_TIME = "TIME";
    public static final String M_V = "V";
    private IIndieKitComponent indieKitProxy;
    private SecurityGuardManager manager;
    private ISecureSignatureComponent signProxy;

    public SecretUtil(ContextWrapper contextWrapper) {
        SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(contextWrapper);
        this.manager = securityGuardManager;
        if (securityGuardManager != null) {
            this.signProxy = securityGuardManager.getSecureSignatureComp();
            this.indieKitProxy = this.manager.getIndieKitComp();
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0046  */
    public String getExternalSign(LinkedHashMap<String, String> linkedHashMap, DataContext dataContext) {
        int i12;
        if (this.signProxy != null && linkedHashMap != null && !linkedHashMap.isEmpty() && dataContext != null) {
            int i13 = dataContext.category;
            if (i13 != 0) {
                if (i13 != 1) {
                    if (i13 != 2) {
                        if (i13 != 3) {
                            if (i13 == 4 && dataContext.type == 0) {
                                i12 = 14;
                            } else {
                                i12 = -1;
                            }
                        } else if (dataContext.type == 0) {
                            i12 = 8;
                        } else {
                            i12 = -1;
                        }
                    } else if (dataContext.type == 0) {
                        i12 = 12;
                    } else {
                        i12 = -1;
                    }
                } else if (dataContext.type == 0) {
                    i12 = 11;
                } else {
                    i12 = -1;
                }
            } else if (dataContext.type == 0) {
                i12 = 10;
            } else {
                i12 = -1;
            }
            if (i12 != -1) {
                StringBuilder sb2 = new StringBuilder(LogType.UNEXP_OTHER);
                for (String str : linkedHashMap.keySet()) {
                    if (str != null) {
                        String str2 = linkedHashMap.get(str);
                        if (str2 != null) {
                            sb2.append(str);
                            sb2.append('=');
                            sb2.append(str2);
                        } else {
                            sb2.append(str);
                        }
                        sb2.append('&');
                    }
                }
                if (sb2.length() >= 1) {
                    HashMap map = new HashMap();
                    map.put("INPUT", sb2.substring(0, sb2.length() - 1));
                    SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
                    securityGuardParamContext.paramMap = map;
                    securityGuardParamContext.requestType = i12;
                    byte[] bArr = dataContext.extData;
                    if (bArr == null) {
                        int i14 = dataContext.index;
                        dataContext.index = i14 >= 0 ? i14 : 0;
                        String appKeyByIndex = this.manager.getStaticDataStoreComp().getAppKeyByIndex(dataContext.index);
                        if (appKeyByIndex != null && !"".equals(appKeyByIndex)) {
                            securityGuardParamContext.appKey = appKeyByIndex;
                        }
                    } else {
                        if (bArr.length == 0) {
                            return null;
                        }
                        securityGuardParamContext.appKey = new String(bArr);
                    }
                    return this.signProxy.signRequest(securityGuardParamContext);
                }
            }
        }
        return null;
    }

    public String getLaiwangSign(String str, String str2, DataContext dataContext) {
        if (this.signProxy != null && dataContext != null) {
            HashMap mapA = c.a("INPUT", str, SecureSignatureDefine.SG_KEY_SIGN_KEY, str2);
            SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
            securityGuardParamContext.paramMap = mapA;
            securityGuardParamContext.requestType = 7;
            byte[] bArr = dataContext.extData;
            if (bArr == null) {
                int i12 = dataContext.index;
                if (i12 < 0) {
                    i12 = 0;
                }
                dataContext.index = i12;
                String appKeyByIndex = this.manager.getStaticDataStoreComp().getAppKeyByIndex(dataContext.index);
                if (appKeyByIndex != null && !"".equals(appKeyByIndex)) {
                    securityGuardParamContext.appKey = appKeyByIndex;
                }
            } else {
                if (bArr.length == 0) {
                    return null;
                }
                securityGuardParamContext.appKey = new String(bArr);
            }
            return this.signProxy.signRequest(securityGuardParamContext);
        }
        return null;
    }

    public String getLoginTopToken(String str, String str2) {
        return getLoginTopToken(str, str2, new DataContext(0, null));
    }

    public String getMtopSign(HashMap<String, String> map, DataContext dataContext) {
        if (this.signProxy != null && map != null && dataContext != null) {
            SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
            securityGuardParamContext.paramMap = map;
            securityGuardParamContext.requestType = 3;
            byte[] bArr = dataContext.extData;
            if (bArr == null) {
                int i12 = dataContext.index;
                if (i12 < 0) {
                    i12 = 0;
                }
                dataContext.index = i12;
                String appKeyByIndex = this.manager.getStaticDataStoreComp().getAppKeyByIndex(dataContext.index);
                if (appKeyByIndex != null && !"".equals(appKeyByIndex)) {
                    securityGuardParamContext.appKey = appKeyByIndex;
                }
            } else {
                if (bArr.length == 0) {
                    return null;
                }
                securityGuardParamContext.appKey = new String(bArr);
            }
            return this.signProxy.signRequest(securityGuardParamContext);
        }
        return null;
    }

    public String getMtopV4RespSign(String str, DataContext dataContext) {
        if (this.signProxy != null && dataContext != null) {
            HashMap mapB = k.b("INPUT", str);
            SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
            securityGuardParamContext.paramMap = mapB;
            securityGuardParamContext.requestType = 5;
            byte[] bArr = dataContext.extData;
            if (bArr == null) {
                int i12 = dataContext.index;
                if (i12 < 0) {
                    i12 = 0;
                }
                dataContext.index = i12;
                String appKeyByIndex = this.manager.getStaticDataStoreComp().getAppKeyByIndex(dataContext.index);
                if (appKeyByIndex != null && !"".equals(appKeyByIndex)) {
                    securityGuardParamContext.appKey = appKeyByIndex;
                }
            } else {
                if (bArr.length == 0) {
                    return null;
                }
                securityGuardParamContext.appKey = new String(bArr);
            }
            return this.signProxy.signRequest(securityGuardParamContext);
        }
        return null;
    }

    public String getMtopV4Sign(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, DataContext dataContext) {
        if (this.signProxy != null && dataContext != null) {
            HashMap mapA = c.a("ECODE", str, "DATA", str2);
            mapA.put("TIME", str3);
            mapA.put("API", str4);
            mapA.put("V", str5);
            mapA.put(SecureSignatureDefine.SG_KEY_SIGN_SID, str6);
            mapA.put(SecureSignatureDefine.SG_KEY_SIGN_TTID, str7);
            mapA.put(SecureSignatureDefine.SG_KEY_SIGN_DEVICDEID, str8);
            mapA.put(SecureSignatureDefine.SG_KEY_SIGN_LAT, str9);
            mapA.put(SecureSignatureDefine.SG_KEY_SIGN_LNG, str10);
            SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
            securityGuardParamContext.paramMap = mapA;
            securityGuardParamContext.requestType = 4;
            byte[] bArr = dataContext.extData;
            if (bArr == null) {
                int i12 = dataContext.index;
                if (i12 < 0) {
                    i12 = 0;
                }
                dataContext.index = i12;
                String appKeyByIndex = this.manager.getStaticDataStoreComp().getAppKeyByIndex(dataContext.index);
                if (appKeyByIndex != null && !"".equals(appKeyByIndex)) {
                    securityGuardParamContext.appKey = appKeyByIndex;
                }
            } else {
                if (bArr.length == 0) {
                    return null;
                }
                securityGuardParamContext.appKey = new String(bArr);
            }
            return this.signProxy.signRequest(securityGuardParamContext);
        }
        return null;
    }

    public String getQianNiuSign(byte[] bArr, byte[] bArr2) {
        if (this.signProxy == null || bArr == null || bArr2 == null) {
            return null;
        }
        HashMap map = new HashMap();
        String str = new String(bArr);
        String str2 = new String(bArr2);
        map.put(SecureSignatureDefine.SG_KEY_SIGN_STR1, str);
        map.put(SecureSignatureDefine.SG_KEY_SIGN_STR2, str2);
        SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
        securityGuardParamContext.paramMap = map;
        securityGuardParamContext.requestType = 9;
        return this.signProxy.signRequest(securityGuardParamContext);
    }

    public String getSign(String str, String str2, String str3, String str4, String str5, String str6) {
        return getSign(str, str2, str3, str4, str5, null, str6);
    }

    public String getTopSign(TreeMap<String, String> treeMap) {
        return getTopSign(treeMap, new DataContext(0, null));
    }

    public String indieKitRequest(SecurityGuardParamContext securityGuardParamContext) {
        IIndieKitComponent iIndieKitComponent = this.indieKitProxy;
        if (iIndieKitComponent == null) {
            return null;
        }
        return iIndieKitComponent.indieKitRequest(securityGuardParamContext);
    }

    public int reportSusText(String str, String str2) {
        throw new UnsupportedOperationException();
    }

    public String signRequest(SecurityGuardParamContext securityGuardParamContext) {
        ISecureSignatureComponent iSecureSignatureComponent = this.signProxy;
        if (iSecureSignatureComponent == null) {
            return null;
        }
        return iSecureSignatureComponent.signRequest(securityGuardParamContext);
    }

    public int validateFileSignature(String str, String str2, String str3) {
        return -1;
    }

    public String getSign(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        if (str == null || str2 == null || str3 == null || str4 == null || str7 == null) {
            return null;
        }
        HashMap<String, String> mapA = c.a("API", str, "V", str2);
        mapA.put("IMEI", str3);
        mapA.put("IMSI", str4);
        if (str5 != null) {
            mapA.put("DATA", str5);
        }
        if (str6 != null) {
            mapA.put("ECODE", str6);
        }
        mapA.put("TIME", str7);
        return getSign(mapA, new DataContext(0, null));
    }

    public String getLoginTopToken(String str, String str2, DataContext dataContext) {
        if (this.indieKitProxy != null && str != null && str2 != null && dataContext != null) {
            HashMap mapA = c.a(IndieKitDefine.SG_KEY_INDIE_KIT_USERNAME, str, "timestamp", str2);
            SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
            securityGuardParamContext.paramMap = mapA;
            securityGuardParamContext.requestType = 0;
            byte[] bArr = dataContext.extData;
            if (bArr != null) {
                if (bArr.length == 0) {
                    return null;
                }
                securityGuardParamContext.appKey = new String(bArr);
            } else {
                int i12 = dataContext.index;
                dataContext.index = i12 >= 0 ? i12 : 0;
                String appKeyByIndex = this.manager.getStaticDataStoreComp().getAppKeyByIndex(dataContext.index);
                if (appKeyByIndex != null && !"".equals(appKeyByIndex)) {
                    securityGuardParamContext.appKey = appKeyByIndex;
                }
            }
            return this.indieKitProxy.indieKitRequest(securityGuardParamContext);
        }
        return null;
    }

    public String getTopSign(TreeMap<String, String> treeMap, DataContext dataContext) {
        if (this.signProxy != null && treeMap != null && !treeMap.isEmpty()) {
            StringBuilder sb2 = new StringBuilder(512);
            for (String str : treeMap.keySet()) {
                String str2 = treeMap.get(str);
                if (str2 != null) {
                    sb2.append(str);
                    sb2.append(str2);
                } else {
                    sb2.append(str);
                }
            }
            HashMap map = new HashMap();
            map.put("INPUT", sb2.toString());
            SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
            securityGuardParamContext.paramMap = map;
            securityGuardParamContext.requestType = 2;
            byte[] bArr = dataContext.extData;
            if (bArr != null) {
                if (bArr.length == 0) {
                    return null;
                }
                securityGuardParamContext.appKey = new String(bArr);
            } else {
                int i12 = dataContext.index;
                if (i12 < 0) {
                    i12 = 0;
                }
                dataContext.index = i12;
                String appKeyByIndex = this.manager.getStaticDataStoreComp().getAppKeyByIndex(dataContext.index);
                if (appKeyByIndex != null && !"".equals(appKeyByIndex)) {
                    securityGuardParamContext.appKey = appKeyByIndex;
                }
            }
            return this.signProxy.signRequest(securityGuardParamContext);
        }
        return null;
    }

    public String getSign(HashMap<String, String> map, DataContext dataContext) {
        return getMtopSign(map, dataContext);
    }
}
