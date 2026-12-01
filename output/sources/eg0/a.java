package eg0;

import androidx.annotation.NonNull;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class a<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean boolArg0;
    public boolean boolArg1;
    public Map<String, Object> data;
    public int intArg0;
    public int intArg1;
    public String name;
    public T object;
    public String source;
    public String strArg0;
    public String strArg1;
    public String target;

    public a(@NonNull String str) {
        this.name = str;
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "856280380")) {
            return (String) iSurgeon.surgeon$dispatch("856280380", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("Event{object=");
        sb2.append(this.object);
        sb2.append(", name='");
        sb2.append(this.name);
        sb2.append("', source='");
        return a0.b(sb2, this.source, "'}");
    }

    public a(@NonNull String str, T t7) {
        this.object = t7;
        this.name = str;
    }
}
