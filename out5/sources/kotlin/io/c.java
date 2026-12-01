package kotlin.io;

import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements i<File> {

    @NotNull
    public final File a;

    @NotNull
    public final FileWalkDirection b;

    @SourceDebugExtension({"SMAP\nFileTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileTreeWalk.kt\nkotlin/io/FileTreeWalk$DirectoryState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n"})
    public static abstract class a extends AbstractC0088c {
    }

    public final class b extends kotlin.collections.c<File> {

        @NotNull
        public final ArrayDeque<AbstractC0088c> c;

        public final class a extends a {
            public boolean b;

            @Nullable
            public File[] c;
            public int d;
            public boolean e;
            public final /* synthetic */ b f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull b bVar, File rootDir) {
                super(rootDir);
                kotlin.jvm.internal.i.f(rootDir, "rootDir");
                this.f = bVar;
            }

            @Override // kotlin.io.c.AbstractC0088c
            @Nullable
            public final File a() {
                boolean z = this.e;
                File file = this.a;
                b bVar = this.f;
                if (!z && this.c == null) {
                    c.this.getClass();
                    File[] fileArrListFiles = file.listFiles();
                    this.c = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        c.this.getClass();
                        this.e = true;
                    }
                }
                File[] fileArr = this.c;
                if (fileArr != null && this.d < fileArr.length) {
                    kotlin.jvm.internal.i.c(fileArr);
                    int i = this.d;
                    this.d = i + 1;
                    return fileArr[i];
                }
                if (this.b) {
                    c.this.getClass();
                    return null;
                }
                this.b = true;
                return file;
            }
        }

        /* JADX INFO: renamed from: kotlin.io.c$b$b, reason: collision with other inner class name */
        @SourceDebugExtension({"SMAP\nFileTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileTreeWalk.kt\nkotlin/io/FileTreeWalk$FileTreeWalkIterator$SingleFileState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n"})
        public final class C0086b extends AbstractC0088c {
            public boolean b;

            @Override // kotlin.io.c.AbstractC0088c
            @Nullable
            public final File a() {
                if (this.b) {
                    return null;
                }
                this.b = true;
                return this.a;
            }
        }

        /* JADX INFO: renamed from: kotlin.io.c$b$c, reason: collision with other inner class name */
        public final class C0087c extends a {
            public boolean b;

            @Nullable
            public File[] c;
            public int d;
            public final /* synthetic */ b e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0087c(@NotNull b bVar, File rootDir) {
                super(rootDir);
                kotlin.jvm.internal.i.f(rootDir, "rootDir");
                this.e = bVar;
            }

            @Override // kotlin.io.c.AbstractC0088c
            @Nullable
            public final File a() {
                boolean z = this.b;
                File file = this.a;
                b bVar = this.e;
                if (!z) {
                    c.this.getClass();
                    this.b = true;
                    return file;
                }
                File[] fileArr = this.c;
                if (fileArr != null && this.d >= fileArr.length) {
                    c.this.getClass();
                    return null;
                }
                if (fileArr == null) {
                    File[] fileArrListFiles = file.listFiles();
                    this.c = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        c.this.getClass();
                    }
                    File[] fileArr2 = this.c;
                    if (fileArr2 == null || fileArr2.length == 0) {
                        c.this.getClass();
                        return null;
                    }
                }
                File[] fileArr3 = this.c;
                kotlin.jvm.internal.i.c(fileArr3);
                int i = this.d;
                this.d = i + 1;
                return fileArr3[i];
            }
        }

        public /* synthetic */ class d {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[FileWalkDirection.values().length];
                try {
                    iArr[FileWalkDirection.TOP_DOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FileWalkDirection.BOTTOM_UP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        public b() {
            ArrayDeque<AbstractC0088c> arrayDeque = new ArrayDeque<>();
            this.c = arrayDeque;
            if (c.this.a.isDirectory()) {
                arrayDeque.push(d(c.this.a));
            } else {
                if (!c.this.a.isFile()) {
                    this.a = 2;
                    return;
                }
                File rootFile = c.this.a;
                kotlin.jvm.internal.i.f(rootFile, "rootFile");
                arrayDeque.push(new C0086b(rootFile));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.collections.c
        public final void c() {
            T t;
            while (true) {
                ArrayDeque<AbstractC0088c> arrayDeque = this.c;
                AbstractC0088c abstractC0088cPeek = arrayDeque.peek();
                if (abstractC0088cPeek != null) {
                    File fileA = abstractC0088cPeek.a();
                    if (fileA != null) {
                        if (!fileA.equals(abstractC0088cPeek.a) && fileA.isDirectory()) {
                            int size = arrayDeque.size();
                            c.this.getClass();
                            if (size < Integer.MAX_VALUE) {
                                arrayDeque.push(d(fileA));
                            }
                        }
                        t = fileA;
                        break;
                    }
                    arrayDeque.pop();
                } else {
                    t = 0;
                    break;
                }
            }
            if (t == 0) {
                this.a = 2;
            } else {
                this.b = t;
                this.a = 1;
            }
        }

        public final a d(File file) {
            int i = d.a[c.this.b.ordinal()];
            if (i == 1) {
                return new C0087c(this, file);
            }
            if (i == 2) {
                return new a(this, file);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: kotlin.io.c$c, reason: collision with other inner class name */
    public static abstract class AbstractC0088c {

        @NotNull
        public final File a;

        public AbstractC0088c(@NotNull File root) {
            kotlin.jvm.internal.i.f(root, "root");
            this.a = root;
        }

        @Nullable
        public abstract File a();
    }

    public c(@NotNull File file, @NotNull FileWalkDirection fileWalkDirection) {
        this.a = file;
        this.b = fileWalkDirection;
    }

    @Override // kotlin.sequences.i
    @NotNull
    public final Iterator<File> iterator() {
        return new b();
    }
}
