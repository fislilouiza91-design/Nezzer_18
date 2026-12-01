package com.google.android.material.badge;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.PluralsRes;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.core.view.ViewCompat;
import com.aliexpress.app.d;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.internal.k;
import com.google.android.material.internal.n;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.WeakHashMap;
import lj1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class BadgeDrawable extends Drawable implements k.b {

    @NonNull
    public final WeakReference<Context> a;

    @NonNull
    public final MaterialShapeDrawable b;

    @NonNull
    public final k c;

    @NonNull
    public final Rect d;
    public final float e;
    public final float f;
    public final float g;

    @NonNull
    public final SavedState h;
    public float i;
    public float j;
    public int k;
    public float l;
    public float m;
    public float n;

    @Nullable
    public WeakReference<View> o;

    @Nullable
    public WeakReference<FrameLayout> p;

    @Retention(RetentionPolicy.SOURCE)
    public @interface BadgeGravity {
    }

    public BadgeDrawable(@NonNull Context context) {
        this.a = new WeakReference<>(context);
        n.c(context, n.b, "Theme.MaterialComponents");
        Resources resources = context.getResources();
        this.d = new Rect();
        this.b = new MaterialShapeDrawable();
        this.e = resources.getDimensionPixelSize(2131166048);
        this.g = resources.getDimensionPixelSize(2131166047);
        this.f = resources.getDimensionPixelSize(2131166053);
        k kVar = new k(this);
        this.c = kVar;
        kVar.a.setTextAlign(Paint.Align.CENTER);
        this.h = new SavedState(context);
        setTextAppearanceResource(2131952533);
    }

    @NonNull
    public static BadgeDrawable b(@NonNull Context context) {
        BadgeDrawable badgeDrawable = new BadgeDrawable(context);
        TypedArray typedArrayD = n.d(context, null, d.D, 2130968721, 2131952891, new int[0]);
        badgeDrawable.setMaxCharacterCount(typedArrayD.getInt(4, 4));
        if (typedArrayD.hasValue(5)) {
            badgeDrawable.setNumber(typedArrayD.getInt(5, 0));
        }
        badgeDrawable.setBackgroundColor(c.a(context, typedArrayD, 0).getDefaultColor());
        if (typedArrayD.hasValue(2)) {
            badgeDrawable.setBadgeTextColor(c.a(context, typedArrayD, 2).getDefaultColor());
        }
        badgeDrawable.setBadgeGravity(typedArrayD.getInt(1, 8388661));
        badgeDrawable.setHorizontalOffset(typedArrayD.getDimensionPixelOffset(3, 0));
        badgeDrawable.setVerticalOffset(typedArrayD.getDimensionPixelOffset(6, 0));
        typedArrayD.recycle();
        return badgeDrawable;
    }

    @NonNull
    private String getBadgeText() {
        if (getNumber() <= this.k) {
            return NumberFormat.getInstance().format(getNumber());
        }
        Context context = this.a.get();
        return context == null ? "" : context.getString(2131889686, Integer.valueOf(this.k), "+");
    }

    private void setTextAppearance(@Nullable lj1.d dVar) {
        Context context;
        k kVar = this.c;
        if (kVar.f == dVar || (context = this.a.get()) == null) {
            return;
        }
        kVar.b(dVar, context);
        e();
    }

    private void setTextAppearanceResource(@StyleRes int i) {
        Context context = this.a.get();
        if (context == null) {
            return;
        }
        setTextAppearance(new lj1.d(context, i));
    }

    @Override // com.google.android.material.internal.k.b
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void a() {
        invalidateSelf();
    }

    public final boolean c() {
        return this.h.number != -1;
    }

    public final void d(@NonNull View view, @Nullable FrameLayout frameLayout) {
        this.o = new WeakReference<>(view);
        this.p = new WeakReference<>(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        e();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.b.draw(canvas);
        if (c()) {
            Rect rect = new Rect();
            String badgeText = getBadgeText();
            k kVar = this.c;
            kVar.a.getTextBounds(badgeText, 0, badgeText.length(), rect);
            canvas.drawText(badgeText, this.i, this.j + (rect.height() / 2), kVar.a);
        }
    }

    public final void e() {
        Context context = this.a.get();
        WeakReference<View> weakReference = this.o;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        Rect rect2 = this.d;
        rect.set(rect2);
        Rect rect3 = new Rect();
        view.getDrawingRect(rect3);
        WeakReference<FrameLayout> weakReference2 = this.p;
        FrameLayout frameLayout = weakReference2 != null ? weakReference2.get() : null;
        if (frameLayout != null) {
            if (frameLayout == null) {
                frameLayout = (ViewGroup) view.getParent();
            }
            frameLayout.offsetDescendantRectToMyCoords(view, rect3);
        }
        SavedState savedState = this.h;
        int i = savedState.additionalVerticalOffset + savedState.verticalOffset;
        int i2 = savedState.badgeGravity;
        if (i2 == 8388691 || i2 == 8388693) {
            this.j = rect3.bottom - i;
        } else {
            this.j = rect3.top + i;
        }
        int number = getNumber();
        float f = this.f;
        if (number <= 9) {
            if (!c()) {
                f = this.e;
            }
            this.l = f;
            this.n = f;
            this.m = f;
        } else {
            this.l = f;
            this.n = f;
            this.m = (this.c.a(getBadgeText()) / 2.0f) + this.g;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(c() ? 2131166049 : 2131166046);
        int i3 = savedState.additionalHorizontalOffset + savedState.horizontalOffset;
        int i4 = savedState.badgeGravity;
        if (i4 == 8388659 || i4 == 8388691) {
            WeakHashMap weakHashMap = ViewCompat.a;
            this.i = ViewCompat.e.d(view) == 0 ? (rect3.left - this.m) + dimensionPixelSize + i3 : ((rect3.right + this.m) - dimensionPixelSize) - i3;
        } else {
            WeakHashMap weakHashMap2 = ViewCompat.a;
            this.i = ViewCompat.e.d(view) == 0 ? ((rect3.right + this.m) - dimensionPixelSize) - i3 : (rect3.left - this.m) + dimensionPixelSize + i3;
        }
        float f2 = this.i;
        float f3 = this.j;
        float f4 = this.m;
        float f5 = this.n;
        rect2.set((int) (f2 - f4), (int) (f3 - f5), (int) (f2 + f4), (int) (f3 + f5));
        MaterialShapeDrawable materialShapeDrawable = this.b;
        materialShapeDrawable.setCornerSize(this.l);
        if (rect.equals(rect2)) {
            return;
        }
        materialShapeDrawable.setBounds(rect2);
    }

    public int getAdditionalHorizontalOffset() {
        return this.h.additionalHorizontalOffset;
    }

    public int getAdditionalVerticalOffset() {
        return this.h.additionalVerticalOffset;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.h.alpha;
    }

    @ColorInt
    public int getBackgroundColor() {
        return this.b.getFillColor().getDefaultColor();
    }

    public int getBadgeGravity() {
        return this.h.badgeGravity;
    }

    @ColorInt
    public int getBadgeTextColor() {
        return this.c.a.getColor();
    }

    @Nullable
    public CharSequence getContentDescription() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        boolean zC = c();
        SavedState savedState = this.h;
        if (!zC) {
            return savedState.contentDescriptionNumberless;
        }
        if (savedState.contentDescriptionQuantityStrings <= 0 || (context = this.a.get()) == null) {
            return null;
        }
        return getNumber() <= this.k ? context.getResources().getQuantityString(savedState.contentDescriptionQuantityStrings, getNumber(), Integer.valueOf(getNumber())) : context.getString(savedState.contentDescriptionExceedsMaxBadgeNumberRes, Integer.valueOf(this.k));
    }

    @Nullable
    public FrameLayout getCustomBadgeParent() {
        WeakReference<FrameLayout> weakReference = this.p;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int getHorizontalOffset() {
        return this.h.horizontalOffset;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.d.width();
    }

    public int getMaxCharacterCount() {
        return this.h.maxCharacterCount;
    }

    public int getNumber() {
        if (c()) {
            return this.h.number;
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @NonNull
    public SavedState getSavedState() {
        return this.h;
    }

    public int getVerticalOffset() {
        return this.h.verticalOffset;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.k.b
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public void setAdditionalHorizontalOffset(int i) {
        this.h.additionalHorizontalOffset = i;
        e();
    }

    public void setAdditionalVerticalOffset(int i) {
        this.h.additionalVerticalOffset = i;
        e();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.h.alpha = i;
        this.c.a.setAlpha(i);
        invalidateSelf();
    }

    public void setBackgroundColor(@ColorInt int i) {
        this.h.backgroundColor = i;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        MaterialShapeDrawable materialShapeDrawable = this.b;
        if (materialShapeDrawable.getFillColor() != colorStateListValueOf) {
            materialShapeDrawable.setFillColor(colorStateListValueOf);
            invalidateSelf();
        }
    }

    public void setBadgeGravity(int i) {
        SavedState savedState = this.h;
        if (savedState.badgeGravity != i) {
            savedState.badgeGravity = i;
            WeakReference<View> weakReference = this.o;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            View view = this.o.get();
            WeakReference<FrameLayout> weakReference2 = this.p;
            d(view, weakReference2 != null ? weakReference2.get() : null);
        }
    }

    public void setBadgeTextColor(@ColorInt int i) {
        this.h.badgeTextColor = i;
        k kVar = this.c;
        if (kVar.a.getColor() != i) {
            kVar.a.setColor(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public void setContentDescriptionExceedsMaxBadgeNumberStringResource(@StringRes int i) {
        this.h.contentDescriptionExceedsMaxBadgeNumberRes = i;
    }

    public void setContentDescriptionNumberless(CharSequence charSequence) {
        this.h.contentDescriptionNumberless = charSequence;
    }

    public void setContentDescriptionQuantityStringsResource(@PluralsRes int i) {
        this.h.contentDescriptionQuantityStrings = i;
    }

    public void setHorizontalOffset(int i) {
        this.h.horizontalOffset = i;
        e();
    }

    public void setMaxCharacterCount(int i) {
        SavedState savedState = this.h;
        if (savedState.maxCharacterCount != i) {
            savedState.maxCharacterCount = i;
            this.k = ((int) Math.pow(10.0d, ((double) getMaxCharacterCount()) - 1.0d)) - 1;
            this.c.d = true;
            e();
            invalidateSelf();
        }
    }

    public void setNumber(int i) {
        int iMax = Math.max(0, i);
        SavedState savedState = this.h;
        if (savedState.number != iMax) {
            savedState.number = iMax;
            this.c.d = true;
            e();
            invalidateSelf();
        }
    }

    public void setVerticalOffset(int i) {
        this.h.verticalOffset = i;
        e();
    }

    public void setVisible(boolean z) {
        setVisible(z, false);
        this.h.isVisible = z;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        @Dimension(unit = 1)
        private int additionalHorizontalOffset;

        @Dimension(unit = 1)
        private int additionalVerticalOffset;
        private int alpha;

        @ColorInt
        private int backgroundColor;
        private int badgeGravity;

        @ColorInt
        private int badgeTextColor;

        @StringRes
        private int contentDescriptionExceedsMaxBadgeNumberRes;

        @Nullable
        private CharSequence contentDescriptionNumberless;

        @PluralsRes
        private int contentDescriptionQuantityStrings;

        @Dimension(unit = 1)
        private int horizontalOffset;
        private boolean isVisible;
        private int maxCharacterCount;
        private int number;

        @Dimension(unit = 1)
        private int verticalOffset;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            @NonNull
            public final SavedState createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(@NonNull Context context) {
            this.alpha = 255;
            this.number = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(2131952533, d.G3);
            typedArrayObtainStyledAttributes.getDimension(0, BitmapDescriptorFactory.HUE_RED);
            ColorStateList colorStateListA = c.a(context, typedArrayObtainStyledAttributes, 3);
            c.a(context, typedArrayObtainStyledAttributes, 4);
            c.a(context, typedArrayObtainStyledAttributes, 5);
            typedArrayObtainStyledAttributes.getInt(2, 0);
            typedArrayObtainStyledAttributes.getInt(1, 1);
            int i = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
            typedArrayObtainStyledAttributes.getResourceId(i, 0);
            typedArrayObtainStyledAttributes.getString(i);
            typedArrayObtainStyledAttributes.getBoolean(16, false);
            c.a(context, typedArrayObtainStyledAttributes, 6);
            typedArrayObtainStyledAttributes.getFloat(7, BitmapDescriptorFactory.HUE_RED);
            typedArrayObtainStyledAttributes.getFloat(8, BitmapDescriptorFactory.HUE_RED);
            typedArrayObtainStyledAttributes.getFloat(9, BitmapDescriptorFactory.HUE_RED);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(2131952533, d.q2);
            typedArrayObtainStyledAttributes2.hasValue(0);
            typedArrayObtainStyledAttributes2.getFloat(0, BitmapDescriptorFactory.HUE_RED);
            typedArrayObtainStyledAttributes2.recycle();
            this.badgeTextColor = colorStateListA.getDefaultColor();
            this.contentDescriptionNumberless = context.getString(2131889683);
            this.contentDescriptionQuantityStrings = 2131755008;
            this.contentDescriptionExceedsMaxBadgeNumberRes = 2131889685;
            this.isVisible = true;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            parcel.writeInt(this.backgroundColor);
            parcel.writeInt(this.badgeTextColor);
            parcel.writeInt(this.alpha);
            parcel.writeInt(this.number);
            parcel.writeInt(this.maxCharacterCount);
            parcel.writeString(this.contentDescriptionNumberless.toString());
            parcel.writeInt(this.contentDescriptionQuantityStrings);
            parcel.writeInt(this.badgeGravity);
            parcel.writeInt(this.horizontalOffset);
            parcel.writeInt(this.verticalOffset);
            parcel.writeInt(this.additionalHorizontalOffset);
            parcel.writeInt(this.additionalVerticalOffset);
            parcel.writeInt(this.isVisible ? 1 : 0);
        }

        public SavedState(@NonNull Parcel parcel) {
            this.alpha = 255;
            this.number = -1;
            this.backgroundColor = parcel.readInt();
            this.badgeTextColor = parcel.readInt();
            this.alpha = parcel.readInt();
            this.number = parcel.readInt();
            this.maxCharacterCount = parcel.readInt();
            this.contentDescriptionNumberless = parcel.readString();
            this.contentDescriptionQuantityStrings = parcel.readInt();
            this.badgeGravity = parcel.readInt();
            this.horizontalOffset = parcel.readInt();
            this.verticalOffset = parcel.readInt();
            this.additionalHorizontalOffset = parcel.readInt();
            this.additionalVerticalOffset = parcel.readInt();
            this.isVisible = parcel.readInt() != 0;
        }
    }
}
