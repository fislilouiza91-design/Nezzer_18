package com.aliexpress.android.placeorder.ui.popup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.felin.optional.bottomsheet.BottomSheetLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.addon.anc.biz.components.checkout.ANCCheckoutVH;
import com.aliexpress.module.shippingmethod.v2.ui.view.CarrierInfoDialogItemView;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/PageErrorDialog;", "Lcom/aliexpress/android/placeorder/ui/popup/UseCouponDialogFragment;", "<init>", "()V", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PageErrorDialog extends UseCouponDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public DialogData l;

    public static void Q2(PageErrorDialog pageErrorDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1320940358")) {
            iSurgeon.surgeon$dispatch("1320940358", new Object[]{pageErrorDialog, view});
        } else {
            kotlin.jvm.internal.i.f(pageErrorDialog, "this$0");
            pageErrorDialog.dismiss();
        }
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment
    @NotNull
    public final View N2(@NotNull LayoutInflater layoutInflater) {
        List<DialogData.ActionBtn> actionBtns;
        DialogData.ActionBtn actionBtn;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-563301972")) {
            return (View) iSurgeon.surgeon$dispatch("-563301972", new Object[]{this, layoutInflater});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "mInflater");
        String title = null;
        View viewInflate = layoutInflater.inflate(2131559512, (ViewGroup) null);
        kotlin.jvm.internal.i.e(viewInflate, "mInflater.inflate(R.layo…_page_error_dialog, null)");
        RemoteImageView remoteImageViewFindViewById = viewInflate.findViewById(2131365844);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "errorInfoView.findViewById(R.id.riv_error_icon)");
        RemoteImageView remoteImageView = remoteImageViewFindViewById;
        View viewFindViewById = viewInflate.findViewById(2131367348);
        kotlin.jvm.internal.i.e(viewFindViewById, "errorInfoView.findViewById(R.id.tv_error_desc)");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(2131362505);
        kotlin.jvm.internal.i.e(viewFindViewById2, "errorInfoView.findViewById(R.id.btn_error_action)");
        Button button = (Button) viewFindViewById2;
        DialogData dialogData = this.l;
        remoteImageView.load(dialogData != null ? dialogData.getBgImgUrl() : null);
        textView.setText(dialogData != null ? dialogData.getContent() : null);
        if (dialogData != null && (actionBtns = dialogData.getActionBtns()) != null && (actionBtn = (DialogData.ActionBtn) y.J(0, actionBtns)) != null) {
            title = actionBtn.getTitle();
        }
        button.setText(title);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.placeorder.ui.popup.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        PageErrorDialog.Q2((PageErrorDialog) this, view);
                        break;
                    case 1:
                        CarrierInfoDialogItemView.a((CarrierInfoDialogItemView.a) this, view);
                        break;
                    default:
                        ANCCheckoutVH.VH.W((fi0.b) this, view);
                        break;
                }
            }
        });
        BottomSheetLayout bottomSheetLayoutO2 = O2();
        if (bottomSheetLayoutO2 != null) {
            bottomSheetLayoutO2.setInterceptContentTouch(false);
        }
        setCancelable(false);
        return viewInflate;
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment
    @NotNull
    public final String P2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-843052580") ? (String) iSurgeon.surgeon$dispatch("-843052580", new Object[]{this}) : InitSecurityBridge.BLANK_STRING;
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment, com.aliexpress.android.placeorder.ui.popup.POBaseDialogFragment
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1027375465")) {
            iSurgeon.surgeon$dispatch("1027375465", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setStyle(1, 2131952269);
        try {
            Bundle arguments = getArguments();
            Serializable serializable = arguments != null ? arguments.getSerializable("floatFragDataKey") : null;
            this.l = serializable instanceof DialogData ? (DialogData) serializable : null;
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
