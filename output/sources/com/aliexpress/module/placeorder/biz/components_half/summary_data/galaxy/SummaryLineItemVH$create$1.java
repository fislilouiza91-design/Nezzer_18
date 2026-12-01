package com.aliexpress.module.placeorder.biz.components_half.summary_data.galaxy;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.p004lifecycle.e0;
import com.alibaba.aliexpress.android.search.widget.j;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.a0;
import com.aliexpress.android.aeaicart.ui.dialog.z;
import com.aliexpress.module.placeorder.biz.components.summary_checkout.data.SummaryItem;
import com.aliexpress.module.placeorder.biz.components_half.summary_data.CouponCodeHalfScreenView;
import com.aliexpress.module.placeorder.biz.components_half.summary_data.SummaryData;
import com.aliexpress.module.placeorder.biz.pojo.CssStyle;
import com.aliexpress.module.placeorder.engine.component.galaxy.POBaseComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yw0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/aliexpress/module/placeorder/biz/components_half/summary_data/galaxy/SummaryLineItemVH$create$1", "Lcom/aliexpress/module/placeorder/engine/component/galaxy/POBaseComponent$POBaseViewHolder;", "Lcom/aliexpress/module/placeorder/biz/components_half/summary_data/galaxy/c;", "biz-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SummaryLineItemVH$create$1 extends POBaseComponent.POBaseViewHolder<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f33695i = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final TextView f33696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final ViewGroup f33697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final TextView f33698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f33699g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b f33700h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SummaryLineItemVH$create$1(View view, ViewGroup viewGroup, b bVar) {
        super(view, null, 6);
        this.f33699g = viewGroup;
        this.f33700h = bVar;
        i.e(view, "view");
        View viewFindViewById = this.itemView.findViewById(2131363894);
        i.e(viewFindViewById, "itemView.findViewById(R.id.ifv_expand_arrow_icon)");
        this.f33696d = (TextView) viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(2131368358);
        i.e(viewFindViewById2, "itemView.findViewById(R.id.view_expand_container)");
        this.f33697e = (ViewGroup) viewFindViewById2;
        View viewFindViewById3 = this.itemView.findViewById(2131367211);
        i.e(viewFindViewById3, "itemView.findViewById(R.id.tv_content)");
        this.f33698f = (TextView) viewFindViewById3;
    }

    public static void W(SummaryLineItemVH$create$1$bindExpand$onClick$1 summaryLineItemVH$create$1$bindExpand$onClick$1, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-244956634")) {
            iSurgeon.surgeon$dispatch("-244956634", new Object[]{summaryLineItemVH$create$1$bindExpand$onClick$1, view});
        } else {
            summaryLineItemVH$create$1$bindExpand$onClick$1.invoke();
        }
    }

    public static void X(SummaryLineItemVH$create$1$bindExpand$onClick$1 summaryLineItemVH$create$1$bindExpand$onClick$1, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "448436071")) {
            iSurgeon.surgeon$dispatch("448436071", new Object[]{summaryLineItemVH$create$1$bindExpand$onClick$1, view});
        } else {
            summaryLineItemVH$create$1$bindExpand$onClick$1.invoke();
        }
    }

    public static void Y(c viewModel, String str, String str2, JSONObject jSONObject, b bVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-154055491")) {
            iSurgeon.surgeon$dispatch("-154055491", new Object[]{viewModel, str, str2, jSONObject, bVar, view});
            return;
        }
        i.f(viewModel, "$viewModel");
        Context context = bVar.f33706c;
        if (context != null) {
            viewModel.j1(str, str2, jSONObject, context);
        } else {
            i.o("mContext");
            throw null;
        }
    }

    public static final void Z(SummaryLineItemVH$create$1 summaryLineItemVH$create$1, c cVar, final CouponCodeHalfScreenView couponCodeHalfScreenView) {
        summaryLineItemVH$create$1.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-647768398")) {
            iSurgeon.surgeon$dispatch("-647768398", new Object[]{summaryLineItemVH$create$1, cVar, couponCodeHalfScreenView});
            return;
        }
        e0<com.alibaba.arch.lifecycle.b<SummaryData.PromoCode>> e0VarI1 = cVar.i1();
        final b bVar = summaryLineItemVH$create$1.f33700h;
        Context context = bVar.f33706c;
        if (context != null) {
            e0VarI1.f((AppCompatActivity) context, new com.alibaba.arch.lifecycle.c(new l<SummaryData.PromoCode, kotlin.l>() { // from class: com.aliexpress.module.placeorder.biz.components_half.summary_data.galaxy.SummaryLineItemVH$create$1$bindCouponEvent$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kv1.l
                public /* bridge */ /* synthetic */ kotlin.l invoke(SummaryData.PromoCode promoCode) {
                    invoke2(promoCode);
                    return kotlin.l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull SummaryData.PromoCode promo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1943100264")) {
                        iSurgeon2.surgeon$dispatch("-1943100264", new Object[]{this, promo});
                        return;
                    }
                    i.f(promo, "promo");
                    String str = promo.usePromoCodeStatus;
                    String str2 = promo.resultTip;
                    if (!"Success".equals(str)) {
                        if ("Failed".equals(str)) {
                            couponCodeHalfScreenView.setError(str2);
                            return;
                        }
                        return;
                    }
                    Context context2 = bVar.f33706c;
                    if (context2 == null) {
                        i.o("mContext");
                        throw null;
                    }
                    AppCompatActivity appCompatActivity = context2 instanceof AppCompatActivity ? (AppCompatActivity) context2 : null;
                    if (appCompatActivity == null) {
                        return;
                    }
                    couponCodeHalfScreenView.setError(null);
                    FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                    if (supportFragmentManager != null) {
                        supportFragmentManager.P();
                    }
                    if (str2 == null || w.E(str2)) {
                        return;
                    }
                    com.aliexpress.module.placeorder.biz.widget.c.a aVarB = new com.aliexpress.module.placeorder.biz.widget.c.a().b(appCompatActivity);
                    String string = appCompatActivity.getString(2131890329);
                    i.e(string, "context.getString(R.stri…po_promocode_use_success)");
                    Toast toastA = aVarB.d(string).c(str2).a();
                    if (toastA != null) {
                        toastA.show();
                    }
                }
            }));
        } else {
            i.o("mContext");
            throw null;
        }
    }

    public final void a0(c cVar, final kv1.a<kotlin.l> aVar) {
        SummaryItem.Content content;
        int i12 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1374154704")) {
            iSurgeon.surgeon$dispatch("1374154704", new Object[]{this, cVar, aVar});
            return;
        }
        TextView textView = this.f33696d;
        textView.setVisibility(0);
        e eVar = e.f74957a;
        SummaryData.SummaryLineItem summaryLineItemH1 = cVar.h1();
        eVar.d(textView, (summaryLineItemH1 == null || (content = summaryLineItemH1.content) == null) ? null : content.style, 12);
        kv1.a<kotlin.l> aVar2 = new kv1.a<kotlin.l>() { // from class: com.aliexpress.module.placeorder.biz.components_half.summary_data.galaxy.SummaryLineItemVH$create$1$bindExpand$onClick$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kv1.a
            public /* bridge */ /* synthetic */ kotlin.l invoke() {
                invoke2();
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-431863103")) {
                    iSurgeon2.surgeon$dispatch("-431863103", new Object[]{this});
                    return;
                }
                ViewGroup viewGroup = this.this$0.f33697e;
                if (viewGroup.getVisibility() == 0) {
                    SummaryLineItemVH$create$1 summaryLineItemVH$create$1 = this.this$0;
                    summaryLineItemVH$create$1.f33696d.setText(qk.c.c(summaryLineItemVH$create$1, 2131888233));
                    viewGroup.setVisibility(8);
                } else {
                    SummaryLineItemVH$create$1 summaryLineItemVH$create$2 = this.this$0;
                    summaryLineItemVH$create$2.f33696d.setText(qk.c.c(summaryLineItemVH$create$2, 2131888250));
                    viewGroup.setVisibility(0);
                    viewGroup.removeAllViews();
                    aVar.invoke();
                }
            }
        };
        this.f33698f.setOnClickListener(new z(aVar2, i12));
        textView.setOnClickListener(new a0(aVar2, 4));
    }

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
    public final void b0(View view, SummaryData.SummaryLineItem summaryLineItem, c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-196259037")) {
            iSurgeon.surgeon$dispatch("-196259037", new Object[]{this, view, summaryLineItem, cVar});
            return;
        }
        SummaryData.EdgeInset edgeInset = summaryLineItem.edgeInset;
        if (edgeInset != null) {
            Float fValueOf = edgeInset.top;
            if (fValueOf == null) {
                fValueOf = Float.valueOf(8.0f);
            }
            float fFloatValue = fValueOf.floatValue();
            Float fValueOf2 = edgeInset.bottom;
            if (fValueOf2 == null) {
                fValueOf2 = Float.valueOf(8.0f);
            }
            float fFloatValue2 = fValueOf2.floatValue();
            b bVar = this.f33700h;
            Context context = bVar.f33706c;
            if (context == null) {
                i.o("mContext");
                throw null;
            }
            int iA = com.aliexpress.service.utils.a.a(context, fFloatValue);
            Context context2 = bVar.f33706c;
            if (context2 == null) {
                i.o("mContext");
                throw null;
            }
            view.setPadding(view.getPaddingLeft(), iA, view.getPaddingEnd(), com.aliexpress.service.utils.a.a(context2, fFloatValue2));
        }
        SummaryItem.Title title = summaryLineItem.title;
        if (title != null) {
            TextView tvTitle = (TextView) view.findViewById(2131368062);
            i.e(tvTitle, "tvTitle");
            c0(tvTitle, view, title, cVar);
        }
        SummaryItem.Title title2 = summaryLineItem.subTitle;
        if (title2 != null) {
            TextView textView = (TextView) view.findViewById(2131368026);
            textView.setVisibility(0);
            c0(textView, view, title2, cVar);
        }
        SummaryItem.Content content = summaryLineItem.content;
        if (content != null) {
            TextView tvContent = (TextView) view.findViewById(2131367211);
            i.e(tvContent, "tvContent");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-175877636")) {
                iSurgeon2.surgeon$dispatch("-175877636", new Object[]{this, tvContent, content, summaryLineItem, cVar});
                return;
            }
            tvContent.setText(content.content);
            e.f74957a.d(tvContent, content.style, 12);
            JSONObject jSONObject = content.selectedPromotionInfo;
            if (jSONObject == null) {
                jSONObject = (JSONObject) JSON.toJSON(summaryLineItem);
            }
            e0(tvContent, content.schema, content.data, jSONObject, cVar);
        }
    }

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
    public final void c0(TextView textView, View view, SummaryItem.Title title, c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1226759677")) {
            iSurgeon.surgeon$dispatch("1226759677", new Object[]{this, textView, view, title, cVar});
            return;
        }
        CssStyle cssStyle = title.style;
        if (cssStyle != null ? i.a(cssStyle.useRichText, Boolean.TRUE) : false) {
            String str = title.title;
            textView.setText(str != null ? com.aliexpress.htmlspannable.a.a(textView, str) : null);
        } else {
            textView.setText(title.title);
        }
        RemoteImageView icon = title.titlePrevious ? (RemoteImageView) view.findViewById(2131365872) : (RemoteImageView) view.findViewById(2131365855);
        if (TextUtils.isEmpty(title.icon)) {
            icon.setVisibility(8);
        } else {
            icon.load(title.icon);
            icon.setVisibility(0);
        }
        e.f74957a.d(textView, title.style, 12);
        e0(textView, title.schema, title.data, null, cVar);
        i.e(icon, "icon");
        e0(icon, title.schema, title.data, null, cVar);
    }

    @Override // com.aliexpress.module.placeorder.engine.component.galaxy.POBaseComponent.POBaseViewHolder, com.aliexpress.anc.core.container.vh.ANCHolder
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public final void onBind(@Nullable final c cVar) {
        SummaryData.SummaryLineItem summaryLineItemH1;
        final SummaryLineItemVH$create$1 summaryLineItemVH$create$1;
        final c cVar2;
        final SummaryData.PromoCode promoCode;
        final List<SummaryData.SummaryLineItem> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1744012882")) {
            iSurgeon.surgeon$dispatch("-1744012882", new Object[]{this, cVar});
            return;
        }
        super.onBind(cVar);
        View view = this.itemView;
        view.setPadding(0, view.getPaddingTop(), 0, this.itemView.getPaddingBottom());
        if (cVar == null || (summaryLineItemH1 = cVar.h1()) == null) {
            return;
        }
        View itemView = this.itemView;
        i.e(itemView, "itemView");
        b0(itemView, summaryLineItemH1, cVar);
        this.f33696d.setVisibility(4);
        SummaryData.FoldItems foldItems = summaryLineItemH1.foldItems;
        final ViewGroup viewGroup = this.f33699g;
        if (foldItems == null || (list = foldItems.lines) == null) {
            summaryLineItemVH$create$1 = this;
            cVar2 = cVar;
        } else {
            final ViewGroup viewGroup2 = this.f33697e;
            kv1.a<kotlin.l> aVar = new kv1.a<kotlin.l>() { // from class: com.aliexpress.module.placeorder.biz.components_half.summary_data.galaxy.SummaryLineItemVH$create$1$onBind$1$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kv1.a
                public /* bridge */ /* synthetic */ kotlin.l invoke() {
                    invoke2();
                    return kotlin.l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1519011609")) {
                        iSurgeon2.surgeon$dispatch("-1519011609", new Object[]{this});
                        return;
                    }
                    List<SummaryData.SummaryLineItem> lines = list;
                    i.e(lines, "lines");
                    ViewGroup viewGroup3 = viewGroup;
                    ViewGroup viewGroup4 = viewGroup2;
                    SummaryLineItemVH$create$1 summaryLineItemVH$create$2 = this;
                    c cVar3 = cVar;
                    for (SummaryData.SummaryLineItem item : lines) {
                        View viewA = j.a(2131559652, viewGroup3, viewGroup4, "childView", false);
                        i.e(item, "item");
                        int i12 = SummaryLineItemVH$create$1.f33695i;
                        summaryLineItemVH$create$2.b0(viewA, item, cVar3);
                        viewGroup4.addView(viewA);
                    }
                }
            };
            viewGroup = viewGroup;
            summaryLineItemVH$create$1 = this;
            cVar2 = cVar;
            a0(cVar2, aVar);
        }
        SummaryData.FoldItems foldItems2 = summaryLineItemH1.foldItems;
        if (foldItems2 == null || (promoCode = foldItems2.promoCodeDTO) == null) {
            return;
        }
        final ViewGroup viewGroup3 = summaryLineItemVH$create$1.f33697e;
        a0(cVar2, new kv1.a<kotlin.l>() { // from class: com.aliexpress.module.placeorder.biz.components_half.summary_data.galaxy.SummaryLineItemVH$create$1$onBind$1$2$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kv1.a
            public /* bridge */ /* synthetic */ kotlin.l invoke() {
                invoke2();
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2024570234")) {
                    iSurgeon2.surgeon$dispatch("-2024570234", new Object[]{this});
                    return;
                }
                Context context = viewGroup.getContext();
                i.e(context, "parent.context");
                CouponCodeHalfScreenView couponCodeHalfScreenView = new CouponCodeHalfScreenView(context, null, 0, 6, null);
                SummaryData.PromoCode promotionCode = promoCode;
                i.e(promotionCode, "promotionCode");
                final c cVar3 = cVar2;
                couponCodeHalfScreenView.setPromoCode(promotionCode, new l<String, kotlin.l>() { // from class: com.aliexpress.module.placeorder.biz.components_half.summary_data.galaxy.SummaryLineItemVH$create$1$onBind$1$2$1.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    @Override // kv1.l
                    public /* bridge */ /* synthetic */ kotlin.l invoke(String str) {
                        invoke2(str);
                        return kotlin.l.f58020a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull String code) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "1184897763")) {
                            iSurgeon3.surgeon$dispatch("1184897763", new Object[]{this, code});
                        } else {
                            i.f(code, "code");
                            cVar3.g1(code);
                        }
                    }
                });
                SummaryLineItemVH$create$1.Z(summaryLineItemVH$create$1, cVar2, couponCodeHalfScreenView);
                viewGroup3.addView(couponCodeHalfScreenView);
            }
        });
    }

    public final void e0(View view, final String str, final String str2, final JSONObject jSONObject, final c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "733776807")) {
            iSurgeon.surgeon$dispatch("733776807", new Object[]{this, view, str, str2, jSONObject, cVar});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            final b bVar = this.f33700h;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.module.placeorder.biz.components_half.summary_data.galaxy.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    b bVar2 = bVar;
                    SummaryLineItemVH$create$1.Y(cVar, str, str2, jSONObject, bVar2, view2);
                }
            });
        }
    }
}
