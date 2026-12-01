package nh1;

import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.firebase.encoders.proto.AtProtobuf;
import com.google.firebase.encoders.proto.Protobuf;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements pk1.c<LogEventDropped> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f63000a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final pk1.b f63001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final pk1.b f63002c;

    static {
        AtProtobuf atProtobufB = AtProtobuf.b();
        atProtobufB.f46462a = 1;
        Protobuf protobufA = atProtobufB.a();
        HashMap map = new HashMap();
        map.put(protobufA.annotationType(), protobufA);
        f63001b = new pk1.b("eventsDroppedCount", com.aliexpress.android.aehome.page.f.c(map));
        AtProtobuf atProtobufB2 = AtProtobuf.b();
        atProtobufB2.f46462a = 3;
        Protobuf protobufA2 = atProtobufB2.a();
        HashMap map2 = new HashMap();
        map2.put(protobufA2.annotationType(), protobufA2);
        f63002c = new pk1.b(TLogEventConst.PARAM_UPLOAD_REASON, com.aliexpress.android.aehome.page.f.c(map2));
    }

    @Override // pk1.a
    public final void encode(Object obj, pk1.d dVar) throws IOException {
        LogEventDropped logEventDropped = (LogEventDropped) obj;
        pk1.d dVar2 = dVar;
        dVar2.d(f63001b, logEventDropped.f43002a);
        dVar2.b(f63002c, logEventDropped.f43003b);
    }
}
