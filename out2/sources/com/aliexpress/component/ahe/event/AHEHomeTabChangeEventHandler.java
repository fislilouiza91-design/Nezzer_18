package com.aliexpress.component.ahe.event;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.ahe.android.hybridengine.widget.AHEScrollerLayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopickerv2.activity.multi.MultiImagePickerActivity;
import com.aliexpress.service.utils.s;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@EventHandler(id = AHEHomeTabChangeEventHandler.DX_EVENT_HOMETABCHANGE)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/component/ahe/event/AHEHomeTabChangeEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "prepareBindEventWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Lp4/c;", "event", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Companion", "a", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHEHomeTabChangeEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_HOMETABCHANGE = -61278816640734701L;

    public void handleEvent(@NotNull p4.c event, @Nullable Object[] args, @NotNull AHERuntimeContext runtimeContext) {
        int width = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "274937588")) {
            iSurgeon.surgeon$dispatch("274937588", new Object[]{this, event, args, runtimeContext});
            return;
        }
        kotlin.jvm.internal.i.f(event, "event");
        kotlin.jvm.internal.i.f(runtimeContext, "runtimeContext");
        if (args == null || args.length == 0 || runtimeContext.t() == null || runtimeContext.t().get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) == null || !(runtimeContext.t().get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) instanceof JSONObject) || !s.a(args[0].toString())) {
            return;
        }
        Integer numValueOf = Integer.valueOf(args[0].toString());
        AHERootView aHERootViewT = runtimeContext.T();
        AHEWidgetNode flattenWidgetNode = aHERootViewT == null ? null : aHERootViewT.getFlattenWidgetNode();
        if (flattenWidgetNode != null && (flattenWidgetNode.queryWidgetNodeByUserId("scrollView") instanceof AHEScrollerLayout)) {
            Object obj = runtimeContext.t().get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
            JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
            if (jSONObject != null) {
                jSONObject.put(MultiImagePickerActivity.INTENT_KEY_CURRENT_INDEX, String.valueOf(numValueOf));
            }
            runtimeContext.v().e().c0();
            runtimeContext.v().e().Z(runtimeContext.T(), runtimeContext.t());
            AHEWidgetNode flattenWidgetNode2 = aHERootViewT.getFlattenWidgetNode();
            AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserId = flattenWidgetNode2 == null ? null : flattenWidgetNode2.queryWidgetNodeByUserId("scrollView");
            AHEScrollerLayout aHEScrollerLayout = aHEWidgetNodeQueryWidgetNodeByUserId instanceof AHEScrollerLayout ? (AHEScrollerLayout) aHEWidgetNodeQueryWidgetNodeByUserId : null;
            if (aHEScrollerLayout == null) {
                return;
            }
            WeakReference wRView = aHEScrollerLayout.getWRView();
            View view = wRView == null ? null : (View) wRView.get();
            AHENativeRecyclerView aHENativeRecyclerView = view instanceof AHENativeRecyclerView ? (AHENativeRecyclerView) view : null;
            if (aHENativeRecyclerView != null) {
                kotlin.jvm.internal.i.e(numValueOf, MultiImagePickerActivity.INTENT_KEY_CURRENT_INDEX);
                View childAt = aHENativeRecyclerView.getChildAt(numValueOf.intValue());
                if (childAt != null) {
                    width = childAt.getWidth();
                }
            }
            int iD = ((wa0.c.d() / 2) - (width / 2)) - com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, 35.0f);
            WeakReference wRView2 = aHEScrollerLayout.getWRView();
            View view2 = wRView2 == null ? null : (View) wRView2.get();
            AHENativeRecyclerView aHENativeRecyclerView2 = view2 instanceof AHENativeRecyclerView ? (AHENativeRecyclerView) view2 : null;
            RecyclerView.LayoutManager layoutManager = aHENativeRecyclerView2 == null ? null : aHENativeRecyclerView2.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager == null) {
                return;
            }
            kotlin.jvm.internal.i.e(numValueOf, MultiImagePickerActivity.INTENT_KEY_CURRENT_INDEX);
            linearLayoutManager.scrollToPositionWithOffset(numValueOf.intValue(), iD);
        }
    }

    public void prepareBindEventWithArgs(@Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-518240114")) {
            iSurgeon.surgeon$dispatch("-518240114", new Object[]{this, args, runtimeContext});
        } else {
            super.prepareBindEventWithArgs(args, runtimeContext);
        }
    }
}
