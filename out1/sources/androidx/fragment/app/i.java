package androidx.fragment.app;

import android.app.Activity;
import com.aliexpress.android.aeaicart.types.choicebar.ChoiceBarBean;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.UniCartChoiceBarView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2596c;

    public /* synthetic */ i(Object obj, Object obj2, int i10) {
        this.f2594a = i10;
        this.f2595b = obj;
        this.f2596c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2594a) {
            case 0:
                j.c cVar = (j.c) this.f2595b;
                kotlin.jvm.internal.i.f(cVar, "$transitionInfo");
                SpecialEffectsController.Operation operation = (SpecialEffectsController.Operation) this.f2596c;
                kotlin.jvm.internal.i.f(operation, "$operation");
                cVar.a();
                if (FragmentManager.I(2)) {
                    operation.toString();
                }
                break;
            case 1:
                com.aliexpress.android.aesearch.recommend.module.jarvis.d.b((com.aliexpress.android.aesearch.recommend.module.jarvis.d) this.f2595b, (kv1.a) this.f2596c);
                break;
            case 2:
                com.aliexpress.component.monitor.launch.e.h((Activity) this.f2596c, (String) this.f2595b);
                break;
            case 3:
                com.facebook.t.b bVar = (com.facebook.t.b) this.f2595b;
                kotlin.jvm.internal.i.f(bVar, "$callback");
                kotlin.jvm.internal.i.f((com.facebook.z) this.f2596c, "this$0");
                bVar.b();
                break;
            default:
                UniCartChoiceBarView.e((UniCartChoiceBarView) this.f2595b, (ChoiceBarBean) this.f2596c);
                break;
        }
    }
}
