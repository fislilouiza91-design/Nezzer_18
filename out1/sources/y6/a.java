package y6;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a implements z6.a.InterfaceC0239a, k, e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LottieDrawable f17108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BaseLayer f17109f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f17111h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final x6.a f17112i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z6.a<?, Float> f17113j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final z6.a<?, Integer> f17114k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f17115l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public final z6.a<?, Float> f17116m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public z6.p f17117n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathMeasure f17104a = new PathMeasure();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f17105b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f17106c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f17107d = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f17110g = new ArrayList();

    /* JADX INFO: renamed from: y6.a$a, reason: collision with other inner class name */
    public static final class C0232a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f17118a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final s f17119b;

        public C0232a(s sVar) {
            this.f17119b = sVar;
        }
    }

    public a(LottieDrawable lottieDrawable, BaseLayer baseLayer, Paint.Cap cap, Paint.Join join, float f10, AnimatableIntegerValue animatableIntegerValue, AnimatableFloatValue animatableFloatValue, List<AnimatableFloatValue> list, AnimatableFloatValue animatableFloatValue2) {
        x6.a aVar = new x6.a(1);
        this.f17112i = aVar;
        this.f17108e = lottieDrawable;
        this.f17109f = baseLayer;
        aVar.setStyle(Paint.Style.STROKE);
        aVar.setStrokeCap(cap);
        aVar.setStrokeJoin(join);
        aVar.setStrokeMiter(f10);
        this.f17114k = animatableIntegerValue.createAnimation();
        this.f17113j = animatableFloatValue.createAnimation();
        if (animatableFloatValue2 == null) {
            this.f17116m = null;
        } else {
            this.f17116m = animatableFloatValue2.createAnimation();
        }
        this.f17115l = new ArrayList(list.size());
        this.f17111h = new float[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f17115l.add(list.get(i10).createAnimation());
        }
        baseLayer.addAnimation(this.f17114k);
        baseLayer.addAnimation(this.f17113j);
        for (int i11 = 0; i11 < this.f17115l.size(); i11++) {
            baseLayer.addAnimation((z6.a) this.f17115l.get(i11));
        }
        z6.a<?, Float> aVar2 = this.f17116m;
        if (aVar2 != null) {
            baseLayer.addAnimation(aVar2);
        }
        this.f17114k.a(this);
        this.f17113j.a(this);
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((z6.a) this.f17115l.get(i12)).a(this);
        }
        z6.a<?, Float> aVar3 = this.f17116m;
        if (aVar3 != null) {
            aVar3.a(this);
        }
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    @CallSuper
    public <T> void addValueCallback(T t7, @Nullable e7.c<T> cVar) {
        PointF pointF = com.airbnb.lottie.m.f6492a;
        if (t7 == 4) {
            this.f17114k.j(cVar);
            return;
        }
        if (t7 == com.airbnb.lottie.m.f6502k) {
            this.f17113j.j(cVar);
            return;
        }
        if (t7 == com.airbnb.lottie.m.f6516y) {
            z6.p pVar = this.f17117n;
            BaseLayer baseLayer = this.f17109f;
            if (pVar != null) {
                baseLayer.removeAnimation(pVar);
            }
            if (cVar == null) {
                this.f17117n = null;
                return;
            }
            z6.p pVar2 = new z6.p(null, cVar);
            this.f17117n = pVar2;
            pVar2.a(this);
            baseLayer.addAnimation(this.f17117n);
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x01b6  */
    @Override // y6.e
    public void draw(Canvas canvas, Matrix matrix, int i10) {
        float[] fArr;
        float f10;
        a aVar = this;
        int i11 = 1;
        float[] fArr2 = d7.i.f12841d;
        boolean z10 = false;
        fArr2[0] = 0.0f;
        fArr2[1] = 0.0f;
        fArr2[2] = 37394.73f;
        fArr2[3] = 39575.234f;
        matrix.mapPoints(fArr2);
        if (fArr2[0] == fArr2[2] || fArr2[1] == fArr2[3]) {
            com.airbnb.lottie.c.a();
            return;
        }
        z6.e eVar = (z6.e) aVar.f17114k;
        float fK = (i10 / 255.0f) * eVar.k(eVar.b(), eVar.d());
        float f11 = 100.0f;
        PointF pointF = d7.h.f12837a;
        int iMax = Math.max(0, Math.min(255, (int) ((fK / 100.0f) * 255.0f)));
        x6.a aVar2 = aVar.f17112i;
        aVar2.setAlpha(iMax);
        aVar2.setStrokeWidth(d7.i.d(matrix) * ((z6.c) aVar.f17113j).k());
        if (aVar2.getStrokeWidth() <= 0.0f) {
            com.airbnb.lottie.c.a();
            return;
        }
        ArrayList arrayList = aVar.f17115l;
        if (arrayList.isEmpty()) {
            com.airbnb.lottie.c.a();
        } else {
            float fD = d7.i.d(matrix);
            int i12 = 0;
            while (true) {
                int size = arrayList.size();
                fArr = aVar.f17111h;
                if (i12 >= size) {
                    break;
                }
                float fFloatValue = ((Float) ((z6.a) arrayList.get(i12)).f()).floatValue();
                fArr[i12] = fFloatValue;
                if (i12 % 2 == 0) {
                    if (fFloatValue < 1.0f) {
                        fArr[i12] = 1.0f;
                    }
                } else if (fFloatValue < 0.1f) {
                    fArr[i12] = 0.1f;
                }
                fArr[i12] = fArr[i12] * fD;
                i12++;
            }
            z6.a<?, Float> aVar3 = aVar.f17116m;
            aVar2.setPathEffect(new DashPathEffect(fArr, aVar3 == null ? 0.0f : aVar3.f().floatValue() * fD));
            com.airbnb.lottie.c.a();
        }
        z6.p pVar = aVar.f17117n;
        if (pVar != null) {
            aVar2.setColorFilter((ColorFilter) pVar.f());
        }
        int i13 = 0;
        while (true) {
            ArrayList arrayList2 = aVar.f17110g;
            if (i13 >= arrayList2.size()) {
                com.airbnb.lottie.c.a();
                return;
            }
            C0232a c0232a = (C0232a) arrayList2.get(i13);
            s sVar = c0232a.f17119b;
            Path path = aVar.f17105b;
            ArrayList arrayList3 = c0232a.f17118a;
            if (sVar != null) {
                path.reset();
                for (int size2 = arrayList3.size() - i11; size2 >= 0; size2--) {
                    path.addPath(((m) arrayList3.get(size2)).getPath(), matrix);
                }
                PathMeasure pathMeasure = aVar.f17104a;
                pathMeasure.setPath(path, z10);
                float length = pathMeasure.getLength();
                while (pathMeasure.nextContour()) {
                    length += pathMeasure.getLength();
                }
                s sVar2 = c0232a.f17119b;
                float fFloatValue2 = (sVar2.f17236f.f().floatValue() * length) / 360.0f;
                float fFloatValue3 = ((sVar2.f17234d.f().floatValue() * length) / f11) + fFloatValue2;
                float fFloatValue4 = ((sVar2.f17235e.f().floatValue() * length) / f11) + fFloatValue2;
                int size3 = arrayList3.size() - i11;
                float f12 = 0.0f;
                while (size3 >= 0) {
                    Path path2 = aVar.f17106c;
                    path2.set(((m) arrayList3.get(size3)).getPath());
                    path2.transform(matrix);
                    pathMeasure.setPath(path2, z10);
                    float length2 = pathMeasure.getLength();
                    if (fFloatValue4 > length) {
                        float f13 = fFloatValue4 - length;
                        if (f13 >= f12 + length2 || f12 >= f13) {
                            f10 = f12 + length2;
                            if (f10 < fFloatValue3 && f12 <= fFloatValue4) {
                                if (f10 > fFloatValue4 || fFloatValue3 >= f12) {
                                    d7.i.a(path2, fFloatValue3 < f12 ? 0.0f : (fFloatValue3 - f12) / length2, fFloatValue4 > f10 ? 1.0f : (fFloatValue4 - f12) / length2, 0.0f);
                                    canvas.drawPath(path2, aVar2);
                                } else {
                                    canvas.drawPath(path2, aVar2);
                                }
                            }
                        } else {
                            d7.i.a(path2, fFloatValue3 > length ? (fFloatValue3 - length) / length2 : 0.0f, Math.min(f13 / length2, 1.0f), 0.0f);
                            canvas.drawPath(path2, aVar2);
                        }
                    } else {
                        f10 = f12 + length2;
                        if (f10 < fFloatValue3) {
                        }
                    }
                    f12 += length2;
                    size3--;
                    aVar = this;
                    z10 = false;
                }
                com.airbnb.lottie.c.a();
            } else {
                path.reset();
                for (int size4 = arrayList3.size() - 1; size4 >= 0; size4--) {
                    path.addPath(((m) arrayList3.get(size4)).getPath(), matrix);
                }
                com.airbnb.lottie.c.a();
                canvas.drawPath(path, aVar2);
                com.airbnb.lottie.c.a();
            }
            i13++;
            aVar = this;
            i11 = 1;
            z10 = false;
            f11 = 100.0f;
        }
    }

    @Override // y6.e
    public final void getBounds(RectF rectF, Matrix matrix, boolean z10) {
        Path path = this.f17105b;
        path.reset();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f17110g;
            if (i10 >= arrayList.size()) {
                RectF rectF2 = this.f17107d;
                path.computeBounds(rectF2, false);
                float fK = ((z6.c) this.f17113j).k() / 2.0f;
                rectF2.set(rectF2.left - fK, rectF2.top - fK, rectF2.right + fK, rectF2.bottom + fK);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                com.airbnb.lottie.c.a();
                return;
            }
            C0232a c0232a = (C0232a) arrayList.get(i10);
            for (int i11 = 0; i11 < c0232a.f17118a.size(); i11++) {
                path.addPath(((m) c0232a.f17118a.get(i11)).getPath(), matrix);
            }
            i10++;
        }
    }

    @Override // z6.a.InterfaceC0239a
    public final void onValueChanged() {
        this.f17108e.invalidateSelf();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public final void resolveKeyPath(KeyPath keyPath, int i10, List<KeyPath> list, KeyPath keyPath2) {
        d7.h.e(keyPath, i10, list, keyPath2, this);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065 A[SYNTHETIC] */
    @Override // y6.c
    public final void setContents(List<c> list, List<c> list2) {
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) list;
        C0232a c0232a = null;
        s sVar = null;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            c cVar = (c) arrayList2.get(size);
            if (cVar instanceof s) {
                s sVar2 = (s) cVar;
                if (sVar2.f17233c == ShapeTrimPath.Type.INDIVIDUALLY) {
                    sVar = sVar2;
                }
            }
        }
        if (sVar != null) {
            sVar.a(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            arrayList = this.f17110g;
            if (size2 < 0) {
                break;
            }
            c cVar2 = list2.get(size2);
            if (cVar2 instanceof s) {
                s sVar3 = (s) cVar2;
                if (sVar3.f17233c == ShapeTrimPath.Type.INDIVIDUALLY) {
                    if (c0232a != null) {
                        arrayList.add(c0232a);
                    }
                    C0232a c0232a2 = new C0232a(sVar3);
                    sVar3.a(this);
                    c0232a = c0232a2;
                } else if (!(cVar2 instanceof m)) {
                    if (c0232a == null) {
                        c0232a = new C0232a(sVar);
                    }
                    c0232a.f17118a.add((m) cVar2);
                }
            } else if (!(cVar2 instanceof m)) {
                if (c0232a == null) {
                    c0232a = new C0232a(sVar);
                }
                c0232a.f17118a.add((m) cVar2);
            }
        }
        if (c0232a != null) {
            arrayList.add(c0232a);
        }
    }
}
