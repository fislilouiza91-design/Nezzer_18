package com.ahe.android.hybridengine.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHEDarkModeCenter;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.animation.AHEAnimationSpec;
import com.ahe.android.hybridengine.animation.r0;
import com.ahe.android.hybridengine.d0;
import com.ahe.android.hybridengine.model.AHELayoutParamAttribute;
import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.view.AHENativeView;
import com.ahe.android.hybridengine.view.richtext.AHENativeRichText;
import com.ahe.android.hybridengine.widget.richtext.AHEImageSpanWidgetNode;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEWidgetNode implements u {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int ACCESSIBILITY_AUTO = 3;
    public static final int ACCESSIBILITY_DEF = -1;
    public static final int ACCESSIBILITY_OFF = 0;
    public static final int ACCESSIBILITY_OFF_CHILD = 2;
    public static final int ACCESSIBILITY_ON = 1;
    public static final int AHEGRAVITY_RLT_DELTA = 6;
    public static final int AHEGravityCenter = 4;
    public static final int AHEGravityCenterBottom = 5;
    public static final int AHEGravityCenterTop = 3;
    public static final int AHEGravityLeftBottom = 2;
    public static final int AHEGravityLeftCenter = 1;
    public static final int AHEGravityLeftTop = 0;
    public static final int AHEGravityRightBottom = 8;
    public static final int AHEGravityRightCenter = 7;
    public static final int AHEGravityRightTop = 6;
    public static final long AHEVIEW_ONCREATEVIEW = 188822591186414296L;
    private static final long AHEVIEW_TBORDERJSON = -1688385493169466985L;
    public static final int AHE_OPTIMIZE_FLAGS_NEED_UPDATE_LAYOUT_PARAMS = 1;
    public static final int AHE_PROPERTY_MASK_NODE_ACCESSIBILITY = 32;
    public static final int AHE_PROPERTY_MASK_NODE_ANIMATION = 256;
    public static final int AHE_PROPERTY_MASK_NODE_BACKGROUND_IMAGE = 1024;
    public static final int AHE_PROPERTY_MASK_NODE_BORDER = 16;
    public static final int AHE_PROPERTY_MASK_NODE_COMMON = 64;
    public static final int AHE_PROPERTY_MASK_NODE_CORNER = 8;
    public static final int AHE_PROPERTY_MASK_NODE_CSS = 2048;
    public static final int AHE_PROPERTY_MASK_NODE_FLEX = 512;
    public static final int AHE_PROPERTY_MASK_NODE_FRAME = 128;
    public static final int AHE_PROPERTY_MASK_NODE_LOW_FREQUENCY_PROPERTY = 4;
    public static final int AHE_PROPERTY_MASK_NODE_MARGIN = 2;
    public static final int AHE_PROPERTY_MASK_NODE_PADDING = 1;
    public static final int AHE_VIEW_EVENTRESPONSEMODE_DISABLE_ALL = 3;
    public static final int AHE_VIEW_EVENTRESPONSEMODE_DISABLE_CHILD = 2;
    public static final int AHE_VIEW_EVENTRESPONSEMODE_DISABLE_SELF = 1;
    public static final int AHE_VIEW_EVENTRESPONSEMODE_NORMAL = 0;
    public static final int AHE_WIDGET_NODE_ATTR_PARSED = 2;
    public static final int AHE_WIDGET_NODE_BIND_CHILD_CALLED = 4096;
    public static final int AHE_WIDGET_NODE_FLATTEND = 128;
    public static final int AHE_WIDGET_NODE_FORCE_LAYOUT = 16384;
    public static final int AHE_WIDGET_NODE_IS_PRE_RENDERED = 8192;
    public static final int AHE_WIDGET_NODE_LAID_OUT = 32;
    public static final int AHE_WIDGET_NODE_LAYOUT_STATE_EXACTLY = 1;
    public static final int AHE_WIDGET_NODE_MEASURED = 8;
    public static final int AHE_WIDGET_NODE_NEED_FLATTEN = 64;
    public static final int AHE_WIDGET_NODE_NEED_LAYOUT = 16;
    public static final int AHE_WIDGET_NODE_NEED_MEASURE = 4;
    public static final int AHE_WIDGET_NODE_NEED_PARSE = 1;
    public static final int AHE_WIDGET_NODE_NEED_RENDER = 256;
    public static final int AHE_WIDGET_NODE_PARSED = 32768;
    public static final int AHE_WIDGET_NODE_PARSE_IN_MEASURE = 1024;
    public static final int AHE_WIDGET_NODE_RENDERED = 512;
    public static final int AHE_WIDGET_NODE_STATUS_DEFAULT = -1;
    public static final int AHE_WIDGET_NODE_STATUS_EXPAND = 1;
    public static final int AHE_WIDGET_NODE_STATUS_FLATTEN = 2;
    public static final int AHE_WIDGET_NODE_STATUS_SKIP = 3;
    public static final int AHE_WIDGET_NODE_VISIBILITY_PARSED = 2048;
    public static final int AHE_WIDGET_NONE_LAYOUT_STATE_AT_MOST = 2;
    public static final int AHE_WIDGET_NONE_LAYOUT_STATE_DEPEND = 4;
    public static final int BORDER_TYPE_DASH = 1;
    public static final int BORDER_TYPE_NORMAL = 0;
    public static final int DIRECTION_NOT_SET = -1;
    public static final int GONE = 2;
    public static final int INVISIBLE = 1;
    public static final int IS_ACCESSIBILITY_FALSE = 0;
    public static final int IS_ACCESSIBILITY_TRUE = 1;
    public static final int LAYOUT_DIRECTION_LTR = 0;
    public static final int LAYOUT_DIRECTION_RTL = 1;
    public static final int LAYOUT_GRAVITY_INIT_MASK = 1;
    public static final int LAYOUT_SHIFT = 4;
    public static final int LAYOUT_STATE_MASK = 15;
    public static final int LISTDATA_INIT_MASK = 2;
    public static final int MATCH_CONTENT = -2;
    public static final int MATCH_PARENT = -1;
    public static final int MEASURED_HEIGHT_STATE_SHIFT = 16;
    public static final int MEASURED_SIZE_MASK = 16777215;
    public static final int MEASURED_STATE_MASK = -16777216;
    public static final int MEASURED_STATE_TOO_SMALL = 16777216;
    public static final int NO = 0;
    public static final int TAG_LAZY_WIDGET_NODE = 2131362092;
    public static final int TAG_WIDGET_NODE = 2131362093;
    public static final int VISIBLE = 0;
    public static final int YES = 1;
    private static ThreadLocal<AHELayoutParamAttribute> attributeThreadLocal = new ThreadLocal<>();
    private static boolean sAlwaysRemeasureExactly = false;
    private com.ahe.android.hybridengine.eventchain.i AHEEventChains;
    private byte[] AHEExprBytes;
    private AHEWidgetNode AHERootWidgetCache;
    AHERuntimeContext AHERuntimeContext;
    int accessibility;
    String accessibilityText;
    Map<String, r0> aheAnimationExecutingMap;
    Map<String, AHEAnimationSpec> aheAnimationSpecMap;
    float alpha;
    private i6.a animationHolder;
    private int autoId;
    int backGroundColor;
    private d backgroundGradient;
    Map<String, k4.d> bindingXExecutingMap;
    Map<String, k4.d> bindingXSpecMap;
    private AHEWidgetNode cacheFlatten;
    int childGravity;
    List<AHEWidgetNode> children;
    private int childrenCount;
    private String className;
    private int clickInterval;
    private n5.e cssStyleSheet;
    private int direction;
    private r effectiveNodeStyle;
    private JSONArray exportMethods;
    private boolean hasHandleDark;
    private boolean hasVisibilityExprNode;
    private boolean isBasic;
    protected boolean isEnableOptimize;
    boolean isFlatten;
    private boolean isStateChanged;
    private int lastAutoId;
    private long lastClickTime;
    int layoutGravity;
    int layoutHeight;
    int layoutParamsChangeFlag;
    private int layoutState;
    int layoutWidth;
    private View nativeView;
    boolean needSetBackground;
    com.ahe.android.hybridengine.widget.c nodeAnimationProperty;
    com.ahe.android.hybridengine.widget.d nodeBackgroundImageProperty;
    e nodeBorderProperty;
    g nodeConstantProperty;
    h nodeCornerProperty;
    private f nodeCssProperty;
    private i nodeFlexProperty;
    j nodeFrameProperty;
    k nodeLowFrequencyProperty;
    l nodeMarginProperty;
    m nodePaddingProperty;
    private com.ahe.android.hybridengine.p nodePropertyDiff;
    private n originInfo;
    AHEWidgetNode parentWidget;
    int privateFlags;
    private int propertyDeepCloneFlag;
    int propertyInitFlag;
    private AHELayoutParamAttribute realLayoutAttribute;
    private WeakReference<AHEWidgetNode> referenceNode;
    private WeakReference<AHEWidgetNode> sourceWidgetWR;
    private int status;
    private a0 strategy;
    String userId;
    private ViewGroup viewContainer;
    String viewId;
    int visibility;
    private WeakReference<View> weakView;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AHEGravity {
    }

    public static class AHEMeasureSpec {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Retention(RetentionPolicy.SOURCE)
        public @interface MeasureSpecMode {
        }

        @SuppressLint({"WrongConstant"})
        public static int a(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2058103400") ? ((Integer) iSurgeon.surgeon$dispatch("-2058103400", new Object[]{Integer.valueOf(i10)})).intValue() : i10 & (-1073741824);
        }

        public static int b(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-591389450") ? ((Integer) iSurgeon.surgeon$dispatch("-591389450", new Object[]{Integer.valueOf(i10)})).intValue() : i10 & 1073741823;
        }

        public static int c(@IntRange(from = 0, to = 1073741823) int i10, int i11) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "414351839") ? ((Integer) iSurgeon.surgeon$dispatch("414351839", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11)})).intValue() : (i10 & 1073741823) | (i11 & (-1073741824));
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface AHENodePropertyInitMask {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface AHEWidgetNodeStatFlag {
    }

    @WidgetNode(id = 29525406863L)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-449194497") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-449194497", new Object[]{this, obj}) : new AHEWidgetNode(true);
        }
    }

    public class a implements AHEImageSpanWidgetNode.f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // com.ahe.android.hybridengine.widget.richtext.AHEImageSpanWidgetNode.f
        public final void a(Bitmap bitmap) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1414607209")) {
                iSurgeon.surgeon$dispatch("1414607209", new Object[]{this, bitmap});
            } else {
                AHEWidgetNode.this.onImageLoad(bitmap);
            }
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1383067224")) {
                iSurgeon.surgeon$dispatch("1383067224", new Object[]{this, view});
                return;
            }
            AHEWidgetNode aHEWidgetNode = AHEWidgetNode.this;
            if (aHEWidgetNode.clickInterval <= 0 || SystemClock.uptimeMillis() - aHEWidgetNode.lastClickTime >= aHEWidgetNode.clickInterval) {
                aHEWidgetNode.onTapEvent();
                aHEWidgetNode.lastClickTime = SystemClock.uptimeMillis();
            }
        }
    }

    public class c implements View.OnLongClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2044061409")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-2044061409", new Object[]{this, view})).booleanValue();
            }
            AHEWidgetNode.this.onLongTap();
            return true;
        }
    }

    public static class d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5665a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public GradientDrawable.Orientation f5666b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int[] f5667c;

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "165533325") ? ((Integer) iSurgeon.surgeon$dispatch("165533325", new Object[]{this})).intValue() : this.f5665a;
        }

        public final int[] b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1075820485") ? (int[]) iSurgeon.surgeon$dispatch("1075820485", new Object[]{this}) : this.f5667c;
        }

        public final GradientDrawable.Orientation c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1780343682") ? (GradientDrawable.Orientation) iSurgeon.surgeon$dispatch("1780343682", new Object[]{this}) : this.f5666b;
        }

        public final void d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-707132235")) {
                iSurgeon.surgeon$dispatch("-707132235", new Object[]{this, 0});
            } else {
                this.f5665a = 0;
            }
        }

        public final void e(int[] iArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "230296769")) {
                iSurgeon.surgeon$dispatch("230296769", new Object[]{this, iArr});
            } else {
                this.f5667c = iArr;
            }
        }

        public final void f(GradientDrawable.Orientation orientation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "686838192")) {
                iSurgeon.surgeon$dispatch("686838192", new Object[]{this, orientation});
            } else {
                this.f5666b = orientation;
            }
        }
    }

    public AHEWidgetNode() {
        this.isBasic = false;
        this.layoutWidth = -2;
        this.layoutHeight = -2;
        this.backGroundColor = 0;
        this.clickInterval = 0;
        this.lastClickTime = 0L;
        this.status = -1;
        this.isStateChanged = true;
        this.layoutState = 0;
        this.visibility = 0;
        this.layoutGravity = 0;
        this.childGravity = 0;
        this.direction = -1;
        this.alpha = 1.0f;
        this.accessibility = -1;
    }

    private void bindChildrenMeasureFlag(AHEWidgetRefreshOption aHEWidgetRefreshOption) {
        List<AHEWidgetNode> children;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "687519310")) {
            iSurgeon.surgeon$dispatch("687519310", new Object[]{this, aHEWidgetRefreshOption});
            return;
        }
        if (!isMarkContainerLayout()) {
            children = getChildren();
        } else {
            if (aHEWidgetRefreshOption.a() == 0) {
                return;
            }
            children = null;
            if (1 == aHEWidgetRefreshOption.a()) {
                children = this instanceof AHEScrollLayoutBase ? ((AHEScrollLayoutBase) this).itemWidgetNodes : null;
                if (this instanceof AHEAbsContainerBaseLayout) {
                    children = ((AHEAbsContainerBaseLayout) this).itemWidgetNodes;
                }
            } else if (2 == aHEWidgetRefreshOption.a()) {
                return;
            }
        }
        if (children == null) {
            return;
        }
        int size = children.size();
        for (int i10 = 0; i10 < size; i10++) {
            AHEWidgetNode aHEWidgetNode = children.get(i10);
            aHEWidgetNode.setStatFlag(AHE_WIDGET_NODE_FORCE_LAYOUT);
            aHEWidgetNode.setStatFlag(4);
            aHEWidgetNode.unsetStatFlag(8);
            aHEWidgetNode.unsetStatFlag(32);
            aHEWidgetNode.bindChildrenParseFlag(aHEWidgetRefreshOption);
        }
    }

    private void bindChildrenParseFlag(AHEWidgetRefreshOption aHEWidgetRefreshOption) {
        List<AHEWidgetNode> children;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "327032729")) {
            iSurgeon.surgeon$dispatch("327032729", new Object[]{this, aHEWidgetRefreshOption});
            return;
        }
        if (isMarkContainerLayout()) {
            if (aHEWidgetRefreshOption.a() == 0) {
                return;
            }
            children = null;
            if (1 == aHEWidgetRefreshOption.a()) {
                children = this instanceof AHEScrollLayoutBase ? ((AHEScrollLayoutBase) this).itemWidgetNodes : null;
                if (this instanceof AHEAbsContainerBaseLayout) {
                    children = ((AHEAbsContainerBaseLayout) this).itemWidgetNodes;
                }
            } else if (2 == aHEWidgetRefreshOption.a()) {
                unsetStatFlag(4096);
                return;
            }
        } else if (this instanceof AHEScrollLayoutBase) {
            children = ((AHEScrollLayoutBase) this).itemWidgetNodes;
        } else {
            children = this instanceof AHEAbsContainerBaseLayout ? ((AHEAbsContainerBaseLayout) this).itemWidgetNodes : getChildren();
        }
        if (children == null) {
            return;
        }
        int size = children.size();
        for (int i10 = 0; i10 < size; i10++) {
            AHEWidgetNode aHEWidgetNode = children.get(i10);
            if (aHEWidgetRefreshOption.a() != 0 || !aHEWidgetNode.isMarkContainerLayout()) {
                aHEWidgetNode.setStatFlag(1);
                aHEWidgetNode.unsetStatFlag(2);
                aHEWidgetNode.setStatFlag(AHE_WIDGET_NODE_FORCE_LAYOUT);
                aHEWidgetNode.setStatFlag(4);
                aHEWidgetNode.unsetStatFlag(8);
                aHEWidgetNode.unsetStatFlag(32);
                aHEWidgetNode.setStatFlag(256);
                if (!aHEWidgetNode.isMarkContainerLayout()) {
                    aHEWidgetNode.unsetStatFlag(4096);
                }
                aHEWidgetNode.bindChildrenParseFlag(aHEWidgetRefreshOption);
            }
        }
    }

    private void bindParentMeasureFlag(boolean z10, boolean z11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1439738417")) {
            iSurgeon.surgeon$dispatch("1439738417", new Object[]{this, Boolean.valueOf(z10), Boolean.valueOf(z11)});
            return;
        }
        this.privateFlags = (this.privateFlags | AHE_WIDGET_NODE_FORCE_LAYOUT) & (-41);
        AHEWidgetNode aHEWidgetNode = this.parentWidget;
        if (aHEWidgetNode instanceof AHERecyclerLayout) {
            updateRefreshType(1);
            if (z10) {
                setStatFlag(1);
            } else {
                setStatFlag(4);
            }
            ((AHERecyclerLayout) this.parentWidget).refreshCurrentNode(this);
            return;
        }
        if (aHEWidgetNode != null) {
            aHEWidgetNode.bindParentMeasureFlag(z10, z11);
        } else if (z10) {
            sendPartParserEvent(z11);
        } else {
            sendPartMeasureLayoutEvent(z11);
        }
    }

    public static int combineMeasuredStates(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1414992672") ? ((Integer) iSurgeon.surgeon$dispatch("1414992672", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11)})).intValue() : i10 | i11;
    }

    private final void defaultMeasure(int i10, int i11) {
        boolean z10 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1696672249")) {
            iSurgeon.surgeon$dispatch("1696672249", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        try {
            boolean z11 = (this.privateFlags & AHE_WIDGET_NODE_FORCE_LAYOUT) == 16384;
            boolean z12 = (i10 == getOldWidthMeasureSpec() && i11 == getOldHeightMeasureSpec()) ? false : true;
            boolean z13 = AHEMeasureSpec.a(i10) == 1073741824 && AHEMeasureSpec.a(i11) == 1073741824;
            boolean z14 = getMeasuredWidth() == AHEMeasureSpec.b(i10) && getMeasuredHeight() == AHEMeasureSpec.b(i11);
            AHERuntimeContext aHERuntimeContext = this.AHERuntimeContext;
            boolean statInPrivateFlags = (aHERuntimeContext == null || !aHERuntimeContext.h0()) ? false : getStatInPrivateFlags(4);
            setOldWidthMeasureSpec(i10);
            setOldHeightMeasureSpec(i11);
            if (z13 && getStatInPrivateFlags(1024)) {
                setMeasuredDimension(AHEMeasureSpec.b(i10), AHEMeasureSpec.b(i11));
                return;
            }
            if (!z12 || (!sAlwaysRemeasureExactly && z13 && z14)) {
                z10 = false;
            }
            if (z11 || z10 || statInPrivateFlags) {
                defaultPreProcessCssPercentProp(i10, i11);
                onMeasure(i10, i11);
                this.privateFlags = (this.privateFlags & (-5)) | 24;
            }
        } catch (Throwable th2) {
            if (AHEngine.y()) {
                th2.printStackTrace();
            }
            AHERuntimeContext aHERuntimeContext2 = getAHERuntimeContext();
            if (aHERuntimeContext2 == null || aHERuntimeContext2.f() == null) {
                return;
            }
            com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Pipeline_Detail", "Pipeline_Detail_PerformMeasure", 80006);
            aVar.f5163e = n4.a.a(th2);
            aHERuntimeContext2.f().f5156c.add(aVar);
        }
    }

    public static int getAbsoluteGravity(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1698385192")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1698385192", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11)})).intValue();
        }
        if (i11 == 0 || i11 != 1) {
            return i10;
        }
        if (i10 == 0 || i10 == 1 || i10 == 2) {
            return i10 + 6;
        }
        return (i10 == 6 || i10 == 7 || i10 == 8) ? i10 - 6 : i10;
    }

    public static int getDefaultSize(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1261603203")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1261603203", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11)})).intValue();
        }
        int mode = View.MeasureSpec.getMode(i11);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.getSize(i11) : i10;
    }

    private View getRealView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-520681539")) {
            return (View) iSurgeon.surgeon$dispatch("-520681539", new Object[]{this});
        }
        WeakReference<View> weakReference = this.weakView;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    private boolean isMarkContainerLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-333054076")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-333054076", new Object[]{this})).booleanValue();
        }
        if ((this instanceof AHEAbsContainerBaseLayout) || (this instanceof AHEScrollLayoutBase)) {
            return ((AHELayout) this).isMarkContainer();
        }
        return false;
    }

    private int mergeLayoutState(int i10, int i11, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "55813935")) {
            return ((Integer) iSurgeon.surgeon$dispatch("55813935", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)})).intValue();
        }
        if (i10 == 1) {
            if (i11 != -2) {
                return 1;
            }
        } else if (i10 == 2) {
            if (i11 == -1) {
                if (i12 != 1) {
                    return 4;
                }
            } else if (i11 != -2) {
                return 1;
            }
        } else {
            if (i11 == -1) {
                return 4;
            }
            if (i11 != -2) {
                return 1;
            }
        }
        return 2;
    }

    private void parseTreeInfo(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "671877435")) {
            iSurgeon.surgeon$dispatch("671877435", new Object[]{this, jSONObject});
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        List<AHEWidgetNode> list = this.children;
        if (list != null) {
            Iterator<AHEWidgetNode> it = list.iterator();
            while (it.hasNext()) {
                it.next().parseTreeInfo(jSONObject2);
            }
        }
        jSONObject.put(toSelfWidgetNodeInfo(), (Object) jSONObject2);
    }

    private void prePareBindEvent(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "386865380")) {
            iSurgeon.surgeon$dispatch("386865380", new Object[]{this, Long.valueOf(j10)});
            return;
        }
        p4.c cVar = new p4.c(j10);
        cVar.e(true);
        postEvent(cVar);
    }

    private AHEWidgetNode queryWidgetNodeByUserIdFromMap(String str, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1845043553")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("1845043553", new Object[]{this, str, Boolean.valueOf(z10)});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.equals(getUserId())) {
            return this;
        }
        AHEWidgetNode aHEWidgetNodeQueryRootWidgetNode = queryRootWidgetNode();
        if (!(aHEWidgetNodeQueryRootWidgetNode instanceof AHELayout)) {
            return null;
        }
        Map<String, WeakReference<AHEWidgetNode>> aHEUserIdMap = ((AHELayout) aHEWidgetNodeQueryRootWidgetNode).getAHEUserIdMap();
        if (aHEUserIdMap == null) {
            return queryWTByUserId(str);
        }
        WeakReference<AHEWidgetNode> weakReference = aHEUserIdMap.get(str);
        if (weakReference == null) {
            return queryWTByUserId(str);
        }
        AHEWidgetNode aHEWidgetNode = weakReference.get();
        return aHEWidgetNode == null ? queryWTByUserId(str) : aHEWidgetNode;
    }

    private void refreshRecyclerLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1128953968")) {
            iSurgeon.surgeon$dispatch("1128953968", new Object[]{this});
            return;
        }
        if (this instanceof AHERecyclerLayout) {
            AHERecyclerLayout aHERecyclerLayout = (AHERecyclerLayout) this;
            p4.d dVar = new p4.d(-1747756056147111305L);
            dVar.f15248d = "General";
            dVar.i(AHERecyclerLayout.MSG_METHOD_REFRESH_DATA);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AHEScrollableLayout.MSG_PROPERTY_data, (Object) aHERecyclerLayout.getDataSource());
            dVar.j(jSONObject);
            aHERecyclerLayout.postEvent(dVar);
        }
    }

    public static int resolveSize(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1431047450") ? ((Integer) iSurgeon.surgeon$dispatch("1431047450", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11)})).intValue() : resolveSizeAndState(i10, i11, 0) & MEASURED_SIZE_MASK;
    }

    public static int resolveSizeAndState(int i10, int i11, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1630728631")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1630728631", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)})).intValue();
        }
        int iA = AHEMeasureSpec.a(i11);
        int iB = AHEMeasureSpec.b(i11);
        if (iA != Integer.MIN_VALUE) {
            if (iA == 1073741824) {
                i10 = iB;
            }
        } else if (iB < i10) {
            i10 = 16777216 | iB;
        }
        return i10 | ((-16777216) & i12);
    }

    private void sendPartMeasureLayoutEvent(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-316914677")) {
            iSurgeon.surgeon$dispatch("-316914677", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        AHERuntimeContext aHERuntimeContext = getAHERuntimeContext();
        if (aHERuntimeContext == null) {
            return;
        }
        d0 d0VarJ = aHERuntimeContext.j();
        j6.b bVarD = aHERuntimeContext.d();
        if (d0VarJ == null || bVarD == null) {
            return;
        }
        com.ahe.android.hybridengine.u uVarI = d0VarJ.i();
        if (uVarI != null) {
            uVarI.j(aHERuntimeContext.n());
        }
        j6.c cVar = new j6.c();
        cVar.f14213c = 3;
        cVar.f14208a = this;
        cVar.f14214d = 1;
        cVar.f14215e = z10;
        if (z10) {
            bVarD.b(cVar);
        } else {
            bVarD.c(cVar);
        }
    }

    private void sendPartParserEvent(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "182658496")) {
            iSurgeon.surgeon$dispatch("182658496", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        AHERuntimeContext aHERuntimeContext = getAHERuntimeContext();
        if (aHERuntimeContext == null) {
            return;
        }
        d0 d0VarJ = aHERuntimeContext.j();
        j6.b bVarD = aHERuntimeContext.d();
        if (d0VarJ == null || bVarD == null) {
            return;
        }
        com.ahe.android.hybridengine.u uVarI = d0VarJ.i();
        if (uVarI != null) {
            uVarI.j(aHERuntimeContext.n());
        }
        j6.c cVar = new j6.c();
        cVar.f14213c = 2;
        cVar.f14214d = 1;
        cVar.f14208a = this;
        cVar.f14215e = z10;
        if (z10) {
            bVarD.b(cVar);
        } else {
            bVarD.c(cVar);
        }
    }

    public final void addChild(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1049209669")) {
            iSurgeon.surgeon$dispatch("-1049209669", new Object[]{this, aHEWidgetNode});
        } else {
            addChild(aHEWidgetNode, true);
        }
    }

    public void addNodeCSSConstPropertyID(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1456966429")) {
            iSurgeon.surgeon$dispatch("-1456966429", new Object[]{this, Long.valueOf(j10)});
            return;
        }
        if (this.effectiveNodeStyle == null) {
            this.effectiveNodeStyle = new r();
        }
        r rVar = this.effectiveNodeStyle;
        if (rVar.f5839a == null) {
            rVar.f5839a = new HashSet();
        }
        this.effectiveNodeStyle.f5839a.add(Long.valueOf(j10));
    }

    public void applyTransform(View view, Object obj) {
        List<Animator> listC;
        float f10;
        float f11;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1433107786")) {
            iSurgeon.surgeon$dispatch("-1433107786", new Object[]{this, view, obj});
            return;
        }
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            String string = jSONObject.getString("transform");
            String string2 = jSONObject.getString("transition");
            try {
                List<i6.b.a> listA = i6.b.a(string);
                float f12 = 1.0f;
                if (listA != null) {
                    f10 = 1.0f;
                    for (i6.b.a aVar : listA) {
                        int i10 = aVar.f13973a;
                        float[] fArr = aVar.f13974b;
                        if (i10 == 6) {
                            f12 *= fArr[0];
                            f11 = fArr[1];
                        } else if (i10 == 7) {
                            f12 *= fArr[0];
                        } else {
                            if (i10 != 8) {
                                throw new IllegalArgumentException("Invalid Transform method: " + aVar.f13973a);
                            }
                            f11 = fArr[0];
                        }
                        f10 *= f11;
                    }
                } else {
                    f10 = 1.0f;
                }
                view.setScaleX(f12);
                view.setScaleY(f10);
                List listB = i6.c.b(string2);
                float floatValue = jSONObject.getFloatValue("opacity");
                String string3 = jSONObject.getString("backgroundColor");
                listC = i6.c.c(listB, view, floatValue, TextUtils.isEmpty(string3) ? 0 : Color.parseColor(string3));
            } catch (Throwable unused) {
                listC = null;
            }
            if (listC == null || listC.isEmpty()) {
                i6.a aVar2 = this.animationHolder;
                if (aVar2 != null) {
                    aVar2.c();
                    this.animationHolder = null;
                    return;
                }
                return;
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setStartDelay(0L);
            animatorSet.playTogether(listC);
            ArrayList arrayList = new ArrayList();
            arrayList.add(animatorSet);
            i6.a aVar3 = new i6.a();
            aVar3.f13971e = -1;
            aVar3.f13967a = arrayList;
            this.animationHolder = aVar3;
            aVar3.b();
        }
    }

    public boolean basePropertyChanged(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1186688588")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1186688588", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        if (this.nodePropertyDiff == null) {
            this.nodePropertyDiff = new com.ahe.android.hybridengine.p();
        }
        return this.nodePropertyDiff.a(this, aHEWidgetNode);
    }

    public void beforeBindChildData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1277810550")) {
            iSurgeon.surgeon$dispatch("-1277810550", new Object[]{this});
            return;
        }
        a0 a0Var = this.strategy;
        if (a0Var != null) {
            ((g5.c) a0Var).c(this);
        } else {
            onBeforeBindChildData();
        }
    }

    public void beforeBindChildDataWithOptimize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1779913657")) {
            iSurgeon.surgeon$dispatch("-1779913657", new Object[]{this});
        } else {
            onBeforeBindChildDataWithOptimize();
        }
    }

    public final void beginParser(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "964102600")) {
            iSurgeon.surgeon$dispatch("964102600", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        a0 a0Var = this.strategy;
        if (a0Var != null) {
            ((g5.c) a0Var).d(this, z10);
        } else {
            onBeginParser();
            onBeginParser(z10);
        }
    }

    public void beginParserWithOptimize(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "398168235")) {
            iSurgeon.surgeon$dispatch("398168235", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            onBeginParser();
            onBeginParser(z10);
        }
    }

    public final void beginSetConstAttribute(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1291030652")) {
            iSurgeon.surgeon$dispatch("-1291030652", new Object[]{this, context});
        } else {
            onBeginSetConstAttribute(context);
        }
    }

    public void bindDataEvent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1864952895")) {
            iSurgeon.surgeon$dispatch("-1864952895", new Object[]{this});
        } else {
            postEvent(new p4.c(2683803675109176030L));
        }
    }

    public final void bindEvent(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1066629199")) {
            iSurgeon.surgeon$dispatch("-1066629199", new Object[]{this, context});
        } else {
            if (getEventHandlersExprNode() == null) {
                return;
            }
            View realView = getRealView();
            for (int i10 = 0; i10 < getEventHandlersExprNode().size(); i10++) {
                getReferenceNode().onBindEvent(context, realView, getEventHandlersExprNode().keyAt(i10));
            }
        }
    }

    public final void bindEventWidthOptimize(Context context) {
        View nativeView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1092762344")) {
            iSurgeon.surgeon$dispatch("-1092762344", new Object[]{this, context});
        } else {
            if (getEventHandlersExprNode() == null || (nativeView = getNativeView()) == null) {
                return;
            }
            for (int i10 = 0; i10 < getEventHandlersExprNode().size(); i10++) {
                onBindEvent(context, nativeView, getEventHandlersExprNode().keyAt(i10));
            }
        }
    }

    public void bindRuntimeContext(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1733123982")) {
            iSurgeon.surgeon$dispatch("1733123982", new Object[]{this, aHERuntimeContext});
        } else {
            bindRuntimeContext(aHERuntimeContext, false);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1654073704") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1654073704", new Object[]{this, obj}) : new AHEWidgetNode(true);
    }

    public void changeVisibility() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1890353780")) {
            iSurgeon.surgeon$dispatch("1890353780", new Object[]{this});
            return;
        }
        int iCheckRealVisibility = checkRealVisibility();
        View nativeView = getNativeView();
        if (nativeView != null) {
            setRealViewVisibility(nativeView, iCheckRealVisibility);
        }
    }

    public boolean changed(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2117967194")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2117967194", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        return true;
    }

    public int checkRealVisibility() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-910788305")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-910788305", new Object[]{this})).intValue();
        }
        AHEWidgetNode aHEWidgetNode = this.parentWidget;
        if (aHEWidgetNode == null) {
            return getVisibility();
        }
        int iCheckRealVisibility = aHEWidgetNode.checkRealVisibility();
        if (iCheckRealVisibility == 0) {
            return getVisibility();
        }
        return iCheckRealVisibility == 1 ? 1 : 2;
    }

    public boolean containsExecutingAnimationSpec(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-681473512")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-681473512", new Object[]{this, str})).booleanValue();
        }
        Map<String, k4.d> map = this.bindingXExecutingMap;
        if (map == null || map.size() == 0 || TextUtils.isEmpty(str)) {
            return false;
        }
        return this.bindingXExecutingMap.containsKey(str);
    }

    public final void createNativeView(Context context) {
        View viewOnCreateView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "56421738")) {
            iSurgeon.surgeon$dispatch("56421738", new Object[]{this, context});
        } else {
            if (getNativeView() != null || (viewOnCreateView = onCreateView(context)) == null) {
                return;
            }
            this.weakView = new WeakReference<>(viewOnCreateView);
            this.nativeView = viewOnCreateView;
            viewOnCreateView.setTag(TAG_WIDGET_NODE, this);
        }
    }

    public final View createView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-831822091")) {
            return (View) iSurgeon.surgeon$dispatch("-831822091", new Object[]{this, context});
        }
        View realView = getRealView();
        if (realView != null) {
            return realView;
        }
        View viewOnCreateView = getReferenceNode().onCreateView(context);
        this.privateFlags |= 256;
        if (viewOnCreateView == null && m4.a.w(this)) {
            return null;
        }
        viewOnCreateView.setTag(TAG_WIDGET_NODE, this);
        if (getViewId() != null) {
            viewOnCreateView.setContentDescription(getViewId());
        }
        this.weakView = new WeakReference<>(viewOnCreateView);
        if (isSoftwareRender()) {
            viewOnCreateView.setLayerType(1, null);
        }
        postEvent(new p4.c(AHEVIEW_ONCREATEVIEW));
        return viewOnCreateView;
    }

    public AHEWidgetNode deepClone(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-15981547")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-15981547", new Object[]{this, aHERuntimeContext});
        }
        AHEWidgetNode aHEWidgetNode = (AHEWidgetNode) shallowClone(aHERuntimeContext, true);
        if (this.children != null) {
            aHEWidgetNode.children = new ArrayList();
            for (int i10 = 0; i10 < this.children.size(); i10++) {
                aHEWidgetNode.addChild(this.children.get(i10).deepClone(aHERuntimeContext));
            }
        }
        return aHEWidgetNode;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0091  */
    public final void defaultLayout(int i10, int i11, int i12, int i13) {
        Exception exc;
        AHERuntimeContext aHERuntimeContext;
        AHEWidgetNode aHEWidgetNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1019473527")) {
            iSurgeon.surgeon$dispatch("-1019473527", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        try {
            if ((4 & this.privateFlags) != 0) {
                try {
                    onMeasure(getOldWidthMeasureSpec(), getOldHeightMeasureSpec());
                    this.privateFlags = (this.privateFlags & (-5)) | 8;
                } catch (Exception e10) {
                    exc = e10;
                    if (AHEngine.y()) {
                        exc.printStackTrace();
                    }
                    aHERuntimeContext = getAHERuntimeContext();
                    if (aHERuntimeContext != null) {
                        return;
                    } else {
                        return;
                    }
                }
            }
            boolean frame = setFrame(i10, i11, i12, i13);
            if (frame || (this.privateFlags & 16) == 16) {
                aHEWidgetNode = this;
                try {
                    aHEWidgetNode.onLayout(frame, i10, i11, i12, i13);
                    aHEWidgetNode.privateFlags &= -17;
                    AHERuntimeContext aHERuntimeContext2 = aHEWidgetNode.AHERuntimeContext;
                    if (aHERuntimeContext2 != null && aHERuntimeContext2.h0()) {
                        aHEWidgetNode.privateFlags |= 256;
                    }
                } catch (Exception e11) {
                    e = e11;
                    exc = e;
                    if (AHEngine.y()) {
                        exc.printStackTrace();
                    }
                    aHERuntimeContext = getAHERuntimeContext();
                    if (aHERuntimeContext != null || aHERuntimeContext.f() == null) {
                        return;
                    }
                    com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Pipeline_Detail", "Pipeline_Detail_PerformLayout", 80007);
                    aVar.f5163e = n4.a.a(exc);
                    aHERuntimeContext.f().f5156c.add(aVar);
                    return;
                }
            } else {
                aHEWidgetNode = this;
            }
            aHEWidgetNode.privateFlags = (aHEWidgetNode.privateFlags & (-16385)) | 32;
        } catch (Exception e12) {
            e = e12;
        }
    }

    public void defaultPreProcessCssPercentProp(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2047620802")) {
            iSurgeon.surgeon$dispatch("2047620802", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        for (int i12 = 0; i12 < getVirtualChildCount(); i12++) {
            AHEWidgetNode childAt = getChildAt(i12);
            if (childAt.getVisibility() != 2) {
                childAt.preProcessCssPercentProp(i10, i11, false);
            }
        }
    }

    public final void endParser(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-66652230")) {
            iSurgeon.surgeon$dispatch("-66652230", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        a0 a0Var = this.strategy;
        if (a0Var != null) {
            ((g5.c) a0Var).e(this, z10);
            return;
        }
        if (m4.a.B(getAHERuntimeContext())) {
            processUserId();
        }
        onEndParser();
        onEndParser(z10);
    }

    public void endParserWithOptimize(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1085023133")) {
            iSurgeon.surgeon$dispatch("1085023133", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        if (m4.a.B(getAHERuntimeContext())) {
            processUserId();
        }
        onEndParser();
        onEndParser(z10);
    }

    public final void endSetConstAttribute(Context context) {
        View nativeView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1726960558")) {
            iSurgeon.surgeon$dispatch("-1726960558", new Object[]{this, context});
            return;
        }
        onEndSetConstAttribute(context);
        if (!isSoftwareRender() || (nativeView = getNativeView()) == null) {
            return;
        }
        nativeView.setLayerType(1, null);
    }

    public AHEWidgetNode expandNodeDeepClone(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1891301327")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1891301327", new Object[]{this, aHERuntimeContext});
        }
        if (aHERuntimeContext == null) {
            return null;
        }
        AHEWidgetNode aHEWidgetNode = (AHEWidgetNode) shallowClone(aHERuntimeContext, true);
        AHEWidgetNode referenceNode = getReferenceNode();
        if (referenceNode != null) {
            AHEWidgetNode aHEWidgetNode2 = (AHEWidgetNode) referenceNode.shallowClone(aHERuntimeContext, true);
            this.cacheFlatten = aHEWidgetNode2;
            aHEWidgetNode.setReferenceNode(aHEWidgetNode2);
        }
        if (this.children != null) {
            aHEWidgetNode.children = new ArrayList();
            for (int i10 = 0; i10 < this.children.size(); i10++) {
                aHEWidgetNode.addChild(this.children.get(i10).expandNodeDeepClone(aHERuntimeContext));
            }
        }
        return aHEWidgetNode;
    }

    public JSONArray exportMethods() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "536595368")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("536595368", new Object[]{this});
        }
        if (this.exportMethods == null) {
            this.exportMethods = new JSONArray() { // from class: com.ahe.android.hybridengine.widget.AHEWidgetNode.2
                {
                    add("render");
                    add("refresh");
                    add("getBoundingClientRect");
                    add("commit");
                }
            };
        }
        return this.exportMethods;
    }

    public boolean extraHandleDark() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "997099914")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("997099914", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public Map<String, r0> getAHEAnimationExecutingMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-401237501") ? (Map) iSurgeon.surgeon$dispatch("-401237501", new Object[]{this}) : this.aheAnimationExecutingMap;
    }

    public Map<String, AHEAnimationSpec> getAHEAnimationParsedSpec() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-514984799") ? (Map) iSurgeon.surgeon$dispatch("-514984799", new Object[]{this}) : this.aheAnimationSpecMap;
    }

    public com.ahe.android.hybridengine.eventchain.i getAHEEventChains() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "200357841") ? (com.ahe.android.hybridengine.eventchain.i) iSurgeon.surgeon$dispatch("200357841", new Object[]{this}) : this.AHEEventChains;
    }

    public byte[] getAHEExprBytes() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1667664745") ? (byte[]) iSurgeon.surgeon$dispatch("-1667664745", new Object[]{this}) : this.AHEExprBytes;
    }

    public AHERuntimeContext getAHERuntimeContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1376546229") ? (AHERuntimeContext) iSurgeon.surgeon$dispatch("-1376546229", new Object[]{this}) : this.AHERuntimeContext;
    }

    public int getAccessibility() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-888375311") ? ((Integer) iSurgeon.surgeon$dispatch("-888375311", new Object[]{this})).intValue() : this.accessibility;
    }

    public String getAccessibilityText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "833136047") ? (String) iSurgeon.surgeon$dispatch("833136047", new Object[]{this}) : this.accessibilityText;
    }

    public int getAlignSelf() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-769808914")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-769808914", new Object[]{this})).intValue();
        }
        i iVar = this.nodeFlexProperty;
        if (iVar == null) {
            return -1;
        }
        return iVar.f5799a;
    }

    public float getAlpha() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-684632866") ? ((Float) iSurgeon.surgeon$dispatch("-684632866", new Object[]{this})).floatValue() : this.alpha;
    }

    public String getAnimation() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-367237096")) {
            return (String) iSurgeon.surgeon$dispatch("-367237096", new Object[]{this});
        }
        g gVar = this.nodeConstantProperty;
        if (gVar == null) {
            return null;
        }
        return gVar.f5792f;
    }

    public int getAutoId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1808285881") ? ((Integer) iSurgeon.surgeon$dispatch("-1808285881", new Object[]{this})).intValue() : this.autoId;
    }

    public int getBackGroundColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1880325270") ? ((Integer) iSurgeon.surgeon$dispatch("-1880325270", new Object[]{this})).intValue() : this.backGroundColor;
    }

    public d getBackgroundGradient() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-47930738") ? (d) iSurgeon.surgeon$dispatch("-47930738", new Object[]{this}) : this.backgroundGradient;
    }

    public Map<String, k4.d> getBindingXExecutingMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "397639478") ? (Map) iSurgeon.surgeon$dispatch("397639478", new Object[]{this}) : this.bindingXExecutingMap;
    }

    public Map<String, k4.d> getBindingXSpecMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1200893037") ? (Map) iSurgeon.surgeon$dispatch("-1200893037", new Object[]{this}) : this.bindingXSpecMap;
    }

    public int getBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "873003976")) {
            return ((Integer) iSurgeon.surgeon$dispatch("873003976", new Object[]{this})).intValue();
        }
        e eVar = this.nodeBorderProperty;
        if (eVar == null) {
            return 0;
        }
        return eVar.f5744b;
    }

    public int getBorderType() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-943244565")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-943244565", new Object[]{this})).intValue();
        }
        e eVar = this.nodeBorderProperty;
        if (eVar == null) {
            return 0;
        }
        return eVar.f5745c;
    }

    public int getBorderWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "114704005")) {
            return ((Integer) iSurgeon.surgeon$dispatch("114704005", new Object[]{this})).intValue();
        }
        e eVar = this.nodeBorderProperty;
        if (eVar == null) {
            return -1;
        }
        return eVar.f5743a;
    }

    public int getBottom() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1009192794")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1009192794", new Object[]{this})).intValue();
        }
        j jVar = this.nodeFrameProperty;
        if (jVar == null) {
            return 0;
        }
        return jVar.f5811d;
    }

    public AHEWidgetNode getChildAt(int i10) {
        List<AHEWidgetNode> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "720980076")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("720980076", new Object[]{this, Integer.valueOf(i10)});
        }
        if (i10 < 0 || i10 >= this.childrenCount || (list = this.children) == null) {
            return null;
        }
        return list.get(i10);
    }

    public int getChildGravity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1222296863") ? ((Integer) iSurgeon.surgeon$dispatch("1222296863", new Object[]{this})).intValue() : this.childGravity;
    }

    public List<AHEWidgetNode> getChildren() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1806831032") ? (List) iSurgeon.surgeon$dispatch("-1806831032", new Object[]{this}) : this.children;
    }

    public int getChildrenCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2123589713") ? ((Integer) iSurgeon.surgeon$dispatch("-2123589713", new Object[]{this})).intValue() : this.childrenCount;
    }

    public String getClassName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1361386697") ? (String) iSurgeon.surgeon$dispatch("-1361386697", new Object[]{this}) : this.className;
    }

    public AHELongSparseArray<o4.g> getCodeMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "706226167")) {
            return (AHELongSparseArray) iSurgeon.surgeon$dispatch("706226167", new Object[]{this});
        }
        g gVar = this.nodeConstantProperty;
        if (gVar == null) {
            return null;
        }
        return gVar.f5791e;
    }

    public androidx.collection.e<e5.a> getConstAttributeMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1026409512")) {
            return (androidx.collection.e) iSurgeon.surgeon$dispatch("1026409512", new Object[]{this});
        }
        g gVar = this.nodeConstantProperty;
        if (gVar == null) {
            return null;
        }
        return gVar.f5787a;
    }

    public int getCornerRadius() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1148310346")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1148310346", new Object[]{this})).intValue();
        }
        h hVar = this.nodeCornerProperty;
        if (hVar == null) {
            return 0;
        }
        return hVar.f5794a;
    }

    public int getCornerRadiusLeftBottom() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1531225512")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1531225512", new Object[]{this})).intValue();
        }
        h hVar = this.nodeCornerProperty;
        if (hVar == null) {
            return 0;
        }
        return hVar.f5797d;
    }

    public int getCornerRadiusLeftTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "375089880")) {
            return ((Integer) iSurgeon.surgeon$dispatch("375089880", new Object[]{this})).intValue();
        }
        h hVar = this.nodeCornerProperty;
        if (hVar == null) {
            return 0;
        }
        return hVar.f5795b;
    }

    public int getCornerRadiusRightBottom() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1399423585")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1399423585", new Object[]{this})).intValue();
        }
        h hVar = this.nodeCornerProperty;
        if (hVar == null) {
            return 0;
        }
        return hVar.f5798e;
    }

    public int getCornerRadiusRightTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "672228593")) {
            return ((Integer) iSurgeon.surgeon$dispatch("672228593", new Object[]{this})).intValue();
        }
        h hVar = this.nodeCornerProperty;
        if (hVar == null) {
            return 0;
        }
        return hVar.f5796c;
    }

    public n5.e getCssStyleSheet() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1278434026") ? (n5.e) iSurgeon.surgeon$dispatch("1278434026", new Object[]{this}) : this.cssStyleSheet;
    }

    public Map<String, Integer> getDarkModeColorMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1184377055")) {
            return (Map) iSurgeon.surgeon$dispatch("-1184377055", new Object[]{this});
        }
        k kVar = this.nodeLowFrequencyProperty;
        if (kVar == null) {
            return null;
        }
        return kVar.f5825j;
    }

    public int getDashGap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1554235611")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1554235611", new Object[]{this})).intValue();
        }
        e eVar = this.nodeBorderProperty;
        if (eVar == null) {
            return -1;
        }
        return eVar.f5747e;
    }

    public int getDashWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-674456149")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-674456149", new Object[]{this})).intValue();
        }
        e eVar = this.nodeBorderProperty;
        if (eVar == null) {
            return -1;
        }
        return eVar.f5746d;
    }

    public androidx.collection.e<o4.g> getDataParsersExprNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "928607210")) {
            return (androidx.collection.e) iSurgeon.surgeon$dispatch("928607210", new Object[]{this});
        }
        g gVar = this.nodeConstantProperty;
        if (gVar == null) {
            return null;
        }
        return gVar.f5789c;
    }

    public Object getDefaultValueForAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "725058160")) {
            return iSurgeon.surgeon$dispatch("725058160", new Object[]{this, Long.valueOf(j10)});
        }
        return null;
    }

    public double getDefaultValueForDoubleAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1528804961")) {
            return ((Double) iSurgeon.surgeon$dispatch("1528804961", new Object[]{this, Long.valueOf(j10)})).doubleValue();
        }
        return 0.0d;
    }

    public int getDefaultValueForIntAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1828245632")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1828245632", new Object[]{this, Long.valueOf(j10)})).intValue();
        }
        if (20052926345925L == j10 || 9346582897824575L == j10 || -916628110244908525L == j10 || -4674119579031497081L == j10 || -2641581645694792774L == j10 || 6506044224063169535L == j10 || -378913133726214547L == j10 || 3229586316762092001L == j10 || -2632461973017864940L == j10 || -4745829179314597287L == j10 || 4879707785646574221L == j10 || -3218010051991756042L == j10 || 7504432960089273802L == j10 || 5802348655878590802L == j10 || -8019934667170236535L == j10 || -8020113231441560440L == j10 || 1844153004063100714L == j10 || -8019970036549487974L == j10 || -6579663421190292502L == j10 || -5241271604340946425L == j10 || 3998176004939777025L == j10 || 1247837402730393944L == j10) {
            return 0;
        }
        return (16887479372907L == j10 || 5176775671435587840L == j10 || 4804789929613330386L == j10) ? 1 : 0;
    }

    public JSONArray getDefaultValueForListAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1811600254")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("1811600254", new Object[]{this, Long.valueOf(j10)});
        }
        return null;
    }

    public long getDefaultValueForLongAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "400148114")) {
            return ((Long) iSurgeon.surgeon$dispatch("400148114", new Object[]{this, Long.valueOf(j10)})).longValue();
        }
        return 0L;
    }

    public JSONObject getDefaultValueForMapAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1661091046")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1661091046", new Object[]{this, Long.valueOf(j10)});
        }
        return null;
    }

    public Object getDefaultValueForObjectAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1029364367")) {
            return iSurgeon.surgeon$dispatch("-1029364367", new Object[]{this, Long.valueOf(j10)});
        }
        return null;
    }

    public String getDefaultValueForStringAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2124089779") ? (String) iSurgeon.surgeon$dispatch("-2124089779", new Object[]{this, Long.valueOf(j10)}) : CodeInputView.EMPTY_TEXT;
    }

    public int getDirection() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-91055200")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-91055200", new Object[]{this})).intValue();
        }
        int i10 = this.direction;
        if (i10 != -1) {
            return i10;
        }
        AHERuntimeContext aHERuntimeContext = this.AHERuntimeContext;
        if (aHERuntimeContext != null) {
            return aHERuntimeContext.N();
        }
        return 0;
    }

    public int getEnabled() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1937604002")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1937604002", new Object[]{this})).intValue();
        }
        k kVar = this.nodeLowFrequencyProperty;
        if (kVar == null) {
            return 1;
        }
        return kVar.f5818c;
    }

    public AHEngine getEngine() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "762823730")) {
            return (AHEngine) iSurgeon.surgeon$dispatch("762823730", new Object[]{this});
        }
        AHERuntimeContext aHERuntimeContext = getAHERuntimeContext();
        if (aHERuntimeContext == null || aHERuntimeContext.v() == null) {
            return null;
        }
        return aHERuntimeContext.v().e();
    }

    public AHELongSparseArray<Map<String, Integer>> getEnumMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-551741173")) {
            return (AHELongSparseArray) iSurgeon.surgeon$dispatch("-551741173", new Object[]{this});
        }
        g gVar = this.nodeConstantProperty;
        if (gVar == null) {
            return null;
        }
        return gVar.f5790d;
    }

    public androidx.collection.e<o4.g> getEventHandlersExprNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1360342255")) {
            return (androidx.collection.e) iSurgeon.surgeon$dispatch("-1360342255", new Object[]{this});
        }
        g gVar = this.nodeConstantProperty;
        if (gVar == null) {
            return null;
        }
        return gVar.f5788b;
    }

    public int getEventResponseMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "42821249")) {
            return ((Integer) iSurgeon.surgeon$dispatch("42821249", new Object[]{this})).intValue();
        }
        k kVar = this.nodeLowFrequencyProperty;
        if (kVar == null) {
            return 0;
        }
        return kVar.f5822g;
    }

    public int getFlexBasis() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "564034970")) {
            return ((Integer) iSurgeon.surgeon$dispatch("564034970", new Object[]{this})).intValue();
        }
        i iVar = this.nodeFlexProperty;
        if (iVar == null) {
            return -1;
        }
        return iVar.f5800b;
    }

    public int getFlexBottom() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "135539757")) {
            return ((Integer) iSurgeon.surgeon$dispatch("135539757", new Object[]{this})).intValue();
        }
        i iVar = this.nodeFlexProperty;
        if (iVar == null) {
            return Integer.MIN_VALUE;
        }
        return iVar.f5807i;
    }

    public double getFlexGrow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1613923648")) {
            return ((Double) iSurgeon.surgeon$dispatch("1613923648", new Object[]{this})).doubleValue();
        }
        i iVar = this.nodeFlexProperty;
        if (iVar == null) {
            return 0.0d;
        }
        return iVar.f5801c;
    }

    public int getFlexLeft() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1375894737")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1375894737", new Object[]{this})).intValue();
        }
        i iVar = this.nodeFlexProperty;
        if (iVar == null) {
            return Integer.MIN_VALUE;
        }
        return iVar.f5804f;
    }

    public int getFlexRight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "844847868")) {
            return ((Integer) iSurgeon.surgeon$dispatch("844847868", new Object[]{this})).intValue();
        }
        i iVar = this.nodeFlexProperty;
        if (iVar == null) {
            return Integer.MIN_VALUE;
        }
        return iVar.f5806h;
    }

    public double getFlexShrink() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1932096630")) {
            return ((Double) iSurgeon.surgeon$dispatch("-1932096630", new Object[]{this})).doubleValue();
        }
        i iVar = this.nodeFlexProperty;
        if (iVar == null) {
            return 0.0d;
        }
        return iVar.f5802d;
    }

    public int getFlexTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1529803043")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1529803043", new Object[]{this})).intValue();
        }
        i iVar = this.nodeFlexProperty;
        if (iVar == null) {
            return Integer.MIN_VALUE;
        }
        return iVar.f5805g;
    }

    public int getHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-768292822") ? ((Integer) iSurgeon.surgeon$dispatch("-768292822", new Object[]{this})).intValue() : getBottom() - getTop();
    }

    public int getHeightLayoutState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1460385633") ? ((Integer) iSurgeon.surgeon$dispatch("-1460385633", new Object[]{this})).intValue() : this.layoutState & 15;
    }

    public int getLastAutoId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1849624785") ? ((Integer) iSurgeon.surgeon$dispatch("1849624785", new Object[]{this})).intValue() : this.lastAutoId;
    }

    public int getLayoutDirection() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1714041174") ? ((Integer) iSurgeon.surgeon$dispatch("-1714041174", new Object[]{this})).intValue() : getDirection();
    }

    public int getLayoutGravity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-880111173") ? ((Integer) iSurgeon.surgeon$dispatch("-880111173", new Object[]{this})).intValue() : this.layoutGravity;
    }

    public int getLayoutHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1335656096") ? ((Integer) iSurgeon.surgeon$dispatch("-1335656096", new Object[]{this})).intValue() : this.layoutHeight;
    }

    public int getLayoutState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2019875032") ? ((Integer) iSurgeon.surgeon$dispatch("2019875032", new Object[]{this})).intValue() : this.layoutState;
    }

    public int getLayoutWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-685447293") ? ((Integer) iSurgeon.surgeon$dispatch("-685447293", new Object[]{this})).intValue() : this.layoutWidth;
    }

    public int getLeft() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1829762166")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1829762166", new Object[]{this})).intValue();
        }
        j jVar = this.nodeFrameProperty;
        if (jVar == null) {
            return 0;
        }
        return jVar.f5808a;
    }

    public int getLeftMarginWithDirection() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1350065659")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1350065659", new Object[]{this})).intValue();
        }
        return getDirection() == 1 ? getMarginRight() : getMarginLeft();
    }

    public int getMarginBottom() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2075151400")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2075151400", new Object[]{this})).intValue();
        }
        l lVar = this.nodeMarginProperty;
        if (lVar == null) {
            return 0;
        }
        return lVar.f5830d;
    }

    public int getMarginLeft() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1614934844")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1614934844", new Object[]{this})).intValue();
        }
        l lVar = this.nodeMarginProperty;
        if (lVar == null) {
            return 0;
        }
        return lVar.f5827a;
    }

    public int getMarginRight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-334843407")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-334843407", new Object[]{this})).intValue();
        }
        l lVar = this.nodeMarginProperty;
        if (lVar == null) {
            return 0;
        }
        return lVar.f5829c;
    }

    public int getMarginTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-817790632")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-817790632", new Object[]{this})).intValue();
        }
        l lVar = this.nodeMarginProperty;
        if (lVar == null) {
            return 0;
        }
        return lVar.f5828b;
    }

    public final int getMeasuredHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "660915972")) {
            return ((Integer) iSurgeon.surgeon$dispatch("660915972", new Object[]{this})).intValue();
        }
        j jVar = this.nodeFrameProperty;
        if (jVar == null) {
            return 0;
        }
        return jVar.f5813f & MEASURED_SIZE_MASK;
    }

    public final int getMeasuredHeightAndState() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1585696682")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1585696682", new Object[]{this})).intValue();
        }
        j jVar = this.nodeFrameProperty;
        if (jVar == null) {
            return 0;
        }
        return jVar.f5813f;
    }

    public final int getMeasuredState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-686666060") ? ((Integer) iSurgeon.surgeon$dispatch("-686666060", new Object[]{this})).intValue() : (getMeasuredWidthAndState() & (-16777216)) | ((getMeasuredHeightAndState() >> 16) & (-256));
    }

    public final int getMeasuredWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "902978911")) {
            return ((Integer) iSurgeon.surgeon$dispatch("902978911", new Object[]{this})).intValue();
        }
        j jVar = this.nodeFrameProperty;
        if (jVar == null) {
            return 0;
        }
        return jVar.f5812e & MEASURED_SIZE_MASK;
    }

    public final int getMeasuredWidthAndState() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2102319877")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2102319877", new Object[]{this})).intValue();
        }
        j jVar = this.nodeFrameProperty;
        if (jVar == null) {
            return 0;
        }
        return jVar.f5812e;
    }

    public int getMinHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "687818438")) {
            return ((Integer) iSurgeon.surgeon$dispatch("687818438", new Object[]{this})).intValue();
        }
        k kVar = this.nodeLowFrequencyProperty;
        if (kVar == null) {
            return 0;
        }
        return kVar.f5820e;
    }

    public int getMinWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1458036061")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1458036061", new Object[]{this})).intValue();
        }
        k kVar = this.nodeLowFrequencyProperty;
        if (kVar == null) {
            return 0;
        }
        return kVar.f5821f;
    }

    public View getNativeView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1077080796")) {
            return (View) iSurgeon.surgeon$dispatch("-1077080796", new Object[]{this});
        }
        if (this.isEnableOptimize) {
            return this.nativeView;
        }
        WeakReference<View> weakReference = this.weakView;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public int getNextLocationOffset(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1017853318")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1017853318", new Object[]{this, aHEWidgetNode})).intValue();
        }
        return 0;
    }

    public int getNodeBackgroundImageHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "717583565")) {
            return ((Integer) iSurgeon.surgeon$dispatch("717583565", new Object[]{this})).intValue();
        }
        com.ahe.android.hybridengine.widget.d dVar = this.nodeBackgroundImageProperty;
        if (dVar == null) {
            return -1;
        }
        return dVar.f5740c;
    }

    public int getNodeBackgroundImagePosition() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-944043381")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-944043381", new Object[]{this})).intValue();
        }
        com.ahe.android.hybridengine.widget.d dVar = this.nodeBackgroundImageProperty;
        if (dVar == null) {
            return 0;
        }
        return dVar.f5741d;
    }

    public com.ahe.android.hybridengine.widget.d getNodeBackgroundImageProperty() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2058485794") ? (com.ahe.android.hybridengine.widget.d) iSurgeon.surgeon$dispatch("-2058485794", new Object[]{this}) : this.nodeBackgroundImageProperty;
    }

    public String getNodeBackgroundImageSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "331170272")) {
            return (String) iSurgeon.surgeon$dispatch("331170272", new Object[]{this});
        }
        com.ahe.android.hybridengine.widget.d dVar = this.nodeBackgroundImageProperty;
        if (dVar == null) {
            return null;
        }
        return dVar.f5742e;
    }

    public String getNodeBackgroundImageUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-706753370")) {
            return (String) iSurgeon.surgeon$dispatch("-706753370", new Object[]{this});
        }
        com.ahe.android.hybridengine.widget.d dVar = this.nodeBackgroundImageProperty;
        if (dVar == null) {
            return null;
        }
        return dVar.e();
    }

    public int getNodeBackgroundImageWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1043354230")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1043354230", new Object[]{this})).intValue();
        }
        com.ahe.android.hybridengine.widget.d dVar = this.nodeBackgroundImageProperty;
        if (dVar == null) {
            return -1;
        }
        return dVar.f5739b;
    }

    public Set<Long> getNodeCSSConstPropertiesID() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "9800189")) {
            return (Set) iSurgeon.surgeon$dispatch("9800189", new Object[]{this});
        }
        r rVar = this.effectiveNodeStyle;
        if (rVar == null) {
            return null;
        }
        return rVar.f5839a;
    }

    public androidx.collection.e<n5.c.a> getNodeCSSDynamicProperty() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1698402602")) {
            return (androidx.collection.e) iSurgeon.surgeon$dispatch("1698402602", new Object[]{this});
        }
        r rVar = this.effectiveNodeStyle;
        if (rVar == null) {
            return null;
        }
        return rVar.f5840b;
    }

    public int getOldHeightMeasureSpec() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2093144038")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2093144038", new Object[]{this})).intValue();
        }
        j jVar = this.nodeFrameProperty;
        if (jVar == null) {
            return 0;
        }
        return jVar.f5815h;
    }

    public int getOldWidthMeasureSpec() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "722614181")) {
            return ((Integer) iSurgeon.surgeon$dispatch("722614181", new Object[]{this})).intValue();
        }
        j jVar = this.nodeFrameProperty;
        if (jVar == null) {
            return 0;
        }
        return jVar.f5814g;
    }

    public n getOriginInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-613866174") ? (n) iSurgeon.surgeon$dispatch("-613866174", new Object[]{this}) : this.originInfo;
    }

    public AHEWidgetNode getOriginNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1561493188")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1561493188", new Object[]{this});
        }
        n nVar = this.originInfo;
        if (nVar == null) {
            return null;
        }
        return nVar.f5835a;
    }

    public int getPaddingBottom() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-995754781")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-995754781", new Object[]{this})).intValue();
        }
        m mVar = this.nodePaddingProperty;
        if (mVar == null) {
            return 0;
        }
        return mVar.f5833c;
    }

    public int getPaddingLeft() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-350420217")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-350420217", new Object[]{this})).intValue();
        }
        m mVar = this.nodePaddingProperty;
        if (mVar == null) {
            return 0;
        }
        return mVar.f5831a;
    }

    public int getPaddingLeftWithDirection() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1960676784")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1960676784", new Object[]{this})).intValue();
        }
        return getDirection() == 1 ? getPaddingRight() : getPaddingLeft();
    }

    public int getPaddingRight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1131308154")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1131308154", new Object[]{this})).intValue();
        }
        m mVar = this.nodePaddingProperty;
        if (mVar == null) {
            return 0;
        }
        return mVar.f5832b;
    }

    public int getPaddingRightWithDirection() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1928060977")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1928060977", new Object[]{this})).intValue();
        }
        return getDirection() == 1 ? getPaddingLeft() : getPaddingRight();
    }

    public int getPaddingTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1573925843")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1573925843", new Object[]{this})).intValue();
        }
        m mVar = this.nodePaddingProperty;
        if (mVar == null) {
            return 0;
        }
        return mVar.f5834d;
    }

    public AHEWidgetNode getParentWidget() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1704946038") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1704946038", new Object[]{this}) : this.parentWidget;
    }

    public int getPositionType() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1640013554")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1640013554", new Object[]{this})).intValue();
        }
        i iVar = this.nodeFlexProperty;
        if (iVar == null) {
            return 1;
        }
        return iVar.f5803e;
    }

    public String getRef() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "407007847")) {
            return (String) iSurgeon.surgeon$dispatch("407007847", new Object[]{this});
        }
        k kVar = this.nodeLowFrequencyProperty;
        if (kVar == null) {
            return null;
        }
        return kVar.f5824i;
    }

    public AHEWidgetNode getReferenceNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "779741957")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("779741957", new Object[]{this});
        }
        if (this.isEnableOptimize) {
            return this;
        }
        WeakReference<AHEWidgetNode> weakReference = this.referenceNode;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public int getRight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "253731683")) {
            return ((Integer) iSurgeon.surgeon$dispatch("253731683", new Object[]{this})).intValue();
        }
        j jVar = this.nodeFrameProperty;
        if (jVar == null) {
            return 0;
        }
        return jVar.f5809b;
    }

    public int getRightMarginWithDirection() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2106203522")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2106203522", new Object[]{this})).intValue();
        }
        return getDirection() == 1 ? getMarginLeft() : getMarginRight();
    }

    public float getRotationX() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "626747554")) {
            return ((Float) iSurgeon.surgeon$dispatch("626747554", new Object[]{this})).floatValue();
        }
        com.ahe.android.hybridengine.widget.c cVar = this.nodeAnimationProperty;
        if (cVar == null) {
            return 0.0f;
        }
        return cVar.f5690e;
    }

    public float getRotationY() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "626777345")) {
            return ((Float) iSurgeon.surgeon$dispatch("626777345", new Object[]{this})).floatValue();
        }
        com.ahe.android.hybridengine.widget.c cVar = this.nodeAnimationProperty;
        if (cVar == null) {
            return 0.0f;
        }
        return cVar.f5691f;
    }

    public float getRotationZ() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "626807136")) {
            return ((Float) iSurgeon.surgeon$dispatch("626807136", new Object[]{this})).floatValue();
        }
        com.ahe.android.hybridengine.widget.c cVar = this.nodeAnimationProperty;
        if (cVar == null) {
            return 0.0f;
        }
        return cVar.f5692g;
    }

    public float getScaleX() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1031629920")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1031629920", new Object[]{this})).floatValue();
        }
        com.ahe.android.hybridengine.widget.c cVar = this.nodeAnimationProperty;
        if (cVar == null) {
            return 1.0f;
        }
        return cVar.f5688c;
    }

    public float getScaleY() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1031600129")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1031600129", new Object[]{this})).floatValue();
        }
        com.ahe.android.hybridengine.widget.c cVar = this.nodeAnimationProperty;
        if (cVar == null) {
            return 1.0f;
        }
        return cVar.f5689d;
    }

    public AHEWidgetNode getSourceWidget() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1019178853")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("1019178853", new Object[]{this});
        }
        WeakReference<AHEWidgetNode> weakReference = this.sourceWidgetWR;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public boolean getStatInPrivateFlags(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1436774650")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1436774650", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        return (this.privateFlags & i10) == i10;
    }

    public boolean getStatInPropertyDeepCloneFlag(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1559914710")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1559914710", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        return (this.propertyDeepCloneFlag & i10) == i10;
    }

    public int getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1224011393") ? ((Integer) iSurgeon.surgeon$dispatch("-1224011393", new Object[]{this})).intValue() : this.status;
    }

    public int getSuggestedMinimumHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1293754111")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1293754111", new Object[]{this})).intValue();
        }
        k kVar = this.nodeLowFrequencyProperty;
        if (kVar == null) {
            return 0;
        }
        return kVar.f5820e;
    }

    public final int getSuggestedMinimumWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "369203716")) {
            return ((Integer) iSurgeon.surgeon$dispatch("369203716", new Object[]{this})).intValue();
        }
        setNodeLowFrequencyPropertyBeforeCheck();
        return this.nodeLowFrequencyProperty.f5821f;
    }

    public JSONObject getTborderJson() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1430354244")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1430354244", new Object[]{this});
        }
        g gVar = this.nodeConstantProperty;
        if (gVar == null) {
            return null;
        }
        return gVar.f5793g;
    }

    public int getTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-513267894")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-513267894", new Object[]{this})).intValue();
        }
        j jVar = this.nodeFrameProperty;
        if (jVar == null) {
            return 0;
        }
        return jVar.f5810c;
    }

    public float getTranslateX() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1631580892")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1631580892", new Object[]{this})).floatValue();
        }
        com.ahe.android.hybridengine.widget.c cVar = this.nodeAnimationProperty;
        if (cVar == null) {
            return 0.0f;
        }
        return cVar.f5686a;
    }

    public float getTranslateY() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1631551101")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1631551101", new Object[]{this})).floatValue();
        }
        com.ahe.android.hybridengine.widget.c cVar = this.nodeAnimationProperty;
        if (cVar == null) {
            return 0.0f;
        }
        return cVar.f5687b;
    }

    public String getUserId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1485674728") ? (String) iSurgeon.surgeon$dispatch("1485674728", new Object[]{this}) : this.userId;
    }

    public ViewGroup getViewContainer() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1998026523") ? (ViewGroup) iSurgeon.surgeon$dispatch("-1998026523", new Object[]{this}) : this.viewContainer;
    }

    public String getViewId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1552160702") ? (String) iSurgeon.surgeon$dispatch("-1552160702", new Object[]{this}) : this.viewId;
    }

    public final AHEWidgetNode getVirtualChildAt(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1564475247") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1564475247", new Object[]{this, Integer.valueOf(i10)}) : getChildAt(i10);
    }

    public int getVirtualChildCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1576253697") ? ((Integer) iSurgeon.surgeon$dispatch("1576253697", new Object[]{this})).intValue() : this.childrenCount;
    }

    public int getVisibility() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "218062303") ? ((Integer) iSurgeon.surgeon$dispatch("218062303", new Object[]{this})).intValue() : this.visibility;
    }

    public WeakReference<View> getWRView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "881941132") ? (WeakReference) iSurgeon.surgeon$dispatch("881941132", new Object[]{this}) : this.weakView;
    }

    public double getWeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2110305996")) {
            return ((Double) iSurgeon.surgeon$dispatch("-2110305996", new Object[]{this})).doubleValue();
        }
        k kVar = this.nodeLowFrequencyProperty;
        if (kVar == null) {
            return 0.0d;
        }
        return kVar.f5816a;
    }

    public int getWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "302686073") ? ((Integer) iSurgeon.surgeon$dispatch("302686073", new Object[]{this})).intValue() : getRight() - getLeft();
    }

    public int getWidthLayoutState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "867441136") ? ((Integer) iSurgeon.surgeon$dispatch("867441136", new Object[]{this})).intValue() : (this.layoutState >> 4) & 15;
    }

    public boolean hasAccessibilityAuto() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-780407657")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-780407657", new Object[]{this})).booleanValue();
        }
        return this.accessibility == 3;
    }

    public boolean hasAccessibilityOn() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-595987033")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-595987033", new Object[]{this})).booleanValue();
        }
        return this.accessibility == 1;
    }

    public boolean hasCornerRadius() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-456499305")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-456499305", new Object[]{this})).booleanValue();
        }
        return this.nodeCornerProperty != null;
    }

    public boolean hasExecutingAnimationSpec() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1791487151")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1791487151", new Object[]{this})).booleanValue();
        }
        Map<String, k4.d> map = this.bindingXExecutingMap;
        return map != null && map.size() > 0;
    }

    public boolean hasVisibilityExprNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-383174379") ? ((Boolean) iSurgeon.surgeon$dispatch("-383174379", new Object[]{this})).booleanValue() : this.hasVisibilityExprNode;
    }

    public int indexOf(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-172761314")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-172761314", new Object[]{this, aHEWidgetNode})).intValue();
        }
        if (aHEWidgetNode == null) {
            return -1;
        }
        for (int i10 = 0; i10 < getChildrenCount(); i10++) {
            if (getChildAt(i10).getAutoId() == aHEWidgetNode.getAutoId()) {
                return i10;
            }
        }
        return -1;
    }

    public void initOriginInfo(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "468892132")) {
            iSurgeon.surgeon$dispatch("468892132", new Object[]{this, aHEWidgetNode});
        } else {
            if (aHEWidgetNode == null) {
                return;
            }
            n nVar = new n();
            nVar.f5835a = aHEWidgetNode;
            this.originInfo = nVar;
            setSourceWidget(aHEWidgetNode);
        }
    }

    public void insertChild(AHEWidgetNode aHEWidgetNode, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "526021854")) {
            iSurgeon.surgeon$dispatch("526021854", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10)});
        } else {
            insertChild(aHEWidgetNode, i10, true);
        }
    }

    public final void invalidateLayoutCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-382656617")) {
            iSurgeon.surgeon$dispatch("-382656617", new Object[]{this});
            return;
        }
        this.privateFlags = (this.privateFlags | AHE_WIDGET_NODE_FORCE_LAYOUT) & (-41);
        AHEWidgetNode aHEWidgetNode = this.parentWidget;
        if (aHEWidgetNode != null) {
            aHEWidgetNode.invalidateLayoutCache();
        }
    }

    public final void invalidateParseCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1874247596")) {
            iSurgeon.surgeon$dispatch("1874247596", new Object[]{this});
            return;
        }
        this.privateFlags = 1 | (this.privateFlags & (-3));
        AHEWidgetNode aHEWidgetNode = this.parentWidget;
        if (aHEWidgetNode != null) {
            aHEWidgetNode.invalidateParseCache();
        }
    }

    @UiThread
    @Deprecated
    public JSONObject invokeRefMethod(String str, JSONArray jSONArray) {
        View viewK;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1340652298")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1340652298", new Object[]{this, str, jSONArray});
        }
        if (!"getBoundingClientRect".equals(str)) {
            if (!"commit".equals(str) || getAHERuntimeContext() == null || getAHERuntimeContext().K() == null) {
                return null;
            }
            try {
                applyTransform(getAHERuntimeContext().K(), jSONArray.get(0));
                return null;
            } catch (Throwable th2) {
                th2.printStackTrace();
                return null;
            }
        }
        if (getAHERuntimeContext() == null || (viewK = getAHERuntimeContext().K()) == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        int measuredWidth = viewK.getMeasuredWidth();
        int measuredHeight = viewK.getMeasuredHeight();
        int[] iArr = new int[2];
        viewK.getLocationOnScreen(iArr);
        float fB = g4.a.b(getAHERuntimeContext().q()) / 375.0f;
        jSONObject.put("x", (Object) Float.valueOf(iArr[0] / fB));
        jSONObject.put("y", (Object) Float.valueOf(iArr[1] / fB));
        jSONObject.put(Constants.Event.PARAM_DIRECTION_LEFT, (Object) Float.valueOf(iArr[0] / fB));
        jSONObject.put("top", (Object) Float.valueOf(iArr[1] / fB));
        jSONObject.put("width", (Object) Float.valueOf(measuredWidth / fB));
        jSONObject.put("height", (Object) Float.valueOf(measuredHeight / fB));
        jSONObject.put(Constants.Event.PARAM_DIRECTION_RIGHT, (Object) Float.valueOf((iArr[0] + measuredWidth) / fB));
        jSONObject.put("bottom", (Object) Float.valueOf((iArr[1] + measuredHeight) / fB));
        return jSONObject;
    }

    public boolean isBasicNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1219103410") ? ((Boolean) iSurgeon.surgeon$dispatch("1219103410", new Object[]{this})).booleanValue() : this.isBasic;
    }

    public boolean isChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "895613710") ? ((Boolean) iSurgeon.surgeon$dispatch("895613710", new Object[]{this})).booleanValue() : this.isStateChanged;
    }

    public boolean isChildResponseEvent() {
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1180238637")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1180238637", new Object[]{this})).booleanValue();
        }
        k kVar = this.nodeLowFrequencyProperty;
        return kVar == null || (i10 = kVar.f5822g) == 0 || i10 == 1;
    }

    public boolean isChildWidgetNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1457668768")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1457668768", new Object[]{this})).booleanValue();
        }
        AHEWidgetNode aHEWidgetNodeQueryRootWidgetNode = queryRootWidgetNode();
        return aHEWidgetNodeQueryRootWidgetNode != null && (aHEWidgetNodeQueryRootWidgetNode.getParentWidget() instanceof AHETemplateWidgetNode);
    }

    public boolean isClipChildren() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1008239233")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1008239233", new Object[]{this})).booleanValue();
        }
        k kVar = this.nodeLowFrequencyProperty;
        if (kVar == null) {
            return true;
        }
        return kVar.f5819d;
    }

    public boolean isDisableDarkMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1254765471")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1254765471", new Object[]{this})).booleanValue();
        }
        k kVar = this.nodeLowFrequencyProperty;
        if (kVar == null) {
            return false;
        }
        return kVar.f5826k;
    }

    public boolean isEnableOptimize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-504115440") ? ((Boolean) iSurgeon.surgeon$dispatch("-504115440", new Object[]{this})).booleanValue() : this.isEnableOptimize;
    }

    public boolean isFlatten() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1226245698") ? ((Boolean) iSurgeon.surgeon$dispatch("-1226245698", new Object[]{this})).booleanValue() : this.isFlatten;
    }

    public boolean isNeedSetBackground() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-345761144") ? ((Boolean) iSurgeon.surgeon$dispatch("-345761144", new Object[]{this})).booleanValue() : this.needSetBackground;
    }

    public boolean isOpenNewFastReturnLogic() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1039969236")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1039969236", new Object[]{this})).booleanValue();
        }
        k kVar = this.nodeLowFrequencyProperty;
        if (kVar == null) {
            return false;
        }
        return kVar.f5817b;
    }

    public boolean isSameText(CharSequence charSequence, CharSequence charSequence2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "607876485")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("607876485", new Object[]{this, charSequence, charSequence2})).booleanValue();
        }
        if (charSequence == null && charSequence2 == null) {
            return true;
        }
        return charSequence != null && charSequence.equals(charSequence2);
    }

    public boolean isSelfResponseEvent() {
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-357067531")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-357067531", new Object[]{this})).booleanValue();
        }
        k kVar = this.nodeLowFrequencyProperty;
        return kVar == null || (i10 = kVar.f5822g) == 0 || i10 == 2;
    }

    public boolean isSoftwareRender() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1488395949")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1488395949", new Object[]{this})).booleanValue();
        }
        k kVar = this.nodeLowFrequencyProperty;
        if (kVar == null) {
            return false;
        }
        return kVar.f5823h;
    }

    public boolean isVirtualWidgetNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1089741201")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1089741201", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void layout(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1662316244")) {
            iSurgeon.surgeon$dispatch("-1662316244", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        a0 a0Var = this.strategy;
        if (a0Var != null) {
            i14 = i10;
            i15 = i11;
            i16 = i12;
            i17 = i13;
            a0Var.b(this, i14, i15, i16, i17);
        } else {
            i14 = i10;
            i15 = i11;
            i16 = i12;
            i17 = i13;
        }
        defaultLayout(i14, i15, i16, i17);
    }

    public void layoutWithOptimize(int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1402547049")) {
            iSurgeon.surgeon$dispatch("1402547049", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            onLayout(setFrame(i10, i11, i12, i13), i10, i11, i12, i13);
        }
    }

    public final void measure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "429009398")) {
            iSurgeon.surgeon$dispatch("429009398", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        a0 a0Var = this.strategy;
        if (a0Var != null) {
            a0Var.a(i10, i11, this);
        } else {
            defaultMeasure(i10, i11);
        }
    }

    public void measureWithOptimize(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1311359091")) {
            iSurgeon.surgeon$dispatch("1311359091", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            onMeasure(i10, i11);
        }
    }

    public boolean needHandleDark() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2060559002")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2060559002", new Object[]{this})).booleanValue();
        }
        return AHEDarkModeCenter.c() && AHEDarkModeCenter.b() && !isDisableDarkMode();
    }

    public void newConstAttributeMap(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1816441200")) {
            iSurgeon.surgeon$dispatch("-1816441200", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (this.nodeConstantProperty == null) {
            this.nodeConstantProperty = new g();
        }
        this.nodeConstantProperty.f5787a = new AHELongSparseArray<>(i10);
    }

    public void newDataParsersExprNode(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "714334350")) {
            iSurgeon.surgeon$dispatch("714334350", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (this.nodeConstantProperty == null) {
            this.nodeConstantProperty = new g();
        }
        this.nodeConstantProperty.f5789c = new AHELongSparseArray<>(i10);
    }

    public void newEnumMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-14110565")) {
            iSurgeon.surgeon$dispatch("-14110565", new Object[]{this});
            return;
        }
        if (this.nodeConstantProperty == null) {
            this.nodeConstantProperty = new g();
        }
        this.nodeConstantProperty.f5790d = new AHELongSparseArray<>();
    }

    public void newEventHandlersExprNode(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1663467193")) {
            iSurgeon.surgeon$dispatch("-1663467193", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (this.nodeConstantProperty == null) {
            this.nodeConstantProperty = new g();
        }
        this.nodeConstantProperty.f5788b = new AHELongSparseArray<>(i10);
    }

    public void onBeforeBindChildData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-686240375")) {
            iSurgeon.surgeon$dispatch("-686240375", new Object[]{this});
        }
    }

    public void onBeforeBindChildDataWithOptimize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1792592582")) {
            iSurgeon.surgeon$dispatch("1792592582", new Object[]{this});
        }
    }

    public void onBeginParser(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "184448425")) {
            iSurgeon.surgeon$dispatch("184448425", new Object[]{this, Boolean.valueOf(z10)});
        }
    }

    public void onBeginSetConstAttribute(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1807372285")) {
            iSurgeon.surgeon$dispatch("-1807372285", new Object[]{this, context});
        } else {
            createNativeView(context);
        }
    }

    public void onBindEvent(Context context, View view, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-799956988")) {
            iSurgeon.surgeon$dispatch("-799956988", new Object[]{this, context, view, Long.valueOf(j10)});
            return;
        }
        if (getEnabled() == 1) {
            if (j10 == 18903999933159L) {
                view.setOnClickListener(new b());
            } else if (j10 == -6544685697300501093L) {
                view.setOnLongClickListener(new c());
            }
        }
        if (j10 == 2683803675109176030L) {
            bindDataEvent();
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2145669900")) {
            iSurgeon.surgeon$dispatch("-2145669900", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        this.userId = aHEWidgetNode.userId;
        this.autoId = aHEWidgetNode.autoId;
        this.isStateChanged = aHEWidgetNode.isStateChanged;
        this.viewId = aHEWidgetNode.viewId;
        this.privateFlags = aHEWidgetNode.privateFlags;
        this.isFlatten = aHEWidgetNode.isFlatten;
        this.needSetBackground = aHEWidgetNode.needSetBackground;
        this.propertyInitFlag = aHEWidgetNode.propertyInitFlag;
        this.nodeConstantProperty = aHEWidgetNode.nodeConstantProperty;
        this.nodeLowFrequencyProperty = aHEWidgetNode.nodeLowFrequencyProperty;
        this.nodeFrameProperty = aHEWidgetNode.nodeFrameProperty;
        this.nodeMarginProperty = aHEWidgetNode.nodeMarginProperty;
        this.nodePaddingProperty = aHEWidgetNode.nodePaddingProperty;
        this.nodeCornerProperty = aHEWidgetNode.nodeCornerProperty;
        this.nodeBorderProperty = aHEWidgetNode.nodeBorderProperty;
        this.nodeAnimationProperty = aHEWidgetNode.nodeAnimationProperty;
        this.nodeBackgroundImageProperty = aHEWidgetNode.nodeBackgroundImageProperty;
        this.nodeFlexProperty = aHEWidgetNode.nodeFlexProperty;
        this.nodeCssProperty = aHEWidgetNode.nodeCssProperty;
        this.layoutWidth = aHEWidgetNode.layoutWidth;
        this.layoutHeight = aHEWidgetNode.layoutHeight;
        this.visibility = aHEWidgetNode.visibility;
        this.layoutGravity = aHEWidgetNode.layoutGravity;
        this.childGravity = aHEWidgetNode.childGravity;
        this.direction = aHEWidgetNode.direction;
        this.alpha = aHEWidgetNode.alpha;
        this.backGroundColor = aHEWidgetNode.backGroundColor;
        this.accessibility = aHEWidgetNode.accessibility;
        this.accessibilityText = aHEWidgetNode.accessibilityText;
        this.bindingXSpecMap = aHEWidgetNode.bindingXSpecMap;
        this.bindingXExecutingMap = aHEWidgetNode.bindingXExecutingMap;
        this.aheAnimationExecutingMap = aHEWidgetNode.aheAnimationExecutingMap;
        this.lastAutoId = aHEWidgetNode.lastAutoId;
        this.sourceWidgetWR = aHEWidgetNode.sourceWidgetWR;
        this.backgroundGradient = aHEWidgetNode.backgroundGradient;
        this.clickInterval = aHEWidgetNode.clickInterval;
        this.AHEEventChains = aHEWidgetNode.AHEEventChains;
        byte[] bArr = aHEWidgetNode.AHEExprBytes;
        if (bArr != null) {
            this.AHEExprBytes = bArr;
        }
        n5.e eVar = aHEWidgetNode.cssStyleSheet;
        if (eVar != null) {
            this.cssStyleSheet = eVar;
        }
        this.effectiveNodeStyle = aHEWidgetNode.effectiveNodeStyle;
        this.className = aHEWidgetNode.className;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-303297484") ? (View) iSurgeon.surgeon$dispatch("-303297484", new Object[]{this, context}) : new AHENativeView(context);
    }

    public void onEndParser() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1854443033")) {
            iSurgeon.surgeon$dispatch("1854443033", new Object[]{this});
        }
    }

    public void onEndSetCSSAttribute(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-790691023")) {
            iSurgeon.surgeon$dispatch("-790691023", new Object[]{this, context});
        } else {
            onEndSetConstAttribute(context);
        }
    }

    public void onEndSetConstAttribute(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1414398097")) {
            iSurgeon.surgeon$dispatch("1414398097", new Object[]{this, context});
        }
    }

    public boolean onEvent(p4.c cVar) {
        String strM;
        AHETemplateItem aHETemplateItemK;
        String string;
        o4.g gVar;
        o4.g gVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-737304202")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-737304202", new Object[]{this, cVar})).booleanValue();
        }
        try {
            if (getEventHandlersExprNode() == null || cVar == null || (gVar2 = getEventHandlersExprNode().get(cVar.b())) == null) {
                return false;
            }
            if ((getAHERuntimeContext() == null || !getAHERuntimeContext().g0()) && !(gVar2 instanceof o4.f) && !(gVar2 instanceof o4.q) && !(gVar2 instanceof o4.p)) {
                AHERuntimeContext aHERuntimeContext = getAHERuntimeContext();
                if (aHERuntimeContext != null && aHERuntimeContext.f() != null) {
                    cVar.b();
                    System.currentTimeMillis();
                }
                return false;
            }
            gVar2.b(cVar, getAHERuntimeContext());
            return true;
        } catch (Exception e10) {
            n4.a.b(e10);
            if (getAHERuntimeContext() != null) {
                strM = getAHERuntimeContext().m();
                aHETemplateItemK = getAHERuntimeContext().k();
            } else {
                strM = "AHE";
                aHETemplateItemK = null;
            }
            String str = strM;
            AHETemplateItem aHETemplateItem = aHETemplateItemK;
            if (cVar != null) {
                string = "eventId : " + cVar.b();
                if (getEventHandlersExprNode() != null && (gVar = getEventHandlersExprNode().get(cVar.b())) != null) {
                    StringBuilder sbB = android.taobao.windvane.extra.uc.v.b(string, " exprNode id ");
                    sbB.append(gVar.f14999c);
                    sbB.append(" exprNode name ");
                    sbB.append(gVar.f15001e);
                    string = sbB.toString();
                }
            } else {
                string = CodeInputView.EMPTY_TEXT;
            }
            StringBuilder sbB2 = android.taobao.windvane.extra.uc.v.b(string, " crash stack: ");
            sbB2.append(n4.a.a(e10));
            AHEAppMonitor.k(str, aHETemplateItem, "Pipeline", "Pipeline_Stage_ON_EVENT", 40009, sbB2.toString());
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onImageLoad(Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "290457020")) {
            iSurgeon.surgeon$dispatch("290457020", new Object[]{this, bitmap});
            return;
        }
        if (bitmap == null || getReferenceNode() == null) {
            return;
        }
        View nativeView = getReferenceNode().getNativeView();
        if (nativeView instanceof com.ahe.android.hybridengine.view.j) {
            ((com.ahe.android.hybridengine.view.j) nativeView).setBackgroundImageBitmap(bitmap);
            nativeView.invalidate();
        }
    }

    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-308507993")) {
            iSurgeon.surgeon$dispatch("-308507993", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        }
    }

    public void onLongTap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-754119732")) {
            iSurgeon.surgeon$dispatch("-754119732", new Object[]{this});
        } else {
            postEvent(new p4.c(-6544685697300501093L));
        }
    }

    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-623889995")) {
            iSurgeon.surgeon$dispatch("-623889995", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            setMeasuredDimension(getDefaultSize(getSuggestedMinimumWidth(), i10), getDefaultSize(getSuggestedMinimumHeight(), i11));
        }
    }

    public void onOptimizeClone(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "330041027")) {
            iSurgeon.surgeon$dispatch("330041027", new Object[]{this, aHEWidgetNode});
            return;
        }
        this.autoId = aHEWidgetNode.autoId;
        this.isEnableOptimize = aHEWidgetNode.isEnableOptimize;
        this.layoutParamsChangeFlag = aHEWidgetNode.layoutParamsChangeFlag;
        this.strategy = aHEWidgetNode.strategy;
        this.privateFlags = aHEWidgetNode.privateFlags;
        this.hasVisibilityExprNode = aHEWidgetNode.hasVisibilityExprNode;
        this.lastAutoId = aHEWidgetNode.lastAutoId;
        this.nodeConstantProperty = aHEWidgetNode.nodeConstantProperty;
        this.originInfo = aHEWidgetNode.originInfo;
        this.cssStyleSheet = aHEWidgetNode.cssStyleSheet;
        this.effectiveNodeStyle = aHEWidgetNode.effectiveNodeStyle;
    }

    public void onPrepareData(p4.c cVar) {
        String strM;
        AHETemplateItem aHETemplateItemK;
        String string;
        o4.g gVar;
        o4.g gVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-687728165")) {
            iSurgeon.surgeon$dispatch("-687728165", new Object[]{this, cVar});
            return;
        }
        try {
            if (getEventHandlersExprNode() != null && (gVar2 = getEventHandlersExprNode().get(cVar.b())) != null && getAHERuntimeContext() != null) {
                gVar2.b(cVar, getAHERuntimeContext());
            }
        } catch (Exception e10) {
            n4.a.b(e10);
            if (getAHERuntimeContext() != null) {
                strM = getAHERuntimeContext().m();
                aHETemplateItemK = getAHERuntimeContext().k();
            } else {
                strM = "AHE";
                aHETemplateItemK = null;
            }
            String str = strM;
            AHETemplateItem aHETemplateItem = aHETemplateItemK;
            if (cVar != null) {
                String str2 = "eventId : " + cVar.b();
                if (getEventHandlersExprNode() == null || (gVar = getEventHandlersExprNode().get(cVar.b())) == null) {
                    return;
                }
                StringBuilder sbB = android.taobao.windvane.extra.uc.v.b(str2, " exprNode id ");
                sbB.append(gVar.f14999c);
                sbB.append(" exprNode name ");
                sbB.append(gVar.f15001e);
                string = sbB.toString();
            } else {
                string = CodeInputView.EMPTY_TEXT;
            }
            StringBuilder sbB2 = android.taobao.windvane.extra.uc.v.b(string, " crash stack: ");
            sbB2.append(n4.a.a(e10));
            AHEAppMonitor.k(str, aHETemplateItem, "Pipeline", "Pipeline_Stage_ON_EVENT", 40009, sbB2.toString());
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1170407494")) {
            iSurgeon.surgeon$dispatch("1170407494", new Object[]{this, context, view});
        }
    }

    public void onSetDoubleAttribute(long j10, double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1041399880")) {
            iSurgeon.surgeon$dispatch("1041399880", new Object[]{this, Long.valueOf(j10), Double.valueOf(d10)});
        }
    }

    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1617525981")) {
            iSurgeon.surgeon$dispatch("-1617525981", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
        }
    }

    public void onSetListAttribute(long j10, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1274946767")) {
            iSurgeon.surgeon$dispatch("-1274946767", new Object[]{this, Long.valueOf(j10), jSONArray});
        }
    }

    public void onSetLongAttribute(long j10, long j11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-544978119")) {
            iSurgeon.surgeon$dispatch("-544978119", new Object[]{this, Long.valueOf(j10), Long.valueOf(j11)});
        }
    }

    public void onSetMapAttribute(long j10, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1511038531")) {
            iSurgeon.surgeon$dispatch("-1511038531", new Object[]{this, Long.valueOf(j10), jSONObject});
        }
    }

    public void onSetObjAttribute(long j10, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-611619404")) {
            iSurgeon.surgeon$dispatch("-611619404", new Object[]{this, Long.valueOf(j10), obj});
        }
    }

    public void onSetStringAttribute(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1000377664")) {
            iSurgeon.surgeon$dispatch("-1000377664", new Object[]{this, Long.valueOf(j10), str});
        }
    }

    public final void onTapEvent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1136939488")) {
            iSurgeon.surgeon$dispatch("1136939488", new Object[]{this});
        } else {
            postEvent(new p4.c(18903999933159L));
        }
    }

    public final boolean postEvent(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-664309641")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-664309641", new Object[]{this, cVar})).booleanValue();
        }
        if (isSelfResponseEvent()) {
            return !this.isFlatten ? onEvent(cVar) : getReferenceNode().onEvent(cVar);
        }
        return false;
    }

    public void preProcessCssPercentProp(int i10, int i11, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "950873871")) {
            iSurgeon.surgeon$dispatch("950873871", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z10)});
            return;
        }
        if (this.nodeCssProperty == null) {
            return;
        }
        boolean z11 = AHEMeasureSpec.a(i10) == 1073741824;
        boolean z12 = AHEMeasureSpec.a(i11) == 1073741824;
        int iB = AHEMeasureSpec.b(i10);
        if (!z10) {
            iB = (iB - getParentWidget().getPaddingLeft()) - getParentWidget().getPaddingRight();
        }
        if (iB < 0) {
            iB = 0;
        }
        if (z11) {
            if (this.nodeCssProperty.g() != null && this.nodeCssProperty.g().b()) {
                this.layoutWidth = (int) this.nodeCssProperty.g().a(iB);
            }
            if (this.nodeCssProperty.d() != null && this.nodeCssProperty.d().b()) {
                setFlexRight((int) this.nodeCssProperty.d().a(iB));
            }
            if (this.nodeCssProperty.c() != null && this.nodeCssProperty.c().b()) {
                setFlexLeft((int) this.nodeCssProperty.c().a(iB));
            }
            if (this.nodeCssProperty.i() != null && this.nodeCssProperty.i().b()) {
                setMarginLeft((int) this.nodeCssProperty.i().a(iB));
            }
            if (this.nodeCssProperty.j() != null && this.nodeCssProperty.j().b()) {
                setMarginRight((int) this.nodeCssProperty.j().a(iB));
            }
            if (this.nodeCssProperty.k() != null && this.nodeCssProperty.k().b()) {
                setMarginTop((int) this.nodeCssProperty.k().a(iB));
            }
            if (this.nodeCssProperty.h() != null && this.nodeCssProperty.h().b()) {
                setMarginBottom((int) this.nodeCssProperty.h().a(iB));
            }
            if (this.nodeCssProperty.m() != null && this.nodeCssProperty.m().b()) {
                setPaddingLeft((int) this.nodeCssProperty.m().a(iB));
            }
            if (this.nodeCssProperty.n() != null && this.nodeCssProperty.n().b()) {
                setPaddingRight((int) this.nodeCssProperty.n().a(iB));
            }
            if (this.nodeCssProperty.o() != null && this.nodeCssProperty.o().b()) {
                setPaddingTop((int) this.nodeCssProperty.o().a(iB));
            }
            if (this.nodeCssProperty.l() != null && this.nodeCssProperty.l().b()) {
                setPaddingBottom((int) this.nodeCssProperty.l().a(iB));
            }
        }
        int iB2 = AHEMeasureSpec.b(i11);
        if (!z10) {
            iB2 = (iB2 - getParentWidget().getPaddingTop()) - getParentWidget().getPaddingBottom();
        }
        int i12 = iB2 >= 0 ? iB2 : 0;
        if (z12) {
            if (this.nodeCssProperty.f() != null && this.nodeCssProperty.f().b()) {
                this.layoutHeight = (int) this.nodeCssProperty.f().a(i12);
            }
            if (this.nodeCssProperty.b() != null && this.nodeCssProperty.b().b()) {
                setFlexBottom((int) this.nodeCssProperty.b().a(i12));
            }
            if (this.nodeCssProperty.e() == null || !this.nodeCssProperty.e().b()) {
                return;
            }
            setFlexTop((int) this.nodeCssProperty.e().a(i12));
        }
    }

    public void printTreeStructure() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1641121394")) {
            iSurgeon.surgeon$dispatch("-1641121394", new Object[]{this});
            return;
        }
        if (AHEngine.y()) {
            LinkedList linkedList = new LinkedList();
            StringBuilder sb2 = new StringBuilder("-----------输出树形结构--------------\n");
            linkedList.add(this);
            while (!linkedList.isEmpty()) {
                int size = linkedList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    AHEWidgetNode aHEWidgetNode = (AHEWidgetNode) linkedList.poll();
                    if (aHEWidgetNode != null) {
                        sb2.append("[");
                        sb2.append(aHEWidgetNode.getClass().getSimpleName());
                        sb2.append(": ");
                        sb2.append(aHEWidgetNode.autoId);
                        sb2.append("：");
                        sb2.append(System.identityHashCode(aHEWidgetNode));
                        sb2.append("] ");
                        List<AHEWidgetNode> itemWidgets = aHEWidgetNode instanceof AHEScrollLayoutBase ? ((AHEScrollLayoutBase) aHEWidgetNode).getItemWidgets() : aHEWidgetNode.getChildren();
                        if (itemWidgets != null) {
                            linkedList.addAll(itemWidgets);
                        }
                    }
                }
                sb2.append("\n");
            }
            b5.a.a(sb2.toString());
        }
    }

    public void processUserId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-861312961")) {
            iSurgeon.surgeon$dispatch("-861312961", new Object[]{this});
            return;
        }
        if (TextUtils.isEmpty(this.userId)) {
            return;
        }
        AHEWidgetNode aHEWidgetNodeQueryRootWidgetNode = queryRootWidgetNode();
        if (aHEWidgetNodeQueryRootWidgetNode instanceof AHELayout) {
            Map<String, WeakReference<AHEWidgetNode>> aHEUserIdMap = ((AHELayout) aHEWidgetNodeQueryRootWidgetNode).getAHEUserIdMap();
            WeakReference<AHEWidgetNode> weakReference = aHEUserIdMap.get(this.userId);
            if (weakReference == null || weakReference.get() == null) {
                aHEUserIdMap.put(this.userId, new WeakReference<>(this));
            }
        }
    }

    public void putAHEExecutingAnimation(String str, r0 r0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2131121468")) {
            iSurgeon.surgeon$dispatch("2131121468", new Object[]{this, str, r0Var});
            return;
        }
        if (this.aheAnimationExecutingMap == null) {
            this.aheAnimationExecutingMap = new HashMap();
        }
        this.aheAnimationExecutingMap.put(str, r0Var);
    }

    public void putBindingXExecutingSpec(k4.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1643826508")) {
            iSurgeon.surgeon$dispatch("-1643826508", new Object[]{this, dVar});
        } else {
            if (dVar == null || TextUtils.isEmpty(dVar.f14352a)) {
                return;
            }
            if (this.bindingXExecutingMap == null) {
                this.bindingXExecutingMap = new HashMap();
            }
            this.bindingXExecutingMap.put(dVar.f14352a, dVar);
        }
    }

    public AHEWidgetNode queryRootWidgetNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-324286550")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-324286550", new Object[]{this});
        }
        if (this.AHERootWidgetCache != null && m4.a.B(getAHERuntimeContext())) {
            return this.AHERootWidgetCache;
        }
        AHEWidgetNode aHEWidgetNode = this;
        while (aHEWidgetNode.getParentWidget() != null) {
            AHEWidgetNode parentWidget = aHEWidgetNode.getParentWidget();
            if (parentWidget instanceof AHETemplateWidgetNode) {
                return aHEWidgetNode;
            }
            aHEWidgetNode = parentWidget;
        }
        this.AHERootWidgetCache = aHEWidgetNode;
        return aHEWidgetNode;
    }

    public AHEWidgetNode queryWTByAutoId(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "308845563")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("308845563", new Object[]{this, Integer.valueOf(i10)});
        }
        if (this.autoId == i10) {
            return this;
        }
        if (getChildrenCount() <= 0) {
            return null;
        }
        Iterator<AHEWidgetNode> it = getChildren().iterator();
        while (it.hasNext()) {
            AHEWidgetNode aHEWidgetNodeQueryWTByAutoId = it.next().queryWTByAutoId(i10);
            if (aHEWidgetNodeQueryWTByAutoId != null) {
                return aHEWidgetNodeQueryWTByAutoId;
            }
        }
        return null;
    }

    public AHEWidgetNode queryWTByUserId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "165314242")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("165314242", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.equals(this.userId)) {
            return this;
        }
        if (getChildrenCount() > 0) {
            if (m4.a.B(getAHERuntimeContext()) && (this instanceof AHETemplateWidgetNode)) {
                Iterator<AHEWidgetNode> it = getChildren().iterator();
                while (it.hasNext()) {
                    AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserIdFromMap = it.next().queryWidgetNodeByUserIdFromMap(str, false);
                    if (aHEWidgetNodeQueryWidgetNodeByUserIdFromMap != null) {
                        return aHEWidgetNodeQueryWidgetNodeByUserIdFromMap;
                    }
                }
            } else {
                Iterator<AHEWidgetNode> it2 = getChildren().iterator();
                while (it2.hasNext()) {
                    AHEWidgetNode aHEWidgetNodeQueryWTByUserId = it2.next().queryWTByUserId(str);
                    if (aHEWidgetNodeQueryWTByUserId != null) {
                        return aHEWidgetNodeQueryWTByUserId;
                    }
                }
            }
        }
        return null;
    }

    public AHEWidgetNode queryWidgetNodeByAutoId(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1210285284") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1210285284", new Object[]{this, Integer.valueOf(i10)}) : queryRootWidgetNode().queryWTByAutoId(i10);
    }

    public AHEWidgetNode queryWidgetNodeByUserId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1308781817")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("1308781817", new Object[]{this, str});
        }
        if (!m4.a.B(getAHERuntimeContext())) {
            return queryRootWidgetNode().queryWTByUserId(str);
        }
        AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserIdFromMap = queryWidgetNodeByUserIdFromMap(str, true);
        if (aHEWidgetNodeQueryWidgetNodeByUserIdFromMap == null && AHEngine.y()) {
            b5.a.c(str + " queryWidgetNodeByUserId 没有找到");
        }
        return aHEWidgetNodeQueryWidgetNodeByUserIdFromMap;
    }

    public void removeAllChild() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1835669463")) {
            iSurgeon.surgeon$dispatch("1835669463", new Object[]{this});
            return;
        }
        List<AHEWidgetNode> list = this.children;
        if (list == null) {
            this.childrenCount = 0;
        } else {
            list.clear();
            this.childrenCount = 0;
        }
    }

    public void removeBindingXSpec(k4.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1276749915")) {
            iSurgeon.surgeon$dispatch("1276749915", new Object[]{this, dVar});
        } else {
            if (this.bindingXExecutingMap == null || dVar == null || TextUtils.isEmpty(dVar.f14352a)) {
                return;
            }
            this.bindingXExecutingMap.remove(dVar.f14352a);
        }
    }

    public final AHEWidgetNode removeChildAt(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-973911904")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-973911904", new Object[]{this, Integer.valueOf(i10)});
        }
        List<AHEWidgetNode> list = this.children;
        if (list == null) {
            return null;
        }
        if (i10 < list.size() && i10 >= 0) {
            this.childrenCount--;
            return this.children.remove(i10);
        }
        StringBuilder sbA = androidx.core.app.q.a(i10, "index: ", "  size: ");
        sbA.append(this.children.size());
        throw new IndexOutOfBoundsException(sbA.toString());
    }

    public void removeChildWithAutoId(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-986782921")) {
            iSurgeon.surgeon$dispatch("-986782921", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (this.children == null || this.childrenCount == 0) {
            return;
        }
        for (int i11 = 0; i11 < this.childrenCount; i11++) {
            if (this.children.get(i11).autoId == i10) {
                this.children.remove(i11);
                this.childrenCount--;
                return;
            }
        }
    }

    public void removeExecutingAHEAnimation(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1168485622")) {
            iSurgeon.surgeon$dispatch("-1168485622", new Object[]{this, str});
        } else {
            if (this.aheAnimationExecutingMap == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.aheAnimationExecutingMap.remove(str);
        }
    }

    public final void renderBackgroundImage(View view) {
        w wVarD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1178770827")) {
            iSurgeon.surgeon$dispatch("-1178770827", new Object[]{this, view});
            return;
        }
        if (view instanceof com.ahe.android.hybridengine.view.j) {
            com.ahe.android.hybridengine.view.j jVar = (com.ahe.android.hybridengine.view.j) view;
            String nodeBackgroundImageUrl = getNodeBackgroundImageUrl();
            if (TextUtils.isEmpty(nodeBackgroundImageUrl)) {
                jVar.setBackgroundImageBitmap(null);
                return;
            }
            if (this.nodeBackgroundImageProperty == null || (wVarD = com.ahe.android.hybridengine.j.d(getAHERuntimeContext())) == null || getAHERuntimeContext() == null || getAHERuntimeContext().q() == null || nodeBackgroundImageUrl.equals(jVar.getBackgroundImageUrl())) {
                return;
            }
            jVar.createBackgroundImageHandler(getNodeBackgroundImageProperty());
            wVarD.a(getAHERuntimeContext().q(), nodeBackgroundImageUrl, new a());
        }
    }

    public void renderTransformedProperty(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1569816552")) {
            iSurgeon.surgeon$dispatch("1569816552", new Object[]{this, view});
            return;
        }
        if (getTranslateX() != view.getTranslationX()) {
            view.setTranslationX(getTranslateX());
        }
        if (getTranslateY() != view.getTranslationY()) {
            view.setTranslationY(getTranslateY());
        }
        if (getRotationX() != view.getRotationX()) {
            view.setRotationX(getRotationX());
        }
        if (getRotationY() != view.getRotationY()) {
            view.setRotationY(getRotationY());
        }
        if (getRotationZ() != view.getRotation()) {
            view.setRotation(getRotationZ());
        }
        if (getScaleX() != view.getScaleX()) {
            view.setScaleX(getScaleX());
        }
        if (getScaleY() != view.getScaleY()) {
            view.setScaleY(getScaleY());
        }
    }

    public final void renderView(Context context) {
        boolean z10 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1559158285")) {
            iSurgeon.surgeon$dispatch("1559158285", new Object[]{this, context});
            return;
        }
        try {
            View realView = getRealView();
            if (realView == null) {
                return;
            }
            if ((this.privateFlags & 256) != 0) {
                setRealViewVisibility(realView, this.visibility);
                float alpha = realView.getAlpha();
                float f10 = this.alpha;
                if (alpha != f10) {
                    realView.setAlpha(f10);
                }
                if (getEnabled() != 1) {
                    z10 = false;
                }
                if (realView.isEnabled() != z10) {
                    realView.setEnabled(z10);
                }
                renderTransformedProperty(realView);
                setAccessibility(realView);
                AHEWidgetNode referenceNode = getReferenceNode();
                referenceNode.setBackground(realView);
                referenceNode.renderBackgroundImage(realView);
                referenceNode.onRenderView(context, realView);
                if (realView instanceof ViewGroup) {
                    realView.setLayoutDirection(getDirection());
                }
                referenceNode.setForceDark(realView);
            }
            this.privateFlags = (this.privateFlags & (-257)) | 512;
        } catch (Exception e10) {
            if (AHEngine.y()) {
                e10.printStackTrace();
            }
            AHERuntimeContext aHERuntimeContext = getAHERuntimeContext();
            if (aHERuntimeContext == null || aHERuntimeContext.f() == null) {
                return;
            }
            com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Render", "Pipeline_Detail_Render_Detail", 90002);
            aVar.f5163e = n4.a.a(e10);
            aHERuntimeContext.f().f5156c.add(aVar);
        }
    }

    public final void renderViewWithOptimize(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1415562640")) {
            iSurgeon.surgeon$dispatch("-1415562640", new Object[]{this, context});
            return;
        }
        try {
            View nativeView = getNativeView();
            if (nativeView == null) {
                return;
            }
            if (nativeView.getAlpha() != getAlpha()) {
                nativeView.setAlpha(getAlpha());
            }
            renderTransformedProperty(nativeView);
            setAccessibility(nativeView);
            setBackground(nativeView);
            renderBackgroundImage(nativeView);
            onRenderView(context, nativeView);
            if (nativeView instanceof ViewGroup) {
                nativeView.setLayoutDirection(getDirection());
            }
            setForceDark(nativeView);
        } catch (Exception e10) {
            n4.a.b(e10);
            AHERuntimeContext aHERuntimeContext = getAHERuntimeContext();
            if (aHERuntimeContext == null || aHERuntimeContext.f() == null) {
                return;
            }
            com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Render", "Pipeline_Detail_Render_Detail", 90002);
            aVar.f5163e = n4.a.a(e10);
            aHERuntimeContext.f().f5156c.add(aVar);
        }
    }

    public final void replaceChild(AHEWidgetNode aHEWidgetNode, int i10, AHEWidgetNode aHEWidgetNode2) {
        List<AHEWidgetNode> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1757809989")) {
            iSurgeon.surgeon$dispatch("-1757809989", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10), aHEWidgetNode2});
            return;
        }
        if (aHEWidgetNode == null || aHEWidgetNode == this || (list = this.children) == null || i10 >= list.size()) {
            return;
        }
        this.children.set(i10, aHEWidgetNode);
        aHEWidgetNode.parentWidget = this;
        AHERuntimeContext aHERuntimeContext = this.AHERuntimeContext;
        if (aHERuntimeContext != null) {
            aHEWidgetNode.AHERuntimeContext = aHERuntimeContext.l0(aHEWidgetNode, aHEWidgetNode2);
        }
    }

    public final void requestLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "402165947")) {
            iSurgeon.surgeon$dispatch("402165947", new Object[]{this});
        } else {
            requestLayout(false);
        }
    }

    public void sendBroadcastEvent(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "332930766")) {
            iSurgeon.surgeon$dispatch("332930766", new Object[]{this, cVar});
            return;
        }
        if (this.isEnableOptimize) {
            if (getVisibility() != 0) {
                return;
            }
            if (getNativeView() != null && isSelfResponseEvent()) {
                postEvent(cVar);
            }
            if (getChildrenCount() > 0) {
                for (AHEWidgetNode aHEWidgetNode : getChildren()) {
                    if (isChildResponseEvent()) {
                        aHEWidgetNode.sendBroadcastEvent(cVar);
                    }
                }
                return;
            }
            return;
        }
        if (cVar == null) {
            return;
        }
        if (getReferenceNode() != null && isSelfResponseEvent()) {
            postEvent(cVar);
        }
        if (getChildrenCount() > 0) {
            for (AHEWidgetNode aHEWidgetNode2 : getChildren()) {
                if (isChildResponseEvent()) {
                    aHEWidgetNode2.sendBroadcastEvent(cVar);
                }
            }
        }
    }

    public void setAHEAnimationExecutingMap(Map<String, r0> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1374186371")) {
            iSurgeon.surgeon$dispatch("1374186371", new Object[]{this, map});
        } else {
            this.aheAnimationExecutingMap = map;
        }
    }

    public void setAHEEventChains(com.ahe.android.hybridengine.eventchain.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "352824655")) {
            iSurgeon.surgeon$dispatch("352824655", new Object[]{this, iVar});
        } else {
            this.AHEEventChains = iVar;
        }
    }

    public void setAHEExprBytes(byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-767458111")) {
            iSurgeon.surgeon$dispatch("-767458111", new Object[]{this, bArr});
        } else {
            this.AHEExprBytes = bArr;
        }
    }

    public void setAHEParsedAnimationSpec(Map<String, AHEAnimationSpec> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1954748701")) {
            iSurgeon.surgeon$dispatch("-1954748701", new Object[]{this, map});
        } else {
            this.aheAnimationSpecMap = map;
        }
    }

    public void setAHERuntimeContext(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1016750577")) {
            iSurgeon.surgeon$dispatch("-1016750577", new Object[]{this, aHERuntimeContext});
        } else {
            this.AHERuntimeContext = aHERuntimeContext;
        }
    }

    public void setAccessibility(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-397743224")) {
            iSurgeon.surgeon$dispatch("-397743224", new Object[]{this, view});
            return;
        }
        int i10 = this.accessibility;
        if (i10 == -1 || i10 == 3) {
            return;
        }
        String str = this.accessibilityText;
        if (str != null) {
            view.setContentDescription(str);
        }
        int i11 = this.accessibility;
        if (i11 == 1) {
            view.setImportantForAccessibility(1);
            view.setFocusable(true);
        } else if (i11 == 2) {
            view.setImportantForAccessibility(4);
        } else {
            view.setImportantForAccessibility(2);
        }
    }

    public void setAccessibilityText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1068408487")) {
            iSurgeon.surgeon$dispatch("1068408487", new Object[]{this, str});
        } else {
            this.accessibilityText = str;
        }
    }

    public void setAlignSelf(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "74314460")) {
            iSurgeon.surgeon$dispatch("74314460", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setFlexPropertyBeforeCheck();
            this.nodeFlexProperty.f5799a = i10;
        }
    }

    public void setAlpha(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1800237318")) {
            iSurgeon.surgeon$dispatch("1800237318", new Object[]{this, Float.valueOf(f10)});
        } else {
            this.alpha = f10;
        }
    }

    public void setAnimation(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-464652962")) {
            iSurgeon.surgeon$dispatch("-464652962", new Object[]{this, str});
            return;
        }
        if (this.nodeConstantProperty == null) {
            this.nodeConstantProperty = new g();
        }
        this.nodeConstantProperty.f5792f = str;
    }

    public void setAutoId(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "551873595")) {
            iSurgeon.surgeon$dispatch("551873595", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.autoId = i10;
        }
    }

    public void setBackGroundColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1142350368")) {
            iSurgeon.surgeon$dispatch("-1142350368", new Object[]{this, Integer.valueOf(i10)});
        } else if (i10 != this.backGroundColor) {
            this.backGroundColor = i10;
            this.needSetBackground = true;
        }
    }

    public void setBackground(View view) {
        char c10;
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-83358322")) {
            iSurgeon.surgeon$dispatch("-83358322", new Object[]{this, view});
            return;
        }
        if (this.needSetBackground) {
            int iTryFetchDarkModeColor = tryFetchDarkModeColor("backgroundColor", 1, this.backGroundColor);
            int iTryFetchDarkModeColor2 = tryFetchDarkModeColor("borderColor", 2, getBorderColor());
            Drawable background = view.getBackground();
            int dashWidth = getDashWidth();
            int dashGap = getDashGap();
            int cornerRadius = getCornerRadius();
            int cornerRadiusLeftTop = getCornerRadiusLeftTop();
            int cornerRadiusRightBottom = getCornerRadiusRightBottom();
            int cornerRadiusLeftBottom = getCornerRadiusLeftBottom();
            int cornerRadiusRightTop = getCornerRadiusRightTop();
            int borderWidth = getBorderWidth();
            if (getBorderType() == 1) {
                if (dashWidth > -1 || AHEngine.p() == null) {
                    c10 = 1;
                } else {
                    c10 = 1;
                    dashWidth = o6.d.b(6.0f, AHEngine.p());
                }
                if (dashGap <= -1 && AHEngine.p() != null) {
                    dashGap = o6.d.b(4.0f, AHEngine.p());
                }
            } else {
                c10 = 1;
                dashWidth = 0;
                dashGap = 0;
            }
            if (background != null && (background instanceof GradientDrawable)) {
                GradientDrawable gradientDrawable = (GradientDrawable) background;
                gradientDrawable.setColor(iTryFetchDarkModeColor);
                if (cornerRadius > 0) {
                    gradientDrawable.setCornerRadius(cornerRadius);
                } else {
                    float f10 = cornerRadiusLeftTop;
                    float f11 = cornerRadiusRightTop;
                    float f12 = cornerRadiusRightBottom;
                    float f13 = cornerRadiusLeftBottom;
                    float[] fArr = new float[8];
                    fArr[0] = f10;
                    fArr[c10] = f10;
                    fArr[2] = f11;
                    fArr[3] = f11;
                    fArr[4] = f12;
                    fArr[5] = f12;
                    fArr[6] = f13;
                    fArr[7] = f13;
                    gradientDrawable.setCornerRadii(fArr);
                }
                if (borderWidth > 0 && iTryFetchDarkModeColor2 != 0) {
                    gradientDrawable.setStroke(borderWidth, iTryFetchDarkModeColor2, dashWidth, dashGap);
                } else if (borderWidth > 0 && iTryFetchDarkModeColor2 == 0) {
                    gradientDrawable.setStroke(0, 0, 0.0f, 0.0f);
                }
                d dVar = this.backgroundGradient;
                if (dVar == null || dVar.a() != 0) {
                    return;
                }
                gradientDrawable.setGradientType(this.backgroundGradient.a());
                gradientDrawable.setOrientation(this.backgroundGradient.c());
                gradientDrawable.setColors(this.backgroundGradient.b());
                return;
            }
            if (!hasCornerRadius() && iTryFetchDarkModeColor2 == 0 && borderWidth <= 0 && this.backgroundGradient == null) {
                view.setBackgroundColor(iTryFetchDarkModeColor);
                return;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            if (cornerRadius > 0) {
                gradientDrawable2.setCornerRadius(cornerRadius);
                i10 = 0;
            } else {
                float f14 = cornerRadiusLeftTop;
                float f15 = cornerRadiusRightTop;
                float f16 = cornerRadiusRightBottom;
                float f17 = cornerRadiusLeftBottom;
                float[] fArr2 = new float[8];
                i10 = 0;
                fArr2[0] = f14;
                fArr2[c10] = f14;
                fArr2[2] = f15;
                fArr2[3] = f15;
                fArr2[4] = f16;
                fArr2[5] = f16;
                fArr2[6] = f17;
                fArr2[7] = f17;
                gradientDrawable2.setCornerRadii(fArr2);
            }
            gradientDrawable2.setShape(i10);
            gradientDrawable2.setColor(iTryFetchDarkModeColor);
            if (borderWidth > 0 && iTryFetchDarkModeColor2 != 0) {
                gradientDrawable2.setStroke(borderWidth, iTryFetchDarkModeColor2, dashWidth, dashGap);
            } else if (borderWidth > 0 && iTryFetchDarkModeColor2 == 0) {
                gradientDrawable2.setStroke(0, 0, 0.0f, 0.0f);
            }
            d dVar2 = this.backgroundGradient;
            if (dVar2 != null && dVar2.a() == 0) {
                gradientDrawable2.setGradientType(this.backgroundGradient.a());
                gradientDrawable2.setOrientation(this.backgroundGradient.c());
                gradientDrawable2.setColors(this.backgroundGradient.b());
            }
            view.setBackground(gradientDrawable2);
        }
    }

    public void setBackgroundGradient(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "263202796")) {
            iSurgeon.surgeon$dispatch("263202796", new Object[]{this, dVar});
        } else {
            this.backgroundGradient = dVar;
        }
    }

    public void setBindingXExecutingMap(Map<String, k4.d> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1845498544")) {
            iSurgeon.surgeon$dispatch("1845498544", new Object[]{this, map});
        } else {
            this.bindingXExecutingMap = map;
        }
    }

    public void setBindingXSpecMap(Map<String, k4.d> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1077482917")) {
            iSurgeon.surgeon$dispatch("-1077482917", new Object[]{this, map});
        } else {
            this.bindingXSpecMap = map;
        }
    }

    public void setBorderColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2081584318")) {
            iSurgeon.surgeon$dispatch("-2081584318", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        setNodeBorderBeforeCheck();
        e eVar = this.nodeBorderProperty;
        if (i10 != eVar.f5744b) {
            eVar.f5744b = i10;
            this.needSetBackground = true;
        }
    }

    public void setBorderType(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-115933417")) {
            iSurgeon.surgeon$dispatch("-115933417", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        setNodeBorderBeforeCheck();
        e eVar = this.nodeBorderProperty;
        if (i10 != eVar.f5745c) {
            eVar.f5745c = i10;
            this.needSetBackground = true;
        }
    }

    public void setBorderWidth(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "180920357")) {
            iSurgeon.surgeon$dispatch("180920357", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        setNodeBorderBeforeCheck();
        e eVar = this.nodeBorderProperty;
        if (eVar.f5743a != i10) {
            eVar.f5743a = i10;
            this.needSetBackground = true;
        }
    }

    public void setBottom(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-446044484")) {
            iSurgeon.surgeon$dispatch("-446044484", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeFrameBeforeCheck();
            this.nodeFrameProperty.f5811d = i10;
        }
    }

    public void setCSSPropertyBeforeCheck() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2044985057")) {
            iSurgeon.surgeon$dispatch("2044985057", new Object[]{this});
            return;
        }
        if (this.nodeCssProperty == null) {
            this.nodeCssProperty = new f();
            setStatInPropertyDeepCloneFlag(2048);
        } else {
            if (getStatInPropertyDeepCloneFlag(2048)) {
                return;
            }
            this.nodeCssProperty = this.nodeCssProperty.a();
            setStatInPropertyDeepCloneFlag(2048);
        }
    }

    public void setChanged(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1933519056")) {
            iSurgeon.surgeon$dispatch("-1933519056", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isStateChanged = z10;
        }
    }

    public void setChildGravity(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1987766371")) {
            iSurgeon.surgeon$dispatch("1987766371", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.childGravity = i10;
        }
    }

    public void setCodeMap(AHELongSparseArray<o4.g> aHELongSparseArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "171549473")) {
            iSurgeon.surgeon$dispatch("171549473", new Object[]{this, aHELongSparseArray});
            return;
        }
        if (this.nodeConstantProperty == null) {
            this.nodeConstantProperty = new g();
        }
        this.nodeConstantProperty.f5791e = aHELongSparseArray;
    }

    public void setCornerRadius(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-305815656")) {
            iSurgeon.surgeon$dispatch("-305815656", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        setNodeCornerBeforeCheck();
        h hVar = this.nodeCornerProperty;
        if (hVar.f5794a != i10) {
            hVar.f5794a = i10;
            this.needSetBackground = true;
        }
    }

    public void setCornerRadiusLeftBottom(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-496034998")) {
            iSurgeon.surgeon$dispatch("-496034998", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeCornerBeforeCheck();
            this.nodeCornerProperty.f5797d = i10;
        }
    }

    public void setCornerRadiusLeftTop(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-884848078")) {
            iSurgeon.surgeon$dispatch("-884848078", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeCornerBeforeCheck();
            this.nodeCornerProperty.f5795b = i10;
        }
    }

    public void setCornerRadiusRightBottom(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-296634805")) {
            iSurgeon.surgeon$dispatch("-296634805", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeCornerBeforeCheck();
            this.nodeCornerProperty.f5798e = i10;
        }
    }

    public void setCornerRadiusRightTop(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1981253935")) {
            iSurgeon.surgeon$dispatch("-1981253935", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeCornerBeforeCheck();
            this.nodeCornerProperty.f5796c = i10;
        }
    }

    public void setCssFlexBottom(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1909410469")) {
            iSurgeon.surgeon$dispatch("-1909410469", new Object[]{this, str});
        } else {
            setCSSPropertyBeforeCheck();
            this.nodeCssProperty.q(str);
        }
    }

    public void setCssFlexLeft(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1374957247")) {
            iSurgeon.surgeon$dispatch("1374957247", new Object[]{this, str});
        } else {
            setCSSPropertyBeforeCheck();
            this.nodeCssProperty.r(str);
        }
    }

    public void setCssFlexRight(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2044912604")) {
            iSurgeon.surgeon$dispatch("2044912604", new Object[]{this, str});
        } else {
            setCSSPropertyBeforeCheck();
            this.nodeCssProperty.s(str);
        }
    }

    public void setCssFlexTop(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1698110595")) {
            iSurgeon.surgeon$dispatch("1698110595", new Object[]{this, str});
        } else {
            setCSSPropertyBeforeCheck();
            this.nodeCssProperty.t(str);
        }
    }

    public void setCssLayoutHeight(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-251713010")) {
            iSurgeon.surgeon$dispatch("-251713010", new Object[]{this, str});
        } else {
            setCSSPropertyBeforeCheck();
            this.nodeCssProperty.u(str);
        }
    }

    public void setCssLayoutWidth(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "638340707")) {
            iSurgeon.surgeon$dispatch("638340707", new Object[]{this, str});
        } else {
            setCSSPropertyBeforeCheck();
            this.nodeCssProperty.v(str);
        }
    }

    public void setCssMarginBottom(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-790581626")) {
            iSurgeon.surgeon$dispatch("-790581626", new Object[]{this, str});
        } else {
            setCSSPropertyBeforeCheck();
            this.nodeCssProperty.w(str);
        }
    }

    public void setCssMarginLeft(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1810467158")) {
            iSurgeon.surgeon$dispatch("-1810467158", new Object[]{this, str});
        } else {
            setCSSPropertyBeforeCheck();
            this.nodeCssProperty.x(str);
        }
    }

    public void setCssMarginRight(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2081003857")) {
            iSurgeon.surgeon$dispatch("2081003857", new Object[]{this, str});
        } else {
            setCSSPropertyBeforeCheck();
            this.nodeCssProperty.y(str);
        }
    }

    public void setCssMarginTop(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "486976312")) {
            iSurgeon.surgeon$dispatch("486976312", new Object[]{this, str});
        } else {
            setCSSPropertyBeforeCheck();
            this.nodeCssProperty.z(str);
        }
    }

    public void setCssPaddingBottom(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-981815933")) {
            iSurgeon.surgeon$dispatch("-981815933", new Object[]{this, str});
        } else {
            setCSSPropertyBeforeCheck();
            this.nodeCssProperty.A(str);
        }
    }

    public void setCssPaddingLeft(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "808325351")) {
            iSurgeon.surgeon$dispatch("808325351", new Object[]{this, str});
        } else {
            setCSSPropertyBeforeCheck();
            this.nodeCssProperty.B(str);
        }
    }

    public void setCssPaddingRight(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1659193012")) {
            iSurgeon.surgeon$dispatch("1659193012", new Object[]{this, str});
        } else {
            setCSSPropertyBeforeCheck();
            this.nodeCssProperty.C(str);
        }
    }

    public void setCssPaddingTop(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1956926811")) {
            iSurgeon.surgeon$dispatch("1956926811", new Object[]{this, str});
        } else {
            setCSSPropertyBeforeCheck();
            this.nodeCssProperty.D(str);
        }
    }

    public void setCssStyleSheet(n5.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1594924008")) {
            iSurgeon.surgeon$dispatch("-1594924008", new Object[]{this, eVar});
        } else {
            this.cssStyleSheet = eVar;
        }
    }

    public void setDarkModeColorMap(HashMap<String, Integer> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "531039315")) {
            iSurgeon.surgeon$dispatch("531039315", new Object[]{this, map});
        } else {
            setNodeLowFrequencyPropertyBeforeCheck();
            this.nodeLowFrequencyProperty.f5825j = map;
        }
    }

    public void setDashGap(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-835042673")) {
            iSurgeon.surgeon$dispatch("-835042673", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeBorderBeforeCheck();
            this.nodeBorderProperty.f5747e = i10;
        }
    }

    public void setDashWidth(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1264717121")) {
            iSurgeon.surgeon$dispatch("-1264717121", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeBorderBeforeCheck();
            this.nodeBorderProperty.f5746d = i10;
        }
    }

    public void setDataParsersExprNode(AHELongSparseArray<o4.g> aHELongSparseArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-5439021")) {
            iSurgeon.surgeon$dispatch("-5439021", new Object[]{this, aHELongSparseArray});
            return;
        }
        if (this.nodeConstantProperty == null) {
            this.nodeConstantProperty = new g();
        }
        this.nodeConstantProperty.f5789c = aHELongSparseArray;
    }

    public void setDirection(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-359156886")) {
            iSurgeon.surgeon$dispatch("-359156886", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.direction = i10;
        }
    }

    public void setDisableDarkMode(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-772691395")) {
            iSurgeon.surgeon$dispatch("-772691395", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            setNodeLowFrequencyPropertyBeforeCheck();
            this.nodeLowFrequencyProperty.f5826k = z10;
        }
    }

    public void setDoubleAttribute(long j10, double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-117406361")) {
            iSurgeon.surgeon$dispatch("-117406361", new Object[]{this, Long.valueOf(j10), Double.valueOf(d10)});
            return;
        }
        if (10439708918555150L == j10) {
            setWeight(d10);
            return;
        }
        if (16887479372907L == j10 || 5176775671435587840L == j10) {
            this.alpha = (float) d10;
            return;
        }
        if (2636217223562980438L == j10) {
            setFlexGrow(d10);
        } else if (4664275987693004328L == j10) {
            setFlexShrink(d10);
        } else {
            onSetDoubleAttribute(j10, d10);
        }
    }

    public void setEnableOptimize(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-820055966")) {
            iSurgeon.surgeon$dispatch("-820055966", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isEnableOptimize = z10;
        }
    }

    public void setEnabled(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1707888276")) {
            iSurgeon.surgeon$dispatch("-1707888276", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeLowFrequencyPropertyBeforeCheck();
            this.nodeLowFrequencyProperty.f5818c = i10;
        }
    }

    public void setEnumMap(AHELongSparseArray<Map<String, Integer>> aHELongSparseArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-170732403")) {
            iSurgeon.surgeon$dispatch("-170732403", new Object[]{this, aHELongSparseArray});
            return;
        }
        if (this.nodeConstantProperty == null) {
            this.nodeConstantProperty = new g();
        }
        this.nodeConstantProperty.f5790d = aHELongSparseArray;
    }

    public void setEventHandlersExprNode(AHELongSparseArray<o4.g> aHELongSparseArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1001646516")) {
            iSurgeon.surgeon$dispatch("-1001646516", new Object[]{this, aHELongSparseArray});
            return;
        }
        if (this.nodeConstantProperty == null) {
            this.nodeConstantProperty = new g();
        }
        this.nodeConstantProperty.f5788b = aHELongSparseArray;
    }

    public void setEventResponseMode(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "523407529")) {
            iSurgeon.surgeon$dispatch("523407529", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeLowFrequencyPropertyBeforeCheck();
            this.nodeLowFrequencyProperty.f5822g = i10;
        }
    }

    public void setFlatten(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1008316032")) {
            iSurgeon.surgeon$dispatch("1008316032", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isFlatten = z10;
        }
    }

    public void setFlexBasis(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1526198096")) {
            iSurgeon.surgeon$dispatch("-1526198096", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setFlexPropertyBeforeCheck();
            this.nodeFlexProperty.f5800b = i10;
        }
    }

    public void setFlexBottom(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1033357803")) {
            iSurgeon.surgeon$dispatch("-1033357803", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setFlexPropertyBeforeCheck();
            this.nodeFlexProperty.f5807i = i10;
        }
    }

    public void setFlexGrow(double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-597196744")) {
            iSurgeon.surgeon$dispatch("-597196744", new Object[]{this, Double.valueOf(d10)});
        } else {
            setFlexPropertyBeforeCheck();
            this.nodeFlexProperty.f5801c = d10;
        }
    }

    public void setFlexLeft(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "613846257")) {
            iSurgeon.surgeon$dispatch("613846257", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setFlexPropertyBeforeCheck();
            this.nodeFlexProperty.f5804f = i10;
        }
    }

    public void setFlexPropertyBeforeCheck() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1682942077")) {
            iSurgeon.surgeon$dispatch("1682942077", new Object[]{this});
            return;
        }
        if (this.nodeFlexProperty == null) {
            this.nodeFlexProperty = new i();
            setStatInPropertyDeepCloneFlag(512);
        } else {
            if (getStatInPropertyDeepCloneFlag(512)) {
                return;
            }
            this.nodeFlexProperty = this.nodeFlexProperty.a();
            setStatInPropertyDeepCloneFlag(512);
        }
    }

    public void setFlexRight(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1410932850")) {
            iSurgeon.surgeon$dispatch("-1410932850", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setFlexPropertyBeforeCheck();
            this.nodeFlexProperty.f5806h = i10;
        }
    }

    public void setFlexShrink(double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-705581010")) {
            iSurgeon.surgeon$dispatch("-705581010", new Object[]{this, Double.valueOf(d10)});
        } else {
            setFlexPropertyBeforeCheck();
            this.nodeFlexProperty.f5802d = d10;
        }
    }

    public void setFlexTop(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1592452281")) {
            iSurgeon.surgeon$dispatch("-1592452281", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setFlexPropertyBeforeCheck();
            this.nodeFlexProperty.f5805g = i10;
        }
    }

    public void setForceDark(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1365321349")) {
            iSurgeon.surgeon$dispatch("-1365321349", new Object[]{this, view});
            return;
        }
        if (AHEDarkModeCenter.c() && AHEDarkModeCenter.b()) {
            if (isDisableDarkMode()) {
                AHEDarkModeCenter.a(view);
            } else if (extraHandleDark() || this.hasHandleDark) {
                AHEDarkModeCenter.a(view);
            }
        }
    }

    public boolean setFrame(int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-936248625")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-936248625", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)})).booleanValue();
        }
        if (getLeft() == i10 && getRight() == i12 && getTop() == i11 && getBottom() == i13) {
            return false;
        }
        setLeft(i10);
        setTop(i11);
        setRight(i12);
        setBottom(i13);
        return true;
    }

    public final void setIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2118167140")) {
            iSurgeon.surgeon$dispatch("2118167140", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (20052926345925L == j10) {
            this.layoutWidth = i10;
            this.layoutParamsChangeFlag |= 1;
            return;
        }
        if (9346582897824575L == j10) {
            this.layoutHeight = i10;
            this.layoutParamsChangeFlag |= 1;
            return;
        }
        if (-916628110244908525L == j10) {
            setMarginLeft(i10);
            this.layoutParamsChangeFlag |= 1;
            return;
        }
        if (-4674119579031497081L == j10) {
            setMarginRight(i10);
            this.layoutParamsChangeFlag |= 1;
            return;
        }
        if (-2641581645694792774L == j10) {
            setMarginTop(i10);
            this.layoutParamsChangeFlag |= 1;
            return;
        }
        if (6506044224063169535L == j10) {
            setMarginBottom(i10);
            this.layoutParamsChangeFlag |= 1;
            return;
        }
        if (-378913133726214547L == j10) {
            setPaddingLeft(i10);
            this.layoutParamsChangeFlag |= 1;
            return;
        }
        if (3229586316762092001L == j10) {
            setPaddingRight(i10);
            this.layoutParamsChangeFlag |= 1;
            return;
        }
        if (-2632461973017864940L == j10) {
            setPaddingTop(i10);
            this.layoutParamsChangeFlag |= 1;
            return;
        }
        if (-4745829179314597287L == j10) {
            setPaddingBottom(i10);
            this.layoutParamsChangeFlag |= 1;
            return;
        }
        if (4879707785646574221L == j10 && i10 >= 0 && i10 <= 8) {
            this.layoutGravity = i10;
            this.propertyInitFlag |= 1;
            this.layoutParamsChangeFlag |= 1;
            return;
        }
        if (-3218010051991756042L == j10 && i10 >= 0 && i10 <= 8) {
            this.childGravity = i10;
            this.layoutParamsChangeFlag |= 1;
            return;
        }
        if (7504432960089273802L == j10 && (i10 == 0 || i10 == 1)) {
            setDirection(i10);
            return;
        }
        if (4766907296850046077L == j10) {
            int i11 = i10 != 0 ? 0 : 2;
            if (this.isEnableOptimize) {
                setRealVisibility(i11);
                return;
            } else {
                this.visibility = i11;
                return;
            }
        }
        if (5802348655878590802L == j10 && (i10 == 0 || i10 == 1 || i10 == 2)) {
            if (this.isEnableOptimize) {
                setRealVisibility(i10);
                return;
            } else {
                this.visibility = i10;
                return;
            }
        }
        if (AHEImageSpanWidgetNode.DXIMAGESPAN_CORNERRADIUS == j10 || -2948204128591846670L == j10) {
            setCornerRadius(i10);
            this.needSetBackground = true;
            return;
        }
        if (-7043958449911898942L == j10 || 2980284051752352695L == j10) {
            setCornerRadiusLeftTop(i10);
            this.needSetBackground = true;
            return;
        }
        if (8679583519247168310L == j10 || -4103658299526665429L == j10) {
            setCornerRadiusRightTop(i10);
            this.needSetBackground = true;
            return;
        }
        if (-3738348576243028217L == j10 || -3892911059157178372L == j10) {
            setCornerRadiusLeftBottom(i10);
            this.needSetBackground = true;
            return;
        }
        if (1691221861925381243L == j10 || 6933379898717085552L == j10) {
            setCornerRadiusRightBottom(i10);
            this.needSetBackground = true;
            return;
        }
        if (-8019934667170236535L == j10) {
            setBorderWidth(i10);
            this.needSetBackground = true;
            return;
        }
        if (-8020113231441560440L == j10) {
            setBorderColor(i10);
            this.needSetBackground = true;
            return;
        }
        if (1844153004063100714L == j10 || -8019970036549487974L == j10) {
            setBorderType(i10);
            this.needSetBackground = true;
            return;
        }
        if (3657130712798351885L == j10) {
            setDashWidth(i10);
            return;
        }
        if (5384687760714897699L == j10) {
            setDashGap(i10);
            return;
        }
        if (-6716070147120443019L == j10) {
            this.accessibility = i10;
            return;
        }
        if (-2819959685970048978L == j10 || j10 == 1220053796130205994L) {
            this.backGroundColor = i10;
            this.needSetBackground = true;
            return;
        }
        if (4804789929613330386L == j10) {
            setEnabled(i10);
            return;
        }
        if (2051502660558186662L == j10) {
            setMinHeight(i10);
            return;
        }
        if (j10 == 3998176004939777025L) {
            setSoftwareRender(i10 != 0);
            return;
        }
        if (4694181495334893900L == j10) {
            setMinWidth(i10);
            return;
        }
        if (j10 == -8044124925891189930L) {
            setNodeLowFrequencyPropertyBeforeCheck();
            this.nodeLowFrequencyProperty.f5819d = i10 == 1;
            return;
        }
        if (j10 == -6579663421190292502L) {
            setDisableDarkMode(i10 != 0);
            return;
        }
        if (j10 == -5241271604340946425L) {
            setEventResponseMode(i10);
            return;
        }
        if (j10 == 9037937761546515694L) {
            setNodeLowFrequencyPropertyBeforeCheck();
            this.nodeLowFrequencyProperty.f5817b = i10 == 1;
            return;
        }
        if (j10 == -2817675732515616735L) {
            setNodeBackgroundImageWidth(i10);
            return;
        }
        if (j10 == -2817675732516108270L) {
            setNodeBackgroundImageHeight(i10);
            return;
        }
        if (j10 == -3064004544503761273L) {
            setNodeBackgroundImagePosition(i10);
            return;
        }
        if (j10 == -1235985733298492258L) {
            setAlignSelf(i10);
            return;
        }
        if (-2219625490784387926L == j10) {
            setFlexBasis(i10);
            return;
        }
        if (AHEOverlayWidgetNode.AHEOVERLAY_POSITION == j10) {
            setPositionType(i10);
            return;
        }
        if (35869417631L == j10) {
            setFlexLeft(i10);
            return;
        }
        if (19333125167235L == j10) {
            setFlexRight(i10);
            return;
        }
        if (527526918 == j10) {
            setFlexTop(i10);
            return;
        }
        if (8912180288054875L == j10) {
            setFlexBottom(i10);
        } else if (1247837402730393944L == j10) {
            this.clickInterval = i10;
        } else {
            onSetIntAttribute(j10, i10);
        }
    }

    public void setLastAutoId(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "563670513")) {
            iSurgeon.surgeon$dispatch("563670513", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.lastAutoId = i10;
        }
    }

    public void setLayoutGravity(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2124536145")) {
            iSurgeon.surgeon$dispatch("-2124536145", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.layoutGravity = i10;
            this.propertyInitFlag |= 1;
        }
    }

    public void setLayoutHeight(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "635970")) {
            iSurgeon.surgeon$dispatch("635970", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.layoutHeight = i10;
        }
    }

    public void setLayoutWidth(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1146033895")) {
            iSurgeon.surgeon$dispatch("1146033895", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.layoutWidth = i10;
        }
    }

    public void setLeft(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-976602280")) {
            iSurgeon.surgeon$dispatch("-976602280", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeFrameBeforeCheck();
            this.nodeFrameProperty.f5808a = i10;
        }
    }

    public void setListAttribute(long j10, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1008123506")) {
            iSurgeon.surgeon$dispatch("1008123506", new Object[]{this, Long.valueOf(j10), jSONArray});
        } else {
            onSetListAttribute(j10, jSONArray);
        }
    }

    public void setLongAttribute(long j10, long j11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-702608360")) {
            iSurgeon.surgeon$dispatch("-702608360", new Object[]{this, Long.valueOf(j10), Long.valueOf(j11)});
        } else {
            onSetLongAttribute(j10, j11);
        }
    }

    public void setMapAttribute(long j10, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "772031742")) {
            iSurgeon.surgeon$dispatch("772031742", new Object[]{this, Long.valueOf(j10), jSONObject});
        } else {
            onSetMapAttribute(j10, jSONObject);
        }
    }

    public void setMarginBottom(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1448881974")) {
            iSurgeon.surgeon$dispatch("-1448881974", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeMarginBeforeCheck();
            this.nodeMarginProperty.f5830d = i10;
        }
    }

    public void setMarginLeft(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1878216934")) {
            iSurgeon.surgeon$dispatch("1878216934", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeMarginBeforeCheck();
            this.nodeMarginProperty.f5827a = i10;
        }
    }

    public void setMarginRight(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-870147527")) {
            iSurgeon.surgeon$dispatch("-870147527", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeMarginBeforeCheck();
            this.nodeMarginProperty.f5829c = i10;
        }
    }

    public void setMarginTop(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1413118798")) {
            iSurgeon.surgeon$dispatch("-1413118798", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeMarginBeforeCheck();
            this.nodeMarginProperty.f5828b = i10;
        }
    }

    public final void setMeasuredDimension(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "171363512")) {
            iSurgeon.surgeon$dispatch("171363512", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        setNodeFrameBeforeCheck();
        j jVar = this.nodeFrameProperty;
        jVar.f5812e = i10;
        jVar.f5813f = i11;
    }

    public void setMinHeight(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1983877884")) {
            iSurgeon.surgeon$dispatch("-1983877884", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeLowFrequencyPropertyBeforeCheck();
            this.nodeLowFrequencyProperty.f5820e = i10;
        }
    }

    public void setMinWidth(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1134739995")) {
            iSurgeon.surgeon$dispatch("-1134739995", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeLowFrequencyPropertyBeforeCheck();
            this.nodeLowFrequencyProperty.f5821f = i10;
        }
    }

    public void setNeedLayout(AHEWidgetRefreshOption aHEWidgetRefreshOption) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "318575642")) {
            iSurgeon.surgeon$dispatch("318575642", new Object[]{this, aHEWidgetRefreshOption});
            return;
        }
        if (this.isEnableOptimize) {
            getAHERuntimeContext().M().m(this.viewContainer, this);
            return;
        }
        if (aHEWidgetRefreshOption == null) {
            aHEWidgetRefreshOption = new AHEWidgetRefreshOption();
        }
        setStatFlag(AHE_WIDGET_NODE_FORCE_LAYOUT);
        setStatFlag(4);
        unsetStatFlag(8);
        unsetStatFlag(32);
        if (aHEWidgetRefreshOption.b()) {
            bindChildrenMeasureFlag(aHEWidgetRefreshOption);
        }
        AHEWidgetNode aHEWidgetNode = this.parentWidget;
        if (aHEWidgetNode != null) {
            aHEWidgetNode.bindParentMeasureFlag(false, aHEWidgetRefreshOption.c());
        } else {
            sendPartMeasureLayoutEvent(aHEWidgetRefreshOption.c());
        }
    }

    public final void setNeedParse() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1694679621")) {
            iSurgeon.surgeon$dispatch("-1694679621", new Object[]{this});
            return;
        }
        if (this.isEnableOptimize) {
            getAHERuntimeContext().M().m(this.viewContainer, this);
            return;
        }
        this.privateFlags = 1 | (this.privateFlags & (-3));
        AHEWidgetNode aHEWidgetNode = this.parentWidget;
        if (aHEWidgetNode instanceof AHERecyclerLayout) {
            ((AHERecyclerLayout) aHEWidgetNode).updateCurrent(this);
        }
        AHEWidgetNode aHEWidgetNode2 = this.parentWidget;
        if (aHEWidgetNode2 != null) {
            aHEWidgetNode2.setNeedParse();
            return;
        }
        AHERuntimeContext aHERuntimeContext = getAHERuntimeContext();
        if (aHERuntimeContext == null) {
            return;
        }
        d0 d0VarJ = aHERuntimeContext.j();
        j6.b bVarD = aHERuntimeContext.d();
        if (d0VarJ == null || bVarD == null) {
            return;
        }
        com.ahe.android.hybridengine.u uVarI = d0VarJ.i();
        if (uVarI != null) {
            uVarI.j(aHERuntimeContext.n());
        }
        j6.c cVar = new j6.c();
        cVar.f14213c = 2;
        cVar.f14208a = this;
        bVarD.c(cVar);
    }

    public final void setNeedRender(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-35421406")) {
            iSurgeon.surgeon$dispatch("-35421406", new Object[]{this, context});
        } else {
            this.privateFlags |= 256;
            renderView(context);
        }
    }

    public void setNeedSetBackground(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-81809546")) {
            iSurgeon.surgeon$dispatch("-81809546", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.needSetBackground = z10;
        }
    }

    public void setNodeAnimationBeforeCheck() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1469008693")) {
            iSurgeon.surgeon$dispatch("-1469008693", new Object[]{this});
            return;
        }
        if (this.nodeAnimationProperty == null) {
            this.nodeAnimationProperty = new com.ahe.android.hybridengine.widget.c();
            setStatInPropertyDeepCloneFlag(256);
        } else {
            if (getStatInPropertyDeepCloneFlag(256)) {
                return;
            }
            this.nodeAnimationProperty = this.nodeAnimationProperty.a();
            setStatInPropertyDeepCloneFlag(256);
        }
    }

    public void setNodeBackgroundImageHeight(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1876125731")) {
            iSurgeon.surgeon$dispatch("-1876125731", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeBackgroundImagePropertyBeforeCheck();
            this.nodeBackgroundImageProperty.f5740c = i10;
        }
    }

    public void setNodeBackgroundImagePosition(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "220458207")) {
            iSurgeon.surgeon$dispatch("220458207", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeBackgroundImagePropertyBeforeCheck();
            this.nodeBackgroundImageProperty.f5741d = i10;
        }
    }

    public void setNodeBackgroundImagePropertyBeforeCheck() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1884151991")) {
            iSurgeon.surgeon$dispatch("-1884151991", new Object[]{this});
            return;
        }
        if (this.nodeBackgroundImageProperty == null) {
            this.nodeBackgroundImageProperty = new com.ahe.android.hybridengine.widget.d();
            setStatInPropertyDeepCloneFlag(1024);
        } else {
            if (getStatInPropertyDeepCloneFlag(1024)) {
                return;
            }
            this.nodeBackgroundImageProperty = this.nodeBackgroundImageProperty.a();
            setStatInPropertyDeepCloneFlag(1024);
        }
    }

    public void setNodeBackgroundImageSize(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1973071978")) {
            iSurgeon.surgeon$dispatch("-1973071978", new Object[]{this, str});
        } else {
            setNodeBackgroundImagePropertyBeforeCheck();
            this.nodeBackgroundImageProperty.f5742e = str;
        }
    }

    public void setNodeBackgroundImageUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1014298104")) {
            iSurgeon.surgeon$dispatch("1014298104", new Object[]{this, str});
        } else {
            setNodeBackgroundImagePropertyBeforeCheck();
            this.nodeBackgroundImageProperty.g(str);
        }
    }

    public void setNodeBackgroundImageWidth(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2101095444")) {
            iSurgeon.surgeon$dispatch("-2101095444", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeBackgroundImagePropertyBeforeCheck();
            this.nodeBackgroundImageProperty.f5739b = i10;
        }
    }

    public void setNodeBorderBeforeCheck() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "153307421")) {
            iSurgeon.surgeon$dispatch("153307421", new Object[]{this});
            return;
        }
        if (this.nodeBorderProperty == null) {
            this.nodeBorderProperty = new e();
            setStatInPropertyDeepCloneFlag(16);
        } else {
            if (getStatInPropertyDeepCloneFlag(16)) {
                return;
            }
            this.nodeBorderProperty = this.nodeBorderProperty.a();
            setStatInPropertyDeepCloneFlag(16);
        }
    }

    public void setNodeCSSDynamicProperty(androidx.collection.e<n5.c.a> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "174797072")) {
            iSurgeon.surgeon$dispatch("174797072", new Object[]{this, eVar});
            return;
        }
        if (this.effectiveNodeStyle == null) {
            this.effectiveNodeStyle = new r();
        }
        this.effectiveNodeStyle.f5840b = eVar;
    }

    public void setNodeCornerBeforeCheck() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "392678278")) {
            iSurgeon.surgeon$dispatch("392678278", new Object[]{this});
            return;
        }
        if (this.nodeCornerProperty == null) {
            this.nodeCornerProperty = new h();
            setStatInPropertyDeepCloneFlag(8);
        } else {
            if (getStatInPropertyDeepCloneFlag(8)) {
                return;
            }
            this.nodeCornerProperty = this.nodeCornerProperty.a();
            setStatInPropertyDeepCloneFlag(8);
        }
    }

    public void setNodeFrameBeforeCheck() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1924236172")) {
            iSurgeon.surgeon$dispatch("-1924236172", new Object[]{this});
            return;
        }
        if (this.nodeFrameProperty == null) {
            this.nodeFrameProperty = new j();
            setStatInPropertyDeepCloneFlag(128);
        } else {
            if (getStatInPropertyDeepCloneFlag(128)) {
                return;
            }
            this.nodeFrameProperty = this.nodeFrameProperty.a();
            setStatInPropertyDeepCloneFlag(128);
        }
    }

    public void setNodeLowFrequencyPropertyBeforeCheck() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-436598578")) {
            iSurgeon.surgeon$dispatch("-436598578", new Object[]{this});
            return;
        }
        if (this.nodeLowFrequencyProperty == null) {
            this.nodeLowFrequencyProperty = new k();
            setStatInPropertyDeepCloneFlag(4);
        } else {
            if (getStatInPropertyDeepCloneFlag(4)) {
                return;
            }
            this.nodeLowFrequencyProperty = this.nodeLowFrequencyProperty.a();
            setStatInPropertyDeepCloneFlag(4);
        }
    }

    public void setNodeMarginBeforeCheck() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-828535009")) {
            iSurgeon.surgeon$dispatch("-828535009", new Object[]{this});
            return;
        }
        if (this.nodeMarginProperty == null) {
            this.nodeMarginProperty = new l();
            setStatInPropertyDeepCloneFlag(2);
        } else {
            if (getStatInPropertyDeepCloneFlag(2)) {
                return;
            }
            this.nodeMarginProperty = this.nodeMarginProperty.a();
            setStatInPropertyDeepCloneFlag(2);
        }
    }

    public final void setObjAttribute(long j10, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "144609427")) {
            iSurgeon.surgeon$dispatch("144609427", new Object[]{this, Long.valueOf(j10), obj});
            return;
        }
        if (obj == null) {
            return;
        }
        if (j10 == 3436950829494956384L || j10 == 1220053796130205994L) {
            this.backgroundGradient = (d) obj;
            this.needSetBackground = true;
        } else if (j10 == -396946557348092076L) {
            setDarkModeColorMap((HashMap) obj);
        } else {
            onSetObjAttribute(j10, obj);
        }
    }

    public void setOldHeightMeasureSpec(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-882548100")) {
            iSurgeon.surgeon$dispatch("-882548100", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeFrameBeforeCheck();
            this.nodeFrameProperty.f5815h = i10;
        }
    }

    public void setOldWidthMeasureSpec(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1298470661")) {
            iSurgeon.surgeon$dispatch("1298470661", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeFrameBeforeCheck();
            this.nodeFrameProperty.f5814g = i10;
        }
    }

    public void setPaddingBeforeCheck() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2003219642")) {
            iSurgeon.surgeon$dispatch("2003219642", new Object[]{this});
            return;
        }
        if (this.nodePaddingProperty == null) {
            this.nodePaddingProperty = new m();
            setStatInPropertyDeepCloneFlag(1);
        } else {
            if (getStatInPropertyDeepCloneFlag(1)) {
                return;
            }
            this.nodePaddingProperty = this.nodePaddingProperty.a();
            setStatInPropertyDeepCloneFlag(1);
        }
    }

    public void setPaddingBottom(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1414520697")) {
            iSurgeon.surgeon$dispatch("-1414520697", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setPaddingBeforeCheck();
            this.nodePaddingProperty.f5833c = i10;
        }
    }

    public void setPaddingLeft(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1353028637")) {
            iSurgeon.surgeon$dispatch("-1353028637", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setPaddingBeforeCheck();
            this.nodePaddingProperty.f5831a = i10;
        }
    }

    public void setPaddingRight(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2040454876")) {
            iSurgeon.surgeon$dispatch("2040454876", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setPaddingBeforeCheck();
            this.nodePaddingProperty.f5832b = i10;
        }
    }

    public void setPaddingTop(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1807783445")) {
            iSurgeon.surgeon$dispatch("1807783445", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setPaddingBeforeCheck();
            this.nodePaddingProperty.f5834d = i10;
        }
    }

    public void setParentWidget(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1611538866")) {
            iSurgeon.surgeon$dispatch("1611538866", new Object[]{this, aHEWidgetNode});
        } else {
            this.parentWidget = aHEWidgetNode;
        }
    }

    public void setPositionType(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-844510636")) {
            iSurgeon.surgeon$dispatch("-844510636", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setFlexPropertyBeforeCheck();
            this.nodeFlexProperty.f5803e = i10;
        }
    }

    public void setRealViewLayoutParam(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-980772582")) {
            iSurgeon.surgeon$dispatch("-980772582", new Object[]{this, view});
            return;
        }
        if (view == null) {
            return;
        }
        AHEWidgetNode aHEWidgetNode = this.parentWidget;
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHELayout)) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(getMeasuredWidth(), getMeasuredHeight());
            } else {
                layoutParams.width = getMeasuredWidth();
                layoutParams.height = getMeasuredHeight();
            }
            view.setLayoutParams(layoutParams);
            return;
        }
        AHELayoutParamAttribute aHELayoutParamAttribute = attributeThreadLocal.get();
        this.realLayoutAttribute = aHELayoutParamAttribute;
        if (aHELayoutParamAttribute == null) {
            AHELayoutParamAttribute aHELayoutParamAttribute2 = new AHELayoutParamAttribute();
            this.realLayoutAttribute = aHELayoutParamAttribute2;
            attributeThreadLocal.set(aHELayoutParamAttribute2);
        }
        this.realLayoutAttribute.widthAttr = getMeasuredWidth();
        this.realLayoutAttribute.heightAttr = getMeasuredHeight();
        AHELayout aHELayout = (AHELayout) this.parentWidget;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        view.setLayoutParams(layoutParams2 == null ? aHELayout.generateLayoutParams(this.realLayoutAttribute) : aHELayout.generateLayoutParams(this.realLayoutAttribute, layoutParams2));
    }

    public void setRealViewLayoutParamWithOptimize(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1831825213")) {
            iSurgeon.surgeon$dispatch("1831825213", new Object[]{this, view});
            return;
        }
        View view2 = this.nativeView;
        if (view2 == null) {
            return;
        }
        if (!(view instanceof e5.i)) {
            Object tag = view.getTag(TAG_WIDGET_NODE);
            if (!(tag instanceof AHEOptimizeWrapperLayout)) {
                throw new RuntimeException("ViewGroup is incompatible");
            }
            ViewGroup.LayoutParams layoutParams = this.nativeView.getLayoutParams();
            AHEOptimizeWrapperLayout aHEOptimizeWrapperLayout = (AHEOptimizeWrapperLayout) tag;
            if (layoutParams == null) {
                this.nativeView.setLayoutParams(aHEOptimizeWrapperLayout.generateLayoutParams(this));
                return;
            }
            boolean zUpdateLayoutParams = aHEOptimizeWrapperLayout.updateLayoutParams(layoutParams, this);
            if (m4.a.z()) {
                this.nativeView.setLayoutParams(layoutParams);
                return;
            } else {
                if (zUpdateLayoutParams) {
                    this.nativeView.setLayoutParams(layoutParams);
                    return;
                }
                return;
            }
        }
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        e5.i iVar = (e5.i) view;
        if (layoutParams2 == null) {
            this.nativeView.setLayoutParams(iVar.generateLayoutParams(this));
            return;
        }
        iVar.updateLayoutParams(layoutParams2, this);
        if (m4.a.z()) {
            this.nativeView.setLayoutParams(layoutParams2);
            return;
        }
        if ((this.layoutParamsChangeFlag & 1) != 0) {
            this.nativeView.setLayoutParams(layoutParams2);
            this.layoutParamsChangeFlag &= -2;
        } else {
            View view3 = this.nativeView;
            if (view3 instanceof AHENativeRichText) {
                view3.setLayoutParams(layoutParams2);
            }
        }
    }

    public void setRealViewVisibility(View view, int i10) {
        int i11 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1413810862")) {
            iSurgeon.surgeon$dispatch("1413810862", new Object[]{this, view, Integer.valueOf(i10)});
            return;
        }
        if (view == null) {
            return;
        }
        if (i10 != 0) {
            if (i10 == 1) {
                i11 = 4;
            } else if (i10 == 2) {
                i11 = 8;
            }
        }
        if (view.getVisibility() != i11) {
            view.setVisibility(i11);
        }
    }

    public void setRealVisibility(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "749292129")) {
            iSurgeon.surgeon$dispatch("749292129", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setRealViewVisibility(this.nativeView, i10);
            this.visibility = i10;
        }
    }

    public void setRef(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1150889455")) {
            iSurgeon.surgeon$dispatch("1150889455", new Object[]{this, str});
        } else {
            setNodeLowFrequencyPropertyBeforeCheck();
            this.nodeLowFrequencyProperty.f5824i = str;
        }
    }

    public void setReferenceNode(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "221618027")) {
            iSurgeon.surgeon$dispatch("221618027", new Object[]{this, aHEWidgetNode});
        } else if (aHEWidgetNode == null) {
            this.referenceNode = null;
        } else {
            this.referenceNode = new WeakReference<>(aHEWidgetNode);
        }
    }

    public void setRight(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "824770055")) {
            iSurgeon.surgeon$dispatch("824770055", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeFrameBeforeCheck();
            this.nodeFrameProperty.f5809b = i10;
        }
    }

    public void setRotationX(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "417889218")) {
            iSurgeon.surgeon$dispatch("417889218", new Object[]{this, Float.valueOf(f10)});
        } else {
            setNodeAnimationBeforeCheck();
            this.nodeAnimationProperty.f5690e = f10;
        }
    }

    public void setRotationY(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "418812739")) {
            iSurgeon.surgeon$dispatch("418812739", new Object[]{this, Float.valueOf(f10)});
        } else {
            setNodeAnimationBeforeCheck();
            this.nodeAnimationProperty.f5691f = f10;
        }
    }

    public void setRotationZ(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "419736260")) {
            iSurgeon.surgeon$dispatch("419736260", new Object[]{this, Float.valueOf(f10)});
        } else {
            setNodeAnimationBeforeCheck();
            this.nodeAnimationProperty.f5692g = f10;
        }
    }

    public void setScaleX(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1141598180")) {
            iSurgeon.surgeon$dispatch("-1141598180", new Object[]{this, Float.valueOf(f10)});
        } else {
            setNodeAnimationBeforeCheck();
            this.nodeAnimationProperty.f5688c = f10;
        }
    }

    public void setScaleY(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1140674659")) {
            iSurgeon.surgeon$dispatch("-1140674659", new Object[]{this, Float.valueOf(f10)});
        } else {
            setNodeAnimationBeforeCheck();
            this.nodeAnimationProperty.f5689d = f10;
        }
    }

    public void setSoftwareRender(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1267980673")) {
            iSurgeon.surgeon$dispatch("-1267980673", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            setNodeLowFrequencyPropertyBeforeCheck();
            this.nodeLowFrequencyProperty.f5823h = z10;
        }
    }

    public void setSourceWidget(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1827592611")) {
            iSurgeon.surgeon$dispatch("1827592611", new Object[]{this, aHEWidgetNode});
        } else {
            if (aHEWidgetNode == null) {
                return;
            }
            this.sourceWidgetWR = new WeakReference<>(aHEWidgetNode);
        }
    }

    public void setStatFlag(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "122629425")) {
            iSurgeon.surgeon$dispatch("122629425", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.privateFlags = i10 | this.privateFlags;
        }
    }

    public void setStatInPropertyDeepCloneFlag(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2138912614")) {
            iSurgeon.surgeon$dispatch("-2138912614", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.propertyDeepCloneFlag = i10 | this.propertyDeepCloneFlag;
        }
    }

    public void setStrategy(a0 a0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-279384729")) {
            iSurgeon.surgeon$dispatch("-279384729", new Object[]{this, a0Var});
        } else {
            this.strategy = a0Var;
        }
    }

    public void setStringAttribute(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "709259137")) {
            iSurgeon.surgeon$dispatch("709259137", new Object[]{this, Long.valueOf(j10), str});
            return;
        }
        if (10297924263834610L == j10) {
            this.userId = str;
        }
        if (10367963747588590L == j10) {
            setViewId(str);
            return;
        }
        if (6301829145275697438L == j10) {
            this.accessibilityText = str;
            return;
        }
        if (j10 == AHEOverlayWidgetNode.AHEOVERLAY_ANIMATION) {
            setAnimation(str);
            return;
        }
        if (j10 == AHEVIEW_TBORDERJSON) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (this.nodeConstantProperty == null) {
                    this.nodeConstantProperty = new g();
                }
                this.nodeConstantProperty.f5793g = JSON.parseObject(str);
                return;
            } catch (Exception e10) {
                n4.a.b(e10);
                return;
            }
        }
        if (j10 == 526314816) {
            setRef(str);
            return;
        }
        if (j10 == -2819103099571258350L) {
            setNodeBackgroundImageUrl(str);
            return;
        }
        if (j10 == 5734714567980878496L) {
            this.className = str;
            return;
        }
        if (20052926345925L == j10) {
            setCssLayoutWidth(str);
            this.layoutParamsChangeFlag |= 1;
            return;
        }
        if (9346582897824575L == j10) {
            setCssLayoutHeight(str);
            this.layoutParamsChangeFlag |= 1;
            return;
        }
        if (-916628110244908525L == j10) {
            setCssMarginLeft(str);
            this.layoutParamsChangeFlag |= 1;
            return;
        }
        if (-4674119579031497081L == j10) {
            setCssMarginRight(str);
            this.layoutParamsChangeFlag |= 1;
            return;
        }
        if (-2641581645694792774L == j10) {
            setCssMarginTop(str);
            this.layoutParamsChangeFlag |= 1;
            return;
        }
        if (6506044224063169535L == j10) {
            setCssMarginBottom(str);
            this.layoutParamsChangeFlag |= 1;
            return;
        }
        if (-378913133726214547L == j10) {
            setCssPaddingLeft(str);
            this.layoutParamsChangeFlag |= 1;
            return;
        }
        if (3229586316762092001L == j10) {
            setCssPaddingRight(str);
            this.layoutParamsChangeFlag |= 1;
            return;
        }
        if (-2632461973017864940L == j10) {
            setCssPaddingTop(str);
            this.layoutParamsChangeFlag |= 1;
            return;
        }
        if (-4745829179314597287L == j10) {
            setCssPaddingBottom(str);
            this.layoutParamsChangeFlag |= 1;
            return;
        }
        if (35869417631L == j10) {
            setCssFlexLeft(str);
            return;
        }
        if (19333125167235L == j10) {
            setCssFlexRight(str);
            return;
        }
        if (527526918 == j10) {
            setCssFlexTop(str);
            return;
        }
        if (8912180288054875L == j10) {
            setCssFlexBottom(str);
        } else if (703693965663399881L == j10) {
            setNodeBackgroundImageSize(str);
        } else {
            onSetStringAttribute(j10, str);
        }
    }

    public void setTop(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1089567744")) {
            iSurgeon.surgeon$dispatch("-1089567744", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setNodeFrameBeforeCheck();
            this.nodeFrameProperty.f5810c = i10;
        }
    }

    public void setTranslateX(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "20474136")) {
            iSurgeon.surgeon$dispatch("20474136", new Object[]{this, Float.valueOf(f10)});
        } else {
            setNodeAnimationBeforeCheck();
            this.nodeAnimationProperty.f5686a = f10;
        }
    }

    public void setTranslateY(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "21397657")) {
            iSurgeon.surgeon$dispatch("21397657", new Object[]{this, Float.valueOf(f10)});
        } else {
            setNodeAnimationBeforeCheck();
            this.nodeAnimationProperty.f5687b = f10;
        }
    }

    public void setUserId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1711151606")) {
            iSurgeon.surgeon$dispatch("1711151606", new Object[]{this, str});
        } else {
            this.userId = str;
        }
    }

    public void setViewContainer(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "507078422")) {
            iSurgeon.surgeon$dispatch("507078422", new Object[]{this, view});
        } else if (view instanceof ViewGroup) {
            this.viewContainer = (ViewGroup) view;
        }
    }

    public void setViewId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2027533788")) {
            iSurgeon.surgeon$dispatch("2027533788", new Object[]{this, str});
        } else {
            this.viewId = str;
        }
    }

    public void setVisibility(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1524841123")) {
            iSurgeon.surgeon$dispatch("1524841123", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        this.visibility = i10;
        if (!this.isEnableOptimize || this.status == -1) {
            return;
        }
        changeVisibility();
    }

    public void setVisibilityStatus(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-423104058")) {
            iSurgeon.surgeon$dispatch("-423104058", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.hasVisibilityExprNode = z10;
        }
    }

    public void setWRView(WeakReference<View> weakReference) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "94294188")) {
            iSurgeon.surgeon$dispatch("94294188", new Object[]{this, weakReference});
        } else {
            this.weakView = weakReference;
        }
    }

    public void setWeight(double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-220820028")) {
            iSurgeon.surgeon$dispatch("-220820028", new Object[]{this, Double.valueOf(d10)});
        } else {
            setNodeLowFrequencyPropertyBeforeCheck();
            this.nodeLowFrequencyProperty.f5816a = d10;
        }
    }

    public Object shallowClone(@NonNull AHERuntimeContext aHERuntimeContext, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2010408311")) {
            return iSurgeon.surgeon$dispatch("2010408311", new Object[]{this, aHERuntimeContext, Boolean.valueOf(z10)});
        }
        AHEWidgetNode aHEWidgetNodeBuild = build(null);
        if (aHEWidgetNodeBuild == null) {
            return null;
        }
        if (aHERuntimeContext != null) {
            aHEWidgetNodeBuild.AHERuntimeContext = aHERuntimeContext.b(aHEWidgetNodeBuild);
        }
        aHEWidgetNodeBuild.onClone(this, z10);
        return aHEWidgetNodeBuild;
    }

    public AHEWidgetNode shallowOptimizeClone(@NonNull AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "670409756")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("670409756", new Object[]{this, aHERuntimeContext});
        }
        AHEWidgetNode aHEWidgetNodeBuild = build(null);
        if (aHEWidgetNodeBuild == null) {
            return null;
        }
        if (aHERuntimeContext != null) {
            aHEWidgetNodeBuild.AHERuntimeContext = aHERuntimeContext.b(aHEWidgetNodeBuild);
        }
        aHEWidgetNodeBuild.onOptimizeClone(this);
        return aHEWidgetNodeBuild;
    }

    public String toSelfWidgetNodeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "501836869")) {
            return (String) iSurgeon.surgeon$dispatch("501836869", new Object[]{this});
        }
        return getClass().getName() + "@" + hashCode() + "_[w: " + getMeasuredWidth() + "]_[h: " + getMeasuredHeight() + "]";
    }

    public String toTreeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-147214959")) {
            return (String) iSurgeon.surgeon$dispatch("-147214959", new Object[]{this});
        }
        AHEWidgetNode aHEWidgetNodeQueryRootWidgetNode = queryRootWidgetNode();
        if (aHEWidgetNodeQueryRootWidgetNode != this) {
            return aHEWidgetNodeQueryRootWidgetNode.toTreeInfo();
        }
        JSONObject jSONObject = new JSONObject(true);
        parseTreeInfo(jSONObject);
        return jSONObject.toJSONString();
    }

    public int tryFetchDarkModeColor(String str, int i10, @ColorInt int i11) {
        Integer num;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "867864326")) {
            return ((Integer) iSurgeon.surgeon$dispatch("867864326", new Object[]{this, str, Integer.valueOf(i10), Integer.valueOf(i11)})).intValue();
        }
        if (!needHandleDark() || getDarkModeColorMap() == null || (num = getDarkModeColorMap().get(str)) == null) {
            return i11;
        }
        this.hasHandleDark = true;
        return num.intValue();
    }

    public void unsetStatFlag(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-130083528")) {
            iSurgeon.surgeon$dispatch("-130083528", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.privateFlags = (~i10) & this.privateFlags;
        }
    }

    public void unsetStatFlagInPropertyDeepCloneFlag(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-786775769")) {
            iSurgeon.surgeon$dispatch("-786775769", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.propertyDeepCloneFlag = (~i10) & this.propertyDeepCloneFlag;
        }
    }

    public void updateLayoutState(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2135201174")) {
            iSurgeon.surgeon$dispatch("2135201174", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            this.layoutState = mergeLayoutState(i10 & 15, this.layoutHeight, i11) | (mergeLayoutState((i10 >> 4) & 15, this.layoutWidth, i11) << 4);
        }
    }

    public void updateRefreshType(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1188029755")) {
            iSurgeon.surgeon$dispatch("1188029755", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        AHERuntimeContext aHERuntimeContext = this.AHERuntimeContext;
        if (aHERuntimeContext == null) {
            return;
        }
        aHERuntimeContext.B0(i10);
        if (this.childrenCount > 0) {
            Iterator<AHEWidgetNode> it = this.children.iterator();
            while (it.hasNext()) {
                it.next().updateRefreshType(i10);
            }
        }
    }

    public void updateStatus(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2084328776")) {
            iSurgeon.surgeon$dispatch("2084328776", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.status = i10;
        }
    }

    public final void addChild(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1834284409")) {
            iSurgeon.surgeon$dispatch("1834284409", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        if (aHEWidgetNode == null || aHEWidgetNode == this) {
            return;
        }
        if (this.children == null) {
            this.children = new ArrayList();
            this.childrenCount = 0;
        }
        this.children.add(aHEWidgetNode);
        this.childrenCount++;
        aHEWidgetNode.parentWidget = this;
        AHERuntimeContext aHERuntimeContext = this.AHERuntimeContext;
        if (aHERuntimeContext == null || !z10) {
            return;
        }
        aHEWidgetNode.AHERuntimeContext = aHERuntimeContext.b(aHEWidgetNode);
    }

    public void bindRuntimeContext(AHERuntimeContext aHERuntimeContext, boolean z10) {
        Object objX;
        int iY;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2107685626")) {
            iSurgeon.surgeon$dispatch("-2107685626", new Object[]{this, aHERuntimeContext, Boolean.valueOf(z10)});
            return;
        }
        if (aHERuntimeContext == null) {
            return;
        }
        if (z10) {
            objX = this.AHERuntimeContext.X();
            iY = this.AHERuntimeContext.Y();
        } else {
            objX = null;
            iY = 0;
        }
        if (this.AHERuntimeContext != aHERuntimeContext) {
            AHERuntimeContext aHERuntimeContextB = aHERuntimeContext.b(this);
            this.AHERuntimeContext = aHERuntimeContextB;
            if (z10) {
                aHERuntimeContextB.C0(objX);
                this.AHERuntimeContext.D0(iY);
            }
        }
        if (this.childrenCount > 0) {
            Iterator<AHEWidgetNode> it = this.children.iterator();
            while (it.hasNext()) {
                it.next().bindRuntimeContext(aHERuntimeContext, z10);
            }
        }
    }

    public void insertChild(AHEWidgetNode aHEWidgetNode, int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-873145930")) {
            iSurgeon.surgeon$dispatch("-873145930", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10), Boolean.valueOf(z10)});
            return;
        }
        if (aHEWidgetNode == null || aHEWidgetNode == this || i10 > this.childrenCount) {
            return;
        }
        if (this.children == null) {
            this.children = new ArrayList();
            this.childrenCount = 0;
        }
        this.children.add(i10, aHEWidgetNode);
        this.childrenCount++;
        aHEWidgetNode.parentWidget = this;
        AHERuntimeContext aHERuntimeContext = this.AHERuntimeContext;
        if (aHERuntimeContext == null || !z10) {
            return;
        }
        aHEWidgetNode.AHERuntimeContext = aHERuntimeContext.b(aHEWidgetNode);
    }

    public void onBeginParser() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1518072181")) {
            iSurgeon.surgeon$dispatch("-1518072181", new Object[]{this});
        } else {
            onPrepareData(new p4.h(-5524503984261403597L));
        }
    }

    public void onEndParser(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1653204955")) {
            iSurgeon.surgeon$dispatch("1653204955", new Object[]{this, Boolean.valueOf(z10)});
        }
    }

    public final void requestLayout(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-417711751")) {
            iSurgeon.surgeon$dispatch("-417711751", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        if (this.isEnableOptimize) {
            getAHERuntimeContext().M().m(this.viewContainer, this);
            return;
        }
        this.privateFlags = (this.privateFlags | AHE_WIDGET_NODE_FORCE_LAYOUT) & (-41);
        AHEWidgetNode aHEWidgetNode = this.parentWidget;
        if (aHEWidgetNode != null) {
            aHEWidgetNode.requestLayout(z10);
            return;
        }
        AHERuntimeContext aHERuntimeContext = getAHERuntimeContext();
        if (aHERuntimeContext == null) {
            return;
        }
        d0 d0VarJ = aHERuntimeContext.j();
        j6.b bVarD = aHERuntimeContext.d();
        if (d0VarJ == null || bVarD == null) {
            return;
        }
        com.ahe.android.hybridengine.u uVarI = d0VarJ.i();
        if (uVarI != null) {
            uVarI.j(aHERuntimeContext.n());
        }
        j6.c cVar = new j6.c();
        cVar.f14213c = 3;
        cVar.f14208a = this;
        if (z10) {
            cVar.f14214d = 1;
        } else {
            cVar.f14214d = 0;
        }
        bVarD.b(cVar);
    }

    public void setCornerRadius(int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-899336181")) {
            iSurgeon.surgeon$dispatch("-899336181", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        setNodeCornerBeforeCheck();
        h hVar = this.nodeCornerProperty;
        hVar.f5795b = i10;
        hVar.f5796c = i11;
        hVar.f5797d = i12;
        hVar.f5798e = i13;
        this.needSetBackground = true;
    }

    public int replaceChild(AHEWidgetNode aHEWidgetNode, AHEWidgetNode aHEWidgetNode2) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1965875455")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1965875455", new Object[]{this, aHEWidgetNode, aHEWidgetNode2})).intValue();
        }
        if (!(this instanceof AHELayout) || aHEWidgetNode2 == null) {
            return -1;
        }
        while (true) {
            if (i10 >= getChildrenCount()) {
                i10 = -1;
                break;
            }
            if (getChildAt(i10).getAutoId() == aHEWidgetNode2.getAutoId()) {
                break;
            }
            i10++;
        }
        if (i10 != -1) {
            removeChildWithAutoId(aHEWidgetNode2.getAutoId());
            insertChild(aHEWidgetNode, i10);
        }
        return i10;
    }

    public void setAccessibility(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1914242873")) {
            iSurgeon.surgeon$dispatch("1914242873", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.accessibility = i10;
        }
    }

    public final void setNeedLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-535497390")) {
            iSurgeon.surgeon$dispatch("-535497390", new Object[]{this});
        } else {
            setNeedLayout(false);
        }
    }

    public final void setNeedLayout(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "579495874")) {
            iSurgeon.surgeon$dispatch("579495874", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        this.privateFlags = (this.privateFlags | AHE_WIDGET_NODE_FORCE_LAYOUT) & (-41);
        AHEWidgetNode aHEWidgetNode = this.parentWidget;
        if (aHEWidgetNode instanceof AHERecyclerLayout) {
            if (z10) {
                updateRefreshType(1);
                ((AHERecyclerLayout) this.parentWidget).refreshCurrentNode(this);
                return;
            } else {
                ((AHERecyclerLayout) aHEWidgetNode).updateCurrent(this);
                return;
            }
        }
        if (aHEWidgetNode != null) {
            aHEWidgetNode.setNeedLayout(z10);
            return;
        }
        AHERuntimeContext aHERuntimeContext = getAHERuntimeContext();
        if (aHERuntimeContext == null) {
            return;
        }
        d0 d0VarJ = aHERuntimeContext.j();
        j6.b bVarD = aHERuntimeContext.d();
        if (d0VarJ == null || bVarD == null) {
            return;
        }
        com.ahe.android.hybridengine.u uVarI = d0VarJ.i();
        if (uVarI != null) {
            uVarI.j(aHERuntimeContext.n());
        }
        j6.c cVar = new j6.c();
        cVar.f14213c = 3;
        cVar.f14208a = this;
        if (z10) {
            cVar.f14214d = 1;
        } else {
            cVar.f14214d = 0;
        }
        bVarD.c(cVar);
    }

    public AHEWidgetNode(boolean z10) {
        this.layoutWidth = -2;
        this.layoutHeight = -2;
        this.backGroundColor = 0;
        this.clickInterval = 0;
        this.lastClickTime = 0L;
        this.status = -1;
        this.isStateChanged = true;
        this.layoutState = 0;
        this.visibility = 0;
        this.layoutGravity = 0;
        this.childGravity = 0;
        this.direction = -1;
        this.alpha = 1.0f;
        this.accessibility = -1;
        this.isBasic = z10;
    }

    public void setNeedParse(AHEWidgetRefreshOption aHEWidgetRefreshOption) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-783798013")) {
            iSurgeon.surgeon$dispatch("-783798013", new Object[]{this, aHEWidgetRefreshOption});
            return;
        }
        if (this.isEnableOptimize) {
            getAHERuntimeContext().M().m(this.viewContainer, this);
            return;
        }
        if (aHEWidgetRefreshOption == null) {
            aHEWidgetRefreshOption = new AHEWidgetRefreshOption();
        }
        this.privateFlags = (this.privateFlags & (-3)) | 1;
        if (!isMarkContainerLayout()) {
            unsetStatFlag(4096);
        }
        this.privateFlags |= 4;
        if (aHEWidgetRefreshOption.b()) {
            bindChildrenParseFlag(aHEWidgetRefreshOption);
        }
        AHEWidgetNode aHEWidgetNode = this.parentWidget;
        if (aHEWidgetNode != null) {
            aHEWidgetNode.bindParentMeasureFlag(true, aHEWidgetRefreshOption.c());
        } else {
            sendPartParserEvent(aHEWidgetRefreshOption.c());
        }
    }

    public final void setNeedParse(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-995414919")) {
            iSurgeon.surgeon$dispatch("-995414919", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        if (!z10) {
            setNeedParse();
            return;
        }
        this.privateFlags = (this.privateFlags & (-3)) | 5;
        AHEWidgetNode aHEWidgetNode = this.parentWidget;
        if (aHEWidgetNode != null) {
            aHEWidgetNode.bindParentMeasureFlag(true, false);
        } else {
            sendPartParserEvent(false);
        }
    }
}
