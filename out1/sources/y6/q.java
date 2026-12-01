package y6;

import android.graphics.Path;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.model.content.ShapePath;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q implements m, z6.a.InterfaceC0239a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f17221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LottieDrawable f17222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z6.a<?, Path> f17223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17224e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f17220a = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f17225f = new b();

    public q(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapePath shapePath) {
        shapePath.getName();
        this.f17221b = shapePath.isHidden();
        this.f17222c = lottieDrawable;
        z6.a<ShapeData, Path> aVarCreateAnimation = shapePath.getShapePath().createAnimation();
        this.f17223d = aVarCreateAnimation;
        baseLayer.addAnimation(aVarCreateAnimation);
        aVarCreateAnimation.a(this);
    }

    @Override // y6.m
    public final Path getPath() {
        boolean z10 = this.f17224e;
        Path path = this.f17220a;
        if (z10) {
            return path;
        }
        path.reset();
        if (this.f17221b) {
            this.f17224e = true;
            return path;
        }
        path.set(this.f17223d.f());
        path.setFillType(Path.FillType.EVEN_ODD);
        this.f17225f.a(path);
        this.f17224e = true;
        return path;
    }

    @Override // z6.a.InterfaceC0239a
    public final void onValueChanged() {
        this.f17224e = false;
        this.f17222c.invalidateSelf();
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
                    this.f17225f.f17120a.add(sVar);
                    sVar.a(this);
                }
            }
            i10++;
        }
    }
}
