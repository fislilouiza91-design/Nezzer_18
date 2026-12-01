package com.aliexpress.component.ahe.event;

import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.r0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@EventHandler(id = AHEBindSpmEventHandler.DX_EVENT_BINDSPM)
public class AHEBindSpmEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_BINDSPM = 4692565160228417748L;
    public static boolean enableFixHomeSpm = true;

    public static void aheHandleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        String str;
        ke.f fVarA;
        ke.f fVarA2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1708775651")) {
            iSurgeon.surgeon$dispatch("-1708775651", new Object[]{cVar, objArr, aHERuntimeContext});
            return;
        }
        View viewK = aHERuntimeContext.K();
        if (viewK == null || objArr == null || objArr.length <= 0 || !(objArr[0] instanceof String)) {
            return;
        }
        if (objArr.length > 2) {
            Object obj = objArr[2];
            if (obj instanceof String) {
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    String[] strArrSplit = str2.split("\\.");
                    if (strArrSplit.length > 3) {
                        bind(strArrSplit.length > 2 ? strArrSplit[2] : null, strArrSplit.length > 3 ? strArrSplit[3] : null, viewK, str2);
                        return;
                    }
                }
            }
        }
        if (objArr.length == 1) {
            String str3 = (String) objArr[0];
            String[] strArrSplit2 = str3.split("\\.");
            ke.f spmTracker = getSpmTracker(aHERuntimeContext);
            if (spmTracker == null || (fVarA2 = ke.g.a(spmTracker)) == null) {
                return;
            }
            if (strArrSplit2.length > 1) {
                String str4 = strArrSplit2[1];
            }
            bindSpm(fVarA2, strArrSplit2.length > 2 ? strArrSplit2[2] : null, strArrSplit2.length > 3 ? strArrSplit2[3] : null, viewK, str3, aHERuntimeContext);
            return;
        }
        String str5 = (String) objArr[0];
        Object obj2 = objArr[1];
        String str6 = obj2 instanceof String ? (String) obj2 : "0";
        String[] strArrSplit3 = str5.split("\\.");
        if (strArrSplit3.length > 0) {
            str = strArrSplit3.length >= 3 ? strArrSplit3[2] : strArrSplit3[strArrSplit3.length - 1];
        } else {
            str = (String) objArr[0];
        }
        String str7 = str;
        ke.f spmTracker2 = getSpmTracker(aHERuntimeContext);
        if (spmTracker2 == null || (fVarA = ke.g.a(spmTracker2)) == null) {
            return;
        }
        bindSpm(fVarA, str7, str6, viewK, str5, aHERuntimeContext);
    }

    private static void bind(String str, String str2, @NonNull final View view, final String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "129080650")) {
            iSurgeon.surgeon$dispatch("129080650", new Object[]{str, str2, view, str3});
            return;
        }
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        if (mg0.a.b().a().a()) {
            mg0.a.b().a().b(view, str3);
        }
        bc0.i.a.a(new kv1.a() { // from class: com.aliexpress.component.ahe.event.f
            public final Object invoke() {
                return AHEBindSpmEventHandler.lambda$bind$2(view, str3);
            }
        });
        view.setTag(2131362113, str3);
        view.setTag(2131362114, str);
        view.setTag(2131362115, str2);
    }

    private static void bindSpm(ke.f fVar, String str, String str2, @NonNull View view, String str3, AHERuntimeContext aHERuntimeContext) {
        String str4;
        String str5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-377442011")) {
            iSurgeon.surgeon$dispatch("-377442011", new Object[]{fVar, str, str2, view, str3, aHERuntimeContext});
            return;
        }
        if (fVar == null) {
            return;
        }
        String strD = fVar.getSpmTracker().d(str, str2);
        if ("homepage".equals(aHERuntimeContext.m())) {
            str4 = str;
            str5 = str2;
            try {
                String strOptHomeSpm = optHomeSpm(fVar, strD, str4, str5, str3, aHERuntimeContext);
                if (!TextUtils.isEmpty(strOptHomeSpm) && !strOptHomeSpm.equals(strD)) {
                    strD = strOptHomeSpm;
                }
            } catch (Exception unused) {
            }
        } else {
            str4 = str;
            str5 = str2;
        }
        bind(str4, str5, view, strD);
    }

    @Nullable
    private static ke.f getSpmTracker(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "155192888")) {
            return (ke.f) iSurgeon.surgeon$dispatch("155192888", new Object[]{aHERuntimeContext});
        }
        ke.f fVarC = pb0.a.c(aHERuntimeContext);
        if (fVarC == null) {
            r0 r0VarA0 = aHERuntimeContext.a0();
            if (r0VarA0 instanceof a) {
                return ((a) r0VarA0).b();
            }
        }
        return fVarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$bind$2(View view, String str) {
        return "DXBindSpmEventHandler view = " + view.toString() + ", spm = " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$optHomeSpm$0(String str) {
        return android.taobao.windvane.embed.a.c("DXBindSpmEventHandler spm 异常兜底成功 ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$optHomeSpm$1(String str) {
        return android.taobao.windvane.embed.a.c("DXBindSpmEventHandler spm = ", str);
    }

    private static String optHomeSpm(ke.f fVar, final String str, String str2, String str3, String str4, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2147316674")) {
            return (String) iSurgeon.surgeon$dispatch("-2147316674", new Object[]{fVar, str, str2, str3, str4, aHERuntimeContext});
        }
        if (str == null || !str.startsWith("0.0.")) {
            bc0.i.a.a(new kv1.a() { // from class: com.aliexpress.component.ahe.event.e
                public final Object invoke() {
                    return AHEBindSpmEventHandler.lambda$optHomeSpm$1(str);
                }
            });
        } else {
            if (str4.contains("a1z65.home.") || "Home".equals(fVar.getPage())) {
                str = str.replace("0.0.", "a1z65.home.");
            }
            bc0.i.a.a(new kv1.a() { // from class: com.aliexpress.component.ahe.event.d
                public final Object invoke() {
                    return AHEBindSpmEventHandler.lambda$optHomeSpm$0(str);
                }
            });
        }
        if ("a1z65.home.0.searchBar".equals(str)) {
            str = "a1z65.home.search.searchBar";
            HashMap mapA = android.taobao.windvane.jsbridge.c.a("spm", "a1z65.home.search.searchBar", "spmC", str2);
            mapA.put("spmABC", str4);
            mapA.put("errorMsg", "fixSearchSpmc");
            ke.i.u("AHE_Bind_SPM_Fix", mapA);
        }
        if (!"Home".equals(fVar.getPage())) {
            if (enableFixHomeSpm) {
                str = com.aliexpress.framework.base.a.a(str4, ".", str3);
            }
            HashMap mapA2 = android.taobao.windvane.jsbridge.c.a("spm", str, "spmC", str2);
            mapA2.put("spmD", str3);
            mapA2.put("spmABC", str4);
            mapA2.put("errorMsg", "fixSpmB");
            mapA2.put("enableFixHomeSpm", Boolean.valueOf(enableFixHomeSpm));
            ke.i.u("AHE_Bind_SPM_Fix", mapA2);
        }
        return str;
    }

    public void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-970683097")) {
            iSurgeon.surgeon$dispatch("-970683097", new Object[]{this, cVar, objArr, aHERuntimeContext});
        } else {
            aheHandleEvent(cVar, objArr, aHERuntimeContext);
        }
    }
}
