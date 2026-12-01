package pg1;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.appevents.codeless.internal.EventBinding;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {
    public static final /* synthetic */ int a = 0;

    public static final class a implements View.OnTouchListener {

        @NotNull
        public final EventBinding a;

        @NotNull
        public final WeakReference<View> b;

        @NotNull
        public final WeakReference<View> c;

        @Nullable
        public final View.OnTouchListener d;
        public final boolean e = true;

        public a(@NotNull EventBinding eventBinding, @NotNull View view, @NotNull View view2) {
            this.a = eventBinding;
            this.b = new WeakReference<>(view2);
            this.c = new WeakReference<>(view);
            this.d = qg1.d.f(view2);
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(@NotNull View view, @NotNull MotionEvent motionEvent) {
            kotlin.jvm.internal.i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
            kotlin.jvm.internal.i.f(motionEvent, "motionEvent");
            View view2 = this.c.get();
            View view3 = this.b.get();
            if (view2 != null && view3 != null && motionEvent.getAction() == 1) {
                b bVar = b.a;
                b.a(this.a, view2, view3);
            }
            View.OnTouchListener onTouchListener = this.d;
            return onTouchListener != null && onTouchListener.onTouch(view, motionEvent);
        }
    }

    static {
        new f();
    }
}
