package z6;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i extends f<PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f75204i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f75205j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public h f75206k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final PathMeasure f75207l;

    public i(List<? extends e7.a<PointF>> list) {
        super(list);
        this.f75204i = new PointF();
        this.f75205j = new float[2];
        this.f75207l = new PathMeasure();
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
    public final Object g(e7.a aVar, float f12) {
        h hVar = (h) aVar;
        Path path = hVar.f75202o;
        if (path == null) {
            return (PointF) aVar.f51943b;
        }
        e7.c<A> cVar = this.f75188e;
        if (cVar != 0) {
            hVar.f51947f.getClass();
            T t7 = hVar.f51944c;
            e();
            PointF pointF = (PointF) cVar.b(hVar.f51943b, t7);
            if (pointF != null) {
                return pointF;
            }
        }
        h hVar2 = this.f75206k;
        PathMeasure pathMeasure = this.f75207l;
        if (hVar2 != hVar) {
            pathMeasure.setPath(path, false);
            this.f75206k = hVar;
        }
        float length = pathMeasure.getLength() * f12;
        float[] fArr = this.f75205j;
        pathMeasure.getPosTan(length, fArr, null);
        PointF pointF2 = this.f75204i;
        pointF2.set(fArr[0], fArr[1]);
        return pointF2;
    }
}
