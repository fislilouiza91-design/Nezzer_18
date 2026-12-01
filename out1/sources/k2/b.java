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
    public final c<Cursor>.a f14307l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Uri f14308m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String[] f14309n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f14310o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String[] f14311p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f14312q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Cursor f14313r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public h f14314s;

    public b(@NonNull Context context, @NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        super(context);
        this.f14307l = new c.a(this);
        this.f14308m = uri;
        this.f14309n = strArr;
        this.f14310o = str;
        this.f14311p = strArr2;
        this.f14312q = str2;
    }

    @Override // k2.a, k2.c
    @Deprecated
    public final void b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.b(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.f14308m);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.f14309n));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.f14310o);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.f14311p));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.f14312q);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.f14313r);
    }

    @Override // k2.c
    public final void f() {
        c();
        Cursor cursor = this.f14313r;
        if (cursor != null && !cursor.isClosed()) {
            this.f14313r.close();
        }
        this.f14313r = null;
    }

    @Override // k2.c
    public final void g() {
        Cursor cursor = this.f14313r;
        if (cursor != null) {
            a(cursor);
        }
        boolean z10 = this.f14321g;
        this.f14321g = false;
        this.f14322h |= z10;
        if (z10 || this.f14313r == null) {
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
                h hVar = this.f14314s;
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
        if (this.f14320f) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        Cursor cursor2 = this.f14313r;
        this.f14313r = cursor;
        if (this.f14318d) {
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
            if (this.f14305k != null) {
                throw new OperationCanceledException();
            }
            this.f14314s = new h();
        }
        try {
            Cursor cursorA = androidx.core.content.a.a(this.f14317c.getContentResolver(), this.f14308m, this.f14309n, this.f14310o, this.f14311p, this.f14312q, this.f14314s);
            if (cursorA != null) {
                try {
                    cursorA.getCount();
                    cursorA.registerContentObserver(this.f14307l);
                } catch (RuntimeException e10) {
                    cursorA.close();
                    throw e10;
                }
            }
            synchronized (this) {
                this.f14314s = null;
            }
            return cursorA;
        } catch (Throwable th2) {
            synchronized (this) {
                this.f14314s = null;
                throw th2;
            }
        }
    }
}
