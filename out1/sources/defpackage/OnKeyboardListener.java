package defpackage;

import androidx.annotation.CallSuper;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.OnLifecycleEvent;
import androidx.p002lifecycle.w;
import di0.e;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LOnKeyboardListener;", "Landroidx/lifecycle/w;", "Lkotlin/l;", "onLifecyclePause", "()V", "module-account_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OnKeyboardListener implements w {
    @CallSuper
    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onLifecyclePause() {
        e.a().getViewTreeObserver().removeOnGlobalLayoutListener(null);
    }
}
