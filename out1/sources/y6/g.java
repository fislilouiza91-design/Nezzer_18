package y6;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.ShapeFill;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements e, z6.a.InterfaceC0239a, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f17140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x6.a f17141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BaseLayer f17142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f17144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f17145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z6.a<Integer, Integer> f17146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final z6.a<Integer, Integer> f17147h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public z6.p f17148i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LottieDrawable f17149j;

    public g(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapeFill shapeFill) {
        Path path = new Path();
        this.f17140a = path;
        this.f17141b = new x6.a(1);
        this.f17145f = new ArrayList();
        this.f17142c = baseLayer;
        this.f17143d = shapeFill.getName();
        this.f17144e = shapeFill.isHidden();
        this.f17149j = lottieDrawable;
        if (shapeFill.getColor() == null || shapeFill.getOpacity() == null) {
            this.f17146g = null;
            this.f17147h = null;
            return;
        }
        path.setFillType(shapeFill.getFillType());
        z6.a<Integer, Integer> aVarCreateAnimation = shapeFill.getColor().createAnimation();
        this.f17146g = aVarCreateAnimation;
        aVarCreateAnimation.a(this);
        baseLayer.addAnimation(aVarCreateAnimation);
        z6.a<Integer, Integer> aVarCreateAnimation2 = shapeFill.getOpacity().createAnimation();
        this.f17147h = aVarCreateAnimation2;
        aVarCreateAnimation2.a(this);
        baseLayer.addAnimation(aVarCreateAnimation2);
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public final <T> void addValueCallback(T t7, @Nullable e7.c<T> cVar) {
        PointF pointF = com.airbnb.lottie.m.f6492a;
        if (t7 == 1) {
            this.f17146g.j(cVar);
            return;
        }
        if (t7 == 4) {
            this.f17147h.j(cVar);
            return;
        }
        if (t7 == com.airbnb.lottie.m.f6516y) {
            z6.p pVar = this.f17148i;
            BaseLayer baseLayer = this.f17142c;
            if (pVar != null) {
                baseLayer.removeAnimation(pVar);
            }
            if (cVar == null) {
                this.f17148i = null;
                return;
            }
            z6.p pVar2 = new z6.p(null, cVar);
            this.f17148i = pVar2;
            pVar2.a(this);
            baseLayer.addAnimation(this.f17148i);
        }
    }

    @Override // y6.e
    public final void draw(Canvas canvas, Matrix matrix, int i10) {
        if (this.f17144e) {
            return;
        }
        z6.b bVar = (z6.b) this.f17146g;
        int iK = bVar.k(bVar.b(), bVar.d());
        x6.a aVar = this.f17141b;
        aVar.setColor(iK);
        int iIntValue = (int) ((((i10 / 255.0f) * this.f17147h.f().intValue()) / 100.0f) * 255.0f);
        PointF pointF = d7.h.f12837a;
        int i11 = 0;
        aVar.setAlpha(Math.max(0, Math.min(255, iIntValue)));
        z6.p pVar = this.f17148i;
        if (pVar != null) {
            aVar.setColorFilter((ColorFilter) pVar.f());
        }
        Path path = this.f17140a;
        path.reset();
        while (true) {
            ArrayList arrayList = this.f17145f;
            if (i11 >= arrayList.size()) {
                canvas.drawPath(path, aVar);
                com.airbnb.lottie.c.a();
                return;
            } else {
                path.addPath(((m) arrayList.get(i11)).getPath(), matrix);
                i11++;
            }
        }
    }

    @Override // y6.e
    public final void getBounds(RectF rectF, Matrix matrix, boolean z10) {
        Path path = this.f17140a;
        path.reset();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f17145f;
            if (i10 >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((m) arrayList.get(i10)).getPath(), matrix);
                i10++;
            }
        }
    }

    @Override // y6.c
    public final String getName() {
        return this.f17143d;
    }

    @Override // z6.a.InterfaceC0239a
    public final void onValueChanged() {
        this.f17149j.invalidateSelf();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public final void resolveKeyPath(KeyPath keyPath, int i10, List<KeyPath> list, KeyPath keyPath2) {
        d7.h.e(keyPath, i10, list, keyPath2, this);
    }

    @Override // y6.c
    public final void setContents(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            c cVar = list2.get(i10);
            if (cVar instanceof m) {
                this.f17145f.add((m) cVar);
            }
        }
    }
}
