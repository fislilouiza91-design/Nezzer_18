package okhttp3;

import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r extends c0 {
    public static final v d;
    public final List<String> b;
    public final List<String> c;

    public static final class a {
        public final ArrayList a = new ArrayList();
        public final ArrayList b = new ArrayList();

        @JvmOverloads
        public a() {
        }

        @NotNull
        public final void a(@NotNull String name, @NotNull String value) {
            kotlin.jvm.internal.i.f(name, "name");
            kotlin.jvm.internal.i.f(value, "value");
            ArrayList arrayList = this.a;
            t.b bVar = t.l;
            arrayList.add(t.b.a(bVar, name, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", 91));
            this.b.add(t.b.a(bVar, value, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", 91));
        }
    }

    static {
        v.f.getClass();
        d = v.a.a("application/x-www-form-urlencoded");
    }

    public r(@NotNull ArrayList encodedNames, @NotNull ArrayList encodedValues) {
        kotlin.jvm.internal.i.f(encodedNames, "encodedNames");
        kotlin.jvm.internal.i.f(encodedValues, "encodedValues");
        this.b = wy1.d.w(encodedNames);
        this.c = wy1.d.w(encodedValues);
    }

    @Override // okhttp3.c0
    public final long a() {
        return e(null, true);
    }

    @Override // okhttp3.c0
    @NotNull
    public final v b() {
        return d;
    }

    @Override // okhttp3.c0
    public final void d(@NotNull gz1.i iVar) throws IOException {
        e(iVar, false);
    }

    public final long e(gz1.i iVar, boolean z) throws EOFException {
        gz1.g gVarC;
        if (z) {
            gVarC = new gz1.g();
        } else {
            kotlin.jvm.internal.i.c(iVar);
            gVarC = iVar.c();
        }
        List<String> list = this.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                gVarC.q0(38);
            }
            gVarC.w0(list.get(i));
            gVarC.q0(61);
            gVarC.w0(this.c.get(i));
        }
        if (!z) {
            return 0L;
        }
        long j = gVarC.b;
        gVarC.f();
        return j;
    }
}
