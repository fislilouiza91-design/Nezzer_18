package yy1;

import java.io.IOException;
import java.util.ArrayList;
import okhttp3.d0;
import okhttp3.u;
import okhttp3.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g {
    public int a;

    @NotNull
    public final okhttp3.internal.connection.e b;
    public final ArrayList c;
    public final int d;

    @Nullable
    public final okhttp3.internal.connection.c e;

    @NotNull
    public final y f;
    public final int g;
    public final int h;
    public final int i;

    public g(@NotNull okhttp3.internal.connection.e call, @NotNull ArrayList arrayList, int i, @Nullable okhttp3.internal.connection.c cVar, @NotNull y request, int i2, int i3, int i4) {
        kotlin.jvm.internal.i.f(call, "call");
        kotlin.jvm.internal.i.f(request, "request");
        this.b = call;
        this.c = arrayList;
        this.d = i;
        this.e = cVar;
        this.f = request;
        this.g = i2;
        this.h = i3;
        this.i = i4;
    }

    public static g b(g gVar, int i, okhttp3.internal.connection.c cVar, y yVar, int i2) {
        if ((i2 & 1) != 0) {
            i = gVar.d;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            cVar = gVar.e;
        }
        okhttp3.internal.connection.c cVar2 = cVar;
        if ((i2 & 4) != 0) {
            yVar = gVar.f;
        }
        y request = yVar;
        kotlin.jvm.internal.i.f(request, "request");
        return new g(gVar.b, gVar.c, i3, cVar2, request, gVar.g, gVar.h, gVar.i);
    }

    @Nullable
    public final okhttp3.internal.connection.h a() {
        okhttp3.internal.connection.c cVar = this.e;
        if (cVar != null) {
            return cVar.a;
        }
        return null;
    }

    @NotNull
    public final d0 c(@NotNull y request) throws IOException {
        kotlin.jvm.internal.i.f(request, "request");
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = this.d;
        if (i >= size) {
            throw new IllegalStateException("Check failed.");
        }
        this.a++;
        okhttp3.internal.connection.c cVar = this.e;
        if (cVar != null) {
            if (!cVar.d.b(request.b)) {
                throw new IllegalStateException(("network interceptor " + ((u) arrayList.get(i - 1)) + " must retain the same host and port").toString());
            }
            if (this.a != 1) {
                throw new IllegalStateException(("network interceptor " + ((u) arrayList.get(i - 1)) + " must call proceed() exactly once").toString());
            }
        }
        int i2 = i + 1;
        g gVarB = b(this, i2, null, request, 58);
        u uVar = (u) arrayList.get(i);
        d0 d0VarA = uVar.a(gVarB);
        if (d0VarA == null) {
            throw new NullPointerException("interceptor " + uVar + " returned null");
        }
        if (cVar != null && i2 < arrayList.size() && gVarB.a != 1) {
            throw new IllegalStateException(("network interceptor " + uVar + " must call proceed() exactly once").toString());
        }
        if (d0VarA.h != null) {
            return d0VarA;
        }
        throw new IllegalStateException(("interceptor " + uVar + " returned a response with no body").toString());
    }
}
