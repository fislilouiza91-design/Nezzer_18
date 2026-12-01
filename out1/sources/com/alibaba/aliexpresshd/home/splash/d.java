package com.alibaba.aliexpresshd.home.splash;

import android.os.Parcel;
import android.os.SystemClock;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import androidx.core.util.Pair;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.aliexpress.common.apibase.util.LanguageUtil;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f8365a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static SplashScreen.GlobalControl f8366b;

    public static boolean a(SplashScreen.Screen screen) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1716269973")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1716269973", new Object[]{screen})).booleanValue();
        }
        if (!SplashScreen.isAnimationListSplashType(screen.splashType)) {
            if (!SplashScreen.isOnBoardingSplashType(screen.splashType)) {
                return b(k(screen), screen.url);
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "616535650")) {
                return ((Boolean) iSurgeon2.surgeon$dispatch("616535650", new Object[]{screen})).booleanValue();
            }
            if (!gg.a.b().j()) {
                List<File> listN = n(screen);
                List<String> list = screen.images;
                if (list != null && list.size() == listN.size()) {
                    for (int i10 = 0; i10 < listN.size(); i10++) {
                        if (b(listN.get(i10), screen.images.get(i10))) {
                        }
                    }
                    return true;
                }
            }
            return false;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1373303349")) {
            return ((Boolean) iSurgeon3.surgeon$dispatch("1373303349", new Object[]{screen})).booleanValue();
        }
        if (!gg.a.b().i()) {
            boolean zE = gg.a.b().e();
            List<File> listM = m(screen, zE ? "downgradeImageUrl" : "gifUrl");
            List<File> listM2 = m(screen, "animationLinkImageUrl");
            List<SplashScreen.AnimationResource> list2 = screen.animationResources;
            if (list2 != null && list2.size() == listM.size() && screen.animationResources.size() == listM2.size()) {
                for (int i11 = 0; i11 < screen.animationResources.size(); i11++) {
                    SplashScreen.AnimationResource animationResource = screen.animationResources.get(i11);
                    String str = zE ? animationResource.downgradeImage : animationResource.url;
                    String str2 = screen.animationResources.get(i11).animationLinkImage;
                    if (b(listM.get(i11), str) && b(listM2.get(i11), str2)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static boolean b(File file, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-225996757")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-225996757", new Object[]{file, str})).booleanValue();
        }
        if (file != null && file.exists()) {
            try {
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    qe.a aVarA = qe.a.a(fileInputStream);
                    try {
                        fileInputStream.close();
                    } catch (Exception e10) {
                        com.aliexpress.service.utils.l.d("AESplash.SplashJob", e10, new Object[0]);
                    }
                    if (aVarA != null && aVarA.f15446a.equals(str)) {
                        com.aliexpress.service.utils.l.a("AESplash.SplashJob", "checkCacheExist return true", new Object[0]);
                        return true;
                    }
                } catch (OutOfMemoryError e11) {
                    com.aliexpress.service.utils.l.d("AESplash.SplashJob", e11, new Object[0]);
                }
            } catch (IOException e12) {
                com.aliexpress.service.utils.l.d("AESplash.SplashJob", e12, new Object[0]);
            }
        }
        com.aliexpress.service.utils.l.j("AESplash.SplashJob", "checkCacheExist return false", new Object[0]);
        return false;
    }

    public static File h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "445686895") ? (File) iSurgeon.surgeon$dispatch("445686895", new Object[0]) : new File(com.aidc.immortal.a.f6247a.getCacheDir(), "screen");
    }

    public static SplashScreen i() {
        Throwable th2;
        SplashScreen splashScreen;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1345646635")) {
            return (SplashScreen) iSurgeon.surgeon$dispatch("1345646635", new Object[0]);
        }
        SplashScreen splashScreen2 = null;
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            String appLanguage = LanguageUtil.getAppLanguage();
            byte[] bArrG = jb0.a.t().g(4, "splash", "splashData" + appLanguage);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            if (bArrG != null && bArrG.length > 0) {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.unmarshall(bArrG, 0, bArrG.length);
                parcelObtain.setDataPosition(0);
                splashScreen = new SplashScreen(parcelObtain);
                try {
                    parcelObtain.recycle();
                    splashScreen2 = splashScreen;
                } catch (Throwable th3) {
                    th2 = th3;
                    com.aliexpress.service.utils.l.b("AESplash.SplashJob", "getCacheSplash error", th2, new Object[0]);
                    splashScreen2 = splashScreen;
                }
            }
            long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime3;
            if (f8365a) {
                com.aliexpress.module.launcher.monitor.util.a.b("AESplash.SplashJob", "getCacheSplash, getBytes from DB cost: %s, get pojo cost: %s", new Object[]{Long.valueOf(jElapsedRealtime2), Long.valueOf(jElapsedRealtime4)});
            }
        } catch (Throwable th4) {
            SplashScreen splashScreen3 = splashScreen2;
            th2 = th4;
            splashScreen = splashScreen3;
        }
        f8365a = false;
        return splashScreen2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0239  */
    /* JADX WARN: Code duplicated, block: B:105:0x0250  */
    /* JADX WARN: Code duplicated, block: B:107:0x025e  */
    /* JADX WARN: Code duplicated, block: B:135:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:137:0x0303  */
    /* JADX WARN: Code duplicated, block: B:138:0x030c  */
    /* JADX WARN: Code duplicated, block: B:142:0x0273 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x023f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x007e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0082  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:45:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:60:0x0155  */
    /* JADX WARN: Code duplicated, block: B:63:0x0161  */
    /* JADX WARN: Code duplicated, block: B:66:0x016c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0170  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:81:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:87:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:94:0x020c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0212  */
    /* JADX WARN: Code duplicated, block: B:99:0x0231  */
    public static Pair<SplashScreen.Screen, SplashScreen.GlobalControl> j() {
        boolean z10;
        SplashScreen.Screen screen;
        List<SplashScreen.Screen> list;
        SplashScreen.Screen screen2;
        SplashScreen.Screen screen3;
        String str;
        boolean z11;
        String str2;
        long jCurrentTimeMillis;
        Pair<Boolean, String> pairJ;
        int iG;
        Map<String, Integer> map;
        Boolean bool;
        Iterator<SplashScreen.Screen> it;
        SplashScreen.Screen next;
        char c10;
        boolean zBooleanValue;
        String str3;
        long j10;
        List<String> list2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1218060839")) {
            return (Pair) iSurgeon.surgeon$dispatch("1218060839", new Object[0]);
        }
        if (!gg.a.b().h()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon2, "-1078848664")) {
                SplashScreen splashScreenI = i();
                com.aliexpress.service.utils.l.a("AESplash.SplashJob", "getNeedToShowScreenInner, splash: %s", new Object[]{splashScreenI});
                if (splashScreenI != null && (list = splashScreenI.screens) != null && list.size() > 0) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    Iterator<SplashScreen.Screen> it2 = splashScreenI.screens.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z10 = false;
                            com.aliexpress.service.utils.l.j("AESplash.SplashJob", "getNeedToShowScreenInner return null", new Object[0]);
                            screen = null;
                            break;
                        }
                        SplashScreen.Screen next2 = it2.next();
                        if (p(next2, jCurrentTimeMillis2)) {
                            z10 = false;
                            com.aliexpress.service.utils.l.a("AESplash.SplashJob", "getNeedToShowScreenInner return task: %s", new Object[]{next2});
                            screen = next2;
                            break;
                        }
                    }
                } else {
                    z10 = false;
                    com.aliexpress.service.utils.l.j("AESplash.SplashJob", "getNeedToShowScreenInner return null", new Object[0]);
                    screen = null;
                    break;
                }
            } else {
                screen = (SplashScreen.Screen) iSurgeon2.surgeon$dispatch("-1078848664", new Object[0]);
            }
            if (screen == null && ib0.a.c().a(String.valueOf(screen.id), z10) && a(screen)) {
                screen3 = screen;
            } else {
                if (gg.a.b().h()) {
                    screen2 = null;
                    b.a().n(null);
                } else {
                    screen2 = null;
                }
                screen3 = screen2;
            }
            return new Pair<>(screen3, f8366b);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1049547115")) {
            screen = (SplashScreen.Screen) iSurgeon3.surgeon$dispatch("1049547115", new Object[0]);
        } else {
            SplashScreen splashScreenI2 = i();
            StringBuilder sb2 = new StringBuilder("getNeedToShowScreenInnerV3, splash != null: ");
            sb2.append(splashScreenI2 != null);
            com.aliexpress.service.utils.l.a("AESplash.SplashJob", sb2.toString(), new Object[0]);
            if (splashScreenI2 == null) {
                str = "splash null";
            } else if (splashScreenI2.globalControl == null) {
                str = "splash.globalControl null";
            } else {
                List<SplashScreen.Screen> list3 = splashScreenI2.screens;
                if (list3 == null) {
                    str = "splash.screens null";
                } else {
                    if (list3.isEmpty()) {
                        str = "splash.screens isEmpty";
                    } else {
                        str = CodeInputView.EMPTY_TEXT;
                        z11 = true;
                    }
                    HashMap map2 = new HashMap();
                    if (splashScreenI2 == null) {
                        str2 = "null";
                    } else {
                        str2 = "not null";
                    }
                    map2.put("splash", str2);
                    map2.put("dataValid", String.valueOf(z11));
                    map2.put("reason", str);
                    ke.i.u(SplashScreen.track.TECH_INFO_DETAIL, map2);
                    if (z11) {
                        jCurrentTimeMillis = System.currentTimeMillis();
                        pairJ = b.a().j(jCurrentTimeMillis);
                        iG = b.a().g();
                        f8366b = splashScreenI2.globalControl;
                        if (pairJ.f1868a.booleanValue() || iG < splashScreenI2.globalControl.maxShowPerDay) {
                            map = new HashMap<>();
                            bool = pairJ.f1868a;
                            if (bool.booleanValue()) {
                                map = b.a().d();
                            }
                            it = splashScreenI2.screens.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if ("everyDay".equals(next.frequencyType)) {
                                        if (!TextUtils.isEmpty(next.abKey) || TextUtils.isEmpty(next.abValue)) {
                                            c10 = 0;
                                        } else {
                                            String strA = AEGlobalExperimentSDK.a.A(next.abKey);
                                            c10 = 0;
                                            com.aliexpress.service.utils.l.a("AESplash.SplashJob", "getNeedToShowScreenInnerV3, full ab task, abKey: %s, abValue: %s, sdkVal: %s", new Object[]{next.abKey, next.abValue, strA});
                                            if (!next.abValue.equals(strA)) {
                                                com.aliexpress.service.utils.l.j("AESplash.SplashJob", "getNeedToShowScreenInnerV3, abtest value not equals, skip task.id: %s", new Object[]{Long.valueOf(next.id)});
                                            }
                                        }
                                        if (SplashScreen.isOnBoardingSplashType(next.splashType)) {
                                            if (!gg.a.b().j()) {
                                                list2 = next.images;
                                                if (list2 != null || list2.size() < 2) {
                                                    Object[] objArr = new Object[1];
                                                    objArr[c10] = Long.valueOf(next.id);
                                                    com.aliexpress.service.utils.l.j("AESplash.SplashJob", "getNeedToShowScreenInnerV3, onBoardingSplashType, task.images size < 2, skip task.id: %s", objArr);
                                                } else {
                                                    long j11 = splashScreenI2.globalControl.onBoardingInterval;
                                                    long jB = b.a().b();
                                                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                                                    if (j11 > 0 && jB > 0 && jCurrentTimeMillis3 - jB < j11) {
                                                        Object[] objArr2 = new Object[1];
                                                        objArr2[c10] = Long.valueOf(next.id);
                                                        com.aliexpress.service.utils.l.j("AESplash.SplashJob", "getNeedToShowScreenInnerV3, onBoardingInterval limit, skip task.id: %s", objArr2);
                                                    } else if (!SplashScreen.isAnimationListSplashType(next.splashType)) {
                                                        zBooleanValue = bool.booleanValue();
                                                        str3 = pairJ.f1869b;
                                                        if (zBooleanValue) {
                                                            if (b.a().e(next.id, map) < next.frequency) {
                                                                Object[] objArr3 = new Object[1];
                                                                objArr3[c10] = next;
                                                                com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today has showed, return task: %s", objArr3);
                                                                o(str3, iG, map);
                                                                screen = next;
                                                            }
                                                        } else if (p(next, jCurrentTimeMillis)) {
                                                            Object[] objArr4 = new Object[1];
                                                            objArr4[c10] = next;
                                                            com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today didn't show, return task: %s", objArr4);
                                                            o(str3, iG, map);
                                                            screen = next;
                                                        }
                                                    } else if (!gg.a.b().i()) {
                                                        if (next.animationResources == null) {
                                                            Object[] objArr5 = new Object[1];
                                                            objArr5[c10] = Long.valueOf(next.id);
                                                            com.aliexpress.service.utils.l.j("AESplash.SplashJob", "getNeedToShowScreenInnerV3, animationListSplashType, task.animationResources null, skip task.id: %s", objArr5);
                                                        } else {
                                                            j10 = splashScreenI2.globalControl.animationSplashInterval;
                                                            long jC = b.a().c();
                                                            long jCurrentTimeMillis4 = System.currentTimeMillis();
                                                            if (j10 <= 0) {
                                                                if (bool.booleanValue()) {
                                                                    zBooleanValue = bool.booleanValue();
                                                                    str3 = pairJ.f1869b;
                                                                    if (zBooleanValue) {
                                                                        if (p(next, jCurrentTimeMillis)) {
                                                                            Object[] objArr6 = new Object[1];
                                                                            objArr6[c10] = next;
                                                                            com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today didn't show, return task: %s", objArr6);
                                                                            o(str3, iG, map);
                                                                            screen = next;
                                                                        }
                                                                    } else if (b.a().e(next.id, map) < next.frequency) {
                                                                        Object[] objArr7 = new Object[1];
                                                                        objArr7[c10] = next;
                                                                        com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today has showed, return task: %s", objArr7);
                                                                        o(str3, iG, map);
                                                                        screen = next;
                                                                    }
                                                                } else {
                                                                    zBooleanValue = bool.booleanValue();
                                                                    str3 = pairJ.f1869b;
                                                                    if (zBooleanValue) {
                                                                        if (p(next, jCurrentTimeMillis)) {
                                                                            Object[] objArr8 = new Object[1];
                                                                            objArr8[c10] = next;
                                                                            com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today didn't show, return task: %s", objArr8);
                                                                            o(str3, iG, map);
                                                                            screen = next;
                                                                        }
                                                                    } else if (b.a().e(next.id, map) < next.frequency) {
                                                                        Object[] objArr9 = new Object[1];
                                                                        objArr9[c10] = next;
                                                                        com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today has showed, return task: %s", objArr9);
                                                                        o(str3, iG, map);
                                                                        screen = next;
                                                                    }
                                                                }
                                                            } else if (bool.booleanValue()) {
                                                                zBooleanValue = bool.booleanValue();
                                                                str3 = pairJ.f1869b;
                                                                if (zBooleanValue) {
                                                                    if (p(next, jCurrentTimeMillis)) {
                                                                        Object[] objArr10 = new Object[1];
                                                                        objArr10[c10] = next;
                                                                        com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today didn't show, return task: %s", objArr10);
                                                                        o(str3, iG, map);
                                                                        screen = next;
                                                                    }
                                                                } else if (b.a().e(next.id, map) < next.frequency) {
                                                                    Object[] objArr11 = new Object[1];
                                                                    objArr11[c10] = next;
                                                                    com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today has showed, return task: %s", objArr11);
                                                                    o(str3, iG, map);
                                                                    screen = next;
                                                                }
                                                            } else {
                                                                zBooleanValue = bool.booleanValue();
                                                                str3 = pairJ.f1869b;
                                                                if (zBooleanValue) {
                                                                    if (p(next, jCurrentTimeMillis)) {
                                                                        Object[] objArr12 = new Object[1];
                                                                        objArr12[c10] = next;
                                                                        com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today didn't show, return task: %s", objArr12);
                                                                        o(str3, iG, map);
                                                                        screen = next;
                                                                    }
                                                                } else if (b.a().e(next.id, map) < next.frequency) {
                                                                    Object[] objArr13 = new Object[1];
                                                                    objArr13[c10] = next;
                                                                    com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today has showed, return task: %s", objArr13);
                                                                    o(str3, iG, map);
                                                                    screen = next;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (!SplashScreen.isAnimationListSplashType(next.splashType)) {
                                            zBooleanValue = bool.booleanValue();
                                            str3 = pairJ.f1869b;
                                            if (zBooleanValue) {
                                                if (p(next, jCurrentTimeMillis)) {
                                                    Object[] objArr14 = new Object[1];
                                                    objArr14[c10] = next;
                                                    com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today didn't show, return task: %s", objArr14);
                                                    o(str3, iG, map);
                                                    screen = next;
                                                }
                                            } else if (b.a().e(next.id, map) < next.frequency && p(next, jCurrentTimeMillis)) {
                                                Object[] objArr15 = new Object[1];
                                                objArr15[c10] = next;
                                                com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today has showed, return task: %s", objArr15);
                                                o(str3, iG, map);
                                                screen = next;
                                            }
                                        } else if (!gg.a.b().i()) {
                                            if (next.animationResources == null) {
                                                Object[] objArr16 = new Object[1];
                                                objArr16[c10] = Long.valueOf(next.id);
                                                com.aliexpress.service.utils.l.j("AESplash.SplashJob", "getNeedToShowScreenInnerV3, animationListSplashType, task.animationResources null, skip task.id: %s", objArr16);
                                            } else {
                                                j10 = splashScreenI2.globalControl.animationSplashInterval;
                                                long jC2 = b.a().c();
                                                long jCurrentTimeMillis5 = System.currentTimeMillis();
                                                if (j10 <= 0 && jC2 > 0 && jCurrentTimeMillis5 - jC2 < j10) {
                                                    Object[] objArr17 = new Object[1];
                                                    objArr17[c10] = Long.valueOf(next.id);
                                                    com.aliexpress.service.utils.l.j("AESplash.SplashJob", "getNeedToShowScreenInnerV3, animationSplashInterval limit, skip task.id: %s", objArr17);
                                                } else if (bool.booleanValue() || b.a().f(next.splashBizCode, map) < next.frequency) {
                                                    zBooleanValue = bool.booleanValue();
                                                    str3 = pairJ.f1869b;
                                                    if (zBooleanValue) {
                                                        if (p(next, jCurrentTimeMillis)) {
                                                            Object[] objArr18 = new Object[1];
                                                            objArr18[c10] = next;
                                                            com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today didn't show, return task: %s", objArr18);
                                                            o(str3, iG, map);
                                                            screen = next;
                                                        }
                                                    } else if (b.a().e(next.id, map) < next.frequency) {
                                                        Object[] objArr19 = new Object[1];
                                                        objArr19[c10] = next;
                                                        com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today has showed, return task: %s", objArr19);
                                                        o(str3, iG, map);
                                                        screen = next;
                                                    }
                                                } else {
                                                    Object[] objArr20 = new Object[1];
                                                    objArr20[c10] = Long.valueOf(next.id);
                                                    com.aliexpress.service.utils.l.j("AESplash.SplashJob", "getNeedToShowScreenInnerV3, splashBizCode limit, skip task.id: %s", objArr20);
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    com.aliexpress.service.utils.l.j("AESplash.SplashJob", "getNeedToShowScreenInnerV3, not found, return null", new Object[0]);
                                    screen = null;
                                }
                            }
                        } else {
                            com.aliexpress.service.utils.l.j("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today has showed && maxShowPerDay limit, return null", new Object[0]);
                        }
                    } else {
                        com.aliexpress.service.utils.l.j("AESplash.SplashJob", "getNeedToShowScreenInnerV3, %s, return null", new Object[]{str});
                    }
                    screen = null;
                }
            }
            z11 = false;
            HashMap map3 = new HashMap();
            if (splashScreenI2 == null) {
                str2 = "null";
            } else {
                str2 = "not null";
            }
            map3.put("splash", str2);
            map3.put("dataValid", String.valueOf(z11));
            map3.put("reason", str);
            ke.i.u(SplashScreen.track.TECH_INFO_DETAIL, map3);
            if (z11) {
                com.aliexpress.service.utils.l.j("AESplash.SplashJob", "getNeedToShowScreenInnerV3, %s, return null", new Object[]{str});
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
                pairJ = b.a().j(jCurrentTimeMillis);
                iG = b.a().g();
                f8366b = splashScreenI2.globalControl;
                if (pairJ.f1868a.booleanValue()) {
                }
                map = new HashMap<>();
                bool = pairJ.f1868a;
                if (bool.booleanValue()) {
                    map = b.a().d();
                }
                it = splashScreenI2.screens.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if ("everyDay".equals(next.frequencyType)) {
                            if (TextUtils.isEmpty(next.abKey)) {
                                c10 = 0;
                                if (SplashScreen.isOnBoardingSplashType(next.splashType)) {
                                    if (!SplashScreen.isAnimationListSplashType(next.splashType)) {
                                        zBooleanValue = bool.booleanValue();
                                        str3 = pairJ.f1869b;
                                        if (zBooleanValue) {
                                            if (p(next, jCurrentTimeMillis)) {
                                                Object[] objArr110 = new Object[1];
                                                objArr110[c10] = next;
                                                com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today didn't show, return task: %s", objArr110);
                                                o(str3, iG, map);
                                                screen = next;
                                            }
                                        } else if (b.a().e(next.id, map) < next.frequency) {
                                            Object[] objArr111 = new Object[1];
                                            objArr111[c10] = next;
                                            com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today has showed, return task: %s", objArr111);
                                            o(str3, iG, map);
                                            screen = next;
                                        }
                                    } else if (!gg.a.b().i()) {
                                        if (next.animationResources == null) {
                                            Object[] objArr112 = new Object[1];
                                            objArr112[c10] = Long.valueOf(next.id);
                                            com.aliexpress.service.utils.l.j("AESplash.SplashJob", "getNeedToShowScreenInnerV3, animationListSplashType, task.animationResources null, skip task.id: %s", objArr112);
                                        } else {
                                            j10 = splashScreenI2.globalControl.animationSplashInterval;
                                            long jC3 = b.a().c();
                                            long jCurrentTimeMillis6 = System.currentTimeMillis();
                                            if (j10 <= 0) {
                                                if (bool.booleanValue()) {
                                                    zBooleanValue = bool.booleanValue();
                                                    str3 = pairJ.f1869b;
                                                    if (zBooleanValue) {
                                                        if (p(next, jCurrentTimeMillis)) {
                                                            Object[] objArr113 = new Object[1];
                                                            objArr113[c10] = next;
                                                            com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today didn't show, return task: %s", objArr113);
                                                            o(str3, iG, map);
                                                            screen = next;
                                                        }
                                                    } else if (b.a().e(next.id, map) < next.frequency) {
                                                        Object[] objArr114 = new Object[1];
                                                        objArr114[c10] = next;
                                                        com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today has showed, return task: %s", objArr114);
                                                        o(str3, iG, map);
                                                        screen = next;
                                                    }
                                                } else {
                                                    zBooleanValue = bool.booleanValue();
                                                    str3 = pairJ.f1869b;
                                                    if (zBooleanValue) {
                                                        if (p(next, jCurrentTimeMillis)) {
                                                            Object[] objArr115 = new Object[1];
                                                            objArr115[c10] = next;
                                                            com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today didn't show, return task: %s", objArr115);
                                                            o(str3, iG, map);
                                                            screen = next;
                                                        }
                                                    } else if (b.a().e(next.id, map) < next.frequency) {
                                                        Object[] objArr116 = new Object[1];
                                                        objArr116[c10] = next;
                                                        com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today has showed, return task: %s", objArr116);
                                                        o(str3, iG, map);
                                                        screen = next;
                                                    }
                                                }
                                            } else if (bool.booleanValue()) {
                                                zBooleanValue = bool.booleanValue();
                                                str3 = pairJ.f1869b;
                                                if (zBooleanValue) {
                                                    if (p(next, jCurrentTimeMillis)) {
                                                        Object[] objArr117 = new Object[1];
                                                        objArr117[c10] = next;
                                                        com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today didn't show, return task: %s", objArr117);
                                                        o(str3, iG, map);
                                                        screen = next;
                                                    }
                                                } else if (b.a().e(next.id, map) < next.frequency) {
                                                    Object[] objArr118 = new Object[1];
                                                    objArr118[c10] = next;
                                                    com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today has showed, return task: %s", objArr118);
                                                    o(str3, iG, map);
                                                    screen = next;
                                                }
                                            } else {
                                                zBooleanValue = bool.booleanValue();
                                                str3 = pairJ.f1869b;
                                                if (zBooleanValue) {
                                                    if (p(next, jCurrentTimeMillis)) {
                                                        Object[] objArr119 = new Object[1];
                                                        objArr119[c10] = next;
                                                        com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today didn't show, return task: %s", objArr119);
                                                        o(str3, iG, map);
                                                        screen = next;
                                                    }
                                                } else if (b.a().e(next.id, map) < next.frequency) {
                                                    Object[] objArr1110 = new Object[1];
                                                    objArr1110[c10] = next;
                                                    com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today has showed, return task: %s", objArr1110);
                                                    o(str3, iG, map);
                                                    screen = next;
                                                }
                                            }
                                        }
                                    }
                                } else if (!gg.a.b().j()) {
                                    list2 = next.images;
                                    if (list2 != null) {
                                        Object[] objArr21 = new Object[1];
                                        objArr21[c10] = Long.valueOf(next.id);
                                        com.aliexpress.service.utils.l.j("AESplash.SplashJob", "getNeedToShowScreenInnerV3, onBoardingSplashType, task.images size < 2, skip task.id: %s", objArr21);
                                    } else {
                                        Object[] objArr22 = new Object[1];
                                        objArr22[c10] = Long.valueOf(next.id);
                                        com.aliexpress.service.utils.l.j("AESplash.SplashJob", "getNeedToShowScreenInnerV3, onBoardingSplashType, task.images size < 2, skip task.id: %s", objArr22);
                                    }
                                }
                            } else {
                                c10 = 0;
                                if (SplashScreen.isOnBoardingSplashType(next.splashType)) {
                                    if (!SplashScreen.isAnimationListSplashType(next.splashType)) {
                                        zBooleanValue = bool.booleanValue();
                                        str3 = pairJ.f1869b;
                                        if (zBooleanValue) {
                                            if (p(next, jCurrentTimeMillis)) {
                                                Object[] objArr1111 = new Object[1];
                                                objArr1111[c10] = next;
                                                com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today didn't show, return task: %s", objArr1111);
                                                o(str3, iG, map);
                                                screen = next;
                                            }
                                        } else if (b.a().e(next.id, map) < next.frequency) {
                                            Object[] objArr1112 = new Object[1];
                                            objArr1112[c10] = next;
                                            com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today has showed, return task: %s", objArr1112);
                                            o(str3, iG, map);
                                            screen = next;
                                        }
                                    } else if (!gg.a.b().i()) {
                                        if (next.animationResources == null) {
                                            Object[] objArr1113 = new Object[1];
                                            objArr1113[c10] = Long.valueOf(next.id);
                                            com.aliexpress.service.utils.l.j("AESplash.SplashJob", "getNeedToShowScreenInnerV3, animationListSplashType, task.animationResources null, skip task.id: %s", objArr1113);
                                        } else {
                                            j10 = splashScreenI2.globalControl.animationSplashInterval;
                                            long jC4 = b.a().c();
                                            long jCurrentTimeMillis7 = System.currentTimeMillis();
                                            if (j10 <= 0) {
                                                if (bool.booleanValue()) {
                                                    zBooleanValue = bool.booleanValue();
                                                    str3 = pairJ.f1869b;
                                                    if (zBooleanValue) {
                                                        if (p(next, jCurrentTimeMillis)) {
                                                            Object[] objArr1114 = new Object[1];
                                                            objArr1114[c10] = next;
                                                            com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today didn't show, return task: %s", objArr1114);
                                                            o(str3, iG, map);
                                                            screen = next;
                                                        }
                                                    } else if (b.a().e(next.id, map) < next.frequency) {
                                                        Object[] objArr1115 = new Object[1];
                                                        objArr1115[c10] = next;
                                                        com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today has showed, return task: %s", objArr1115);
                                                        o(str3, iG, map);
                                                        screen = next;
                                                    }
                                                } else {
                                                    zBooleanValue = bool.booleanValue();
                                                    str3 = pairJ.f1869b;
                                                    if (zBooleanValue) {
                                                        if (p(next, jCurrentTimeMillis)) {
                                                            Object[] objArr1116 = new Object[1];
                                                            objArr1116[c10] = next;
                                                            com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today didn't show, return task: %s", objArr1116);
                                                            o(str3, iG, map);
                                                            screen = next;
                                                        }
                                                    } else if (b.a().e(next.id, map) < next.frequency) {
                                                        Object[] objArr1117 = new Object[1];
                                                        objArr1117[c10] = next;
                                                        com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today has showed, return task: %s", objArr1117);
                                                        o(str3, iG, map);
                                                        screen = next;
                                                    }
                                                }
                                            } else if (bool.booleanValue()) {
                                                zBooleanValue = bool.booleanValue();
                                                str3 = pairJ.f1869b;
                                                if (zBooleanValue) {
                                                    if (p(next, jCurrentTimeMillis)) {
                                                        Object[] objArr1118 = new Object[1];
                                                        objArr1118[c10] = next;
                                                        com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today didn't show, return task: %s", objArr1118);
                                                        o(str3, iG, map);
                                                        screen = next;
                                                    }
                                                } else if (b.a().e(next.id, map) < next.frequency) {
                                                    Object[] objArr1119 = new Object[1];
                                                    objArr1119[c10] = next;
                                                    com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today has showed, return task: %s", objArr1119);
                                                    o(str3, iG, map);
                                                    screen = next;
                                                }
                                            } else {
                                                zBooleanValue = bool.booleanValue();
                                                str3 = pairJ.f1869b;
                                                if (zBooleanValue) {
                                                    if (p(next, jCurrentTimeMillis)) {
                                                        Object[] objArr11110 = new Object[1];
                                                        objArr11110[c10] = next;
                                                        com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today didn't show, return task: %s", objArr11110);
                                                        o(str3, iG, map);
                                                        screen = next;
                                                    }
                                                } else if (b.a().e(next.id, map) < next.frequency) {
                                                    Object[] objArr11111 = new Object[1];
                                                    objArr11111[c10] = next;
                                                    com.aliexpress.service.utils.l.e("AESplash.SplashJob", "getNeedToShowScreenInnerV3, today has showed, return task: %s", objArr11111);
                                                    o(str3, iG, map);
                                                    screen = next;
                                                }
                                            }
                                        }
                                    }
                                } else if (!gg.a.b().j()) {
                                    list2 = next.images;
                                    if (list2 != null) {
                                        Object[] objArr23 = new Object[1];
                                        objArr23[c10] = Long.valueOf(next.id);
                                        com.aliexpress.service.utils.l.j("AESplash.SplashJob", "getNeedToShowScreenInnerV3, onBoardingSplashType, task.images size < 2, skip task.id: %s", objArr23);
                                    } else {
                                        Object[] objArr24 = new Object[1];
                                        objArr24[c10] = Long.valueOf(next.id);
                                        com.aliexpress.service.utils.l.j("AESplash.SplashJob", "getNeedToShowScreenInnerV3, onBoardingSplashType, task.images size < 2, skip task.id: %s", objArr24);
                                    }
                                }
                            }
                        }
                    } else {
                        com.aliexpress.service.utils.l.j("AESplash.SplashJob", "getNeedToShowScreenInnerV3, not found, return null", new Object[0]);
                        screen = null;
                    }
                }
            }
            screen = null;
        }
        z10 = false;
        if (screen == null) {
            if (gg.a.b().h()) {
                screen2 = null;
                b.a().n(null);
            } else {
                screen2 = null;
            }
            screen3 = screen2;
        } else {
            if (gg.a.b().h()) {
                screen2 = null;
                b.a().n(null);
            } else {
                screen2 = null;
            }
            screen3 = screen2;
        }
        return new Pair<>(screen3, f8366b);
    }

    public static File k(SplashScreen.Screen screen) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-447443135") ? (File) iSurgeon.surgeon$dispatch("-447443135", new Object[]{screen}) : new File(h(), qe.b.a(screen.url));
    }

    public static File l(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1405428696") ? (File) iSurgeon.surgeon$dispatch("1405428696", new Object[]{str}) : new File(h(), qe.b.a(str));
    }

    public static List<File> m(SplashScreen.Screen screen, String str) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2057037842")) {
            return (List) iSurgeon.surgeon$dispatch("2057037842", new Object[]{screen, str});
        }
        ArrayList arrayList = new ArrayList();
        if (SplashScreen.isAnimationListSplashType(screen.splashType) && screen.animationResources != null) {
            for (int i10 = 0; i10 < screen.animationResources.size(); i10++) {
                switch (str) {
                    case "animationLinkImageUrl":
                        str2 = screen.animationResources.get(i10).animationLinkImage;
                        break;
                    case "downgradeImageUrl":
                        str2 = screen.animationResources.get(i10).downgradeImage;
                        break;
                    case "gifUrl":
                        str2 = screen.animationResources.get(i10).url;
                        break;
                    default:
                        str2 = CodeInputView.EMPTY_TEXT;
                        break;
                }
                arrayList.add(new File(h(), qe.b.a(str2)));
            }
        }
        return arrayList;
    }

    public static List<File> n(SplashScreen.Screen screen) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2006221949")) {
            return (List) iSurgeon.surgeon$dispatch("-2006221949", new Object[]{screen});
        }
        ArrayList arrayList = new ArrayList();
        if (SplashScreen.isOnBoardingSplashType(screen.splashType) && screen.images != null) {
            for (int i10 = 0; i10 < screen.images.size(); i10++) {
                arrayList.add(new File(h(), qe.b.a(screen.images.get(i10))));
            }
        }
        return arrayList;
    }

    public static void o(String str, int i10, Map<String, Integer> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1871688224")) {
            iSurgeon.surgeon$dispatch("-1871688224", new Object[]{str, Integer.valueOf(i10), map});
            return;
        }
        a aVar = new a();
        aVar.f8324a = null;
        aVar.f8325b = -1;
        aVar.f8326c = new HashMap();
        aVar.d(str);
        aVar.f(i10);
        aVar.e(map);
        b.a().n(aVar);
    }

    public static boolean p(SplashScreen.Screen screen, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-429441112")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-429441112", new Object[]{screen, Long.valueOf(j10)})).booleanValue();
        }
        return j10 >= screen.startTime && j10 <= screen.endTime;
    }

    public static void r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-591314436")) {
            iSurgeon.surgeon$dispatch("-591314436", new Object[0]);
        } else {
            hh0.a.a().f9321a.execute(new d());
        }
    }

    public final void c() throws Throwable {
        FileInputStream fileInputStream;
        Exception e10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1512627069")) {
            iSurgeon.surgeon$dispatch("-1512627069", new Object[]{this});
            return;
        }
        File[] fileArrListFiles = h().listFiles();
        if (fileArrListFiles != null) {
            int i10 = 0;
            while (i10 < fileArrListFiles.length) {
                FileInputStream fileInputStream2 = null;
                try {
                    fileInputStream = new FileInputStream(fileArrListFiles[i10]);
                    try {
                        try {
                            if (qe.a.a(fileInputStream).f15447b < System.currentTimeMillis()) {
                                fileArrListFiles[i10].delete();
                                i10--;
                            }
                            try {
                                fileInputStream.close();
                            } catch (IOException e11) {
                                com.aliexpress.service.utils.l.d("AESplash.SplashJob", e11, new Object[0]);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream2 = fileInputStream;
                            if (fileInputStream2 != null) {
                                try {
                                    fileInputStream2.close();
                                } catch (IOException e12) {
                                    com.aliexpress.service.utils.l.d("AESplash.SplashJob", e12, new Object[0]);
                                }
                            }
                            throw th;
                        }
                    } catch (Exception e13) {
                        e10 = e13;
                        com.aliexpress.service.utils.l.d("AESplash.SplashJob", e10, new Object[0]);
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e14) {
                                com.aliexpress.service.utils.l.d("AESplash.SplashJob", e14, new Object[0]);
                            }
                        }
                    }
                } catch (Exception e15) {
                    fileInputStream = null;
                    e10 = e15;
                } catch (Throwable th3) {
                    th = th3;
                }
                i10++;
            }
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-393407410")) {
            iSurgeon.surgeon$dispatch("-393407410", new Object[]{this});
            return;
        }
        String appLanguage = LanguageUtil.getAppLanguage();
        for (int i10 = 1; i10 < 4; i10++) {
            jb0.a.t().r(i10, "splash", "splashData" + appLanguage);
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-895028394")) {
            iSurgeon.surgeon$dispatch("-895028394", new Object[]{this});
            return;
        }
        File[] fileArrListFiles = h().listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (file.getName().endsWith(".tmp")) {
                file.delete();
                com.aliexpress.service.utils.l.e("AESplash.SplashJob", "delete:" + file.getPath(), new Object[0]);
            }
        }
    }

    public final void f() {
        List<SplashScreen.Screen> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-730094423")) {
            iSurgeon.surgeon$dispatch("-730094423", new Object[]{this, 40});
            return;
        }
        File[] fileArrListFiles = h().listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length <= 40) {
            return;
        }
        SplashScreen splashScreenI = i();
        HashMap map = new HashMap();
        if (splashScreenI != null && (list = splashScreenI.screens) != null) {
            for (SplashScreen.Screen screen : list) {
                map.put(qe.b.a(screen.url), screen);
            }
        }
        for (int i10 = 0; i10 < fileArrListFiles.length && fileArrListFiles.length > 40; i10++) {
            File file = fileArrListFiles[i10];
            if (!map.containsKey(file.getName())) {
                file.delete();
                com.aliexpress.service.utils.l.e("AESplash.SplashJob", "delete:" + file.getPath(), new Object[0]);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:90:0x024e  */
    /* JADX WARN: Code duplicated, block: B:92:0x025e  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    public final void g(SplashScreen splashScreen) throws Throwable {
        List<SplashScreen.Screen> list;
        boolean zBooleanValue;
        boolean zS;
        boolean zBooleanValue2;
        int i10 = 2;
        int i11 = 0;
        ?? r6 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1541488090")) {
            iSurgeon.surgeon$dispatch("-1541488090", new Object[]{this, splashScreen});
            return;
        }
        if (splashScreen == null || (list = splashScreen.screens) == null || list.size() <= 0) {
            return;
        }
        for (SplashScreen.Screen screen : splashScreen.screens) {
            com.aliexpress.service.utils.l.a("AESplash.SplashJob", "try downloadTasks, id:" + screen.id, new Object[i11]);
            if (!a(screen) && screen.endTime > System.currentTimeMillis()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1721306367")) {
                    Object[] objArr = new Object[i10];
                    objArr[i11] = this;
                    objArr[r6] = screen;
                    ((Boolean) iSurgeon2.surgeon$dispatch("-1721306367", objArr)).booleanValue();
                } else if (!SplashScreen.isOnBoardingSplashType(screen.splashType)) {
                    if (SplashScreen.isAnimationListSplashType(screen.splashType)) {
                        if (!gg.a.b().i()) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "599333025")) {
                                Object[] objArr2 = new Object[i10];
                                objArr2[i11] = this;
                                objArr2[r6] = screen;
                                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("599333025", objArr2)).booleanValue();
                            } else {
                                boolean zE = gg.a.b().e();
                                List<File> listM = m(screen, zE ? "downgradeImageUrl" : "gifUrl");
                                List<File> listM2 = m(screen, "animationLinkImageUrl");
                                List<SplashScreen.AnimationResource> list2 = screen.animationResources;
                                if (list2 != null && list2.size() == listM.size() && screen.animationResources.size() == listM2.size()) {
                                    boolean z10 = true;
                                    for (int i12 = 0; i12 < screen.animationResources.size(); i12++) {
                                        SplashScreen.AnimationResource animationResource = screen.animationResources.get(i12);
                                        String str = zE ? animationResource.downgradeImage : animationResource.url;
                                        String str2 = screen.animationResources.get(i12).animationLinkImage;
                                        File file = listM.get(i12);
                                        File file2 = listM2.get(i12);
                                        boolean zS2 = s(screen.endTime, str, file);
                                        boolean zS3 = s(screen.endTime, str2, file2);
                                        if (z10 && !zS2 && !zS3) {
                                            z10 = false;
                                        }
                                    }
                                    String str3 = screen.bottomLogo;
                                    File fileL = l(str3);
                                    if (z10 && s(screen.endTime, str3, fileL)) {
                                        zBooleanValue = true;
                                    }
                                } else {
                                    com.aliexpress.service.utils.l.j("AESplash.SplashJob", "downLoadTaskForAnimationListSplash, return false, id:" + screen.id, new Object[0]);
                                }
                                zBooleanValue = false;
                            }
                            if (zBooleanValue) {
                                ib0.a.c().u(String.valueOf(screen.id), true);
                            }
                        }
                    }
                    zS = s(screen.endTime, screen.url, k(screen));
                    StringBuilder sbA = sf.g.a("downLoadTask, return ", ", id:", zS);
                    sbA.append(screen.id);
                    sbA.append(", url: ");
                    sbA.append(screen.url);
                    com.aliexpress.service.utils.l.e("AESplash.SplashJob", sbA.toString(), new Object[0]);
                    if (zS) {
                        ib0.a.c().u(String.valueOf(screen.id), true);
                    }
                } else if (!gg.a.b().j()) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1318905718")) {
                        Object[] objArr3 = new Object[i10];
                        objArr3[i11] = this;
                        objArr3[r6] = screen;
                        zBooleanValue2 = ((Boolean) iSurgeon4.surgeon$dispatch("1318905718", objArr3)).booleanValue();
                    } else {
                        List<File> listN = n(screen);
                        List<String> list3 = screen.images;
                        if (list3 == null || list3.size() != listN.size()) {
                            com.aliexpress.service.utils.l.j("AESplash.SplashJob", "downLoadTaskForOnBoardingSplash, return false, id:" + screen.id, new Object[i11]);
                            zBooleanValue2 = false;
                        } else {
                            boolean z11 = true;
                            for (int i13 = 0; i13 < listN.size(); i13 += r6) {
                                boolean zS4 = s(screen.endTime, screen.images.get(i13), listN.get(i13));
                                if (z11 && !zS4) {
                                    z11 = false;
                                }
                            }
                            StringBuilder sbA2 = sf.g.a("downLoadTaskForOnBoardingSplash, return ", ", id:", z11);
                            sbA2.append(screen.id);
                            sbA2.append(", url: ");
                            sbA2.append(screen.url);
                            com.aliexpress.service.utils.l.e("AESplash.SplashJob", sbA2.toString(), new Object[i11]);
                            zBooleanValue2 = z11;
                        }
                    }
                    if (zBooleanValue2) {
                        ib0.a.c().u(String.valueOf(screen.id), (boolean) r6);
                    } else {
                        zS = s(screen.endTime, screen.url, k(screen));
                        StringBuilder sbA3 = sf.g.a("downLoadTask, return ", ", id:", zS);
                        sbA3.append(screen.id);
                        sbA3.append(", url: ");
                        sbA3.append(screen.url);
                        com.aliexpress.service.utils.l.e("AESplash.SplashJob", sbA3.toString(), new Object[0]);
                        if (zS) {
                            ib0.a.c().u(String.valueOf(screen.id), true);
                        }
                    }
                }
            }
            i10 = 2;
            i11 = 0;
            r6 = 1;
        }
    }

    public final boolean q(InputStream inputStream, File file, String str, long j10) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "296167549")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("296167549", new Object[]{this, inputStream, file, str, Long.valueOf(j10)})).booleanValue();
        }
        File file2 = new File(file.getPath() + ".tmp");
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                File parentFile = file2.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                if (!file2.createNewFile()) {
                    file2.delete();
                    file2.createNewFile();
                }
                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file2), AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED);
                try {
                    qe.a aVar = new qe.a(str);
                    aVar.f15447b = j10;
                    aVar.b(bufferedOutputStream2);
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i10 = inputStream.read(bArr);
                        if (i10 == -1) {
                            break;
                        }
                        bufferedOutputStream2.write(bArr, 0, i10);
                    }
                    bufferedOutputStream2.flush();
                    bufferedOutputStream2.close();
                    if (file2.exists()) {
                        Map map = Collections.EMPTY_MAP;
                        file2.renameTo(file);
                        com.aliexpress.service.utils.l.e("AESplash.SplashJob", "download splash:" + str, new Object[0]);
                        return true;
                    }
                } catch (Exception e10) {
                    e = e10;
                    bufferedOutputStream = bufferedOutputStream2;
                    com.aliexpress.service.utils.l.d("AESplash.SplashJob", e, new Object[0]);
                    if (bufferedOutputStream != null) {
                        bufferedOutputStream.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedOutputStream = bufferedOutputStream2;
                    if (bufferedOutputStream != null) {
                        bufferedOutputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e11) {
            e = e11;
        }
        return false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1139726360")) {
            iSurgeon.surgeon$dispatch("1139726360", new Object[]{this});
            return;
        }
        synchronized (d.class) {
            com.aliexpress.service.utils.l.a("AESplash.SplashJob", "SplashJob running", new Object[0]);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "598137666")) {
                iSurgeon2.surgeon$dispatch("598137666", new Object[]{this});
            } else {
                File fileH = h();
                if (fileH.exists() && !fileH.isDirectory()) {
                    fileH.delete();
                }
                if (!fileH.exists()) {
                    fileH.mkdir();
                }
            }
            try {
                d();
                e();
                c();
                f();
            } catch (Exception e10) {
                com.aliexpress.service.utils.l.d("AESplash.SplashJob", e10, new Object[0]);
            }
            try {
                t();
                g(i());
                c();
            } catch (Exception e11) {
                com.aliexpress.service.utils.l.d("AESplash.SplashJob", e11, new Object[0]);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x015d A[LOOP:0: B:7:0x002b->B:113:0x015d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x0170 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x0164 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x015b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:? A[SYNTHETIC] */
    public final boolean s(long j10, String str, File file) throws Throwable {
        URL url;
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        boolean zBooleanValue;
        Throwable th2;
        String str2 = str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "340573959")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("340573959", new Object[]{this, str2, file, Long.valueOf(j10)})).booleanValue();
        }
        int i10 = 0;
        while (i10 <= 3) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "575599834")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("575599834", new Object[]{this, str2, file, Long.valueOf(j10)})).booleanValue();
            } else {
                InputStream inputStream2 = null;
                try {
                    url = new URL(str2.startsWith(WVUtils.URL_SEPARATOR) ? "https:".concat(str2) : str2);
                } catch (MalformedURLException e10) {
                    com.aliexpress.service.utils.l.d("AESplash.SplashJob", e10, new Object[0]);
                    url = null;
                }
                try {
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                    try {
                        try {
                            httpURLConnection.setConnectTimeout(3000);
                            httpURLConnection.setDoInput(true);
                            if (httpURLConnection.getResponseCode() == 200) {
                                inputStream = httpURLConnection.getInputStream();
                                if (inputStream != null) {
                                    try {
                                        try {
                                            boolean zQ = q(inputStream, file, str2, j10);
                                            try {
                                                inputStream.close();
                                            } catch (Exception e11) {
                                                com.aliexpress.service.utils.l.d("AESplash.SplashJob", e11, new Object[0]);
                                            }
                                            try {
                                                httpURLConnection.disconnect();
                                            } catch (Exception e12) {
                                                com.aliexpress.service.utils.l.d("AESplash.SplashJob", e12, new Object[0]);
                                            }
                                            zBooleanValue = zQ;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            th2 = th;
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Exception e13) {
                                                    com.aliexpress.service.utils.l.d("AESplash.SplashJob", e13, new Object[0]);
                                                }
                                            }
                                            if (httpURLConnection != null) {
                                                throw th2;
                                            }
                                            try {
                                                httpURLConnection.disconnect();
                                                throw th2;
                                            } catch (Exception e14) {
                                                com.aliexpress.service.utils.l.d("AESplash.SplashJob", e14, new Object[0]);
                                                throw th2;
                                            }
                                        }
                                    } catch (IOException e15) {
                                        e = e15;
                                        inputStream2 = inputStream;
                                        com.aliexpress.service.utils.l.d("AESplash.SplashJob", e, new Object[0]);
                                        if (inputStream2 != null) {
                                            try {
                                                inputStream2.close();
                                            } catch (Exception e16) {
                                                com.aliexpress.service.utils.l.d("AESplash.SplashJob", e16, new Object[0]);
                                            }
                                        }
                                        if (httpURLConnection != null) {
                                            try {
                                                httpURLConnection.disconnect();
                                            } catch (Exception e17) {
                                                com.aliexpress.service.utils.l.d("AESplash.SplashJob", e17, new Object[0]);
                                            }
                                        }
                                        zBooleanValue = false;
                                    } catch (Exception e18) {
                                        e = e18;
                                        inputStream2 = inputStream;
                                        com.aliexpress.service.utils.l.d("AESplash.SplashJob", e, new Object[0]);
                                        if (inputStream2 != null) {
                                            try {
                                                inputStream2.close();
                                            } catch (Exception e19) {
                                                com.aliexpress.service.utils.l.d("AESplash.SplashJob", e19, new Object[0]);
                                            }
                                        }
                                        if (httpURLConnection != null) {
                                            try {
                                                httpURLConnection.disconnect();
                                            } catch (Exception e20) {
                                                com.aliexpress.service.utils.l.d("AESplash.SplashJob", e20, new Object[0]);
                                            }
                                        }
                                        zBooleanValue = false;
                                    } catch (OutOfMemoryError e21) {
                                        e = e21;
                                        OutOfMemoryError outOfMemoryError = e;
                                        try {
                                            Thread.sleep(200L);
                                        } catch (InterruptedException e22) {
                                            com.aliexpress.service.utils.l.d("AESplash.SplashJob", e22, new Object[0]);
                                        }
                                        com.aliexpress.service.utils.l.d("AESplash.SplashJob", outOfMemoryError, new Object[0]);
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Exception e23) {
                                                com.aliexpress.service.utils.l.d("AESplash.SplashJob", e23, new Object[0]);
                                            }
                                        }
                                        if (httpURLConnection != null) {
                                            try {
                                                httpURLConnection.disconnect();
                                            } catch (Exception e24) {
                                                com.aliexpress.service.utils.l.d("AESplash.SplashJob", e24, new Object[0]);
                                            }
                                        }
                                        zBooleanValue = false;
                                        if (zBooleanValue) {
                                            return true;
                                        }
                                        i10++;
                                        str2 = str;
                                    }
                                } else {
                                    inputStream2 = inputStream;
                                }
                            }
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                } catch (Exception e25) {
                                    com.aliexpress.service.utils.l.d("AESplash.SplashJob", e25, new Object[0]);
                                }
                            }
                            try {
                                httpURLConnection.disconnect();
                            } catch (Exception e26) {
                                com.aliexpress.service.utils.l.d("AESplash.SplashJob", e26, new Object[0]);
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream = null;
                            th2 = th;
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (httpURLConnection != null) {
                                throw th2;
                            }
                            httpURLConnection.disconnect();
                            throw th2;
                        }
                    } catch (IOException e27) {
                        e = e27;
                    } catch (Exception e28) {
                        e = e28;
                    } catch (OutOfMemoryError e29) {
                        e = e29;
                        inputStream = null;
                    }
                } catch (IOException e30) {
                    e = e30;
                    httpURLConnection = null;
                } catch (Exception e31) {
                    e = e31;
                    httpURLConnection = null;
                } catch (OutOfMemoryError e32) {
                    e = e32;
                    inputStream = null;
                    httpURLConnection = null;
                } catch (Throwable th5) {
                    th = th5;
                    inputStream = null;
                    httpURLConnection = null;
                }
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                return true;
            }
            i10++;
            str2 = str;
        }
        return false;
    }

    public final void t() {
        SplashScreen splashScreen;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1593784937")) {
            iSurgeon.surgeon$dispatch("-1593784937", new Object[]{this});
            return;
        }
        SplashScreen splashScreenI = i();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-487889332")) {
            splashScreen = (SplashScreen) iSurgeon2.surgeon$dispatch("-487889332", new Object[]{this});
        } else {
            try {
                c cVar = new c();
                cVar.b(ne.a.c(com.aidc.immortal.a.f6247a));
                cVar.c(LanguageUtil.getAppLanguage());
                cVar.d();
                splashScreen = (SplashScreen) cVar.request();
            } catch (Throwable th2) {
                com.aliexpress.service.utils.l.d("AESplash.SplashJob", th2, new Object[0]);
                splashScreen = null;
            }
        }
        boolean z10 = (splashScreenI == null && splashScreen != null) || !(splashScreen == null || splashScreenI == null || splashScreen.updateTime == splashScreenI.updateTime);
        StringBuilder sbA = sf.g.a("updateSplash, needUpdateCache: ", ", cacheSplash == null: ", z10);
        sbA.append(splashScreenI == null);
        sbA.append(", splash == null: ");
        sbA.append(splashScreen == null);
        sbA.append(", cacheUpdateTime: ");
        sbA.append(splashScreenI == null ? "null" : Long.valueOf(splashScreenI.updateTime));
        sbA.append(", onlineUpdateTime: ");
        sbA.append(splashScreen != null ? Long.valueOf(splashScreen.updateTime) : "null");
        com.aliexpress.service.utils.l.a("AESplash.SplashJob", sbA.toString(), new Object[0]);
        if (z10) {
            StringBuilder sb2 = new StringBuilder();
            for (SplashScreen.Screen screen : splashScreen.screens) {
                if (screen != null) {
                    sb2.append(screen.id);
                    sb2.append(",");
                    if (gg.a.b().h() && !"everyDay".equals(screen.frequencyType)) {
                        screen.frequencyType = "everyDay";
                        com.aliexpress.service.utils.l.j("AESplash.SplashJob", "updateSplash, set screen.frequencyType to everyDay, screen.id: " + screen.id, new Object[0]);
                    }
                }
            }
            com.aliexpress.service.utils.l.a("AESplash.SplashJob", "updateSplash, try put splash to CacheService, screen ids: " + ((Object) sb2), new Object[0]);
            String appLanguage = LanguageUtil.getAppLanguage();
            Parcel parcelObtain = Parcel.obtain();
            splashScreen.writeToParcel(parcelObtain, 0);
            jb0.a.t().l(4, "splash", parcelObtain.marshall(), android.taobao.windvane.embed.a.c("splashData", appLanguage));
            parcelObtain.recycle();
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                for (SplashScreen.Screen screen2 : splashScreen.screens) {
                    if (screen2 != null) {
                        Map<String, String> trackParams = SplashScreen.getTrackParams(screen2);
                        trackParams.put("cacheTime", String.valueOf(jCurrentTimeMillis));
                        ke.i.u(SplashScreen.track.SILENT_CACHE, trackParams);
                    }
                }
            } catch (Throwable th3) {
                com.aliexpress.service.utils.l.b("AESplash.SplashJob", "updateSplash, silent cache track error", th3, new Object[0]);
            }
        }
    }
}
