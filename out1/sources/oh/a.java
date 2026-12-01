package oh;

import android.annotation.TargetApi;
import android.content.Context;
import android.text.TextUtils;
import aq0.a0;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.ut.mini.extend.UTExtendSwitch;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f15094a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f15095b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f15096c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Class f15097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f15098e = String.valueOf((char) 1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static GZIPOutputStream f15099f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static ByteArrayOutputStream f15100g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static GZIPOutputStream f15101h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static ByteArrayOutputStream f15102i = null;

    public static void a() {
        GZIPOutputStream gZIPOutputStream = f15099f;
        if (gZIPOutputStream != null) {
            try {
                gZIPOutputStream.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
        ByteArrayOutputStream byteArrayOutputStream = f15100g;
        if (byteArrayOutputStream != null) {
            try {
                byteArrayOutputStream.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        GZIPOutputStream gZIPOutputStream2 = f15101h;
        if (gZIPOutputStream2 != null) {
            try {
                gZIPOutputStream2.close();
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        }
        ByteArrayOutputStream byteArrayOutputStream2 = f15102i;
        if (byteArrayOutputStream2 != null) {
            try {
                byteArrayOutputStream2.close();
            } catch (IOException e13) {
                e13.printStackTrace();
            }
        }
        s.b().a();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0179  */
    public static String b() {
        String strA;
        int i10;
        String str;
        fh.c cVar = fh.c.E;
        String str2 = cVar.f13360c;
        Context context = cVar.f13359b;
        String strB = cVar.b();
        if (strB == null) {
            strB = CodeInputView.EMPTY_TEXT;
        }
        String str3 = CodeInputView.EMPTY_TEXT;
        Map<String, String> mapB = ph.p.b(context);
        if (mapB != null && (str3 = (String) ((HashMap) mapB).get(LogField.APPVERSION.toString())) == null) {
            str3 = CodeInputView.EMPTY_TEXT;
        }
        String strC = cVar.c();
        if (strC == null) {
            strC = CodeInputView.EMPTY_TEXT;
        }
        String str4 = CodeInputView.EMPTY_TEXT;
        if (mapB != null) {
            str4 = (String) ((HashMap) mapB).get(LogField.UTDID.toString());
        }
        qh.a.a().getClass();
        String str5 = SplashScreen.track.spmD;
        if (jh.e.a().f14250e) {
            str5 = "1";
        }
        if (!cVar.k() || com.alibaba.analytics.core.config.d.f8894a) {
            StringBuilder sbC = ag0.i.c("ak=", str2, "&av=", strB, "&avsys=");
            com.lazada.msg.ui.component.translationpanel.i.b(sbC, str3, "&c=", strC, "&d=");
            strA = android.taobao.windvane.jsbridge.a.a(sbC, str4, "&sv=6.5.11.9&ipv6=", str5, "&ao=a");
        } else {
            synchronized (cVar) {
                str = cVar.f13371n;
            }
            StringBuilder sbC2 = ag0.i.c("ak=", str2, "&av=", strB, "&avsys=");
            com.lazada.msg.ui.component.translationpanel.i.b(sbC2, str3, "&c=", strC, "&d=");
            com.lazada.msg.ui.component.translationpanel.i.b(sbC2, str4, "&sv=6.5.11.9&ipv6=", str5, "&dk=");
            strA = a0.b(sbC2, str, "&ao=a");
        }
        StringBuilder sb2 = new StringBuilder(strA);
        sb2.append("&_ut_sample=");
        gh.a.b().getClass();
        sb2.append(gh.a.a("ut_sample"));
        sb2.append("&_utap_system=");
        gh.a.b().getClass();
        sb2.append(gh.a.a("utap_system"));
        sb2.append("&_ap_stat=");
        gh.a.b().getClass();
        sb2.append(gh.a.a("ap_stat"));
        sb2.append("&_ap_alarm=");
        gh.a.b().getClass();
        sb2.append(gh.a.a("ap_alarm"));
        sb2.append("&_ap_counter=");
        gh.a.b().getClass();
        sb2.append(gh.a.a("ap_counter"));
        sb2.append("&_ut_bussiness=");
        gh.a.b().getClass();
        sb2.append(gh.a.a("ut_bussiness"));
        sb2.append("&_ut_realtime=");
        gh.a.b().getClass();
        sb2.append(gh.a.a("ut_realtime"));
        if (!cVar.j()) {
            sb2.append("&_sip=");
            sb2.append(j.a().f15130f);
            sb2.append("&_sipnw=");
            sb2.append(j.a().b());
            sb2.append("&_fo=");
            j jVarA = j.a();
            h hVar = jVarA.f15127c;
            if (hVar == null || jVarA.f15126b == null || !jVarA.f15128d) {
                i10 = 0;
            } else {
                jVarA.f15128d = false;
                ph.e.f("TnetHostPortMgrCenter", "LastTnetHostPort type", Integer.valueOf(hVar.f15116c), "TnetHostPort type", Integer.valueOf(jVarA.f15126b.f15116c));
                if (jVarA.f15127c.f15116c != 2 || jVarA.f15126b.f15116c == 2) {
                    i10 = 0;
                } else {
                    i10 = 1;
                }
            }
            sb2.append(i10);
        }
        String string = sb2.toString();
        ph.e.j("PostData", android.taobao.windvane.embed.a.c("send url :", string));
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0112  */
    /* JADX WARN: Multi-variable type inference failed */
    public static byte[] c(HashMap map, int i10, boolean z10) throws Exception {
        byte[] bArr;
        byte[] bArrA;
        byte b10;
        int length;
        byte b11;
        HashMap<String, String> mapB;
        String string;
        boolean z11;
        GZIPOutputStream gZIPOutputStream;
        fh.c cVar = fh.c.E;
        if (cVar.f13383z || cVar.j()) {
            bArr = null;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            String strB = b();
            if (strB == null || strB.length() <= 0) {
                byteArrayOutputStream.write(new byte[]{(byte) 0, (byte) 0});
            } else {
                int length2 = strB.getBytes().length;
                byteArrayOutputStream.write(new byte[]{(byte) ((length2 >> 8) & 255), (byte) (length2 & 255)});
                byteArrayOutputStream.write(strB.getBytes());
            }
            if (map.size() > 0) {
                for (String str : map.keySet()) {
                    try {
                        try {
                            byteArrayOutputStream.write(io.reactivex.internal.util.b.e(Integer.valueOf(str).intValue()));
                            String str2 = (String) map.get(str);
                            if (str2 != null) {
                                byteArrayOutputStream.write(io.reactivex.internal.util.b.e(str2.getBytes().length));
                                byteArrayOutputStream.write(str2.getBytes());
                            } else {
                                byteArrayOutputStream.write(io.reactivex.internal.util.b.e(0));
                            }
                        } catch (Throwable unused) {
                        }
                    } catch (Exception unused2) {
                        ph.e.j("BizRequest", "EventId NumberFormatException. eventId", str, ",eventLogs", (String) map.get(str));
                    }
                }
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            bArrA = io.reactivex.internal.util.d.a(byteArray);
            b10 = 1;
            length = 0;
            b11 = 1;
        } else {
            synchronized (l.f15141b) {
                try {
                    if (l.f15144e == null) {
                        ph.s.b();
                        e();
                        l.f15149j = true;
                    } else {
                        l.f15149j = false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            byte[] bArrD = d(map);
            length = bArrD.length;
            s sVarB = s.b();
            sVarB.getClass();
            r rVarB = r.b();
            int i11 = rVarB.f15161a;
            ph.e.f(CodeInputView.EMPTY_TEXT, "zstdRandomNumber", Integer.valueOf(i11), "zstdSample", Integer.valueOf(rVarB.f15162b));
            boolean z12 = i11 < rVarB.f15162b;
            bArr = null;
            ph.e.f("ZstdMgr", "zstdDowngradeByServer", Boolean.valueOf(sVarB.f15166a), "zstdDowngradeByClient", Boolean.valueOf(sVarB.f15167b), "isEnableZstdConfig", Boolean.valueOf(z12), "zstdOutputStream", Boolean.valueOf(sVarB.f15169d != null));
            boolean z13 = (sVarB.f15166a || sVarB.f15167b || !z12 || sVarB.f15169d == null) ? false : true;
            ph.e.f("BizRequest", "isEnableZstd", Boolean.valueOf(z13));
            if (z13) {
                try {
                    s.b().f15169d.write(bArrD);
                    s.b().f15169d.flush();
                    bArrA = s.b().f15168c.toByteArray();
                    s.b().f15168c.reset();
                    if (z10) {
                        s sVarB2 = s.b();
                        if (sVarB2.f15166a || sVarB2.f15167b) {
                            z11 = false;
                        } else {
                            r rVarB2 = r.b();
                            if (rVarB2.f15161a >= rVarB2.f15163c || sVarB2.f15169d == null) {
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                        }
                        if (z11 && i10 == 1 && (gZIPOutputStream = f15101h) != null) {
                            gZIPOutputStream.write(bArrD);
                            f15101h.flush();
                            byte[] byteArray2 = f15102i.toByteArray();
                            f15102i.reset();
                            s.b().d(length, byteArray2.length, bArrA.length);
                        }
                    }
                    b10 = 4;
                } catch (Exception unused3) {
                    s.b().f15167b = true;
                }
            } else {
                GZIPOutputStream gZIPOutputStream2 = f15099f;
                if (gZIPOutputStream2 != null) {
                    gZIPOutputStream2.write(bArrD);
                    f15099f.flush();
                    bArrA = f15100g.toByteArray();
                    f15100g.reset();
                    b10 = 2;
                } else {
                    bArrA = io.reactivex.internal.util.d.a(bArrD);
                    b10 = 1;
                }
            }
            b11 = 2;
        }
        ph.e.f("BizRequest", "compress flags", Byte.valueOf(b10), "version", Byte.valueOf(b11));
        if (bArrA != null && bArrA.length < 16777216) {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            byteArrayOutputStream2.write(b11);
            int length3 = bArrA.length;
            byteArrayOutputStream2.write(new byte[]{(byte) ((length3 >> 16) & 255), (byte) ((length3 >> 8) & 255), (byte) (length3 & 255)});
            byteArrayOutputStream2.write(i10);
            byte b12 = (byte) (b10 | 8);
            fh.c cVar2 = fh.c.E;
            if (cVar2.k()) {
                b12 = (byte) (b12 | 16);
            }
            byte b13 = (byte) (b12 | 32);
            byteArrayOutputStream2.write(b13);
            byteArrayOutputStream2.write(0);
            ph.e.f("BizRequest", "request flags", Byte.valueOf(b13));
            if (cVar2.j()) {
                byteArrayOutputStream2.write(0);
            } else {
                if (i10 == 2 || !UTExtendSwitch.bXmodule || !com.alibaba.analytics.core.config.s.f8952a || (mapB = m.a().b()) == null || mapB.isEmpty()) {
                    string = bArr;
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    boolean z14 = true;
                    for (Map.Entry<String, String> entry : mapB.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (value == null || value.isEmpty()) {
                            value = CodeInputView.EMPTY_TEXT;
                        }
                        if (z14) {
                            ah0.a.a(key, "=", value, sb2);
                            z14 = false;
                        } else {
                            com.lazada.msg.ui.component.translationpanel.i.b(sb2, "&", key, "=", value);
                        }
                    }
                    string = sb2.toString();
                }
                r rVarB3 = r.b();
                String strA = string;
                strA = string;
                strA = string;
                if (rVarB3.f15161a < rVarB3.f15164d && length > 0 && length < 16777216) {
                    strA = (string == 0 || string.isEmpty()) ? androidx.appcompat.view.menu.c.a(length, "_ut_len=") : string + "&_ut_len=" + length;
                }
                ph.e.f("BizRequest", "options", strA);
                if (strA == null || strA.isEmpty()) {
                    byteArrayOutputStream2.write(0);
                } else {
                    byteArrayOutputStream2.write(1);
                    byteArrayOutputStream2.write(ph.s.e(0, strA.getBytes().length));
                    byteArrayOutputStream2.write(strA.getBytes());
                }
            }
            byteArrayOutputStream2.write(bArrA);
            byte[] byteArray3 = byteArrayOutputStream2.toByteArray();
            try {
                byteArrayOutputStream2.close();
            } catch (IOException e11) {
                ph.e.h(bArr, e11, new Object[0]);
            }
            return byteArray3;
        }
        return bArr;
    }

    public static byte[] d(HashMap map) throws Exception {
        byte[] bArrD;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        String strB = b();
        int i10 = ph.s.f15344a;
        synchronized (ph.s.class) {
            bArrD = ph.s.d(strB, true);
        }
        byteArrayOutputStream.write(bArrD);
        if (map.size() > 0) {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            for (String str : map.keySet()) {
                try {
                    byteArrayOutputStream.write(ph.s.e(0, Integer.valueOf(str).intValue()));
                    String str2 = (String) map.get(str);
                    if (str2 != null) {
                        for (String str3 : str2.split(f15098e)) {
                            if (!TextUtils.isEmpty(str3)) {
                                String[] strArr = new String[34];
                                int i11 = 0;
                                for (int i12 = 0; i12 < 33; i12++) {
                                    int iIndexOf = str3.indexOf("||", i11);
                                    if (iIndexOf == -1) {
                                        strArr[i12] = str3.substring(i11);
                                        break;
                                    }
                                    strArr[i12] = str3.substring(i11, iIndexOf);
                                    i11 = iIndexOf + 2;
                                }
                                strArr[33] = str3.substring(i11);
                                for (int i13 = 0; i13 < 34; i13++) {
                                    byteArrayOutputStream2.write(ph.s.c(strArr[i13]));
                                }
                                byteArrayOutputStream2.write(0);
                            }
                        }
                        byteArrayOutputStream.write(ph.s.e(0, byteArrayOutputStream2.size()));
                        byteArrayOutputStream.write(byteArrayOutputStream2.toByteArray());
                        byteArrayOutputStream2.reset();
                    } else {
                        byteArrayOutputStream.write(0);
                    }
                } catch (Exception unused) {
                    try {
                        ph.e.j("BizRequest", "EventId NumberFormatException. eventId", str, ",eventLogs", (String) map.get(str));
                    } catch (Throwable unused2) {
                    }
                }
            }
            try {
                byteArrayOutputStream2.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        return byteArray;
    }

    @TargetApi(19)
    public static void e() {
        a();
        f15100g = new ByteArrayOutputStream();
        try {
            f15099f = new GZIPOutputStream((OutputStream) f15100g, true);
        } catch (Exception unused) {
        }
        f15102i = new ByteArrayOutputStream();
        try {
            f15101h = new GZIPOutputStream((OutputStream) f15102i, true);
        } catch (Exception unused2) {
        }
        s.b().c();
    }

    public static int f(byte[] bArr) {
        int i10 = -1;
        if (bArr == null || bArr.length < 12) {
            ph.e.i(CodeInputView.EMPTY_TEXT, "recv errCode UNKNOWN_ERROR");
        } else {
            f15095b = bArr.length;
            if (io.reactivex.internal.util.b.d(1, 3, bArr) + 8 != bArr.length) {
                ph.e.i(CodeInputView.EMPTY_TEXT, "recv len error");
            } else {
                boolean z10 = 1 == (bArr[5] & 1);
                int iD = io.reactivex.internal.util.b.d(8, 4, bArr);
                int length = bArr.length - 12 >= 0 ? bArr.length - 12 : 0;
                if (length <= 0) {
                    f15094a = null;
                } else if (z10) {
                    byte[] bArr2 = new byte[length];
                    System.arraycopy(bArr, 12, bArr2, 0, length);
                    byte[] bArrH = io.reactivex.internal.util.d.h(bArr2);
                    f15094a = new String(bArrH, 0, bArrH.length);
                } else {
                    f15094a = new String(bArr, 12, length);
                }
                i10 = iD;
            }
        }
        if (107 == i10) {
            fh.c.E.o();
        }
        if (109 == i10) {
            fh.c.E.f13383z = true;
        }
        if (115 == i10) {
            fh.c cVar = fh.c.E;
            synchronized (cVar) {
                cVar.f13382y = true;
            }
        }
        if (116 == i10) {
            fh.c.E.l();
        }
        if (105 == i10 || 120 == i10) {
            s.b().f15166a = true;
        }
        ph.e.f(CodeInputView.EMPTY_TEXT, "errCode", Integer.valueOf(i10));
        return i10;
    }
}
