package r20;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.core.view.m0;
import b40.e;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.globalhouyi.trigger.config.model.ConfigActionData;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.facebook.m;
import java.io.File;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static boolean e;
    public static volatile boolean f;

    @NotNull
    public static final d a = new d();

    @NotNull
    public static final ConcurrentHashMap<String, String> b = new ConcurrentHashMap<>();

    @NotNull
    public static final ConcurrentHashMap<String, Boolean> c = new ConcurrentHashMap<>();

    @NotNull
    public static final ConcurrentHashMap<String, String> d = new ConcurrentHashMap<>();
    public static final Set<String> g = Collections.synchronizedSet(new LinkedHashSet());

    @NotNull
    public static final b h = new b();

    public static void a(String str, JSONArray jSONArray, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "824819778")) {
            iSurgeon.surgeon$dispatch("824819778", new Object[]{str, jSONArray, str2});
            return;
        }
        i.f(str2, "$key");
        d dVar = a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1002638289")) {
            ((Boolean) iSurgeon2.surgeon$dispatch("1002638289", new Object[]{dVar, str, jSONArray})).getClass();
        } else {
            s20.a aVar = s20.a.a;
            String strA = aVar.a(str);
            BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
            File file = new File(baseInitApplication == null ? null : baseInitApplication.getFilesDir(), "galaxy/components/");
            if (file.exists() || file.mkdirs()) {
                aVar.c(strA, "writing", gg0.c.d(new File(file, str), jSONArray.toJSONString()));
            } else {
                aVar.c(strA, "writing_error", false);
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1364249294")) {
            iSurgeon3.surgeon$dispatch("-1364249294", new Object[]{dVar, str2, str});
            return;
        }
        s20.a aVar2 = s20.a.a;
        String strB = aVar2.b(str2);
        AEApp aEApp = com.aidc.immortal.a.a;
        SharedPreferences sharedPreferences = aEApp != null ? aEApp.getSharedPreferences("components_cache", 0) : null;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().putString(str2, str).apply();
        aVar2.d(strB, str, "writing");
    }

    public static void b(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1008720067")) {
            iSurgeon.surgeon$dispatch("-1008720067", new Object[]{str, str2});
            return;
        }
        i.f(str2, "$key");
        d dVar = a;
        if (dVar.h(str)) {
            s20.a.a.f("asyncReadComponents2Memory", "isProcessingOrInMemory[Thread]");
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2031080826")) {
            iSurgeon2.surgeon$dispatch("-2031080826", new Object[]{dVar, str2, str});
            return;
        }
        s20.a.a.g("asyncReadComponents2MemoryInternal", InitSecurityBridge.BLANK_STRING);
        Set<String> set = g;
        i.e(set, "componentsHashReadingFileSet");
        set.add(str);
        String strI = dVar.i(str);
        if (strI == null || strI.length() == 0) {
            dVar.e(str2, str);
        } else {
            d.put(str, strI);
        }
        set.remove(str);
    }

    public static void c(SharedPreferences sharedPreferences) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "447518130")) {
            iSurgeon.surgeon$dispatch("447518130", new Object[]{sharedPreferences});
            return;
        }
        String strB = s20.a.a.b("all");
        Map<String, ?> all = sharedPreferences.getAll();
        if (all == null) {
            all = i0.e();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            Object value = entry.getValue();
            if ((value instanceof String) && !TextUtils.isEmpty((CharSequence) value)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String str = (String) entry2.getKey();
            Object value2 = entry2.getValue();
            ConcurrentHashMap<String, String> concurrentHashMap = b;
            i.e(str, "key");
            if (value2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            concurrentHashMap.put(str, (String) value2);
        }
        f = true;
        s20.a.a.d(strB, "all", "reading");
    }

    @JvmStatic
    @Nullable
    public static final String g(@NotNull String str, @NotNull String str2) {
        SharedPreferences sharedPreferences;
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-709807350")) {
            return (String) iSurgeon.surgeon$dispatch("-709807350", new Object[]{str, str2, "render", Boolean.TRUE});
        }
        i.f(str, "biz");
        i.f(str2, "pageId");
        d dVar = a;
        String strF = dVar.f(str, str2);
        s20.a aVar = s20.a.a;
        aVar.g("getComponentsHash", i.l(strF, "key:"));
        c.put(strF, Boolean.TRUE);
        boolean z = e;
        String str4 = InitSecurityBridge.BLANK_STRING;
        String str5 = null;
        if (!z) {
            String strB = aVar.b(strF);
            AEApp aEApp = com.aidc.immortal.a.a;
            SharedPreferences sharedPreferences2 = aEApp == null ? null : aEApp.getSharedPreferences("components_cache", 0);
            if (sharedPreferences2 != null) {
                String string = sharedPreferences2.getString(strF, null);
                if (string != null) {
                    aVar.d(strB, string, "reading");
                    b.put(strF, string);
                    StringBuilder sb = new StringBuilder("FIND componentsHash -> key:");
                    sb.append(strF);
                    ah0.a.a(", hash:", string, ", memory-components:", sb);
                    sb.append((Object) d.get(string));
                    aVar.g("getComponentsHash", sb.toString());
                    dVar.d(strF, string);
                    str5 = string;
                }
                aVar.d(strB, str5 == null ? InitSecurityBridge.BLANK_STRING : str5, "reading_empty");
                if (TextUtils.isEmpty(str5)) {
                    aVar.h("getComponentsHash", i.l(strF, "NOT FIND componentsHash -> key:"));
                }
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1252079951")) {
                    iSurgeon2.surgeon$dispatch("-1252079951", new Object[]{dVar, sharedPreferences2});
                } else {
                    aVar.g("asyncReadAllSP2Memory", InitSecurityBridge.BLANK_STRING);
                    f = false;
                    h.b(new e(sharedPreferences2, 5), "asyncReadAllSP2Memory");
                }
                e = true;
                return str5;
            }
        } else if (f) {
            String str6 = b.get(strF);
            if (str6 != null) {
                dVar.d(strF, str6);
                return str6;
            }
        } else {
            ConcurrentHashMap<String, String> concurrentHashMap = b;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1037909223")) {
                str3 = (String) iSurgeon3.surgeon$dispatch("-1037909223", new Object[]{dVar, strF});
            } else {
                String strB2 = aVar.b(strF);
                AEApp aEApp2 = com.aidc.immortal.a.a;
                String string2 = (aEApp2 == null || (sharedPreferences = aEApp2.getSharedPreferences("components_cache", 0)) == null) ? null : sharedPreferences.getString(strF, null);
                if (string2 != null) {
                    str4 = string2;
                }
                aVar.d(strB2, str4, "reading");
                str3 = string2;
            }
            if (concurrentHashMap == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<K, V>");
            }
            String str7 = (String) m0.c(concurrentHashMap, strF, str3);
            if (str7 != null) {
                concurrentHashMap.put(strF, str7);
                dVar.d(strF, str7);
                return str7;
            }
        }
        return null;
    }

    @JvmStatic
    @NotNull
    public static final JSONObject j(@NotNull JSONObject jSONObject, @NotNull String str, @NotNull String str2) {
        JSONArray jSONArray;
        int i;
        String str3;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1388801883")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1388801883", new Object[]{str, str2, "render", jSONObject});
        }
        i.f(str, "biz");
        i.f(str2, "pageId");
        d dVar = a;
        final String strF = dVar.f(str, str2);
        s20.a aVar = s20.a.a;
        aVar.g("receivedAndProcess", i.l(strF, "key:"));
        Boolean bool = c.get(strF);
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        if (bool.booleanValue()) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(ManifestProperty.FetchType.CONFIG);
            if (jSONObject.containsKey("components") && (jSONObject.get("components") instanceof JSONArray)) {
                jSONArray = jSONObject.getJSONArray("components");
                i.e(jSONArray, "galaxyJson.getJSONArray(…ocolConst.KEY_COMPONENTS)");
            } else {
                jSONArray = new JSONArray();
                jSONObject.put("components", jSONArray);
            }
            final JSONArray jSONArray2 = jSONArray;
            ConcurrentHashMap<String, String> concurrentHashMap = b;
            String str4 = concurrentHashMap.get(strF);
            s20.b bVar = s20.b.a;
            if (jSONObject2 == null || !jSONObject2.containsKey("compCache") || !jSONObject2.getBooleanValue("compCache")) {
                aVar.h("receivedAndProcess", i.l(strF, "NOT ENABLE BY SERVER -> key:"));
                bVar.a(7, strF, str4 == null ? InitSecurityBridge.BLANK_STRING : str4, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
                return jSONObject;
            }
            if (!jSONObject2.containsKey("compHash")) {
                bVar.a(5, strF, str4 == null ? InitSecurityBridge.BLANK_STRING : str4, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
                return jSONObject;
            }
            final String string = jSONObject2.getString("compHash");
            boolean zA = i.a(string, str4);
            ConcurrentHashMap<String, String> concurrentHashMap2 = d;
            if (!zA) {
                StringBuilder sbA = androidx.appcompat.view.a.a("NOT SAME componentsHash -> key:", strF, ", old:");
                sbA.append((Object) concurrentHashMap.get(strF));
                sbA.append(", new: ");
                sbA.append((Object) string);
                aVar.h("receivedAndProcess", sbA.toString());
                int i2 = TextUtils.isEmpty(str4) ? 4 : 3;
                String str5 = str4 == null ? InitSecurityBridge.BLANK_STRING : str4;
                i.e(string, "componentsHash");
                String string2 = jSONArray2.toString();
                i.e(string2, "dataComponents.toString()");
                bVar.a(i2, strF, str5, string, string2);
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2070414357")) {
                    iSurgeon2.surgeon$dispatch("-2070414357", new Object[]{dVar, strF, string, jSONArray2});
                    return jSONObject;
                }
                StringBuilder sbC = ag0.i.c("key:", strF, ", hash:", string, ", components:");
                sbC.append(jSONArray2);
                aVar.g("asyncCacheComponents2MemoryAndSDCard", sbC.toString());
                String jSONString = jSONArray2.toJSONString();
                i.e(jSONString, "components.toJSONString()");
                concurrentHashMap2.put(string, jSONString);
                concurrentHashMap.put(strF, string);
                h.b(new Runnable() { // from class: r20.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        d.a(string, jSONArray2, strF);
                    }
                }, "asyncCacheComponents2MemoryAndSDCard");
                return jSONObject;
            }
            aVar.g("receivedAndProcess", "SAME componentsHash -> key:" + strF + ", hash:" + ((Object) string));
            i.e(string, "componentsHash");
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "177976688")) {
                ((Boolean) iSurgeon3.surgeon$dispatch("177976688", new Object[]{dVar, strF, string, jSONObject})).getClass();
                return jSONObject;
            }
            String str6 = concurrentHashMap.get(strF);
            String strI = concurrentHashMap2.get(string);
            String str7 = strI;
            if (str7 == null || str7.length() == 0) {
                strI = dVar.i(string);
                i = 2;
            } else {
                i = 1;
            }
            String str8 = strI;
            if (str8 == null || str8.length() == 0) {
                String str9 = strI;
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-825151103")) {
                    iSurgeon4.surgeon$dispatch("-825151103", new Object[]{dVar, strF, string});
                } else {
                    aVar.f("clear", m.c("key:", strF, ", hash:", string));
                    dVar.e(strF, string);
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-1981031622")) {
                        iSurgeon5.surgeon$dispatch("-1981031622", new Object[]{dVar, strF});
                    } else {
                        String strB = aVar.b(strF);
                        AEApp aEApp = com.aidc.immortal.a.a;
                        SharedPreferences sharedPreferences = aEApp == null ? null : aEApp.getSharedPreferences("components_cache", 0);
                        if (sharedPreferences != null) {
                            sharedPreferences.edit().remove(strF).apply();
                            aVar.d(strB, InitSecurityBridge.BLANK_STRING, ConfigActionData.ACTION_DELETE);
                        }
                    }
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "-1345912013")) {
                        ((Boolean) iSurgeon6.surgeon$dispatch("-1345912013", new Object[]{dVar, string})).getClass();
                    } else {
                        String strA = aVar.a(string);
                        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
                        File file = new File(baseInitApplication != null ? baseInitApplication.getFilesDir() : null, "galaxy/components/");
                        if (file.exists()) {
                            aVar.c(strA, ConfigActionData.ACTION_DELETE, new File(file, string).delete());
                        } else {
                            aVar.c(strA, "delete_error", false);
                        }
                    }
                }
                String str10 = str9;
                bVar.a(6, strF, str6 == null ? InitSecurityBridge.BLANK_STRING : str6, string, str10 == null ? InitSecurityBridge.BLANK_STRING : str10);
                return jSONObject;
            }
            try {
                concurrentHashMap2.put(string, strI);
                jSONObject.put("components", JSON.parseArray(strI));
                str3 = string;
                try {
                    bVar.a(i, strF, str6 == null ? InitSecurityBridge.BLANK_STRING : str6, str3, strI);
                    obj = Result.constructor-impl(l.a);
                } catch (Throwable th) {
                    th = th;
                    obj = Result.constructor-impl(g.a(th));
                }
            } catch (Throwable th2) {
                th = th2;
                str3 = string;
            }
            if (Result.exceptionOrNull-impl(obj) != null) {
                s20.a.a.f("backFillComponents", m.c("error -> key:", strF, ", hash:", str3));
            }
        }
        return jSONObject;
    }

    public final void d(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-791986685")) {
            iSurgeon.surgeon$dispatch("-791986685", new Object[]{this, str, str2});
        } else if (h(str2)) {
            s20.a.a.f("asyncReadComponents2Memory", "isProcessingOrInMemory");
        } else {
            h.b(new com.aliexpress.app.init.tasks.b(str2, str, 1), "asyncReadComponents2Memory");
        }
    }

    public final void e(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-317719744")) {
            iSurgeon.surgeon$dispatch("-317719744", new Object[]{this, str, str2});
            return;
        }
        s20.a.a.f("clearMemory", m.c("key:", str, ", hash:", str2));
        b.remove(str);
        d.remove(str2);
    }

    public final String f(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-703948590")) {
            return (String) iSurgeon.surgeon$dispatch("-703948590", new Object[]{this, str, str2, "render"});
        }
        return str + '_' + str2 + "_render";
    }

    public final boolean h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1093058184")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1093058184", new Object[]{this, str})).booleanValue();
        }
        return str.length() == 0 || g.contains(str) || d.containsKey(str);
    }

    public final String i(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1506963836")) {
            return (String) iSurgeon.surgeon$dispatch("1506963836", new Object[]{this, str});
        }
        s20.a aVar = s20.a.a;
        String strA = aVar.a(str);
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        File file = new File(baseInitApplication == null ? null : baseInitApplication.getFilesDir(), "galaxy/components/");
        if (!file.exists() && !file.mkdirs()) {
            aVar.c(strA, "reading_dir_not_exist", false);
            return null;
        }
        File file2 = new File(file, str);
        if (!file2.exists()) {
            aVar.c(strA, "reading_file_not_exist", false);
            return null;
        }
        String strA2 = gg0.c.a(file2);
        aVar.c(strA, "reading", true);
        return strA2;
    }
}
