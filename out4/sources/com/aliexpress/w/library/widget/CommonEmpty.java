package com.aliexpress.w.library.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.ability.LoadingAbility;
import hd1.t0;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/w/library/widget/CommonEmpty;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", LoadingAbility.API_SHOW, "", "message", "Lkotlin/l;", "showEmpty", "(ZLjava/lang/String;)V", "Lhd1/t0;", "a", "Lhd1/t0;", "getMBinding", "()Lhd1/t0;", "mBinding", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CommonEmpty extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final t0 mBinding;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public CommonEmpty(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static /* synthetic */ void showEmpty$default(CommonEmpty commonEmpty, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        commonEmpty.showEmpty(z, str);
    }

    @NotNull
    public final t0 getMBinding() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1674766101") ? (t0) iSurgeon.surgeon$dispatch("1674766101", new Object[]{this}) : this.mBinding;
    }

    public final void showEmpty(boolean show, @Nullable String message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "815191671")) {
            iSurgeon.surgeon$dispatch("815191671", new Object[]{this, Boolean.valueOf(show), message});
        } else {
            if (!show) {
                setVisibility(8);
                return;
            }
            if (!TextUtils.isEmpty(message)) {
                this.mBinding.a.setText(message);
            }
            setVisibility(0);
        }
    }

    public /* synthetic */ CommonEmpty(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonEmpty(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        t0 t0VarA = t0.a(LayoutInflater.from(context), this);
        kotlin.jvm.internal.i.e(t0VarA, "inflate(LayoutInflater.from(context), this, true)");
        this.mBinding = t0VarA;
    }
}
