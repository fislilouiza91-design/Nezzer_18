package com.aliexpress.android.globalhouyi.layermanager;

import android.app.Activity;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.track.module.OnePopModule;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.UUID;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PopRequest {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final String b;
    public View c;
    public a d;
    public final r30.c e;
    public final WeakReference<Activity> f;
    public final String g;
    public Map<String, Object> h;
    public Map<String, Object> i;
    public final String k;
    public Status a = Status.WAITING;
    public OnePopModule j = new OnePopModule();

    public enum Status {
        WAITING,
        READY,
        ENQUEUED,
        REMOVED,
        FORCE_REMOVED,
        SUSPENDED,
        SHOWING
    }

    public static class a {
        public int a;
        public boolean b;
        public boolean c;
        public boolean d;
    }

    public interface b {
        void b(PopRequest popRequest);

        void c(PopRequest popRequest);

        void d(PopRequest popRequest);

        void e(PopRequest popRequest);
    }

    public interface c extends b {
        void a(PopRequest popRequest);

        void f(PopRequest popRequest);
    }

    public PopRequest(String str, Activity activity, String str2, r30.c cVar, int i, boolean z, boolean z2, boolean z3) {
        this.b = str;
        this.e = cVar;
        this.g = str2;
        try {
            this.k = UUID.randomUUID().toString().replace("-", InitSecurityBridge.BLANK_STRING);
        } catch (Throwable th) {
            f.h("PopRequest.init popTraceId.error.", th);
        }
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1101812145")) {
            iSurgeon.surgeon$dispatch("1101812145", new Object[]{this, activity});
        } else {
            this.f = new WeakReference<>(activity);
        }
        a aVar = new a();
        aVar.a = i;
        aVar.b = z;
        aVar.c = z2;
        aVar.d = false;
        t(aVar);
    }

    public boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1671701605")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1671701605", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1946585943")) {
            iSurgeon.surgeon$dispatch("1946585943", new Object[]{this});
            return;
        }
        try {
            this.j.z = "true";
            f30.b.d().finishPop(k.E(this));
        } catch (Throwable th) {
            f.h("PopRequest.finishPop.error.", th);
        }
    }

    public final Activity c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-564284323") ? (Activity) iSurgeon.surgeon$dispatch("-564284323", new Object[]{this}) : (Activity) t30.k.d(this.f);
    }

    public final String d() {
        WeakReference<Activity> weakReference = this.f;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-916568320")) {
            return (String) iSurgeon.surgeon$dispatch("-916568320", new Object[]{this});
        }
        return t30.k.d(weakReference) != null ? ((Activity) t30.k.d(weakReference)).getClass().getName() : InitSecurityBridge.BLANK_STRING;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "114781118")) {
            return ((Integer) iSurgeon.surgeon$dispatch("114781118", new Object[]{this})).intValue();
        }
        return 2;
    }

    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1181173985") ? (String) iSurgeon.surgeon$dispatch("1181173985", new Object[]{this}) : this.g;
    }

    public final View g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "567074396") ? (View) iSurgeon.surgeon$dispatch("567074396", new Object[]{this}) : this.c;
    }

    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "290529312") ? (String) iSurgeon.surgeon$dispatch("290529312", new Object[]{this}) : this.b;
    }

    public final OnePopModule i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1191049974")) {
            return (OnePopModule) iSurgeon.surgeon$dispatch("-1191049974", new Object[]{this});
        }
        if (this.j == null) {
            this.j = new OnePopModule();
        }
        return this.j;
    }

    public final a j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "311152290") ? (a) iSurgeon.surgeon$dispatch("311152290", new Object[]{this}) : this.d;
    }

    public final String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1724635760") ? (String) iSurgeon.surgeon$dispatch("-1724635760", new Object[]{this}) : this.k;
    }

    public final Status l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "849430518") ? (Status) iSurgeon.surgeon$dispatch("849430518", new Object[]{this}) : this.a;
    }

    public final b m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1705561525") ? (b) iSurgeon.surgeon$dispatch("1705561525", new Object[]{this}) : this.e;
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        try {
            if (InstrumentAPI.support(iSurgeon, "1693542449")) {
                iSurgeon.surgeon$dispatch("1693542449", new Object[]{this});
                return;
            }
            try {
                this.j.w = (Integer.parseInt(this.j.w) + 1) + InitSecurityBridge.BLANK_STRING;
            } catch (Throwable th) {
                f.h("increaseReadTimes.parseInt.error.", th);
            }
            f30.b.d().b(k.E(this));
            com.aliexpress.android.globalhouyi.info.frequency.c.r().updateConfigFrequencyInfo(k.v(this));
        } catch (Throwable th2) {
            f.h("PopRequest.increaseTimes.error.", th2);
        }
    }

    public boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1712407210")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1712407210", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1547162453")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1547162453", new Object[]{this})).booleanValue();
        }
        Status status = this.a;
        return status == Status.REMOVED || status == Status.FORCE_REMOVED;
    }

    public final void q(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1752968141")) {
            iSurgeon.surgeon$dispatch("-1752968141", new Object[]{this, map});
        } else {
            this.i = map;
        }
    }

    public final void r(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1571733140")) {
            iSurgeon.surgeon$dispatch("-1571733140", new Object[]{this, view});
        } else {
            this.c = view;
        }
    }

    public final void s(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1350142634")) {
            iSurgeon.surgeon$dispatch("1350142634", new Object[]{this, map});
        } else {
            this.h = map;
        }
    }

    public final void t(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1053277912")) {
            iSurgeon.surgeon$dispatch("1053277912", new Object[]{this, aVar});
        } else {
            this.d = aVar;
        }
    }

    public final void u(Status status) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "558046744")) {
            iSurgeon.surgeon$dispatch("558046744", new Object[]{this, status});
        } else {
            this.a = status;
        }
    }
}
