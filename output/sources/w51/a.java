package w51;

import android.taobao.windvane.extra.uc.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.ju.track.impl.TrackImpl;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a implements Closeable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Charset f71890n = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f71891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f71892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f71893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f71894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f71895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f71896f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BufferedWriter f71898h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f71900j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f71897g = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashMap<String, c> f71899i = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f71901k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ThreadPoolExecutor f71902l = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CallableC1029a f71903m = new CallableC1029a();

    /* JADX INFO: renamed from: w51.a$a, reason: collision with other inner class name */
    public class CallableC1029a implements Callable<Void> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public CallableC1029a() {
        }

        @Override // java.util.concurrent.Callable
        public final Void call() throws Exception {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-367656154")) {
                return (Void) iSurgeon.surgeon$dispatch("-367656154", new Object[]{this});
            }
            synchronized (a.this) {
                try {
                    a aVar = a.this;
                    if (aVar.f71898h == null) {
                        return null;
                    }
                    aVar.j0();
                    if (a.this.B()) {
                        a.this.f0();
                        a.this.f71900j = 0;
                    }
                    return null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f71905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f71906b;

        public b(c cVar) {
            this.f71905a = cVar;
        }

        public final void a() throws IOException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1007338309")) {
                iSurgeon.surgeon$dispatch("1007338309", new Object[]{this});
            } else {
                a.h(a.this, this, false);
            }
        }

        public final void b() throws IOException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1098422750")) {
                iSurgeon.surgeon$dispatch("1098422750", new Object[]{this});
                return;
            }
            boolean z12 = this.f71906b;
            a aVar = a.this;
            if (!z12) {
                a.h(aVar, this, true);
            } else {
                a.h(aVar, this, false);
                aVar.h0(this.f71905a.f71909a);
            }
        }

        public final OutputStream c(int i12) throws IOException {
            C1030a c1030a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1907191385")) {
                return (OutputStream) iSurgeon.surgeon$dispatch("1907191385", new Object[]{this, Integer.valueOf(i12)});
            }
            synchronized (a.this) {
                try {
                    if (this.f71905a.f71912d != this) {
                        throw new IllegalStateException();
                    }
                    c1030a = new C1030a(new FileOutputStream(this.f71905a.c(i12)));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return c1030a;
        }

        public final void d(int i12, String str) throws Throwable {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1848028762")) {
                iSurgeon.surgeon$dispatch("1848028762", new Object[]{this, Integer.valueOf(i12), str});
                return;
            }
            OutputStreamWriter outputStreamWriter = null;
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(c(i12), a.f71890n);
                try {
                    outputStreamWriter2.write(str);
                    a.k(outputStreamWriter2);
                } catch (Throwable th2) {
                    th = th2;
                    outputStreamWriter = outputStreamWriter2;
                    a.k(outputStreamWriter);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        /* JADX INFO: renamed from: w51.a$b$a, reason: collision with other inner class name */
        public class C1030a extends FilterOutputStream {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public C1030a(FileOutputStream fileOutputStream) {
                super(fileOutputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1683423483")) {
                    iSurgeon.surgeon$dispatch("1683423483", new Object[]{this});
                    return;
                }
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    b.this.f71906b = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public final void flush() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1506215825")) {
                    iSurgeon.surgeon$dispatch("-1506215825", new Object[]{this});
                    return;
                }
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    b.this.f71906b = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-277299249")) {
                    iSurgeon.surgeon$dispatch("-277299249", new Object[]{this, Integer.valueOf(i12)});
                    return;
                }
                try {
                    ((FilterOutputStream) this).out.write(i12);
                } catch (IOException unused) {
                    b.this.f71906b = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(byte[] bArr, int i12, int i13) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1261719781")) {
                    iSurgeon.surgeon$dispatch("-1261719781", new Object[]{this, bArr, Integer.valueOf(i12), Integer.valueOf(i13)});
                    return;
                }
                try {
                    ((FilterOutputStream) this).out.write(bArr, i12, i13);
                } catch (IOException unused) {
                    b.this.f71906b = true;
                }
            }
        }
    }

    public final class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f71909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f71910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f71911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public b f71912d;

        public c(String str) {
            this.f71909a = str;
            this.f71910b = new long[a.this.f71896f];
        }

        public static void a(c cVar, String[] strArr) throws IOException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1588483350")) {
                iSurgeon.surgeon$dispatch("1588483350", new Object[]{cVar, strArr});
            } else {
                if (strArr.length != a.this.f71896f) {
                    throw cVar.e(strArr);
                }
                for (int i12 = 0; i12 < strArr.length; i12++) {
                    try {
                        cVar.f71910b[i12] = Long.parseLong(strArr[i12]);
                    } catch (NumberFormatException unused) {
                        throw cVar.e(strArr);
                    }
                }
            }
        }

        public final File b(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-25548753")) {
                return (File) iSurgeon.surgeon$dispatch("-25548753", new Object[]{this, Integer.valueOf(i12)});
            }
            return new File(a.this.f71891a, this.f71909a + TrackImpl.PARAM_INTERNAL_SPM_SPLIT + i12);
        }

        public final File c(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1992017338")) {
                return (File) iSurgeon.surgeon$dispatch("-1992017338", new Object[]{this, Integer.valueOf(i12)});
            }
            return new File(a.this.f71891a, this.f71909a + TrackImpl.PARAM_INTERNAL_SPM_SPLIT + i12 + ".tmp");
        }

        public final String d() throws IOException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1123906845")) {
                return (String) iSurgeon.surgeon$dispatch("-1123906845", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder();
            for (long j12 : this.f71910b) {
                sb2.append(' ');
                sb2.append(j12);
            }
            return sb2.toString();
        }

        public final IOException e(String[] strArr) throws IOException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1396038267")) {
                return (IOException) iSurgeon.surgeon$dispatch("-1396038267", new Object[]{this, strArr});
            }
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }
    }

    public final class d implements Closeable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InputStream[] f71914a;

        public d(InputStream[] inputStreamArr) {
            this.f71914a = inputStreamArr;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-660609388")) {
                iSurgeon.surgeon$dispatch("-660609388", new Object[]{this});
                return;
            }
            for (InputStream inputStream : this.f71914a) {
                a.k(inputStream);
            }
        }

        public final InputStream f(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1399216452") ? (InputStream) iSurgeon.surgeon$dispatch("-1399216452", new Object[]{this, Integer.valueOf(i12)}) : this.f71914a[i12];
        }

        public final String getString(int i12) throws IOException {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1789994910") ? (String) iSurgeon.surgeon$dispatch("-1789994910", new Object[]{this, Integer.valueOf(i12)}) : a.f(f(i12));
        }
    }

    public a(File file, int i12, int i13, long j12) {
        this.f71891a = file;
        this.f71894d = i12;
        this.f71892b = new File(file, "journal");
        this.f71893c = new File(file, "journal.tmp");
        this.f71896f = i13;
        this.f71895e = j12;
    }

    public static a C(File file, int i12, int i13, long j12) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1239808785")) {
            return (a) iSurgeon.surgeon$dispatch("-1239808785", new Object[]{file, Integer.valueOf(i12), Integer.valueOf(i13), Long.valueOf(j12)});
        }
        if (j12 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i13 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        a aVar = new a(file, i12, i13, j12);
        File file2 = aVar.f71892b;
        if (file2.exists()) {
            try {
                aVar.G();
                aVar.E();
                aVar.f71898h = new BufferedWriter(new FileWriter(file2, true), 8192);
                return aVar;
            } catch (IOException unused) {
                aVar.r();
            }
        }
        file.mkdirs();
        a aVar2 = new a(file, i12, i13, j12);
        aVar2.f0();
        return aVar2;
    }

    public static String F(BufferedInputStream bufferedInputStream) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "28058470")) {
            return (String) iSurgeon.surgeon$dispatch("28058470", new Object[]{bufferedInputStream});
        }
        StringBuilder sb2 = new StringBuilder(80);
        while (true) {
            int i12 = bufferedInputStream.read();
            if (i12 == -1) {
                throw new EOFException();
            }
            if (i12 == 10) {
                int length = sb2.length();
                if (length > 0) {
                    int i13 = length - 1;
                    if (sb2.charAt(i13) == '\r') {
                        sb2.setLength(i13);
                    }
                }
                return sb2.toString();
            }
            sb2.append((char) i12);
        }
    }

    public static String f(InputStream inputStream) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2054467969")) {
            return (String) iSurgeon.surgeon$dispatch("-2054467969", new Object[]{inputStream});
        }
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, f71890n);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "324555228")) {
            return (String) iSurgeon2.surgeon$dispatch("324555228", new Object[]{inputStreamReader});
        }
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[1024];
            while (true) {
                int i12 = inputStreamReader.read(cArr);
                if (i12 == -1) {
                    return stringWriter.toString();
                }
                stringWriter.write(cArr, 0, i12);
            }
        } finally {
            inputStreamReader.close();
        }
    }

    public static void h(a aVar, b bVar, boolean z12) throws IOException {
        synchronized (aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1847316030")) {
                iSurgeon.surgeon$dispatch("-1847316030", new Object[]{aVar, bVar, Boolean.valueOf(z12)});
                return;
            }
            c cVar = bVar.f71905a;
            if (cVar.f71912d != bVar) {
                throw new IllegalStateException();
            }
            if (z12 && !cVar.f71911c) {
                for (int i12 = 0; i12 < aVar.f71896f; i12++) {
                    if (!cVar.c(i12).exists()) {
                        bVar.a();
                        throw new IllegalStateException("edit didn't create file " + i12);
                    }
                }
            }
            for (int i13 = 0; i13 < aVar.f71896f; i13++) {
                File fileC = cVar.c(i13);
                if (!z12) {
                    y(fileC);
                } else if (fileC.exists()) {
                    File fileB = cVar.b(i13);
                    fileC.renameTo(fileB);
                    long j12 = cVar.f71910b[i13];
                    long length = fileB.length();
                    cVar.f71910b[i13] = length;
                    aVar.f71897g = (aVar.f71897g - j12) + length;
                }
            }
            aVar.f71900j++;
            cVar.f71912d = null;
            if (cVar.f71911c || z12) {
                cVar.f71911c = true;
                aVar.f71898h.write("CLEAN " + cVar.f71909a + cVar.d() + '\n');
                if (z12) {
                    aVar.f71901k++;
                }
            } else {
                aVar.f71899i.remove(cVar.f71909a);
                aVar.f71898h.write("REMOVE " + cVar.f71909a + '\n');
            }
            if (aVar.f71897g > aVar.f71895e || aVar.B()) {
                aVar.f71902l.submit(aVar.f71903m);
            }
        }
    }

    public static void k(Closeable closeable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-250683246")) {
            iSurgeon.surgeon$dispatch("-250683246", new Object[]{closeable});
        } else if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e12) {
                throw e12;
            } catch (Exception unused) {
            }
        }
    }

    public static void s(File file) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1525355508")) {
            iSurgeon.surgeon$dispatch("1525355508", new Object[]{file});
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IllegalArgumentException("not a directory: " + file);
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                s(file2);
            }
            if (!file2.delete()) {
                throw new IOException("failed to delete file: " + file2);
            }
        }
    }

    public static void y(File file) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2001649387")) {
            iSurgeon.surgeon$dispatch("-2001649387", new Object[]{file});
        } else if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public final synchronized d A(String str) throws IOException {
        synchronized (this) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-604790426")) {
                return (d) iSurgeon.surgeon$dispatch("-604790426", new Object[]{this, str});
            }
            i();
            k0(str);
            c cVar = this.f71899i.get(str);
            if (cVar == null) {
                return null;
            }
            if (!cVar.f71911c) {
                return null;
            }
            InputStream[] inputStreamArr = new InputStream[this.f71896f];
            for (int i12 = 0; i12 < this.f71896f; i12++) {
                try {
                    inputStreamArr[i12] = new FileInputStream(cVar.b(i12));
                } catch (FileNotFoundException unused) {
                    return null;
                }
            }
            this.f71900j++;
            this.f71898h.append((CharSequence) ("READ " + str + '\n'));
            if (B()) {
                this.f71902l.submit(this.f71903m);
            }
            return new d(inputStreamArr);
        }
    }

    public final boolean B() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "424848579")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("424848579", new Object[]{this})).booleanValue();
        }
        int i12 = this.f71900j;
        return i12 >= 2000 && i12 >= this.f71899i.size();
    }

    public final void E() throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1816155770")) {
            iSurgeon.surgeon$dispatch("1816155770", new Object[]{this});
            return;
        }
        y(this.f71893c);
        Iterator<c> it = this.f71899i.values().iterator();
        while (it.hasNext()) {
            c next = it.next();
            b bVar = next.f71912d;
            int i12 = this.f71896f;
            if (bVar == null) {
                for (int i13 = 0; i13 < i12; i13++) {
                    this.f71897g += next.f71910b[i13];
                }
            } else {
                next.f71912d = null;
                for (int i14 = 0; i14 < i12; i14++) {
                    y(next.b(i14));
                    y(next.c(i14));
                }
                it.remove();
            }
        }
    }

    public final void G() throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "14879847")) {
            iSurgeon.surgeon$dispatch("14879847", new Object[]{this});
            return;
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(this.f71892b), 8192);
        try {
            String strF = F(bufferedInputStream);
            String strF2 = F(bufferedInputStream);
            String strF3 = F(bufferedInputStream);
            String strF4 = F(bufferedInputStream);
            String strF5 = F(bufferedInputStream);
            if (!"libcore.io.DiskLruCache".equals(strF) || !"1".equals(strF2) || !Integer.toString(this.f71894d).equals(strF3) || !Integer.toString(this.f71896f).equals(strF4) || !"".equals(strF5)) {
                throw new IOException("unexpected journal header: [" + strF + AVFSCacheConstants.COMMA_SEP + strF2 + AVFSCacheConstants.COMMA_SEP + strF4 + AVFSCacheConstants.COMMA_SEP + strF5 + "]");
            }
            while (true) {
                try {
                    S(F(bufferedInputStream));
                } catch (EOFException unused) {
                    k(bufferedInputStream);
                    return;
                }
            }
        } catch (Throwable th2) {
            k(bufferedInputStream);
            throw th2;
        }
    }

    public final void S(String str) throws IOException {
        Object[] objArr;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1529999837")) {
            iSurgeon.surgeon$dispatch("1529999837", new Object[]{this, str});
            return;
        }
        String[] strArrSplit = str.split(" ");
        if (strArrSplit.length < 2) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        String str2 = strArrSplit[1];
        boolean zEquals = strArrSplit[0].equals("REMOVE");
        LinkedHashMap<String, c> linkedHashMap = this.f71899i;
        if (zEquals && strArrSplit.length == 2) {
            linkedHashMap.remove(str2);
            return;
        }
        c cVar = linkedHashMap.get(str2);
        if (cVar == null) {
            cVar = new c(str2);
            linkedHashMap.put(str2, cVar);
        }
        if (!strArrSplit[0].equals("CLEAN") || strArrSplit.length != this.f71896f + 2) {
            if (strArrSplit[0].equals("DIRTY") && strArrSplit.length == 2) {
                cVar.f71912d = new b(cVar);
                return;
            } else {
                if (!strArrSplit[0].equals("READ") || strArrSplit.length != 2) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        cVar.f71911c = true;
        cVar.f71912d = null;
        int length = strArrSplit.length;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1015088347")) {
            objArr = (Object[]) iSurgeon2.surgeon$dispatch("1015088347", new Object[]{strArrSplit, 2, Integer.valueOf(length)});
        } else {
            int length2 = strArrSplit.length;
            if (2 > length) {
                throw new IllegalArgumentException();
            }
            if (2 > length2) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i12 = length - 2;
            int iMin = Math.min(i12, length2 - 2);
            objArr = (Object[]) Array.newInstance(strArrSplit.getClass().getComponentType(), i12);
            System.arraycopy(strArrSplit, 2, objArr, 0, iMin);
        }
        c.a(cVar, (String[]) objArr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1069325808")) {
            iSurgeon.surgeon$dispatch("-1069325808", new Object[]{this});
            return;
        }
        if (this.f71898h == null) {
            return;
        }
        Iterator it = new ArrayList(this.f71899i.values()).iterator();
        while (it.hasNext()) {
            b bVar = ((c) it.next()).f71912d;
            if (bVar != null) {
                bVar.a();
            }
        }
        j0();
        this.f71898h.close();
        this.f71898h = null;
    }

    public final synchronized void f0() throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1251364570")) {
            iSurgeon.surgeon$dispatch("-1251364570", new Object[]{this});
            return;
        }
        BufferedWriter bufferedWriter = this.f71898h;
        if (bufferedWriter != null) {
            bufferedWriter.close();
        }
        BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(this.f71893c), 8192);
        bufferedWriter2.write("libcore.io.DiskLruCache");
        bufferedWriter2.write("\n");
        bufferedWriter2.write("1");
        bufferedWriter2.write("\n");
        bufferedWriter2.write(Integer.toString(this.f71894d));
        bufferedWriter2.write("\n");
        bufferedWriter2.write(Integer.toString(this.f71896f));
        bufferedWriter2.write("\n");
        bufferedWriter2.write("\n");
        for (c cVar : this.f71899i.values()) {
            if (cVar.f71912d != null) {
                bufferedWriter2.write("DIRTY " + cVar.f71909a + '\n');
            } else {
                bufferedWriter2.write("CLEAN " + cVar.f71909a + cVar.d() + '\n');
            }
        }
        bufferedWriter2.close();
        this.f71893c.renameTo(this.f71892b);
        this.f71898h = new BufferedWriter(new FileWriter(this.f71892b, true), 8192);
    }

    public final synchronized void flush() throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "36002180")) {
            iSurgeon.surgeon$dispatch("36002180", new Object[]{this});
            return;
        }
        i();
        j0();
        this.f71898h.flush();
    }

    public final synchronized void h0(String str) throws IOException {
        synchronized (this) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-258890356")) {
                ((Boolean) iSurgeon.surgeon$dispatch("-258890356", new Object[]{this, str})).getClass();
                return;
            }
            i();
            k0(str);
            c cVar = this.f71899i.get(str);
            if (cVar != null && cVar.f71912d == null) {
                for (int i12 = 0; i12 < this.f71896f; i12++) {
                    File fileB = cVar.b(i12);
                    if (!fileB.delete()) {
                        throw new IOException("failed to delete " + fileB);
                    }
                    long j12 = this.f71897g;
                    long[] jArr = cVar.f71910b;
                    this.f71897g = j12 - jArr[i12];
                    jArr[i12] = 0;
                }
                this.f71900j++;
                this.f71898h.append((CharSequence) ("REMOVE " + str + '\n'));
                this.f71899i.remove(str);
                if (B()) {
                    this.f71902l.submit(this.f71903m);
                }
            }
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2087264277")) {
            iSurgeon.surgeon$dispatch("-2087264277", new Object[]{this});
        } else if (this.f71898h == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final boolean isClosed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1311891472")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1311891472", new Object[]{this})).booleanValue();
        }
        return this.f71898h == null;
    }

    public final void j0() throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-509642972")) {
            iSurgeon.surgeon$dispatch("-509642972", new Object[]{this});
        } else {
            while (this.f71897g > this.f71895e) {
                h0(this.f71899i.entrySet().iterator().next().getKey());
            }
        }
    }

    public final void k0(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1275318583")) {
            iSurgeon.surgeon$dispatch("-1275318583", new Object[]{this, str});
        } else if (str.contains(" ") || str.contains("\n") || str.contains("\r")) {
            throw new IllegalArgumentException(i.b("keys must not contain spaces or newlines: \"", str, "\""));
        }
    }

    public final boolean n(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "514202050")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("514202050", new Object[]{this, str})).booleanValue();
        }
        i();
        k0(str);
        c cVar = this.f71899i.get(str);
        return cVar != null && cVar.f71911c;
    }

    public final void r() throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1335729335")) {
            iSurgeon.surgeon$dispatch("1335729335", new Object[]{this});
        } else {
            close();
            s(this.f71891a);
        }
    }

    public final b z(String str) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "97467683")) {
            return (b) iSurgeon.surgeon$dispatch("97467683", new Object[]{this, str});
        }
        synchronized (this) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-743975389")) {
                return (b) iSurgeon2.surgeon$dispatch("-743975389", new Object[]{this, str, -1L});
            }
            i();
            k0(str);
            c cVar = this.f71899i.get(str);
            if (cVar == null) {
                cVar = new c(str);
                this.f71899i.put(str, cVar);
            } else if (cVar.f71912d != null) {
                return null;
            }
            b bVar = new b(cVar);
            cVar.f71912d = bVar;
            this.f71898h.write("DIRTY " + str + '\n');
            this.f71898h.flush();
            return bVar;
        }
    }
}
