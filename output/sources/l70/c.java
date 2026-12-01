package l70;

import android.view.View;
import com.aliexpress.android.moduleaisku.ui.component.desc.AISkuEUUSDescriptionTitleCreator;
import com.lazada.msg.ui.mtop.pojo.Action;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f60603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f60604c;

    public /* synthetic */ c(Object obj, Object obj2, int i12) {
        this.f60602a = i12;
        this.f60603b = obj;
        this.f60604c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f60602a) {
            case 0:
                AISkuEUUSDescriptionTitleCreator.AISkuAncEUUSItemDescriptionViewHolder.T((AISkuEUUSDescriptionTitleCreator.AISkuAncEUUSItemDescriptionViewHolder) this.f60603b, (String) this.f60604c, view);
                break;
            default:
                ym1.a.f((ym1.a) this.f60603b, (Action) this.f60604c, view);
                break;
        }
    }
}
