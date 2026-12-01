package com.aliexpress.w.library.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.common.bean.Navigation;
import com.aliexpress.w.library.page.common.bean.ProcessBar;
import hd1.p0;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/aliexpress/w/library/widget/OpenWalletPageBar;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/aliexpress/w/library/page/common/bean/Navigation;", "navigation", "Lkotlin/l;", "setTitleBar", "(Lcom/aliexpress/w/library/page/common/bean/Navigation;)V", "Landroidx/appcompat/widget/AppCompatTextView;", "getBack", "()Landroidx/appcompat/widget/AppCompatTextView;", "getClose", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OpenWalletPageBar extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final p0 a;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public OpenWalletPageBar(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    @NotNull
    public final AppCompatTextView getBack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1813671438")) {
            return (AppCompatTextView) iSurgeon.surgeon$dispatch("1813671438", new Object[]{this});
        }
        AppCompatTextView appCompatTextView = this.a.b;
        kotlin.jvm.internal.i.e(appCompatTextView, "mBinding.tvBack");
        return appCompatTextView;
    }

    @NotNull
    public final AppCompatTextView getClose() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-47526937")) {
            return (AppCompatTextView) iSurgeon.surgeon$dispatch("-47526937", new Object[]{this});
        }
        AppCompatTextView appCompatTextView = this.a.c;
        kotlin.jvm.internal.i.e(appCompatTextView, "mBinding.tvClose");
        return appCompatTextView;
    }

    public final void setTitleBar(@NotNull Navigation navigation) {
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "693457876")) {
            iSurgeon.surgeon$dispatch("693457876", new Object[]{this, navigation});
            return;
        }
        kotlin.jvm.internal.i.f(navigation, "navigation");
        boolean canBack = navigation.getCanBack();
        p0 p0Var = this.a;
        if (canBack) {
            p0Var.b.setVisibility(0);
        } else {
            p0Var.b.setVisibility(4);
        }
        if (navigation.getHasClose()) {
            p0Var.c.setVisibility(0);
        } else {
            p0Var.c.setVisibility(0);
        }
        String title = navigation.getTitle();
        if (title != null) {
            p0Var.d.setText(title);
        }
        ProcessBar processBar = navigation.getProcessBar();
        if (processBar != null) {
            p0Var.a.setVisibility(0);
            p0Var.a.setSteps(processBar.getTotalSteps(), processBar.getCurrentStep());
            lVar = kotlin.l.a;
        } else {
            lVar = null;
        }
        if (lVar == null) {
            p0Var.a.setVisibility(8);
        }
    }

    public /* synthetic */ OpenWalletPageBar(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OpenWalletPageBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        p0 p0VarA = p0.a(LayoutInflater.from(context), this);
        kotlin.jvm.internal.i.e(p0VarA, "inflate(LayoutInflater.from(context), this, true)");
        this.a = p0VarA;
    }
}
