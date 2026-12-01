package jp0;

import android.content.Context;
import android.view.View;
import com.aliexpress.module.addon.anc.biz.components.search.ANCSearchVH;
import com.aliexpress.module.global.wallet.floor.viewholder2.BindButtonFloorViewHolder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f57118b;

    public /* synthetic */ a(Context context, int i12) {
        this.f57117a = i12;
        this.f57118b = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f57117a) {
            case 0:
                BindButtonFloorViewHolder.V(this.f57118b, view);
                break;
            default:
                ANCSearchVH.VH.V(this.f57118b, view);
                break;
        }
    }
}
