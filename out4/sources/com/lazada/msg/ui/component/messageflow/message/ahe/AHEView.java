package com.lazada.msg.ui.component.messageflow.message.ahe;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.MessageCodeConverter;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated
public class AHEView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final /* synthetic */ int e = 0;
    public FrameLayout.LayoutParams a;
    public View.OnLongClickListener b;

    @Nullable
    public h c;

    @Nullable
    public i d;
    a mCheckForLongPress;
    AHETemplateItem mCurItem;
    x0 mRenderEngine;
    AHERootView mRootView;

    public final class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1255708966")) {
                iSurgeon.surgeon$dispatch("-1255708966", new Object[]{this});
                return;
            }
            AHEView aHEView = AHEView.this;
            if (aHEView.b != null) {
                aHEView.b.onLongClick(aHEView);
            }
        }
    }

    public static class b {
        public final boolean a;

        @Nullable
        public final com.ahe.android.hybridengine.h b;

        public b(@Nullable com.ahe.android.hybridengine.h hVar, boolean z) {
            this.a = z;
            this.b = hVar;
        }
    }

    public AHEView(@NonNull Context context) {
        super(context);
        b();
    }

    public final void a(@NonNull AHETemplateItem aHETemplateItem, @Nullable i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2125580060")) {
            iSurgeon.surgeon$dispatch("2125580060", new Object[]{this, aHETemplateItem, iVar});
            return;
        }
        if (com.aliexpress.service.utils.a.n(getContext())) {
            h hVar = this.c;
            if (hVar == null) {
                d(aHETemplateItem, iVar);
            } else if (hVar.startDownloadForResult(aHETemplateItem)) {
                d(aHETemplateItem, iVar);
            }
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1408223959")) {
            iSurgeon.surgeon$dispatch("1408223959", new Object[]{this});
        }
    }

    public final boolean c(@NonNull AHETemplateItem aHETemplateItem, boolean z, boolean z2, @Nullable i iVar) {
        AHERootView aHERootView;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "397704236")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("397704236", new Object[]{this, aHETemplateItem, Boolean.valueOf(z), Boolean.valueOf(z2), iVar})).booleanValue();
        }
        AHETemplateItem aHETemplateItem2 = this.mCurItem;
        if (aHETemplateItem2 == null || !aHETemplateItem2.equals(aHETemplateItem)) {
            reset();
            this.mCurItem = aHETemplateItem;
            if (!z) {
                AHETemplateItem aHETemplateItemF = this.mRenderEngine.f(aHETemplateItem);
                if (aHETemplateItemF != null) {
                    if (aHETemplateItemF.getVersion() < aHETemplateItem.getVersion() && z2) {
                        a(aHETemplateItem, iVar);
                    }
                    aHETemplateItem = aHETemplateItemF;
                } else if (z2) {
                    a(aHETemplateItem, iVar);
                    return false;
                }
                return false;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "306660806")) {
                aHERootView = (AHERootView) iSurgeon2.surgeon$dispatch("306660806", new Object[]{this, aHETemplateItem});
            } else {
                try {
                    f0 f0VarD = this.mRenderEngine.d(getContext(), this, aHETemplateItem);
                    aHERootView = (f0VarD == null || (obj = f0VarD.a) == null) ? null : (AHERootView) obj;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            this.mRootView = aHERootView;
            if (aHERootView != null) {
                FrameLayout.LayoutParams layoutParams = this.a;
                if (layoutParams != null) {
                    addView((View) aHERootView, (ViewGroup.LayoutParams) layoutParams);
                } else {
                    addView(aHERootView);
                }
            }
            return false;
        }
        return true;
    }

    public final void d(@NonNull AHETemplateItem aHETemplateItem, @Nullable i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2029213736")) {
            iSurgeon.surgeon$dispatch("2029213736", new Object[]{this, aHETemplateItem, iVar});
        } else if (iVar != null) {
            iVar.a(aHETemplateItem);
        } else {
            this.mRenderEngine.e(Collections.singletonList(aHETemplateItem));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2070251307")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2070251307", new Object[]{this, motionEvent})).booleanValue();
        }
        if (motionEvent.getAction() == 0) {
            if (this.mCheckForLongPress == null) {
                this.mCheckForLongPress = new a();
            }
            postDelayed(this.mCheckForLongPress, ViewConfiguration.getLongPressTimeout());
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            removeCallbacks(this.mCheckForLongPress);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public FrameLayout.LayoutParams getRootLayoutParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-949321916") ? (FrameLayout.LayoutParams) iSurgeon.surgeon$dispatch("-949321916", new Object[]{this}) : this.a;
    }

    public void onRootViewAppear() {
        x0 x0Var;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1041188396")) {
            iSurgeon.surgeon$dispatch("1041188396", new Object[]{this});
            return;
        }
        MessageLog.d("NJView", "onRootViewAppear");
        if (this.mRootView == null || (x0Var = this.mRenderEngine) == null) {
            return;
        }
        x0Var.h().F(this.mRootView);
    }

    public void onRootViewDisappear() {
        x0 x0Var;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1682644730")) {
            iSurgeon.surgeon$dispatch("-1682644730", new Object[]{this});
            return;
        }
        MessageLog.d("NJView", "onRootViewDisappear");
        if (this.mRootView == null || (x0Var = this.mRenderEngine) == null) {
            return;
        }
        x0Var.h().H(this.mRootView);
    }

    public void renderView(@NonNull MessageVO messageVO, int i, @NonNull BizType bizType) {
        String jSONString;
        ArrayList arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1472714453")) {
            iSurgeon.surgeon$dispatch("-1472714453", new Object[]{this, messageVO, Integer.valueOf(i), bizType});
            return;
        }
        String str = messageVO.type;
        if (this.mRootView == null || this.mCurItem == null) {
            MessageLog.e("NJView", "error, njRootView: " + this.mRootView + ", curItem: " + this.mCurItem);
            return;
        }
        try {
            b bVarRenderView = renderView(nn1.b.b(messageVO, getContext(), str, bizType));
            boolean z = bVarRenderView.a;
            com.ahe.android.hybridengine.h hVar = bVarRenderView.b;
            if (z) {
                return;
            }
            if (("renderView hasError: cardType: " + str + ", msgId: " + MessageCodeConverter.getMessageId(messageVO.code) + ", cardIdentifier: " + this.mCurItem.getIdentifier() + ", error: " + hVar) != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-50439910")) {
                    jSONString = (String) iSurgeon2.surgeon$dispatch("-50439910", new Object[]{this, hVar});
                } else if (hVar == null || (arrayList = hVar.c) == null) {
                    jSONString = null;
                } else {
                    try {
                        jSONString = JSON.toJSONString(arrayList);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        jSONString = null;
                    }
                }
            } else {
                jSONString = "unknown";
            }
            MessageLog.e("NJView", jSONString);
        } catch (Exception e3) {
            e3.printStackTrace();
            MessageLog.e("NJView", "renderView exception: cardType:" + str + ",msgId:" + MessageCodeConverter.getMessageId(messageVO.code) + ",error:" + e3.toString());
        }
    }

    public void reset() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "87795604")) {
            iSurgeon.surgeon$dispatch("87795604", new Object[]{this});
            return;
        }
        this.mCurItem = null;
        this.mRootView = null;
        removeAllViews();
    }

    public void setDownloadChecker(@Nullable h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1193345758")) {
            iSurgeon.surgeon$dispatch("-1193345758", new Object[]{this, hVar});
        } else {
            this.c = hVar;
        }
    }

    public void setExtraOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "693783525")) {
            iSurgeon.surgeon$dispatch("693783525", new Object[]{this, onLongClickListener});
        } else {
            this.b = onLongClickListener;
        }
    }

    public void setRenderEngine(@NonNull x0 x0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "570786196")) {
            iSurgeon.surgeon$dispatch("570786196", new Object[]{this, x0Var});
        } else {
            setRenderEngine(x0Var, null);
        }
    }

    public void setRootLayoutParams(FrameLayout.LayoutParams layoutParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1458065334")) {
            iSurgeon.surgeon$dispatch("-1458065334", new Object[]{this, layoutParams});
            return;
        }
        AHERootView aHERootView = this.mRootView;
        if (aHERootView != null) {
            aHERootView.setLayoutParams(layoutParams);
        }
        this.a = layoutParams;
    }

    public boolean setTemplateInfo(@NonNull AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1961468059") ? ((Boolean) iSurgeon.surgeon$dispatch("-1961468059", new Object[]{this, aHETemplateItem})).booleanValue() : setTemplateInfo(aHETemplateItem, this.d);
    }

    public boolean setTemplateInfoSkipCheck(@NonNull AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1394456596") ? ((Boolean) iSurgeon.surgeon$dispatch("1394456596", new Object[]{this, aHETemplateItem})).booleanValue() : c(aHETemplateItem, true, false, null);
    }

    public void setRenderEngine(@NonNull x0 x0Var, @Nullable i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1278347243")) {
            iSurgeon.surgeon$dispatch("-1278347243", new Object[]{this, x0Var, iVar});
        } else {
            this.mRenderEngine = x0Var;
            this.d = iVar;
        }
    }

    public boolean setTemplateInfo(@NonNull AHETemplateItem aHETemplateItem, @Nullable i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "869571180") ? ((Boolean) iSurgeon.surgeon$dispatch("869571180", new Object[]{this, aHETemplateItem, iVar})).booleanValue() : setTemplateInfo(aHETemplateItem, true, iVar);
    }

    public AHEView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }

    public boolean setTemplateInfo(@NonNull AHETemplateItem aHETemplateItem, boolean z, @Nullable i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-621569670") ? ((Boolean) iSurgeon.surgeon$dispatch("-621569670", new Object[]{this, aHETemplateItem, Boolean.valueOf(z), iVar})).booleanValue() : c(aHETemplateItem, false, z, iVar);
    }

    public AHEView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        b();
    }

    public b renderView(@NonNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1591584291")) {
            return (b) iSurgeon.surgeon$dispatch("1591584291", new Object[]{this, jSONObject});
        }
        try {
            f0 f0VarT = this.mRenderEngine.t(this.mRootView, jSONObject);
            Object obj = f0VarT.a;
            if (obj == null) {
                com.ahe.android.hybridengine.h hVarA = f0VarT.a();
                if (hVarA != null) {
                    return new b(hVarA, false);
                }
            } else {
                AHERootView aHERootView = (AHERootView) obj;
                aHERootView.setLongClickable(true);
                aHERootView.setOnLongClickListener(new g());
            }
            return new b(null, true);
        } catch (Exception e2) {
            e2.printStackTrace();
            return new b(null, false);
        }
    }
}
