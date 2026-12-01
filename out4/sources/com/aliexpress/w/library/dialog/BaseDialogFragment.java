package com.aliexpress.w.library.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicDialogFragment;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/dialog/BaseDialogFragment;", "Lcom/aliexpress/framework/base/AEBasicDialogFragment;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class BaseDialogFragment extends AEBasicDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public abstract void E2(@NotNull View view);

    public abstract int F2();

    public abstract void G2();

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1399103265")) {
            iSurgeon.surgeon$dispatch("1399103265", new Object[]{this, bundle});
        } else {
            super/*tf0.a*/.onCreate(bundle);
            setStyle(1, 2131951691);
        }
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-70317629")) {
            return (View) iSurgeon.surgeon$dispatch("-70317629", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(F2(), viewGroup, false);
        i.e(viewInflate, AKPopConfig.ATTACH_MODE_VIEW);
        E2(viewInflate);
        G2();
        return viewInflate;
    }

    public void onStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-210726215")) {
            iSurgeon.surgeon$dispatch("-210726215", new Object[]{this});
            return;
        }
        super/*androidx.fragment.app.n*/.onStart();
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        if (attributes != null) {
            attributes.width = -1;
        }
        if (attributes != null) {
            attributes.height = -2;
        }
        if (window == null) {
            return;
        }
        window.setAttributes(attributes);
    }
}
