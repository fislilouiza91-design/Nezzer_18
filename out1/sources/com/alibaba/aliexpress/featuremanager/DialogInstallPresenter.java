package com.alibaba.aliexpress.featuremanager;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import com.aliexpress.framework.AlgBaseActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alibaba/aliexpress/featuremanager/DialogInstallPresenter;", "Lcom/alibaba/aliexpress/featuremanager/AbsFeatureInstallPresenter;", "feature-manager_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class DialogInstallPresenter extends AbsFeatureInstallPresenter {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public ProgressDialog f7618g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public Integer f7619h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public AlertDialog f7620i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public s f7621j;

    @Override // com.alibaba.aliexpress.featuremanager.AbsFeatureInstallPresenter, com.alibaba.aliexpress.featuremanager.h
    public final void d(@NotNull s sVar, @NotNull Exception exc) {
        kotlin.jvm.internal.i.f(sVar, "request");
        super.d(sVar, exc);
        n(sVar, k(sVar, exc));
    }

    @Override // com.alibaba.aliexpress.featuremanager.AbsFeatureInstallPresenter
    public final void h(@NotNull s sVar, @NotNull com.google.android.play.core.splitinstall.d dVar) {
        kotlin.jvm.internal.i.f(sVar, "request");
        kotlin.jvm.internal.i.f(dVar, "state");
        super.h(sVar, dVar);
        switch (dVar.h()) {
            case 1:
            case 2:
            case 3:
            case 4:
                int i10 = (int) dVar.i();
                int iA = i10 != 0 ? (int) ((dVar.a() / i10) * 100) : 0;
                final int iG = dVar.g();
                ProgressDialog progressDialog = this.f7618g;
                if (progressDialog == null) {
                    progressDialog = new ProgressDialog(this.f7612a);
                    progressDialog.setIndeterminate(false);
                    progressDialog.setCancelable(false);
                    progressDialog.setProgressStyle(1);
                    this.f7618g = progressDialog;
                }
                if (this.f7619h.intValue() != iG) {
                    this.f7619h = Integer.valueOf(iG);
                    progressDialog.setButton(-2, f(2131887146), new DialogInterface.OnClickListener() { // from class: com.alibaba.aliexpress.featuremanager.e
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i11) {
                            DialogInstallPresenter dialogInstallPresenter = this.f7652a;
                            kotlin.jvm.internal.i.f(dialogInstallPresenter, "this$0");
                            dialogInstallPresenter.e().g().a(iG);
                            ProgressDialog progressDialog2 = dialogInstallPresenter.f7618g;
                            if (progressDialog2 == null) {
                                return;
                            }
                            if (dialogInstallPresenter.m()) {
                                progressDialog2.dismiss();
                            }
                            dialogInstallPresenter.f7618g = null;
                        }
                    });
                }
                progressDialog.setMessage(j(dVar.h(), sVar));
                progressDialog.setMax(100);
                progressDialog.setProgress(iA);
                if (!progressDialog.isShowing() && m()) {
                    progressDialog.show();
                    break;
                }
                break;
            case 5:
                ProgressDialog progressDialog2 = this.f7618g;
                if (progressDialog2 != null) {
                    if (m()) {
                        progressDialog2.dismiss();
                    }
                    this.f7618g = null;
                    break;
                }
                break;
            case 6:
                n(sVar, a0.c(dVar.h()) + ':' + a0.a(dVar.c()));
                break;
            case 7:
                ProgressDialog progressDialog3 = this.f7618g;
                if (progressDialog3 != null) {
                    if (m()) {
                        progressDialog3.dismiss();
                    }
                    this.f7618g = null;
                    break;
                }
                break;
        }
    }

    public final boolean m() {
        AlgBaseActivity algBaseActivity = this.f7612a;
        return (algBaseActivity.isDestroyed() || algBaseActivity.isFinishing()) ? false : true;
    }

    public final void n(final s sVar, String str) {
        ProgressDialog progressDialog = this.f7618g;
        if (progressDialog != null) {
            if (m()) {
                progressDialog.dismiss();
            }
            this.f7618g = null;
        }
        AlertDialog alertDialogCreate = this.f7620i;
        if (alertDialogCreate == null) {
            alertDialogCreate = new AlertDialog.Builder(this.f7612a).setNeutralButton(2131890567, new DialogInterface.OnClickListener() { // from class: com.alibaba.aliexpress.featuremanager.a
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    DialogInstallPresenter dialogInstallPresenter = this.f7646a;
                    kotlin.jvm.internal.i.f(dialogInstallPresenter, "this$0");
                    s sVar2 = sVar;
                    kotlin.jvm.internal.i.f(sVar2, "$request");
                    dialogInstallPresenter.e().d(sVar2);
                    kotlin.jvm.internal.i.e(dialogInterface, "dlg");
                    if (dialogInstallPresenter.m()) {
                        dialogInterface.dismiss();
                    }
                }
            }).setPositiveButton(2131889876, new DialogInterface.OnClickListener() { // from class: com.alibaba.aliexpress.featuremanager.b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    DialogInstallPresenter dialogInstallPresenter = this.f7648a;
                    kotlin.jvm.internal.i.f(dialogInstallPresenter, "this$0");
                    kotlin.jvm.internal.i.e(dialogInterface, "dlg");
                    if (dialogInstallPresenter.m()) {
                        dialogInterface.dismiss();
                    }
                }
            }).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.alibaba.aliexpress.featuremanager.c
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    DialogInstallPresenter dialogInstallPresenter = this.f7649a;
                    kotlin.jvm.internal.i.f(dialogInstallPresenter, "this$0");
                    dialogInstallPresenter.f7620i = null;
                }
            }).create();
            this.f7620i = alertDialogCreate;
        }
        if (!kotlin.jvm.internal.i.a(this.f7621j, sVar)) {
            this.f7621j = sVar;
            alertDialogCreate.setButton(-3, f(2131890567), new DialogInterface.OnClickListener() { // from class: com.alibaba.aliexpress.featuremanager.d
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    DialogInstallPresenter dialogInstallPresenter = this.f7650a;
                    kotlin.jvm.internal.i.f(dialogInstallPresenter, "this$0");
                    s sVar2 = sVar;
                    kotlin.jvm.internal.i.f(sVar2, "$request");
                    dialogInstallPresenter.e().d(sVar2);
                    kotlin.jvm.internal.i.e(dialogInterface, "dlg");
                    if (dialogInstallPresenter.m()) {
                        dialogInterface.dismiss();
                    }
                }
            });
        }
        kotlin.jvm.internal.i.e(alertDialogCreate, "dialog");
        alertDialogCreate.setMessage(str);
        if (alertDialogCreate.isShowing() || !m()) {
            return;
        }
        alertDialogCreate.show();
    }
}
