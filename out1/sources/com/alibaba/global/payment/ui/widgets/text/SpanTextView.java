package com.alibaba.global.payment.ui.widgets.text;

import android.R;
import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.alibaba.global.payment.ui.widgets.text.span.PaymentURLSpan;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002:\u0001#B1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/alibaba/global/payment/ui/widgets/text/SpanTextView;", "Lcom/google/android/material/textview/MaterialTextView;", "Lcom/alibaba/global/payment/ui/widgets/text/span/PaymentURLSpan$b;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/alibaba/global/payment/ui/widgets/text/SpanTextView$a;", "listener", "Lkotlin/l;", "setOnSpanClickListener", "(Lcom/alibaba/global/payment/ui/widgets/text/SpanTextView$a;)V", "Landroid/text/style/URLSpan;", "span", CodeInputView.EMPTY_TEXT, "onURLClick", "(Landroid/text/style/URLSpan;)Z", "Landroid/view/accessibility/AccessibilityEvent;", "event", "onInitializeAccessibilityEvent", "(Landroid/view/accessibility/AccessibilityEvent;)V", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "onInitializeAccessibilityNodeInfo", "(Landroid/view/accessibility/AccessibilityNodeInfo;)V", "value", "isSpanClickable", "()Z", "setSpanClickable", "(Z)V", "a", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SpanTextView extends MaterialTextView implements PaymentURLSpan.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public a f12468b;

    public interface a {
        boolean a(@NotNull SpanTextView spanTextView, @NotNull URLSpan uRLSpan);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SpanTextView(@NotNull Context context) {
        this(context, null, 0, 0, 14, null);
        i.f(context, "context");
    }

    public final boolean isSpanClickable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2041342740") ? ((Boolean) iSurgeon.surgeon$dispatch("2041342740", new Object[]{this})).booleanValue() : this.f12467a;
    }

    public void onInitializeAccessibilityEvent(@NotNull AccessibilityEvent event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-995420615")) {
            iSurgeon.surgeon$dispatch("-995420615", new Object[]{this, event});
            return;
        }
        i.f(event, "event");
        super/*android.widget.TextView*/.onInitializeAccessibilityEvent(event);
        if (isSpanClickable()) {
            event.setClassName("android.widget.Button");
        }
    }

    public void onInitializeAccessibilityNodeInfo(@NotNull AccessibilityNodeInfo info) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "491183915")) {
            iSurgeon.surgeon$dispatch("491183915", new Object[]{this, info});
            return;
        }
        i.f(info, "info");
        super/*android.widget.TextView*/.onInitializeAccessibilityNodeInfo(info);
        if (isSpanClickable()) {
            info.setClassName("android.widget.Button");
        }
    }

    @Override // com.alibaba.global.payment.ui.widgets.text.span.PaymentURLSpan.b
    public boolean onURLClick(@NotNull URLSpan span) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "208576238")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("208576238", new Object[]{this, span})).booleanValue();
        }
        i.f(span, "span");
        a aVar = this.f12468b;
        if (aVar != null) {
            return aVar.a(this, span);
        }
        return false;
    }

    public final void setOnSpanClickListener(@Nullable a listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1176330464")) {
            iSurgeon.surgeon$dispatch("-1176330464", new Object[]{this, listener});
        } else {
            setSpanClickable(true);
            this.f12468b = listener;
        }
    }

    public final void setSpanClickable(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2025517630")) {
            iSurgeon.surgeon$dispatch("2025517630", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            setMovementMethod(z10 ? LinkMovementMethod.getInstance() : getDefaultMovementMethod());
            this.f12467a = z10;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SpanTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        i.f(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SpanTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, null);
        i.f(context, "context");
    }

    public /* synthetic */ SpanTextView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R.attr.textViewStyle : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SpanTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        i.f(context, "context");
    }
}
