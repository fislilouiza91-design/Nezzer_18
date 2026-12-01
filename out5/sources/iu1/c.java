package iu1;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.u;
import com.uploader.export.IUploaderEnvironment;
import hu1.d;
import hu1.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.android.spdy.SpdyProtocol;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {
    public final b a;
    public final j b;
    public final Context c;
    public final IUploaderEnvironment d;

    public class a extends j {
        public a() {
        }

        @Override // hu1.j
        public final synchronized hu1.a a() {
            hu1.a aVarA = super.a();
            if (aVarA.a == c.this.d.getEnvironment() && aVarA.b.equals(c.this.d.getAppKey())) {
                return aVarA;
            }
            return new hu1.a(c.this.d.getEnvironment(), c.this.d.getAppKey(), TextUtils.isEmpty(c.this.d.getDomain()) ? aVarA.c : c.this.d.getDomain(), aVarA.d);
        }

        @Override // com.uploader.export.IUploaderEnvironment
        public final byte[] decrypt(Context context, String str, byte[] bArr) {
            return c.this.d.decrypt(context, SpdyProtocol.TNET_PUBKEY_SG_KEY, bArr);
        }

        @Override // com.uploader.export.IUploaderEnvironment
        public final boolean enableFlowControl() {
            return c.this.d.enableFlowControl();
        }

        @Override // com.uploader.export.IUploaderEnvironment
        public final String getAppVersion() {
            return c.this.d.getAppVersion();
        }

        @Override // com.uploader.export.IUploaderEnvironment
        public final int getEnvironment() {
            return c.this.d.getEnvironment();
        }

        @Override // com.uploader.export.IUploaderEnvironment
        public final byte[] getSslTicket(Context context, String str) {
            return c.this.d.getSslTicket(context, "ARUP_SSL_TICKET_KEY");
        }

        @Override // com.uploader.export.IUploaderEnvironment
        public final String getUserId() {
            return c.this.d.getUserId();
        }

        @Override // com.uploader.export.IUploaderEnvironment
        public final String getUtdid() {
            return c.this.d.getUtdid();
        }

        @Override // com.uploader.export.IUploaderEnvironment
        public final int putSslTicket(Context context, String str, byte[] bArr) {
            return c.this.d.putSslTicket(context, "ARUP_SSL_TICKET_KEY", bArr);
        }

        @Override // com.uploader.export.IUploaderEnvironment
        public final String signature(String str) {
            return c.this.d.signature(str);
        }
    }

    public static class b {
        public final a a = new a();
        public final a b = new a();
        public final a c = new a();
        public final j d;

        public static class a {
            public Pair<String, Long> e;
            public final ArrayList a = new ArrayList();
            public int b = 0;
            public final ArrayList c = new ArrayList();
            public int d = 0;
            public long f = 0;
        }

        public b(j jVar) {
            this.d = jVar;
        }

        public final Pair<String, Long> a() {
            return ((a) b(this.d.a()).first).e;
        }

        public final Pair<a, Integer> b(hu1.a aVar) {
            int i = aVar.a;
            if (i != 1) {
                return i != 2 ? new Pair<>(this.a, 443) : new Pair<>(this.c, 80);
            }
            return new Pair<>(this.b, 80);
        }

        public final void c(long j) {
            hu1.a aVarA = this.d.a();
            Pair<a, Integer> pairB = b(aVarA);
            ((a) pairB.first).f = j - (System.currentTimeMillis() / 1000);
            if (iu1.b.b(4)) {
                StringBuilder sb = new StringBuilder("[updateTimestampOffset] update timestamp succeed.,environment:");
                sb.append(aVarA.a);
                sb.append(", offset=");
                iu1.b.a(4, "UploaderConfig", a50.a.d(sb, ((a) pairB.first).f, " seconds"), null);
            }
        }

        public final void d(String str, long j, List<Pair<String, Integer>> list, List<Pair<Boolean, Pair<String, Integer>>> list2) {
            hu1.a aVarA = this.d.a();
            Pair<a, Integer> pairB = b(aVarA);
            long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) + ((a) pairB.first).f + 120;
            if (j < jCurrentTimeMillis) {
                j = jCurrentTimeMillis;
            }
            ((a) pairB.first).e = new Pair<>(str, Long.valueOf(j));
            if (list2 != null && list2.size() > 0) {
                ((a) pairB.first).c.clear();
                Iterator<Pair<Boolean, Pair<String, Integer>>> it = list2.iterator();
                while (it.hasNext()) {
                    ((a) pairB.first).c.add(it.next());
                }
                ((a) pairB.first).d = 0;
            }
            if (list == null || list.size() <= 0) {
                return;
            }
            ((a) pairB.first).a.clear();
            Pair pair = new Pair(aVarA.c, pairB.second);
            Pair pair2 = new Pair(aVarA.d, pairB.second);
            for (Pair<String, Integer> pair3 : list) {
                if (!pair.equals(pair3) && !pair2.equals(pair3)) {
                    ((a) pairB.first).a.add(pair3);
                }
            }
            ((a) pairB.first).a.add(pair);
            ((a) pairB.first).a.add(pair2);
            ((a) pairB.first).b = 0;
        }
    }

    public c(Context context, d dVar) {
        this.c = context;
        IUploaderEnvironment environment = dVar.getEnvironment();
        if (environment instanceof j) {
            this.b = (j) environment;
        } else {
            this.d = dVar.getEnvironment();
            this.b = new a();
        }
        this.a = new b(this.b);
        u.c = dVar.b();
        iu1.b.a = dVar.a();
    }
}
