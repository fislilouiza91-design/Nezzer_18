package com.aliexpress.android.home.base.lawfulpermission.kr;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import androidx.fragment.app.h0;
import androidx.lifecycle.z0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.droid.ripper.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.home.base.lawfulpermission.kr.PermissionListDialogKR;
import com.aliexpress.framework.base.AEBasicDialogFragment;
import com.aliexpress.module.push.service.IPushService;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import l40.a;
import l40.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/home/base/lawfulpermission/kr/PermissionListDialogKR;", "Lcom/aliexpress/framework/base/AEBasicDialogFragment;", "<init>", "()V", "biz-home-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PermissionListDialogKR extends AEBasicDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public RecyclerView g;

    @Nullable
    public Button h;

    public static void E2(PermissionListDialogKR permissionListDialogKR, Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1071109561")) {
            iSurgeon.surgeon$dispatch("-1071109561", new Object[]{permissionListDialogKR, context, view});
            return;
        }
        permissionListDialogKR.dismissAllowingStateLoss();
        IPushService serviceInstance = c.getServiceInstance(IPushService.class);
        if (serviceInstance == null) {
            return;
        }
        serviceInstance.showPushPermissionRequestDialog(context);
    }

    public final void onActivityCreated(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-54862355")) {
            iSurgeon.surgeon$dispatch("-54862355", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        final Context context = getContext();
        if (context == null) {
            return;
        }
        d dVar = (d) new z0(this).a(d.class);
        a aVar = new a(context);
        aVar.s(dVar.N0(context));
        RecyclerView recyclerView = this.g;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
        }
        RecyclerView recyclerView2 = this.g;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(aVar);
        }
        Button button = this.h;
        if (button == null) {
            return;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: m40.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PermissionListDialogKR.E2(this.a, context, view);
            }
        });
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1664017730")) {
            return (View) iSurgeon.surgeon$dispatch("-1664017730", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559542, viewGroup, false);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            h0.c(0, window);
        }
        this.g = viewInflate.findViewById(2131365385);
        this.h = (Button) viewInflate.findViewById(2131362577);
        return viewInflate;
    }

    public final void onResume() {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1588316099")) {
            iSurgeon.surgeon$dispatch("-1588316099", new Object[]{this});
            return;
        }
        super/*tf0.a*/.onResume();
        Dialog dialog = getDialog();
        WindowManager.LayoutParams attributes = (dialog == null || (window = dialog.getWindow()) == null) ? null : window.getAttributes();
        int i = com.aliexpress.service.utils.a.i(getContext()) - com.aliexpress.service.utils.a.a(getContext(), 48.0f);
        if (attributes != null) {
            attributes.width = i;
        }
        Dialog dialog2 = getDialog();
        Window window2 = dialog2 != null ? dialog2.getWindow() : null;
        if (window2 == null) {
            return;
        }
        window2.setAttributes(attributes);
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1321976289")) {
            iSurgeon.surgeon$dispatch("-1321976289", new Object[]{this, view, bundle});
            return;
        }
        i.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1139532815")) {
            iSurgeon2.surgeon$dispatch("1139532815", new Object[]{this});
        } else {
            ke.i.g("lawfulPermission", new HashMap());
        }
    }
}
