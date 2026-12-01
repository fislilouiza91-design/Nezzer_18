package nh1;

import com.google.firebase.encoders.proto.AtProtobuf;
import com.google.firebase.encoders.proto.Protobuf;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements pk1.c<ph1.e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f63011a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final pk1.b f63012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final pk1.b f63013c;

    static {
        AtProtobuf atProtobufB = AtProtobuf.b();
        atProtobufB.f46462a = 1;
        Protobuf protobufA = atProtobufB.a();
        HashMap map = new HashMap();
        map.put(protobufA.annotationType(), protobufA);
        f63012b = new pk1.b("startMs", com.aliexpress.android.aehome.page.f.c(map));
        AtProtobuf atProtobufB2 = AtProtobuf.b();
        atProtobufB2.f46462a = 2;
        Protobuf protobufA2 = atProtobufB2.a();
        HashMap map2 = new HashMap();
        map2.put(protobufA2.annotationType(), protobufA2);
        f63013c = new pk1.b("endMs", com.aliexpress.android.aehome.page.f.c(map2));
    }

    @Override // pk1.a
    public final void encode(Object obj, pk1.d dVar) throws IOException {
        ph1.e eVar = (ph1.e) obj;
        pk1.d dVar2 = dVar;
        dVar2.d(f63012b, eVar.f65749a);
        dVar2.d(f63013c, eVar.f65750b);
    }
}
