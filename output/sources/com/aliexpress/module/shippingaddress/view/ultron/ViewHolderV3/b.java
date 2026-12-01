package com.aliexpress.module.shippingaddress.view.ultron.ViewHolderV3;

import android.app.Activity;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class b extends qe0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements View.OnFocusChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final View.OnFocusChangeListener f36738a;

        public a(View.OnFocusChangeListener onFocusChangeListener) {
            this.f36738a = onFocusChangeListener;
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1353683385")) {
                iSurgeon.surgeon$dispatch("-1353683385", new Object[]{this, view, Boolean.valueOf(z12)});
                return;
            }
            if (z12) {
                b.this.k();
            }
            View.OnFocusChangeListener onFocusChangeListener = this.f36738a;
            if (onFocusChangeListener == null || onFocusChangeListener == this) {
                return;
            }
            onFocusChangeListener.onFocusChange(view, z12);
        }
    }

    public final void g(EditText editText) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1035510500")) {
            iSurgeon.surgeon$dispatch("-1035510500", new Object[]{this, editText});
        } else {
            if (editText == null) {
                return;
            }
            editText.setOnFocusChangeListener(new a(editText.getOnFocusChangeListener()));
        }
    }

    public final Activity h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "724309791")) {
            return (Activity) iSurgeon.surgeon$dispatch("724309791", new Object[]{this});
        }
        ke0.c cVar = this.f66406a;
        if (cVar.getContext() instanceof Activity) {
            return (Activity) cVar.getContext();
        }
        return null;
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-984607313")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-984607313", new Object[]{this})).booleanValue();
        }
        Activity activityH = h();
        if (activityH != null && (activityH instanceof AEBasicActivity)) {
            return ((AEBasicActivity) activityH).isAlive();
        }
        return false;
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1744311529")) {
            iSurgeon.surgeon$dispatch("1744311529", new Object[]{this});
        } else {
            pe0.c.f65598a.b(t01.h.f68673c.a(), this.f66406a, this.f66408c, null);
        }
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1039517082")) {
            iSurgeon.surgeon$dispatch("1039517082", new Object[]{this});
        } else {
            pe0.c.f65598a.b(t01.i.f68674c.a(), this.f66406a, this.f66408c, null);
        }
    }
}
