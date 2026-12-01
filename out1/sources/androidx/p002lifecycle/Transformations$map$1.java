package androidx.p002lifecycle;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "x", "Lkotlin/l;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class Transformations$map$1 extends Lambda implements l<Object, kotlin.l> {
    final /* synthetic */ d0<Object> $result;
    final /* synthetic */ l<Object, Object> $transform;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Transformations$map$1(d0<Object> d0Var, l<Object, Object> lVar) {
        super(1);
        this.$result = d0Var;
        this.$transform = lVar;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m84invoke(obj);
        return kotlin.l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m84invoke(Object obj) {
        this.$result.m(this.$transform.invoke(obj));
    }
}
