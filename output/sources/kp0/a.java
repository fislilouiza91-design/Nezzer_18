package kp0;

import androidx.p004lifecycle.LiveData;
import androidx.p004lifecycle.e0;
import com.alibaba.global.payment.sdk.floorcontainer.UltronParser;
import com.alibaba.global.payment.sdk.util.u;
import com.alibaba.global.payment.sdk.viewmodel.v;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.notification.agoo.notification.CommonNotificationOperationReceiver;
import com.taobao.android.ultron.common.model.IDMComponent;
import hk.c;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a extends c implements v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final b f60256g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final C0721a f60257h = new C0721a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final IDMComponent f60258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<hk.a>> f60259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f60260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f60261f;

    /* JADX INFO: renamed from: kp0.a$a, reason: collision with other inner class name */
    public static final class C0721a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        public final hk.a b(IDMComponent component) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-200832119")) {
                return (a) iSurgeon.surgeon$dispatch("-200832119", new Object[]{this, component});
            }
            i.f(component, "component");
            if (i.a(u.a(component), "bindbutton")) {
                return new a(component);
            }
            return null;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final UltronParser.b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-711731589") ? (UltronParser.b) iSurgeon.surgeon$dispatch("-711731589", new Object[]{this}) : a.f60257h;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull IDMComponent component) {
        super(component, "bindbutton");
        i.f(component, "component");
        this.f60258c = component;
        this.f60259d = new e0<>();
        String string = component.getFields().getString("title");
        this.f60260e = string == null ? "" : string;
        String string2 = component.getFields().getString("hint");
        this.f60261f = string2 != null ? string2 : "";
    }

    @NotNull
    public final String X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1746421657") ? (String) iSurgeon.surgeon$dispatch("-1746421657", new Object[]{this}) : this.f60261f;
    }

    public final void Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1853320943")) {
            iSurgeon.surgeon$dispatch("1853320943", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        (InstrumentAPI.support(iSurgeon2, "1610028460") ? (e0) iSurgeon2.surgeon$dispatch("1610028460", new Object[]{this}) : this.f60259d).j(new com.alibaba.arch.lifecycle.b<>(this));
        V0(CommonNotificationOperationReceiver.TYPE_CLICK, null);
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.v
    public final LiveData g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1610028460") ? (e0) iSurgeon.surgeon$dispatch("1610028460", new Object[]{this}) : this.f60259d;
    }

    @NotNull
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2040301266") ? (String) iSurgeon.surgeon$dispatch("-2040301266", new Object[]{this}) : this.f60260e;
    }
}
