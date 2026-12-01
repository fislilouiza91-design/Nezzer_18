package com.alibaba.aliexpress.res.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.aliexpress.framework.base.AEBasicDialogFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kv1.l;
import nf.b;
import nf.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alibaba/aliexpress/res/widget/dialog/ResultDialog;", "Lcom/aliexpress/framework/base/AEBasicDialogFragment;", "<init>", "()V", "DialogStatus", "res-common_release"}, k = 1, mv = {1, 4, 2})
public final class ResultDialog extends AEBasicDialogFragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public DialogStatus f10136g = DialogStatus.FALSE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public String f10137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public String f10138i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public String f10139j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public l<? super DialogStatus, kotlin.l> f10140k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ImageView f10141l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public TextView f10142m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TextView f10143n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TextView f10144o;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/aliexpress/res/widget/dialog/ResultDialog$DialogStatus;", "", "(Ljava/lang/String;I)V", "SUCCESS", "FALSE", "NOTICE", "res-common_release"}, k = 1, mv = {1, 4, 2})
    public enum DialogStatus {
        SUCCESS,
        FALSE,
        NOTICE
    }

    public final void E2(@NotNull DialogStatus dialogStatus) {
        i.f(dialogStatus, "<set-?>");
        this.f10136g = dialogStatus;
    }

    @Override // tf0.a, androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, 2131951682);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        i.f(inflater, "inflater");
        View view = inflater.inflate(2131559759, viewGroup, false);
        i.e(view, "view");
        View viewFindViewById = view.findViewById(2131364263);
        i.e(viewFindViewById, "view.findViewById(R.id.iv_icon)");
        this.f10141l = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131367211);
        i.e(viewFindViewById2, "view.findViewById(R.id.tv_content)");
        this.f10142m = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131366984);
        i.e(viewFindViewById3, "view.findViewById(R.id.tv_action)");
        this.f10143n = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(2131368062);
        i.e(viewFindViewById4, "view.findViewById(R.id.tv_title)");
        this.f10144o = (TextView) viewFindViewById4;
        Context context = getContext();
        if (context == null) {
            return view;
        }
        int i12 = b.f62880a[this.f10136g.ordinal()];
        if (i12 == 1) {
            ImageView imageView = this.f10141l;
            if (imageView == null) {
                i.o("ivIcon");
                throw null;
            }
            imageView.setBackground(context.getResources().getDrawable(2131232432, null));
        } else if (i12 == 2) {
            ImageView imageView2 = this.f10141l;
            if (imageView2 == null) {
                i.o("ivIcon");
                throw null;
            }
            imageView2.setBackground(context.getResources().getDrawable(2131232336, null));
        } else if (i12 == 3) {
            ImageView imageView3 = this.f10141l;
            if (imageView3 == null) {
                i.o("ivIcon");
                throw null;
            }
            imageView3.setBackground(context.getResources().getDrawable(2131232508, null));
        }
        TextView textView = this.f10142m;
        if (textView == null) {
            i.o("tvContent");
            throw null;
        }
        textView.setText(this.f10137h);
        TextView textView2 = this.f10143n;
        if (textView2 == null) {
            i.o("tvAction");
            throw null;
        }
        textView2.setText(this.f10138i);
        TextView textView3 = this.f10144o;
        if (textView3 == null) {
            i.o("tvTitle");
            throw null;
        }
        textView3.setText(this.f10139j);
        TextView textView4 = this.f10143n;
        if (textView4 != null) {
            textView4.setOnClickListener(new c(this));
            return view;
        }
        i.o("tvAction");
        throw null;
    }

    @Override // com.aliexpress.framework.base.AEBasicDialogFragment, androidx.fragment.app.n, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@Nullable DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        l<? super DialogStatus, kotlin.l> lVar = this.f10140k;
        if (lVar != null) {
            lVar.invoke(this.f10136g);
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        if (window != null) {
            window.setGravity(17);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(true);
        }
        if (attributes != null) {
            attributes.width = -1;
        }
        if (attributes != null) {
            attributes.height = -2;
        }
        if (window != null) {
            window.setAttributes(attributes);
        }
    }
}
