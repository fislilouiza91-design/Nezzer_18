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
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.cart.cod.dialog.CODCapDialog;
import com.aliexpress.module.global.payment.test.AEGlobalPaymentCopyTestActivity;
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

    @NotNull
    public static final a b = new a();

    @NotNull
    public c a = c.c.a();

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
        public final LinearLayout b(@NotNull Context context, @NotNull c cVar, @NotNull String str, @NotNull OrderUsTaxDialogFragment$getCustomView$1 orderUsTaxDialogFragment$getCustomView$1, @NotNull final OrderUsTaxDialogFragment$getCustomView$2 orderUsTaxDialogFragment$getCustomView$2) {
            View view;
            char c;
            View view2;
            View view3;
            int i = 3;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-873372897")) {
                return (LinearLayout) iSurgeon.surgeon$dispatch("-873372897", new Object[]{this, context, cVar, str, orderUsTaxDialogFragment$getCustomView$1, orderUsTaxDialogFragment$getCustomView$2});
            }
            kotlin.jvm.internal.i.f(cVar, "model");
            kotlin.jvm.internal.i.f(orderUsTaxDialogFragment$getCustomView$1, "applyOkBackground");
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            int i2 = 12;
            int iC = OrderUsTaxDialogFragment.b.c(context, 12);
            linearLayout.setPadding(iC, iC, iC, iC);
            int i3 = 0;
            for (Object obj : cVar.a()) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    kotlin.collections.r.l();
                    throw null;
                }
                b bVar = (b) obj;
                if (i3 > 0) {
                    a aVar = OrderUsTaxDialogFragment.b;
                    aVar.getClass();
                    c = 0;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1603540498")) {
                        view3 = (View) iSurgeon2.surgeon$dispatch("-1603540498", new Object[]{aVar, context});
                    } else {
                        view3 = new View(context);
                        view3.setTag("us_tax_divider");
                        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, 1);
                        marginLayoutParams.topMargin = aVar.c(context, i2);
                        marginLayoutParams.bottomMargin = aVar.c(context, i2);
                        view3.setLayoutParams(marginLayoutParams);
                        view3.setBackgroundColor(Color.parseColor("#F0F3F7"));
                    }
                    linearLayout.addView(view3);
                } else {
                    c = 0;
                }
                a aVar2 = OrderUsTaxDialogFragment.b;
                aVar2.getClass();
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-854596411")) {
                    Object[] objArr = new Object[i];
                    objArr[c] = aVar2;
                    objArr[1] = context;
                    objArr[2] = bVar;
                    view2 = (View) iSurgeon3.surgeon$dispatch("-854596411", objArr);
                } else {
                    kotlin.jvm.internal.i.f(bVar, "item");
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    linearLayout2.setTag("us_tax_item");
                    String strB = bVar.b();
                    boolean z = strB == null || strB.length() == 0;
                    if (!z) {
                        TextView textView = new TextView(context);
                        textView.setTextSize(2, 12.0f);
                        textView.setTextColor(Color.parseColor("#191919"));
                        textView.setTypeface(Typeface.create(textView.getTypeface(), 1));
                        textView.setText(bVar.b());
                        linearLayout2.addView(textView);
                    }
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(2, 12.0f);
                    textView2.setTextColor(Color.parseColor("#666666"));
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-1, -2);
                    marginLayoutParams2.topMargin = !z ? aVar2.c(context, 6) : 0;
                    textView2.setLayoutParams(marginLayoutParams2);
                    String strA = bVar.a();
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1023340764")) {
                        Object[] objArr2 = new Object[3];
                        objArr2[c] = aVar2;
                        objArr2[1] = textView2;
                        objArr2[2] = strA;
                        iSurgeon4.surgeon$dispatch("1023340764", objArr2);
                    } else {
                        textView2.setMovementMethod(LinkMovementMethod.getInstance());
                        if (strA == null) {
                            strA = InitSecurityBridge.BLANK_STRING;
                        }
                        textView2.setText(Build.VERSION.SDK_INT >= 24 ? Html.fromHtml(strA, 0) : Html.fromHtml(strA));
                    }
                    linearLayout2.addView(textView2);
                    view2 = linearLayout2;
                }
                linearLayout.addView(view2);
                i3 = i4;
                i = 3;
                i2 = 12;
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-1420821868")) {
                view = (View) iSurgeon5.surgeon$dispatch("-1420821868", new Object[]{this, context, str, orderUsTaxDialogFragment$getCustomView$1, orderUsTaxDialogFragment$getCustomView$2});
            } else {
                TextView textView3 = new TextView(context);
                textView3.setTag("us_tax_ok");
                textView3.setText(str);
                textView3.setGravity(17);
                textView3.setTextSize(2, 14.0f);
                textView3.setTypeface(Typeface.create(textView3.getTypeface(), 1));
                textView3.setTextColor(-1);
                orderUsTaxDialogFragment$getCustomView$1.invoke(textView3);
                a aVar3 = OrderUsTaxDialogFragment.b;
                ViewGroup.MarginLayoutParams marginLayoutParams3 = new ViewGroup.MarginLayoutParams(-1, aVar3.c(context, 40));
                marginLayoutParams3.topMargin = aVar3.c(context, 32);
                textView3.setLayoutParams(marginLayoutParams3);
                final int i5 = 0;
                textView3.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.order.ui.widget.y
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        switch (i5) {
                            case 0:
                                OrderUsTaxDialogFragment.a.a((OrderUsTaxDialogFragment$getCustomView$2) orderUsTaxDialogFragment$getCustomView$2, view4);
                                break;
                            case 1:
                                AEGlobalPaymentCopyTestActivity.o((AEGlobalPaymentCopyTestActivity) orderUsTaxDialogFragment$getCustomView$2, view4);
                                break;
                            default:
                                CODCapDialog.H2((CODCapDialog) orderUsTaxDialogFragment$getCustomView$2, view4);
                                break;
                        }
                    }
                });
                view = textView3;
            }
            linearLayout.addView(view);
            return linearLayout;
        }

        public final int c(Context context, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1742821847") ? ((Integer) iSurgeon.surgeon$dispatch("-1742821847", new Object[]{this, context, Integer.valueOf(i)})).intValue() : (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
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

        @NotNull
        public final c e(@Nullable String str) {
            Object obj;
            ArrayList arrayList;
            c cVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1883419586")) {
                return (c) iSurgeon.surgeon$dispatch("-1883419586", new Object[]{this, str});
            }
            if (str == null || str.length() == 0) {
                return c.c.a();
            }
            try {
                JSONObject object = JSON.parseObject(str);
                if (object == null) {
                    cVar = c.c.a();
                } else {
                    String string = object.getString("title");
                    if (string == null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    JSONArray jSONArray = object.getJSONArray("items");
                    if (jSONArray != null) {
                        arrayList = new ArrayList();
                        for (Object obj2 : jSONArray) {
                            b bVar = null;
                            JSONObject jSONObject = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                            if (jSONObject != null) {
                                String string2 = jSONObject.getString("title");
                                if (string2 == null) {
                                    string2 = InitSecurityBridge.BLANK_STRING;
                                }
                                String string3 = jSONObject.getString("content");
                                if (string3 == null) {
                                    string3 = InitSecurityBridge.BLANK_STRING;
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
                obj = Result.constructor-impl(cVar);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                HashMap mapC = com.alibaba.sky.auth.user.pojo.a.c("OrderUsTaxDialogFragment", i.a.a(th2, new StringBuilder("parseUsTaxModel failed: ")), new Object[0]);
                mapC.put("print", th2.toString());
                mapC.put("tag", "UsTax_parseUsTaxModel");
                a aVar = OrderUsTaxDialogFragment.b;
                try {
                    ke.i.u("OrderJSONParseError", mapC);
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th3) {
                    Result.constructor-impl(kotlin.g.a(th3));
                }
            }
            c cVarA = c.c.a();
            if (Result.isFailure-impl(obj)) {
                obj = cVarA;
            }
            return (c) obj;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a;

        @NotNull
        public final String b;

        public b(@Nullable String str, @NotNull String str2) {
            this.a = str;
            this.b = str2;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1434695248") ? (String) iSurgeon.surgeon$dispatch("1434695248", new Object[]{this}) : this.b;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1738133073") ? (String) iSurgeon.surgeon$dispatch("-1738133073", new Object[]{this}) : this.a;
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
            return kotlin.jvm.internal.i.a(this.a, bVar.a) && kotlin.jvm.internal.i.a(this.b, bVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-676141845")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-676141845", new Object[]{this})).intValue();
            }
            String str = this.a;
            return this.b.hashCode() + ((str != null ? str.hashCode() : 0) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "727577209")) {
                return (String) iSurgeon.surgeon$dispatch("727577209", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("UsTaxItem(title=");
            sb.append(this.a);
            sb.append(", content=");
            return z0.b(sb, this.b, ')');
        }
    }

    public static final class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static final a c = new a();

        @NotNull
        public static final c d = new c(InitSecurityBridge.BLANK_STRING, EmptyList.INSTANCE);

        @NotNull
        public final String a;

        @NotNull
        public final Object b;

        public static final class a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final c a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1378100770") ? (c) iSurgeon.surgeon$dispatch("1378100770", new Object[]{this}) : c.d;
            }
        }

        public c(@NotNull String str, @NotNull List<b> list) {
            kotlin.jvm.internal.i.f(list, "items");
            this.a = str;
            this.b = list;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<com.aliexpress.android.order.ui.widget.OrderUsTaxDialogFragment$b>] */
        @NotNull
        public final List<b> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "965470680") ? (List) iSurgeon.surgeon$dispatch("965470680", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "354380425") ? (String) iSurgeon.surgeon$dispatch("354380425", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "886394138")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("886394138", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof c) {
                    c cVar = (c) obj;
                    if (this.a.equals(cVar.a) && kotlin.jvm.internal.i.a(this.b, cVar.b)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1413303087") ? ((Integer) iSurgeon.surgeon$dispatch("-1413303087", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1474876589")) {
                return (String) iSurgeon.surgeon$dispatch("-1474876589", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("UsTaxModel(title=");
            sb.append(this.a);
            sb.append(", items=");
            return anet.channel.session.h.c(sb, this.b, ')');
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
        c cVar = this.a;
        String string = context.getString(2131886725);
        kotlin.jvm.internal.i.e(string, "context.getString(R.string.aeai_order_us_tax_ok)");
        return b.b(context, cVar, string, OrderUsTaxDialogFragment$getCustomView$1.INSTANCE, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.order.ui.widget.OrderUsTaxDialogFragment$getCustomView$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m860invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m860invoke() {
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
        return InstrumentAPI.support(iSurgeon, "-471424070") ? (CharSequence) iSurgeon.surgeon$dispatch("-471424070", new Object[]{this}) : this.a.b();
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1539799456")) {
            iSurgeon.surgeon$dispatch("1539799456", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.a = b.e(arguments != null ? arguments.getString("om_data_for_dialog") : null);
    }
}
