package pq;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.prefetch.html.k;
import com.aliexpress.adc.utils.d;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.framework.init.image.OkHttpClient3Factory;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.x;
import okhttp3.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ur.c;
import wa0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nManifestPrefetchHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ManifestPrefetchHelper.kt\ncom/aliexpress/adc/manifest/provider/assets/ManifestPrefetchHelper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,151:1\n215#2,2:152\n215#2,2:154\n*S KotlinDebug\n*F\n+ 1 ManifestPrefetchHelper.kt\ncom/aliexpress/adc/manifest/provider/assets/ManifestPrefetchHelper\n*L\n119#1:152,2\n122#1:154,2\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @Nullable
    public static x b;

    @NotNull
    public static final ConcurrentHashMap<String, String> c;

    static {
        ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
        c = concurrentHashMap;
        try {
            String strB = wa0.a.b();
            i.e(strB, "getTTID()");
            concurrentHashMap.put("x-ttid", strB);
            concurrentHashMap.put("x-app-ver", b.c() + '.' + b.b());
            String strC = ne.a.c(com.aidc.immortal.a.a);
            i.e(strC, "getWdmDeviceId(ApplicationContext.getContext())");
            concurrentHashMap.put("x-utdid", strC);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final y a(String str) {
        Map map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1959981035")) {
            return (y) iSurgeon.surgeon$dispatch("1959981035", new Object[]{this, str});
        }
        y.a aVar = new y.a();
        aVar.g(str);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1754939471")) {
            map = (Map) iSurgeon2.surgeon$dispatch("1754939471", new Object[]{this, str});
        } else {
            LinkedHashMap linkedHashMapC = d1.c("accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,image/apng,*/*,image/avif;q=0.8");
            linkedHashMapC.put("user-agent", k.b());
            try {
                linkedHashMapC.putAll(c.a.b(str));
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
            map = linkedHashMapC;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (str3 == null) {
                str3 = InitSecurityBridge.BLANK_STRING;
            }
            aVar.a(str2, str3);
        }
        for (Map.Entry<String, String> entry2 : c.entrySet()) {
            aVar.a(entry2.getKey(), entry2.getValue());
        }
        aVar.e(NetType.GET, (c0) null);
        return aVar.b();
    }

    public final JSONObject b(String str) {
        int i;
        int iC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-334643576")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-334643576", new Object[]{this, str});
        }
        try {
            int iC2 = w.C(str, "<script type=\"application/json\" id=\"J_manifest\">", 0, false, 6);
            if (iC2 != -1 && (iC = w.C(str, "</script>", (i = iC2 + 48), false, 4)) != -1) {
                String strSubstring = str.substring(0, iC2);
                i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                String strSubstring2 = str.substring(i, iC);
                i.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                if (strSubstring.length() != 0 && strSubstring2.length() != 0) {
                    JSONObject object = JSON.parseObject(strSubstring2);
                    String string = object.getString("assetsVersion");
                    if (string != null && string.length() != 0) {
                        if (object.getIntValue("maxAge") <= 0) {
                            d.o("ManifestPrefetchHelper: parseManifestData: manifest is invalid, maxAge is 0");
                            return null;
                        }
                        JSONArray jSONArray = object.getJSONArray("pages");
                        if (jSONArray == null) {
                            jSONArray = new JSONArray();
                        }
                        if (!jSONArray.isEmpty()) {
                            jSONArray.getJSONObject(0).put("document", strSubstring);
                            return object;
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("document", strSubstring);
                        jSONArray.add(jSONObject);
                        object.put("pages", jSONArray);
                        return object;
                    }
                    d.o("ManifestPrefetchHelper: parseManifestData: manifest is invalid, version is null");
                    return null;
                }
            }
            return null;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return null;
        }
    }

    @Nullable
    public final JSONObject c(@NotNull String str) {
        x xVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-704935926")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-704935926", new Object[]{this, str});
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "603679789")) {
            xVar = (x) iSurgeon2.surgeon$dispatch("603679789", new Object[]{this});
        } else {
            xVar = b;
            if (xVar == null) {
                synchronized (a.class) {
                    try {
                        if (b == null) {
                            b = new OkHttpClient3Factory().d();
                        }
                        l lVar = l.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                xVar = b;
            }
        }
        if (xVar == null) {
            d.h("client is null");
            return null;
        }
        try {
            a aVar = a;
            d0 d0VarExecute = xVar.a(aVar.a(str)).execute();
            d.o("ManifestPrefetchHelper: requestSync: response = " + d0VarExecute.e + ", msg = " + d0VarExecute.d + ", url = " + str);
            if (d0VarExecute.h()) {
                e0 e0Var = d0VarExecute.h;
                byte[] bArrF = e0Var != null ? e0Var.f() : null;
                if (bArrF != null) {
                    return aVar.b(new String(bArrF, kotlin.text.d.b));
                }
            }
            Result.constructor-impl(l.a);
            return null;
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
            return null;
        }
    }
}
