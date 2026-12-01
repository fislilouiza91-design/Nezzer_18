package com.taobao.message.platform.dataprovider;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.util.f;
import androidx.databinding.k;
import androidx.recyclerview.widget.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class ObserverListUIThreadTransformBinder<SRC, DIST> extends k.a<k<SRC>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int CHANGED = 1;
    private static final int INSERTED = 2;
    private static final boolean LOG_SWITCH = false;
    private static final int REFRESH = 100;
    private static final int REMOVED = 3;
    private static final String TAG = "ObserverListUIThreadTransformBinder";
    private List<DIST> distList;
    private List<SRC> srcList;
    private final f<ObserverListUIThreadTransformBinder<SRC, DIST>.MsgData> sListChanges = new f<>(100);
    private boolean transitive = true;
    private ReentrantLock lock = new ReentrantLock();
    private List<ObserverListUIThreadTransformBinder<SRC, DIST>.ListChanges> listChangesList = new ArrayList();
    private Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.taobao.message.platform.dataprovider.ObserverListUIThreadTransformBinder.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1328516295")) {
                iSurgeon.surgeon$dispatch("-1328516295", new Object[]{this, message});
                return;
            }
            try {
                MsgData msgData = (MsgData) message.obj;
                List<ObserverListUIThreadTransformBinder<SRC, DIST>.ListChanges> list = msgData.listChanges;
                if (list != null) {
                    Iterator<ObserverListUIThreadTransformBinder<SRC, DIST>.ListChanges> it = list.iterator();
                    while (it.hasNext()) {
                        ObserverListUIThreadTransformBinder.this.handleHandleMessage(it.next());
                    }
                }
                RefreshToAdapter refreshToAdapter = msgData.adapter;
                if (refreshToAdapter != null) {
                    refreshToAdapter.notifyDataSetChanged();
                }
                ObserverListUIThreadTransformBinder.this.sListChanges.a(msgData);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    };

    public class ListChanges {
        public int end;
        public List<DIST> list;
        public int opera;
        public int start;

        private ListChanges() {
        }
    }

    public class MsgData {
        public RefreshToAdapter adapter;
        public List<ObserverListUIThreadTransformBinder<SRC, DIST>.ListChanges> listChanges;

        private MsgData() {
        }
    }

    public ObserverListUIThreadTransformBinder(List<SRC> list, List<DIST> list2) {
        this.srcList = list;
        this.distList = list2;
    }

    private ObserverListUIThreadTransformBinder<SRC, DIST>.MsgData acquire(List<ObserverListUIThreadTransformBinder<SRC, DIST>.ListChanges> list, RefreshToAdapter refreshToAdapter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-440771093")) {
            return (MsgData) iSurgeon.surgeon$dispatch("-440771093", new Object[]{this, list, refreshToAdapter});
        }
        ObserverListUIThreadTransformBinder<SRC, DIST>.MsgData msgDataAcquire = this.sListChanges.acquire();
        if (msgDataAcquire == null) {
            msgDataAcquire = new MsgData();
        }
        msgDataAcquire.listChanges = list;
        msgDataAcquire.adapter = refreshToAdapter;
        return msgDataAcquire;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleHandleMessage(ObserverListUIThreadTransformBinder<SRC, DIST>.ListChanges listChanges) {
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1286810530")) {
            iSurgeon.surgeon$dispatch("-1286810530", new Object[]{this, listChanges});
            return;
        }
        int i13 = listChanges.opera;
        if (i13 == 1) {
            for (int i14 = listChanges.start; i14 < listChanges.end; i14++) {
                if (i14 >= 0 && i14 < this.distList.size()) {
                    this.distList.set(i14, listChanges.list.get(i14 - listChanges.start));
                }
            }
            return;
        }
        if (i13 == 2) {
            int i15 = listChanges.start;
            if (i15 >= 0) {
                this.distList.addAll(i15, listChanges.list);
                return;
            } else {
                this.distList.addAll(listChanges.list);
                return;
            }
        }
        if (i13 != 3) {
            return;
        }
        if (listChanges.end > this.distList.size()) {
            listChanges.end = this.distList.size();
        }
        int i16 = listChanges.start;
        if (i16 < 0 || i16 >= (i12 = listChanges.end)) {
            return;
        }
        List<DIST> list = this.distList;
        if (list instanceof ObservableTransmitList) {
            ((ObservableTransmitList) list).removeRange(i16, i12);
        } else {
            if (this.transitive) {
                throw new IllegalStateException("not support transitive. please check distList.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.distList.subList(listChanges.start, listChanges.end));
            this.distList.removeAll(arrayList);
        }
    }

    public abstract DIST convert(SRC src);

    public void enableTransitive(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1372381258")) {
            iSurgeon.surgeon$dispatch("1372381258", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.transitive = z12;
        }
    }

    public void notifyDataSetChanged(RefreshToAdapter refreshToAdapter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1719178856")) {
            iSurgeon.surgeon$dispatch("1719178856", new Object[]{this, refreshToAdapter});
            return;
        }
        this.lock.lock();
        try {
            ArrayList arrayList = new ArrayList(this.listChangesList);
            this.listChangesList.clear();
            this.lock.unlock();
            MsgData msgData = new MsgData();
            msgData.adapter = refreshToAdapter;
            msgData.listChanges = arrayList;
            Handler handler = this.mHandler;
            handler.sendMessage(Message.obtain(handler, 100, msgData));
        } catch (Throwable th2) {
            this.lock.unlock();
            throw th2;
        }
    }

    @Override // androidx.databinding.k.a
    public void onChanged(k<SRC> kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-193156349")) {
            iSurgeon.surgeon$dispatch("-193156349", new Object[]{this, kVar});
        }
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
    @Override // androidx.databinding.k.a
    public void onItemRangeChanged(k<SRC> kVar, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2090451229")) {
            iSurgeon.surgeon$dispatch("2090451229", new Object[]{this, kVar, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = i12 + i14;
            if (i15 >= 0 && i15 < this.srcList.size()) {
                arrayList.add(convert(this.srcList.get(i15)));
            } else if (Env.isDebug()) {
                StringBuilder sbB = b.b(i12, "onItemRangeChanged out of size. positionStart: ", i13, " itemCount: ", " listSize: ");
                sbB.append(this.srcList.size());
                throw new IllegalArgumentException(sbB.toString());
            }
        }
        ObserverListUIThreadTransformBinder<SRC, DIST>.ListChanges listChanges = new ListChanges();
        listChanges.opera = 1;
        listChanges.list = arrayList;
        listChanges.start = i12;
        listChanges.end = arrayList.size() + i12;
        this.lock.lock();
        try {
            this.listChangesList.add(listChanges);
        } finally {
            this.lock.unlock();
        }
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
    @Override // androidx.databinding.k.a
    public void onItemRangeInserted(k<SRC> kVar, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1587525137")) {
            iSurgeon.surgeon$dispatch("1587525137", new Object[]{this, kVar, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = i12 + i14;
            if (i15 < this.srcList.size()) {
                arrayList.add(convert(this.srcList.get(i15)));
            } else if (Env.isDebug()) {
                StringBuilder sbB = b.b(i12, "onItemRangeInserted out of size. positionStart: ", i13, " itemCount: ", " listSize: ");
                sbB.append(this.srcList.size());
                throw new IllegalArgumentException(sbB.toString());
            }
        }
        ObserverListUIThreadTransformBinder<SRC, DIST>.ListChanges listChanges = new ListChanges();
        listChanges.opera = 2;
        listChanges.list = arrayList;
        listChanges.start = i12;
        listChanges.end = arrayList.size() + i12;
        this.lock.lock();
        try {
            this.listChangesList.add(listChanges);
        } finally {
            this.lock.unlock();
        }
    }

    @Override // androidx.databinding.k.a
    public void onItemRangeMoved(k<SRC> kVar, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "508576295")) {
            iSurgeon.surgeon$dispatch("508576295", new Object[]{this, kVar, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
        }
    }

    @Override // androidx.databinding.k.a
    public void onItemRangeRemoved(k<SRC> kVar, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "317104073")) {
            iSurgeon.surgeon$dispatch("317104073", new Object[]{this, kVar, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        int i14 = i12 + i13;
        if (i12 < 0) {
            if (Env.isDebug()) {
                StringBuilder sbB = b.b(i12, "onItemRangeInserted out of size. positionStart: ", i13, " itemCount: ", " listSize: ");
                sbB.append(this.srcList.size());
                throw new IllegalArgumentException(sbB.toString());
            }
            return;
        }
        ObserverListUIThreadTransformBinder<SRC, DIST>.ListChanges listChanges = new ListChanges();
        listChanges.opera = 3;
        listChanges.start = i12;
        listChanges.end = i14;
        this.lock.lock();
        try {
            this.listChangesList.add(listChanges);
        } finally {
            this.lock.unlock();
        }
    }
}
