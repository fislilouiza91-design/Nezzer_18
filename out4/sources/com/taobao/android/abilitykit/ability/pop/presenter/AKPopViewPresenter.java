package com.taobao.android.abilitykit.ability.pop.presenter;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import com.taobao.android.abilitykit.AKUIAbilityRuntimeContext;
import com.taobao.android.abilitykit.ability.pop.model.AKPopParams;
import com.taobao.android.abilitykit.utils.KeyHooker;
import com.taobao.android.tcrash.config.Constants;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J;\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0007R$\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/taobao/android/abilitykit/ability/pop/presenter/AKPopViewPresenter;", "Lcom/taobao/android/abilitykit/ability/pop/model/AKPopParams;", "PARAMS", "Lcom/taobao/android/abilitykit/AKUIAbilityRuntimeContext;", Constants.CONTEXT, "Lcom/taobao/android/abilitykit/ability/pop/presenter/AKBasePopPresenter;", "<init>", "()V", "params", "Landroid/view/View;", ProtocolConst.KEY_CONTAINER, "viewRoot", "viewAttachTo", "Lcom/taobao/android/abilitykit/ability/pop/presenter/IAKPopPresenter$IAkPopDismissListener;", "listener", "Lkotlin/l;", "doShow", "(Lcom/taobao/android/abilitykit/ability/pop/model/AKPopParams;Landroid/view/View;Landroid/view/View;Landroid/view/View;Lcom/taobao/android/abilitykit/ability/pop/presenter/IAKPopPresenter$IAkPopDismissListener;)V", "doDismiss", "mContainerView", "Landroid/view/View;", "getMContainerView", "()Landroid/view/View;", "setMContainerView", "(Landroid/view/View;)V", "Lcom/taobao/android/abilitykit/utils/KeyHooker;", "mHooker", "Lcom/taobao/android/abilitykit/utils/KeyHooker;", "getMHooker", "()Lcom/taobao/android/abilitykit/utils/KeyHooker;", "setMHooker", "(Lcom/taobao/android/abilitykit/utils/KeyHooker;)V", "", "mDismissed", "Z", "getMDismissed", "()Z", "setMDismissed", "(Z)V", "ability_kit_release"}, k = 1, mv = {1, 4, 0})
public final class AKPopViewPresenter<PARAMS extends AKPopParams, CONTEXT extends AKUIAbilityRuntimeContext> extends AKBasePopPresenter<PARAMS, CONTEXT> {

    @Nullable
    private View mContainerView;
    private boolean mDismissed;

    @Nullable
    private KeyHooker mHooker;

    @Override // com.taobao.android.abilitykit.ability.pop.presenter.AKBasePopPresenter
    public void doDismiss() {
        View view = this.mContainerView;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (!(parent instanceof ViewGroup)) {
                parent = null;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
        }
        KeyHooker keyHooker = this.mHooker;
        if (keyHooker != null) {
            keyHooker.stop();
        }
        this.mDismissed = true;
        doOnDismiss();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @Override // com.taobao.android.abilitykit.ability.pop.presenter.AKBasePopPresenter
    public void doShow(@NotNull PARAMS params, @NotNull final View container, @Nullable View viewRoot, @Nullable View viewAttachTo, @NotNull IAKPopPresenter.IAkPopDismissListener listener) throws TypeCastException {
        i.g(params, "params");
        i.g(container, ProtocolConst.KEY_CONTAINER);
        i.g(listener, "listener");
        if (this.mDismissed) {
            return;
        }
        Context mContext = getMContext();
        if (!(mContext instanceof Activity)) {
            mContext = null;
        }
        Activity activity = (Activity) mContext;
        if (activity != null) {
            this.mContainerView = container;
            activity.addContentView(container, new ViewGroup.LayoutParams(-1, -1));
            Window window = activity.getWindow();
            i.b(window, "activity.window");
            KeyHooker keyHooker = new KeyHooker(window, new KeyHooker.IKeyListener() { // from class: com.taobao.android.abilitykit.ability.pop.presenter.AKPopViewPresenter$doShow$$inlined$let$lambda$1
                @Override // com.taobao.android.abilitykit.utils.KeyHooker.IKeyListener
                public boolean dispatchKeyEvent(@NotNull KeyEvent e) {
                    i.g(e, "e");
                    if (e.getKeyCode() != 4) {
                        return false;
                    }
                    if (e.getAction() == 1) {
                        this.this$0.dismiss(null, true);
                    }
                    return true;
                }
            });
            keyHooker.startListening();
            this.mHooker = keyHooker;
        }
    }

    @Nullable
    public final View getMContainerView() {
        return this.mContainerView;
    }

    public final boolean getMDismissed() {
        return this.mDismissed;
    }

    @Nullable
    public final KeyHooker getMHooker() {
        return this.mHooker;
    }

    public final void setMContainerView(@Nullable View view) {
        this.mContainerView = view;
    }

    public final void setMDismissed(boolean z) {
        this.mDismissed = z;
    }

    public final void setMHooker(@Nullable KeyHooker keyHooker) {
        this.mHooker = keyHooker;
    }
}
