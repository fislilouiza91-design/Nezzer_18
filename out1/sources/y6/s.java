package y6;

import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s implements c, z6.a.InterfaceC0239a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f17231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f17232b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ShapeTrimPath.Type f17233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z6.a<?, Float> f17234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z6.a<?, Float> f17235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z6.a<?, Float> f17236f;

    public s(BaseLayer baseLayer, ShapeTrimPath shapeTrimPath) {
        shapeTrimPath.getName();
        this.f17231a = shapeTrimPath.isHidden();
        this.f17233c = shapeTrimPath.getType();
        z6.a<Float, Float> aVarCreateAnimation = shapeTrimPath.getStart().createAnimation();
        this.f17234d = aVarCreateAnimation;
        z6.a<Float, Float> aVarCreateAnimation2 = shapeTrimPath.getEnd().createAnimation();
        this.f17235e = aVarCreateAnimation2;
        z6.a<Float, Float> aVarCreateAnimation3 = shapeTrimPath.getOffset().createAnimation();
        this.f17236f = aVarCreateAnimation3;
        baseLayer.addAnimation(aVarCreateAnimation);
        baseLayer.addAnimation(aVarCreateAnimation2);
        baseLayer.addAnimation(aVarCreateAnimation3);
        aVarCreateAnimation.a(this);
        aVarCreateAnimation2.a(this);
        aVarCreateAnimation3.a(this);
    }

    public final void a(z6.a.InterfaceC0239a interfaceC0239a) {
        this.f17232b.add(interfaceC0239a);
    }

    @Override // z6.a.InterfaceC0239a
    public final void onValueChanged() {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f17232b;
            if (i10 >= arrayList.size()) {
                return;
            }
            ((z6.a.InterfaceC0239a) arrayList.get(i10)).onValueChanged();
            i10++;
        }
    }

    @Override // y6.c
    public final void setContents(List<c> list, List<c> list2) {
    }
}
