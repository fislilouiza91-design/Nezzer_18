package com.aliexpress.android.moduleaidetail.ui.description;

import android.view.View;
import com.aliexpress.android.moduleaidetail.ui.picview.AIPicViewFragment;
import com.aliexpress.sky.user.ui.fragments.SkyDetainUserDialogFragmentV2;
import com.aliexpress.sky.user.widgets.SkyEditTextForPhone;
import com.aliexpress.w.library.widget.BonusAndCardTooBar;
import com.facebook.FacebookButtonBase;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21308b;

    public /* synthetic */ e(Object obj, int i12) {
        this.f21307a = i12;
        this.f21308b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f21308b;
        switch (this.f21307a) {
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
                FacebookButtonBase this$0 = (FacebookButtonBase) obj;
                int i12 = FacebookButtonBase.f42264i;
                if (!dh1.a.b(FacebookButtonBase.class)) {
                    try {
                        kotlin.jvm.internal.i.f(this$0, "this$0");
                        this$0.logButtonTapped(this$0.getContext());
                        View.OnClickListener onClickListener = this$0.f42268d;
                        if (onClickListener != null) {
                            onClickListener.onClick(view);
                        } else {
                            View.OnClickListener onClickListener2 = this$0.f42267c;
                            if (onClickListener2 != null) {
                                onClickListener2.onClick(view);
                            }
                        }
                    } catch (Throwable th2) {
                        dh1.a.a(FacebookButtonBase.class, th2);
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
