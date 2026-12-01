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
import com.alibaba.global.verifysdk.widget.CodeInputView;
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
    public DialogStatus f8029g = DialogStatus.FALSE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public String f8030h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public String f8031i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public String f8032j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public l<? super DialogStatus, kotlin.l> f8033k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ImageView f8034l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public TextView f8035m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TextView f8036n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TextView f8037o;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/aliexpress/res/widget/dialog/ResultDialog$DialogStatus;", CodeInputView.EMPTY_TEXT, "(Ljava/lang/String;I)V", "SUCCESS", "FALSE", "NOTICE", "res-common_release"}, k = 1, mv = {1, 4, 2})
    public enum DialogStatus {
        SUCCESS,
        FALSE,
        NOTICE
    }

    public final void E2(@NotNull DialogStatus dialogStatus) {
        i.f(dialogStatus, "<set-?>");
        this.f8029g = dialogStatus;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onCreate(@Nullable Bundle bundle) {
        super/*tf0.a*/.onCreate(bundle);
        setStyle(1, 2131951682);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559759, viewGroup, false);
        i.e(viewInflate, "view");
        View viewFindViewById = viewInflate.findViewById(2131364263);
        i.e(viewFindViewById, "view.findViewById(R.id.iv_icon)");
        this.f8034l = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(2131367211);
        i.e(viewFindViewById2, "view.findViewById(R.id.tv_content)");
        this.f8035m = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(2131366984);
        i.e(viewFindViewById3, "view.findViewById(R.id.tv_action)");
        this.f8036n = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(2131368062);
        i.e(viewFindViewById4, "view.findViewById(R.id.tv_title)");
        this.f8037o = (TextView) viewFindViewById4;
        Context context = getContext();
        if (context == null) {
            return viewInflate;
        }
        int i10 = b.f14886a[this.f8029g.ordinal()];
        if (i10 == 1) {
            ImageView imageView = this.f8034l;
            if (imageView == null) {
                i.o("ivIcon");
                throw null;
            }
            imageView.setBackground(context.getResources().getDrawable(2131232432, null));
        } else if (i10 == 2) {
            ImageView imageView2 = this.f8034l;
            if (imageView2 == null) {
                i.o("ivIcon");
                throw null;
            }
            imageView2.setBackground(context.getResources().getDrawable(2131232336, null));
        } else if (i10 == 3) {
            ImageView imageView3 = this.f8034l;
            if (imageView3 == null) {
                i.o("ivIcon");
                throw null;
            }
            imageView3.setBackground(context.getResources().getDrawable(2131232508, null));
        }
        TextView textView = this.f8035m;
        if (textView == null) {
            i.o("tvContent");
            throw null;
        }
        textView.setText(this.f8030h);
        TextView textView2 = this.f8036n;
        if (textView2 == null) {
            i.o("tvAction");
            throw null;
        }
        textView2.setText(this.f8031i);
        TextView textView3 = this.f8037o;
        if (textView3 == null) {
            i.o("tvTitle");
            throw null;
        }
        textView3.setText(this.f8032j);
        TextView textView4 = this.f8036n;
        if (textView4 != null) {
            textView4.setOnClickListener(new c(this));
            return viewInflate;
        }
        i.o("tvAction");
        throw null;
    }

    public final void onDismiss(@Nullable DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        l<? super DialogStatus, kotlin.l> lVar = this.f8033k;
        if (lVar != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onStart() {
        super/*androidx.fragment.app.n*/.onStart();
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
