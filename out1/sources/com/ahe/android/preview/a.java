package com.ahe.android.preview;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.n;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/ahe/android/preview/a;", "Landroidx/fragment/app/n;", "<init>", "()V", "a", "ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class a extends n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final C0059a f6195c = new C0059a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public LinearLayout f6196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public StaticInfo f6197b;

    /* JADX INFO: renamed from: com.ahe.android.preview.a$a, reason: collision with other inner class name */
    public static final class C0059a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "176444719") ? (String) iSurgeon.surgeon$dispatch("176444719", new Object[]{this}) : "staticData";
        }
    }

    public final void E2(String str, String str2, LinearLayout linearLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1228285197")) {
            iSurgeon.surgeon$dispatch("-1228285197", new Object[]{this, str, str2, linearLayout});
            return;
        }
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout2.setPadding(o6.d.c(getContext(), 20.0f), o6.d.c(getContext(), 10.0f), o6.d.c(getContext(), 10.0f), 0);
        TextView textView = new TextView(getContext());
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setText(kotlin.jvm.internal.i.l(": ", str));
        linearLayout2.addView(textView);
        TextView textView2 = new TextView(getContext());
        textView2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView2.setText(kotlin.jvm.internal.i.l(" ms", str2));
        linearLayout2.addView(textView2);
        linearLayout.addView(linearLayout2);
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-491163854")) {
            iSurgeon.surgeon$dispatch("-491163854", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Serializable serializable = arguments == null ? null : arguments.getSerializable("staticData");
        if (serializable instanceof StaticInfo) {
            this.f6197b = (StaticInfo) serializable;
        }
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-14167051")) {
            return (Dialog) iSurgeon.surgeon$dispatch("-14167051", new Object[]{this, bundle});
        }
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        kotlin.jvm.internal.i.e(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        dialogOnCreateDialog.requestWindowFeature(1);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        LinearLayout linearLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "677526802")) {
            return (View) iSurgeon.surgeon$dispatch("677526802", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559107, viewGroup, false);
        if (viewInflate == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout");
        }
        LinearLayout linearLayout2 = (LinearLayout) viewInflate;
        this.f6196a = linearLayout2;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "348594326")) {
            iSurgeon2.surgeon$dispatch("348594326", new Object[]{this});
            return linearLayout2;
        }
        StaticInfo staticInfo = this.f6197b;
        if (staticInfo != null && (linearLayout = this.f6196a) != null) {
            String string = staticInfo.trackerData.getString("loadBinaryTime");
            if (string != null) {
                E2("loadBinaryTime", string, linearLayout);
            }
            String string2 = staticInfo.trackerData.getString("dataParseTime");
            if (string2 != null) {
                E2("dataParseTime", string2, linearLayout);
            }
            String string3 = staticInfo.trackerData.getString("expandDiffTime");
            if (string3 != null) {
                E2("expandDiffTime", string3, linearLayout);
            }
            String string4 = staticInfo.trackerData.getString("measureTime");
            if (string4 != null) {
                E2("measureTime", string4, linearLayout);
            }
            String string5 = staticInfo.trackerData.getString("layoutTime");
            if (string5 != null) {
                E2("layoutTime", string5, linearLayout);
            }
            String string6 = staticInfo.trackerData.getString("flattenTime");
            if (string6 != null) {
                E2("flattenTime", string6, linearLayout);
            }
            String string7 = staticInfo.trackerData.getString("renderTime");
            if (string7 != null) {
                E2("renderTime", string7, linearLayout);
            }
            String string8 = staticInfo.trackerData.getString("totalTime");
            if (string8 != null) {
                E2("totalTime", string8, linearLayout);
            }
            List<com.ahe.android.hybridengine.h.a> list = staticInfo.mErrorInfoList;
            if (list != null) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1396120065")) {
                    iSurgeon3.surgeon$dispatch("-1396120065", new Object[]{this, list});
                    return linearLayout2;
                }
                if (!list.isEmpty()) {
                    StringBuilder sb2 = new StringBuilder();
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        sb2.append(((com.ahe.android.hybridengine.h.a) it.next()).f5163e);
                        sb2.append(" ");
                    }
                    TextView textView = new TextView(getContext());
                    textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                    textView.setText(sb2);
                    LinearLayout linearLayout3 = this.f6196a;
                    if (linearLayout3 != null) {
                        linearLayout3.addView(textView);
                    }
                }
            }
        }
        return linearLayout2;
    }
}
