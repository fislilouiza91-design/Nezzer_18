package th;

import android.content.SharedPreferences;
import android.os.FileObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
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
    public static final Object f69248r = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final HandlerThread[] f69249s = new HandlerThread[3];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final ExecutorService f69250t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f69253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f69254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f69255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f69256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f69257g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final FileChannel f69258h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MappedByteBuffer f69259i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f69260j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f69263m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f69265o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap<String, Object> f69251a = new LinkedHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<SharedPreferences.OnSharedPreferenceChangeListener> f69252b = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f69261k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f69262l = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Vector<SharedPreferences.Editor> f69264n = new Vector<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final a f69266p = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final c f69267q = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = b.this;
            int iG = bVar.g();
            if (iG <= 0 || iG == bVar.f69257g) {
                return;
            }
            bVar.u(false);
        }
    }

    /* JADX INFO: renamed from: th.b$b, reason: collision with other inner class name */
    public class RunnableC0959b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f69269a;

        public RunnableC0959b(boolean z12) {
            this.f69269a = z12;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b.this.u(this.f69269a);
        }
    }

    public class c extends g {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b.this.u(this.f69276a.booleanValue());
        }
    }

    public static class d {
        public static byte[] a(int i12) {
            return ByteBuffer.allocate(4).putInt(i12).array();
        }
    }

    public final class e implements SharedPreferences.Editor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap<String, Object> f69272a = new HashMap<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f69273b;

        public e() {
        }

        public final boolean a() {
            boolean z12;
            synchronized (this) {
                z12 = this.f69273b;
                this.f69273b = false;
            }
            return z12;
        }

        @Override // android.content.SharedPreferences.Editor
        public final void apply() {
            b.a(b.this, this, false, true);
        }

        public final HashMap<String, Object> b() {
            HashMap<String, Object> map;
            synchronized (this) {
                map = this.f69272a;
            }
            return map;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor clear() {
            synchronized (this) {
                this.f69273b = true;
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final boolean commit() {
            b.a(b.this, this, true, false);
            return true;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putBoolean(String str, boolean z12) {
            synchronized (this) {
                this.f69272a.put(str, Boolean.valueOf(z12));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putFloat(String str, float f12) {
            synchronized (this) {
                this.f69272a.put(str, Float.valueOf(f12));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putInt(String str, int i12) {
            synchronized (this) {
                this.f69272a.put(str, Integer.valueOf(i12));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putLong(String str, long j12) {
            synchronized (this) {
                this.f69272a.put(str, Long.valueOf(j12));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putString(String str, String str2) {
            synchronized (this) {
                this.f69272a.put(str, str2);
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
                this.f69272a.put(str, null);
            }
            return this;
        }
    }

    public final class f extends FileObserver {
        public f(String str) {
            super(str, 2);
        }

        @Override // android.os.FileObserver
        public final void onEvent(int i12, String str) {
            b bVar = b.this;
            if (bVar.f69252b.size() > 0) {
                bVar.w();
            } else {
                stopWatching();
            }
        }
    }

    public static abstract class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Boolean f69276a;
    }

    static {
        for (int i12 = 0; i12 < 3; i12++) {
            HandlerThread[] handlerThreadArr = f69249s;
            HandlerThread handlerThread = new HandlerThread(androidx.appcompat.view.menu.c.a(i12, "newsp"));
            handlerThreadArr[i12] = handlerThread;
            handlerThread.start();
        }
        f69250t = Executors.newCachedThreadPool();
    }

    public b(File file) {
        boolean zExists = true;
        this.f69254d = true;
        int iNextInt = new Random().nextInt();
        this.f69260j = new Handler(f69249s[(iNextInt < 0 ? -iNextInt : iNextInt) % 3].getLooper());
        this.f69255e = file;
        String str = file.getAbsolutePath() + ".bak";
        this.f69256f = str;
        if (this.f69259i == null) {
            try {
                if (!file.exists()) {
                    file.getParentFile().mkdirs();
                    file.createNewFile();
                    zExists = new File(str).exists();
                } else if (file.length() == 0) {
                    zExists = false;
                }
                this.f69258h = new RandomAccessFile(file, "rw").getChannel();
                b(10);
                if (!zExists && this.f69259i != null) {
                    byte[] bArr = new byte[10];
                    byte[] bArrA = d.a(0);
                    System.arraycopy(bArrA, 0, bArr, 0, 4);
                    bArr[4] = f(bArrA);
                    byte[] bArrA2 = d.a(0);
                    System.arraycopy(bArrA2, 0, bArr, 5, 4);
                    bArr[9] = f(bArrA2);
                    this.f69259i.position(0);
                    this.f69259i.put(bArr);
                }
            } catch (Exception e12) {
                e12.printStackTrace();
                zExists = false;
            }
        }
        if (zExists) {
            synchronized (this) {
                this.f69254d = false;
            }
            f69250t.execute(new com.alibaba.felin.core.splash.c(this, 1));
        }
        this.f69260j.post(new th.a(this));
    }

    public static void a(b bVar, e eVar, boolean z12, boolean z13) {
        synchronized (bVar.f69251a) {
            try {
                bVar.f69263m = 0;
                if (bVar.m(eVar, bVar.f69251a, false)) {
                    bVar.f69264n.add(eVar);
                } else if (bVar.f69264n.size() == 0) {
                    return;
                }
                if (z12) {
                    bVar.u(false);
                    return;
                }
                long j12 = z13 ? 1000L : 0L;
                c cVar = bVar.f69267q;
                cVar.f69276a = Boolean.FALSE;
                Message messageObtain = Message.obtain(bVar.f69260j, cVar);
                messageObtain.what = 21310;
                bVar.f69260j.sendMessageDelayed(messageObtain, j12);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static byte f(byte[] bArr) {
        byte b12 = 0;
        for (byte b13 : bArr) {
            b12 = (byte) (b12 ^ b13);
        }
        return b12;
    }

    public static Object h(int i12, byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        try {
            if (i12 == 5) {
                return new String(bArr);
            }
            boolean z12 = true;
            if (i12 == 4) {
                if (bArr[0] != 1) {
                    z12 = false;
                }
                return Boolean.valueOf(z12);
            }
            if (i12 == 2) {
                return Float.valueOf(ByteBuffer.wrap(bArr).getFloat());
            }
            if (i12 == 1) {
                return Integer.valueOf(ByteBuffer.wrap(bArr).getInt());
            }
            if (i12 == 3) {
                return Long.valueOf(ByteBuffer.wrap(bArr).getLong());
            }
            return null;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    public static Pair i(int i12, byte[] bArr) throws Exception {
        int i13;
        byte[] bArr2;
        int i14;
        byte[] bArr3 = new byte[4];
        System.arraycopy(bArr, i12, bArr3, 0, 4);
        byte b12 = bArr[i12 + 4];
        if (b12 != 18 && b12 != f(bArr3)) {
            throw new Exception("length string's finish mark missing");
        }
        int i15 = i12 + 5;
        int i16 = ByteBuffer.wrap(bArr3).getInt();
        if (i16 < 0 || (i13 = i15 + i16) >= bArr.length || i16 > Integer.MAX_VALUE) {
            throw new Exception("length string is invalid");
        }
        if (i16 == 0) {
            i14 = i12 + 6;
            bArr2 = null;
        } else {
            byte[] bArr4 = new byte[i16];
            System.arraycopy(bArr, i15, bArr4, 0, i16);
            byte b13 = bArr[i13];
            if (b13 != 18 && b13 != f(bArr4)) {
                throw new Exception("Stored bytes' finish mark missing");
            }
            bArr2 = bArr4;
            i14 = i13 + 1;
        }
        return new Pair(bArr2, Integer.valueOf(i14));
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
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        }
    }

    public final MappedByteBuffer b(int i12) {
        MappedByteBuffer mappedByteBuffer = this.f69259i;
        int iPosition = mappedByteBuffer != null ? mappedByteBuffer.position() : 0;
        try {
            this.f69259i = this.f69258h.map(FileChannel.MapMode.READ_WRITE, 0L, i12);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        MappedByteBuffer mappedByteBuffer2 = this.f69259i;
        if (mappedByteBuffer2 != null) {
            mappedByteBuffer2.position(iPosition);
        }
        return this.f69259i;
    }

    public final void c() {
        if (!this.f69254d) {
            synchronized (this) {
                while (!this.f69254d) {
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
        synchronized (this.f69251a) {
            zContainsKey = this.f69251a.containsKey(str);
        }
        return zContainsKey;
    }

    public final void d() {
        FileChannel channel;
        FileOutputStream fileOutputStream = null;
        try {
            File file = new File(this.f69256f);
            if (!file.exists()) {
                file.createNewFile();
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                channel = fileOutputStream2.getChannel();
                try {
                    this.f69258h.transferTo(0L, this.f69259i.capacity(), channel);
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
        if (this.f69259i == null || this.f69258h == null) {
            return -1;
        }
        synchronized (this.f69261k) {
            try {
                this.f69259i.position(0);
                byte[] bArr = new byte[4];
                s(this.f69259i, bArr);
                int i12 = ByteBuffer.wrap(bArr).getInt();
                this.f69259i.position(4);
                byte b12 = this.f69259i.get();
                if (b12 == 18 || b12 == f(bArr)) {
                    if (i12 >= 0) {
                        if (i12 > Integer.MAX_VALUE) {
                            i12 = Integer.MAX_VALUE;
                        }
                        return i12;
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
        if (this.f69259i == null) {
            return -1;
        }
        synchronized (this.f69261k) {
            try {
                this.f69259i.position(5);
                byte[] bArr = new byte[4];
                s(this.f69259i, bArr);
                int i12 = ByteBuffer.wrap(bArr).getInt();
                this.f69259i.position(9);
                byte b12 = this.f69259i.get();
                if (b12 == 18 || b12 == f(bArr)) {
                    if (i12 >= 0) {
                        return i12;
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
        synchronized (this.f69251a) {
            map = new HashMap(this.f69251a);
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z12) {
        c();
        synchronized (this.f69251a) {
            try {
                Boolean bool = (Boolean) this.f69251a.get(str);
                if (bool != null) {
                    z12 = bool.booleanValue();
                }
            } catch (ClassCastException unused) {
                return z12;
            }
        }
        return z12;
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f12) {
        c();
        synchronized (this.f69251a) {
            try {
                Float f13 = (Float) this.f69251a.get(str);
                if (f13 != null) {
                    f12 = f13.floatValue();
                }
            } catch (ClassCastException unused) {
                return f12;
            }
        }
        return f12;
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i12) {
        c();
        synchronized (this.f69251a) {
            try {
                Integer num = (Integer) this.f69251a.get(str);
                if (num != null) {
                    i12 = num.intValue();
                }
            } catch (ClassCastException unused) {
                return i12;
            }
        }
        return i12;
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j12) {
        c();
        synchronized (this.f69251a) {
            try {
                Long l12 = (Long) this.f69251a.get(str);
                if (l12 != null) {
                    j12 = l12.longValue();
                }
            } catch (ClassCastException unused) {
                return j12;
            }
        }
        return j12;
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        c();
        synchronized (this.f69251a) {
            try {
                try {
                    String str3 = (String) this.f69251a.get(str);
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

    public final void j(boolean z12) {
        byte[] bArr = null;
        FileLock fileLockL = z12 ? null : l(true);
        if (fileLockL == null && !z12) {
            if (z12) {
                return;
            }
            k();
            return;
        }
        boolean zQ = false;
        try {
            r();
            MappedByteBuffer mappedByteBuffer = this.f69259i;
            try {
                if (mappedByteBuffer == null || mappedByteBuffer.capacity() == 0) {
                    try {
                        zQ = q(null, true);
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                    if (!zQ || this.f69257g < 0) {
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
                        } catch (Exception e13) {
                            e13.printStackTrace();
                        }
                        if (!zQ || this.f69257g < 0) {
                            k();
                        }
                        if (fileLockL == null) {
                        } else {
                            fileLockL.release();
                        }
                    } else {
                        int iG = g();
                        this.f69257g = iG;
                        if (iG > 0) {
                            synchronized (this.f69261k) {
                                try {
                                    this.f69259i.position(10);
                                    bArr = new byte[((int) jE) - 10];
                                    s(this.f69259i, bArr);
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                        try {
                            zQ = q(bArr, true);
                        } catch (Exception e14) {
                            e14.printStackTrace();
                        }
                        if (!zQ || (bArr == null && this.f69257g < 0)) {
                            k();
                        }
                        if (fileLockL == null) {
                        } else {
                            fileLockL.release();
                        }
                    }
                }
            } catch (Exception e15) {
                e15.printStackTrace();
            }
        } catch (Throwable th3) {
            try {
                zQ = q(bArr, true);
            } catch (Exception e16) {
                e16.printStackTrace();
            }
            if (!zQ || (bArr == null && this.f69257g < 0)) {
                k();
            }
            if (fileLockL == null) {
                throw th3;
            }
            try {
                fileLockL.release();
                throw th3;
            } catch (Exception e17) {
                e17.printStackTrace();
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
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(this.f69256f, "r");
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
                        length = Integer.MAX_VALUE;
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
                        } catch (Exception e12) {
                            e12.printStackTrace();
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                bArr = null;
            }
        } catch (Exception e13) {
            e13.printStackTrace();
        }
    }

    public final FileLock l(boolean z12) throws IOException {
        FileChannel fileChannel = this.f69258h;
        FileLock fileLockTryLock = null;
        if (fileChannel == null) {
            return null;
        }
        if (z12) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            while (fileLockTryLock == null) {
                try {
                    fileLockTryLock = this.f69258h.tryLock();
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
                if (fileLockTryLock == null) {
                    try {
                        Thread.sleep(100L);
                    } catch (Exception e13) {
                        e13.printStackTrace();
                    }
                }
                if (SystemClock.uptimeMillis() - jUptimeMillis > 10000) {
                    break;
                }
            }
        } else {
            try {
                return fileChannel.tryLock();
            } catch (Exception e14) {
                e14.printStackTrace();
            }
        }
        return fileLockTryLock;
    }

    public final boolean m(SharedPreferences.Editor editor, LinkedHashMap linkedHashMap, boolean z12) {
        if (editor == null) {
            return false;
        }
        e eVar = (e) editor;
        boolean zA = eVar.a();
        if (zA) {
            linkedHashMap.clear();
            this.f69264n.clear();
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
                    if (!z12) {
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
        synchronized (this.f69251a) {
            try {
                if (this.f69264n.size() > 0) {
                    Iterator<SharedPreferences.Editor> it = this.f69264n.iterator();
                    while (it.hasNext()) {
                        m(it.next(), this.f69251a, true);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void o(String str) {
        ArrayList<SharedPreferences.OnSharedPreferenceChangeListener> arrayList = this.f69252b;
        if (arrayList.size() > 0) {
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = arrayList.get(i12);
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
        int i12;
        synchronized (this.f69251a) {
            bArr = new byte[this.f69251a.size() * 5][];
            arrayList = new ArrayList(this.f69251a.entrySet());
            this.f69264n.clear();
        }
        int i13 = 0;
        int i14 = 0;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Map.Entry entry = (Map.Entry) arrayList.get(size);
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (str != null && str.trim().length() > 0 && value != null) {
                byte[] bytes = str.getBytes();
                byte[] bArrA = d.a(bytes.length);
                bArr[i14] = bArrA;
                bArr[i14 + 1] = bytes;
                int length = bArrA.length + bytes.length + i13;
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
                        bArr[i14 + 2] = bArrA2;
                        bArr[i14 + 3] = bArrArray;
                        int length2 = bArrA2.length + bArrArray.length + length;
                        if (value instanceof String) {
                            i12 = 5;
                        } else if (value instanceof Boolean) {
                            i12 = 4;
                        } else if (value instanceof Float) {
                            i12 = 2;
                        } else if (value instanceof Integer) {
                            i12 = 1;
                        } else if (value instanceof Long) {
                            i12 = 3;
                        } else {
                            i12 = 0;
                        }
                        bArr[i14 + 4] = new byte[]{(byte) i12};
                        i13 = length2 + 1;
                        i14 += 5;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                byte[] bArrA3 = d.a(bArrArray.length);
                bArr[i14 + 2] = bArrA3;
                bArr[i14 + 3] = bArrArray;
                int length3 = bArrA3.length + bArrArray.length + length;
                if (value instanceof String) {
                    i12 = 5;
                } else if (value instanceof Boolean) {
                    i12 = 4;
                } else if (value instanceof Float) {
                    i12 = 2;
                } else if (value instanceof Integer) {
                    i12 = 1;
                } else if (value instanceof Long) {
                    i12 = 3;
                } else {
                    i12 = 0;
                }
                bArr[i14 + 4] = new byte[]{(byte) i12};
                i13 = length3 + 1;
                i14 += 5;
            }
        }
        Pair pair = new Pair(Integer.valueOf(i13), bArr);
        int iIntValue = ((Integer) pair.first).intValue() + 10 + ((byte[][]) pair.second).length;
        if (iIntValue > Integer.MAX_VALUE) {
            iIntValue = Integer.MAX_VALUE;
        }
        byte[] bArr2 = new byte[iIntValue];
        byte[] bArrA4 = d.a(iIntValue);
        System.arraycopy(bArrA4, 0, bArr2, 0, bArrA4.length);
        int length4 = bArrA4.length;
        bArr2[length4] = f(bArrA4);
        int i15 = length4 + 1;
        int i16 = (this.f69257g + 1) % Integer.MAX_VALUE;
        this.f69257g = i16;
        byte[] bArrA5 = d.a(i16);
        System.arraycopy(bArrA5, 0, bArr2, i15, bArrA5.length);
        int length5 = i15 + bArrA5.length;
        bArr2[length5] = f(bArrA5);
        int i17 = length5 + 1;
        for (byte[] bArr3 : (byte[][]) pair.second) {
            if (bArr3 != null) {
                if (bArr3.length + i17 + 1 > Integer.MAX_VALUE) {
                    File file = this.f69255e;
                    if (file == null) {
                        break;
                    }
                    file.getAbsolutePath();
                    break;
                }
                System.arraycopy(bArr3, 0, bArr2, i17, bArr3.length);
                int length6 = i17 + bArr3.length;
                bArr2[length6] = f(bArr3);
                i17 = length6 + 1;
            }
        }
        return bArr2;
    }

    public final boolean q(byte[] bArr, boolean z12) {
        LinkedHashMap linkedHashMap;
        boolean z13 = false;
        synchronized (this.f69251a) {
            if (z12) {
                try {
                    linkedHashMap = new LinkedHashMap(this.f69251a);
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                linkedHashMap = null;
            }
            if (z12 && this.f69257g > 0) {
                this.f69251a.clear();
            }
            if (bArr != null && bArr.length != 0) {
                int i12 = 0;
                boolean z14 = true;
                while (true) {
                    if (i12 >= bArr.length) {
                        z13 = z14;
                        break;
                    }
                    try {
                        Pair pairI = i(i12, bArr);
                        Pair pairI2 = i(((Integer) pairI.second).intValue(), bArr);
                        int iIntValue = ((Integer) pairI2.second).intValue();
                        byte b12 = bArr[iIntValue];
                        byte b13 = bArr[iIntValue + 1];
                        i12 = iIntValue + 2;
                        if (b13 != 18 && b13 != f(new byte[]{b12})) {
                            break;
                        }
                        if (b12 == 4 || b12 == 2 || b12 == 1 || b12 == 3 || b12 == 5) {
                            Object objH = h(b12, (byte[]) pairI2.first);
                            Object obj = pairI.first;
                            if (obj != null && ((byte[]) obj).length > 0 && objH != null) {
                                String str = new String((byte[]) obj);
                                if (z12 || !this.f69251a.containsKey(str)) {
                                    this.f69251a.put(str, objH);
                                }
                            }
                        } else {
                            z14 = false;
                        }
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                }
                if (!z13 && z12) {
                    this.f69251a.putAll(linkedHashMap);
                }
                return z13;
            }
            return true;
        }
    }

    public final void r() {
        if (this.f69259i == null) {
            return;
        }
        synchronized (this.f69261k) {
            try {
                int iE = e();
                if (iE > this.f69259i.capacity()) {
                    b(iE + 1024);
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        if (onSharedPreferenceChangeListener != null) {
            synchronized (this.f69252b) {
                this.f69252b.add(onSharedPreferenceChangeListener);
                if (this.f69253c == null) {
                    try {
                        File file = new File(this.f69256f);
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                    this.f69253c = new f(this.f69256f);
                }
            }
            synchronized (f69248r) {
                this.f69253c.startWatching();
            }
        }
    }

    public final void u(boolean z12) {
        synchronized (this.f69262l) {
            FileLock fileLockL = l(false);
            if (fileLockL != null) {
                try {
                    int iG = g();
                    if (iG > 0 && iG != this.f69257g) {
                        j(true);
                        n();
                        o(null);
                    }
                    synchronized (this.f69251a) {
                        if (this.f69264n.size() <= 0) {
                            try {
                                fileLockL.release();
                            } catch (IOException e12) {
                                e12.printStackTrace();
                            }
                        } else {
                            v(p(), z12);
                            d();
                            try {
                                fileLockL.release();
                            } catch (IOException e13) {
                                e = e13;
                                e.printStackTrace();
                            }
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        th2.printStackTrace();
                        try {
                            fileLockL.release();
                        } catch (IOException e14) {
                            e = e14;
                            e.printStackTrace();
                        }
                    } catch (Throwable th3) {
                        try {
                            fileLockL.release();
                        } catch (IOException e15) {
                            e15.printStackTrace();
                        }
                        throw th3;
                    }
                }
            } else {
                int i12 = this.f69263m;
                this.f69263m = i12 + 1;
                if (i12 < 6) {
                    this.f69260j.postDelayed(new RunnableC0959b(z12), 2000L);
                }
            }
        }
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        if (onSharedPreferenceChangeListener != null) {
            synchronized (this.f69252b) {
                try {
                    this.f69252b.remove(onSharedPreferenceChangeListener);
                    if (this.f69253c != null && this.f69252b.size() <= 0) {
                        this.f69253c.stopWatching();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void v(byte[] bArr, boolean z12) {
        synchronized (this.f69261k) {
            try {
                this.f69259i.position(0);
                MappedByteBuffer mappedByteBufferB = this.f69259i;
                if (mappedByteBufferB != null && bArr.length != 0) {
                    if (mappedByteBufferB.position() + bArr.length >= mappedByteBufferB.capacity()) {
                        mappedByteBufferB = b(mappedByteBufferB.position() + bArr.length + 1024);
                    }
                    mappedByteBufferB.put(bArr);
                }
                if (z12) {
                    this.f69259i.force();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void w() {
        if (SystemClock.uptimeMillis() - this.f69265o > 60) {
            this.f69265o = SystemClock.uptimeMillis();
            Handler handler = this.f69260j;
            a aVar = this.f69266p;
            handler.removeCallbacks(aVar);
            handler.post(aVar);
        }
    }
}
