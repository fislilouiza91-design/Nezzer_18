package com.aliexpress.android.order.ui;

import android.os.Build;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.widget.CountDownTextView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/order/ui/OrderPayRemindHolder;", "Lcom/aliexpress/android/order/ui/OrderBaseFloorHolder;", "Lcom/aliexpress/android/order/viewmodel/c0;", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderPayRemindHolder extends OrderBaseFloorHolder<com.aliexpress.android.order.viewmodel.c0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final TextView a;

    @NotNull
    public final CountDownTextView b;

    @NotNull
    public final CountDownTextView c;

    public OrderPayRemindHolder(@NotNull View view) {
        super(view);
        View viewFindViewById = view.findViewById(2131362046);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.aeai_status_title)");
        this.a = (TextView) viewFindViewById;
        Object objFindViewById = view.findViewById(2131362051);
        kotlin.jvm.internal.i.e(objFindViewById, "itemView.findViewById(R.id.aeai_tv_content_inner)");
        this.b = (CountDownTextView) objFindViewById;
        Object objFindViewById2 = view.findViewById(2131362052);
        kotlin.jvm.internal.i.e(objFindViewById2, "itemView.findViewById(R.id.aeai_tv_content_outer)");
        this.c = (CountDownTextView) objFindViewById2;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [android.view.View, com.aliexpress.android.order.ui.widget.CountDownTextView] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, android.widget.TextView, com.aliexpress.android.order.ui.widget.CountDownTextView] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.aliexpress.android.order.ui.OrderBaseFloorHolder
    public final void S(dt.a aVar) {
        CharSequence charSequenceFromHtml;
        final com.aliexpress.android.order.viewmodel.c0 c0Var = (com.aliexpress.android.order.viewmodel.c0) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-212398814")) {
            iSurgeon.surgeon$dispatch("-212398814", new Object[]{this, c0Var});
            return;
        }
        if (c0Var == null) {
            return;
        }
        String title = c0Var.getTitle();
        TextView textView = this.a;
        if (title == null || title.length() == 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(c0Var.getTitle());
        }
        boolean zS0 = c0Var.S0();
        ?? r5 = this.c;
        ?? r6 = this.b;
        if (!zS0) {
            r5.setVisibility(8);
            r5.stop();
            r6.setVisibility(0);
            r6.setEndTimeMills(c0Var.N0());
            r6.setShowType(1);
            r6.setDayPattern(c0Var.O0());
            r6.setTextTemplate(c0Var.P0());
            r6.setOnFinishListener(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderPayRemindHolder$onBindFloor$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m851invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m851invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "735670139")) {
                        iSurgeon2.surgeon$dispatch("735670139", new Object[]{this});
                    } else {
                        c0Var.T0();
                    }
                }
            });
            r6.start();
            return;
        }
        r6.setVisibility(0);
        r6.stop();
        String strP0 = c0Var.P0();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1189073336")) {
            charSequenceFromHtml = (CharSequence) iSurgeon2.surgeon$dispatch("1189073336", new Object[]{this, strP0});
        } else if (Build.VERSION.SDK_INT >= 24) {
            charSequenceFromHtml = Html.fromHtml(strP0, 0);
            kotlin.jvm.internal.i.e(charSequenceFromHtml, "{\n            Html.fromH…ML_MODE_LEGACY)\n        }");
        } else {
            charSequenceFromHtml = Html.fromHtml(strP0);
            kotlin.jvm.internal.i.e(charSequenceFromHtml, "{\n            Html.fromHtml(html)\n        }");
        }
        r6.setText(charSequenceFromHtml);
        r5.setVisibility(0);
        r5.setEndTimeMills(c0Var.N0());
        r5.setShowType(1);
        r5.setDayPattern(c0Var.O0());
        r5.setTextTemplate(null);
        r5.setOnFinishListener(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderPayRemindHolder$onBindFloor$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m850invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m850invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "606587420")) {
                    iSurgeon3.surgeon$dispatch("606587420", new Object[]{this});
                } else {
                    c0Var.T0();
                }
            }
        });
        r5.start();
    }
}
