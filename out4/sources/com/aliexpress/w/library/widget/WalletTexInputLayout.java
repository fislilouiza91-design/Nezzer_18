package com.aliexpress.w.library.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.material.textfield.TextInputLayout;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/w/library/widget/WalletTexInputLayout;", "Lcom/google/android/material/textfield/TextInputLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "extraSpace", "", "onCreateDrawableState", "(I)[I", "Lcom/aliexpress/w/library/widget/InputState;", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "Lkotlin/l;", "setState", "(Lcom/aliexpress/w/library/widget/InputState;)V", "getState", "()Lcom/aliexpress/w/library/widget/InputState;", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WalletTexInputLayout extends TextInputLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final int[] A1;

    @NotNull
    public final int[] B1;

    @NotNull
    public final int[] C1;

    @Nullable
    public InputState z1;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[InputState.values().length];
            try {
                iArr[InputState.Normal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InputState.Error.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InputState.USE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public WalletTexInputLayout(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    @Nullable
    public final InputState getState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-287839524") ? (InputState) iSurgeon.surgeon$dispatch("-287839524", new Object[]{this}) : this.z1;
    }

    @Override // android.view.ViewGroup, android.view.View
    @NotNull
    public int[] onCreateDrawableState(int extraSpace) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2010659046")) {
            return (int[]) iSurgeon.surgeon$dispatch("2010659046", new Object[]{this, Integer.valueOf(extraSpace)});
        }
        if (this.z1 == null) {
            int[] iArrOnCreateDrawableState = super.onCreateDrawableState(extraSpace);
            kotlin.jvm.internal.i.e(iArrOnCreateDrawableState, "super.onCreateDrawableState(extraSpace)");
            return iArrOnCreateDrawableState;
        }
        int[] iArrOnCreateDrawableState2 = super.onCreateDrawableState(extraSpace + 1);
        InputState inputState = this.z1;
        int i = inputState == null ? -1 : a.a[inputState.ordinal()];
        if (i == 1) {
            View.mergeDrawableStates(iArrOnCreateDrawableState2, this.A1);
        } else if (i == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState2, this.B1);
        } else if (i == 3) {
            View.mergeDrawableStates(iArrOnCreateDrawableState2, this.C1);
        }
        kotlin.jvm.internal.i.e(iArrOnCreateDrawableState2, "drawableState");
        return iArrOnCreateDrawableState2;
    }

    public final void setState(@NotNull InputState state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "853309686")) {
            iSurgeon.surgeon$dispatch("853309686", new Object[]{this, state});
            return;
        }
        kotlin.jvm.internal.i.f(state, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
        this.z1 = state;
        refreshDrawableState();
    }

    public /* synthetic */ WalletTexInputLayout(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WalletTexInputLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        this.A1 = new int[]{2130970318};
        this.B1 = new int[]{2130970314};
        this.C1 = new int[]{2130970319};
    }
}
