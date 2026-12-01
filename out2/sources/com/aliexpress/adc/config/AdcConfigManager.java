package com.aliexpress.adc.config;

import android.net.Uri;
import android.os.Build;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.sre.white.WhiteDetectConfig;
import com.aliexpress.adc.utils.q;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.f;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nAdcConfigManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdcConfigManager.kt\ncom/aliexpress/adc/config/AdcConfigManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,131:1\n766#2:132\n857#2,2:133\n1747#2,3:135\n766#2:138\n857#2,2:139\n1747#2,3:141\n*S KotlinDebug\n*F\n+ 1 AdcConfigManager.kt\ncom/aliexpress/adc/config/AdcConfigManager\n*L\n125#1:132\n125#1:133,2\n126#1:135,3\n128#1:138\n128#1:139,2\n129#1:141,3\n*E\n"})
public final class AdcConfigManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final AdcConfigManager a = new AdcConfigManager();

    @NotNull
    public static final a b = new a();

    @NotNull
    public static final kotlin.e c = f.b(new kv1.a<ab0.c>() { // from class: com.aliexpress.adc.config.AdcConfigManager$cache$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final ab0.c m14invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1057656789") ? (ab0.c) iSurgeon.surgeon$dispatch("-1057656789", new Object[]{this}) : new ab0.c(com.aidc.immortal.a.a, "adc_switcher");
        }
    });

    public static void a(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1023547266")) {
            iSurgeon.surgeon$dispatch("1023547266", new Object[]{str, map});
        } else if ("pha_tab_config".equals(str)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            ab0.a aVar = InstrumentAPI.support(iSurgeon2, "368473035") ? (ab0.a) iSurgeon2.surgeon$dispatch("368473035", new Object[]{a}) : (ab0.a) c.getValue();
            i.e(map, "configMap");
            b.i(aVar, map);
        }
    }

    @JvmStatic
    public static final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "281855578")) {
            iSurgeon.surgeon$dispatch("281855578", new Object[0]);
            return;
        }
        q.a.b("pha_tab_config", new androidx.recyclerview.widget.c(2));
        d.d.m();
        e.d.m();
        WhiteDetectConfig.d.m();
        c.d.m();
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "25176451")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("25176451", new Object[]{this})).booleanValue();
        }
        if (e("enable_activity_animation", true)) {
            String str = Build.MODEL;
            i.e(str, "MODEL");
            if (!w.u(str, "Pixel", true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1586163721") ? ((Boolean) iSurgeon.surgeon$dispatch("1586163721", new Object[]{this})).booleanValue() : e("enable_temp_same_url_reload_v2", true);
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2116622350") ? ((Boolean) iSurgeon.surgeon$dispatch("-2116622350", new Object[]{this})).booleanValue() : e("enable_syswebview_blocking_read", true);
    }

    public final boolean e(@NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1311639526") ? ((Boolean) iSurgeon.surgeon$dispatch("1311639526", new Object[]{this, str, Boolean.valueOf(z)})).booleanValue() : b.b(str, z);
    }

    public final int f(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "5118233") ? ((Integer) iSurgeon.surgeon$dispatch("5118233", new Object[]{this, str, Integer.valueOf(i)})).intValue() : b.c(i, str);
    }

    public final long g(long j, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-268268830") ? ((Long) iSurgeon.surgeon$dispatch("-268268830", new Object[]{this, str, Long.valueOf(j)})).longValue() : b.d(j, str);
    }

    @NotNull
    public final String h(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1459849493")) {
            return (String) iSurgeon.surgeon$dispatch("1459849493", new Object[]{this, str, str2});
        }
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        return b.e(str, str2);
    }

    @NotNull
    public final List<String> i(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1949978493") ? (List) iSurgeon.surgeon$dispatch("-1949978493", new Object[]{this, str}) : b.f(str);
    }

    @NotNull
    public final List<String> j(@NotNull String str, @NotNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1347506239")) {
            return (List) iSurgeon.surgeon$dispatch("1347506239", new Object[]{this, str, list});
        }
        i.f(list, "defaultValue");
        return b.g(str, list);
    }

    public final boolean k(@NotNull Uri uri) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1956102564")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1956102564", new Object[]{this, uri})).booleanValue();
        }
        i.f(uri, "uri");
        String host = uri.getHost();
        if (host != null) {
            String path = uri.getPath();
            if (path == null) {
                path = InitSecurityBridge.BLANK_STRING;
            }
            String strConcat = host.concat(path);
            if (e("enable_deprecated_container_v3", false)) {
                List<String> listJ = j("deprecated_container_black_list_v3", EmptyList.INSTANCE);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listJ) {
                    if (!w.E((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (t.t(strConcat, (String) it.next(), false)) {
                            z = true;
                            break;
                        }
                    }
                }
                return !z;
            }
            List<String> listJ2 = j("deprecated_container_white_list_v4", EmptyList.INSTANCE);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listJ2) {
                if (!w.E((String) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            if (!arrayList2.isEmpty()) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    if (t.t(strConcat, (String) it2.next(), false)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1465662784") ? ((Boolean) iSurgeon.surgeon$dispatch("-1465662784", new Object[]{this})).booleanValue() : e("ignore_adc_flag_check", true);
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1081488745")) {
            iSurgeon.surgeon$dispatch("1081488745", new Object[]{this, "deprecated_container_white_list_v4", InitSecurityBridge.BLANK_STRING});
        } else {
            b.j("deprecated_container_white_list_v4", InitSecurityBridge.BLANK_STRING);
        }
    }

    public final void o(@NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1655920981")) {
            iSurgeon.surgeon$dispatch("1655920981", new Object[]{this, str, Boolean.valueOf(z)});
        } else {
            b.j(str, String.valueOf(z));
        }
    }
}
