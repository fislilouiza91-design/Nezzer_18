package com.aliexpress.android.moduleaidetail.ahe.event;

import android.app.Activity;
import android.view.View;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.l;
import kv1.a;
import org.jetbrains.annotations.Nullable;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B-\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\u0010\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0010\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ahe/event/AHEDetailExpandPageFloorsEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "Lkotlin/Function0;", "Landroid/app/Activity;", "activityProvider", "Lkotlin/l;", "onExpandFloors", "<init>", "(Lkv1/a;Lkv1/a;)V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Lkv1/a;", "Companion", "a", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHEDetailExpandPageFloorsEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long EVENT_KEY = 5691908850958969902L;

    @Nullable
    private final a<Activity> activityProvider;

    @Nullable
    private final a<l> onExpandFloors;

    /* JADX WARN: Illegal instructions before constructor call */
    public AHEDetailExpandPageFloorsEventHandler() {
        a aVar = null;
        this(aVar, aVar, 3, aVar);
    }

    public void handleEvent(@Nullable c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        l lVar;
        Activity activity;
        View viewFindViewById;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2085765952")) {
            iSurgeon.surgeon$dispatch("2085765952", new Object[]{this, event, args, runtimeContext});
            return;
        }
        a<l> aVar = this.onExpandFloors;
        if (aVar != null) {
            aVar.invoke();
        }
        try {
            a<Activity> aVar2 = this.activityProvider;
            if (aVar2 == null || (activity = (Activity) aVar2.invoke()) == null || (viewFindViewById = activity.findViewById(2131365557)) == null) {
                lVar = null;
            } else {
                viewFindViewById.setVisibility(0);
                viewFindViewById.setTag(InitSecurityBridge.BLANK_STRING);
                lVar = l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public /* synthetic */ AHEDetailExpandPageFloorsEventHandler(a aVar, a aVar2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : aVar, (i & 2) != 0 ? null : aVar2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AHEDetailExpandPageFloorsEventHandler(@Nullable a<? extends Activity> aVar, @Nullable a<l> aVar2) {
        this.activityProvider = aVar;
        this.onExpandFloors = aVar2;
    }
}
