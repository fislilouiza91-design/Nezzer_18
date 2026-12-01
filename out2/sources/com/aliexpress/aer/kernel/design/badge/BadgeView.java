package com.aliexpress.aer.kernel.design.badge;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.taobao.windvane.cache.b;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.Px;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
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
import we.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u0001)B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\f2\b\b\u0001\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ1\u0010\u0015\u001a\u00020\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u0015\u001a\u00020\f2\b\b\u0001\u0010\u0017\u001a\u00020\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0015\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\f2\b\b\u0001\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u000eJ\u0017\u0010\u001b\u001a\u00020\f2\b\b\u0001\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u000eJ\u0015\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\f2\b\b\u0001\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b \u0010\u000eJ\u0017\u0010!\u001a\u00020\f2\b\b\u0001\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\u000eJ!\u0010!\u001a\u00020\f2\b\b\u0001\u0010\"\u001a\u00020\u00062\b\b\u0001\u0010#\u001a\u00020\u0006¢\u0006\u0004\b!\u0010$J\r\u0010%\u001a\u00020\f¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\f¢\u0006\u0004\b'\u0010&J\r\u0010(\u001a\u00020\f¢\u0006\u0004\b(\u0010&¨\u0006*"}, d2 = {"Lcom/aliexpress/aer/kernel/design/badge/BadgeView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "color", "Lkotlin/l;", "setBackgroundColor", "(I)V", "resId", "setBackgroundResource", InitSecurityBridge.BLANK_STRING, "iconUrl", "leftText", "rightText", "setValue", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "iconRes", "(ILjava/lang/String;Ljava/lang/String;)V", "value", "setIconMargin", "setTextColor", InitSecurityBridge.BLANK_STRING, "spValue", "setTextSize", "(F)V", "setIconColor", "setIconSize", "width", "height", "(II)V", "setupExtraSSize", "()V", "setupSSize", "setupMSize", "Size", "res-common_release"}, k = 1, mv = {1, 4, 2})
public final class BadgeView extends FrameLayout {

    @Px
    public int a;
    public String b;
    public String c;
    public Integer d;
    public String e;

    @ColorInt
    public Integer f;

    @ColorInt
    public Integer g;
    public HashMap h;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/aliexpress/aer/kernel/design/badge/BadgeView$Size;", InitSecurityBridge.BLANK_STRING, "value", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;II)V", "getValue", "()I", "XS", "S", "M", "res-common_release"}, k = 1, mv = {1, 4, 2})
    public enum Size {
        XS(0),
        S(1),
        M(2);

        private final int value;

        Size(int i) {
            this.value = i;
        }

        public final int getValue() {
            return this.value;
        }
    }

    public static final class a implements h<Object> {
        public a() {
        }

        public final boolean a(@Nullable ImageView imageView, @Nullable Object obj) {
            if (!(obj instanceof BitmapDrawable)) {
                obj = null;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
            if (bitmapDrawable == null) {
                return false;
            }
            bitmapDrawable.mutate();
            Integer num = BadgeView.this.g;
            if (num == null) {
                return false;
            }
            bitmapDrawable.setColorFilter(num.intValue(), PorterDuff.Mode.SRC_ATOP);
            return false;
        }

        public final boolean b(@Nullable ImageView imageView) {
            return false;
        }
    }

    @JvmOverloads
    public BadgeView(@NotNull Context context) {
        this(context, null, 0, 0, 14, null);
    }

    public static void setMargin$default(BadgeView badgeView, View view, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
        ViewGroup.LayoutParams layoutParams = null;
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            num2 = null;
        }
        if ((i & 4) != 0) {
            num3 = null;
        }
        if ((i & 8) != 0) {
            num4 = null;
        }
        badgeView.getClass();
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams)) {
            layoutParams2 = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        if (marginLayoutParams != null) {
            if (num != null) {
                marginLayoutParams.setMarginStart(num.intValue());
            }
            if (num2 != null) {
                marginLayoutParams.topMargin = num2.intValue();
            }
            if (num3 != null) {
                marginLayoutParams.setMarginEnd(num3.intValue());
            }
            if (num4 != null) {
                marginLayoutParams.bottomMargin = num4.intValue();
            }
            l lVar = l.a;
            layoutParams = marginLayoutParams;
        }
        view.setLayoutParams(layoutParams);
    }

    public static /* synthetic */ void setValue$default(BadgeView badgeView, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        badgeView.setValue(str, str2, str3);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this.h;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this.h == null) {
            this.h = new HashMap();
        }
        View view = (View) this.h.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.h.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final void a() {
        Object obj;
        TextView textView = (TextView) _$_findCachedViewById(2131365818);
        i.e(textView, "rightTextView");
        String str = this.c;
        if (str == null) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(str);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(2131364521);
        i.e(textView2, "leftTextView");
        String str2 = this.b;
        if (str2 == null) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setText(str2);
        }
        String str3 = this.e;
        if (str3 != null) {
            RemoteImageView remoteImageView_$_findCachedViewById = _$_findCachedViewById(2131363852);
            remoteImageView_$_findCachedViewById.load(str3);
            RemoteImageView remoteImageViewFindViewById = remoteImageView_$_findCachedViewById.findViewById(2131363852);
            i.e(remoteImageViewFindViewById, "iconView");
            remoteImageViewFindViewById.setVisibility(0);
            setMargin$default(this, remoteImageView_$_findCachedViewById, Integer.valueOf(this.b != null ? this.a : 0), null, Integer.valueOf(this.c != null ? this.a : 0), null, 10, null);
            obj = str3;
        } else {
            Integer num = this.d;
            if (num != null) {
                int iIntValue = num.intValue();
                RemoteImageView remoteImageView_$_findCachedViewById2 = _$_findCachedViewById(2131363852);
                remoteImageView_$_findCachedViewById2.setImageResource(iIntValue);
                remoteImageView_$_findCachedViewById2.setVisibility(0);
                setMargin$default(this, remoteImageView_$_findCachedViewById2, Integer.valueOf(this.b != null ? this.a : 0), null, Integer.valueOf(this.c != null ? this.a : 0), null, 10, null);
                obj = num;
            } else {
                obj = null;
            }
        }
        if (obj != null) {
            return;
        }
        RemoteImageView remoteImageView_$_findCachedViewById3 = _$_findCachedViewById(2131363852);
        i.e(remoteImageView_$_findCachedViewById3, "iconView");
        remoteImageView_$_findCachedViewById3.setVisibility(8);
        l lVar = l.a;
    }

    public final void b() {
        Integer num = this.f;
        if (num != null) {
            int iIntValue = num.intValue();
            LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(2131362295);
            i.e(linearLayout, "badgeRootContainer");
            Drawable drawableMutate = linearLayout.getBackground().mutate();
            i.e(drawableMutate, "badgeRootContainer.background.mutate()");
            drawableMutate.setColorFilter(iIntValue, PorterDuff.Mode.SRC_ATOP);
            LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(2131362295);
            i.e(linearLayout2, "badgeRootContainer");
            linearLayout2.setBackground(drawableMutate);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(@ColorInt int color) {
        this.f = Integer.valueOf(color);
        b();
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int resId) {
        ((LinearLayout) _$_findCachedViewById(2131362295)).setBackgroundResource(resId);
        b();
    }

    public final void setIconColor(@ColorInt int color) {
        this.g = Integer.valueOf(color);
        _$_findCachedViewById(2131363852).setColorFilter(color);
    }

    public final void setIconMargin(@Px int value) {
        this.a = value;
        a();
    }

    public final void setIconSize(@Px int value) {
        setIconSize(value, value);
    }

    public final void setTextColor(@ColorInt int color) {
        ((TextView) _$_findCachedViewById(2131364521)).setTextColor(color);
        ((TextView) _$_findCachedViewById(2131365818)).setTextColor(color);
    }

    public final void setTextSize(float spValue) {
        TextView textView = (TextView) _$_findCachedViewById(2131364521);
        if (textView != null) {
            textView.setTextSize(2, spValue);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(2131365818);
        if (textView2 != null) {
            textView2.setTextSize(2, spValue);
        }
    }

    public final void setValue(@Nullable String iconUrl, @Nullable String leftText, @Nullable String rightText) {
        this.e = iconUrl;
        this.d = null;
        this.b = leftText;
        this.c = rightText;
        a();
    }

    public final void setupExtraSSize() {
        setTextSize(10.0f);
        setIconSize(b.d(10));
        ((LinearLayout) _$_findCachedViewById(2131362295)).setBackgroundResource(2131230926);
        TextView textView = (TextView) _$_findCachedViewById(2131364521);
        i.e(textView, "leftTextView");
        setMargin$default(this, textView, null, null, null, Integer.valueOf(b.c(0.5f)), 7, null);
        TextView textView2 = (TextView) _$_findCachedViewById(2131365818);
        i.e(textView2, "rightTextView");
        setMargin$default(this, textView2, null, null, null, Integer.valueOf(b.c(0.5f)), 7, null);
        b();
    }

    public final void setupMSize() {
        setTextSize(16.0f);
        setIconSize(b.d(16));
        ((LinearLayout) _$_findCachedViewById(2131362295)).setBackgroundResource(2131230928);
        TextView textView = (TextView) _$_findCachedViewById(2131364521);
        i.e(textView, "leftTextView");
        setMargin$default(this, textView, null, null, null, Integer.valueOf(b.c(1.0f)), 7, null);
        TextView textView2 = (TextView) _$_findCachedViewById(2131365818);
        i.e(textView2, "rightTextView");
        setMargin$default(this, textView2, null, null, null, Integer.valueOf(b.c(1.0f)), 7, null);
        b();
    }

    public final void setupSSize() {
        setTextSize(12.0f);
        setIconSize(b.d(12));
        ((LinearLayout) _$_findCachedViewById(2131362295)).setBackgroundResource(2131230927);
        TextView textView = (TextView) _$_findCachedViewById(2131364521);
        i.e(textView, "leftTextView");
        setMargin$default(this, textView, null, null, null, Integer.valueOf(b.c(1.0f)), 7, null);
        TextView textView2 = (TextView) _$_findCachedViewById(2131365818);
        i.e(textView2, "rightTextView");
        setMargin$default(this, textView2, null, null, null, Integer.valueOf(b.c(1.0f)), 7, null);
        b();
    }

    @JvmOverloads
    public BadgeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public static /* synthetic */ void setValue$default(BadgeView badgeView, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        badgeView.setValue(i, str, str2);
    }

    public final void setIconSize(@Px int width, @Px int height) {
        RemoteImageView remoteImageView_$_findCachedViewById = _$_findCachedViewById(2131363852);
        i.e(remoteImageView_$_findCachedViewById, "iconView");
        RemoteImageView remoteImageView_$_findCachedViewById2 = _$_findCachedViewById(2131363852);
        i.e(remoteImageView_$_findCachedViewById2, "iconView");
        ViewGroup.LayoutParams layoutParams = remoteImageView_$_findCachedViewById2.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = width;
            layoutParams.height = height;
            l lVar = l.a;
        } else {
            layoutParams = null;
        }
        remoteImageView_$_findCachedViewById.setLayoutParams(layoutParams);
    }

    @JvmOverloads
    public BadgeView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public /* synthetic */ BadgeView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BadgeView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        i.f(context, "context");
        this.a = b.d(4);
        View.inflate(context, 2131558765, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.E, i, i2);
        i.e(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…efStyleAttr, defStyleRes)");
        try {
            this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, this.a);
            this.b = typedArrayObtainStyledAttributes.getString(6);
            this.c = typedArrayObtainStyledAttributes.getString(7);
            if (typedArrayObtainStyledAttributes.hasValue(5)) {
                this.e = typedArrayObtainStyledAttributes.getString(5);
            } else {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(4, 0);
                Integer numValueOf = Integer.valueOf(resourceId);
                if (resourceId == 0) {
                    numValueOf = null;
                }
                this.d = numValueOf;
            }
            int color = typedArrayObtainStyledAttributes.getColor(0, 0);
            Integer numValueOf2 = Integer.valueOf(color);
            if (color == 0) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                setBackgroundColor(numValueOf2.intValue());
            }
            int color2 = typedArrayObtainStyledAttributes.getColor(8, 0);
            Integer numValueOf3 = Integer.valueOf(color2);
            if (color2 == 0) {
                numValueOf3 = null;
            }
            if (numValueOf3 != null) {
                setTextColor(numValueOf3.intValue());
            }
            int color3 = typedArrayObtainStyledAttributes.getColor(2, 0);
            Integer numValueOf4 = color3 != 0 ? Integer.valueOf(color3) : null;
            if (numValueOf4 != null) {
                setIconColor(numValueOf4.intValue());
            }
            Size size = Size.M;
            int integer = typedArrayObtainStyledAttributes.getInteger(1, size.getValue());
            if (integer == Size.XS.getValue()) {
                setupExtraSSize();
            } else if (integer == Size.S.getValue()) {
                setupSSize();
            } else if (integer == size.getValue()) {
                setupMSize();
            } else {
                setupMSize();
            }
        } catch (Throwable unused) {
        }
        typedArrayObtainStyledAttributes.recycle();
        _$_findCachedViewById(2131363852).setImageLoadListener(new a());
        a();
    }

    public final void setValue(@DrawableRes int iconRes, @Nullable String leftText, @Nullable String rightText) {
        this.e = null;
        this.d = Integer.valueOf(iconRes);
        this.b = leftText;
        this.c = rightText;
        a();
    }
}
