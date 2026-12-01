package androidx.fragment.app;

import android.app.Activity;
import com.aliexpress.android.aeaicart.types.choicebar.ChoiceBarBean;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.UniCartChoiceBarView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3124c;

    public /* synthetic */ i(Object obj, Object obj2, int i12) {
        this.f3122a = i12;
        this.f3123b = obj;
        this.f3124c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3122a) {
            case 0:
                j.c transitionInfo = (j.c) this.f3123b;
                kotlin.jvm.internal.i.f(transitionInfo, "$transitionInfo");
                SpecialEffectsController.Operation operation = (SpecialEffectsController.Operation) this.f3124c;
                kotlin.jvm.internal.i.f(operation, "$operation");
                transitionInfo.a();
                if (FragmentManager.I(2)) {
                    operation.toString();
                }
                break;
            case 1:
                com.aliexpress.android.aesearch.recommend.module.jarvis.d.b((com.aliexpress.android.aesearch.recommend.module.jarvis.d) this.f3123b, (kv1.a) this.f3124c);
                break;
            case 2:
                com.aliexpress.component.monitor.launch.e.h((Activity) this.f3124c, (String) this.f3123b);
                break;
            case 3:
                com.facebook.t.b callback = (com.facebook.t.b) this.f3123b;
                kotlin.jvm.internal.i.f(callback, "$callback");
                com.facebook.z this$0 = (com.facebook.z) this.f3124c;
                kotlin.jvm.internal.i.f(this$0, "this$0");
                callback.b();
                break;
            default:
                UniCartChoiceBarView.e((UniCartChoiceBarView) this.f3123b, (ChoiceBarBean) this.f3124c);
                break;
        }
    }
}
