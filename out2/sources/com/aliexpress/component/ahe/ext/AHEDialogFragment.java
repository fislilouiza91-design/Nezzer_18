package com.aliexpress.component.ahe.ext;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicFragment;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/component/ahe/ext/AHEDialogFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "<init>", "()V", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHEDialogFragment extends AEBasicFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public x0 a;

    @NotNull
    public final HashMap b = new HashMap();

    public final void onCreate(@Nullable Bundle bundle) {
        String string;
        String string2;
        String string3;
        Object obj;
        FragmentActivity activity;
        l lVar;
        String string4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "358539812")) {
            iSurgeon.surgeon$dispatch("358539812", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String str = InitSecurityBridge.BLANK_STRING;
        if (arguments == null || (string = arguments.getString("version")) == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("name")) == null) {
            string2 = InitSecurityBridge.BLANK_STRING;
        }
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string3 = arguments3.getString(DialogData.ActionBtn.ACTION_URL)) == null) {
            string3 = InitSecurityBridge.BLANK_STRING;
        }
        Bundle arguments4 = getArguments();
        if (arguments4 != null && (string4 = arguments4.getString(AHEWrapperView.DATA)) != null) {
            str = string4;
        }
        try {
            JSONObject jSONObject = (JSONObject) JSON.parseObject(str, JSONObject.class);
            if (jSONObject == null || TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
                FragmentActivity activity2 = getActivity();
                if (activity2 == null) {
                    lVar = null;
                } else {
                    activity2.finish();
                    lVar = l.a;
                }
            } else {
                HashMap map = new HashMap();
                map.put("version", string);
                map.put("name", string2);
                map.put(DialogData.ActionBtn.ACTION_URL, string3);
                HashMap map2 = this.b;
                map2.put(AHEWrapperView.DATA, jSONObject);
                map2.put(AHEWrapperView.TEMPLATE_INFO, map);
                lVar = l.a;
            }
            obj = Result.constructor-impl(lVar);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.exceptionOrNull-impl(obj) == null || (activity = getActivity()) == null) {
            return;
        }
        activity.finish();
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1061523744")) {
            return (View) iSurgeon.surgeon$dispatch("-1061523744", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        return layoutInflater.inflate(2131559362, viewGroup, false);
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "699408701")) {
            iSurgeon.surgeon$dispatch("699408701", new Object[]{this, view, bundle});
            return;
        }
        i.f(view, "view");
        super/*tf0.b*/.onViewCreated(view, bundle);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(2131366100);
        this.a = new x0(com.lazada.msg.ui.component.translationpanel.i.a("dxDialog", true));
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        com.aliexpress.component.ahe.event.a aVar = new com.aliexpress.component.ahe.event.a();
        AHEWrapperView aHEWrapperView = new AHEWrapperView(activity);
        frameLayout.addView(aHEWrapperView);
        x0 x0Var = this.a;
        if (x0Var != null) {
            aHEWrapperView.render(x0Var.h(), aVar, this.b);
        } else {
            i.o("engineRouter");
            throw null;
        }
    }
}
