package com.aliexpress.android.aehome.modules.searchBar.ui;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$motion$1;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import java.util.Arrays;
import kotlin.jvm.internal.i;
import kotlin.ranges.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements vv.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a j = new a();

    @NotNull
    public final SearchBarModule$wireRendererChain$motion$1 a;

    @Nullable
    public AHERootView b;

    @Nullable
    public AHEWidgetNode c;

    @Nullable
    public View d;

    @Nullable
    public View e;

    @Nullable
    public View f;
    public int g = Integer.MIN_VALUE;
    public final int h = Color.parseColor("#B3191919");
    public volatile boolean i;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final int a(float f) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1119671047")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1119671047", new Object[]{this, -1, -15132391, Float.valueOf(f)})).intValue();
            }
            float f2 = 1 - f;
            return ((int) ((25 * f) + (CommonSearchBar.STROKE_ALPHA_OPAQUE * f2))) | (((int) ((CommonSearchBar.STROKE_ALPHA_OPAQUE * f) + (CommonSearchBar.STROKE_ALPHA_OPAQUE * f2))) << 24) | (((int) ((25 * f) + (CommonSearchBar.STROKE_ALPHA_OPAQUE * f2))) << 16) | (((int) ((25 * f) + (CommonSearchBar.STROKE_ALPHA_OPAQUE * f2))) << 8);
        }
    }

    public d(@NotNull SearchBarModule$wireRendererChain$motion$1 searchBarModule$wireRendererChain$motion$1) {
        this.a = searchBarModule$wireRendererChain$motion$1;
    }

    @Override // vv.c
    public final void a(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-14841488")) {
            iSurgeon.surgeon$dispatch("-14841488", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (this.i && i2 > 0) {
            float fA = h.a(i / i2, 1.0f);
            int iA = j.a(fA);
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                StringBuilder sbB = androidx.recyclerview.widget.b.b(i, "scroll offset=", i2, " h=", " ratio=");
                sbB.append(String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(fA)}, 1)));
                sbB.append(" color=");
                sbB.append(b(iA));
                sbB.append(" prev=");
                int i3 = this.g;
                sbB.append(i3 == Integer.MIN_VALUE ? "init" : b(i3));
                sbB.append(" dedup=");
                sbB.append(iA == this.g);
                String string = sbB.toString();
                StringBuilder sb = new StringBuilder("SearchMotion: ");
                StringBuilder sbB2 = androidx.recyclerview.widget.b.b(i, "scroll offset=", i2, " h=", " ratio=");
                sbB2.append(String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(fA)}, 1)));
                sbB2.append(" color=");
                sbB2.append(b(iA));
                sbB2.append(" prev=");
                int i4 = this.g;
                sbB2.append(i4 != Integer.MIN_VALUE ? b(i4) : "init");
                sbB2.append(" dedup=");
                System.out.println((Object) a8.a.b(sbB2, iA == this.g, sb));
                if (eVar.g()) {
                    eVar.a().add(string);
                }
            }
            int i5 = this.g;
            if (iA == i5) {
                return;
            }
            this.g = iA;
            f(iA, i5);
        }
    }

    public final String b(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1526654600")) {
            return (String) iSurgeon.surgeon$dispatch("-1526654600", new Object[]{this, Integer.valueOf(i)});
        }
        return String.format("#%02X%02X%02X%02X", Arrays.copyOf(new Object[]{Integer.valueOf((i >>> 24) & CommonSearchBar.STROKE_ALPHA_OPAQUE), Integer.valueOf((i >>> 16) & CommonSearchBar.STROKE_ALPHA_OPAQUE), Integer.valueOf((i >>> 8) & CommonSearchBar.STROKE_ALPHA_OPAQUE), Integer.valueOf(i & CommonSearchBar.STROKE_ALPHA_OPAQUE)}, 4));
    }

    public final void c(@Nullable AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1502506773")) {
            iSurgeon.surgeon$dispatch("1502506773", new Object[]{this, aHERootView});
            return;
        }
        int i = this.g;
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            StringBuilder sb = new StringBuilder("bindView rv=");
            int iIdentityHashCode = System.identityHashCode(aHERootView);
            kotlin.text.c.a(16);
            String string = Integer.toString(iIdentityHashCode, 16);
            i.e(string, "toString(this, checkRadix(radix))");
            sb.append(string);
            sb.append(" lastAppliedColor=");
            sb.append(i == Integer.MIN_VALUE ? "init" : b(i));
            String string2 = sb.toString();
            StringBuilder sb2 = new StringBuilder("SearchMotion: ");
            StringBuilder sb3 = new StringBuilder("bindView rv=");
            int iIdentityHashCode2 = System.identityHashCode(aHERootView);
            kotlin.text.c.a(16);
            String string3 = Integer.toString(iIdentityHashCode2, 16);
            i.e(string3, "toString(this, checkRadix(radix))");
            sb3.append(string3);
            sb3.append(" lastAppliedColor=");
            sb3.append(i != Integer.MIN_VALUE ? b(i) : "init");
            sb2.append(sb3.toString());
            System.out.println((Object) sb2.toString());
            if (eVar.g()) {
                eVar.a().add(string2);
            }
        }
        this.b = aHERootView;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = Integer.MIN_VALUE;
        if (!this.i || i == Integer.MIN_VALUE) {
            return;
        }
        f(i, Integer.MIN_VALUE);
    }

    public final void d(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1097702754")) {
            iSurgeon.surgeon$dispatch("1097702754", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        this.i = z;
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            String strA = androidx.work.impl.utils.d.a("setMotionEnabled ", z);
            StringBuilder sb = new StringBuilder("SearchMotion: ");
            sb.append("setMotionEnabled " + z);
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(strA);
            }
        }
        this.g = Integer.MIN_VALUE;
        f(z ? -1 : this.h, Integer.MIN_VALUE);
    }

    public final void e(int i, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-778437985")) {
            iSurgeon.surgeon$dispatch("-778437985", new Object[]{this, view, Integer.valueOf(i)});
        } else if (view instanceof AEIconFontView) {
            ((AEIconFontView) view).setTextColor(i);
        } else if (view instanceof ImageView) {
            ((ImageView) view).setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_ATOP));
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0052  */
    public final void f(int i, int i2) {
        AHEWidgetNode expandWidgetNode;
        AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserId;
        boolean zBooleanValue;
        AHERuntimeContext aHERuntimeContext;
        AHERuntimeContext aHERuntimeContext2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1343584327")) {
            iSurgeon.surgeon$dispatch("-1343584327", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        String strB = b(i);
        invoke(strB);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-214006812")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-214006812", new Object[]{this})).booleanValue();
        } else {
            AHERootView aHERootView = this.b;
            if (aHERootView == null || (expandWidgetNode = aHERootView.getExpandWidgetNode()) == null || (aHEWidgetNodeQueryWidgetNodeByUserId = expandWidgetNode.queryWidgetNodeByUserId("search_box")) == null) {
                zBooleanValue = false;
            } else {
                vw.e eVar = vw.e.a;
                if (eVar.f()) {
                    StringBuilder sb = new StringBuilder("ensureNodes widget.borderColor=");
                    sb.append(b(aHEWidgetNodeQueryWidgetNodeByUserId.getBorderColor()));
                    sb.append(" box=");
                    int iIdentityHashCode = System.identityHashCode(aHEWidgetNodeQueryWidgetNodeByUserId);
                    kotlin.text.c.a(16);
                    String string = Integer.toString(iIdentityHashCode, 16);
                    i.e(string, "toString(this, checkRadix(radix))");
                    sb.append(string);
                    String string2 = sb.toString();
                    StringBuilder sb2 = new StringBuilder("SearchMotion: ");
                    StringBuilder sb3 = new StringBuilder("ensureNodes widget.borderColor=");
                    sb3.append(b(aHEWidgetNodeQueryWidgetNodeByUserId.getBorderColor()));
                    sb3.append(" box=");
                    int iIdentityHashCode2 = System.identityHashCode(aHEWidgetNodeQueryWidgetNodeByUserId);
                    kotlin.text.c.a(16);
                    String string3 = Integer.toString(iIdentityHashCode2, 16);
                    i.e(string3, "toString(this, checkRadix(radix))");
                    sb3.append(string3);
                    sb2.append(sb3.toString());
                    System.out.println((Object) sb2.toString());
                    if (eVar.g()) {
                        eVar.a().add(string2);
                    }
                }
                this.c = aHEWidgetNodeQueryWidgetNodeByUserId;
                AHERuntimeContext aHERuntimeContext3 = aHEWidgetNodeQueryWidgetNodeByUserId.getAHERuntimeContext();
                View viewK = null;
                this.d = aHERuntimeContext3 != null ? aHERuntimeContext3.K() : null;
                AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserId2 = expandWidgetNode.queryWidgetNodeByUserId("search_left_icon");
                this.e = (aHEWidgetNodeQueryWidgetNodeByUserId2 == null || (aHERuntimeContext2 = aHEWidgetNodeQueryWidgetNodeByUserId2.getAHERuntimeContext()) == null) ? null : aHERuntimeContext2.K();
                AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserId3 = expandWidgetNode.queryWidgetNodeByUserId("search_right_icon");
                if (aHEWidgetNodeQueryWidgetNodeByUserId3 != null && (aHERuntimeContext = aHEWidgetNodeQueryWidgetNodeByUserId3.getAHERuntimeContext()) != null) {
                    viewK = aHERuntimeContext.K();
                }
                this.f = viewK;
                if (this.d != null) {
                    zBooleanValue = true;
                } else {
                    zBooleanValue = false;
                }
            }
        }
        if (!zBooleanValue) {
            vw.e eVar2 = vw.e.a;
            if (eVar2.f()) {
                String strB2 = android.taobao.windvane.extra.uc.i.b("updateUI SKIP widget=null hex=", strB, " (fields 已同步)");
                System.out.println((Object) android.taobao.windvane.jsbridge.api.d.c("updateUI SKIP widget=null hex=", strB, " (fields 已同步)", new StringBuilder("SearchMotion: ")));
                if (eVar2.g()) {
                    eVar2.a().add(strB2);
                    return;
                }
                return;
            }
            return;
        }
        AHEWidgetNode aHEWidgetNode = this.c;
        int borderColor = aHEWidgetNode != null ? aHEWidgetNode.getBorderColor() : 0;
        boolean z = (i2 == Integer.MIN_VALUE || borderColor == i2) ? false : true;
        AHEWidgetNode aHEWidgetNode2 = this.c;
        if (aHEWidgetNode2 != null) {
            aHEWidgetNode2.setBorderColor(i);
            aHEWidgetNode2.setNeedLayout(true);
            aHEWidgetNode2.requestLayout(true);
        }
        AHEWidgetNode aHEWidgetNode3 = this.c;
        int borderColor2 = aHEWidgetNode3 != null ? aHEWidgetNode3.getBorderColor() : 0;
        View view = this.d;
        if (view != null) {
            view.invalidate();
        }
        e(i, this.e);
        e(i, this.f);
        vw.e eVar3 = vw.e.a;
        if (eVar3.f()) {
            StringBuilder sbA = androidx.appcompat.view.a.a("updateUI ", z ? "ANOMALY" : "ok", " write=");
            sbA.append(b(i));
            sbA.append(" before=");
            sbA.append(b(borderColor));
            sbA.append(" expected=");
            boolean z2 = z;
            sbA.append(i2 == Integer.MIN_VALUE ? "n/a" : b(i2));
            sbA.append(" after=");
            sbA.append(b(borderColor2));
            sbA.append(" match=");
            sbA.append(borderColor2 == i);
            sbA.append(" fields_hex=");
            sbA.append(strB);
            String string4 = sbA.toString();
            StringBuilder sb4 = new StringBuilder("SearchMotion: ");
            StringBuilder sbA2 = androidx.appcompat.view.a.a("updateUI ", z2 ? "ANOMALY" : "ok", " write=");
            sbA2.append(b(i));
            sbA2.append(" before=");
            sbA2.append(b(borderColor));
            sbA2.append(" expected=");
            sbA2.append(i2 != Integer.MIN_VALUE ? b(i2) : "n/a");
            sbA2.append(" after=");
            sbA2.append(b(borderColor2));
            sbA2.append(" match=");
            sbA2.append(borderColor2 == i);
            sbA2.append(" fields_hex=");
            sbA2.append(strB);
            sb4.append(sbA2.toString());
            System.out.println((Object) sb4.toString());
            if (eVar3.g()) {
                eVar3.a().add(string4);
            }
        }
    }
}
