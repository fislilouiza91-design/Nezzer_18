package com.aliexpress.android.moduleaidetail.ui.sku.provider;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import c60.f;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider;
import com.aliexpress.android.moduleaidetail.ui.sku.widget.SkuImageItemView;
import com.aliexpress.android.moduleaidetail.ui.sku.widget.SkuPropertyRowView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ke.i;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.collections.q;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.Ref;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class EUUSNonSelectableProvider extends BaseSkuProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public SkuPropertyRowView d;

    public static final void B(EUUSNonSelectableProvider eUUSNonSelectableProvider) {
        eUUSNonSelectableProvider.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1114961699")) {
            iSurgeon.surgeon$dispatch("1114961699", new Object[]{eUUSNonSelectableProvider});
            return;
        }
        try {
            i.t("Page_AIDetail", "BDG_SKU_Click", i0.e());
            i.t("Page_AIDetail", "EVENT_CLICK_SKU_AREA", i0.e());
            i.t("Page_AIDetail", "EDG_ShowSKU", i0.e());
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final SpannableStringBuilder C(List<c60.e> list) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1240893254")) {
            return (SpannableStringBuilder) iSurgeon.surgeon$dispatch("-1240893254", new Object[]{this, list});
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!kotlin.jvm.internal.i.a(((c60.e) obj).j(), "200007763")) {
                arrayList.add(obj);
            }
        }
        for (Object obj2 : arrayList) {
            int i2 = i + 1;
            Object obj3 = null;
            if (i < 0) {
                r.l();
                throw null;
            }
            c60.e eVar = (c60.e) obj2;
            for (Object obj4 : eVar.f()) {
                if (((f) obj4).o()) {
                    obj3 = obj4;
                    break;
                }
            }
            f fVar = (f) obj3;
            String strK = eVar.k();
            if (strK == null) {
                strK = InitSecurityBridge.BLANK_STRING;
            }
            if (fVar != null) {
                spannableStringBuilder.append((CharSequence) strK.concat(": "));
                String strI = fVar.i();
                if (strI.length() > 0) {
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) strI);
                    spannableStringBuilder.setSpan(new StyleSpan(1), length, spannableStringBuilder.length(), 33);
                }
                if (i != r.f(arrayList)) {
                    int length2 = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.setSpan(new StyleSpan(1), length2, spannableStringBuilder.length(), 33);
                }
            } else if (i != r.f(arrayList)) {
                spannableStringBuilder.append((CharSequence) strK.concat(", "));
            } else if (strK.length() > 0) {
                spannableStringBuilder.append((CharSequence) strK);
            }
            i = i2;
        }
        return spannableStringBuilder;
    }

    public final int D(float f, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "386144106") ? ((Integer) iSurgeon.surgeon$dispatch("386144106", new Object[]{this, context, Float.valueOf(f)})).intValue() : (int) (f * context.getResources().getDisplayMetrics().density);
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider, p60.c
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-437899387")) {
            iSurgeon.surgeon$dispatch("-437899387", new Object[]{this});
            return;
        }
        try {
            i.t("Page_AIDetail", "Detail_SKU_Exposure", i0.e());
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @Override // p60.c
    @NotNull
    public final List<c60.e> h(@NotNull List<c60.e> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2116751062")) {
            return (List) iSurgeon.surgeon$dispatch("-2116751062", new Object[]{this, list});
        }
        kotlin.jvm.internal.i.f(list, "allProperties");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            List<f> listF = ((c60.e) obj).f();
            if (!(listF instanceof Collection) || !listF.isEmpty()) {
                Iterator<T> it = listF.iterator();
                while (it.hasNext()) {
                    String strG = ((f) it.next()).g();
                    if (!(strG == null || strG.length() == 0)) {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        return y.f0(arrayList, 1);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x01c1  */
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
    @Override // p60.c
    public final void i(@NotNull View view, @NotNull List<c60.e> list) {
        int iD;
        char c;
        c60.e eVarA;
        Object next;
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1110230376")) {
            iSurgeon.surgeon$dispatch("1110230376", new Object[]{this, view, list});
            return;
        }
        kotlin.jvm.internal.i.f(view, "contentView");
        kotlin.jvm.internal.i.f(list, "properties");
        SkuPropertyRowView skuPropertyRowView = this.d;
        if (skuPropertyRowView == null) {
            return;
        }
        EmptyList emptyList = (List) t().X2().C().d();
        if (emptyList == null) {
            emptyList = EmptyList.INSTANCE;
        }
        if (C(emptyList).length() == 0) {
            skuPropertyRowView.getTitleContainer().setVisibility(8);
            skuPropertyRowView.getRecyclerView().setVisibility(8);
            skuPropertyRowView.setData(new c60.e(16378, InitSecurityBridge.BLANK_STRING, false, EmptyList.INSTANCE));
            skuPropertyRowView.setExtraView(null);
            return;
        }
        boolean zIsEmpty = list.isEmpty();
        boolean z = !zIsEmpty;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1770786296")) {
            iSurgeon2.surgeon$dispatch("1770786296", new Object[]{this, skuPropertyRowView, emptyList, Boolean.valueOf(z)});
            c = 1;
        } else {
            ViewGroup titleContainer = skuPropertyRowView.getTitleContainer();
            kotlin.jvm.internal.i.d(titleContainer, "null cannot be cast to non-null type android.widget.LinearLayout");
            LinearLayout linearLayout = (LinearLayout) titleContainer;
            linearLayout.removeAllViews();
            linearLayout.setVisibility(0);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            Context context = linearLayout.getContext();
            if (zIsEmpty) {
                iD = 0;
            } else {
                kotlin.jvm.internal.i.e(context, "context");
                iD = D(8.0f, context);
            }
            TextView textView = new TextView(context);
            textView.setText(C(emptyList));
            textView.setTextSize(2, 15.0f);
            textView.setTypeface(Typeface.DEFAULT, 1);
            textView.setTextColor(-15132391);
            textView.setMaxLines(1);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            c = 1;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams.bottomMargin = iD;
            linearLayout.addView(textView, layoutParams);
            TextView textView2 = new TextView(context);
            textView2.setText(">");
            textView2.setTextSize(2, 14.0f);
            textView2.setTextColor(-6710887);
            kotlin.jvm.internal.i.e(context, "context");
            textView2.setPadding(D(4.0f, context), 0, 0, 0);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.bottomMargin = iD;
            linearLayout.addView(textView2, layoutParams2);
        }
        if (list.isEmpty()) {
            skuPropertyRowView.getRecyclerView().setVisibility(8);
            skuPropertyRowView.setExtraView(null);
            return;
        }
        skuPropertyRowView.getRecyclerView().setVisibility(0);
        c60.e eVar = (c60.e) y.G(list);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-925998221")) {
            Object[] objArr = new Object[2];
            objArr[0] = this;
            objArr[c] = eVar;
            eVarA = (c60.e) iSurgeon3.surgeon$dispatch("-925998221", objArr);
        } else {
            List<f> listF = eVar.f();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listF) {
                f fVar = (f) obj;
                String strG = fVar.g();
                if (strG != null && strG.length() != 0 && !fVar.e()) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() <= 5) {
                eVarA = eVar;
            } else {
                Iterator it = arrayList.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                        break;
                    } else if (((f) it.next()).o()) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0 || i2 >= 4) {
                    Iterator it2 = arrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!((f) next).o());
                    f fVar2 = (f) next;
                    if (fVar2 == null) {
                        eVarA = eVar;
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : arrayList) {
                            if (!kotlin.jvm.internal.i.a(((f) obj2).k(), fVar2.k())) {
                                arrayList2.add(obj2);
                            }
                        }
                        eVarA = c60.e.a(eVar, y.V(q.b(fVar2), arrayList2), 16379);
                    }
                } else {
                    eVarA = eVar;
                }
            }
        }
        skuPropertyRowView.setData(eVarA);
        List<f> listF2 = eVar.f();
        if ((listF2 instanceof Collection) && listF2.isEmpty()) {
            i = 0;
        } else {
            i = 0;
            for (f fVar3 : listF2) {
                String strG2 = fVar3.g();
                if (strG2 != null && strG2.length() != 0 && !fVar3.e() && (i = i + 1) < 0) {
                    r.k();
                    throw null;
                }
            }
        }
        if (i - 5 <= 0) {
            skuPropertyRowView.setExtraView(null);
            return;
        }
        TextView textView3 = new TextView(view.getContext());
        textView3.setText(">");
        textView3.setTextColor(-6710887);
        textView3.setTextSize(18.0f);
        textView3.setGravity(17);
        Context context2 = view.getContext();
        kotlin.jvm.internal.i.e(context2, "ctx");
        textView3.setPadding(D(4.0f, context2), 0, 0, 0);
        skuPropertyRowView.setExtraView(textView3);
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider
    @NotNull
    public final View x(@NotNull ViewGroup viewGroup) {
        final int iD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "564611901")) {
            return (View) iSurgeon.surgeon$dispatch("564611901", new Object[]{this, viewGroup});
        }
        View viewA = ag0.i.a(viewGroup, 2131560975, viewGroup, false);
        SkuPropertyRowView skuPropertyRowView = (SkuPropertyRowView) viewA.findViewById(2131366492);
        this.d = skuPropertyRowView;
        skuPropertyRowView.setMaxDisplayCount(5);
        skuPropertyRowView.setItemSpacing(10);
        final Context context = viewGroup.getContext();
        kotlin.jvm.internal.i.e(context, "ctx");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "523111765")) {
            iD = ((Integer) iSurgeon2.surgeon$dispatch("523111765", new Object[]{this, context})).intValue();
        } else {
            int iD2 = ((context.getResources().getDisplayMetrics().widthPixels - (D(18.0f, context) * 2)) - D(47.0f, context)) - (D(10.0f, context) * 5);
            iD = (iD2 >= 0 ? iD2 : 0) / 5;
            if (iD <= 0) {
                iD = D(44.0f, context);
            }
        }
        skuPropertyRowView.setImageItemConfig(new kv1.l<SkuImageItemView, l>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.EUUSNonSelectableProvider$onCreateContentView$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SkuImageItemView) obj);
                return l.a;
            }

            public final void invoke(@NotNull SkuImageItemView skuImageItemView) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1907480839")) {
                    iSurgeon3.surgeon$dispatch("1907480839", new Object[]{this, skuImageItemView});
                    return;
                }
                kotlin.jvm.internal.i.f(skuImageItemView, "imageItem");
                EUUSNonSelectableProvider eUUSNonSelectableProvider = this.this$0;
                Context context2 = context;
                kotlin.jvm.internal.i.e(context2, "ctx");
                skuImageItemView.setCornerRadius(eUUSNonSelectableProvider.D(8.0f, context2));
                EUUSNonSelectableProvider eUUSNonSelectableProvider2 = this.this$0;
                Context context3 = context;
                kotlin.jvm.internal.i.e(context3, "ctx");
                int iD3 = eUUSNonSelectableProvider2.D(1.0f, context3);
                if (iD3 < 1) {
                    iD3 = 1;
                }
                skuImageItemView.setBorderWidth(iD3);
                skuImageItemView.setUseSimpleSelectedBorder(true);
                skuImageItemView.setImageSize(iD);
            }
        });
        final Ref.LongRef longRef = new Ref.LongRef();
        skuPropertyRowView.setOnValueClickListener(new p<String, String, l>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.EUUSNonSelectableProvider$onCreateContentView$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((String) obj, (String) obj2);
                return l.a;
            }

            public final void invoke(@NotNull String str, @NotNull String str2) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "164041562")) {
                    iSurgeon3.surgeon$dispatch("164041562", new Object[]{this, str, str2});
                    return;
                }
                kotlin.jvm.internal.i.f(str, "<anonymous parameter 0>");
                kotlin.jvm.internal.i.f(str2, "<anonymous parameter 1>");
                long jCurrentTimeMillis = System.currentTimeMillis();
                Ref.LongRef longRef2 = longRef;
                if (jCurrentTimeMillis - longRef2.element > 300) {
                    longRef2.element = jCurrentTimeMillis;
                    EUUSNonSelectableProvider.B(this);
                    this.w();
                }
            }
        });
        z(viewA, new kv1.a<l>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.provider.EUUSNonSelectableProvider$onCreateContentView$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m754invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m754invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-117297499")) {
                    iSurgeon3.surgeon$dispatch("-117297499", new Object[]{this});
                } else {
                    EUUSNonSelectableProvider.B(this.this$0);
                    this.this$0.w();
                }
            }
        });
        return viewA;
    }
}
