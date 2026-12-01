package vt;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.reflect.Field;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final Field a;

    @Nullable
    public final Field b;

    public c() {
        Object obj;
        try {
            Field declaredField = LinearLayoutManager.class.getDeclaredField("mPendingScrollPosition");
            this.a = declaredField;
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            Field declaredField2 = LinearLayoutManager.class.getDeclaredField("mPendingScrollPositionOffset");
            this.b = declaredField2;
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }

    public final void a(@NotNull LinearLayoutManager linearLayoutManager, int i, int i2) {
        Object obj;
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1900304161")) {
            iSurgeon.surgeon$dispatch("1900304161", new Object[]{this, linearLayoutManager, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        try {
            Field field = this.a;
            if (field != null) {
                field.set(linearLayoutManager, Integer.valueOf(i));
            }
            Field field2 = this.b;
            if (field2 == null) {
                lVar = null;
            } else {
                field2.set(linearLayoutManager, Integer.valueOf(i2));
                lVar = l.a;
            }
            obj = Result.constructor-impl(lVar);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }
}
