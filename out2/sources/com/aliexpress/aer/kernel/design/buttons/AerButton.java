package com.aliexpress.aer.kernel.design.buttons;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.style.DynamicDrawableSpan;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.swiperefreshlayout.widget.CircularProgressDrawable;
import com.aliexpress.app.d;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fR$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/aliexpress/aer/kernel/design/buttons/AerButton;", "Landroidx/appcompat/widget/AppCompatButton;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/l;", "showProgress", "()V", "hideProgress", InitSecurityBridge.BLANK_STRING, "isProgress", "()Z", "setProgress", "(Z)V", "res-common_release"}, k = 1, mv = {1, 4, 2})
public final class AerButton extends AppCompatButton {
    public final CircularProgressDrawable a;
    public final SpannableString b;
    public CharSequence c;
    public final int d;
    public final c e;
    public HashMap f;

    public static final class a implements Drawable.Callback {
        public a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void invalidateDrawable(@NotNull Drawable drawable) {
            i.f(drawable, "who");
            AerButton.this.invalidate();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void scheduleDrawable(@NotNull Drawable drawable, @NotNull Runnable runnable, long j) {
            i.f(drawable, "who");
            i.f(runnable, "what");
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void unscheduleDrawable(@NotNull Drawable drawable, @NotNull Runnable runnable) {
            i.f(drawable, "who");
            i.f(runnable, "what");
        }
    }

    public static final class b extends DynamicDrawableSpan {
        public final /* synthetic */ LayerDrawable a;

        public b(LayerDrawable layerDrawable) {
            this.a = layerDrawable;
        }

        @Override // android.text.style.DynamicDrawableSpan
        @NotNull
        public final Drawable getDrawable() {
            return this.a;
        }
    }

    public static final class c implements TextWatcher {
        public c() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            AerButton.this.c = charSequence;
        }
    }

    @JvmOverloads
    public AerButton(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this.f;
        if (map != null) {
            map.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View _$_findCachedViewById(int i) {
        if (this.f == null) {
            this.f = new HashMap();
        }
        View view = (View) this.f.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.f.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hideProgress() {
        setMinWidth(this.d);
        this.a.stop();
        setText(this.c);
        setEnabled(true);
        setActivated(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isProgress() {
        return !isActivated();
    }

    public final void setProgress(boolean z) {
        if (z) {
            showProgress();
        } else {
            hideProgress();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showProgress() {
        setMinWidth(getWidth());
        c cVar = this.e;
        removeTextChangedListener(cVar);
        this.a.start();
        setText(this.b);
        setEnabled(false);
        setActivated(false);
        addTextChangedListener(cVar);
    }

    @JvmOverloads
    public AerButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ AerButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public AerButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        i.f(context, "context");
        c cVar = new c();
        this.e = cVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.k, i, 0);
        int color = typedArrayObtainStyledAttributes.getColor(2, -1);
        int color2 = typedArrayObtainStyledAttributes.getColor(1, 0);
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, android.taobao.windvane.cache.b.b(2));
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, android.taobao.windvane.cache.b.b(9));
        this.d = (int) typedArrayObtainStyledAttributes.getDimension(0, android.taobao.windvane.cache.b.b(88));
        typedArrayObtainStyledAttributes.recycle();
        int i2 = ((int) (dimension + dimension2)) * 2;
        Drawable circularProgressDrawable = new CircularProgressDrawable(context);
        circularProgressDrawable.setColorSchemeColors(new int[]{color});
        circularProgressDrawable.setCenterRadius(dimension);
        circularProgressDrawable.setStrokeWidth(dimension2);
        circularProgressDrawable.setBounds(0, 0, i2, i2);
        l lVar = l.a;
        this.a = circularProgressDrawable;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setStroke((int) dimension2, color2);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, circularProgressDrawable});
        layerDrawable.setBounds(0, 0, i2, i2);
        circularProgressDrawable.setCallback(new a());
        b bVar = new b(layerDrawable);
        SpannableString spannableString = new SpannableString(" ");
        spannableString.setSpan(bVar, 0, 1, 33);
        this.b = spannableString;
        this.c = getText();
        addTextChangedListener(cVar);
        setActivated(true);
    }
}
