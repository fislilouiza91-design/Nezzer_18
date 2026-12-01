package z6;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m extends a<PointF, PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f75212i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a<Float, Float> f75213j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a<Float, Float> f75214k;

    public m(a<Float, Float> aVar, a<Float, Float> aVar2) {
        super(Collections.EMPTY_LIST);
        this.f75212i = new PointF();
        this.f75213j = aVar;
        this.f75214k = aVar2;
        i(this.f75187d);
    }

    @Override // z6.a
    public final PointF f() {
        return this.f75212i;
    }

    @Override // z6.a
    public final PointF g(e7.a<PointF> aVar, float f12) {
        return this.f75212i;
    }

    @Override // z6.a
    public final void i(float f12) {
        a<Float, Float> aVar = this.f75213j;
        aVar.i(f12);
        a<Float, Float> aVar2 = this.f75214k;
        aVar2.i(f12);
        this.f75212i.set(aVar.f().floatValue(), aVar2.f().floatValue());
        int i12 = 0;
        while (true) {
            ArrayList arrayList = this.f75184a;
            if (i12 >= arrayList.size()) {
                return;
            }
            ((a.InterfaceC1118a) arrayList.get(i12)).onValueChanged();
            i12++;
        }
    }
}
