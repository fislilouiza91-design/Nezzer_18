package com.alibaba.global.payment.sdk.front;

import androidx.p002lifecycle.C0250e0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.model.d;
import com.alibaba.global.payment.sdk.pojo.RadioItem;
import com.alibaba.global.payment.sdk.util.t;
import com.alibaba.global.payment.sdk.viewmodel.p;
import com.alibaba.global.payment.ui.pojo.Icon;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.taobao.android.ultron.common.model.IDMComponent;
import hk.i;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vm.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nChosenChannelViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChosenChannelViewModel.kt\ncom/alibaba/global/payment/sdk/front/ChosenChannelViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,227:1\n1#2:228\n*E\n"})
public class b extends hk.c implements i, p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public static final C0091b f11108p = new C0091b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public static final a f11109q = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final IDMComponent f11110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final ChosenChannel f11111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final RecommendChannel f11112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f11113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f11114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final String f11115h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f11116i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public Map<String, Object> f11117j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f11118k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<RadioItem>> f11119l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<p.a>> f11120m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<RadioItem>> f11121n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final vm.b f11122o;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-928125406")) {
                return (hk.a) iSurgeon.surgeon$dispatch("-928125406", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (t.c(iDMComponent, "native$chosenChannel")) {
                return new b(iDMComponent, "native$chosenChannel");
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.alibaba.global.payment.sdk.front.b$b, reason: collision with other inner class name */
    public static final class C0091b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final UltronParser.b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1156596171") ? (UltronParser.b) iSurgeon.surgeon$dispatch("1156596171", new Object[]{this}) : b.f11109q;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull IDMComponent iDMComponent, @NotNull String str) {
        Object obj;
        Object obj2;
        super(iDMComponent, str);
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        this.f11110c = iDMComponent;
        try {
            JSONObject fields = iDMComponent.getFields();
            obj = Result.constructor-impl((ChosenChannel) JSON.parseObject(fields != null ? fields.toString() : null, ChosenChannel.class));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        this.f11111d = (ChosenChannel) (Result.isFailure-impl(obj) ? null : obj);
        try {
            JSONObject fields2 = this.f11110c.getFields();
            obj2 = Result.constructor-impl((RecommendChannel) JSON.parseObject(fields2 != null ? fields2.getString("paymentRecommend") : null, RecommendChannel.class));
        } catch (Throwable th3) {
            obj2 = Result.constructor-impl(g.a(th3));
        }
        this.f11112e = (RecommendChannel) (Result.isFailure-impl(obj2) ? null : obj2);
        ChosenChannel chosenChannel = this.f11111d;
        this.f11113f = chosenChannel != null ? chosenChannel.selectedMethod : null;
        this.f11114g = chosenChannel != null ? chosenChannel.icon : null;
        this.f11115h = chosenChannel != null ? chosenChannel.title : null;
        this.f11116i = chosenChannel != null ? chosenChannel.checkoutThenPay : false;
        this.f11119l = new C0250e0<>();
        this.f11120m = new C0250e0<>();
        this.f11121n = new C0250e0<>();
        this.f11122o = new vm.b("action_open_wallet_address_add", new com.alibaba.global.payment.sdk.front.a(this));
    }

    public static EventStatus X0(b bVar, xm.a aVar) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1589384399")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("1589384399", new Object[]{bVar, aVar});
        }
        kotlin.jvm.internal.i.f(bVar, "this$0");
        if (aVar == null) {
            return EventStatus.SUCCESS;
        }
        Object objA = aVar.a();
        Long l10 = objA instanceof Long ? (Long) objA : null;
        if (l10 == null || (string = l10.toString()) == null) {
            string = CodeInputView.EMPTY_TEXT;
        }
        bVar.O0().writeFields("addressId", string);
        C0250e0<com.alibaba.arch.lifecycle.b<RadioItem>> c0250e0 = bVar.f11119l;
        RadioItem radioItem = new RadioItem();
        radioItem.setMethodCode(bVar.f11113f);
        c0250e0.j(new com.alibaba.arch.lifecycle.b<>(radioItem));
        return EventStatus.SUCCESS;
    }

    @Override // hk.i
    @NotNull
    public final String D() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-600312814") ? (String) iSurgeon.surgeon$dispatch("-600312814", new Object[]{this}) : CodeInputView.EMPTY_TEXT;
    }

    public final Map<String, Object> Y0() {
        com.alibaba.global.payment.sdk.model.b bVarN0;
        d dVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "920957652")) {
            return (Map) iSurgeon.surgeon$dispatch("920957652", new Object[]{this});
        }
        String str = this.f11113f;
        if (str == null || (bVarN0 = N0()) == null || (dVarA = bVarN0.a()) == null) {
            return null;
        }
        return dVarA.b(str);
    }

    @Override // hk.i
    @Nullable
    public final Map<String, Object> Z() {
        d dVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1923348233")) {
            return (Map) iSurgeon.surgeon$dispatch("-1923348233", new Object[]{this});
        }
        com.alibaba.global.payment.sdk.model.b bVarN0 = N0();
        if (bVarN0 == null || (dVarA = bVarN0.a()) == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        ChosenChannel chosenChannel = this.f11111d;
        sb2.append(chosenChannel != null ? chosenChannel.selectedMethod : null);
        sb2.append(getData().getKey());
        return dVarA.b(sb2.toString());
    }

    @Nullable
    public final String Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1222124915")) {
            return (String) iSurgeon.surgeon$dispatch("-1222124915", new Object[]{this});
        }
        JSONObject fields = this.f11110c.getFields();
        if (fields != null) {
            return fields.getString("selectedMethod");
        }
        return null;
    }

    public final boolean a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1863663673") ? ((Boolean) iSurgeon.surgeon$dispatch("1863663673", new Object[]{this})).booleanValue() : this.f11116i;
    }

    @Nullable
    public final ChosenChannel b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-676757254") ? (ChosenChannel) iSurgeon.surgeon$dispatch("-676757254", new Object[]{this}) : this.f11111d;
    }

    @NotNull
    public final IDMComponent c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "366173345") ? (IDMComponent) iSurgeon.surgeon$dispatch("366173345", new Object[]{this}) : this.f11110c;
    }

    @Nullable
    public final String d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-410436599") ? (String) iSurgeon.surgeon$dispatch("-410436599", new Object[]{this}) : this.f11114g;
    }

    @Nullable
    public final Map<String, Object> e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2007240159") ? (Map) iSurgeon.surgeon$dispatch("2007240159", new Object[]{this}) : this.f11117j;
    }

    @Nullable
    public final RecommendChannel f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1256238788") ? (RecommendChannel) iSurgeon.surgeon$dispatch("1256238788", new Object[]{this}) : this.f11112e;
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.p
    @NotNull
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public final C0250e0<com.alibaba.arch.lifecycle.b<p.a>> u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "947689656") ? (C0250e0) iSurgeon.surgeon$dispatch("947689656", new Object[]{this}) : this.f11120m;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1807498366") ? (String) iSurgeon.surgeon$dispatch("1807498366", new Object[]{this}) : this.f11115h;
    }

    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<RadioItem>> h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-370790334") ? (C0250e0) iSurgeon.surgeon$dispatch("-370790334", new Object[]{this}) : this.f11119l;
    }

    @Nullable
    public final String i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1359801644") ? (String) iSurgeon.surgeon$dispatch("1359801644", new Object[]{this}) : this.f11113f;
    }

    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<RadioItem>> j1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-167994065") ? (C0250e0) iSurgeon.surgeon$dispatch("-167994065", new Object[]{this}) : this.f11121n;
    }

    public final boolean m1() {
        Map<String, Object> mapY0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "753258218")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("753258218", new Object[]{this})).booleanValue();
        }
        Map<String, Object> mapY1 = Y0();
        Object obj = mapY1 != null ? mapY1.get("bindPayment") : null;
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        ChosenChannel chosenChannel = this.f11111d;
        if (chosenChannel != null && true == chosenChannel.bindPaymentMethod && (mapY0 = Y0()) != null) {
            mapY0.put("bindPayment", Boolean.TRUE);
        }
        return chosenChannel != null && true == chosenChannel.bindPaymentMethod;
    }

    public final boolean n1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1025544880") ? ((Boolean) iSurgeon.surgeon$dispatch("-1025544880", new Object[]{this})).booleanValue() : this.f11118k;
    }

    @Override // hk.i
    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1111911776")) {
            iSurgeon.surgeon$dispatch("1111911776", new Object[]{this});
        }
    }

    public final void o1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1150138936")) {
            iSurgeon.surgeon$dispatch("1150138936", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        Map<String, Object> mapY0 = Y0();
        if (mapY0 != null) {
            mapY0.put("bindPayment", Boolean.valueOf(z10));
        }
    }

    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "952774809")) {
            iSurgeon.surgeon$dispatch("952774809", new Object[]{this});
        } else {
            super/*com.aliexpress.anc.core.container.vm.n*/.onCleared();
            e.a().g(this.f11122o);
        }
    }

    public final void p1(@NotNull RadioItem radioItem) {
        String string;
        String str;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-309516946")) {
            iSurgeon.surgeon$dispatch("-309516946", new Object[]{this, radioItem});
            return;
        }
        kotlin.jvm.internal.i.f(radioItem, "item");
        O0().record();
        O0().writeFields("selectedId", radioItem.getId());
        JSONObject fields = getData().getFields();
        if (fields != null) {
            fields.remove("paymentData");
        }
        Map<String, Object> mapZ = Z();
        if (mapZ == null || (obj = mapZ.get("collectParams")) == null || !(obj instanceof Map)) {
            string = null;
        } else {
            Object obj2 = ((Map) obj).get("editUrl");
            string = obj2 != null ? obj2.toString() : null;
            getData().writeFields("paymentData", obj);
        }
        RadioItem.EditActionInfo editActionInfo = radioItem.editActionInfo;
        if (editActionInfo != null && (str = editActionInfo.editUrl) != null && true == (!w.E(str))) {
            RadioItem.EditActionInfo editActionInfo2 = radioItem.editActionInfo;
            kotlin.jvm.internal.i.c(editActionInfo2);
            string = editActionInfo2.editUrl;
        }
        String str2 = string;
        if (str2 == null || str2.length() == 0) {
            O0().writeFields("actionType", "edit");
            this.f11121n.j(new com.alibaba.arch.lifecycle.b<>(radioItem));
        } else {
            u().j(new com.alibaba.arch.lifecycle.b<>(new p.a(str2, null, false, null, 10)));
        }
        V0("edit", null);
    }

    public final void q1(@Nullable RadioItem radioItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "122423440")) {
            iSurgeon.surgeon$dispatch("122423440", new Object[]{this, radioItem});
            return;
        }
        if (radioItem == null) {
            return;
        }
        O0().record();
        O0().writeFields("selectedSubItemId", radioItem.getId());
        O0().writeFields("actionFrom", "subRadioItemList");
        Icon pulldownButton = radioItem.getPulldownButton();
        String actionType = pulldownButton != null ? pulldownButton.getActionType() : null;
        if ("clickLink".equalsIgnoreCase(actionType) || "link".equalsIgnoreCase(actionType)) {
            O0().writeFields("actionType", actionType);
            this.f11121n.j(new com.alibaba.arch.lifecycle.b<>(radioItem));
        } else {
            O0().writeFields("actionType", actionType);
            this.f11119l.j(new com.alibaba.arch.lifecycle.b<>(radioItem));
        }
    }

    public final void r1(@Nullable RadioItem radioItem) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1768560634")) {
            iSurgeon.surgeon$dispatch("1768560634", new Object[]{this, radioItem});
            return;
        }
        if (radioItem == null) {
            return;
        }
        O0().record();
        JSONObject fields = getData().getFields();
        if (fields != null) {
            fields.remove("paymentData");
        }
        Map<String, Object> mapZ = Z();
        if (mapZ != null && (obj = mapZ.get("collectParams")) != null && (obj instanceof Map)) {
            getData().writeFields("paymentData", obj);
        }
        O0().writeFields("selectedSubItemId", radioItem.getId());
        O0().writeFields("actionFrom", "subRadioItemList");
        String actionType = radioItem.getActionType();
        if ("clickLink".equalsIgnoreCase(actionType) || "link".equalsIgnoreCase(actionType)) {
            O0().writeFields("actionType", actionType);
            this.f11121n.j(new com.alibaba.arch.lifecycle.b<>(radioItem));
        } else {
            O0().writeFields("actionType", actionType);
            this.f11119l.j(new com.alibaba.arch.lifecycle.b<>(radioItem));
        }
    }

    public final void s1(@Nullable Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-689810545")) {
            iSurgeon.surgeon$dispatch("-689810545", new Object[]{this, map});
        } else {
            this.f11117j = map;
        }
    }

    public final void t1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "802577854")) {
            iSurgeon.surgeon$dispatch("802577854", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f11118k = z10;
        }
    }

    @Override // hk.i
    public final void y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1744373864")) {
            iSurgeon.surgeon$dispatch("1744373864", new Object[]{this});
        }
    }
}
