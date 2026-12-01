package com.alibaba.global.payment.ui.viewmodel;

import com.alibaba.global.payment.sdk.pojo.RadioItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nPaymentRadioItemViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentRadioItemViewModel.kt\ncom/alibaba/global/payment/ui/viewmodel/PaymentRadioItemViewModel$selectedChannelLocal$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,548:1\n800#2,11:549\n1855#2,2:560\n*S KotlinDebug\n*F\n+ 1 PaymentRadioItemViewModel.kt\ncom/alibaba/global/payment/ui/viewmodel/PaymentRadioItemViewModel$selectedChannelLocal$1\n*L\n519#1:549,11\n520#1:560,2\n*E\n"})
public final class j0 implements com.alibaba.global.payment.sdk.viewmodel.a0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RadioItem f11767a;

    public j0(RadioItem radioItem) {
        this.f11767a = radioItem;
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.a0
    @NotNull
    public final com.alibaba.global.payment.sdk.model.e a(@NotNull com.alibaba.global.payment.sdk.model.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1587067635")) {
            return (com.alibaba.global.payment.sdk.model.e) iSurgeon.surgeon$dispatch("1587067635", new Object[]{this, eVar});
        }
        List<hk.a> listD = eVar.d();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD) {
            if (obj instanceof PaymentRadioItemViewModel) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PaymentRadioItemViewModel) it.next()).f11701e.setSelectedId(this.f11767a.getId());
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        return new com.alibaba.global.payment.sdk.model.e(eVar.h(), arrayList2, eVar.g(), eVar.k(), eVar.a(), eVar.i(), eVar.e(), eVar.o(), eVar.m(), eVar.n(), eVar.l());
    }
}
