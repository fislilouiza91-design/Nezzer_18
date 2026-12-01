package com.aliexpress.android.aeaicart.ui.floor;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpresshd.home.splash.j0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.widgets.t;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aeaicart.ui.base.CartBaseComponent;
import com.aliexpress.android.aeaicart.ui.widget.BagsPopupManager;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Province;
import com.aliexpress.module.cart.anc.biz.components.invalid_title.UniInvalidHeaderVH;
import com.aliexpress.module.coinsdk.service.ICoinAccountService;
import com.aliexpress.module.coinsdk.service.account.CoinAccountDataHandle;
import com.aliexpress.module_shipping_address_service.IShippingAddressService;
import com.aliexpress.service.nav.Nav;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CartHeaderComponent extends CartBaseComponent<com.aliexpress.android.aeaicart.viewmodel.floor.b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/floor/CartHeaderComponent$VH;", "Lcom/aliexpress/android/aeaicart/ui/base/CartBaseComponent$CartBaseViewHolder;", "Lcom/aliexpress/android/aeaicart/viewmodel/floor/b;", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class VH extends CartBaseComponent.CartBaseViewHolder<com.aliexpress.android.aeaicart.viewmodel.floor.b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public com.aliexpress.android.aeaicart.viewmodel.floor.b b;
        public final TextView c;
        public final TextView d;
        public final ViewGroup e;
        public final TextView f;
        public final TextView g;
        public final LinearLayout h;
        public final TextView i;
        public final RemoteImageView j;
        public final RemoteImageView k;
        public final TextView l;
        public final RemoteImageView m;
        public final View n;
        public final TextView o;

        @Nullable
        public String p;

        @Nullable
        public CoinAccountDataHandle q;

        @Nullable
        public View r;

        public VH(@NotNull View view) {
            super(view);
            this.c = (TextView) view.findViewById(2131364109);
            this.d = (TextView) view.findViewById(2131367921);
            this.e = (ViewGroup) view.findViewById(2131368324);
            this.f = (TextView) view.findViewById(2131363888);
            this.g = (TextView) view.findViewById(2131367155);
            this.h = (LinearLayout) view.findViewById(2131363897);
            this.i = (TextView) view.findViewById(2131368149);
            this.j = view.findViewById(2131363890);
            this.k = view.findViewById(2131363891);
            this.l = (TextView) view.findViewById(2131363892);
            this.m = view.findViewById(2131362620);
            this.n = view.findViewById(2131362619);
            this.o = (TextView) view.findViewById(2131367860);
        }

        public static void X(Context context, VH vh, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "478601320")) {
                iSurgeon.surgeon$dispatch("478601320", new Object[]{context, vh, view});
                return;
            }
            kotlin.jvm.internal.i.f(vh, "this$0");
            try {
                wu.d dVar = wu.d.a;
                com.aliexpress.android.aeaicart.viewmodel.floor.b bVar = vh.b;
                wu.d.j(dVar, bVar != null ? bVar.V0() : null, "Click_return", null, null, 28);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            if (context instanceof Activity) {
                ((Activity) context).onBackPressed();
            }
        }

        public static void Y(Context context, View view, VH vh, com.aliexpress.android.aeaicart.viewmodel.floor.b bVar) {
            String str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1754351709")) {
                iSurgeon.surgeon$dispatch("1754351709", new Object[]{vh, bVar, context, view});
                return;
            }
            kotlin.jvm.internal.i.f(vh, "this$0");
            kotlin.jvm.internal.i.f(bVar, "$vm");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1980448110")) {
                iSurgeon2.surgeon$dispatch("-1980448110", new Object[]{vh, bVar, context});
                return;
            }
            if (bVar.m1() <= 0) {
                Toast.makeText(context, context.getString(2131888180), 0).show();
                str = "0";
            } else {
                try {
                    ou.f fVarK = ou.f.k(new ou.c(context).o(context.getString(2131888182)), null);
                    fVarK.i(false).l(r.g(new ou.f.a[]{new ou.f.a(context.getString(2131888177), null, 6), new ou.f.a(context.getString(2131888187), null, 6)}), new g(fVarK, bVar)).p();
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
                str = "1";
            }
            try {
                LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("type", str)});
                wu.d dVar = wu.d.a;
                com.aliexpress.android.aeaicart.viewmodel.floor.b bVar2 = vh.b;
                wu.d.j(dVar, bVar2 != null ? bVar2.V0() : null, "Click_delete", linkedHashMapK, null, 24);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }

        public static void Z(Context context, View view, VH vh, com.aliexpress.android.aeaicart.viewmodel.floor.b bVar) {
            String strG1;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1300736285")) {
                iSurgeon.surgeon$dispatch("-1300736285", new Object[]{bVar, vh, context, view});
                return;
            }
            kotlin.jvm.internal.i.f(bVar, "$vm");
            kotlin.jvm.internal.i.f(vh, "this$0");
            kotlin.jvm.internal.i.e(view, "it");
            if (!wu.h.a(view) || (strG1 = bVar.g1()) == null || w.E(strG1)) {
                return;
            }
            wu.d dVar = wu.d.a;
            com.aliexpress.android.aeaicart.viewmodel.floor.b bVar2 = vh.b;
            wu.d.j(dVar, bVar2 != null ? bVar2.V0() : null, "Search_Bar_Click", null, null, 28);
            Nav.d(context).z(strG1);
        }

        public static void a0(VH vh, Context context, String str, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-855398237")) {
                iSurgeon.surgeon$dispatch("-855398237", new Object[]{vh, context, str, view});
                return;
            }
            kotlin.jvm.internal.i.f(vh, "this$0");
            kotlin.jvm.internal.i.e(view, "it");
            if (wu.h.a(view)) {
                wu.d dVar = wu.d.a;
                com.aliexpress.android.aeaicart.viewmodel.floor.b bVar = vh.b;
                wu.d.j(dVar, bVar != null ? bVar.V0() : null, "Search_Icon_Click", null, null, 28);
                Nav.d(context).z(str);
            }
        }

        public static void b0(VH vh, Context context, boolean z, View view) {
            String str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1093367342")) {
                iSurgeon.surgeon$dispatch("1093367342", new Object[]{vh, context, Boolean.valueOf(z), view});
                return;
            }
            kotlin.jvm.internal.i.f(vh, "this$0");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1669626609")) {
                iSurgeon2.surgeon$dispatch("-1669626609", new Object[]{vh, context, Boolean.valueOf(z)});
            } else {
                Bundle bundleA = androidx.recyclerview.widget.c.a("bizFrom", "Cart");
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "200969260")) {
                    str = (String) iSurgeon3.surgeon$dispatch("200969260", new Object[]{vh, Boolean.valueOf(z)});
                } else {
                    str = !z ? "https://m.aliexpress.com/shopcart/detail/newpage.htm" : "https://m.aliexpress.com/home.htm?tab=shopcart";
                }
                bundleA.putString("uri", str);
                Nav.d(context).C(bundleA).z("https://m.aliexpress.com/address/chooseLocation.htm");
            }
            try {
                wu.d dVar = wu.d.a;
                com.aliexpress.android.aeaicart.viewmodel.floor.b bVar = vh.b;
                wu.d.j(dVar, bVar != null ? bVar.V0() : null, "Click_top_address", null, null, 28);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        public static void c0(View view, VH vh, com.aliexpress.android.aeaicart.viewmodel.floor.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1935801374")) {
                iSurgeon.surgeon$dispatch("1935801374", new Object[]{vh, bVar, view});
                return;
            }
            kotlin.jvm.internal.i.f(vh, "this$0");
            kotlin.jvm.internal.i.f(bVar, "$vm");
            kotlin.jvm.internal.i.e(view, "it");
            if (wu.h.a(view)) {
                BagsPopupManager bagsPopupManager = BagsPopupManager.a;
                com.aliexpress.android.aeaicart.viewmodel.floor.b bVar2 = vh.b;
                bagsPopupManager.o(vh.j, bVar.c1(), bVar2 != null ? bVar2.V0() : null);
                wu.d dVar = wu.d.a;
                com.aliexpress.android.aeaicart.viewmodel.floor.b bVar3 = vh.b;
                wu.d.j(dVar, bVar3 != null ? bVar3.V0() : null, "Click_Shoppingbag", null, null, 28);
            }
        }

        public static void d0(View view, VH vh, com.aliexpress.android.aeaicart.viewmodel.floor.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-272230455")) {
                iSurgeon.surgeon$dispatch("-272230455", new Object[]{bVar, vh, view});
                return;
            }
            kotlin.jvm.internal.i.f(bVar, "$vm");
            kotlin.jvm.internal.i.f(vh, "this$0");
            String strU1 = bVar.u1();
            if (strU1 != null) {
                wu.d dVar = wu.d.a;
                com.aliexpress.android.aeaicart.viewmodel.floor.b bVar2 = vh.b;
                wu.d.j(dVar, bVar2 != null ? bVar2.V0() : null, "Click_wishlist", new LinkedHashMap(), null, 24);
                androidx.recyclerview.widget.a.c(((RecyclerView.ViewHolder) vh).itemView, strU1);
            }
        }

        public static void e0(View view, VH vh, com.aliexpress.android.aeaicart.viewmodel.floor.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1740909739")) {
                iSurgeon.surgeon$dispatch("-1740909739", new Object[]{bVar, vh, view});
                return;
            }
            kotlin.jvm.internal.i.f(bVar, "$vm");
            kotlin.jvm.internal.i.f(vh, "this$0");
            String strD1 = bVar.d1();
            if (strD1 != null) {
                wu.d dVar = wu.d.a;
                com.aliexpress.android.aeaicart.viewmodel.floor.b bVar2 = vh.b;
                wu.d.j(dVar, bVar2 != null ? bVar2.V0() : null, "Click_coin_account", new LinkedHashMap(), null, 24);
                CoinAccountDataHandle coinAccountDataHandle = vh.q;
                if (coinAccountDataHandle != null) {
                    coinAccountDataHandle.notifyCoinChannelReturn();
                }
                androidx.recyclerview.widget.a.c(((RecyclerView.ViewHolder) vh).itemView, strD1);
            }
        }

        @Override // com.aliexpress.android.aeaicart.ui.base.CartBaseComponent.CartBaseViewHolder
        public final boolean W() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "578832617")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("578832617", new Object[]{this})).booleanValue();
            }
            return false;
        }

        @Override // com.aliexpress.android.aeaicart.ui.base.CartBaseComponent.CartBaseViewHolder, com.aliexpress.anc.core.container.vh.ANCHolder
        /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable com.aliexpress.android.aeaicart.viewmodel.floor.b bVar) {
            ke.f fVarV0;
            Lifecycle lifecycle;
            Object obj;
            ke.f fVarV1;
            String strH1;
            ke.f fVarV2;
            Object obj2;
            View view;
            s51.a aVarCreateZipCodePrepositionComponent;
            String strN;
            final int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2081167603")) {
                iSurgeon.surgeon$dispatch("-2081167603", new Object[]{this, bVar});
                return;
            }
            super.onBind(bVar);
            if (bVar == null) {
                return;
            }
            this.b = bVar;
            final x context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            if (context == null) {
                return;
            }
            final boolean zX1 = bVar.x1();
            TextView textView = this.c;
            if (zX1) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setOnClickListener(new a(context, this, 0));
                if (com.aliexpress.service.utils.a.p(context)) {
                    textView.setText(context.getString(2131888392));
                } else {
                    textView.setText(context.getString(2131888390));
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append(context.getResources().getString(2131888171));
            if (bVar.f1() != null) {
                sb.append(" (");
                Integer numF1 = bVar.f1();
                kotlin.jvm.internal.i.c(numF1);
                sb.append(numF1.intValue());
                sb.append(")");
            }
            String string = sb.toString();
            TextView textView2 = this.d;
            textView2.setText(string);
            boolean zN1 = bVar.n1();
            ViewGroup viewGroup = this.e;
            Map linkedHashMap = null;
            if (zN1) {
                viewGroup.setVisibility(0);
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-369871947")) {
                    iSurgeon2.surgeon$dispatch("-369871947", new Object[]{this, context, bVar, Boolean.valueOf(zX1)});
                } else {
                    View view2 = this.r;
                    if (view2 != null) {
                        viewGroup.removeView(view2);
                    }
                    this.r = null;
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1607109936")) {
                        view = (View) iSurgeon3.surgeon$dispatch("-1607109936", new Object[]{this, context});
                    } else {
                        Activity activity = context instanceof Activity ? (Activity) context : null;
                        if (activity == null) {
                            view = null;
                        } else {
                            try {
                                IShippingAddressService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShippingAddressService.class);
                                obj2 = Result.constructor-impl((serviceInstance == null || (aVarCreateZipCodePrepositionComponent = serviceInstance.createZipCodePrepositionComponent()) == null) ? null : aVarCreateZipCodePrepositionComponent.getView(activity, "cart"));
                            } catch (Throwable th) {
                                obj2 = Result.constructor-impl(kotlin.g.a(th));
                            }
                            if (Result.isFailure-impl(obj2)) {
                                obj2 = null;
                            }
                            view = (View) obj2;
                        }
                    }
                    TextView textView3 = this.f;
                    TextView textView4 = this.g;
                    if (view != null) {
                        textView3.setVisibility(8);
                        textView4.setVisibility(8);
                        ViewParent parent = view.getParent();
                        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(view);
                        }
                        viewGroup.addView(view);
                        viewGroup.setOnClickListener(null);
                        viewGroup.setVisibility(0);
                        this.r = view;
                    } else {
                        textView3.setVisibility(0);
                        textView4.setVisibility(0);
                        City cityA = tg0.b.c().a();
                        if (cityA == null || (strN = cityA.name) == null) {
                            Province provinceB = tg0.k.a().b();
                            strN = provinceB != null ? provinceB.name : null;
                            if (strN == null && (strN = tg0.e.q().n(context, tg0.e.q().g())) == null) {
                                strN = tg0.e.q().g();
                            }
                        }
                        if (strN != null) {
                            viewGroup.setVisibility(0);
                            textView4.setText(strN);
                            textView4.setVisibility(0);
                            viewGroup.setContentDescription(strN);
                        }
                        viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.aeaicart.ui.floor.c
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view3) {
                                CartHeaderComponent.VH.b0(this.a, context, zX1, view3);
                            }
                        });
                    }
                }
            } else {
                viewGroup.setVisibility(8);
            }
            boolean zT1 = bVar.t1();
            LinearLayout linearLayout = this.h;
            if (zT1) {
                linearLayout.setVisibility(0);
                String strV1 = bVar.v1();
                TextView textView5 = this.i;
                if (strV1 == null || w.E(strV1)) {
                    textView5.setVisibility(8);
                } else {
                    textView5.setText(bVar.v1());
                    textView5.setVisibility(0);
                }
                linearLayout.setOnClickListener(new b(bVar, this, 0));
            } else {
                linearLayout.setVisibility(8);
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1916976274")) {
                iSurgeon4.surgeon$dispatch("1916976274", new Object[]{this, bVar});
            } else {
                boolean zP1 = bVar.p1();
                RemoteImageView remoteImageView = this.k;
                if (zP1) {
                    remoteImageView.setVisibility(0);
                    remoteImageView.load(bVar.e1());
                    String strD1 = bVar.d1();
                    if (!kotlin.jvm.internal.i.a(this.p, strD1)) {
                        wu.d dVar = wu.d.a;
                        com.aliexpress.android.aeaicart.viewmodel.floor.b bVar2 = this.b;
                        ke.f fVarV3 = bVar2 != null ? bVar2.V0() : null;
                        com.aliexpress.android.aeaicart.viewmodel.floor.b bVar3 = this.b;
                        Map kvMap = (bVar3 == null || (fVarV0 = bVar3.V0()) == null) ? null : fVarV0.getKvMap();
                        if (kvMap == null) {
                            kvMap = new LinkedHashMap();
                        }
                        wu.d.h(dVar, fVarV3, "Show_coin_account", kvMap, null, 24);
                        this.p = strD1;
                    }
                    remoteImageView.setOnClickListener(new d(bVar, this, 0));
                } else {
                    remoteImageView.setVisibility(8);
                    remoteImageView.setOnClickListener(null);
                }
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "943113085")) {
                iSurgeon5.surgeon$dispatch("943113085", new Object[]{this, context});
            } else if (this.q == null) {
                x xVar = context instanceof x ? context : null;
                if (xVar != null && (lifecycle = xVar.getLifecycle()) != null) {
                    try {
                        ICoinAccountService serviceInstance2 = com.alibaba.droid.ripper.c.getServiceInstance(ICoinAccountService.class);
                        obj = Result.constructor-impl(serviceInstance2 != null ? serviceInstance2.createCoinAccountDataHandle("Cart", lifecycle, new h()) : null);
                    } catch (Throwable th2) {
                        obj = Result.constructor-impl(kotlin.g.a(th2));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    this.q = (CoinAccountDataHandle) obj;
                }
            }
            boolean zO1 = bVar.o1();
            View view3 = this.j;
            if (zO1) {
                view3.setVisibility(0);
                wu.d dVar2 = wu.d.a;
                com.aliexpress.android.aeaicart.viewmodel.floor.b bVar4 = this.b;
                ke.f fVarV4 = bVar4 != null ? bVar4.V0() : null;
                com.aliexpress.android.aeaicart.viewmodel.floor.b bVar5 = this.b;
                Map kvMap2 = (bVar5 == null || (fVarV2 = bVar5.V0()) == null) ? null : fVarV2.getKvMap();
                if (kvMap2 == null) {
                    kvMap2 = new LinkedHashMap();
                }
                wu.d.h(dVar2, fVarV4, "Show_Shoppingbag_Button", kvMap2, null, 24);
                view3.setOnClickListener(new t(this, bVar, 1));
                String strB1 = bVar.b1();
                if (strB1 == null || w.E(strB1)) {
                    view3.setVisibility(8);
                } else {
                    view3.setVisibility(0);
                    view3.load(bVar.b1());
                }
                JSONObject jSONObjectC1 = bVar.c1();
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "-1124922290")) {
                    iSurgeon6.surgeon$dispatch("-1124922290", new Object[]{this, jSONObjectC1});
                } else if (jSONObjectC1 != null) {
                    int intValue = jSONObjectC1.getIntValue("openMaxCount");
                    BagsPopupManager bagsPopupManager = BagsPopupManager.a;
                    Context context2 = view3.getContext();
                    kotlin.jvm.internal.i.e(context2, "ivBags.context");
                    if (bagsPopupManager.m(intValue, context2)) {
                        Context context3 = view3.getContext();
                        kotlin.jvm.internal.i.e(context3, "ivBags.context");
                        if (bagsPopupManager.j(context3)) {
                            com.aliexpress.android.aeaicart.viewmodel.floor.b bVar6 = this.b;
                            bagsPopupManager.o(view3, jSONObjectC1, bVar6 != null ? bVar6.V0() : null);
                            Context context4 = view3.getContext();
                            kotlin.jvm.internal.i.e(context4, "ivBags.context");
                            bagsPopupManager.l(context4);
                        }
                    }
                }
            } else {
                view3.setVisibility(8);
            }
            boolean zQ1 = bVar.q1();
            TextView textView6 = this.l;
            if (zQ1) {
                textView6.setVisibility(0);
                textView6.setOnClickListener(new j0(1, this, bVar, context));
            } else {
                textView6.setVisibility(8);
            }
            ISurgeon iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "-251174970")) {
                iSurgeon7.surgeon$dispatch("-251174970", new Object[]{this, context, bVar});
                return;
            }
            boolean zR1 = bVar.r1();
            View view4 = this.n;
            RemoteImageView remoteImageView2 = this.m;
            if (zR1) {
                textView2.setVisibility(8);
                remoteImageView2.setVisibility(8);
                view4.setVisibility(0);
                String strJ1 = bVar.j1();
                if (strJ1 == null) {
                    strJ1 = InitSecurityBridge.BLANK_STRING;
                }
                this.o.setText(strJ1);
                view4.setOnClickListener(new e(bVar, this, (Context) context));
                return;
            }
            view4.setVisibility(8);
            textView2.setVisibility(0);
            if (!bVar.s1()) {
                remoteImageView2.setVisibility(8);
                return;
            }
            remoteImageView2.setVisibility(0);
            String strI1 = (!dh0.f.d() || (strH1 = bVar.h1()) == null || w.E(strH1)) ? bVar.i1() : bVar.h1();
            if (strI1 == null || w.E(strI1)) {
                remoteImageView2.setImageResource(2131232125);
            } else {
                remoteImageView2.load(strI1);
            }
            final String strG1 = bVar.g1();
            if (strG1 == null || w.E(strG1)) {
                remoteImageView2.setClickable(false);
                remoteImageView2.setOnClickListener(null);
            } else {
                remoteImageView2.setClickable(true);
                remoteImageView2.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.aeaicart.ui.floor.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view5) {
                        switch (i) {
                            case 0:
                                CartHeaderComponent.VH.a0((CartHeaderComponent.VH) this, (Context) context, (String) strG1, view5);
                                break;
                            default:
                                UniInvalidHeaderVH.VH.X((fm0.a) this, (UniInvalidHeaderVH.VH) context, (UniInvalidHeaderVH) strG1, view5);
                                break;
                        }
                    }
                });
            }
            wu.d dVar3 = wu.d.a;
            com.aliexpress.android.aeaicart.viewmodel.floor.b bVar7 = this.b;
            ke.f fVarV5 = bVar7 != null ? bVar7.V0() : null;
            com.aliexpress.android.aeaicart.viewmodel.floor.b bVar8 = this.b;
            if (bVar8 != null && (fVarV1 = bVar8.V0()) != null) {
                linkedHashMap = fVarV1.getKvMap();
            }
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
            }
            wu.d.h(dVar3, fVarV5, "Search_Icon_Exposure", linkedHashMap, null, 24);
        }
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "428115605")) {
            return (CartBaseComponent.CartBaseViewHolder) iSurgeon.surgeon$dispatch("428115605", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131559460, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "itemView");
        return new VH(viewB);
    }
}
