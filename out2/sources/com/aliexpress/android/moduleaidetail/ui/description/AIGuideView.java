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
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/description/AIGuideView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/alibaba/fastjson/JSONObject;", "aiGuide", "Lkotlin/l;", "bind", "(Lcom/alibaba/fastjson/JSONObject;)V", "Companion", "a", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AIGuideView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinearLayout a;

    @NotNull
    public final DraweeTextView b;

    @NotNull
    public final b c;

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
        Object obj;
        boolean z;
        ?? r3;
        Object obj2;
        CharSequence charSequence;
        char c = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1200407313")) {
            iSurgeon.surgeon$dispatch("1200407313", new Object[]{this, aiGuide});
            return;
        }
        if (aiGuide != null) {
            try {
                jSONArray = aiGuide.getJSONArray("factors");
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
        } else {
            jSONArray = null;
        }
        obj = Result.constructor-impl(jSONArray);
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JSONArray jSONArray2 = (JSONArray) obj;
        if (aiGuide == null || jSONArray2 == null || jSONArray2.isEmpty()) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        String string = aiGuide.getString("title");
        LinearLayout linearLayout = this.a;
        if (string == null || string.length() == 0) {
            linearLayout.setVisibility(8);
        } else {
            DraweeTextView draweeTextView = this.b;
            int lineHeight = draweeTextView.getLineHeight();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-469103112")) {
                charSequence = (CharSequence) iSurgeon2.surgeon$dispatch("-469103112", new Object[]{this, string, Integer.valueOf(lineHeight)});
            } else if (string.length() == 0) {
                charSequence = InitSecurityBridge.BLANK_STRING;
            } else {
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Html.fromHtml(string));
                    ImageSpan[] imageSpanArr = (ImageSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ImageSpan.class);
                    kotlin.jvm.internal.i.e(imageSpanArr, "images");
                    int length = imageSpanArr.length;
                    int i = 0;
                    while (i < length) {
                        ImageSpan imageSpan = imageSpanArr[i];
                        kotlin.jvm.internal.i.e(imageSpan, "image");
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "1802942321")) {
                            Integer numValueOf = Integer.valueOf(lineHeight);
                            Object[] objArr = new Object[4];
                            objArr[c] = this;
                            objArr[1] = spannableStringBuilder;
                            objArr[2] = imageSpan;
                            objArr[3] = numValueOf;
                            iSurgeon3.surgeon$dispatch("1802942321", objArr);
                        } else {
                            spannableStringBuilder.setSpan(new d50.c(imageSpan.getSource(), lineHeight, lineHeight), spannableStringBuilder.getSpanStart(imageSpan), spannableStringBuilder.getSpanEnd(imageSpan), spannableStringBuilder.getSpanFlags(imageSpan));
                            spannableStringBuilder.removeSpan(imageSpan);
                        }
                        i++;
                        imageSpanArr = imageSpanArr;
                        c = 0;
                    }
                    obj2 = Result.constructor-impl(spannableStringBuilder);
                } catch (Throwable th2) {
                    obj2 = Result.constructor-impl(kotlin.g.a(th2));
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(string);
                if (Result.isFailure-impl(obj2)) {
                    obj2 = spannableStringBuilder2;
                }
                charSequence = (CharSequence) obj2;
            }
            draweeTextView.setText(charSequence);
            linearLayout.setVisibility(0);
        }
        final String string2 = aiGuide.getString("actionTarget");
        b bVar = this.c;
        if (string2 != null) {
            if (string2.length() == 0) {
                r3 = 0;
                z = false;
            } else {
                ?? r4 = new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.description.AIGuideView$bind$clickAction$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m717invoke();
                        return kotlin.l.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m717invoke() {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "-1861166836")) {
                            iSurgeon4.surgeon$dispatch("-1861166836", new Object[]{this});
                        } else {
                            Nav.d(this.this$0.getContext()).z(string2);
                        }
                    }
                };
                setOnClickListener(new e(r4, 0));
                bVar.t(r4);
            }
            bVar.u(jSONArray2);
        }
        z = false;
        r3 = 0;
        setOnClickListener(r3);
        setClickable(z);
        bVar.t(r3);
        bVar.u(jSONArray2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIGuideView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public /* synthetic */ AIGuideView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIGuideView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        b bVar = new b();
        this.c = bVar;
        LayoutInflater.from(context).inflate(2131558683, (ViewGroup) this, true);
        setOrientation(1);
        View viewFindViewById = findViewById(2131364586);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.ll_ai_guide_title)");
        this.a = (LinearLayout) viewFindViewById;
        DraweeTextView draweeTextViewFindViewById = findViewById(2131367040);
        kotlin.jvm.internal.i.e(draweeTextViewFindViewById, "findViewById(R.id.tv_ai_guide_title)");
        this.b = draweeTextViewFindViewById;
        RecyclerView recyclerViewFindViewById = findViewById(2131366142);
        kotlin.jvm.internal.i.e(recyclerViewFindViewById, "findViewById(R.id.rv_ai_guide)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.i.e(locale, "getDefault()");
        boolean z = TextUtils.getLayoutDirectionFromLocale(locale) == 1;
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, 0);
        staggeredGridLayoutManager.setReverseLayout(z);
        recyclerView.setLayoutManager(staggeredGridLayoutManager);
        recyclerView.setOverScrollMode(2);
        recyclerView.setAdapter(bVar);
    }
}
