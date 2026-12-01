package com.aliexpress.w.library.page.open.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.taobao.windvane.standardmodal.WVStandardEventCenter;
import android.view.View;
import android.view.animation.Animation;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.webview.BaseWebViewFragment;
import com.aliexpress.component.webview.SimpleWebViewFragment;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import com.uc.webview.export.WebView;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated(message = "已迁移至 ADC 容器，逐步下线；仅在灰度开关 enable_old_half_screen_adapter_adc 关闭时作为兜底 WebView")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/w/library/page/open/fragment/HalfScreenWebViewFragment;", "Lcom/aliexpress/component/webview/SimpleWebViewFragment;", "Lz0/b;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHalfScreenWebViewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HalfScreenWebViewFragment.kt\ncom/aliexpress/w/library/page/open/fragment/HalfScreenWebViewFragment\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,97:1\n215#2,2:98\n*S KotlinDebug\n*F\n+ 1 HalfScreenWebViewFragment.kt\ncom/aliexpress/w/library/page/open/fragment/HalfScreenWebViewFragment\n*L\n88#1:98,2\n*E\n"})
public final class HalfScreenWebViewFragment extends SimpleWebViewFragment implements z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean K;
    public int L = -1;

    public final void l3(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1152316305")) {
            iSurgeon.surgeon$dispatch("-1152316305", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.L = i;
        }
    }

    public final void m3(FragmentActivity fragmentActivity, String str, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "902122083")) {
            iSurgeon.surgeon$dispatch("902122083", new Object[]{this, fragmentActivity, str, jSONObject});
            return;
        }
        if (str == null || str.length() == 0) {
            return;
        }
        if (fragmentActivity != null) {
            Intent intent = new Intent(str);
            if (jSONObject != null) {
                for (Map.Entry entry : jSONObject.entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    intent.putExtra(str2, value != null ? value.toString() : null);
                }
            }
            l2.a.b(fragmentActivity).d(intent);
        }
        WVStandardEventCenter.postNotificationToJS(str, jSONObject != null ? jSONObject.toJSONString() : null);
    }

    public final void n3(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "709337130")) {
            iSurgeon.surgeon$dispatch("709337130", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.K = z;
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "943736533")) {
            iSurgeon.surgeon$dispatch("943736533", new Object[]{this, bundle});
        } else {
            super.onCreate(bundle);
            z0.d.c().a(this);
        }
    }

    @Nullable
    public final Animation onCreateAnimation(int i, boolean z, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "707363723")) {
            return (Animation) iSurgeon.surgeon$dispatch("707363723", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z), Integer.valueOf(i2)});
        }
        return null;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1388100437")) {
            iSurgeon.surgeon$dispatch("1388100437", new Object[]{this});
        } else {
            super.onDestroy();
            z0.d.c().f(this);
        }
    }

    @Nullable
    public final z0.c onEvent(int i, @Nullable z0.a aVar, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1272118173")) {
            return (z0.c) iSurgeon.surgeon$dispatch("1272118173", new Object[]{this, Integer.valueOf(i), aVar, objArr});
        }
        if (i == 3005) {
            try {
                Object obj = objArr[0];
                JSONObject object = JSON.parseObject(obj != null ? obj.toString() : null);
                String string = object != null ? object.getString("event") : null;
                if (kotlin.jvm.internal.i.a(string, "po_pay_after_delivery_desc_close")) {
                    JSONObject jSONObject = object != null ? object.getJSONObject(RemoteMessageConst.MessageBody.PARAM) : null;
                    Integer integer = jSONObject != null ? jSONObject.getInteger("halfDialogToken") : null;
                    if (integer == null) {
                        finishActivity();
                    }
                    int i2 = this.L;
                    if (integer != null && integer.intValue() == i2) {
                        finishActivity();
                        return null;
                    }
                } else if (kotlin.jvm.internal.i.a(string, "w_h5_to_native_notification")) {
                    JSONObject jSONObject2 = object.getJSONObject(RemoteMessageConst.MessageBody.PARAM);
                    m3(getActivity(), jSONObject2 != null ? jSONObject2.getString("eventName") : null, jSONObject2 != null ? jSONObject2.getJSONObject("data") : null);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        WebView webViewG2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1024115438")) {
            iSurgeon.surgeon$dispatch("1024115438", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        super.onViewCreated(view, bundle);
        ((BaseWebViewFragment) this).k.setVisibility(8);
        if (!this.K || (webViewG2 = G2()) == null) {
            return;
        }
        webViewG2.setBackgroundColor(0);
    }
}
