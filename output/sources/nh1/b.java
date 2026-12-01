package nh1;

import com.google.firebase.encoders.proto.AtProtobuf;
import com.google.firebase.encoders.proto.Protobuf;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements pk1.c<ph1.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f62998a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final pk1.b f62999b;

    static {
        AtProtobuf atProtobufB = AtProtobuf.b();
        atProtobufB.f46462a = 1;
        Protobuf protobufA = atProtobufB.a();
        HashMap map = new HashMap();
        map.put(protobufA.annotationType(), protobufA);
        f62999b = new pk1.b("storageMetrics", com.aliexpress.android.aehome.page.f.c(map));
    }

    @Override // pk1.a
    public final void encode(Object obj, pk1.d dVar) throws IOException {
        dVar.b(f62999b, ((ph1.b) obj).f65743a);
    }
}
