package tw;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.page.preload.HomePreloadManager;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.collections.v;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import o40.h;
import o40.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static JSONArray b;

    @NotNull
    public static final f a = new f();

    @NotNull
    public static final ConcurrentHashMap<String, o40.f> c = new ConcurrentHashMap<>();

    @NotNull
    public static final ConcurrentHashMap<String, o40.f> d = new ConcurrentHashMap<>();

    @NotNull
    public static final ConcurrentHashMap<String, o40.f> e = new ConcurrentHashMap<>();

    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n*L\n1#1,328:1\n*E\n"})
    public static final class a<T> implements Comparator {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1353228373")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1353228373", new Object[]{this, t, t2})).intValue();
            }
            boolean z = t2 instanceof JSONObject;
            JSONObject jSONObject = z ? (JSONObject) t2 : null;
            int intValue = jSONObject != null ? jSONObject.getIntValue("width") : 0;
            JSONObject jSONObject2 = z ? (JSONObject) t2 : null;
            Integer numValueOf = Integer.valueOf(intValue * (jSONObject2 != null ? jSONObject2.getIntValue("height") : 0));
            boolean z2 = t instanceof JSONObject;
            JSONObject jSONObject3 = z2 ? (JSONObject) t : null;
            int intValue2 = jSONObject3 != null ? jSONObject3.getIntValue("width") : 0;
            JSONObject jSONObject4 = z2 ? (JSONObject) t : null;
            return fv1.a.a(numValueOf, Integer.valueOf(intValue2 * (jSONObject4 != null ? jSONObject4.getIntValue("height") : 0)));
        }
    }

    @Nullable
    public final JSONArray a() {
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "460403561")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("460403561", new Object[]{this});
        }
        try {
            b = new JSONArray();
            String strB = gg0.c.b(com.aidc.immortal.a.a.getCacheDir() + "/homeData/home_sketch_image_cache_list");
            if (!TextUtils.isEmpty(strB)) {
                JSONArray array = JSON.parseArray(strB);
                JSONArray jSONArray2 = b;
                if (jSONArray2 != null) {
                    jSONArray2.addAll(array);
                }
            }
            if (HomePreloadManager.a.f() && x40.e.a.b0()) {
                return b;
            }
            String strB2 = gg0.c.b(com.aidc.immortal.a.a.getCacheDir() + "/homeData/home_first_page_image_cache_list");
            if (!TextUtils.isEmpty(strB2) && (jSONArray = b) != null) {
                jSONArray.addAll(JSON.parseArray(strB2));
            }
            return b;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return null;
        }
    }

    @Nullable
    public final o40.f b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-347349231")) {
            return (o40.f) iSurgeon.surgeon$dispatch("-347349231", new Object[]{this, str});
        }
        i.f(str, "originUrl");
        ConcurrentHashMap<String, o40.f> concurrentHashMap = e;
        o40.f value = null;
        if (concurrentHashMap != null) {
            ArrayList arrayList = new ArrayList(concurrentHashMap.size());
            for (Map.Entry<String, o40.f> entry : concurrentHashMap.entrySet()) {
                if (w.u(String.valueOf(entry.getKey()), str, false)) {
                    value = entry.getValue();
                }
                arrayList.add(l.a);
            }
        }
        return value;
    }

    public final void c(@Nullable JSONArray jSONArray) {
        char c2;
        ImageView.ScaleType scaleType;
        String string;
        int i = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "216277950")) {
            iSurgeon.surgeon$dispatch("216277950", new Object[]{this, jSONArray});
            return;
        }
        if (x40.e.a.a0()) {
            if (jSONArray != null && jSONArray.size() > 1) {
                v.x(jSONArray, new a());
            }
            if (jSONArray != null) {
                int i2 = 0;
                for (Object obj : jSONArray) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        r.l();
                        throw null;
                    }
                    JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                    int intValue = jSONObject != null ? jSONObject.getIntValue("width") : 0;
                    int intValue2 = jSONObject != null ? jSONObject.getIntValue("height") : 0;
                    String string2 = jSONObject != null ? jSONObject.getString(DialogData.ActionBtn.ACTION_URL) : null;
                    String str = InitSecurityBridge.BLANK_STRING;
                    if (string2 == null) {
                        string2 = InitSecurityBridge.BLANK_STRING;
                    }
                    String string3 = jSONObject != null ? jSONObject.getString("decideUrl") : null;
                    if (string3 == null) {
                        string3 = InitSecurityBridge.BLANK_STRING;
                    }
                    String string4 = jSONObject != null ? jSONObject.getString("templateName") : null;
                    if (string4 != null) {
                        str = string4;
                    }
                    int iOrdinal = (jSONObject == null || (string = jSONObject.getString("scaleType")) == null) ? ImageView.ScaleType.FIT_CENTER.ordinal() : Integer.parseInt(string);
                    f fVar = a;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (!InstrumentAPI.support(iSurgeon2, "-2086048094")) {
                        ImageView.ScaleType[] scaleTypeArrValues = ImageView.ScaleType.values();
                        int length = scaleTypeArrValues.length;
                        int i4 = 0;
                        while (true) {
                            if (i4 >= length) {
                                c2 = 2;
                                scaleType = ImageView.ScaleType.FIT_CENTER;
                                break;
                            }
                            ImageView.ScaleType scaleType2 = scaleTypeArrValues[i4];
                            c2 = 2;
                            if (iOrdinal == scaleType2.ordinal()) {
                                scaleType = scaleType2;
                                break;
                            }
                            i4++;
                        }
                    } else {
                        Integer numValueOf = Integer.valueOf(iOrdinal);
                        Object[] objArr = new Object[i];
                        objArr[0] = fVar;
                        objArr[1] = numValueOf;
                        scaleType = (ImageView.ScaleType) iSurgeon2.surgeon$dispatch("-2086048094", objArr);
                        c2 = 2;
                    }
                    PainterScaleType painterScaleTypeCovert = PainterScaleType.covert(scaleType);
                    i.e(painterScaleTypeCovert, "covert(parseScaleType(scaleType))");
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-803165374")) {
                        Integer numValueOf2 = Integer.valueOf(intValue);
                        Integer numValueOf3 = Integer.valueOf(intValue2);
                        Object[] objArr2 = new Object[7];
                        objArr2[0] = fVar;
                        objArr2[1] = str;
                        objArr2[c2] = string2;
                        objArr2[3] = string3;
                        objArr2[4] = numValueOf2;
                        objArr2[5] = numValueOf3;
                        objArr2[6] = painterScaleTypeCovert;
                        iSurgeon3.surgeon$dispatch("-803165374", objArr2);
                    } else {
                        String str2 = !TextUtils.isEmpty(string3) ? string3 : string2;
                        if (!TextUtils.isEmpty(str2)) {
                            RequestParams requestParamsW0 = RequestParams.p().j(Bitmap.Config.RGB_565).S0(intValue).P(intValue2).O0(str2).A0("scene_home_page_launch").g0(true).n0(RequestParams.Priority.HIGH).v0().w0(painterScaleTypeCovert);
                            e eVar = new e();
                            e.put(string2, new o40.f(string2, string3, intValue, intValue2));
                            te.g.h(com.aidc.immortal.a.a).H(true).x(eVar, requestParamsW0);
                            h hVar = h.a;
                            String strC0 = j.a.c0();
                            if (hVar.c()) {
                                StringBuilder sbB = android.taobao.windvane.extra.uc.v.b(strC0, ": ");
                                StringBuilder sbD = com.aliexpress.framework.pojo.b.d(intValue, "lifecycle--preLoad firstScreenImage start: ", str, ", ", " * ");
                                sbD.append(intValue2);
                                sbD.append(' ');
                                sbD.append(string2);
                                sbD.append(' ');
                                sbD.append(string3);
                                sbB.append(sbD.toString());
                                System.out.println((Object) sbB.toString());
                                if (hVar.d()) {
                                    ArrayList<String> arrayListA = hVar.a();
                                    StringBuilder sbD2 = com.aliexpress.framework.pojo.b.d(intValue, "lifecycle--preLoad firstScreenImage start: ", str, ", ", " * ");
                                    sbD2.append(intValue2);
                                    sbD2.append(' ');
                                    sbD2.append(string2);
                                    sbD2.append(' ');
                                    sbD2.append(string3);
                                    arrayListA.add(sbD2.toString());
                                }
                            }
                        }
                    }
                    i2 = i3;
                    i = 2;
                }
            }
        }
    }

    public final void d(@Nullable String str, @NotNull o40.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1867617067")) {
            iSurgeon.surgeon$dispatch("-1867617067", new Object[]{this, str, fVar});
        } else {
            if (o40.e.a.j() || TextUtils.isEmpty(str)) {
                return;
            }
            ConcurrentHashMap<String, o40.f> concurrentHashMap = c;
            i.c(str);
            concurrentHashMap.put(str, fVar);
        }
    }

    public final void e(@Nullable String str, @NotNull o40.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1830872219")) {
            iSurgeon.surgeon$dispatch("-1830872219", new Object[]{this, str, fVar});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ConcurrentHashMap<String, o40.f> concurrentHashMap = d;
            i.c(str);
            concurrentHashMap.put(str, fVar);
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1252897101")) {
            iSurgeon.surgeon$dispatch("-1252897101", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1276626684")) {
            iSurgeon2.surgeon$dispatch("-1276626684", new Object[]{this});
        } else {
            ConcurrentHashMap<String, o40.f> concurrentHashMap = d;
            if (!concurrentHashMap.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                new ArrayList();
                for (Map.Entry<String, o40.f> entry : concurrentHashMap.entrySet()) {
                    JSONObject jSONObject = new JSONObject();
                    o40.f value = entry.getValue();
                    o40.f fVar = value instanceof o40.f ? value : null;
                    jSONObject.put("templateName", fVar != null ? fVar.c : null);
                    o40.f value2 = entry.getValue();
                    o40.f fVar2 = value2 instanceof o40.f ? value2 : null;
                    jSONObject.put(DialogData.ActionBtn.ACTION_URL, fVar2 != null ? fVar2.a : null);
                    o40.f value3 = entry.getValue();
                    o40.f fVar3 = value3 instanceof o40.f ? value3 : null;
                    jSONObject.put("decideUrl", fVar3 != null ? fVar3.b : null);
                    o40.f value4 = entry.getValue();
                    o40.f fVar4 = value4 instanceof o40.f ? value4 : null;
                    jSONObject.put("width", fVar4 != null ? Integer.valueOf(fVar4.d) : null);
                    o40.f value5 = entry.getValue();
                    o40.f fVar5 = value5 instanceof o40.f ? value5 : null;
                    jSONObject.put("height", fVar5 != null ? Integer.valueOf(fVar5.e) : null);
                    o40.f value6 = entry.getValue();
                    o40.f fVar6 = value6 instanceof o40.f ? value6 : null;
                    jSONObject.put("scaleType", fVar6 != null ? Integer.valueOf(fVar6.f) : null);
                    jSONArray.add(jSONObject);
                }
                gg0.c.e(com.aidc.immortal.a.a.getCacheDir() + "/homeData/home_sketch_image_cache_list", jSONArray.toJSONString());
                h hVar = h.a;
                String strC0 = j.a.c0();
                if (hVar.c()) {
                    System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(strC0, ": home image cache save success"));
                    if (hVar.d()) {
                        hVar.a().add("home image cache save success");
                    }
                }
            }
        }
        ConcurrentHashMap<String, o40.f> concurrentHashMap2 = c;
        if (concurrentHashMap2.isEmpty()) {
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        new ArrayList();
        for (Map.Entry<String, o40.f> entry2 : concurrentHashMap2.entrySet()) {
            JSONObject jSONObject2 = new JSONObject();
            o40.f value7 = entry2.getValue();
            o40.f fVar7 = value7 instanceof o40.f ? value7 : null;
            jSONObject2.put("templateName", fVar7 != null ? fVar7.c : null);
            o40.f value8 = entry2.getValue();
            o40.f fVar8 = value8 instanceof o40.f ? value8 : null;
            jSONObject2.put(DialogData.ActionBtn.ACTION_URL, fVar8 != null ? fVar8.a : null);
            o40.f value9 = entry2.getValue();
            o40.f fVar9 = value9 instanceof o40.f ? value9 : null;
            jSONObject2.put("decideUrl", fVar9 != null ? fVar9.b : null);
            o40.f value10 = entry2.getValue();
            o40.f fVar10 = value10 instanceof o40.f ? value10 : null;
            jSONObject2.put("width", fVar10 != null ? Integer.valueOf(fVar10.d) : null);
            o40.f value11 = entry2.getValue();
            o40.f fVar11 = value11 instanceof o40.f ? value11 : null;
            jSONObject2.put("height", fVar11 != null ? Integer.valueOf(fVar11.e) : null);
            o40.f value12 = entry2.getValue();
            o40.f fVar12 = value12 instanceof o40.f ? value12 : null;
            jSONObject2.put("scaleType", fVar12 != null ? Integer.valueOf(fVar12.f) : null);
            jSONArray2.add(jSONObject2);
        }
        gg0.c.e(com.aidc.immortal.a.a.getCacheDir() + "/homeData/home_first_page_image_cache_list", jSONArray2.toJSONString());
        h hVar2 = h.a;
        String strC1 = j.a.c0();
        if (hVar2.c()) {
            System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(strC1, ": home image cache save success"));
            if (hVar2.d()) {
                hVar2.a().add("home image cache save success");
            }
        }
    }
}
