package ca;

import com.aliexpress.sky.user.ui.newloginandregister.view.SNSLoginView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6574c;

    public /* synthetic */ b(Object obj, Object obj2, int i12) {
        this.f6572a = i12;
        this.f6573b = obj;
        this.f6574c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6572a) {
            case 0:
                ((da.a) this.f6573b).a((ba.d) this.f6574c);
                break;
            default:
                SNSLoginView.c.a((SNSLoginView) this.f6574c, (String) this.f6573b);
                break;
        }
    }
}
