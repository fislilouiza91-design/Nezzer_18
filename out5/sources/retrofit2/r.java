package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import javax.annotation.Nullable;
import okhttp3.e0;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@IgnoreJRERequirement
public final class r extends h.a {
    public static final r a = new r();

    @IgnoreJRERequirement
    public static final class a<T> implements h<e0, Optional<T>> {
        public final h<e0, T> a;

        public a(h<e0, T> hVar) {
            this.a = hVar;
        }

        @Override // retrofit2.h
        public final Object a(e0 e0Var) throws IOException {
            return androidx.appcompat.app.d.a(this.a.a(e0Var));
        }
    }

    @Override // retrofit2.h.a
    @Nullable
    public final h<e0, ?> b(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (b0.e(type) != androidx.appcompat.app.c.a()) {
            return null;
        }
        return new a(retrofit.d(b0.d(0, (ParameterizedType) type), annotationArr));
    }
}
