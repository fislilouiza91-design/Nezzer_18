package l70;

import android.view.View;
import com.aliexpress.android.moduleaisku.ui.component.desc.AISkuEUUSDescImageCreator;
import com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideFragmentV3;
import u70.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f60601b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f60600a = i12;
        this.f60601b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f60600a) {
            case 0:
                AISkuEUUSDescImageCreator.AISkuAncDescImageViewHolder.U((i.a) this.f60601b, view);
                break;
            default:
                SkyLoginRegisterGuideFragmentV3.Y2((SkyLoginRegisterGuideFragmentV3) this.f60601b, view);
                break;
        }
    }
}
