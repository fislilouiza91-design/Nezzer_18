package com.alibaba.global.payment.ui.viewmodel;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import androidx.p002lifecycle.d1;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.ahe.android.hybridengine.widget.viewpager.tab.AHETabItemWidgetNode;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.pojo.RadioItem;
import com.alibaba.global.payment.sdk.pojo.TrackItem;
import com.alibaba.global.payment.ui.pojo.GooglePayChannelData;
import com.alibaba.global.payment.ui.pojo.Icon;
import com.alibaba.global.payment.ui.pojo.IconTextData;
import com.alibaba.global.payment.ui.widgets.j1;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nPaymentRadioItemViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentRadioItemViewModel.kt\ncom/alibaba/global/payment/ui/viewmodel/PaymentRadioItemViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,548:1\n1#2:549\n800#3,11:550\n1855#3,2:561\n1855#3,2:563\n288#3,2:565\n1855#3,2:567\n1855#3,2:569\n*S KotlinDebug\n*F\n+ 1 PaymentRadioItemViewModel.kt\ncom/alibaba/global/payment/ui/viewmodel/PaymentRadioItemViewModel\n*L\n201#1:550,11\n201#1:561,2\n246#1:563,2\n388#1:565,2\n406#1:567,2\n504#1:569,2\n*E\n"})
public final class PaymentRadioItemViewModel extends hk.e implements com.alibaba.global.payment.sdk.viewmodel.t, com.alibaba.global.payment.sdk.viewmodel.u, com.alibaba.global.payment.sdk.viewmodel.i, com.alibaba.global.payment.sdk.viewmodel.b0, com.alibaba.global.payment.sdk.viewmodel.p, com.alibaba.global.payment.sdk.viewmodel.r, hk.i, hk.f, ym.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final JSONObject f11700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RadioItem f11701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f11702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f11703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final ArrayList f11704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public PaymentRadioItemViewModel$navToActivatePage$3 f11705i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public a f11706j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final C0250e0<Boolean> f11707k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final com.alibaba.global.payment.sdk.model.a<Boolean> f11708l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final androidx.p002lifecycle.d0<RadioItem> f11709m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f11710n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f11711o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f11712p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<com.alibaba.global.payment.sdk.viewmodel.p.a>> f11713q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<com.alibaba.global.payment.sdk.viewmodel.a0>> f11714r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public String f11715s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public String f11716t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public final vm.b f11717u;

    public static final class a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // z0.b
        @Nullable
        public final z0.c onEvent(int i10, @Nullable z0.a aVar, @NotNull Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-939922676")) {
                return (z0.c) iSurgeon.surgeon$dispatch("-939922676", new Object[]{this, Integer.valueOf(i10), aVar, objArr});
            }
            if (i10 == 3005) {
                try {
                    Object obj = objArr[0];
                    JSONObject object = JSON.parseObject(obj != null ? obj.toString() : null);
                    String string = object != null ? object.getString("event") : null;
                    if ("PAY_REFRESH_SELECT".equals(string) || "PAYLATER_ACTIVATE_AND_PAY_REFRESH".equals(string)) {
                        PaymentRadioItemViewModel paymentRadioItemViewModel = PaymentRadioItemViewModel.this;
                        JSONObject jSONObject = object.getJSONObject("param");
                        paymentRadioItemViewModel.o1(jSONObject != null ? jSONObject.getString("origUrl") : null);
                        return new z0.c(false);
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentRadioItemViewModel(@NotNull JSONObject jSONObject, @NotNull IDMComponent iDMComponent) {
        super(iDMComponent, "native$radioList_item");
        kotlin.jvm.internal.i.f(iDMComponent, AHEScrollableLayout.MSG_PROPERTY_data);
        this.f11700d = jSONObject;
        RadioItem radioItem = (RadioItem) JSON.toJavaObject(jSONObject, RadioItem.class);
        radioItem.setSelectedId(iDMComponent.getFields().getString("selectedId"));
        radioItem.setSelectedSubItemId(jSONObject.getString("selectedSubItemId"));
        this.f11701e = radioItem;
        this.f11704h = new ArrayList();
        C0250e0<Boolean> c0250e0 = new C0250e0<>();
        this.f11707k = c0250e0;
        this.f11708l = new com.alibaba.global.payment.sdk.model.a<>("VISIBILITY", this);
        final androidx.p002lifecycle.d0<RadioItem> d0Var = new androidx.p002lifecycle.d0<>();
        d0Var.j(radioItem);
        d0Var.n(c0250e0, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewmodel.h0
            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                PaymentRadioItemViewModel.Z0(d0Var, this, (Boolean) obj);
            }
        });
        this.f11709m = d0Var;
        this.f11710n = new C0250e0<>();
        this.f11711o = new C0250e0<>();
        this.f11712p = new C0250e0<>();
        this.f11713q = new C0250e0<>();
        this.f11714r = new C0250e0<>();
        try {
            JSONObject object = JSON.parseObject(jSONObject.getString("extAttributes"));
            if (object != null) {
                this.f11703g = object.getString("activateUrl");
                this.f11702f = object.getBooleanValue("autoPopupActivatePage");
            }
            if (this.f11702f && !TextUtils.isEmpty(this.f11703g)) {
                String str = this.f11703g;
                kotlin.jvm.internal.i.c(str);
                s1(str);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
        this.f11717u = new vm.b("action_open_wallet_address_add", new i0(this));
    }

    public static EventStatus Y0(PaymentRadioItemViewModel paymentRadioItemViewModel, xm.a aVar) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1074384508")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("-1074384508", new Object[]{paymentRadioItemViewModel, aVar});
        }
        kotlin.jvm.internal.i.f(paymentRadioItemViewModel, "this$0");
        if (aVar == null) {
            return EventStatus.SUCCESS;
        }
        Object objA = aVar.a();
        Long l10 = objA instanceof Long ? (Long) objA : null;
        if (l10 == null || (string = l10.toString()) == null) {
            string = CodeInputView.EMPTY_TEXT;
        }
        paymentRadioItemViewModel.O0().writeFields("billingAddressId", string);
        paymentRadioItemViewModel.B0().j(new com.alibaba.arch.lifecycle.b<>(paymentRadioItemViewModel));
        return EventStatus.SUCCESS;
    }

    public static void Z0(androidx.p002lifecycle.d0 d0Var, PaymentRadioItemViewModel paymentRadioItemViewModel, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1201771545")) {
            iSurgeon.surgeon$dispatch("1201771545", new Object[]{d0Var, paymentRadioItemViewModel, bool});
        } else {
            kotlin.jvm.internal.i.f(paymentRadioItemViewModel, "this$0");
            d0Var.m(paymentRadioItemViewModel.f1());
        }
    }

    public final void A1(RadioItem radioItem) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1108737874")) {
            iSurgeon.surgeon$dispatch("-1108737874", new Object[]{this, radioItem});
            return;
        }
        O0().record();
        IDMComponent iDMComponentO0 = O0();
        RadioItem radioItem2 = this.f11701e;
        iDMComponentO0.writeFields("selectedId", radioItem2.getId());
        IDMComponent iDMComponentO1 = O0();
        Boolean bool = Boolean.TRUE;
        iDMComponentO1.writeFields(AHETabItemWidgetNode.TYPE_SELECTED, bool);
        JSONObject fields = getData().getFields();
        if (fields != null) {
            fields.remove("paymentData");
        }
        Map<String, Object> mapZ = Z();
        if (mapZ != null && (obj = mapZ.get("collectParams")) != null && (obj instanceof Map)) {
            getData().writeFields("paymentData", obj);
        }
        androidx.p002lifecycle.d0<RadioItem> d0Var = this.f11709m;
        RadioItem radioItemD = d0Var.d();
        String actionType = radioItemD != null ? radioItemD.getActionType() : null;
        if (radioItem != null) {
            a1(radioItem);
            actionType = radioItem.getActionType();
        }
        if (bool.equals(this.f11707k.d())) {
            O0().writeFields("actionType", "select");
            B0().j(new com.alibaba.arch.lifecycle.b<>(this));
            return;
        }
        if ("clickLink".equalsIgnoreCase(actionType) || "link".equalsIgnoreCase(actionType)) {
            O0().writeFields("actionType", actionType);
            c0().j(new com.alibaba.arch.lifecycle.b<>(this));
            return;
        }
        O0().writeFields("actionType", actionType);
        RadioItem radioItemD2 = d0Var.d();
        if (radioItemD2 == null || true != radioItemD2.getNeedLocalAsync()) {
            B0().j(new com.alibaba.arch.lifecycle.b<>(this));
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1231292896")) {
            iSurgeon2.surgeon$dispatch("1231292896", new Object[]{this, radioItem2});
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon3, "-1103434905") ? (C0250e0) iSurgeon3.surgeon$dispatch("-1103434905", new Object[]{this}) : this.f11714r).j(new com.alibaba.arch.lifecycle.b<>(new j0(radioItem2)));
        }
    }

    public final void B1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1925499663")) {
            iSurgeon.surgeon$dispatch("-1925499663", new Object[]{this});
        } else {
            this.f11707k.m(Boolean.TRUE);
        }
    }

    public final void C1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-49662207")) {
            iSurgeon.surgeon$dispatch("-49662207", new Object[]{this});
        } else {
            this.f11708l.j(Boolean.TRUE);
        }
    }

    @Override // hk.i
    @NotNull
    public final String D() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1358030882") ? (String) iSurgeon.surgeon$dispatch("-1358030882", new Object[]{this}) : CodeInputView.EMPTY_TEXT;
    }

    @Override // hk.k
    public final boolean J() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "420272195") ? ((Boolean) iSurgeon.surgeon$dispatch("420272195", new Object[]{this})).booleanValue() : j1.b(this.f11701e);
    }

    @Override // hk.f
    @Nullable
    public final String O() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1588486630") ? (String) iSurgeon.surgeon$dispatch("-1588486630", new Object[]{this}) : getData().getFields().getString("selectedId");
    }

    @Override // hk.c
    @Nullable
    public final TrackItem P0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "931533711")) {
            return (TrackItem) iSurgeon.surgeon$dispatch("931533711", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return S0(this.f11700d).get(str);
    }

    @NotNull
    public final EventStatus U(@Nullable xm.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "826005008")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("826005008", new Object[]{this, aVar});
        }
        if (aVar != null && "OnPadOpenSuccessNotification".equals(aVar.a)) {
            Object objA = aVar.a();
            o1(objA != null ? objA.toString() : null);
        }
        return EventStatus.SUCCESS;
    }

    @Override // hk.i
    @Nullable
    public final Map<String, Object> Z() {
        com.alibaba.global.payment.sdk.model.d dVarA;
        String methodCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-593405781")) {
            return (Map) iSurgeon.surgeon$dispatch("-593405781", new Object[]{this});
        }
        RadioItem radioItem = this.f11701e;
        if (kotlin.jvm.internal.i.a(radioItem.getActionType(), "link") && (methodCode = radioItem.getMethodCode()) != null && methodCode.length() > 0) {
            return d1();
        }
        com.alibaba.global.payment.sdk.model.b bVarN0 = N0();
        if (bVarN0 == null || (dVarA = bVarN0.a()) == null) {
            return null;
        }
        String key = getData().getKey();
        kotlin.jvm.internal.i.e(key, "data.key");
        return dVarA.b(key);
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.r
    public final LiveData a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1103434905") ? (C0250e0) iSurgeon.surgeon$dispatch("-1103434905", new Object[]{this}) : this.f11714r;
    }

    public final void a1(RadioItem radioItem) {
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1520334687")) {
            iSurgeon.surgeon$dispatch("1520334687", new Object[]{this, radioItem});
            return;
        }
        JSONArray jSONArray = O0().getFields().getJSONArray("radioItemList");
        kotlin.jvm.internal.i.e(jSONArray, "radioItemList");
        Iterator<Object> it = jSONArray.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if ((next instanceof JSONObject) && kotlin.jvm.internal.i.a(((JSONObject) next).getString("id"), g1())) {
                break;
            }
        }
        JSONObject jSONObject = next instanceof JSONObject ? (JSONObject) next : null;
        if (jSONObject != null) {
            jSONObject.put("selectedSubItemId", (Object) radioItem.getId());
        }
        O0().writeFields("radioItemList", jSONArray);
    }

    @Nullable
    public final LiveData<Boolean> b1(@NotNull FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1806507298")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-1806507298", new Object[]{this, fragmentActivity});
        }
        kotlin.jvm.internal.i.f(fragmentActivity, "activity");
        JSONObject object = JSON.parseObject(this.f11701e.getExtAttributes());
        if (object == null || !object.containsKey("paymentsSdkParameters")) {
            return null;
        }
        tj.j jVar = (tj.j) d1.b(fragmentActivity, tj.b.a(fragmentActivity)).a(tj.j.class);
        jVar.N0(GooglePayChannelData.parseFromJSONObject(object), new tj.a());
        return jVar.O0();
    }

    public final void c1() {
        Map<String, Object> mapD1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1707953464")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-1707953464", new Object[]{this})).getClass();
            return;
        }
        Map<String, Object> mapD2 = d1();
        Object obj = mapD2 != null ? mapD2.get("bindPayment") : null;
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        RadioItem radioItem = this.f11701e;
        if (bool != null) {
            radioItem.setBindPaymentMethod(bool.booleanValue());
        } else if (radioItem.getBindPaymentMethod() && (mapD1 = d1()) != null) {
            mapD1.put("bindPayment", Boolean.TRUE);
        }
        radioItem.getBindPaymentMethod();
    }

    public final Map<String, Object> d1() {
        com.alibaba.global.payment.sdk.model.d dVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1490284384")) {
            return (Map) iSurgeon.surgeon$dispatch("-1490284384", new Object[]{this});
        }
        com.alibaba.global.payment.sdk.model.b bVarN0 = N0();
        if (bVarN0 == null || (dVarA = bVarN0.a()) == null) {
            return null;
        }
        String methodCode = this.f11701e.getMethodCode();
        kotlin.jvm.internal.i.c(methodCode);
        return dVarA.b(methodCode);
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.i
    @NotNull
    /* JADX INFO: renamed from: e1, reason: merged with bridge method [inline-methods] */
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "571678742") ? (C0250e0) iSurgeon.surgeon$dispatch("571678742", new Object[]{this}) : this.f11712p;
    }

    @NotNull
    public final RadioItem f1() {
        String title;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "971038181")) {
            return (RadioItem) iSurgeon.surgeon$dispatch("971038181", new Object[]{this});
        }
        boolean zU0 = U0();
        RadioItem radioItem = this.f11701e;
        if (!zU0) {
            Boolean boolD = this.f11707k.d();
            boolean z10 = (boolD == null ? false : boolD.booleanValue()) && j1.b(radioItem);
            List<hk.a> listX0 = X0();
            if (listX0 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listX0) {
                    if (obj instanceof hk.l) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((hk.l) it.next()).Y().m(Boolean.valueOf(z10));
                }
            }
            if (z10) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (!InstrumentAPI.support(iSurgeon2, "877381732")) {
                    List<hk.a> listX1 = X0();
                    if (listX1 == null) {
                        title = radioItem.getTitle();
                        break;
                    }
                    Iterator<T> it2 = listX1.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            title = radioItem.getTitle();
                            break;
                        }
                        lt.d dVar = (hk.a) it2.next();
                        if (dVar instanceof hk.i) {
                            hk.i iVar = (hk.i) dVar;
                            if (!TextUtils.isEmpty(iVar.D())) {
                                title = iVar.D();
                                break;
                            }
                        }
                    }
                } else {
                    title = (String) iSurgeon2.surgeon$dispatch("877381732", new Object[]{this});
                }
                radioItem.setTitle(title);
            } else {
                radioItem.setTitle(this.f11700d.getString("title"));
            }
            radioItem.setShowEdit(z10);
        }
        kotlin.jvm.internal.i.e(radioItem, "radioItem.apply {\n      …t\n            }\n        }");
        return radioItem;
    }

    @Nullable
    public final String g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1652016229") ? (String) iSurgeon.surgeon$dispatch("-1652016229", new Object[]{this}) : this.f11701e.getId();
    }

    @NotNull
    public final androidx.p002lifecycle.d0<RadioItem> h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1934117150") ? (androidx.p002lifecycle.d0) iSurgeon.surgeon$dispatch("-1934117150", new Object[]{this}) : this.f11709m;
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.p
    @NotNull
    /* JADX INFO: renamed from: i1, reason: merged with bridge method [inline-methods] */
    public final C0250e0<com.alibaba.arch.lifecycle.b<com.alibaba.global.payment.sdk.viewmodel.p.a>> u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1907582076") ? (C0250e0) iSurgeon.surgeon$dispatch("-1907582076", new Object[]{this}) : this.f11713q;
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.t
    @NotNull
    /* JADX INFO: renamed from: j1, reason: merged with bridge method [inline-methods] */
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> B0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "197177358") ? (C0250e0) iSurgeon.surgeon$dispatch("197177358", new Object[]{this}) : this.f11710n;
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.u
    @NotNull
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> c0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-537194269") ? (C0250e0) iSurgeon.surgeon$dispatch("-537194269", new Object[]{this}) : this.f11711o;
    }

    @NotNull
    public final com.alibaba.global.payment.sdk.model.a<Boolean> n1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1806469538") ? (com.alibaba.global.payment.sdk.model.a) iSurgeon.surgeon$dispatch("-1806469538", new Object[]{this}) : this.f11708l;
    }

    /* JADX WARN: Code duplicated, block: B:95:0x0199  */
    @Override // hk.i
    public final void o() {
        Object obj;
        String strO;
        String strG1;
        Map<String, Object> mapZ;
        Map<String, Object> mapZ2;
        Object obj2;
        Object obj3;
        List<String> listB;
        Object obj4;
        String title;
        Object obj5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "817554220")) {
            iSurgeon.surgeon$dispatch("817554220", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        String title2 = null;
        if (InstrumentAPI.support(iSurgeon2, "-528389952")) {
            iSurgeon2.surgeon$dispatch("-528389952", new Object[]{this});
        } else {
            try {
                Object obj6 = getData().getFields().get("paymentData");
                obj = Result.constructor-impl(obj6 instanceof JSONObject ? (JSONObject) obj6 : null);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null && (!jSONObject.isEmpty()) && (strO = O()) != null && (!kotlin.text.w.E(strO)) && (strG1 = g1()) != null && (!kotlin.text.w.E(strG1)) && kotlin.jvm.internal.i.a(O(), g1()) && (mapZ = Z()) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("showEdit", Boolean.TRUE);
                linkedHashMap.put("collectParams", jSONObject);
                mapZ.putAll(linkedHashMap);
            }
        }
        Map<String, Object> mapZ3 = Z();
        RadioItem radioItem = this.f11701e;
        if (mapZ3 != null && (obj5 = mapZ3.get("showEdit")) != null && (obj5 instanceof Boolean)) {
            this.f11707k.j((Boolean) obj5);
            radioItem.setShowEdit(((Boolean) obj5).booleanValue());
        }
        Map<String, Object> mapZ4 = Z();
        if (mapZ4 != null && (obj4 = mapZ4.get("foldTitle")) != null && (obj4 instanceof String) && kotlin.jvm.internal.i.a(radioItem.getActionType(), "link")) {
            String str = (String) obj4;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1560724292")) {
                title2 = (String) iSurgeon3.surgeon$dispatch("-1560724292", new Object[]{this, str, radioItem});
            } else if ("STONE_IPP".equals(radioItem.getMethodCode()) && (title = radioItem.getTitle()) != null && kotlin.text.t.t(title, "null", false)) {
                String title3 = radioItem.getTitle();
                if (title3 != null) {
                    title2 = kotlin.text.t.p(title3, "null", str);
                }
            } else {
                title2 = "PAD".equals(radioItem.getMethodCode()) ? radioItem.getTitle() : str;
            }
            radioItem.setTitle(title2);
        }
        Map<String, Object> mapZ5 = Z();
        if (mapZ5 != null && (obj3 = mapZ5.get("foldIcon")) != null && (obj3 instanceof String) && kotlin.jvm.internal.i.a(radioItem.getActionType(), "link")) {
            String str2 = (String) obj3;
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1484726706")) {
                listB = (List) iSurgeon4.surgeon$dispatch("-1484726706", new Object[]{this, str2, radioItem});
            } else {
                String methodCode = radioItem.getMethodCode();
                if (methodCode == null) {
                    listB = kotlin.collections.q.b(str2);
                } else {
                    int iHashCode = methodCode.hashCode();
                    if (iHashCode != 78963) {
                        if (iHashCode == 70361359 && methodCode.equals("STONE_IPP")) {
                            listB = radioItem.iconList;
                        } else {
                            listB = kotlin.collections.q.b(str2);
                        }
                    } else if (methodCode.equals("PAD")) {
                        listB = radioItem.iconList;
                    } else {
                        listB = kotlin.collections.q.b(str2);
                    }
                }
            }
            radioItem.iconList = listB;
        }
        if (j1.b(radioItem) && (mapZ2 = Z()) != null && (obj2 = mapZ2.get("collectParams")) != null && (obj2 instanceof Map) && kotlin.jvm.internal.i.a(radioItem.getActionType(), "link")) {
            getData().writeFields("paymentData", obj2);
        }
        this.f11709m.j(radioItem);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:34:0x006e  */
    public final boolean o1(String str) {
        String str2;
        String queryParameter;
        boolean z10 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1438107219")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1438107219", new Object[]{this, str})).booleanValue();
        }
        if (str != null) {
            try {
                if (str.length() > 0) {
                    queryParameter = Uri.parse(str).getQueryParameter("pay_ch_url_key");
                } else {
                    queryParameter = null;
                }
            } catch (Throwable th2) {
                th = th2;
                str2 = null;
                Result.constructor-impl(kotlin.g.a(th));
                queryParameter = str2;
                if (str != null) {
                    z10 = false;
                }
                if (z10) {
                    A1(null);
                }
                return z10;
            }
        } else {
            queryParameter = null;
        }
        try {
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th3) {
            str2 = queryParameter;
            th = th3;
            Result.constructor-impl(kotlin.g.a(th));
            queryParameter = str2;
        }
        if (str != null && str.length() != 0 && ((queryParameter == null || queryParameter.length() <= 0 || !queryParameter.equals(this.f11716t)) && !str.equals(this.f11715s))) {
            z10 = false;
        }
        if (z10) {
            A1(null);
        }
        return z10;
    }

    public final void onCleared() {
        Context context;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1991822747")) {
            iSurgeon.surgeon$dispatch("-1991822747", new Object[]{this});
            return;
        }
        super/*com.aliexpress.anc.core.container.vm.n*/.onCleared();
        ArrayList arrayList = this.f11704h;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            vm.e.a().g((vm.b) it.next());
        }
        arrayList.clear();
        vm.e.a().g(this.f11717u);
        if (this.f11705i != null && (context = sj.f.f15910b) != null) {
            l2.a aVarB = l2.a.b(context);
            PaymentRadioItemViewModel$navToActivatePage$3 paymentRadioItemViewModel$navToActivatePage$3 = this.f11705i;
            kotlin.jvm.internal.i.c(paymentRadioItemViewModel$navToActivatePage$3);
            aVarB.e(paymentRadioItemViewModel$navToActivatePage$3);
        }
        z0.d.c().f(this.f11706j);
    }

    public final void p1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "736295366")) {
            iSurgeon.surgeon$dispatch("736295366", new Object[]{this});
        } else {
            this.f11708l.j(Boolean.FALSE);
        }
    }

    public final boolean q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2096532535") ? ((Boolean) iSurgeon.surgeon$dispatch("2096532535", new Object[]{this})).booleanValue() : j1.b(this.f11701e);
    }

    public final boolean r1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "376208555")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("376208555", new Object[]{this})).booleanValue();
        }
        Boolean boolD = this.f11707k.d();
        if (boolD == null) {
            return false;
        }
        return boolD.booleanValue();
    }

    /* JADX WARN: Type inference failed for: r9v7, types: [com.alibaba.global.payment.ui.viewmodel.PaymentRadioItemViewModel$navToActivatePage$3] */
    public final void s1(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2009800100")) {
            iSurgeon.surgeon$dispatch("-2009800100", new Object[]{this, str});
            return;
        }
        this.f11715s = str;
        try {
            this.f11716t = Uri.parse(str).getQueryParameter("pay_ch_url_key");
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
        u().j(new com.alibaba.arch.lifecycle.b<>(new com.alibaba.global.payment.sdk.viewmodel.p.a(str, null, false, null, 10)));
        ArrayList arrayList = this.f11704h;
        if (arrayList.isEmpty()) {
            arrayList.add(new vm.b("OnPadOpenSuccessNotification", this));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                vm.e.a().b((vm.b) it.next());
            }
        }
        if (this.f11705i == null && sj.f.f15910b != null) {
            this.f11705i = new BroadcastReceiver() { // from class: com.alibaba.global.payment.ui.viewmodel.PaymentRadioItemViewModel$navToActivatePage$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.content.BroadcastReceiver
                public void onReceive(@Nullable Context context, @Nullable Intent intent) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1065117676")) {
                        iSurgeon2.surgeon$dispatch("1065117676", new Object[]{this, context, intent});
                    } else {
                        this.this$0.o1(intent != null ? intent.getStringExtra("origUrl") : null);
                    }
                }
            };
            Context context = sj.f.f15910b;
            kotlin.jvm.internal.i.c(context);
            l2.a aVarB = l2.a.b(context);
            PaymentRadioItemViewModel$navToActivatePage$3 paymentRadioItemViewModel$navToActivatePage$3 = this.f11705i;
            kotlin.jvm.internal.i.c(paymentRadioItemViewModel$navToActivatePage$3);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("walletProcessSuccess");
            kotlin.l lVar = kotlin.l.a;
            aVarB.c(paymentRadioItemViewModel$navToActivatePage$3, intentFilter);
        }
        if (this.f11706j == null) {
            this.f11706j = new a();
            z0.d.c().a(this.f11706j);
        }
    }

    public final void t1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-886704148")) {
            iSurgeon.surgeon$dispatch("-886704148", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        Map<String, Object> mapD1 = d1();
        if (mapD1 != null) {
            mapD1.put("bindPayment", Boolean.valueOf(z10));
        }
    }

    public final void u1(@Nullable RadioItem radioItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-164526782")) {
            iSurgeon.surgeon$dispatch("-164526782", new Object[]{this, radioItem});
            return;
        }
        if (q1() && (radioItem == null || kotlin.jvm.internal.i.a(radioItem.getId(), radioItem.getSelectedSubItemId()))) {
            return;
        }
        String str = this.f11703g;
        if (str == null || !(!kotlin.text.w.E(str))) {
            A1(radioItem);
        } else {
            s1(str);
        }
        RadioItem radioItem2 = this.f11701e;
        com.alibaba.global.payment.sdk.util.q.c(radioItem2.getUt(), null, kotlin.collections.i0.k(new Pair[]{new Pair("actionType", radioItem2.getActionType()), new Pair("methodCode", radioItem2.getMethodCode())}));
        String strE = fk.a.f13387a.E();
        if (strE != null) {
            String str2 = sj.f.f15911c;
            if (str2 == null) {
                str2 = CodeInputView.EMPTY_TEXT;
            }
            TrackItem trackItemP0 = P0("click");
            com.alibaba.global.payment.sdk.util.p.b(str2, strE, trackItemP0 != null ? trackItemP0.getTrackParams() : null);
        }
    }

    public final void v1() {
        String string;
        String str;
        Object obj;
        boolean z10 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-90880973")) {
            iSurgeon.surgeon$dispatch("-90880973", new Object[]{this});
            return;
        }
        O0().record();
        IDMComponent iDMComponentO0 = O0();
        RadioItem radioItem = this.f11701e;
        iDMComponentO0.writeFields("selectedId", radioItem.getId());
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
        if (editActionInfo != null && (str = editActionInfo.editUrl) != null && true == (!kotlin.text.w.E(str))) {
            RadioItem.EditActionInfo editActionInfo2 = radioItem.editActionInfo;
            kotlin.jvm.internal.i.c(editActionInfo2);
            string = editActionInfo2.editUrl;
        }
        if (!U0()) {
            C0250e0<Boolean> c0250e0 = this.f11707k;
            Boolean boolD = c0250e0.d();
            if (boolD != null && !boolD.booleanValue()) {
                z10 = true;
            }
            c0250e0.m(Boolean.valueOf(z10));
        } else if (string == null || string.length() == 0) {
            O0().writeFields("actionType", "edit");
            c0().j(new com.alibaba.arch.lifecycle.b<>(this));
        } else {
            s1(string);
        }
        V0("edit", null);
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.b0
    @NotNull
    public final String x0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-660362833")) {
            return (String) iSurgeon.surgeon$dispatch("-660362833", new Object[]{this});
        }
        String methodCode = this.f11701e.getMethodCode();
        return methodCode == null ? CodeInputView.EMPTY_TEXT : methodCode;
    }

    public final void x1(@Nullable Context context, @NotNull RadioItem radioItem) {
        dp0.h hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-602154665")) {
            iSurgeon.surgeon$dispatch("-602154665", new Object[]{this, context, radioItem});
            return;
        }
        kotlin.jvm.internal.i.f(radioItem, "item");
        String helpIconUrl = radioItem.getHelpIconUrl();
        if (helpIconUrl == null || context == null || (hVar = yj.a.f17351e) == null) {
            return;
        }
        rh.g.a(hVar, context, helpIconUrl, null, null, 16);
    }

    @Override // hk.i
    public final void y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1451710180")) {
            iSurgeon.surgeon$dispatch("-1451710180", new Object[]{this});
        }
    }

    public final void y1(@NotNull IconTextData iconTextData, @Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1156743323")) {
            iSurgeon.surgeon$dispatch("-1156743323", new Object[]{this, iconTextData, context});
            return;
        }
        kotlin.jvm.internal.i.f(iconTextData, "infoItem");
        String str = iconTextData.buttonUrl;
        if (str != null) {
            vm.e.a().b(this.f11717u);
            u().j(new com.alibaba.arch.lifecycle.b<>(new com.alibaba.global.payment.sdk.viewmodel.p.a(str, null, false, null, 10)));
        }
    }

    public final void z1(@Nullable RadioItem radioItem) {
        Icon pulldownButton;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "999438684")) {
            iSurgeon.surgeon$dispatch("999438684", new Object[]{this, radioItem});
            return;
        }
        O0().record();
        O0().writeFields("selectedId", this.f11701e.getId());
        if (radioItem != null) {
            a1(radioItem);
        }
        String actionType = (radioItem == null || (pulldownButton = radioItem.getPulldownButton()) == null) ? null : pulldownButton.getActionType();
        if ("clickLink".equalsIgnoreCase(actionType) || "link".equalsIgnoreCase(actionType)) {
            O0().writeFields("actionType", actionType);
            c0().j(new com.alibaba.arch.lifecycle.b<>(this));
        } else {
            O0().writeFields("actionType", actionType);
            B0().j(new com.alibaba.arch.lifecycle.b<>(this));
        }
    }
}
