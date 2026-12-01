package o40;

import android.text.TextUtils;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @Nullable
    public final JSONObject a(@Nullable String str, @NotNull String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1413949845")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1413949845", new Object[]{this, str, str2, str3});
        }
        try {
            String strB = InitSecurityBridge.BLANK_STRING;
            e eVar = e.a;
            if (eVar.c()) {
                strB = c.a.a("home_ahe_data_" + str2 + '_' + ((Object) str));
                if (TextUtils.isEmpty(strB)) {
                    strB = gg0.c.b(com.aidc.immortal.a.a.getCacheDir() + "/aheData/home_ahe_data_" + str2 + '_' + ((Object) str));
                }
            } else if (TextUtils.isEmpty(InitSecurityBridge.BLANK_STRING)) {
                strB = gg0.c.b(com.aidc.immortal.a.a.getCacheDir() + "/aheData/home_ahe_data_" + str2 + '_' + ((Object) str));
            }
            JSONObject object = JSON.parseObject(strB);
            Map<String, JSONObject> mapE = eVar.e();
            kotlin.jvm.internal.i.c(str);
            kotlin.jvm.internal.i.e(object, "parseObject");
            mapE.put(str, object);
            return object;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return null;
        }
    }

    @Nullable
    public final Object b(@Nullable String str, @NotNull String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-85877427")) {
            return iSurgeon.surgeon$dispatch("-85877427", new Object[]{this, str, str2, str3});
        }
        try {
            String strB = InitSecurityBridge.BLANK_STRING;
            if (e.a.c()) {
                strB = c.a.a("home_ahe_template_" + str2 + '_' + ((Object) str));
                if (TextUtils.isEmpty(strB)) {
                    strB = gg0.c.b(com.aidc.immortal.a.a.getCacheDir() + "/aheData/home_ahe_template_" + str2 + '_' + ((Object) str));
                }
            } else if (TextUtils.isEmpty(InitSecurityBridge.BLANK_STRING)) {
                strB = gg0.c.b(com.aidc.immortal.a.a.getCacheDir() + "/aheData/home_ahe_template_" + str2 + '_' + ((Object) str));
            }
            JSONObject object = JSON.parseObject(strB);
            AHETemplateItem aHETemplateItem = new AHETemplateItem();
            aHETemplateItem.name = object.getString("templateName");
            Long l = object.getLong("version");
            kotlin.jvm.internal.i.e(l, "templateInfo.getLong(\"version\")");
            aHETemplateItem.version = l.longValue();
            aHETemplateItem.templateUrl = object.getString(DialogData.ActionBtn.ACTION_URL);
            o5.h hVar = new o5.h();
            hVar.a = object.getString("filePath");
            kotlin.l lVar = kotlin.l.a;
            aHETemplateItem.packageInfo = hVar;
            return aHETemplateItem;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return null;
        }
    }

    public final void c(@NotNull JSONObject jSONObject, @NotNull String str, @NotNull AHETemplateItem aHETemplateItem, @NotNull JSONArray jSONArray) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1381645035")) {
            iSurgeon.surgeon$dispatch("-1381645035", new Object[]{this, jSONObject, str, aHETemplateItem, jSONArray});
            return;
        }
        kotlin.jvm.internal.i.f(str, "floorId");
        kotlin.jvm.internal.i.f(aHETemplateItem, "it");
        jSONObject.put("floorId", str);
        jSONObject.put("templateName", aHETemplateItem.name);
        jSONObject.put("version", Long.valueOf(aHETemplateItem.version));
        jSONObject.put(DialogData.ActionBtn.ACTION_URL, aHETemplateItem.templateUrl);
        jSONObject.put("type", IGlobalHouyiService.Constant.TYPE_AHE);
        o5.h hVar = aHETemplateItem.packageInfo;
        String str3 = InitSecurityBridge.BLANK_STRING;
        if (hVar != null && (str2 = hVar.a) != null) {
            str3 = str2;
        }
        jSONObject.put("filePath", str3);
        e eVar = e.a;
        JSONObject jSONObject2 = eVar.h().get(str);
        c cVar = c.a;
        if (jSONObject2 != null) {
            if (eVar.c()) {
                cVar.b("home_ahe_data_" + ((Object) aHETemplateItem.name) + '_' + str, jSONObject2.toString());
            } else {
                gg0.c.e(com.aidc.immortal.a.a.getCacheDir() + "/aheData/home_ahe_data_" + ((Object) aHETemplateItem.name) + '_' + str, jSONObject2.toString());
            }
        }
        if (eVar.c()) {
            cVar.b("home_ahe_template_" + ((Object) aHETemplateItem.name) + '_' + str, jSONObject.toString());
        } else {
            gg0.c.e(com.aidc.immortal.a.a.getCacheDir() + "/aheData/home_ahe_template_" + ((Object) aHETemplateItem.name) + '_' + str, jSONObject.toString());
        }
        JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("floorId", str);
        jSONObjectA.put("templateName", aHETemplateItem.name);
        jSONObjectA.put("version", Long.valueOf(aHETemplateItem.version));
        jSONObjectA.put("containerType", IGlobalHouyiService.Constant.TYPE_AHE);
        kotlin.l lVar = kotlin.l.a;
        jSONArray.add(jSONObjectA);
    }
}
