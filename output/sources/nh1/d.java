package nh1;

import com.google.firebase.encoders.proto.AtProtobuf;
import com.google.firebase.encoders.proto.Protobuf;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements pk1.c<ph1.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f63003a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final pk1.b f63004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final pk1.b f63005c;

    static {
        AtProtobuf atProtobufB = AtProtobuf.b();
        atProtobufB.f46462a = 1;
        Protobuf protobufA = atProtobufB.a();
        HashMap map = new HashMap();
        map.put(protobufA.annotationType(), protobufA);
        f63004b = new pk1.b("logSource", com.aliexpress.android.aehome.page.f.c(map));
        AtProtobuf atProtobufB2 = AtProtobuf.b();
        atProtobufB2.f46462a = 2;
        Protobuf protobufA2 = atProtobufB2.a();
        HashMap map2 = new HashMap();
        map2.put(protobufA2.annotationType(), protobufA2);
        f63005c = new pk1.b("logEventDropped", com.aliexpress.android.aehome.page.f.c(map2));
    }

    @Override // pk1.a
    public final void encode(Object obj, pk1.d dVar) throws IOException {
        ph1.c cVar = (ph1.c) obj;
        pk1.d dVar2 = dVar;
        dVar2.b(f63004b, cVar.f65745a);
        dVar2.b(f63005c, cVar.f65746b);
    }
}
