package com.google.firebase.encoders.proto;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {
    public final HashMap a;
    public final HashMap b;
    public final e c;

    public static final class a implements qk1.b<a> {
        public static final e d = new e();
        public final HashMap a = new HashMap();
        public final HashMap b = new HashMap();
        public final e c = d;

        @Override // qk1.b
        @NonNull
        public final qk1.b a(@NonNull Class cls, @NonNull pk1.c cVar) {
            this.a.put(cls, cVar);
            this.b.remove(cls);
            return this;
        }
    }

    public f(HashMap map, HashMap map2, e eVar) {
        this.a = map;
        this.b = map2;
        this.c = eVar;
    }

    public final void a(@NonNull Object obj, @NonNull OutputStream outputStream) throws IOException {
        HashMap map = this.b;
        HashMap map2 = this.a;
        d dVar = new d(outputStream, map2, map, this.c);
        if (obj == null) {
            return;
        }
        pk1.c cVar = (pk1.c) map2.get(obj.getClass());
        if (cVar != null) {
            cVar.encode(obj, dVar);
        } else {
            throw new EncodingException("No encoder for " + obj.getClass());
        }
    }
}
