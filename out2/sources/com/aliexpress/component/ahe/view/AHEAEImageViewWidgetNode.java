package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEImageWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import java.util.HashMap;
import java.util.WeakHashMap;
import p4.o;
import p4.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEImageViewWidgetNode extends AHEImageWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int STATE_INIT = -1;
    private static final int STATE_PAUSE = 1;
    private static final int STATE_RESUME = 0;
    private int state = -1;

    @WidgetNode(id = 7700670404894374791L)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1737650030") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1737650030", new Object[]{this, obj}) : new AHEAEImageViewWidgetNode();
        }
    }

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ HashMap a;

        public a(HashMap map) {
            this.a = map;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1170900411")) {
                iSurgeon.surgeon$dispatch("-1170900411", new Object[]{this});
            } else {
                ke.i.u("dx_local_image", this.a);
            }
        }
    }

    private void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1045908820")) {
            iSurgeon.surgeon$dispatch("-1045908820", new Object[]{this});
            return;
        }
        if (this.state == 1 || !(getAHERuntimeContext().K() instanceof RemoteImageView)) {
            return;
        }
        RemoteImageView remoteImageViewK = getAHERuntimeContext().K();
        View viewK = getAHERuntimeContext().K();
        WeakHashMap weakHashMap = ViewCompat.a;
        if (ViewCompat.g.b(viewK)) {
            remoteImageViewK.setTag(2131362103, Boolean.TRUE);
            if (remoteImageViewK.getDrawable() instanceof nf1.c) {
                remoteImageViewK.getDrawable().stop();
            }
        } else {
            remoteImageViewK.onPause();
        }
        this.state = 1;
    }

    private void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-710615845")) {
            iSurgeon.surgeon$dispatch("-710615845", new Object[]{this});
            return;
        }
        if (this.state == 0 || !(getAHERuntimeContext().K() instanceof RemoteImageView)) {
            return;
        }
        RemoteImageView remoteImageViewK = getAHERuntimeContext().K();
        if (Boolean.TRUE.equals(remoteImageViewK.getTag(2131362103))) {
            if (remoteImageViewK.getDrawable() instanceof nf1.c) {
                remoteImageViewK.getDrawable().start();
            }
            remoteImageViewK.setTag(2131362103, null);
        } else {
            remoteImageViewK.onResume();
            remoteImageViewK.setTag(2131362103, null);
        }
        this.state = 0;
    }

    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1799070167") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1799070167", new Object[]{this, obj}) : new AHEAEImageViewWidgetNode();
    }

    public boolean onEvent(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2110392485")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2110392485", new Object[]{this, cVar})).booleanValue();
        }
        if (cVar.c()) {
            return super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onEvent(cVar);
        }
        try {
            if (isAutoRelease()) {
                if (cVar instanceof p) {
                    onPause();
                } else if (cVar instanceof o) {
                    onResume();
                }
            }
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d("DXAEImageViewWidgetNode", e, new Object[0]);
        }
        return super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onEvent(cVar);
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-814628873")) {
            iSurgeon.surgeon$dispatch("-814628873", new Object[]{this, context, view});
            return;
        }
        if (getAHERuntimeContext() != null && view != null) {
            view.setTag(2131362094, getAHERuntimeContext().m());
        }
        super.onRenderView(context, view);
        this.state = 0;
        try {
            if (getAHERuntimeContext() != null && getAHERuntimeContext().k() != null && view != null) {
                view.setTag(2131362125, "ahe_" + getAHERuntimeContext().k().getName() + "_" + getAHERuntimeContext().k().getVersion());
            }
            String imageName = getImageName();
            if (TextUtils.isEmpty(imageName)) {
                return;
            }
            HashMap map = new HashMap();
            map.put("imageName", imageName);
            if (getAHERuntimeContext() != null) {
                if (!TextUtils.isEmpty(getAHERuntimeContext().m())) {
                    map.put("bizType", getAHERuntimeContext().m());
                }
                AHETemplateItem aHETemplateItemK = getAHERuntimeContext().k();
                if (aHETemplateItemK != null) {
                    if (!TextUtils.isEmpty(aHETemplateItemK.name)) {
                        map.put("name", aHETemplateItemK.name);
                    }
                    if (!TextUtils.isEmpty(String.valueOf(aHETemplateItemK.version))) {
                        map.put("version", String.valueOf(aHETemplateItemK.version));
                    }
                    if (!TextUtils.isEmpty(aHETemplateItemK.templateUrl)) {
                        map.put(DialogData.ActionBtn.ACTION_URL, aHETemplateItemK.templateUrl);
                    }
                }
            }
            ((com.alibaba.arch.e) hh0.a.a()).a.execute(new a(map));
        } catch (Exception unused) {
        }
    }
}
