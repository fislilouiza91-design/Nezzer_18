package gg;

import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.update.service.IUpdateService;
import com.aliexpress.service.utils.l;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;
import x40.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f13599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f13600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f13601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f13602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f13603e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f13604f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f13605g;

    /* JADX INFO: renamed from: gg.a$a, reason: collision with other inner class name */
    public class C0126a implements OConfigListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void onConfigUpdate(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "679201609")) {
                iSurgeon.surgeon$dispatch("679201609", new Object[]{this, str, map});
            } else if ("ae_splash_screen".equals(str)) {
                a.l(true);
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f13606a = new a();
    }

    public a() {
        boolean zI;
        int i10;
        try {
            zI = c.a.i("openSplashMotion", true);
        } catch (Exception unused) {
            zI = false;
        }
        this.f13604f = zI;
        this.f13605g = d("enable_home_guess_you_like_motion", true);
        this.f13599a = d("enable_on_boarding_splash", true);
        this.f13600b = d("enable_animation_list_splash", true);
        this.f13603e = d("enable_animation_list_splash_show_gif", false);
        try {
            i10 = Integer.parseInt(a());
        } catch (Exception e10) {
            l.c("AESplash.SplashABFeature", a8.a.a("getConfigValue occur error, ", e10), new Object[0]);
            i10 = 58;
        }
        boolean zD = d("optimize_bitmap_load_perf", true);
        boolean zD2 = d("is_downgrade_animation_list_splash", true);
        IUpdateService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IUpdateService.class);
        if (serviceInstance != null) {
            int deviceLevel = serviceInstance.getDeviceLevel();
            l.a("AESplash.SplashABFeature", androidx.appcompat.view.menu.c.a(deviceLevel, "constructor, device level: "), new Object[0]);
            if (deviceLevel == 0) {
                zD = false;
            } else if (deviceLevel == 1) {
                int deviceScore = serviceInstance.getDeviceScore();
                l.a("AESplash.SplashABFeature", androidx.appcompat.view.menu.c.a(deviceScore, "constructor, device level == 1, score: "), new Object[0]);
                zD = deviceScore > 56 ? false : zD;
                if (deviceScore > i10) {
                }
            }
            zD2 = false;
        }
        this.f13602d = zD2;
        this.f13601c = zD;
        l.e("AESplash.SplashABFeature", "constructor, isEnableV3Logic: true, isEnableHomeFloorMotion: %s, isEnableHomeGuessYouLikeMotion: %s, showOnBoardingSplash: %s, optimizeBitmapLoadPerf: %s", new Object[]{Boolean.valueOf(this.f13604f), Boolean.valueOf(this.f13605g), Boolean.valueOf(this.f13599a), Boolean.valueOf(zD)});
        l(false);
        OrangeConfig.getInstance().registerListener(new String[]{"ae_splash_screen"}, new C0126a(), false);
    }

    public static a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-100047666") ? (a) iSurgeon.surgeon$dispatch("-100047666", new Object[0]) : b.f13606a;
    }

    public static SharedPreferences c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "252629954") ? (SharedPreferences) iSurgeon.surgeon$dispatch("252629954", new Object[0]) : com.aidc.immortal.a.f6247a.getSharedPreferences("ae_sp_for_splash_screen_ab_feature", 0);
    }

    public static void l(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-856362806")) {
            iSurgeon.surgeon$dispatch("-856362806", new Object[]{Boolean.valueOf(z10)});
            return;
        }
        Map configs = OrangeConfig.getInstance().getConfigs("ae_splash_screen");
        l.a("AESplash.SplashABFeature", "saveConfig, map: " + configs + ", isUpdate: " + z10, new Object[0]);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-57384271")) {
            iSurgeon2.surgeon$dispatch("-57384271", new Object[]{configs});
            return;
        }
        if (configs != null) {
            try {
                if (configs.isEmpty()) {
                    return;
                }
                SharedPreferences.Editor editorEdit = c().edit();
                for (Map.Entry entry : configs.entrySet()) {
                    if (entry != null && entry.getKey() != null && entry.getValue() != null) {
                        editorEdit.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                editorEdit.apply();
            } catch (Throwable th2) {
                l.d("AESplash.SplashABFeature", th2, new Object[0]);
            }
        }
    }

    public final String a() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-293245956")) {
            return (String) iSurgeon.surgeon$dispatch("-293245956", new Object[]{this, "gif_downgrade_score", "58"});
        }
        try {
            string = c().getString("gif_downgrade_score", "58");
        } catch (Exception e10) {
            l.c("AESplash.SplashABFeature", a8.a.a("getConfigValue occur error, ", e10), new Object[0]);
            string = "58";
        }
        l.a("AESplash.SplashABFeature", "getConfigValue, spKey: %s, defVal: %s, result: %s", new Object[]{"gif_downgrade_score", "58", string});
        return string;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
    
        r5 = r10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d(java.lang.String r9, boolean r10) {
        /*
            r8 = this;
            r0 = 2
            r1 = 1
            r2 = 3
            r3 = 0
            java.lang.String r4 = "AESplash.SplashABFeature"
            com.alibaba.surgeon.bridge.ISurgeon r5 = gg.a.$surgeonFlag
            java.lang.String r6 = "-1403374885"
            boolean r7 = com.alibaba.surgeon.instrument.InstrumentAPI.support(r5, r6)
            if (r7 == 0) goto L27
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r2[r3] = r8
            r2[r1] = r9
            r2[r0] = r10
            java.lang.Object r9 = r5.surgeon$dispatch(r6, r2)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            return r9
        L27:
            android.content.SharedPreferences r5 = c()     // Catch: java.lang.Exception -> L3f
            java.lang.String r6 = java.lang.String.valueOf(r10)     // Catch: java.lang.Exception -> L3f
            java.lang.String r5 = r5.getString(r9, r6)     // Catch: java.lang.Exception -> L3f
            if (r10 == 0) goto L41
            java.lang.String r6 = "false"
            boolean r5 = r6.equalsIgnoreCase(r5)     // Catch: java.lang.Exception -> L3f
            if (r5 == 0) goto L54
            r5 = 0
            goto L55
        L3f:
            r5 = move-exception
            goto L49
        L41:
            java.lang.String r6 = "true"
            boolean r5 = r6.equalsIgnoreCase(r5)     // Catch: java.lang.Exception -> L3f
            goto L55
        L49:
            java.lang.String r6 = "isConfigOpen occur error, "
            java.lang.String r5 = a8.a.a(r6, r5)
            java.lang.Object[] r6 = new java.lang.Object[r3]
            com.aliexpress.service.utils.l.c(r4, r5, r6)
        L54:
            r5 = r10
        L55:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r5)
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r2[r3] = r9
            r2[r1] = r10
            r2[r0] = r6
            java.lang.String r9 = "isConfigOpen, spKey: %s, defVal: %s, result: %s"
            com.aliexpress.service.utils.l.a(r4, r9, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: gg.a.d(java.lang.String, boolean):boolean");
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1376067887")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1376067887", new Object[]{this})).booleanValue();
        }
        if (this.f13603e) {
            return false;
        }
        return this.f13602d;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "324017007") ? ((Boolean) iSurgeon.surgeon$dispatch("324017007", new Object[]{this})).booleanValue() : this.f13604f;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1307818196") ? ((Boolean) iSurgeon.surgeon$dispatch("-1307818196", new Object[]{this})).booleanValue() : this.f13605g;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1131209041")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1131209041", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "530543978") ? ((Boolean) iSurgeon.surgeon$dispatch("530543978", new Object[]{this})).booleanValue() : true ^ this.f13600b;
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1609495581") ? ((Boolean) iSurgeon.surgeon$dispatch("1609495581", new Object[]{this})).booleanValue() : true ^ this.f13599a;
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1502206094") ? ((Boolean) iSurgeon.surgeon$dispatch("-1502206094", new Object[]{this})).booleanValue() : this.f13601c;
    }
}
