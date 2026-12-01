package com.aliexpress.component.countrypickerv3.weight;

import aa0.z0;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import cd0.f;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.AREA_LEVEL;
import com.aliexpress.component.countrypickerv2.HeaderNodeView;
import com.aliexpress.component.countrypickerv2.HierarchyNode;
import com.aliexpress.component.countrypickerv3.SelectCountryFragmentV2;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import java.util.HashMap;
import java.util.List;
import jc0.e;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002#$B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\u00020\u000f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/aliexpress/component/countrypickerv3/weight/HeaderTreeView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attributeSet", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "flagRes", InitSecurityBridge.BLANK_STRING, "countryName", "Lkotlin/l;", "setCountryHeader", "(ILjava/lang/String;)V", InitSecurityBridge.BLANK_STRING, "enable", "enableTouchEventDispatch", "(Z)V", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/component/countrypickerv3/weight/HeaderTreeView$a;", PhotoPickerActivity.PHOTO_PICKER_LIST, "setDisplayData", "(Ljava/util/List;)V", "Lcom/aliexpress/component/countrypickerv3/weight/HeaderTreeView$b;", "onNodeClickListener", "setNodeClickListener", "(Lcom/aliexpress/component/countrypickerv3/weight/HeaderTreeView$b;)V", "a", "b", "library_release"}, k = 1, mv = {1, 4, 0})
public final class HeaderTreeView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final LinearLayout a;
    public List<a> b;
    public int c;
    public String d;
    public b e;
    public boolean f;
    public HashMap g;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AREA_LEVEL a;

        @Nullable
        public final HierarchyNode b;

        @NotNull
        public final HierarchyNode c;
        public final boolean d;

        public a(@NotNull AREA_LEVEL area_level, @Nullable HierarchyNode hierarchyNode, @NotNull HierarchyNode hierarchyNode2, boolean z) {
            i.g(area_level, "curLevel");
            this.a = area_level;
            this.b = hierarchyNode;
            this.c = hierarchyNode2;
            this.d = z;
        }

        @Nullable
        public final HierarchyNode a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-744667528") ? (HierarchyNode) iSurgeon.surgeon$dispatch("-744667528", new Object[]{this}) : this.b;
        }

        @NotNull
        public final AREA_LEVEL b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1290372395") ? (AREA_LEVEL) iSurgeon.surgeon$dispatch("-1290372395", new Object[]{this}) : this.a;
        }

        public final boolean c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1972009139") ? ((Boolean) iSurgeon.surgeon$dispatch("1972009139", new Object[]{this})).booleanValue() : this.d;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1770166443")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1770166443", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (!i.a(this.a, aVar.a) || !i.a(this.b, aVar.b) || !i.a(this.c, aVar.c) || this.d != aVar.d) {
                    }
                }
                return false;
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r2v9, types: [int] */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "15942242")) {
                return ((Integer) iSurgeon.surgeon$dispatch("15942242", new Object[]{this})).intValue();
            }
            AREA_LEVEL area_level = this.a;
            int iHashCode = (area_level != null ? area_level.hashCode() : 0) * 31;
            HierarchyNode hierarchyNode = this.b;
            int iHashCode2 = (iHashCode + (hierarchyNode != null ? hierarchyNode.hashCode() : 0)) * 31;
            HierarchyNode hierarchyNode2 = this.c;
            int iHashCode3 = (iHashCode2 + (hierarchyNode2 != null ? hierarchyNode2.hashCode() : 0)) * 31;
            boolean z = this.d;
            return iHashCode3 + (z ? 1 : z);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "152261090")) {
                return (String) iSurgeon.surgeon$dispatch("152261090", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("HeaderNode(curLevel=");
            sb.append(this.a);
            sb.append(", curDisplayNode=");
            sb.append(this.b);
            sb.append(", parentDisplayNode=");
            sb.append(this.c);
            sb.append(", selected=");
            return z0.c(sb, ")", this.d);
        }
    }

    public interface b {
    }

    public static final class c implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ int b;

        public c(a aVar, int i) {
            this.b = i;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws TypeCastException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1964030973")) {
                iSurgeon.surgeon$dispatch("1964030973", new Object[]{this, view});
                return;
            }
            HeaderTreeView headerTreeView = HeaderTreeView.this;
            int i = this.b;
            HeaderTreeView.access$updateNodeColors(headerTreeView, i);
            b bVar = headerTreeView.e;
            if (bVar != null) {
                SelectCountryFragmentV2 selectCountryFragmentV2 = (SelectCountryFragmentV2) ((f) bVar).a;
                RegionListView viewAt = selectCountryFragmentV2.b.getViewAt(i);
                if (viewAt == null) {
                    for (int viewCount = selectCountryFragmentV2.b.getViewCount(); viewCount <= i; viewCount++) {
                        selectCountryFragmentV2.b.addView(new RegionListView(selectCountryFragmentV2.getContext()));
                    }
                    viewAt = selectCountryFragmentV2.b.getViewAt(i);
                }
                if (viewAt == null) {
                    return;
                }
                if (viewAt.hasData()) {
                    selectCountryFragmentV2.b.switchToIndex(i);
                } else {
                    selectCountryFragmentV2.m.m(i, new e(selectCountryFragmentV2, viewAt, i));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderTreeView(@NotNull Context context) {
        super(context);
        i.g(context, "context");
        this.b = EmptyList.INSTANCE;
        View.inflate(getContext(), 2131558985, this);
        View viewFindViewById = findViewById(2131364700);
        i.b(viewFindViewById, "findViewById(R.id.ll_header_content_container)");
        this.a = (LinearLayout) viewFindViewById;
        this.f = true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public static final void access$updateNodeColors(HeaderTreeView headerTreeView, int i) throws TypeCastException {
        headerTreeView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-555733069")) {
            iSurgeon.surgeon$dispatch("-555733069", new Object[]{headerTreeView, Integer.valueOf(i)});
            return;
        }
        LinearLayout linearLayout = headerTreeView.a;
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (textView.getTag() == null) {
                    continue;
                } else {
                    Object tag = textView.getTag();
                    if (tag == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                    }
                    textView.setTextColor((int) (((Integer) tag).intValue() == i ? 4279834905L : 4287533217L));
                }
            }
        }
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1790846176")) {
            iSurgeon.surgeon$dispatch("1790846176", new Object[]{this});
            return;
        }
        HashMap map = this.g;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-546784334")) {
            return (View) iSurgeon.surgeon$dispatch("-546784334", new Object[]{this, Integer.valueOf(i)});
        }
        if (this.g == null) {
            this.g = new HashMap();
        }
        View view = (View) this.g.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.g.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent ev2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-307646161")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-307646161", new Object[]{this, ev2})).booleanValue();
        }
        if (this.f) {
            return super.dispatchTouchEvent(ev2);
        }
        return true;
    }

    public final void enableTouchEventDispatch(boolean enable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1283762785")) {
            iSurgeon.surgeon$dispatch("1283762785", new Object[]{this, Boolean.valueOf(enable)});
        } else {
            this.f = enable;
        }
    }

    public final void setCountryHeader(int flagRes, @Nullable String countryName) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "398884611")) {
            iSurgeon.surgeon$dispatch("398884611", new Object[]{this, Integer.valueOf(flagRes), countryName});
        } else {
            this.c = flagRes;
            this.d = countryName;
        }
    }

    public final void setDisplayData(@NotNull List<a> list) {
        int i;
        int i2;
        int i3 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1842562386")) {
            iSurgeon.surgeon$dispatch("1842562386", new Object[]{this, list});
            return;
        }
        i.g(list, PhotoPickerActivity.PHOTO_PICKER_LIST);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1623219768");
        LinearLayout linearLayout = this.a;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-1623219768", new Object[]{this});
        } else if (linearLayout.getChildCount() > 0) {
            int childCount = linearLayout.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = linearLayout.getChildAt(i4);
                if (!(childAt instanceof HeaderNodeView)) {
                    childAt = null;
                }
                HeaderNodeView headerNodeView = (HeaderNodeView) childAt;
                if (headerNodeView != null) {
                    headerNodeView.setOnClickListener(null);
                }
            }
            linearLayout.removeAllViews();
        }
        this.b = list;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "786972791")) {
            iSurgeon3.surgeon$dispatch("786972791", new Object[]{this});
        } else {
            String str = this.d;
            if (str != null && str.length() != 0) {
                if (this.c != 0) {
                    ImageView imageView = new ImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(com.aliexpress.service.utils.a.a(getContext(), 20.0f), com.aliexpress.service.utils.a.a(getContext(), 20.0f));
                    layoutParams.gravity = 16;
                    layoutParams.rightMargin = com.aliexpress.service.utils.a.a(getContext(), 4.0f);
                    imageView.setLayoutParams(layoutParams);
                    imageView.setImageResource(this.c);
                    linearLayout.addView(imageView);
                }
                TextView textView = new TextView(getContext());
                textView.setMaxLines(1);
                textView.setText(this.d + ": ");
                textView.setTextSize(14.0f);
                textView.setTextColor((int) 4287533217L);
                linearLayout.addView(textView);
            }
        }
        AREA_LEVEL area_levelB = AREA_LEVEL.FIRST_LEVEL;
        for (a aVar : list) {
            if (aVar.c()) {
                area_levelB = aVar.b();
                break;
            }
        }
        int i5 = 0;
        for (a aVar2 : list) {
            boolean z = aVar2.b().getIndex() == area_levelB.getIndex();
            TextView textView2 = new TextView(getContext());
            textView2.setMaxLines(i3);
            textView2.setText(aVar2.a() == null ? textView2.getContext().getString(aVar2.b().getEmptyTipRes()) : aVar2.a().getDisplayName());
            textView2.setTextSize(14.0f);
            textView2.setTypeface(textView2.getTypeface(), i3);
            if (z) {
                i = 1;
                i2 = (int) 4279834905L;
            } else {
                i = 1;
                i2 = (int) 4287533217L;
            }
            textView2.setTextColor(i2);
            textView2.setTag(Integer.valueOf(i5));
            textView2.setOnClickListener(new c(aVar2, i5));
            linearLayout.addView(textView2);
            if (i5 < list.size() - i) {
                AEIconFontView aEIconFontView = new AEIconFontView(getContext());
                aEIconFontView.setText(aEIconFontView.getContext().getString(2131888394));
                aEIconFontView.setTextSize(18.0f);
                aEIconFontView.setTextColor((int) 4287533217L);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams2.leftMargin = com.aliexpress.service.utils.a.a(getContext(), 4.0f);
                linearLayout.addView((View) aEIconFontView, (ViewGroup.LayoutParams) layoutParams2);
            }
            i5 += i;
            area_levelB = area_levelB;
            i3 = 1;
        }
    }

    public final void setNodeClickListener(@NotNull b onNodeClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-126126221")) {
            iSurgeon.surgeon$dispatch("-126126221", new Object[]{this, onNodeClickListener});
        } else {
            i.g(onNodeClickListener, "onNodeClickListener");
            this.e = onNodeClickListener;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderTreeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.g(context, "context");
        this.b = EmptyList.INSTANCE;
        View.inflate(getContext(), 2131558985, this);
        View viewFindViewById = findViewById(2131364700);
        i.b(viewFindViewById, "findViewById(R.id.ll_header_content_container)");
        this.a = (LinearLayout) viewFindViewById;
        this.f = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderTreeView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.g(context, "context");
        this.b = EmptyList.INSTANCE;
        View.inflate(getContext(), 2131558985, this);
        View viewFindViewById = findViewById(2131364700);
        i.b(viewFindViewById, "findViewById(R.id.ll_header_content_container)");
        this.a = (LinearLayout) viewFindViewById;
        this.f = true;
    }
}
