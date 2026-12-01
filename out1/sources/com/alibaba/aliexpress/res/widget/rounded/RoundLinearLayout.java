package com.alibaba.aliexpress.res.widget.rounded;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0014¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u0018J\u0015\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001e¢\u0006\u0004\b\u001d\u0010\u001fJ\u0015\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001e¢\u0006\u0004\b!\u0010\u001fJ\u0015\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u001e¢\u0006\u0004\b#\u0010\u001fJ\u0015\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u001e¢\u0006\u0004\b%\u0010\u001fJ\u0015\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u001e¢\u0006\u0004\b'\u0010\u001f¨\u0006("}, d2 = {"Lcom/alibaba/aliexpress/res/widget/rounded/RoundLinearLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", CodeInputView.EMPTY_TEXT, "widthMeasureSpec", "heightMeasureSpec", "Lkotlin/l;", "onMeasure", "(II)V", CodeInputView.EMPTY_TEXT, "changed", Constants.Event.PARAM_DIRECTION_LEFT, "top", Constants.Event.PARAM_DIRECTION_RIGHT, "bottom", "onLayout", "(ZIIII)V", Constants.DefType.DEF_TYPE_COLOR, "setBackgroundColor", "(I)V", CodeInputView.EMPTY_TEXT, "setBackgroundColorString", "(Ljava/lang/String;)V", "radius", "setCornerRadius", CodeInputView.EMPTY_TEXT, "(F)V", "cornerRadius_TL", "setCornerRadius_TL", "cornerRadius_TR", "setCornerRadius_TR", "cornerRadius_BL", "setCornerRadius_BL", "cornerRadius_BR", "setCornerRadius_BR", "res-common_release"}, k = 1, mv = {1, 4, 2})
public final class RoundLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f8046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap f8047b;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public RoundLinearLayout(@NotNull Context context) {
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this.f8047b;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i10) {
        if (this.f8047b == null) {
            this.f8047b = new HashMap();
        }
        View view = (View) this.f8047b.get(Integer.valueOf(i10));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i10);
        this.f8047b.put(Integer.valueOf(i10), viewFindViewById);
        return viewFindViewById;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        a aVar = this.f8046a;
        if (aVar.f8069r) {
            aVar.c(getHeight() / 2.0f);
        } else {
            aVar.b();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (!this.f8046a.f8070s || getWidth() <= 0 || getHeight() <= 0) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(getWidth(), getHeight()), 1073741824);
            super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        this.f8046a.a(color);
    }

    public final void setBackgroundColorString(@Nullable String color) {
        if (color == null || color.length() <= 0) {
            return;
        }
        try {
            setBackgroundColor(Color.parseColor(color));
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    public final void setCornerRadius(int radius) {
        this.f8046a.c(radius);
    }

    public final void setCornerRadius_BL(float cornerRadius_BL) {
        this.f8046a.d(cornerRadius_BL);
    }

    public final void setCornerRadius_BR(float cornerRadius_BR) {
        this.f8046a.e(cornerRadius_BR);
    }

    public final void setCornerRadius_TL(float cornerRadius_TL) {
        this.f8046a.f(cornerRadius_TL);
    }

    public final void setCornerRadius_TR(float cornerRadius_TR) {
        this.f8046a.g(cornerRadius_TR);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundLinearLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        this.f8046a = new a(context, this, attributeSet);
    }

    public final void setCornerRadius(float radius) {
        this.f8046a.c(radius);
    }

    public /* synthetic */ RoundLinearLayout(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }
}
