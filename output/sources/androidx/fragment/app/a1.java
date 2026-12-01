package androidx.fragment.app;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a1 implements androidx.core.os.h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f3095a;

    public /* synthetic */ a1(Object obj) {
        this.f3095a = obj;
    }

    public void a(com.braintreepayments.api.o0 o0Var, Exception exc) {
        com.braintreepayments.api.q0 callback = (com.braintreepayments.api.q0) this.f3095a;
        kotlin.jvm.internal.i.f(callback, "$callback");
        if (o0Var != null) {
            callback.a(o0Var, null);
        } else {
            callback.a(null, exc);
        }
    }

    @Override // androidx.core.os.h.b
    public void onCancel() {
        SpecialEffectsController.Operation this$0 = (SpecialEffectsController.Operation) this.f3095a;
        kotlin.jvm.internal.i.f(this$0, "this$0");
        this$0.a();
    }
}
