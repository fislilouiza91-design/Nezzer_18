package com.aliexpress.w.library.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/w/library/widget/ActivateButton;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/l;", "refreshDrawableState", "()V", "", "extraSpace", "", "onCreateDrawableState", "(I)[I", "", "use", "setUse", "(Z)V", "correct", "()Z", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ActivateButton extends AppCompatTextView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public InputState a;

    @NotNull
    public final int[] b;

    @NotNull
    public final int[] c;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[InputState.values().length];
            try {
                iArr[InputState.Normal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InputState.USE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public ActivateButton(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public final boolean correct() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-651169322")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-651169322", new Object[]{this})).booleanValue();
        }
        return this.a == InputState.USE;
    }

    @NotNull
    public int[] onCreateDrawableState(int extraSpace) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-127772187")) {
            return (int[]) iSurgeon.surgeon$dispatch("-127772187", new Object[]{this, Integer.valueOf(extraSpace)});
        }
        if (this.a == null) {
            int[] iArrOnCreateDrawableState = super/*android.widget.TextView*/.onCreateDrawableState(extraSpace);
            kotlin.jvm.internal.i.e(iArrOnCreateDrawableState, "super.onCreateDrawableState(extraSpace)");
            return iArrOnCreateDrawableState;
        }
        int[] iArrOnCreateDrawableState2 = super/*android.widget.TextView*/.onCreateDrawableState(extraSpace + 1);
        InputState inputState = this.a;
        int i = inputState == null ? -1 : a.a[inputState.ordinal()];
        if (i != 1) {
            int[] iArr = this.c;
            if (i != 2) {
                View.mergeDrawableStates(iArrOnCreateDrawableState2, iArr);
            } else {
                View.mergeDrawableStates(iArrOnCreateDrawableState2, iArr);
            }
        } else {
            View.mergeDrawableStates(iArrOnCreateDrawableState2, this.b);
        }
        kotlin.jvm.internal.i.e(iArrOnCreateDrawableState2, "drawableState");
        return iArrOnCreateDrawableState2;
    }

    public void refreshDrawableState() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1999471274")) {
            iSurgeon.surgeon$dispatch("-1999471274", new Object[]{this});
        } else {
            super/*android.widget.TextView*/.refreshDrawableState();
        }
    }

    public final void setUse(boolean use) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1017546827")) {
            iSurgeon.surgeon$dispatch("1017546827", new Object[]{this, Boolean.valueOf(use)});
            return;
        }
        InputState inputState = use ? InputState.USE : InputState.Normal;
        if (this.a != inputState) {
            this.a = inputState;
            refreshDrawableState();
        }
    }

    public /* synthetic */ ActivateButton(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ActivateButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        this.b = new int[]{2130970318};
        this.c = new int[]{2130970319};
    }
}
