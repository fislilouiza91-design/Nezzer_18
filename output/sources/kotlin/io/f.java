package kotlin.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.sequences.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements i<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final BufferedReader f57985a;

    public static final class a implements Iterator<String>, lv1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f57986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f57987b;

        public a() {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() throws IOException {
            if (this.f57986a == null && !this.f57987b) {
                String line = f.this.f57985a.readLine();
                this.f57986a = line;
                if (line == null) {
                    this.f57987b = true;
                }
            }
            return this.f57986a != null;
        }

        @Override // java.util.Iterator
        public final String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.f57986a;
            this.f57986a = null;
            kotlin.jvm.internal.i.c(str);
            return str;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public f(@NotNull BufferedReader bufferedReader) {
        this.f57985a = bufferedReader;
    }

    @Override // kotlin.sequences.i
    @NotNull
    public final Iterator<String> iterator() {
        return new a();
    }
}
