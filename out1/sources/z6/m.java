package z6;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m extends a<PointF, PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f17411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a<Float, Float> f17412j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a<Float, Float> f17413k;

    public m(a<Float, Float> aVar, a<Float, Float> aVar2) {
        super(Collections.EMPTY_LIST);
        this.f17411i = new PointF();
        this.f17412j = aVar;
        this.f17413k = aVar2;
        i(this.f17386d);
    }

    @Override // z6.a
    public final PointF f() {
        return this.f17411i;
    }

    @Override // z6.a
    public final PointF g(e7.a<PointF> aVar, float f10) {
        return this.f17411i;
    }

    @Override // z6.a
    public final void i(float f10) {
        a<Float, Float> aVar = this.f17412j;
        aVar.i(f10);
        a<Float, Float> aVar2 = this.f17413k;
        aVar2.i(f10);
        this.f17411i.set(aVar.f().floatValue(), aVar2.f().floatValue());
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f17383a;
            if (i10 >= arrayList.size()) {
                return;
            }
            ((a.InterfaceC0239a) arrayList.get(i10)).onValueChanged();
            i10++;
        }
    }
}
