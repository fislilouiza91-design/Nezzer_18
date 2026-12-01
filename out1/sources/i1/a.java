package i1;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.core.util.f;
import com.aliexpress.android.aesearch.common.searchbar.repo.o;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f13848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f13849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f13850c;

    /* JADX INFO: renamed from: i1.a$a, reason: collision with other inner class name */
    public class C0133a implements Handler.Callback {
        public C0133a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            c cVar = (c) message.obj;
            View view = cVar.f13856d;
            a aVar = a.this;
            if (view == null) {
                cVar.f13856d = aVar.f13848a.inflate(cVar.f13855c, cVar.f13854b, false);
            }
            cVar.f13857e.onInflateFinished(cVar.f13856d, cVar.f13855c, cVar.f13854b);
            d dVar = aVar.f13850c;
            dVar.getClass();
            cVar.f13857e = null;
            cVar.f13853a = null;
            cVar.f13854b = null;
            cVar.f13855c = 0;
            cVar.f13856d = null;
            dVar.f13860b.a(cVar);
            return true;
        }
    }

    public static class b extends LayoutInflater {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String[] f13852a = {"android.widget.", "android.webkit.", "android.app."};

        public b(Context context) {
            super(context);
        }

        @Override // android.view.LayoutInflater
        public final LayoutInflater cloneInContext(Context context) {
            return new b(context);
        }

        @Override // android.view.LayoutInflater
        public final View onCreateView(String str, AttributeSet attributeSet) throws ClassNotFoundException {
            String[] strArr = f13852a;
            for (int i10 = 0; i10 < 3; i10++) {
                try {
                    View viewCreateView = createView(str, strArr[i10], attributeSet);
                    if (viewCreateView != null) {
                        return viewCreateView;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            return super.onCreateView(str, attributeSet);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a f13853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ViewGroup f13854b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13855c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public View f13856d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public o f13857e;
    }

    public static class d extends Thread {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f13858c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayBlockingQueue<c> f13859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public f<c> f13860b;

        static {
            d dVar = new d();
            dVar.f13859a = new ArrayBlockingQueue<>(10);
            dVar.f13860b = new f<>(10);
            f13858c = dVar;
            dVar.start();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            while (true) {
                try {
                    c cVarTake = this.f13859a.take();
                    try {
                        cVarTake.f13856d = cVarTake.f13853a.f13848a.inflate(cVarTake.f13855c, cVarTake.f13854b, false);
                    } catch (RuntimeException unused) {
                    }
                    Message.obtain(cVarTake.f13853a.f13849b, 0, cVarTake).sendToTarget();
                } catch (InterruptedException unused2) {
                }
            }
        }
    }

    public interface e {
        void onInflateFinished(@NonNull View view, @LayoutRes int i10, @Nullable ViewGroup viewGroup);
    }

    @UiThread
    public final void a(@LayoutRes int i10, @Nullable ViewGroup viewGroup, @NonNull o oVar) {
        d dVar = this.f13850c;
        c cVarAcquire = dVar.f13860b.acquire();
        if (cVarAcquire == null) {
            cVarAcquire = new c();
        }
        cVarAcquire.f13853a = this;
        cVarAcquire.f13855c = i10;
        cVarAcquire.f13854b = viewGroup;
        cVarAcquire.f13857e = oVar;
        try {
            dVar.f13859a.put(cVarAcquire);
        } catch (InterruptedException e10) {
            throw new RuntimeException("Failed to enqueue async inflate request", e10);
        }
    }
}
