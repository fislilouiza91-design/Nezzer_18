package com.facebook.internal;

import com.facebook.LoggingBehavior;
import com.huawei.hms.framework.common.NetworkUtil;
import com.taobao.accs.data.Message;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Date;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r {

    @NotNull
    public static final AtomicLong g = new AtomicLong();

    @NotNull
    public final String a;

    @NotNull
    public final File b;
    public boolean c;

    @NotNull
    public final ReentrantLock d;
    public final Condition e;

    @NotNull
    public final AtomicLong f;

    public static final class a {

        @NotNull
        public static final p a = new p();

        @NotNull
        public static final q b = new q();
    }

    public static final class b extends OutputStream {

        @NotNull
        public final FileOutputStream a;

        @NotNull
        public final s b;

        public b(@NotNull FileOutputStream fileOutputStream, @NotNull s sVar) {
            this.a = fileOutputStream;
            this.b = sVar;
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            s sVar = this.b;
            try {
                this.a.close();
            } finally {
                sVar.a();
            }
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public final void flush() throws IOException {
            this.a.flush();
        }

        @Override // java.io.OutputStream
        public final void write(@NotNull byte[] bArr, int i, int i2) throws IOException {
            kotlin.jvm.internal.i.f(bArr, "buffer");
            this.a.write(bArr, i, i2);
        }

        @Override // java.io.OutputStream
        public final void write(@NotNull byte[] bArr) throws IOException {
            kotlin.jvm.internal.i.f(bArr, "buffer");
            this.a.write(bArr);
        }

        @Override // java.io.OutputStream
        public final void write(int i) throws IOException {
            this.a.write(i);
        }
    }

    public static final class d {
    }

    public static final class e implements Comparable<e> {

        @NotNull
        public final File a;
        public final long b;

        public e(@NotNull File file) {
            this.a = file;
            this.b = file.lastModified();
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final int compareTo(@NotNull e eVar) {
            kotlin.jvm.internal.i.f(eVar, "another");
            long j = this.b;
            long j2 = eVar.b;
            if (j < j2) {
                return -1;
            }
            if (j > j2) {
                return 1;
            }
            return this.a.compareTo(eVar.a);
        }

        public final boolean equals(@Nullable Object obj) {
            return (obj instanceof e) && compareTo((e) obj) == 0;
        }

        public final int hashCode() {
            return ((this.a.hashCode() + 1073) * 37) + ((int) (this.b % ((long) NetworkUtil.UNAVAILABLE)));
        }
    }

    public static final class f {
        @Nullable
        public static JSONObject a(@NotNull BufferedInputStream bufferedInputStream) throws IOException {
            if (bufferedInputStream.read() != 0) {
                return null;
            }
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < 3; i3++) {
                int i4 = bufferedInputStream.read();
                if (i4 == -1) {
                    d0.a aVar = d0.d;
                    LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
                    AtomicLong atomicLong = r.g;
                    d0.a.a(loggingBehavior, "r", "readHeader: stream.read returned -1 while reading header size");
                    return null;
                }
                i2 = (i2 << 8) + (i4 & 255);
            }
            byte[] bArr = new byte[i2];
            while (i < i2) {
                int i5 = bufferedInputStream.read(bArr, i, i2 - i);
                if (i5 < 1) {
                    d0.a aVar2 = d0.d;
                    LoggingBehavior loggingBehavior2 = LoggingBehavior.CACHE;
                    AtomicLong atomicLong2 = r.g;
                    d0.a.a(loggingBehavior2, "r", "readHeader: stream.read stopped at " + Integer.valueOf(i) + " when expected " + i2);
                    return null;
                }
                i += i5;
            }
            try {
                Object objNextValue = new JSONTokener(new String(bArr, kotlin.text.d.b)).nextValue();
                if (objNextValue instanceof JSONObject) {
                    return (JSONObject) objNextValue;
                }
                d0.a aVar3 = d0.d;
                LoggingBehavior loggingBehavior3 = LoggingBehavior.CACHE;
                AtomicLong atomicLong3 = r.g;
                d0.a.a(loggingBehavior3, "r", kotlin.jvm.internal.i.l(objNextValue.getClass().getCanonicalName(), "readHeader: expected JSONObject, got "));
                return null;
            } catch (JSONException e) {
                throw new IOException(e.getMessage());
            }
        }
    }

    public r(@NotNull String str, @NotNull d dVar) {
        File[] fileArrListFiles;
        kotlin.jvm.internal.i.f(str, "tag");
        this.a = str;
        com.facebook.p pVar = com.facebook.p.a;
        q0.g();
        c0<File> c0Var = com.facebook.p.j;
        if (c0Var == null) {
            kotlin.jvm.internal.i.o("cacheDir");
            throw null;
        }
        CountDownLatch countDownLatch = c0Var.b;
        if (countDownLatch != null) {
            try {
                countDownLatch.await();
            } catch (InterruptedException unused) {
            }
        }
        File file = new File(c0Var.a, this.a);
        this.b = file;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.d = reentrantLock;
        this.e = reentrantLock.newCondition();
        this.f = new AtomicLong(0L);
        if ((file.mkdirs() || file.isDirectory()) && (fileArrListFiles = file.listFiles(a.b)) != null) {
            int length = fileArrListFiles.length;
            int i = 0;
            while (i < length) {
                File file2 = fileArrListFiles[i];
                i++;
                file2.delete();
            }
        }
    }

    @JvmOverloads
    @Nullable
    public final BufferedInputStream a(@NotNull String str, @Nullable String str2) throws IOException {
        File file = this.b;
        p0.a.getClass();
        byte[] bytes = str.getBytes(kotlin.text.d.b);
        kotlin.jvm.internal.i.e(bytes, "(this as java.lang.String).getBytes(charset)");
        File file2 = new File(file, p0.u("MD5", bytes));
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file2), Message.FLAG_REQ_BIT2);
            try {
                JSONObject jSONObjectA = f.a(bufferedInputStream);
                if (jSONObjectA == null) {
                    bufferedInputStream.close();
                    return null;
                }
                if (!kotlin.jvm.internal.i.a(jSONObjectA.optString("key"), str)) {
                    bufferedInputStream.close();
                    return null;
                }
                String strOptString = jSONObjectA.optString("tag", null);
                if (str2 == null && !kotlin.jvm.internal.i.a(str2, strOptString)) {
                    bufferedInputStream.close();
                    return null;
                }
                long time = new Date().getTime();
                d0.a aVar = d0.d;
                d0.a.a(LoggingBehavior.CACHE, "r", "Setting lastModified to " + Long.valueOf(time) + " for " + ((Object) file2.getName()));
                file2.setLastModified(time);
                return bufferedInputStream;
            } catch (Throwable th) {
                bufferedInputStream.close();
                throw th;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    @JvmOverloads
    @NotNull
    public final BufferedOutputStream b(@NotNull String str, @Nullable String str2) throws IOException {
        File file = new File(this.b, kotlin.jvm.internal.i.l(Long.valueOf(g.incrementAndGet()), "buffer"));
        file.delete();
        if (!file.createNewFile()) {
            throw new IOException(kotlin.jvm.internal.i.l(file.getAbsolutePath(), "Could not create file at "));
        }
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new b(new FileOutputStream(file), new s(System.currentTimeMillis(), this, file, str)), Message.FLAG_REQ_BIT2);
            try {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", str);
                    if (!p0.A(str2)) {
                        jSONObject.put("tag", str2);
                    }
                    String string = jSONObject.toString();
                    kotlin.jvm.internal.i.e(string, "header.toString()");
                    byte[] bytes = string.getBytes(kotlin.text.d.b);
                    kotlin.jvm.internal.i.e(bytes, "(this as java.lang.String).getBytes(charset)");
                    bufferedOutputStream.write(0);
                    bufferedOutputStream.write((bytes.length >> 16) & 255);
                    bufferedOutputStream.write((bytes.length >> 8) & 255);
                    bufferedOutputStream.write(bytes.length & 255);
                    bufferedOutputStream.write(bytes);
                    return bufferedOutputStream;
                } catch (JSONException e2) {
                    d0.a aVar = d0.d;
                    d0.a.c(LoggingBehavior.CACHE, "r", kotlin.jvm.internal.i.l(e2, "Error creating JSON header for cache file: "));
                    throw new IOException(e2.getMessage());
                }
            } catch (Throwable th) {
                bufferedOutputStream.close();
                throw th;
            }
        } catch (FileNotFoundException e3) {
            d0.a aVar2 = d0.d;
            d0.a.c(LoggingBehavior.CACHE, "r", kotlin.jvm.internal.i.l(e3, "Error creating buffer output stream: "));
            throw new IOException(e3.getMessage());
        }
    }

    @NotNull
    public final String toString() {
        return "{FileLruCache: tag:" + this.a + " file:" + ((Object) this.b.getName()) + '}';
    }

    public static final class c extends InputStream {

        @NotNull
        public final y.a a;

        @NotNull
        public final BufferedOutputStream b;

        public c(@NotNull y.a aVar, @NotNull BufferedOutputStream bufferedOutputStream) {
            this.a = aVar;
            this.b = bufferedOutputStream;
        }

        @Override // java.io.InputStream
        public final int available() throws IOException {
            return this.a.available();
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            BufferedOutputStream bufferedOutputStream = this.b;
            try {
                this.a.close();
            } finally {
                bufferedOutputStream.close();
            }
        }

        @Override // java.io.InputStream
        public final void mark(int i) {
            throw new UnsupportedOperationException();
        }

        @Override // java.io.InputStream
        public final boolean markSupported() {
            return false;
        }

        @Override // java.io.InputStream
        public final int read(@NotNull byte[] bArr) throws IOException {
            kotlin.jvm.internal.i.f(bArr, "buffer");
            int i = this.a.read(bArr);
            if (i > 0) {
                this.b.write(bArr, 0, i);
            }
            return i;
        }

        @Override // java.io.InputStream
        public final synchronized void reset() {
            throw new UnsupportedOperationException();
        }

        @Override // java.io.InputStream
        public final long skip(long j) throws IOException {
            int i;
            byte[] bArr = new byte[1024];
            long j2 = 0;
            while (j2 < j && (i = read(bArr, 0, (int) Math.min(j - j2, 1024))) >= 0) {
                j2 += (long) i;
            }
            return j2;
        }

        @Override // java.io.InputStream
        public final int read() throws IOException {
            int i = this.a.read();
            if (i >= 0) {
                this.b.write(i);
            }
            return i;
        }

        @Override // java.io.InputStream
        public final int read(@NotNull byte[] bArr, int i, int i2) throws IOException {
            kotlin.jvm.internal.i.f(bArr, "buffer");
            int i3 = this.a.read(bArr, i, i2);
            if (i3 > 0) {
                this.b.write(bArr, i, i3);
            }
            return i3;
        }
    }
}
