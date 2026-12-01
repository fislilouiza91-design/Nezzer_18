package ze1;

import android.content.Context;
import com.t.u.instant.flow.PatchChecker;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    public static b e;
    public final um.b a;
    public final Context b;
    public ye1.a c = null;
    public PatchChecker d;

    public b(Context context) {
        this.a = new um.b(context);
        this.b = context;
    }

    public static b b(Context context) {
        if (e == null) {
            e = new b(context);
        }
        return e;
    }

    public final void a() {
        this.c = null;
        this.b.getSharedPreferences(af1.a.a, 0).edit().clear().apply();
    }

    public final ye1.a c(Context context) {
        if (this.c == null) {
            ye1.a aVar = new ye1.a();
            this.c = aVar;
            String str = af1.a.a;
            aVar.b = context.getSharedPreferences(str, 0).getString("instant_base_Version", "");
            this.c.a = context.getSharedPreferences(str, 0).getInt("a_a_version", 0);
            this.c.c = context.getSharedPreferences(str, 0).getInt("a_a_priority", 0);
        }
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x017c A[EDGE_INSN: B:115:0x017c->B:86:0x017c BREAK  A[LOOP:2: B:81:0x016f->B:83:0x0175], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0158  */
    /* JADX WARN: Code duplicated, block: B:83:0x0175 A[Catch: IOException -> 0x017a, LOOP:2: B:81:0x016f->B:83:0x0175, LOOP_END, TryCatch #1 {IOException -> 0x017a, blocks: (B:80:0x0161, B:81:0x016f, B:83:0x0175, B:86:0x017c), top: B:95:0x0161 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0190  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:95:0x0161 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bc, code lost:
    
        if (r8.a(com.t.u.instant.flow.PatchChecker.ApkSignatureSchemeV2Verifier.f(r5.getAbsolutePath()), r11) == false) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final ye1.b d(java.lang.String r20, ye1.a r21) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ze1.b.d(java.lang.String, ye1.a):ye1.b");
    }

    public final void e() {
        a();
        um.b bVar = this.a;
        bVar.getClass();
        try {
            for (File file : bVar.b.listFiles()) {
                file.delete();
            }
            for (File file2 : bVar.c.listFiles()) {
                file2.delete();
            }
        } catch (Throwable th) {
            um.a.a("clear failed.", th);
        }
    }
}
