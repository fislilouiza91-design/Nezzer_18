package lj1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.TypedValue;
import androidx.annotation.FontRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final ColorStateList f61169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final ColorStateList f61170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f61171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f61173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f61174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f61175g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f61176h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f61177i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f61178j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f61179k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @FontRes
    public final int f61180l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f61181m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Typeface f61182n;

    public class a extends androidx.core.content.res.a.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f61183a;

        public a(f fVar) {
            this.f61183a = fVar;
        }

        @Override // androidx.core.content.res.a.e
        /* JADX INFO: renamed from: onFontRetrievalFailed */
        public final void lambda$callbackFailAsync$1(int i12) {
            d.this.f61181m = true;
            this.f61183a.a(i12);
        }

        @Override // androidx.core.content.res.a.e
        /* JADX INFO: renamed from: onFontRetrieved */
        public final void lambda$callbackSuccessAsync$0(@NonNull Typeface typeface) {
            d dVar = d.this;
            dVar.f61182n = Typeface.create(typeface, dVar.f61172d);
            dVar.f61181m = true;
            this.f61183a.b(dVar.f61182n, false);
        }
    }

    public d(@NonNull Context context, @StyleRes int i12) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i12, com.aliexpress.app.d.G3);
        this.f61179k = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f61169a = c.a(context, typedArrayObtainStyledAttributes, 3);
        c.a(context, typedArrayObtainStyledAttributes, 4);
        c.a(context, typedArrayObtainStyledAttributes, 5);
        this.f61172d = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f61173e = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i13 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.f61180l = typedArrayObtainStyledAttributes.getResourceId(i13, 0);
        this.f61171c = typedArrayObtainStyledAttributes.getString(i13);
        typedArrayObtainStyledAttributes.getBoolean(16, false);
        this.f61170b = c.a(context, typedArrayObtainStyledAttributes, 6);
        this.f61174f = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.f61175g = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.f61176h = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i12, com.aliexpress.app.d.f25075q2);
        this.f61177i = typedArrayObtainStyledAttributes2.hasValue(0);
        this.f61178j = typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void a() {
        String str;
        Typeface typeface = this.f61182n;
        int i12 = this.f61172d;
        if (typeface == null && (str = this.f61171c) != null) {
            this.f61182n = Typeface.create(str, i12);
        }
        if (this.f61182n == null) {
            int i13 = this.f61173e;
            if (i13 == 1) {
                this.f61182n = Typeface.SANS_SERIF;
            } else if (i13 == 2) {
                this.f61182n = Typeface.SERIF;
            } else if (i13 != 3) {
                this.f61182n = Typeface.DEFAULT;
            } else {
                this.f61182n = Typeface.MONOSPACE;
            }
            this.f61182n = Typeface.create(this.f61182n, i12);
        }
    }

    @NonNull
    @VisibleForTesting
    public final Typeface b(@NonNull Context context) {
        if (this.f61181m) {
            return this.f61182n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceC = androidx.core.content.res.a.c(this.f61180l, context);
                this.f61182n = typefaceC;
                if (typefaceC != null) {
                    this.f61182n = Typeface.create(typefaceC, this.f61172d);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException | Exception unused) {
            }
        }
        a();
        this.f61181m = true;
        return this.f61182n;
    }

    public final void c(@NonNull Context context, @NonNull f fVar) {
        if (d(context)) {
            b(context);
        } else {
            a();
        }
        int i12 = this.f61180l;
        if (i12 == 0) {
            this.f61181m = true;
        }
        if (this.f61181m) {
            fVar.b(this.f61182n, true);
            return;
        }
        try {
            a aVar = new a(fVar);
            ThreadLocal<TypedValue> threadLocal = androidx.core.content.res.a.f2355a;
            if (context.isRestricted()) {
                aVar.callbackFailAsync(-4, null);
            } else {
                androidx.core.content.res.a.d(context, i12, new TypedValue(), 0, aVar, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f61181m = true;
            fVar.a(1);
        } catch (Exception unused2) {
            this.f61181m = true;
            fVar.a(-3);
        }
    }

    public final boolean d(Context context) {
        Typeface typefaceD = null;
        int i12 = this.f61180l;
        if (i12 != 0) {
            ThreadLocal<TypedValue> threadLocal = androidx.core.content.res.a.f2355a;
            if (!context.isRestricted()) {
                typefaceD = androidx.core.content.res.a.d(context, i12, new TypedValue(), 0, null, false, true);
            }
        }
        return typefaceD != null;
    }

    public final void e(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull f fVar) {
        f(context, textPaint, fVar);
        ColorStateList colorStateList = this.f61169a;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.f61170b;
        textPaint.setShadowLayer(this.f61176h, this.f61174f, this.f61175g, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public final void f(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull f fVar) {
        if (d(context)) {
            g(textPaint, b(context));
            return;
        }
        a();
        g(textPaint, this.f61182n);
        c(context, new e(this, textPaint, fVar));
    }

    public final void g(@NonNull TextPaint textPaint, @NonNull Typeface typeface) {
        textPaint.setTypeface(typeface);
        int i12 = (~typeface.getStyle()) & this.f61172d;
        textPaint.setFakeBoldText((i12 & 1) != 0);
        textPaint.setTextSkewX((i12 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f61179k);
        if (this.f61177i) {
            textPaint.setLetterSpacing(this.f61178j);
        }
    }
}
