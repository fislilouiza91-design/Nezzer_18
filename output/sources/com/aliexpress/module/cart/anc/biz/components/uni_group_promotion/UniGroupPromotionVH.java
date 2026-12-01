package com.aliexpress.module.cart.anc.biz.components.uni_group_promotion;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.TextViewCompat;
import aq0.a0;
import com.alibaba.aliexpress.painter.image.shape.PainterShapeType;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.module.cart.anc.engine.component.ANCCartBaseComponent;
import com.aliexpress.module.cart.biz.components.beans.CountDownBean;
import com.aliexpress.module.cart.biz.components.beans.GroupPromotionData;
import com.aliexpress.module.cart.biz.components.beans.PromotionText;
import com.aliexpress.module.cart.biz.components.beans.RecommendAction;
import com.aliexpress.module.cart.biz.components.beans.RecommendProductParamDTO;
import com.aliexpress.module.cart.biz.components.beans.SmartAddOnItemBean;
import com.aliexpress.module.cart.biz.components.beans.product_v2.NNGroupItemVO;
import com.aliexpress.module.cart.biz.widget.CartCircularProgressBar;
import com.aliexpress.module.cart.dynamic_island.data.ProgressRing;
import com.aliexpress.module.cart.engine.m;
import com.aliexpress.module.cart.widget.AddonNewProgressBar;
import com.aliexpress.service.nav.Nav;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.iap.ac.android.rpc.constant.BodyFields;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.monitor.procedure.ViewToken;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import ol0.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yl0.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class UniGroupPromotionVH extends ANCCartBaseComponent<jl0.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/module/cart/anc/biz/components/uni_group_promotion/UniGroupPromotionVH$VH;", "Lcom/aliexpress/module/cart/anc/engine/component/ANCCartBaseComponent$CartBaseViewHolder;", "Ljl0/a;", "module-cart_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nUniGroupPromotionVH.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UniGroupPromotionVH.kt\ncom/aliexpress/module/cart/anc/biz/components/uni_group_promotion/UniGroupPromotionVH$VH\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,536:1\n1864#2,3:537\n1864#2,3:540\n1864#2,3:543\n1864#2,3:546\n1#3:549\n*S KotlinDebug\n*F\n+ 1 UniGroupPromotionVH.kt\ncom/aliexpress/module/cart/anc/biz/components/uni_group_promotion/UniGroupPromotionVH$VH\n*L\n86#1:537,3\n97#1:540,3\n250#1:543,3\n301#1:546,3\n*E\n"})
    public final class VH extends ANCCartBaseComponent.CartBaseViewHolder<jl0.a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final /* synthetic */ int f28728i = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f28729c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public jl0.a f28730d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final View f28731e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ViewFlipper f28732f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final LinearLayout f28733g;

        public VH() {
            throw null;
        }

        public VH(View view) {
            super(view);
            this.f28729c = true;
            this.f28731e = view.findViewById(2131363015);
            this.f28732f = (ViewFlipper) view.findViewById(2131368281);
            this.f28733g = (LinearLayout) view.findViewById(2131364858);
        }

        public static void X(VH this$0, SmartAddOnItemBean smartAddOnItemBean, int i12, UniGroupPromotionVH this$1, View view) {
            SmartAddOnItemBean.PriceBean priceBean;
            JSONObject jSONObject;
            SmartAddOnItemBean.PriceBean priceBean2;
            IDMComponent iDMComponentF1;
            SmartAddOnItemBean.PriceBean priceBean3;
            IDMComponent iDMComponentF2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1755294086")) {
                iSurgeon.surgeon$dispatch("1755294086", new Object[]{this$0, smartAddOnItemBean, Integer.valueOf(i12), this$1, view});
                return;
            }
            i.f(this$0, "this$0");
            i.f(this$1, "this$1");
            jl0.a aVar = this$0.f28730d;
            if (aVar != null && (iDMComponentF2 = aVar.f1()) != null) {
                iDMComponentF2.writeFields(BodyFields.OPERATION_TYPE, "GROUP_ASYNC_ADD");
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(kg0.a.PARA_FROM_SKUAID, (Object) ((smartAddOnItemBean == null || (priceBean3 = smartAddOnItemBean.prices) == null) ? null : priceBean3.skuId));
            jSONObject2.put("itemId", (Object) (smartAddOnItemBean != null ? smartAddOnItemBean.productId : null));
            jSONObject2.put("quantity", (Object) "1");
            jl0.a aVar2 = this$0.f28730d;
            if (aVar2 != null && (iDMComponentF1 = aVar2.f1()) != null) {
                JSONArray jSONArray = new JSONArray();
                jSONArray.add(jSONObject2);
                l lVar = l.f58020a;
                iDMComponentF1.writeFields("addItemVOS", jSONArray);
            }
            jl0.a aVar3 = this$0.f28730d;
            if (aVar3 != null) {
                aVar3.dispatch(new wl0.a("smartAddOnAddCart", aVar3));
            }
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("postion", String.valueOf(i12));
                linkedHashMap.put("itemid", smartAddOnItemBean != null ? smartAddOnItemBean.productId : null);
                linkedHashMap.put("skuid", (smartAddOnItemBean == null || (priceBean2 = smartAddOnItemBean.prices) == null) ? null : priceBean2.skuId);
                linkedHashMap.put(FirebaseAnalytics.Param.PRICE, (smartAddOnItemBean == null || (priceBean = smartAddOnItemBean.prices) == null || (jSONObject = priceBean.salePrice) == null) ? null : jSONObject.getString("formattedPrice"));
                jl0.a aVar4 = this$0.f28730d;
                linkedHashMap.put("query-from", aVar4 != null ? aVar4.j1() : null);
                ol0.c.d(this$1.s().b(), "Cart_Choice_addon_items_addtocart", linkedHashMap, null, null, 24);
                Result.m197constructorimpl(l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(g.a(th2));
            }
        }

        public static void Y(UniGroupPromotionVH this$0, PromotionText promotionText, String str, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-424843923")) {
                iSurgeon.surgeon$dispatch("-424843923", new Object[]{this$0, promotionText, str, view});
                return;
            }
            i.f(this$0, "this$0");
            i.f(promotionText, "$promotionText");
            m mVarA = this$0.s().a();
            if (mVarA == null || !mVarA.l()) {
                Nav navD = Nav.d(view.getContext());
                RecommendAction recommendAction = promotionText.getRecommendAction();
                navD.z(recommendAction != null ? recommendAction.getActionUrl() : null);
                try {
                    HashMap map = new HashMap();
                    map.put("group_type", str);
                    ol0.c.d(this$0.s().b(), "Click_group_atmosphere", map, null, null, 24);
                    Result.m197constructorimpl(l.f58020a);
                } catch (Throwable th2) {
                    Result.m197constructorimpl(g.a(th2));
                }
            }
        }

        public static void Z(SmartAddOnItemBean smartAddOnItemBean, int i12, List list, VH this$0, UniGroupPromotionVH this$1, View view) {
            SmartAddOnItemBean.PriceBean priceBean;
            JSONObject jSONObject;
            SmartAddOnItemBean.PriceBean priceBean2;
            String str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1538448777")) {
                iSurgeon.surgeon$dispatch("1538448777", new Object[]{smartAddOnItemBean, Integer.valueOf(i12), list, this$0, this$1, view});
                return;
            }
            i.f(this$0, "this$0");
            i.f(this$1, "this$1");
            Bundle bundle = new Bundle();
            StringBuilder sb2 = new StringBuilder();
            if (smartAddOnItemBean != null && (str = smartAddOnItemBean.productId) != null) {
                sb2.append(str);
            }
            int i13 = i12 - 1;
            if (i13 >= 0) {
                sb2.append(",");
                SmartAddOnItemBean smartAddOnItemBean2 = (SmartAddOnItemBean) list.get(i13);
                sb2.append(smartAddOnItemBean2 != null ? smartAddOnItemBean2.productId : null);
            }
            int i14 = 1 + i12;
            if (i14 < list.size()) {
                sb2.append(",");
                SmartAddOnItemBean smartAddOnItemBean3 = (SmartAddOnItemBean) list.get(i14);
                sb2.append(smartAddOnItemBean3 != null ? smartAddOnItemBean3.productId : null);
            }
            bundle.putString("pinPids", sb2.toString());
            Nav.d(this$0.itemView.getContext()).C(bundle).z(smartAddOnItemBean != null ? smartAddOnItemBean.productClickUrl : null);
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("postion", String.valueOf(i12));
                linkedHashMap.put("itemid", smartAddOnItemBean != null ? smartAddOnItemBean.productId : null);
                linkedHashMap.put("skuid", (smartAddOnItemBean == null || (priceBean2 = smartAddOnItemBean.prices) == null) ? null : priceBean2.skuId);
                linkedHashMap.put(FirebaseAnalytics.Param.PRICE, (smartAddOnItemBean == null || (priceBean = smartAddOnItemBean.prices) == null || (jSONObject = priceBean.salePrice) == null) ? null : jSONObject.getString("formattedPrice"));
                jl0.a aVar = this$0.f28730d;
                linkedHashMap.put("query-from", aVar != null ? aVar.j1() : null);
                ol0.c.d(this$1.s().b(), "Cart_Choice_addon_item", linkedHashMap, null, null, 24);
                Result.m197constructorimpl(l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(g.a(th2));
            }
        }

        public static void a0(NNGroupItemVO.ItemActionList itemActionList, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "276966826")) {
                iSurgeon.surgeon$dispatch("276966826", new Object[]{itemActionList, view});
                return;
            }
            String itemUrl = itemActionList.getItemUrl();
            if (itemUrl != null) {
                androidx.recyclerview.widget.a.c(view, itemUrl);
            }
        }

        public final void b0(JSONArray jSONArray, final PromotionText promotionText, final String str, View view) {
            char c12;
            char c13;
            String status;
            List<CountDownTimer> listG1;
            Long endTimeMix;
            IDMComponent iDMComponentF1;
            IDMComponent iDMComponentF2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "535806828")) {
                iSurgeon.surgeon$dispatch("535806828", new Object[]{this, jSONArray, promotionText, str, view});
                return;
            }
            AddonNewProgressBar addonNewProgressBar = (AddonNewProgressBar) view.findViewById(2131365201);
            RemoteImageView remoteImageView = (RemoteImageView) view.findViewById(2131364249);
            TextView tv2 = (TextView) view.findViewById(2131367449);
            TextView textView = (TextView) view.findViewById(2131367769);
            CartCircularProgressBar cartCircularProgressBar = (CartCircularProgressBar) view.findViewById(2131363003);
            view.findViewById(2131364501).setPadding(0, 0, 0, 0);
            if (jSONArray == null || jSONArray.isEmpty()) {
                c12 = 2;
                c13 = 1;
                addonNewProgressBar.setVisibility(8);
            } else {
                addonNewProgressBar.setVisibility(0);
                c12 = 2;
                StringBuilder sb2 = new StringBuilder();
                c13 = 1;
                jl0.a aVar = this.f28730d;
                sb2.append((aVar == null || (iDMComponentF2 = aVar.f1()) == null) ? null : iDMComponentF2.getType());
                sb2.append('_');
                jl0.a aVar2 = this.f28730d;
                final String strB = a0.b(sb2, (aVar2 == null || (iDMComponentF1 = aVar2.f1()) == null) ? null : iDMComponentF1.getId(), "_progress");
                final String strA = AddonNewProgressBar.INSTANCE.a(jSONArray);
                addonNewProgressBar.updateData(jSONArray, com.aliexpress.module.cart.engine.l.f29357a.b(strB, strA) && !addonNewProgressBar.isAnimating(), new kv1.a<l>() { // from class: com.aliexpress.module.cart.anc.biz.components.uni_group_promotion.UniGroupPromotionVH$VH$bindItemView$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kv1.a
                    public /* bridge */ /* synthetic */ l invoke() {
                        invoke2();
                        return l.f58020a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-366873670")) {
                            iSurgeon2.surgeon$dispatch("-366873670", new Object[]{this});
                        } else {
                            com.aliexpress.module.cart.engine.l.f29357a.c(strB, strA);
                        }
                    }
                });
            }
            if (promotionText.getProgressRing() != null) {
                remoteImageView.setVisibility(8);
                cartCircularProgressBar.setVisibility(0);
                ProgressRing progressRing = promotionText.getProgressRing();
                if (progressRing != null) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-150680463")) {
                        Object[] objArr = new Object[3];
                        objArr[0] = this;
                        objArr[c13] = cartCircularProgressBar;
                        objArr[c12] = progressRing;
                        iSurgeon2.surgeon$dispatch("-150680463", objArr);
                    } else {
                        cartCircularProgressBar.bindProgressRing(progressRing);
                    }
                }
            } else if (TextUtils.isEmpty(promotionText.getIcon())) {
                remoteImageView.setVisibility(4);
                cartCircularProgressBar.setVisibility(8);
            } else {
                remoteImageView.setVisibility(4);
                cartCircularProgressBar.setVisibility(8);
            }
            TextView textView2 = (TextView) view.findViewById(2131366990);
            String addText = promotionText.getAddText();
            if (addText == null || addText.length() == 0) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(promotionText.getAddText());
            }
            TextView textView3 = (TextView) view.findViewById(2131367061);
            RecommendAction recommendAction = promotionText.getRecommendAction();
            String actionUrl = recommendAction != null ? recommendAction.getActionUrl() : null;
            if (actionUrl == null || actionUrl.length() == 0) {
                textView3.setVisibility(8);
            } else {
                textView3.setVisibility(0);
                if (com.aliexpress.service.utils.a.p(this.itemView.getContext())) {
                    textView3.setRotation(180.0f);
                } else {
                    textView3.setRotation(0.0f);
                }
                final UniGroupPromotionVH uniGroupPromotionVH = UniGroupPromotionVH.this;
                view.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.module.cart.anc.biz.components.uni_group_promotion.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        UniGroupPromotionVH.VH.Y(uniGroupPromotionVH, promotionText, str, view2);
                    }
                });
            }
            String text = promotionText.getText();
            if (text != null) {
                i.e(tv2, "tv");
                CountDownBean countDown = promotionText.getCountDown();
                if (countDown == null || (status = countDown.getStatus()) == null) {
                    status = "";
                }
                CountDownBean countDown2 = promotionText.getCountDown();
                long jLongValue = (countDown2 == null || (endTimeMix = countDown2.getEndTimeMix()) == null) ? 0L : endTimeMix.longValue();
                CountDownBean countDown3 = promotionText.getCountDown();
                String noticeText = countDown3 != null ? countDown3.getNoticeText() : null;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1942801197")) {
                    Long lValueOf = Long.valueOf(jLongValue);
                    Object[] objArr2 = new Object[6];
                    objArr2[0] = this;
                    objArr2[c13] = tv2;
                    objArr2[c12] = status;
                    objArr2[3] = text;
                    objArr2[4] = lValueOf;
                    objArr2[5] = noticeText;
                    iSurgeon3.surgeon$dispatch("1942801197", objArr2);
                } else if (ProtocolConst.KEY_HIDDEN.equals(status) || jLongValue <= 0 || noticeText == null || noticeText.length() == 0) {
                    tv2.setText(com.aliexpress.htmlspannable.a.a(tv2, text));
                } else {
                    String str2 = noticeText;
                    long j12 = jLongValue;
                    tv2.setText(o.f64910a.d(j12, text, str2, tv2));
                    d dVar = new d(tv2, j12, text, str2, j12 - pm0.b.c());
                    dVar.start();
                    jl0.a aVar3 = this.f28730d;
                    if (aVar3 != null && (listG1 = aVar3.g1()) != null) {
                        listG1.add(dVar);
                    }
                }
            }
            if (TextUtils.isEmpty(promotionText.getSubText())) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(Html.fromHtml(promotionText.getSubText()));
            }
        }

        /* JADX WARN: Code duplicated, block: B:31:0x006b  */
        /* JADX WARN: Code duplicated, block: B:36:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:39:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:40:0x00cd A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:45:0x00f3 A[Catch: all -> 0x00f8, TryCatch #0 {all -> 0x00f8, blocks: (B:43:0x00e5, B:45:0x00f3, B:50:0x00fd, B:52:0x0109, B:53:0x0121), top: B:74:0x00e5 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x00fa  */
        /* JADX WARN: Code duplicated, block: B:50:0x00fd A[Catch: all -> 0x00f8, TryCatch #0 {all -> 0x00f8, blocks: (B:43:0x00e5, B:45:0x00f3, B:50:0x00fd, B:52:0x0109, B:53:0x0121), top: B:74:0x00e5 }] */
        /* JADX WARN: Code duplicated, block: B:52:0x0109 A[Catch: all -> 0x00f8, LOOP:0: B:51:0x0107->B:52:0x0109, LOOP_END, TryCatch #0 {all -> 0x00f8, blocks: (B:43:0x00e5, B:45:0x00f3, B:50:0x00fd, B:52:0x0109, B:53:0x0121), top: B:74:0x00e5 }] */
        /* JADX WARN: Code duplicated, block: B:59:0x0138  */
        /* JADX WARN: Code duplicated, block: B:61:0x0140  */
        /* JADX WARN: Code duplicated, block: B:63:0x0184  */
        /* JADX WARN: Code duplicated, block: B:69:0x01e4  */
        /* JADX WARN: Code duplicated, block: B:78:0x01d6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:80:0x018a A[SYNTHETIC] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void c0() {
            View view;
            GroupPromotionData groupPromotionDataH1;
            NNGroupItemVO nnGroupItemVO;
            LinearLayout linearLayout;
            jl0.a aVar;
            NNGroupItemVO nnGroupItemVO2;
            ISurgeon iSurgeon;
            ArrayList arrayList;
            int i12;
            RemoteImageView remoteImageView;
            int i13;
            List<NNGroupItemVO.ItemActionList> itemActionList;
            int size;
            int size2;
            int i14;
            GroupPromotionData groupPromotionDataH2;
            GroupPromotionData groupPromotionDataH3;
            NNGroupItemVO nnGroupItemVO3;
            List<NNGroupItemVO.ItemActionList> itemActionList2;
            View view2;
            int i15 = 0;
            int i16 = 1;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1097095118")) {
                iSurgeon2.surgeon$dispatch("-1097095118", new Object[]{this});
                return;
            }
            f0();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1681278828")) {
                view2 = (ViewGroup) iSurgeon3.surgeon$dispatch("-1681278828", new Object[]{this});
            } else {
                jl0.a aVar2 = this.f28730d;
                if (aVar2 == null || (groupPromotionDataH3 = aVar2.h1()) == null || (nnGroupItemVO3 = groupPromotionDataH3.getNnGroupItemVO()) == null || (itemActionList2 = nnGroupItemVO3.getItemActionList()) == null || itemActionList2.isEmpty()) {
                    jl0.a aVar3 = this.f28730d;
                    if (TextUtils.isEmpty((aVar3 == null || (groupPromotionDataH1 = aVar3.h1()) == null || (nnGroupItemVO = groupPromotionDataH1.getNnGroupItemVO()) == null) ? null : nnGroupItemVO.getBlankImgUrl())) {
                        view = null;
                    } else {
                        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this.itemView.getContext());
                        horizontalScrollView.setId(2131363817);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                        layoutParams.topMargin = com.aliexpress.service.utils.a.a(this.itemView.getContext(), 8.0f);
                        horizontalScrollView.setLayoutParams(layoutParams);
                        horizontalScrollView.setHorizontalScrollBarEnabled(false);
                        linearLayout = new LinearLayout(this.itemView.getContext());
                        linearLayout.setOrientation(0);
                        aVar = this.f28730d;
                        if (aVar != null || (groupPromotionDataH2 = aVar.h1()) == null) {
                            nnGroupItemVO2 = null;
                        } else {
                            nnGroupItemVO2 = groupPromotionDataH2.getNnGroupItemVO();
                        }
                        iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-1372129389")) {
                            iSurgeon.surgeon$dispatch("-1372129389", new Object[]{this, nnGroupItemVO2, linearLayout});
                        } else if (nnGroupItemVO2 != null) {
                            arrayList = new ArrayList();
                            List<NNGroupItemVO.ItemActionList> itemActionList3 = nnGroupItemVO2.getItemActionList();
                            i.e(itemActionList3, "nnGroupItemVO.itemActionList");
                            arrayList.addAll(itemActionList3);
                            try {
                                i13 = Integer.parseInt(nnGroupItemVO2.getThresholdCount());
                                itemActionList = nnGroupItemVO2.getItemActionList();
                                if (itemActionList != null) {
                                    size = itemActionList.size();
                                } else {
                                    size = 0;
                                }
                                if (i13 > size) {
                                    size2 = i13 - nnGroupItemVO2.getItemActionList().size();
                                    for (i14 = 0; i14 < size2; i14++) {
                                        NNGroupItemVO.ItemActionList itemActionList4 = new NNGroupItemVO.ItemActionList();
                                        itemActionList4.setItemUrl(nnGroupItemVO2.getBlankActionUrl());
                                        itemActionList4.setImgUrl(nnGroupItemVO2.getBlankImgUrl());
                                        arrayList.add(itemActionList4);
                                    }
                                }
                                Result.m197constructorimpl(l.f58020a);
                            } catch (Throwable th2) {
                                Result.m197constructorimpl(g.a(th2));
                            }
                            for (Object obj : arrayList) {
                                i12 = i15 + 1;
                                if (i15 >= 0) {
                                    r.l();
                                    throw null;
                                }
                                NNGroupItemVO.ItemActionList itemActionList5 = (NNGroupItemVO.ItemActionList) obj;
                                remoteImageView = new RemoteImageView(this.itemView.getContext());
                                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(com.aliexpress.service.utils.a.a(this.itemView.getContext(), 40.0f), com.aliexpress.service.utils.a.a(this.itemView.getContext(), 40.0f));
                                layoutParams2.setMarginEnd(com.aliexpress.service.utils.a.a(this.itemView.getContext(), 6.0f));
                                remoteImageView.setLayoutParams(layoutParams2);
                                if (i15 < nnGroupItemVO2.getItemActionList().size()) {
                                    remoteImageView.setBackgroundResource(2131231289);
                                }
                                remoteImageView.setPadding(com.aliexpress.service.utils.a.a(this.itemView.getContext(), 1.0f), com.aliexpress.service.utils.a.a(this.itemView.getContext(), 1.0f), com.aliexpress.service.utils.a.a(this.itemView.getContext(), 1.0f), com.aliexpress.service.utils.a.a(this.itemView.getContext(), 1.0f));
                                remoteImageView.setPainterImageShapeType(PainterShapeType.ROUND_CORNER);
                                remoteImageView.cornerRadius(16);
                                remoteImageView.load(itemActionList5.getImgUrl());
                                remoteImageView.setOnClickListener(new com.alibaba.global.verifysdk.sms.a(itemActionList5, i16));
                                linearLayout.addView(remoteImageView);
                                i15 = i12;
                            }
                            if (!TextUtils.isEmpty(nnGroupItemVO2.getTip())) {
                                TextView textView = new TextView(this.itemView.getContext());
                                textView.setMaxWidth(com.aliexpress.service.utils.a.a(this.itemView.getContext(), 120.0f));
                                textView.setTextColor(Color.parseColor("#FF5500"));
                                textView.setTextSize(12.0f);
                                textView.setText(nnGroupItemVO2.getTip());
                                textView.setMaxLines(2);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                linearLayout.addView(textView);
                                linearLayout.setGravity(80);
                            }
                        }
                        horizontalScrollView.addView(linearLayout);
                        view = horizontalScrollView;
                    }
                } else {
                    HorizontalScrollView horizontalScrollView2 = new HorizontalScrollView(this.itemView.getContext());
                    horizontalScrollView2.setId(2131363817);
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams3.topMargin = com.aliexpress.service.utils.a.a(this.itemView.getContext(), 8.0f);
                    horizontalScrollView2.setLayoutParams(layoutParams3);
                    horizontalScrollView2.setHorizontalScrollBarEnabled(false);
                    linearLayout = new LinearLayout(this.itemView.getContext());
                    linearLayout.setOrientation(0);
                    aVar = this.f28730d;
                    if (aVar != null) {
                        nnGroupItemVO2 = null;
                    } else {
                        nnGroupItemVO2 = null;
                    }
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1372129389")) {
                        iSurgeon.surgeon$dispatch("-1372129389", new Object[]{this, nnGroupItemVO2, linearLayout});
                    } else if (nnGroupItemVO2 != null) {
                        arrayList = new ArrayList();
                        List<NNGroupItemVO.ItemActionList> itemActionList6 = nnGroupItemVO2.getItemActionList();
                        i.e(itemActionList6, "nnGroupItemVO.itemActionList");
                        arrayList.addAll(itemActionList6);
                        i13 = Integer.parseInt(nnGroupItemVO2.getThresholdCount());
                        itemActionList = nnGroupItemVO2.getItemActionList();
                        if (itemActionList != null) {
                            size = itemActionList.size();
                        } else {
                            size = 0;
                        }
                        if (i13 > size) {
                            size2 = i13 - nnGroupItemVO2.getItemActionList().size();
                            while (i14 < size2) {
                                NNGroupItemVO.ItemActionList itemActionList7 = new NNGroupItemVO.ItemActionList();
                                itemActionList7.setItemUrl(nnGroupItemVO2.getBlankActionUrl());
                                itemActionList7.setImgUrl(nnGroupItemVO2.getBlankImgUrl());
                                arrayList.add(itemActionList7);
                            }
                        }
                        Result.m197constructorimpl(l.f58020a);
                        while (r7.hasNext()) {
                            i12 = i15 + 1;
                            if (i15 >= 0) {
                                r.l();
                                throw null;
                            }
                            NNGroupItemVO.ItemActionList itemActionList8 = (NNGroupItemVO.ItemActionList) obj;
                            remoteImageView = new RemoteImageView(this.itemView.getContext());
                            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(com.aliexpress.service.utils.a.a(this.itemView.getContext(), 40.0f), com.aliexpress.service.utils.a.a(this.itemView.getContext(), 40.0f));
                            layoutParams4.setMarginEnd(com.aliexpress.service.utils.a.a(this.itemView.getContext(), 6.0f));
                            remoteImageView.setLayoutParams(layoutParams4);
                            if (i15 < nnGroupItemVO2.getItemActionList().size()) {
                                remoteImageView.setBackgroundResource(2131231289);
                            }
                            remoteImageView.setPadding(com.aliexpress.service.utils.a.a(this.itemView.getContext(), 1.0f), com.aliexpress.service.utils.a.a(this.itemView.getContext(), 1.0f), com.aliexpress.service.utils.a.a(this.itemView.getContext(), 1.0f), com.aliexpress.service.utils.a.a(this.itemView.getContext(), 1.0f));
                            remoteImageView.setPainterImageShapeType(PainterShapeType.ROUND_CORNER);
                            remoteImageView.cornerRadius(16);
                            remoteImageView.load(itemActionList8.getImgUrl());
                            remoteImageView.setOnClickListener(new com.alibaba.global.verifysdk.sms.a(itemActionList8, i16));
                            linearLayout.addView(remoteImageView);
                            i15 = i12;
                        }
                        if (!TextUtils.isEmpty(nnGroupItemVO2.getTip())) {
                            TextView textView2 = new TextView(this.itemView.getContext());
                            textView2.setMaxWidth(com.aliexpress.service.utils.a.a(this.itemView.getContext(), 120.0f));
                            textView2.setTextColor(Color.parseColor("#FF5500"));
                            textView2.setTextSize(12.0f);
                            textView2.setText(nnGroupItemVO2.getTip());
                            textView2.setMaxLines(2);
                            textView2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout.addView(textView2);
                            linearLayout.setGravity(80);
                        }
                    }
                    horizontalScrollView2.addView(linearLayout);
                    view = horizontalScrollView2;
                }
            }
            if (view == null) {
                view = view2;
                return;
            } else {
                view = view2;
                this.f28733g.addView(view);
            }
        }

        public final ViewGroup d0(List<SmartAddOnItemBean> list) {
            SmartAddOnItemBean.PriceBean priceBean;
            JSONObject jSONObject;
            SmartAddOnItemBean.ImageBean imageBean;
            final List<SmartAddOnItemBean> list2 = list;
            boolean z12 = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1097173640")) {
                return (ViewGroup) iSurgeon.surgeon$dispatch("-1097173640", new Object[]{this, list2});
            }
            HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this.itemView.getContext());
            horizontalScrollView.setId(2131363817);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = com.aliexpress.service.utils.a.a(this.itemView.getContext(), 8.0f);
            horizontalScrollView.setLayoutParams(layoutParams);
            horizontalScrollView.setHorizontalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(this.itemView.getContext());
            linearLayout.setOrientation(0);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-919800208")) {
                iSurgeon2.surgeon$dispatch("-919800208", new Object[]{this, list2, linearLayout});
            } else {
                List<SmartAddOnItemBean> listSubList = list2.subList(0, Math.min(list2.size(), 10));
                final int i12 = 0;
                for (Object obj : listSubList) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        r.l();
                        throw null;
                    }
                    final SmartAddOnItemBean smartAddOnItemBean = (SmartAddOnItemBean) obj;
                    View viewInflate = LayoutInflater.from(this.itemView.getContext()).inflate(2131560821, (ViewGroup) null, z12);
                    RemoteImageView remoteImageView = (RemoteImageView) viewInflate.findViewById(2131365876);
                    remoteImageView.setPainterImageShapeType(PainterShapeType.ROUND_CORNER);
                    remoteImageView.load((smartAddOnItemBean == null || (imageBean = smartAddOnItemBean.image) == null) ? null : imageBean.imgUrl);
                    try {
                        TextView textView = (TextView) viewInflate.findViewById(2131367744);
                        textView.setText((smartAddOnItemBean == null || (priceBean = smartAddOnItemBean.prices) == null || (jSONObject = priceBean.salePrice) == null) ? null : jSONObject.getString("formattedPrice"));
                        TextViewCompat.b(textView, 8, 12, 1);
                        Result.m197constructorimpl(l.f58020a);
                    } catch (Throwable th2) {
                        Result.m197constructorimpl(g.a(th2));
                    }
                    final UniGroupPromotionVH uniGroupPromotionVH = UniGroupPromotionVH.this;
                    viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.module.cart.anc.biz.components.uni_group_promotion.a
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            UniGroupPromotionVH.VH.Z(smartAddOnItemBean, i12, list2, this, uniGroupPromotionVH, view);
                        }
                    });
                    ((TextView) viewInflate.findViewById(2131367720)).setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.module.cart.anc.biz.components.uni_group_promotion.b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            UniGroupPromotionVH.VH.X(this.f28740a, smartAddOnItemBean, i12, uniGroupPromotionVH, view);
                        }
                    });
                    linearLayout.addView(viewInflate);
                    ViewGroup.LayoutParams layoutParams2 = viewInflate.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.width = com.aliexpress.service.utils.a.a(this.itemView.getContext(), 144.0f);
                        marginLayoutParams.height = com.aliexpress.service.utils.a.a(this.itemView.getContext(), 48.0f);
                        if (i12 != listSubList.size() - 1) {
                            marginLayoutParams.leftMargin = com.aliexpress.service.utils.a.a(this.itemView.getContext(), 8.0f);
                        } else {
                            marginLayoutParams.leftMargin = com.aliexpress.service.utils.a.a(this.itemView.getContext(), 8.0f);
                            marginLayoutParams.rightMargin = com.aliexpress.service.utils.a.a(this.itemView.getContext(), 8.0f);
                        }
                    }
                    list2 = list;
                    i12 = i13;
                    z12 = false;
                }
            }
            horizontalScrollView.addView(linearLayout);
            return horizontalScrollView;
        }

        /* JADX WARN: Type inference failed for: r0v13, types: [com.aliexpress.module.cart.anc.biz.components.uni_group_promotion.UniGroupPromotionVH$VH$bindInStickyHeader$1] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.aliexpress.module.cart.anc.engine.component.ANCCartBaseComponent.CartBaseViewHolder, com.aliexpress.anc.core.container.vh.ANCHolder
        /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable final jl0.a aVar) {
            GroupPromotionData groupPromotionDataH1;
            View view;
            l lVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2005192065")) {
                iSurgeon.surgeon$dispatch("-2005192065", new Object[]{this, aVar});
                return;
            }
            this.f28730d = aVar;
            if (aVar == 0 || (groupPromotionDataH1 = aVar.h1()) == null) {
                return;
            }
            String backgroundColor = groupPromotionDataH1.getBackgroundColor();
            if (backgroundColor != null && backgroundColor.length() != 0) {
                try {
                    Drawable background = this.f28731e.getBackground();
                    GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
                    if (gradientDrawable != null) {
                        gradientDrawable.setColor(Color.parseColor(groupPromotionDataH1.getBackgroundColor()));
                        lVar = l.f58020a;
                    } else {
                        lVar = null;
                    }
                    Result.m197constructorimpl(lVar);
                } catch (Throwable th2) {
                    Result.m197constructorimpl(g.a(th2));
                }
            }
            List<PromotionText> promotionTexts = groupPromotionDataH1.getPromotionTexts();
            ArrayList arrayListE = promotionTexts != null ? y.E(promotionTexts) : null;
            ViewFlipper viewFlipper = this.f28732f;
            if (arrayListE == null || arrayListE.size() != viewFlipper.getChildCount()) {
                viewFlipper.removeAllViews();
                if (arrayListE != null) {
                    int i12 = 0;
                    for (Object obj : arrayListE) {
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            r.l();
                            throw null;
                        }
                        PromotionText promotionText = (PromotionText) obj;
                        Context context = this.itemView.getContext();
                        i.e(context, "itemView.context");
                        GroupPromotionData groupPromotionDataH2 = aVar.h1();
                        String ceilingTag = groupPromotionDataH2 != null ? groupPromotionDataH2.getCeilingTag() : null;
                        JSONArray progressAtmosList = groupPromotionDataH1.getProgressAtmosList();
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "645842401")) {
                            view = (View) iSurgeon2.surgeon$dispatch("645842401", new Object[]{this, context, promotionText, ceilingTag, progressAtmosList});
                        } else {
                            view = LayoutInflater.from(context).inflate(2131560259, (ViewGroup) null, false);
                            i.e(view, "view");
                            b0(progressAtmosList, promotionText, ceilingTag, view);
                        }
                        viewFlipper.addView(view);
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        i.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
                        i12 = i13;
                    }
                }
            } else {
                int i14 = 0;
                for (Object obj2 : arrayListE) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        r.l();
                        throw null;
                    }
                    PromotionText promotionText2 = (PromotionText) obj2;
                    View view2 = viewFlipper.getChildAt(i14);
                    JSONArray progressAtmosList2 = groupPromotionDataH1.getProgressAtmosList();
                    GroupPromotionData groupPromotionDataH3 = aVar.h1();
                    String ceilingTag2 = groupPromotionDataH3 != null ? groupPromotionDataH3.getCeilingTag() : null;
                    i.e(view2, "view");
                    b0(progressAtmosList2, promotionText2, ceilingTag2, view2);
                    i14 = i15;
                }
            }
            if (viewFlipper.getChildCount() > 1) {
                viewFlipper.setFlipInterval(3000);
                viewFlipper.startFlipping();
            } else {
                viewFlipper.stopFlipping();
            }
            LinearLayout linearLayout = this.f28733g;
            linearLayout.removeAllViews();
            GroupPromotionData groupPromotionDataH4 = aVar.h1();
            if ((groupPromotionDataH4 != null ? groupPromotionDataH4.getNnGroupItemVO() : null) != null) {
                try {
                    c0();
                    ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
                    ConstraintLayout.LayoutParams layoutParams3 = layoutParams2 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams2 : null;
                    if (layoutParams3 != null) {
                        layoutParams3.setMarginStart(com.aliexpress.service.utils.a.a(this.itemView.getContext(), 28.0f));
                        linearLayout.setLayoutParams(layoutParams3);
                    }
                    Result.m197constructorimpl(l.f58020a);
                    return;
                } catch (Throwable th3) {
                    Result.m197constructorimpl(g.a(th3));
                    return;
                }
            }
            if (this.f28729c) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-2094186373")) {
                    iSurgeon3.surgeon$dispatch("-2094186373", new Object[]{this, aVar});
                    return;
                }
                j jVar = j.f74571a;
                if (jVar.d().get(aVar.i1()) != null) {
                    List<SmartAddOnItemBean> list = jVar.d().get(aVar.i1());
                    i.c(list);
                    linearLayout.addView(d0(list));
                } else {
                    jVar.h("");
                }
                GroupPromotionData groupPromotionDataH5 = aVar.h1();
                if (groupPromotionDataH5 != null ? i.a(groupPromotionDataH5.getShowRecommend(), Boolean.TRUE) : false) {
                    aVar.m1(aVar, new kv1.l<List<SmartAddOnItemBean>, l>() { // from class: com.aliexpress.module.cart.anc.biz.components.uni_group_promotion.UniGroupPromotionVH$VH$bindInStickyHeader$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kv1.l
                        public /* bridge */ /* synthetic */ l invoke(List<SmartAddOnItemBean> list2) {
                            invoke2(list2);
                            return l.f58020a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull List<SmartAddOnItemBean> it) {
                            RecommendProductParamDTO recommendProductParamDTO;
                            List<String> productSkuIds;
                            SmartAddOnItemBean.PriceBean priceBean;
                            ISurgeon iSurgeon4 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon4, "977909256")) {
                                iSurgeon4.surgeon$dispatch("977909256", new Object[]{this, it});
                                return;
                            }
                            i.f(it, "it");
                            jl0.a aVar2 = aVar;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj3 : it) {
                                SmartAddOnItemBean smartAddOnItemBean = (SmartAddOnItemBean) obj3;
                                GroupPromotionData groupPromotionDataH6 = aVar2.h1();
                                if (groupPromotionDataH6 != null && (recommendProductParamDTO = groupPromotionDataH6.getRecommendProductParamDTO()) != null && (productSkuIds = recommendProductParamDTO.getProductSkuIds()) != null) {
                                    if (!productSkuIds.contains((smartAddOnItemBean == null || (priceBean = smartAddOnItemBean.prices) == null) ? null : priceBean.skuId)) {
                                    }
                                }
                                arrayList.add(obj3);
                            }
                            ArrayList arrayListJ0 = y.j0(arrayList);
                            if (arrayListJ0.size() < 3) {
                                UniGroupPromotionVH.VH vh2 = this.this$0;
                                int i16 = UniGroupPromotionVH.VH.f28728i;
                                vh2.f0();
                                return;
                            }
                            Map<Object, List<SmartAddOnItemBean>> mapD = j.f74571a.d();
                            String strI1 = aVar.i1();
                            i.e(strI1, "viewModel.key");
                            mapD.put(strI1, arrayListJ0);
                            UniGroupPromotionVH.VH vh3 = this.this$0;
                            int i17 = UniGroupPromotionVH.VH.f28728i;
                            vh3.f0();
                            UniGroupPromotionVH.VH vh4 = this.this$0;
                            vh4.f28733g.addView(vh4.d0(arrayListJ0));
                        }
                    });
                    return;
                }
                jVar.h("");
                f0();
                Map<Object, List<SmartAddOnItemBean>> mapD = jVar.d();
                String strI1 = aVar.i1();
                i.e(strI1, "viewModel.key");
                mapD.put(strI1, null);
            }
        }

        public final void f0() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-432644820")) {
                iSurgeon.surgeon$dispatch("-432644820", new Object[]{this});
            } else {
                this.f28733g.removeAllViews();
            }
        }

        @Override // com.aliexpress.anc.adapter.multitype.BaseViewHolder, com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
        public final void onVisibleChanged(boolean z12) {
            GroupPromotionData groupPromotionDataH1;
            GroupPromotionData groupPromotionDataH2;
            GroupPromotionData groupPromotionDataH3;
            boolean z13 = true;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "560228997")) {
                iSurgeon.surgeon$dispatch("560228997", new Object[]{this, Boolean.valueOf(z12)});
                return;
            }
            super.onVisibleChanged(z12);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-761115669")) {
                iSurgeon2.surgeon$dispatch("-761115669", new Object[]{this, Boolean.valueOf(z12)});
                return;
            }
            UniGroupPromotionVH uniGroupPromotionVH = UniGroupPromotionVH.this;
            try {
                HashMap map = new HashMap();
                String str = (String) uniGroupPromotionVH.s().c().get("filter_type");
                if (str == null) {
                    str = "";
                }
                jl0.a aVar = this.f28730d;
                map.put("group_type", (aVar == null || (groupPromotionDataH3 = aVar.h1()) == null) ? null : groupPromotionDataH3.getCeilingTag());
                jl0.a aVar2 = this.f28730d;
                if (((aVar2 == null || (groupPromotionDataH2 = aVar2.h1()) == null) ? null : groupPromotionDataH2.getNnGroupItemVO()) == null) {
                    z13 = false;
                }
                map.put("isNNGroup", String.valueOf(z13));
                StringBuilder sb2 = new StringBuilder("app_cart_group_promotion_component");
                jl0.a aVar3 = this.f28730d;
                sb2.append((aVar3 == null || (groupPromotionDataH1 = aVar3.h1()) == null) ? null : groupPromotionDataH1.getCeilingTag());
                sb2.append(str);
                uniGroupPromotionVH.s().e(sb2.toString(), "Show_group_atmosphere", null, map);
                Result.m197constructorimpl(l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(g.a(th2));
            }
        }
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "77970321")) {
            return (ANCCartBaseComponent.CartBaseViewHolder) iSurgeon.surgeon$dispatch("77970321", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131560261, viewGroup, viewGroup, "parent", false);
        viewB.setTag(ViewToken.APM_VIEW_TOKEN, ViewToken.APM_VIEW_VALID);
        return new VH(viewB);
    }
}
