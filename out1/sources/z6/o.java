package z6;

import android.graphics.Matrix;
import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.Collections;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f17414a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix f17415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f17416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Matrix f17417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f17418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public a<PointF, PointF> f17419f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public a<?, PointF> f17420g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public a<e7.d, e7.d> f17421h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public a<Float, Float> f17422i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public a<Integer, Integer> f17423j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public c f17424k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public c f17425l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public a<?, Float> f17426m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public a<?, Float> f17427n;

    public o(AnimatableTransform animatableTransform) {
        this.f17419f = animatableTransform.getAnchorPoint() == null ? null : animatableTransform.getAnchorPoint().createAnimation();
        this.f17420g = animatableTransform.getPosition() == null ? null : animatableTransform.getPosition().createAnimation();
        this.f17421h = animatableTransform.getScale() == null ? null : animatableTransform.getScale().createAnimation();
        this.f17422i = animatableTransform.getRotation() == null ? null : animatableTransform.getRotation().createAnimation();
        c cVar = animatableTransform.getSkew() == null ? null : (c) animatableTransform.getSkew().createAnimation();
        this.f17424k = cVar;
        if (cVar != null) {
            this.f17415b = new Matrix();
            this.f17416c = new Matrix();
            this.f17417d = new Matrix();
            this.f17418e = new float[9];
        } else {
            this.f17415b = null;
            this.f17416c = null;
            this.f17417d = null;
            this.f17418e = null;
        }
        this.f17425l = animatableTransform.getSkewAngle() == null ? null : (c) animatableTransform.getSkewAngle().createAnimation();
        if (animatableTransform.getOpacity() != null) {
            this.f17423j = animatableTransform.getOpacity().createAnimation();
        }
        if (animatableTransform.getStartOpacity() != null) {
            this.f17426m = animatableTransform.getStartOpacity().createAnimation();
        } else {
            this.f17426m = null;
        }
        if (animatableTransform.getEndOpacity() != null) {
            this.f17427n = animatableTransform.getEndOpacity().createAnimation();
        } else {
            this.f17427n = null;
        }
    }

    public final void a(BaseLayer baseLayer) {
        baseLayer.addAnimation(this.f17423j);
        baseLayer.addAnimation(this.f17426m);
        baseLayer.addAnimation(this.f17427n);
        baseLayer.addAnimation(this.f17419f);
        baseLayer.addAnimation(this.f17420g);
        baseLayer.addAnimation(this.f17421h);
        baseLayer.addAnimation(this.f17422i);
        baseLayer.addAnimation(this.f17424k);
        baseLayer.addAnimation(this.f17425l);
    }

    public final void b(a.InterfaceC0239a interfaceC0239a) {
        a<Integer, Integer> aVar = this.f17423j;
        if (aVar != null) {
            aVar.a(interfaceC0239a);
        }
        a<?, Float> aVar2 = this.f17426m;
        if (aVar2 != null) {
            aVar2.a(interfaceC0239a);
        }
        a<?, Float> aVar3 = this.f17427n;
        if (aVar3 != null) {
            aVar3.a(interfaceC0239a);
        }
        a<PointF, PointF> aVar4 = this.f17419f;
        if (aVar4 != null) {
            aVar4.a(interfaceC0239a);
        }
        a<?, PointF> aVar5 = this.f17420g;
        if (aVar5 != null) {
            aVar5.a(interfaceC0239a);
        }
        a<e7.d, e7.d> aVar6 = this.f17421h;
        if (aVar6 != null) {
            aVar6.a(interfaceC0239a);
        }
        a<Float, Float> aVar7 = this.f17422i;
        if (aVar7 != null) {
            aVar7.a(interfaceC0239a);
        }
        c cVar = this.f17424k;
        if (cVar != null) {
            cVar.a(interfaceC0239a);
        }
        c cVar2 = this.f17425l;
        if (cVar2 != null) {
            cVar2.a(interfaceC0239a);
        }
    }

    public final <T> boolean c(T t7, @Nullable e7.c<T> cVar) {
        c cVar2;
        c cVar3;
        a<?, Float> aVar;
        a<?, Float> aVar2;
        if (t7 == com.airbnb.lottie.m.f6492a) {
            a<PointF, PointF> aVar3 = this.f17419f;
            if (aVar3 == null) {
                this.f17419f = new p(new PointF(), cVar);
                return true;
            }
            aVar3.j(cVar);
            return true;
        }
        if (t7 == com.airbnb.lottie.m.f6493b) {
            a<?, PointF> aVar4 = this.f17420g;
            if (aVar4 == null) {
                this.f17420g = new p(new PointF(), cVar);
                return true;
            }
            aVar4.j(cVar);
            return true;
        }
        if (t7 == com.airbnb.lottie.m.f6498g) {
            a<e7.d, e7.d> aVar5 = this.f17421h;
            if (aVar5 == null) {
                this.f17421h = new p(new e7.d(), cVar);
                return true;
            }
            aVar5.j(cVar);
            return true;
        }
        if (t7 == com.airbnb.lottie.m.f6499h) {
            a<Float, Float> aVar6 = this.f17422i;
            if (aVar6 == null) {
                this.f17422i = new p(Float.valueOf(0.0f), cVar);
                return true;
            }
            aVar6.j(cVar);
            return true;
        }
        if (t7 == 3) {
            a<Integer, Integer> aVar7 = this.f17423j;
            if (aVar7 == null) {
                this.f17423j = new p(100, cVar);
                return true;
            }
            aVar7.j(cVar);
            return true;
        }
        if (t7 == com.airbnb.lottie.m.f6512u && (aVar2 = this.f17426m) != null) {
            if (aVar2 == null) {
                this.f17426m = new p(100, cVar);
                return true;
            }
            aVar2.j(cVar);
            return true;
        }
        if (t7 == com.airbnb.lottie.m.f6513v && (aVar = this.f17427n) != null) {
            if (aVar == null) {
                this.f17427n = new p(100, cVar);
                return true;
            }
            aVar.j(cVar);
            return true;
        }
        if (t7 == com.airbnb.lottie.m.f6500i && (cVar3 = this.f17424k) != null) {
            if (cVar3 == null) {
                this.f17424k = new c(Collections.singletonList(new e7.a(Float.valueOf(0.0f))));
            }
            this.f17424k.j(cVar);
            return true;
        }
        if (t7 != com.airbnb.lottie.m.f6501j || (cVar2 = this.f17425l) == null) {
            return false;
        }
        if (cVar2 == null) {
            this.f17425l = new c(Collections.singletonList(new e7.a(Float.valueOf(0.0f))));
        }
        this.f17425l.j(cVar);
        return true;
    }

    public final void d() {
        for (int i10 = 0; i10 < 9; i10++) {
            this.f17418e[i10] = 0.0f;
        }
    }

    public final Matrix e() {
        Matrix matrix = this.f17414a;
        matrix.reset();
        a<?, PointF> aVar = this.f17420g;
        if (aVar != null) {
            PointF pointFF = aVar.f();
            float f10 = pointFF.x;
            if (f10 != 0.0f || pointFF.y != 0.0f) {
                matrix.preTranslate(f10, pointFF.y);
            }
        }
        a<Float, Float> aVar2 = this.f17422i;
        if (aVar2 != null) {
            float fFloatValue = aVar2 instanceof p ? aVar2.f().floatValue() : ((c) aVar2).k();
            if (fFloatValue != 0.0f) {
                matrix.preRotate(fFloatValue);
            }
        }
        if (this.f17424k != null) {
            c cVar = this.f17425l;
            float fCos = cVar == null ? 0.0f : (float) Math.cos(Math.toRadians((-cVar.k()) + 90.0f));
            c cVar2 = this.f17425l;
            float fSin = cVar2 == null ? 1.0f : (float) Math.sin(Math.toRadians((-cVar2.k()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(this.f17424k.k()));
            d();
            float[] fArr = this.f17418e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f11 = -fSin;
            fArr[3] = f11;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix2 = this.f17415b;
            matrix2.setValues(fArr);
            d();
            fArr[0] = 1.0f;
            fArr[3] = fTan;
            fArr[4] = 1.0f;
            fArr[8] = 1.0f;
            Matrix matrix3 = this.f17416c;
            matrix3.setValues(fArr);
            d();
            fArr[0] = fCos;
            fArr[1] = f11;
            fArr[3] = fSin;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix4 = this.f17417d;
            matrix4.setValues(fArr);
            matrix3.preConcat(matrix2);
            matrix4.preConcat(matrix3);
            matrix.preConcat(matrix4);
        }
        a<e7.d, e7.d> aVar3 = this.f17421h;
        if (aVar3 != null) {
            e7.d dVarF = aVar3.f();
            float f12 = dVarF.f13064a;
            if (f12 != 1.0f || dVarF.f13065b != 1.0f) {
                matrix.preScale(f12, dVarF.f13065b);
            }
        }
        a<PointF, PointF> aVar4 = this.f17419f;
        if (aVar4 != null) {
            PointF pointFF2 = aVar4.f();
            float f13 = pointFF2.x;
            if (f13 != 0.0f || pointFF2.y != 0.0f) {
                matrix.preTranslate(-f13, -pointFF2.y);
            }
        }
        return matrix;
    }

    public final Matrix f(float f10) {
        a<?, PointF> aVar = this.f17420g;
        PointF pointFF = aVar == null ? null : aVar.f();
        a<e7.d, e7.d> aVar2 = this.f17421h;
        e7.d dVarF = aVar2 == null ? null : aVar2.f();
        Matrix matrix = this.f17414a;
        matrix.reset();
        if (pointFF != null) {
            matrix.preTranslate(pointFF.x * f10, pointFF.y * f10);
        }
        if (dVarF != null) {
            double d10 = f10;
            matrix.preScale((float) Math.pow(dVarF.f13064a, d10), (float) Math.pow(dVarF.f13065b, d10));
        }
        a<Float, Float> aVar3 = this.f17422i;
        if (aVar3 != null) {
            float fFloatValue = aVar3.f().floatValue();
            a<PointF, PointF> aVar4 = this.f17419f;
            PointF pointFF2 = aVar4 != null ? aVar4.f() : null;
            matrix.preRotate(fFloatValue * f10, pointFF2 == null ? 0.0f : pointFF2.x, pointFF2 != null ? pointFF2.y : 0.0f);
        }
        return matrix;
    }
}
