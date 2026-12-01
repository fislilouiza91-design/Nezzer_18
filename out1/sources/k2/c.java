package k2;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c<D> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j2.b.a f14316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f14317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f14322h;

    public final class a extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f14323a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(b bVar) {
            super(new Handler());
            this.f14323a = bVar;
        }

        @Override // android.database.ContentObserver
        public final boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z10) {
            this.f14323a.d();
        }
    }

    @MainThread
    public void a(@Nullable D d10) {
        j2.b.a aVar = this.f14316b;
        if (aVar != null) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                aVar.m(d10);
            } else {
                aVar.j(d10);
            }
        }
    }

    @Deprecated
    public void b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.f14315a);
        printWriter.print(" mListener=");
        printWriter.println(this.f14316b);
        if (this.f14318d || this.f14321g || this.f14322h) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.f14318d);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.f14321g);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.f14322h);
        }
        if (this.f14319e || this.f14320f) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.f14319e);
            printWriter.print(" mReset=");
            printWriter.println(this.f14320f);
        }
    }

    @MainThread
    public boolean c() {
        return false;
    }

    @MainThread
    public void d() {
        if (this.f14318d) {
            e();
        } else {
            this.f14321g = true;
        }
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        Class<?> cls = getClass();
        sb2.append(cls.getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(cls)));
        sb2.append(" id=");
        return com.alibaba.fastjson.serializer.b.c(this.f14315a, "}", sb2);
    }

    @MainThread
    public void e() {
    }

    @MainThread
    public void f() {
    }

    @MainThread
    public void g() {
    }

    @MainThread
    public void h() {
    }
}
