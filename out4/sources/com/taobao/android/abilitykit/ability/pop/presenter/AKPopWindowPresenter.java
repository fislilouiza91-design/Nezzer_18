package com.taobao.android.abilitykit.ability.pop.presenter;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import com.taobao.android.abilitykit.AKUIAbilityRuntimeContext;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import com.taobao.android.abilitykit.ability.pop.model.AKPopParams;
import com.taobao.android.tcrash.config.Constants;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u0016*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005:\u0001\u0016B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J;\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0007R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/taobao/android/abilitykit/ability/pop/presenter/AKPopWindowPresenter;", "Lcom/taobao/android/abilitykit/ability/pop/model/AKPopParams;", "PARAMS", "Lcom/taobao/android/abilitykit/AKUIAbilityRuntimeContext;", Constants.CONTEXT, "Lcom/taobao/android/abilitykit/ability/pop/presenter/AKBasePopPresenter;", "<init>", "()V", "params", "Landroid/view/View;", ProtocolConst.KEY_CONTAINER, "viewRoot", "viewAttachTo", "Lcom/taobao/android/abilitykit/ability/pop/presenter/IAKPopPresenter$IAkPopDismissListener;", "listener", "Lkotlin/l;", "doShow", "(Lcom/taobao/android/abilitykit/ability/pop/model/AKPopParams;Landroid/view/View;Landroid/view/View;Landroid/view/View;Lcom/taobao/android/abilitykit/ability/pop/presenter/IAKPopPresenter$IAkPopDismissListener;)V", "doDismiss", "Landroid/widget/PopupWindow;", "mPopupWindow", "Landroid/widget/PopupWindow;", "Companion", "ability_kit_release"}, k = 1, mv = {1, 4, 0})
public final class AKPopWindowPresenter<PARAMS extends AKPopParams, CONTEXT extends AKUIAbilityRuntimeContext> extends AKBasePopPresenter<PARAMS, CONTEXT> {
    private static final String TAG = "AKPopMgr";
    private PopupWindow mPopupWindow;

    @Override // com.taobao.android.abilitykit.ability.pop.presenter.AKBasePopPresenter
    public void doDismiss() {
        PopupWindow popupWindow = this.mPopupWindow;
        if (popupWindow != null) {
            if (popupWindow == null) {
                i.m();
                throw null;
            }
            if (!popupWindow.isShowing()) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.android.abilitykit.ability.pop.presenter.AKPopWindowPresenter.doDismiss.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        PopupWindow popupWindow2 = AKPopWindowPresenter.this.mPopupWindow;
                        if (popupWindow2 != null) {
                            popupWindow2.dismiss();
                        }
                    }
                });
                return;
            }
            PopupWindow popupWindow2 = this.mPopupWindow;
            if (popupWindow2 != null) {
                popupWindow2.dismiss();
            } else {
                i.m();
                throw null;
            }
        }
    }

    @Override // com.taobao.android.abilitykit.ability.pop.presenter.AKBasePopPresenter
    public void doShow(@NotNull final PARAMS params, @NotNull final View container, @Nullable final View viewRoot, @Nullable final View viewAttachTo, @NotNull IAKPopPresenter.IAkPopDismissListener listener) {
        Window window;
        View decorView;
        i.g(params, "params");
        i.g(container, ProtocolConst.KEY_CONTAINER);
        i.g(listener, "listener");
        PopupWindow popupWindow = new PopupWindow(getMContext());
        popupWindow.setFocusable(true);
        popupWindow.setOutsideTouchable(true);
        popupWindow.setBackgroundDrawable(null);
        AKPopConfig aKPopConfig = params.popConfig;
        i.b(aKPopConfig, "params.popConfig");
        if (aKPopConfig.getAutoKeyboard()) {
            popupWindow.setSoftInputMode(16);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        popupWindow.setWidth(-1);
        popupWindow.setHeight(-1);
        FrameLayout frameLayout = new FrameLayout(getMContext());
        frameLayout.addView(container, layoutParams);
        popupWindow.setContentView(frameLayout);
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.taobao.android.abilitykit.ability.pop.presenter.AKPopWindowPresenter$doShow$$inlined$apply$lambda$1
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                this.this$0.doOnDismiss();
            }
        });
        try {
            if (viewAttachTo != null) {
                popupWindow.showAsDropDown(viewAttachTo);
            } else {
                Context mContext = getMContext();
                if (!(mContext instanceof Activity)) {
                    mContext = null;
                }
                Activity activity = (Activity) mContext;
                popupWindow.showAtLocation((activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) ? viewRoot : decorView, 0, 0, 0);
            }
        } catch (Exception unused) {
            this.mPopupWindow = null;
            dismiss(null, false);
        }
        this.mPopupWindow = popupWindow;
    }
}
