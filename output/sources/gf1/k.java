package gf1;

import androidx.annotation.NonNull;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import uf1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final uf1.i<ef1.c, String> f53672a = new uf1.i<>(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vf1.a.c f53673b = vf1.a.a(10, new a());

    public class a implements vf1.a.b<b> {
        @Override // vf1.a.b
        public final b a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e12) {
                throw new RuntimeException(e12);
            }
        }
    }

    public static final class b implements vf1.a.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MessageDigest f53674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final vf1.d.a f53675b = new vf1.d.a();

        public b(MessageDigest messageDigest) {
            this.f53674a = messageDigest;
        }

        @Override // vf1.a.d
        @NonNull
        public final vf1.d.a a() {
            return this.f53675b;
        }
    }

    public final String a(ef1.c cVar) {
        String str;
        b bVar = (b) this.f53673b.acquire();
        try {
            cVar.updateDiskCacheKey(bVar.f53674a);
            byte[] bArrDigest = bVar.f53674a.digest();
            char[] cArr = m.f70618b;
            synchronized (cArr) {
                for (int i12 = 0; i12 < bArrDigest.length; i12++) {
                    byte b12 = bArrDigest[i12];
                    int i13 = i12 * 2;
                    int i14 = (b12 & Draft_75.END_OF_FRAME) >>> 4;
                    char[] cArr2 = m.f70617a;
                    cArr[i13] = cArr2[i14];
                    cArr[i13 + 1] = cArr2[b12 & 15];
                }
                str = new String(cArr);
            }
            this.f53673b.a(bVar);
            return str;
        } catch (Throwable th2) {
            this.f53673b.a(bVar);
            throw th2;
        }
    }

    public final String b(ef1.c cVar) {
        String strA;
        synchronized (this.f53672a) {
            strA = this.f53672a.get(cVar);
        }
        if (strA == null) {
            strA = a(cVar);
        }
        synchronized (this.f53672a) {
            this.f53672a.put(cVar, strA);
        }
        return strA;
    }
}
