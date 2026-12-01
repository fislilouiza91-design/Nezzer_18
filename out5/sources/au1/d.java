package au1;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class d implements au1.b {
    public b a;
    public final Handler b = new Handler(Looper.getMainLooper());

    public class a implements Runnable {
        public final /* synthetic */ byte[] a;

        public a(byte[] bArr) {
            this.a = bArr;
        }

        @Override // java.lang.Runnable
        public final void run() {
            d.this.a.a(new String(this.a));
        }
    }

    public interface b {
        void a(String str);
    }

    @Override // au1.b
    public void a(ArrayList<byte[]> arrayList) {
        byte[] bArr = arrayList.get(0);
        if (this.a != null) {
            this.b.post(new a(bArr));
        }
    }
}
