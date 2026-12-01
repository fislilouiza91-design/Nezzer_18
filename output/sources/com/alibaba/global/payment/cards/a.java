package com.alibaba.global.payment.cards;

import androidx.p004lifecycle.f0;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import com.aliexpress.android.moduleaisku.ui.AISkuUSPropertiesProvider;
import com.aliexpress.android.tracking.ui.tracking.TrackingFragment;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13107b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f13106a = i12;
        this.f13107b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f13106a) {
            case 0:
                AuthCardPollingResultFragment2.p3((AuthCardPollingResultFragment2) this.f13107b, (Pair) obj);
                break;
            case 1:
                AIProductDetailFragment.V2((AIProductDetailFragment) this.f13107b, (Boolean) obj);
                break;
            case 2:
                AISkuUSPropertiesProvider.AISkuANCPropertiesViewHolder.U((AISkuUSPropertiesProvider.AISkuANCPropertiesViewHolder) this.f13107b, (List) obj);
                break;
            default:
                TrackingFragment.J2((TrackingFragment) this.f13107b, (List) obj);
                break;
        }
    }
}
