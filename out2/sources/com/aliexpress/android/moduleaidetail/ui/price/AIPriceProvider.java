package com.aliexpress.android.moduleaidetail.ui.price;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c60.c;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.android.moduleaidetail.viewmodel.sku.SkuStateManager;
import com.aliexpress.android.moduleaisku.util.z;
import e50.e;
import e60.b;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.s;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import st.a;
import vh0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AIPriceProvider extends a<m60.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIProductDetailViewModel a;

    @NotNull
    public final x0 b;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/price/AIPriceProvider$AIPriceHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Lm60/a;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AIPriceHolder extends AIDetailBaseHolder<m60.a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final FrameLayout e;

        @Nullable
        public final View f;

        @NotNull
        public final AIProductDetailViewModel g;

        @NotNull
        public final b h;
        public boolean i;

        @Nullable
        public String j;

        @Nullable
        public String k;

        @Nullable
        public m60.a l;
        public boolean m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AIPriceHolder(@NotNull View view, @NotNull FrameLayout frameLayout, @Nullable View view2, @NotNull x0 x0Var, @NotNull AIProductDetailViewModel aIProductDetailViewModel) {
            super(view, null);
            i.f(x0Var, "engineRouter");
            i.f(aIProductDetailViewModel, "detailViewModel");
            this.e = frameLayout;
            this.f = view2;
            this.g = aIProductDetailViewModel;
            this.h = new b(x0Var);
            this.i = true;
            this.m = true;
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void U(dt.a aVar) {
            m60.a aVar2 = (m60.a) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1396303918")) {
                iSurgeon.surgeon$dispatch("1396303918", new Object[]{this, aVar2});
            }
        }

        /* JADX WARN: Code duplicated, block: B:170:0x02b1  */
        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            String string;
            Object obj;
            boolean zBooleanValue;
            String string2;
            Object obj2;
            IGalaxyComponent component;
            String tag;
            boolean zBooleanValue2;
            int iIntValue;
            String string3;
            String string4;
            String strF;
            String string5;
            m60.a aVar2 = (m60.a) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2039811677")) {
                iSurgeon.surgeon$dispatch("-2039811677", new Object[]{this, aVar2});
                return;
            }
            if (aVar2 == null) {
                return;
            }
            this.l = aVar2;
            JSONObject fields = aVar2.getComponent().getFields();
            boolean zA = i.a(fields != null ? fields.getString("localFake") : null, "true");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-20297294")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-20297294", new Object[]{this, fields, Boolean.valueOf(zA)})).booleanValue();
            } else {
                if (fields != null) {
                    try {
                        string = fields.getString("fake_priceString");
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(g.a(th));
                    }
                } else {
                    string = null;
                }
                obj = Result.constructor-impl(Uri.decode(string));
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                String str = (String) obj;
                ISurgeon iSurgeon3 = $surgeonFlag;
                boolean zSupport = InstrumentAPI.support(iSurgeon3, "-608390109");
                FrameLayout frameLayout = this.e;
                View view = this.f;
                if (zSupport) {
                    iSurgeon3.surgeon$dispatch("-608390109", new Object[]{this});
                } else {
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    if (view != null) {
                        view.setBackgroundResource(0);
                    }
                    frameLayout.setVisibility(0);
                    View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131364597);
                    if (viewFindViewById != null) {
                        viewFindViewById.setVisibility(8);
                    }
                    RemoteImageView remoteImageViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131366451);
                    if (remoteImageViewFindViewById != null) {
                        remoteImageViewFindViewById.setVisibility(8);
                    }
                    TextView textView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131363355);
                    ViewGroup.LayoutParams layoutParams = textView != null ? textView.getLayoutParams() : null;
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.setMarginStart(0);
                    }
                }
                if (z.a.U0() && str != null && view != null) {
                    view.setVisibility(0);
                    frameLayout.setVisibility(8);
                    TextView textView2 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131363355);
                    m60.a aVar3 = this.l;
                    boolean z = (aVar3 == null || (component = aVar3.getComponent()) == null || (tag = component.getTag()) == null || !w.u(tag, "galaxy_price_banner_kr_v2", false)) ? false : true;
                    if (textView2 != null) {
                        textView2.setTextSize(1, z ? 22.0f : 31.0f);
                    }
                    if (textView2 != null) {
                        textView2.setTypeface(Typeface.DEFAULT_BOLD);
                    }
                    if (textView2 != null) {
                        textView2.setText(str);
                    }
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "2042644954")) {
                        iSurgeon4.surgeon$dispatch("2042644954", new Object[]{this, fields, Boolean.valueOf(z)});
                    } else {
                        JSONObject jSONObject = fields != null ? fields.getJSONObject("bannerInfo") : null;
                        if (jSONObject != null && (string2 = jSONObject.getString("bgUrl")) != null) {
                            View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131364597);
                            if (viewFindViewById2 != null) {
                                viewFindViewById2.setVisibility(0);
                            }
                            ViewGroup.LayoutParams layoutParams2 = viewFindViewById2 != null ? viewFindViewById2.getLayoutParams() : null;
                            if (layoutParams2 != null) {
                                layoutParams2.height = X(z ? 30.0f : 36.0f);
                            }
                            RemoteImageView remoteImageViewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131362301);
                            if (remoteImageViewFindViewById2 != null) {
                                remoteImageViewFindViewById2.load(string2);
                            }
                            String string6 = jSONObject.getString("slogan");
                            if (string6 != null) {
                                RemoteImageView remoteImageViewFindViewById3 = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131366451);
                                if (remoteImageViewFindViewById3 != null) {
                                    remoteImageViewFindViewById3.setVisibility(0);
                                }
                                if (remoteImageViewFindViewById3 != null) {
                                    remoteImageViewFindViewById3.load(string6);
                                }
                            }
                        }
                    }
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-1272478262")) {
                        iSurgeon5.surgeon$dispatch("-1272478262", new Object[]{this, fields, textView2, Boolean.valueOf(z)});
                    } else {
                        JSONObject jSONObject2 = fields != null ? fields.getJSONObject("bannerInfo") : null;
                        String string7 = jSONObject2 != null ? jSONObject2.getString("borderLineColor") : null;
                        if (string7 != null) {
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setColor(0);
                            int iX = X(1.0f);
                            try {
                                obj2 = Result.constructor-impl(Integer.valueOf(Color.parseColor(string7)));
                            } catch (Throwable th2) {
                                obj2 = Result.constructor-impl(g.a(th2));
                            }
                            if (Result.isFailure-impl(obj2)) {
                                obj2 = null;
                            }
                            Integer num = (Integer) obj2;
                            gradientDrawable.setStroke(iX, num != null ? num.intValue() : 0);
                            gradientDrawable.setCornerRadius(X(5.0f));
                            view.setBackground(gradientDrawable);
                            ViewGroup.LayoutParams layoutParams3 = textView2 != null ? textView2.getLayoutParams() : null;
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                            if (marginLayoutParams2 != null) {
                                marginLayoutParams2.setMarginStart(X(8.0f));
                            }
                        } else {
                            ViewGroup.LayoutParams layoutParams4 = textView2 != null ? textView2.getLayoutParams() : null;
                            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                            if (marginLayoutParams3 != null) {
                                marginLayoutParams3.setMargins(marginLayoutParams3.leftMargin, z ? X(10.0f) : 0, marginLayoutParams3.rightMargin, 0);
                            }
                        }
                    }
                } else if (!zA) {
                    zBooleanValue = false;
                }
                zBooleanValue = true;
            }
            if (zBooleanValue) {
                return;
            }
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-745081085")) {
                zBooleanValue2 = ((Boolean) iSurgeon6.surgeon$dispatch("-745081085", new Object[]{this, aVar2})).booleanValue();
            } else {
                z zVar = z.a;
                if (zVar.v1() && !i.a(aVar2.T0(), "true")) {
                    String strR = zVar.R();
                    if (strR.length() <= 0 || !w.u(strR, aVar2.getAheName(), false)) {
                        zBooleanValue2 = true;
                    } else {
                        zBooleanValue2 = false;
                    }
                } else {
                    zBooleanValue2 = false;
                }
            }
            if (zBooleanValue2) {
                AIProductDetailViewModel aIProductDetailViewModel = this.g;
                SkuStateManager skuStateManagerX2 = aIProductDetailViewModel.X2();
                Object objD = skuStateManagerX2.m().d();
                Boolean bool = Boolean.TRUE;
                if (i.a(objD, bool)) {
                    String strN = skuStateManagerX2.n();
                    if (strN == null || strN.equals(this.j)) {
                        return;
                    }
                    JSONObject jSONObjectB = skuStateManagerX2.B();
                    JSONObject jSONObject3 = jSONObjectB != null ? jSONObjectB.getJSONObject(strN) : null;
                    if (jSONObject3 != null) {
                        Y(jSONObject3);
                        this.j = strN;
                        this.k = null;
                        return;
                    }
                    return;
                }
                JSONObject jSONObjectU0 = aVar2.U0();
                if (jSONObjectU0 == null) {
                    return;
                }
                RenderDataType renderDataTypeP0 = aVar2.P0();
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "2061062066")) {
                    iSurgeon7.surgeon$dispatch("2061062066", new Object[]{this, jSONObjectU0, renderDataTypeP0});
                    return;
                }
                c cVar = (c) aIProductDetailViewModel.X2().v().d();
                String strF2 = cVar != null ? cVar.f() : null;
                boolean z2 = strF2 != null && strF2.equals(this.j);
                String strD = e60.a.d.d(jSONObjectU0);
                if (e.a.a(strD, this.k, z2)) {
                    return;
                }
                this.j = strF2;
                this.k = strD;
                if (renderDataTypeP0 == RenderDataType.SERVER_CACHE && z.a.A() && aIProductDetailViewModel.a2().c()) {
                    jSONObjectU0.remove("fromCache");
                }
                z zVar2 = z.a;
                if (zVar2.r1() && aIProductDetailViewModel.M1()) {
                    jSONObjectU0.put("collectCoupon", bool);
                }
                ISurgeon iSurgeon8 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon8, "1096534559")) {
                    iSurgeon8.surgeon$dispatch("1096534559", new Object[]{this, jSONObjectU0});
                } else if (zVar2.q1()) {
                    jSONObjectU0.put("firstRenderAnimation", Boolean.valueOf(this.i));
                    if (this.i) {
                        this.i = false;
                    }
                    jSONObjectU0.put("animationComplete", Boolean.valueOf(aIProductDetailViewModel.E2()));
                    Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
                    i.e(context, "itemView.context");
                    ISurgeon iSurgeon9 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon9, "1048070461")) {
                        iIntValue = ((Integer) iSurgeon9.surgeon$dispatch("1048070461", new Object[]{this, context})).intValue();
                    } else {
                        SharedPreferences sharedPreferences = context.getSharedPreferences("pdp_animation_prefs", 0);
                        long j = sharedPreferences.getLong("priceAnimationTimeStamp", 0L);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - j > zVar2.T0()) {
                            sharedPreferences.edit().putInt("priceAnimationCompleteTimes", 0).putLong("priceAnimationTimeStamp", jCurrentTimeMillis).apply();
                            iIntValue = 0;
                        } else {
                            iIntValue = sharedPreferences.getInt("priceAnimationCompleteTimes", 0);
                        }
                    }
                    jSONObjectU0.put("animationCompleteTimes", Integer.valueOf(iIntValue));
                }
                Y(jSONObjectU0);
                ISurgeon iSurgeon10 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon10, "-1448899854")) {
                    iSurgeon10.surgeon$dispatch("-1448899854", new Object[]{this, jSONObjectU0});
                    return;
                }
                try {
                    HashMap map = new HashMap();
                    JSONObject jSONObject4 = jSONObjectU0.getJSONObject("price");
                    if (jSONObject4 != null && (string5 = jSONObject4.getString("sellPriceLocal")) != null) {
                        map.put("discountPriceStr", w.U(d.c.a(string5), "|"));
                    }
                    c cVarU = aIProductDetailViewModel.X2().u();
                    if (cVarU != null && (strF = cVarU.f()) != null) {
                        map.put("skuId", strF);
                    }
                    if (jSONObject4 != null && (string4 = jSONObject4.getString("originPrice")) != null) {
                        map.put("originalPriceStr", string4);
                    }
                    if (jSONObject4 != null && (string3 = jSONObject4.getString("couponPrice")) != null) {
                        map.put("couponPriceString", string3);
                    }
                    map.put("mainDisplayPriceType", map.get("couponPrice") != null ? "cou" : "dis");
                    if (this.m) {
                        this.m = false;
                        HashMap map2 = (HashMap) aIProductDetailViewModel.o2().d();
                        if (map2 == null) {
                            map2 = new HashMap();
                        }
                        map2.putAll(map);
                        aIProductDetailViewModel.o2().m(map2);
                    }
                    Result.constructor-impl(l.a);
                } catch (Throwable th3) {
                    Result.constructor-impl(g.a(th3));
                }
            }
        }

        public final int X(float f) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "359617522") ? ((Integer) iSurgeon.surgeon$dispatch("359617522", new Object[]{this, Float.valueOf(f)})).intValue() : (int) (f * com.alibaba.felin.core.popup.a.c(((RecyclerView.ViewHolder) this).itemView).density);
        }

        public final void Y(JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1014935908")) {
                iSurgeon.surgeon$dispatch("1014935908", new Object[]{this, jSONObject});
                return;
            }
            m60.a aVar = this.l;
            if (aVar == null) {
                return;
            }
            AHETemplateItem aHETemplateItem = new AHETemplateItem();
            aHETemplateItem.name = aVar.getAheName();
            Long lI = s.i(aVar.getAheVersion());
            aHETemplateItem.version = lI != null ? lI.longValue() : 1L;
            aHETemplateItem.templateUrl = aVar.getAheUrl();
            this.h.a(aHETemplateItem, jSONObject, this.e, aVar.getComponent());
        }
    }

    public AIPriceProvider(@NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull x0 x0Var) {
        i.f(aIProductDetailViewModel, "detailViewModel");
        i.f(x0Var, "aheEngineRouter");
        this.a = aIProductDetailViewModel;
        this.b = x0Var;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "71259639")) {
            return (AIPriceHolder) iSurgeon.surgeon$dispatch("71259639", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131560927, viewGroup, viewGroup, "parent", false);
        FrameLayout frameLayout = (FrameLayout) viewB.findViewById(2131365491);
        View viewFindViewById = viewB.findViewById(2131365497);
        i.e(frameLayout, "container");
        return new AIPriceHolder(viewB, frameLayout, viewFindViewById, this.b, this.a);
    }
}
