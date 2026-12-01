package com.alibaba.global.verifysdk.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tk.g;
import u1.b;
import uk.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/alibaba/global/verifysdk/widget/CommonError;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", CodeInputView.EMPTY_TEXT, "show", CodeInputView.EMPTY_TEXT, "msg", "Lkotlin/l;", "showError", "(ZLjava/lang/String;)V", "Ltk/g;", "a", "Ltk/g;", "getMBinding", "()Ltk/g;", "mBinding", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "getRefresh", "()Landroid/widget/TextView;", "refresh", "VerifySDK_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CommonError extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final g mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final TextView refresh;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public CommonError(@NotNull Context context) {
        i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static /* synthetic */ void showError$default(CommonError commonError, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        commonError.showError(z10, str);
    }

    @NotNull
    public final g getMBinding() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-774759670") ? (g) iSurgeon.surgeon$dispatch("-774759670", new Object[]{this}) : this.mBinding;
    }

    @NotNull
    public final TextView getRefresh() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2127883943") ? (TextView) iSurgeon.surgeon$dispatch("2127883943", new Object[]{this}) : this.refresh;
    }

    public final void showError(boolean show, @Nullable String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-621418857")) {
            iSurgeon.surgeon$dispatch("-621418857", new Object[]{this, Boolean.valueOf(show), msg});
            return;
        }
        if (!show) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        if (TextUtils.isEmpty(msg)) {
            return;
        }
        g gVar = this.mBinding;
        TextView textView = gVar.f16226a;
        if (msg == null) {
            msg = CodeInputView.EMPTY_TEXT;
        }
        textView.setText(b.a(msg));
        a.a(gVar.f16226a, null, 28);
    }

    public /* synthetic */ CommonError(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonError(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        g gVarA = g.a(LayoutInflater.from(context), this);
        i.e(gVarA, "inflate(LayoutInflater.from(context), this, true)");
        this.mBinding = gVarA;
        this.refresh = gVarA.f16227b;
    }
}
