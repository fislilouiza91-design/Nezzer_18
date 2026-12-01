package k61;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.moduleaisku.ui.component.desc.AISkuEUUSDescriptionTitleCreator;
import com.aliexpress.module.cart.biz.components.beans.TagInfo;
import com.aliexpress.sky.user.PasskeyDebugToolActivity;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f57547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f57548c;

    public /* synthetic */ a(Object obj, Object obj2, int i12) {
        this.f57546a = i12;
        this.f57547b = obj;
        this.f57548c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f57546a) {
            case 0:
                PasskeyDebugToolActivity.l((HashMap) this.f57547b, (PasskeyDebugToolActivity) this.f57548c, view);
                break;
            case 1:
                AISkuEUUSDescriptionTitleCreator.AISkuAncEUUSItemDescriptionViewHolder.X((AISkuEUUSDescriptionTitleCreator.AISkuAncEUUSItemDescriptionViewHolder) this.f57547b, (JSONObject) this.f57548c, view);
                break;
            default:
                ol0.m.e((ViewGroup) this.f57547b, (TagInfo) this.f57548c, view);
                break;
        }
    }
}
