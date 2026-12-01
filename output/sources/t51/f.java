package t51;

import android.os.StrictMode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f68953b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static long f68954c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f68955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t51.a f68956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static f f68957f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f68958a;

    public class a extends ThreadLocal<byte[]> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.lang.ThreadLocal
        public final byte[] initialValue() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1093663809") ? (byte[]) iSurgeon.surgeon$dispatch("1093663809", new Object[]{this}) : new byte[512];
        }
    }

    static {
        e eVar = new e();
        eVar.f68949a = new byte[512];
        f68955d = eVar;
        f68956e = new t51.a();
    }

    public static synchronized f a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1271747086")) {
            return (f) iSurgeon.surgeon$dispatch("1271747086", new Object[0]);
        }
        if (f68957f == null) {
            f fVar = new f();
            fVar.f68958a = "/proc/net/xt_qtaguid/stats";
            f68957f = fVar;
        }
        return f68957f;
    }

    public final long b(int i12) {
        e eVar = f68955d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "379125743")) {
            return ((Long) iSurgeon.surgeon$dispatch("379125743", new Object[]{this, Integer.valueOf(i12)})).longValue();
        }
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            FileInputStream fileInputStream = new FileInputStream(this.f68958a);
            eVar.b(fileInputStream);
            byte[] bArr = f68953b.get();
            try {
                eVar.c();
                long jB = 0;
                while (true) {
                    int iA = eVar.a(bArr);
                    if (iA == -1) {
                        break;
                    }
                    try {
                        t51.a aVar = f68956e;
                        aVar.d(iA, bArr);
                        aVar.h();
                        aVar.e();
                        if (!aVar.c()) {
                            aVar.e();
                            if (aVar.b() == i12) {
                                aVar.e();
                                jB += (long) aVar.b();
                            }
                        }
                    } catch (NumberFormatException | NoSuchElementException unused) {
                    }
                }
                fileInputStream.close();
                long j12 = f68954c;
                if (j12 == -1) {
                    f68954c = jB;
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    return -1L;
                }
                long j13 = jB - j12;
                f68954c = jB;
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                return j13;
            } catch (Throwable th2) {
                fileInputStream.close();
                throw th2;
            }
        } catch (IOException unused2) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return -1L;
        } catch (Throwable th3) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th3;
        }
    }
}
