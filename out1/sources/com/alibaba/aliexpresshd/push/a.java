package com.alibaba.aliexpresshd.push;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.aliexpresshd.push.pojo.NotificationSettingResultV1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends androidx.fragment.app.n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f8745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f8746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f8747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ManageEDMsubscriptionsFragment f8748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ImageView f8749e;

    /* JADX INFO: renamed from: com.alibaba.aliexpresshd.push.a$a, reason: collision with other inner class name */
    public class ViewOnClickListenerC0077a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public ViewOnClickListenerC0077a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-493443696")) {
                iSurgeon.surgeon$dispatch("-493443696", new Object[]{this, view});
                return;
            }
            a aVar = a.this;
            aVar.E2();
            aVar.dismiss();
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1791419759")) {
                iSurgeon.surgeon$dispatch("1791419759", new Object[]{this, view});
                return;
            }
            a aVar = a.this;
            aVar.E2();
            aVar.dismiss();
        }
    }

    public class c implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-218684082")) {
                iSurgeon.surgeon$dispatch("-218684082", new Object[]{this, view});
                return;
            }
            a aVar = a.this;
            aVar.f8748d.E2(aVar.f8747c, "N");
            aVar.dismiss();
        }
    }

    public final void E2() {
        ManageEDMsubscriptionsFragment manageEDMsubscriptionsFragment = this.f8748d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1003550506")) {
            iSurgeon.surgeon$dispatch("-1003550506", new Object[]{this});
            return;
        }
        try {
            ManageEDMsubscriptionsFragment.b bVar = (ManageEDMsubscriptionsFragment.b) manageEDMsubscriptionsFragment.f8635b.getChildAt(manageEDMsubscriptionsFragment.f8639f).getTag();
            ArrayList<NotificationSettingResultV1.DataList> arrayList = manageEDMsubscriptionsFragment.f8634a;
            if (arrayList != null) {
                int size = arrayList.size();
                int i10 = manageEDMsubscriptionsFragment.f8639f;
                if (size >= i10) {
                    if ("Y".equals(manageEDMsubscriptionsFragment.f8634a.get(i10).subscribeStatus)) {
                        bVar.f8649b.setChecked(true);
                    } else if ("N".equals(manageEDMsubscriptionsFragment.f8634a.get(manageEDMsubscriptionsFragment.f8639f).subscribeStatus)) {
                        bVar.f8649b.setChecked(false);
                    }
                }
            }
        } catch (Exception e10) {
            eu0.i.a("ManageEDMsubscriptionsDialogFragment_backupswitch", e10);
            com.aliexpress.service.utils.l.d("ManageEDMsubscriptionsDialogFragment", e10, new Object[0]);
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1561569360")) {
            iSurgeon.surgeon$dispatch("1561569360", new Object[]{this, bundle});
        } else {
            super.onActivityCreated(bundle);
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "633564995")) {
            iSurgeon.surgeon$dispatch("633564995", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setRetainInstance(true);
        setHasOptionsMenu(true);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "782385249")) {
            return (View) iSurgeon.surgeon$dispatch("782385249", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        super.onCreateView(layoutInflater, viewGroup, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            if (dialog.getWindow() != null) {
                dialog.getWindow().requestFeature(1);
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            dialog.setCanceledOnTouchOutside(InstrumentAPI.support(iSurgeon2, "200754380") ? ((Boolean) iSurgeon2.surgeon$dispatch("200754380", new Object[]{this})).booleanValue() : false);
            ISurgeon iSurgeon3 = $surgeonFlag;
            dialog.setCancelable(InstrumentAPI.support(iSurgeon3, "200754380") ? ((Boolean) iSurgeon3.surgeon$dispatch("200754380", new Object[]{this})).booleanValue() : false);
        }
        View viewInflate = layoutInflater.inflate(2131558435, (ViewGroup) null);
        this.f8745a = (TextView) viewInflate.findViewById(2131367324);
        this.f8746b = (TextView) viewInflate.findViewById(2131367328);
        this.f8749e = (ImageView) viewInflate.findViewById(2131364202);
        this.f8745a.setOnClickListener(new ViewOnClickListenerC0077a());
        this.f8749e.setOnClickListener(new b());
        this.f8746b.setOnClickListener(new c());
        return viewInflate;
    }
}
