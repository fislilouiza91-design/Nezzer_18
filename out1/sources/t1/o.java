package t1;

import android.os.Handler;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o<T> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public i f15970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public j f15971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public Handler f15972c;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f15973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f15974b;

        public a(j jVar, Object obj) {
            this.f15973a = jVar;
            this.f15974b = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            this.f15973a.accept(this.f15974b);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        try {
            objCall = this.f15970a.call();
        } catch (Exception unused) {
            objCall = null;
        }
        this.f15972c.post(new a(this.f15971b, objCall));
    }
}
