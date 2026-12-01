package com.aliexpress.component.ahe.ext;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import com.ahe.android.hybridengine.AHEEngineConfig;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.h;
import com.ahe.android.hybridengine.r0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.service.utils.l;
import d5.g;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEWrapperView extends FrameLayout implements w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String DATA = "data";
    public static final String MODULE_NAME = "moduleName";
    public static final String TEMPLATE = "template";
    public static final String TEMPLATE_INFO = "templateInfo";

    @Nullable
    public AHERootView a;

    @Nullable
    public AHETemplateItem b;

    @Nullable
    public AHETemplateItem c;

    @Nullable
    public JSONObject d;

    @Nullable
    AHEngine dinamicXEngine;
    public String e;
    boolean isInit;
    boolean needRebind;

    public class a implements g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ r0 a;

        /* JADX INFO: renamed from: com.aliexpress.component.ahe.ext.AHEWrapperView$a$a, reason: collision with other inner class name */
        public class RunnableC0083a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public RunnableC0083a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-916897524")) {
                    iSurgeon.surgeon$dispatch("-916897524", new Object[]{this});
                    return;
                }
                a aVar = a.this;
                AHEWrapperView aHEWrapperView = AHEWrapperView.this;
                aHEWrapperView.b = aHEWrapperView.dinamicXEngine.m(aHEWrapperView.c);
                AHEWrapperView.this.b(aVar.a);
            }
        }

        public a(r0 r0Var) {
            this.a = r0Var;
        }

        public final void onNotificationListener(d5.c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-372255765")) {
                iSurgeon.surgeon$dispatch("-372255765", new Object[]{this, cVar});
            } else {
                AHEWrapperView.this.post(new RunnableC0083a());
            }
        }
    }

    public AHEWrapperView(@NonNull Context context) {
        super(context);
        this.isInit = false;
        this.needRebind = false;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1155961369")) {
            iSurgeon.surgeon$dispatch("-1155961369", new Object[]{this});
            return;
        }
        if (this.e == null) {
            this.e = "dxWrapperView";
        }
        this.dinamicXEngine = new AHEngine(new AHEEngineConfig(this.e));
        this.isInit = true;
    }

    public final boolean b(r0 r0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1622245206")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1622245206", new Object[]{this, r0Var})).booleanValue();
        }
        if (this.b != null) {
            try {
                f0 f0VarJ = this.dinamicXEngine.j(getContext(), this.b);
                Object obj = f0VarJ.a;
                if (obj == null) {
                    h hVarA = f0VarJ.a();
                    if (hVarA != null) {
                        l.c("DXWrapperView", "createViewHolderInternal", new Object[]{"errorDesc", hVarA.toString()});
                    }
                    return true;
                }
                this.a = (AHERootView) obj;
                removeAllViews();
                addView(this.a);
            } catch (Exception e) {
                l.c("DXWrapperView", e.getMessage(), new Object[0]);
                return true;
            }
        }
        AHERootView aHERootView = this.a;
        if (aHERootView != null && aHERootView.getContext() != null && this.a.getAHETemplateItem() != null) {
            Context context = this.a.getContext();
            AHETemplateItem aHETemplateItem = this.a.getAHETemplateItem();
            f0 f0VarX = this.dinamicXEngine.X(context, this.a, aHETemplateItem, this.d, -1, new AHERenderOptions.a().c(o6.d.e()).k(o6.d.f()).j(r0Var).a());
            if (f0VarX.c()) {
                l.c("DXWrapperView", android.taobao.windvane.embed.a.c("bindData error:", aHETemplateItem.name + aHETemplateItem.version), new Object[0]);
                h hVarA2 = f0VarX.a();
                if (hVarA2 != null) {
                    l.c("DXWrapperView", "bindData errorDesc:" + hVarA2.toString(), new Object[0]);
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-221992032")) {
            iSurgeon.surgeon$dispatch("-221992032", new Object[]{this, configuration});
            return;
        }
        super.onConfigurationChanged(configuration);
        AHEngine aHEngine = this.dinamicXEngine;
        if (aHEngine != null) {
            aHEngine.c0();
        }
        this.needRebind = true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        AHEngine aHEngine;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1743472162")) {
            iSurgeon.surgeon$dispatch("1743472162", new Object[]{this});
        } else {
            if (!this.isInit || (aHEngine = this.dinamicXEngine) == null) {
                return;
            }
            aHEngine.B();
        }
    }

    public void render(AHEngine aHEngine, r0 r0Var, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-853948629")) {
            iSurgeon.surgeon$dispatch("-853948629", new Object[]{this, aHEngine, r0Var, map});
            return;
        }
        try {
            if (!this.needRebind && this.d == map.get(DATA)) {
                return;
            }
            this.needRebind = false;
            this.d = (JSONObject) map.get(DATA);
            this.e = (String) map.get(MODULE_NAME);
            this.dinamicXEngine = aHEngine;
            if (aHEngine == null) {
                a();
            }
            this.dinamicXEngine.U(new a(r0Var));
            if (map.get(TEMPLATE) != null && (map.get(TEMPLATE) instanceof AHETemplateItem)) {
                AHETemplateItem aHETemplateItem = (AHETemplateItem) map.get(TEMPLATE);
                this.c = aHETemplateItem;
                this.b = this.dinamicXEngine.m(aHETemplateItem);
            } else if (map.get(TEMPLATE_INFO) != null && (map.get(TEMPLATE_INFO) instanceof Map)) {
                try {
                    Map map2 = (Map) map.get(TEMPLATE_INFO);
                    String str = (String) map2.get("version");
                    String str2 = (String) map2.get("name");
                    String str3 = (String) map2.get(DialogData.ActionBtn.ACTION_URL);
                    if (str != null && str2 != null && str3 != null) {
                        AHETemplateItem aHETemplateItem2 = new AHETemplateItem();
                        aHETemplateItem2.templateUrl = str3;
                        aHETemplateItem2.version = Long.parseLong(str);
                        aHETemplateItem2.name = str2;
                        this.c = aHETemplateItem2;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(this.c);
                        this.dinamicXEngine.k(arrayList);
                        this.b = this.dinamicXEngine.m(this.c);
                    }
                } catch (Exception e) {
                    l.a("DXWrapperView", "on construact DXTemplateItem", new Object[]{e});
                }
            }
            b(r0Var);
        } catch (Exception e2) {
            l.c("DXWrapperView", "DynamicDinamicView bind error", new Object[]{e2.getMessage()});
        }
    }

    public AHEWrapperView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isInit = false;
        this.needRebind = false;
    }

    public AHEWrapperView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isInit = false;
        this.needRebind = false;
        if (context instanceof x) {
            ((x) context).getLifecycle().a(this);
        }
    }
}
