package com.alibaba.global.payment.sdk.viewmodel.base.page2;

import com.alibaba.global.payment.sdk.model.e;
import com.alibaba.global.payment.sdk.viewmodel.base.page.BasePageViewModel;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nBasePageViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasePageViewModel.kt\ncom/alibaba/global/payment/sdk/viewmodel/base/page2/BasePageViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1#2:54\n*E\n"})
public class a<Param> extends UltronFloorListVM<Param> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.alibaba.global.payment.sdk.viewmodel.base.page2.UltronFloorListVM
    public void Z0(@Nullable e eVar, @Nullable e eVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1760956023")) {
            iSurgeon.surgeon$dispatch("-1760956023", new Object[]{this, eVar, eVar2});
        } else {
            super.Z0(eVar, eVar2);
        }
    }

    public final void b1(@NotNull l<? super Map<String, ? extends Object>, kotlin.l> lVar, @NotNull l<Object, kotlin.l> lVar2) {
        List<hk.a> listE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "817273108")) {
            iSurgeon.surgeon$dispatch("817273108", new Object[]{this, lVar, lVar2});
            return;
        }
        i.f(lVar2, "errorAction");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        List<IAncItemModel> listD = L().d();
        if (listD != null) {
            arrayList.addAll(listD);
        }
        e eVarD = S0().d();
        if (eVarD != null && (listE = eVarD.e()) != null) {
            arrayList.addAll(listE);
        }
        try {
            BasePageViewModel.f11180a.a(arrayList.iterator(), linkedHashMap, lVar, lVar2);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    public final void c1(@NotNull kv1.a<kotlin.l> aVar, @NotNull l<Object, kotlin.l> lVar) {
        List<hk.a> listE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "281078255")) {
            iSurgeon.surgeon$dispatch("281078255", new Object[]{this, aVar, lVar});
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<IAncItemModel> listD = L().d();
        if (listD != null) {
            arrayList.addAll(listD);
        }
        e eVarD = S0().d();
        if (eVarD != null && (listE = eVarD.e()) != null) {
            arrayList.addAll(listE);
        }
        try {
            BasePageViewModel.f11180a.b(arrayList.iterator(), aVar, lVar);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }
}
