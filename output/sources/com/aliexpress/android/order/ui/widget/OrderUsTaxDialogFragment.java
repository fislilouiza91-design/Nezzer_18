package com.aliexpress.android.order.ui.widget;

import aa0.z0;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/android/order/ui/widget/OrderUsTaxDialogFragment;", "Lcom/aliexpress/android/order/ui/widget/v;", "<init>", "()V", "a", "b", "c", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderUsTaxDialogFragment extends v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f23901b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public c f23902a = c.f23905c.a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(OrderUsTaxDialogFragment$getCustomView$2 orderUsTaxDialogFragment$getCustomView$2, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "23072595")) {
                iSurgeon.surgeon$dispatch("23072595", new Object[]{orderUsTaxDialogFragment$getCustomView$2, view});
            } else {
                orderUsTaxDialogFragment$getCustomView$2.invoke();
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
        @NotNull
        public final LinearLayout b(@NotNull Context context, @NotNull c model, @NotNull String str, @NotNull OrderUsTaxDialogFragment$getCustomView$1 applyOkBackground, @NotNull OrderUsTaxDialogFragment$getCustomView$2 orderUsTaxDialogFragment$getCustomView$2) {
            View view;
            char c12;
            View view2;
            View view3;
            int i12 = 3;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-873372897")) {
                return (LinearLayout) iSurgeon.surgeon$dispatch("-873372897", new Object[]{this, context, model, str, applyOkBackground, orderUsTaxDialogFragment$getCustomView$2});
            }
            kotlin.jvm.internal.i.f(model, "model");
            kotlin.jvm.internal.i.f(applyOkBackground, "applyOkBackground");
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            int i13 = 12;
            int iC = OrderUsTaxDialogFragment.f23901b.c(context, 12);
            linearLayout.setPadding(iC, iC, iC, iC);
            int i14 = 0;
            for (Object obj : model.a()) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    kotlin.collections.r.l();
                    throw null;
                }
                b item = (b) obj;
                if (i14 > 0) {
                    a aVar = OrderUsTaxDialogFragment.f23901b;
                    aVar.getClass();
                    c12 = 0;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1603540498")) {
                        view3 = (View) iSurgeon2.surgeon$dispatch("-1603540498", new Object[]{aVar, context});
                    } else {
                        view3 = new View(context);
                        view3.setTag("us_tax_divider");
                        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, 1);
                        marginLayoutParams.topMargin = aVar.c(context, i13);
                        marginLayoutParams.bottomMargin = aVar.c(context, i13);
                        view3.setLayoutParams(marginLayoutParams);
                        view3.setBackgroundColor(Color.parseColor("#F0F3F7"));
                    }
                    linearLayout.addView(view3);
                } else {
                    c12 = 0;
                }
                a aVar2 = OrderUsTaxDialogFragment.f23901b;
                aVar2.getClass();
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-854596411")) {
                    Object[] objArr = new Object[i12];
                    objArr[c12] = aVar2;
                    objArr[1] = context;
                    objArr[2] = item;
                    view2 = (View) iSurgeon3.surgeon$dispatch("-854596411", objArr);
                } else {
                    kotlin.jvm.internal.i.f(item, "item");
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    linearLayout2.setTag("us_tax_item");
                    String strB = item.b();
                    boolean z12 = strB == null || strB.length() == 0;
                    if (!z12) {
                        TextView textView = new TextView(context);
                        textView.setTextSize(2, 12.0f);
                        textView.setTextColor(Color.parseColor("#191919"));
                        textView.setTypeface(Typeface.create(textView.getTypeface(), 1));
                        textView.setText(item.b());
                        linearLayout2.addView(textView);
                    }
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(2, 12.0f);
                    textView2.setTextColor(Color.parseColor("#666666"));
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-1, -2);
                    marginLayoutParams2.topMargin = !z12 ? aVar2.c(context, 6) : 0;
                    textView2.setLayoutParams(marginLayoutParams2);
                    String strA = item.a();
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1023340764")) {
                        Object[] objArr2 = new Object[3];
                        objArr2[c12] = aVar2;
                        objArr2[1] = textView2;
                        objArr2[2] = strA;
                        iSurgeon4.surgeon$dispatch("1023340764", objArr2);
                    } else {
                        textView2.setMovementMethod(LinkMovementMethod.getInstance());
                        if (strA == null) {
                            strA = "";
                        }
                        textView2.setText(Build.VERSION.SDK_INT >= 24 ? Html.fromHtml(strA, 0) : Html.fromHtml(strA));
                    }
                    linearLayout2.addView(textView2);
                    view2 = linearLayout2;
                }
                linearLayout.addView(view2);
                i14 = i15;
                i12 = 3;
                i13 = 12;
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-1420821868")) {
                view = (View) iSurgeon5.surgeon$dispatch("-1420821868", new Object[]{this, context, str, applyOkBackground, orderUsTaxDialogFragment$getCustomView$2});
            } else {
                TextView textView3 = new TextView(context);
                textView3.setTag("us_tax_ok");
                textView3.setText(str);
                textView3.setGravity(17);
                textView3.setTextSize(2, 14.0f);
                textView3.setTypeface(Typeface.create(textView3.getTypeface(), 1));
                textView3.setTextColor(-1);
                applyOkBackground.invoke(textView3);
                a aVar3 = OrderUsTaxDialogFragment.f23901b;
                ViewGroup.MarginLayoutParams marginLayoutParams3 = new ViewGroup.MarginLayoutParams(-1, aVar3.c(context, 40));
                marginLayoutParams3.topMargin = aVar3.c(context, 32);
                textView3.setLayoutParams(marginLayoutParams3);
                textView3.setOnClickListener(new y(orderUsTaxDialogFragment$getCustomView$2, 0));
                view = textView3;
            }
            linearLayout.addView(view);
            return linearLayout;
        }

        public final int c(Context context, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1742821847") ? ((Integer) iSurgeon.surgeon$dispatch("-1742821847", new Object[]{this, context, Integer.valueOf(i12)})).intValue() : (int) ((i12 * context.getResources().getDisplayMetrics().density) + 0.5f);
        }

        @NotNull
        public final OrderUsTaxDialogFragment d(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-494446510")) {
                return (OrderUsTaxDialogFragment) iSurgeon.surgeon$dispatch("-494446510", new Object[]{this, str});
            }
            OrderUsTaxDialogFragment orderUsTaxDialogFragment = new OrderUsTaxDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("om_data_for_dialog", str);
            orderUsTaxDialogFragment.setArguments(bundle);
            return orderUsTaxDialogFragment;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v2, types: [kotlin.collections.EmptyList] */
        /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
        @NotNull
        public final c e(@Nullable String str) {
            Object objM197constructorimpl;
            ?? arrayList;
            c cVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1883419586")) {
                return (c) iSurgeon.surgeon$dispatch("-1883419586", new Object[]{this, str});
            }
            if (str == null || str.length() == 0) {
                return c.f23905c.a();
            }
            try {
                JSONObject object = JSON.parseObject(str);
                if (object == null) {
                    cVar = c.f23905c.a();
                } else {
                    String string = object.getString("title");
                    if (string == null) {
                        string = "";
                    }
                    JSONArray jSONArray = object.getJSONArray(FirebaseAnalytics.Param.ITEMS);
                    if (jSONArray != null) {
                        arrayList = new ArrayList();
                        for (Object obj : jSONArray) {
                            b bVar = null;
                            JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                            if (jSONObject != null) {
                                String string2 = jSONObject.getString("title");
                                if (string2 == null) {
                                    string2 = "";
                                }
                                String string3 = jSONObject.getString("content");
                                if (string3 == null) {
                                    string3 = "";
                                }
                                bVar = new b(string2, string3);
                            }
                            if (bVar != null) {
                                arrayList.add(bVar);
                            }
                        }
                    } else {
                        arrayList = EmptyList.INSTANCE;
                    }
                    cVar = new c(string, arrayList);
                }
                objM197constructorimpl = Result.m197constructorimpl(cVar);
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
            }
            Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
            if (thM200exceptionOrNullimpl != null) {
                HashMap mapC = com.alibaba.sky.auth.user.pojo.a.c("OrderUsTaxDialogFragment", i.a.a(thM200exceptionOrNullimpl, new StringBuilder("parseUsTaxModel failed: ")), new Object[0]);
                mapC.put("print", thM200exceptionOrNullimpl.toString());
                mapC.put("tag", "UsTax_parseUsTaxModel");
                a aVar = OrderUsTaxDialogFragment.f23901b;
                try {
                    ke.i.u("OrderJSONParseError", mapC);
                    Result.m197constructorimpl(kotlin.l.f58020a);
                } catch (Throwable th3) {
                    Result.m197constructorimpl(kotlin.g.a(th3));
                }
            }
            c cVarA = c.f23905c.a();
            if (Result.m203isFailureimpl(objM197constructorimpl)) {
                objM197constructorimpl = cVarA;
            }
            return (c) objM197constructorimpl;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f23903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f23904b;

        public b(@Nullable String str, @NotNull String str2) {
            this.f23903a = str;
            this.f23904b = str2;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1434695248") ? (String) iSurgeon.surgeon$dispatch("1434695248", new Object[]{this}) : this.f23904b;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1738133073") ? (String) iSurgeon.surgeon$dispatch("-1738133073", new Object[]{this}) : this.f23903a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1952052940")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1952052940", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.i.a(this.f23903a, bVar.f23903a) && kotlin.jvm.internal.i.a(this.f23904b, bVar.f23904b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-676141845")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-676141845", new Object[]{this})).intValue();
            }
            String str = this.f23903a;
            return this.f23904b.hashCode() + ((str != null ? str.hashCode() : 0) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "727577209")) {
                return (String) iSurgeon.surgeon$dispatch("727577209", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("UsTaxItem(title=");
            sb2.append(this.f23903a);
            sb2.append(", content=");
            return z0.b(sb2, this.f23904b, ')');
        }
    }

    public static final class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f23905c = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public static final c f23906d = new c("", EmptyList.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f23907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final Object f23908b;

        public static final class a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final c a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1378100770") ? (c) iSurgeon.surgeon$dispatch("1378100770", new Object[]{this}) : c.f23906d;
            }
        }

        public c(@NotNull String str, @NotNull List<b> items) {
            kotlin.jvm.internal.i.f(items, "items");
            this.f23907a = str;
            this.f23908b = items;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<com.aliexpress.android.order.ui.widget.OrderUsTaxDialogFragment$b>] */
        @NotNull
        public final List<b> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "965470680") ? (List) iSurgeon.surgeon$dispatch("965470680", new Object[]{this}) : this.f23908b;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "354380425") ? (String) iSurgeon.surgeon$dispatch("354380425", new Object[]{this}) : this.f23907a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "886394138")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("886394138", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof c) {
                    c cVar = (c) obj;
                    if (this.f23907a.equals(cVar.f23907a) && kotlin.jvm.internal.i.a(this.f23908b, cVar.f23908b)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1413303087") ? ((Integer) iSurgeon.surgeon$dispatch("-1413303087", new Object[]{this})).intValue() : this.f23908b.hashCode() + (this.f23907a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1474876589")) {
                return (String) iSurgeon.surgeon$dispatch("-1474876589", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("UsTaxModel(title=");
            sb2.append(this.f23907a);
            sb2.append(", items=");
            return anet.channel.session.h.c(sb2, this.f23908b, ')');
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.aliexpress.android.order.ui.widget.OrderUsTaxDialogFragment$getCustomView$2] */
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
    @Override // com.aliexpress.android.order.ui.widget.v
    @NotNull
    public final View H2(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1725331707")) {
            return (View) iSurgeon.surgeon$dispatch("1725331707", new Object[]{this, context});
        }
        c cVar = this.f23902a;
        String string = context.getString(2131886725);
        kotlin.jvm.internal.i.e(string, "context.getString(R.string.aeai_order_us_tax_ok)");
        return f23901b.b(context, cVar, string, OrderUsTaxDialogFragment$getCustomView$1.INSTANCE, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.order.ui.widget.OrderUsTaxDialogFragment$getCustomView$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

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
                if (InstrumentAPI.support(iSurgeon2, "172004609")) {
                    iSurgeon2.surgeon$dispatch("172004609", new Object[]{this});
                } else {
                    this.this$0.F2();
                }
            }
        });
    }

    @Override // com.aliexpress.android.order.ui.widget.v
    public final int I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-953141630")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-953141630", new Object[]{this})).intValue();
        }
        return 8388627;
    }

    @Override // com.aliexpress.android.order.ui.widget.v
    @Nullable
    public final CharSequence J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-471424070") ? (CharSequence) iSurgeon.surgeon$dispatch("-471424070", new Object[]{this}) : this.f23902a.b();
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1539799456")) {
            iSurgeon.surgeon$dispatch("1539799456", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f23902a = f23901b.e(arguments != null ? arguments.getString("om_data_for_dialog") : null);
    }
}
