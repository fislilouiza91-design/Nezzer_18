package com.aliexpress.android.aeaicart.ui.dialog;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.beans.ContentItem;
import com.aliexpress.android.aeaicart.ui.dialog.beans.DialogBean;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @Nullable
    public final DialogBean b;

    public static final class a implements ou.f.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ ou.f a;

        public a(ou.f fVar) {
            this.a = fVar;
        }

        @Override // ou.f.b
        public final void a(int i, @NotNull ou.f.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1904018270")) {
                iSurgeon.surgeon$dispatch("-1904018270", new Object[]{this, Integer.valueOf(i), aVar});
            } else {
                this.a.c();
            }
        }
    }

    public d(@NotNull Context context, @Nullable DialogBean dialogBean) {
        kotlin.jvm.internal.i.f(context, "ctx");
        this.a = context;
        this.b = dialogBean;
    }

    public final void a() {
        FragmentManager supportFragmentManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1796922362")) {
            iSurgeon.surgeon$dispatch("-1796922362", new Object[]{this});
            return;
        }
        DialogBean dialogBean = this.b;
        if (dialogBean == null) {
            return;
        }
        AppCompatActivity appCompatActivity = this.a;
        AppCompatActivity appCompatActivity2 = appCompatActivity instanceof AppCompatActivity ? appCompatActivity : null;
        if (appCompatActivity2 == null || appCompatActivity2.isFinishing() || appCompatActivity2.isDestroyed()) {
            return;
        }
        List<ContentItem> list = dialogBean.content;
        if (list == null || list.isEmpty()) {
            ou.f fVarK = ou.f.k(new ou.f(appCompatActivity2).o(dialogBean.tittle), dialogBean.contentText);
            ou.f fVarI = fVarK.i(true);
            String string = dialogBean.buttonText;
            if (string == null) {
                string = appCompatActivity2.getString(2131888178);
            }
            String str = dialogBean.buttonColor;
            if (str == null) {
                str = "#191919";
            }
            fVarI.l(kotlin.collections.q.b(new ou.f.a(string, str, 4)), new a(fVarK)).p();
            return;
        }
        TaxInfoDialog taxInfoDialog = new TaxInfoDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("dialogData", dialogBean);
        taxInfoDialog.setArguments(bundle);
        AppCompatActivity appCompatActivityF = kb0.a.c().f();
        AppCompatActivity appCompatActivity3 = appCompatActivityF instanceof AppCompatActivity ? appCompatActivityF : null;
        if (appCompatActivity3 == null || (supportFragmentManager = appCompatActivity3.getSupportFragmentManager()) == null) {
            return;
        }
        taxInfoDialog.show(supportFragmentManager, "taxDialog" + dialogBean.hashCode());
    }
}
