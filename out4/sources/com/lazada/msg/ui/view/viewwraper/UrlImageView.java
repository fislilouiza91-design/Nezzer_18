package com.lazada.msg.ui.view.viewwraper;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.swiperefreshlayout.widget.CircularProgressDrawable;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.aliexpress.painter.image.shape.PainterShapeType;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.d;
import com.aliexpress.service.utils.l;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.IMRemoteImageView;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import xp1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UrlImageView extends IMRemoteImageView implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final String c0;

    public UrlImageView(Context context) {
        this(context, null);
    }

    @Override // xp1.b
    public boolean addFeature(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1277312112")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1277312112", new Object[]{this, obj})).booleanValue();
        }
        return false;
    }

    @Override // xp1.b
    public void asyncSetImageUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "912199189")) {
            iSurgeon.surgeon$dispatch("912199189", new Object[]{this, str});
        } else {
            load(str);
        }
    }

    public PainterScaleType getPainterScaleTypeFromXml(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1333091045")) {
            return (PainterScaleType) iSurgeon.surgeon$dispatch("-1333091045", new Object[]{this, Integer.valueOf(i)});
        }
        PainterScaleType painterScaleTypeFromXml = super.getPainterScaleTypeFromXml(i);
        return painterScaleTypeFromXml == PainterScaleType.NONE ? PainterScaleType.CENTER_CROP : painterScaleTypeFromXml;
    }

    public void load(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "150404393")) {
            iSurgeon.surgeon$dispatch("150404393", new Object[]{this, str});
            return;
        }
        super.load(str, ((RemoteImageView) this).mDefaultDrawable);
        l.a(this.c0, "load, " + str + AVFSCacheConstants.COMMA_SEP + this, new Object[0]);
    }

    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "546591342")) {
            iSurgeon.surgeon$dispatch("546591342", new Object[]{this});
            return;
        }
        super.onPause();
        l.a(this.c0, "onPause, " + getImageUrl() + AVFSCacheConstants.COMMA_SEP + this, new Object[0]);
    }

    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1412248921")) {
            iSurgeon.surgeon$dispatch("1412248921", new Object[]{this});
            return;
        }
        super.onResume();
        l.a(this.c0, "onResume, " + getImageUrl() + AVFSCacheConstants.COMMA_SEP + this, new Object[0]);
    }

    public void release() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-719214658")) {
            iSurgeon.surgeon$dispatch("-719214658", new Object[]{this});
            return;
        }
        super.release();
        l.a(this.c0, "release, " + getImageUrl() + AVFSCacheConstants.COMMA_SEP + this, new Object[0]);
    }

    @Override // xp1.b
    public boolean removeFeature(Class cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-151246450")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-151246450", new Object[]{this, cls})).booleanValue();
        }
        return false;
    }

    @Override // xp1.b
    public void setAutoRelease(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "536005189")) {
            iSurgeon.surgeon$dispatch("536005189", new Object[]{this, Boolean.valueOf(z)});
        }
    }

    @Override // xp1.b
    public void setErrorImageResId(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-626208380")) {
            iSurgeon.surgeon$dispatch("-626208380", new Object[]{this, Integer.valueOf(i)});
        } else {
            setErrorDrawable(getResources().getDrawable(i));
        }
    }

    @Override // xp1.b
    public void setImageUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-381637415")) {
            iSurgeon.surgeon$dispatch("-381637415", new Object[]{this, str});
        } else {
            load(str);
        }
    }

    public void setLocalImageUrl(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-908188068")) {
            iSurgeon.surgeon$dispatch("-908188068", new Object[]{this, str, str2});
        } else {
            setImageUrl(str2);
        }
    }

    public void setOosImageUrl(String str, String str2, CircularProgressDrawable circularProgressDrawable, GetResultListener getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "253054179")) {
            iSurgeon.surgeon$dispatch("253054179", new Object[]{this, str, str2, circularProgressDrawable, getResultListener});
        } else {
            setImageUrl(str2);
        }
    }

    @Override // xp1.b
    public void setPlaceHoldForeground(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1965419010")) {
            iSurgeon.surgeon$dispatch("1965419010", new Object[]{this, drawable});
        }
    }

    @Override // xp1.b
    public void setPlaceHoldImageResId(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-564608414")) {
            iSurgeon.surgeon$dispatch("-564608414", new Object[]{this, Integer.valueOf(i)});
        } else {
            setDefaultDrawable(getResources().getDrawable(i));
        }
    }

    @Override // xp1.b
    public void setSkipAutoSize(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "307556416")) {
            iSurgeon.surgeon$dispatch("307556416", new Object[]{this, Boolean.valueOf(z)});
        }
    }

    public UrlImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public UrlImageView(Context context, AttributeSet attributeSet, int i) {
        float dimension;
        super(context, attributeSet);
        this.c0 = "UrlImageView";
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-260733208")) {
            iSurgeon.surgeon$dispatch("-260733208", new Object[]{this, context, attributeSet, Integer.valueOf(i)});
            return;
        }
        int i2 = -1;
        if (context == null || attributeSet == null) {
            dimension = BitmapDescriptorFactory.HUE_RED;
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.K1, i, 0);
            i2 = typedArrayObtainStyledAttributes.getInt(3, -1);
            dimension = typedArrayObtainStyledAttributes.getDimension(2, BitmapDescriptorFactory.HUE_RED);
            typedArrayObtainStyledAttributes.recycle();
        }
        if (i2 == 0) {
            setPainterImageShapeType(PainterShapeType.CIRCLE);
        } else if (dimension > BitmapDescriptorFactory.HUE_RED) {
            cornerRadius((int) dimension);
            setPainterImageShapeType(PainterShapeType.ROUND_CORNER);
        } else {
            setPainterImageShapeType(PainterShapeType.NONE);
        }
        setFadeIn(false);
    }
}
