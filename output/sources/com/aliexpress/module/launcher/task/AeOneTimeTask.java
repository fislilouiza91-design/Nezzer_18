package com.aliexpress.module.launcher.task;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.engine.FullExecuteInfo;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s6.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/aliexpress/module/launcher/task/AeOneTimeTask;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "tag", "", "(Ljava/lang/String;)V", "hasExecuted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getTag", "()Ljava/lang/String;", FullExecuteInfo.OperationRecorder.OP_EXECUTE, "Ljava/lang/Void;", "module-launcher_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class AeOneTimeTask extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final AtomicBoolean hasExecuted;

    @NotNull
    private final String tag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AeOneTimeTask(@NotNull String tag) {
        super(tag);
        i.f(tag, "tag");
        this.tag = tag;
        this.hasExecuted = new AtomicBoolean(false);
    }

    @NotNull
    public final String getTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-782339386") ? (String) iSurgeon.surgeon$dispatch("-782339386", new Object[]{this}) : this.tag;
    }

    @Override // com.taobao.android.launcher.biz.task.TaggedTask, com.taobao.android.job.core.task.Task
    @Nullable
    public Void execute() throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1714743206")) {
            return (Void) iSurgeon.surgeon$dispatch("1714743206", new Object[]{this});
        }
        if (!this.hasExecuted.compareAndSet(false, true)) {
            return null;
        }
        try {
            return super.execute();
        } catch (Throwable th2) {
            Throwable thA = a.a(th2);
            if (thA == null) {
                return null;
            }
            if (isDebug()) {
                throw thA;
            }
            getTag();
            thA.printStackTrace();
            l lVar = l.f58020a;
            return null;
        }
    }
}
