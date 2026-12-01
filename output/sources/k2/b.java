package k2;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.os.OperationCanceledException;
import androidx.core.os.h;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class b extends a<Cursor> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c<Cursor>.a f57417l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Uri f57418m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String[] f57419n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f57420o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String[] f57421p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f57422q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Cursor f57423r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public h f57424s;

    public b(@NonNull Context context, @NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        super(context);
        this.f57417l = new c.a(this);
        this.f57418m = uri;
        this.f57419n = strArr;
        this.f57420o = str;
        this.f57421p = strArr2;
        this.f57422q = str2;
    }

    @Override // k2.a, k2.c
    @Deprecated
    public final void b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.b(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.f57418m);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.f57419n));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.f57420o);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.f57421p));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.f57422q);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.f57423r);
    }

    @Override // k2.c
    public final void f() {
        c();
        Cursor cursor = this.f57423r;
        if (cursor != null && !cursor.isClosed()) {
            this.f57423r.close();
        }
        this.f57423r = null;
    }

    @Override // k2.c
    public final void g() {
        Cursor cursor = this.f57423r;
        if (cursor != null) {
            a(cursor);
        }
        boolean z12 = this.f57431g;
        this.f57431g = false;
        this.f57432h |= z12;
        if (z12 || this.f57423r == null) {
            e();
        }
    }

    @Override // k2.c
    public final void h() {
        c();
    }

    @Override // k2.a
    public final void i() {
        synchronized (this) {
            try {
                h hVar = this.f57424s;
                if (hVar != null) {
                    hVar.a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // k2.a
    public final void l(Cursor cursor) {
        Cursor cursor2 = cursor;
        if (cursor2 == null || cursor2.isClosed()) {
            return;
        }
        cursor2.close();
    }

    @Override // k2.c
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void a(Cursor cursor) {
        if (this.f57430f) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        Cursor cursor2 = this.f57423r;
        this.f57423r = cursor;
        if (this.f57428d) {
            super.a(cursor);
        }
        if (cursor2 == null || cursor2 == cursor || cursor2.isClosed()) {
            return;
        }
        cursor2.close();
    }

    @Override // k2.a
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Cursor k() {
        synchronized (this) {
            if (this.f57415k != null) {
                throw new OperationCanceledException();
            }
            this.f57424s = new h();
        }
        try {
            Cursor cursorA = androidx.core.content.a.a(this.f57427c.getContentResolver(), this.f57418m, this.f57419n, this.f57420o, this.f57421p, this.f57422q, this.f57424s);
            if (cursorA != null) {
                try {
                    cursorA.getCount();
                    cursorA.registerContentObserver(this.f57417l);
                } catch (RuntimeException e12) {
                    cursorA.close();
                    throw e12;
                }
            }
            synchronized (this) {
                this.f57424s = null;
            }
            return cursorA;
        } catch (Throwable th2) {
            synchronized (this) {
                this.f57424s = null;
                throw th2;
            }
        }
    }
}
