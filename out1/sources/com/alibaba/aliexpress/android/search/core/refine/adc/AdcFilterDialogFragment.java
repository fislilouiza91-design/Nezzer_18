package com.alibaba.aliexpress.android.search.core.refine.adc;

import android.app.Dialog;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.b;
import com.alibaba.aliexpress.android.search.core.refine.BaseFilterDialogFragment;
import com.alibaba.aliexpress.android.search.core.refine.FilterPlugin;
import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.module.service.IAdcService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/refine/adc/AdcFilterDialogFragment;", "Lcom/alibaba/aliexpress/android/search/core/refine/BaseFilterDialogFragment;", CodeInputView.EMPTY_TEXT, "<init>", "()V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AdcFilterDialogFragment extends BaseFilterDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public View f7163g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public ViewGroup f7164h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public String f7165i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public String f7166j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f7167k = 0.9f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f7168l = new AtomicBoolean(true);

    @Nullable
    public final String E2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1957316484")) {
            return (String) iSurgeon.surgeon$dispatch("1957316484", new Object[]{this});
        }
        if (this.f7168l.compareAndSet(true, false)) {
            return this.f7165i;
        }
        return null;
    }

    public final boolean F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1182088438") ? ((Boolean) iSurgeon.surgeon$dispatch("-1182088438", new Object[]{this})).booleanValue() : this.f7168l.get();
    }

    public final void G2(@NotNull FilterPlugin.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-952807090")) {
            iSurgeon.surgeon$dispatch("-952807090", new Object[]{this, aVar});
        }
    }

    public final void H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2127447322")) {
            iSurgeon.surgeon$dispatch("2127447322", new Object[]{this});
            return;
        }
        try {
            IAdcService iAdcService = (IAdcService) c.getServiceInstance(IAdcService.class);
            String str = this.f7166j;
            if (str == null) {
                str = CodeInputView.EMPTY_TEXT;
            }
            Fragment fragment = iAdcService.getFragment(str, (JSONObject) null);
            FragmentManager childFragmentManager = getChildFragmentManager();
            childFragmentManager.getClass();
            b bVar = new b(childFragmentManager);
            bVar.j(2131363627, fragment, null);
            bVar.o(true);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Deprecated(message = "Deprecated in Java")
    public final void onActivityCreated(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "7096098")) {
            iSurgeon.surgeon$dispatch("7096098", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.width = -1;
                attributes.height = (int) (Resources.getSystem().getDisplayMetrics().heightPixels * this.f7167k);
                attributes.windowAnimations = 2131953153;
            }
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setAttributes(attributes);
            window.setGravity(80);
        }
        Bundle arguments = getArguments();
        if ((arguments != null ? arguments.getString("init_data") : null) == null) {
            H2();
        } else {
            H2();
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1015055311")) {
            iSurgeon.surgeon$dispatch("-1015055311", new Object[]{this, bundle});
            return;
        }
        super/*tf0.a*/.onCreate(bundle);
        setStyle(1, 2131953152);
        Bundle arguments = getArguments();
        this.f7165i = arguments != null ? arguments.getString("init_data") : null;
        Bundle arguments2 = getArguments();
        this.f7166j = arguments2 != null ? arguments2.getString("url") : null;
        Bundle arguments3 = getArguments();
        this.f7167k = arguments3 != null ? arguments3.getFloat("ratio") : 0.9f;
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1259528883")) {
            return (View) iSurgeon.surgeon$dispatch("1259528883", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        ViewGroup viewGroup2 = this.f7164h;
        if (viewGroup2 != null) {
            return viewGroup2;
        }
        View viewInflate = layoutInflater.inflate(2131559886, viewGroup, false);
        i.d(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.f7164h = (ViewGroup) viewInflate;
        this.f7163g = viewInflate.findViewById(2131364734);
        View viewFindViewById = viewInflate.findViewById(2131364283);
        i.d(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
        return viewInflate;
    }
}
