package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleableRes;
import androidx.appcompat.content.res.AppCompatResources;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class TintTypedArray {
    private final Context mContext;
    private TypedValue mTypedValue;
    private final TypedArray mWrapped;

    @RequiresApi(21)
    public static class Api21Impl {
        private Api21Impl() {
        }

        @DoNotInline
        public static int getChangingConfigurations(TypedArray typedArray) {
            return typedArray.getChangingConfigurations();
        }

        @DoNotInline
        public static int getType(TypedArray typedArray, int i12) {
            return typedArray.getType(i12);
        }
    }

    private TintTypedArray(Context context, TypedArray typedArray) {
        this.mContext = context;
        this.mWrapped = typedArray;
    }

    public static TintTypedArray obtainStyledAttributes(Context context, AttributeSet attributeSet, int[] iArr) {
        return new TintTypedArray(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public boolean getBoolean(int i12, boolean z12) {
        return this.mWrapped.getBoolean(i12, z12);
    }

    @RequiresApi(21)
    public int getChangingConfigurations() {
        return Api21Impl.getChangingConfigurations(this.mWrapped);
    }

    public int getColor(int i12, int i13) {
        return this.mWrapped.getColor(i12, i13);
    }

    public ColorStateList getColorStateList(int i12) {
        int resourceId;
        ColorStateList colorStateList;
        return (!this.mWrapped.hasValue(i12) || (resourceId = this.mWrapped.getResourceId(i12, 0)) == 0 || (colorStateList = AppCompatResources.getColorStateList(this.mContext, resourceId)) == null) ? this.mWrapped.getColorStateList(i12) : colorStateList;
    }

    public float getDimension(int i12, float f12) {
        return this.mWrapped.getDimension(i12, f12);
    }

    public int getDimensionPixelOffset(int i12, int i13) {
        return this.mWrapped.getDimensionPixelOffset(i12, i13);
    }

    public int getDimensionPixelSize(int i12, int i13) {
        return this.mWrapped.getDimensionPixelSize(i12, i13);
    }

    public Drawable getDrawable(int i12) {
        int resourceId;
        return (!this.mWrapped.hasValue(i12) || (resourceId = this.mWrapped.getResourceId(i12, 0)) == 0) ? this.mWrapped.getDrawable(i12) : AppCompatResources.getDrawable(this.mContext, resourceId);
    }

    public Drawable getDrawableIfKnown(int i12) {
        int resourceId;
        if (!this.mWrapped.hasValue(i12) || (resourceId = this.mWrapped.getResourceId(i12, 0)) == 0) {
            return null;
        }
        return AppCompatDrawableManager.get().getDrawable(this.mContext, resourceId, true);
    }

    public float getFloat(int i12, float f12) {
        return this.mWrapped.getFloat(i12, f12);
    }

    @Nullable
    public Typeface getFont(@StyleableRes int i12, int i13, @Nullable androidx.core.content.res.a.e eVar) {
        int resourceId = this.mWrapped.getResourceId(i12, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.mTypedValue == null) {
            this.mTypedValue = new TypedValue();
        }
        Context context = this.mContext;
        TypedValue typedValue = this.mTypedValue;
        ThreadLocal<TypedValue> threadLocal = androidx.core.content.res.a.f2355a;
        if (context.isRestricted()) {
            return null;
        }
        return androidx.core.content.res.a.d(context, resourceId, typedValue, i13, eVar, true, false);
    }

    public float getFraction(int i12, int i13, int i14, float f12) {
        return this.mWrapped.getFraction(i12, i13, i14, f12);
    }

    public int getIndex(int i12) {
        return this.mWrapped.getIndex(i12);
    }

    public int getIndexCount() {
        return this.mWrapped.getIndexCount();
    }

    public int getInt(int i12, int i13) {
        return this.mWrapped.getInt(i12, i13);
    }

    public int getInteger(int i12, int i13) {
        return this.mWrapped.getInteger(i12, i13);
    }

    public int getLayoutDimension(int i12, String str) {
        return this.mWrapped.getLayoutDimension(i12, str);
    }

    public String getNonResourceString(int i12) {
        return this.mWrapped.getNonResourceString(i12);
    }

    public String getPositionDescription() {
        return this.mWrapped.getPositionDescription();
    }

    public int getResourceId(int i12, int i13) {
        return this.mWrapped.getResourceId(i12, i13);
    }

    public Resources getResources() {
        return this.mWrapped.getResources();
    }

    public String getString(int i12) {
        return this.mWrapped.getString(i12);
    }

    public CharSequence getText(int i12) {
        return this.mWrapped.getText(i12);
    }

    public CharSequence[] getTextArray(int i12) {
        return this.mWrapped.getTextArray(i12);
    }

    public int getType(int i12) {
        return Api21Impl.getType(this.mWrapped, i12);
    }

    public boolean getValue(int i12, TypedValue typedValue) {
        return this.mWrapped.getValue(i12, typedValue);
    }

    public TypedArray getWrappedTypeArray() {
        return this.mWrapped;
    }

    public boolean hasValue(int i12) {
        return this.mWrapped.hasValue(i12);
    }

    public int length() {
        return this.mWrapped.length();
    }

    public TypedValue peekValue(int i12) {
        return this.mWrapped.peekValue(i12);
    }

    public void recycle() {
        this.mWrapped.recycle();
    }

    public static TintTypedArray obtainStyledAttributes(Context context, AttributeSet attributeSet, int[] iArr, int i12, int i13) {
        return new TintTypedArray(context, context.obtainStyledAttributes(attributeSet, iArr, i12, i13));
    }

    public int getLayoutDimension(int i12, int i13) {
        return this.mWrapped.getLayoutDimension(i12, i13);
    }

    public static TintTypedArray obtainStyledAttributes(Context context, int i12, int[] iArr) {
        return new TintTypedArray(context, context.obtainStyledAttributes(i12, iArr));
    }
}
