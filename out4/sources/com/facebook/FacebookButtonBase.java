package com.facebook;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B;\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0013¢\u0006\u0004\b\u0011\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010 J\u0019\u0010#\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b#\u0010$J1\u0010%\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b%\u0010&J\u0019\u0010)\u001a\u00020\u00102\b\u0010(\u001a\u0004\u0018\u00010'H\u0014¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b+\u0010\u0018J\u0019\u0010,\u001a\u00020\u00102\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\u00102\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b.\u0010-R\u001a\u0010\n\u001a\u00020\t8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001a\u0010\u000b\u001a\u00020\t8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b4\u00102R\u0014\u00106\u001a\u00020\u00068$X¤\u0004¢\u0006\u0006\u001a\u0004\b5\u0010 R\u0013\u00109\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b7\u00108R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0013\u0010?\u001a\u0004\u0018\u00010<8F¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010 R\u0014\u0010E\u001a\u00020B8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u001a\u0010F\u001a\u00020\u00068\u0014X\u0094D¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010 ¨\u0006I"}, d2 = {"Lcom/facebook/FacebookButtonBase;", "Landroid/widget/Button;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "", "analyticsButtonCreatedEventName", "analyticsButtonTappedEventName", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;IILjava/lang/String;Ljava/lang/String;)V", "Landroid/app/Fragment;", "fragment", "Lkotlin/l;", "setFragment", "(Landroid/app/Fragment;)V", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/Fragment;)V", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "onAttachedToWindow", "()V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "getCompoundPaddingLeft", "()I", "getCompoundPaddingRight", "text", "measureTextWidth", "(Ljava/lang/String;)I", "configureButton", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/view/View;", "v", "callExternalOnClickListener", "(Landroid/view/View;)V", "setInternalOnClickListener", "logButtonCreated", "(Landroid/content/Context;)V", "logButtonTapped", "a", "Ljava/lang/String;", "getAnalyticsButtonCreatedEventName", "()Ljava/lang/String;", "b", "getAnalyticsButtonTappedEventName", "getDefaultRequestCode", "defaultRequestCode", "getNativeFragment", "()Landroid/app/Fragment;", "nativeFragment", "getFragment", "()Landroidx/fragment/app/Fragment;", "Landroidx/activity/result/h;", "getAndroidxActivityResultRegistryOwner", "()Landroidx/activity/result/h;", "androidxActivityResultRegistryOwner", "getRequestCode", "requestCode", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "activity", "defaultStyleResource", "I", "getDefaultStyleResource", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SuppressLint({"ResourceType"})
public abstract class FacebookButtonBase extends Button {
    public static final /* synthetic */ int i = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String analyticsButtonCreatedEventName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String analyticsButtonTappedEventName;

    @Nullable
    public View.OnClickListener c;

    @Nullable
    public View.OnClickListener d;
    public boolean e;
    public int f;
    public int g;

    @Nullable
    public com.facebook.internal.t h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacebookButtonBase(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2, int i3, @NotNull String str, @NotNull String str2) {
        super(context, attributeSet, 0);
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(str, "analyticsButtonCreatedEventName");
        kotlin.jvm.internal.i.f(str2, "analyticsButtonTappedEventName");
        i3 = i3 == 0 ? getDefaultStyleResource() : i3;
        configureButton(context, attributeSet, i2, i3 == 0 ? 2131953025 : i3);
        this.analyticsButtonCreatedEventName = str;
        this.analyticsButtonTappedEventName = str2;
        setClickable(true);
        setFocusable(true);
    }

    public final void a(Context context, AttributeSet attributeSet, int i2, int i3) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            if (isInEditMode()) {
                return;
            }
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.background}, i2, i3);
            kotlin.jvm.internal.i.e(typedArrayObtainStyledAttributes, "context.theme.obtainStyledAttributes(attrs, attrsResources, defStyleAttr, defStyleRes)");
            try {
                if (typedArrayObtainStyledAttributes.hasValue(0)) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                    if (resourceId != 0) {
                        setBackgroundResource(resourceId);
                    } else {
                        setBackgroundColor(typedArrayObtainStyledAttributes.getColor(0, 0));
                    }
                } else {
                    setBackgroundColor(ContextCompat.b(context, 2131100040));
                }
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    @SuppressLint({"ResourceType"})
    public final void b(Context context, AttributeSet attributeSet, int i2, int i3) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.drawableLeft, R.attr.drawableTop, R.attr.drawableRight, R.attr.drawableBottom, R.attr.drawablePadding}, i2, i3);
            kotlin.jvm.internal.i.e(typedArrayObtainStyledAttributes, "context.theme.obtainStyledAttributes(attrs, attrsResources, defStyleAttr, defStyleRes)");
            try {
                setCompoundDrawablesWithIntrinsicBounds(typedArrayObtainStyledAttributes.getResourceId(0, 0), typedArrayObtainStyledAttributes.getResourceId(1, 0), typedArrayObtainStyledAttributes.getResourceId(2, 0), typedArrayObtainStyledAttributes.getResourceId(3, 0));
                int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
                typedArrayObtainStyledAttributes.recycle();
                setCompoundDrawablePadding(dimensionPixelSize);
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
        }
    }

    public final void c(Context context, AttributeSet attributeSet, int i2, int i3) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.paddingLeft, R.attr.paddingTop, R.attr.paddingRight, R.attr.paddingBottom}, i2, i3);
            kotlin.jvm.internal.i.e(typedArrayObtainStyledAttributes, "context.theme.obtainStyledAttributes(attrs, attrsResources, defStyleAttr, defStyleRes)");
            try {
                setPadding(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0));
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    public void callExternalOnClickListener(@Nullable View v) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            View.OnClickListener onClickListener = this.c;
            if (onClickListener == null) {
                return;
            }
            onClickListener.onClick(v);
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    public void configureButton(@NotNull Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.i.f(context, "context");
            a(context, attrs, defStyleAttr, defStyleRes);
            b(context, attrs, defStyleAttr, defStyleRes);
            c(context, attrs, defStyleAttr, defStyleRes);
            d(context, attrs, defStyleAttr, defStyleRes);
            if (dh1.a.b(this)) {
                return;
            }
            try {
                super.setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.description.e(this, 3));
            } catch (Throwable th) {
                dh1.a.a(this, th);
            }
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
        }
    }

    public final void d(Context context, AttributeSet attributeSet, int i2, int i3) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.textColor}, i2, i3);
            kotlin.jvm.internal.i.e(typedArrayObtainStyledAttributes, "context.theme.obtainStyledAttributes(attrs, colorResources, defStyleAttr, defStyleRes)");
            try {
                setTextColor(typedArrayObtainStyledAttributes.getColorStateList(0));
                typedArrayObtainStyledAttributes.recycle();
                TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.gravity}, i2, i3);
                kotlin.jvm.internal.i.e(typedArrayObtainStyledAttributes2, "context.theme.obtainStyledAttributes(attrs, gravityResources, defStyleAttr, defStyleRes)");
                try {
                    int i4 = typedArrayObtainStyledAttributes2.getInt(0, 17);
                    typedArrayObtainStyledAttributes2.recycle();
                    setGravity(i4);
                    TypedArray typedArrayObtainStyledAttributes3 = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.textSize, R.attr.textStyle, R.attr.text}, i2, i3);
                    kotlin.jvm.internal.i.e(typedArrayObtainStyledAttributes3, "context.theme.obtainStyledAttributes(attrs, attrsResources, defStyleAttr, defStyleRes)");
                    try {
                        setTextSize(0, typedArrayObtainStyledAttributes3.getDimensionPixelSize(0, 0));
                        setTypeface(Typeface.create(getTypeface(), 1));
                        String string = typedArrayObtainStyledAttributes3.getString(2);
                        typedArrayObtainStyledAttributes3.recycle();
                        setText(string);
                    } catch (Throwable th) {
                        typedArrayObtainStyledAttributes3.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    typedArrayObtainStyledAttributes2.recycle();
                    throw th2;
                }
            } catch (Throwable th3) {
                typedArrayObtainStyledAttributes.recycle();
                throw th3;
            }
        } catch (Throwable th4) {
            dh1.a.a(this, th4);
        }
    }

    @NotNull
    public Activity getActivity() {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            Context context = getContext();
            while (!(context instanceof Activity) && (context instanceof ContextWrapper)) {
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (context instanceof Activity) {
                return (Activity) context;
            }
            throw new FacebookException("Unable to get Activity.");
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    @NotNull
    public final String getAnalyticsButtonCreatedEventName() {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            return this.analyticsButtonCreatedEventName;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    @NotNull
    public final String getAnalyticsButtonTappedEventName() {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            return this.analyticsButtonTappedEventName;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    @Nullable
    public final androidx.activity.result.h getAndroidxActivityResultRegistryOwner() {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            androidx.activity.result.h activity = getActivity();
            if (activity instanceof androidx.activity.result.h) {
                return activity;
            }
            return null;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (dh1.a.b(this)) {
            return 0;
        }
        try {
            return this.e ? this.f : super.getCompoundPaddingLeft();
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return 0;
        }
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        if (dh1.a.b(this)) {
            return 0;
        }
        try {
            return this.e ? this.g : super.getCompoundPaddingRight();
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return 0;
        }
    }

    public abstract int getDefaultRequestCode();

    public int getDefaultStyleResource() {
        dh1.a.b(this);
        return 0;
    }

    @Nullable
    public final Fragment getFragment() {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            com.facebook.internal.t tVar = this.h;
            if (tVar == null) {
                return null;
            }
            return tVar.a;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    @Nullable
    public final android.app.Fragment getNativeFragment() {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            com.facebook.internal.t tVar = this.h;
            if (tVar == null) {
                return null;
            }
            return tVar.b;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    public int getRequestCode() {
        if (dh1.a.b(this)) {
            return 0;
        }
        try {
            return getDefaultRequestCode();
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return 0;
        }
    }

    public void logButtonCreated(@Nullable Context context) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            ng1.l lVar = new ng1.l(context, (String) null);
            String str = this.analyticsButtonCreatedEventName;
            p pVar = p.a;
            if (d0.c()) {
                lVar.f(null, str);
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    public void logButtonTapped(@Nullable Context context) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            ng1.l lVar = new ng1.l(context, (String) null);
            String str = this.analyticsButtonTappedEventName;
            p pVar = p.a;
            if (d0.c()) {
                lVar.f(null, str);
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    public int measureTextWidth(@Nullable String text) {
        if (dh1.a.b(this)) {
            return 0;
        }
        try {
            return (int) Math.ceil(getPaint().measureText(text));
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return 0;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            super.onAttachedToWindow();
            if (isInEditMode()) {
                return;
            }
            logButtonCreated(getContext());
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.i.f(canvas, "canvas");
            if ((getGravity() & 1) != 0) {
                int compoundPaddingLeft = getCompoundPaddingLeft();
                int compoundPaddingRight = getCompoundPaddingRight();
                int iMin = Math.min((((getWidth() - (getCompoundDrawablePadding() + compoundPaddingLeft)) - compoundPaddingRight) - measureTextWidth(getText().toString())) / 2, (compoundPaddingLeft - getPaddingLeft()) / 2);
                this.f = compoundPaddingLeft - iMin;
                this.g = compoundPaddingRight + iMin;
                this.e = true;
            }
            super.onDraw(canvas);
            this.e = false;
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    public final void setFragment(@NotNull android.app.Fragment fragment) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.i.f(fragment, "fragment");
            com.facebook.internal.t tVar = new com.facebook.internal.t();
            tVar.b = fragment;
            this.h = tVar;
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    public void setInternalOnClickListener(@Nullable View.OnClickListener l) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            this.d = l;
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener l) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            this.c = l;
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    public final void setFragment(@NotNull Fragment fragment) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.i.f(fragment, "fragment");
            com.facebook.internal.t tVar = new com.facebook.internal.t();
            tVar.a = fragment;
            this.h = tVar;
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
