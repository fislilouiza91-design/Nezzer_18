package uw;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.ahe.android.hybridengine.AHEEngineConfig;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import o40.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;
import x40.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    public static AHEngine b;

    public static void a(String str) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "549418957")) {
            iSurgeon.surgeon$dispatch("549418957", new Object[]{str});
            return;
        }
        if (str != null) {
            try {
                h hVar = h.a;
                if (hVar.c()) {
                    System.out.println((Object) ("AHETemplatePreDownload: " + "onConfig update origin value = ".concat(str)));
                    if (hVar.d()) {
                        hVar.a().add("onConfig update origin value = ".concat(str));
                    }
                }
                JSONArray jSONArrayC = a.c(str);
                if (jSONArrayC != null && jSONArrayC.size() > 0) {
                    if (b == null) {
                        b = new AHEngine(new AHEEngineConfig.a("homepage").a());
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : jSONArrayC) {
                        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                        if (jSONObject != null) {
                            AHETemplateItem aHETemplateItem = new AHETemplateItem();
                            aHETemplateItem.name = jSONObject.getString("name");
                            Object obj2 = jSONObject.get("version");
                            aHETemplateItem.version = (obj2 == null || (string = obj2.toString()) == null) ? -1L : Long.parseLong(string);
                            aHETemplateItem.templateUrl = jSONObject.getString(DialogData.ActionBtn.ACTION_URL);
                            arrayList.add(aHETemplateItem);
                        }
                    }
                    AHEngine aHEngine = b;
                    if (aHEngine != null) {
                        aHEngine.k(arrayList);
                    }
                    h hVar2 = h.a;
                    if (hVar2.c()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("AHETemplatePreDownload");
                        sb.append(": ");
                        sb.append("start download template: " + arrayList);
                        System.out.println((Object) sb.toString());
                        if (hVar2.d()) {
                            hVar2.a().add("start download template: " + arrayList);
                        }
                    }
                }
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return;
            }
        }
        Result.constructor-impl(l.a);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2073952147")) {
            iSurgeon.surgeon$dispatch("2073952147", new Object[]{this});
        } else {
            zg0.a.e("ae_android_AHE_pre_download", new com.aliexpress.android.placeorder.ui.c());
        }
    }

    public final JSONArray c(String str) {
        int iIntValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1581364039")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("1581364039", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = (JSONObject) JSON.parseObject(str, JSONObject.class);
        Object obj = jSONObject.get("version");
        if (obj instanceof String) {
            iIntValue = Integer.parseInt((String) obj);
        } else {
            iIntValue = obj instanceof Integer ? ((Number) obj).intValue() : 0;
        }
        f fVar = f.d;
        int iD = fVar.d("ahe_pre_download_version", 0);
        if (iIntValue <= 0 || iIntValue <= iD) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Object obj2 = jSONObject.get(e.q().g());
        JSONArray jSONArray2 = obj2 instanceof JSONArray ? (JSONArray) obj2 : null;
        Object obj3 = jSONObject.get("global");
        JSONArray jSONArray3 = obj3 instanceof JSONArray ? (JSONArray) obj3 : null;
        fVar.l("ahe_pre_download_version", iIntValue);
        if (jSONArray2 != null) {
            jSONArray.addAll(jSONArray2);
        }
        if (jSONArray3 != null) {
            jSONArray.addAll(jSONArray3);
        }
        return jSONArray;
    }
}
