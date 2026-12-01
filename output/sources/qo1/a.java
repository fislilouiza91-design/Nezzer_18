package qo1;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.translationpanel.dialog.LanguageBean;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends BaseAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f66649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LayoutInflater f66650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f66651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f66652d;

    /* JADX INFO: renamed from: qo1.a$a, reason: collision with other inner class name */
    public class C0873a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TextView f66653a;
    }

    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "190082818")) {
            iSurgeon.surgeon$dispatch("190082818", new Object[]{this, str});
        } else {
            this.f66652d = str;
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "677806563") ? ((Integer) iSurgeon.surgeon$dispatch("677806563", new Object[]{this})).intValue() : this.f66649a.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "210025703") ? iSurgeon.surgeon$dispatch("210025703", new Object[]{this, Integer.valueOf(i12)}) : this.f66649a.get(i12);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1322257946") ? ((Long) iSurgeon.surgeon$dispatch("1322257946", new Object[]{this, Integer.valueOf(i12)})).longValue() : i12;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.widget.Adapter
    public final View getView(int i12, View view, ViewGroup viewGroup) {
        C0873a c0873a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-385265162")) {
            return (View) iSurgeon.surgeon$dispatch("-385265162", new Object[]{this, Integer.valueOf(i12), view, viewGroup});
        }
        if (view == null) {
            view = this.f66650b.inflate(2131558946, (ViewGroup) null);
            c0873a = new C0873a();
            c0873a.f66653a = (TextView) view.findViewById(2131368098);
            view.setTag(c0873a);
        } else {
            c0873a = (C0873a) view.getTag();
        }
        TextView textView = c0873a.f66653a;
        ArrayList arrayList = this.f66649a;
        textView.setText(((LanguageBean) arrayList.get(i12)).getLangName());
        boolean zIsEmpty = TextUtils.isEmpty(this.f66652d);
        Context context = this.f66651c;
        TextView textView2 = c0873a.f66653a;
        if (zIsEmpty) {
            textView2.setTextColor(context.getResources().getColor(2131101089));
            return view;
        }
        if (((LanguageBean) arrayList.get(i12)).getLangName().equals(this.f66652d)) {
            textView2.setTextColor(context.getResources().getColor(2131101088));
            return view;
        }
        textView2.setTextColor(context.getResources().getColor(2131101089));
        return view;
    }
}
