package y6;

import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s implements c, z6.a.InterfaceC1118a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f74030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f74031b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ShapeTrimPath.Type f74032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z6.a<?, Float> f74033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z6.a<?, Float> f74034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z6.a<?, Float> f74035f;

    public s(BaseLayer baseLayer, ShapeTrimPath shapeTrimPath) {
        shapeTrimPath.getName();
        this.f74030a = shapeTrimPath.isHidden();
        this.f74032c = shapeTrimPath.getType();
        z6.a<Float, Float> aVarCreateAnimation = shapeTrimPath.getStart().createAnimation();
        this.f74033d = aVarCreateAnimation;
        z6.a<Float, Float> aVarCreateAnimation2 = shapeTrimPath.getEnd().createAnimation();
        this.f74034e = aVarCreateAnimation2;
        z6.a<Float, Float> aVarCreateAnimation3 = shapeTrimPath.getOffset().createAnimation();
        this.f74035f = aVarCreateAnimation3;
        baseLayer.addAnimation(aVarCreateAnimation);
        baseLayer.addAnimation(aVarCreateAnimation2);
        baseLayer.addAnimation(aVarCreateAnimation3);
        aVarCreateAnimation.a(this);
        aVarCreateAnimation2.a(this);
        aVarCreateAnimation3.a(this);
    }

    public final void a(z6.a.InterfaceC1118a interfaceC1118a) {
        this.f74031b.add(interfaceC1118a);
    }

    @Override // z6.a.InterfaceC1118a
    public final void onValueChanged() {
        int i12 = 0;
        while (true) {
            ArrayList arrayList = this.f74031b;
            if (i12 >= arrayList.size()) {
                return;
            }
            ((z6.a.InterfaceC1118a) arrayList.get(i12)).onValueChanged();
            i12++;
        }
    }

    @Override // y6.c
    public final void setContents(List<c> list, List<c> list2) {
    }
}
