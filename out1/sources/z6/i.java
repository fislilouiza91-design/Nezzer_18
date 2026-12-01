package z6;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i extends f<PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f17403i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f17404j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public h f17405k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final PathMeasure f17406l;

    public i(List<? extends e7.a<PointF>> list) {
        super(list);
        this.f17403i = new PointF();
        this.f17404j = new float[2];
        this.f17406l = new PathMeasure();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // z6.a
    public final Object g(e7.a aVar, float f10) {
        h hVar = (h) aVar;
        Path path = hVar.f17401o;
        if (path == null) {
            return (PointF) aVar.f13047b;
        }
        e7.c<A> cVar = this.f17387e;
        if (cVar != 0) {
            hVar.f13051f.getClass();
            T t7 = hVar.f13048c;
            e();
            PointF pointF = (PointF) cVar.b(hVar.f13047b, t7);
            if (pointF != null) {
                return pointF;
            }
        }
        h hVar2 = this.f17405k;
        PathMeasure pathMeasure = this.f17406l;
        if (hVar2 != hVar) {
            pathMeasure.setPath(path, false);
            this.f17405k = hVar;
        }
        float length = pathMeasure.getLength() * f10;
        float[] fArr = this.f17404j;
        pathMeasure.getPosTan(length, fArr, null);
        PointF pointF2 = this.f17403i;
        pointF2.set(fArr[0], fArr[1]);
        return pointF2;
    }
}
