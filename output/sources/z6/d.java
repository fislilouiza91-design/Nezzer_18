package z6;

import com.airbnb.lottie.model.content.GradientColor;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends f<GradientColor> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final GradientColor f75198i;

    public d(List<e7.a<GradientColor>> list) {
        super(list);
        GradientColor gradientColor = list.get(0).f51943b;
        int size = gradientColor != null ? gradientColor.getSize() : 0;
        this.f75198i = new GradientColor(new float[size], new int[size]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // z6.a
    public final Object g(e7.a aVar, float f12) {
        GradientColor gradientColor = (GradientColor) aVar.f51943b;
        GradientColor gradientColor2 = (GradientColor) aVar.f51944c;
        GradientColor gradientColor3 = this.f75198i;
        gradientColor3.lerp(gradientColor, gradientColor2, f12);
        return gradientColor3;
    }
}
