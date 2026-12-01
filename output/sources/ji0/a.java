package ji0;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.jvm.internal.i;
import lt.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a extends ti0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final IDMComponent f57049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f57050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f57051g;

    /* JADX INFO: renamed from: ji0.a$a, reason: collision with other inner class name */
    public static final class C0663a extends ti0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // ti0.b
        public final d e(IDMComponent component) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-842615782")) {
                return (ti0.a) iSurgeon.surgeon$dispatch("-842615782", new Object[]{this, component});
            }
            i.f(component, "component");
            return new a(component);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(IDMComponent component) {
        i.f(component, "component");
        String containerType = component.getContainerType();
        i.e(containerType, "component.containerType");
        JSONObject containerInfo = component.getContainerInfo();
        String string = containerInfo != null ? containerInfo.getString("version") : null;
        super(component, containerType, "fusion_page_title_component", string == null ? "" : string);
        this.f57049e = component;
        JSONObject fields = component.getFields();
        this.f57050f = fields != null ? fields.getString("text") : null;
        JSONObject fields2 = component.getFields();
        this.f57051g = fields2 != null ? fields2.getString("icon") : null;
    }

    public final void Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1899188023")) {
            iSurgeon.surgeon$dispatch("-1899188023", new Object[]{this});
        } else {
            dispatch(new b("maybeJump2PO", null));
        }
    }

    @Nullable
    public final String Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "75015528") ? (String) iSurgeon.surgeon$dispatch("75015528", new Object[]{this}) : this.f57051g;
    }

    @Nullable
    public final String a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1932938268") ? (String) iSurgeon.surgeon$dispatch("1932938268", new Object[]{this}) : this.f57050f;
    }
}
