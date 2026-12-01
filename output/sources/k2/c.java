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
    public int f57425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j2.b.a f57426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f57427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f57428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f57429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f57430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f57431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f57432h;

    public final class a extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f57433a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(b bVar) {
            super(new Handler());
            this.f57433a = bVar;
        }

        @Override // android.database.ContentObserver
        public final boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z12) {
            this.f57433a.d();
        }
    }

    @MainThread
    public void a(@Nullable D d12) {
        j2.b.a aVar = this.f57426b;
        if (aVar != null) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                aVar.m(d12);
            } else {
                aVar.j(d12);
            }
        }
    }

    @Deprecated
    public void b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.f57425a);
        printWriter.print(" mListener=");
        printWriter.println(this.f57426b);
        if (this.f57428d || this.f57431g || this.f57432h) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.f57428d);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.f57431g);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.f57432h);
        }
        if (this.f57429e || this.f57430f) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.f57429e);
            printWriter.print(" mReset=");
            printWriter.println(this.f57430f);
        }
    }

    @MainThread
    public boolean c() {
        return false;
    }

    @MainThread
    public void d() {
        if (this.f57428d) {
            e();
        } else {
            this.f57431g = true;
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
        return com.alibaba.fastjson.serializer.b.c(this.f57425a, "}", sb2);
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
