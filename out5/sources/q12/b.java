package q12;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import gz1.g;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import kotlin.jvm.internal.i;
import okhttp3.a0;
import okhttp3.c0;
import okhttp3.v;
import okio.ByteString;
import retrofit2.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b<T> implements h<T, c0> {
    public static final v c;
    public static final Charset d;
    public final Gson a;
    public final TypeAdapter<T> b;

    static {
        v.f.getClass();
        c = v.a.a("application/json; charset=UTF-8");
        d = Charset.forName("UTF-8");
    }

    public b(Gson gson, TypeAdapter<T> typeAdapter) {
        this.a = gson;
        this.b = typeAdapter;
    }

    @Override // retrofit2.h
    public final c0 a(Object obj) throws IOException {
        g gVar = new g();
        JsonWriter jsonWriterNewJsonWriter = this.a.newJsonWriter(new OutputStreamWriter(new gz1.h(gVar), d));
        this.b.write(jsonWriterNewJsonWriter, obj);
        jsonWriterNewJsonWriter.close();
        ByteString content = gVar.G(gVar.b);
        c0.a.getClass();
        i.f(content, "content");
        return new a0(content, c);
    }
}
