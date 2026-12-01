package y6;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.model.layer.BaseLayer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final BaseLayer f17226o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f17227p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f17228q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final z6.a<Integer, Integer> f17229r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public z6.p f17230s;

    public r(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapeStroke shapeStroke) {
        super(lottieDrawable, baseLayer, shapeStroke.getCapType().toPaintCap(), shapeStroke.getJoinType().toPaintJoin(), shapeStroke.getMiterLimit(), shapeStroke.getOpacity(), shapeStroke.getWidth(), shapeStroke.getLineDashPattern(), shapeStroke.getDashOffset());
        this.f17226o = baseLayer;
        this.f17227p = shapeStroke.getName();
        this.f17228q = shapeStroke.isHidden();
        z6.a<Integer, Integer> aVarCreateAnimation = shapeStroke.getColor().createAnimation();
        this.f17229r = aVarCreateAnimation;
        aVarCreateAnimation.a(this);
        baseLayer.addAnimation(aVarCreateAnimation);
    }

    @Override // y6.a, com.airbnb.lottie.model.KeyPathElement
    public final <T> void addValueCallback(T t7, @Nullable e7.c<T> cVar) {
        super.addValueCallback(t7, cVar);
        PointF pointF = com.airbnb.lottie.m.f6492a;
        z6.a<Integer, Integer> aVar = this.f17229r;
        if (t7 == 2) {
            aVar.j(cVar);
            return;
        }
        if (t7 == com.airbnb.lottie.m.f6516y) {
            z6.p pVar = this.f17230s;
            BaseLayer baseLayer = this.f17226o;
            if (pVar != null) {
                baseLayer.removeAnimation(pVar);
            }
            if (cVar == null) {
                this.f17230s = null;
                return;
            }
            z6.p pVar2 = new z6.p(null, cVar);
            this.f17230s = pVar2;
            pVar2.a(this);
            baseLayer.addAnimation(aVar);
        }
    }

    @Override // y6.a, y6.e
    public final void draw(Canvas canvas, Matrix matrix, int i10) {
        if (this.f17228q) {
            return;
        }
        z6.b bVar = (z6.b) this.f17229r;
        int iK = bVar.k(bVar.b(), bVar.d());
        x6.a aVar = this.f17112i;
        aVar.setColor(iK);
        z6.p pVar = this.f17230s;
        if (pVar != null) {
            aVar.setColorFilter((ColorFilter) pVar.f());
        }
        super.draw(canvas, matrix, i10);
    }

    @Override // y6.c
    public final String getName() {
        return this.f17227p;
    }
}
