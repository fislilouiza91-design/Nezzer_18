package y2;

import anet.channel.statist.StatObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile C1076a f73674a = new C1076a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile d f73675b = null;

    /* JADX INFO: renamed from: y2.a$a, reason: collision with other inner class name */
    public static class C1076a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f73676a;

        public C1076a(c cVar) {
            this.f73676a = cVar;
        }

        public final void a(p3.a aVar) {
            c cVar = this.f73676a;
            if (cVar != null) {
                cVar.b(aVar);
            }
        }

        public final void b(p3.b bVar) {
            c cVar = this.f73676a;
            if (cVar != null) {
                cVar.c(bVar);
            }
        }

        @Override // y2.d
        public final void commitStat(StatObject statObject) {
            if (a.f73675b != null) {
                a.f73675b.commitStat(statObject);
            }
            c cVar = this.f73676a;
            if (cVar != null) {
                cVar.commitStat(statObject);
            }
        }
    }
}
