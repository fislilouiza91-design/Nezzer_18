package com.alibaba.analytics.core.logbuilder;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.analytics.AnalyticsImp;
import com.alibaba.analytics.core.config.l;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.analytics.core.model.LogConstant;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.core.model.UTMCLogFields;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.google.android.play.core.appupdate.h;
import com.taobao.dp.DeviceSecuritySDK;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import ph.k;
import ph.m;
import ph.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    /* JADX WARN: Code duplicated, block: B:237:0x057f  */
    /* JADX WARN: Multi-variable type inference failed */
    public static String a(Map<String, String> map) {
        String str;
        String str2;
        String str3;
        boolean zIs5GHzBandSupported;
        String str4;
        boolean z10;
        boolean z11;
        char c10;
        boolean z12;
        String string;
        String strSubstring;
        String strB;
        String strC;
        Object objInvoke;
        boolean zEqualsIgnoreCase;
        String str5;
        long jCurrentTimeMillis;
        String str6 = null;
        if (map.size() > 0) {
            fh.c cVar = fh.c.E;
            Context applicationContext = cVar.f13359b;
            if (applicationContext == null && AnalyticsImp.getApplication() != null) {
                applicationContext = AnalyticsImp.getApplication().getApplicationContext();
            }
            if (applicationContext != null) {
                h hVarB = ih.a.b(applicationContext);
                if (hVarB != null) {
                    str2 = (String) hVarB.a;
                    str = (String) hVarB.b;
                } else {
                    str = null;
                    str2 = null;
                }
                if (str2 != null && str != null) {
                    LogField logField = LogField.IMEI;
                    if (map.get(logField.toString()) == null) {
                        LogField logField2 = LogField.IMSI;
                        if (map.get(logField2.toString()) == null) {
                            map.put(logField.toString(), str2);
                            map.put(logField2.toString(), str);
                        }
                    }
                }
                if (!m.e(cVar.f13364g)) {
                    map.put(LogField.USERNICK.toString(), cVar.f13364g);
                }
                if (!m.e(cVar.f13365h)) {
                    map.put(LogField.LL_USERNICK.toString(), cVar.f13365h);
                }
                if (!m.e(cVar.f13366i)) {
                    map.put(LogField.USERID.toString(), cVar.f13366i);
                }
                if (!m.e(cVar.f13367j)) {
                    map.put(LogField.LL_USERID.toString(), cVar.f13367j);
                }
                LogField logField3 = LogField.SDKVERSION;
                if (!map.containsKey(logField3.toString())) {
                    String string2 = logField3.toString();
                    qh.a.a().getClass();
                    map.put(string2, "6.5.11.9");
                }
                LogField logField4 = LogField.APPKEY;
                if (!map.containsKey(logField4.toString())) {
                    map.put(logField4.toString(), cVar.f13360c);
                }
                if (!m.e(cVar.c())) {
                    map.put(LogField.CHANNEL.toString(), cVar.c());
                }
                if (!m.e(cVar.b())) {
                    map.put(LogField.APPVERSION.toString(), cVar.b());
                }
                LogField logField5 = LogField.RECORD_TIMESTAMP;
                if (map.containsKey(logField5.toString())) {
                    String str7 = (String) map.get(logField5.toString());
                    String string3 = logField5.toString();
                    StringBuilder sb2 = new StringBuilder(CodeInputView.EMPTY_TEXT);
                    g gVar = g.f8974c;
                    try {
                        jCurrentTimeMillis = Long.parseLong(str7);
                    } catch (Exception e10) {
                        ph.e.f("TimeStampAdjustMgr", e10);
                        jCurrentTimeMillis = 0;
                    }
                    if (jCurrentTimeMillis == 0) {
                        jCurrentTimeMillis = System.currentTimeMillis();
                    }
                    sb2.append(gVar.f8975a + jCurrentTimeMillis);
                    map.put(string3, sb2.toString());
                } else {
                    map.put(logField5.toString(), CodeInputView.EMPTY_TEXT + (System.currentTimeMillis() + g.f8974c.f8975a));
                }
                LogField logField6 = LogField.START_SESSION_TIMESTAMP;
                if (!map.containsKey(logField6.toString())) {
                    map.put(logField6.toString(), CodeInputView.EMPTY_TEXT + e.f8964j.a());
                }
                LogField logField7 = LogField.SDKTYPE;
                if (!map.containsKey(logField7.toString())) {
                    map.put(logField7.toString(), "mini");
                }
                String string4 = LogField.RESERVE5.toString();
                if (d.f8963b) {
                    str3 = d.f8962a + ",oaid=" + fh.c.E.f13378u;
                } else {
                    synchronized (d.class) {
                        if (d.f8963b) {
                            str3 = d.f8962a;
                        } else {
                            try {
                                Class<?> cls = Class.forName("com.huawei.system.BuildEx");
                                zEqualsIgnoreCase = "harmony".equalsIgnoreCase(cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0]).toString());
                            } catch (Throwable unused) {
                                zEqualsIgnoreCase = false;
                            }
                            if (zEqualsIgnoreCase) {
                                try {
                                    Class<?> cls2 = Class.forName("android.os.SystemProperties");
                                    str5 = (String) cls2.getDeclaredMethod("get", String.class).invoke(cls2, "hw_sc.build.platform.version");
                                    if (TextUtils.isEmpty(str5)) {
                                        str5 = CodeInputView.EMPTY_TEXT;
                                    }
                                } catch (Throwable unused2) {
                                }
                                d.f8962a = "hmos=1,hmv=" + str5;
                            } else {
                                d.f8962a = "hmos=0";
                            }
                            d.f8963b = true;
                            str3 = d.f8962a + ",oaid=" + fh.c.E.f13378u;
                        }
                    }
                }
                map.put(string4, str3);
                Map<String, String> mapB = p.b(applicationContext);
                if (mapB != null) {
                    LogField logField8 = LogField.BRAND;
                    HashMap map2 = (HashMap) mapB;
                    map.put(logField8.toString(), map2.get(logField8.toString()));
                    LogField logField9 = LogField.DEVICE_MODEL;
                    map.put(logField9.toString(), map2.get(logField9.toString()));
                    LogField logField10 = LogField.RESOLUTION;
                    map.put(logField10.toString(), map2.get(logField10.toString()));
                    LogField logField11 = LogField.OS;
                    map.put(logField11.toString(), map2.get(logField11.toString()));
                    LogField logField12 = LogField.OSVERSION;
                    map.put(logField12.toString(), map2.get(logField12.toString()));
                    LogField logField13 = LogField.UTDID;
                    map.put(logField13.toString(), map2.get(logField13.toString()));
                    b(LogField.IMEI.toString(), map, mapB);
                    b(LogField.IMSI.toString(), map, mapB);
                    b(LogField.APPVERSION.toString(), map, mapB);
                    b(UTMCLogFields.DEVICE_ID.toString(), map, mapB);
                    b(LogField.LANGUAGE.toString(), map, mapB);
                    b(LogField.ACCESS.toString(), map, mapB);
                    b(LogField.ACCESS_SUBTYPE.toString(), map, mapB);
                    b(LogField.CARRIER.toString(), map, mapB);
                    if (map.containsKey(UTMCLogFields.ALIYUN_PLATFORM_FLAG.toString())) {
                        map.put(logField11.toString(), "y");
                    }
                    String str8 = (String) map.get(LogField.RESERVES.toString());
                    StringBuilder sb3 = !m.e(str8) ? new StringBuilder(str8) : new StringBuilder(100);
                    if (kh.e.f14459c) {
                        zIs5GHzBandSupported = kh.e.f14460d;
                    } else {
                        try {
                            try {
                                zIs5GHzBandSupported = ((WifiManager) applicationContext.getApplicationContext().getSystemService("wifi")).is5GHzBandSupported();
                                kh.e.f14460d = zIs5GHzBandSupported;
                            } catch (Throwable unused3) {
                                zIs5GHzBandSupported = kh.e.f14460d;
                            }
                            kh.e.f14459c = true;
                        } catch (Throwable th2) {
                            kh.e.f14459c = true;
                            throw th2;
                        }
                    }
                    if (zIs5GHzBandSupported) {
                        if (sb3.length() > 0) {
                            sb3.append(",_spt5g=1");
                        } else {
                            sb3.append("_spt5g=1");
                        }
                    } else if (sb3.length() > 0) {
                        sb3.append(",_spt5g=0");
                    } else {
                        sb3.append("_spt5g=0");
                    }
                    GoogleAdvertisingIdClient.a aVar = GoogleAdvertisingIdClient.f8953a;
                    if (aVar != null) {
                        if (!aVar.f8956b) {
                            if (sb3.length() > 0) {
                                sb3.append(",_glat=0");
                            } else {
                                sb3.append("_glat=0");
                            }
                            String str9 = aVar.f8955a;
                            if (!TextUtils.isEmpty(str9)) {
                                if (sb3.length() > 0) {
                                    sb3.append(",gps_adid=");
                                    sb3.append(str9);
                                } else {
                                    sb3.append("gps_adid=");
                                    sb3.append(str9);
                                }
                            }
                        } else if (sb3.length() > 0) {
                            sb3.append(",_glat=1");
                        } else {
                            sb3.append("_glat=1");
                        }
                    }
                    UTMCLogFields uTMCLogFields = UTMCLogFields.DEVICE_ID;
                    String str10 = (String) map.get(uTMCLogFields.toString());
                    if (str10 != null) {
                        if (sb3.length() > 0) {
                            sb3.append(",_did=");
                            sb3.append(str10);
                        } else {
                            sb3.append("_did=");
                            sb3.append(str10);
                        }
                        map.remove(uTMCLogFields.toString());
                    }
                    try {
                        Object[] objArr = {applicationContext};
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            Method declaredMethod = DeviceSecuritySDK.class.getDeclaredMethod("getInstance", Context.class);
                                            declaredMethod.setAccessible(true);
                                            objInvoke = declaredMethod.invoke(null, objArr);
                                        } catch (Throwable th3) {
                                            th3.printStackTrace();
                                            objInvoke = null;
                                        }
                                    } catch (SecurityException e11) {
                                        e11.printStackTrace();
                                        objInvoke = null;
                                    }
                                } catch (InvocationTargetException e12) {
                                    e12.printStackTrace();
                                    objInvoke = null;
                                }
                            } catch (IllegalAccessException e13) {
                                e13.printStackTrace();
                                objInvoke = null;
                            }
                        } catch (IllegalArgumentException e14) {
                            e14.printStackTrace();
                            objInvoke = null;
                        } catch (NoSuchMethodException e15) {
                            e15.printStackTrace();
                            objInvoke = null;
                        }
                        if (objInvoke != null) {
                            Object objA = k.a(objInvoke, "getSecurityToken");
                            if (objA != null) {
                            }
                            str4 = (String) objA;
                        } else {
                            str4 = null;
                        }
                    } catch (Exception unused4) {
                    }
                    if (str4 != null) {
                        LogField logField14 = LogField.UTDID;
                        if (map.containsKey(logField14.toString()) && str4.equals(map.get(logField14.toString()))) {
                            str4 = "utdid";
                        }
                        if (sb3.length() > 0) {
                            sb3.append(",_umid=");
                            sb3.append(str4);
                        } else {
                            sb3.append("_umid=");
                            sb3.append(str4);
                        }
                    }
                    fh.c cVar2 = fh.c.E;
                    if (cVar2.B) {
                        z10 = cVar2.A;
                    } else {
                        Context context = cVar2.f13359b;
                        if (context == null) {
                            z10 = false;
                        } else {
                            if ("1".equalsIgnoreCase(ph.a.c(context, "package_type"))) {
                                cVar2.A = true;
                                cVar2.B = true;
                            }
                            z10 = cVar2.A;
                        }
                    }
                    if (z10) {
                        if (cVar2.D) {
                            strC = cVar2.C;
                        } else {
                            Context context2 = cVar2.f13359b;
                            if (context2 == null) {
                                strC = null;
                            } else {
                                strC = ph.a.c(context2, "build_id");
                                cVar2.C = strC;
                                cVar2.D = true;
                            }
                        }
                        if (!TextUtils.isEmpty(strC)) {
                            if (sb3.length() > 0) {
                                sb3.append(",_buildid=");
                                sb3.append(strC);
                            } else {
                                sb3.append("_buildid=");
                                sb3.append(strC);
                            }
                        }
                    }
                    if (sb3.length() > 0) {
                        sb3.append(",_timeAdjust=");
                        sb3.append(g.f8974c.f8976b ? "1" : SplashScreen.track.spmD);
                    } else {
                        sb3.append("_timeAdjust=");
                        sb3.append(g.f8974c.f8976b ? "1" : SplashScreen.track.spmD);
                    }
                    String str11 = (String) map.get(LogField.APPKEY.toString());
                    String str12 = cVar2.f13360c;
                    if (!TextUtils.isEmpty(str11) && !TextUtils.isEmpty(str12) && !str12.equalsIgnoreCase(str11)) {
                        if (sb3.length() > 0) {
                            sb3.append(",_mak=");
                            sb3.append(str12);
                        } else {
                            sb3.append("_mak=");
                            sb3.append(str12);
                        }
                    }
                    Context context3 = cVar2.f13359b;
                    if (p.f15339c) {
                        z11 = p.f15338b;
                    } else if (context3 == null) {
                        z11 = false;
                    } else {
                        try {
                            if (((TelephonyManager) context3.getSystemService("phone")).getPhoneType() == 0) {
                                z11 = true;
                            } else {
                                try {
                                    if ((context3.getResources().getConfiguration().screenLayout & 15) >= 3) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                } catch (Throwable unused5) {
                                }
                            }
                        } catch (Throwable unused6) {
                        }
                        p.f15338b = z11;
                        p.f15339c = true;
                    }
                    String str13 = z11 ? "1" : SplashScreen.track.spmD;
                    if (sb3.length() > 0) {
                        sb3.append(",_pad=");
                        sb3.append(str13);
                    } else {
                        sb3.append("_pad=");
                        sb3.append(str13);
                    }
                    Map<String, String> mapB2 = ph.a.b(applicationContext);
                    String str14 = mapB2 != null ? (String) ((HashMap) mapB2).get("preLoad_Channel2") : null;
                    ph.e.f("LogAssemble", "channel2", str14);
                    if (!TextUtils.isEmpty(str14)) {
                        if (sb3.length() > 0) {
                            sb3.append(",_channel2=");
                            sb3.append(str14);
                        } else {
                            sb3.append("_channel2=");
                            sb3.append(str14);
                        }
                    }
                    fh.c cVar3 = fh.c.E;
                    String str15 = cVar3.f13358a;
                    if (!m.e(str15)) {
                        if (sb3.length() > 0) {
                            sb3.append(",_openid=");
                            sb3.append(str15);
                        } else {
                            sb3.append("_openid=");
                            sb3.append(str15);
                        }
                    }
                    String str16 = (String) map.get(LogConstant.UTPVID_T);
                    if (!TextUtils.isEmpty(str16)) {
                        if (sb3.length() > 0) {
                            sb3.append(",_t=");
                            sb3.append(str16);
                        } else {
                            sb3.append("_t=");
                            sb3.append(str16);
                        }
                        map.remove(LogConstant.UTPVID_T);
                    }
                    String str17 = cVar3.f13368k;
                    if (!TextUtils.isEmpty(str17)) {
                        if (sb3.length() > 0) {
                            sb3.append(",_ut_site=");
                            sb3.append(str17);
                        } else {
                            sb3.append("_ut_site=");
                            sb3.append(str17);
                        }
                    }
                    String str18 = cVar3.f13369l;
                    if (!TextUtils.isEmpty(str18)) {
                        if (sb3.length() > 0) {
                            sb3.append(",_ut_lsite=");
                            sb3.append(str18);
                        } else {
                            sb3.append("_ut_lsite=");
                            sb3.append(str18);
                        }
                    }
                    Map<String, String> mapF = cVar3.f();
                    if (mapF == null || mapF.size() <= 0) {
                        c10 = 2;
                    } else {
                        StringBuffer stringBuffer = new StringBuffer();
                        boolean z13 = true;
                        for (String str19 : mapF.keySet()) {
                            String strB2 = m.b(mapF.get(str19));
                            String strB3 = m.b(str19);
                            if (strB2 != null && strB3 != null) {
                                if (z13) {
                                    try {
                                        stringBuffer.append(URLEncoder.encode(strB3, "UTF-8") + "=" + URLEncoder.encode(strB2, "UTF-8"));
                                        z13 = false;
                                    } catch (UnsupportedEncodingException e16) {
                                        e16.printStackTrace();
                                    }
                                } else {
                                    try {
                                        stringBuffer.append(",");
                                        stringBuffer.append(URLEncoder.encode(strB3, "UTF-8") + "=" + URLEncoder.encode(strB2, "UTF-8"));
                                    } catch (UnsupportedEncodingException e17) {
                                        e17.printStackTrace();
                                    }
                                }
                            }
                        }
                        c10 = 2;
                        String string5 = stringBuffer.toString();
                        if (!m.e(string5)) {
                            if (sb3.length() > 0) {
                                sb3.append(",");
                                sb3.append(string5);
                            } else {
                                sb3.append(string5);
                            }
                        }
                    }
                    map.put(LogField.RESERVES.toString(), sb3.toString());
                    try {
                        List<String> listB = l.c().b((String) map.get(LogField.EVENTID.toString()));
                        if (listB != null) {
                            Iterator<String> it = listB.iterator();
                            while (it.hasNext()) {
                                map.remove(it.next());
                            }
                        }
                    } catch (Exception unused7) {
                    }
                    Pattern pattern = a.f8959a;
                    HashMap map3 = new HashMap();
                    Iterator it2 = map.keySet().iterator();
                    if (it2 != null) {
                        while (it2.hasNext()) {
                            try {
                                String str20 = (String) it2.next();
                                if (str20 != null) {
                                    String strReplaceAll = (String) map.get(str20);
                                    if (strReplaceAll != null && !CodeInputView.EMPTY_TEXT.equals(strReplaceAll)) {
                                        strReplaceAll = a.f8959a.matcher(strReplaceAll).replaceAll(CodeInputView.EMPTY_TEXT);
                                    }
                                    map3.put(str20, strReplaceAll);
                                }
                            } catch (Throwable th4) {
                                ph.e.h("[_checkMapFields]", th4, new Object[0]);
                            }
                        }
                    }
                    boolean z14 = e(LogField.ARG3.toString(), map3) || (e(LogField.ARG2.toString(), map3) || e(LogField.ARG1.toString(), map3));
                    StringBuffer stringBuffer2 = new StringBuffer();
                    for (LogField logField15 : LogField.values()) {
                        if (logField15 == LogField.ARGS) {
                            break;
                        }
                        if (map3.containsKey(logField15.toString())) {
                            strB = m.b(map3.get(logField15.toString()));
                            map3.remove(logField15.toString());
                        } else {
                            strB = null;
                        }
                        if (m.e(strB)) {
                            strB = "-";
                        }
                        stringBuffer2.append(strB);
                        stringBuffer2.append("||");
                    }
                    StringBuffer stringBuffer3 = new StringBuffer();
                    if (map3.containsKey("__UT_GLOBAL_ARGS__")) {
                        stringBuffer3.append((String) map3.remove("__UT_GLOBAL_ARGS__"));
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    String str21 = (String) map3.remove("__UT_TMP_ARGS__");
                    LogField logField16 = LogField.ARGS;
                    if (map3.containsKey(logField16.toString())) {
                        String strB4 = m.b(map3.get(logField16.toString()));
                        if (z12) {
                            if (m.e(strB4)) {
                                strB4 = "-";
                            }
                            stringBuffer3.append(strB4);
                        } else {
                            stringBuffer3.append(",");
                            if (m.e(strB4)) {
                                strB4 = "-";
                            }
                            stringBuffer3.append(strB4);
                        }
                        map3.remove(logField16.toString());
                        z12 = false;
                    }
                    for (String str22 : map3.keySet()) {
                        String strB5 = map3.containsKey(str22) ? m.b(map3.get(str22)) : str6;
                        String str23 = str6;
                        if (z12) {
                            if ("StackTrace".equals(str22)) {
                                stringBuffer3.append("StackTrace=====>");
                                stringBuffer3.append(strB5);
                            } else {
                                if (m.e(str22)) {
                                    str22 = "-";
                                }
                                stringBuffer3.append(str22);
                                stringBuffer3.append("=");
                                stringBuffer3.append(strB5);
                            }
                            z12 = false;
                        } else if ("StackTrace".equals(str22)) {
                            stringBuffer3.append(",StackTrace=====>");
                            stringBuffer3.append(strB5);
                        } else {
                            stringBuffer3.append(",");
                            if (m.e(str22)) {
                                str22 = "-";
                            }
                            stringBuffer3.append(str22);
                            stringBuffer3.append("=");
                            stringBuffer3.append(strB5);
                        }
                        str6 = str23;
                    }
                    if (!m.e(str21)) {
                        if (z12) {
                            stringBuffer3.append("_ut_tmp=1,");
                            stringBuffer3.append(str21);
                        } else {
                            stringBuffer3.append(",_ut_tmp=1,");
                            stringBuffer3.append(str21);
                        }
                    }
                    int length = stringBuffer3.length();
                    if (length < 1) {
                        string = "-";
                    } else if (length > 40960) {
                        String str24 = (String) map.get(LogField.EVENTID.toString());
                        if (!"65501".equalsIgnoreCase(str24) && !"65502".equalsIgnoreCase(str24) && !"65503".equalsIgnoreCase(str24)) {
                            if (!"19998".equalsIgnoreCase(str24)) {
                                String string6 = LogField.ARGS.toString();
                                Integer numValueOf = Integer.valueOf(length);
                                Object[] objArr2 = new Object[4];
                                objArr2[0] = "truncLog field";
                                objArr2[1] = string6;
                                objArr2[c10] = "length";
                                objArr2[3] = numValueOf;
                                ph.e.i("LogAssemble", objArr2);
                                strSubstring = stringBuffer3.substring(0, 40960);
                            } else if (length > 245760) {
                                String string7 = LogField.ARGS.toString();
                                Integer numValueOf2 = Integer.valueOf(length);
                                Object[] objArr3 = new Object[4];
                                objArr3[0] = "truncLog field";
                                objArr3[1] = string7;
                                objArr3[c10] = "length";
                                objArr3[3] = numValueOf2;
                                ph.e.i("LogAssemble", objArr3);
                                strSubstring = stringBuffer3.substring(0, 245760);
                            } else {
                                string = stringBuffer3.toString();
                            }
                            string = strSubstring;
                            z14 = true;
                        } else if (length > 409600) {
                            String string8 = LogField.ARGS.toString();
                            Integer numValueOf3 = Integer.valueOf(length);
                            Object[] objArr4 = new Object[4];
                            objArr4[0] = "truncLog field";
                            objArr4[1] = string8;
                            objArr4[c10] = "length";
                            objArr4[3] = numValueOf3;
                            ph.e.i("LogAssemble", objArr4);
                            strSubstring = stringBuffer3.substring(0, 409600);
                            string = strSubstring;
                            z14 = true;
                        } else {
                            string = stringBuffer3.toString();
                        }
                    } else {
                        string = stringBuffer3.toString();
                    }
                    stringBuffer2.append(string);
                    String string9 = stringBuffer2.toString();
                    if (z14) {
                        if (com.alibaba.analytics.core.config.p.c().e(19999, "TRUNC_LOG")) {
                            HashMap mapC = c(string9);
                            if (mapC != null) {
                                String str25 = (String) mapC.get(LogField.PAGE.toString());
                                String str26 = (String) mapC.get(LogField.EVENTID.toString());
                                String str27 = (String) mapC.get(LogField.ARG1.toString());
                                String str28 = (String) mapC.get(LogField.ARG2.toString());
                                String str29 = (String) mapC.get(LogField.ARG3.toString());
                                String str30 = (String) mapC.get(LogField.ARGS.toString());
                                String str31 = (String) mapC.get(LogField.RESERVE3.toString());
                                HashMap mapA = android.taobao.windvane.jsbridge.c.a("PN", str25, "EID", str26);
                                mapA.put("A1", d(str27));
                                mapA.put("A2", d(str28));
                                mapA.put("A3", d(str29));
                                mapA.put("AS", d(str30));
                                mapA.put("R3", str31);
                                nh.b.f14890f.b(new Log("UT_ANALYTICS", "19999", "TRUNC_LOG", CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, ph.g.c(mapA)));
                            }
                        } else {
                            ph.e.f("sendTruncLogEvent", "TRUNC_LOG is discarded!");
                        }
                    }
                    return string9;
                }
            }
        }
        return null;
    }

    public static void b(String str, Map<String, String> map, Map<String, String> map2) {
        if (map.containsKey(str) || map2.get(str) == null) {
            return;
        }
        map.put(str, map2.get(str));
    }

    public static HashMap c(String str) {
        if (m.e(str)) {
            return null;
        }
        HashMap map = new HashMap();
        String[] strArr = new String[34];
        int i10 = 0;
        for (int i11 = 0; i11 < 33; i11++) {
            int iIndexOf = str.indexOf("||", i10);
            if (iIndexOf == -1) {
                strArr[i11] = str.substring(i10);
                break;
            }
            strArr[i11] = str.substring(i10, iIndexOf);
            i10 = iIndexOf + 2;
        }
        strArr[33] = str.substring(i10);
        int i12 = 0;
        for (LogField logField : LogField.values()) {
            if (i12 < 34 && strArr[i12] != null) {
                map.put(logField.toString(), strArr[i12]);
            }
            i12++;
        }
        return map;
    }

    public static String d(String str) {
        return (TextUtils.isEmpty(str) || str.length() <= 1024) ? str : str.substring(0, 1024);
    }

    public static boolean e(String str, HashMap map) {
        String str2 = (String) map.get(str);
        if (TextUtils.isEmpty(str2) || str2.length() <= 40960) {
            return false;
        }
        ph.e.i("LogAssemble truncLog", "field", str, "length", Integer.valueOf(str2.length()));
        map.put(str, str2.substring(0, 40960));
        return true;
    }
}
