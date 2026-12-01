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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f68020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public AHETemplateItem f68021b;

    /* JADX INFO: renamed from: sa0.a$a, reason: collision with other inner class name */
    public static final class C0917a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final c f68022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final AHETemplateItem f68023b;

        public C0917a(@NotNull c cVar, @Nullable AHETemplateItem aHETemplateItem) {
            this.f68022a = cVar;
            this.f68023b = aHETemplateItem;
        }

        @Nullable
        public final AHETemplateItem a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1190759011") ? (AHETemplateItem) iSurgeon.surgeon$dispatch("-1190759011", new Object[]{this}) : this.f68023b;
        }

        @NotNull
        public final c b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1177315443") ? (c) iSurgeon.surgeon$dispatch("-1177315443", new Object[]{this}) : this.f68022a;
        }
    }

    @Nullable
    public final AHETemplateItem a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1666920712") ? (AHETemplateItem) iSurgeon.surgeon$dispatch("-1666920712", new Object[]{this}) : this.f68021b;
    }

    @Nullable
    public final JSONObject b() {
        IDMComponent data;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-155548205")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-155548205", new Object[]{this});
        }
        c cVar = this.f68020a;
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
            this.f68021b = aHETemplateItem;
        }
    }

    public final void d(@NotNull C0917a dataItem) {
        IDMComponent data;
        JSONObject fields;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-425252919")) {
            iSurgeon.surgeon$dispatch("-425252919", new Object[]{this, dataItem});
            return;
        }
        i.f(dataItem, "dataItem");
        this.f68020a = dataItem.b();
        this.f68021b = dataItem.a();
        c cVar = this.f68020a;
        if (cVar == null || (data = cVar.getData()) == null || (fields = data.getFields()) == null) {
            return;
        }
        fields.getBoolean("isFromCache");
    }
}
