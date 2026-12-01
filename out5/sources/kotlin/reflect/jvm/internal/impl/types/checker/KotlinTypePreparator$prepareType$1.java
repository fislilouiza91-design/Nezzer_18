package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.jvm.internal.impl.types.s1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final /* synthetic */ class KotlinTypePreparator$prepareType$1 extends FunctionReferenceImpl implements kv1.l<rw1.d, s1> {
    public KotlinTypePreparator$prepareType$1(Object obj) {
        super(1, obj, e.class, "prepareType", "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;", 0);
    }

    @Override // kv1.l
    public final s1 invoke(rw1.d p0) {
        kotlin.jvm.internal.i.f(p0, "p0");
        return ((e) this.receiver).k(p0);
    }
}
