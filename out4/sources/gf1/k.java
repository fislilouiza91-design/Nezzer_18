package gf1;

import androidx.annotation.NonNull;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import uf1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k {
    public final uf1.i<ef1.c, String> a = new uf1.i<>(1000);
    public final vf1.a.c b = vf1.a.a(10, new a());

    public class a implements vf1.a.b<b> {
        @Override // vf1.a.b
        public final b a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static final class b implements vf1.a.d {
        public final MessageDigest a;
        public final vf1.d.a b = new vf1.d.a();

        public b(MessageDigest messageDigest) {
            this.a = messageDigest;
        }

        @Override // vf1.a.d
        @NonNull
        public final vf1.d.a a() {
            return this.b;
        }
    }

    public final String a(ef1.c cVar) {
        String str;
        b bVar = (b) this.b.acquire();
        try {
            cVar.updateDiskCacheKey(bVar.a);
            byte[] bArrDigest = bVar.a.digest();
            char[] cArr = m.b;
            synchronized (cArr) {
                for (int i = 0; i < bArrDigest.length; i++) {
                    byte b2 = bArrDigest[i];
                    int i2 = i * 2;
                    int i3 = (b2 & Draft_75.END_OF_FRAME) >>> 4;
                    char[] cArr2 = m.a;
                    cArr[i2] = cArr2[i3];
                    cArr[i2 + 1] = cArr2[b2 & 15];
                }
                str = new String(cArr);
            }
            this.b.a(bVar);
            return str;
        } catch (Throwable th) {
            this.b.a(bVar);
            throw th;
        }
    }

    public final String b(ef1.c cVar) {
        String strA;
        synchronized (this.a) {
            strA = this.a.get(cVar);
        }
        if (strA == null) {
            strA = a(cVar);
        }
        synchronized (this.a) {
            this.a.put(cVar, strA);
        }
        return strA;
    }
}
