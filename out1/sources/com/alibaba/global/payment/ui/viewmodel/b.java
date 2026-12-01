package com.alibaba.global.payment.ui.viewmodel;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.d1;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nFastPaymentMethodListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FastPaymentMethodListViewModel.kt\ncom/alibaba/global/payment/ui/viewmodel/FastPaymentMethodListViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,168:1\n1#2:169\n1855#3:170\n1855#3,2:171\n1856#3:173\n*S KotlinDebug\n*F\n+ 1 FastPaymentMethodListViewModel.kt\ncom/alibaba/global/payment/ui/viewmodel/FastPaymentMethodListViewModel\n*L\n107#1:170\n112#1:171,2\n107#1:173\n*E\n"})
public final class b extends hk.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.global.payment.ui.viewmodel.a> f11730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<Map<?, ?>>> f11731d;

    public static final class a implements com.alibaba.global.payment.paypal.g.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // com.alibaba.global.payment.paypal.g.a
        public final void onCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "437938419")) {
                iSurgeon.surgeon$dispatch("437938419", new Object[]{this});
            }
        }

        @Override // com.alibaba.global.payment.paypal.g.a
        public final void onFail(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1358688217")) {
                iSurgeon.surgeon$dispatch("1358688217", new Object[]{this, str});
            } else {
                kotlin.jvm.internal.i.f(str, "msg");
            }
        }

        @Override // com.alibaba.global.payment.paypal.g.a
        public final void onSuccess(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1969768118")) {
                iSurgeon.surgeon$dispatch("1969768118", new Object[]{this, obj});
                return;
            }
            Map map = obj instanceof Map ? (Map) obj : null;
            if (map == null) {
                return;
            }
            b.this.X0().j(new com.alibaba.arch.lifecycle.b<>(map));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull IDMComponent iDMComponent) {
        super(iDMComponent, "fastPaymentMethodList");
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        this.f11730c = new C0250e0<>();
        this.f11731d = new C0250e0<>();
    }

    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<Map<?, ?>>> X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-109438738") ? (C0250e0) iSurgeon.surgeon$dispatch("-109438738", new Object[]{this}) : this.f11731d;
    }

    @NotNull
    public final C0250e0<com.alibaba.global.payment.ui.viewmodel.a> Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1710745028") ? (C0250e0) iSurgeon.surgeon$dispatch("1710745028", new Object[]{this}) : this.f11730c;
    }

    public final void Z0() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "81655955")) {
            iSurgeon.surgeon$dispatch("81655955", new Object[]{this});
            return;
        }
        try {
            obj = Result.constructor-impl(b1());
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        this.f11730c.j((com.alibaba.global.payment.ui.viewmodel.a) obj);
    }

    public final void a1(@Nullable Activity activity) {
        JSONObject jSONObject;
        String string;
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1743920415")) {
            iSurgeon.surgeon$dispatch("1743920415", new Object[]{this, activity});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1955629935")) {
            iSurgeon2.surgeon$dispatch("1955629935", new Object[]{this});
        } else {
            JSONObject fields = O0().getFields();
            com.alibaba.global.payment.sdk.util.q.c(fields != null ? fields.getJSONObject("ut") : null, null, null);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon3, "-1746432796")) {
            JSONObject fields2 = O0().getFields();
            JSONArray jSONArray = fields2 != null ? fields2.getJSONArray("paymentList") : null;
            if (jSONArray != null) {
                int size = jSONArray.size();
                while (true) {
                    if (i10 >= size) {
                        jSONObject = null;
                        break;
                    }
                    Object obj = jSONArray.get(i10);
                    JSONObject jSONObject2 = obj instanceof JSONObject ? (JSONObject) obj : null;
                    if (jSONObject2 != null && kotlin.jvm.internal.i.a(jSONObject2.getString("sdkType"), "WALLET_PAYPAL_CHECKOUT")) {
                        jSONObject = jSONObject2;
                        break;
                    }
                    i10++;
                }
            } else {
                jSONObject = null;
                break;
            }
        } else {
            jSONObject = (JSONObject) iSurgeon3.surgeon$dispatch("-1746432796", new Object[]{this});
        }
        if (jSONObject == null || (string = jSONObject.getString("sdkType")) == null) {
            return;
        }
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity == null) {
            return;
        }
        ((com.alibaba.global.payment.paypal.g) d1.b(fragmentActivity, tj.b.a(fragmentActivity)).a(com.alibaba.global.payment.paypal.g.class)).N0(string, jSONObject, new a(), true);
    }

    public final com.alibaba.global.payment.ui.viewmodel.a b1() {
        boolean z10;
        boolean zBooleanValue;
        c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1780903176")) {
            return (com.alibaba.global.payment.ui.viewmodel.a) iSurgeon.surgeon$dispatch("-1780903176", new Object[]{this});
        }
        JSONObject fields = O0().getFields();
        if (fields == null) {
            fields = new JSONObject();
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = fields.getJSONArray("paymentList");
        if (jSONArray != null) {
            boolean z11 = false;
            for (Object obj : jSONArray) {
                JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                if (jSONObject != null) {
                    if (kotlin.jvm.internal.i.a(jSONObject.getString("sdkType"), "WALLET_PAYPAL_CHECKOUT")) {
                        z11 = true;
                    }
                    JSONArray jSONArray2 = jSONObject.getJSONArray("tipsList");
                    if (jSONArray2 != null) {
                        for (Object obj2 : jSONArray2) {
                            JSONObject jSONObject2 = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                            if (jSONObject2 != null) {
                                ISurgeon iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "1032024816")) {
                                    cVar = (c) iSurgeon2.surgeon$dispatch("1032024816", new Object[]{this, jSONObject2});
                                } else {
                                    String string = jSONObject2.getString("message");
                                    if (string == null || string.length() == 0) {
                                        cVar = null;
                                    } else {
                                        String string2 = jSONObject2.getString("textColor");
                                        String string3 = jSONObject2.getString("icon");
                                        if (string2 == null || string2.length() == 0) {
                                            string2 = "#EC0936";
                                        }
                                        cVar = new c(string3, string, string2);
                                    }
                                }
                                if (cVar != null) {
                                    arrayList.add(cVar);
                                }
                            }
                        }
                    }
                }
            }
            z10 = z11;
        } else {
            z10 = false;
        }
        String string4 = fields.getString("title");
        String string5 = fields.getString("subTitle");
        String string6 = fields.getString("description");
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-478802908")) {
            zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("-478802908", new Object[]{this, fields})).booleanValue();
        } else {
            JSONObject jSONObject3 = fields.getJSONObject("fastPaymentData");
            Object obj3 = jSONObject3 != null ? jSONObject3.get("selectedId") : null;
            zBooleanValue = (obj3 instanceof Number) && ((Number) obj3).longValue() > 0;
        }
        return new com.alibaba.global.payment.ui.viewmodel.a(string4, string5, string6, arrayList, z10, zBooleanValue);
    }

    public final void c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1567921375")) {
            iSurgeon.surgeon$dispatch("1567921375", new Object[]{this});
        } else {
            JSONObject fields = O0().getFields();
            com.alibaba.global.payment.sdk.util.q.f(fields != null ? fields.getJSONObject("ut") : null, null, null);
        }
    }
}
