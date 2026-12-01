package q12;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import gz1.j;
import java.io.IOException;
import java.nio.charset.Charset;
import kotlin.text.d;
import okhttp3.e0;
import okhttp3.v;
import retrofit2.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c<T> implements h<e0, T> {
    public final Gson a;
    public final TypeAdapter<T> b;

    public c(Gson gson, TypeAdapter<T> typeAdapter) {
        this.a = gson;
        this.b = typeAdapter;
    }

    @Override // retrofit2.h
    public final Object a(e0 e0Var) throws IOException {
        Charset charsetA;
        e0 e0Var2 = e0Var;
        e0.a aVar = e0Var2.a;
        if (aVar == null) {
            j jVarN = e0Var2.n();
            v vVarI = e0Var2.i();
            if (vVarI == null || (charsetA = vVarI.a(d.b)) == null) {
                charsetA = d.b;
            }
            aVar = new e0.a(jVarN, charsetA);
            e0Var2.a = aVar;
        }
        JsonReader jsonReaderNewJsonReader = this.a.newJsonReader(aVar);
        try {
            Object obj = this.b.read(jsonReaderNewJsonReader);
            if (jsonReaderNewJsonReader.peek() != JsonToken.END_DOCUMENT) {
                throw new JsonIOException("JSON document was not fully consumed.");
            }
            e0Var2.close();
            return obj;
        } catch (Throwable th) {
            e0Var2.close();
            throw th;
        }
    }
}
