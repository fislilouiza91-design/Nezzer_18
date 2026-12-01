package yp;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.d;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nNonBlockingByteArrayInputStream.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NonBlockingByteArrayInputStream.kt\ncom/aliexpress/adc/bridge/systemwebview/net/NonBlockingByteArrayInputStream\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,233:1\n1#2:234\n*E\n"})
public final class b extends yp.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ConcurrentLinkedQueue<a> a;

    @NotNull
    public final AtomicBoolean b;

    @Nullable
    public a c;

    @NotNull
    public final ByteArrayOutputStream d;

    @Nullable
    public final ByteArrayOutputStream e;

    @NotNull
    public final String f;
    public boolean g;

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
            return InstrumentAPI.support(iSurgeon, "-476981152") ? ((Integer) iSurgeon.surgeon$dispatch("-476981152", new Object[]{this})).intValue() : this.b;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-904176943") ? ((Integer) iSurgeon.surgeon$dispatch("-904176943", new Object[]{this})).intValue() : this.b - this.c;
        }

        public final boolean c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "439362711")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("439362711", new Object[]{this})).booleanValue();
            }
            return this.c >= this.b;
        }

        public final int d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-914107397")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-914107397", new Object[]{this})).intValue();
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
            if (InstrumentAPI.support(iSurgeon, "-699578286")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-699578286", new Object[]{this, Integer.valueOf(i), bArr, Integer.valueOf(i2)})).intValue();
            }
            int iMin = Math.min(i, this.b - this.c);
            System.arraycopy(this.a, this.c, bArr, i2, iMin);
            this.c += iMin;
            return iMin;
        }
    }

    public b(@NotNull zp.a aVar) {
        i.f(aVar, "extraContext");
        this.a = new ConcurrentLinkedQueue<>();
        this.b = new AtomicBoolean(false);
        this.d = new ByteArrayOutputStream();
        String strC = aVar.c();
        this.f = strC;
        this.g = strC.length() == 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1244957590") ? ((Boolean) iSurgeon.surgeon$dispatch("-1244957590", new Object[]{this})).booleanValue() : false) {
            this.e = new ByteArrayOutputStream();
        }
    }

    @Override // java.io.InputStream
    public final int available() {
        int iA = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1709000654")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1709000654", new Object[]{this})).intValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-943432565")) {
            return ((Integer) iSurgeon2.surgeon$dispatch("-943432565", new Object[]{this})).intValue();
        }
        ConcurrentLinkedQueue<a> concurrentLinkedQueue = this.a;
        if (concurrentLinkedQueue.isEmpty()) {
            return this.b.get() ? -1 : 0;
        }
        a aVar = this.c;
        int iB = aVar != null ? aVar.b() : 0;
        Iterator<a> it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            iA += it.next().a();
        }
        return iB + iA;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "838054348")) {
            iSurgeon.surgeon$dispatch("838054348", new Object[]{this});
        } else {
            this.a.clear();
        }
    }

    @Override // yp.a
    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-579255846")) {
            iSurgeon.surgeon$dispatch("-579255846", new Object[]{this});
        } else {
            this.b.set(true);
        }
    }

    @Override // yp.a
    public final void h(int i, @NotNull byte[] bArr) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1117074039")) {
            iSurgeon.surgeon$dispatch("1117074039", new Object[]{this, bArr, Integer.valueOf(i)});
            return;
        }
        if (this.b.get()) {
            d.t("NonBlockingByteArrayInputStream write closed");
            return;
        }
        if (bArr.length == 0 || i == 0) {
            return;
        }
        boolean z = this.g;
        ByteArrayOutputStream byteArrayOutputStream = this.e;
        ConcurrentLinkedQueue<a> concurrentLinkedQueue = this.a;
        if (z) {
            concurrentLinkedQueue.add(new a(bArr, i));
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.write(bArr);
                return;
            }
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream2 = this.d;
        byteArrayOutputStream2.write(bArr, 0, i);
        byte[] byteArray = byteArrayOutputStream2.toByteArray();
        i.e(byteArray, "cacheBufferOutputStream.toByteArray()");
        String str = new String(byteArray, kotlin.text.d.b);
        if (w.u(str, "<head>", false)) {
            this.g = true;
            if (w.u(str, "window.__pha_environment__=", false)) {
                d.t("already inject script");
                concurrentLinkedQueue.add(new a(bArr, i));
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.write(bArr);
                }
            } else {
                d.t("inject script");
                StringBuilder sb = new StringBuilder("<head>");
                ISurgeon iSurgeon2 = $surgeonFlag;
                sb.append(InstrumentAPI.support(iSurgeon2, "-717530034") ? (String) iSurgeon2.surgeon$dispatch("-717530034", new Object[]{this}) : a0.b(new StringBuilder("<script>"), this.f, "</script>"));
                String strR = t.r(str, "<head>", sb.toString());
                Charset charset = StandardCharsets.UTF_8;
                i.e(charset, "UTF_8");
                byte[] bytes = strR.getBytes(charset);
                i.e(bytes, "this as java.lang.String).getBytes(charset)");
                concurrentLinkedQueue.add(new a(bytes, bytes.length));
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.write(bytes);
                }
            }
            wy1.d.c(byteArrayOutputStream2);
            d.t("write hasHeaderLabel");
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1903416547")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1903416547", new Object[]{this})).intValue();
        }
        a aVar = this.c;
        if (aVar == null || aVar.c()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            a aVarPoll = InstrumentAPI.support(iSurgeon2, "-1974835074") ? (a) iSurgeon2.surgeon$dispatch("-1974835074", new Object[]{this}) : this.a.poll();
            this.c = aVarPoll;
            AtomicBoolean atomicBoolean = this.b;
            if (aVarPoll == null && !atomicBoolean.get()) {
                return 0;
            }
            if (this.c == null && atomicBoolean.get()) {
                return -1;
            }
        }
        a aVar2 = this.c;
        if (aVar2 == null) {
            return -1;
        }
        return aVar2.d();
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1889382193") ? ((Long) iSurgeon.surgeon$dispatch("1889382193", new Object[]{this, Long.valueOf(j)})).longValue() : super.skip(j);
    }

    @Override // java.io.InputStream
    public final int read(@NotNull byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-471282262")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-471282262", new Object[]{this, bArr})).intValue();
        }
        i.f(bArr, "b");
        return read(bArr, 0, bArr.length);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0088 A[LOOP:0: B:15:0x0041->B:38:0x0088, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x0092 A[EDGE_INSN: B:42:0x0092->B:39:0x0092 BREAK  A[LOOP:0: B:15:0x0041->B:38:0x0088], SYNTHETIC] */
    @Override // java.io.InputStream
    public final int read(@NotNull byte[] bArr, int i, int i2) {
        a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1929733046")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1929733046", new Object[]{this, bArr, Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
        }
        i.f(bArr, "b");
        if (bArr.length == 0 || i < 0 || i2 < 0 || i + i2 > bArr.length) {
            return 0;
        }
        int iE = 0;
        while (iE < i2) {
            a aVar2 = this.c;
            if (aVar2 == null || aVar2.c()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                a aVarPoll = InstrumentAPI.support(iSurgeon2, "-1974835074") ? (a) iSurgeon2.surgeon$dispatch("-1974835074", new Object[]{this}) : this.a.poll();
                this.c = aVarPoll;
                AtomicBoolean atomicBoolean = this.b;
                if (aVarPoll == null && !atomicBoolean.get()) {
                    break;
                }
                if (this.c == null && atomicBoolean.get()) {
                    return -1;
                }
                aVar = this.c;
                if (aVar == null) {
                    break;
                }
                iE += aVar.e(i2 - iE, i + iE, bArr);
            } else {
                aVar = this.c;
                if (aVar == null) {
                    break;
                    break;
                }
                iE += aVar.e(i2 - iE, i + iE, bArr);
            }
        }
        return iE;
    }
}
