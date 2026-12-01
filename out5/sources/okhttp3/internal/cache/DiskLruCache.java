package okhttp3.internal.cache;

import androidx.room.j;
import aq0.a0;
import gz1.b0;
import gz1.d0;
import gz1.e0;
import gz1.s;
import gz1.t;
import gz1.v;
import gz1.x;
import gz1.y;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.Regex;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class DiskLruCache implements Closeable, Flushable {

    @JvmField
    @NotNull
    public static final Regex s = new Regex("[a-z0-9_-]{1,120}");

    @JvmField
    @NotNull
    public static final String t = "CLEAN";

    @JvmField
    @NotNull
    public static final String u = "DIRTY";

    @JvmField
    @NotNull
    public static final String v = "REMOVE";

    @JvmField
    @NotNull
    public static final String w = "READ";
    public final long a;
    public final File b;
    public final File c;
    public final File d;
    public long e;
    public x f;

    @NotNull
    public final LinkedHashMap<String, a> g;
    public int h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public long o;
    public final xy1.d p;
    public final e q;

    @NotNull
    public final File r;

    public final class Editor {

        @Nullable
        public final boolean[] a;
        public boolean b;

        @NotNull
        public final a c;

        public Editor(a aVar) {
            boolean[] zArr;
            this.c = aVar;
            if (aVar.d) {
                zArr = null;
            } else {
                DiskLruCache.this.getClass();
                zArr = new boolean[2];
            }
            this.a = zArr;
        }

        public final void a() throws IOException {
            synchronized (DiskLruCache.this) {
                try {
                    if (this.b) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (i.a(this.c.f, this)) {
                        DiskLruCache.this.h(this, false);
                    }
                    this.b = true;
                    l lVar = l.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void b() throws IOException {
            synchronized (DiskLruCache.this) {
                try {
                    if (this.b) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (i.a(this.c.f, this)) {
                        DiskLruCache.this.h(this, true);
                    }
                    this.b = true;
                    l lVar = l.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void c() throws IOException {
            a aVar = this.c;
            if (i.a(aVar.f, this)) {
                DiskLruCache diskLruCache = DiskLruCache.this;
                if (diskLruCache.j) {
                    diskLruCache.h(this, false);
                } else {
                    aVar.e = true;
                }
            }
        }

        @NotNull
        public final b0 d(final int i) {
            v vVar;
            synchronized (DiskLruCache.this) {
                try {
                    if (this.b) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (!i.a(this.c.f, this)) {
                        return new gz1.f();
                    }
                    if (!this.c.d) {
                        boolean[] zArr = this.a;
                        i.c(zArr);
                        zArr[i] = true;
                    }
                    File file = (File) this.c.c.get(i);
                    try {
                        DiskLruCache.this.getClass();
                        i.f(file, "file");
                        try {
                            Logger logger = t.a;
                            vVar = new v(new FileOutputStream(file, false), new e0());
                        } catch (FileNotFoundException unused) {
                            file.getParentFile().mkdirs();
                            Logger logger2 = t.a;
                            vVar = new v(new FileOutputStream(file, false), new e0());
                        }
                        return new f(vVar, new kv1.l<IOException, l>() { // from class: okhttp3.internal.cache.DiskLruCache$Editor$newSink$$inlined$synchronized$lambda$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kv1.l
                            public /* bridge */ /* synthetic */ l invoke(IOException iOException) {
                                invoke2(iOException);
                                return l.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull IOException it) {
                                i.f(it, "it");
                                synchronized (DiskLruCache.this) {
                                    this.this$0.c();
                                    l lVar = l.a;
                                }
                            }
                        });
                    } catch (FileNotFoundException unused2) {
                        return new gz1.f();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final class a {

        @NotNull
        public final long[] a;

        @NotNull
        public final ArrayList b;

        @NotNull
        public final ArrayList c;
        public boolean d;
        public boolean e;

        @Nullable
        public Editor f;
        public int g;
        public long h;

        @NotNull
        public final String i;
        public final /* synthetic */ DiskLruCache j;

        public a(@NotNull DiskLruCache diskLruCache, String key) {
            i.f(key, "key");
            this.j = diskLruCache;
            this.i = key;
            diskLruCache.getClass();
            this.a = new long[2];
            this.b = new ArrayList();
            this.c = new ArrayList();
            StringBuilder sb = new StringBuilder(key);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < 2; i++) {
                sb.append(i);
                ArrayList arrayList = this.b;
                String string = sb.toString();
                File file = diskLruCache.r;
                arrayList.add(new File(file, string));
                sb.append(".tmp");
                this.c.add(new File(file, sb.toString()));
                sb.setLength(length);
            }
        }

        @Nullable
        public final b a() {
            byte[] bArr = wy1.d.a;
            if (!this.d) {
                return null;
            }
            DiskLruCache diskLruCache = this.j;
            if (!diskLruCache.j && (this.f != null || this.e)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            long[] jArr = (long[]) this.a.clone();
            for (int i = 0; i < 2; i++) {
                try {
                    File file = (File) this.b.get(i);
                    i.f(file, "file");
                    Logger logger = t.a;
                    d0 d0VarF = s.f(new FileInputStream(file));
                    if (!diskLruCache.j) {
                        this.g++;
                        d0VarF = new d(this, d0VarF, d0VarF);
                    }
                    arrayList.add(d0VarF);
                } catch (FileNotFoundException unused) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        wy1.d.c((d0) it.next());
                    }
                    try {
                        diskLruCache.B(this);
                        return null;
                    } catch (IOException unused2) {
                        return null;
                    }
                }
            }
            return new b(this.j, this.i, this.h, arrayList, jArr);
        }
    }

    public final class b implements Closeable {
        public final String a;
        public final long b;
        public final ArrayList c;
        public final /* synthetic */ DiskLruCache d;

        public b(@NotNull DiskLruCache diskLruCache, String key, @NotNull long j, @NotNull ArrayList arrayList, long[] lengths) {
            i.f(key, "key");
            i.f(lengths, "lengths");
            this.d = diskLruCache;
            this.a = key;
            this.b = j;
            this.c = arrayList;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                wy1.d.c((d0) it.next());
            }
        }
    }

    public DiskLruCache(@NotNull File file, long j, @NotNull xy1.e taskRunner) {
        i.f(taskRunner, "taskRunner");
        this.r = file;
        this.a = j;
        this.g = new LinkedHashMap<>(0, 0.75f, true);
        this.p = taskRunner.e();
        this.q = new e(this, a0.b(new StringBuilder(), wy1.d.g, " Cache"));
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
        this.d = new File(file, "journal.bkp");
    }

    public static void E(String str) {
        if (!s.matches(str)) {
            throw new IllegalArgumentException(j.c('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str).toString());
        }
    }

    public final synchronized void A() throws IOException {
        v vVar;
        v vVar2;
        try {
            x xVar = this.f;
            if (xVar != null) {
                xVar.close();
            }
            File file = this.c;
            i.f(file, "file");
            try {
                Logger logger = t.a;
                vVar = new v(new FileOutputStream(file, false), new e0());
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                Logger logger2 = t.a;
                vVar = new v(new FileOutputStream(file, false), new e0());
            }
            x xVarA = s.a(vVar);
            try {
                xVarA.u("libcore.io.DiskLruCache");
                xVarA.Q(10);
                xVarA.u("1");
                xVarA.Q(10);
                xVarA.J(201105);
                xVarA.Q(10);
                xVarA.J(2);
                xVarA.Q(10);
                xVarA.Q(10);
                for (a aVar : this.g.values()) {
                    if (aVar.f != null) {
                        xVarA.u(u);
                        xVarA.Q(32);
                        xVarA.u(aVar.i);
                        xVarA.Q(10);
                    } else {
                        xVarA.u(t);
                        xVarA.Q(32);
                        xVarA.u(aVar.i);
                        for (long j : aVar.a) {
                            xVarA.Q(32);
                            xVarA.J(j);
                        }
                        xVarA.Q(10);
                    }
                }
                l lVar = l.a;
                xVarA.close();
                bz1.a aVar2 = bz1.a.a;
                if (aVar2.c(this.b)) {
                    aVar2.d(this.b, this.d);
                }
                aVar2.d(this.c, this.b);
                aVar2.a(this.d);
                File file2 = this.b;
                i.f(file2, "file");
                try {
                    Logger logger3 = t.a;
                    vVar2 = new v(new FileOutputStream(file2, true), new e0());
                } catch (FileNotFoundException unused2) {
                    file2.getParentFile().mkdirs();
                    Logger logger4 = t.a;
                    vVar2 = new v(new FileOutputStream(file2, true), new e0());
                }
                this.f = s.a(new f(vVar2, new DiskLruCache$newJournalWriter$faultHidingSink$1(this)));
                this.i = false;
                this.n = false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    kotlin.io.b.a(xVarA, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final void B(@NotNull a entry) throws IOException {
        x xVar;
        i.f(entry, "entry");
        boolean z = this.j;
        String str = entry.i;
        if (!z) {
            if (entry.g > 0 && (xVar = this.f) != null) {
                xVar.u(u);
                xVar.Q(32);
                xVar.u(str);
                xVar.Q(10);
                xVar.flush();
            }
            if (entry.g > 0 || entry.f != null) {
                entry.e = true;
                return;
            }
        }
        Editor editor = entry.f;
        if (editor != null) {
            editor.c();
        }
        for (int i = 0; i < 2; i++) {
            File file = (File) entry.b.get(i);
            i.f(file, "file");
            if (!file.delete() && file.exists()) {
                throw new IOException("failed to delete " + file);
            }
            long j = this.e;
            long[] jArr = entry.a;
            this.e = j - jArr[i];
            jArr[i] = 0;
        }
        this.h++;
        x xVar2 = this.f;
        if (xVar2 != null) {
            xVar2.u(v);
            xVar2.Q(32);
            xVar2.u(str);
            xVar2.Q(10);
        }
        this.g.remove(str);
        if (r()) {
            this.p.c(this.q, 0L);
        }
    }

    public final void C() throws IOException {
        while (this.e > this.a) {
            for (a aVar : this.g.values()) {
                if (!aVar.e) {
                    B(aVar);
                }
            }
            return;
        }
        this.m = false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        try {
            if (this.k && !this.l) {
                Collection<a> collectionValues = this.g.values();
                i.e(collectionValues, "lruEntries.values");
                Object[] array = collectionValues.toArray(new a[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                for (a aVar : (a[]) array) {
                    Editor editor = aVar.f;
                    if (editor != null) {
                        editor.c();
                    }
                }
                C();
                x xVar = this.f;
                i.c(xVar);
                xVar.close();
                this.f = null;
                this.l = true;
                return;
            }
            this.l = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void f() {
        if (this.l) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Flushable
    public final synchronized void flush() throws IOException {
        if (this.k) {
            f();
            C();
            x xVar = this.f;
            i.c(xVar);
            xVar.flush();
        }
    }

    public final synchronized void h(@NotNull Editor editor, boolean z) throws IOException {
        i.f(editor, "editor");
        a aVar = editor.c;
        if (!i.a(aVar.f, editor)) {
            throw new IllegalStateException("Check failed.");
        }
        if (z && !aVar.d) {
            for (int i = 0; i < 2; i++) {
                boolean[] zArr = editor.a;
                i.c(zArr);
                if (!zArr[i]) {
                    editor.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                File file = (File) aVar.c.get(i);
                i.f(file, "file");
                if (!file.exists()) {
                    editor.a();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            File file2 = (File) aVar.c.get(i2);
            if (!z || aVar.e) {
                i.f(file2, "file");
                if (!file2.delete() && file2.exists()) {
                    throw new IOException("failed to delete " + file2);
                }
            } else {
                bz1.a aVar2 = bz1.a.a;
                if (aVar2.c(file2)) {
                    File file3 = (File) aVar.b.get(i2);
                    aVar2.d(file2, file3);
                    long j = aVar.a[i2];
                    long length = file3.length();
                    aVar.a[i2] = length;
                    this.e = (this.e - j) + length;
                }
            }
        }
        aVar.f = null;
        if (aVar.e) {
            B(aVar);
            return;
        }
        this.h++;
        x xVar = this.f;
        i.c(xVar);
        if (aVar.d || z) {
            aVar.d = true;
            xVar.u(t);
            xVar.Q(32);
            xVar.u(aVar.i);
            for (long j2 : aVar.a) {
                xVar.Q(32);
                xVar.J(j2);
            }
            xVar.Q(10);
            if (z) {
                long j3 = this.o;
                this.o = 1 + j3;
                aVar.h = j3;
            }
        } else {
            this.g.remove(aVar.i);
            xVar.u(v);
            xVar.Q(32);
            xVar.u(aVar.i);
            xVar.Q(10);
        }
        xVar.flush();
        if (this.e > this.a || r()) {
            this.p.c(this.q, 0L);
        }
    }

    @JvmOverloads
    @Nullable
    public final synchronized Editor i(long j, @NotNull String key) throws IOException {
        try {
            i.f(key, "key");
            n();
            f();
            E(key);
            a aVar = this.g.get(key);
            if (j != -1 && (aVar == null || aVar.h != j)) {
                return null;
            }
            if ((aVar != null ? aVar.f : null) != null) {
                return null;
            }
            if (aVar != null && aVar.g != 0) {
                return null;
            }
            if (!this.m && !this.n) {
                x xVar = this.f;
                i.c(xVar);
                xVar.u(u);
                xVar.Q(32);
                xVar.u(key);
                xVar.Q(10);
                xVar.flush();
                if (this.i) {
                    return null;
                }
                if (aVar == null) {
                    aVar = new a(this, key);
                    this.g.put(key, aVar);
                }
                Editor editor = new Editor(aVar);
                aVar.f = editor;
                return editor;
            }
            this.p.c(this.q, 0L);
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Nullable
    public final synchronized b k(@NotNull String key) throws IOException {
        i.f(key, "key");
        n();
        f();
        E(key);
        a aVar = this.g.get(key);
        if (aVar == null) {
            return null;
        }
        b bVarA = aVar.a();
        if (bVarA == null) {
            return null;
        }
        this.h++;
        x xVar = this.f;
        i.c(xVar);
        xVar.u(w);
        xVar.Q(32);
        xVar.u(key);
        xVar.Q(10);
        if (r()) {
            this.p.c(this.q, 0L);
        }
        return bVarA;
    }

    public final synchronized void n() throws IOException {
        boolean z;
        try {
            byte[] bArr = wy1.d.a;
            if (this.k) {
                return;
            }
            bz1.a aVar = bz1.a.a;
            if (aVar.c(this.d)) {
                if (aVar.c(this.b)) {
                    aVar.a(this.d);
                } else {
                    aVar.d(this.d, this.b);
                }
            }
            File file = this.d;
            i.f(file, "file");
            v vVarE = aVar.e(file);
            try {
                try {
                    aVar.a(file);
                    vVarE.close();
                    z = true;
                } catch (IOException unused) {
                    l lVar = l.a;
                    vVarE.close();
                    aVar.a(file);
                    z = false;
                }
                this.j = z;
                File file2 = this.b;
                i.f(file2, "file");
                if (file2.exists()) {
                    try {
                        y();
                        s();
                        this.k = true;
                        return;
                    } catch (IOException e) {
                        okhttp3.internal.platform.i.c.getClass();
                        okhttp3.internal.platform.i iVar = okhttp3.internal.platform.i.a;
                        String str = "DiskLruCache " + this.r + " is corrupt: " + e.getMessage() + ", removing";
                        iVar.getClass();
                        okhttp3.internal.platform.i.i(str, 5, e);
                        try {
                            close();
                            bz1.a.a.b(this.r);
                            this.l = false;
                            A();
                            this.k = true;
                        } catch (Throwable th) {
                            this.l = false;
                            throw th;
                        }
                    }
                }
                A();
                this.k = true;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    kotlin.io.b.a(vVarE, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public final boolean r() {
        int i = this.h;
        return i >= 2000 && i >= this.g.size();
    }

    public final void s() throws IOException {
        File file = this.c;
        bz1.a aVar = bz1.a.a;
        aVar.a(file);
        Iterator<a> it = this.g.values().iterator();
        while (it.hasNext()) {
            a next = it.next();
            i.e(next, "i.next()");
            a aVar2 = next;
            int i = 0;
            if (aVar2.f == null) {
                while (i < 2) {
                    this.e += aVar2.a[i];
                    i++;
                }
            } else {
                aVar2.f = null;
                while (i < 2) {
                    aVar.a((File) aVar2.b.get(i));
                    aVar.a((File) aVar2.c.get(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    public final void y() throws IOException {
        v vVar;
        File file = this.b;
        i.f(file, "file");
        Logger logger = t.a;
        y yVarB = s.b(s.f(new FileInputStream(file)));
        try {
            String strB = yVarB.B(Long.MAX_VALUE);
            String strB2 = yVarB.B(Long.MAX_VALUE);
            String strB3 = yVarB.B(Long.MAX_VALUE);
            String strB4 = yVarB.B(Long.MAX_VALUE);
            String strB5 = yVarB.B(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strB) || !"1".equals(strB2) || !i.a(String.valueOf(201105), strB3) || !i.a(String.valueOf(2), strB4) || strB5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strB + ", " + strB2 + ", " + strB4 + ", " + strB5 + ']');
            }
            int i = 0;
            while (true) {
                try {
                    z(yVarB.B(Long.MAX_VALUE));
                    i++;
                } catch (EOFException unused) {
                    this.h = i - this.g.size();
                    if (yVarB.f()) {
                        i.f(file, "file");
                        try {
                            Logger logger2 = t.a;
                            vVar = new v(new FileOutputStream(file, true), new e0());
                        } catch (FileNotFoundException unused2) {
                            file.getParentFile().mkdirs();
                            Logger logger3 = t.a;
                            vVar = new v(new FileOutputStream(file, true), new e0());
                        }
                        this.f = s.a(new f(vVar, new DiskLruCache$newJournalWriter$faultHidingSink$1(this)));
                    } else {
                        A();
                    }
                    l lVar = l.a;
                    yVarB.close();
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                kotlin.io.b.a(yVarB, th);
                throw th2;
            }
        }
    }

    public final void z(String str) throws IOException {
        String strSubstring;
        int iB = w.B(str, ' ', 0, 6);
        if (iB == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i = iB + 1;
        int iB2 = w.B(str, ' ', i, 4);
        LinkedHashMap<String, a> linkedHashMap = this.g;
        if (iB2 == -1) {
            strSubstring = str.substring(i);
            i.e(strSubstring, "(this as java.lang.String).substring(startIndex)");
            String str2 = v;
            if (iB == str2.length() && kotlin.text.t.t(str, str2, false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iB2);
            i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        a aVar = linkedHashMap.get(strSubstring);
        if (aVar == null) {
            aVar = new a(this, strSubstring);
            linkedHashMap.put(strSubstring, aVar);
        }
        if (iB2 != -1) {
            String str3 = t;
            if (iB == str3.length() && kotlin.text.t.t(str, str3, false)) {
                String strSubstring2 = str.substring(iB2 + 1);
                i.e(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                List listN = w.N(strSubstring2, new char[]{' '});
                aVar.d = true;
                aVar.f = null;
                int size = listN.size();
                aVar.j.getClass();
                if (size != 2) {
                    throw new IOException("unexpected journal line: " + listN);
                }
                try {
                    int size2 = listN.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        aVar.a[i2] = Long.parseLong((String) listN.get(i2));
                    }
                    return;
                } catch (NumberFormatException unused) {
                    throw new IOException("unexpected journal line: " + listN);
                }
            }
        }
        if (iB2 == -1) {
            String str4 = u;
            if (iB == str4.length() && kotlin.text.t.t(str, str4, false)) {
                aVar.f = new Editor(aVar);
                return;
            }
        }
        if (iB2 == -1) {
            String str5 = w;
            if (iB == str5.length() && kotlin.text.t.t(str, str5, false)) {
                return;
            }
        }
        throw new IOException("unexpected journal line: ".concat(str));
    }
}
