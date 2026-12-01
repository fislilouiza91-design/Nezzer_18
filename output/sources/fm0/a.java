package fm0;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.cart.biz.components.beans.InvalidHeader;
import com.aliexpress.module.cart.widget.n;
import com.aliexpress.module.cart.widget.r;
import com.aliexpress.module.feedback.service.R;
import com.iap.ac.android.rpc.constant.BodyFields;
import com.taobao.android.ultron.common.model.IDMComponent;
import dt.d;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wl0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final IDMComponent f52897h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final InvalidHeader f52898i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public d f52899j;

    /* JADX INFO: renamed from: fm0.a$a, reason: collision with other inner class name */
    public static final class C0540a extends wl0.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // wl0.d
        @NotNull
        public final c d(@NotNull IDMComponent component) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-849896142")) {
                return (c) iSurgeon.surgeon$dispatch("-849896142", new Object[]{this, component});
            }
            i.f(component, "component");
            return new a(component);
        }
    }

    public static final class b implements r.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ r f52900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ a f52901b;

        public b(r rVar, a aVar) {
            this.f52900a = rVar;
            this.f52901b = aVar;
        }

        @Override // com.aliexpress.module.cart.widget.r.b
        public final void a(int i12, @NotNull r.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1183839760")) {
                iSurgeon.surgeon$dispatch("-1183839760", new Object[]{this, Integer.valueOf(i12), aVar});
            } else if (i12 == 0) {
                this.f52900a.c();
            } else {
                a.e1(this.f52901b);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull IDMComponent component) {
        Object objM197constructorimpl;
        super(component);
        i.f(component, "component");
        this.f52897h = component;
        try {
            objM197constructorimpl = Result.m197constructorimpl(InvalidHeader.INSTANCE.a(component.getFields()));
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(g.a(th2));
        }
        InvalidHeader invalidHeader = (InvalidHeader) (Result.m203isFailureimpl(objM197constructorimpl) ? null : objM197constructorimpl);
        this.f52898i = invalidHeader;
        boolean z12 = false;
        if (invalidHeader != null && invalidHeader.isSticky()) {
            z12 = true;
        }
        this.f52899j = new d(z12, 14);
    }

    public static final void e1(a aVar) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2028264506")) {
            iSurgeon.surgeon$dispatch("-2028264506", new Object[]{aVar});
            return;
        }
        aVar.record();
        aVar.f52897h.writeFields(BodyFields.OPERATION_TYPE, "DELETE");
        aVar.dispatch(new wl0.a("remove_all", aVar));
    }

    @Nullable
    public final InvalidHeader f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1943542245") ? (InvalidHeader) iSurgeon.surgeon$dispatch("1943542245", new Object[]{this}) : this.f52898i;
    }

    public final void g1(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "372091031")) {
            iSurgeon.surgeon$dispatch("372091031", new Object[]{this, context});
            return;
        }
        try {
            r rVarK = r.k(new n(context).o(context.getString(2131887186)), null);
            rVarK.i(false).l(kotlin.collections.r.g(new r.a(context.getString(R.string.no), null, 6), new r.a(context.getString(R.string.yes), null, 6)), new b(rVarK, this)).p();
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(g.a(th2));
        }
    }

    @Override // wl0.c, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    @Nullable
    public final d getStickyInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "228030721") ? (d) iSurgeon.surgeon$dispatch("228030721", new Object[]{this}) : this.f52899j;
    }

    @Override // wl0.c, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public final void setStickyInfo(@Nullable d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-171250323")) {
            iSurgeon.surgeon$dispatch("-171250323", new Object[]{this, dVar});
        } else {
            this.f52899j = dVar;
        }
    }
}
