package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserSubList.DX_PARSER_SUBLIST)
public class AHEDataParserSubList extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_SUBLIST = 5326177921414714989L;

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
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        Object obj;
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1632423634")) {
            return iSurgeon.surgeon$dispatch("-1632423634", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        Object obj2 = objArr[0];
        if ((obj2 instanceof List) && objArr.length != 1) {
            List list = (List) obj2;
            int size = list.size();
            Object obj3 = objArr[1];
            if ((obj3 instanceof String) || (obj3 instanceof Integer)) {
                try {
                    obj = obj2;
                    obj = obj2;
                    obj = obj2;
                    obj = obj2;
                    i = obj3 instanceof String ? Integer.parseInt((String) obj3) : ((Integer) obj3).intValue();
                } catch (Exception e) {
                    l.d("DXDataParserSubList", e, new Object[0]);
                    obj = obj2;
                    obj = obj2;
                    i = 0;
                }
            } else {
                obj = obj2;
                obj = obj2;
                i = 0;
            }
            Object obj4 = objArr[2];
            if ((obj4 instanceof String) || (obj4 instanceof Integer)) {
                try {
                    size = obj4 instanceof String ? Integer.parseInt((String) obj4) : ((Integer) obj4).intValue();
                } catch (Exception e2) {
                    l.d("DXDataParserSubList", e2, new Object[0]);
                }
            }
            int size2 = list.size();
            obj = list;
            if (i >= size2) {
                return null;
            }
            if (i < size) {
                try {
                    return new JSONArray(list.subList(i, size));
                } catch (Exception e3) {
                    l.d(InitSecurityBridge.BLANK_STRING, e3, new Object[0]);
                    return null;
                }
            }
        }
        obj = obj2;
        obj = obj2;
        obj = obj2;
        return obj;
    }
}
