package vw;

import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.util.LanguageUtil;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1396422865") ? (String) iSurgeon.surgeon$dispatch("1396422865", new Object[]{this}) : "coin";
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1683018013") ? (String) iSurgeon.surgeon$dispatch("1683018013", new Object[]{this}) : "message";
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1792041308") ? (String) iSurgeon.surgeon$dispatch("-1792041308", new Object[]{this}) : "pig";
    }

    public final void d(@NotNull FrameLayout frameLayout, @NotNull String str, @NotNull String str2) {
        String strC;
        ke.f fVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1656474208")) {
            iSurgeon.surgeon$dispatch("-1656474208", new Object[]{this, frameLayout, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "spmC");
        kotlin.jvm.internal.i.f(str2, "spmD");
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1673266272");
        String str3 = InitSecurityBridge.BLANK_STRING;
        if (zSupport) {
            strC = (String) iSurgeon2.surgeon$dispatch("1673266272", new Object[]{this, frameLayout, str, str2});
        } else {
            ke.f context = frameLayout.getContext();
            ke.f fVar = context instanceof ke.f ? context : null;
            if (fVar == null || (fVarA = ke.g.a(fVar)) == null) {
                strC = InitSecurityBridge.BLANK_STRING;
            } else {
                ke.g.h(fVarA, str, str2);
                ke.g spmTracker = fVarA.getSpmTracker();
                strC = spmTracker != null ? spmTracker.c() : null;
            }
        }
        if (strC != null) {
            str3 = strC;
        }
        ke.i.F("Home", "Floor_Click", i0.k(new Pair[]{new Pair("spm-cnt", str3), new Pair("_lang", LanguageUtil.getAppLanguage())}));
    }

    public final void e(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1600620183")) {
            iSurgeon.surgeon$dispatch("-1600620183", new Object[]{this, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "spmC");
        kotlin.jvm.internal.i.f(str2, "spmD");
        String str3 = "a1z65.home." + str + '.' + str2;
        ke.i.e("Home", "Floor_Exposure_Event", str3, i0.k(new Pair[]{new Pair("spmC", str), new Pair("spmD", str2), new Pair("floorspmc", str), new Pair("floorspmd", str2), new Pair("spm", str3), new Pair("spm-cnt", str3)}));
    }
}
