package cd1;

import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.ui.pojo.IconTextData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zd1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends zd1.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final IconTextData d;

    /* JADX INFO: renamed from: cd1.a$a, reason: collision with other inner class name */
    public static final class C0003a extends b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // zd1.b
        public final zd1.a c(IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2142460785")) {
                return (a) iSurgeon.surgeon$dispatch("-2142460785", new Object[]{this, iDMComponent});
            }
            i.f(iDMComponent, "component");
            return new a(iDMComponent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull IDMComponent iDMComponent) {
        Object obj;
        super(iDMComponent);
        i.f(iDMComponent, "component");
        try {
            obj = Result.constructor-impl((IconTextData) JSON.parseObject(iDMComponent.getFields().toString(), IconTextData.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        this.d = (IconTextData) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Nullable
    public final IconTextData T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "805506108") ? (IconTextData) iSurgeon.surgeon$dispatch("805506108", new Object[]{this}) : this.d;
    }
}
