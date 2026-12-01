package y6;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.RectangleShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o implements z6.a.InterfaceC0239a, k, m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f17203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LottieDrawable f17204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z6.a<?, PointF> f17205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z6.a<?, PointF> f17206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final z6.a<?, Float> f17207h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f17209j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f17200a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f17201b = new RectF();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f17208i = new b();

    public o(LottieDrawable lottieDrawable, BaseLayer baseLayer, RectangleShape rectangleShape) {
        this.f17202c = rectangleShape.getName();
        this.f17203d = rectangleShape.isHidden();
        this.f17204e = lottieDrawable;
        z6.a<PointF, PointF> aVarCreateAnimation = rectangleShape.getPosition().createAnimation();
        this.f17205f = aVarCreateAnimation;
        z6.a<PointF, PointF> aVarCreateAnimation2 = rectangleShape.getSize().createAnimation();
        this.f17206g = aVarCreateAnimation2;
        z6.a<Float, Float> aVarCreateAnimation3 = rectangleShape.getCornerRadius().createAnimation();
        this.f17207h = aVarCreateAnimation3;
        baseLayer.addAnimation(aVarCreateAnimation);
        baseLayer.addAnimation(aVarCreateAnimation2);
        baseLayer.addAnimation(aVarCreateAnimation3);
        aVarCreateAnimation.a(this);
        aVarCreateAnimation2.a(this);
        aVarCreateAnimation3.a(this);
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public final <T> void addValueCallback(T t7, @Nullable e7.c<T> cVar) {
        if (t7 == com.airbnb.lottie.m.f6495d) {
            this.f17206g.j(cVar);
        } else if (t7 == com.airbnb.lottie.m.f6497f) {
            this.f17205f.j(cVar);
        } else if (t7 == com.airbnb.lottie.m.f6496e) {
            this.f17207h.j(cVar);
        }
    }

    @Override // y6.c
    public final String getName() {
        return this.f17202c;
    }

    @Override // y6.m
    public final Path getPath() {
        float f10;
        boolean z10 = this.f17209j;
        Path path = this.f17200a;
        if (z10) {
            return path;
        }
        path.reset();
        if (this.f17203d) {
            this.f17209j = true;
            return path;
        }
        PointF pointFF = this.f17206g.f();
        float f11 = pointFF.x / 2.0f;
        float f12 = pointFF.y / 2.0f;
        z6.a<?, Float> aVar = this.f17207h;
        float fK = aVar == null ? 0.0f : ((z6.c) aVar).k();
        float fMin = Math.min(f11, f12);
        if (fK > fMin) {
            fK = fMin;
        }
        PointF pointFF2 = this.f17205f.f();
        path.moveTo(pointFF2.x + f11, (pointFF2.y - f12) + fK);
        path.lineTo(pointFF2.x + f11, (pointFF2.y + f12) - fK);
        RectF rectF = this.f17201b;
        if (fK > 0.0f) {
            float f13 = pointFF2.x + f11;
            float f14 = fK * 2.0f;
            f10 = 2.0f;
            float f15 = pointFF2.y + f12;
            rectF.set(f13 - f14, f15 - f14, f13, f15);
            path.arcTo(rectF, 0.0f, 90.0f, false);
        } else {
            f10 = 2.0f;
        }
        path.lineTo((pointFF2.x - f11) + fK, pointFF2.y + f12);
        if (fK > 0.0f) {
            float f16 = pointFF2.x - f11;
            float f17 = pointFF2.y + f12;
            float f18 = fK * f10;
            rectF.set(f16, f17 - f18, f18 + f16, f17);
            path.arcTo(rectF, 90.0f, 90.0f, false);
        }
        path.lineTo(pointFF2.x - f11, (pointFF2.y - f12) + fK);
        if (fK > 0.0f) {
            float f19 = pointFF2.x - f11;
            float f20 = pointFF2.y - f12;
            float f21 = fK * f10;
            rectF.set(f19, f20, f19 + f21, f21 + f20);
            path.arcTo(rectF, 180.0f, 90.0f, false);
        }
        path.lineTo((pointFF2.x + f11) - fK, pointFF2.y - f12);
        if (fK > 0.0f) {
            float f22 = pointFF2.x + f11;
            float f23 = fK * f10;
            float f24 = pointFF2.y - f12;
            rectF.set(f22 - f23, f24, f22, f23 + f24);
            path.arcTo(rectF, 270.0f, 90.0f, false);
        }
        path.close();
        this.f17208i.a(path);
        this.f17209j = true;
        return path;
    }

    @Override // z6.a.InterfaceC0239a
    public final void onValueChanged() {
        this.f17209j = false;
        this.f17204e.invalidateSelf();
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
                    this.f17208i.f17120a.add(sVar);
                    sVar.a(this);
                }
            }
            i10++;
        }
    }
}
