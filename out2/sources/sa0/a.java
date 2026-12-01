package sa0;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public c a;

    @Nullable
    public AHETemplateItem b;

    /* JADX INFO: renamed from: sa0.a$a, reason: collision with other inner class name */
    public static final class C0197a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final c a;

        @Nullable
        public final AHETemplateItem b;

        public C0197a(@NotNull c cVar, @Nullable AHETemplateItem aHETemplateItem) {
            this.a = cVar;
            this.b = aHETemplateItem;
        }

        @Nullable
        public final AHETemplateItem a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1190759011") ? (AHETemplateItem) iSurgeon.surgeon$dispatch("-1190759011", new Object[]{this}) : this.b;
        }

        @NotNull
        public final c b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1177315443") ? (c) iSurgeon.surgeon$dispatch("-1177315443", new Object[]{this}) : this.a;
        }
    }

    @Nullable
    public final AHETemplateItem a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1666920712") ? (AHETemplateItem) iSurgeon.surgeon$dispatch("-1666920712", new Object[]{this}) : this.b;
    }

    @Nullable
    public final JSONObject b() {
        IDMComponent data;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-155548205")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-155548205", new Object[]{this});
        }
        c cVar = this.a;
        if (cVar == null || (data = cVar.getData()) == null) {
            return null;
        }
        return data.getData();
    }

    public final void c(@Nullable AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-761479494")) {
            iSurgeon.surgeon$dispatch("-761479494", new Object[]{this, aHETemplateItem});
        } else {
            this.b = aHETemplateItem;
        }
    }

    public final void d(@NotNull C0197a c0197a) {
        IDMComponent data;
        JSONObject fields;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-425252919")) {
            iSurgeon.surgeon$dispatch("-425252919", new Object[]{this, c0197a});
            return;
        }
        i.f(c0197a, "dataItem");
        this.a = c0197a.b();
        this.b = c0197a.a();
        c cVar = this.a;
        if (cVar == null || (data = cVar.getData()) == null || (fields = data.getFields()) == null) {
            return;
        }
        fields.getBoolean("isFromCache");
    }
}
