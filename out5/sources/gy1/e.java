package gy1;

import y.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e(Object obj, Object obj2, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                g gVar = (g) this.b;
                b bVar = gVar.d;
                bVar.C = System.currentTimeMillis();
                h.a(bVar.P, "bizReqProcessStart", "");
                b bVar2 = gVar.d;
                f fVar = (f) this.c;
                fVar.a.getClass();
                bVar2.w = b.c();
                fVar.e.e();
                hy1.g gVar2 = fVar.e.d.E;
                if (gVar2 != null) {
                    gVar2.b(gVar);
                }
                ny1.a.a(gVar2, gVar);
                break;
            default:
                ((r) this.c).getClass();
                String strSubstring = (String) this.b;
                if (strSubstring.indexOf("#") > 0) {
                    strSubstring = strSubstring.substring(0, strSubstring.indexOf("#"));
                }
                r.l.remove(strSubstring);
                break;
        }
    }
}
