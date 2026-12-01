package x40;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.orange.OrangeConfig;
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

    @NotNull
    public static final c a = new c();

    @NotNull
    public static final ArrayList b = new ArrayList();

    @NotNull
    public static final LinkedHashMap c = new LinkedHashMap();

    @NotNull
    public static final LinkedHashMap d = new LinkedHashMap();

    @NotNull
    public static final LinkedHashSet e = new LinkedHashSet();

    @NotNull
    public static final String f = "isHomeEnableCoinCount";

    @NotNull
    public static final String g = "isEnableAccessibility";

    @NotNull
    public static final String h = "ae_android_biz_home_v2";

    @NotNull
    public static final String i = "isCacheRenderAsync";

    @NotNull
    public static final String j = "isEnableMeasureErrorLogUpload";

    static {
        OrangeConfig.getInstance().registerListener(new String[]{"ae_android_biz_home_v2"}, new b(), true);
    }

    public static void a(String str, Map map) {
        Map configs;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1970662362")) {
            iSurgeon.surgeon$dispatch("-1970662362", new Object[]{str, map});
            return;
        }
        c cVar = a;
        try {
            if (i.a(cVar.b(), str) && (configs = OrangeConfig.getInstance().getConfigs(str)) != null) {
                for (String str2 : b) {
                    String str3 = (String) configs.get(str2);
                    if (str3 != null) {
                        boolean zEquals = "true".equals(str3);
                        String strL = cVar.l(str2);
                        if ("true".equals(str3.toString()) || "false".equals(str3.toString())) {
                            if (!e.contains(strL)) {
                                c.put(strL, Boolean.valueOf(zEquals));
                            }
                            f.d.j(strL, zEquals);
                        } else {
                            d.put(strL, str3);
                            f.d.o(strL, str3);
                        }
                        h hVar = h.a;
                        String strH = cVar.h();
                        if (hVar.c()) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(strH);
                            sb.append(": ");
                            sb.append("onConfig update " + strL + " = " + zEquals);
                            System.out.println((Object) sb.toString());
                            if (hVar.d()) {
                                hVar.a().add("onConfig update " + strL + " = " + zEquals);
                            }
                        }
                    }
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1491881044") ? (String) iSurgeon.surgeon$dispatch("-1491881044", new Object[]{this}) : h;
    }

    public final int c(@NotNull String str, int i2) {
        String strG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-971493327")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-971493327", new Object[]{this, str, Integer.valueOf(i2)})).intValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-414268589");
        String str2 = InitSecurityBridge.BLANK_STRING;
        if (zSupport) {
            str2 = (String) iSurgeon2.surgeon$dispatch("-414268589", new Object[]{this, str, InitSecurityBridge.BLANK_STRING});
        } else {
            try {
                ArrayList arrayList = b;
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
                c cVar = a;
                String strL = cVar.l(str);
                LinkedHashMap linkedHashMap = d;
                if (TextUtils.isEmpty((CharSequence) linkedHashMap.get(strL))) {
                    String config = OrangeConfig.getInstance().getConfig(cVar.b(), str, (String) null);
                    if (config != null) {
                        linkedHashMap.put(strL, config);
                        h hVar = h.a;
                        String strH = cVar.h();
                        if (hVar.c()) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(strH);
                            sb.append(": ");
                            sb.append("homeOrange config " + str + " result = " + ((Object) config));
                            System.out.println((Object) sb.toString());
                            if (hVar.d()) {
                                hVar.a().add("homeOrange config " + str + " result = " + ((Object) config));
                            }
                        }
                        str2 = config;
                    } else {
                        strG = f.d.g(strL, InitSecurityBridge.BLANK_STRING);
                        i.e(strG, "HomePrefManager.getString(prefKey, value)");
                        str2 = strG;
                    }
                } else {
                    strG = (String) linkedHashMap.get(strL);
                    if (strG != null) {
                        str2 = strG;
                    }
                }
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return i2;
        }
        try {
            i2 = Integer.parseInt(str2);
            Result.constructor-impl(l.a);
            return i2;
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
            return i2;
        }
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1226879578") ? (String) iSurgeon.surgeon$dispatch("-1226879578", new Object[]{this}) : j;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1561010662") ? (String) iSurgeon.surgeon$dispatch("1561010662", new Object[]{this}) : i;
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1672867779") ? (String) iSurgeon.surgeon$dispatch("-1672867779", new Object[]{this}) : g;
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-577891352") ? (String) iSurgeon.surgeon$dispatch("-577891352", new Object[]{this}) : f;
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-598151216") ? (String) iSurgeon.surgeon$dispatch("-598151216", new Object[]{this}) : "HomeFakeOrangeUtils";
    }

    public final boolean i(@NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2040265881")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2040265881", new Object[]{this, str, Boolean.valueOf(z)})).booleanValue();
        }
        i.f(str, "key");
        return j(str, z, false);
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
    public final boolean j(@NotNull String str, boolean z, boolean z2) {
        Boolean bool;
        c cVar;
        String config;
        h hVar;
        String strH;
        Boolean bool2;
        LinkedHashMap linkedHashMap = c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1176312789")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1176312789", new Object[]{this, str, Boolean.valueOf(z), Boolean.valueOf(z2)})).booleanValue();
        }
        i.f(str, "key");
        if (!TextUtils.isEmpty(str)) {
            String strL = l(str);
            try {
                ArrayList arrayList = b;
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
                if (z2) {
                    e.add(strL);
                    if (linkedHashMap.get(strL) != null) {
                        Boolean bool3 = (Boolean) linkedHashMap.get(strL);
                        if (bool3 != null) {
                            return bool3.booleanValue();
                        }
                    } else {
                        OrangeConfig orangeConfig = OrangeConfig.getInstance();
                        cVar = a;
                        config = orangeConfig.getConfig(cVar.b(), str, (String) null);
                        if (config != null) {
                            linkedHashMap.put(strL, Boolean.valueOf(f.d.a(strL, z)));
                            Result.constructor-impl(l.a);
                            bool = (Boolean) linkedHashMap.get(strL);
                            if (bool != null) {
                                z = bool.booleanValue();
                            }
                            com.aliexpress.service.utils.l.a("HomeFakeOrangeUtils", "homeOrange " + str + " isEnable = " + z, new Object[0]);
                            return z;
                        }
                        linkedHashMap.put(strL, Boolean.valueOf("true".equals(config)));
                        hVar = h.a;
                        strH = cVar.h();
                        if (hVar.c()) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(strH);
                            sb.append(": ");
                            sb.append("homeOrange config " + str + " isEnable = " + linkedHashMap.get(strL));
                            System.out.println((Object) sb.toString());
                            if (hVar.d()) {
                                hVar.a().add("homeOrange config " + str + " isEnable = " + linkedHashMap.get(strL));
                            }
                        }
                        bool2 = (Boolean) linkedHashMap.get(strL);
                        if (bool2 != null) {
                            return bool2.booleanValue();
                        }
                    }
                } else {
                    OrangeConfig orangeConfig2 = OrangeConfig.getInstance();
                    cVar = a;
                    config = orangeConfig2.getConfig(cVar.b(), str, (String) null);
                    if (config != null) {
                        linkedHashMap.put(strL, Boolean.valueOf(f.d.a(strL, z)));
                        Result.constructor-impl(l.a);
                        bool = (Boolean) linkedHashMap.get(strL);
                        if (bool != null) {
                            z = bool.booleanValue();
                        }
                        com.aliexpress.service.utils.l.a("HomeFakeOrangeUtils", "homeOrange " + str + " isEnable = " + z, new Object[0]);
                        return z;
                    }
                    linkedHashMap.put(strL, Boolean.valueOf("true".equals(config)));
                    hVar = h.a;
                    strH = cVar.h();
                    if (hVar.c()) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(strH);
                        sb2.append(": ");
                        sb2.append("homeOrange config " + str + " isEnable = " + linkedHashMap.get(strL));
                        System.out.println((Object) sb2.toString());
                        if (hVar.d()) {
                            hVar.a().add("homeOrange config " + str + " isEnable = " + linkedHashMap.get(strL));
                        }
                    }
                    bool2 = (Boolean) linkedHashMap.get(strL);
                    if (bool2 != null) {
                        return bool2.booleanValue();
                    }
                }
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        return z;
    }

    public final String l(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "964585340") ? (String) iSurgeon.surgeon$dispatch("964585340", new Object[]{this, str}) : i.l(str, "home_pref_");
    }
}
