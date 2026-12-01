package dh;

import android.app.NotificationManager;
import android.os.Build;
import android.text.TextUtils;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpresshd.notification.PushMessageExt;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.Variation;
import com.aliexpress.android.abtest.VariationSet;
import com.aliexpress.android.moduleaisku.ui.h2;
import com.aliexpress.app.AEApp;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e f12923a = new e();

    public static kotlin.l a(String str, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1692929243")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("-1692929243", new Object[]{str, eVar});
        }
        HashMap map = new HashMap();
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        kotlin.jvm.internal.i.e(aEApp, "getContext()");
        map.put("currentInterruptionFilter", String.valueOf(b(aEApp)));
        map.put("category", str == null ? CodeInputView.EMPTY_TEXT : str);
        sf.a.a("CategoryManager", "trackGab,process:" + ((Object) com.aliexpress.service.utils.u.c(com.aidc.immortal.a.f6247a)) + ",category:" + ((Object) str));
        aj1.j.d("Page_Push", "Push_SetCategory_V2", map);
        return kotlin.l.a;
    }

    @JvmStatic
    public static final int b(@NotNull AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2057710267")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2057710267", new Object[]{aEApp})).intValue();
        }
        kotlin.jvm.internal.i.f(aEApp, "context");
        try {
            Object systemService = aEApp.getSystemService("notification");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.NotificationManager");
            }
            NotificationManager notificationManager = (NotificationManager) systemService;
            if (Build.VERSION.SDK_INT >= 23) {
                return notificationManager.getCurrentInterruptionFilter();
            }
            return -1;
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
            return -1;
        }
    }

    @JvmStatic
    public static final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-270460464")) {
            return (String) iSurgeon.surgeon$dispatch("-270460464", new Object[0]);
        }
        String strE = xf.b.e("category", CodeInputView.EMPTY_TEXT);
        sf.a.a("CategoryManager", kotlin.jvm.internal.i.l(strE, "getCategory:"));
        kotlin.jvm.internal.i.e(strE, "category");
        return strE;
    }

    @JvmStatic
    @NotNull
    public static final String d(@Nullable PushMessageExt pushMessageExt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-680048362")) {
            return (String) iSurgeon.surgeon$dispatch("-680048362", new Object[]{pushMessageExt});
        }
        if (pushMessageExt == null) {
            return "none";
        }
        Map<String, String> exts = pushMessageExt.getExts();
        String str = exts == null ? null : exts.get("disturb");
        sf.a.a("CategoryManager", kotlin.jvm.internal.i.l(str, "getServerCategory disturb:"));
        if (TextUtils.isEmpty(str)) {
            return "none";
        }
        try {
            String string = new JSONObject(str).getString("category");
            kotlin.jvm.internal.i.e(string, "{\n            val distur…ing(\"category\")\n        }");
            return string;
        } catch (Throwable th2) {
            sf.a.a("CategoryManager", kotlin.jvm.internal.i.l(th2.getMessage(), "getServerCategory error:"));
            HashMap map = new HashMap();
            map.put(AHESnapshotModel.KEY_ERROR_MSG, kotlin.jvm.internal.i.l(CodeInputView.EMPTY_TEXT, th2.getMessage()));
            aj1.j.f("Page_Push", "getServerCategory_Error", map);
            return "none";
        }
    }

    @JvmStatic
    public static final void g(@NotNull androidx.core.app.v vVar, @Nullable PushMessageExt pushMessageExt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2101443188")) {
            iSurgeon.surgeon$dispatch("2101443188", new Object[]{vVar, pushMessageExt});
            return;
        }
        if (pushMessageExt == null) {
            return;
        }
        try {
            String strC = c();
            boolean zIsEmpty = TextUtils.isEmpty(strC);
            e eVar = f12923a;
            if (zIsEmpty) {
                sf.a.a("CategoryManager", kotlin.jvm.internal.i.l(strC, "setCategory,gabCategory:"));
                eVar.h(vVar, false, CodeInputView.EMPTY_TEXT, "gab");
                return;
            }
            if ("none".equals(strC)) {
                eVar.h(vVar, false, "none", "gab");
                sf.a.a("CategoryManager", kotlin.jvm.internal.i.l(strC, "setCategory,gabCategory:"));
                return;
            }
            if ("oncall".equals(strC)) {
                String strD = d(pushMessageExt);
                sf.a.a("CategoryManager", kotlin.jvm.internal.i.l(strD, "setCategory,serverCategory:"));
                if ("none".equals(strD)) {
                    sf.a.a("CategoryManager", kotlin.jvm.internal.i.l(strC, "setCategory,gabCategory:"));
                    eVar.h(vVar, false, strD, "server");
                    return;
                } else if (!TextUtils.isEmpty(strD)) {
                    sf.a.a("CategoryManager", kotlin.jvm.internal.i.l(strD, "setCategory,serverCategory:"));
                    eVar.h(vVar, true, strD, "server");
                    return;
                }
            }
            sf.a.a("CategoryManager", kotlin.jvm.internal.i.l(strC, "setCategory,gabCategory:"));
            eVar.h(vVar, true, strC, "gab");
        } catch (Throwable th2) {
            HashMap map = new HashMap();
            map.put("gab_category", c());
            map.put("server_category", d(pushMessageExt));
            map.put(AHESnapshotModel.KEY_ERROR_MSG, kotlin.jvm.internal.i.l(CodeInputView.EMPTY_TEXT, th2.getMessage()));
            aj1.j.f("Page_Push", "SetCategoryError", map);
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1375320416")) {
            iSurgeon.surgeon$dispatch("-1375320416", new Object[]{this});
        } else {
            xf.b.i("category", "oncall");
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1387496816")) {
            iSurgeon.surgeon$dispatch("1387496816", new Object[]{this});
            return;
        }
        sf.a.a("CategoryManager", "initialize,process:" + ((Object) com.aliexpress.service.utils.u.c(com.aidc.immortal.a.f6247a)) + ",thread:" + ((Object) Thread.currentThread().getName()));
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        kotlin.jvm.internal.i.e(aEApp, "getContext()");
        int iB = b(aEApp);
        aj1.j.d("Page_Push", "CategoryManager_Init", h0.b(new Pair("currentInterruptionFilter", String.valueOf(iB))));
        if (iB == 1) {
            sf.a.a("CategoryManager", "initialize,not in do not disturb mode");
            return;
        }
        sf.a.a("CategoryManager", "initialize,is in do not disturb mode");
        VariationSet variationSetB = vf0.c.d().b("push@53", "1767616733106");
        if (variationSetB == null) {
            e();
            sf.a.a("CategoryManager", "activate == null,process:" + ((Object) com.aliexpress.service.utils.u.c(com.aidc.immortal.a.f6247a)) + ",thread:" + ((Object) Thread.currentThread().getName()));
            return;
        }
        Variation variation = variationSetB.getVariation("category");
        sf.a.a("CategoryManager", kotlin.jvm.internal.i.l(variation, "variation:"));
        if (variation == null) {
            e();
            sf.a.a("CategoryManager", "variation == null,process:" + ((Object) com.aliexpress.service.utils.u.c(com.aidc.immortal.a.f6247a)) + ",thread:" + ((Object) Thread.currentThread().getName()));
            return;
        }
        String valueAsString = variation.getValueAsString("category");
        if (TextUtils.isEmpty(valueAsString)) {
            e();
        } else {
            xf.b.i("category", valueAsString);
        }
        sf.a.a("CategoryManager", kotlin.jvm.internal.i.l(valueAsString, "category:"));
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-645071315")) {
            iSurgeon2.surgeon$dispatch("-645071315", new Object[]{this, valueAsString});
        } else {
            d61.e.b().b(new h2(valueAsString, 3));
        }
        sf.a.a("CategoryManager", "variation != null,process:" + ((Object) com.aliexpress.service.utils.u.c(com.aidc.immortal.a.f6247a)) + ",thread:" + ((Object) Thread.currentThread().getName()));
    }

    public final void h(androidx.core.app.v vVar, boolean z10, String str, String str2) {
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "605059211")) {
            iSurgeon.surgeon$dispatch("605059211", new Object[]{this, vVar, Boolean.valueOf(z10), str, str2});
            return;
        }
        if (!z10 || TextUtils.isEmpty(str) || "none".equals(str)) {
            str3 = str;
        } else if ("bigAlarm".equals(str)) {
            str3 = "alarm";
            vVar.f1749p = "alarm";
        } else {
            vVar.f1749p = str;
            str3 = str;
        }
        HashMap map = new HashMap();
        map.put("success", String.valueOf(z10));
        map.put("category", str3);
        map.put("src", str2);
        aj1.j.d("Page_Push", "Push_Call_SetCategory_Method", map);
        StringBuilder sb2 = new StringBuilder("setCategoryInner,needCallMethod:");
        sb2.append(z10);
        com.lazada.msg.ui.component.translationpanel.i.b(sb2, ",category:", str, ",actualCategory:", str3);
        sb2.append(",src:");
        sb2.append(str2);
        sf.a.a("CategoryManager", sb2.toString());
    }
}
