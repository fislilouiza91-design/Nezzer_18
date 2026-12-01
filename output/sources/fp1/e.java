package fp1;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.quickandautoreply.beans.SellerQuickReplyInfo;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends RecyclerView.Adapter<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f52937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f52938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.lazada.msg.ui.quickandautoreply.sellerquickreplypanel.a f52939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f52940d;

    public class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TextView f52941a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-704804538") ? ((Integer) iSurgeon.surgeon$dispatch("-704804538", new Object[]{this})).intValue() : this.f52938b.size();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i12) {
        int iIndexOf;
        a aVar = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1715857512")) {
            iSurgeon.surgeon$dispatch("-1715857512", new Object[]{this, aVar, Integer.valueOf(i12)});
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.f52940d);
        ArrayList arrayList = this.f52938b;
        if (zIsEmpty) {
            aVar.f52941a.setText(((SellerQuickReplyInfo) arrayList.get(i12)).value);
        } else {
            String str = this.f52940d;
            String str2 = ((SellerQuickReplyInfo) arrayList.get(i12)).value;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1768339193")) {
                str2 = (String) iSurgeon2.surgeon$dispatch("1768339193", new Object[]{this, str, str2, 16});
            } else if (!TextUtils.isEmpty(str) && (iIndexOf = str2.toLowerCase().indexOf(str.toLowerCase())) >= 0 && iIndexOf > 16) {
                str2 = "..." + str2.substring(iIndexOf - 16);
            }
            TextView textView = aVar.f52941a;
            String str3 = this.f52940d;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "904881530")) {
                iSurgeon3.surgeon$dispatch("904881530", new Object[]{this, textView, str3, str2});
            } else {
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                    int iIndexOf2 = str2.toLowerCase().indexOf(str3.toLowerCase());
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f52937a.getResources().getColor(2131100917)), iIndexOf2, str3.length() + iIndexOf2, 33);
                    textView.setText(spannableStringBuilder);
                } catch (Exception unused) {
                    textView.setText(str2);
                }
            }
        }
        aVar.f52941a.setOnClickListener(new d(this, i12));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1074541538")) {
            return (a) iSurgeon.surgeon$dispatch("-1074541538", new Object[]{this, viewGroup, Integer.valueOf(i12)});
        }
        View viewInflate = LayoutInflater.from(this.f52937a).inflate(2131560117, viewGroup, false);
        a aVar = new a(viewInflate);
        aVar.f52941a = (TextView) viewInflate.findViewById(2131368162);
        return aVar;
    }

    public final void p(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1549733198")) {
            iSurgeon.surgeon$dispatch("1549733198", new Object[]{this, str});
        } else {
            this.f52940d = str;
        }
    }

    public final void q(com.lazada.msg.ui.quickandautoreply.sellerquickreplypanel.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2044014520")) {
            iSurgeon.surgeon$dispatch("2044014520", new Object[]{this, aVar});
        } else {
            this.f52939c = aVar;
        }
    }
}
