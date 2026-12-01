package anet.channel.session;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.android.taobao.zstd.Zstd;
import com.android.taobao.zstd.ZstdInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f4448a;

    static {
        try {
            Class.forName("com.android.taobao.zstd.Zstd");
            f4448a = true;
        } catch (Throwable unused) {
            f4448a = false;
        }
    }

    public static byte[] a(String str, byte[] bArr) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-199343071")) {
            return (byte[]) iSurgeon.surgeon$dispatch("-199343071", new Object[]{str, bArr});
        }
        GZIPInputStream gZIPInputStream = null;
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        if (!str.equalsIgnoreCase("gzip")) {
            return (d() && str.equalsIgnoreCase("zstd")) ? Zstd.decompress(bArr) : bArr;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2072167733")) {
            return (byte[]) iSurgeon2.surgeon$dispatch("-2072167733", new Object[]{bArr});
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPInputStream gZIPInputStream2 = new GZIPInputStream(byteArrayInputStream);
            try {
                byte[] bArr2 = new byte[1024];
                while (true) {
                    int i12 = gZIPInputStream2.read(bArr2);
                    if (i12 > 0) {
                        byteArrayOutputStream.write(bArr2, 0, i12);
                    } else {
                        try {
                            break;
                        } catch (Exception unused) {
                        }
                    }
                }
                gZIPInputStream2.close();
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th2) {
                th = th2;
                gZIPInputStream = gZIPInputStream2;
                if (gZIPInputStream != null) {
                    try {
                        gZIPInputStream.close();
                    } catch (Exception unused2) {
                        throw th;
                    }
                }
                byteArrayOutputStream.close();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static int b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-995279218")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-995279218", new Object[]{str})).intValue();
        }
        if ("gzip".equalsIgnoreCase(str)) {
            return 1;
        }
        if ("br".equalsIgnoreCase(str)) {
            return 2;
        }
        return "zstd".equalsIgnoreCase(str) ? 3 : 0;
    }

    public static InputStream c(String str, u3.e eVar) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1951335826")) {
            return (InputStream) iSurgeon.surgeon$dispatch("1951335826", new Object[]{str, eVar});
        }
        if (str.equalsIgnoreCase("gzip")) {
            return new GZIPInputStream(eVar);
        }
        return (str.equalsIgnoreCase("zstd") && d()) ? new ZstdInputStream(eVar) : eVar;
    }

    public static boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-709641225") ? ((Boolean) iSurgeon.surgeon$dispatch("-709641225", new Object[0])).booleanValue() : f4448a;
    }
}
