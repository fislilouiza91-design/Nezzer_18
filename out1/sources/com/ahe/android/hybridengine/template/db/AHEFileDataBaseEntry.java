package com.ahe.android.hybridengine.template.db;

import android.taobao.windvane.jsbridge.WVPluginManager;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@AHEDataBaseEntry.Table("template_info")
public class AHEFileDataBaseEntry extends AHEDataBaseEntry {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    static final a SCHEMA = new a();

    @AHEDataBaseEntry.Column(indexed = true, notNull = true, primaryKey = true, value = "biz_type")
    public String bizType;

    @AHEDataBaseEntry.Column("extra_1")
    public String extra1;

    @AHEDataBaseEntry.Column("extra_2")
    public String extra2;

    @AHEDataBaseEntry.Column("extra_3")
    public String extra3;

    @AHEDataBaseEntry.Column("extra_4")
    public String extra4;

    @AHEDataBaseEntry.Column("extra_5")
    public String extra5;

    @AHEDataBaseEntry.Column("extra_6")
    public String extra6;

    @AHEDataBaseEntry.Column("extra_7")
    public String extra7;

    @AHEDataBaseEntry.Column("extra_8")
    public String extra8;

    @AHEDataBaseEntry.Column(notNull = true, value = "main_path")
    public String mainPath;

    @AHEDataBaseEntry.Column(indexed = true, notNull = true, primaryKey = true, value = WVPluginManager.KEY_NAME)
    public String name;

    @AHEDataBaseEntry.Column("style_files")
    public String styleFiles;

    @AHEDataBaseEntry.Column("url")
    public String url;

    @AHEDataBaseEntry.Column(notNull = true, primaryKey = true, value = "version")
    public long version;

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1464753205")) {
            return (String) iSurgeon.surgeon$dispatch("1464753205", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("AHEFileDataBaseEntry{bizType='");
        sb2.append(this.bizType);
        sb2.append("', name='");
        sb2.append(this.name);
        sb2.append("', version=");
        sb2.append(this.version);
        sb2.append(", mainPath='");
        sb2.append(this.mainPath);
        sb2.append("', styleFiles='");
        sb2.append(this.styleFiles);
        sb2.append("', url='");
        sb2.append(this.url);
        sb2.append("', extra1='");
        sb2.append(this.extra1);
        sb2.append("', extra2='");
        sb2.append(this.extra2);
        sb2.append("', extra3='");
        sb2.append(this.extra3);
        sb2.append("', extra4='");
        sb2.append(this.extra4);
        sb2.append("', extra5='");
        sb2.append(this.extra5);
        sb2.append("', extra6='");
        sb2.append(this.extra6);
        sb2.append("', extra7='");
        sb2.append(this.extra7);
        sb2.append("', extra8='");
        return a0.b(sb2, this.extra8, "'}");
    }
}
