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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f24519b;

        static {
            int[] iArr = new int[SummaryArrowSlot.values().length];
            iArr[SummaryArrowSlot.VISIBLE.ordinal()] = 1;
            iArr[SummaryArrowSlot.PLACEHOLDER.ordinal()] = 2;
            f24518a = iArr;
            int[] iArr2 = new int[SummaryArrowDirection.values().length];
            iArr2[SummaryArrowDirection.UP.ordinal()] = 1;
            iArr2[SummaryArrowDirection.DOWN.ordinal()] = 2;
            f24519b = iArr2;
        }
    }

    public static void a(LinearLayout linearLayout, SemiSummaryLineBuilderKt$buildSummaryLine$1 semiSummaryLineBuilderKt$buildSummaryLine$1, TextView textView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "6561886")) {
            iSurgeon.surgeon$dispatch("6561886", new Object[]{linearLayout, semiSummaryLineBuilderKt$buildSummaryLine$1, textView, view});
            return;
        }
        boolean z12 = linearLayout.getVisibility() == 0;
        if (z12) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            linearLayout.removeAllViews();
            semiSummaryLineBuilderKt$buildSummaryLine$1.invoke();
        }
        textView.setText(qk.c.b(d(!z12), textView));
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
    public static final LinearLayout b(@NotNull Context context, @NotNull final SemiSummaryData.SummaryLine summaryLine, final int i12, @NotNull final r renderContext) {
        LinearLayout mainRow;
        LinearLayout linearLayout;
        char c12;
        int i13;
        TextView textView;
        LinearLayout linearLayoutE;
        final LinearLayout foldArea;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-369066826")) {
            return (LinearLayout) iSurgeon.surgeon$dispatch("-369066826", new Object[]{context, summaryLine, Integer.valueOf(i12), renderContext});
        }
        kotlin.jvm.internal.i.f(renderContext, "renderContext");
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setId(2131366312);
        linearLayout2.setOrientation(1);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout2.setPaddingRelative(0, l.h(com.aliexpress.android.placeorder.usecase.half.g.c(summaryLine.edgeInset), context), 0, l.h(com.aliexpress.android.placeorder.usecase.half.g.b(summaryLine.edgeInset), context));
        com.aliexpress.android.placeorder.usecase.half.f fVar = com.aliexpress.android.placeorder.usecase.half.f.f24822a;
        boolean zC = fVar.c(summaryLine.foldItems);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "461813909")) {
            mainRow = (LinearLayout) iSurgeon2.surgeon$dispatch("461813909", new Object[]{context, summaryLine, Boolean.valueOf(zC), Integer.valueOf(i12), renderContext});
        } else {
            int iH = l.h(12.0f, context);
            mainRow = new LinearLayout(context);
            mainRow.setOrientation(0);
            mainRow.setGravity(16);
            mainRow.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            mainRow.setPaddingRelative(iH, 0, iH, 0);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-110503958")) {
                linearLayout = (LinearLayout) iSurgeon3.surgeon$dispatch("-110503958", new Object[]{context, summaryLine, Integer.valueOf(i12), renderContext});
                c12 = 1;
            } else {
                linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                SemiSummaryData.LineBlock lineBlock = summaryLine.title;
                if (lineBlock != null) {
                    LinearLayout linearLayoutE2 = l.e(context, lineBlock);
                    linearLayout.addView(linearLayoutE2);
                    c12 = 1;
                    if (com.aliexpress.android.placeorder.usecase.half.g.f(lineBlock.schema) == SummaryClickRole.JUMP) {
                        h.c(linearLayoutE2, lineBlock, summaryLine, i12, renderContext.b());
                    }
                } else {
                    c12 = 1;
                }
                SemiSummaryData.LineBlock lineBlock2 = summaryLine.subTitle;
                if (lineBlock2 != null) {
                    LinearLayout linearLayoutE3 = l.e(context, lineBlock2);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.topMargin = l.i(2, context);
                    layoutParams.setMarginEnd(l.i(12, context));
                    kotlin.l lVar = kotlin.l.f58020a;
                    linearLayout.addView(linearLayoutE3, layoutParams);
                    if (com.aliexpress.android.placeorder.usecase.half.g.f(lineBlock2.schema) == SummaryClickRole.JUMP) {
                        h.c(linearLayoutE3, lineBlock2, summaryLine, i12, renderContext.b());
                    }
                }
            }
            mainRow.addView(linearLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
            SemiSummaryData.LineBlock lineBlock3 = summaryLine.content;
            if (lineBlock3 != null) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1853794350")) {
                    Object[] objArr = new Object[2];
                    objArr[0] = context;
                    objArr[c12] = lineBlock3;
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
                mainRow.addView(linearLayoutE);
                if (com.aliexpress.android.placeorder.usecase.half.g.e(lineBlock3.schema, zC) == SummaryClickRole.JUMP) {
                    h.c(linearLayoutE, lineBlock3, summaryLine, i12, renderContext.b());
                }
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-882037292")) {
                Boolean boolValueOf = Boolean.valueOf(zC);
                Object[] objArr2 = new Object[3];
                objArr2[0] = context;
                objArr2[c12] = summaryLine;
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
                    Result.m197constructorimpl(kotlin.l.f58020a);
                } catch (Throwable th2) {
                    Result.m197constructorimpl(kotlin.g.a(th2));
                }
                textViewB.setText(qk.c.a(d(false), context));
                int i14 = a.f24518a[summaryArrowSlotD.ordinal()];
                if (i14 == 1) {
                    i13 = 0;
                } else {
                    if (i14 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i13 = 4;
                }
                textViewB.setVisibility(i13);
                textView = textViewB;
            }
            mainRow.addView(textView);
        }
        linearLayout2.addView(mainRow);
        if (zC) {
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1208095837")) {
                foldArea = (LinearLayout) iSurgeon6.surgeon$dispatch("-1208095837", new Object[]{context});
            } else {
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setId(2131366309);
                linearLayout3.setOrientation(1);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams3.topMargin = l.i(8, context);
                linearLayout3.setLayoutParams(layoutParams3);
                linearLayout3.setVisibility(8);
                try {
                    linearLayout3.setBackgroundColor(Color.parseColor("#F5F5F5"));
                    Result.m197constructorimpl(kotlin.l.f58020a);
                } catch (Throwable th3) {
                    Result.m197constructorimpl(kotlin.g.a(th3));
                }
                foldArea = linearLayout3;
            }
            linearLayout2.addView(foldArea);
            kv1.a<kotlin.l> aVar = new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.ui.half.SemiSummaryLineBuilderKt$buildSummaryLine$1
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
                    ISurgeon iSurgeon7 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon7, "1601764929")) {
                        iSurgeon7.surgeon$dispatch("1601764929", new Object[]{this});
                    } else {
                        SemiSummaryLineBuilderKt.c(foldArea, summaryLine, i12, renderContext);
                    }
                }
            };
            ISurgeon iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "153269436")) {
                iSurgeon7.surgeon$dispatch("153269436", new Object[]{mainRow, foldArea, aVar});
            } else {
                kotlin.jvm.internal.i.f(mainRow, "mainRow");
                kotlin.jvm.internal.i.f(foldArea, "foldArea");
                TextView textView2 = (TextView) mainRow.findViewById(2131366311);
                if (textView2 != null) {
                    n nVar = new n(foldArea, aVar, textView2, 0);
                    textView2.setOnClickListener(nVar);
                    View viewFindViewById = mainRow.findViewById(2131366310);
                    if (viewFindViewById != null) {
                        viewFindViewById.setOnClickListener(nVar);
                    }
                }
            }
        }
        h.d(linearLayout2, summaryLine);
        return linearLayout2;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.aliexpress.android.placeorder.ui.half.SemiSummaryLineBuilderKt$rebuildFoldChildren$1$1] */
    public static final void c(@NotNull LinearLayout foldArea, @NotNull final SemiSummaryData.SummaryLine line, int i12, @NotNull final r renderContext) {
        List<SemiSummaryData.SummaryLine> list;
        SemiSummaryData.PromoCodeDTO promoCodeDTO;
        int i13 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "698370487")) {
            iSurgeon.surgeon$dispatch("698370487", new Object[]{foldArea, line, Integer.valueOf(i12), renderContext});
            return;
        }
        kotlin.jvm.internal.i.f(foldArea, "foldArea");
        kotlin.jvm.internal.i.f(line, "line");
        kotlin.jvm.internal.i.f(renderContext, "renderContext");
        SemiSummaryData.FoldItems foldItems = line.foldItems;
        if (foldItems != null && (promoCodeDTO = foldItems.promoCodeDTO) != null) {
            l.c(foldArea, promoCodeDTO, renderContext.a(), new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.placeorder.ui.half.SemiSummaryLineBuilderKt$rebuildFoldChildren$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1830358541")) {
                        iSurgeon2.surgeon$dispatch("-1830358541", new Object[]{this, code});
                    } else {
                        kotlin.jvm.internal.i.f(code, "code");
                        renderContext.c().mo0invoke(code, line.type);
                    }
                }
            });
            return;
        }
        Context context = foldArea.getContext();
        SemiSummaryData.FoldItems foldItems2 = line.foldItems;
        if (foldItems2 == null || (list = foldItems2.lines) == null) {
            return;
        }
        for (Object obj : list) {
            int i14 = i13 + 1;
            if (i13 < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            SemiSummaryData.SummaryLine child = (SemiSummaryData.SummaryLine) obj;
            kotlin.jvm.internal.i.e(context, "context");
            kotlin.jvm.internal.i.e(child, "child");
            foldArea.addView(b(context, child, ((i12 + 1) * 100) + i13 + 1, renderContext));
            i13 = i14;
        }
    }

    public static final int d(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "565809708")) {
            return ((Integer) iSurgeon.surgeon$dispatch("565809708", new Object[]{Boolean.valueOf(z12)})).intValue();
        }
        int i12 = a.f24519b[com.aliexpress.android.placeorder.usecase.half.f.f24822a.a(z12).ordinal()];
        if (i12 == 1) {
            return 2131888250;
        }
        if (i12 == 2) {
            return 2131888233;
        }
        throw new NoWhenBranchMatchedException();
    }
}
