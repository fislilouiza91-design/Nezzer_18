package androidx.credentials.playservices;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.lazada.msg.ui.component.bottomquickreply.QuickReplyListActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class f implements xi1.d, g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f2152a;

    public /* synthetic */ f(Object obj) {
        this.f2152a = obj;
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        int i10 = QuickReplyListActivity.e;
        QuickReplyListActivity quickReplyListActivity = (QuickReplyListActivity) this.f2152a;
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), windowInsetsCompat.f1911a.f(2).f14918d);
        quickReplyListActivity.a.setClipToPadding(false);
        return windowInsetsCompat;
    }

    public void onFailure(Exception exc) {
        HiddenActivity.handleCreatePublicKeyCredential$lambda$2$lambda$1((HiddenActivity) this.f2152a, exc);
    }
}
