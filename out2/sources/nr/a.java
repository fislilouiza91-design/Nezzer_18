package nr;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import anet.channel.status.NetworkStatusHelper;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.PerformanceApi;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.adc.sdk.monitor.ErrorCode;
import com.aliexpress.adc.sdk.monitor.ErrorInfo;
import com.aliexpress.adc.sdk.network.NetWorkStatus;
import com.aliexpress.adc.sre.white.WhiteDetectConfig;
import com.aliexpress.adc.sre.white.c;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.d;
import com.aliexpress.adc.utils.f;
import com.aliexpress.adc.utils.k;
import com.aliexpress.adc.utils.m;
import com.aliexpress.adc.utils.v;
import com.aliexpress.adc.utils.x;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.taobao.tao.log.TLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nWhiteInfoHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WhiteInfoHolder.kt\ncom/aliexpress/adc/sdk/monitor/WhiteInfoHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,481:1\n1#2:482\n1855#3,2:483\n1855#3,2:485\n766#3:489\n857#3,2:490\n2333#3,14:492\n1864#3,3:506\n215#4,2:487\n*S KotlinDebug\n*F\n+ 1 WhiteInfoHolder.kt\ncom/aliexpress/adc/sdk/monitor/WhiteInfoHolder\n*L\n161#1:483,2\n168#1:485,2\n346#1:489\n346#1:490,2\n346#1:492,14\n355#1:506,3\n182#1:487,2\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final JSONObject a = new JSONObject(new ConcurrentHashMap());
    public long b;

    @NotNull
    public final CopyOnWriteArrayList c;

    public a() {
        Long lA = v.a();
        i.e(lA, "uptimeMillis()");
        this.b = lA.longValue();
        this.c = new CopyOnWriteArrayList();
    }

    public static void a(Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-143341429")) {
            iSurgeon.surgeon$dispatch("-143341429", new Object[]{bitmap});
            return;
        }
        i.f(bitmap, "$bitmap");
        WhiteDetectConfig whiteDetectConfig = WhiteDetectConfig.d;
        TLog.loge("ADCWhiteImageUpload: ", f.a(bitmap, whiteDetectConfig.Q()));
        whiteDetectConfig.d0();
    }

    public final void b(@NotNull ErrorInfo errorInfo) {
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1343398030")) {
            iSurgeon.surgeon$dispatch("-1343398030", new Object[]{this, errorInfo});
            return;
        }
        i.f(errorInfo, "errorInfo");
        CopyOnWriteArrayList copyOnWriteArrayList = this.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ErrorInfo errorInfo2 = (ErrorInfo) next;
            if (errorInfo2.getCode() == errorInfo.getCode() && errorInfo2.getSubCode() == errorInfo.getSubCode()) {
                break;
            }
        }
        if (next != null) {
            return;
        }
        copyOnWriteArrayList.add(errorInfo);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004d  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dc A[Catch: all -> 0x005b, TryCatch #0 {all -> 0x005b, blocks: (B:11:0x0050, B:13:0x0058, B:17:0x005f, B:19:0x006a, B:23:0x0071, B:25:0x0077, B:27:0x009f, B:29:0x00a7, B:31:0x00af, B:32:0x00b7, B:34:0x00bf, B:36:0x00ca, B:38:0x00ce, B:40:0x00d4, B:41:0x00dc, B:43:0x00e4, B:44:0x00ec, B:46:0x00f5, B:49:0x0101, B:51:0x0107, B:52:0x010e, B:54:0x011c, B:53:0x0110, B:48:0x00fb, B:55:0x0124, B:57:0x012f, B:60:0x0135, B:64:0x0142, B:66:0x014b, B:68:0x0154, B:70:0x015d, B:72:0x0166, B:75:0x0170, B:76:0x0177), top: B:145:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e4 A[Catch: all -> 0x005b, TryCatch #0 {all -> 0x005b, blocks: (B:11:0x0050, B:13:0x0058, B:17:0x005f, B:19:0x006a, B:23:0x0071, B:25:0x0077, B:27:0x009f, B:29:0x00a7, B:31:0x00af, B:32:0x00b7, B:34:0x00bf, B:36:0x00ca, B:38:0x00ce, B:40:0x00d4, B:41:0x00dc, B:43:0x00e4, B:44:0x00ec, B:46:0x00f5, B:49:0x0101, B:51:0x0107, B:52:0x010e, B:54:0x011c, B:53:0x0110, B:48:0x00fb, B:55:0x0124, B:57:0x012f, B:60:0x0135, B:64:0x0142, B:66:0x014b, B:68:0x0154, B:70:0x015d, B:72:0x0166, B:75:0x0170, B:76:0x0177), top: B:145:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ec A[Catch: all -> 0x005b, TryCatch #0 {all -> 0x005b, blocks: (B:11:0x0050, B:13:0x0058, B:17:0x005f, B:19:0x006a, B:23:0x0071, B:25:0x0077, B:27:0x009f, B:29:0x00a7, B:31:0x00af, B:32:0x00b7, B:34:0x00bf, B:36:0x00ca, B:38:0x00ce, B:40:0x00d4, B:41:0x00dc, B:43:0x00e4, B:44:0x00ec, B:46:0x00f5, B:49:0x0101, B:51:0x0107, B:52:0x010e, B:54:0x011c, B:53:0x0110, B:48:0x00fb, B:55:0x0124, B:57:0x012f, B:60:0x0135, B:64:0x0142, B:66:0x014b, B:68:0x0154, B:70:0x015d, B:72:0x0166, B:75:0x0170, B:76:0x0177), top: B:145:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00fb A[Catch: all -> 0x005b, TryCatch #0 {all -> 0x005b, blocks: (B:11:0x0050, B:13:0x0058, B:17:0x005f, B:19:0x006a, B:23:0x0071, B:25:0x0077, B:27:0x009f, B:29:0x00a7, B:31:0x00af, B:32:0x00b7, B:34:0x00bf, B:36:0x00ca, B:38:0x00ce, B:40:0x00d4, B:41:0x00dc, B:43:0x00e4, B:44:0x00ec, B:46:0x00f5, B:49:0x0101, B:51:0x0107, B:52:0x010e, B:54:0x011c, B:53:0x0110, B:48:0x00fb, B:55:0x0124, B:57:0x012f, B:60:0x0135, B:64:0x0142, B:66:0x014b, B:68:0x0154, B:70:0x015d, B:72:0x0166, B:75:0x0170, B:76:0x0177), top: B:145:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0107 A[Catch: all -> 0x005b, TryCatch #0 {all -> 0x005b, blocks: (B:11:0x0050, B:13:0x0058, B:17:0x005f, B:19:0x006a, B:23:0x0071, B:25:0x0077, B:27:0x009f, B:29:0x00a7, B:31:0x00af, B:32:0x00b7, B:34:0x00bf, B:36:0x00ca, B:38:0x00ce, B:40:0x00d4, B:41:0x00dc, B:43:0x00e4, B:44:0x00ec, B:46:0x00f5, B:49:0x0101, B:51:0x0107, B:52:0x010e, B:54:0x011c, B:53:0x0110, B:48:0x00fb, B:55:0x0124, B:57:0x012f, B:60:0x0135, B:64:0x0142, B:66:0x014b, B:68:0x0154, B:70:0x015d, B:72:0x0166, B:75:0x0170, B:76:0x0177), top: B:145:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0110 A[Catch: all -> 0x005b, TryCatch #0 {all -> 0x005b, blocks: (B:11:0x0050, B:13:0x0058, B:17:0x005f, B:19:0x006a, B:23:0x0071, B:25:0x0077, B:27:0x009f, B:29:0x00a7, B:31:0x00af, B:32:0x00b7, B:34:0x00bf, B:36:0x00ca, B:38:0x00ce, B:40:0x00d4, B:41:0x00dc, B:43:0x00e4, B:44:0x00ec, B:46:0x00f5, B:49:0x0101, B:51:0x0107, B:52:0x010e, B:54:0x011c, B:53:0x0110, B:48:0x00fb, B:55:0x0124, B:57:0x012f, B:60:0x0135, B:64:0x0142, B:66:0x014b, B:68:0x0154, B:70:0x015d, B:72:0x0166, B:75:0x0170, B:76:0x0177), top: B:145:0x0050 }] */
    public final Map c(JSONObject jSONObject, List list) {
        ErrorInfo errorInfoFromMsg$default;
        Object obj;
        String msg;
        int iAbs;
        int i;
        Object next;
        int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-768581400")) {
            return (Map) iSurgeon.surgeon$dispatch("-768581400", new Object[]{this, list, jSONObject});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1875136057")) {
            errorInfoFromMsg$default = (ErrorInfo) iSurgeon2.surgeon$dispatch("1875136057", new Object[]{this, jSONObject});
        } else if (jSONObject == null) {
            errorInfoFromMsg$default = null;
        } else {
            try {
                Object obj2 = jSONObject.get("responseCode");
                Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
                Object obj3 = jSONObject.get("htmlLoadStage");
                Integer num2 = obj3 instanceof Integer ? (Integer) obj3 : null;
                int iIntValue = num2 != null ? num2.intValue() : -1;
                boolean zA = i.a(jSONObject.get(AHEWrapperView.TEMPLATE), 1);
                d.z("responseCode: " + num + ", loadHtmlStage: " + iIntValue);
                if (num == null || num.intValue() == 200) {
                    Object obj4 = jSONObject.get("renderType");
                    String str = obj4 instanceof String ? (String) obj4 : null;
                    if (zA || i.a(str, "csr")) {
                        errorInfoFromMsg$default = null;
                    } else if (iIntValue == -1) {
                        errorInfoFromMsg$default = ErrorCode.fromMsg$default(ErrorCode.ERROR_HTML_NETWORK_NOT_BIND, null, 1, null);
                    } else if (iIntValue == 0) {
                        errorInfoFromMsg$default = ErrorCode.fromMsg$default(ErrorCode.ERROR_HTML_NO_START, null, 1, null);
                    } else if (iIntValue == 1) {
                        errorInfoFromMsg$default = ErrorCode.fromMsg$default(ErrorCode.ERROR_HTML_RESPONSE, null, 1, null);
                    } else if (iIntValue == 2) {
                        errorInfoFromMsg$default = ErrorCode.fromMsg$default(ErrorCode.ERROR_HTML_RECEIVE_DATA, null, 1, null);
                    } else if (iIntValue != 3 && iIntValue >= 4) {
                        Result.constructor-impl(l.a);
                        errorInfoFromMsg$default = null;
                    } else {
                        errorInfoFromMsg$default = ErrorCode.fromMsg$default(ErrorCode.ERROR_HTML_NO_FINISH, null, 1, null);
                    }
                } else if (num.intValue() == 404) {
                    errorInfoFromMsg$default = ErrorCode.fromMsg$default(ErrorCode.ERROR_HTML_404_NOT_FOUND, null, 1, null);
                } else if (num.intValue() == 302) {
                    Object obj5 = jSONObject.get("redirect_url");
                    if (er.a.r(obj5 instanceof String ? (String) obj5 : null)) {
                        errorInfoFromMsg$default = ErrorCode.fromMsg$default(ErrorCode.ERROR_HTML_404_NOT_FOUND, null, 1, null);
                    } else if (num.intValue() == 500) {
                        errorInfoFromMsg$default = ErrorCode.fromMsg$default(ErrorCode.ERROR_HTML_500_SERVER_ERROR, null, 1, null);
                    } else {
                        obj = jSONObject.get("htmlErrorMessage");
                        if (obj != null || (msg = obj.toString()) == null) {
                            msg = ErrorCode.ERROR_HTML_RESPONSE_ERROR.getMsg();
                        }
                        if (num.intValue() >= 0) {
                            iAbs = num.intValue();
                            i = 3000000;
                        } else {
                            iAbs = Math.abs(num.intValue());
                            i = 3100000;
                        }
                        errorInfoFromMsg$default = new ErrorInfo(iAbs + i, msg);
                    }
                } else if (num.intValue() == 500) {
                    errorInfoFromMsg$default = ErrorCode.fromMsg$default(ErrorCode.ERROR_HTML_500_SERVER_ERROR, null, 1, null);
                } else {
                    obj = jSONObject.get("htmlErrorMessage");
                    if (obj != null) {
                        msg = ErrorCode.ERROR_HTML_RESPONSE_ERROR.getMsg();
                    } else {
                        msg = ErrorCode.ERROR_HTML_RESPONSE_ERROR.getMsg();
                    }
                    if (num.intValue() >= 0) {
                        iAbs = num.intValue();
                        i = 3000000;
                    } else {
                        iAbs = Math.abs(num.intValue());
                        i = 3100000;
                    }
                    errorInfoFromMsg$default = new ErrorInfo(iAbs + i, msg);
                }
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        if (errorInfoFromMsg$default != null) {
            arrayList.add(errorInfoFromMsg$default);
        }
        if (!NetworkStatusHelper.d()) {
            arrayList.add(ErrorCode.fromMsg$default(ErrorCode.ERROR_NETWORK, null, 1, null));
        }
        Object obj6 = jSONObject != null ? jSONObject.get("responseCode") : null;
        Integer num3 = obj6 instanceof Integer ? (Integer) obj6 : null;
        Object obj7 = jSONObject != null ? jSONObject.get("netErrorCode") : null;
        Integer num4 = obj7 instanceof Integer ? (Integer) obj7 : null;
        if (num3 != null && num3.intValue() == 417 && num4 != null && num4.intValue() == -200) {
            arrayList.add(ErrorCode.fromMsg$default(ErrorCode.ERROR_NETWORK, null, 1, null));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj8 : arrayList) {
            if (((ErrorInfo) obj8).isFatalError()) {
                arrayList2.add(obj8);
            }
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int subCode = ((ErrorInfo) next).getSubCode();
                do {
                    Object next2 = it.next();
                    int subCode2 = ((ErrorInfo) next2).getSubCode();
                    if (subCode > subCode2) {
                        next = next2;
                        subCode = subCode2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        ErrorInfo errorInfo = (ErrorInfo) next;
        if (errorInfo != null) {
            linkedHashMap.put("fatalCode", String.valueOf(errorInfo.getCode()));
            linkedHashMap.put("fatalSubcode", String.valueOf(errorInfo.getSubCode()));
            linkedHashMap.put("fatalMessage", errorInfo.getMessage());
        }
        try {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj9 : arrayList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    r.l();
                    throw null;
                }
                ErrorInfo errorInfo2 = (ErrorInfo) obj9;
                if (i2 < WhiteDetectConfig.d.T()) {
                    arrayList3.add(errorInfo2);
                }
                i2 = i3;
            }
            String jSONString = JSON.toJSONString(arrayList3);
            i.e(jSONString, "toJSONString(arrayList)");
            linkedHashMap.put("errorList", jSONString);
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:148:0x04ac  */
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final HashMap<String, String> d(@NotNull JSONObject jSONObject, @NotNull c cVar, long j, @NotNull List<ErrorInfo> list, @Nullable Bitmap bitmap) {
        Map mapK;
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "927282389")) {
            return (HashMap) iSurgeon.surgeon$dispatch("927282389", new Object[]{this, jSONObject, cVar, Long.valueOf(j), list, bitmap});
        }
        i.f(list, "adcErrorList");
        HashMap<String, String> map = new HashMap<>();
        long jLongValue = v.a().longValue() - this.b;
        String string = jSONObject.getString("manifestUrl");
        String strA = InitSecurityBridge.BLANK_STRING;
        String str = string == null ? InitSecurityBridge.BLANK_STRING : string;
        ArrayList<String> arrayListI = r.i(new String[]{"renderType", "activityId", "hitUPRPreload", "webViewGetType", "isPageInGray", "pageEnv", "clientChunk1RenderEnd", "clientChunk2RenderEnd", PerformanceApi.KEY_CLIENT_CHUNK3_RENDER_END, "traceId", AHEWrapperView.TEMPLATE, "firstChunkCacheType", "isRebuild", "requestHTMLStages", "htmlRequestForeground", "netErrorCode", "swiftError", "pageStreamSSRError", "renderProcessGone", "htmlDataSize", "firstChunkParsed", "x-falco-id"});
        List<String> listH0 = WhiteDetectConfig.d.h0();
        if (!listH0.isEmpty()) {
            for (String str2 : listH0) {
                if (!arrayListI.contains(str2)) {
                    arrayListI.add(str2);
                }
            }
        }
        for (String str3 : arrayListI) {
            try {
                map.put(str3, b.a(jSONObject.get(str3)));
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        String str4 = "responseCode";
        for (Map.Entry entry : i0.i(new Pair[]{new Pair("manifestUrl", DialogData.ActionBtn.ACTION_URL), new Pair("pageId", "whPid"), new Pair("responseCode", "htmlResponseCode"), new Pair("redirect_url", "redirectUrl")}).entrySet()) {
            try {
                map.put((String) entry.getValue(), b.a(jSONObject.get(entry.getKey())));
                Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(g.a(th2));
            }
        }
        if (WhiteDetectConfig.d.K()) {
            try {
                Object obj = jSONObject.get("clientChunk2RenderEnd");
                Long l = obj instanceof Long ? (Long) obj : null;
                long jLongValue2 = l != null ? l.longValue() : -1L;
                Object obj2 = jSONObject.get(PerformanceApi.KEY_CLIENT_CHUNK3_RENDER_END);
                Long l2 = obj2 instanceof Long ? (Long) obj2 : null;
                try {
                    long jMax = Math.max(jLongValue2, l2 != null ? l2.longValue() : -1L);
                    map.put("clientRenderEnd", b.b(jMax > 0));
                    Result.constructor-impl((String) map.put("detectAfterRenderEnd", b.b(cVar.c() > jMax)));
                } catch (Throwable th3) {
                    th = th3;
                    Result.constructor-impl(g.a(th));
                }
            } catch (Throwable th4) {
                th = th4;
                str4 = "responseCode";
            }
        } else {
            str4 = "responseCode";
        }
        map.putAll(cVar.d());
        com.aliexpress.adc.monitor.g.a aVar = com.aliexpress.adc.monitor.g.c;
        map.put("isColdStart", b.b(aVar.b()));
        map.put("totalTime", b.a(Long.valueOf(jLongValue)));
        map.put("stayTime", b.a(Long.valueOf(j)));
        m mVar = m.a;
        map.put("deviceLevel", String.valueOf(mVar.a()));
        map.put("deviceScore", String.valueOf(mVar.b()));
        map.put("container", "ADC");
        map.put("isSystem", b.b(!i.a(jSONObject.get("ucWebview"), "true")));
        NetWorkStatus netWorkStatus = NetWorkStatus.a;
        map.put("badNetByAMDC", b.b(netWorkStatus.h()));
        map.put("badNetBySpeed", b.b(netWorkStatus.i()));
        map.put("netSpeed", b.a(Double.valueOf(netWorkStatus.e())));
        map.put("isForegroundApp", b.b(com.aliexpress.framework.base.g.g().j()));
        ke.i.a aVar2 = ke.i.q;
        if (aVar2 != null) {
            strA = aVar2.a();
        }
        i.e(strA, "getAppLang()");
        map.put("lang", strA);
        String appCurrencyCode = bb0.b.j().getAppCurrencyCode();
        i.e(appCurrencyCode, "getInstance().appCurrencyCode");
        map.put("currency", appCurrencyCode);
        map.put("from", "unknown");
        if (w.u(str, "push", false)) {
            map.put("from", "push");
        } else if (w.u(str, "_launchtid", true)) {
            map.put("from", "launch");
        } else {
            String queryParameter = x.b(str).getQueryParameter("spm");
            if (queryParameter == null) {
                queryParameter = jSONObject.getString("spm");
            }
            if (queryParameter != null && w.u(queryParameter, ".", false)) {
                map.put("spm", queryParameter);
                List listM = w.M(queryParameter, new String[]{"."}, 0, 6);
                if (listM.size() >= 2 && ((CharSequence) listM.get(1)).length() > 0) {
                    map.put("from", listM.get(1));
                }
            }
        }
        String strA2 = aVar.a(jSONObject);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1245756159")) {
            mapK = (Map) iSurgeon2.surgeon$dispatch("1245756159", new Object[]{this, strA2, Long.valueOf(j), cVar});
        } else {
            boolean zJ = cVar.j();
            boolean zI = cVar.i();
            mapK = i0.k(new Pair[]{new Pair("renderType", strA2), new Pair("isWhite", b.b(j > ((long) WhiteDetectConfig.d.e0()) && zJ && zI)), new Pair("isWhiteBySnapShot", b.b(zJ)), new Pair("isWhiteByJS", b.b(zI))});
        }
        map.putAll(mapK);
        map.putAll(c(jSONObject, list));
        if (bitmap != null) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1128132366")) {
                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("-1128132366", new Object[]{this, jSONObject, cVar, bitmap})).booleanValue();
            } else {
                WhiteDetectConfig whiteDetectConfig = WhiteDetectConfig.d;
                if (whiteDetectConfig.N() && !whiteDetectConfig.R() && mVar.b() >= whiteDetectConfig.O() && i.a(jSONObject.get(str4), 200)) {
                    Object obj3 = jSONObject.get("traceId");
                    String str5 = obj3 instanceof String ? (String) obj3 : null;
                    if (str5 == null || str5.length() == 0) {
                        zBooleanValue = false;
                    } else {
                        List<String> listA = whiteDetectConfig.A();
                        if (listA.isEmpty() || !listA.contains(e.q().g())) {
                            String string2 = jSONObject.getString("pageId");
                            if (string2 != null && string2.length() != 0) {
                                List<String> listP = whiteDetectConfig.P();
                                if (!listP.isEmpty() && !listP.contains(string2)) {
                                    zBooleanValue = false;
                                }
                            }
                            zBooleanValue = cVar.e() >= ((double) whiteDetectConfig.x()) && cVar.b() < ((double) whiteDetectConfig.w());
                            if (zBooleanValue) {
                                TaskUtil.h(new aa0.w(bitmap, 5), ManifestProperty.FetchType.DEFAULT);
                            }
                        } else {
                            zBooleanValue = false;
                        }
                    }
                } else {
                    zBooleanValue = false;
                }
            }
            if (zBooleanValue) {
                map.put("cvScreenShot", "1");
            } else {
                map.put("cvScreenShot", "0");
            }
        } else {
            map.put("cvScreenShot", "0");
        }
        String str6 = (String) map.get("fatalCode");
        int i = str6 != null ? Integer.parseInt(str6) : -1;
        if (cVar.h() && !r.g(new Integer[]{2, 3}).contains(Integer.valueOf(i)) && WhiteDetectConfig.d.M()) {
            String strA3 = k.a(str);
            if (!(strA3 == null || strA3.length() == 0)) {
                map.put("regionCookie", strA3);
            }
        }
        return map;
    }

    @NotNull
    public final Map<String, String> e(@NotNull String str, @NotNull c cVar, @NotNull List<ErrorInfo> list) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1697440120")) {
            return (Map) iSurgeon.surgeon$dispatch("1697440120", new Object[]{this, str, cVar, list});
        }
        i.f(list, "adcErrorList");
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair(DialogData.ActionBtn.ACTION_URL, str), new Pair("totalTime", b.a(Long.valueOf(v.a().longValue() - this.b)))});
        if (str.length() > 0) {
            try {
                Uri uriB = x.b(str);
                String strM = er.a.m(uriB);
                if (TextUtils.isEmpty(strM)) {
                    String path = uriB.getPath();
                    str2 = path != null ? (String) linkedHashMapK.put("whPid", path) : null;
                } else {
                    str2 = (String) linkedHashMapK.put("whPid", strM);
                }
                Result.constructor-impl(str2);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        linkedHashMapK.putAll(c(null, list));
        linkedHashMapK.put("isColdStart", b.b(com.aliexpress.adc.monitor.g.c.b()));
        linkedHashMapK.putAll(cVar.d());
        return linkedHashMapK;
    }

    @NotNull
    public final JSONObject f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-424372327") ? (JSONObject) iSurgeon.surgeon$dispatch("-424372327", new Object[]{this}) : this.a;
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1786524966")) {
            iSurgeon.surgeon$dispatch("1786524966", new Object[]{this});
            return;
        }
        try {
            Long lA = v.a();
            i.e(lA, "uptimeMillis()");
            this.b = lA.longValue();
            this.a.put("startTime", v.a());
        } catch (Throwable unused) {
        }
    }
}
