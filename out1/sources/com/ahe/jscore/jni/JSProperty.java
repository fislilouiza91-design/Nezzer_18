package com.ahe.jscore.jni;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class JSProperty {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private Field field;
    private String name;

    public JSProperty(Field field) {
        this.field = field;
        String strValue = ((JSExport) field.getAnnotation(JSExport.class)).value();
        this.name = strValue.length() == 0 ? field.getName() : strValue;
    }

    public Field getField() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1136258835") ? (Field) iSurgeon.surgeon$dispatch("-1136258835", new Object[]{this}) : this.field;
    }

    public String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1217430667") ? (String) iSurgeon.surgeon$dispatch("1217430667", new Object[]{this}) : this.name;
    }
}
