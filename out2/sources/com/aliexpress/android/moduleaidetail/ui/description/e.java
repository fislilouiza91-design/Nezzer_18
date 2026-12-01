package com.aliexpress.android.moduleaidetail.ui.description;

import android.view.View;
import com.aliexpress.android.moduleaidetail.ui.picview.AIPicViewFragment;
import com.aliexpress.sky.user.ui.fragments.SkyDetainUserDialogFragmentV2;
import com.aliexpress.sky.user.widgets.SkyEditTextForPhone;
import com.aliexpress.w.library.widget.BonusAndCardTooBar;
import com.facebook.FacebookButtonBase;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                AIGuideView.a((AIGuideView$bind$clickAction$1) obj, view);
                break;
            case 1:
                SkyEditTextForPhone.a((SkyEditTextForPhone) obj, view);
                break;
            case 2:
                BonusAndCardTooBar.d((BonusAndCardTooBar) obj, view);
                break;
            case 3:
                FacebookButtonBase facebookButtonBase = (FacebookButtonBase) obj;
                int i = FacebookButtonBase.i;
                if (!dh1.a.b(FacebookButtonBase.class)) {
                    try {
                        kotlin.jvm.internal.i.f(facebookButtonBase, "this$0");
                        facebookButtonBase.logButtonTapped(facebookButtonBase.getContext());
                        View.OnClickListener onClickListener = facebookButtonBase.d;
                        if (onClickListener != null) {
                            onClickListener.onClick(view);
                        } else {
                            View.OnClickListener onClickListener2 = facebookButtonBase.c;
                            if (onClickListener2 != null) {
                                onClickListener2.onClick(view);
                            }
                        }
                    } catch (Throwable th) {
                        dh1.a.a(FacebookButtonBase.class, th);
                        return;
                    }
                    break;
                }
                break;
            case 4:
                AIPicViewFragment.F2((AIPicViewFragment) obj, view);
                break;
            case 5:
                SkyDetainUserDialogFragmentV2.E2((SkyDetainUserDialogFragmentV2) obj, view);
                break;
            case 6:
                vu.c.a((vu.c) obj, view);
                break;
            default:
                zg.d.E2((zg.d) obj, view);
                break;
        }
    }
}
