package kc;

import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import com.alibaba.aliexpress.gundam.ocean.h;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.service.utils.NetWorkUtil;
import com.aliexpress.service.utils.l;
import ec.g;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet<String> f14413a;

    static {
        HashSet<String> hashSet = new HashSet<>();
        f14413a = hashSet;
        s6.a.b(hashSet, "order.placeOrder", "order.placeOrder_coin", "mtop.aliexpress.checkout.createOrder", "mtop.aliexpress.checkout.createOrder.ru");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0072  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    public static void a(GdmOceanNetScene gdmOceanNetScene, String str, g.a aVar) {
        String str2;
        String strF;
        String macAddress;
        String strB;
        String strB2;
        String str3;
        String strD;
        String strK;
        String str4;
        String strB3;
        String language;
        String wua;
        String string;
        WifiInfo connectionInfo;
        String displayName;
        String str5 = str;
        int i10 = 1;
        ?? r6 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-260511667")) {
            iSurgeon.surgeon$dispatch("-260511667", new Object[]{gdmOceanNetScene, str5, aVar});
            return;
        }
        Iterator<String> it = f14413a.iterator();
        while (it.hasNext()) {
            if (str5.contains(it.next())) {
                String string2 = CodeInputView.EMPTY_TEXT;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1827134173")) {
                    Object[] objArr = new Object[i10];
                    objArr[r6] = gdmOceanNetScene;
                    string = (String) iSurgeon2.surgeon$dispatch("-1827134173", objArr);
                    it = it;
                } else {
                    try {
                        strF = h.f(com.aidc.immortal.a.f6247a);
                        try {
                            AEApp aEApp = com.aidc.immortal.a.f6247a;
                            if (aEApp != null) {
                                try {
                                    WifiManager wifiManager = (WifiManager) aEApp.getSystemService("wifi");
                                    if (wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null) {
                                        macAddress = CodeInputView.EMPTY_TEXT;
                                    } else {
                                        macAddress = connectionInfo.getMacAddress();
                                    }
                                } catch (Exception unused) {
                                }
                            } else {
                                macAddress = CodeInputView.EMPTY_TEXT;
                            }
                            try {
                                strB = a.b(Build.BRAND);
                                try {
                                    strB2 = a.b(Build.MODEL);
                                    try {
                                        str3 = Build.VERSION.RELEASE;
                                        try {
                                            strD = NetWorkUtil.d();
                                            try {
                                                strK = com.aliexpress.service.utils.a.k(com.aidc.immortal.a.f6247a);
                                                str4 = "mobile";
                                                try {
                                                    displayName = TimeZone.getDefault().getDisplayName(r6, r6, Locale.ENGLISH);
                                                } catch (Exception unused2) {
                                                    displayName = CodeInputView.EMPTY_TEXT;
                                                }
                                                try {
                                                    strB3 = a.b(displayName);
                                                    try {
                                                        language = Locale.getDefault().getLanguage();
                                                        try {
                                                            str2 = com.aliexpress.service.utils.a.c(com.aidc.immortal.a.f6247a) + "x" + com.aliexpress.service.utils.a.b(com.aidc.immortal.a.f6247a);
                                                            if (gdmOceanNetScene != null) {
                                                                try {
                                                                    wua = gdmOceanNetScene.getWua();
                                                                } catch (Exception e10) {
                                                                    e = e10;
                                                                    it = it;
                                                                    wua = CodeInputView.EMPTY_TEXT;
                                                                    l.d("d", e, new Object[0]);
                                                                    String str6 = language;
                                                                    String str7 = wua;
                                                                    StringBuffer stringBuffer = new StringBuffer();
                                                                    stringBuffer.append(strF);
                                                                    stringBuffer.append("|");
                                                                    stringBuffer.append(macAddress);
                                                                    stringBuffer.append("|");
                                                                    stringBuffer.append(strB);
                                                                    stringBuffer.append("|");
                                                                    stringBuffer.append(strB2);
                                                                    stringBuffer.append("|");
                                                                    stringBuffer.append(str3);
                                                                    stringBuffer.append("|");
                                                                    stringBuffer.append(strD);
                                                                    stringBuffer.append("|");
                                                                    stringBuffer.append(strK);
                                                                    stringBuffer.append("|");
                                                                    stringBuffer.append(str4);
                                                                    stringBuffer.append("|");
                                                                    stringBuffer.append(strB3);
                                                                    stringBuffer.append("|");
                                                                    stringBuffer.append(str6);
                                                                    stringBuffer.append("|");
                                                                    stringBuffer.append(str2);
                                                                    stringBuffer.append("|");
                                                                    stringBuffer.append(str7);
                                                                    stringBuffer.append("|");
                                                                    stringBuffer.append(string2);
                                                                    string = stringBuffer.toString();
                                                                    aVar.a("sit", string);
                                                                    str5 = str;
                                                                    it = it;
                                                                    i10 = 1;
                                                                    r6 = 0;
                                                                }
                                                            } else {
                                                                wua = CodeInputView.EMPTY_TEXT;
                                                            }
                                                            try {
                                                                StringBuilder sb2 = new StringBuilder(CodeInputView.EMPTY_TEXT);
                                                                it = it;
                                                                try {
                                                                    sb2.append(h.e());
                                                                    string2 = sb2.toString();
                                                                } catch (Exception e11) {
                                                                    e = e11;
                                                                    l.d("d", e, new Object[0]);
                                                                }
                                                            } catch (Exception e12) {
                                                                e = e12;
                                                                it = it;
                                                            }
                                                        } catch (Exception e13) {
                                                            e = e13;
                                                            it = it;
                                                            str2 = CodeInputView.EMPTY_TEXT;
                                                            wua = str2;
                                                        }
                                                    } catch (Exception e14) {
                                                        e = e14;
                                                        it = it;
                                                        str2 = CodeInputView.EMPTY_TEXT;
                                                        language = str2;
                                                        wua = language;
                                                        l.d("d", e, new Object[0]);
                                                        String str8 = language;
                                                        String str9 = wua;
                                                        StringBuffer stringBuffer2 = new StringBuffer();
                                                        stringBuffer2.append(strF);
                                                        stringBuffer2.append("|");
                                                        stringBuffer2.append(macAddress);
                                                        stringBuffer2.append("|");
                                                        stringBuffer2.append(strB);
                                                        stringBuffer2.append("|");
                                                        stringBuffer2.append(strB2);
                                                        stringBuffer2.append("|");
                                                        stringBuffer2.append(str3);
                                                        stringBuffer2.append("|");
                                                        stringBuffer2.append(strD);
                                                        stringBuffer2.append("|");
                                                        stringBuffer2.append(strK);
                                                        stringBuffer2.append("|");
                                                        stringBuffer2.append(str4);
                                                        stringBuffer2.append("|");
                                                        stringBuffer2.append(strB3);
                                                        stringBuffer2.append("|");
                                                        stringBuffer2.append(str8);
                                                        stringBuffer2.append("|");
                                                        stringBuffer2.append(str2);
                                                        stringBuffer2.append("|");
                                                        stringBuffer2.append(str9);
                                                        stringBuffer2.append("|");
                                                        stringBuffer2.append(string2);
                                                        string = stringBuffer2.toString();
                                                        aVar.a("sit", string);
                                                        str5 = str;
                                                        it = it;
                                                        i10 = 1;
                                                        r6 = 0;
                                                    }
                                                } catch (Exception e15) {
                                                    e = e15;
                                                    it = it;
                                                    str2 = CodeInputView.EMPTY_TEXT;
                                                    strB3 = str2;
                                                    language = strB3;
                                                    wua = language;
                                                    l.d("d", e, new Object[0]);
                                                    String str10 = language;
                                                    String str11 = wua;
                                                    StringBuffer stringBuffer3 = new StringBuffer();
                                                    stringBuffer3.append(strF);
                                                    stringBuffer3.append("|");
                                                    stringBuffer3.append(macAddress);
                                                    stringBuffer3.append("|");
                                                    stringBuffer3.append(strB);
                                                    stringBuffer3.append("|");
                                                    stringBuffer3.append(strB2);
                                                    stringBuffer3.append("|");
                                                    stringBuffer3.append(str3);
                                                    stringBuffer3.append("|");
                                                    stringBuffer3.append(strD);
                                                    stringBuffer3.append("|");
                                                    stringBuffer3.append(strK);
                                                    stringBuffer3.append("|");
                                                    stringBuffer3.append(str4);
                                                    stringBuffer3.append("|");
                                                    stringBuffer3.append(strB3);
                                                    stringBuffer3.append("|");
                                                    stringBuffer3.append(str10);
                                                    stringBuffer3.append("|");
                                                    stringBuffer3.append(str2);
                                                    stringBuffer3.append("|");
                                                    stringBuffer3.append(str11);
                                                    stringBuffer3.append("|");
                                                    stringBuffer3.append(string2);
                                                    string = stringBuffer3.toString();
                                                    aVar.a("sit", string);
                                                    str5 = str;
                                                    it = it;
                                                    i10 = 1;
                                                    r6 = 0;
                                                }
                                            } catch (Exception e16) {
                                                e = e16;
                                                it = it;
                                                str2 = CodeInputView.EMPTY_TEXT;
                                                strK = str2;
                                                str4 = strK;
                                                strB3 = str4;
                                                language = strB3;
                                                wua = language;
                                                l.d("d", e, new Object[0]);
                                                String str12 = language;
                                                String str13 = wua;
                                                StringBuffer stringBuffer4 = new StringBuffer();
                                                stringBuffer4.append(strF);
                                                stringBuffer4.append("|");
                                                stringBuffer4.append(macAddress);
                                                stringBuffer4.append("|");
                                                stringBuffer4.append(strB);
                                                stringBuffer4.append("|");
                                                stringBuffer4.append(strB2);
                                                stringBuffer4.append("|");
                                                stringBuffer4.append(str3);
                                                stringBuffer4.append("|");
                                                stringBuffer4.append(strD);
                                                stringBuffer4.append("|");
                                                stringBuffer4.append(strK);
                                                stringBuffer4.append("|");
                                                stringBuffer4.append(str4);
                                                stringBuffer4.append("|");
                                                stringBuffer4.append(strB3);
                                                stringBuffer4.append("|");
                                                stringBuffer4.append(str12);
                                                stringBuffer4.append("|");
                                                stringBuffer4.append(str2);
                                                stringBuffer4.append("|");
                                                stringBuffer4.append(str13);
                                                stringBuffer4.append("|");
                                                stringBuffer4.append(string2);
                                                string = stringBuffer4.toString();
                                                aVar.a("sit", string);
                                                str5 = str;
                                                it = it;
                                                i10 = 1;
                                                r6 = 0;
                                            }
                                        } catch (Exception e17) {
                                            e = e17;
                                            it = it;
                                            str2 = CodeInputView.EMPTY_TEXT;
                                            strD = str2;
                                            strK = strD;
                                            str4 = strK;
                                            strB3 = str4;
                                            language = strB3;
                                            wua = language;
                                            l.d("d", e, new Object[0]);
                                            String str14 = language;
                                            String str15 = wua;
                                            StringBuffer stringBuffer5 = new StringBuffer();
                                            stringBuffer5.append(strF);
                                            stringBuffer5.append("|");
                                            stringBuffer5.append(macAddress);
                                            stringBuffer5.append("|");
                                            stringBuffer5.append(strB);
                                            stringBuffer5.append("|");
                                            stringBuffer5.append(strB2);
                                            stringBuffer5.append("|");
                                            stringBuffer5.append(str3);
                                            stringBuffer5.append("|");
                                            stringBuffer5.append(strD);
                                            stringBuffer5.append("|");
                                            stringBuffer5.append(strK);
                                            stringBuffer5.append("|");
                                            stringBuffer5.append(str4);
                                            stringBuffer5.append("|");
                                            stringBuffer5.append(strB3);
                                            stringBuffer5.append("|");
                                            stringBuffer5.append(str14);
                                            stringBuffer5.append("|");
                                            stringBuffer5.append(str2);
                                            stringBuffer5.append("|");
                                            stringBuffer5.append(str15);
                                            stringBuffer5.append("|");
                                            stringBuffer5.append(string2);
                                            string = stringBuffer5.toString();
                                            aVar.a("sit", string);
                                            str5 = str;
                                            it = it;
                                            i10 = 1;
                                            r6 = 0;
                                        }
                                    } catch (Exception e18) {
                                        e = e18;
                                        it = it;
                                        str2 = CodeInputView.EMPTY_TEXT;
                                        str3 = str2;
                                        strD = str3;
                                        strK = strD;
                                        str4 = strK;
                                        strB3 = str4;
                                        language = strB3;
                                        wua = language;
                                        l.d("d", e, new Object[0]);
                                        String str16 = language;
                                        String str17 = wua;
                                        StringBuffer stringBuffer6 = new StringBuffer();
                                        stringBuffer6.append(strF);
                                        stringBuffer6.append("|");
                                        stringBuffer6.append(macAddress);
                                        stringBuffer6.append("|");
                                        stringBuffer6.append(strB);
                                        stringBuffer6.append("|");
                                        stringBuffer6.append(strB2);
                                        stringBuffer6.append("|");
                                        stringBuffer6.append(str3);
                                        stringBuffer6.append("|");
                                        stringBuffer6.append(strD);
                                        stringBuffer6.append("|");
                                        stringBuffer6.append(strK);
                                        stringBuffer6.append("|");
                                        stringBuffer6.append(str4);
                                        stringBuffer6.append("|");
                                        stringBuffer6.append(strB3);
                                        stringBuffer6.append("|");
                                        stringBuffer6.append(str16);
                                        stringBuffer6.append("|");
                                        stringBuffer6.append(str2);
                                        stringBuffer6.append("|");
                                        stringBuffer6.append(str17);
                                        stringBuffer6.append("|");
                                        stringBuffer6.append(string2);
                                        string = stringBuffer6.toString();
                                        aVar.a("sit", string);
                                        str5 = str;
                                        it = it;
                                        i10 = 1;
                                        r6 = 0;
                                    }
                                } catch (Exception e19) {
                                    e = e19;
                                    it = it;
                                    str2 = CodeInputView.EMPTY_TEXT;
                                    strB2 = str2;
                                    str3 = strB2;
                                    strD = str3;
                                    strK = strD;
                                    str4 = strK;
                                    strB3 = str4;
                                    language = strB3;
                                    wua = language;
                                    l.d("d", e, new Object[0]);
                                    String str18 = language;
                                    String str19 = wua;
                                    StringBuffer stringBuffer7 = new StringBuffer();
                                    stringBuffer7.append(strF);
                                    stringBuffer7.append("|");
                                    stringBuffer7.append(macAddress);
                                    stringBuffer7.append("|");
                                    stringBuffer7.append(strB);
                                    stringBuffer7.append("|");
                                    stringBuffer7.append(strB2);
                                    stringBuffer7.append("|");
                                    stringBuffer7.append(str3);
                                    stringBuffer7.append("|");
                                    stringBuffer7.append(strD);
                                    stringBuffer7.append("|");
                                    stringBuffer7.append(strK);
                                    stringBuffer7.append("|");
                                    stringBuffer7.append(str4);
                                    stringBuffer7.append("|");
                                    stringBuffer7.append(strB3);
                                    stringBuffer7.append("|");
                                    stringBuffer7.append(str18);
                                    stringBuffer7.append("|");
                                    stringBuffer7.append(str2);
                                    stringBuffer7.append("|");
                                    stringBuffer7.append(str19);
                                    stringBuffer7.append("|");
                                    stringBuffer7.append(string2);
                                    string = stringBuffer7.toString();
                                    aVar.a("sit", string);
                                    str5 = str;
                                    it = it;
                                    i10 = 1;
                                    r6 = 0;
                                }
                            } catch (Exception e20) {
                                e = e20;
                                it = it;
                                str2 = CodeInputView.EMPTY_TEXT;
                                strB = str2;
                                strB2 = strB;
                                str3 = strB2;
                                strD = str3;
                                strK = strD;
                                str4 = strK;
                                strB3 = str4;
                                language = strB3;
                                wua = language;
                                l.d("d", e, new Object[0]);
                                String str110 = language;
                                String str111 = wua;
                                StringBuffer stringBuffer8 = new StringBuffer();
                                stringBuffer8.append(strF);
                                stringBuffer8.append("|");
                                stringBuffer8.append(macAddress);
                                stringBuffer8.append("|");
                                stringBuffer8.append(strB);
                                stringBuffer8.append("|");
                                stringBuffer8.append(strB2);
                                stringBuffer8.append("|");
                                stringBuffer8.append(str3);
                                stringBuffer8.append("|");
                                stringBuffer8.append(strD);
                                stringBuffer8.append("|");
                                stringBuffer8.append(strK);
                                stringBuffer8.append("|");
                                stringBuffer8.append(str4);
                                stringBuffer8.append("|");
                                stringBuffer8.append(strB3);
                                stringBuffer8.append("|");
                                stringBuffer8.append(str110);
                                stringBuffer8.append("|");
                                stringBuffer8.append(str2);
                                stringBuffer8.append("|");
                                stringBuffer8.append(str111);
                                stringBuffer8.append("|");
                                stringBuffer8.append(string2);
                                string = stringBuffer8.toString();
                                aVar.a("sit", string);
                                str5 = str;
                                it = it;
                                i10 = 1;
                                r6 = 0;
                            }
                        } catch (Exception e21) {
                            e = e21;
                            str2 = CodeInputView.EMPTY_TEXT;
                            macAddress = str2;
                            strB = macAddress;
                            strB2 = strB;
                            str3 = strB2;
                            strD = str3;
                            strK = strD;
                            str4 = strK;
                            strB3 = str4;
                            language = strB3;
                            wua = language;
                            l.d("d", e, new Object[0]);
                            String str112 = language;
                            String str113 = wua;
                            StringBuffer stringBuffer9 = new StringBuffer();
                            stringBuffer9.append(strF);
                            stringBuffer9.append("|");
                            stringBuffer9.append(macAddress);
                            stringBuffer9.append("|");
                            stringBuffer9.append(strB);
                            stringBuffer9.append("|");
                            stringBuffer9.append(strB2);
                            stringBuffer9.append("|");
                            stringBuffer9.append(str3);
                            stringBuffer9.append("|");
                            stringBuffer9.append(strD);
                            stringBuffer9.append("|");
                            stringBuffer9.append(strK);
                            stringBuffer9.append("|");
                            stringBuffer9.append(str4);
                            stringBuffer9.append("|");
                            stringBuffer9.append(strB3);
                            stringBuffer9.append("|");
                            stringBuffer9.append(str112);
                            stringBuffer9.append("|");
                            stringBuffer9.append(str2);
                            stringBuffer9.append("|");
                            stringBuffer9.append(str113);
                            stringBuffer9.append("|");
                            stringBuffer9.append(string2);
                            string = stringBuffer9.toString();
                            aVar.a("sit", string);
                            str5 = str;
                            it = it;
                            i10 = 1;
                            r6 = 0;
                        }
                    } catch (Exception e22) {
                        e = e22;
                        str2 = CodeInputView.EMPTY_TEXT;
                        strF = str2;
                        macAddress = strF;
                    }
                    String str114 = language;
                    String str115 = wua;
                    StringBuffer stringBuffer10 = new StringBuffer();
                    stringBuffer10.append(strF);
                    stringBuffer10.append("|");
                    stringBuffer10.append(macAddress);
                    stringBuffer10.append("|");
                    stringBuffer10.append(strB);
                    stringBuffer10.append("|");
                    stringBuffer10.append(strB2);
                    stringBuffer10.append("|");
                    stringBuffer10.append(str3);
                    stringBuffer10.append("|");
                    stringBuffer10.append(strD);
                    stringBuffer10.append("|");
                    stringBuffer10.append(strK);
                    stringBuffer10.append("|");
                    stringBuffer10.append(str4);
                    stringBuffer10.append("|");
                    stringBuffer10.append(strB3);
                    stringBuffer10.append("|");
                    stringBuffer10.append(str114);
                    stringBuffer10.append("|");
                    stringBuffer10.append(str2);
                    stringBuffer10.append("|");
                    stringBuffer10.append(str115);
                    stringBuffer10.append("|");
                    stringBuffer10.append(string2);
                    string = stringBuffer10.toString();
                }
                aVar.a("sit", string);
            } else {
                it = it;
            }
            str5 = str;
            it = it;
            i10 = 1;
            r6 = 0;
        }
    }
}
