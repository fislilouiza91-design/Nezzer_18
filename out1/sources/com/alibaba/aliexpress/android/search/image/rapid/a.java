package com.alibaba.aliexpress.android.search.image.rapid;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nImageSearchRapidViewDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSearchRapidViewDelegate.kt\ncom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,398:1\n1864#2,2:399\n1864#2,3:401\n1866#2:404\n*S KotlinDebug\n*F\n+ 1 ImageSearchRapidViewDelegate.kt\ncom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidAdapter\n*L\n222#1:399,2\n227#1:401,3\n222#1:404\n*E\n"})
public final class a extends RecyclerView.Adapter<C0066a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ImageSearchRapidBarView$adapter$1 f7279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ArrayList f7280b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public d f7281c;

    /* JADX INFO: renamed from: com.alibaba.aliexpress.android.search.image.rapid.a$a, reason: collision with other inner class name */
    public static final class C0066a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final ImageSearchRapidItemView f7282a;

        public C0066a(@NotNull ImageSearchRapidItemView imageSearchRapidItemView) {
            super(imageSearchRapidItemView);
            this.f7282a = imageSearchRapidItemView;
        }

        @NotNull
        public final ImageSearchRapidItemView S() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1498318063") ? (ImageSearchRapidItemView) iSurgeon.surgeon$dispatch("-1498318063", new Object[]{this}) : this.f7282a;
        }
    }

    public a(@NotNull ImageSearchRapidBarView$adapter$1 imageSearchRapidBarView$adapter$1) {
        this.f7279a = imageSearchRapidBarView$adapter$1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1146719658") ? ((Integer) iSurgeon.surgeon$dispatch("1146719658", new Object[]{this})).intValue() : this.f7280b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        C0066a c0066a = (C0066a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1635652324")) {
            iSurgeon.surgeon$dispatch("-1635652324", new Object[]{this, c0066a, Integer.valueOf(i10)});
        } else {
            i.f(c0066a, "holder");
            c0066a.S().bind((b) y.J(i10, this.f7280b), i10, this.f7281c, this.f7279a);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "257757402")) {
            return (C0066a) iSurgeon.surgeon$dispatch("257757402", new Object[]{this, viewGroup, Integer.valueOf(i10)});
        }
        i.f(viewGroup, "parent");
        Context context = viewGroup.getContext();
        i.e(context, "parent.context");
        return new C0066a(new ImageSearchRapidItemView(context));
    }

    public final void p(@NotNull List<ImageSearchRapidFilterDTO> list, @Nullable d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2048570218")) {
            iSurgeon.surgeon$dispatch("-2048570218", new Object[]{this, list, dVar});
            return;
        }
        i.f(list, "filters");
        this.f7281c = dVar;
        ArrayList arrayList = this.f7280b;
        arrayList.clear();
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                r.l();
                throw null;
            }
            ImageSearchRapidFilterDTO imageSearchRapidFilterDTO = (ImageSearchRapidFilterDTO) obj;
            imageSearchRapidFilterDTO.setIndex(i10);
            if (i.a(imageSearchRapidFilterDTO.getRapidTiling(), "false")) {
                arrayList.add(new b(imageSearchRapidFilterDTO, null));
            } else {
                List<ImageSearchRapidFilterItemDTO> content = imageSearchRapidFilterDTO.getContent();
                if (content != null) {
                    int i12 = 0;
                    for (Object obj2 : content) {
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            r.l();
                            throw null;
                        }
                        imageSearchRapidFilterDTO.setPosition(i12);
                        arrayList.add(new b(imageSearchRapidFilterDTO, (ImageSearchRapidFilterItemDTO) obj2));
                        i12 = i13;
                    }
                } else {
                    continue;
                }
            }
            i10 = i11;
        }
        notifyDataSetChanged();
    }
}
