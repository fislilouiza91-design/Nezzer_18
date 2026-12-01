package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.types.bottombar.ButtonType;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class t {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final t a = new t();

    public final void a(@NotNull z50.d dVar, @NotNull f0 f0Var, @NotNull LinkedHashSet linkedHashSet) {
        char c;
        char c2;
        char c3;
        List<Pair> list;
        String strD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "735491744")) {
            iSurgeon.surgeon$dispatch("735491744", new Object[]{this, dVar, f0Var, linkedHashSet});
            return;
        }
        kotlin.jvm.internal.i.f(f0Var, "tracker");
        kotlin.jvm.internal.i.f(linkedHashSet, "exposed");
        if (x50.a.a.b()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1506205268")) {
                list = (List) iSurgeon2.surgeon$dispatch("-1506205268", new Object[]{this, dVar});
                c = 2;
                c2 = 1;
                c3 = 0;
            } else {
                c = 2;
                c2 = 1;
                c3 = 0;
                List listG = kotlin.collections.r.g(new Pair[]{new Pair("firstLeftBtn", dVar.h()), new Pair("secondLeftBtn", dVar.o()), new Pair("thirdLeftBtn", dVar.r()), new Pair("addCartBtnItem", dVar.b()), new Pair("buyNowBtnItem", dVar.f()), new Pair("groupBuyNormalBtnItem", dVar.j()), new Pair("groupBuyBtnItem", dVar.i()), new Pair("shareBtnItem", dVar.p()), new Pair("ladderAddCartBtnItem", dVar.l()), new Pair("remindMeBtnItem", dVar.m()), new Pair("findSimilarBtnItem", dVar.g()), new Pair("jumpUrlBtnItem", dVar.k()), new Pair("applyBundleSaleItem", dVar.c())});
                ArrayList arrayList = new ArrayList();
                for (Object obj : listG) {
                    if (((z50.a) ((Pair) obj).getSecond()).q()) {
                        arrayList.add(obj);
                    }
                }
                list = arrayList;
            }
            for (Pair pair : list) {
                String str = (String) pair.component1();
                ButtonType buttonTypeI = ((z50.a) pair.component2()).i();
                ISurgeon iSurgeon3 = $surgeonFlag;
                boolean zSupport = InstrumentAPI.support(iSurgeon3, "551990379");
                g0 g0Var = g0.a;
                if (zSupport) {
                    Object[] objArr = new Object[3];
                    objArr[c3] = a;
                    objArr[c2] = str;
                    objArr[c] = buttonTypeI;
                    strD = (String) iSurgeon3.surgeon$dispatch("551990379", objArr);
                } else {
                    kotlin.jvm.internal.i.f(str, "slotKey");
                    kotlin.jvm.internal.i.f(buttonTypeI, "type");
                    strD = (str.equals("groupBuyNormalBtnItem") && buttonTypeI == ButtonType.BuyNow) ? "Page_Detail_BDG_BottomBar_solobuy_Exposure" : g0Var.d(buttonTypeI);
                }
                if (strD != null && !linkedHashSet.contains(strD)) {
                    String strE = g0Var.e(strD);
                    f0Var.b(strD, strE != null ? g0Var.b(strE) : null, kotlin.collections.i0.e());
                    linkedHashSet.add(strD);
                }
            }
        }
    }
}
