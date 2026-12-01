package kc;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserDeviceLevel;
import com.alibaba.aliexpress.gundam.ocean.GdmDnsDispatcher;
import com.alibaba.aliexpress.gundam.ocean.GdmNetworkProtocol;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.service.utils.NetWorkUtil;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import dh0.p;
import ec.g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f14403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f14404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f14405c = dn.a.a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ArrayList f14406d;

    static {
        ArrayList arrayList = new ArrayList();
        f14406d = arrayList;
        arrayList.add("mtop.aliexpress.order.confirm");
        arrayList.add("mtop.aliexpress.order.confirm.edit");
        arrayList.add("mtop.aliexpress.order.place");
    }

    public static void a(Context context, String str, GdmNetworkProtocol gdmNetworkProtocol, @NonNull g.a aVar) {
        String strD;
        String strH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "82954578")) {
            iSurgeon.surgeon$dispatch("82954578", new Object[]{context, str, gdmNetworkProtocol, aVar});
            return;
        }
        String str2 = f14403a;
        if (str2 == null) {
            int iJ = com.aliexpress.service.utils.a.j(context);
            if (iJ > 0) {
                f14403a = Build.VERSION.SDK_INT + "|" + iJ;
            }
            str2 = Build.VERSION.SDK_INT + "|" + iJ;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-941356161")) {
            strH = (String) iSurgeon2.surgeon$dispatch("-941356161", new Object[]{str, gdmNetworkProtocol, str2});
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1515232083")) {
                strD = (String) iSurgeon3.surgeon$dispatch("1515232083", new Object[0]);
            } else {
                try {
                    strD = NetWorkUtil.d();
                } catch (Exception unused) {
                    strD = AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN;
                }
            }
            strH = x.h(new Object[]{str2, strD, str, com.aliexpress.service.utils.a.q() ? "1" : SplashScreen.track.spmD, gdmNetworkProtocol.getFlag()});
        }
        aVar.a("vv", strH);
    }

    public static String b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1812963376")) {
            return (String) iSurgeon.surgeon$dispatch("1812963376", new Object[]{str});
        }
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt <= 31 || cCharAt >= 127) {
                stringBuffer.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                stringBuffer.append(cCharAt);
            }
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:104:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:107:0x0211  */
    /* JADX WARN: Code duplicated, block: B:109:0x0219  */
    /* JADX WARN: Code duplicated, block: B:112:0x0222  */
    /* JADX WARN: Code duplicated, block: B:115:0x0241  */
    /* JADX WARN: Code duplicated, block: B:118:0x0260  */
    /* JADX WARN: Code duplicated, block: B:133:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:55:0x010c  */
    /* JADX WARN: Code duplicated, block: B:58:0x011d A[Catch: Exception -> 0x0147, TryCatch #2 {Exception -> 0x0147, blocks: (B:56:0x0113, B:58:0x011d, B:60:0x0123, B:61:0x0129, B:63:0x012f, B:65:0x0140, B:68:0x0149, B:69:0x014c), top: B:124:0x0113 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x012f A[Catch: Exception -> 0x0147, TryCatch #2 {Exception -> 0x0147, blocks: (B:56:0x0113, B:58:0x011d, B:60:0x0123, B:61:0x0129, B:63:0x012f, B:65:0x0140, B:68:0x0149, B:69:0x014c), top: B:124:0x0113 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0140 A[Catch: Exception -> 0x0147, TryCatch #2 {Exception -> 0x0147, blocks: (B:56:0x0113, B:58:0x011d, B:60:0x0123, B:61:0x0129, B:63:0x012f, B:65:0x0140, B:68:0x0149, B:69:0x014c), top: B:124:0x0113 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0169  */
    /* JADX WARN: Code duplicated, block: B:75:0x0176  */
    /* JADX WARN: Code duplicated, block: B:78:0x0187  */
    /* JADX WARN: Code duplicated, block: B:81:0x0196  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:87:0x01be  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:92:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d7  */
    public static void c(AEApp aEApp, GdmOceanNetScene gdmOceanNetScene, String str, String str2, @NonNull g.a aVar) {
        String strC;
        long jUptimeMillis;
        long j10;
        String str3;
        ISurgeon iSurgeon;
        boolean zC;
        ISurgeon iSurgeon2;
        boolean zH;
        String str4;
        ArrayList arrayList;
        List<String> listD;
        StringBuilder sb2;
        int i10;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1312681269")) {
            return;
        }
        boolean z10 = f14405c;
        long jUptimeMillis2 = z10 ? SystemClock.uptimeMillis() : 0L;
        String miniWua = CodeInputView.EMPTY_TEXT;
        if (z10) {
            try {
                jUptimeMillis = SystemClock.uptimeMillis();
            } catch (Exception e10) {
                e = e10;
                strC = CodeInputView.EMPTY_TEXT;
                jUptimeMillis = 0;
                j10 = 0;
                l.d("CommonHeader", e, new Object[0]);
                str3 = strC;
                if (!TextUtils.isEmpty(str3)) {
                    aVar.a("did", str3);
                }
                if (f14404b == null) {
                    if (z10) {
                        jUptimeMillis = SystemClock.uptimeMillis();
                    }
                    f14404b = com.aliexpress.service.utils.a.c(aEApp) + "x" + com.aliexpress.service.utils.a.b(aEApp);
                    if (z10) {
                        l.e("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("AndroidUtil.getDeviceWidth cost "), SystemClock.uptimeMillis() - jUptimeMillis, "ms"), new Object[0]);
                    }
                }
                if (z10) {
                    jUptimeMillis = SystemClock.uptimeMillis();
                }
                aVar.a("dm", b(Build.MODEL));
                if (z10) {
                    l.e("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("encodeHeadInfo cost "), SystemClock.uptimeMillis() - jUptimeMillis, "ms"), new Object[0]);
                }
                if (b.f14407a > j10) {
                    aVar.a("f", "1");
                }
                listD = GdmDnsDispatcher.c().d();
                if (listD != null) {
                    sb2 = new StringBuilder();
                    for (i10 = 0; i10 < listD.size(); i10++) {
                        sb2.append(listD.get(i10));
                        if (i10 != listD.size() - 1) {
                            sb2.append("|");
                        }
                    }
                    aVar.a("fip", sb2.toString());
                }
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "2112574749")) {
                    zC = ((Boolean) iSurgeon.surgeon$dispatch("2112574749", new Object[0])).booleanValue();
                } else {
                    zC = y51.c.b().a().c();
                }
                if (zC) {
                    aVar.a("isMock", "true");
                }
                iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-876249812")) {
                    zH = ((Boolean) iSurgeon2.surgeon$dispatch("-876249812", new Object[0])).booleanValue();
                } else {
                    zH = y51.c.b().a().h();
                }
                if (zH) {
                    aVar.a("lowflow", "true");
                }
                str4 = com.aidc.immortal.a.f6249c;
                if (!x.c(str4)) {
                    aVar.a("dia", str4);
                }
                if (z10) {
                    jUptimeMillis = SystemClock.uptimeMillis();
                }
                if (p.h()) {
                    arrayList = f14406d;
                    if (!arrayList.contains(str2)) {
                        arrayList.add(str2);
                    }
                }
                if (!f14406d.contains(str2)) {
                    miniWua = gdmOceanNetScene.getMiniWua();
                }
                if (z10) {
                    l.e("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("GdmSecurityGuardUtil.getMiniWua cost "), SystemClock.uptimeMillis() - jUptimeMillis, "ms"), new Object[0]);
                }
                if (!x.c(miniWua)) {
                    aVar.a("mwua", miniWua);
                }
                if (z10) {
                    jUptimeMillis = SystemClock.uptimeMillis();
                }
                c.c(gdmOceanNetScene, str, aVar);
                if (z10) {
                    long jUptimeMillis3 = SystemClock.uptimeMillis();
                    l.e("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("GdmMteeUtil.doFilter cost "), jUptimeMillis3 - jUptimeMillis, "ms"), new Object[0]);
                    jUptimeMillis = jUptimeMillis3;
                }
                b.a(aVar);
                if (z10) {
                    long jUptimeMillis4 = SystemClock.uptimeMillis();
                    l.e("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("GdmEDMUtil.doFilter cost "), jUptimeMillis4 - jUptimeMillis, "ms"), new Object[0]);
                    jUptimeMillis = jUptimeMillis4;
                }
                d.a(gdmOceanNetScene, str, aVar);
                if (z10) {
                    long jUptimeMillis5 = SystemClock.uptimeMillis();
                    l.e("GdmCommonHeaderUtil", a50.a.d(com.alibaba.sky.auth.user.pojo.a.b("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("GdmSitUtil.addHeader cost "), jUptimeMillis5 - jUptimeMillis, "ms"), "getHeaderStr cost ", new Object[0]), jUptimeMillis5 - jUptimeMillis2, "ms"), new Object[0]);
                }
            }
        } else {
            jUptimeMillis = 0;
        }
        try {
            strC = ne.a.c(aEApp);
            if (z10) {
                try {
                    long jUptimeMillis6 = SystemClock.uptimeMillis();
                    try {
                        StringBuilder sb3 = new StringBuilder("WdmDeviceIdUtils.getWdmDeviceId cost ");
                        j10 = 0;
                        try {
                            sb3.append(jUptimeMillis6 - jUptimeMillis);
                            sb3.append("ms");
                            l.e("GdmCommonHeaderUtil", sb3.toString(), new Object[0]);
                        } catch (Exception e11) {
                            e = e11;
                            l.d("CommonHeader", e, new Object[0]);
                        }
                    } catch (Exception e12) {
                        e = e12;
                        j10 = 0;
                        l.d("CommonHeader", e, new Object[0]);
                        str3 = strC;
                        if (!TextUtils.isEmpty(str3)) {
                            aVar.a("did", str3);
                        }
                        if (f14404b == null) {
                            if (z10) {
                                jUptimeMillis = SystemClock.uptimeMillis();
                            }
                            f14404b = com.aliexpress.service.utils.a.c(aEApp) + "x" + com.aliexpress.service.utils.a.b(aEApp);
                            if (z10) {
                                l.e("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("AndroidUtil.getDeviceWidth cost "), SystemClock.uptimeMillis() - jUptimeMillis, "ms"), new Object[0]);
                            }
                        }
                        if (z10) {
                            jUptimeMillis = SystemClock.uptimeMillis();
                        }
                        aVar.a("dm", b(Build.MODEL));
                        if (z10) {
                            l.e("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("encodeHeadInfo cost "), SystemClock.uptimeMillis() - jUptimeMillis, "ms"), new Object[0]);
                        }
                        if (b.f14407a > j10) {
                            aVar.a("f", "1");
                        }
                        listD = GdmDnsDispatcher.c().d();
                        if (listD != null) {
                            sb2 = new StringBuilder();
                            while (i10 < listD.size()) {
                                sb2.append(listD.get(i10));
                                if (i10 != listD.size() - 1) {
                                    sb2.append("|");
                                }
                            }
                            aVar.a("fip", sb2.toString());
                        }
                        iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "2112574749")) {
                            zC = ((Boolean) iSurgeon.surgeon$dispatch("2112574749", new Object[0])).booleanValue();
                        } else {
                            zC = y51.c.b().a().c();
                        }
                        if (zC) {
                            aVar.a("isMock", "true");
                        }
                        iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-876249812")) {
                            zH = ((Boolean) iSurgeon2.surgeon$dispatch("-876249812", new Object[0])).booleanValue();
                        } else {
                            zH = y51.c.b().a().h();
                        }
                        if (zH) {
                            aVar.a("lowflow", "true");
                        }
                        str4 = com.aidc.immortal.a.f6249c;
                        if (!x.c(str4)) {
                            aVar.a("dia", str4);
                        }
                        if (z10) {
                            jUptimeMillis = SystemClock.uptimeMillis();
                        }
                        if (p.h()) {
                            arrayList = f14406d;
                            if (!arrayList.contains(str2)) {
                                arrayList.add(str2);
                            }
                        }
                        if (!f14406d.contains(str2)) {
                            miniWua = gdmOceanNetScene.getMiniWua();
                        }
                        if (z10) {
                            l.e("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("GdmSecurityGuardUtil.getMiniWua cost "), SystemClock.uptimeMillis() - jUptimeMillis, "ms"), new Object[0]);
                        }
                        if (!x.c(miniWua)) {
                            aVar.a("mwua", miniWua);
                        }
                        if (z10) {
                            jUptimeMillis = SystemClock.uptimeMillis();
                        }
                        c.c(gdmOceanNetScene, str, aVar);
                        if (z10) {
                            long jUptimeMillis7 = SystemClock.uptimeMillis();
                            l.e("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("GdmMteeUtil.doFilter cost "), jUptimeMillis7 - jUptimeMillis, "ms"), new Object[0]);
                            jUptimeMillis = jUptimeMillis7;
                        }
                        b.a(aVar);
                        if (z10) {
                            long jUptimeMillis8 = SystemClock.uptimeMillis();
                            l.e("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("GdmEDMUtil.doFilter cost "), jUptimeMillis8 - jUptimeMillis, "ms"), new Object[0]);
                            jUptimeMillis = jUptimeMillis8;
                        }
                        d.a(gdmOceanNetScene, str, aVar);
                        if (z10) {
                            long jUptimeMillis9 = SystemClock.uptimeMillis();
                            l.e("GdmCommonHeaderUtil", a50.a.d(com.alibaba.sky.auth.user.pojo.a.b("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("GdmSitUtil.addHeader cost "), jUptimeMillis9 - jUptimeMillis, "ms"), "getHeaderStr cost ", new Object[0]), jUptimeMillis9 - jUptimeMillis2, "ms"), new Object[0]);
                        }
                    }
                } catch (Exception e13) {
                    e = e13;
                    j10 = 0;
                    l.d("CommonHeader", e, new Object[0]);
                    str3 = strC;
                    if (!TextUtils.isEmpty(str3)) {
                        aVar.a("did", str3);
                    }
                    if (f14404b == null) {
                        if (z10) {
                            jUptimeMillis = SystemClock.uptimeMillis();
                        }
                        f14404b = com.aliexpress.service.utils.a.c(aEApp) + "x" + com.aliexpress.service.utils.a.b(aEApp);
                        if (z10) {
                            l.e("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("AndroidUtil.getDeviceWidth cost "), SystemClock.uptimeMillis() - jUptimeMillis, "ms"), new Object[0]);
                        }
                    }
                    if (z10) {
                        jUptimeMillis = SystemClock.uptimeMillis();
                    }
                    aVar.a("dm", b(Build.MODEL));
                    if (z10) {
                        l.e("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("encodeHeadInfo cost "), SystemClock.uptimeMillis() - jUptimeMillis, "ms"), new Object[0]);
                    }
                    if (b.f14407a > j10) {
                        aVar.a("f", "1");
                    }
                    listD = GdmDnsDispatcher.c().d();
                    if (listD != null) {
                        sb2 = new StringBuilder();
                        while (i10 < listD.size()) {
                            sb2.append(listD.get(i10));
                            if (i10 != listD.size() - 1) {
                                sb2.append("|");
                            }
                        }
                        aVar.a("fip", sb2.toString());
                    }
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "2112574749")) {
                        zC = ((Boolean) iSurgeon.surgeon$dispatch("2112574749", new Object[0])).booleanValue();
                    } else {
                        zC = y51.c.b().a().c();
                    }
                    if (zC) {
                        aVar.a("isMock", "true");
                    }
                    iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-876249812")) {
                        zH = ((Boolean) iSurgeon2.surgeon$dispatch("-876249812", new Object[0])).booleanValue();
                    } else {
                        zH = y51.c.b().a().h();
                    }
                    if (zH) {
                        aVar.a("lowflow", "true");
                    }
                    str4 = com.aidc.immortal.a.f6249c;
                    if (!x.c(str4)) {
                        aVar.a("dia", str4);
                    }
                    if (z10) {
                        jUptimeMillis = SystemClock.uptimeMillis();
                    }
                    if (p.h()) {
                        arrayList = f14406d;
                        if (!arrayList.contains(str2)) {
                            arrayList.add(str2);
                        }
                    }
                    if (!f14406d.contains(str2)) {
                        miniWua = gdmOceanNetScene.getMiniWua();
                    }
                    if (z10) {
                        l.e("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("GdmSecurityGuardUtil.getMiniWua cost "), SystemClock.uptimeMillis() - jUptimeMillis, "ms"), new Object[0]);
                    }
                    if (!x.c(miniWua)) {
                        aVar.a("mwua", miniWua);
                    }
                    if (z10) {
                        jUptimeMillis = SystemClock.uptimeMillis();
                    }
                    c.c(gdmOceanNetScene, str, aVar);
                    if (z10) {
                        long jUptimeMillis10 = SystemClock.uptimeMillis();
                        l.e("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("GdmMteeUtil.doFilter cost "), jUptimeMillis10 - jUptimeMillis, "ms"), new Object[0]);
                        jUptimeMillis = jUptimeMillis10;
                    }
                    b.a(aVar);
                    if (z10) {
                        long jUptimeMillis11 = SystemClock.uptimeMillis();
                        l.e("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("GdmEDMUtil.doFilter cost "), jUptimeMillis11 - jUptimeMillis, "ms"), new Object[0]);
                        jUptimeMillis = jUptimeMillis11;
                    }
                    d.a(gdmOceanNetScene, str, aVar);
                    if (z10) {
                        long jUptimeMillis12 = SystemClock.uptimeMillis();
                        l.e("GdmCommonHeaderUtil", a50.a.d(com.alibaba.sky.auth.user.pojo.a.b("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("GdmSitUtil.addHeader cost "), jUptimeMillis12 - jUptimeMillis, "ms"), "getHeaderStr cost ", new Object[0]), jUptimeMillis12 - jUptimeMillis2, "ms"), new Object[0]);
                    }
                }
            } else {
                j10 = 0;
            }
        } catch (Exception e14) {
            e = e14;
            j10 = 0;
            strC = CodeInputView.EMPTY_TEXT;
        }
        str3 = strC;
        if (!TextUtils.isEmpty(str3)) {
            aVar.a("did", str3);
        }
        if (f14404b == null) {
            if (z10) {
                jUptimeMillis = SystemClock.uptimeMillis();
            }
            f14404b = com.aliexpress.service.utils.a.c(aEApp) + "x" + com.aliexpress.service.utils.a.b(aEApp);
            if (z10) {
                l.e("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("AndroidUtil.getDeviceWidth cost "), SystemClock.uptimeMillis() - jUptimeMillis, "ms"), new Object[0]);
            }
        }
        if (z10) {
            jUptimeMillis = SystemClock.uptimeMillis();
        }
        aVar.a("dm", b(Build.MODEL));
        if (z10) {
            l.e("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("encodeHeadInfo cost "), SystemClock.uptimeMillis() - jUptimeMillis, "ms"), new Object[0]);
        }
        if (b.f14407a > j10) {
            aVar.a("f", "1");
        }
        try {
            listD = GdmDnsDispatcher.c().d();
            if (listD != null && listD.size() > 0) {
                sb2 = new StringBuilder();
                while (i10 < listD.size()) {
                    sb2.append(listD.get(i10));
                    if (i10 != listD.size() - 1) {
                        sb2.append("|");
                    }
                }
                aVar.a("fip", sb2.toString());
            }
        } catch (Exception e15) {
            l.c("GdmCommonHeaderUtil", e15.toString(), new Object[0]);
        }
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2112574749")) {
            zC = ((Boolean) iSurgeon.surgeon$dispatch("2112574749", new Object[0])).booleanValue();
        } else {
            zC = y51.c.b().a().c();
        }
        if (zC) {
            aVar.a("isMock", "true");
        }
        iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-876249812")) {
            zH = ((Boolean) iSurgeon2.surgeon$dispatch("-876249812", new Object[0])).booleanValue();
        } else {
            zH = y51.c.b().a().h();
        }
        if (zH) {
            aVar.a("lowflow", "true");
        }
        str4 = com.aidc.immortal.a.f6249c;
        if (!x.c(str4)) {
            aVar.a("dia", str4);
        }
        if (z10) {
            jUptimeMillis = SystemClock.uptimeMillis();
        }
        if (p.h()) {
            arrayList = f14406d;
            if (!arrayList.contains(str2) && com.alibaba.aliexpress.gundam.init.b.m(str2) && !arrayList.contains(str2)) {
                arrayList.add(str2);
            }
        }
        if (!f14406d.contains(str2) && gdmOceanNetScene != null) {
            miniWua = gdmOceanNetScene.getMiniWua();
        }
        if (z10) {
            l.e("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("GdmSecurityGuardUtil.getMiniWua cost "), SystemClock.uptimeMillis() - jUptimeMillis, "ms"), new Object[0]);
        }
        if (!x.c(miniWua)) {
            aVar.a("mwua", miniWua);
        }
        if (z10) {
            jUptimeMillis = SystemClock.uptimeMillis();
        }
        c.c(gdmOceanNetScene, str, aVar);
        if (z10) {
            long jUptimeMillis13 = SystemClock.uptimeMillis();
            l.e("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("GdmMteeUtil.doFilter cost "), jUptimeMillis13 - jUptimeMillis, "ms"), new Object[0]);
            jUptimeMillis = jUptimeMillis13;
        }
        b.a(aVar);
        if (z10) {
            long jUptimeMillis14 = SystemClock.uptimeMillis();
            l.e("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("GdmEDMUtil.doFilter cost "), jUptimeMillis14 - jUptimeMillis, "ms"), new Object[0]);
            jUptimeMillis = jUptimeMillis14;
        }
        d.a(gdmOceanNetScene, str, aVar);
        if (z10) {
            long jUptimeMillis15 = SystemClock.uptimeMillis();
            l.e("GdmCommonHeaderUtil", a50.a.d(com.alibaba.sky.auth.user.pojo.a.b("GdmCommonHeaderUtil", a50.a.d(new StringBuilder("GdmSitUtil.addHeader cost "), jUptimeMillis15 - jUptimeMillis, "ms"), "getHeaderStr cost ", new Object[0]), jUptimeMillis15 - jUptimeMillis2, "ms"), new Object[0]);
        }
    }
}
