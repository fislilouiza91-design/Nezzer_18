package com.aliexpress.android.moduleaidetail.ui.headerimage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.felin.optional.draweetext.DraweeTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.bottombar.z0;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.placeorder.biz.components.order_total.galaxy.OrderTotalViewModel;
import com.aliexpress.module.placeorder.biz.pojo.Content;
import com.aliexpress.service.nav.Nav;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/headerimage/AIGuideSummaryPageView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "La60/c$a;", "item", "Lkotlin/Function0;", "Lkotlin/l;", "onClick", "bindData", "(La60/c$a;Lkv1/a;)V", "Companion", "a", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AIGuideSummaryPageView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public final DraweeTextView a;

    @NotNull
    public final TextView b;

    @NotNull
    public final LinearLayout c;

    /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.ui.headerimage.AIGuideSummaryPageView$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final String a(@NotNull a60.c.a.C0000a c0000a) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1536884953")) {
                return (String) iSurgeon.surgeon$dispatch("-1536884953", new Object[]{this, c0000a});
            }
            kotlin.jvm.internal.i.f(c0000a, "factor");
            String strC = c0000a.c();
            return strC.length() == 0 ? c0000a.a() : strC;
        }

        @JvmStatic
        public final boolean b(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1315739941")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1315739941", new Object[]{this, Integer.valueOf(i)})).booleanValue();
            }
            return i == 1;
        }

        @JvmStatic
        public final boolean c(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1021530417")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1021530417", new Object[]{this, str})).booleanValue();
            }
            kotlin.jvm.internal.i.f(str, "actionTarget");
            return str.length() > 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGuideSummaryPageView(@NotNull Context context) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        LayoutInflater.from(context).inflate(2131559576, (ViewGroup) this, true);
        DraweeTextView draweeTextViewFindViewById = findViewById(2131362169);
        kotlin.jvm.internal.i.e(draweeTextViewFindViewById, "findViewById(R.id.ai_guide_title)");
        this.a = draweeTextViewFindViewById;
        View viewFindViewById = findViewById(2131362168);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.ai_guide_subtitle)");
        this.b = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131362167);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.ai_guide_factors_container)");
        this.c = (LinearLayout) viewFindViewById2;
        setClickable(false);
    }

    public static void a(kv1.a aVar, AIGuideSummaryPageView aIGuideSummaryPageView, String str, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-833650801")) {
            iSurgeon.surgeon$dispatch("-833650801", new Object[]{aVar, aIGuideSummaryPageView, str, view});
            return;
        }
        kotlin.jvm.internal.i.f(str, "$actionTarget");
        if (aVar != null) {
            aVar.invoke();
        }
        Nav.d(aIGuideSummaryPageView.getContext()).z(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void bindData$default(AIGuideSummaryPageView aIGuideSummaryPageView, a60.c.a aVar, kv1.a aVar2, int i, Object obj) throws Throwable {
        if ((i & 2) != 0) {
            aVar2 = null;
        }
        aIGuideSummaryPageView.bindData(aVar, aVar2);
    }

    @JvmStatic
    @NotNull
    public static final String selectFactorDisplayText(@NotNull a60.c.a.C0000a c0000a) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "975171103") ? (String) iSurgeon.surgeon$dispatch("975171103", new Object[]{c0000a}) : INSTANCE.a(c0000a);
    }

    @JvmStatic
    public static final boolean shouldCenterVertically(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1276173869") ? ((Boolean) iSurgeon.surgeon$dispatch("-1276173869", new Object[]{Integer.valueOf(i)})).booleanValue() : INSTANCE.b(i);
    }

    @JvmStatic
    public static final boolean shouldEnableClick(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1453307335") ? ((Boolean) iSurgeon.surgeon$dispatch("1453307335", new Object[]{str})).booleanValue() : INSTANCE.c(str);
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, ImageSpan imageSpan, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1677712710")) {
            iSurgeon.surgeon$dispatch("-1677712710", new Object[]{this, spannableStringBuilder, imageSpan, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            spannableStringBuilder.setSpan(new d50.c(imageSpan.getSource(), i, i2), spannableStringBuilder.getSpanStart(imageSpan), spannableStringBuilder.getSpanEnd(imageSpan), spannableStringBuilder.getSpanFlags(imageSpan));
            spannableStringBuilder.removeSpan(imageSpan);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:44:0x0103  */
    /* JADX WARN: Code duplicated, block: B:47:0x0124  */
    /* JADX WARN: Code duplicated, block: B:48:0x0127  */
    /* JADX WARN: Code duplicated, block: B:52:0x016c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0174  */
    /* JADX WARN: Code duplicated, block: B:56:0x0186  */
    /* JADX WARN: Code duplicated, block: B:58:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:61:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:63:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:65:0x01df  */
    /* JADX WARN: Code duplicated, block: B:66:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:68:0x022c  */
    /* JADX WARN: Code duplicated, block: B:72:0x027d  */
    /* JADX WARN: Code duplicated, block: B:78:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:88:0x02b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0293 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x02a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0280 A[SYNTHETIC] */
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
    public final void bindData(@NotNull a60.c.a item, @Nullable final kv1.a<kotlin.l> onClick) throws Throwable {
        char c;
        Object obj;
        Object obj2;
        CharSequence charSequence;
        int i;
        int length;
        TextView textView;
        LinearLayout linearLayout;
        int i2;
        int i3;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int dimensionPixelSize3;
        int dimensionPixelSize4;
        Iterator it;
        int i4;
        Object next;
        int i5;
        List list;
        ISurgeon iSurgeon;
        Throwable th;
        char c2;
        LinearLayout linearLayout2;
        int i6;
        int i7;
        a60.c.a.C0000a c0000a;
        ISurgeon iSurgeon2;
        LinearLayout linearLayout3;
        View remoteImageView;
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        final AIGuideSummaryPageView aIGuideSummaryPageView = this;
        char c3 = 4;
        final int i8 = 0;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "803140276")) {
            iSurgeon3.surgeon$dispatch("803140276", new Object[]{aIGuideSummaryPageView, item, onClick});
            return;
        }
        kotlin.jvm.internal.i.f(item, "item");
        final String strA = item.a();
        ISurgeon iSurgeon4 = $surgeonFlag;
        Throwable th2 = null;
        if (InstrumentAPI.support(iSurgeon4, "979302801")) {
            iSurgeon4.surgeon$dispatch("979302801", new Object[]{aIGuideSummaryPageView, strA, onClick});
        } else if (INSTANCE.c(strA)) {
            aIGuideSummaryPageView.setClickable(true);
            aIGuideSummaryPageView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i8) {
                        case 0:
                            AIGuideSummaryPageView.a((kv1.a) onClick, (AIGuideSummaryPageView) aIGuideSummaryPageView, (String) strA, view);
                            break;
                        default:
                            com.aliexpress.module.placeorder.biz.components_v2.order_total.galaxy.a.a.b((OrderTotalViewModel) onClick, (Content) aIGuideSummaryPageView, (com.aliexpress.module.placeorder.biz.components_v2.order_total.galaxy.a) strA, view);
                            break;
                    }
                }
            });
        } else {
            aIGuideSummaryPageView.setOnClickListener(null);
            aIGuideSummaryPageView.setClickable(false);
        }
        String strD = item.d();
        ISurgeon iSurgeon5 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon5, "1093649860");
        DraweeTextView draweeTextView = aIGuideSummaryPageView.a;
        if (!zSupport) {
            if (strD.length() == 0) {
                charSequence = InitSecurityBridge.BLANK_STRING;
            } else {
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z0.a.a(strD));
                    ImageSpan[] imageSpanArr = (ImageSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ImageSpan.class);
                    kotlin.jvm.internal.i.e(imageSpanArr, "images");
                    for (ImageSpan imageSpan : imageSpanArr) {
                        kotlin.jvm.internal.i.e(imageSpan, "image");
                        c = 3;
                        try {
                            aIGuideSummaryPageView.b(spannableStringBuilder, imageSpan, draweeTextView.getLineHeight(), draweeTextView.getLineHeight());
                        } catch (Throwable th3) {
                            th = th3;
                            obj = Result.constructor-impl(kotlin.g.a(th));
                            obj2 = strD;
                            if (!Result.isFailure-impl(obj)) {
                                obj2 = obj;
                            }
                            charSequence = (CharSequence) obj2;
                            draweeTextView.setText(charSequence);
                            if (item.d().length() == 0) {
                                i = 8;
                            } else {
                                i = 0;
                            }
                            draweeTextView.setVisibility(i);
                            length = item.c().length();
                            textView = aIGuideSummaryPageView.b;
                            if (length == 0) {
                                textView.setVisibility(8);
                            } else {
                                textView.setText(item.c());
                                textView.setVisibility(0);
                            }
                            linearLayout = aIGuideSummaryPageView.c;
                            linearLayout.removeAllViews();
                            i2 = 16;
                            if (INSTANCE.b(item.b().size())) {
                                i3 = 16;
                            } else {
                                i3 = 0;
                            }
                            linearLayout.setGravity(i3);
                            dimensionPixelSize = aIGuideSummaryPageView.getResources().getDimensionPixelSize(2131165363);
                            dimensionPixelSize2 = aIGuideSummaryPageView.getResources().getDimensionPixelSize(2131165366);
                            dimensionPixelSize3 = aIGuideSummaryPageView.getResources().getDimensionPixelSize(2131165362);
                            dimensionPixelSize4 = aIGuideSummaryPageView.getResources().getDimensionPixelSize(2131165364);
                            it = kotlin.collections.y.z(item.b(), 2).iterator();
                            i4 = 0;
                            while (it.hasNext()) {
                                next = it.next();
                                i5 = i4 + 1;
                                if (i4 < 0) {
                                    Throwable th4 = th2;
                                    kotlin.collections.r.l();
                                    throw th4;
                                }
                                list = (List) next;
                                iSurgeon = $surgeonFlag;
                                th = th2;
                                c2 = 2;
                                if (InstrumentAPI.support(iSurgeon, "-1624280217")) {
                                    Integer numValueOf = Integer.valueOf(dimensionPixelSize);
                                    Integer numValueOf2 = Integer.valueOf(dimensionPixelSize3);
                                    Integer numValueOf3 = Integer.valueOf(dimensionPixelSize4);
                                    Object[] objArr = new Object[5];
                                    objArr[i8] = aIGuideSummaryPageView;
                                    objArr[1] = list;
                                    objArr[2] = numValueOf;
                                    objArr[c] = numValueOf2;
                                    objArr[c3] = numValueOf3;
                                    linearLayout2 = (LinearLayout) iSurgeon.surgeon$dispatch("-1624280217", objArr);
                                } else {
                                    linearLayout2 = new LinearLayout(aIGuideSummaryPageView.getContext());
                                    linearLayout2.setOrientation(i8);
                                    linearLayout2.setGravity(i2);
                                    i6 = 0;
                                    for (Object obj3 : list) {
                                        i7 = i6 + 1;
                                        if (i6 < 0) {
                                            kotlin.collections.r.l();
                                            throw th;
                                        }
                                        c0000a = (a60.c.a.C0000a) obj3;
                                        iSurgeon2 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon2, "132595923")) {
                                            Integer numValueOf4 = Integer.valueOf(dimensionPixelSize);
                                            Integer numValueOf5 = Integer.valueOf(dimensionPixelSize4);
                                            Object[] objArr2 = new Object[4];
                                            objArr2[0] = this;
                                            objArr2[1] = c0000a;
                                            objArr2[c2] = numValueOf4;
                                            objArr2[c] = numValueOf5;
                                            linearLayout3 = (LinearLayout) iSurgeon2.surgeon$dispatch("132595923", objArr2);
                                        } else {
                                            linearLayout3 = new LinearLayout(getContext());
                                            linearLayout3.setOrientation(0);
                                            linearLayout3.setGravity(16);
                                            remoteImageView = new RemoteImageView(linearLayout3.getContext());
                                            remoteImageView.setLayoutParams(new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize));
                                            if (c0000a.b().length() > 0) {
                                                remoteImageView.load(c0000a.b());
                                            }
                                            linearLayout3.addView(remoteImageView);
                                            TextView textView2 = new TextView(linearLayout3.getContext());
                                            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                                            layoutParams3.setMarginStart(dimensionPixelSize4);
                                            textView2.setLayoutParams(layoutParams3);
                                            textView2.setMaxLines(2);
                                            textView2.setEllipsize(TextUtils.TruncateAt.END);
                                            textView2.setTextSize(12.0f);
                                            textView2.setTextColor(-15132391);
                                            textView2.setText(INSTANCE.a(c0000a));
                                            linearLayout3.addView(textView2);
                                        }
                                        layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
                                        if (i6 > 0) {
                                            layoutParams.setMarginStart(dimensionPixelSize3);
                                        }
                                        linearLayout2.addView(linearLayout3, layoutParams);
                                        i6 = i7;
                                        it = it;
                                        dimensionPixelSize = dimensionPixelSize;
                                        c2 = 2;
                                    }
                                }
                                Iterator it2 = it;
                                int i9 = dimensionPixelSize;
                                layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                                if (i4 > 0) {
                                    layoutParams2.topMargin = dimensionPixelSize2;
                                }
                                linearLayout.addView(linearLayout2, layoutParams2);
                                aIGuideSummaryPageView = this;
                                i4 = i5;
                                th2 = th;
                                it = it2;
                                dimensionPixelSize = i9;
                                c3 = 4;
                                i8 = 0;
                                i2 = 16;
                            }
                        }
                    }
                    c = 3;
                    obj = Result.constructor-impl(spannableStringBuilder);
                } catch (Throwable th5) {
                    th = th5;
                    c = 3;
                }
                obj2 = strD;
                if (!Result.isFailure-impl(obj)) {
                    obj2 = obj;
                }
                charSequence = (CharSequence) obj2;
            }
            draweeTextView.setText(charSequence);
            if (item.d().length() == 0) {
                i = 8;
            } else {
                i = 0;
            }
            draweeTextView.setVisibility(i);
            length = item.c().length();
            textView = aIGuideSummaryPageView.b;
            if (length == 0) {
                textView.setVisibility(8);
            } else {
                textView.setText(item.c());
                textView.setVisibility(0);
            }
            linearLayout = aIGuideSummaryPageView.c;
            linearLayout.removeAllViews();
            i2 = 16;
            if (INSTANCE.b(item.b().size())) {
                i3 = 16;
            } else {
                i3 = 0;
            }
            linearLayout.setGravity(i3);
            dimensionPixelSize = aIGuideSummaryPageView.getResources().getDimensionPixelSize(2131165363);
            dimensionPixelSize2 = aIGuideSummaryPageView.getResources().getDimensionPixelSize(2131165366);
            dimensionPixelSize3 = aIGuideSummaryPageView.getResources().getDimensionPixelSize(2131165362);
            dimensionPixelSize4 = aIGuideSummaryPageView.getResources().getDimensionPixelSize(2131165364);
            it = kotlin.collections.y.z(item.b(), 2).iterator();
            i4 = 0;
            while (it.hasNext()) {
                next = it.next();
                i5 = i4 + 1;
                if (i4 < 0) {
                    Throwable th6 = th2;
                    kotlin.collections.r.l();
                    throw th6;
                }
                list = (List) next;
                iSurgeon = $surgeonFlag;
                th = th2;
                c2 = 2;
                if (InstrumentAPI.support(iSurgeon, "-1624280217")) {
                    Integer numValueOf6 = Integer.valueOf(dimensionPixelSize);
                    Integer numValueOf7 = Integer.valueOf(dimensionPixelSize3);
                    Integer numValueOf8 = Integer.valueOf(dimensionPixelSize4);
                    Object[] objArr3 = new Object[5];
                    objArr3[i8] = aIGuideSummaryPageView;
                    objArr3[1] = list;
                    objArr3[2] = numValueOf6;
                    objArr3[c] = numValueOf7;
                    objArr3[c3] = numValueOf8;
                    linearLayout2 = (LinearLayout) iSurgeon.surgeon$dispatch("-1624280217", objArr3);
                } else {
                    linearLayout2 = new LinearLayout(aIGuideSummaryPageView.getContext());
                    linearLayout2.setOrientation(i8);
                    linearLayout2.setGravity(i2);
                    i6 = 0;
                    while (r7.hasNext()) {
                        i7 = i6 + 1;
                        if (i6 < 0) {
                            kotlin.collections.r.l();
                            throw th;
                        }
                        c0000a = (a60.c.a.C0000a) obj3;
                        iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "132595923")) {
                            Integer numValueOf9 = Integer.valueOf(dimensionPixelSize);
                            Integer numValueOf10 = Integer.valueOf(dimensionPixelSize4);
                            Object[] objArr4 = new Object[4];
                            objArr4[0] = this;
                            objArr4[1] = c0000a;
                            objArr4[c2] = numValueOf9;
                            objArr4[c] = numValueOf10;
                            linearLayout3 = (LinearLayout) iSurgeon2.surgeon$dispatch("132595923", objArr4);
                        } else {
                            linearLayout3 = new LinearLayout(getContext());
                            linearLayout3.setOrientation(0);
                            linearLayout3.setGravity(16);
                            remoteImageView = new RemoteImageView(linearLayout3.getContext());
                            remoteImageView.setLayoutParams(new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize));
                            if (c0000a.b().length() > 0) {
                                remoteImageView.load(c0000a.b());
                            }
                            linearLayout3.addView(remoteImageView);
                            TextView textView3 = new TextView(linearLayout3.getContext());
                            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                            layoutParams4.setMarginStart(dimensionPixelSize4);
                            textView3.setLayoutParams(layoutParams4);
                            textView3.setMaxLines(2);
                            textView3.setEllipsize(TextUtils.TruncateAt.END);
                            textView3.setTextSize(12.0f);
                            textView3.setTextColor(-15132391);
                            textView3.setText(INSTANCE.a(c0000a));
                            linearLayout3.addView(textView3);
                        }
                        layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
                        if (i6 > 0) {
                            layoutParams.setMarginStart(dimensionPixelSize3);
                        }
                        linearLayout2.addView(linearLayout3, layoutParams);
                        i6 = i7;
                        it = it;
                        dimensionPixelSize = dimensionPixelSize;
                        c2 = 2;
                    }
                }
                Iterator it3 = it;
                int i11 = dimensionPixelSize;
                layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                if (i4 > 0) {
                    layoutParams2.topMargin = dimensionPixelSize2;
                }
                linearLayout.addView(linearLayout2, layoutParams2);
                aIGuideSummaryPageView = this;
                i4 = i5;
                th2 = th;
                it = it3;
                dimensionPixelSize = i11;
                c3 = 4;
                i8 = 0;
                i2 = 16;
            }
        }
        charSequence = (CharSequence) iSurgeon5.surgeon$dispatch("1093649860", new Object[]{aIGuideSummaryPageView, strD});
        c = 3;
        draweeTextView.setText(charSequence);
        if (item.d().length() == 0) {
            i = 8;
        } else {
            i = 0;
        }
        draweeTextView.setVisibility(i);
        length = item.c().length();
        textView = aIGuideSummaryPageView.b;
        if (length == 0) {
            textView.setVisibility(8);
        } else {
            textView.setText(item.c());
            textView.setVisibility(0);
        }
        linearLayout = aIGuideSummaryPageView.c;
        linearLayout.removeAllViews();
        i2 = 16;
        if (INSTANCE.b(item.b().size())) {
            i3 = 16;
        } else {
            i3 = 0;
        }
        linearLayout.setGravity(i3);
        dimensionPixelSize = aIGuideSummaryPageView.getResources().getDimensionPixelSize(2131165363);
        dimensionPixelSize2 = aIGuideSummaryPageView.getResources().getDimensionPixelSize(2131165366);
        dimensionPixelSize3 = aIGuideSummaryPageView.getResources().getDimensionPixelSize(2131165362);
        dimensionPixelSize4 = aIGuideSummaryPageView.getResources().getDimensionPixelSize(2131165364);
        it = kotlin.collections.y.z(item.b(), 2).iterator();
        i4 = 0;
        while (it.hasNext()) {
            next = it.next();
            i5 = i4 + 1;
            if (i4 < 0) {
                Throwable th7 = th2;
                kotlin.collections.r.l();
                throw th7;
            }
            list = (List) next;
            iSurgeon = $surgeonFlag;
            th = th2;
            c2 = 2;
            if (InstrumentAPI.support(iSurgeon, "-1624280217")) {
                Integer numValueOf11 = Integer.valueOf(dimensionPixelSize);
                Integer numValueOf12 = Integer.valueOf(dimensionPixelSize3);
                Integer numValueOf13 = Integer.valueOf(dimensionPixelSize4);
                Object[] objArr5 = new Object[5];
                objArr5[i8] = aIGuideSummaryPageView;
                objArr5[1] = list;
                objArr5[2] = numValueOf11;
                objArr5[c] = numValueOf12;
                objArr5[c3] = numValueOf13;
                linearLayout2 = (LinearLayout) iSurgeon.surgeon$dispatch("-1624280217", objArr5);
            } else {
                linearLayout2 = new LinearLayout(aIGuideSummaryPageView.getContext());
                linearLayout2.setOrientation(i8);
                linearLayout2.setGravity(i2);
                i6 = 0;
                while (r7.hasNext()) {
                    i7 = i6 + 1;
                    if (i6 < 0) {
                        kotlin.collections.r.l();
                        throw th;
                    }
                    c0000a = (a60.c.a.C0000a) obj3;
                    iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "132595923")) {
                        Integer numValueOf14 = Integer.valueOf(dimensionPixelSize);
                        Integer numValueOf15 = Integer.valueOf(dimensionPixelSize4);
                        Object[] objArr6 = new Object[4];
                        objArr6[0] = this;
                        objArr6[1] = c0000a;
                        objArr6[c2] = numValueOf14;
                        objArr6[c] = numValueOf15;
                        linearLayout3 = (LinearLayout) iSurgeon2.surgeon$dispatch("132595923", objArr6);
                    } else {
                        linearLayout3 = new LinearLayout(getContext());
                        linearLayout3.setOrientation(0);
                        linearLayout3.setGravity(16);
                        remoteImageView = new RemoteImageView(linearLayout3.getContext());
                        remoteImageView.setLayoutParams(new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize));
                        if (c0000a.b().length() > 0) {
                            remoteImageView.load(c0000a.b());
                        }
                        linearLayout3.addView(remoteImageView);
                        TextView textView4 = new TextView(linearLayout3.getContext());
                        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                        layoutParams5.setMarginStart(dimensionPixelSize4);
                        textView4.setLayoutParams(layoutParams5);
                        textView4.setMaxLines(2);
                        textView4.setEllipsize(TextUtils.TruncateAt.END);
                        textView4.setTextSize(12.0f);
                        textView4.setTextColor(-15132391);
                        textView4.setText(INSTANCE.a(c0000a));
                        linearLayout3.addView(textView4);
                    }
                    layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    if (i6 > 0) {
                        layoutParams.setMarginStart(dimensionPixelSize3);
                    }
                    linearLayout2.addView(linearLayout3, layoutParams);
                    i6 = i7;
                    it = it;
                    dimensionPixelSize = dimensionPixelSize;
                    c2 = 2;
                }
            }
            Iterator it4 = it;
            int i12 = dimensionPixelSize;
            layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            if (i4 > 0) {
                layoutParams2.topMargin = dimensionPixelSize2;
            }
            linearLayout.addView(linearLayout2, layoutParams2);
            aIGuideSummaryPageView = this;
            i4 = i5;
            th2 = th;
            it = it4;
            dimensionPixelSize = i12;
            c3 = 4;
            i8 = 0;
            i2 = 16;
        }
    }
}
