package r30;

import android.app.Activity;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.norm.IConfigAdapter;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.Event;
import com.aliexpress.android.globalhouyi.trigger.InternalTriggerController;
import com.aliexpress.android.globalhouyi.trigger.h;
import com.aliexpress.android.globalhouyi.trigger.i;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.android.globalhouyi.trigger.p;
import com.aliexpress.android.globalhouyi.utils.Monitor;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Monitor.TargetClass
public final class c extends h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        public static final c a = new c();
    }

    public static Event K(String str, String str2, String str3, String str4, String str5) {
        int i = 3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1270172937")) {
            return (Event) iSurgeon.surgeon$dispatch("-1270172937", new Object[]{str, str2, str3, str4, str5});
        }
        Event event = new Event(2, str, str2, str3, str4, str5, 2);
        int iIndexOf = event.uri.indexOf(63);
        boolean z = -1 == iIndexOf;
        String strSubstring = z ? event.uri : event.uri.substring(0, iIndexOf);
        if (!event.uri.startsWith("poplayer://")) {
            i = 2;
        } else if (!Event.isDirectlyOpen(event.uri)) {
            i = 1;
        }
        boolean z2 = i == event.source;
        if (!z || !z2) {
            if (z2) {
                strSubstring = event.uri;
            }
            event = new Event(2, strSubstring, event.param, str3, str4, str5, i);
        }
        event.originUri = str;
        return event;
    }

    public static c L() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-511305864") ? (c) iSurgeon.surgeon$dispatch("-511305864", new Object[0]) : a.a;
    }

    @Override // com.aliexpress.android.globalhouyi.trigger.h
    public final void A(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1335912745")) {
            iSurgeon.surgeon$dispatch("1335912745", new Object[]{this, event});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2089015921")) {
            iSurgeon2.surgeon$dispatch("-2089015921", new Object[]{this, event});
            return;
        }
        String strF = InternalTriggerController.f();
        if (2 != event.source || TextUtils.isEmpty(strF) || TextUtils.isEmpty(event.attachKeyCode) || !event.attachKeyCode.equals(strF)) {
            f.f("%s activeAccept Useless event,eventKeyCode:%s,curKeyCode:%s.", "c", event.attachKeyCode, strF);
            return;
        }
        i iVarD = this.b.d(event, o(event), false);
        if (iVarD == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(iVarD.a.size());
        ArrayList<BaseConfigItem> arrayList = iVarD.c;
        f.f("PageTriggerService.findValidConfigs:started Count:{%s},unstarted Count:{%s}.", numValueOf, Integer.valueOf(arrayList.size()));
        if (arrayList.isEmpty()) {
            return;
        }
        this.c.c(event, arrayList);
    }

    public final void J(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "402621120")) {
            iSurgeon.surgeon$dispatch("402621120", new Object[]{this, str, str2, str3});
            return;
        }
        Event eventK = K(str, str2, InternalTriggerController.f(), InternalTriggerController.g(), InternalTriggerController.d());
        f.a("PageTriggerService.activeAccept, event: %s, from: %s", eventK, str3);
        if (q(eventK)) {
            f.g("pageLifeCycle", InitSecurityBridge.BLANK_STRING, "PageTriggerService.hangingEvent.", new Object[0]);
            return;
        }
        boolean zA = Event.b.a(eventK.source);
        s30.b bVar = this.a;
        if (zA) {
            bVar.f(eventK);
        } else {
            bVar.a();
            bVar.f(eventK);
        }
        g(eventK, "activeAccept.".concat(str3));
    }

    public final void M() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2008076011")) {
            iSurgeon.surgeon$dispatch("-2008076011", new Object[]{this, "onActivityOrInnerViewResumed"});
        } else {
            J(InternalTriggerController.g(), InternalTriggerController.d(), "onActivityOrInnerViewResumed");
        }
    }

    @Override // com.aliexpress.android.globalhouyi.trigger.h
    public final void g(Event event, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2009540575")) {
            iSurgeon.surgeon$dispatch("-2009540575", new Object[]{this, event, str});
            return;
        }
        if (!PopLayer.m().x() && !PopLayer.m().B()) {
            f.g("triggerEvent", InitSecurityBridge.BLANK_STRING, "PageTriggerService.accept.isMainProcess == false and isSubProcessShouldPop == false.not accept requests.%s.", InternalTriggerController.f());
            return;
        }
        f.a("PageTriggerService.accept, event: %s, from: %s", event, str);
        event.triggerMainProcess = PopLayer.m().x();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strF = InternalTriggerController.f();
        if (TextUtils.isEmpty(event.attachKeyCode) || TextUtils.isEmpty(strF) || !event.attachKeyCode.equals(strF)) {
            f.c("PageTriggerService.accept Useless event, eventKeyCode:%s, curKeyCode:%s.", event.attachKeyCode, strF);
            return;
        }
        i iVarD = this.b.d(event, o(event), true);
        if (iVarD == null) {
            f.c("PageTriggerService.accept, configs == null, event: %s, from: %s", event, str);
            return;
        }
        ArrayList<k> arrayList = iVarD.a;
        boolean zIsEmpty = arrayList.isEmpty();
        ArrayList<BaseConfigItem> arrayList2 = iVarD.c;
        if (!zIsEmpty || !arrayList2.isEmpty()) {
            f.g("configCheck", InitSecurityBridge.BLANK_STRING, "PageTriggerService.findAllValidConfigs:started Count:{%s},unstarted Count:{%s}.ConfigVersion=%s", Integer.valueOf(arrayList.size()), Integer.valueOf(arrayList2.size()), this.b.h());
        }
        f.f("accept to tryOpenRequest.cos time ::: %s ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        G(event.attachKeyCode, event, arrayList, iVarD.b);
        if (2 != event.source || arrayList2.isEmpty()) {
            return;
        }
        this.c.c(event, arrayList2);
    }

    @Override // com.aliexpress.android.globalhouyi.trigger.h
    public final void s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "806020373")) {
            iSurgeon.surgeon$dispatch("806020373", new Object[]{this});
            return;
        }
        IConfigAdapter iConfigAdapterE = PopLayer.m().e();
        b bVar = new b();
        bVar.c = s30.c.c();
        com.aliexpress.android.globalhouyi.trigger.a aVar = new com.aliexpress.android.globalhouyi.trigger.a(bVar);
        bVar.a = new p30.b(iConfigAdapterE, aVar);
        bVar.b = new p30.a(aVar);
        f.a("PageConfigMgr use BaseConfigItem", new Object[0]);
        this.b = bVar;
        this.c = new p(this);
    }

    @Override // com.aliexpress.android.globalhouyi.trigger.h
    public final void v(String str, String str2, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1838387028")) {
            iSurgeon.surgeon$dispatch("1838387028", new Object[]{this, str, str2, Boolean.valueOf(z), Boolean.valueOf(z2)});
            return;
        }
        try {
            super.v(str, str2, z, z2);
            this.c.b(str, false);
            h(str, str2, z, z2, false);
        } catch (Throwable th) {
            f.h("PageTriggerService.pageClean.error.", th);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.trigger.h
    public final void w(Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-121173493")) {
            iSurgeon.surgeon$dispatch("-121173493", new Object[]{this, activity, str});
            return;
        }
        try {
            super.w(activity, str);
            this.c.b(str, false);
            h(str, InternalTriggerController.c(activity), true, true, false);
        } catch (Throwable th) {
            f.h("PageTriggerService.pageDestroy.error.", th);
        }
    }
}
