package rf1;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.request.SingleRequest;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import uf1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated
public abstract class k<T extends View, Z> extends b<Z> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f67403d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f67404e = 2131363686;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f67405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f67406c;

    @VisibleForTesting
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        @VisibleForTesting
        public static Integer f67407d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ImageView f67408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f67409b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public ViewTreeObserverOnPreDrawListenerC0896a f67410c;

        /* JADX INFO: renamed from: rf1.k$a$a, reason: collision with other inner class name */
        public static final class ViewTreeObserverOnPreDrawListenerC0896a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final WeakReference<a> f67411a;

            public ViewTreeObserverOnPreDrawListenerC0896a(@NonNull a aVar) {
                this.f67411a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                a aVar = this.f67411a.get();
                if (aVar == null) {
                    return true;
                }
                ArrayList arrayList = aVar.f67409b;
                if (arrayList.isEmpty()) {
                    return true;
                }
                ImageView imageView = aVar.f67408a;
                int paddingRight = imageView.getPaddingRight() + imageView.getPaddingLeft();
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                int iA = aVar.a(imageView.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
                int paddingBottom = imageView.getPaddingBottom() + imageView.getPaddingTop();
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                int iA2 = aVar.a(imageView.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
                if (iA <= 0 && iA != Integer.MIN_VALUE) {
                    return true;
                }
                if (iA2 <= 0 && iA2 != Integer.MIN_VALUE) {
                    return true;
                }
                Iterator it = new ArrayList(arrayList).iterator();
                while (it.hasNext()) {
                    ((i) it.next()).b(iA, iA2);
                }
                ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(aVar.f67410c);
                }
                aVar.f67410c = null;
                arrayList.clear();
                return true;
            }
        }

        public a(@NonNull ImageView imageView) {
            this.f67408a = imageView;
        }

        public final int a(int i12, int i13, int i14) {
            int i15 = i13 - i14;
            if (i15 > 0) {
                return i15;
            }
            int i16 = i12 - i14;
            if (i16 > 0) {
                return i16;
            }
            ImageView imageView = this.f67408a;
            if (imageView.isLayoutRequested() || i13 != -2) {
                return 0;
            }
            Context context = imageView.getContext();
            if (f67407d == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService(AKPopConfig.ATTACH_MODE_WINDOW);
                l.c(windowManager, "Argument must not be null");
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f67407d = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f67407d.intValue();
        }
    }

    public k(@NonNull ImageView imageView) {
        l.c(imageView, "Argument must not be null");
        this.f67405b = imageView;
        this.f67406c = new a(imageView);
    }

    @Override // rf1.j
    @CallSuper
    public final void c(@NonNull SingleRequest singleRequest) {
        a aVar = this.f67406c;
        ImageView imageView = aVar.f67408a;
        int paddingRight = imageView.getPaddingRight() + imageView.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int iA = aVar.a(imageView.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        ImageView imageView2 = aVar.f67408a;
        int paddingBottom = imageView2.getPaddingBottom() + imageView2.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
        int iA2 = aVar.a(imageView2.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((iA > 0 || iA == Integer.MIN_VALUE) && (iA2 > 0 || iA2 == Integer.MIN_VALUE)) {
            singleRequest.b(iA, iA2);
            return;
        }
        ArrayList arrayList = aVar.f67409b;
        if (!arrayList.contains(singleRequest)) {
            arrayList.add(singleRequest);
        }
        if (aVar.f67410c == null) {
            ViewTreeObserver viewTreeObserver = imageView2.getViewTreeObserver();
            a.ViewTreeObserverOnPreDrawListenerC0896a viewTreeObserverOnPreDrawListenerC0896a = new a.ViewTreeObserverOnPreDrawListenerC0896a(aVar);
            aVar.f67410c = viewTreeObserverOnPreDrawListenerC0896a;
            viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0896a);
        }
    }

    @Override // rf1.j
    @CallSuper
    public final void e(@NonNull i iVar) {
        this.f67406c.f67409b.remove(iVar);
    }

    @Override // rf1.b, rf1.j
    @Nullable
    public final com.bumptech.glide.request.d g() {
        Object tag = this.f67405b.getTag(f67404e);
        if (tag == null) {
            return null;
        }
        if (tag instanceof com.bumptech.glide.request.d) {
            return (com.bumptech.glide.request.d) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // rf1.b, rf1.j
    @CallSuper
    public void h(@Nullable Drawable drawable) {
        a aVar = this.f67406c;
        ViewTreeObserver viewTreeObserver = aVar.f67408a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(aVar.f67410c);
        }
        aVar.f67410c = null;
        aVar.f67409b.clear();
    }

    @Override // rf1.b, rf1.j
    public final void i(@Nullable com.bumptech.glide.request.d dVar) {
        f67403d = true;
        this.f67405b.setTag(f67404e, dVar);
    }

    public final String toString() {
        return "Target for: " + this.f67405b;
    }
}
