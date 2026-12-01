package com.alibaba.global.payment.ui.viewmodel;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.ui.viewholder2.PaymentShowMoreViewHolder;
import com.alibaba.global.payment.ui.widgets.BonusChannel;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nPaymentRadioListParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentRadioListParser.kt\ncom/alibaba/global/payment/ui/viewmodel/PaymentRadioListParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,92:1\n1864#2,3:93\n*S KotlinDebug\n*F\n+ 1 PaymentRadioListParser.kt\ncom/alibaba/global/payment/ui/viewmodel/PaymentRadioListParser\n*L\n79#1:93,3\n*E\n"})
public final class k0 implements UltronParser.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f11770a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1462073096") ? (String) iSurgeon.surgeon$dispatch("1462073096", new Object[]{this}) : "native$radioList";
        }
    }

    @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.a
    @Nullable
    public final List<hk.a> a(@NotNull IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1425752010")) {
            return (List) iSurgeon.surgeon$dispatch("1425752010", new Object[]{this, iDMComponent});
        }
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        if (!com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$radioList")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (iDMComponent.getFields() != null) {
            Boolean bool = Boolean.TRUE;
            if (!bool.equals(iDMComponent.getFields().getBoolean("isInvisible"))) {
                JSONObject fields = iDMComponent.getFields();
                kotlin.jvm.internal.i.e(fields, "component.fields");
                String string = fields.getString("selectedId");
                try {
                    m mVar = new m(iDMComponent);
                    arrayList.addAll(d(fields.getJSONArray("radioItemList"), iDMComponent, string));
                    JSONArray jSONArray = fields.getJSONArray("otherRadioItemList");
                    if (!bool.equals(fields.getBoolean("fold")) || jSONArray == null || jSONArray.size() <= 0) {
                        arrayList.addAll(d(jSONArray, iDMComponent, string));
                        c(arrayList, mVar);
                        return arrayList;
                    }
                    PaymentShowMoreViewHolder.b bVar = new PaymentShowMoreViewHolder.b(iDMComponent);
                    arrayList.add(bVar);
                    List<hk.a> listD = d(jSONArray, iDMComponent, string);
                    BonusChannel bonusChannelY0 = mVar.Y0();
                    if (bonusChannelY0 == null || true != bonusChannelY0.foldRelatedHide) {
                        c(arrayList, mVar);
                    } else {
                        c(listD, mVar);
                    }
                    bVar.X0(listD);
                    return arrayList;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return null;
                }
            }
        }
        return arrayList;
    }

    @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
    @Nullable
    public final hk.a b(@NotNull IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1547807876")) {
            return (hk.a) iSurgeon.surgeon$dispatch("-1547807876", new Object[]{this, iDMComponent});
        }
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        return null;
    }

    public final void c(List<hk.a> list, m mVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1610891849")) {
            iSurgeon.surgeon$dispatch("-1610891849", new Object[]{this, list, mVar});
            return;
        }
        BonusChannel bonusChannelY0 = mVar.Y0();
        if (bonusChannelY0 != null) {
            if (bonusChannelY0.locationBtm) {
                list.add(mVar);
            } else {
                list.add(0, mVar);
            }
        }
    }

    public final List<hk.a> d(JSONArray jSONArray, IDMComponent iDMComponent, String str) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-204417973")) {
            return (List) iSurgeon.surgeon$dispatch("-204417973", new Object[]{this, jSONArray, iDMComponent, str});
        }
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (Object obj : jSONArray) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    kotlin.collections.r.l();
                    throw null;
                }
                kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                JSONObject jSONObject = (JSONObject) obj;
                PaymentRadioItemViewModel paymentRadioItemViewModel = new PaymentRadioItemViewModel(jSONObject, iDMComponent);
                JSONObject jSONObject2 = jSONObject.getJSONObject("extAttributes");
                if ("ALIPAY".equalsIgnoreCase(jSONObject2 != null ? jSONObject2.getString("groupId") : null)) {
                    jSONObject.put("rightIcon", (Object) 2131233713);
                }
                arrayList.add(paymentRadioItemViewModel);
                i10 = i11;
            }
        }
        return arrayList;
    }
}
