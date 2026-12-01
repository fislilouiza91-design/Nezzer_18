package x40;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import o40.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f72747a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ArrayList f72748b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f72749c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f72750d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final LinkedHashSet f72751e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final String f72752f = "isHomeEnableCoinCount";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final String f72753g = "isEnableAccessibility";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final String f72754h = "ae_android_biz_home_v2";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final String f72755i = "isCacheRenderAsync";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final String f72756j = "isEnableMeasureErrorLogUpload";

    static {
        OrangeConfig.getInstance().registerListener(new String[]{"ae_android_biz_home_v2"}, new b(), true);
    }

    public static void a(String str, Map map) {
        Map<String, String> configs;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1970662362")) {
            iSurgeon.surgeon$dispatch("-1970662362", new Object[]{str, map});
            return;
        }
        c cVar = f72747a;
        try {
            if (i.a(cVar.b(), str) && (configs = OrangeConfig.getInstance().getConfigs(str)) != null) {
                for (String str2 : f72748b) {
                    String str3 = configs.get(str2);
                    if (str3 != null) {
                        boolean zEquals = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(str3);
                        String strL = cVar.l(str2);
                        if (MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(str3.toString()) || "false".equals(str3.toString())) {
                            if (!f72751e.contains(strL)) {
                                f72749c.put(strL, Boolean.valueOf(zEquals));
                            }
                            f.f72800d.j(strL, zEquals);
                        } else {
                            f72750d.put(strL, str3);
                            f.f72800d.o(strL, str3);
                        }
                        h hVar = h.f63776a;
                        String strH = cVar.h();
                        if (hVar.c()) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(strH);
                            sb2.append(": ");
                            sb2.append("onConfig update " + strL + " = " + zEquals);
                            System.out.println((Object) sb2.toString());
                            if (hVar.d()) {
                                hVar.a().add("onConfig update " + strL + " = " + zEquals);
                            }
                        }
                    }
                }
            }
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1491881044") ? (String) iSurgeon.surgeon$dispatch("-1491881044", new Object[]{this}) : f72754h;
    }

    public final int c(@NotNull String str, int i12) {
        String strG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-971493327")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-971493327", new Object[]{this, str, Integer.valueOf(i12)})).intValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        String str2 = "";
        if (InstrumentAPI.support(iSurgeon2, "-414268589")) {
            str2 = (String) iSurgeon2.surgeon$dispatch("-414268589", new Object[]{this, str, ""});
        } else {
            try {
                ArrayList arrayList = f72748b;
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
                c cVar = f72747a;
                String strL = cVar.l(str);
                LinkedHashMap linkedHashMap = f72750d;
                if (TextUtils.isEmpty((CharSequence) linkedHashMap.get(strL))) {
                    String config = OrangeConfig.getInstance().getConfig(cVar.b(), str, null);
                    if (config != null) {
                        linkedHashMap.put(strL, config);
                        h hVar = h.f63776a;
                        String strH = cVar.h();
                        if (hVar.c()) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(strH);
                            sb2.append(": ");
                            sb2.append("homeOrange config " + str + " result = " + ((Object) config));
                            System.out.println((Object) sb2.toString());
                            if (hVar.d()) {
                                hVar.a().add("homeOrange config " + str + " result = " + ((Object) config));
                            }
                        }
                        str2 = config;
                    } else {
                        strG = f.f72800d.g(strL, "");
                        i.e(strG, "HomePrefManager.getString(prefKey, value)");
                        str2 = strG;
                    }
                } else {
                    strG = (String) linkedHashMap.get(strL);
                    if (strG != null) {
                        str2 = strG;
                    }
                }
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return i12;
        }
        try {
            i12 = Integer.parseInt(str2);
            Result.m197constructorimpl(l.f58020a);
            return i12;
        } catch (Throwable th3) {
            Result.m197constructorimpl(kotlin.g.a(th3));
            return i12;
        }
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1226879578") ? (String) iSurgeon.surgeon$dispatch("-1226879578", new Object[]{this}) : f72756j;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1561010662") ? (String) iSurgeon.surgeon$dispatch("1561010662", new Object[]{this}) : f72755i;
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1672867779") ? (String) iSurgeon.surgeon$dispatch("-1672867779", new Object[]{this}) : f72753g;
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-577891352") ? (String) iSurgeon.surgeon$dispatch("-577891352", new Object[]{this}) : f72752f;
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-598151216") ? (String) iSurgeon.surgeon$dispatch("-598151216", new Object[]{this}) : "HomeFakeOrangeUtils";
    }

    public final boolean i(@NotNull String key, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2040265881")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2040265881", new Object[]{this, key, Boolean.valueOf(z12)})).booleanValue();
        }
        i.f(key, "key");
        return j(key, z12, false);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006f A[Catch: all -> 0x006c, TryCatch #0 {all -> 0x006c, blocks: (B:10:0x0045, B:12:0x004d, B:14:0x0052, B:16:0x005d, B:19:0x0067, B:23:0x006f, B:25:0x0080, B:27:0x009a, B:29:0x00cf, B:30:0x00ec, B:33:0x00f5, B:35:0x00fa), top: B:44:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0080 A[Catch: all -> 0x006c, TryCatch #0 {all -> 0x006c, blocks: (B:10:0x0045, B:12:0x004d, B:14:0x0052, B:16:0x005d, B:19:0x0067, B:23:0x006f, B:25:0x0080, B:27:0x009a, B:29:0x00cf, B:30:0x00ec, B:33:0x00f5, B:35:0x00fa), top: B:44:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x009a A[Catch: all -> 0x006c, TryCatch #0 {all -> 0x006c, blocks: (B:10:0x0045, B:12:0x004d, B:14:0x0052, B:16:0x005d, B:19:0x0067, B:23:0x006f, B:25:0x0080, B:27:0x009a, B:29:0x00cf, B:30:0x00ec, B:33:0x00f5, B:35:0x00fa), top: B:44:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00cf A[Catch: all -> 0x006c, TryCatch #0 {all -> 0x006c, blocks: (B:10:0x0045, B:12:0x004d, B:14:0x0052, B:16:0x005d, B:19:0x0067, B:23:0x006f, B:25:0x0080, B:27:0x009a, B:29:0x00cf, B:30:0x00ec, B:33:0x00f5, B:35:0x00fa), top: B:44:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00f5 A[Catch: all -> 0x006c, TryCatch #0 {all -> 0x006c, blocks: (B:10:0x0045, B:12:0x004d, B:14:0x0052, B:16:0x005d, B:19:0x0067, B:23:0x006f, B:25:0x0080, B:27:0x009a, B:29:0x00cf, B:30:0x00ec, B:33:0x00f5, B:35:0x00fa), top: B:44:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00fa A[Catch: all -> 0x006c, TRY_LEAVE, TryCatch #0 {all -> 0x006c, blocks: (B:10:0x0045, B:12:0x004d, B:14:0x0052, B:16:0x005d, B:19:0x0067, B:23:0x006f, B:25:0x0080, B:27:0x009a, B:29:0x00cf, B:30:0x00ec, B:33:0x00f5, B:35:0x00fa), top: B:44:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x011d  */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x009a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x00cf, please report this as an issue */
    public final boolean j(@NotNull String key, boolean z12, boolean z13) {
        Boolean bool;
        c cVar;
        String config;
        h hVar;
        String strH;
        Boolean bool2;
        LinkedHashMap linkedHashMap = f72749c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1176312789")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1176312789", new Object[]{this, key, Boolean.valueOf(z12), Boolean.valueOf(z13)})).booleanValue();
        }
        i.f(key, "key");
        if (!TextUtils.isEmpty(key)) {
            String strL = l(key);
            try {
                ArrayList arrayList = f72748b;
                if (!arrayList.contains(key)) {
                    arrayList.add(key);
                }
                if (z13) {
                    f72751e.add(strL);
                    if (linkedHashMap.get(strL) != null) {
                        Boolean bool3 = (Boolean) linkedHashMap.get(strL);
                        if (bool3 != null) {
                            return bool3.booleanValue();
                        }
                    } else {
                        OrangeConfig orangeConfig = OrangeConfig.getInstance();
                        cVar = f72747a;
                        config = orangeConfig.getConfig(cVar.b(), key, null);
                        if (config != null) {
                            linkedHashMap.put(strL, Boolean.valueOf(f.f72800d.a(strL, z12)));
                            Result.m197constructorimpl(l.f58020a);
                            bool = (Boolean) linkedHashMap.get(strL);
                            if (bool != null) {
                                z12 = bool.booleanValue();
                            }
                            com.aliexpress.service.utils.l.a("HomeFakeOrangeUtils", "homeOrange " + key + " isEnable = " + z12, new Object[0]);
                            return z12;
                        }
                        linkedHashMap.put(strL, Boolean.valueOf(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(config)));
                        hVar = h.f63776a;
                        strH = cVar.h();
                        if (hVar.c()) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(strH);
                            sb2.append(": ");
                            sb2.append("homeOrange config " + key + " isEnable = " + linkedHashMap.get(strL));
                            System.out.println((Object) sb2.toString());
                            if (hVar.d()) {
                                hVar.a().add("homeOrange config " + key + " isEnable = " + linkedHashMap.get(strL));
                            }
                        }
                        bool2 = (Boolean) linkedHashMap.get(strL);
                        if (bool2 != null) {
                            return bool2.booleanValue();
                        }
                    }
                } else {
                    OrangeConfig orangeConfig2 = OrangeConfig.getInstance();
                    cVar = f72747a;
                    config = orangeConfig2.getConfig(cVar.b(), key, null);
                    if (config != null) {
                        linkedHashMap.put(strL, Boolean.valueOf(f.f72800d.a(strL, z12)));
                        Result.m197constructorimpl(l.f58020a);
                        bool = (Boolean) linkedHashMap.get(strL);
                        if (bool != null) {
                            z12 = bool.booleanValue();
                        }
                        com.aliexpress.service.utils.l.a("HomeFakeOrangeUtils", "homeOrange " + key + " isEnable = " + z12, new Object[0]);
                        return z12;
                    }
                    linkedHashMap.put(strL, Boolean.valueOf(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(config)));
                    hVar = h.f63776a;
                    strH = cVar.h();
                    if (hVar.c()) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(strH);
                        sb3.append(": ");
                        sb3.append("homeOrange config " + key + " isEnable = " + linkedHashMap.get(strL));
                        System.out.println((Object) sb3.toString());
                        if (hVar.d()) {
                            hVar.a().add("homeOrange config " + key + " isEnable = " + linkedHashMap.get(strL));
                        }
                    }
                    bool2 = (Boolean) linkedHashMap.get(strL);
                    if (bool2 != null) {
                        return bool2.booleanValue();
                    }
                }
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
            }
        }
        return z12;
    }

    public final String l(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "964585340") ? (String) iSurgeon.surgeon$dispatch("964585340", new Object[]{this, str}) : i.l(str, "home_pref_");
    }
}
