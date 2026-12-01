package com.aliexpress.module.home.homev3.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import bq0.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0018\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/module/home/homev3/view/AnimateTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/l;", "startAnimate", "()V", "removerHandler", "", "text", "setAnimalText", "(Ljava/lang/String;)V", "b", "I", "getTime", "()I", "setTime", "(I)V", "time", "biz-home_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AnimateTextView extends AppCompatTextView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Handler f31355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public int time;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public String f31357c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimateTextView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1173121351")) {
            iSurgeon.surgeon$dispatch("1173121351", new Object[]{this});
        }
    }

    public final int getTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1046613302") ? ((Integer) iSurgeon.surgeon$dispatch("1046613302", new Object[]{this})).intValue() : this.time;
    }

    public final void removerHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "792531432")) {
            iSurgeon.surgeon$dispatch("792531432", new Object[]{this});
        } else {
            setText(this.f31357c);
            this.f31355a.removeCallbacksAndMessages(null);
        }
    }

    public final void setAnimalText(@NotNull String text) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "61072517")) {
            iSurgeon.surgeon$dispatch("61072517", new Object[]{this, text});
            return;
        }
        i.f(text, "text");
        this.f31357c = text;
        setText(text);
    }

    public final void setTime(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2003275988")) {
            iSurgeon.surgeon$dispatch("-2003275988", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.time = i12;
        }
    }

    public final void startAnimate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-606521947")) {
            iSurgeon.surgeon$dispatch("-606521947", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-457639671")) {
            iSurgeon2.surgeon$dispatch("-457639671", new Object[]{this});
            return;
        }
        String str = this.f31357c;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        char[] charArray = str.toCharArray();
        i.e(charArray, "(this as java.lang.String).toCharArray()");
        this.f31355a.post(new a(new Ref$IntRef(), charArray, new StringBuffer(), this));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimateTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ AnimateTextView(Context context, AttributeSet attributeSet, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimateTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        i.f(context, "context");
        this.f31355a = new Handler(Looper.getMainLooper());
        this.time = 20;
        this.f31357c = "";
    }
}
