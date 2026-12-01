package cf1;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.StrictMode;
import com.aliexpress.service.utils.l;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class b implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f6691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f6692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f6693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f6694d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f6696f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BufferedWriter f6699i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6701k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6698h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashMap<String, d> f6700j = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f6702l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ThreadPoolExecutor f6703m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0087b());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a f6704n = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6695e = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f6697g = 1;

    public class a implements Callable<Void> {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        public final Void call() throws Exception {
            synchronized (b.this) {
                try {
                    b bVar = b.this;
                    if (bVar.f6699i == null) {
                        return null;
                    }
                    bVar.F();
                    if (b.this.s()) {
                        b.this.C();
                        b.this.f6701k = 0;
                    }
                    return null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: cf1.b$b, reason: collision with other inner class name */
    public static final class ThreadFactoryC0087b implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public final synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }
    }

    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f6706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f6707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f6708c;

        public c(d dVar) {
            this.f6706a = dVar;
            this.f6707b = dVar.f6714e ? null : new boolean[b.this.f6697g];
        }

        public final void a() throws IOException {
            b.f(b.this, this, false);
        }

        public final void b() {
            if (this.f6708c) {
                return;
            }
            try {
                a();
            } catch (IOException e12) {
                l.d("aeGlide", e12, new Object[0]);
            }
        }

        public final File c() throws IOException {
            File file;
            synchronized (b.this) {
                try {
                    d dVar = this.f6706a;
                    if (dVar.f6715f != this) {
                        throw new IllegalStateException();
                    }
                    if (!dVar.f6714e) {
                        this.f6707b[0] = true;
                    }
                    file = dVar.f6713d[0];
                    b.this.f6691a.mkdirs();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return file;
        }
    }

    public final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f6710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f6711b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final File[] f6712c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final File[] f6713d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f6714e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c f6715f;

        public d(String str) {
            this.f6710a = str;
            int i12 = b.this.f6697g;
            this.f6711b = new long[i12];
            this.f6712c = new File[i12];
            this.f6713d = new File[i12];
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            for (int i13 = 0; i13 < b.this.f6697g; i13++) {
                sb2.append(i13);
                File[] fileArr = this.f6712c;
                String string = sb2.toString();
                File file = b.this.f6691a;
                fileArr[i13] = new File(file, string);
                sb2.append(".tmp");
                this.f6713d[i13] = new File(file, sb2.toString());
                sb2.setLength(length);
            }
        }

        public final String a() throws IOException {
            StringBuilder sb2 = new StringBuilder();
            for (long j12 : this.f6711b) {
                sb2.append(' ');
                sb2.append(j12);
            }
            return sb2.toString();
        }
    }

    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final File[] f6717a;

        public e(File[] fileArr) {
            this.f6717a = fileArr;
        }
    }

    public b(File file, long j12) {
        this.f6691a = file;
        this.f6692b = new File(file, "journal");
        this.f6693c = new File(file, "journal.tmp");
        this.f6694d = new File(file, "journal.bkp");
        this.f6696f = j12;
    }

    public static void E(File file, File file2, boolean z12) throws IOException {
        if (z12) {
            i(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public static void f(b bVar, c cVar, boolean z12) throws IOException {
        synchronized (bVar) {
            d dVar = cVar.f6706a;
            if (dVar.f6715f != cVar) {
                throw new IllegalStateException();
            }
            if (z12 && !dVar.f6714e) {
                for (int i12 = 0; i12 < bVar.f6697g; i12++) {
                    if (!cVar.f6707b[i12]) {
                        cVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i12);
                    }
                    if (!dVar.f6713d[i12].exists()) {
                        cVar.a();
                        return;
                    }
                }
            }
            for (int i13 = 0; i13 < bVar.f6697g; i13++) {
                File file = dVar.f6713d[i13];
                if (!z12) {
                    i(file);
                } else if (file.exists()) {
                    File file2 = dVar.f6712c[i13];
                    file.renameTo(file2);
                    long j12 = dVar.f6711b[i13];
                    long length = file2.length();
                    dVar.f6711b[i13] = length;
                    bVar.f6698h = (bVar.f6698h - j12) + length;
                }
            }
            bVar.f6701k++;
            dVar.f6715f = null;
            if (dVar.f6714e || z12) {
                dVar.f6714e = true;
                bVar.f6699i.append((CharSequence) "CLEAN");
                bVar.f6699i.append(' ');
                bVar.f6699i.append((CharSequence) dVar.f6710a);
                bVar.f6699i.append((CharSequence) dVar.a());
                bVar.f6699i.append('\n');
                if (z12) {
                    bVar.f6702l++;
                }
            } else {
                bVar.f6700j.remove(dVar.f6710a);
                bVar.f6699i.append((CharSequence) "REMOVE");
                bVar.f6699i.append(' ');
                bVar.f6699i.append((CharSequence) dVar.f6710a);
                bVar.f6699i.append('\n');
            }
            n(bVar.f6699i);
            if (bVar.f6698h > bVar.f6696f || bVar.s()) {
                bVar.f6703m.submit(bVar.f6704n);
            }
        }
    }

    @TargetApi(26)
    public static void h(BufferedWriter bufferedWriter) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void i(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    @TargetApi(26)
    public static void n(BufferedWriter bufferedWriter) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static b y(File file, long j12) throws IOException {
        if (j12 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                E(file2, file3, false);
            }
        }
        b bVar = new b(file, j12);
        if (bVar.f6692b.exists()) {
            try {
                bVar.A();
                bVar.z();
                return bVar;
            } catch (IOException e12) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e12.getMessage() + ", removing");
                bVar.close();
                cf1.d.a(bVar.f6691a);
            }
        }
        file.mkdirs();
        b bVar2 = new b(file, j12);
        bVar2.C();
        return bVar2;
    }

    public final void A() throws IOException {
        File file = this.f6692b;
        cf1.c cVar = new cf1.c(new FileInputStream(file), cf1.d.f6724a);
        try {
            String strF = cVar.f();
            String strF2 = cVar.f();
            String strF3 = cVar.f();
            String strF4 = cVar.f();
            String strF5 = cVar.f();
            if (!"libcore.io.DiskLruCache".equals(strF) || !"1".equals(strF2) || !Integer.toString(this.f6695e).equals(strF3) || !Integer.toString(this.f6697g).equals(strF4) || !"".equals(strF5)) {
                throw new IOException("unexpected journal header: [" + strF + AVFSCacheConstants.COMMA_SEP + strF2 + AVFSCacheConstants.COMMA_SEP + strF4 + AVFSCacheConstants.COMMA_SEP + strF5 + "]");
            }
            int i12 = 0;
            while (true) {
                try {
                    B(cVar.f());
                    i12++;
                } catch (EOFException unused) {
                    this.f6701k = i12 - this.f6700j.size();
                    if (cVar.f6722e == -1) {
                        C();
                    } else {
                        this.f6699i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), cf1.d.f6724a));
                    }
                    try {
                        cVar.close();
                        return;
                    } catch (RuntimeException e12) {
                        throw e12;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th2) {
            try {
                cVar.close();
            } catch (RuntimeException e13) {
                throw e13;
            } catch (Exception unused3) {
            }
            throw th2;
        }
    }

    public final void B(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i12 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i12);
        LinkedHashMap<String, d> linkedHashMap = this.f6700j;
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i12);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i12, iIndexOf2);
        }
        d dVar = linkedHashMap.get(strSubstring);
        if (dVar == null) {
            dVar = new d(strSubstring);
            linkedHashMap.put(strSubstring, dVar);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                dVar.f6715f = new c(dVar);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        dVar.f6714e = true;
        dVar.f6715f = null;
        if (strArrSplit.length != b.this.f6697g) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
        }
        for (int i13 = 0; i13 < strArrSplit.length; i13++) {
            try {
                dVar.f6711b[i13] = Long.parseLong(strArrSplit[i13]);
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
        }
    }

    public final synchronized void C() throws IOException {
        try {
            BufferedWriter bufferedWriter = this.f6699i;
            if (bufferedWriter != null) {
                h(bufferedWriter);
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f6693c), cf1.d.f6724a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f6695e));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f6697g));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (d dVar : this.f6700j.values()) {
                    if (dVar.f6715f != null) {
                        bufferedWriter2.write("DIRTY " + dVar.f6710a + '\n');
                    } else {
                        bufferedWriter2.write("CLEAN " + dVar.f6710a + dVar.a() + '\n');
                    }
                }
                h(bufferedWriter2);
                if (this.f6692b.exists()) {
                    E(this.f6692b, this.f6694d, true);
                }
                E(this.f6693c, this.f6692b, false);
                this.f6694d.delete();
                this.f6699i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f6692b, true), cf1.d.f6724a));
            } catch (Throwable th2) {
                h(bufferedWriter2);
                throw th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final void F() throws IOException {
        while (this.f6698h > this.f6696f) {
            String key = this.f6700j.entrySet().iterator().next().getKey();
            synchronized (this) {
                try {
                    if (this.f6699i == null) {
                        throw new IllegalStateException("cache is closed");
                    }
                    d dVar = this.f6700j.get(key);
                    if (dVar != null && dVar.f6715f == null) {
                        for (int i12 = 0; i12 < this.f6697g; i12++) {
                            File file = dVar.f6712c[i12];
                            if (file.exists() && !file.delete()) {
                                throw new IOException("failed to delete " + file);
                            }
                            long j12 = this.f6698h;
                            long[] jArr = dVar.f6711b;
                            this.f6698h = j12 - jArr[i12];
                            jArr[i12] = 0;
                        }
                        this.f6701k++;
                        this.f6699i.append((CharSequence) "REMOVE");
                        this.f6699i.append(' ');
                        this.f6699i.append((CharSequence) key);
                        this.f6699i.append('\n');
                        this.f6700j.remove(key);
                        if (s()) {
                            this.f6703m.submit(this.f6704n);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        try {
            if (this.f6699i == null) {
                return;
            }
            Iterator it = new ArrayList(this.f6700j.values()).iterator();
            while (it.hasNext()) {
                c cVar = ((d) it.next()).f6715f;
                if (cVar != null) {
                    cVar.a();
                }
            }
            F();
            h(this.f6699i);
            this.f6699i = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final c k(String str) throws IOException {
        synchronized (this) {
            try {
                if (this.f6699i == null) {
                    throw new IllegalStateException("cache is closed");
                }
                d dVar = this.f6700j.get(str);
                if (dVar == null) {
                    dVar = new d(str);
                    this.f6700j.put(str, dVar);
                } else if (dVar.f6715f != null) {
                    return null;
                }
                c cVar = new c(dVar);
                dVar.f6715f = cVar;
                this.f6699i.append((CharSequence) "DIRTY");
                this.f6699i.append(' ');
                this.f6699i.append((CharSequence) str);
                this.f6699i.append('\n');
                n(this.f6699i);
                return cVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final synchronized e r(String str) throws IOException {
        if (this.f6699i == null) {
            throw new IllegalStateException("cache is closed");
        }
        d dVar = this.f6700j.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f6714e) {
            return null;
        }
        for (File file : dVar.f6712c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f6701k++;
        this.f6699i.append((CharSequence) "READ");
        this.f6699i.append(' ');
        this.f6699i.append((CharSequence) str);
        this.f6699i.append('\n');
        if (s()) {
            this.f6703m.submit(this.f6704n);
        }
        return new e(dVar.f6712c);
    }

    public boolean s() {
        int i12 = this.f6701k;
        return i12 >= 2000 && i12 >= this.f6700j.size();
    }

    public final void z() throws IOException {
        i(this.f6693c);
        Iterator<d> it = this.f6700j.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            c cVar = next.f6715f;
            int i12 = this.f6697g;
            int i13 = 0;
            if (cVar == null) {
                while (i13 < i12) {
                    this.f6698h += next.f6711b[i13];
                    i13++;
                }
            } else {
                next.f6715f = null;
                while (i13 < i12) {
                    i(next.f6712c[i13]);
                    i(next.f6713d[i13]);
                    i13++;
                }
                it.remove();
            }
        }
    }
}
