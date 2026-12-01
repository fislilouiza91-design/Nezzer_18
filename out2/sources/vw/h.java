package vw;

import android.text.TextUtils;
import androidx.credentials.e1;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Result;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final h a = new h();

    @NotNull
    public static final String b;

    @NotNull
    public static final String c;

    static {
        com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, 48.0f);
        com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, 48.0f);
        com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, 78.0f);
        b = "pref_home_eu_country_list";
        c = "pref_home_choice_country_list";
    }

    public static void a(String str) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1264853851")) {
            iSurgeon.surgeon$dispatch("-1264853851", new Object[]{str});
            return;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                o40.h hVar = o40.h.a;
                if (hVar.c()) {
                    StringBuilder sb = new StringBuilder("homeABOrangeListener: ");
                    sb.append("onConfig update origin value = " + str);
                    System.out.println((Object) sb.toString());
                    if (hVar.d()) {
                        hVar.a().add("onConfig update origin value = " + str);
                    }
                }
                JSONObject jSONObject = (JSONObject) JSON.parseObject(str, JSONObject.class);
                h hVar2 = a;
                kotlin.jvm.internal.i.e(jSONObject, "dataObj");
                hVar2.c(jSONObject);
                hVar2.b(jSONObject);
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "727645020")) {
                    iSurgeon2.surgeon$dispatch("727645020", new Object[]{hVar2, jSONObject});
                } else {
                    Object obj = jSONObject.get("harnessHomeCountryList");
                    if (obj == null || (string = obj.toString()) == null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    x40.f.d.o("pref_key_home_harness_country_list", string);
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void b(JSONObject jSONObject) {
        String strA;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1214614433")) {
            iSurgeon.surgeon$dispatch("1214614433", new Object[]{this, jSONObject});
            return;
        }
        Object obj = jSONObject.get("choiceCountryList");
        String str = InitSecurityBridge.BLANK_STRING;
        if (obj == null || (strA = obj.toString()) == null) {
            strA = InitSecurityBridge.BLANK_STRING;
        }
        Object obj2 = jSONObject.get("choiceCountryList2");
        if (obj2 != null && (string = obj2.toString()) != null) {
            str = string;
        }
        if (str.length() > 0) {
            strA = ah1.e.a(',', strA, str);
        }
        if (TextUtils.isEmpty(strA) || w.M(strA, new String[]{","}, 0, 6).isEmpty()) {
            return;
        }
        x40.f.d.o(c, strA);
    }

    public final void c(JSONObject jSONObject) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "873061776")) {
            iSurgeon.surgeon$dispatch("873061776", new Object[]{this, jSONObject});
            return;
        }
        Object obj = jSONObject.get("euCountryList");
        if (obj == null || (string = obj.toString()) == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        if (TextUtils.isEmpty(string) || w.M(string, new String[]{","}, 0, 6).isEmpty()) {
            return;
        }
        x40.f.d.o(b, string);
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "993711295")) {
            iSurgeon.surgeon$dispatch("993711295", new Object[]{this});
        } else {
            zg0.a.e("ae_android_home_ab_config", new e1(3));
        }
    }
}
