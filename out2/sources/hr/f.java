package hr;

import android.net.Uri;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import dr.g;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nSceneTypeTransformer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SceneTypeTransformer.kt\ncom/aliexpress/adc/router/process/transfromer/SceneTypeTransformer\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,73:1\n215#2,2:74\n*S KotlinDebug\n*F\n+ 1 SceneTypeTransformer.kt\ncom/aliexpress/adc/router/process/transfromer/SceneTypeTransformer\n*L\n53#1:74,2\n*E\n"})
public final class f extends dr.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // dr.e
    public final boolean a(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1443080097") ? ((Boolean) iSurgeon.surgeon$dispatch("-1443080097", new Object[]{this, gVar})).booleanValue() : super.a(gVar);
    }

    @Override // dr.e
    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1905684439") ? (String) iSurgeon.surgeon$dispatch("-1905684439", new Object[]{this}) : "sceneType";
    }

    @Override // dr.e
    @Nullable
    public final Uri c(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1541799001")) {
            return (Uri) iSurgeon.surgeon$dispatch("1541799001", new Object[]{this, gVar});
        }
        Uri uriE = gVar.e();
        JSONObject jSONObjectB = gVar.b();
        if (jSONObjectB == null) {
            return null;
        }
        String string = jSONObjectB.getString("sceneType");
        if (i.a(string, "embed")) {
            jSONObjectB.put("adc_scenetype", "embed");
            return e(uriE, i0.k(new Pair[]{new Pair("adc_scenetype", "embed"), new Pair("embed", "true")}));
        }
        if (!i.a(string, "tabBar")) {
            return null;
        }
        jSONObjectB.put("adc_scenetype", "tabbar");
        return e(uriE, i0.k(new Pair[]{new Pair("adc_scenetype", "tabbar")}));
    }

    public final Uri e(Uri uri, LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1897012631")) {
            return (Uri) iSurgeon.surgeon$dispatch("1897012631", new Object[]{this, uri, linkedHashMap});
        }
        if (linkedHashMap.isEmpty()) {
            return uri;
        }
        try {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (uri.getQueryParameter(str) == null) {
                    builderBuildUpon.appendQueryParameter(str, str2);
                }
            }
            Uri uriBuild = builderBuildUpon.build();
            i.e(uriBuild, "newUriBuilder.build()");
            return uriBuild;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return uri;
        }
    }
}
