package y6;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n implements m, z6.a.InterfaceC0239a, k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LottieDrawable f17187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PolystarShape.Type f17188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f17189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z6.a<?, Float> f17190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z6.a<?, PointF> f17191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final z6.a<?, Float> f17192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final z6.a<?, Float> f17193i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z6.a<?, Float> f17194j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final z6.a<?, Float> f17195k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final z6.a<?, Float> f17196l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f17198n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f17185a = new Path();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f17197m = new b();

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f17199a;

        static {
            int[] iArr = new int[PolystarShape.Type.values().length];
            f17199a = iArr;
            try {
                iArr[PolystarShape.Type.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17199a[PolystarShape.Type.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public n(LottieDrawable lottieDrawable, BaseLayer baseLayer, PolystarShape polystarShape) {
        this.f17187c = lottieDrawable;
        this.f17186b = polystarShape.getName();
        PolystarShape.Type type = polystarShape.getType();
        this.f17188d = type;
        this.f17189e = polystarShape.isHidden();
        z6.a<Float, Float> aVarCreateAnimation = polystarShape.getPoints().createAnimation();
        this.f17190f = aVarCreateAnimation;
        z6.a<PointF, PointF> aVarCreateAnimation2 = polystarShape.getPosition().createAnimation();
        this.f17191g = aVarCreateAnimation2;
        z6.a<Float, Float> aVarCreateAnimation3 = polystarShape.getRotation().createAnimation();
        this.f17192h = aVarCreateAnimation3;
        z6.a<Float, Float> aVarCreateAnimation4 = polystarShape.getOuterRadius().createAnimation();
        this.f17194j = aVarCreateAnimation4;
        z6.a<Float, Float> aVarCreateAnimation5 = polystarShape.getOuterRoundedness().createAnimation();
        this.f17196l = aVarCreateAnimation5;
        PolystarShape.Type type2 = PolystarShape.Type.STAR;
        if (type == type2) {
            this.f17193i = polystarShape.getInnerRadius().createAnimation();
            this.f17195k = polystarShape.getInnerRoundedness().createAnimation();
        } else {
            this.f17193i = null;
            this.f17195k = null;
        }
        baseLayer.addAnimation(aVarCreateAnimation);
        baseLayer.addAnimation(aVarCreateAnimation2);
        baseLayer.addAnimation(aVarCreateAnimation3);
        baseLayer.addAnimation(aVarCreateAnimation4);
        baseLayer.addAnimation(aVarCreateAnimation5);
        if (type == type2) {
            baseLayer.addAnimation(this.f17193i);
            baseLayer.addAnimation(this.f17195k);
        }
        aVarCreateAnimation.a(this);
        aVarCreateAnimation2.a(this);
        aVarCreateAnimation3.a(this);
        aVarCreateAnimation4.a(this);
        aVarCreateAnimation5.a(this);
        if (type == type2) {
            this.f17193i.a(this);
            this.f17195k.a(this);
        }
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public final <T> void addValueCallback(T t7, @Nullable e7.c<T> cVar) {
        z6.a<?, Float> aVar;
        z6.a<?, Float> aVar2;
        if (t7 == com.airbnb.lottie.m.f6506o) {
            this.f17190f.j(cVar);
            return;
        }
        if (t7 == com.airbnb.lottie.m.f6507p) {
            this.f17192h.j(cVar);
            return;
        }
        if (t7 == com.airbnb.lottie.m.f6497f) {
            this.f17191g.j(cVar);
            return;
        }
        if (t7 == com.airbnb.lottie.m.f6508q && (aVar2 = this.f17193i) != null) {
            aVar2.j(cVar);
            return;
        }
        if (t7 == com.airbnb.lottie.m.f6509r) {
            this.f17194j.j(cVar);
            return;
        }
        if (t7 == com.airbnb.lottie.m.f6510s && (aVar = this.f17195k) != null) {
            aVar.j(cVar);
        } else if (t7 == com.airbnb.lottie.m.f6511t) {
            this.f17196l.j(cVar);
        }
    }

    @Override // y6.c
    public final String getName() {
        return this.f17186b;
    }

    @Override // y6.m
    public final Path getPath() {
        float f10;
        float f11;
        double d10;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        boolean z10 = this.f17198n;
        Path path = this.f17185a;
        if (z10) {
            return path;
        }
        path.reset();
        if (this.f17189e) {
            this.f17198n = true;
            return path;
        }
        int i10 = a.f17199a[this.f17188d.ordinal()];
        z6.a<?, PointF> aVar = this.f17191g;
        z6.a<?, Float> aVar2 = this.f17194j;
        z6.a<?, Float> aVar3 = this.f17196l;
        z6.a<?, Float> aVar4 = this.f17192h;
        z6.a<?, Float> aVar5 = this.f17190f;
        if (i10 == 1) {
            float fFloatValue = aVar5.f().floatValue();
            double radians = Math.toRadians((aVar4 != null ? aVar4.f().floatValue() : 0.0d) - 90.0d);
            double d11 = fFloatValue;
            float f17 = (float) (6.283185307179586d / d11);
            float f18 = f17 / 2.0f;
            float f19 = fFloatValue - ((int) fFloatValue);
            if (f19 != 0.0f) {
                f10 = 2.0f;
                radians += (double) ((1.0f - f19) * f18);
            } else {
                f10 = 2.0f;
            }
            float fFloatValue2 = aVar2.f().floatValue();
            float fFloatValue3 = this.f17193i.f().floatValue();
            z6.a<?, Float> aVar6 = this.f17195k;
            float fFloatValue4 = aVar6 != null ? aVar6.f().floatValue() / 100.0f : 0.0f;
            float fFloatValue5 = aVar3 != null ? aVar3.f().floatValue() / 100.0f : 0.0f;
            if (f19 != 0.0f) {
                float fA = androidx.appcompat.graphics.drawable.a.a(fFloatValue2, fFloatValue3, f19, fFloatValue3);
                double d12 = fA;
                float fCos = (float) (Math.cos(radians) * d12);
                float fSin = (float) (Math.sin(radians) * d12);
                path.moveTo(fCos, fSin);
                f12 = fCos;
                d10 = radians + ((double) ((f17 * f19) / f10));
                f11 = f18;
                f13 = fSin;
                f14 = fA;
            } else {
                double d13 = fFloatValue2;
                float fCos2 = (float) (Math.cos(radians) * d13);
                float fSin2 = (float) (d13 * Math.sin(radians));
                path.moveTo(fCos2, fSin2);
                f11 = f18;
                d10 = radians + ((double) f11);
                f12 = fCos2;
                f13 = fSin2;
                f14 = 0.0f;
            }
            double dCeil = Math.ceil(d11);
            double d14 = 2.0d;
            double d15 = dCeil * 2.0d;
            float f20 = f13;
            float f21 = f12;
            int i11 = 0;
            boolean z11 = false;
            double d16 = d10;
            while (true) {
                double d17 = i11;
                if (d17 >= d15) {
                    break;
                }
                float f22 = z11 ? fFloatValue2 : fFloatValue3;
                float f23 = (f14 == 0.0f || d17 != d15 - d14) ? f11 : (f17 * f19) / f10;
                double d18 = (f14 == 0.0f || d17 != d15 - 1.0d) ? f22 : f14;
                float fCos3 = (float) (Math.cos(d16) * d18);
                float fSin3 = (float) (Math.sin(d16) * d18);
                if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                    path.lineTo(fCos3, fSin3);
                    f15 = f19;
                    f16 = fCos3;
                } else {
                    f15 = f19;
                    Path path2 = path;
                    float f24 = f20;
                    double dAtan2 = (float) (Math.atan2(f20, f21) - 1.5707963267948966d);
                    float fCos4 = (float) Math.cos(dAtan2);
                    float fSin4 = (float) Math.sin(dAtan2);
                    double dAtan3 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                    float fCos5 = (float) Math.cos(dAtan3);
                    float fSin5 = (float) Math.sin(dAtan3);
                    float f25 = z11 ? fFloatValue4 : fFloatValue5;
                    float f26 = z11 ? fFloatValue5 : fFloatValue4;
                    float f27 = (z11 ? fFloatValue3 : fFloatValue2) * f25 * 0.47829f;
                    float f28 = fCos4 * f27;
                    float f29 = f27 * fSin4;
                    float f30 = (z11 ? fFloatValue2 : fFloatValue3) * f26 * 0.47829f;
                    float f31 = fCos5 * f30;
                    float f32 = f30 * fSin5;
                    if (f19 != 0.0f) {
                        if (i11 == 0) {
                            f28 *= f15;
                            f29 *= f15;
                        } else if (d17 == d15 - 1.0d) {
                            f31 *= f15;
                            f32 *= f15;
                        }
                    }
                    f16 = fCos3;
                    path = path2;
                    path.cubicTo(f21 - f28, f24 - f29, f31 + fCos3, fSin3 + f32, f16, fSin3);
                }
                d16 += (double) f23;
                z11 = !z11;
                i11++;
                f21 = f16;
                f20 = fSin3;
                f19 = f15;
                f11 = f11;
                d14 = 2.0d;
            }
            PointF pointFF = aVar.f();
            path.offset(pointFF.x, pointFF.y);
            path.close();
        } else if (i10 == 2) {
            int iFloor = (int) Math.floor(aVar5.f().floatValue());
            double radians2 = Math.toRadians((aVar4 != null ? aVar4.f().floatValue() : 0.0d) - 90.0d);
            double d19 = iFloor;
            float fFloatValue6 = aVar3.f().floatValue() / 100.0f;
            float fFloatValue7 = aVar2.f().floatValue();
            double d20 = fFloatValue7;
            float fCos6 = (float) (Math.cos(radians2) * d20);
            float fSin6 = (float) (Math.sin(radians2) * d20);
            path.moveTo(fCos6, fSin6);
            double d21 = (float) (6.283185307179586d / d19);
            double dCeil2 = Math.ceil(d19);
            double d22 = radians2 + d21;
            int i12 = 0;
            while (i12 < dCeil2) {
                float fCos7 = (float) (Math.cos(d22) * d20);
                z6.a<?, PointF> aVar7 = aVar;
                float fSin7 = (float) (Math.sin(d22) * d20);
                if (fFloatValue6 != 0.0f) {
                    Path path3 = path;
                    double dAtan4 = (float) (Math.atan2(fSin6, fCos6) - 1.5707963267948966d);
                    float fCos8 = (float) Math.cos(dAtan4);
                    float fSin8 = (float) Math.sin(dAtan4);
                    double dAtan5 = (float) (Math.atan2(fSin7, fCos7) - 1.5707963267948966d);
                    float f33 = fFloatValue7 * fFloatValue6 * 0.25f;
                    float f34 = fCos8 * f33;
                    float f35 = f33 * fSin8;
                    float fCos9 = ((float) Math.cos(dAtan5)) * f33;
                    float fSin9 = fSin7 + (f33 * ((float) Math.sin(dAtan5)));
                    path = path3;
                    path.cubicTo(fCos6 - f34, fSin6 - f35, fCos9 + fCos7, fSin9, fCos7, fSin7);
                } else {
                    path.lineTo(fCos7, fSin7);
                }
                d22 += d21;
                i12++;
                fCos6 = fCos7;
                fSin6 = fSin7;
                d20 = d20;
                aVar = aVar7;
            }
            PointF pointFF2 = aVar.f();
            path.offset(pointFF2.x, pointFF2.y);
            path.close();
        }
        path.close();
        this.f17197m.a(path);
        this.f17198n = true;
        return path;
    }

    @Override // z6.a.InterfaceC0239a
    public final void onValueChanged() {
        this.f17198n = false;
        this.f17187c.invalidateSelf();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public final void resolveKeyPath(KeyPath keyPath, int i10, List<KeyPath> list, KeyPath keyPath2) {
        d7.h.e(keyPath, i10, list, keyPath2, this);
    }

    @Override // y6.c
    public final void setContents(List<c> list, List<c> list2) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i10 >= arrayList.size()) {
                return;
            }
            c cVar = (c) arrayList.get(i10);
            if (cVar instanceof s) {
                s sVar = (s) cVar;
                if (sVar.f17233c == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f17197m.f17120a.add(sVar);
                    sVar.a(this);
                }
            }
            i10++;
        }
    }
}
