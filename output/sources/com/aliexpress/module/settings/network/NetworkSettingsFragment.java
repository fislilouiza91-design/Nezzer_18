package com.aliexpress.module.settings.network;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicFragment;
import ib0.a;
import ke.i;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w3.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/module/settings/network/NetworkSettingsFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "<init>", "()V", "module-settings_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NetworkSettingsFragment extends AEBasicFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void E2(CompoundButton compoundButton, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "91854391")) {
            iSurgeon.surgeon$dispatch("91854391", new Object[]{compoundButton, Boolean.valueOf(z12)});
            return;
        }
        a.c().u("setting_switch_network_optimization", z12);
        b.t(z12);
        i.F("Settings", "setting_switch_network_optimization", h0.b(new Pair("checked", String.valueOf(z12))));
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        SwitchCompat switchCompat;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1623055408")) {
            return (View) iSurgeon.surgeon$dispatch("1623055408", new Object[]{this, inflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(inflater, "inflater");
        setHasOptionsMenu(true);
        View viewInflate = inflater.inflate(2131559391, viewGroup, false);
        if (viewInflate == null || (switchCompat = (SwitchCompat) viewInflate.findViewById(2131366349)) == null) {
            return viewInflate;
        }
        switchCompat.setChecked(a.c().a("setting_switch_network_optimization", true) && NetworkMultiPathConfig.f35143a.e());
        switchCompat.setOnCheckedChangeListener(new wy0.a());
        return viewInflate;
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(@NotNull MenuItem item) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1553246151")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1553246151", new Object[]{this, item})).booleanValue();
        }
        kotlin.jvm.internal.i.f(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
        return true;
    }
}
