package nh1;

import com.google.firebase.encoders.proto.AtProtobuf;
import com.google.firebase.encoders.proto.Protobuf;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements pk1.c<ph1.d> {
    public static final f a = new f();
    public static final pk1.b b;
    public static final pk1.b c;

    static {
        AtProtobuf atProtobufB = AtProtobuf.b();
        atProtobufB.a = 1;
        Protobuf protobufA = atProtobufB.a();
        HashMap map = new HashMap();
        map.put(protobufA.annotationType(), protobufA);
        b = new pk1.b("currentCacheSizeBytes", com.aliexpress.android.aehome.page.f.c(map));
        AtProtobuf atProtobufB2 = AtProtobuf.b();
        atProtobufB2.a = 2;
        Protobuf protobufA2 = atProtobufB2.a();
        HashMap map2 = new HashMap();
        map2.put(protobufA2.annotationType(), protobufA2);
        c = new pk1.b("maxCacheSizeBytes", com.aliexpress.android.aehome.page.f.c(map2));
    }

    @Override // pk1.a
    public final void encode(Object obj, pk1.d dVar) throws IOException {
        ph1.d dVar2 = (ph1.d) obj;
        pk1.d dVar3 = dVar;
        dVar3.d(b, dVar2.a);
        dVar3.d(c, dVar2.b);
    }
}
