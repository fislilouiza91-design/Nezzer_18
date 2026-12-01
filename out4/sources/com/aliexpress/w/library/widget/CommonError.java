package com.aliexpress.w.library.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.ability.LoadingAbility;
import hd1.u0;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/aliexpress/w/library/widget/CommonError;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", LoadingAbility.API_SHOW, "", "msg", "Lkotlin/l;", "showError", "(ZLjava/lang/String;)V", "Lhd1/u0;", "a", "Lhd1/u0;", "getMBinding", "()Lhd1/u0;", "mBinding", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "getRefresh", "()Landroid/widget/TextView;", "refresh", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CommonError extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final u0 mBinding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TextView refresh;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public CommonError(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static /* synthetic */ void showError$default(CommonError commonError, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        commonError.showError(z, str);
    }

    @NotNull
    public final u0 getMBinding() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-237489739") ? (u0) iSurgeon.surgeon$dispatch("-237489739", new Object[]{this}) : this.mBinding;
    }

    @NotNull
    public final TextView getRefresh() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1838011303") ? (TextView) iSurgeon.surgeon$dispatch("1838011303", new Object[]{this}) : this.refresh;
    }

    public final void showError(boolean show, @Nullable String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-344028265")) {
            iSurgeon.surgeon$dispatch("-344028265", new Object[]{this, Boolean.valueOf(show), msg});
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
        u0 u0Var = this.mBinding;
        TextView textView = u0Var.a;
        if (msg == null) {
            msg = "";
        }
        textView.setText(u1.b.a(msg));
        id1.b.a(u0Var.a, null, 60);
    }

    public /* synthetic */ CommonError(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonError(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        u0 u0VarA = u0.a(LayoutInflater.from(context), this);
        kotlin.jvm.internal.i.e(u0VarA, "inflate(LayoutInflater.from(context), this, true)");
        this.mBinding = u0VarA;
        this.refresh = u0VarA.b;
    }
}
