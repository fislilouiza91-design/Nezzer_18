package com.aliexpress.android.aeaicart.ui.floor;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aeaicart.service.AiCartServiceImpl;
import com.aliexpress.android.aeaicart.types.beans.Checkbox;
import com.aliexpress.android.aeaicart.types.beans.Content;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.aeaicart.types.summary.DiscountReplacement;
import com.aliexpress.android.aeaicart.types.summary.SummaryItemInfo;
import com.aliexpress.android.aeaicart.types.summary.SummaryLineItem;
import com.aliexpress.android.aeaicart.types.summary.SummarySelectAll;
import com.aliexpress.android.aeaicart.ui.base.CartBaseComponent;
import com.aliexpress.android.aeaicart.ui.dialog.g0;
import com.aliexpress.android.aeaicart.ui.widget.TagView;
import com.aliexpress.android.aeaicart.ui.widget.summary.BaseSummaryInfoLayout;
import com.aliexpress.android.aeaicart.ui.widget.summary.SummaryInfoLayout;
import com.aliexpress.android.aeaicart.usecase.CartSummaryUseCase;
import com.aliexpress.android.aeaicart.viewmodel.floor.CartSummaryModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.cart.anc.biz.components.summary.UniSummaryVH;
import com.aliexpress.module.cart.us.cart_summary.UniSummaryViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CartSummaryComponent extends CartBaseComponent<CartSummaryModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/floor/CartSummaryComponent$SummaryVH;", "Lcom/aliexpress/android/aeaicart/ui/base/CartBaseComponent$CartBaseViewHolder;", "Lcom/aliexpress/android/aeaicart/viewmodel/floor/CartSummaryModel;", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class SummaryVH extends CartBaseComponent.CartBaseViewHolder<CartSummaryModel> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final Group b;
        public final CheckBox c;
        public final TextView d;
        public final LinearLayout e;
        public final TextView f;
        public final ViewStub g;

        @Nullable
        public View h;
        public final TextView i;
        public final ViewGroup j;
        public final TextView k;
        public final Group l;
        public final TextView m;
        public final TextView n;

        @Nullable
        public CartSummaryUseCase o;

        @Nullable
        public CartSummaryModel p;

        @Nullable
        public String q;

        @Nullable
        public vu.c r;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[CartSummaryUseCase.CheckoutResult.values().length];
                iArr[CartSummaryUseCase.CheckoutResult.ASYNC_WAITING.ordinal()] = 1;
                iArr[CartSummaryUseCase.CheckoutResult.SUCCESS.ordinal()] = 2;
                iArr[CartSummaryUseCase.CheckoutResult.TIP_SHOWN.ordinal()] = 3;
                iArr[CartSummaryUseCase.CheckoutResult.NO_ITEM_SELECTED.ordinal()] = 4;
                a = iArr;
            }
        }

        public static final class b implements BaseSummaryInfoLayout.e {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public boolean a;

            public b() {
            }

            @Override // com.aliexpress.android.aeaicart.ui.widget.summary.BaseSummaryInfoLayout.e
            public final void a(boolean z) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1725090968")) {
                    iSurgeon.surgeon$dispatch("1725090968", new Object[]{this, Boolean.valueOf(z)});
                    return;
                }
                LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("operation_type", z ? "unfold" : "fold")});
                wu.d dVar = wu.d.a;
                CartSummaryModel cartSummaryModel = SummaryVH.this.p;
                wu.d.j(dVar, cartSummaryModel != null ? cartSummaryModel.V0() : null, "clk_cal_detail_extraDiscount", linkedHashMapK, null, 24);
            }

            @Override // com.aliexpress.android.aeaicart.ui.widget.summary.BaseSummaryInfoLayout.e
            public final void b() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1291996705")) {
                    iSurgeon.surgeon$dispatch("-1291996705", new Object[]{this});
                } else {
                    if (this.a) {
                        return;
                    }
                    this.a = true;
                    wu.d dVar = wu.d.a;
                    CartSummaryModel cartSummaryModel = SummaryVH.this.p;
                    wu.d.h(dVar, cartSummaryModel != null ? cartSummaryModel.V0() : null, "exp_cal_detail_extraDiscount", new LinkedHashMap(), null, 24);
                }
            }
        }

        public static final class c implements SummaryInfoLayout.a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public c() {
            }

            @Override // com.aliexpress.android.aeaicart.ui.widget.summary.SummaryInfoLayout.a
            public final void onCloseClicked() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1927483006")) {
                    iSurgeon.surgeon$dispatch("-1927483006", new Object[]{this});
                    return;
                }
                SummaryVH summaryVH = SummaryVH.this;
                vu.c cVar = summaryVH.r;
                if (cVar != null) {
                    cVar.d();
                }
                summaryVH.r = null;
            }
        }

        public SummaryVH(@NotNull View view) {
            super(view);
            this.b = view.findViewById(2131363719);
            this.c = (CheckBox) view.findViewById(2131362778);
            this.d = (TextView) view.findViewById(2131367411);
            this.e = (LinearLayout) view.findViewById(2131368488);
            this.f = (TextView) view.findViewById(2131364217);
            this.g = (ViewStub) view.findViewById(2131365495);
            this.i = (TextView) view.findViewById(2131362400);
            this.j = (ViewGroup) view.findViewById(2131368327);
            this.k = (TextView) view.findViewById(2131367170);
            this.l = view.findViewById(2131363715);
            this.m = (TextView) view.findViewById(2131367603);
            this.n = (TextView) view.findViewById(2131367271);
        }

        public static void X(SummaryVH summaryVH, CartSummaryModel cartSummaryModel, View view) {
            Object obj;
            Object obj2;
            CartSummaryUseCase cartSummaryUseCase;
            CartScene cartSceneJ1;
            boolean z = true;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "307006401")) {
                iSurgeon.surgeon$dispatch("307006401", new Object[]{summaryVH, cartSummaryModel, view});
                return;
            }
            kotlin.jvm.internal.i.f(summaryVH, "this$0");
            kotlin.jvm.internal.i.f(cartSummaryModel, "$vm");
            try {
                com.aliexpress.android.aeaicart.repo.repository.a aVar = com.aliexpress.android.aeaicart.repo.repository.a.a;
                CartSummaryModel cartSummaryModel2 = summaryVH.p;
                if (cartSummaryModel2 == null || (cartSceneJ1 = cartSummaryModel2.j1()) == null) {
                    cartSceneJ1 = CartScene.Default.INSTANCE;
                }
                obj = Result.constructor-impl(Boolean.valueOf(aVar.m(cartSceneJ1)));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Boolean bool = Boolean.FALSE;
            if (Result.isFailure-impl(obj)) {
                obj = bool;
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            CartSummaryUseCase cartSummaryUseCase2 = summaryVH.o;
            ke.f fVarB = null;
            if (cartSummaryUseCase2 != null) {
                CartSummaryModel cartSummaryModel3 = summaryVH.p;
                fVarB = cartSummaryUseCase2.b(cartSummaryModel3 != null ? cartSummaryModel3.V0() : null, cartSummaryModel.n1(), cartSummaryModel.e1(), cartSummaryModel.f1(), cartSummaryModel.o1(), zBooleanValue, cartSummaryModel.g1(), summaryVH.q, cartSummaryModel.q1());
            }
            int i = fVarB == null ? -1 : a.a[fVarB.ordinal()];
            if (i == 1) {
                Toast.makeText(((RecyclerView.ViewHolder) summaryVH).itemView.getContext(), cartSummaryModel.g1(), 0).show();
                return;
            }
            if (i != 2) {
                if (i == 3) {
                    Toast.makeText(((RecyclerView.ViewHolder) summaryVH).itemView.getContext(), cartSummaryModel.e1(), 0).show();
                    return;
                } else {
                    if (i != 4) {
                        return;
                    }
                    Toast.makeText(((RecyclerView.ViewHolder) summaryVH).itemView.getContext(), 2131888183, 0).show();
                    return;
                }
            }
            String strE1 = cartSummaryModel.e1();
            if (strE1 != null && strE1.length() != 0) {
                Toast.makeText(((RecyclerView.ViewHolder) summaryVH).itemView.getContext(), cartSummaryModel.e1(), 0).show();
            }
            try {
                JSONObject jSONObjectB1 = cartSummaryModel.b1();
                if (jSONObjectB1 != null) {
                    jSONObjectB1.put("pageFrom", "cart");
                }
                if (cartSummaryModel.b1() == null || !AiCartServiceImpl.INSTANCE.b(cartSummaryModel.b1())) {
                    z = false;
                }
                obj2 = Result.constructor-impl(Boolean.valueOf(z));
            } catch (Throwable th2) {
                obj2 = Result.constructor-impl(kotlin.g.a(th2));
            }
            Boolean bool2 = Boolean.FALSE;
            if (Result.isFailure-impl(obj2)) {
                obj2 = bool2;
            }
            if (((Boolean) obj2).booleanValue() || (cartSummaryUseCase = summaryVH.o) == null) {
                return;
            }
            cartSummaryUseCase.c(cartSummaryModel.o1());
        }

        public static void Y(SummaryVH summaryVH, CartSummaryModel cartSummaryModel, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-656286876")) {
                iSurgeon.surgeon$dispatch("-656286876", new Object[]{summaryVH, cartSummaryModel, view});
                return;
            }
            kotlin.jvm.internal.i.f(summaryVH, "this$0");
            kotlin.jvm.internal.i.f(cartSummaryModel, "$vm");
            summaryVH.e0(cartSummaryModel);
        }

        public static void Z(SummaryVH summaryVH, CartSummaryModel cartSummaryModel, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-371150973")) {
                iSurgeon.surgeon$dispatch("-371150973", new Object[]{summaryVH, cartSummaryModel, view});
                return;
            }
            kotlin.jvm.internal.i.f(summaryVH, "this$0");
            kotlin.jvm.internal.i.f(cartSummaryModel, "$vm");
            summaryVH.e0(cartSummaryModel);
        }

        public static void a0(SummaryVH summaryVH, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-754169904")) {
                iSurgeon.surgeon$dispatch("-754169904", new Object[]{summaryVH, view});
                return;
            }
            kotlin.jvm.internal.i.f(summaryVH, "this$0");
            CheckBox checkBox = summaryVH.c;
            checkBox.setChecked(true ^ checkBox.isChecked());
            CartSummaryUseCase cartSummaryUseCase = summaryVH.o;
            if (cartSummaryUseCase != null) {
                CartSummaryModel cartSummaryModel = summaryVH.p;
                cartSummaryUseCase.d(cartSummaryModel != null ? cartSummaryModel.V0() : null);
            }
            summaryVH.c0();
        }

        public static void b0(SummaryVH summaryVH) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1092791444")) {
                iSurgeon.surgeon$dispatch("-1092791444", new Object[]{summaryVH});
                return;
            }
            kotlin.jvm.internal.i.f(summaryVH, "this$0");
            String string = ((RecyclerView.ViewHolder) summaryVH).itemView.getContext().getResources().getString(2131888413);
            TextView textView = summaryVH.f;
            textView.setText(string);
            textView.setContentDescription("Expand");
        }

        @Override // com.aliexpress.android.aeaicart.ui.base.CartBaseComponent.CartBaseViewHolder
        public final boolean W() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "139210574")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("139210574", new Object[]{this})).booleanValue();
            }
            return false;
        }

        public final void c0() {
            Object obj;
            CartScene cartSceneJ1;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1895942215")) {
                iSurgeon.surgeon$dispatch("1895942215", new Object[]{this});
                return;
            }
            try {
                com.aliexpress.android.aeaicart.repo.repository.a aVar = com.aliexpress.android.aeaicart.repo.repository.a.a;
                CartSummaryModel cartSummaryModel = this.p;
                if (cartSummaryModel == null || (cartSceneJ1 = cartSummaryModel.j1()) == null) {
                    cartSceneJ1 = CartScene.Default.INSTANCE;
                }
                obj = Result.constructor-impl(Boolean.valueOf(aVar.m(cartSceneJ1)));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Boolean bool = Boolean.FALSE;
            if (Result.isFailure-impl(obj)) {
                obj = bool;
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            TextView textView = this.n;
            TextView textView2 = this.m;
            ViewGroup viewGroup = this.j;
            if (!zBooleanValue) {
                View view = this.h;
                if (view != null) {
                    view.setVisibility(8);
                }
                viewGroup.setEnabled(true);
                textView2.setClickable(true);
                textView.setClickable(true);
                return;
            }
            ViewStub viewStub = this.g;
            if ((viewStub != null ? viewStub.getParent() : null) != null) {
                this.h = viewStub.inflate();
            }
            View view2 = this.h;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            viewGroup.setEnabled(false);
            textView2.setClickable(false);
            textView.setClickable(false);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.alibaba.fastjson.JSONObject */
        /* JADX WARN: Code duplicated, block: B:111:0x01ce  */
        /* JADX WARN: Code duplicated, block: B:66:0x0114  */
        @Override // com.aliexpress.android.aeaicart.ui.base.CartBaseComponent.CartBaseViewHolder, com.aliexpress.anc.core.container.vh.ANCHolder
        /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable final CartSummaryModel cartSummaryModel) throws JSONObject {
            Checkbox checkbox;
            boolean selected;
            Checkbox checkbox2;
            Checkbox checkbox3;
            JSONArray jSONArray;
            JSONObject jSONObject;
            Content content;
            JSONObject data;
            Object obj;
            boolean z = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1408042689")) {
                iSurgeon.surgeon$dispatch("-1408042689", new Object[]{this, cartSummaryModel});
                return;
            }
            super.onBind(cartSummaryModel);
            if (cartSummaryModel == null) {
                return;
            }
            this.o = cartSummaryModel.s1();
            this.p = cartSummaryModel;
            CheckBox checkBox = this.c;
            ISurgeon iSurgeon2 = $surgeonFlag;
            JSONObject jSONObject2 = null;
            if (InstrumentAPI.support(iSurgeon2, "-976002437")) {
                iSurgeon2.surgeon$dispatch("-976002437", new Object[]{this, cartSummaryModel});
            } else {
                try {
                    Object objT0 = cartSummaryModel.T0();
                    JSONObject jSONObject3 = objT0 instanceof JSONObject ? (JSONObject) objT0 : null;
                    String string = jSONObject3 != null ? jSONObject3.getString("customType") : null;
                    checkBox.setBackgroundResource(kotlin.jvm.internal.i.a(string, "JP") ? 2131232121 : kotlin.jvm.internal.i.a(string, "US") ? 2131232128 : 2131232111);
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
                boolean zI1 = cartSummaryModel.i1();
                Group group = this.b;
                TextView textView = this.d;
                if (zI1 || cartSummaryModel.m1() == null) {
                    group.setVisibility(4);
                    checkBox.setOnClickListener(null);
                    textView.setOnClickListener(null);
                } else {
                    group.setVisibility(0);
                    textView.setVisibility(8);
                    SummarySelectAll summarySelectAllM1 = cartSummaryModel.m1();
                    String title = summarySelectAllM1 != null ? summarySelectAllM1.getTitle() : null;
                    if (title != null && title.length() != 0) {
                        textView.setVisibility(0);
                        SummarySelectAll summarySelectAllM2 = cartSummaryModel.m1();
                        textView.setText(summarySelectAllM2 != null ? summarySelectAllM2.getTitle() : null);
                    }
                    k kVar = new k(this, 0);
                    checkBox.setOnClickListener(kVar);
                    textView.setOnClickListener(kVar);
                    CartScene cartSceneJ1 = cartSummaryModel.j1();
                    Map<String, Object> mapN = cartSceneJ1 != null ? com.aliexpress.android.aeaicart.repo.repository.a.a.n(cartSceneJ1, "selectAll") : i0.e();
                    if (mapN.isEmpty()) {
                        SummarySelectAll summarySelectAllM3 = cartSummaryModel.m1();
                        if (summarySelectAllM3 == null || (checkbox = summarySelectAllM3.getCheckbox()) == null) {
                            selected = false;
                        } else {
                            selected = checkbox.getSelected();
                        }
                    } else {
                        Object obj2 = mapN.get("checked");
                        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                        if (bool != null) {
                            selected = bool.booleanValue();
                        } else {
                            SummarySelectAll summarySelectAllM4 = cartSummaryModel.m1();
                            if (summarySelectAllM4 == null || (checkbox3 = summarySelectAllM4.getCheckbox()) == null) {
                                selected = false;
                            } else {
                                selected = checkbox3.getSelected();
                            }
                        }
                    }
                    checkBox.setChecked(selected);
                    SummarySelectAll summarySelectAllM5 = cartSummaryModel.m1();
                    checkBox.setEnabled((summarySelectAllM5 == null || (checkbox2 = summarySelectAllM5.getCheckbox()) == null) ? true : checkbox2.getEnable());
                }
            }
            this.l.setVisibility(8);
            TextView textView2 = this.f;
            textView2.setVisibility(0);
            ViewGroup viewGroup = this.j;
            viewGroup.setVisibility(0);
            LinearLayout linearLayout = this.e;
            linearLayout.setVisibility(0);
            ISurgeon iSurgeon3 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon3, "673722169");
            String str = InitSecurityBridge.BLANK_STRING;
            if (zSupport) {
                iSurgeon3.surgeon$dispatch("673722169", new Object[]{this, cartSummaryModel});
            } else {
                linearLayout.removeAllViews();
                JSONObject fields = cartSummaryModel.getData().getFields();
                if (fields != null && fields.containsKey("totalSummaryLines") && (jSONArray = fields.getJSONArray("totalSummaryLines")) != null && !jSONArray.isEmpty()) {
                    int i = 0;
                    for (Object obj3 : jSONArray) {
                        int i2 = i + 1;
                        if (i < 0) {
                            JSONObject jSONObject4 = jSONObject2;
                            r.l();
                            throw jSONObject4;
                        }
                        SummaryLineItem summaryLineItemA = SummaryLineItem.INSTANCE.a(obj3 instanceof JSONObject ? (JSONObject) obj3 : jSONObject2);
                        if (i != 0) {
                            Result.constructor-impl(kotlin.l.a);
                        } else {
                            if (summaryLineItemA != null) {
                                try {
                                    Content content2 = summaryLineItemA.getContent();
                                    if (content2 != null) {
                                        data = content2.getData();
                                    } else {
                                        data = jSONObject2;
                                    }
                                } catch (Throwable th2) {
                                    Result.constructor-impl(kotlin.g.a(th2));
                                }
                            } else {
                                data = jSONObject2;
                            }
                            this.q = data;
                            Result.constructor-impl(kotlin.l.a);
                        }
                        View viewInflate = LayoutInflater.from(linearLayout.getContext()).inflate(2131559480, linearLayout, z);
                        TagView tagView = (TagView) viewInflate.findViewById(2131367211);
                        if (summaryLineItemA == null || (content = summaryLineItemA.getContent()) == null) {
                            jSONObject = jSONObject2;
                        } else {
                            JSONObject jSONObjectA = wu.i.a.a();
                            JSONObject string2 = jSONObjectA != null ? jSONObjectA.getString(content.getCurrency()) : jSONObject2;
                            if (string2 == null) {
                                string2 = InitSecurityBridge.BLANK_STRING;
                            }
                            String formatPriceInfo = content.getFormatPriceInfo();
                            jSONObject = jSONObject2;
                            vh0.d dVar = new vh0.d("shopCart", string2, formatPriceInfo == null ? InitSecurityBridge.BLANK_STRING : formatPriceInfo);
                            boolean zG = dVar.g();
                            wu.f fVar = wu.f.a;
                            if (zG) {
                                kotlin.jvm.internal.i.e(tagView, "tvContent");
                                fVar.c(tagView, content, dVar);
                            } else {
                                kotlin.jvm.internal.i.e(tagView, "tvContent");
                                fVar.b(tagView, content);
                            }
                        }
                        linearLayout.addView(viewInflate);
                        i = i2;
                        jSONObject2 = jSONObject;
                        z = false;
                    }
                    JSONObject jSONObject5 = jSONObject2;
                    linearLayout.setContentDescription(this.q);
                    if (cartSummaryModel.r1()) {
                        linearLayout.setClickable(true);
                        textView2.setClickable(true);
                        textView2.setVisibility(0);
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.aeaicart.ui.floor.i
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                CartSummaryComponent.SummaryVH.Y(this.a, cartSummaryModel, view);
                            }
                        });
                        linearLayout.setOnClickListener(new j(this, cartSummaryModel, 0));
                    } else {
                        linearLayout.setClickable(false);
                        textView2.setClickable(false);
                        linearLayout.setOnClickListener(jSONObject5);
                        textView2.setVisibility(8);
                    }
                }
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1463559496")) {
                iSurgeon4.surgeon$dispatch("-1463559496", new Object[]{this, cartSummaryModel});
            } else {
                StringBuilder sb = new StringBuilder();
                String strD1 = cartSummaryModel.d1();
                if (strD1 != null) {
                    str = strD1;
                }
                sb.append(str);
                if (cartSummaryModel.n1() >= 0) {
                    sb.append(" (");
                    sb.append(cartSummaryModel.n1());
                    sb.append(")");
                }
                String string3 = sb.toString();
                TextView textView3 = this.i;
                textView3.setText(string3);
                viewGroup.setContentDescription(sb.toString());
                final int i3 = 0;
                viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.aeaicart.ui.floor.l
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (i3) {
                            case 0:
                                CartSummaryComponent.SummaryVH.X((CartSummaryComponent.SummaryVH) this, (CartSummaryModel) cartSummaryModel, view);
                                break;
                            default:
                                UniSummaryVH.AEGCartSummaryCheckoutViewHolder.X((UniSummaryViewModel) this, (UniSummaryVH) cartSummaryModel, view);
                                break;
                        }
                    }
                });
                String strP1 = cartSummaryModel.p1();
                TextView textView4 = this.k;
                if (strP1 == null || strP1.length() == 0) {
                    textView4.setVisibility(8);
                    textView3.setMaxLines(Integer.MAX_VALUE);
                } else {
                    textView4.setVisibility(0);
                    textView4.setText(com.aliexpress.htmlspannable.a.a(textView4, cartSummaryModel.p1()));
                    textView4.setSelected(true);
                    textView3.setMaxLines(1);
                }
                String strC1 = cartSummaryModel.c1();
                if (strC1 == null) {
                    strC1 = "#D3031C";
                }
                try {
                    viewGroup.setBackgroundColor(Color.parseColor(strC1));
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th3) {
                    Result.constructor-impl(kotlin.g.a(th3));
                }
            }
            c0();
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "1156429176")) {
                iSurgeon5.surgeon$dispatch("1156429176", new Object[]{this, cartSummaryModel});
                return;
            }
            if (TextUtils.isEmpty(cartSummaryModel.h1())) {
                return;
            }
            try {
                obj = Result.constructor-impl((DiscountReplacement) JSON.parseObject(cartSummaryModel.h1(), DiscountReplacement.class));
            } catch (Throwable th4) {
                obj = Result.constructor-impl(kotlin.g.a(th4));
            }
            Object obj4 = obj;
            if (Result.isFailure-impl(obj4)) {
                obj4 = null;
            }
            DiscountReplacement discountReplacement = (DiscountReplacement) obj4;
            if (discountReplacement == null) {
                return;
            }
            vu.e eVar = vu.e.a;
            if (eVar.a(discountReplacement.maxShowCount, ((RecyclerView.ViewHolder) this).itemView.getContext()) || eVar.b(((RecyclerView.ViewHolder) this).itemView.getContext(), discountReplacement.uniqueKey)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("discount_replacement_data", cartSummaryModel.h1());
            g0 g0Var = new g0();
            g0Var.setArguments(bundle);
            cartSummaryModel.t1(null);
            if (((RecyclerView.ViewHolder) this).itemView.getContext() instanceof FragmentActivity) {
                FragmentActivity context = ((RecyclerView.ViewHolder) this).itemView.getContext();
                kotlin.jvm.internal.i.d(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                g0Var.show(context.getSupportFragmentManager(), "discountReplacement");
            }
            eVar.d(((RecyclerView.ViewHolder) this).itemView.getContext(), discountReplacement.uniqueKey);
        }

        public final void e0(CartSummaryModel cartSummaryModel) {
            Object obj;
            CartScene cartSceneJ1;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "354057276")) {
                iSurgeon.surgeon$dispatch("354057276", new Object[]{this, cartSummaryModel});
                return;
            }
            try {
                com.aliexpress.android.aeaicart.repo.repository.a aVar = com.aliexpress.android.aeaicart.repo.repository.a.a;
                CartSummaryModel cartSummaryModel2 = this.p;
                if (cartSummaryModel2 == null || (cartSceneJ1 = cartSummaryModel2.j1()) == null) {
                    cartSceneJ1 = CartScene.Default.INSTANCE;
                }
                obj = Result.constructor-impl(Boolean.valueOf(aVar.m(cartSceneJ1)));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Boolean bool = Boolean.FALSE;
            if (Result.isFailure-impl(obj)) {
                obj = bool;
            }
            if (((Boolean) obj).booleanValue()) {
                return;
            }
            vu.c cVar = this.r;
            if (cVar != null && cVar.e()) {
                cVar.d();
                this.r = null;
                CartSummaryUseCase cartSummaryUseCase = this.o;
                if (cartSummaryUseCase != null) {
                    CartSummaryModel cartSummaryModel3 = this.p;
                    cartSummaryUseCase.e(cartSummaryModel3 != null ? cartSummaryModel3.V0() : null, cartSummaryModel.n1(), false);
                    return;
                }
                return;
            }
            View view = ((RecyclerView.ViewHolder) this).itemView;
            kotlin.jvm.internal.i.e(view, "itemView");
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            kotlin.jvm.internal.i.e(context, "itemView.context");
            vu.c cVar2 = new vu.c(context, view);
            cVar2.g(new m(this));
            Context context2 = ((RecyclerView.ViewHolder) this).itemView.getContext();
            kotlin.jvm.internal.i.e(context2, "itemView.context");
            SummaryInfoLayout summaryInfoLayout = new SummaryInfoLayout(context2);
            summaryInfoLayout.setExtraDiscountTrackListener(new b());
            JSONObject fields = cartSummaryModel.getData().getFields();
            summaryInfoLayout.setData((fields == null || !fields.containsKey("summaryTabVO")) ? null : SummaryItemInfo.INSTANCE.a(fields.getJSONObject("summaryTabVO")));
            summaryInfoLayout.setOnCloseClickListener(new c());
            cVar2.f(summaryInfoLayout);
            vu.c.h(cVar2);
            String string = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getString(2131888423);
            TextView textView = this.f;
            textView.setText(string);
            textView.setContentDescription("Collapse");
            this.r = cVar2;
            CartSummaryUseCase cartSummaryUseCase2 = this.o;
            if (cartSummaryUseCase2 != null) {
                CartSummaryModel cartSummaryModel4 = this.p;
                cartSummaryUseCase2.e(cartSummaryModel4 != null ? cartSummaryModel4.V0() : null, cartSummaryModel.n1(), true);
            }
        }
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-584772884")) {
            return (CartBaseComponent.CartBaseViewHolder) iSurgeon.surgeon$dispatch("-584772884", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131559481, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "itemView");
        return new SummaryVH(viewB);
    }
}
