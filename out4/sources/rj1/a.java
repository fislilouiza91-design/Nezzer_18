package rj1;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.internal.k;
import com.google.android.material.shape.MaterialShapeDrawable;
import lj1.d;
import oj1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a extends MaterialShapeDrawable implements k.b {

    @NonNull
    public final k A;

    @NonNull
    public final ViewOnLayoutChangeListenerC0122a B;

    @NonNull
    public final Rect C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public float J;
    public float K;
    public float L;
    public float M;

    @Nullable
    public CharSequence x;

    @NonNull
    public final Context y;

    @Nullable
    public final Paint.FontMetrics z;

    /* JADX INFO: renamed from: rj1.a$a, reason: collision with other inner class name */
    public class ViewOnLayoutChangeListenerC0122a implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC0122a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            a aVar = a.this;
            aVar.getClass();
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            aVar.I = iArr[0];
            view.getWindowVisibleDisplayFrame(aVar.C);
        }
    }

    public a(@NonNull Context context, @StyleRes int i) {
        super(context, null, 0, i);
        this.z = new Paint.FontMetrics();
        k kVar = new k(this);
        this.A = kVar;
        this.B = new ViewOnLayoutChangeListenerC0122a();
        this.C = new Rect();
        this.J = 1.0f;
        this.K = 1.0f;
        this.L = 0.5f;
        this.M = 1.0f;
        this.y = context;
        TextPaint textPaint = kVar.a;
        textPaint.density = context.getResources().getDisplayMetrics().density;
        textPaint.setTextAlign(Paint.Align.CENTER);
    }

    private float getTextWidth() {
        CharSequence charSequence = this.x;
        return charSequence == null ? BitmapDescriptorFactory.HUE_RED : this.A.a(charSequence.toString());
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        float fL = l();
        float f = (float) (-((Math.sqrt(2.0d) * ((double) this.H)) - ((double) this.H)));
        canvas.scale(this.J, this.K, (getBounds().width() * 0.5f) + getBounds().left, (getBounds().height() * this.L) + getBounds().top);
        canvas.translate(fL, f);
        super.draw(canvas);
        if (this.x == null) {
            canvas2 = canvas;
        } else {
            Rect bounds = getBounds();
            float fCenterY = bounds.centerY();
            k kVar = this.A;
            TextPaint textPaint = kVar.a;
            Paint.FontMetrics fontMetrics = this.z;
            textPaint.getFontMetrics(fontMetrics);
            int i = (int) (fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f));
            d dVar = kVar.f;
            TextPaint textPaint2 = kVar.a;
            if (dVar != null) {
                textPaint2.drawableState = getState();
                kVar.f.e(this.y, textPaint2, kVar.b);
                textPaint2.setAlpha((int) (this.M * 255.0f));
            }
            CharSequence charSequence = this.x;
            canvas2 = canvas;
            canvas2.drawText(charSequence, 0, charSequence.length(), bounds.centerX(), i, textPaint2);
        }
        canvas2.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) Math.max(this.A.a.getTextSize(), this.F);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) Math.max((this.D * 2) + getTextWidth(), this.E);
    }

    public int getLayoutMargin() {
        return this.G;
    }

    public int getMinHeight() {
        return this.F;
    }

    public int getMinWidth() {
        return this.E;
    }

    @Nullable
    public CharSequence getText() {
        return this.x;
    }

    @Nullable
    public d getTextAppearance() {
        return this.A.f;
    }

    public int getTextPadding() {
        return this.D;
    }

    public final float l() {
        int i;
        Rect rect = this.C;
        if (((rect.right - getBounds().right) - this.I) - this.G < 0) {
            i = ((rect.right - getBounds().right) - this.I) - this.G;
        } else {
            if (((rect.left - getBounds().left) - this.I) + this.G <= 0) {
                return BitmapDescriptorFactory.HUE_RED;
            }
            i = ((rect.left - getBounds().left) - this.I) + this.G;
        }
        return i;
    }

    public final oj1.k m() {
        float f = -l();
        float fWidth = ((float) (((double) getBounds().width()) - (Math.sqrt(2.0d) * ((double) this.H)))) / 2.0f;
        return new oj1.k(new i(this.H), Math.min(Math.max(f, -fWidth), fWidth));
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        com.google.android.material.shape.a.C0032a c0032aF = getShapeAppearanceModel().f();
        c0032aF.k = m();
        setShapeAppearanceModel(c0032aF.a());
    }

    public void setLayoutMargin(@Px int i) {
        this.G = i;
        invalidateSelf();
    }

    public void setMinHeight(@Px int i) {
        this.F = i;
        invalidateSelf();
    }

    public void setMinWidth(@Px int i) {
        this.E = i;
        invalidateSelf();
    }

    public void setRelativeToView(@Nullable View view) {
        if (view == null) {
            return;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.I = iArr[0];
        view.getWindowVisibleDisplayFrame(this.C);
        view.addOnLayoutChangeListener(this.B);
    }

    public void setRevealFraction(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.L = 1.2f;
        this.J = f;
        this.K = f;
        this.M = aj1.a.b(BitmapDescriptorFactory.HUE_RED, 1.0f, 0.19f, 1.0f, f);
        invalidateSelf();
    }

    public void setText(@Nullable CharSequence charSequence) {
        if (TextUtils.equals(this.x, charSequence)) {
            return;
        }
        this.x = charSequence;
        this.A.d = true;
        invalidateSelf();
    }

    public void setTextAppearance(@Nullable d dVar) {
        this.A.b(dVar, this.y);
    }

    public void setTextAppearanceResource(@StyleRes int i) {
        setTextAppearance(new d(this.y, i));
    }

    public void setTextPadding(@Px int i) {
        this.D = i;
        invalidateSelf();
    }

    public void setTextResource(@StringRes int i) {
        setText(this.y.getResources().getString(i));
    }
}
