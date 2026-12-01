package y6;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.model.content.GradientFill;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements e, z6.a.InterfaceC0239a, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f17150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f17151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BaseLayer f17152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.collection.e<LinearGradient> f17153d = new androidx.collection.e<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.collection.e<RadialGradient> f17154e = new androidx.collection.e<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f17155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x6.a f17156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f17157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f17158i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final GradientType f17159j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final z6.a<GradientColor, GradientColor> f17160k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final z6.a<Integer, Integer> f17161l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final z6.a<PointF, PointF> f17162m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final z6.a<PointF, PointF> f17163n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public z6.p f17164o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public z6.p f17165p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final LottieDrawable f17166q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f17167r;

    public h(LottieDrawable lottieDrawable, BaseLayer baseLayer, GradientFill gradientFill) {
        Path path = new Path();
        this.f17155f = path;
        this.f17156g = new x6.a(1);
        this.f17157h = new RectF();
        this.f17158i = new ArrayList();
        this.f17152c = baseLayer;
        this.f17150a = gradientFill.getName();
        this.f17151b = gradientFill.isHidden();
        this.f17166q = lottieDrawable;
        this.f17159j = gradientFill.getGradientType();
        path.setFillType(gradientFill.getFillType());
        this.f17167r = (int) (lottieDrawable.getComposition().b() / 32.0f);
        z6.a<GradientColor, GradientColor> aVarCreateAnimation = gradientFill.getGradientColor().createAnimation();
        this.f17160k = aVarCreateAnimation;
        aVarCreateAnimation.a(this);
        baseLayer.addAnimation(aVarCreateAnimation);
        z6.a<Integer, Integer> aVarCreateAnimation2 = gradientFill.getOpacity().createAnimation();
        this.f17161l = aVarCreateAnimation2;
        aVarCreateAnimation2.a(this);
        baseLayer.addAnimation(aVarCreateAnimation2);
        z6.a<PointF, PointF> aVarCreateAnimation3 = gradientFill.getStartPoint().createAnimation();
        this.f17162m = aVarCreateAnimation3;
        aVarCreateAnimation3.a(this);
        baseLayer.addAnimation(aVarCreateAnimation3);
        z6.a<PointF, PointF> aVarCreateAnimation4 = gradientFill.getEndPoint().createAnimation();
        this.f17163n = aVarCreateAnimation4;
        aVarCreateAnimation4.a(this);
        baseLayer.addAnimation(aVarCreateAnimation4);
    }

    public final int[] a(int[] iArr) {
        z6.p pVar = this.f17165p;
        if (pVar != null) {
            Integer[] numArr = (Integer[]) pVar.f();
            int i10 = 0;
            if (iArr.length == numArr.length) {
                while (i10 < iArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i10 < numArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            }
        }
        return iArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.model.KeyPathElement
    public final <T> void addValueCallback(T t7, @Nullable e7.c<T> cVar) {
        PointF pointF = com.airbnb.lottie.m.f6492a;
        if (t7 == 4) {
            this.f17161l.j(cVar);
            return;
        }
        ColorFilter colorFilter = com.airbnb.lottie.m.f6516y;
        BaseLayer baseLayer = this.f17152c;
        if (t7 == colorFilter) {
            z6.p pVar = this.f17164o;
            if (pVar != null) {
                baseLayer.removeAnimation(pVar);
            }
            if (cVar == null) {
                this.f17164o = null;
                return;
            }
            z6.p pVar2 = new z6.p(null, cVar);
            this.f17164o = pVar2;
            pVar2.a(this);
            baseLayer.addAnimation(this.f17164o);
            return;
        }
        if (t7 == com.airbnb.lottie.m.f6517z) {
            z6.p pVar3 = this.f17165p;
            if (pVar3 != null) {
                baseLayer.removeAnimation(pVar3);
            }
            if (cVar == null) {
                this.f17165p = null;
                return;
            }
            z6.p pVar4 = new z6.p(null, cVar);
            this.f17165p = pVar4;
            pVar4.a(this);
            baseLayer.addAnimation(this.f17165p);
        }
    }

    public final int b() {
        float f10 = this.f17162m.f17386d;
        int i10 = this.f17167r;
        int iRound = Math.round(f10 * i10);
        int iRound2 = Math.round(this.f17163n.f17386d * i10);
        int iRound3 = Math.round(this.f17160k.f17386d * i10);
        int i11 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i11 = i11 * 31 * iRound2;
        }
        return iRound3 != 0 ? i11 * 31 * iRound3 : i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // y6.e
    public final void draw(Canvas canvas, Matrix matrix, int i10) {
        Shader shader;
        Shader radialGradient;
        if (this.f17151b) {
            return;
        }
        Path path = this.f17155f;
        path.reset();
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f17158i;
            if (i11 >= arrayList.size()) {
                break;
            }
            path.addPath(((m) arrayList.get(i11)).getPath(), matrix);
            i11++;
        }
        path.computeBounds(this.f17157h, false);
        GradientType gradientType = GradientType.LINEAR;
        GradientType gradientType2 = this.f17159j;
        z6.a<GradientColor, GradientColor> aVar = this.f17160k;
        z6.a<PointF, PointF> aVar2 = this.f17163n;
        z6.a<PointF, PointF> aVar3 = this.f17162m;
        if (gradientType2 == gradientType) {
            int iB = b();
            androidx.collection.e<LinearGradient> eVar = this.f17153d;
            long j10 = iB;
            shader = (LinearGradient) eVar.get(j10);
            if (shader == null) {
                PointF pointFF = aVar3.f();
                PointF pointFF2 = aVar2.f();
                GradientColor gradientColorF = aVar.f();
                radialGradient = new LinearGradient(pointFF.x, pointFF.y, pointFF2.x, pointFF2.y, a(gradientColorF.getColors()), gradientColorF.getPositions(), Shader.TileMode.CLAMP);
                eVar.put(j10, radialGradient);
                shader = radialGradient;
            }
        } else {
            int iB2 = b();
            androidx.collection.e<RadialGradient> eVar2 = this.f17154e;
            long j11 = iB2;
            shader = (RadialGradient) eVar2.get(j11);
            if (shader == null) {
                PointF pointFF3 = aVar3.f();
                PointF pointFF4 = aVar2.f();
                GradientColor gradientColorF2 = aVar.f();
                int[] iArrA = a(gradientColorF2.getColors());
                float[] positions = gradientColorF2.getPositions();
                float f10 = pointFF3.x;
                float f11 = pointFF3.y;
                float fHypot = (float) Math.hypot(pointFF4.x - f10, pointFF4.y - f11);
                radialGradient = new RadialGradient(f10, f11, fHypot <= 0.0f ? 0.001f : fHypot, iArrA, positions, Shader.TileMode.CLAMP);
                eVar2.put(j11, radialGradient);
                shader = radialGradient;
            }
        }
        shader.setLocalMatrix(matrix);
        x6.a aVar4 = this.f17156g;
        aVar4.setShader(shader);
        z6.p pVar = this.f17164o;
        if (pVar != null) {
            aVar4.setColorFilter((ColorFilter) pVar.f());
        }
        int iIntValue = (int) ((((i10 / 255.0f) * this.f17161l.f().intValue()) / 100.0f) * 255.0f);
        PointF pointF = d7.h.f12837a;
        aVar4.setAlpha(Math.max(0, Math.min(255, iIntValue)));
        canvas.drawPath(path, aVar4);
        com.airbnb.lottie.c.a();
    }

    @Override // y6.e
    public final void getBounds(RectF rectF, Matrix matrix, boolean z10) {
        Path path = this.f17155f;
        path.reset();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f17158i;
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
        return this.f17150a;
    }

    @Override // z6.a.InterfaceC0239a
    public final void onValueChanged() {
        this.f17166q.invalidateSelf();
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
                this.f17158i.add((m) cVar);
            }
        }
    }
}
