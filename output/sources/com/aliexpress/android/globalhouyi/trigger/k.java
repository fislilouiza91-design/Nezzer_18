package com.aliexpress.android.globalhouyi.trigger;

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.fragment.app.g0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.layermanager.PopRequest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k extends PopRequest {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final BaseConfigItem f20525l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Event f20526m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ViewGroup f20527n;

    public k(Event event, BaseConfigItem baseConfigItem, Activity activity, r30.c cVar) {
        super(baseConfigItem.layerType, activity, event.attachKeyCode, cVar, baseConfigItem.priority, baseConfigItem.enqueue, baseConfigItem.forcePopRespectingPriority, baseConfigItem.exclusive);
        this.f20526m = event;
        this.f20525l = baseConfigItem;
    }

    public static int A(k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1093911941")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1093911941", new Object[]{kVar})).intValue();
        }
        try {
            if (g0.b(kVar)) {
                return kVar.f20525l.globalExtension.fatigueConsumeType;
            }
        } catch (Throwable th2) {
            t30.f.h("getConfigFromRequest error", th2);
        }
        return 1;
    }

    public static String B(PopRequest popRequest) {
        BaseConfigItem baseConfigItem;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "163861496")) {
            return (String) iSurgeon.surgeon$dispatch("163861496", new Object[]{popRequest});
        }
        try {
            return (!(popRequest instanceof k) || (baseConfigItem = ((k) popRequest).f20525l) == null) ? "" : baseConfigItem.indexID;
        } catch (Throwable th2) {
            t30.f.h("getIndexId error", th2);
        }
        return "";
    }

    public static String C(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1782022103")) {
            return (String) iSurgeon.surgeon$dispatch("1782022103", new Object[]{popRequest});
        }
        try {
            return popRequest instanceof k ? ((k) popRequest).f20525l.globalExtension.interactionType : "";
        } catch (Throwable th2) {
            t30.f.h("getConfigFromRequest error", th2);
            return "";
        }
    }

    public static String D(PopRequest popRequest) {
        BaseConfigItem baseConfigItem;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1915216943")) {
            return (String) iSurgeon.surgeon$dispatch("-1915216943", new Object[]{popRequest});
        }
        try {
            return (!(popRequest instanceof k) || (baseConfigItem = ((k) popRequest).f20525l) == null) ? "" : baseConfigItem.trackUuid;
        } catch (Throwable th2) {
            t30.f.h("getTrackUuid error", th2);
        }
        return "";
    }

    public static String E(PopRequest popRequest) {
        BaseConfigItem baseConfigItem;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-434159388")) {
            return (String) iSurgeon.surgeon$dispatch("-434159388", new Object[]{popRequest});
        }
        try {
            return (!(popRequest instanceof k) || (baseConfigItem = ((k) popRequest).f20525l) == null) ? "" : baseConfigItem.uuid;
        } catch (Throwable th2) {
            t30.f.h("getUUID error", th2);
        }
        return "";
    }

    public static BaseConfigItem v(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1528186467")) {
            return (BaseConfigItem) iSurgeon.surgeon$dispatch("1528186467", new Object[]{popRequest});
        }
        try {
            if (popRequest instanceof k) {
                return ((k) popRequest).f20525l;
            }
            return null;
        } catch (Throwable th2) {
            t30.f.h("getConfigFromRequest error", th2);
            return null;
        }
    }

    public static Event z(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1688599513")) {
            return (Event) iSurgeon.surgeon$dispatch("1688599513", new Object[]{popRequest});
        }
        try {
            if (popRequest instanceof k) {
                return ((k) popRequest).y();
            }
            return null;
        } catch (Throwable th2) {
            t30.f.h("getConfigFromRequest error", th2);
            return null;
        }
    }

    public final boolean F() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1857370342")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1857370342", new Object[]{this})).booleanValue();
        }
        Event event = this.f20526m;
        return event != null && event.source == 2;
    }

    public final void G(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-516936031")) {
            iSurgeon.surgeon$dispatch("-516936031", new Object[]{this, viewGroup});
        } else {
            this.f20527n = viewGroup;
        }
    }

    @Override // com.aliexpress.android.globalhouyi.layermanager.PopRequest
    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "202933828") ? ((Boolean) iSurgeon.surgeon$dispatch("202933828", new Object[]{this})).booleanValue() : this.f20525l.enableFullScreenInImmersive;
    }

    public final boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1339427327")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1339427327", new Object[]{this, obj})).booleanValue();
        }
        if (!(obj instanceof k)) {
            return super.equals(obj);
        }
        k kVar = (k) obj;
        BaseConfigItem baseConfigItem = this.f20525l;
        return !TextUtils.isEmpty(baseConfigItem.uuid) && this.f20526m.equals(kVar.f20526m) && baseConfigItem.uuid.equals(kVar.f20525l.uuid);
    }

    @Override // com.aliexpress.android.globalhouyi.layermanager.PopRequest
    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-802208287") ? ((Boolean) iSurgeon.surgeon$dispatch("-802208287", new Object[]{this})).booleanValue() : this.f20525l.embed;
    }

    public final BaseConfigItem w() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-447331246") ? (BaseConfigItem) iSurgeon.surgeon$dispatch("-447331246", new Object[]{this}) : this.f20525l;
    }

    public final ViewGroup x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "158962279") ? (ViewGroup) iSurgeon.surgeon$dispatch("158962279", new Object[]{this}) : this.f20527n;
    }

    public final Event y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1710537205") ? (Event) iSurgeon.surgeon$dispatch("-1710537205", new Object[]{this}) : this.f20526m;
    }
}
