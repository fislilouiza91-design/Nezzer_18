package com.aliexpress.android.moduleaidetail.ui.description;

import android.content.Context;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.optional.draweetext.DraweeTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/description/AIGuideView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/alibaba/fastjson/JSONObject;", "aiGuide", "Lkotlin/l;", "bind", "(Lcom/alibaba/fastjson/JSONObject;)V", "Companion", "a", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AIGuideView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinearLayout f21233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final DraweeTextView f21234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final b f21235c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIGuideView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static void a(AIGuideView$bind$clickAction$1 aIGuideView$bind$clickAction$1, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1131861104")) {
            iSurgeon.surgeon$dispatch("-1131861104", new Object[]{aIGuideView$bind$clickAction$1, view});
        } else {
            aIGuideView$bind$clickAction$1.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.view.View$OnClickListener, com.aliexpress.android.moduleaidetail.ui.description.AIGuideView$bind$clickAction$1] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.aliexpress.android.moduleaidetail.ui.description.AIGuideView$bind$clickAction$1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5 */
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
    public final void bind(@Nullable JSONObject aiGuide) {
        JSONArray jSONArray;
        Object objM197constructorimpl;
        boolean z12;
        ?? r6;
        Object objM197constructorimpl2;
        CharSequence charSequence;
        char c12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1200407313")) {
            iSurgeon.surgeon$dispatch("1200407313", new Object[]{this, aiGuide});
            return;
        }
        if (aiGuide != null) {
            try {
                jSONArray = aiGuide.getJSONArray("factors");
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
            }
        } else {
            jSONArray = null;
        }
        objM197constructorimpl = Result.m197constructorimpl(jSONArray);
        if (Result.m203isFailureimpl(objM197constructorimpl)) {
            objM197constructorimpl = null;
        }
        JSONArray jSONArray2 = (JSONArray) objM197constructorimpl;
        if (aiGuide == null || jSONArray2 == null || jSONArray2.isEmpty()) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        String string = aiGuide.getString("title");
        LinearLayout linearLayout = this.f21233a;
        if (string == null || string.length() == 0) {
            linearLayout.setVisibility(8);
        } else {
            DraweeTextView draweeTextView = this.f21234b;
            int lineHeight = draweeTextView.getLineHeight();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-469103112")) {
                charSequence = (CharSequence) iSurgeon2.surgeon$dispatch("-469103112", new Object[]{this, string, Integer.valueOf(lineHeight)});
            } else if (string.length() == 0) {
                charSequence = "";
            } else {
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Html.fromHtml(string));
                    ImageSpan[] images = (ImageSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ImageSpan.class);
                    kotlin.jvm.internal.i.e(images, "images");
                    int length = images.length;
                    int i12 = 0;
                    while (i12 < length) {
                        ImageSpan image = images[i12];
                        kotlin.jvm.internal.i.e(image, "image");
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "1802942321")) {
                            Integer numValueOf = Integer.valueOf(lineHeight);
                            Object[] objArr = new Object[4];
                            objArr[c12] = this;
                            objArr[1] = spannableStringBuilder;
                            objArr[2] = image;
                            objArr[3] = numValueOf;
                            iSurgeon3.surgeon$dispatch("1802942321", objArr);
                        } else {
                            spannableStringBuilder.setSpan(new d50.c(image.getSource(), lineHeight, lineHeight), spannableStringBuilder.getSpanStart(image), spannableStringBuilder.getSpanEnd(image), spannableStringBuilder.getSpanFlags(image));
                            spannableStringBuilder.removeSpan(image);
                        }
                        i12++;
                        images = images;
                        c12 = 0;
                    }
                    objM197constructorimpl2 = Result.m197constructorimpl(spannableStringBuilder);
                } catch (Throwable th3) {
                    objM197constructorimpl2 = Result.m197constructorimpl(kotlin.g.a(th3));
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(string);
                if (Result.m203isFailureimpl(objM197constructorimpl2)) {
                    objM197constructorimpl2 = spannableStringBuilder2;
                }
                charSequence = (CharSequence) objM197constructorimpl2;
            }
            draweeTextView.setText(charSequence);
            linearLayout.setVisibility(0);
        }
        final String string2 = aiGuide.getString("actionTarget");
        b bVar = this.f21235c;
        if (string2 != null) {
            if (string2.length() == 0) {
                r6 = 0;
                z12 = false;
            } else {
                ?? r12 = new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.description.AIGuideView$bind$clickAction$1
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
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "-1861166836")) {
                            iSurgeon4.surgeon$dispatch("-1861166836", new Object[]{this});
                        } else {
                            Nav.d(this.this$0.getContext()).z(string2);
                        }
                    }
                };
                setOnClickListener(new e(r12, 0));
                bVar.t(r12);
            }
            bVar.u(jSONArray2);
        }
        z12 = false;
        r6 = 0;
        setOnClickListener(r6);
        setClickable(z12);
        bVar.t(r6);
        bVar.u(jSONArray2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIGuideView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public /* synthetic */ AIGuideView(Context context, AttributeSet attributeSet, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIGuideView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        kotlin.jvm.internal.i.f(context, "context");
        b bVar = new b();
        this.f21235c = bVar;
        LayoutInflater.from(context).inflate(2131558683, (ViewGroup) this, true);
        setOrientation(1);
        View viewFindViewById = findViewById(2131364586);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.ll_ai_guide_title)");
        this.f21233a = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(2131367040);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.tv_ai_guide_title)");
        this.f21234b = (DraweeTextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(2131366142);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.rv_ai_guide)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById3;
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.i.e(locale, "getDefault()");
        boolean z12 = TextUtils.getLayoutDirectionFromLocale(locale) == 1;
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, 0);
        staggeredGridLayoutManager.setReverseLayout(z12);
        recyclerView.setLayoutManager(staggeredGridLayoutManager);
        recyclerView.setOverScrollMode(2);
        recyclerView.setAdapter(bVar);
    }
}
