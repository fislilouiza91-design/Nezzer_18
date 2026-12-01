package y2;

import anet.channel.statist.StatObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile C0231a f17057a = new C0231a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile d f17058b = null;

    /* JADX INFO: renamed from: y2.a$a, reason: collision with other inner class name */
    public static class C0231a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f17059a;

        public C0231a(c cVar) {
            this.f17059a = cVar;
        }

        public final void a(p3.a aVar) {
            c cVar = this.f17059a;
            if (cVar != null) {
                cVar.b(aVar);
            }
        }

        public final void b(p3.b bVar) {
            c cVar = this.f17059a;
            if (cVar != null) {
                cVar.c(bVar);
            }
        }

        @Override // y2.d
        public final void commitStat(StatObject statObject) {
            if (a.f17058b != null) {
                a.f17058b.commitStat(statObject);
            }
            c cVar = this.f17059a;
            if (cVar != null) {
                cVar.commitStat(statObject);
            }
        }
    }
}
