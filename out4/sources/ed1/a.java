package ed1;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.counter.signup.model.RedirectAndCloseEvent;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zd1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends zd1.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String d;

    /* JADX INFO: renamed from: ed1.a$a, reason: collision with other inner class name */
    public static final class C0068a extends b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // zd1.b
        public final zd1.a c(IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "305281527")) {
                return (a) iSurgeon.surgeon$dispatch("305281527", new Object[]{this, iDMComponent});
            }
            i.f(iDMComponent, "component");
            return new a(iDMComponent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull IDMComponent iDMComponent) {
        super(iDMComponent);
        i.f(iDMComponent, "component");
        JSONObject fields = iDMComponent.getFields();
        this.d = fields != null ? fields.getString("redirectUrl") : null;
        dispatch(new RedirectAndCloseEvent("signup_result_action", this));
    }

    @Nullable
    public final String T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1447106465") ? (String) iSurgeon.surgeon$dispatch("1447106465", new Object[]{this}) : this.d;
    }
}
