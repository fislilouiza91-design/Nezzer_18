package or;

import androidx.core.app.a0;
import anet.channel.status.NetworkStatusHelper;
import anetwork.channel.aidl.NetworkResponse;
import anetwork.channel.entity.j;
import anetwork.channel.statist.StatisticData;
import com.alibaba.aliexpress.gundam.netengine.Method;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.adc.sdk.network.NetWorkStatus;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.m;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.taobao.tao.log.TLog;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nDownLoadUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownLoadUtils.kt\ncom/aliexpress/adc/sdk/network/DownLoadUtils\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,312:1\n215#2,2:313\n215#2,2:315\n*S KotlinDebug\n*F\n+ 1 DownLoadUtils.kt\ncom/aliexpress/adc/sdk/network/DownLoadUtils\n*L\n69#1:313,2\n104#1:315,2\n*E\n"})
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    public static void a(Map map, boolean z, int i, String str, String str2, int i2, String str3, StatisticData statisticData, boolean z2) {
        boolean z3 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1370973378")) {
            iSurgeon.surgeon$dispatch("1370973378", new Object[]{map, Boolean.valueOf(z), Integer.valueOf(i), str, str2, Integer.valueOf(i2), str3, statisticData, Boolean.valueOf(z2)});
            return;
        }
        i.f(str2, "$ruleUrl");
        i.f(str3, "$downloadScene");
        com.aliexpress.adc.ssr.chunk.b.a aVar = com.aliexpress.adc.ssr.chunk.b.d;
        String strB = aVar.b("eagleeye-traceid", map);
        String strB2 = aVar.b("x-cache", map);
        String str4 = InitSecurityBridge.BLANK_STRING;
        if (strB2 == null) {
            strB2 = InitSecurityBridge.BLANK_STRING;
        }
        String strB3 = aVar.b("x-cache-remote", map);
        if (strB3 != null) {
            str4 = strB3;
        }
        HashMap mapA = android.taobao.windvane.jsbridge.c.a("netType", "tnet", "ruleUrl", str2);
        mapA.put("responseCode", String.valueOf(i));
        mapA.put("statusCode", String.valueOf(i));
        mapA.put("resourceType", a.d(str2));
        String lowerCase = strB2.toLowerCase();
        i.e(lowerCase, "this as java.lang.String).toLowerCase()");
        boolean zU = w.u(lowerCase, "hit", false);
        boolean zC = a0.c(str4, "this as java.lang.String).toLowerCase()", "hit", false);
        if (!zU && !zC) {
            z3 = false;
        }
        mapA.put("hitCDNCache", String.valueOf(z3));
        mapA.put("hitCDN1", String.valueOf(zU));
        mapA.put("hitCDN2", String.valueOf(zC));
        mapA.put("isCombo", String.valueOf(w.u(str2, "??", false)));
        if (strB != null && strB.length() != 0) {
            mapA.put("eagleId", strB);
        }
        mapA.put("errorMsg", str);
        mapA.put("downloadScene", str3);
        mapA.put("isForegroundApp", String.valueOf(com.aliexpress.framework.base.g.g().j()));
        m mVar = m.a;
        mapA.put("deviceLevel", String.valueOf(mVar.a()));
        mapA.put("deviceScore", String.valueOf(mVar.b()));
        mapA.put("cost", String.valueOf(i2));
        if (statisticData != null) {
            mapA.put("protocol", String.valueOf(statisticData.connectionType));
            mapA.put("ipRefer", String.valueOf(statisticData.ipRefer));
            mapA.put("dataSize", String.valueOf(statisticData.totalSize));
            mapA.put("oneWayTime", String.valueOf(statisticData.oneWayTime_ANet));
            mapA.put("sendBeforeTime", String.valueOf(statisticData.sendBeforeTime));
            mapA.put("processTime", String.valueOf(statisticData.processTime));
            mapA.put("recDataTime", String.valueOf(statisticData.recDataTime));
            mapA.put("serverRT", String.valueOf(statisticData.serverRT));
        }
        mapA.put("networkType", NetWorkStatus.a.d());
        if (z2) {
            mapA.put("isNetConnected", String.valueOf(NetworkStatusHelper.d()));
        }
        ke.i.v("CdnResourceDownload", "container_pha", mapA);
        if (z) {
            ke.i.v("CdnResourceDownloadFail", "container_pha", mapA);
            StringBuilder sb = new StringBuilder("download fail code = ");
            sb.append(i);
            com.lazada.msg.ui.component.translationpanel.i.b(sb, ", errorMsg = ", str, " , ruleUrl = ", str2);
            sb.append(", cost =");
            sb.append(i2);
            TLog.loge("CdnResourceDownloadFail", sb.toString());
        }
    }

    public static void b(boolean z, String str, int i, int i2, String str2, String str3, boolean z2, int i3, boolean z3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "787186336")) {
            iSurgeon.surgeon$dispatch("787186336", new Object[]{Boolean.valueOf(z), str, Integer.valueOf(i), Integer.valueOf(i2), str2, str3, Boolean.valueOf(z2), Integer.valueOf(i3), Boolean.valueOf(z3)});
            return;
        }
        i.f(str, "$ruleUrl");
        i.f(str3, "$downloadScene");
        HashMap map = new HashMap();
        map.put("netType", "http");
        map.put("ruleUrl", str);
        map.put("responseCode", String.valueOf(i));
        map.put("statusCode", String.valueOf(i2));
        map.put("resourceType", a.d(str));
        map.put("isCombo", String.valueOf(w.u(str, "??", false)));
        if (str2 != null && str2.length() != 0) {
            map.put("errorMsg", str2);
        }
        map.put("downloadScene", str3);
        map.put("hitCDNCache", String.valueOf(z2));
        map.put("isForegroundApp", String.valueOf(com.aliexpress.framework.base.g.g().j()));
        m mVar = m.a;
        map.put("deviceLevel", String.valueOf(mVar.a()));
        map.put("deviceScore", String.valueOf(mVar.b()));
        map.put("cost", String.valueOf(i3));
        if (z3) {
            map.put("isNetConnected", String.valueOf(NetworkStatusHelper.d()));
        }
        ke.i.v("CdnResourceDownload", "container_pha", map);
        if (z) {
            ke.i.v("CdnResourceDownloadFail", "container_pha", map);
        }
    }

    @JvmStatic
    @Nullable
    public static final String g(@NotNull String str, @NotNull String str2, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-612447688")) {
            return (String) iSurgeon.surgeon$dispatch("-612447688", new Object[]{str, str2, map});
        }
        i.f(str, "ruleUrl");
        i.f(str2, "source");
        boolean zE = AdcConfigManager.a.e("enable_use_tnet_download", true);
        c cVar = a;
        if (!zE) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1713753874")) {
                return (String) iSurgeon2.surgeon$dispatch("-1713753874", new Object[]{cVar, str, str2, map});
            }
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ec.e.a aVarF = new ec.e.a().j(str).h(Method.GET).f(1);
                if (cVar.c() && map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        if (entry.getValue() != null) {
                            aVarF.a(entry.getKey(), entry.getValue());
                        }
                    }
                }
                ec.f fVarA = ec.d.a(aVarF.c());
                cVar.e(str, fVarA.e, fVarA.d, (int) (System.currentTimeMillis() - jCurrentTimeMillis), fVarA.g, str2, false);
                if (fVarA.c()) {
                    return fVarA.h;
                }
                com.aliexpress.adc.utils.d.w("[download]: " + str + " \n result: " + fVarA.c() + " \n message = " + fVarA.g + "  \n source = " + str2);
                Result.constructor-impl(l.a);
                return null;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return null;
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-322091533")) {
            return (String) iSurgeon3.surgeon$dispatch("-322091533", new Object[]{cVar, str, str2, map});
        }
        try {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
            if (baseInitApplication == null) {
                return null;
            }
            j jVar = new j(str);
            if (cVar.c() && map != null) {
                for (Map.Entry<String, String> entry2 : map.entrySet()) {
                    if (entry2.getValue() != null) {
                        jVar.addHeader(entry2.getKey(), entry2.getValue());
                    }
                }
            }
            jVar.addHeader("f-refer", str2);
            jVar.addHeader("Pragma", "akamai-x-cache-on, akamai-x-cache-remote-on");
            NetworkResponse networkResponseF = new y3.a(baseInitApplication, 1).f(jVar);
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis2);
            i.e(networkResponseF, "response");
            cVar.f(str, iCurrentTimeMillis, str2, networkResponseF);
            if (networkResponseF.getStatusCode() == 200) {
                byte[] bytedata = networkResponseF.getBytedata();
                i.e(bytedata, "response.bytedata");
                return new String(bytedata, kotlin.text.d.b);
            }
            com.aliexpress.adc.utils.d.w("[download]: " + str + " \n result: " + networkResponseF.getStatusCode() + " \n message = " + networkResponseF.getDesc() + "  \n source = " + str2);
            Result.constructor-impl(l.a);
            return null;
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
            return null;
        }
    }

    public static /* synthetic */ String h(int i, String str, String str2) {
        if ((i & 2) != 0) {
            str2 = "adc-upr";
        }
        return g(str, str2, null);
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "780800567") ? ((Boolean) iSurgeon.surgeon$dispatch("780800567", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_temp_add_header", false);
    }

    public final String d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1189696854")) {
            return (String) iSurgeon.surgeon$dispatch("1189696854", new Object[]{this, str});
        }
        if (t.l(str, ".js", false) || t.l(str, ".js,", false)) {
            return "js";
        }
        if (t.l(str, ".css", false) || t.l(str, ".css,", false)) {
            return "css";
        }
        return er.a.a.u(str) ? "html" : CyPrCtPickerV2ResultParams.TYPE_OTHER;
    }

    public final void e(@NotNull final String str, final int i, final int i2, final int i3, @Nullable final String str2, @NotNull final String str3, final boolean z) {
        final boolean z2 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-657240333")) {
            iSurgeon.surgeon$dispatch("-657240333", new Object[]{this, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), str2, str3, Boolean.valueOf(z)});
            return;
        }
        i.f(str, "ruleUrl");
        i.f(str3, "downloadScene");
        if (AdcConfigManager.a.e("enable_add_cdn_error_log", true)) {
            final boolean z3 = i2 != 200;
            if (z3) {
                try {
                    if (str3.equals("adc-runtime")) {
                        z2 = true;
                    }
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                    return;
                }
            }
            TaskUtil.j(new Runnable() { // from class: or.a
                @Override // java.lang.Runnable
                public final void run() {
                    c.b(z2, str, i, i2, str2, str3, z, i3, z3);
                }
            }, ManifestProperty.FetchType.DEFAULT);
            Result.constructor-impl(l.a);
        }
    }

    public final void f(final String str, final int i, final String str2, NetworkResponse networkResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "412035135")) {
            iSurgeon.surgeon$dispatch("412035135", new Object[]{this, str, Integer.valueOf(i), str2, networkResponse});
            return;
        }
        if (AdcConfigManager.a.e("enable_add_cdn_error_log", true)) {
            try {
                if (w.u(str, com.aliexpress.adc.utils.g.a.a(), false)) {
                    final int statusCode = networkResponse.getStatusCode();
                    final boolean z = statusCode != 200;
                    final boolean z2 = z && i.a(str2, "adc-runtime");
                    final StatisticData statisticData = networkResponse.getStatisticData();
                    final Map connHeadFields = networkResponse.getConnHeadFields();
                    String desc = networkResponse.getDesc();
                    if (desc == null) {
                        desc = InitSecurityBridge.BLANK_STRING;
                    }
                    final String str3 = desc;
                    TaskUtil.j(new Runnable() { // from class: or.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            c.a(connHeadFields, z2, statusCode, str3, str, i, str2, statisticData, z);
                        }
                    }, ManifestProperty.FetchType.DEFAULT);
                    Result.constructor-impl(l.a);
                }
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }
}
