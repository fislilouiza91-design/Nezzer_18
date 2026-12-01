package y6;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.CircleShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements m, z6.a.InterfaceC0239a, k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LottieDrawable f17134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z6.a<?, PointF> f17135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z6.a<?, PointF> f17136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CircleShape f17137f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f17139h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f17132a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f17138g = new b();

    public f(LottieDrawable lottieDrawable, BaseLayer baseLayer, CircleShape circleShape) {
        this.f17133b = circleShape.getName();
        this.f17134c = lottieDrawable;
        z6.a<PointF, PointF> aVarCreateAnimation = circleShape.getSize().createAnimation();
        this.f17135d = aVarCreateAnimation;
        z6.a<PointF, PointF> aVarCreateAnimation2 = circleShape.getPosition().createAnimation();
        this.f17136e = aVarCreateAnimation2;
        this.f17137f = circleShape;
        baseLayer.addAnimation(aVarCreateAnimation);
        baseLayer.addAnimation(aVarCreateAnimation2);
        aVarCreateAnimation.a(this);
        aVarCreateAnimation2.a(this);
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public final <T> void addValueCallback(T t7, @Nullable e7.c<T> cVar) {
        if (t7 == com.airbnb.lottie.m.f6494c) {
            this.f17135d.j(cVar);
        } else if (t7 == com.airbnb.lottie.m.f6497f) {
            this.f17136e.j(cVar);
        }
    }

    @Override // y6.c
    public final String getName() {
        return this.f17133b;
    }

    @Override // y6.m
    public final Path getPath() {
        boolean z10 = this.f17139h;
        Path path = this.f17132a;
        if (z10) {
            return path;
        }
        path.reset();
        CircleShape circleShape = this.f17137f;
        if (circleShape.isHidden()) {
            this.f17139h = true;
            return path;
        }
        PointF pointFF = this.f17135d.f();
        float f10 = pointFF.x / 2.0f;
        float f11 = pointFF.y / 2.0f;
        float f12 = f10 * 0.55228f;
        float f13 = f11 * 0.55228f;
        path.reset();
        if (circleShape.isReversed()) {
            float f14 = -f11;
            path.moveTo(0.0f, f14);
            float f15 = 0.0f - f12;
            float f16 = -f10;
            float f17 = 0.0f - f13;
            path.cubicTo(f15, f14, f16, f17, f16, 0.0f);
            float f18 = f13 + 0.0f;
            path.cubicTo(f16, f18, f15, f11, 0.0f, f11);
            float f19 = f12 + 0.0f;
            path.cubicTo(f19, f11, f10, f18, f10, 0.0f);
            path.cubicTo(f10, f17, f19, f14, 0.0f, f14);
        } else {
            float f20 = -f11;
            path.moveTo(0.0f, f20);
            float f21 = f12 + 0.0f;
            float f22 = 0.0f - f13;
            path.cubicTo(f21, f20, f10, f22, f10, 0.0f);
            float f23 = f13 + 0.0f;
            path.cubicTo(f10, f23, f21, f11, 0.0f, f11);
            float f24 = 0.0f - f12;
            float f25 = -f10;
            path.cubicTo(f24, f11, f25, f23, f25, 0.0f);
            path.cubicTo(f25, f22, f24, f20, 0.0f, f20);
        }
        PointF pointFF2 = this.f17136e.f();
        path.offset(pointFF2.x, pointFF2.y);
        path.close();
        this.f17138g.a(path);
        this.f17139h = true;
        return path;
    }

    @Override // z6.a.InterfaceC0239a
    public final void onValueChanged() {
        this.f17139h = false;
        this.f17134c.invalidateSelf();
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
                    this.f17138g.f17120a.add(sVar);
                    sVar.a(this);
                }
            }
            i10++;
        }
    }
}
