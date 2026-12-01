package nh1;

import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.firebase.encoders.annotations.Encodable;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Encodable
public abstract class p {
    public static final com.google.firebase.encoders.proto.f a;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        com.google.firebase.encoders.proto.e eVar = com.google.firebase.encoders.proto.f.a.d;
        map.put(p.class, e.a);
        map2.remove(p.class);
        map.put(ph1.a.class, a.a);
        map2.remove(ph1.a.class);
        map.put(ph1.e.class, g.a);
        map2.remove(ph1.e.class);
        map.put(ph1.c.class, d.a);
        map2.remove(ph1.c.class);
        map.put(LogEventDropped.class, c.a);
        map2.remove(LogEventDropped.class);
        map.put(ph1.b.class, b.a);
        map2.remove(ph1.b.class);
        map.put(ph1.d.class, f.a);
        map2.remove(ph1.d.class);
        a = new com.google.firebase.encoders.proto.f(new HashMap(map), new HashMap(map2), eVar);
    }

    public abstract ph1.a a();
}
