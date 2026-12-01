package com.aliexpress.component.countrypickerv2;

import aa0.z0;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0018\u001a\u00020\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/aliexpress/component/countrypickerv2/HeaderTreeView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attributeSet", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", InitSecurityBridge.BLANK_STRING, "enable", "Lkotlin/l;", "enableTouchEventDispatch", "(Z)V", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/component/countrypickerv2/HeaderTreeView$a;", PhotoPickerActivity.PHOTO_PICKER_LIST, "setDisplayData", "(Ljava/util/List;)V", "Lcom/aliexpress/component/countrypickerv2/HeaderTreeView$b;", "onNodeClickListener", "setNodeClickListener", "(Lcom/aliexpress/component/countrypickerv2/HeaderTreeView$b;)V", "a", "b", "library_release"}, k = 1, mv = {1, 4, 0})
public final class HeaderTreeView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final LinearLayout a;
    public b b;
    public boolean c;
    public HashMap d;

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
            return InstrumentAPI.support(iSurgeon, "618079197") ? (HierarchyNode) iSurgeon.surgeon$dispatch("618079197", new Object[]{this}) : this.b;
        }

        @NotNull
        public final AREA_LEVEL b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-849606704") ? (AREA_LEVEL) iSurgeon.surgeon$dispatch("-849606704", new Object[]{this}) : this.a;
        }

        @NotNull
        public final HierarchyNode c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "572780051") ? (HierarchyNode) iSurgeon.surgeon$dispatch("572780051", new Object[]{this}) : this.c;
        }

        public final boolean d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-76104402") ? ((Boolean) iSurgeon.surgeon$dispatch("-76104402", new Object[]{this})).booleanValue() : this.d;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1379185680")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1379185680", new Object[]{this, obj})).booleanValue();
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
            if (InstrumentAPI.support(iSurgeon, "1682622407")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1682622407", new Object[]{this})).intValue();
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
            if (InstrumentAPI.support(iSurgeon, "916759325")) {
                return (String) iSurgeon.surgeon$dispatch("916759325", new Object[]{this});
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
        void a(@NotNull a aVar);
    }

    public static final class c implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ a b;

        public c(a aVar) {
            this.b = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1264067384")) {
                iSurgeon.surgeon$dispatch("1264067384", new Object[]{this, view});
                return;
            }
            b bVar = HeaderTreeView.this.b;
            if (bVar != null) {
                bVar.a(this.b);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderTreeView(@NotNull Context context) {
        super(context);
        i.g(context, "context");
        View.inflate(getContext(), 2131558984, this);
        View viewFindViewById = findViewById(2131364700);
        i.b(viewFindViewById, "findViewById(R.id.ll_header_content_container)");
        this.a = (LinearLayout) viewFindViewById;
        this.c = true;
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "745753221")) {
            iSurgeon.surgeon$dispatch("745753221", new Object[]{this});
            return;
        }
        HashMap map = this.d;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1428748141")) {
            return (View) iSurgeon.surgeon$dispatch("1428748141", new Object[]{this, Integer.valueOf(i)});
        }
        if (this.d == null) {
            this.d = new HashMap();
        }
        View view = (View) this.d.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.d.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent ev2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-853567638")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-853567638", new Object[]{this, ev2})).booleanValue();
        }
        if (this.c) {
            return super.dispatchTouchEvent(ev2);
        }
        return true;
    }

    public final void enableTouchEventDispatch(boolean enable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "238669830")) {
            iSurgeon.surgeon$dispatch("238669830", new Object[]{this, Boolean.valueOf(enable)});
        } else {
            this.c = enable;
        }
    }

    public final void setDisplayData(@NotNull List<a> list) {
        HeaderNodeView.LineType lineType;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1306730803")) {
            iSurgeon.surgeon$dispatch("-1306730803", new Object[]{this, list});
            return;
        }
        i.g(list, PhotoPickerActivity.PHOTO_PICKER_LIST);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1116294803");
        LinearLayout linearLayout = this.a;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-1116294803", new Object[]{this});
        } else if (linearLayout.getChildCount() > 0) {
            int childCount = linearLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = linearLayout.getChildAt(i);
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
        AREA_LEVEL area_levelB = AREA_LEVEL.FIRST_LEVEL;
        for (a aVar : list) {
            if (aVar.d()) {
                area_levelB = aVar.b();
                break;
            }
        }
        for (a aVar2 : list) {
            Context context = getContext();
            i.b(context, "context");
            HeaderNodeView headerNodeView2 = new HeaderNodeView(context);
            HeaderNodeView.LineType lineType2 = HeaderNodeView.LineType.SINGLE;
            if (list.size() == 1) {
                lineType = HeaderNodeView.LineType.SINGLE;
            } else if (list.indexOf(aVar2) == 0) {
                lineType = HeaderNodeView.LineType.TOP;
            } else {
                lineType = list.indexOf(aVar2) == list.size() - 1 ? HeaderNodeView.LineType.BOTTOM : HeaderNodeView.LineType.MIDDLE;
            }
            headerNodeView2.setData(lineType, aVar2, aVar2.b().getIndex() <= area_levelB.getIndex());
            headerNodeView2.setOnClickListener(new c(aVar2));
            linearLayout.addView(headerNodeView2, new LinearLayout.LayoutParams(-1, -2));
        }
    }

    public final void setNodeClickListener(@NotNull b onNodeClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1418524412")) {
            iSurgeon.surgeon$dispatch("1418524412", new Object[]{this, onNodeClickListener});
        } else {
            i.g(onNodeClickListener, "onNodeClickListener");
            this.b = onNodeClickListener;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderTreeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.g(context, "context");
        View.inflate(getContext(), 2131558984, this);
        View viewFindViewById = findViewById(2131364700);
        i.b(viewFindViewById, "findViewById(R.id.ll_header_content_container)");
        this.a = (LinearLayout) viewFindViewById;
        this.c = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderTreeView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.g(context, "context");
        View.inflate(getContext(), 2131558984, this);
        View viewFindViewById = findViewById(2131364700);
        i.b(viewFindViewById, "findViewById(R.id.ll_header_content_container)");
        this.a = (LinearLayout) viewFindViewById;
        this.c = true;
    }
}
