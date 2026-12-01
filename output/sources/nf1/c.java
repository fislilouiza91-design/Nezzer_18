package nf1;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import uf1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends Drawable implements g.b, Animatable, t2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f62895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f62896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f62897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f62898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f62899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f62900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f62901g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f62902h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Paint f62903i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f62904j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f62905k;

    public static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @VisibleForTesting
        public final g f62906a;

        public a(g gVar) {
            this.f62906a = gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable() {
            return new c(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable(Resources resources) {
            return new c(this);
        }
    }

    public c() {
        throw null;
    }

    public c(a aVar) {
        this.f62899e = true;
        this.f62901g = -1;
        this.f62895a = aVar;
    }

    private Rect getDestRect() {
        if (this.f62904j == null) {
            this.f62904j = new Rect();
        }
        return this.f62904j;
    }

    private Paint getPaint() {
        if (this.f62903i == null) {
            this.f62903i = new Paint(2);
        }
        return this.f62903i;
    }

    @Override // nf1.g.b
    public final void a() {
        Object callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        if (callback == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (getFrameIndex() == getFrameCount() - 1) {
            this.f62900f++;
        }
        int i12 = this.f62901g;
        if (i12 == -1 || this.f62900f < i12) {
            return;
        }
        ArrayList arrayList = this.f62905k;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i13 = 0; i13 < size; i13++) {
                ((t2.c.a) this.f62905k.get(i13)).a(this);
            }
        }
        stop();
    }

    @Override // t2.c
    public final void b(@NonNull t2.c.a aVar) {
        if (this.f62905k == null) {
            this.f62905k = new ArrayList();
        }
        this.f62905k.add(aVar);
    }

    public final void c() {
        l.a("You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.", !this.f62898d);
        g gVar = this.f62895a.f62906a;
        if (gVar.f62908a.f41407l.f51256c == 1) {
            invalidateSelf();
            return;
        }
        if (this.f62896b) {
            return;
        }
        this.f62896b = true;
        if (gVar.f62917j) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        ArrayList arrayList = gVar.f62910c;
        if (arrayList.contains(this)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = arrayList.isEmpty();
        arrayList.add(this);
        if (zIsEmpty && !gVar.f62913f) {
            gVar.f62913f = true;
            gVar.f62917j = false;
            gVar.a();
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        if (this.f62898d) {
            return;
        }
        if (this.f62902h) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), getDestRect());
            this.f62902h = false;
        }
        g gVar = this.f62895a.f62906a;
        g.a aVar = gVar.f62916i;
        canvas.drawBitmap(aVar != null ? aVar.f62928g : gVar.f62919l, (Rect) null, getDestRect(), getPaint());
    }

    public ByteBuffer getBuffer() {
        return this.f62895a.f62906a.f62908a.f41399d.asReadOnlyBuffer();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f62895a;
    }

    public Bitmap getCurrentFrame() {
        g gVar = this.f62895a.f62906a;
        g.a aVar = gVar.f62916i;
        return aVar != null ? aVar.f62928g : gVar.f62919l;
    }

    public Bitmap getFirstFrame() {
        return this.f62895a.f62906a.f62919l;
    }

    public int getFrameCount() {
        return this.f62895a.f62906a.f62908a.f41407l.f51256c;
    }

    public int getFrameIndex() {
        g.a aVar = this.f62895a.f62906a.f62916i;
        if (aVar != null) {
            return aVar.f62926e;
        }
        return -1;
    }

    public ef1.i<Bitmap> getFrameTransformation() {
        return this.f62895a.f62906a.f62920m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f62895a.f62906a.f62924q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f62895a.f62906a.f62923p;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int getSize() {
        g gVar = this.f62895a.f62906a;
        com.bumptech.glide.gifdecoder.a aVar = gVar.f62908a;
        return (aVar.f41405j.length * 4) + aVar.f41399d.limit() + aVar.f41404i.length + gVar.f62922o;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f62896b;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f62902h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i12) {
        getPaint().setAlpha(i12);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        getPaint().setColorFilter(colorFilter);
    }

    public void setIsRunning(boolean z12) {
        this.f62896b = z12;
    }

    public void setLoopCount(int i12) {
        if (i12 <= 0 && i12 != -1 && i12 != 0) {
            throw new IllegalArgumentException("Loop count must be greater than 0, or equal to GlideDrawable.LOOP_FOREVER, or equal to GlideDrawable.LOOP_INTRINSIC");
        }
        if (i12 != 0) {
            this.f62901g = i12;
            return;
        }
        int i13 = this.f62895a.f62906a.f62908a.f41407l.f51265l;
        int i14 = 1;
        if (i13 != -1) {
            i14 = i13 == 0 ? 0 : 1 + i13;
        }
        this.f62901g = i14 != 0 ? i14 : -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z12, boolean z13) {
        l.a("Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.", !this.f62898d);
        this.f62899e = z12;
        if (!z12) {
            this.f62896b = false;
            g gVar = this.f62895a.f62906a;
            ArrayList arrayList = gVar.f62910c;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                gVar.f62913f = false;
            }
        } else if (this.f62897c) {
            c();
        }
        return super.setVisible(z12, z13);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f62897c = true;
        this.f62900f = 0;
        if (this.f62899e) {
            c();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f62897c = false;
        this.f62896b = false;
        g gVar = this.f62895a.f62906a;
        ArrayList arrayList = gVar.f62910c;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            gVar.f62913f = false;
        }
    }
}
