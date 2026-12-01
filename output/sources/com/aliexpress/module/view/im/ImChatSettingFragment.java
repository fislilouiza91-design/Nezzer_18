package com.aliexpress.module.view.im;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.msg.base.ui.AEMsgBaseFragment;
import com.ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ImChatSettingFragment extends AEMsgBaseFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Switch f38745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Switch f38746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f38747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f38748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f38749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f38750i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f38751j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f38752k;

    @Override // tf0.b, ke.e
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "228398031") ? (String) iSurgeon.surgeon$dispatch("228398031", new Object[]{this}) : "Page_IM_ChatSetting";
    }

    @Override // tf0.b, ke.f
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1937446249") ? (String) iSurgeon.surgeon$dispatch("1937446249", new Object[]{this}) : "ChatSetting";
    }

    @Override // tf0.b, ke.e
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1358725275")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1358725275", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.module.msg.base.ui.AEMsgBaseFragment, com.aliexpress.framework.base.AEBasicFragment, tf0.b, u51.c, u51.b, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-601555749")) {
            iSurgeon.surgeon$dispatch("-601555749", new Object[]{this, bundle});
        } else {
            super.onCreate(bundle);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-345930807")) {
            return (View) iSurgeon.surgeon$dispatch("-345930807", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        setHasOptionsMenu(true);
        View viewInflate = layoutInflater.inflate(2131559310, viewGroup, false);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-280969766")) {
            iSurgeon2.surgeon$dispatch("-280969766", new Object[]{this});
        } else {
            Bundle arguments = getArguments();
            this.f38747f = arguments.getString("user_id");
            this.f38748g = arguments.getString("target_id");
            arguments.getString("my_account_id");
            this.f38752k = arguments.getBoolean("mute_notification");
            this.f38751j = arguments.getBoolean("mute_message");
            this.f38749h = arguments.getString(UTDataCollectorNodeColumn.SESSION_ID);
            this.f38750i = arguments.getString("store_url");
            d dVar = new d(this);
            j41.b bVar = new j41.b();
            bVar.f56931a = dVar;
            bVar.a(this.f38747f, this.f38748g);
        }
        Bundle arguments2 = getArguments();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "296164481")) {
            iSurgeon3.surgeon$dispatch("296164481", new Object[]{this, viewInflate, arguments2});
            return viewInflate;
        }
        Switch r12 = (Switch) viewInflate.findViewById(2131366626);
        this.f38745d = r12;
        r12.setChecked(!this.f38752k);
        this.f38745d.setOnCheckedChangeListener(new a(this));
        Switch r13 = (Switch) viewInflate.findViewById(2131366623);
        this.f38746e = r13;
        r13.setChecked(!this.f38751j);
        this.f38746e.setOnCheckedChangeListener(new b(this));
        ((TextView) viewInflate.findViewById(2131367444)).setOnClickListener(new c(this));
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-760355468")) {
            iSurgeon4.surgeon$dispatch("-760355468", new Object[]{this, viewInflate});
            return viewInflate;
        }
        viewInflate.findViewById(2131366040).setVisibility(8);
        return viewInflate;
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1286324384")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1286324384", new Object[]{this, menuItem})).booleanValue();
        }
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        getActivity().onBackPressed();
        return true;
    }
}
