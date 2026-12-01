package com.google.android.datatransport.cct.internal;

import com.taobao.accs.common.Constants;
import java.io.IOException;
import mh1.g;
import mh1.h;
import mh1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements qk1.a {
    public static final a a = new a();

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.a$a, reason: collision with other inner class name */
    public static final class C0022a implements pk1.c<mh1.a> {
        public static final C0022a a = new C0022a();
        public static final pk1.b b = pk1.b.a(Constants.KEY_SDK_VERSION);
        public static final pk1.b c = pk1.b.a(Constants.KEY_MODEL);
        public static final pk1.b d = pk1.b.a("hardware");
        public static final pk1.b e = pk1.b.a("device");
        public static final pk1.b f = pk1.b.a("product");
        public static final pk1.b g = pk1.b.a("osBuild");
        public static final pk1.b h = pk1.b.a("manufacturer");
        public static final pk1.b i = pk1.b.a("fingerprint");
        public static final pk1.b j = pk1.b.a("locale");
        public static final pk1.b k = pk1.b.a("country");
        public static final pk1.b l = pk1.b.a("mccMnc");
        public static final pk1.b m = pk1.b.a("applicationBuild");

        @Override // pk1.a
        public final void encode(Object obj, pk1.d dVar) throws IOException {
            mh1.a aVar = (mh1.a) obj;
            pk1.d dVar2 = dVar;
            dVar2.b(b, aVar.l());
            dVar2.b(c, aVar.i());
            dVar2.b(d, aVar.e());
            dVar2.b(e, aVar.c());
            dVar2.b(f, aVar.k());
            dVar2.b(g, aVar.j());
            dVar2.b(h, aVar.g());
            dVar2.b(i, aVar.d());
            dVar2.b(j, aVar.f());
            dVar2.b(k, aVar.b());
            dVar2.b(l, aVar.h());
            dVar2.b(m, aVar.a());
        }
    }

    public static final class b implements pk1.c<g> {
        public static final b a = new b();
        public static final pk1.b b = pk1.b.a("logRequest");

        @Override // pk1.a
        public final void encode(Object obj, pk1.d dVar) throws IOException {
            dVar.b(b, ((g) obj).a());
        }
    }

    public static final class c implements pk1.c<ClientInfo> {
        public static final c a = new c();
        public static final pk1.b b = pk1.b.a("clientType");
        public static final pk1.b c = pk1.b.a("androidClientInfo");

        @Override // pk1.a
        public final void encode(Object obj, pk1.d dVar) throws IOException {
            ClientInfo clientInfo = (ClientInfo) obj;
            pk1.d dVar2 = dVar;
            dVar2.b(b, clientInfo.b());
            dVar2.b(c, clientInfo.a());
        }
    }

    public static final class d implements pk1.c<h> {
        public static final d a = new d();
        public static final pk1.b b = pk1.b.a("eventTimeMs");
        public static final pk1.b c = pk1.b.a("eventCode");
        public static final pk1.b d = pk1.b.a("eventUptimeMs");
        public static final pk1.b e = pk1.b.a("sourceExtension");
        public static final pk1.b f = pk1.b.a("sourceExtensionJsonProto3");
        public static final pk1.b g = pk1.b.a("timezoneOffsetSeconds");
        public static final pk1.b h = pk1.b.a("networkConnectionInfo");

        @Override // pk1.a
        public final void encode(Object obj, pk1.d dVar) throws IOException {
            h hVar = (h) obj;
            pk1.d dVar2 = dVar;
            dVar2.d(b, hVar.b());
            dVar2.b(c, hVar.a());
            dVar2.d(d, hVar.c());
            dVar2.b(e, hVar.e());
            dVar2.b(f, hVar.f());
            dVar2.d(g, hVar.g());
            dVar2.b(h, hVar.d());
        }
    }

    public static final class e implements pk1.c<i> {
        public static final e a = new e();
        public static final pk1.b b = pk1.b.a("requestTimeMs");
        public static final pk1.b c = pk1.b.a("requestUptimeMs");
        public static final pk1.b d = pk1.b.a("clientInfo");
        public static final pk1.b e = pk1.b.a("logSource");
        public static final pk1.b f = pk1.b.a("logSourceName");
        public static final pk1.b g = pk1.b.a("logEvent");
        public static final pk1.b h = pk1.b.a("qosTier");

        @Override // pk1.a
        public final void encode(Object obj, pk1.d dVar) throws IOException {
            i iVar = (i) obj;
            pk1.d dVar2 = dVar;
            dVar2.d(b, iVar.f());
            dVar2.d(c, iVar.g());
            dVar2.b(d, iVar.a());
            dVar2.b(e, iVar.c());
            dVar2.b(f, iVar.d());
            dVar2.b(g, iVar.b());
            dVar2.b(h, iVar.e());
        }
    }

    public static final class f implements pk1.c<NetworkConnectionInfo> {
        public static final f a = new f();
        public static final pk1.b b = pk1.b.a("networkType");
        public static final pk1.b c = pk1.b.a("mobileSubtype");

        @Override // pk1.a
        public final void encode(Object obj, pk1.d dVar) throws IOException {
            NetworkConnectionInfo networkConnectionInfo = (NetworkConnectionInfo) obj;
            pk1.d dVar2 = dVar;
            dVar2.b(b, networkConnectionInfo.b());
            dVar2.b(c, networkConnectionInfo.a());
        }
    }

    @Override // qk1.a
    public final void configure(qk1.b<?> bVar) {
        b bVar2 = b.a;
        bVar.a(g.class, bVar2);
        bVar.a(mh1.c.class, bVar2);
        e eVar = e.a;
        bVar.a(i.class, eVar);
        bVar.a(mh1.e.class, eVar);
        c cVar = c.a;
        bVar.a(ClientInfo.class, cVar);
        bVar.a(com.google.android.datatransport.cct.internal.b.class, cVar);
        C0022a c0022a = C0022a.a;
        bVar.a(mh1.a.class, c0022a);
        bVar.a(mh1.b.class, c0022a);
        d dVar = d.a;
        bVar.a(h.class, dVar);
        bVar.a(mh1.d.class, dVar);
        f fVar = f.a;
        bVar.a(NetworkConnectionInfo.class, fVar);
        bVar.a(com.google.android.datatransport.cct.internal.c.class, fVar);
    }
}
