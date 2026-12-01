package com.aliexpress.android.moduleaidetail.ui.floor.service;

import a70.b;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.s;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import st.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ServiceBlockProvider extends a<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final x0 a;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/floor/service/ServiceBlockProvider$ServiceBlockHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "La70/b;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ServiceBlockHolder extends AIDetailBaseHolder<b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final FrameLayout e;

        @NotNull
        public final e60.b f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ServiceBlockHolder(@NotNull View view, @NotNull FrameLayout frameLayout, @NotNull x0 x0Var) {
            super(view, null);
            i.f(x0Var, "aheEngineRouter");
            this.e = frameLayout;
            this.f = new e60.b(x0Var);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0040  */
        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            String aheUrl;
            String aheName;
            boolean zBooleanValue;
            JSONObject fields;
            Long lI;
            b bVar = (b) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-873572203")) {
                iSurgeon.surgeon$dispatch("-873572203", new Object[]{this, bVar});
                return;
            }
            if (bVar == null) {
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1000070283")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1000070283", new Object[]{this, bVar})).booleanValue();
            } else {
                z zVar = z.a;
                if (!zVar.v1() || (aheUrl = bVar.getAheUrl()) == null || aheUrl.length() == 0 || (aheName = bVar.getAheName()) == null || aheName.length() == 0) {
                    zBooleanValue = false;
                } else {
                    String aheVersion = bVar.getAheVersion();
                    if ((aheVersion != null ? s.i(aheVersion) : null) == null || i.a(bVar.getAheDegrade(), Boolean.TRUE)) {
                        zBooleanValue = false;
                    } else {
                        String strR = zVar.R();
                        if (strR.length() <= 0 || !w.u(strR, bVar.getAheName(), false)) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                    }
                }
            }
            if (!zBooleanValue || (fields = bVar.getComponent().getFields()) == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, fields);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "470033306")) {
                iSurgeon3.surgeon$dispatch("470033306", new Object[]{this, bVar, jSONObject});
                return;
            }
            AHETemplateItem aHETemplateItem = new AHETemplateItem();
            String aheName2 = bVar.getAheName();
            String str = InitSecurityBridge.BLANK_STRING;
            if (aheName2 == null) {
                aheName2 = InitSecurityBridge.BLANK_STRING;
            }
            aHETemplateItem.name = aheName2;
            String aheVersion2 = bVar.getAheVersion();
            aHETemplateItem.version = (aheVersion2 == null || (lI = s.i(aheVersion2)) == null) ? 1L : lI.longValue();
            String aheUrl2 = bVar.getAheUrl();
            if (aheUrl2 != null) {
                str = aheUrl2;
            }
            aHETemplateItem.templateUrl = str;
            this.f.a(aHETemplateItem, jSONObject, this.e, bVar.getComponent());
        }
    }

    public ServiceBlockProvider(@NotNull x0 x0Var) {
        i.f(x0Var, "aheEngineRouter");
        this.a = x0Var;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "639648223")) {
            return (ServiceBlockHolder) iSurgeon.surgeon$dispatch("639648223", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131560970, viewGroup, viewGroup, "parent", false);
        FrameLayout frameLayout = (FrameLayout) viewB.findViewById(2131366334);
        i.e(frameLayout, "container");
        return new ServiceBlockHolder(viewB, frameLayout, this.a);
    }
}
