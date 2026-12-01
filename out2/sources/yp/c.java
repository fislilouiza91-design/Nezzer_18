package yp;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.d;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nNonBlockingByteArrayInputStreamV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NonBlockingByteArrayInputStreamV2.kt\ncom/aliexpress/adc/bridge/systemwebview/net/NonBlockingByteArrayInputStreamV2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,337:1\n1#2:338\n*E\n"})
public final class c extends yp.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ConcurrentLinkedQueue<a> a;

    @NotNull
    public final AtomicBoolean b;

    @Nullable
    public a c;

    @NotNull
    public final Object d;

    @NotNull
    public final ByteArrayOutputStream e;

    @Nullable
    public final ByteArrayOutputStream f;

    @NotNull
    public final String g;
    public boolean h;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final byte[] a;
        public final int b;
        public int c;

        public a(@NotNull byte[] bArr, int i) {
            this.a = bArr;
            this.b = i;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1771502204") ? ((Integer) iSurgeon.surgeon$dispatch("1771502204", new Object[]{this})).intValue() : this.b;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1433237485") ? ((Integer) iSurgeon.surgeon$dispatch("1433237485", new Object[]{this})).intValue() : this.b - this.c;
        }

        public final boolean c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1009257477")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1009257477", new Object[]{this})).booleanValue();
            }
            return this.c >= this.b;
        }

        public final int d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "69399903")) {
                return ((Integer) iSurgeon.surgeon$dispatch("69399903", new Object[]{this})).intValue();
            }
            int i = this.c;
            if (i >= this.b) {
                return -1;
            }
            this.c = 1 + i;
            return this.a[i] & 255;
        }

        public final int e(int i, int i2, @NotNull byte[] bArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2146768822")) {
                return ((Integer) iSurgeon.surgeon$dispatch("2146768822", new Object[]{this, Integer.valueOf(i), bArr, Integer.valueOf(i2)})).intValue();
            }
            int iMin = Math.min(i, this.b - this.c);
            System.arraycopy(this.a, this.c, bArr, i2, iMin);
            this.c += iMin;
            return iMin;
        }
    }

    public c(@NotNull zp.a aVar) {
        i.f(aVar, "extraContext");
        this.a = new ConcurrentLinkedQueue<>();
        this.b = new AtomicBoolean(false);
        this.d = new Object();
        this.e = new ByteArrayOutputStream();
        String strC = aVar.c();
        this.g = strC;
        this.h = strC.length() == 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1845876602") ? ((Boolean) iSurgeon.surgeon$dispatch("-1845876602", new Object[]{this})).booleanValue() : false) {
            this.f = new ByteArrayOutputStream();
        }
    }

    @Override // java.io.InputStream
    public final int available() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1170071062")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1170071062", new Object[]{this})).intValue();
        }
        try {
            return n();
        } catch (Throwable th) {
            Throwable thA = s6.a.a(th);
            if (thA != null) {
                d.k(thA);
            }
            return 0;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1563556328")) {
            iSurgeon.surgeon$dispatch("1563556328", new Object[]{this});
            return;
        }
        try {
            this.b.set(true);
            this.a.clear();
            synchronized (this.d) {
                this.d.notifyAll();
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            d.k(th2);
        }
    }

    @Override // yp.a
    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634446838")) {
            iSurgeon.surgeon$dispatch("1634446838", new Object[]{this});
            return;
        }
        this.b.set(true);
        synchronized (this.d) {
            this.d.notifyAll();
            l lVar = l.a;
        }
    }

    @Override // yp.a
    public final void h(int i, @NotNull byte[] bArr) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2023840549")) {
            iSurgeon.surgeon$dispatch("-2023840549", new Object[]{this, bArr, Integer.valueOf(i)});
            return;
        }
        try {
            y(i, bArr);
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            d.k(th2);
        }
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1898604732")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1898604732", new Object[]{this})).booleanValue();
        }
        synchronized (this.d) {
            long jCurrentTimeMillis = System.currentTimeMillis() + 15000;
            while (this.a.isEmpty() && !this.b.get()) {
                long jCurrentTimeMillis2 = jCurrentTimeMillis - System.currentTimeMillis();
                if (jCurrentTimeMillis2 <= 0) {
                    d.t("NonBlockingByteArrayInputStreamV2 awaitData timeout, treat as EOF");
                    return false;
                }
                try {
                    this.d.wait(jCurrentTimeMillis2);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return false;
                }
            }
            return !this.a.isEmpty();
        }
    }

    public final void k(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1149822095")) {
            iSurgeon.surgeon$dispatch("-1149822095", new Object[]{this, aVar});
            return;
        }
        this.a.add(aVar);
        synchronized (this.d) {
            this.d.notifyAll();
            l lVar = l.a;
        }
    }

    public final int n() {
        int iA = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1715282415")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1715282415", new Object[]{this})).intValue();
        }
        ConcurrentLinkedQueue<a> concurrentLinkedQueue = this.a;
        if (concurrentLinkedQueue.isEmpty()) {
            return 0;
        }
        a aVar = this.c;
        int iB = aVar != null ? aVar.b() : 0;
        Iterator<a> it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            iA += it.next().a();
        }
        return iB + iA;
    }

    public final int r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1280321974")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1280321974", new Object[]{this})).intValue();
        }
        while (true) {
            a aVar = this.c;
            if (aVar == null || aVar.c()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                a aVarPoll = InstrumentAPI.support(iSurgeon2, "89864638") ? (a) iSurgeon2.surgeon$dispatch("89864638", new Object[]{this}) : this.a.poll();
                this.c = aVarPoll;
                if (aVarPoll == null) {
                    if (this.b.get() || !i()) {
                        break;
                    }
                }
            }
            a aVar2 = this.c;
            if (aVar2 == null) {
                break;
            }
            int iD = aVar2.d();
            if (iD != -1) {
                return iD;
            }
            this.c = null;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final int read() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "125704519")) {
            return ((Integer) iSurgeon.surgeon$dispatch("125704519", new Object[]{this})).intValue();
        }
        try {
            return r();
        } catch (Throwable th) {
            Throwable thA = s6.a.a(th);
            if (thA == null) {
                return -1;
            }
            d.k(thA);
            return -1;
        }
    }

    public final int s(int i, int i2, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1694077489")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1694077489", new Object[]{this, bArr, Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
        }
        if (bArr.length == 0 || i < 0 || i2 < 0 || i + i2 > bArr.length || i2 == 0) {
            return 0;
        }
        int iE = 0;
        while (iE < i2) {
            a aVar = this.c;
            if (aVar == null || aVar.c()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                a aVarPoll = InstrumentAPI.support(iSurgeon2, "89864638") ? (a) iSurgeon2.surgeon$dispatch("89864638", new Object[]{this}) : this.a.poll();
                this.c = aVarPoll;
                if (aVarPoll == null) {
                    if (iE > 0) {
                        break;
                    }
                    if (this.b.get() || !i()) {
                        return -1;
                    }
                }
            }
            a aVar2 = this.c;
            if (aVar2 == null) {
                if (iE > 0) {
                    break;
                }
                return -1;
            }
            iE += aVar2.e(i2 - iE, i + iE, bArr);
        }
        return iE;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1680083123") ? ((Long) iSurgeon.surgeon$dispatch("-1680083123", new Object[]{this, Long.valueOf(j)})).longValue() : super.skip(j);
    }

    public final void y(int i, byte[] bArr) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "406708728")) {
            iSurgeon.surgeon$dispatch("406708728", new Object[]{this, bArr, Integer.valueOf(i)});
            return;
        }
        if (this.b.get()) {
            d.t("NonBlockingByteArrayInputStreamV2 write closed");
            return;
        }
        if (bArr.length == 0 || i == 0) {
            return;
        }
        boolean z = this.h;
        ByteArrayOutputStream byteArrayOutputStream = this.f;
        if (z) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
            i.e(bArrCopyOf, "copyOf(this, newSize)");
            k(new a(bArrCopyOf, i));
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.write(bArr);
                return;
            }
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream2 = this.e;
        byteArrayOutputStream2.write(bArr, 0, i);
        byte[] byteArray = byteArrayOutputStream2.toByteArray();
        i.e(byteArray, "cacheBufferOutputStream.toByteArray()");
        String str = new String(byteArray, kotlin.text.d.b);
        if (w.u(str, "<head>", false)) {
            this.h = true;
            if (w.u(str, "window.__pha_environment__=", false)) {
                d.t("already inject script");
                byte[] bArrCopyOf2 = Arrays.copyOf(bArr, i);
                i.e(bArrCopyOf2, "copyOf(this, newSize)");
                k(new a(bArrCopyOf2, i));
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.write(bArr);
                }
            } else {
                d.t("inject script");
                StringBuilder sb = new StringBuilder("<head>");
                ISurgeon iSurgeon2 = $surgeonFlag;
                sb.append(InstrumentAPI.support(iSurgeon2, "-1272126798") ? (String) iSurgeon2.surgeon$dispatch("-1272126798", new Object[]{this}) : a0.b(new StringBuilder("<script>"), this.g, "</script>"));
                String strR = t.r(str, "<head>", sb.toString());
                Charset charset = StandardCharsets.UTF_8;
                i.e(charset, "UTF_8");
                byte[] bytes = strR.getBytes(charset);
                i.e(bytes, "this as java.lang.String).getBytes(charset)");
                k(new a(bytes, bytes.length));
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.write(bytes);
                }
            }
            wy1.d.c(byteArrayOutputStream2);
            d.t("write hasHeaderLabel");
        }
    }

    @Override // java.io.InputStream
    public final int read(@NotNull byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "544442638")) {
            return ((Integer) iSurgeon.surgeon$dispatch("544442638", new Object[]{this, bArr})).intValue();
        }
        i.f(bArr, "b");
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(@NotNull byte[] bArr, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-775680338")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-775680338", new Object[]{this, bArr, Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
        }
        i.f(bArr, "b");
        try {
            return s(i, i2, bArr);
        } catch (Throwable th) {
            Throwable thA = s6.a.a(th);
            if (thA == null) {
                return -1;
            }
            d.k(thA);
            return -1;
        }
    }
}
