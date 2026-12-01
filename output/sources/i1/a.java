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
    public b f55527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f55528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f55529c;

    /* JADX INFO: renamed from: i1.a$a, reason: collision with other inner class name */
    public class C0618a implements Handler.Callback {
        public C0618a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            c cVar = (c) message.obj;
            View view = cVar.f55535d;
            a aVar = a.this;
            if (view == null) {
                cVar.f55535d = aVar.f55527a.inflate(cVar.f55534c, cVar.f55533b, false);
            }
            cVar.f55536e.onInflateFinished(cVar.f55535d, cVar.f55534c, cVar.f55533b);
            d dVar = aVar.f55529c;
            dVar.getClass();
            cVar.f55536e = null;
            cVar.f55532a = null;
            cVar.f55533b = null;
            cVar.f55534c = 0;
            cVar.f55535d = null;
            dVar.f55539b.a(cVar);
            return true;
        }
    }

    public static class b extends LayoutInflater {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String[] f55531a = {"android.widget.", "android.webkit.", "android.app."};

        public b(Context context) {
            super(context);
        }

        @Override // android.view.LayoutInflater
        public final LayoutInflater cloneInContext(Context context) {
            return new b(context);
        }

        @Override // android.view.LayoutInflater
        public final View onCreateView(String str, AttributeSet attributeSet) throws ClassNotFoundException {
            String[] strArr = f55531a;
            for (int i12 = 0; i12 < 3; i12++) {
                try {
                    View viewCreateView = createView(str, strArr[i12], attributeSet);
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
        public a f55532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ViewGroup f55533b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f55534c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public View f55535d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public o f55536e;
    }

    public static class d extends Thread {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f55537c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayBlockingQueue<c> f55538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public f<c> f55539b;

        static {
            d dVar = new d();
            dVar.f55538a = new ArrayBlockingQueue<>(10);
            dVar.f55539b = new f<>(10);
            f55537c = dVar;
            dVar.start();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            while (true) {
                try {
                    c cVarTake = this.f55538a.take();
                    try {
                        cVarTake.f55535d = cVarTake.f55532a.f55527a.inflate(cVarTake.f55534c, cVarTake.f55533b, false);
                    } catch (RuntimeException unused) {
                    }
                    Message.obtain(cVarTake.f55532a.f55528b, 0, cVarTake).sendToTarget();
                } catch (InterruptedException unused2) {
                }
            }
        }
    }

    public interface e {
        void onInflateFinished(@NonNull View view, @LayoutRes int i12, @Nullable ViewGroup viewGroup);
    }

    @UiThread
    public final void a(@LayoutRes int i12, @Nullable ViewGroup viewGroup, @NonNull o oVar) {
        d dVar = this.f55529c;
        c cVarAcquire = dVar.f55539b.acquire();
        if (cVarAcquire == null) {
            cVarAcquire = new c();
        }
        cVarAcquire.f55532a = this;
        cVarAcquire.f55534c = i12;
        cVarAcquire.f55533b = viewGroup;
        cVarAcquire.f55536e = oVar;
        try {
            dVar.f55538a.put(cVarAcquire);
        } catch (InterruptedException e12) {
            throw new RuntimeException("Failed to enqueue async inflate request", e12);
        }
    }
}
