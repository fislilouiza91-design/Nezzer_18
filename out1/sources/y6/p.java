package y6;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.Repeater;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p implements e, m, j, z6.a.InterfaceC0239a, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f17210a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f17211b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LottieDrawable f17212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BaseLayer f17213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f17214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f17215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z6.a<Float, Float> f17216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final z6.a<Float, Float> f17217h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final z6.o f17218i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f17219j;

    public p(LottieDrawable lottieDrawable, BaseLayer baseLayer, Repeater repeater) {
        this.f17212c = lottieDrawable;
        this.f17213d = baseLayer;
        this.f17214e = repeater.getName();
        this.f17215f = repeater.isHidden();
        z6.a<Float, Float> aVarCreateAnimation = repeater.getCopies().createAnimation();
        this.f17216g = aVarCreateAnimation;
        baseLayer.addAnimation(aVarCreateAnimation);
        aVarCreateAnimation.a(this);
        z6.a<Float, Float> aVarCreateAnimation2 = repeater.getOffset().createAnimation();
        this.f17217h = aVarCreateAnimation2;
        baseLayer.addAnimation(aVarCreateAnimation2);
        aVarCreateAnimation2.a(this);
        z6.o oVarCreateAnimation = repeater.getTransform().createAnimation();
        this.f17218i = oVarCreateAnimation;
        oVarCreateAnimation.a(baseLayer);
        oVarCreateAnimation.b(this);
    }

    @Override // y6.j
    public final void a(ListIterator<c> listIterator) {
        if (this.f17219j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f17219j = new d(this.f17212c, this.f17213d, "Repeater", this.f17215f, arrayList, null);
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public final <T> void addValueCallback(T t7, @Nullable e7.c<T> cVar) {
        if (this.f17218i.c(t7, cVar)) {
            return;
        }
        if (t7 == com.airbnb.lottie.m.f6504m) {
            this.f17216g.j(cVar);
        } else if (t7 == com.airbnb.lottie.m.f6505n) {
            this.f17217h.j(cVar);
        }
    }

    @Override // y6.e
    public final void draw(Canvas canvas, Matrix matrix, int i10) {
        float fFloatValue = this.f17216g.f().floatValue();
        float fFloatValue2 = this.f17217h.f().floatValue();
        z6.o oVar = this.f17218i;
        float fFloatValue3 = oVar.f17426m.f().floatValue() / 100.0f;
        float fFloatValue4 = oVar.f17427n.f().floatValue() / 100.0f;
        for (int i11 = ((int) fFloatValue) - 1; i11 >= 0; i11--) {
            Matrix matrix2 = this.f17210a;
            matrix2.set(matrix);
            float f10 = i11;
            matrix2.preConcat(oVar.f(f10 + fFloatValue2));
            this.f17219j.draw(canvas, matrix2, (int) (d7.h.d(fFloatValue3, fFloatValue4, f10 / fFloatValue) * i10));
        }
    }

    @Override // y6.e
    public final void getBounds(RectF rectF, Matrix matrix, boolean z10) {
        this.f17219j.getBounds(rectF, matrix, z10);
    }

    @Override // y6.c
    public final String getName() {
        return this.f17214e;
    }

    @Override // y6.m
    public final Path getPath() {
        Path path = this.f17219j.getPath();
        Path path2 = this.f17211b;
        path2.reset();
        float fFloatValue = this.f17216g.f().floatValue();
        float fFloatValue2 = this.f17217h.f().floatValue();
        for (int i10 = ((int) fFloatValue) - 1; i10 >= 0; i10--) {
            Matrix matrix = this.f17210a;
            matrix.set(this.f17218i.f(i10 + fFloatValue2));
            path2.addPath(path, matrix);
        }
        return path2;
    }

    @Override // z6.a.InterfaceC0239a
    public final void onValueChanged() {
        this.f17212c.invalidateSelf();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public final void resolveKeyPath(KeyPath keyPath, int i10, List<KeyPath> list, KeyPath keyPath2) {
        d7.h.e(keyPath, i10, list, keyPath2, this);
    }

    @Override // y6.c
    public final void setContents(List<c> list, List<c> list2) {
        this.f17219j.setContents(list, list2);
    }
}
