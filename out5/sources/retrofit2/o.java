package retrofit2;

import java.lang.reflect.Method;
import kotlin.KotlinNullPointerException;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o implements d<Object> {
    public final /* synthetic */ kotlinx.coroutines.j a;

    public o(kotlinx.coroutines.j jVar) {
        this.a = jVar;
    }

    @Override // retrofit2.d
    public final void a(@NotNull b<Object> call, @NotNull Throwable th) {
        kotlin.jvm.internal.i.g(call, "call");
        this.a.resumeWith(Result.m42constructorimpl(kotlin.g.a(th)));
    }

    @Override // retrofit2.d
    public final void b(@NotNull b<Object> call, @NotNull z<Object> zVar) {
        kotlin.jvm.internal.i.g(call, "call");
        boolean zH = zVar.a.h();
        kotlinx.coroutines.j jVar = this.a;
        if (!zH) {
            jVar.resumeWith(Result.m42constructorimpl(kotlin.g.a(new HttpException(zVar))));
            return;
        }
        Object obj = zVar.b;
        if (obj != null) {
            jVar.resumeWith(Result.m42constructorimpl(obj));
            return;
        }
        Object objCast = n.class.cast(call.h().f.get(n.class));
        if (objCast == null) {
            kotlin.jvm.internal.i.m();
            throw null;
        }
        StringBuilder sb = new StringBuilder("Response from ");
        Method method = ((n) objCast).a;
        Class<?> declaringClass = method.getDeclaringClass();
        kotlin.jvm.internal.i.b(declaringClass, "method.declaringClass");
        sb.append(declaringClass.getName());
        sb.append('.');
        sb.append(method.getName());
        sb.append(" was null but response body type was declared as non-null");
        jVar.resumeWith(Result.m42constructorimpl(kotlin.g.a(new KotlinNullPointerException(sb.toString()))));
    }
}
