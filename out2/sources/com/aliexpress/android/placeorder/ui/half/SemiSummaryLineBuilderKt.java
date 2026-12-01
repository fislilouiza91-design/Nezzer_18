package com.aliexpress.android.placeorder.ui.half;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.half.SemiSummaryData;
import com.aliexpress.android.placeorder.usecase.half.SummaryArrowDirection;
import com.aliexpress.android.placeorder.usecase.half.SummaryArrowSlot;
import com.aliexpress.android.placeorder.usecase.half.SummaryClickRole;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SemiSummaryLineBuilderKt {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[SummaryArrowSlot.values().length];
            iArr[SummaryArrowSlot.VISIBLE.ordinal()] = 1;
            iArr[SummaryArrowSlot.PLACEHOLDER.ordinal()] = 2;
            a = iArr;
            int[] iArr2 = new int[SummaryArrowDirection.values().length];
            iArr2[SummaryArrowDirection.UP.ordinal()] = 1;
            iArr2[SummaryArrowDirection.DOWN.ordinal()] = 2;
            b = iArr2;
        }
    }

    public static void a(LinearLayout linearLayout, SemiSummaryLineBuilderKt$buildSummaryLine$1 semiSummaryLineBuilderKt$buildSummaryLine$1, TextView textView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "6561886")) {
            iSurgeon.surgeon$dispatch("6561886", new Object[]{linearLayout, semiSummaryLineBuilderKt$buildSummaryLine$1, textView, view});
            return;
        }
        boolean z = linearLayout.getVisibility() == 0;
        if (z) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            linearLayout.removeAllViews();
            semiSummaryLineBuilderKt$buildSummaryLine$1.invoke();
        }
        textView.setText(qk.c.b(d(!z), textView));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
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
    public static final LinearLayout b(@NotNull Context context, @NotNull final SemiSummaryData.SummaryLine summaryLine, final int i, @NotNull final r rVar) throws NoWhenBranchMatchedException {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        char c;
        int i2;
        TextView textView;
        LinearLayout linearLayoutE;
        final LinearLayout linearLayout3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-369066826")) {
            return (LinearLayout) iSurgeon.surgeon$dispatch("-369066826", new Object[]{context, summaryLine, Integer.valueOf(i), rVar});
        }
        kotlin.jvm.internal.i.f(rVar, "renderContext");
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setId(2131366312);
        linearLayout4.setOrientation(1);
        linearLayout4.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout4.setPaddingRelative(0, l.h(com.aliexpress.android.placeorder.usecase.half.g.c(summaryLine.edgeInset), context), 0, l.h(com.aliexpress.android.placeorder.usecase.half.g.b(summaryLine.edgeInset), context));
        com.aliexpress.android.placeorder.usecase.half.f fVar = com.aliexpress.android.placeorder.usecase.half.f.a;
        boolean zC = fVar.c(summaryLine.foldItems);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "461813909")) {
            linearLayout = (LinearLayout) iSurgeon2.surgeon$dispatch("461813909", new Object[]{context, summaryLine, Boolean.valueOf(zC), Integer.valueOf(i), rVar});
        } else {
            int iH = l.h(12.0f, context);
            linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            linearLayout.setPaddingRelative(iH, 0, iH, 0);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-110503958")) {
                linearLayout2 = (LinearLayout) iSurgeon3.surgeon$dispatch("-110503958", new Object[]{context, summaryLine, Integer.valueOf(i), rVar});
                c = 1;
            } else {
                linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                SemiSummaryData.LineBlock lineBlock = summaryLine.title;
                if (lineBlock != null) {
                    LinearLayout linearLayoutE2 = l.e(context, lineBlock);
                    linearLayout2.addView(linearLayoutE2);
                    c = 1;
                    if (com.aliexpress.android.placeorder.usecase.half.g.f(lineBlock.schema) == SummaryClickRole.JUMP) {
                        h.c(linearLayoutE2, lineBlock, summaryLine, i, rVar.b());
                    }
                } else {
                    c = 1;
                }
                SemiSummaryData.LineBlock lineBlock2 = summaryLine.subTitle;
                if (lineBlock2 != null) {
                    LinearLayout linearLayoutE3 = l.e(context, lineBlock2);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.topMargin = l.i(2, context);
                    layoutParams.setMarginEnd(l.i(12, context));
                    kotlin.l lVar = kotlin.l.a;
                    linearLayout2.addView(linearLayoutE3, layoutParams);
                    if (com.aliexpress.android.placeorder.usecase.half.g.f(lineBlock2.schema) == SummaryClickRole.JUMP) {
                        h.c(linearLayoutE3, lineBlock2, summaryLine, i, rVar.b());
                    }
                }
            }
            linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
            SemiSummaryData.LineBlock lineBlock3 = summaryLine.content;
            if (lineBlock3 != null) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1853794350")) {
                    Object[] objArr = new Object[2];
                    objArr[0] = context;
                    objArr[c] = lineBlock3;
                    linearLayoutE = (LinearLayout) iSurgeon4.surgeon$dispatch("1853794350", objArr);
                } else {
                    linearLayoutE = l.e(context, lineBlock3);
                    linearLayoutE.setId(2131366310);
                    linearLayoutE.setGravity(8388629);
                    linearLayoutE.setPaddingRelative(0, 0, l.h(8.0f, context), 0);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.setMarginStart(l.i(4, context));
                    linearLayoutE.setLayoutParams(layoutParams2);
                }
                linearLayout.addView(linearLayoutE);
                if (com.aliexpress.android.placeorder.usecase.half.g.e(lineBlock3.schema, zC) == SummaryClickRole.JUMP) {
                    h.c(linearLayoutE, lineBlock3, summaryLine, i, rVar.b());
                }
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-882037292")) {
                Boolean boolValueOf = Boolean.valueOf(zC);
                Object[] objArr2 = new Object[3];
                objArr2[0] = context;
                objArr2[c] = summaryLine;
                objArr2[2] = boolValueOf;
                textView = (TextView) iSurgeon5.surgeon$dispatch("-882037292", objArr2);
            } else {
                SemiSummaryData.LineBlock lineBlock4 = summaryLine.content;
                String strB = fVar.i(lineBlock4 != null ? lineBlock4.style : null).b();
                SummaryArrowSlot summaryArrowSlotD = com.aliexpress.android.placeorder.usecase.half.g.d(zC);
                TextView textViewB = c90.b.b(context);
                textViewB.setId(2131366311);
                textViewB.setLayoutParams(new LinearLayout.LayoutParams(l.h(16.0f, context), -2));
                textViewB.setGravity(17);
                textViewB.setPaddingRelative(0, 0, 0, 0);
                textViewB.setTextSize(1, 16.0f);
                try {
                    textViewB.setTextColor(Color.parseColor(strB));
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
                textViewB.setText(qk.c.a(d(false), context));
                int i3 = a.a[summaryArrowSlotD.ordinal()];
                if (i3 == 1) {
                    i2 = 0;
                } else {
                    if (i3 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i2 = 4;
                }
                textViewB.setVisibility(i2);
                textView = textViewB;
            }
            linearLayout.addView(textView);
        }
        linearLayout4.addView(linearLayout);
        if (zC) {
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1208095837")) {
                linearLayout3 = (LinearLayout) iSurgeon6.surgeon$dispatch("-1208095837", new Object[]{context});
            } else {
                LinearLayout linearLayout5 = new LinearLayout(context);
                linearLayout5.setId(2131366309);
                linearLayout5.setOrientation(1);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams3.topMargin = l.i(8, context);
                linearLayout5.setLayoutParams(layoutParams3);
                linearLayout5.setVisibility(8);
                try {
                    linearLayout5.setBackgroundColor(Color.parseColor("#F5F5F5"));
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th2) {
                    Result.constructor-impl(kotlin.g.a(th2));
                }
                linearLayout3 = linearLayout5;
            }
            linearLayout4.addView(linearLayout3);
            kv1.a<kotlin.l> aVar = new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.ui.half.SemiSummaryLineBuilderKt$buildSummaryLine$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m896invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m896invoke() {
                    ISurgeon iSurgeon7 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon7, "1601764929")) {
                        iSurgeon7.surgeon$dispatch("1601764929", new Object[]{this});
                    } else {
                        SemiSummaryLineBuilderKt.c(linearLayout3, summaryLine, i, rVar);
                    }
                }
            };
            ISurgeon iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "153269436")) {
                iSurgeon7.surgeon$dispatch("153269436", new Object[]{linearLayout, linearLayout3, aVar});
            } else {
                kotlin.jvm.internal.i.f(linearLayout, "mainRow");
                kotlin.jvm.internal.i.f(linearLayout3, "foldArea");
                TextView textView2 = (TextView) linearLayout.findViewById(2131366311);
                if (textView2 != null) {
                    n nVar = new n(linearLayout3, aVar, textView2, 0);
                    textView2.setOnClickListener(nVar);
                    View viewFindViewById = linearLayout.findViewById(2131366310);
                    if (viewFindViewById != null) {
                        viewFindViewById.setOnClickListener(nVar);
                    }
                }
            }
        }
        h.d(linearLayout4, summaryLine);
        return linearLayout4;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.aliexpress.android.placeorder.ui.half.SemiSummaryLineBuilderKt$rebuildFoldChildren$1$1] */
    public static final void c(@NotNull LinearLayout linearLayout, @NotNull final SemiSummaryData.SummaryLine summaryLine, int i, @NotNull final r rVar) {
        List<SemiSummaryData.SummaryLine> list;
        SemiSummaryData.PromoCodeDTO promoCodeDTO;
        int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "698370487")) {
            iSurgeon.surgeon$dispatch("698370487", new Object[]{linearLayout, summaryLine, Integer.valueOf(i), rVar});
            return;
        }
        kotlin.jvm.internal.i.f(linearLayout, "foldArea");
        kotlin.jvm.internal.i.f(summaryLine, "line");
        kotlin.jvm.internal.i.f(rVar, "renderContext");
        SemiSummaryData.FoldItems foldItems = summaryLine.foldItems;
        if (foldItems != null && (promoCodeDTO = foldItems.promoCodeDTO) != null) {
            l.c(linearLayout, promoCodeDTO, rVar.a(), new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.placeorder.ui.half.SemiSummaryLineBuilderKt$rebuildFoldChildren$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull String str) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1830358541")) {
                        iSurgeon2.surgeon$dispatch("-1830358541", new Object[]{this, str});
                    } else {
                        kotlin.jvm.internal.i.f(str, "code");
                        rVar.c().invoke(str, summaryLine.type);
                    }
                }
            });
            return;
        }
        Context context = linearLayout.getContext();
        SemiSummaryData.FoldItems foldItems2 = summaryLine.foldItems;
        if (foldItems2 == null || (list = foldItems2.lines) == null) {
            return;
        }
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            SemiSummaryData.SummaryLine summaryLine2 = (SemiSummaryData.SummaryLine) obj;
            kotlin.jvm.internal.i.e(context, "context");
            kotlin.jvm.internal.i.e(summaryLine2, "child");
            linearLayout.addView(b(context, summaryLine2, ((i + 1) * 100) + i2 + 1, rVar));
            i2 = i3;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final int d(boolean z) throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "565809708")) {
            return ((Integer) iSurgeon.surgeon$dispatch("565809708", new Object[]{Boolean.valueOf(z)})).intValue();
        }
        int i = a.b[com.aliexpress.android.placeorder.usecase.half.f.a.a(z).ordinal()];
        if (i == 1) {
            return 2131888250;
        }
        if (i == 2) {
            return 2131888233;
        }
        throw new NoWhenBranchMatchedException();
    }
}
