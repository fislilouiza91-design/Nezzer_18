package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.global.payment.ui.pojo.IconTextData;
import com.alibaba.global.payment.ui.widgets.text.SpanTextView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/alibaba/global/payment/ui/widgets/IconTextView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/alibaba/global/payment/ui/widgets/c0;", "handler", "Lkotlin/l;", "setUrlClickHandler", "(Lcom/alibaba/global/payment/ui/widgets/c0;)V", "Lcom/alibaba/global/payment/ui/pojo/IconTextData;", "iconTextData", "Landroid/view/View$OnClickListener;", "clickListener", "bindData", "(Lcom/alibaba/global/payment/ui/pojo/IconTextData;Landroid/view/View$OnClickListener;)V", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IconTextView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final SpanTextView f12054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ImageView f12055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ImageView f12056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinearLayout f12057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final TextView f12058e;

    public static final class a implements SpanTextView.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c0 f12059a;

        public a(c0 c0Var) {
            this.f12059a = c0Var;
        }

        @Override // com.alibaba.global.payment.ui.widgets.text.SpanTextView.a
        public final boolean a(@NotNull SpanTextView spanTextView, @NotNull URLSpan uRLSpan) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1901365141")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1901365141", new Object[]{this, spanTextView, uRLSpan})).booleanValue();
            }
            kotlin.jvm.internal.i.f(uRLSpan, "span");
            String url = uRLSpan.getURL();
            if (url == null) {
                url = CodeInputView.EMPTY_TEXT;
            }
            return this.f12059a.a(url);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public IconTextView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static /* synthetic */ void bindData$default(IconTextView iconTextView, IconTextData iconTextData, View.OnClickListener onClickListener, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            onClickListener = null;
        }
        iconTextView.bindData(iconTextData, onClickListener);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [android.widget.TextView, androidx.appcompat.widget.AppCompatTextView, com.alibaba.global.payment.ui.widgets.text.SpanTextView] */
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
    public final void bindData(@Nullable IconTextData iconTextData, @Nullable View.OnClickListener clickListener) {
        FrameLayout.LayoutParams layoutParams;
        int iA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1809741703")) {
            iSurgeon.surgeon$dispatch("-1809741703", new Object[]{this, iconTextData, clickListener});
            return;
        }
        if (iconTextData != null) {
            boolean z10 = iconTextData.supportHtml;
            ?? r6 = this.f12054a;
            if (z10) {
                r6.setSpanClickable(true);
                r6.setText(com.alibaba.global.payment.ui.utils.e.a(iconTextData.text));
            } else {
                r6.setSpanClickable(false);
                r6.setText(iconTextData.text);
            }
            r6.setTextSize((float) iconTextData.textSize);
            if (!TextUtils.isEmpty(iconTextData.textColor)) {
                try {
                    r6.setTextColor(Color.parseColor(iconTextData.textColor));
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th2) {
                    Result.constructor-impl(kotlin.g.a(th2));
                }
            }
            int i10 = iconTextData.maxLines;
            if (i10 > 0) {
                r6.setMaxLines(i10);
            }
            if (!TextUtils.isEmpty(iconTextData.bgColor)) {
                try {
                    setBackgroundColor(Color.parseColor(iconTextData.bgColor));
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th3) {
                    Result.constructor-impl(kotlin.g.a(th3));
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(iconTextData.iconUrl);
            ImageView imageView = this.f12055b;
            if (zIsEmpty) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                dp0.f fVar = yj.a.f17348b;
                if (fVar != null) {
                    fVar.b(imageView, iconTextData.iconUrl);
                }
                if (iconTextData.iconWidth > 0) {
                    Context context = getContext();
                    kotlin.jvm.internal.i.e(context, "context");
                    iA = com.alibaba.global.payment.sdk.util.h.a(context, iconTextData.iconWidth);
                } else {
                    iA = -2;
                }
                Context context2 = getContext();
                kotlin.jvm.internal.i.e(context2, "context");
                int i11 = iconTextData.iconHeight;
                int iA2 = com.alibaba.global.payment.sdk.util.h.a(context2, i11 > 0 ? i11 : 20.0f);
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                layoutParams2.width = iA;
                layoutParams2.height = iA2;
                imageView.setLayoutParams(layoutParams2);
            }
            boolean zIsEmpty2 = TextUtils.isEmpty(iconTextData.rightIconUrl);
            ImageView imageView2 = this.f12056c;
            if (zIsEmpty2) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setOnClickListener(clickListener);
                dp0.f fVar2 = yj.a.f17348b;
                if (fVar2 != null) {
                    fVar2.b(imageView2, iconTextData.rightIconUrl);
                }
            }
            if (iconTextData.isBold) {
                r6.setTypeface(r6.getTypeface(), 1);
            } else {
                r6.setTypeface(r6.getTypeface(), 0);
            }
            boolean zIsEmpty3 = TextUtils.isEmpty(iconTextData.buttonText);
            TextView textView = this.f12058e;
            if (zIsEmpty3) {
                textView.setVisibility(8);
            } else {
                textView.setText(iconTextData.buttonText);
                textView.setVisibility(0);
                textView.setOnClickListener(clickListener);
            }
            LinearLayout linearLayout = this.f12057d;
            if (linearLayout.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                ViewGroup.LayoutParams layoutParams3 = linearLayout.getLayoutParams();
                kotlin.jvm.internal.i.d(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                layoutParams = (FrameLayout.LayoutParams) layoutParams3;
            } else {
                layoutParams = new FrameLayout.LayoutParams(-2, -2);
            }
            String str = iconTextData.alignment;
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1364013995) {
                    if (iHashCode != 3317767) {
                        if (iHashCode == 108511772 && str.equals(Constants.Event.PARAM_DIRECTION_RIGHT)) {
                            layoutParams.gravity = 8388613;
                        }
                    } else if (str.equals(Constants.Event.PARAM_DIRECTION_LEFT)) {
                        layoutParams.gravity = 8388611;
                    }
                } else if (str.equals("center")) {
                    layoutParams.gravity = 17;
                }
            }
            linearLayout.setLayoutParams(layoutParams);
        }
    }

    public final void setUrlClickHandler(@Nullable c0 handler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1843515299")) {
            iSurgeon.surgeon$dispatch("1843515299", new Object[]{this, handler});
            return;
        }
        SpanTextView spanTextView = this.f12054a;
        if (handler != null) {
            spanTextView.setOnSpanClickListener(new a(handler));
        } else {
            spanTextView.setOnSpanClickListener(null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public IconTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public /* synthetic */ IconTextView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public IconTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.i.f(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(2131560364, (ViewGroup) this, true);
        Object objFindViewById = viewInflate.findViewById(2131367478);
        kotlin.jvm.internal.i.e(objFindViewById, "itemView.findViewById(R.id.tv_icon_text)");
        this.f12054a = (SpanTextView) objFindViewById;
        View viewFindViewById = viewInflate.findViewById(2131364269);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.iv_image)");
        this.f12055b = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(2131364370);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.iv_right_image)");
        this.f12056c = (ImageView) viewFindViewById2;
        View viewFindViewById3 = getRootView().findViewById(2131364543);
        kotlin.jvm.internal.i.e(viewFindViewById3, "rootView.findViewById(R.id.linearLayout)");
        this.f12057d = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(2131362501);
        kotlin.jvm.internal.i.e(viewFindViewById4, "itemView.findViewById(R.id.btn_edit)");
        this.f12058e = (TextView) viewFindViewById4;
    }
}
