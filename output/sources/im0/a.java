package im0;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.ahe.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import lt.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wl0.c;
import wl0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final IDMComponent f56038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public Boolean f56039i;

    /* JADX INFO: renamed from: im0.a$a, reason: collision with other inner class name */
    public static final class C0637a extends d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // wl0.d
        @Nullable
        public final c d(@NotNull IDMComponent component) {
            Object objM197constructorimpl;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1704675337")) {
                return (c) iSurgeon.surgeon$dispatch("1704675337", new Object[]{this, component});
            }
            i.f(component, "component");
            try {
                String containerType = component.getContainerType();
                i.e(containerType, "component.containerType");
                String str = c() + '_' + f.b(component);
                JSONObject containerInfo = component.getContainerInfo();
                String string = containerInfo != null ? containerInfo.getString("version") : null;
                if (string == null) {
                    string = "";
                }
                a aVar = new a(component, containerType, str, string);
                JSONObject fields = component.getFields();
                aVar.h1(fields != null ? fields.getString("title") : null);
                JSONObject fields2 = component.getFields();
                aVar.g1(fields2 != null ? Boolean.valueOf(fields2.getBooleanValue(AHEHarnessHomeExpandCouponEventHandler.FIELD_EXPANDED)) : null);
                objM197constructorimpl = Result.m197constructorimpl(aVar);
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(g.a(th2));
            }
            return (c) (Result.m203isFailureimpl(objM197constructorimpl) ? null : objM197constructorimpl);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull IDMComponent component, @NotNull String str, @NotNull String floorName, @NotNull String str2) {
        super(component, str, floorName, str2);
        i.f(component, "component");
        i.f(floorName, "floorName");
        this.f56038h = component;
    }

    @NotNull
    public final IDMComponent e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1470510165") ? (IDMComponent) iSurgeon.surgeon$dispatch("1470510165", new Object[]{this}) : this.f56038h;
    }

    @Nullable
    public final Boolean f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-337453504") ? (Boolean) iSurgeon.surgeon$dispatch("-337453504", new Object[]{this}) : this.f56039i;
    }

    public final void g1(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "489450230")) {
            iSurgeon.surgeon$dispatch("489450230", new Object[]{this, bool});
        } else {
            this.f56039i = bool;
        }
    }

    public final void h1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-235007380")) {
            iSurgeon.surgeon$dispatch("-235007380", new Object[]{this, str});
        }
    }
}
