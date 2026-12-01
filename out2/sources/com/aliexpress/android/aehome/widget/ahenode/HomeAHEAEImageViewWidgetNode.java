package com.aliexpress.android.aehome.widget.ahenode;

import ah1.d;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.g;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEImageWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.aehome.widget.ahenode.HomeAHEAEImageViewWidgetNode;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.component.ahe.view.AHEAEAnimationViewWidgetNode;
import com.aliexpress.service.utils.l;
import java.util.HashMap;
import java.util.WeakHashMap;
import ke.i;
import kv1.a;
import nf1.c;
import o40.e;
import o40.f;
import o40.h;
import o40.j;
import p4.o;
import p4.p;
import q40.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class HomeAHEAEImageViewWidgetNode extends AHEAEAnimationViewWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int STATE_INIT = -1;
    private static final int STATE_PAUSE = 1;
    private static final int STATE_RESUME = 0;
    private View mView;
    private int state = -1;
    private long renderStartTime = 0;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "397890671") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("397890671", new Object[]{this, obj}) : new HomeAHEAEImageViewWidgetNode();
        }
    }

    private boolean isFromCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-715126406")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-715126406", new Object[]{this})).booleanValue();
        }
        JSONObject jSONObjectT = getAHERuntimeContext().t();
        if (jSONObjectT == null || jSONObjectT.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) == null) {
            return false;
        }
        return Boolean.TRUE.equals(jSONObjectT.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS).get("isFromCache"));
    }

    private boolean isPreloadSuccessAlready(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1831974938")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1831974938", new Object[]{this, view})).booleanValue();
        }
        Object tag = view.getTag(2131363789);
        if (!(tag instanceof String) || !tag.equals(getImageUrl())) {
            return false;
        }
        Object tag2 = view.getTag(2131363788);
        return (tag2 instanceof Boolean) && ((Boolean) tag2).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$processCacheImageRender$0() {
        return "lifecycle--" + getAHERuntimeContext().k().name + ", 缓存图片已经上屏，二次回调刷新: " + getImageUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$processCacheImageRender$1() {
        return "lifecycle--" + getAHERuntimeContext().k().name + ", 网络图片已经上屏，二次回调刷新: " + getImageUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$processCacheImageRender$2(f fVar) {
        return "lifecycle-- , " + getAHERuntimeContext().k().name + ", 开始加载首屏缓存图片：" + fVar.d + " * " + fVar.d + ", " + fVar.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$recordImage$5() {
        return getAHERuntimeContext().k() + " saveImageTime firstScreenImage image -- " + getImageUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$recordImage$6(Exception exc) {
        return d.a(exc, new StringBuilder("catch exception: recordImage: "));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$recordImageLoadEvent$3() {
        try {
            tv.f fVar = tv.f.a;
            boolean zB = fVar.b(this.mView, fVar.a());
            View view = this.mView;
            if (view == null || view.getLayoutParams() == null) {
                return;
            }
            int i = this.mView.getLayoutParams().width;
            int i2 = this.mView.getLayoutParams().height;
            int iOrdinal = this.mView.getScaleType().ordinal();
            if (zB) {
                recordImage(i, i2, iOrdinal);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$recordImageLoadEvent$4(long j) {
        return "lifecycle-- , " + getAHERuntimeContext().k().name + ", 缓存图片加载成功，耗时：" + j + "，url = " + getImageUrl();
    }

    private void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1200176365")) {
            iSurgeon.surgeon$dispatch("1200176365", new Object[]{this});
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
            if (remoteImageViewK.getDrawable() instanceof c) {
                remoteImageViewK.getDrawable().stop();
            }
        } else {
            remoteImageViewK.onPause();
        }
        this.state = 1;
    }

    private void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "198548154")) {
            iSurgeon.surgeon$dispatch("198548154", new Object[]{this});
            return;
        }
        if (this.state == 0 || !(getAHERuntimeContext().K() instanceof RemoteImageView)) {
            return;
        }
        RemoteImageView remoteImageViewK = getAHERuntimeContext().K();
        if (Boolean.TRUE.equals(remoteImageViewK.getTag(2131362103))) {
            if (remoteImageViewK.getDrawable() instanceof c) {
                remoteImageViewK.getDrawable().start();
            }
            remoteImageViewK.setTag(2131362103, null);
        } else {
            remoteImageViewK.onResume();
            remoteImageViewK.setTag(2131362103, null);
        }
        this.state = 0;
    }

    private void onWidgetAppear() {
        g gVarV;
        AHEngine aHEngineE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-286385938")) {
            iSurgeon.surgeon$dispatch("-286385938", new Object[]{this});
            return;
        }
        try {
            AHERuntimeContext aHERuntimeContext = getAHERuntimeContext();
            if (aHERuntimeContext == null || (gVarV = aHERuntimeContext.v()) == null || (aHEngineE = gVarV.e()) == null) {
                return;
            }
            aHEngineE.F(aHERuntimeContext.T());
        } catch (Exception e) {
            b.a.a("home_image_appear", "onWidgetAppear", e.getMessage());
        }
    }

    private void processCacheImageRender(Context context, View view, RemoteImageView remoteImageView, boolean z) {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2080247918")) {
            iSurgeon.surgeon$dispatch("-2080247918", new Object[]{this, context, view, remoteImageView, Boolean.valueOf(z)});
            return;
        }
        if (isPreloadSuccessAlready(view)) {
            if (z) {
                h.a.e(j.a.c0(), new rp0.f(this, 1));
            } else {
                h.a.e(j.a.c0(), new a() { // from class: tv.a
                    public final Object invoke() {
                        return this.a.lambda$processCacheImageRender$1();
                    }
                });
            }
            onWidgetAppear();
            return;
        }
        final f fVarB = tw.f.a.b(getImageUrl());
        if (fVarB != null) {
            int i2 = fVarB.d;
            if (i2 > 0 && (i = fVarB.e) > 0 && remoteImageView.getLayoutParams() != null) {
                remoteImageView.overide(i2, i);
                remoteImageView.getLayoutParams().width = i2;
                remoteImageView.getLayoutParams().height = i;
            }
            h.a.e(j.a.c0(), new a() { // from class: tv.b
                public final Object invoke() {
                    return this.a.lambda$processCacheImageRender$2(fVarB);
                }
            });
        }
        super.onRenderView(context, view);
    }

    private void recordImage(int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1550243831")) {
            iSurgeon.surgeon$dispatch("-1550243831", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        try {
            if (getAHERuntimeContext() == null || getAHERuntimeContext().k() == null) {
                return;
            }
            f fVar = new f(getImageUrl(), getDecideImageUrl(), i, i2);
            fVar.c = getAHERuntimeContext().k().name;
            fVar.f = i3;
            tw.f.a.d(getImageUrl(), fVar);
            h.a.e(j.a.c0(), new a() { // from class: tv.d
                public final Object invoke() {
                    return this.a.lambda$recordImage$5();
                }
            });
        } catch (Exception e) {
            h.a.e(j.a.c0(), new a() { // from class: tv.e
                public final Object invoke() {
                    return HomeAHEAEImageViewWidgetNode.lambda$recordImage$6(e);
                }
            });
        }
    }

    private void recordImageLoadEvent(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1069266837")) {
            iSurgeon.surgeon$dispatch("1069266837", new Object[]{this, cVar});
            return;
        }
        if ("homepage".equals(getAHERuntimeContext().m()) && !e.a.j() && (cVar instanceof AHEImageWidgetNode.c)) {
            boolean zIsFromCache = isFromCache();
            View view = this.mView;
            if (view != null) {
                if (!zIsFromCache) {
                    view.post(new com.aliexpress.android.aeflash.utils.f(this, 7));
                    return;
                }
                final long jCurrentTimeMillis = System.currentTimeMillis() - this.renderStartTime;
                h.a.e(j.a.c0(), new a() { // from class: tv.c
                    public final Object invoke() {
                        return this.a.lambda$recordImageLoadEvent$4(jCurrentTimeMillis);
                    }
                });
                if (isPreloadSuccessAlready(this.mView)) {
                    return;
                }
                saveTagInfo(this.mView, getImageUrl());
            }
        }
    }

    private void saveTagInfo(@Nullable View view, @NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-75509597")) {
            iSurgeon.surgeon$dispatch("-75509597", new Object[]{this, view, str});
        } else if (view != null) {
            view.setTag(2131363789, str);
            view.setTag(2131363788, Boolean.TRUE);
        }
    }

    @Override // com.aliexpress.component.ahe.view.AHEAEAnimationViewWidgetNode, com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNodeV2, com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNode
    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "301078488") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("301078488", new Object[]{this, obj}) : new HomeAHEAEImageViewWidgetNode();
    }

    public boolean disableDecidedUrlWhenAnimated() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1881501200")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1881501200", new Object[]{this})).booleanValue();
        }
        return !x40.e.a.a0();
    }

    @Override // com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNode
    public boolean onEvent(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "991615974")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("991615974", new Object[]{this, cVar})).booleanValue();
        }
        if (cVar.c()) {
            return super.onEvent(cVar);
        }
        try {
            if (isAutoRelease()) {
                if (cVar instanceof p) {
                    onPause();
                } else if (cVar instanceof o) {
                    onResume();
                }
            }
            recordImageLoadEvent(cVar);
        } catch (Exception e) {
            l.d("DXAEImageViewWidgetNode", e, new Object[0]);
        }
        return super.onEvent(cVar);
    }

    @Override // com.aliexpress.component.ahe.view.AHEAEAnimationViewWidgetNode, com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNodeV2, com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "355574742")) {
            iSurgeon.surgeon$dispatch("355574742", new Object[]{this, context, view});
            return;
        }
        boolean zIsFromCache = isFromCache();
        if (getAHERuntimeContext() != null && view != null) {
            view.setTag(2131363176, getAHERuntimeContext().m());
            view.setTag(2131363179, String.valueOf(zIsFromCache));
        }
        this.mView = view;
        RemoteImageView remoteImageView = (RemoteImageView) view;
        this.renderStartTime = System.currentTimeMillis();
        x40.e eVar = x40.e.a;
        if (eVar.a0() && "homepage".equals(getAHERuntimeContext().m())) {
            int measuredHeight = getMeasuredHeight();
            int measuredWidth = getMeasuredWidth();
            if (measuredWidth <= 0 || measuredHeight <= 0) {
                enableDecidedUrl(false);
            } else {
                remoteImageView.overide(measuredWidth, measuredHeight);
                enableDecidedUrl(true);
            }
        }
        if (eVar.a0() && zIsFromCache && "homepage".equals(getAHERuntimeContext().m())) {
            processCacheImageRender(context, view, remoteImageView, zIsFromCache);
        } else {
            super.onRenderView(context, view);
        }
        this.state = 0;
        try {
            if (getAHERuntimeContext() != null && getAHERuntimeContext().k() != null && view != null) {
                view.setTag(2131362125, "ahe_" + getAHERuntimeContext().k().getIdentifier());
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
            i.u("dx_local_image", map);
        } catch (Exception unused) {
        }
    }
}
