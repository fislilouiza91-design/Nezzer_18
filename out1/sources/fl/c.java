package fl;

import com.taobao.tao.log.TLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cl.b f13402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f13403b;

    public c(a aVar, cl.b bVar) {
        this.f13403b = aVar;
        this.f13402a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.f13403b;
        cl.d<cl.b> dVar = aVar.f13392d;
        int i10 = dVar.f4755a;
        Object[] objArr = dVar.f4757c;
        Object obj = objArr[i10];
        objArr[i10] = this.f13402a;
        dVar.f4755a = (i10 + 1) % 100;
        int i11 = dVar.f4756b;
        if (i11 < 100) {
            dVar.f4756b = i11 + 1;
        }
        cl.b bVar = (cl.b) obj;
        if (bVar != null) {
            int i12 = aVar.f13394f;
            int i13 = bVar.f4747c;
            int i14 = i12 + i13;
            aVar.f13394f = i14;
            try {
                TLog.loge("tbrest", "fail", android.taobao.windvane.cache.b.e("totalCount", Integer.valueOf(i14), "currentCount", Integer.valueOf(i13)));
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }
}
