package ur;

import android.net.Uri;
import android.text.TextUtils;
import anet.channel.status.NetworkStatusHelper;
import com.alibaba.aliexpresshd.home.ui.u;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.sdk.network.NetWorkStatus;
import com.aliexpress.adc.ssr.chunk.FirstChunkProcessor;
import com.aliexpress.adc.ssr.chunk.h;
import com.aliexpress.adc.ssr.debug.SSRTransferDebug;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.v;
import com.aliexpress.adc.utils.w;
import com.aliexpress.adc.utils.x;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.sky.user.ui.newloginandregister.view.n0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nAdcSsrSteamingHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdcSsrSteamingHandler.kt\ncom/aliexpress/adc/ssr/net/AdcSsrSteamingHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,346:1\n1855#2,2:347\n1855#2,2:349\n1855#2,2:351\n1855#2,2:353\n1855#2,2:355\n*S KotlinDebug\n*F\n+ 1 AdcSsrSteamingHandler.kt\ncom/aliexpress/adc/ssr/net/AdcSsrSteamingHandler\n*L\n118#1:347,2\n135#1:349,2\n277#1:351,2\n293#1:353,2\n311#1:355,2\n*E\n"})
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.adc.ssr.chunk.e a;

    @Nullable
    public final k0.g b;

    @Nullable
    public FirstChunkProcessor c;

    @Nullable
    public h d;

    @Nullable
    public String f;
    public int h;

    @NotNull
    public final ArrayList<d> e = new ArrayList<>();
    public boolean g = true;

    public b(@NotNull com.aliexpress.adc.ssr.chunk.e eVar, @Nullable k0.g gVar) {
        this.a = eVar;
        this.b = gVar;
    }

    public static void a(String str, int i, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-820932553")) {
            iSurgeon.surgeon$dispatch("-820932553", new Object[]{Integer.valueOf(i), map, str});
            return;
        }
        i.f(str, "$pageUrl");
        boolean zR = i == 404;
        com.aliexpress.adc.ssr.chunk.b.a aVar = com.aliexpress.adc.ssr.chunk.b.d;
        if (!zR && i == 302) {
            zR = er.a.r(aVar.a(map));
        }
        if (zR) {
            com.aliexpress.adc.monitor.g.a aVar2 = com.aliexpress.adc.monitor.g.c;
            Uri uri = Uri.parse(str);
            i.e(uri, "parse(pageUrl)");
            aVar2.c(str, er.a.m(uri), aVar.c("eagleeye-traceid", map), true);
        }
    }

    public static void b(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "143525004")) {
            iSurgeon.surgeon$dispatch("143525004", new Object[]{jSONObject});
        } else {
            EventCenter.b().d(EventBean.build(EventType.build("adc_page_error_event", 267390993), jSONObject));
        }
    }

    public static void c(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "473290765")) {
            iSurgeon.surgeon$dispatch("473290765", new Object[]{jSONObject});
        } else {
            EventCenter.b().d(EventBean.build(EventType.build("adc_page_error_event", 267390993), jSONObject));
        }
    }

    public final void d(int i) {
        JSONObject jSONObject;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1604981454")) {
            iSurgeon.surgeon$dispatch("-1604981454", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        k0.g gVar = this.b;
        if (gVar == null || (jSONObject = gVar.a) == null) {
            return;
        }
        jSONObject.put("htmlLoadStage", Integer.valueOf(i));
        jSONObject.put("htmlRequestForeground", nr.b.b(com.aliexpress.framework.base.g.g().j()));
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("requestHTMLStages");
            if (jSONArray == null) {
                jSONArray = new JSONArray();
            }
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append(':');
            sb.append(v.a());
            jSONArray.add(sb.toString());
            obj = Result.constructor-impl(jSONObject.put("requestHTMLStages", jSONArray));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Result.box-impl(obj);
    }

    public final void e(Object obj, String str) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1092220025")) {
            iSurgeon.surgeon$dispatch("-1092220025", new Object[]{this, str, obj});
            return;
        }
        k0.g gVar = this.b;
        if (gVar == null || (jSONObject = gVar.a) == null) {
            return;
        }
        jSONObject.put(str, obj);
    }

    public final void f(@NotNull f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1116071870")) {
            iSurgeon.surgeon$dispatch("1116071870", new Object[]{this, fVar});
            return;
        }
        d(0);
        this.f = fVar.d();
        er.a aVar = er.a.a;
        boolean zH = aVar.H(fVar.c());
        ArrayList<d> arrayList = this.e;
        if (zH && com.aliexpress.adc.config.d.d.r()) {
            arrayList.add(new com.aliexpress.adc.ssr.chunk.g(fVar));
            return;
        }
        if (aVar.y(fVar.c())) {
            return;
        }
        boolean zF = fVar.f();
        k0.g gVar = this.b;
        if (zF) {
            h hVar = new h(fVar, gVar);
            arrayList.add(hVar);
            this.d = hVar;
        } else {
            FirstChunkProcessor firstChunkProcessor = new FirstChunkProcessor(fVar, gVar);
            arrayList.add(firstChunkProcessor);
            this.c = firstChunkProcessor;
        }
        if (AdcConfigManager.a.e("enable_support_debug_stream", false)) {
            SSRTransferDebug sSRTransferDebug = new SSRTransferDebug();
            sSRTransferDebug.e(gVar);
            arrayList.add(sSRTransferDebug);
        }
    }

    public final void g(int i, int i2, @NotNull String str) {
        l lVar;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1249615549")) {
            iSurgeon.surgeon$dispatch("-1249615549", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str});
            return;
        }
        i(i, i2, str);
        d(5);
        if (AdcConfigManager.a.e("enable_report_net_error", true)) {
            try {
                k0.g gVar = this.b;
                if (gVar == null || (jSONObject = gVar.a) == null) {
                    lVar = null;
                } else {
                    jSONObject.put("networkType", NetWorkStatus.a.d());
                    jSONObject.put("isNetConnected", Boolean.valueOf(NetworkStatusHelper.d()));
                    jSONObject.put("isForegroundApp", Boolean.valueOf(com.aliexpress.framework.base.g.g().j()));
                    lVar = l.a;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        Iterator<d> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onError(i, str);
        }
    }

    public final boolean h(int i, @Nullable byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1122557909")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1122557909", new Object[]{this, bArr, Integer.valueOf(i)})).booleanValue();
        }
        this.h += i;
        if (this.g) {
            this.g = false;
            d(3);
        }
        Iterator<d> it = this.e.iterator();
        while (it.hasNext()) {
            if (it.next().b(i, bArr)) {
                return true;
            }
        }
        return false;
    }

    public final void i(int i, int i2, String str) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "191716064")) {
            iSurgeon.surgeon$dispatch("191716064", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str});
            return;
        }
        k0.g gVar = this.b;
        if (gVar == null || (jSONObject = gVar.a) == null) {
            return;
        }
        jSONObject.put("responseCode", Integer.valueOf(i));
        jSONObject.put("netErrorCode", Integer.valueOf(i2));
        jSONObject.put("htmlErrorMessage", str);
    }

    public final void j(@NotNull f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1657321789")) {
            iSurgeon.surgeon$dispatch("-1657321789", new Object[]{this, fVar});
            return;
        }
        d(1);
        Iterator<d> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().c(this.a, fVar);
        }
    }

    public final void k(String str, Map map) {
        List list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1829258165")) {
            iSurgeon.surgeon$dispatch("-1829258165", new Object[]{this, map, str});
            return;
        }
        if (map != null) {
            try {
                list = (List) map.get("location");
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return;
            }
        } else {
            list = null;
        }
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            list.set(0, str);
        }
        Result.constructor-impl(l.a);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void l(int i, @Nullable Map<String, ? extends List<String>> map) {
        h hVar;
        boolean zBooleanValue;
        boolean zBooleanValue2 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-638621911")) {
            iSurgeon.surgeon$dispatch("-638621911", new Object[]{this, Integer.valueOf(i), map});
            return;
        }
        d(2);
        String str = InitSecurityBridge.BLANK_STRING;
        i(i, -1, InitSecurityBridge.BLANK_STRING);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "384275944")) {
            zBooleanValue2 = ((Boolean) iSurgeon2.surgeon$dispatch("384275944", new Object[]{this, Integer.valueOf(i), map})).booleanValue();
        } else if (AdcConfigManager.a.e("enable_process_chunk_error", true)) {
            try {
                if (r.g(new Integer[]{Integer.valueOf(SecExceptionCode.SEC_ERROR_STA_DATA_FILE_MISMATCH), Integer.valueOf(SecExceptionCode.SEC_ERROR_DYN_ENC_GET_DATA_FILE_KEY_FAILED), Integer.valueOf(SecExceptionCode.SEC_ERROR_DYN_STORE)}).contains(Integer.valueOf(i))) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1383108609")) {
                        iSurgeon3.surgeon$dispatch("1383108609", new Object[]{this, Integer.valueOf(i), map});
                    } else {
                        String str2 = this.f;
                        if (str2 != null) {
                            TaskUtil.j(new n0(str2, i, map), "report404Page");
                        }
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(INoCaptchaComponent.errorCode, Integer.valueOf(i));
                    jSONObject.put("pageUrl", this.f);
                    com.aliexpress.adc.ssr.chunk.b.a aVar = com.aliexpress.adc.ssr.chunk.b.d;
                    try {
                        if (i == 302) {
                            String strA = aVar.a(map);
                            if (er.a.r(strA)) {
                                if (strA != null) {
                                    str = strA;
                                }
                                e(str, "redirect_url");
                                jSONObject.put(INoCaptchaComponent.errorCode, Integer.valueOf(SecExceptionCode.SEC_ERROR_DYN_ENC_GET_DATA_FILE_KEY_FAILED));
                                EventCenter.b().d(EventBean.build(EventType.build("adc_page_error_event", 267390993), jSONObject));
                            } else {
                                ISurgeon iSurgeon4 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon4, "881311044")) {
                                    zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("881311044", new Object[]{this})).booleanValue();
                                } else {
                                    FirstChunkProcessor firstChunkProcessor = this.c;
                                    zBooleanValue = (firstChunkProcessor != null && firstChunkProcessor.g()) || ((hVar = this.d) != null && hVar.g());
                                }
                                if (zBooleanValue) {
                                    if (!TextUtils.isEmpty(strA)) {
                                        jSONObject.put("redirectUrl", strA);
                                        i.c(strA);
                                        e(strA, "redirect_url");
                                    }
                                    EventCenter.b().d(EventBean.build(EventType.build("adc_page_error_event", 267390993), jSONObject));
                                } else if (strA != null && strA.length() != 0) {
                                    String string = dr.a.a.b(w.a.a(x.b(strA), i0.k(new Pair[]{new Pair("adc_disable_nav", "true")})), null).e().toString();
                                    i.e(string, "ADCRouter.getTransformUr…Url, null).uri.toString()");
                                    k(string, map);
                                    e(string, "redirect_url");
                                }
                            }
                            zBooleanValue2 = true;
                        }
                        if (i == 404) {
                            TaskUtil.n("processErrorCode", new aa0.w(jSONObject, 6), 800L);
                        } else {
                            if (i == 500) {
                                boolean zIsEmpty = TextUtils.isEmpty(aVar.c("x-swift-error", map));
                                e(Boolean.valueOf(!zIsEmpty), "swiftError");
                                if (!zIsEmpty) {
                                    TaskUtil.n("processErrorCode", new u(jSONObject, 6), 800L);
                                }
                            }
                            Result.constructor-impl(l.a);
                            zBooleanValue2 = false;
                        }
                        zBooleanValue2 = true;
                    } catch (Throwable th) {
                        th = th;
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        if (zBooleanValue2) {
            return;
        }
        Iterator<d> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onResponse(i, map);
        }
    }

    public final void m(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1735437927")) {
            iSurgeon.surgeon$dispatch("-1735437927", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        d(4);
        e(Integer.valueOf(this.h), "htmlDataSize");
        this.h = 0;
        Iterator<d> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().a(i, str);
        }
    }
}
