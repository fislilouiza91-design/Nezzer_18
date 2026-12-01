package com.aliexpress.android.globalhouyiadapter.view;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import c40.l;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.factory.PLViewInfo;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;
import com.aliexpress.service.utils.x;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@PLViewInfo(type = "smallImage")
public class PopLayerIconView extends PopLayerImageView implements Animator.AnimatorListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public i f20663w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f20664x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f20665y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Handler f20666z;

    public PopLayerIconView(Context context) {
        super(context);
        this.f20664x = false;
        this.f20665y = false;
        this.f20666z = new Handler(Looper.getMainLooper(), new h());
    }

    public static void access$100(PopLayerIconView popLayerIconView, MotionEvent motionEvent) {
        popLayerIconView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "524947344")) {
            iSurgeon.surgeon$dispatch("524947344", new Object[]{popLayerIconView, motionEvent});
            return;
        }
        if (popLayerIconView.f20664x || popLayerIconView.f20665y) {
            return;
        }
        View viewFindViewById = popLayerIconView.findViewById(2131366455);
        View viewFindViewById2 = popLayerIconView.findViewById(2131365862);
        if (viewFindViewById == null || !viewFindViewById.isAttachedToWindow()) {
            return;
        }
        if (motionEvent.getX() <= viewFindViewById.getLeft() || motionEvent.getX() >= viewFindViewById.getRight() || motionEvent.getY() <= viewFindViewById.getTop() || motionEvent.getY() >= viewFindViewById.getBottom()) {
            float width = (float) (((double) viewFindViewById2.getWidth()) * 0.8d);
            if (popLayerIconView.l()) {
                width = -width;
            }
            ObjectAnimator duration = ObjectAnimator.ofFloat(viewFindViewById, "translationX", 0.0f, width).setDuration(250L);
            duration.setInterpolator(new AccelerateDecelerateInterpolator());
            duration.addListener(popLayerIconView);
            duration.start();
            popLayerIconView.f20665y = true;
        }
    }

    public static boolean k(Message message) {
        if (message.what != 0) {
            return false;
        }
        PopLayerIconView popLayerIconView = (PopLayerIconView) message.obj;
        popLayerIconView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1941376916")) {
            iSurgeon.surgeon$dispatch("1941376916", new Object[]{popLayerIconView});
        } else if (!popLayerIconView.f20664x && popLayerIconView.f20665y) {
            View viewFindViewById = popLayerIconView.findViewById(2131366455);
            View viewFindViewById2 = popLayerIconView.findViewById(2131365862);
            if (viewFindViewById != null && viewFindViewById.isAttachedToWindow()) {
                float width = (float) (((double) viewFindViewById2.getWidth()) * 0.8d);
                if (popLayerIconView.l()) {
                    width = -width;
                }
                ObjectAnimator duration = ObjectAnimator.ofFloat(viewFindViewById, "translationX", width, 0.0f).setDuration(250L);
                duration.setInterpolator(new AccelerateDecelerateInterpolator());
                duration.addListener(popLayerIconView);
                duration.start();
                popLayerIconView.f20665y = false;
            }
        }
        return true;
    }

    @Override // com.aliexpress.android.globalhouyiadapter.view.PopLayerImageView
    public View getContainerView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "213368721")) {
            return (View) iSurgeon.surgeon$dispatch("213368721", new Object[]{this, context});
        }
        View viewInflate = LayoutInflater.from(context).inflate(2131559425, (ViewGroup) null);
        if (viewInflate == null) {
            return null;
        }
        return viewInflate;
    }

    @Override // com.aliexpress.android.globalhouyiadapter.view.PopLayerImageView
    public String getLogTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "340473323") ? (String) iSurgeon.surgeon$dispatch("340473323", new Object[]{this}) : "PopLayerIconView";
    }

    @Override // com.aliexpress.android.globalhouyiadapter.view.PopLayerImageView
    public boolean isSmallImage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1071334863")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1071334863", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "501965989")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("501965989", new Object[]{this})).booleanValue();
        }
        return getLayoutDirection() == 1;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2067907839")) {
            iSurgeon.surgeon$dispatch("2067907839", new Object[]{this, animator});
        } else {
            this.f20664x = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1871359632")) {
            iSurgeon.surgeon$dispatch("1871359632", new Object[]{this, animator});
        } else {
            this.f20664x = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "86516158")) {
            iSurgeon.surgeon$dispatch("86516158", new Object[]{this, animator});
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1635874793")) {
            iSurgeon.surgeon$dispatch("1635874793", new Object[]{this, animator});
        } else {
            this.f20664x = true;
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.view.PopLayerImageView
    public void onImageClicked() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1575103170")) {
            iSurgeon.surgeon$dispatch("-1575103170", new Object[]{this});
            return;
        }
        super.onImageClicked();
        try {
            if (x.f(this.spm)) {
                ke.i.N(this.spm);
            }
            HashMap map = new HashMap();
            map.put(TrackConst.HOUYI_TRACK, this.houyiTrack);
            map.put("popTrackTag", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            aj1.j.b("poplayer", "Event_Floatnotice_Click", this.spm, map);
        } catch (Exception e12) {
            l.a("onIconViewCLicked", e12);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.view.PopLayerImageView
    public void onImageCloseClicked() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1428647094")) {
            iSurgeon.surgeon$dispatch("1428647094", new Object[]{this});
            return;
        }
        super.onImageCloseClicked();
        try {
            HashMap map = new HashMap();
            map.put(TrackConst.HOUYI_TRACK, this.houyiTrack);
            map.put("popTrackTag", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            aj1.j.b("poplayer", "Event_Floatnotice_Close_Click", this.spm, map);
        } catch (Exception e12) {
            l.a("onIconViewCLicked", e12);
        }
    }

    public void onImageExposure() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-291174466")) {
            iSurgeon.surgeon$dispatch("-291174466", new Object[]{this});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put(TrackConst.HOUYI_TRACK, this.houyiTrack);
            map.put("popTrackTag", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            aj1.j.h("poplayer", "Event_Floatnotice_Exposure", this.spm, map);
        } catch (Exception e12) {
            l.a("onIconViewCLicked", e12);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.view.PopLayerImageView, com.aliexpress.android.globalhouyiadapter.view.AEBasePopLayerView, com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView.a
    public void onPopLayerViewDisplayed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-874717212")) {
            iSurgeon.surgeon$dispatch("-874717212", new Object[]{this});
            return;
        }
        super.onPopLayerViewDisplayed();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1641500281")) {
            iSurgeon2.surgeon$dispatch("1641500281", new Object[]{this});
        } else if (getContext() instanceof dg0.c) {
            this.f20663w = new i(this, com.aliexpress.android.globalhouyiadapter.g.e().b());
            ((dg0.c) getContext()).subscribeGlobalTouchEvent(this.f20663w);
        }
        onImageExposure();
    }

    @Override // com.aliexpress.android.globalhouyiadapter.view.PopLayerImageView, com.aliexpress.android.globalhouyiadapter.view.AEBasePopLayerView, com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView.a
    public void onPopLayerViewRemoved() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-306963451")) {
            iSurgeon.surgeon$dispatch("-306963451", new Object[]{this});
            return;
        }
        super.onPopLayerViewRemoved();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1185815186")) {
            iSurgeon2.surgeon$dispatch("1185815186", new Object[]{this});
        } else if ((getContext() instanceof dg0.c) && this.f20663w != null) {
            ((dg0.c) getContext()).unSubscribeGlobalTouchEvent(this.f20663w);
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.view.PopLayerImageView
    public void setupBackground() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1173113066")) {
            iSurgeon.surgeon$dispatch("-1173113066", new Object[]{this});
        }
    }
}
