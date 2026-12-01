package com.aliexpress.adc.adapter.prerender;

import android.net.Uri;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.controller.AppController;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {

    @NotNull
    public static final C0017a a = new C0017a();

    /* JADX INFO: renamed from: com.aliexpress.adc.adapter.prerender.a$a, reason: collision with other inner class name */
    public static final class C0017a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1102467687")) {
                iSurgeon.surgeon$dispatch("1102467687", new Object[]{this});
            }
        }

        @NotNull
        public final String b(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1519932282")) {
                return (String) iSurgeon.surgeon$dispatch("-1519932282", new Object[]{this, str});
            }
            kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
            try {
                String strC = a.a.c(str);
                Uri uri = Uri.parse(str);
                er.a aVar = er.a.a;
                kotlin.jvm.internal.i.e(uri, "uri");
                if (aVar.z(uri)) {
                    strC = strC + "document.documentElement.style.setProperty('--safe-area-inset-top', '0px');";
                }
                if (!com.aliexpress.adc.config.d.d.r()) {
                    return strC;
                }
                boolean zY = com.aliexpress.adc.config.e.d.y(uri);
                com.aliexpress.adc.utils.d.e("ADCInjectParams inject enableSnapshotV2 = " + zY);
                return strC + "adc.config.enableSnapshotV2=" + zY + ';';
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return InitSecurityBridge.BLANK_STRING;
            }
        }

        public final String c(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1687727999")) {
                return (String) iSurgeon.surgeon$dispatch("1687727999", new Object[]{this, str});
            }
            String str2 = InitSecurityBridge.BLANK_STRING;
            try {
                try {
                    kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
                    JSONObject jSONObjectB = xp.a.b(new b(str, null, -1, false));
                    String jSONString = jSONObjectB.toJSONString();
                    StringBuilder sb = new StringBuilder("window.__pha_environment__=");
                    sb.append(jSONString);
                    sb.append(";");
                    sb.append(vp.a.a.b());
                    sb.append("document.documentElement.style.setProperty('--safe-area-inset-top', '");
                    sb.append(er.a.o(str));
                    sb.append("px');document.documentElement.style.setProperty('--safe-area-inset-left', '0px');document.documentElement.style.setProperty('--safe-area-inset-right', '0px');document.documentElement.style.setProperty('--safe-area-inset-bottom', '");
                    sb.append(jSONObjectB.get("safeAreaInsetBottom"));
                    sb.append("px');");
                    sb.append(ir.c.a().b().b());
                    sb.append(";");
                    sb.append(com.aliexpress.adc.utils.a.a());
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    sb.append(InstrumentAPI.support(iSurgeon2, "679553709") ? (String) iSurgeon2.surgeon$dispatch("679553709", new Object[]{a.a}) : String.format(Locale.getDefault(), "document.documentElement.style.setProperty('--navigation-bar-height', '%.5fvw');", Arrays.copyOf(new Object[]{Float.valueOf(com.aliexpress.adc.utils.i.r(CommonSearchBar.STYLE_ALPHA_TRANSPARENT))}, 1)));
                    String string = sb.toString();
                    kotlin.jvm.internal.i.e(string, "injectJS.toString()");
                    try {
                        Result.constructor-impl(kotlin.l.a);
                        return string;
                    } catch (Throwable th) {
                        th = th;
                        str2 = string;
                        Result.constructor-impl(kotlin.g.a(th));
                        return str2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public static final class b extends AppController {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.adc.controller.AppController, jq.c
        @NotNull
        public final JSONObject g() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "404897843")) {
                return (JSONObject) iSurgeon.surgeon$dispatch("404897843", new Object[]{this});
            }
            JSONObject jSONObjectG = super.g();
            jSONObjectG.put("containerType", "generic");
            jSONObjectG.put("navigationBarHidden", Boolean.TRUE);
            jSONObjectG.put("navigationBarHeight", 0);
            jSONObjectG.put("disableNativeStatistic", Boolean.FALSE);
            return jSONObjectG;
        }
    }
}
