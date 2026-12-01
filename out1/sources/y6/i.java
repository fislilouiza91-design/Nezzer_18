package y6;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.model.content.GradientStroke;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.layer.BaseLayer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f17168o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f17169p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final androidx.collection.e<LinearGradient> f17170q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final androidx.collection.e<RadialGradient> f17171r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RectF f17172s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final GradientType f17173t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f17174u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final z6.a<GradientColor, GradientColor> f17175v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final z6.a<PointF, PointF> f17176w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final z6.a<PointF, PointF> f17177x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    public z6.p f17178y;

    public i(LottieDrawable lottieDrawable, BaseLayer baseLayer, GradientStroke gradientStroke) {
        super(lottieDrawable, baseLayer, gradientStroke.getCapType().toPaintCap(), gradientStroke.getJoinType().toPaintJoin(), gradientStroke.getMiterLimit(), gradientStroke.getOpacity(), gradientStroke.getWidth(), gradientStroke.getLineDashPattern(), gradientStroke.getDashOffset());
        this.f17170q = new androidx.collection.e<>();
        this.f17171r = new androidx.collection.e<>();
        this.f17172s = new RectF();
        this.f17168o = gradientStroke.getName();
        this.f17173t = gradientStroke.getGradientType();
        this.f17169p = gradientStroke.isHidden();
        this.f17174u = (int) (lottieDrawable.getComposition().b() / 32.0f);
        z6.a<GradientColor, GradientColor> aVarCreateAnimation = gradientStroke.getGradientColor().createAnimation();
        this.f17175v = aVarCreateAnimation;
        aVarCreateAnimation.a(this);
        baseLayer.addAnimation(aVarCreateAnimation);
        z6.a<PointF, PointF> aVarCreateAnimation2 = gradientStroke.getStartPoint().createAnimation();
        this.f17176w = aVarCreateAnimation2;
        aVarCreateAnimation2.a(this);
        baseLayer.addAnimation(aVarCreateAnimation2);
        z6.a<PointF, PointF> aVarCreateAnimation3 = gradientStroke.getEndPoint().createAnimation();
        this.f17177x = aVarCreateAnimation3;
        aVarCreateAnimation3.a(this);
        baseLayer.addAnimation(aVarCreateAnimation3);
    }

    public final int[] a(int[] iArr) {
        z6.p pVar = this.f17178y;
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
    @Override // y6.a, com.airbnb.lottie.model.KeyPathElement
    public final <T> void addValueCallback(T t7, @Nullable e7.c<T> cVar) {
        super.addValueCallback(t7, cVar);
        if (t7 == com.airbnb.lottie.m.f6517z) {
            z6.p pVar = this.f17178y;
            BaseLayer baseLayer = this.f17109f;
            if (pVar != null) {
                baseLayer.removeAnimation(pVar);
            }
            if (cVar == null) {
                this.f17178y = null;
                return;
            }
            z6.p pVar2 = new z6.p(null, cVar);
            this.f17178y = pVar2;
            pVar2.a(this);
            baseLayer.addAnimation(this.f17178y);
        }
    }

    public final int b() {
        float f10 = this.f17176w.f17386d;
        int i10 = this.f17174u;
        int iRound = Math.round(f10 * i10);
        int iRound2 = Math.round(this.f17177x.f17386d * i10);
        int iRound3 = Math.round(this.f17175v.f17386d * i10);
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
    @Override // y6.a, y6.e
    public final void draw(Canvas canvas, Matrix matrix, int i10) {
        Shader shader;
        Shader radialGradient;
        if (this.f17169p) {
            return;
        }
        getBounds(this.f17172s, matrix, false);
        GradientType gradientType = GradientType.LINEAR;
        GradientType gradientType2 = this.f17173t;
        z6.a<GradientColor, GradientColor> aVar = this.f17175v;
        z6.a<PointF, PointF> aVar2 = this.f17177x;
        z6.a<PointF, PointF> aVar3 = this.f17176w;
        if (gradientType2 == gradientType) {
            int iB = b();
            androidx.collection.e<LinearGradient> eVar = this.f17170q;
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
            androidx.collection.e<RadialGradient> eVar2 = this.f17171r;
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
                radialGradient = new RadialGradient(f10, f11, (float) Math.hypot(pointFF4.x - f10, pointFF4.y - f11), iArrA, positions, Shader.TileMode.CLAMP);
                eVar2.put(j11, radialGradient);
                shader = radialGradient;
            }
        }
        shader.setLocalMatrix(matrix);
        this.f17112i.setShader(shader);
        super.draw(canvas, matrix, i10);
    }

    @Override // y6.c
    public final String getName() {
        return this.f17168o;
    }
}
