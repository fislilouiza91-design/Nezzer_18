package vo0;

import androidx.p004lifecycle.LiveData;
import androidx.p004lifecycle.e0;
import com.alibaba.arch.lifecycle.b;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.floorcontainer.UltronParser;
import com.alibaba.global.payment.sdk.util.t;
import com.alibaba.global.payment.sdk.viewmodel.p;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.global.payment.one_click.floor.title.TitleData;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.DataflowMonitorModel;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import hk.c;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a extends c implements p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final e0<b<p.a>> f71619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public TitleData f71620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f71621e;

    /* JADX INFO: renamed from: vo0.a$a, reason: collision with other inner class name */
    public static final class C1020a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f71622a = "feedbackoneclick";

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent component) {
            Object objM197constructorimpl;
            Object objM197constructorimpl2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1848811240")) {
                return (hk.a) iSurgeon.surgeon$dispatch("-1848811240", new Object[]{this, component});
            }
            i.f(component, "component");
            String str = this.f71622a;
            if (!t.c(component, str)) {
                return null;
            }
            try {
                a aVar = new a(component, str);
                try {
                    objM197constructorimpl2 = Result.m197constructorimpl((TitleData) JSON.toJavaObject(component.getFields(), TitleData.class));
                } catch (Throwable th2) {
                    objM197constructorimpl2 = Result.m197constructorimpl(g.a(th2));
                }
                if (Result.m203isFailureimpl(objM197constructorimpl2)) {
                    objM197constructorimpl2 = null;
                }
                aVar.b1((TitleData) objM197constructorimpl2);
                objM197constructorimpl = Result.m197constructorimpl(aVar);
            } catch (Throwable th3) {
                objM197constructorimpl = Result.m197constructorimpl(g.a(th3));
            }
            return (hk.a) (Result.m203isFailureimpl(objM197constructorimpl) ? null : objM197constructorimpl);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull IDMComponent component, @NotNull String str) {
        super(component, str);
        i.f(component, "component");
        this.f71619c = new e0<>();
        this.f71621e = true;
    }

    public final boolean X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "826562321") ? ((Boolean) iSurgeon.surgeon$dispatch("826562321", new Object[]{this})).booleanValue() : this.f71621e;
    }

    @Nullable
    public final TitleData Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1923265077") ? (TitleData) iSurgeon.surgeon$dispatch("-1923265077", new Object[]{this}) : this.f71620d;
    }

    public final void Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "466105101")) {
            iSurgeon.surgeon$dispatch("466105101", new Object[]{this, DataflowMonitorModel.METHOD_NAME_CLOSE});
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon2, "1488242877") ? (e0) iSurgeon2.surgeon$dispatch("1488242877", new Object[]{this}) : this.f71619c).j(new b<>(new p.a(DataflowMonitorModel.METHOD_NAME_CLOSE, ProtocolConst.KEY_COMMON, false, null, 12)));
        }
    }

    public final void a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "764426355")) {
            iSurgeon.surgeon$dispatch("764426355", new Object[]{this, Boolean.FALSE});
        } else {
            this.f71621e = false;
        }
    }

    public final void b1(@Nullable TitleData titleData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1976510919")) {
            iSurgeon.surgeon$dispatch("1976510919", new Object[]{this, titleData});
        } else {
            this.f71620d = titleData;
        }
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.p
    public final LiveData u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1488242877") ? (e0) iSurgeon.surgeon$dispatch("1488242877", new Object[]{this}) : this.f71619c;
    }
}
