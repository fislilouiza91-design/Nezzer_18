package com.aliexpress.android.globalhouyiadapter.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import c40.l;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.factory.PLViewInfo;
import com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@PLViewInfo(type = "image")
public class PopLayerImageView extends AEBasePopLayerView<RemoteImageView, com.aliexpress.android.globalhouyi.trigger.k> implements View.OnTouchListener, View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String houyiTrack;
    public String spm;
    public String trackUuid;
    public final String u;
    public boolean v;

    public class a implements we.h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ com.aliexpress.android.globalhouyi.trigger.k a;
        public final /* synthetic */ String b;
        public final /* synthetic */ PopLayerImageView c;

        public a(com.aliexpress.android.globalhouyi.trigger.k kVar, PopLayerImageView popLayerImageView, String str) {
            this.c = popLayerImageView;
            this.a = kVar;
            this.b = str;
        }

        public final boolean a(ImageView imageView, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1044646306")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1044646306", new Object[]{this, imageView, obj})).booleanValue();
            }
            PopLayerImageView popLayerImageView = this.c;
            popLayerImageView.v = true;
            popLayerImageView.displayMe();
            if (!popLayerImageView.isSmallImage()) {
                popLayerImageView.increaseReadTimes();
                b40.b.c(((PopLayerBaseView) popLayerImageView).mPopRequest != null ? ((com.aliexpress.android.globalhouyi.trigger.k) ((PopLayerBaseView) popLayerImageView).mPopRequest).w() : null, "PopLayerImageView#displayMe");
            }
            b40.f.f(this.a, "AEPLContentLoadSuccess", androidx.appcompat.widget.k.b("loadType", "image"));
            return false;
        }

        public final boolean b(ImageView imageView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-234883928")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-234883928", new Object[]{this, imageView})).booleanValue();
            }
            this.c.close();
            HashMap map = new HashMap();
            map.put("reason", "image_download_failed");
            map.put(DialogData.ActionBtn.ACTION_URL, this.b);
            b40.f.f(this.a, "AEPLLoadFailed", map);
            return false;
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;
        public final /* synthetic */ com.aliexpress.android.globalhouyi.trigger.k b;
        public final /* synthetic */ PopLayerImageView c;

        public b(com.aliexpress.android.globalhouyi.trigger.k kVar, PopLayerImageView popLayerImageView, String str) {
            this.c = popLayerImageView;
            this.a = str;
            this.b = kVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str = this.a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1578697340")) {
                iSurgeon.surgeon$dispatch("-1578697340", new Object[]{this, view});
                return;
            }
            try {
                boolean zIsEmpty = TextUtils.isEmpty(str);
                PopLayerImageView popLayerImageView = this.c;
                if (!zIsEmpty) {
                    Nav.d(popLayerImageView.getContext()).z(str);
                }
                popLayerImageView.close();
                popLayerImageView.onImageClicked();
                b40.f.f(this.b, TrackConst.EVENT_POPLAYER_CLICK, null);
                t30.f.f("PopLayerImageView.onClick:clicked.", new Object[0]);
            } catch (Throwable th) {
                t30.f.h("PopLayerImageView. fire event error.", th);
                l.b("PopLayerImageView_onClick_error", th);
            }
        }
    }

    public class c implements d61.f.a<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final Object run(d61.f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1008196066")) {
                return iSurgeon.surgeon$dispatch("1008196066", new Object[]{this, bVar});
            }
            PopLayerImageView popLayerImageView = PopLayerImageView.this;
            LogUtil.d(popLayerImageView.u, "onPopLayerViewDisplayed, trackUuid: " + popLayerImageView.trackUuid, new Object[0]);
            b40.f.f(((PopLayerBaseView) popLayerImageView).mPopRequest, "AEPLDisplay", null);
            return null;
        }
    }

    public PopLayerImageView(Context context) {
        super(context);
        this.v = false;
        this.spm = InitSecurityBridge.BLANK_STRING;
        this.u = getLogTag();
    }

    @Override // com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView
    public void destroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1938577110")) {
            iSurgeon.surgeon$dispatch("-1938577110", new Object[]{this});
            return;
        }
        super.destroyView();
        InnerView innerview = this.mInnerView;
        if (innerview != 0) {
            ((RemoteImageView) innerview).onDestroy();
            this.mInnerView = null;
        }
    }

    public View getContainerView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1503902119") ? (View) iSurgeon.surgeon$dispatch("-1503902119", new Object[]{this, context}) : LayoutInflater.from(context).inflate(2131559426, (ViewGroup) null);
    }

    public String getLogTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-295332317") ? (String) iSurgeon.surgeon$dispatch("-295332317", new Object[]{this}) : "PopLayerImageView";
    }

    public boolean isSmallImage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1429858311")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1429858311", new Object[]{this})).booleanValue();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r6v6, types: [InnerView, android.view.View, com.alibaba.aliexpress.painter.widget.RemoteImageView] */
    public final void j(Context context, com.aliexpress.android.globalhouyi.trigger.k kVar) {
        ImageView.ScaleType scaleType;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1913818374")) {
            iSurgeon.surgeon$dispatch("1913818374", new Object[]{this, context, kVar});
            return;
        }
        setVisibility(4);
        if (y30.f.c().a(com.aliexpress.android.globalhouyi.trigger.k.C(kVar))) {
            if (isSmallImage()) {
                x30.a.h().b(this);
            } else {
                x30.a.h().c(this);
            }
            String strD = com.aliexpress.android.globalhouyi.trigger.k.D(kVar);
            this.trackUuid = strD;
            c40.j.a.f(kVar, strD);
            BaseConfigItem baseConfigItemW = kVar.w();
            JSONObject object = JSON.parseObject(baseConfigItemW.params);
            String string = object.getString("imgUrl");
            String string2 = object.getString("linkUrl");
            try {
                this.spm = object.getString("spm");
                this.houyiTrack = object.getString(TrackConst.TRACK);
            } catch (Exception e) {
                l.a("PopLayerImageView_init", e);
            }
            LogUtil.d(this.u, b.b.a(this.trackUuid, ", imgUrl: ", string, new StringBuilder("loadContent, trackUuid: ")), new Object[0]);
            if (TextUtils.isEmpty(string)) {
                HashMap map = new HashMap();
                map.put("reason", "imgUrl is empty");
                b40.f.f(kVar, "AEPLLoadFailed", map);
                return;
            }
            View containerView = getContainerView(context);
            containerView.setOnTouchListener(this);
            ?? r6 = (RemoteImageView) containerView.findViewById(2131365862);
            r6.requestLayout();
            r6.setImageLoadListener(new a(kVar, this, string));
            r6.load(string);
            String string3 = object.getString("imgFillMode");
            if (TextUtils.isEmpty(string3)) {
                string3 = "ScaleAspectFit";
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "621717203")) {
                scaleType = (ImageView.ScaleType) iSurgeon2.surgeon$dispatch("621717203", new Object[]{string3});
            } else if ("ScaleAspectFit".equals(string3)) {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            } else if ("ScaleAspectFill".equals(string3)) {
                scaleType = ImageView.ScaleType.CENTER_CROP;
            } else if ("ScaleToFill".equals(string3)) {
                scaleType = ImageView.ScaleType.FIT_XY;
            } else {
                scaleType = "SameSizeCentered".equals(string3) ? ImageView.ScaleType.CENTER : ImageView.ScaleType.FIT_CENTER;
            }
            r6.setScaleType(scaleType);
            r6.setOnClickListener(new b(kVar, this, string2));
            this.mInnerView = r6;
            this.mBtnClose = (ImageView) containerView.findViewById(2131364168);
            addView(containerView, new FrameLayout.LayoutParams(-1, -1));
            setupBackground();
            showCloseButton(baseConfigItemW.showCloseBtn);
            setPenetrateAlpha((int) (baseConfigItemW.modalThreshold * 255.0d));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-643002606")) {
            iSurgeon.surgeon$dispatch("-643002606", new Object[]{this, view});
            return;
        }
        if (isSmallImage()) {
            increaseReadTimes();
            Request request = this.mPopRequest;
            b40.b.c(request != 0 ? ((com.aliexpress.android.globalhouyi.trigger.k) request).w() : null, "PopLayerImageView#onClick");
        }
        close();
        onImageCloseClicked();
        b40.f.f(this.mPopRequest, TrackConst.EVENT_POPLAYER_CLOSE_CLICK, null);
    }

    public void onImageClicked() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-631453322")) {
            iSurgeon.surgeon$dispatch("-631453322", new Object[]{this});
        }
    }

    public void onImageCloseClicked() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1370512254")) {
            iSurgeon.surgeon$dispatch("1370512254", new Object[]{this});
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.view.AEBasePopLayerView, com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView.a
    public void onPopLayerViewDisplayed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1765878444")) {
            iSurgeon.surgeon$dispatch("1765878444", new Object[]{this});
        } else {
            super.onPopLayerViewDisplayed();
            d61.e.b().b(new c());
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.view.AEBasePopLayerView, com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView.a
    public void onPopLayerViewRemoved() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-339969843")) {
            iSurgeon.surgeon$dispatch("-339969843", new Object[]{this});
            return;
        }
        super.onPopLayerViewRemoved();
        LogUtil.d(this.u, "onPopLayerViewRemoved, trackUuid: " + this.trackUuid, new Object[0]);
        if (this.v) {
            return;
        }
        b40.f.f(this.mPopRequest, "AEPLDontDisplay", androidx.appcompat.widget.k.b("reason", "removed_before_display"));
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1306437218")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1306437218", new Object[]{this, view, motionEvent})).booleanValue();
        }
        return true;
    }

    public void setupBackground() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1984738850")) {
            iSurgeon.surgeon$dispatch("-1984738850", new Object[]{this});
        } else {
            setBackgroundColor(getContext().getResources().getColor(2131100289));
        }
    }

    @Override // com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView
    public void showCloseButton(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1192627144")) {
            iSurgeon.surgeon$dispatch("-1192627144", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        ImageView imageView = this.mBtnClose;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
            this.mBtnClose.setOnClickListener(this);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView
    public void init(Context context, com.aliexpress.android.globalhouyi.trigger.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "163633185")) {
            iSurgeon.surgeon$dispatch("163633185", new Object[]{this, context, kVar});
            return;
        }
        super.init(context, kVar);
        setPopRequest(kVar);
        b40.f.f(kVar, "AEPLShouldDisplay", null);
        try {
            j(context, kVar);
        } catch (Throwable th) {
            HashMap map = new HashMap();
            map.put("reason", th.getMessage());
            b40.f.f(kVar, "AEPLLoadFailed", map);
            l.b("PopLayerImageView_init", th);
        }
    }
}
