package com.aliexpress.android.placeorder.ui.floors.semitotal;

import android.app.Activity;
import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.half.SemiTotalFloorData;
import com.aliexpress.android.placeorder.types.ordertotal.ContentData;
import com.aliexpress.android.placeorder.types.ordertotal.DialogData;
import com.aliexpress.android.placeorder.types.ordertotal.PriceItem;
import com.aliexpress.android.placeorder.types.ordertotal.TitleData;
import com.aliexpress.service.nav.Nav;
import java.util.Iterator;
import kotlin.Result;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final void a(@NotNull h hVar, @Nullable String str) {
        d80.g gVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2088646948")) {
            ((Boolean) iSurgeon.surgeon$dispatch("2088646948", new Object[]{hVar, str})).getClass();
            return;
        }
        kotlin.jvm.internal.i.f(hVar, "<this>");
        if (str == null || w.E(str) || str.equals(hVar.h1())) {
            return;
        }
        hVar.s1(str);
        com.aliexpress.android.placeorder.viewmodel.g gVarT0 = hVar.T0();
        if (gVarT0 == null || (gVarB = gVarT0.b()) == null) {
            return;
        }
        gVarB.a(new e80.a.j("semiSummaryDataUpdated", 0, str));
    }

    @Nullable
    public static final DialogData b(@NotNull h hVar) {
        DialogData dialog;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1910956001")) {
            return (DialogData) iSurgeon.surgeon$dispatch("1910956001", new Object[]{hVar});
        }
        kotlin.jvm.internal.i.f(hVar, "<this>");
        SemiTotalFloorData semiTotalFloorDataG1 = hVar.g1();
        DialogData dialogData = null;
        if (semiTotalFloorDataG1 != null && (dialog = semiTotalFloorDataG1.getDialog()) != null && !hVar.f1() && com.aliexpress.android.placeorder.usecase.half.b.i(dialog)) {
            dialogData = dialog;
        }
        if (dialogData != null) {
            hVar.r1();
        }
        return dialogData;
    }

    public static final void c(@NotNull h hVar, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1622329885")) {
            iSurgeon.surgeon$dispatch("-1622329885", new Object[]{hVar, str});
            return;
        }
        kotlin.jvm.internal.i.f(hVar, "<this>");
        if (hVar.j1()) {
            return;
        }
        hVar.u1();
        com.aliexpress.android.placeorder.usecase.half.i iVarC = com.aliexpress.android.placeorder.usecase.half.h.a.c(com.aliexpress.android.placeorder.usecase.half.f.a.f(str));
        hVar.t1(iVarC);
        d80.h hVarU0 = hVar.U0();
        if (iVarC == null || hVarU0 == null || hVarU0.x() != null) {
            return;
        }
        hVarU0.f0(iVarC.b());
    }

    public static final boolean d(@NotNull h hVar, @NotNull PriceItem priceItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2082862921")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2082862921", new Object[]{hVar, priceItem})).booleanValue();
        }
        kotlin.jvm.internal.i.f(hVar, "<this>");
        return hVar.m1().d(hVar.o1(priceItem));
    }

    public static final void e(@NotNull h hVar, @NotNull com.aliexpress.android.placeorder.usecase.half.i iVar) {
        Activity activity;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1427094631")) {
            iSurgeon.surgeon$dispatch("-1427094631", new Object[]{hVar, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(hVar, "<this>");
        kotlin.jvm.internal.i.f(iVar, "row");
        com.aliexpress.android.placeorder.viewmodel.g gVarT0 = hVar.T0();
        if (gVarT0 == null || (activity = gVarT0.getActivity()) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("schema", iVar.c());
        bundle.putString("floatFragDataKey", iVar.a());
        d80.h hVarU0 = hVar.U0();
        bundle.putBoolean("tax_user_agree", hVarU0 != null ? kotlin.jvm.internal.i.a(hVarU0.x(), Boolean.TRUE) : false);
        try {
            Result.constructor-impl(Boolean.valueOf(Nav.d(activity).C(bundle).z(iVar.c())));
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Nullable
    public static final String f(@NotNull h hVar) {
        Object next;
        com.aliexpress.android.placeorder.usecase.half.f fVar;
        TitleData titleData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-137081541")) {
            return (String) iSurgeon.surgeon$dispatch("-137081541", new Object[]{hVar});
        }
        kotlin.jvm.internal.i.f(hVar, "<this>");
        Iterator<T> it = hVar.i1().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            PriceItem priceItem = (PriceItem) next;
            fVar = com.aliexpress.android.placeorder.usecase.half.f.a;
            ContentData contentData = priceItem.content;
            if (fVar.d(contentData != null ? contentData.schema : null)) {
                break;
            }
            titleData = priceItem.title;
        } while (!fVar.d(titleData != null ? titleData.schema : null));
        PriceItem priceItem2 = (PriceItem) next;
        if (priceItem2 == null) {
            return null;
        }
        com.aliexpress.android.placeorder.usecase.half.f fVar2 = com.aliexpress.android.placeorder.usecase.half.f.a;
        ContentData contentData2 = priceItem2.content;
        if (fVar2.d(contentData2 != null ? contentData2.schema : null)) {
            ContentData contentData3 = priceItem2.content;
            if (contentData3 != null) {
                return contentData3.data;
            }
            return null;
        }
        TitleData titleData2 = priceItem2.title;
        if (titleData2 != null) {
            return titleData2.data;
        }
        return null;
    }
}
