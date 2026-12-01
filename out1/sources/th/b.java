package th;

import android.content.SharedPreferences;
import android.os.FileObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.p004work.WorkRequest;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.Vector;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements SharedPreferences {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Object f16147r = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final HandlerThread[] f16148s = new HandlerThread[3];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final ExecutorService f16149t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f16152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f16153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f16154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f16155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final FileChannel f16157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MappedByteBuffer f16158i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f16159j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f16162m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f16164o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap<String, Object> f16150a = new LinkedHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<SharedPreferences.OnSharedPreferenceChangeListener> f16151b = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f16160k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f16161l = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Vector<SharedPreferences.Editor> f16163n = new Vector<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final a f16165p = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final c f16166q = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = b.this;
            int iG = bVar.g();
            if (iG <= 0 || iG == bVar.f16156g) {
                return;
            }
            bVar.u(false);
        }
    }

    /* JADX INFO: renamed from: th.b$b, reason: collision with other inner class name */
    public class RunnableC0198b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f16168a;

        public RunnableC0198b(boolean z10) {
            this.f16168a = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b.this.u(this.f16168a);
        }
    }

    public class c extends g {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b.this.u(this.f16175a.booleanValue());
        }
    }

    public static class d {
        public static byte[] a(int i10) {
            return ByteBuffer.allocate(4).putInt(i10).array();
        }
    }

    public final class e implements SharedPreferences.Editor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap<String, Object> f16171a = new HashMap<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f16172b;

        public e() {
        }

        public final boolean a() {
            boolean z10;
            synchronized (this) {
                z10 = this.f16172b;
                this.f16172b = false;
            }
            return z10;
        }

        @Override // android.content.SharedPreferences.Editor
        public final void apply() {
            b.a(b.this, this, false, true);
        }

        public final HashMap<String, Object> b() {
            HashMap<String, Object> map;
            synchronized (this) {
                map = this.f16171a;
            }
            return map;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor clear() {
            synchronized (this) {
                this.f16172b = true;
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final boolean commit() {
            b.a(b.this, this, true, false);
            return true;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putBoolean(String str, boolean z10) {
            synchronized (this) {
                this.f16171a.put(str, Boolean.valueOf(z10));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putFloat(String str, float f10) {
            synchronized (this) {
                this.f16171a.put(str, Float.valueOf(f10));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putInt(String str, int i10) {
            synchronized (this) {
                this.f16171a.put(str, Integer.valueOf(i10));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putLong(String str, long j10) {
            synchronized (this) {
                this.f16171a.put(str, Long.valueOf(j10));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putString(String str, String str2) {
            synchronized (this) {
                this.f16171a.put(str, str2);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            throw new RuntimeException("putStringSet is not supported!");
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor remove(String str) {
            synchronized (this) {
                this.f16171a.put(str, null);
            }
            return this;
        }
    }

    public final class f extends FileObserver {
        public f(String str) {
            super(str, 2);
        }

        @Override // android.os.FileObserver
        public final void onEvent(int i10, String str) {
            b bVar = b.this;
            if (bVar.f16151b.size() > 0) {
                bVar.w();
            } else {
                stopWatching();
            }
        }
    }

    public static abstract class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Boolean f16175a;
    }

    static {
        for (int i10 = 0; i10 < 3; i10++) {
            HandlerThread[] handlerThreadArr = f16148s;
            HandlerThread handlerThread = new HandlerThread(androidx.appcompat.view.menu.c.a(i10, "newsp"));
            handlerThreadArr[i10] = handlerThread;
            handlerThread.start();
        }
        f16149t = Executors.newCachedThreadPool();
    }

    public b(File file) {
        boolean zExists = true;
        this.f16153d = true;
        int iNextInt = new Random().nextInt();
        this.f16159j = new Handler(f16148s[(iNextInt < 0 ? -iNextInt : iNextInt) % 3].getLooper());
        this.f16154e = file;
        String str = file.getAbsolutePath() + ".bak";
        this.f16155f = str;
        if (this.f16158i == null) {
            try {
                if (!file.exists()) {
                    file.getParentFile().mkdirs();
                    file.createNewFile();
                    zExists = new File(str).exists();
                } else if (file.length() == 0) {
                    zExists = false;
                }
                this.f16157h = new RandomAccessFile(file, "rw").getChannel();
                b(10);
                if (!zExists && this.f16158i != null) {
                    byte[] bArr = new byte[10];
                    byte[] bArrA = d.a(0);
                    System.arraycopy(bArrA, 0, bArr, 0, 4);
                    bArr[4] = f(bArrA);
                    byte[] bArrA2 = d.a(0);
                    System.arraycopy(bArrA2, 0, bArr, 5, 4);
                    bArr[9] = f(bArrA2);
                    this.f16158i.position(0);
                    this.f16158i.put(bArr);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                zExists = false;
            }
        }
        if (zExists) {
            synchronized (this) {
                this.f16153d = false;
            }
            f16149t.execute(new com.alibaba.felin.core.splash.c(this, 1));
        }
        this.f16159j.post(new th.a(this));
    }

    public static void a(b bVar, e eVar, boolean z10, boolean z11) {
        synchronized (bVar.f16150a) {
            try {
                bVar.f16162m = 0;
                if (bVar.m(eVar, bVar.f16150a, false)) {
                    bVar.f16163n.add(eVar);
                } else if (bVar.f16163n.size() == 0) {
                    return;
                }
                if (z10) {
                    bVar.u(false);
                    return;
                }
                long j10 = z11 ? 1000L : 0L;
                c cVar = bVar.f16166q;
                cVar.f16175a = Boolean.FALSE;
                Message messageObtain = Message.obtain(bVar.f16159j, cVar);
                messageObtain.what = 21310;
                bVar.f16159j.sendMessageDelayed(messageObtain, j10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static byte f(byte[] bArr) {
        byte b10 = 0;
        for (byte b11 : bArr) {
            b10 = (byte) (b10 ^ b11);
        }
        return b10;
    }

    public static Object h(int i10, byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        try {
            if (i10 == 5) {
                return new String(bArr);
            }
            boolean z10 = true;
            if (i10 == 4) {
                if (bArr[0] != 1) {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            }
            if (i10 == 2) {
                return Float.valueOf(ByteBuffer.wrap(bArr).getFloat());
            }
            if (i10 == 1) {
                return Integer.valueOf(ByteBuffer.wrap(bArr).getInt());
            }
            if (i10 == 3) {
                return Long.valueOf(ByteBuffer.wrap(bArr).getLong());
            }
            return null;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    public static Pair i(int i10, byte[] bArr) throws Exception {
        int i11;
        byte[] bArr2;
        int i12;
        byte[] bArr3 = new byte[4];
        System.arraycopy(bArr, i10, bArr3, 0, 4);
        byte b10 = bArr[i10 + 4];
        if (b10 != 18 && b10 != f(bArr3)) {
            throw new Exception("length string's finish mark missing");
        }
        int i13 = i10 + 5;
        int i14 = ByteBuffer.wrap(bArr3).getInt();
        if (i14 < 0 || (i11 = i13 + i14) >= bArr.length || i14 > Integer.MAX_VALUE) {
            throw new Exception("length string is invalid");
        }
        if (i14 == 0) {
            i12 = i10 + 6;
            bArr2 = null;
        } else {
            byte[] bArr4 = new byte[i14];
            System.arraycopy(bArr, i13, bArr4, 0, i14);
            byte b11 = bArr[i11];
            if (b11 != 18 && b11 != f(bArr4)) {
                throw new Exception("Stored bytes' finish mark missing");
            }
            bArr2 = bArr4;
            i12 = i11 + 1;
        }
        return new Pair(bArr2, Integer.valueOf(i12));
    }

    public static void s(MappedByteBuffer mappedByteBuffer, byte[] bArr) {
        if (mappedByteBuffer == null || bArr.length == 0) {
            return;
        }
        Arrays.fill(bArr, (byte) 0);
        int iPosition = mappedByteBuffer.position();
        if (iPosition + bArr.length > mappedByteBuffer.capacity()) {
            return;
        }
        mappedByteBuffer.get(bArr);
    }

    public static void t(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
    }

    public final MappedByteBuffer b(int i10) {
        MappedByteBuffer mappedByteBuffer = this.f16158i;
        int iPosition = mappedByteBuffer != null ? mappedByteBuffer.position() : 0;
        try {
            this.f16158i = this.f16157h.map(FileChannel.MapMode.READ_WRITE, 0L, i10);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        MappedByteBuffer mappedByteBuffer2 = this.f16158i;
        if (mappedByteBuffer2 != null) {
            mappedByteBuffer2.position(iPosition);
        }
        return this.f16158i;
    }

    public final void c() {
        if (!this.f16153d) {
            synchronized (this) {
                while (!this.f16153d) {
                    try {
                        try {
                            wait();
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }
        w();
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        boolean zContainsKey;
        c();
        synchronized (this.f16150a) {
            zContainsKey = this.f16150a.containsKey(str);
        }
        return zContainsKey;
    }

    public final void d() {
        FileChannel channel;
        FileOutputStream fileOutputStream = null;
        try {
            File file = new File(this.f16155f);
            if (!file.exists()) {
                file.createNewFile();
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                channel = fileOutputStream2.getChannel();
                try {
                    this.f16157h.transferTo(0L, this.f16158i.capacity(), channel);
                    t(fileOutputStream2);
                    t(channel);
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    try {
                        th.printStackTrace();
                    } finally {
                        t(fileOutputStream);
                        t(channel);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                channel = null;
            }
        } catch (Throwable th4) {
            th = th4;
            channel = null;
        }
    }

    public final int e() {
        if (this.f16158i == null || this.f16157h == null) {
            return -1;
        }
        synchronized (this.f16160k) {
            try {
                this.f16158i.position(0);
                byte[] bArr = new byte[4];
                s(this.f16158i, bArr);
                int i10 = ByteBuffer.wrap(bArr).getInt();
                this.f16158i.position(4);
                byte b10 = this.f16158i.get();
                if (b10 == 18 || b10 == f(bArr)) {
                    if (i10 >= 0) {
                        if (i10 > Integer.MAX_VALUE) {
                            i10 = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
                        }
                        return i10;
                    }
                }
                return -1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        c();
        return new e();
    }

    public final int g() {
        if (this.f16158i == null) {
            return -1;
        }
        synchronized (this.f16160k) {
            try {
                this.f16158i.position(5);
                byte[] bArr = new byte[4];
                s(this.f16158i, bArr);
                int i10 = ByteBuffer.wrap(bArr).getInt();
                this.f16158i.position(9);
                byte b10 = this.f16158i.get();
                if (b10 == 18 || b10 == f(bArr)) {
                    if (i10 >= 0) {
                        return i10;
                    }
                }
                return -1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.SharedPreferences
    public final Map<String, ?> getAll() {
        HashMap map;
        c();
        synchronized (this.f16150a) {
            map = new HashMap(this.f16150a);
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z10) {
        c();
        synchronized (this.f16150a) {
            try {
                Boolean bool = (Boolean) this.f16150a.get(str);
                if (bool != null) {
                    z10 = bool.booleanValue();
                }
            } catch (ClassCastException unused) {
                return z10;
            }
        }
        return z10;
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f10) {
        c();
        synchronized (this.f16150a) {
            try {
                Float f11 = (Float) this.f16150a.get(str);
                if (f11 != null) {
                    f10 = f11.floatValue();
                }
            } catch (ClassCastException unused) {
                return f10;
            }
        }
        return f10;
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i10) {
        c();
        synchronized (this.f16150a) {
            try {
                Integer num = (Integer) this.f16150a.get(str);
                if (num != null) {
                    i10 = num.intValue();
                }
            } catch (ClassCastException unused) {
                return i10;
            }
        }
        return i10;
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j10) {
        c();
        synchronized (this.f16150a) {
            try {
                Long l10 = (Long) this.f16150a.get(str);
                if (l10 != null) {
                    j10 = l10.longValue();
                }
            } catch (ClassCastException unused) {
                return j10;
            }
        }
        return j10;
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        c();
        synchronized (this.f16150a) {
            try {
                try {
                    String str3 = (String) this.f16150a.get(str);
                    if (str3 != null) {
                        str2 = str3;
                    }
                } catch (ClassCastException unused) {
                    return str2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str2;
    }

    @Override // android.content.SharedPreferences
    public final Set<String> getStringSet(String str, Set<String> set) {
        throw new RuntimeException("putStringSet is not supported!");
    }

    public final void j(boolean z10) {
        byte[] bArr = null;
        FileLock fileLockL = z10 ? null : l(true);
        if (fileLockL == null && !z10) {
            if (z10) {
                return;
            }
            k();
            return;
        }
        boolean zQ = false;
        try {
            r();
            MappedByteBuffer mappedByteBuffer = this.f16158i;
            try {
                if (mappedByteBuffer == null || mappedByteBuffer.capacity() == 0) {
                    try {
                        zQ = q(null, true);
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    if (!zQ || this.f16156g < 0) {
                        k();
                    }
                    if (fileLockL == null) {
                    } else {
                        fileLockL.release();
                    }
                } else {
                    long jE = e();
                    if (jE <= 10) {
                        try {
                            zQ = q(null, true);
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                        if (!zQ || this.f16156g < 0) {
                            k();
                        }
                        if (fileLockL == null) {
                        } else {
                            fileLockL.release();
                        }
                    } else {
                        int iG = g();
                        this.f16156g = iG;
                        if (iG > 0) {
                            synchronized (this.f16160k) {
                                try {
                                    this.f16158i.position(10);
                                    bArr = new byte[((int) jE) - 10];
                                    s(this.f16158i, bArr);
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                        try {
                            zQ = q(bArr, true);
                        } catch (Exception e12) {
                            e12.printStackTrace();
                        }
                        if (!zQ || (bArr == null && this.f16156g < 0)) {
                            k();
                        }
                        if (fileLockL == null) {
                        } else {
                            fileLockL.release();
                        }
                    }
                }
            } catch (Exception e13) {
                e13.printStackTrace();
            }
        } catch (Throwable th3) {
            try {
                zQ = q(bArr, true);
            } catch (Exception e14) {
                e14.printStackTrace();
            }
            if (!zQ || (bArr == null && this.f16156g < 0)) {
                k();
            }
            if (fileLockL == null) {
                throw th3;
            }
            try {
                fileLockL.release();
                throw th3;
            } catch (Exception e15) {
                e15.printStackTrace();
                throw th3;
            }
        }
    }

    public final void k() {
        byte[] bArr;
        RandomAccessFile randomAccessFile = null;
        byte[] bArr2 = null;
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(this.f16155f, "r");
                try {
                    byte[] bArr3 = new byte[4];
                    randomAccessFile2.read(bArr3, 0, 4);
                    int length = ByteBuffer.wrap(bArr3).getInt();
                    if (length <= 10) {
                        t(randomAccessFile2);
                        q(null, false);
                        return;
                    }
                    if (length > Integer.MAX_VALUE) {
                        length = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
                    }
                    if (length > randomAccessFile2.length()) {
                        length = (int) randomAccessFile2.length();
                    }
                    bArr2 = new byte[length - 10];
                    randomAccessFile2.seek(10L);
                    randomAccessFile2.read(bArr2);
                    t(randomAccessFile2);
                    q(bArr2, false);
                } catch (Throwable th2) {
                    th = th2;
                    bArr = bArr2;
                    randomAccessFile = randomAccessFile2;
                    try {
                        th.printStackTrace();
                        t(randomAccessFile);
                        q(bArr, false);
                    } catch (Throwable th3) {
                        t(randomAccessFile);
                        try {
                            q(bArr, false);
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                bArr = null;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public final FileLock l(boolean z10) throws IOException {
        FileChannel fileChannel = this.f16157h;
        FileLock fileLockTryLock = null;
        if (fileChannel == null) {
            return null;
        }
        if (z10) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            while (fileLockTryLock == null) {
                try {
                    fileLockTryLock = this.f16157h.tryLock();
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                if (fileLockTryLock == null) {
                    try {
                        Thread.sleep(100L);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
                if (SystemClock.uptimeMillis() - jUptimeMillis > WorkRequest.MIN_BACKOFF_MILLIS) {
                    break;
                }
            }
        } else {
            try {
                return fileChannel.tryLock();
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        return fileLockTryLock;
    }

    public final boolean m(SharedPreferences.Editor editor, LinkedHashMap linkedHashMap, boolean z10) {
        if (editor == null) {
            return false;
        }
        e eVar = (e) editor;
        boolean zA = eVar.a();
        if (zA) {
            linkedHashMap.clear();
            this.f16163n.clear();
        }
        HashMap<String, Object> mapB = eVar.b();
        if (mapB.size() == 0) {
            return zA;
        }
        synchronized (editor) {
            try {
                for (Map.Entry<String, Object> entry : mapB.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value == null) {
                        linkedHashMap.remove(key);
                    } else {
                        if (linkedHashMap.containsKey(key)) {
                            linkedHashMap.remove(key);
                        }
                        linkedHashMap.put(key, value);
                    }
                    if (!z10) {
                        o(key);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    public final void n() {
        synchronized (this.f16150a) {
            try {
                if (this.f16163n.size() > 0) {
                    Iterator<SharedPreferences.Editor> it = this.f16163n.iterator();
                    while (it.hasNext()) {
                        m(it.next(), this.f16150a, true);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void o(String str) {
        ArrayList<SharedPreferences.OnSharedPreferenceChangeListener> arrayList = this.f16151b;
        if (arrayList.size() > 0) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = arrayList.get(i10);
                if (onSharedPreferenceChangeListener != null) {
                    onSharedPreferenceChangeListener.onSharedPreferenceChanged(this, str);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ff  */
    public final byte[] p() {
        byte[][] bArr;
        ArrayList arrayList;
        byte[] bArrArray;
        int i10;
        synchronized (this.f16150a) {
            bArr = new byte[this.f16150a.size() * 5][];
            arrayList = new ArrayList(this.f16150a.entrySet());
            this.f16163n.clear();
        }
        int i11 = 0;
        int i12 = 0;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Map.Entry entry = (Map.Entry) arrayList.get(size);
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (str != null && str.trim().length() > 0 && value != null) {
                byte[] bytes = str.getBytes();
                byte[] bArrA = d.a(bytes.length);
                bArr[i12] = bArrA;
                bArr[i12 + 1] = bytes;
                int length = bArrA.length + bytes.length + i11;
                try {
                    if (value instanceof String) {
                        bArrArray = ((String) value).getBytes();
                    } else if (value instanceof Boolean) {
                        bArrArray = new byte[]{((Boolean) value).booleanValue() ? (byte) 1 : (byte) 0};
                    } else if (value instanceof Float) {
                        bArrArray = ByteBuffer.allocate(4).putFloat(((Float) value).floatValue()).array();
                    } else {
                        if (value instanceof Integer) {
                            bArrArray = d.a(((Integer) value).intValue());
                        } else if (value instanceof Long) {
                            try {
                                bArrArray = ByteBuffer.allocate(8).putLong(((Long) value).longValue()).array();
                            } catch (Throwable th2) {
                                th = th2;
                                th.printStackTrace();
                                bArrArray = null;
                            }
                        } else {
                            bArrArray = null;
                        }
                        byte[] bArrA2 = d.a(bArrArray.length);
                        bArr[i12 + 2] = bArrA2;
                        bArr[i12 + 3] = bArrArray;
                        int length2 = bArrA2.length + bArrArray.length + length;
                        if (value instanceof String) {
                            i10 = 5;
                        } else if (value instanceof Boolean) {
                            i10 = 4;
                        } else if (value instanceof Float) {
                            i10 = 2;
                        } else if (value instanceof Integer) {
                            i10 = 1;
                        } else if (value instanceof Long) {
                            i10 = 3;
                        } else {
                            i10 = 0;
                        }
                        bArr[i12 + 4] = new byte[]{(byte) i10};
                        i11 = length2 + 1;
                        i12 += 5;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                byte[] bArrA3 = d.a(bArrArray.length);
                bArr[i12 + 2] = bArrA3;
                bArr[i12 + 3] = bArrArray;
                int length3 = bArrA3.length + bArrArray.length + length;
                if (value instanceof String) {
                    i10 = 5;
                } else if (value instanceof Boolean) {
                    i10 = 4;
                } else if (value instanceof Float) {
                    i10 = 2;
                } else if (value instanceof Integer) {
                    i10 = 1;
                } else if (value instanceof Long) {
                    i10 = 3;
                } else {
                    i10 = 0;
                }
                bArr[i12 + 4] = new byte[]{(byte) i10};
                i11 = length3 + 1;
                i12 += 5;
            }
        }
        Pair pair = new Pair(Integer.valueOf(i11), bArr);
        int iIntValue = ((Integer) pair.first).intValue() + 10 + ((byte[][]) pair.second).length;
        if (iIntValue > Integer.MAX_VALUE) {
            iIntValue = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        }
        byte[] bArr2 = new byte[iIntValue];
        byte[] bArrA4 = d.a(iIntValue);
        System.arraycopy(bArrA4, 0, bArr2, 0, bArrA4.length);
        int length4 = bArrA4.length;
        bArr2[length4] = f(bArrA4);
        int i13 = length4 + 1;
        int i14 = (this.f16156g + 1) % ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.f16156g = i14;
        byte[] bArrA5 = d.a(i14);
        System.arraycopy(bArrA5, 0, bArr2, i13, bArrA5.length);
        int length5 = i13 + bArrA5.length;
        bArr2[length5] = f(bArrA5);
        int i15 = length5 + 1;
        for (byte[] bArr3 : (byte[][]) pair.second) {
            if (bArr3 != null) {
                if (bArr3.length + i15 + 1 > Integer.MAX_VALUE) {
                    File file = this.f16154e;
                    if (file == null) {
                        break;
                    }
                    file.getAbsolutePath();
                    break;
                }
                System.arraycopy(bArr3, 0, bArr2, i15, bArr3.length);
                int length6 = i15 + bArr3.length;
                bArr2[length6] = f(bArr3);
                i15 = length6 + 1;
            }
        }
        return bArr2;
    }

    public final boolean q(byte[] bArr, boolean z10) {
        LinkedHashMap linkedHashMap;
        boolean z11 = false;
        synchronized (this.f16150a) {
            if (z10) {
                try {
                    linkedHashMap = new LinkedHashMap(this.f16150a);
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                linkedHashMap = null;
            }
            if (z10 && this.f16156g > 0) {
                this.f16150a.clear();
            }
            if (bArr != null && bArr.length != 0) {
                int i10 = 0;
                boolean z12 = true;
                while (true) {
                    if (i10 >= bArr.length) {
                        z11 = z12;
                        break;
                    }
                    try {
                        Pair pairI = i(i10, bArr);
                        Pair pairI2 = i(((Integer) pairI.second).intValue(), bArr);
                        int iIntValue = ((Integer) pairI2.second).intValue();
                        byte b10 = bArr[iIntValue];
                        byte b11 = bArr[iIntValue + 1];
                        i10 = iIntValue + 2;
                        if (b11 != 18 && b11 != f(new byte[]{b10})) {
                            break;
                        }
                        if (b10 == 4 || b10 == 2 || b10 == 1 || b10 == 3 || b10 == 5) {
                            Object objH = h(b10, (byte[]) pairI2.first);
                            Object obj = pairI.first;
                            if (obj != null && ((byte[]) obj).length > 0 && objH != null) {
                                String str = new String((byte[]) obj);
                                if (z10 || !this.f16150a.containsKey(str)) {
                                    this.f16150a.put(str, objH);
                                }
                            }
                        } else {
                            z12 = false;
                        }
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                }
                if (!z11 && z10) {
                    this.f16150a.putAll(linkedHashMap);
                }
                return z11;
            }
            return true;
        }
    }

    public final void r() {
        if (this.f16158i == null) {
            return;
        }
        synchronized (this.f16160k) {
            try {
                int iE = e();
                if (iE > this.f16158i.capacity()) {
                    b(iE + 1024);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        if (onSharedPreferenceChangeListener != null) {
            synchronized (this.f16151b) {
                this.f16151b.add(onSharedPreferenceChangeListener);
                if (this.f16152c == null) {
                    try {
                        File file = new File(this.f16155f);
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    this.f16152c = new f(this.f16155f);
                }
            }
            synchronized (f16147r) {
                this.f16152c.startWatching();
            }
        }
    }

    public final void u(boolean z10) {
        synchronized (this.f16161l) {
            FileLock fileLockL = l(false);
            if (fileLockL != null) {
                try {
                    int iG = g();
                    if (iG > 0 && iG != this.f16156g) {
                        j(true);
                        n();
                        o(null);
                    }
                    synchronized (this.f16150a) {
                        if (this.f16163n.size() <= 0) {
                            try {
                                fileLockL.release();
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                        } else {
                            v(p(), z10);
                            d();
                            try {
                                fileLockL.release();
                            } catch (IOException e11) {
                                e = e11;
                                e.printStackTrace();
                            }
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        th2.printStackTrace();
                        try {
                            fileLockL.release();
                        } catch (IOException e12) {
                            e = e12;
                            e.printStackTrace();
                        }
                    } catch (Throwable th3) {
                        try {
                            fileLockL.release();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                        throw th3;
                    }
                }
            } else {
                int i10 = this.f16162m;
                this.f16162m = i10 + 1;
                if (i10 < 6) {
                    this.f16159j.postDelayed(new RunnableC0198b(z10), 2000L);
                }
            }
        }
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        if (onSharedPreferenceChangeListener != null) {
            synchronized (this.f16151b) {
                try {
                    this.f16151b.remove(onSharedPreferenceChangeListener);
                    if (this.f16152c != null && this.f16151b.size() <= 0) {
                        this.f16152c.stopWatching();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void v(byte[] bArr, boolean z10) {
        synchronized (this.f16160k) {
            try {
                this.f16158i.position(0);
                MappedByteBuffer mappedByteBufferB = this.f16158i;
                if (mappedByteBufferB != null && bArr.length != 0) {
                    if (mappedByteBufferB.position() + bArr.length >= mappedByteBufferB.capacity()) {
                        mappedByteBufferB = b(mappedByteBufferB.position() + bArr.length + 1024);
                    }
                    mappedByteBufferB.put(bArr);
                }
                if (z10) {
                    this.f16158i.force();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void w() {
        if (SystemClock.uptimeMillis() - this.f16164o > 60) {
            this.f16164o = SystemClock.uptimeMillis();
            Handler handler = this.f16159j;
            a aVar = this.f16165p;
            handler.removeCallbacks(aVar);
            handler.post(aVar);
        }
    }
}
