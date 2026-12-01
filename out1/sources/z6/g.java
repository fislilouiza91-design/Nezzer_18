package z6;

import com.airbnb.lottie.model.content.Mask;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f17398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f17399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<Mask> f17400c;

    public g(List<Mask> list) {
        this.f17400c = list;
        this.f17398a = new ArrayList(list.size());
        this.f17399b = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f17398a.add(list.get(i10).getMaskPath().createAnimation());
            this.f17399b.add(list.get(i10).getOpacity().createAnimation());
        }
    }
}
