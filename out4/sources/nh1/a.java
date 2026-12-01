package nh1;

import com.google.firebase.encoders.proto.AtProtobuf;
import com.google.firebase.encoders.proto.Protobuf;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements pk1.c<ph1.a> {
    public static final a a = new a();
    public static final pk1.b b;
    public static final pk1.b c;
    public static final pk1.b d;
    public static final pk1.b e;

    static {
        AtProtobuf atProtobufB = AtProtobuf.b();
        atProtobufB.a = 1;
        Protobuf protobufA = atProtobufB.a();
        HashMap map = new HashMap();
        map.put(protobufA.annotationType(), protobufA);
        b = new pk1.b(AKPopConfig.ATTACH_MODE_WINDOW, com.aliexpress.android.aehome.page.f.c(map));
        AtProtobuf atProtobufB2 = AtProtobuf.b();
        atProtobufB2.a = 2;
        Protobuf protobufA2 = atProtobufB2.a();
        HashMap map2 = new HashMap();
        map2.put(protobufA2.annotationType(), protobufA2);
        c = new pk1.b("logSourceMetrics", com.aliexpress.android.aehome.page.f.c(map2));
        AtProtobuf atProtobufB3 = AtProtobuf.b();
        atProtobufB3.a = 3;
        Protobuf protobufA3 = atProtobufB3.a();
        HashMap map3 = new HashMap();
        map3.put(protobufA3.annotationType(), protobufA3);
        d = new pk1.b("globalMetrics", com.aliexpress.android.aehome.page.f.c(map3));
        AtProtobuf atProtobufB4 = AtProtobuf.b();
        atProtobufB4.a = 4;
        Protobuf protobufA4 = atProtobufB4.a();
        HashMap map4 = new HashMap();
        map4.put(protobufA4.annotationType(), protobufA4);
        e = new pk1.b("appNamespace", com.aliexpress.android.aehome.page.f.c(map4));
    }

    @Override // pk1.a
    public final void encode(Object obj, pk1.d dVar) throws IOException {
        ph1.a aVar = (ph1.a) obj;
        pk1.d dVar2 = dVar;
        dVar2.b(b, aVar.a);
        dVar2.b(c, aVar.b);
        dVar2.b(d, aVar.c);
        dVar2.b(e, aVar.d);
    }
}
