package com.aliexpress.component.ahe.dataparser;

import android.os.Build;
import android.text.TextUtils;
import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.middletier.fc.ui.IUIBridge;
import com.alibaba.wireless.security.open.securesignature.SecureSignatureDefine;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.component.performance.DeviceEvaluateManager;
import com.aliexpress.framework.pojo.Env;
import j61.a;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import ph.e;
import pm0.b;
import y51.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserEnvironment.DX_PARSER_ENVIRONMENT)
public class AHEDataParserEnvironment extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_ENVIRONMENT = -7763236228500231488L;

    private String getDayEndTimeStamp() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "28837982")) {
            return (String) iSurgeon.surgeon$dispatch("28837982", new Object[]{this});
        }
        try {
            long jC = b.c();
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date(jC));
            Calendar calendar2 = Calendar.getInstance();
            calendar2.set(1, calendar.get(1));
            calendar2.set(2, calendar.get(2));
            calendar2.set(5, calendar.get(5));
            calendar2.set(11, 23);
            calendar2.set(12, 59);
            calendar2.set(13, 59);
            return calendar2.getTimeInMillis() + InitSecurityBridge.BLANK_STRING;
        } catch (Exception e) {
            e.printStackTrace();
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    private long getMemberSeq() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "15528296")) {
            return ((Long) iSurgeon.surgeon$dispatch("15528296", new Object[]{this})).longValue();
        }
        try {
            return a.b().c().memberSeq;
        } catch (SkyNeedLoginException unused) {
            return 0L;
        }
    }

    private String getPortraitUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1860867685")) {
            return (String) iSurgeon.surgeon$dispatch("-1860867685", new Object[]{this});
        }
        try {
            return a.b().c().portraitUrl;
        } catch (SkyNeedLoginException unused) {
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    private long getTimeMillis() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1186160658")) {
            return ((Long) iSurgeon.surgeon$dispatch("1186160658", new Object[]{this})).longValue();
        }
        if (c.b().a() != null && av0.b.a()) {
            String strN = ib0.a.c().n("Floor_Mock_Time", InitSecurityBridge.BLANK_STRING);
            if (!TextUtils.isEmpty(strN)) {
                try {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", AHEDataParserGetLanguage.getAppLocale());
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone("America/Los_Angeles"));
                    return simpleDateFormat.parse(strN).getTime();
                } catch (ParseException e) {
                    e.i("DXDataParserEnvironment getTimeMillis exception:" + e.toString(), new Object[0]);
                }
            }
        }
        return b.c();
    }

    private TimeZone getTimeZone() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1522183820")) {
            return (TimeZone) iSurgeon.surgeon$dispatch("-1522183820", new Object[]{this});
        }
        Locale locale = new Locale(InitSecurityBridge.BLANK_STRING, tg0.e.q().g());
        String[] availableIDs = TimeZone.getAvailableIDs();
        int length = availableIDs.length;
        for (int i = 0; i < length; i++) {
            str = availableIDs[i];
            if (str.startsWith(locale.getDisplayName())) {
                return TimeZone.getTimeZone(str);
            }
        }
        str = null;
        return TimeZone.getTimeZone(str);
    }

    /* JADX WARN: Code duplicated, block: B:98:0x017d  */
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        byte b = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "805210681")) {
            return iSurgeon.surgeon$dispatch("805210681", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        try {
            if (objArr.length != 1) {
                return null;
            }
            Object obj = objArr[0];
            if (!(obj instanceof String)) {
                return null;
            }
            String str = (String) obj;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            switch (str.hashCode()) {
                case -1560866098:
                    if (!str.equals("deviceLevel")) {
                        b = -1;
                    } else {
                        b = 14;
                    }
                    break;
                case -1559661965:
                    if (!str.equals("deviceModel")) {
                        b = -1;
                    } else {
                        b = 17;
                    }
                    break;
                case -1550605040:
                    if (!str.equals("deviceWidth")) {
                        b = -1;
                    } else {
                        b = 21;
                    }
                    break;
                case -1257110755:
                    if (!str.equals("deviceHeight")) {
                        b = -1;
                    } else {
                        b = 22;
                    }
                    break;
                case -1097462182:
                    if (!str.equals("locale")) {
                        b = -1;
                    } else {
                        b = 3;
                    }
                    break;
                case -794136500:
                    if (!str.equals("appName")) {
                        b = -1;
                    } else {
                        b = 15;
                    }
                    break;
                case -584706162:
                    if (!str.equals("safeAreaInsetBottom")) {
                        b = -1;
                    } else {
                        b = 24;
                    }
                    break;
                case 3314158:
                    if (!str.equals("lang")) {
                        b = -1;
                    }
                    break;
                case 13795144:
                    if (!str.equals("statusBarHeight")) {
                        b = -1;
                    } else {
                        b = 23;
                    }
                    break;
                case 100477152:
                    if (!str.equals("isRTL")) {
                        b = -1;
                    } else {
                        b = 13;
                    }
                    break;
                case 109250890:
                    if (!str.equals("scale")) {
                        b = -1;
                    } else {
                        b = 20;
                    }
                    break;
                case 351136784:
                    if (!str.equals("vercode")) {
                        b = -1;
                    } else {
                        b = 6;
                    }
                    break;
                case 351608024:
                    if (!str.equals("version")) {
                        b = -1;
                    } else {
                        b = 16;
                    }
                    break;
                case 575402001:
                    if (!str.equals("currency")) {
                        b = -1;
                    } else {
                        b = 5;
                    }
                    break;
                case 601235430:
                    if (!str.equals("currentTime")) {
                        b = -1;
                    } else {
                        b = 8;
                    }
                    break;
                case 738950403:
                    if (!str.equals("channel")) {
                        b = -1;
                    } else {
                        b = 18;
                    }
                    break;
                case 957831062:
                    if (!str.equals("country")) {
                        b = -1;
                    } else {
                        b = 4;
                    }
                    break;
                case 1109191185:
                    if (!str.equals("deviceId")) {
                        b = -1;
                    } else {
                        b = 12;
                    }
                    break;
                case 1314919447:
                    if (!str.equals("endOfDayTime")) {
                        b = -1;
                    } else {
                        b = 9;
                    }
                    break;
                case 1342208869:
                    if (!str.equals("memberSeq")) {
                        b = -1;
                    } else {
                        b = 7;
                    }
                    break;
                case 1651648468:
                    if (!str.equals("portraitUrl")) {
                        b = -1;
                    } else {
                        b = 11;
                    }
                    break;
                case 1812004436:
                    if (!str.equals("osVersion")) {
                        b = -1;
                    } else {
                        b = 19;
                    }
                    break;
                case 1840903890:
                    if (!str.equals("safeAreaInsetTop")) {
                        b = -1;
                    } else {
                        b = 25;
                    }
                    break;
                case 1874684019:
                    if (!str.equals("platform")) {
                        b = -1;
                    } else {
                        b = 0;
                    }
                    break;
                case 2056864585:
                    if (!str.equals("isDebug")) {
                        b = -1;
                    } else {
                        b = 10;
                    }
                    break;
                case 2064555103:
                    if (!str.equals("isLogin")) {
                        b = -1;
                    } else {
                        b = 1;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    return "android";
                case 1:
                    return String.valueOf(a.b().k());
                case 2:
                    return LanguageUtil.getAppLanguage();
                case 3:
                    return Env.findLocale();
                case 4:
                    return tg0.e.q().g();
                case 5:
                    return bb0.b.j().getAppCurrencyCode();
                case 6:
                    return Integer.valueOf(wa0.b.b());
                case 7:
                    return Long.valueOf(getMemberSeq());
                case 8:
                    return Long.valueOf(getTimeMillis());
                case 9:
                    return getDayEndTimeStamp();
                case SecureSignatureDefine.OPEN_ENUM_SIGN_HMACSHA256 /* 10 */:
                    return Boolean.FALSE;
                case 11:
                    return getPortraitUrl();
                case 12:
                    return ne.a.c(com.aidc.immortal.a.a);
                case IUIBridge.UI_INFO_13_ON_RESUME /* 13 */:
                    return Boolean.valueOf(wb0.b.a());
                case 14:
                    return DeviceEvaluateManager.a.f();
                case 15:
                    return com.aidc.immortal.a.a.getPackageName();
                case 16:
                    return wa0.b.c();
                case 17:
                    return Build.MODEL;
                case 18:
                    return wa0.a.a();
                case 19:
                    return String.valueOf(Build.VERSION.SDK_INT);
                case 20:
                    return Float.valueOf(com.aidc.immortal.a.a.getResources().getDisplayMetrics().density);
                case IUIBridge.UI_INFO_21_TOUCH /* 21 */:
                    return Float.valueOf(com.aliexpress.service.utils.a.i(com.aidc.immortal.a.a) / com.aidc.immortal.a.a.getResources().getDisplayMetrics().density);
                case IUIBridge.UI_INFO_22_ON_DESTROY /* 22 */:
                    return Float.valueOf(com.aliexpress.service.utils.a.h(com.aidc.immortal.a.a) / com.aidc.immortal.a.a.getResources().getDisplayMetrics().density);
                case IUIBridge.UI_INFO_23_FinishActivity /* 23 */:
                    return Float.valueOf(bt.a.a(com.aidc.immortal.a.a) / com.aidc.immortal.a.a.getResources().getDisplayMetrics().density);
                case 24:
                case IUIBridge.UI_INFO_25_ON_RESTART /* 25 */:
                    return "0";
                default:
                    return null;
            }
        } catch (Exception unused) {
            return null;
        }
    }
}
