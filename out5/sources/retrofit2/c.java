package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface c<R, T> {

    public static abstract class a {
        @Nullable
        public abstract c a(Type type, Annotation[] annotationArr);
    }

    Type a();

    Object b(q qVar);
}
