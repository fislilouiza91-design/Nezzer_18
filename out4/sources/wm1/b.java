package wm1;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.ui.component.propview.horizonalns.c;
import com.aliexpress.module.view.im.z;
import com.lazada.msg.ui.chatsetting.colortags.ColorTagInfo;
import com.lazada.msg.ui.component.conversationlist.model.ConversationViewModel;
import com.lazada.msg.ui.util.t;
import com.lazada.msg.ui.view.ConversationTitleLayout;
import com.lazada.msg.ui.view.viewwraper.MessageUrlImageView;
import com.taobao.message.common.inter.service.model.pdo.ConversationDO;
import com.taobao.message.opensdk.helper.TwoWeekHelper;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pp1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nConversationViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationViewHolder.kt\ncom/lazada/msg/ui/component/conversationlist/viewholder/ConversationViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 RecyclerView.kt\ncom/lazada/msg/ui/util/RecyclerViewKt\n*L\n1#1,236:1\n1#2:237\n81#3,6:238\n81#3,6:244\n*S KotlinDebug\n*F\n+ 1 ConversationViewHolder.kt\ncom/lazada/msg/ui/component/conversationlist/viewholder/ConversationViewHolder\n*L\n58#1:238,6\n64#1:244,6\n*E\n"})
public final class b extends e<ConversationViewModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final TwoWeekHelper b;

    @NotNull
    public final TextView c;

    @NotNull
    public final MessageUrlImageView d;

    @Nullable
    public GradientDrawable e;

    @NotNull
    public final ConversationTitleLayout f;

    @NotNull
    public final TextView g;

    @NotNull
    public final ImageView h;

    @NotNull
    public final TextView i;

    @NotNull
    public final View j;

    @NotNull
    public final ImageView k;

    @NotNull
    public final ImageView l;

    @NotNull
    public final View m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull ViewGroup viewGroup, @NotNull TwoWeekHelper twoWeekHelper, @NotNull final z zVar) {
        super(viewGroup, 2131559593);
        i.f(viewGroup, "parent");
        i.f(twoWeekHelper, "mTwoWeekHelper");
        i.f(zVar, "listener");
        this.b = twoWeekHelper;
        View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131367447);
        i.e(viewFindViewById, "itemView.findViewById(R.id.tv_group_content)");
        this.c = (TextView) viewFindViewById;
        View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131364004);
        i.e(viewFindViewById2, "itemView.findViewById(R.id.item_conversation_icon)");
        MessageUrlImageView messageUrlImageView = (MessageUrlImageView) viewFindViewById2;
        this.d = messageUrlImageView;
        View viewFindViewById3 = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131364011);
        i.e(viewFindViewById3, "itemView.findViewById(R.….item_conversation_title)");
        this.f = (ConversationTitleLayout) viewFindViewById3;
        View viewFindViewById4 = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131364006);
        i.e(viewFindViewById4, "itemView.findViewById(R.…m_conversation_new_count)");
        this.i = (TextView) viewFindViewById4;
        View viewFindViewById5 = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131364007);
        i.e(viewFindViewById5, "itemView.findViewById(R.…em_conversation_new_icon)");
        this.j = viewFindViewById5;
        View viewFindViewById6 = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131364008);
        i.e(viewFindViewById6, "itemView.findViewById(R.…_conversation_official_v)");
        this.k = (ImageView) viewFindViewById6;
        View viewFindViewById7 = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131364009);
        i.e(viewFindViewById7, "itemView.findViewById(R.…_conversation_sticky_top)");
        this.l = (ImageView) viewFindViewById7;
        View viewFindViewById8 = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131364002);
        i.e(viewFindViewById8, "itemView.findViewById(R.…tem_conversation_divider)");
        this.m = viewFindViewById8;
        ViewGroup viewGroup2 = (ViewGroup) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131364001);
        View viewFindViewById9 = viewGroup2.findViewById(2131364000);
        i.e(viewFindViewById9, "contentLayout.findViewBy…tem_conversation_content)");
        this.g = (TextView) viewFindViewById9;
        View viewFindViewById10 = viewGroup2.findViewById(2131364010);
        i.e(viewFindViewById10, "contentLayout.findViewBy…id.item_conversation_tag)");
        this.h = (ImageView) viewFindViewById10;
        int iB = t.b(12);
        messageUrlImageView.setPlaceHoldImageResId(iB);
        messageUrlImageView.setErrorImageResId(iB);
        ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new c(this, zVar, 3));
        ((RecyclerView.ViewHolder) this).itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: wm1.a
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return b.a0(this.a, zVar, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a0(b bVar, z zVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1895565423")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1895565423", new Object[]{bVar, zVar, view})).booleanValue();
        }
        i.f(bVar, "this$0");
        i.f(zVar, "$listener");
        int absoluteAdapterPosition = bVar.getAbsoluteAdapterPosition();
        T t = bVar.a;
        if (t != 0 && absoluteAdapterPosition != -1) {
            zVar.b3((ConversationViewModel) t, bVar.b, absoluteAdapterPosition);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b0(b bVar, z zVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2115416331")) {
            iSurgeon.surgeon$dispatch("2115416331", new Object[]{bVar, zVar, view});
            return;
        }
        i.f(bVar, "this$0");
        i.f(zVar, "$listener");
        int absoluteAdapterPosition = bVar.getAbsoluteAdapterPosition();
        T t = bVar.a;
        if (t == 0 || absoluteAdapterPosition == -1) {
            return;
        }
        zVar.a3((ConversationViewModel) t, bVar.b, absoluteAdapterPosition);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00f6  */
    @Override // pp1.e
    public final void W(RecyclerView.Adapter adapter, ConversationViewModel conversationViewModel, int i) {
        ConversationViewModel conversationViewModel2;
        ConversationViewModel conversationViewModel3 = conversationViewModel;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2110708102")) {
            iSurgeon.surgeon$dispatch("-2110708102", new Object[]{this, adapter, conversationViewModel3, Integer.valueOf(i)});
            return;
        }
        if (conversationViewModel3 == null) {
            return;
        }
        boolean z = i == adapter.getItemCount() - 1;
        boolean z2 = conversationViewModel3.officialAccount;
        ImageView imageView = this.k;
        if (z2) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        String str = conversationViewModel3.iconUrl;
        MessageUrlImageView messageUrlImageView = this.d;
        messageUrlImageView.setTag(str);
        messageUrlImageView.setImageUrl(conversationViewModel3.iconUrl);
        Object obj = conversationViewModel3.obj;
        if (obj instanceof ConversationDO) {
            i.d(obj, "null cannot be cast to non-null type com.taobao.message.common.inter.service.model.pdo.ConversationDO");
            if (((ConversationDO) obj).sessionType == 1000) {
                messageUrlImageView.setForeground(null);
            } else {
                GradientDrawable gradientDrawable = this.e;
                if (gradientDrawable == null) {
                    gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(-16777216);
                    gradientDrawable.setAlpha(10);
                    gradientDrawable.setShape(1);
                    this.e = gradientDrawable;
                }
                messageUrlImageView.setForeground(gradientDrawable);
            }
        }
        boolean z3 = conversationViewModel3.isRemind;
        View view = this.j;
        TextView textView = this.i;
        if (z3) {
            view.setVisibility(8);
            if (conversationViewModel3.unReadNum > 0) {
                textView.setVisibility(0);
                int i2 = conversationViewModel3.unReadNum;
                textView.setText(i2 > 99 ? "99" : String.valueOf(i2));
            } else {
                textView.setVisibility(8);
            }
        } else {
            textView.setVisibility(8);
            if (conversationViewModel3.unReadNum > 0) {
                view.setVisibility(0);
            } else {
                view.setVisibility(8);
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1787319912")) {
            iSurgeon2.surgeon$dispatch("-1787319912", new Object[]{this, adapter, Integer.valueOf(i), conversationViewModel3});
        } else {
            if (i <= 0 || i >= adapter.getItemCount()) {
                conversationViewModel2 = null;
            } else {
                Object item = adapter instanceof pp1.b ? ((pp1.b) adapter).getItem(i - 1) : null;
                if (item instanceof ConversationViewModel) {
                    conversationViewModel2 = (ConversationViewModel) item;
                } else {
                    conversationViewModel2 = null;
                }
            }
            TextView textView2 = this.c;
            if (conversationViewModel2 == null) {
                if (c0(conversationViewModel3)) {
                    textView2.setVisibility(0);
                    d0(true);
                } else {
                    textView2.setVisibility(8);
                    d0(false);
                }
            } else if (c0(conversationViewModel3)) {
                if (c0(conversationViewModel2)) {
                    textView2.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                }
                d0(true);
            } else {
                textView2.setVisibility(8);
                d0(false);
            }
        }
        String str2 = conversationViewModel3.title;
        ConversationTitleLayout conversationTitleLayout = this.f;
        conversationTitleLayout.setTitle(str2);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1392774931")) {
            iSurgeon3.surgeon$dispatch("1392774931", new Object[]{this, conversationViewModel3});
        } else if (TextUtils.isEmpty(conversationViewModel3.storeTagType) || (TextUtils.isEmpty(conversationViewModel3.storeTagIcon) && TextUtils.isEmpty(conversationViewModel3.storeTag))) {
            conversationTitleLayout.setStoreTagIconUrl(null);
            conversationTitleLayout.setStoreTag((CharSequence) null);
        } else {
            conversationTitleLayout.setStoreTagIconUrl(conversationViewModel3.storeTagIcon);
            conversationTitleLayout.setStoreTag(conversationViewModel3.storeTag);
            kp1.a.s(conversationViewModel3);
        }
        conversationTitleLayout.setTime(conversationViewModel3.dateFormatStr);
        boolean z4 = conversationViewModel3.stickyAccount;
        ImageView imageView2 = this.l;
        if (z4) {
            imageView2.setVisibility(0);
        } else {
            imageView2.setVisibility(8);
        }
        this.g.setText(conversationViewModel3.content);
        boolean z5 = conversationViewModel3.hasTags;
        ImageView imageView3 = this.h;
        if (z5) {
            imageView3.setVisibility(0);
            ColorTagInfo colorTagInfo = conversationViewModel3.colorTagInfo;
            if (colorTagInfo == null || colorTagInfo.getTagIconId() <= 0) {
                imageView3.setImageResource(2131232586);
            } else {
                imageView3.setImageResource(colorTagInfo.getTagIconId());
            }
        } else {
            imageView3.setVisibility(8);
        }
        View view2 = this.m;
        if (z) {
            view2.setVisibility(8);
        } else {
            view2.setVisibility(0);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1308111289")) {
            iSurgeon4.surgeon$dispatch("1308111289", new Object[]{this, conversationViewModel3});
            return;
        }
        Object obj2 = conversationViewModel3.obj;
        if (obj2 instanceof ConversationDO) {
            i.d(obj2, "null cannot be cast to non-null type com.taobao.message.common.inter.service.model.pdo.ConversationDO");
            ConversationDO conversationDO = (ConversationDO) obj2;
            int i3 = conversationDO.sessionType;
            TwoWeekHelper twoWeekHelper = this.b;
            if (i3 == 1000) {
                kp1.a.w(conversationViewModel3, conversationDO, twoWeekHelper);
            } else {
                kp1.a.r(conversationViewModel3, conversationDO, twoWeekHelper);
            }
        }
    }

    public final boolean c0(ConversationViewModel conversationViewModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "612754766") ? ((Boolean) iSurgeon.surgeon$dispatch("612754766", new Object[]{this, conversationViewModel})).booleanValue() : this.b.isOver2Weeks(conversationViewModel);
    }

    public final void d0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-208765518")) {
            iSurgeon.surgeon$dispatch("-208765518", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        View view = this.j;
        TextView textView = this.i;
        if (z) {
            textView.setEnabled(false);
            view.setEnabled(false);
        } else {
            textView.setEnabled(true);
            view.setEnabled(true);
        }
    }
}
