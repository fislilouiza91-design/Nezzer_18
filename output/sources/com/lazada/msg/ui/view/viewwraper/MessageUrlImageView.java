package com.lazada.msg.ui.view.viewwraper;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.swiperefreshlayout.widget.CircularProgressDrawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import dp1.i;
import dp1.m;
import xp1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MessageUrlImageView extends FrameLayout implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f48598a;

    public MessageUrlImageView(Context context) {
        this(context, null);
    }

    @Override // xp1.b
    public boolean addFeature(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "774315909") ? ((Boolean) iSurgeon.surgeon$dispatch("774315909", new Object[]{this, obj})).booleanValue() : this.f48598a.addFeature(obj);
    }

    @Override // xp1.b
    public void asyncSetImageUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "47222122")) {
            iSurgeon.surgeon$dispatch("47222122", new Object[]{this, str});
        } else {
            this.f48598a.asyncSetImageUrl(str);
        }
    }

    public ImageView getImageView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-415237920") ? (ImageView) iSurgeon.surgeon$dispatch("-415237920", new Object[]{this}) : (ImageView) this.f48598a;
    }

    @Override // android.view.View
    public Object getTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1464857660") ? iSurgeon.surgeon$dispatch("1464857660", new Object[]{this}) : getImageView().getTag();
    }

    @Override // xp1.b
    public boolean removeFeature(Class cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1800706915") ? ((Boolean) iSurgeon.surgeon$dispatch("1800706915", new Object[]{this, cls})).booleanValue() : this.f48598a.removeFeature(cls);
    }

    @Override // xp1.b
    public void setAutoRelease(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1764854032")) {
            iSurgeon.surgeon$dispatch("1764854032", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f48598a.setAutoRelease(z12);
        }
    }

    @Override // xp1.b
    public void setErrorImageResId(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-712428849")) {
            iSurgeon.surgeon$dispatch("-712428849", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f48598a.setErrorImageResId(i12);
        }
    }

    @Override // xp1.b
    public void setImageDrawable(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1527964985")) {
            iSurgeon.surgeon$dispatch("-1527964985", new Object[]{this, drawable});
        } else {
            this.f48598a.setImageDrawable(drawable);
        }
    }

    @Override // xp1.b
    public void setImageResource(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "222533040")) {
            iSurgeon.surgeon$dispatch("222533040", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f48598a.setImageResource(i12);
        }
    }

    @Override // xp1.b
    public void setImageUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1205349476")) {
            iSurgeon.surgeon$dispatch("1205349476", new Object[]{this, str});
        } else {
            this.f48598a.setImageUrl(str);
        }
    }

    public void setLocalImageUrl(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1944036751")) {
            iSurgeon.surgeon$dispatch("-1944036751", new Object[]{this, str, str2});
        } else {
            this.f48598a.setImageUrl(str2);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2036845210")) {
            iSurgeon.surgeon$dispatch("2036845210", new Object[]{this, onClickListener});
        } else {
            ((ImageView) this.f48598a).setOnClickListener(onClickListener);
        }
    }

    @Override // android.view.View
    public void setOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1777692442")) {
            iSurgeon.surgeon$dispatch("1777692442", new Object[]{this, onLongClickListener});
        } else {
            ((ImageView) this.f48598a).setOnLongClickListener(onLongClickListener);
        }
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-331810310")) {
            iSurgeon.surgeon$dispatch("-331810310", new Object[]{this, onTouchListener});
        } else {
            ((ImageView) this.f48598a).setOnTouchListener(onTouchListener);
        }
    }

    public void setOosImageUrl(String str, String str2, CircularProgressDrawable circularProgressDrawable, GetResultListener getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1929515566")) {
            iSurgeon.surgeon$dispatch("1929515566", new Object[]{this, str, str2, circularProgressDrawable, getResultListener});
        } else {
            this.f48598a.setImageUrl(str2);
        }
    }

    @Override // xp1.b
    public void setPlaceHoldForeground(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "416545367")) {
            iSurgeon.surgeon$dispatch("416545367", new Object[]{this, drawable});
        } else {
            this.f48598a.setPlaceHoldForeground(drawable);
        }
    }

    @Override // xp1.b
    public void setPlaceHoldImageResId(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1715308077")) {
            iSurgeon.surgeon$dispatch("1715308077", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f48598a.setPlaceHoldImageResId(i12);
        }
    }

    @Override // xp1.b
    public void setSkipAutoSize(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-252835115")) {
            iSurgeon.surgeon$dispatch("-252835115", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f48598a.setSkipAutoSize(z12);
        }
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-11305698")) {
            iSurgeon.surgeon$dispatch("-11305698", new Object[]{this, obj});
        } else {
            getImageView().setTag(obj);
        }
    }

    public MessageUrlImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public Object getTag(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1191407301") ? iSurgeon.surgeon$dispatch("1191407301", new Object[]{this, Integer.valueOf(i12)}) : getImageView().getTag(i12);
    }

    @Override // android.view.View
    public void setTag(int i12, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1609637091")) {
            iSurgeon.surgeon$dispatch("-1609637091", new Object[]{this, Integer.valueOf(i12), obj});
        } else {
            getImageView().setTag(i12, obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MessageUrlImageView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        b bVarC = ((i) m.a().b(i.class)).c(context, attributeSet, i12);
        this.f48598a = bVarC;
        addView((ImageView) bVarC);
    }
}
