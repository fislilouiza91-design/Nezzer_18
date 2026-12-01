package fl;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.motu.tbrest.rest.RestFieldsScheme;
import com.google.android.play.core.splitinstall.internal.i0;
import com.ta.utdid2.device.UTDevice;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f13408a = System.currentTimeMillis();

    public static String a(String str) {
        if (i0.d(str)) {
            return "-";
        }
        if (str == null || CodeInputView.EMPTY_TEXT.equals(str)) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        for (char c10 : str.toCharArray()) {
            if (c10 != '\n' && c10 != '\r' && c10 != '\t' && c10 != '|') {
                sb2.append(c10);
            }
        }
        return sb2.toString();
    }

    public static String b(HashMap map) {
        boolean z10;
        RestFieldsScheme restFieldsScheme;
        StringBuffer stringBuffer = new StringBuffer();
        RestFieldsScheme[] restFieldsSchemeArrValues = RestFieldsScheme.values();
        int length = restFieldsSchemeArrValues.length;
        int i10 = 0;
        while (true) {
            String strB = null;
            if (i10 >= length || (restFieldsScheme = restFieldsSchemeArrValues[i10]) == RestFieldsScheme.ARGS) {
                break;
            }
            if (map.containsKey(restFieldsScheme.toString())) {
                strB = i0.b(map.get(restFieldsScheme.toString()));
                map.remove(restFieldsScheme.toString());
            }
            stringBuffer.append(a(strB));
            stringBuffer.append("||");
            i10++;
        }
        RestFieldsScheme restFieldsScheme2 = RestFieldsScheme.ARGS;
        if (map.containsKey(restFieldsScheme2.toString())) {
            stringBuffer.append(a(i0.b(map.get(restFieldsScheme2.toString()))));
            map.remove(restFieldsScheme2.toString());
            z10 = false;
        } else {
            z10 = true;
        }
        for (String str : map.keySet()) {
            String strB2 = map.containsKey(str) ? i0.b(map.get(str)) : null;
            if (z10) {
                if ("StackTrace".equals(str)) {
                    stringBuffer.append("StackTrace=====>");
                    stringBuffer.append(strB2);
                } else {
                    stringBuffer.append(a(str));
                    stringBuffer.append("=");
                    stringBuffer.append(strB2);
                }
                z10 = false;
            } else if ("StackTrace".equals(str)) {
                stringBuffer.append(",StackTrace=====>");
                stringBuffer.append(strB2);
            } else {
                stringBuffer.append(",");
                stringBuffer.append(a(str));
                stringBuffer.append("=");
                stringBuffer.append(strB2);
            }
        }
        String string = stringBuffer.toString();
        return (string == null || string.length() <= 0 || !string.endsWith("||")) ? string : string.concat("-");
    }

    public static String c(String str, long j10, String str2, int i10, String str3, String str4, String str5, Map map) {
        String utdid;
        String str6;
        String str7;
        String str8;
        String networkOperatorName;
        String country;
        String strA;
        String language;
        if (i10 != 0) {
            try {
                bl.b bVar = bl.b.f4557m;
                try {
                    utdid = UTDevice.getUtdid(bVar.f4558a);
                } catch (Exception unused) {
                    utdid = null;
                }
                if (utdid != null) {
                    String[] strArrC = hl.c.c(bVar.f4558a);
                    String str9 = strArrC[0];
                    String str10 = (strArrC.length <= 1 || str9 == null || "Wi-Fi".equals(str9)) ? null : strArrC[1];
                    String str11 = CodeInputView.EMPTY_TEXT + (j10 > 0 ? j10 : System.currentTimeMillis());
                    String strA2 = a(str2);
                    String strA3 = a(String.valueOf(i10));
                    String strA4 = a(i0.b(str3));
                    String strA5 = a(i0.b(str4));
                    String str12 = utdid;
                    String strA6 = a(i0.b(str5));
                    String str13 = str10;
                    String strA7 = a(i0.a(map));
                    String strD = hl.c.f13836e;
                    if (strD == null) {
                        strD = hl.c.d();
                        hl.c.f13836e = strD;
                    }
                    String strA8 = a(strD);
                    Context context = bVar.f4558a;
                    String str14 = hl.c.f13835d;
                    if (str14 == null) {
                        if (context != null) {
                            try {
                                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                                if (telephonyManager != null) {
                                    hl.c.f13835d = telephonyManager.getSubscriberId();
                                }
                            } catch (Exception unused2) {
                            }
                        }
                        String str15 = hl.c.f13835d;
                        if (str15 == null || str15.length() <= 0) {
                            hl.c.f13835d = hl.c.d();
                        }
                        str14 = hl.c.f13835d;
                    }
                    String strA9 = a(str14);
                    String strA10 = a(Build.BRAND);
                    a(hl.c.b());
                    a(strA8);
                    String strA11 = a(Build.MODEL);
                    try {
                        DisplayMetrics displayMetrics = bl.b.f4557m.f4558a.getResources().getDisplayMetrics();
                        str7 = strA2;
                        try {
                            int i11 = displayMetrics.widthPixels;
                            int i12 = displayMetrics.heightPixels;
                            if (i11 > i12) {
                                int i13 = i11 ^ i12;
                                i12 ^= i13;
                                i11 = i13 ^ i12;
                            }
                            str6 = str11;
                            try {
                                str8 = i12 + "*" + i11;
                            } catch (Exception unused3) {
                                str8 = "Unknown";
                            }
                        } catch (Exception unused4) {
                            str6 = str11;
                        }
                    } catch (Exception unused5) {
                        str6 = str11;
                        str7 = strA2;
                    }
                    String strA12 = a(str8);
                    Context context2 = bl.b.f4557m.f4558a;
                    try {
                        networkOperatorName = hl.c.f13833b;
                        if (networkOperatorName == null) {
                            networkOperatorName = ((TelephonyManager) context2.getSystemService("phone")).getNetworkOperatorName();
                            hl.c.f13833b = networkOperatorName;
                        }
                    } catch (Exception unused6) {
                        networkOperatorName = null;
                    }
                    String strA13 = a(networkOperatorName);
                    String strA14 = a(str9);
                    String strA15 = a(str13);
                    try {
                        String strA16 = a(str);
                        bl.b bVar2 = bl.b.f4557m;
                        String strA17 = a(bVar2.f4561d);
                        String strA18 = a(bVar2.f4562e);
                        String strA19 = a(bVar2.f4563f);
                        String strA20 = a(bVar2.f4563f);
                        if (TextUtils.isEmpty(bVar2.f4565h)) {
                            try {
                                country = Locale.getDefault().getCountry();
                            } catch (Exception unused7) {
                                country = null;
                            }
                            strA = a(country);
                        } else {
                            strA = bVar2.f4565h;
                        }
                        try {
                            language = Locale.getDefault().getLanguage();
                        } catch (Exception unused8) {
                            language = null;
                        }
                        String strA21 = a(language);
                        bl.b bVar3 = bl.b.f4557m;
                        String str16 = bVar3.f4559b;
                        String str17 = "a";
                        String strA22 = a(Build.VERSION.RELEASE);
                        long j11 = f13408a;
                        String strA23 = a(str12);
                        String strA24 = a("_app_build_id=" + bVar3.f4566i);
                        String strA25 = a("country=" + strA);
                        String strA26 = a("aliab=" + bVar3.f4567j);
                        String strA27 = a("utabtestpage=" + bVar3.f4568k);
                        String strA28 = a("dosa_revision_ab=null");
                        String strB = bVar3.f4569l;
                        if (!TextUtils.isEmpty(strB)) {
                            strB = hl.b.b(strB.getBytes());
                        }
                        String strA29 = a(strA25 + "," + strA24 + "," + strA26 + "," + strA27 + "," + a("utabtest=" + strB) + "," + strA28);
                        i0.d(CodeInputView.EMPTY_TEXT);
                        if (str16 != null && str16.contains("aliyunos")) {
                            str17 = "y";
                        }
                        HashMap map2 = new HashMap();
                        map2.put(RestFieldsScheme.IMEI.toString(), strA8);
                        map2.put(RestFieldsScheme.IMSI.toString(), strA9);
                        map2.put(RestFieldsScheme.BRAND.toString(), strA10);
                        map2.put(RestFieldsScheme.DEVICE_MODEL.toString(), strA11);
                        map2.put(RestFieldsScheme.RESOLUTION.toString(), strA12);
                        map2.put(RestFieldsScheme.CARRIER.toString(), strA13);
                        map2.put(RestFieldsScheme.ACCESS.toString(), strA14);
                        map2.put(RestFieldsScheme.ACCESS_SUBTYPE.toString(), strA15);
                        map2.put(RestFieldsScheme.CHANNEL.toString(), strA18);
                        map2.put(RestFieldsScheme.APPKEY.toString(), strA16);
                        map2.put(RestFieldsScheme.APPVERSION.toString(), strA17);
                        map2.put(RestFieldsScheme.LL_USERNICK.toString(), strA19);
                        map2.put(RestFieldsScheme.USERNICK.toString(), strA20);
                        map2.put(RestFieldsScheme.LL_USERID.toString(), "-");
                        map2.put(RestFieldsScheme.USERID.toString(), "-");
                        map2.put(RestFieldsScheme.LANGUAGE.toString(), strA21);
                        map2.put(RestFieldsScheme.OS.toString(), str17);
                        map2.put(RestFieldsScheme.OSVERSION.toString(), strA22);
                        map2.put(RestFieldsScheme.SDKVERSION.toString(), "1.0");
                        try {
                            map2.put(RestFieldsScheme.START_SESSION_TIMESTAMP.toString(), CodeInputView.EMPTY_TEXT + j11);
                            map2.put(RestFieldsScheme.UTDID.toString(), strA23);
                            map2.put(RestFieldsScheme.SDKTYPE.toString(), "mini");
                            map2.put(RestFieldsScheme.RESERVE2.toString(), strA23);
                            map2.put(RestFieldsScheme.RESERVE3.toString(), "-");
                            map2.put(RestFieldsScheme.RESERVE4.toString(), "-");
                            map2.put(RestFieldsScheme.RESERVE5.toString(), "-");
                            map2.put(RestFieldsScheme.RESERVES.toString(), strA29);
                            map2.put(RestFieldsScheme.RECORD_TIMESTAMP.toString(), str6);
                            map2.put(RestFieldsScheme.PAGE.toString(), str7);
                            map2.put(RestFieldsScheme.EVENTID.toString(), strA3);
                            map2.put(RestFieldsScheme.ARG1.toString(), strA4);
                            map2.put(RestFieldsScheme.ARG2.toString(), strA5);
                            map2.put(RestFieldsScheme.ARG3.toString(), strA6);
                            map2.put(RestFieldsScheme.ARGS.toString(), strA7);
                            return b(map2);
                        } catch (Exception unused9) {
                            return CodeInputView.EMPTY_TEXT;
                        }
                    } catch (Exception unused10) {
                        return CodeInputView.EMPTY_TEXT;
                    }
                }
            } catch (Exception unused11) {
                return CodeInputView.EMPTY_TEXT;
            }
        }
        return null;
    }
}
