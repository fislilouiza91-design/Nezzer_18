package au1;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class d implements au1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f5205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f5206b = new Handler(Looper.getMainLooper());

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ byte[] f5207a;

        public a(byte[] bArr) {
            this.f5207a = bArr;
        }

        @Override // java.lang.Runnable
        public final void run() {
            d.this.f5205a.a(new String(this.f5207a));
        }
    }

    public interface b {
        void a(String str);
    }

    @Override // au1.b
    public void a(ArrayList<byte[]> arrayList) {
        byte[] bArr = arrayList.get(0);
        if (this.f5205a != null) {
            this.f5206b.post(new a(bArr));
        }
    }
}
